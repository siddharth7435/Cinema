package androidx.media3.exoplayer.source;
public interface MediaSource$Factory {
    public static final androidx.media3.exoplayer.source.MediaSource$Factory UNSUPPORTED;

    static MediaSource$Factory()
    {
        androidx.media3.exoplayer.source.MediaSource$Factory.UNSUPPORTED = androidx.media3.exoplayer.source.MediaSourceFactory.UNSUPPORTED;
        return;
    }

    public abstract androidx.media3.exoplayer.source.MediaSource createMediaSource(androidx.media3.common.MediaItem p0);

    public abstract androidx.media3.exoplayer.source.MediaSource$Factory experimentalParseSubtitlesDuringExtraction(boolean p0);

    public abstract androidx.media3.exoplayer.source.MediaSource$Factory experimentalSetCodecsToParseWithinGopSampleDependencies(int p0);

    public abstract int[] getSupportedTypes();

    public abstract androidx.media3.exoplayer.source.MediaSource$Factory setCmcdConfigurationFactory(androidx.media3.exoplayer.upstream.CmcdConfiguration$Factory p0);

    public abstract androidx.media3.exoplayer.source.MediaSource$Factory setDownloadExecutor(S3.C p0);

    public abstract androidx.media3.exoplayer.source.MediaSource$Factory setDrmSessionManagerProvider(androidx.media3.exoplayer.drm.DrmSessionManagerProvider p0);

    public abstract androidx.media3.exoplayer.source.MediaSource$Factory setLoadErrorHandlingPolicy(androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy p0);

    public abstract androidx.media3.exoplayer.source.MediaSource$Factory setSubtitleParserFactory(T0.q p0);
}
