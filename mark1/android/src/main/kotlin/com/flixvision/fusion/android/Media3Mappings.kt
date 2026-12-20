package com.flixvision.fusion.android

import androidx.media3.common.C
import androidx.media3.common.Format
import androidx.media3.common.Tracks
import com.flixvision.fusion.core.AudioTrackInfo
import com.flixvision.fusion.core.MediaMetadata

/**
 * Mapping between Media3 track objects and the Mark I core model.
 *
 * NOTE: this file is part of the Android module. It is authored against the
 * Media3 1.9.2 API surface verified in Phase 0.5 but is **not compiled in this
 * sandbox** (no Android SDK / Media3 artefacts / Gradle). See
 * docs/BUILD_AND_TEST.md.
 */
object Media3Mappings {

    /** Extract the audio tracks Media3 currently exposes, with real language tags. */
    fun audioTracks(tracks: Tracks): List<AudioTrackInfo> {
        val result = mutableListOf<AudioTrackInfo>()
        val groups: List<Tracks.Group> = tracks.groups
        for (groupIndex in groups.indices) {
            val group = groups[groupIndex]
            if (group.type != C.TRACK_TYPE_AUDIO) continue
            for (trackIndex in 0 until group.length) {
                val format: Format = group.getTrackFormat(trackIndex)
                result += AudioTrackInfo(
                    groupId = groupIndex,
                    trackIndex = trackIndex,
                    languageTag = format.language,
                    label = format.label,
                    mimeType = format.sampleMimeType,
                    sampleRateHz = format.sampleRate.takeIf { it != Format.NO_VALUE },
                    channelCount = format.channelCount.takeIf { it != Format.NO_VALUE },
                    selected = group.isTrackSelected(trackIndex)
                )
            }
        }
        return result
    }

    /** Map a Media3 [Format] onto the core metadata model. */
    fun toMediaMetadata(
        url: String,
        format: Format,
        durationUs: Long?,
        hasDrm: Boolean
    ): MediaMetadata = MediaMetadata(
        url = url,
        mimeType = format.sampleMimeType,
        durationUs = durationUs,
        videoCodec = format.sampleMimeType?.takeIf { it.startsWith("video/") },
        videoWidth = format.width.takeIf { it != Format.NO_VALUE },
        videoHeight = format.height.takeIf { it != Format.NO_VALUE },
        frameRate = format.frameRate.takeIf { it != Format.NO_VALUE && it > 0f },
        audioCodec = format.sampleMimeType?.takeIf { it.startsWith("audio/") },
        sampleRateHz = format.sampleRate.takeIf { it != Format.NO_VALUE },
        channelCount = format.channelCount.takeIf { it != Format.NO_VALUE },
        languageTag = format.language,
        hasLanguageMetadata = !format.language.isNullOrBlank(),
        hasDrm = hasDrm,
        timestampsAvailable = durationUs != null && durationUs > 0L
    )
}
