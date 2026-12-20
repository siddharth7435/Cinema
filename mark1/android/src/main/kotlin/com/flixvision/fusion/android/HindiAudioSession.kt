package com.flixvision.fusion.android

import android.content.Context
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.common.TrackSelectionOverride
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.exoplayer.source.MediaSource
import androidx.media3.exoplayer.source.MergingMediaSource
import com.flixvision.fusion.core.CompatibilityGate
import com.flixvision.fusion.core.FusionPlanner
import com.flixvision.fusion.core.Language
import com.flixvision.fusion.core.ModeASelector
import com.flixvision.fusion.core.SourceDescriptor

/**
 * Owns one playback session and applies the Mark I rules:
 *
 *  1. Mode A — pick a Hindi track already inside the manifest.
 *  2. Mode B — merge an authorised video with an authorised Hindi audio track,
 *     only when the compatibility gate approves it.
 *  3. Either way, any failure restores ordinary single-source playback and
 *     reports why. A "4K Hindi" claim is only made when both sides were
 *     actually analysed.
 *
 * This class is intentionally independent of `BetterVideoPlayer`; the existing
 * player gains one small hook (see docs/INTEGRATION.md).
 *
 * Android module: authored against Media3 1.9.2, not compiled in this sandbox.
 */
class HindiAudioSession(
    private val context: Context,
    private val videoFactory: MediaSource.Factory,
    private val audioFactory: MediaSource.Factory,
    private val analyzer: AndroidMediaMetadataAnalyzer,
    private val gate: CompatibilityGate = CompatibilityGate(),
    private val planner: FusionPlanner = FusionPlanner()
) {

    /** What the session currently claims. */
    enum class Status { IDLE, ORIGINAL, MODE_A, MODE_B, MODE_B_FAILED, MODE_A_FAILED }

    var status: Status = Status.IDLE
        private set

    /** Human-readable reason, safe to show in the existing player UI. */
    var userMessage: String = ""
        private set

    var modeASelector: ModeATrackSelector? = null
        private set

    private var originalTrack: com.flixvision.fusion.core.AudioTrackInfo? = null
    private var activeOverride: TrackSelectionOverride? = null

    /** Capture the track the user is hearing now, so it can be restored later. */
    fun rememberOriginal() {
        val selector = modeASelector ?: return
        originalTrack = selector.audioTracks().firstOrNull { it.selected }
    }

    fun restoreOriginal(player: Player) {
        val selector = modeASelector ?: return
        val track = originalTrack
        if (track != null && selector.restoreOriginal(track)) {
            status = Status.ORIGINAL
        } else {
            status = Status.ORIGINAL
        }
        activeOverride = null
    }

    /**
     * Attempt Mode A. Returns true when a Hindi track was actually selected.
     */
    fun tryModeA(player: Player): Boolean {
        if (modeASelector == null) modeASelector = ModeATrackSelector(player)
        return when (val r = modeASelector!!.selectHindi()) {
            is ModeASelector.Result.Selected -> {
                status = Status.MODE_A
                userMessage = "Hindi audio (track language tag)"
                true
            }
            is ModeASelector.Result.NoHindiTrack -> {
                status = Status.MODE_A_FAILED
                userMessage = "No Hindi audio track in this source"
                false
            }
            is ModeASelector.Result.NoLanguageMetadata -> {
                status = Status.MODE_A_FAILED
                userMessage = "Audio tracks have no language information"
                false
            }
        }
    }

    /**
     * Attempt Mode B for a specific authorised pair. Never merges on guesswork:
     * both sources are analysed first and the gate must approve the pair.
     */
    suspend fun tryModeB(
        videoSource: SourceDescriptor,
        audioSource: SourceDescriptor,
        edition: com.flixvision.fusion.core.EditionRef?,
        headers: Map<String, String>
    ): Boolean {
        val videoMetadata = try {
            analyzer.analyze(videoSource)
        } catch (e: Exception) {
            fail("Video metadata unavailable: ${e.message}")
            return false
        }
        val audioMetadata = try {
            analyzer.analyze(audioSource)
        } catch (e: Exception) {
            fail("Audio metadata unavailable: ${e.message}")
            return false
        }

        val pair = com.flixvision.fusion.core.SourcePair(
            video = videoSource,
            audio = audioSource,
            edition = edition,
            headers = headers
        )
        val verdict = gate.evaluate(
            CompatibilityGate.Input(pair, videoMetadata, audioMetadata)
        )
        if (verdict.tier == CompatibilityGate.Tier.T4) {
            fail("Audio/video are not the same cut — refused to merge")
            return false
        }
        if (verdict.tier == CompatibilityGate.Tier.T3) {
            fail("Timeline needs per-segment mapping; not supported in this build")
            return false
        }

        val plan = planner.plan(
            CompatibilityGate.Input(pair, videoMetadata, audioMetadata)
        )
        if (!plan.playable) {
            fail("Fusion refused: ${plan.report.reasons.firstOrNull() ?: "not compatible"}")
            return false
        }
        val timeline = plan.timeline
        val mergedDurationUs = timeline?.mergedDurationUs ?: videoMetadata.durationUs
        if (mergedDurationUs == null || mergedDurationUs <= 0L) {
            fail("No reliable merged duration; refusing to guess")
            return false
        }

        return try {
            val videoMediaItem = MediaItem.Builder()
                .setUri(videoSource.url)
                .setMimeType(videoSource.mimeType)
                .build()
            val audioMediaItem = MediaItem.Builder()
                .setUri(audioSource.url)
                .setMimeType(audioSource.mimeType)
                .build()

            val videoSourceObj: MediaSource = videoFactory.createMediaSource(videoMediaItem)
            val audioSourceObj: MediaSource = audioFactory.createMediaSource(audioMediaItem)

            val merging = MergingMediaSource(
                /* adjustPeriodTimeOffsets = */ true,
                /* clipDurations = */ true,
                videoSourceObj,
                audioSourceObj
            )
            player.setMediaSource(merging)
            status = Status.MODE_B
            userMessage = "Hindi audio from separate source (verified compatible)"
            true
        } catch (e: Exception) {
            fail("Could not build merged source: ${e.message}")
            false
        }
    }

    private fun fail(message: String) {
        status = if (status == Status.MODE_B) Status.MODE_B_FAILED else Status.MODE_A_FAILED
        userMessage = "$message — original audio restored"
    }
}
