package com.flixvision.fusion.android

import android.content.Context
import androidx.media3.common.Format
import androidx.media3.common.MediaItem
import androidx.media3.common.TrackGroup
import androidx.media3.common.TrackGroupArray
import androidx.media3.common.util.UnstableApi
import androidx.media3.datasource.DefaultDataSource
import androidx.media3.datasource.DefaultHttpDataSource
import androidx.media3.exoplayer.MetadataRetriever
import androidx.media3.exoplayer.source.DefaultMediaSourceFactory
import androidx.media3.exoplayer.source.MediaSource
import com.flixvision.fusion.core.MediaMetadataAnalyzer
import com.flixvision.fusion.core.SourceDescriptor

/**
 * Reads real container/manifest metadata with Media3's `MetadataRetriever`.
 *
 * Filenames and provider labels are never consulted. If the retriever cannot
 * read the source, a [MediaMetadataAnalyzer.MetadataException] is thrown and
 * the caller falls back.
 *
 * Headers: when the source declares request headers the retriever uses a
 * dedicated header-carrying factory, so an authorised source that requires a
 * `Referer` / `Authorization` header can still be analysed.
 *
 * Android module: authored against Media3 1.9.2, not compiled in this sandbox.
 */
class AndroidMediaMetadataAnalyzer(
    private val context: Context,
    private val videoFactory: MediaSource.Factory,
    private val audioFactory: MediaSource.Factory,
    private val userAgent: String = "FlixVision",
    private val isVideo: (SourceDescriptor) -> Boolean =
        { it.mimeType?.startsWith("video/") == true || it.mimeType?.startsWith("application/") == true }
) : MediaMetadataAnalyzer {

    override fun analyze(source: SourceDescriptor): MediaMetadata {
        val factory = factoryFor(source)
        val mediaItem: MediaItem = MediaItem.Builder()
            .setUri(source.url)
            .setMimeType(source.mimeType)
            .build()

        val retriever = MetadataRetriever.Builder(context, mediaItem)
            .setMediaSourceFactory(factory)
            .build()
        try {
            val durationUs = retriever.retrieveDurationUs().get()
            val groups = retriever.retrieveTrackGroups().get()
            val format = selectPrimaryFormat(groups, wantAudio = !isVideo(source))
                ?: throw MediaMetadataAnalyzer.MetadataException(
                    source.url, "no readable track format in source"
                )
            return Media3Mappings.toMediaMetadata(
                url = source.url,
                format = format,
                durationUs = durationUs,
                hasDrm = format.drmInitData != null
            )
        } finally {
            retriever.close()
        }
    }

    /** Use the header-carrying factory only when the source actually needs it. */
    @OptIn(UnstableApi::class)
    private fun factoryFor(source: SourceDescriptor): MediaSource.Factory {
        if (source.headers.isEmpty()) {
            return if (isVideo(source)) videoFactory else audioFactory
        }
        val http = DefaultHttpDataSource.Factory()
            .setUserAgent(userAgent)
            .setAllowCrossProtocolRedirects(true)
            .setRequestProperties(source.headers)
        return DefaultMediaSourceFactory(DefaultDataSource.Factory(context, http))
    }

    /** Pick the first format of the wanted media type; null when none matches. */
    private fun selectPrimaryFormat(groups: TrackGroupArray, wantAudio: Boolean): Format? {
        for (i in 0 until groups.length) {
            val group: TrackGroup = groups.get(i)
            for (j in 0 until group.length) {
                val format = group.getFormat(j)
                val mime = format.sampleMimeType ?: continue
                val isAudio = mime.startsWith("audio/")
                if (isAudio == wantAudio) return format
            }
        }
        return null
    }
}
