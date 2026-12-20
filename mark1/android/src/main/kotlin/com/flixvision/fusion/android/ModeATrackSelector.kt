package com.flixvision.fusion.android

import androidx.media3.common.Player
import androidx.media3.common.TrackSelectionOverride
import com.flixvision.fusion.core.AudioTrackInfo
import com.flixvision.fusion.core.ModeASelector

/**
 * Mode A — select a Hindi audio track that is already inside the manifest.
 *
 * Mirrors the existing `BetterVideoPlayer.setAudioTrack(M4.n)` behaviour
 * (`TrackSelectionOverride` on the audio track group) but drives it from the
 * real language tag instead of a provider label.
 *
 * Android module: authored against Media3 1.9.2, not compiled in this sandbox.
 */
class ModeATrackSelector(private val player: Player) {

    private val core = ModeASelector()

    /** Audio tracks currently exposed by the player, with their real language tags. */
    fun audioTracks(): List<AudioTrackInfo> = Media3Mappings.audioTracks(player.currentTracks)

    /** True when the source has more than one audio track (show the audio button). */
    fun hasMultipleAudioTracks(): Boolean = audioTracks().size > 1

    /**
     * Select Hindi. Returns the core result so the caller can show a message
     * when no Hindi track exists or language metadata is missing.
     */
    fun selectHindi(): ModeASelector.Result {
        val result = core.select(audioTracks())
        if (result is ModeASelector.Result.Selected) {
            applyOverride(result.track)
        }
        return result
    }

    /** Restore a previously captured original track. */
    fun restoreOriginal(original: AudioTrackInfo): Boolean = applyOverride(original)

    private fun applyOverride(track: AudioTrackInfo): Boolean {
        val group = player.currentTracks.groups.getOrNull(track.groupId) ?: return false
        val override = TrackSelectionOverride(group.mediaTrackGroup, track.trackIndex)
        val parameters = player.trackSelectionParameters
            .buildUpon()
            .setOverrideForType(override)
            .build()
        player.setTrackSelectionParameters(parameters)
        return true
    }
}
