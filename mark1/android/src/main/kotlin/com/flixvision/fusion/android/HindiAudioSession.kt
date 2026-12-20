package com.flixvision.fusion.android

import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.source.MergingMediaSource
import com.flixvision.fusion.core.AudioTrackInfo
import com.flixvision.fusion.core.CompatibilityGate
import com.flixvision.fusion.core.EditionInfo
import com.flixvision.fusion.core.FallbackPolicy
import com.flixvision.fusion.core.FusionPair
import com.flixvision.fusion.core.FusionPlanner
import com.flixvision.fusion.core.Language
import com.flixvision.fusion.core.ModeASelector
import com.flixvision.fusion.core.SourceDescriptor

/**
 * Owns one playback session and applies the Mark I rules:
 *
 *  1. Mode A — pick a Hindi track already inside the manifest.
 *  2. Mode B — merge an authorised video with an authorised Hindi audio track,
 *     only when the compatibility gate approves it AND the correction it needs
 *     is one the supported Media3 path can actually perform.
 *  3. Either way, any failure restores ordinary single-source playback (the
 *     original MediaItem, at the saved position) and reports why.
 *
 * A "4K Hindi" claim is only ever made when both sides were analysed and the
 * merge was built without throwing.
 *
 * Android module: authored against Media3 1.9.2, not compiled in this sandbox.
 */
class HindiAudioSession(
    private val player: Player,
    private val videoFactory: MediaSource.Factory,
    private val audioFactory: MediaSource.Factory,
    private val analyzer: AndroidMediaMetadataAnalyzer,
    private val gate: CompatibilityGate = CompatibilityGate(),
    private val planner: FusionPlanner = FusionPlanner(),
    private val fallbackPolicy: FallbackPolicy = FallbackPolicy()
) {

    /** What the session currently claims. */
    enum class Status { IDLE, ORIGINAL, MODE_A, MODE_B, MODE_B_FAILED, MODE_A_FAILED }

    var status: Status = Status.IDLE
        private set

    /** Human-readable reason, safe to show in the existing player UI. */
    var userMessage: String = ""
        private set

    /**
     * Duration the merged timeline will actually have. Media3's
     * `clipDurations = true` limits the merge to the SHORTER child, so this is
     * `min(video, audio)`; the UI must never present the longer runtime.
     */
    var mergedDurationUs: Long? = null
        private set

    private var modeASelector: ModeATrackSelector? = null

    /** State captured before any source switch, used to restore playback. */
    private var originalTrack: AudioTrackInfo? = null
    private var originalMediaItem: MediaItem? = null
    private var savedPositionMs: Long = 0L
    private var wasPlaying: Boolean = false

    /**
     * Capture the currently playing item, position and selected track so that
     * [restoreOriginalPlayback] can put the user back exactly where they were.
     */
    fun rememberOriginal() {
        modeASelector?.let { selector ->
            originalTrack = selector.audioTracks().firstOrNull { it.selected }
        }
        originalMediaItem = player.currentMediaItem
        savedPositionMs = player.currentPosition.coerceAtLeast(0L)
        wasPlaying = player.playWhenReady
    }

    /** True when a Mode B attempt can preserve the current position. */
    fun canRestorePosition(): Boolean = player.currentPosition >= 0L

    /**
     * Attempt Mode A. Returns true when a Hindi track was actually selected.
     * A `TrackSelectionOverride` survives seeking and pausing, so no re-apply
     * is needed after a seek/resume.
     */
    fun tryModeA(): Boolean {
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
            is ModeASelector.Result.NoAudioTracks -> {
                status = Status.MODE_A_FAILED
                userMessage = "No audio tracks in this source"
                false
            }
        }
    }

    /** Put the original audio track back. The source itself is unchanged. */
    fun restoreOriginalTrack(): Boolean {
        val selector = modeASelector ?: return false
        val track = originalTrack ?: return false
        val ok = selector.restoreOriginal(track)
        status = if (ok) Status.ORIGINAL else Status.MODE_A_FAILED
        if (ok) userMessage = "Original audio restored"
        return ok
    }

    /**
     * Attempt Mode B for a specific authorised pair.
     *
     * Order of operations is deliberate: metadata first, gate second, merge
     * third, and every failure path calls [restoreOriginalPlayback] so the user
     * is never left without normal playback.
     */
    fun tryModeB(
        videoSource: SourceDescriptor,
        audioSource: SourceDescriptor,
        edition: EditionInfo?,
        headers: Map<String, String>
    ): Boolean {
        rememberOriginal()

        val videoMetadata = try {
            analyzer.analyze(videoSource)
        } catch (e: Exception) {
            fail(FallbackPolicy.FailureKind.METADATA_FAILED, "video metadata: ${e.message}")
            return false
        }
        val audioMetadata = try {
            analyzer.analyze(audioSource)
        } catch (e: Exception) {
            fail(FallbackPolicy.FailureKind.METADATA_FAILED, "audio metadata: ${e.message}")
            return false
        }

        val pair = FusionPair(
            id = "pair-${videoSource.url.hashCode()}-${audioSource.url.hashCode()}",
            video = videoSource,
            audio = audioSource,
            requestedAudioLanguage = Language.HINDI,
            edition = edition,
            // Offsets and segment maps are deliberately NOT passed through:
            // neither is implemented in playback, so the gate must reject them.
            initialOffsetUs = null,
            timeline = null,
            headers = headers,
            authorised = true,
            audioInManifest = false
        )
        val input = CompatibilityGate.Input(pair, videoMetadata, audioMetadata)

        val verdict = gate.evaluate(input)
        if (verdict.tier == CompatibilityGate.Tier.T4) {
            fail(
                FallbackPolicy.FailureKind.COMPATIBILITY_REJECTED,
                verdict.reasons.firstOrNull() ?: "not compatible"
            )
            return false
        }
        if (!verdict.playbackReady) {
            fail(
                FallbackPolicy.FailureKind.COMPATIBILITY_REJECTED,
                "correction required but not implemented in playback: " +
                    verdict.requiredCorrections.joinToString()
            )
            return false
        }

        val plan = planner.plan(input)
        if (!plan.playable) {
            fail(
                FallbackPolicy.FailureKind.COMPATIBILITY_REJECTED,
                plan.report.reasons.firstOrNull() ?: "not playable"
            )
            return false
        }

        val merged = plan.timeline?.mergedDurationUs
            ?: minOf(
                videoMetadata.durationUs ?: 0L,
                audioMetadata.durationUs ?: 0L
            )
        if (merged <= 0L) {
            fail(FallbackPolicy.FailureKind.METADATA_FAILED, "no reliable merged duration")
            return false
        }
        mergedDurationUs = merged

        return try {
            val videoItem = MediaItem.Builder()
                .setUri(videoSource.url)
                .setMimeType(videoSource.mimeType)
                .build()
            val audioItem = MediaItem.Builder()
                .setUri(audioSource.url)
                .setMimeType(audioSource.mimeType)
                .build()

            val merging = MergingMediaSource(
                /* adjustPeriodTimeOffsets = */ true,
                /* clipDurations = */ true,
                videoFactory.createMediaSource(videoItem),
                audioFactory.createMediaSource(audioItem)
            )

            // Transition: replace the source, restore the position, prepare and
            // resume only if the user was already playing.
            player.setMediaSource(merging, savedPositionMs)
            player.prepare()
            player.playWhenReady = wasPlaying

            status = Status.MODE_B
            userMessage = "Hindi audio from separate source (verified compatible)"
            true
        } catch (e: Exception) {
            fail(FallbackPolicy.FailureKind.SOURCE_UNAVAILABLE, "merge: ${e.message}")
            false
        }
    }

    /** True when the UI may present a "4K Hindi" status. */
    fun isVerifiedHindiPlayback(): Boolean =
        status == Status.MODE_B || status == Status.MODE_A

    /**
     * Restore normal single-source playback. This is the real fallback: the
     * original MediaItem is re-set at the saved position, prepared and resumed.
     */
    fun restoreOriginalPlayback() {
        val item = originalMediaItem
        if (item == null) {
            // Nothing was playing before; just clear the failure state.
            status = Status.ORIGINAL
            return
        }
        try {
            player.setMediaItem(item, savedPositionMs)
            player.prepare()
            player.playWhenReady = wasPlaying
            status = Status.ORIGINAL
        } catch (e: Exception) {
            userMessage = "Could not restore original playback: ${e.message}"
            status = Status.MODE_B_FAILED
        }
    }

    private fun fail(kind: FallbackPolicy.FailureKind, detail: String) {
        val decision = fallbackPolicy.decide(kind, detail)
        userMessage = "${decision.messageKey}: $detail"
        restoreOriginalPlayback()
        status = Status.MODE_B_FAILED
    }
}
