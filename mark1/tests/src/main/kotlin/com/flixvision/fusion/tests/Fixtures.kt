package com.flixvision.fusion.tests

import com.flixvision.fusion.core.AudioTrackInfo
import com.flixvision.fusion.core.EditionInfo
import com.flixvision.fusion.core.FusionPair
import com.flixvision.fusion.core.MediaMetadata
import com.flixvision.fusion.core.SourceDescriptor
import com.flixvision.fusion.core.TimelineMap

/** Shared test fixtures. Timing values are arbitrary test data, not real media. */
object Fixtures {

    private const val MOVIE_US = 80_000_000L // ~80 s stand-in

    fun videoMetadata(
        durationUs: Long = MOVIE_US,
        codec: String = "video/hevc",
        width: Int = 3840,
        height: Int = 2160,
        frameRate: Float = 23.976f,
        hasDrm: Boolean = false
    ) = MediaMetadata(
        url = "https://example.test/movie.mkv",
        mimeType = "video/x-matroska",
        container = "mkv",
        durationUs = durationUs,
        videoCodec = codec,
        videoWidth = width,
        videoHeight = height,
        frameRate = frameRate,
        hasDrm = hasDrm
    )

    fun audioMetadata(
        durationUs: Long = MOVIE_US,
        codec: String = "audio/mp4a-latm",
        sampleRateHz: Int = 48_000,
        channelCount: Int = 6,
        languageTag: String? = "hi",
        hasLanguageMetadata: Boolean = true
    ) = MediaMetadata(
        url = "https://example.test/movie_hi.mka",
        mimeType = "audio/x-matroska",
        container = "mka",
        durationUs = durationUs,
        audioCodec = codec,
        sampleRateHz = sampleRateHz,
        channelCount = channelCount,
        languageTag = languageTag,
        hasLanguageMetadata = hasLanguageMetadata
    )

    fun videoSource(url: String = "https://example.test/movie.mkv") =
        SourceDescriptor(url = url, mimeType = "video/x-matroska")

    fun audioSource(url: String = "https://example.test/movie_hi.mka") =
        SourceDescriptor(url = url, mimeType = "audio/x-matroska")

    fun pair(
        id: String = "pair-1",
        video: SourceDescriptor = videoSource(),
        audio: SourceDescriptor = audioSource(),
        authorised: Boolean = true,
        audioInManifest: Boolean = false,
        initialOffsetUs: Long? = null,
        timeline: TimelineMap? = null,
        edition: EditionInfo? = null,
        headers: Map<String, String> = emptyMap(),
        videoEditionId: String? = null,
        audioEditionId: String? = null
    ) = FusionPair(
        id = id,
        video = video,
        audio = audio,
        requestedAudioLanguage = "hi",
        edition = edition,
        initialOffsetUs = initialOffsetUs,
        timeline = timeline,
        authorised = authorised,
        audioInManifest = audioInManifest,
        headers = headers,
        videoEditionId = videoEditionId,
        audioEditionId = audioEditionId
    )

    /**
     * A real multi-track manifest fixture, mirroring the generated asset
     * `multitrack_hindi_english.mkv` (video + audio track 1 `hi` + track 2 `eng`).
     * Used by the Mode A tests so they exercise two genuine audio tracks.
     */
    fun multiTrackHindiEnglish() = listOf(
        AudioTrackInfo(
            groupId = 0, trackIndex = 0, languageTag = "hi", label = "Hindi",
            mimeType = "audio/mp4a-latm", sampleRateHz = 44_100, channelCount = 1, selected = false
        ),
        AudioTrackInfo(
            groupId = 1, trackIndex = 0, languageTag = "eng", label = "English",
            mimeType = "audio/mp4a-latm", sampleRateHz = 44_100, channelCount = 1, selected = false
        )
    )

    fun track(
        groupId: Int = 0,
        trackIndex: Int = 0,
        languageTag: String? = "hi",
        label: String? = null,
        channelCount: Int? = 2,
        selected: Boolean = false
    ) = AudioTrackInfo(
        groupId = groupId,
        trackIndex = trackIndex,
        languageTag = languageTag,
        label = label,
        mimeType = "audio/mp4a-latm",
        sampleRateHz = 48_000,
        channelCount = channelCount,
        selected = selected
    )
}
