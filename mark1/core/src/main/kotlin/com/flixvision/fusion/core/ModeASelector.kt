package com.flixvision.fusion.core

/**
 * Mode A: choose a Hindi audio track from the tracks a manifest already exposes.
 *
 * Rules:
 *  - only the track's language **tag** is used (never its display label);
 *  - missing language metadata is reported, never guessed;
 *  - the original track is always preserved (this is a selection, not a removal);
 *  - HLS and DASH manifests are handled by the same code because both surface
 *    audio tracks through Media3's `Tracks` API.
 */
class ModeASelector {

    sealed class Result {
        data class Selected(val track: AudioTrackInfo, val reason: String) : Result()

        /** No audio tracks at all. */
        object NoAudioTracks : Result()

        /** Tracks exist but none carries language metadata. */
        data class NoLanguageMetadata(val tracks: List<AudioTrackInfo>) : Result()

        /** Language metadata exists but no Hindi track. */
        data class NoHindiTrack(val tracks: List<AudioTrackInfo>) : Result()
    }

    fun select(tracks: List<AudioTrackInfo>, desiredLanguage: String = Language.HINDI): Result {
        if (tracks.isEmpty()) return Result.NoAudioTracks

        val withLang = tracks.filter { !it.languageTag.isNullOrBlank() }
        if (withLang.isEmpty()) return Result.NoLanguageMetadata(tracks)

        val hindi = withLang.filter { Language.matchHindi(it.languageTag) != Language.Match.NONE }
        if (hindi.isEmpty()) return Result.NoHindiTrack(tracks)

        // Prefer: better language match, then an already-selected track, then
        // higher channel count, then lower index for determinism.
        val chosen = hindi.minWithOrNull(
            compareBy(
                { Language.rank(it.languageTag) },
                { if (it.selected) 0 else 1 },
                { -(it.channelCount ?: 0) },
                { it.groupId },
                { it.trackIndex }
            )
        ) ?: return Result.NoHindiTrack(tracks)

        val match = Language.matchHindi(chosen.languageTag)
        return Result.Selected(
            chosen,
            "language=${chosen.languageTag} match=$match channels=${chosen.channelCount ?: "?"}"
        )
    }

    /** True when the source has more than one audio track (button should show). */
    fun hasMultipleAudioTracks(tracks: List<AudioTrackInfo>): Boolean = tracks.size > 1
}
