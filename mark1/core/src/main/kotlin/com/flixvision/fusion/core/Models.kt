package com.flixvision.fusion.core

/**
 * Mark I data model: separate authorised audio/video pairing and metadata.
 *
 * These types are pure JVM (no Android / Media3 imports) so the pairing and
 * compatibility rules can be unit-tested without a device. The Android layer
 * maps Media3 `Format` / `Tracks` objects onto them.
 */

/** Metadata actually read from a media source. Never inferred from a label. */
data class MediaMetadata(
    val url: String,
    val mimeType: String? = null,
    val container: String? = null,
    val durationUs: Long? = null,
    val videoCodec: String? = null,
    val videoWidth: Int? = null,
    val videoHeight: Int? = null,
    val frameRate: Float? = null,
    val audioCodec: String? = null,
    val sampleRateHz: Int? = null,
    val channelCount: Int? = null,
    val languageTag: String? = null,
    val hasLanguageMetadata: Boolean = false,
    val hasDrm: Boolean = false,
    val isAdFree: Boolean? = null,
    val timestampsAvailable: Boolean = false,
    val raw: Map<String, String> = emptyMap()
) {
    val resolution: String?
        get() = if (videoWidth != null && videoHeight != null) "${videoWidth}x${videoHeight}" else null
}

/** One audio track exposed by a Media3 manifest (Mode A). */
data class AudioTrackInfo(
    val groupId: Int,
    val trackIndex: Int,
    val languageTag: String?,
    val label: String?,
    val mimeType: String?,
    val sampleRateHz: Int? = null,
    val channelCount: Int? = null,
    val selected: Boolean = false
)

/** A playable source plus the metadata needed to pair it. */
data class SourceDescriptor(
    val url: String,
    val mimeType: String? = null,
    val headers: Map<String, String> = emptyMap(),
    val referer: String? = null,
    val metadata: MediaMetadata? = null
)

/** Edition / cut identity. Absent when the source does not supply it. */
data class EditionInfo(
    val editionId: String? = null,
    val contentId: String? = null,
    val runtimeUs: Long? = null,
    val frameRate: Float? = null
)

/** A pair that may be fused. */
data class FusionPair(
    val id: String,
    val video: SourceDescriptor,
    val audio: SourceDescriptor,
    val requestedAudioLanguage: String = Language.HINDI,
    val edition: EditionInfo? = null,
    val initialOffsetUs: Long? = null,
    val timeline: TimelineMap? = null,
    val insertedSegments: List<InsertedSegment> = emptyList(),
    val authorised: Boolean = false,
    /** True when the audio is already a track of the video manifest (Mode A). */
    val audioInManifest: Boolean = false,
    /** Request headers that must reach BOTH the video and the audio source. */
    val headers: Map<String, String> = emptyMap(),
    /**
     * Per-side edition/cut identity. When both are present and differ the pair
     * is two different cuts and must never be merged. Absent when the source
     * does not supply identity; the gate then falls back to timing only.
     */
    val videoEditionId: String? = null,
    val audioEditionId: String? = null
)

/** An inserted segment (ad / promo / ident / intro / outro / recap). */
data class InsertedSegment(
    val startUs: Long,
    val endUs: Long,
    val kind: Kind,
    val presentInVideo: Boolean,
    val presentInAudio: Boolean,
    /** True when the boundary comes from an authoritative marker or provider data. */
    val authoritative: Boolean
) {
    enum class Kind { AD, PROMO, IDENT, INTRO, OUTRO, RECAP, UNKNOWN }

    val durationUs: Long get() = endUs - startUs

    init {
        require(endUs >= startUs) { "InsertedSegment endUs must be >= startUs" }
    }
}
