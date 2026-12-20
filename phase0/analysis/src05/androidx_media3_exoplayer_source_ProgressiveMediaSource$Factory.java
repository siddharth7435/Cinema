package androidx.media3.exoplayer.source;
public final class ProgressiveMediaSource$Factory implements androidx.media3.exoplayer.source.MediaSourceFactory {
    private int continueLoadingCheckIntervalBytes;
    private final androidx.media3.datasource.DataSource$Factory dataSourceFactory;
    private S3.C downloadExecutorSupplier;
    private androidx.media3.exoplayer.drm.DrmSessionManagerProvider drmSessionManagerProvider;
    private androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy loadErrorHandlingPolicy;
    private boolean loadOnlySelectedTracks;
    private androidx.media3.exoplayer.source.ProgressiveMediaExtractor$Factory progressiveMediaExtractorFactory;
    private androidx.media3.common.Format singleTrackFormat;
    private int singleTrackId;

    public ProgressiveMediaSource$Factory(androidx.media3.datasource.DataSource$Factory p2)
    {
        this(p2, new w0.y());
        return;
    }

    public ProgressiveMediaSource$Factory(androidx.media3.datasource.DataSource$Factory p7, androidx.media3.exoplayer.source.ProgressiveMediaExtractor$Factory p8)
    {
        this(p7, p8, new androidx.media3.exoplayer.drm.DefaultDrmSessionManagerProvider(), new androidx.media3.exoplayer.upstream.DefaultLoadErrorHandlingPolicy(), 1048576);
        return;
    }

    public ProgressiveMediaSource$Factory(androidx.media3.datasource.DataSource$Factory p1, androidx.media3.exoplayer.source.ProgressiveMediaExtractor$Factory p2, androidx.media3.exoplayer.drm.DrmSessionManagerProvider p3, androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy p4, int p5)
    {
        this.dataSourceFactory = p1;
        this.progressiveMediaExtractorFactory = p2;
        this.drmSessionManagerProvider = p3;
        this.loadErrorHandlingPolicy = p4;
        this.continueLoadingCheckIntervalBytes = p5;
        return;
    }

    public ProgressiveMediaSource$Factory(androidx.media3.datasource.DataSource$Factory p2, w0.J p3)
    {
        this(p2, new androidx.media3.exoplayer.source.n(p3));
        return;
    }

    public static synthetic androidx.media3.exoplayer.source.ProgressiveMediaExtractor a(w0.J p0, androidx.media3.exoplayer.analytics.PlayerId p1)
    {
        return androidx.media3.exoplayer.source.ProgressiveMediaSource$Factory.lambda$new$0(p0, p1);
    }

    public static synthetic androidx.media3.exoplayer.util.ReleasableExecutor b(S3.C p0, androidx.media3.common.util.Consumer p1)
    {
        return androidx.media3.exoplayer.source.ProgressiveMediaSource$Factory.lambda$setDownloadExecutor$1(p0, p1);
    }

    private static synthetic androidx.media3.exoplayer.source.ProgressiveMediaExtractor lambda$new$0(w0.J p0, androidx.media3.exoplayer.analytics.PlayerId p1)
    {
        return new androidx.media3.exoplayer.source.BundledExtractorsAdapter(p0);
    }

    private static synthetic androidx.media3.exoplayer.util.ReleasableExecutor lambda$setDownloadExecutor$1(S3.C p0, androidx.media3.common.util.Consumer p1)
    {
        return androidx.media3.exoplayer.util.ReleasableExecutor$-CC.a(((java.util.concurrent.Executor) p0.get()), p1);
    }

    public bridge synthetic androidx.media3.exoplayer.source.MediaSource createMediaSource(androidx.media3.common.MediaItem p1)
    {
        return this.createMediaSource(p1);
    }

    public androidx.media3.exoplayer.source.ProgressiveMediaSource createMediaSource(androidx.media3.common.MediaItem p14)
    {
        S3.v.checkNotNull(p14.localConfiguration);
        return new androidx.media3.exoplayer.source.ProgressiveMediaSource(p14, this.dataSourceFactory, this.progressiveMediaExtractorFactory, this.drmSessionManagerProvider.get(p14), this.loadErrorHandlingPolicy, this.continueLoadingCheckIntervalBytes, this.loadOnlySelectedTracks, this.singleTrackId, this.singleTrackFormat, this.downloadExecutorSupplier, 0);
    }

    public androidx.media3.exoplayer.source.ProgressiveMediaSource$Factory enableLazyLoadingWithSingleTrack(int p1, androidx.media3.common.Format p2)
    {
        this.singleTrackId = p1;
        this.singleTrackFormat = ((androidx.media3.common.Format) S3.v.checkNotNull(p2));
        return this;
    }

    public final synthetic androidx.media3.exoplayer.source.MediaSource$Factory experimentalParseSubtitlesDuringExtraction(boolean p1)
    {
        return androidx.media3.exoplayer.source.h.a(this, p1);
    }

    public final synthetic androidx.media3.exoplayer.source.MediaSource$Factory experimentalSetCodecsToParseWithinGopSampleDependencies(int p1)
    {
        return androidx.media3.exoplayer.source.h.b(this, p1);
    }

    public int[] getSupportedTypes()
    {
        return new int[] {4});
    }

    public final synthetic androidx.media3.exoplayer.source.MediaSource$Factory setCmcdConfigurationFactory(androidx.media3.exoplayer.upstream.CmcdConfiguration$Factory p1)
    {
        return androidx.media3.exoplayer.source.h.c(this, p1);
    }

    public androidx.media3.exoplayer.source.ProgressiveMediaSource$Factory setContinueLoadingCheckIntervalBytes(int p1)
    {
        this.continueLoadingCheckIntervalBytes = p1;
        return this;
    }

    public androidx.media3.exoplayer.source.MediaSource$Factory setDownloadExecutor(S3.C p1)
    {
        this.downloadExecutorSupplier = p1;
        return this;
    }

    public androidx.media3.exoplayer.source.ProgressiveMediaSource$Factory setDownloadExecutor(S3.C p3, androidx.media3.common.util.Consumer p4)
    {
        this.setDownloadExecutor(new androidx.media3.exoplayer.source.o(0, p3, p4));
        return this;
    }

    public bridge synthetic androidx.media3.exoplayer.source.MediaSource$Factory setDrmSessionManagerProvider(androidx.media3.exoplayer.drm.DrmSessionManagerProvider p1)
    {
        return this.setDrmSessionManagerProvider(p1);
    }

    public androidx.media3.exoplayer.source.ProgressiveMediaSource$Factory setDrmSessionManagerProvider(androidx.media3.exoplayer.drm.DrmSessionManagerProvider p2)
    {
        this.drmSessionManagerProvider = ((androidx.media3.exoplayer.drm.DrmSessionManagerProvider) S3.v.checkNotNull(p2, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior."));
        return this;
    }

    public bridge synthetic androidx.media3.exoplayer.source.MediaSource$Factory setLoadErrorHandlingPolicy(androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy p1)
    {
        return this.setLoadErrorHandlingPolicy(p1);
    }

    public androidx.media3.exoplayer.source.ProgressiveMediaSource$Factory setLoadErrorHandlingPolicy(androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy p2)
    {
        this.loadErrorHandlingPolicy = ((androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy) S3.v.checkNotNull(p2, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior."));
        return this;
    }

    public androidx.media3.exoplayer.source.ProgressiveMediaSource$Factory setLoadOnlySelectedTracks(boolean p1)
    {
        this.loadOnlySelectedTracks = p1;
        return this;
    }

    public final synthetic androidx.media3.exoplayer.source.MediaSource$Factory setSubtitleParserFactory(T0.q p1)
    {
        return androidx.media3.exoplayer.source.h.e(this, p1);
    }
}
