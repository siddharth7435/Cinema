package com.flixvision.fusion.android

import android.content.Context
import androidx.media3.common.util.UnstableApi
import androidx.media3.datasource.DataSource
import androidx.media3.datasource.DefaultDataSource
import androidx.media3.datasource.DefaultHttpDataSource
import androidx.media3.datasource.cache.CacheDataSource
import androidx.media3.datasource.cache.SimpleCache
import androidx.media3.exoplayer.drm.DrmSessionManager
import androidx.media3.exoplayer.source.DefaultMediaSourceFactory
import androidx.media3.exoplayer.source.MediaSource

/**
 * Builds the `MediaSource.Factory` used for Mode B playback.
 *
 * It deliberately mirrors the wiring `BetterVideoPlayer` already uses
 * (OkHttp -> `DefaultDataSource` -> `CacheDataSource` -> `DefaultMediaSourceFactory`)
 * so that the application's existing network, cache and DRM behaviour is
 * preserved. The one addition is that `headers` are applied to the HTTP data
 * source, which is what makes an authorised source that requires a `Referer` or
 * `Authorization` header work for BOTH the video and the audio source.
 *
 * Build ONE factory from the app's existing cache + DRM session manager and pass
 * it as both `videoFactory` and `audioFactory` to [HindiAudioSession].
 *
 * Android module: authored against Media3 1.9.2, not compiled in this sandbox.
 */
object FusionSourceFactoryBuilder {

    @OptIn(UnstableApi::class)
    fun build(
        context: Context,
        headers: Map<String, String>,
        cache: SimpleCache?,
        drmSessionManager: DrmSessionManager?,
        userAgent: String
    ): MediaSource.Factory {
        val http: DefaultHttpDataSource.Factory = DefaultHttpDataSource.Factory()
            .setUserAgent(userAgent)
            .setAllowCrossProtocolRedirects(true)
            .setRequestProperties(headers)

        val upstream: DataSource.Factory =
            DefaultDataSource.Factory(context, http)

        val dataSource: DataSource.Factory = if (cache != null) {
            CacheDataSource.Factory()
                .setCache(cache)
                .setUpstreamDataSourceFactory(upstream)
        } else {
            upstream
        }

        val factory = DefaultMediaSourceFactory(dataSource)
        if (drmSessionManager != null) {
            // DrmSessionManagerProvider is a fun interface: { item -> manager }.
            factory.setDrmSessionManagerProvider { drmSessionManager }
        }
        return factory
    }
}
