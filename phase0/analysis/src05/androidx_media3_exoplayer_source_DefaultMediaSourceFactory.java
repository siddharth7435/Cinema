package androidx.media3.exoplayer.source;
public final class DefaultMediaSourceFactory implements androidx.media3.exoplayer.source.MediaSourceFactory {
    private static final String TAG = "DMediaSourceFactory";
    private androidx.media3.common.AdViewProvider adViewProvider;
    private androidx.media3.exoplayer.source.ads.AdsLoader$Provider adsLoaderProvider;
    private androidx.media3.datasource.DataSource$Factory dataSourceFactory;
    private final androidx.media3.exoplayer.source.DefaultMediaSourceFactory$DelegateFactoryLoader delegateFactoryLoader;
    private androidx.media3.exoplayer.source.ExternalLoader externalImageLoader;
    private long liveMaxOffsetMs;
    private float liveMaxSpeed;
    private long liveMinOffsetMs;
    private float liveMinSpeed;
    private long liveTargetOffsetMs;
    private androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy loadErrorHandlingPolicy;
    private boolean loadOnlySelectedTracks;
    private boolean parseSubtitlesDuringExtraction;
    private androidx.media3.exoplayer.source.MediaSource$Factory serverSideAdInsertionMediaSourceFactory;
    private T0.q subtitleParserFactory;

    public DefaultMediaSourceFactory(android.content.Context p2)
    {
        this(new androidx.media3.datasource.DefaultDataSource$Factory(p2));
        return;
    }

    public DefaultMediaSourceFactory(android.content.Context p2, w0.J p3)
    {
        this(new androidx.media3.datasource.DefaultDataSource$Factory(p2), p3);
        return;
    }

    public DefaultMediaSourceFactory(androidx.media3.datasource.DataSource$Factory p2)
    {
        this(p2, new w0.y());
        return;
    }

    public DefaultMediaSourceFactory(androidx.media3.datasource.DataSource$Factory p3, w0.J p4)
    {
        this.dataSourceFactory = p3;
        T0.e v0_1 = new T0.e();
        this.subtitleParserFactory = v0_1;
        androidx.media3.exoplayer.source.DefaultMediaSourceFactory$DelegateFactoryLoader v1_1 = new androidx.media3.exoplayer.source.DefaultMediaSourceFactory$DelegateFactoryLoader(p4, v0_1);
        this.delegateFactoryLoader = v1_1;
        v1_1.setDataSourceFactory(p3);
        this.liveTargetOffsetMs = -9223372036854775807;
        this.liveMinOffsetMs = -9223372036854775807;
        this.liveMaxOffsetMs = -9223372036854775807;
        this.liveMinSpeed = -8388609;
        this.liveMaxSpeed = -8388609;
        this.parseSubtitlesDuringExtraction = 1;
        return;
    }

    public static synthetic w0.D[] a(androidx.media3.exoplayer.source.DefaultMediaSourceFactory p0, androidx.media3.common.Format p1)
    {
        return p0.lambda$createMediaSource$0(p1);
    }

    public static synthetic androidx.media3.exoplayer.source.MediaSource$Factory access$200(Class p0)
    {
        return androidx.media3.exoplayer.source.DefaultMediaSourceFactory.newInstance(p0);
    }

    public static synthetic androidx.media3.exoplayer.source.MediaSource$Factory access$300(Class p0, androidx.media3.datasource.DataSource$Factory p1)
    {
        return androidx.media3.exoplayer.source.DefaultMediaSourceFactory.newInstance(p0, p1);
    }

    private synthetic w0.D[] lambda$createMediaSource$0(androidx.media3.common.Format p3)
    {
        androidx.media3.exoplayer.source.DefaultMediaSourceFactory$UnknownSubtitlesExtractor v0_1;
        if (!this.subtitleParserFactory.supportsFormat(p3)) {
            v0_1 = new androidx.media3.exoplayer.source.DefaultMediaSourceFactory$UnknownSubtitlesExtractor(p3);
        } else {
            v0_1 = new T0.l(this.subtitleParserFactory.create(p3), 0);
        }
        w0.D[] v3_2 = new w0.D[1];
        v3_2[0] = v0_1;
        return v3_2;
    }

    private static androidx.media3.exoplayer.source.MediaSource maybeClipMediaSource(androidx.media3.common.MediaItem p5, androidx.media3.exoplayer.source.MediaSource p6)
    {
        boolean v0_0 = p5.clippingConfiguration;
        if ((v0_0.startPositionUs != 0) || ((v0_0.endPositionUs != -9223372036854775808) || (v0_0.relativeToDefaultPosition))) {
            return new androidx.media3.exoplayer.source.ClippingMediaSource$Builder(p6).setStartPositionUs(p5.clippingConfiguration.startPositionUs).setEndPositionUs(p5.clippingConfiguration.endPositionUs).setEnableInitialDiscontinuity((p5.clippingConfiguration.startsAtKeyFrame ^ 1)).setAllowDynamicClippingUpdates(p5.clippingConfiguration.relativeToLiveWindow).setRelativeToDefaultPosition(p5.clippingConfiguration.relativeToDefaultPosition).setAllowUnseekableMedia(p5.clippingConfiguration.allowUnseekableMedia).build();
        } else {
            return p6;
        }
    }

    private androidx.media3.exoplayer.source.MediaSource maybeWrapWithAdsMediaSource(androidx.media3.common.MediaItem p11, androidx.media3.exoplayer.source.MediaSource p12)
    {
        S3.v.checkNotNull(p11.localConfiguration);
        android.net.Uri v0_3 = p11.localConfiguration.adsConfiguration;
        if (v0_3 != null) {
            com.google.common.collect.ImmutableList v1_3 = this.adsLoaderProvider;
            androidx.media3.common.AdViewProvider v8 = this.adViewProvider;
            if ((v1_3 != null) && (v8 != null)) {
                androidx.media3.exoplayer.source.ads.AdsLoader v7 = v1_3.getAdsLoader(v0_3);
                if (v7 != null) {
                    androidx.media3.datasource.DataSpec v4_1 = new androidx.media3.datasource.DataSpec(v0_3.adTagUri);
                    com.google.common.collect.ImmutableList v1_1 = v0_3.adsId;
                    if (v1_1 == null) {
                        v1_1 = com.google.common.collect.ImmutableList.of(p11.mediaId, p11.localConfiguration.uri, v0_3.adTagUri);
                    }
                    return new androidx.media3.exoplayer.source.ads.AdsMediaSource(p12, v4_1, v1_1, this, v7, v8, 1);
                } else {
                    androidx.media3.common.util.Log.w("DMediaSourceFactory", "Playing media without ads, as no AdsLoader was provided.");
                    return p12;
                }
            } else {
                androidx.media3.common.util.Log.w("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
                return p12;
            }
        } else {
            return p12;
        }
    }

    private static androidx.media3.exoplayer.source.MediaSource$Factory newInstance(Class p2)
    {
        try {
            Class[] v1 = new Class[0];
            IllegalStateException v0_3 = new Object[0];
            return ((androidx.media3.exoplayer.source.MediaSource$Factory) p2.getConstructor(v1).newInstance(v0_3));
        } catch (Exception v2_4) {
            throw new IllegalStateException(v2_4);
        }
    }

    private static androidx.media3.exoplayer.source.MediaSource$Factory newInstance(Class p4, androidx.media3.datasource.DataSource$Factory p5)
    {
        try {
            Class[] v2 = new Class[1];
            v2[0] = androidx.media3.datasource.DataSource$Factory;
            Exception v4_4 = p4.getConstructor(v2);
            Object[] v1_1 = new Object[1];
            v1_1[0] = p5;
            return ((androidx.media3.exoplayer.source.MediaSource$Factory) v4_4.newInstance(v1_1));
        } catch (Exception v4_3) {
            throw new IllegalStateException(v4_3);
        }
    }

    public androidx.media3.exoplayer.source.DefaultMediaSourceFactory clearLocalAdInsertionComponents()
    {
        this.adsLoaderProvider = 0;
        this.adViewProvider = 0;
        return this;
    }

    public androidx.media3.exoplayer.source.MediaSource createMediaSource(androidx.media3.common.MediaItem p11)
    {
        S3.v.checkNotNull(p11.localConfiguration);
        int v0_21 = p11.localConfiguration.uri.getScheme();
        if ((v0_21 == 0) || (!v0_21.equals("ssai"))) {
            if (!java.util.Objects.equals(p11.localConfiguration.mimeType, "application/x-image-uri")) {
                int v0_8 = p11.localConfiguration;
                int v0_11 = androidx.media3.common.util.Util.inferContentTypeForUriAndMimeType(v0_8.uri, v0_8.mimeType);
                if (p11.localConfiguration.imageDurationMs != -9223372036854775807) {
                    this.delegateFactoryLoader.setJpegExtractorFlags(1);
                    androidx.media3.exoplayer.source.DefaultMediaSourceFactory$DelegateFactoryLoader.access$100(this.delegateFactoryLoader, 1);
                }
                try {
                    int v0_18 = this.delegateFactoryLoader.getMediaSourceFactory(v0_11);
                    com.google.common.collect.ImmutableList v1_12 = p11.liveConfiguration.buildUpon();
                } catch (androidx.media3.exoplayer.source.MediaSource v11_4) {
                    throw new IllegalStateException(v11_4);
                }
                if (p11.liveConfiguration.targetOffsetMs == -9223372036854775807) {
                    v1_12.setTargetOffsetMs(this.liveTargetOffsetMs);
                }
                if (p11.liveConfiguration.minPlaybackSpeed == -8388609) {
                    v1_12.setMinPlaybackSpeed(this.liveMinSpeed);
                }
                if (p11.liveConfiguration.maxPlaybackSpeed == -8388609) {
                    v1_12.setMaxPlaybackSpeed(this.liveMaxSpeed);
                }
                if (p11.liveConfiguration.minOffsetMs == -9223372036854775807) {
                    v1_12.setMinOffsetMs(this.liveMinOffsetMs);
                }
                if (p11.liveConfiguration.maxOffsetMs == -9223372036854775807) {
                    v1_12.setMaxOffsetMs(this.liveMaxOffsetMs);
                }
                com.google.common.collect.ImmutableList v1_14 = v1_12.build();
                if (!v1_14.equals(p11.liveConfiguration)) {
                    p11 = p11.buildUpon().setLiveConfiguration(v1_14).build();
                }
                int v0_3 = v0_18.createMediaSource(p11);
                com.google.common.collect.ImmutableList v1_18 = ((androidx.media3.common.MediaItem$LocalConfiguration) androidx.media3.common.util.Util.castNonNull(p11.localConfiguration)).subtitleConfigurations;
                if (!v1_18.isEmpty()) {
                    androidx.media3.exoplayer.source.MediaSource[] v2_1 = new androidx.media3.exoplayer.source.MediaSource[(v1_18.size() + 1)];
                    v2_1[0] = v0_3;
                    int v0_1 = 0;
                    while (v0_1 < v1_18.size()) {
                        if (!this.parseSubtitlesDuringExtraction) {
                            androidx.media3.exoplayer.source.ProgressiveMediaSource v6_3 = new androidx.media3.exoplayer.source.SingleSampleMediaSource$Factory(this.dataSourceFactory);
                            int v7_1 = this.loadErrorHandlingPolicy;
                            if (v7_1 != 0) {
                                v6_3.setLoadErrorHandlingPolicy(v7_1);
                            }
                            v2_1[(v0_1 + 1)] = v6_3.createMediaSource(((androidx.media3.common.MediaItem$SubtitleConfiguration) v1_18.get(v0_1)), -9223372036854775807);
                        } else {
                            androidx.media3.exoplayer.source.ProgressiveMediaSource v6_13 = new androidx.media3.common.Format$Builder().setSampleMimeType(((androidx.media3.common.MediaItem$SubtitleConfiguration) v1_18.get(v0_1)).mimeType).setLanguage(((androidx.media3.common.MediaItem$SubtitleConfiguration) v1_18.get(v0_1)).language).setSelectionFlags(((androidx.media3.common.MediaItem$SubtitleConfiguration) v1_18.get(v0_1)).selectionFlags).setRoleFlags(((androidx.media3.common.MediaItem$SubtitleConfiguration) v1_18.get(v0_1)).roleFlags).setLabel(((androidx.media3.common.MediaItem$SubtitleConfiguration) v1_18.get(v0_1)).label).setId(((androidx.media3.common.MediaItem$SubtitleConfiguration) v1_18.get(v0_1)).id).build();
                            androidx.media3.common.MediaItem v8_3 = new androidx.media3.exoplayer.source.ProgressiveMediaSource$Factory(this.dataSourceFactory, new androidx.media3.exoplayer.source.c(this, v6_13));
                            if (this.subtitleParserFactory.supportsFormat(v6_13)) {
                                v6_13 = v6_13.buildUpon().setSampleMimeType("application/x-media3-cues").setCodecs(v6_13.sampleMimeType).setCueReplacementBehavior(this.subtitleParserFactory.getCueReplacementBehavior(v6_13)).build();
                            }
                            androidx.media3.exoplayer.source.ProgressiveMediaSource v6_17 = v8_3.enableLazyLoadingWithSingleTrack(0, v6_13).setLoadOnlySelectedTracks(this.loadOnlySelectedTracks);
                            int v7_29 = this.loadErrorHandlingPolicy;
                            if (v7_29 != 0) {
                                v6_17.setLoadErrorHandlingPolicy(v7_29);
                            }
                            v2_1[(v0_1 + 1)] = v6_17.createMediaSource(androidx.media3.common.MediaItem.fromUri(((androidx.media3.common.MediaItem$SubtitleConfiguration) v1_18.get(v0_1)).uri.toString()));
                        }
                        v0_1++;
                    }
                    v0_3 = new androidx.media3.exoplayer.source.MergingMediaSource(v2_1);
                }
                return this.maybeWrapWithAdsMediaSource(p11, androidx.media3.exoplayer.source.DefaultMediaSourceFactory.maybeClipMediaSource(p11, v0_3));
            } else {
                return new androidx.media3.exoplayer.source.ExternallyLoadedMediaSource$Factory(androidx.media3.common.util.Util.msToUs(p11.localConfiguration.imageDurationMs), ((androidx.media3.exoplayer.source.ExternalLoader) S3.v.checkNotNull(this.externalImageLoader))).createMediaSource(p11);
            }
        } else {
            return ((androidx.media3.exoplayer.source.MediaSource$Factory) S3.v.checkNotNull(this.serverSideAdInsertionMediaSourceFactory)).createMediaSource(p11);
        }
    }

    public androidx.media3.exoplayer.source.DefaultMediaSourceFactory experimentalParseSubtitlesDuringExtraction(boolean p2)
    {
        this.parseSubtitlesDuringExtraction = p2;
        this.delegateFactoryLoader.setParseSubtitlesDuringExtraction(p2);
        return this;
    }

    public bridge synthetic androidx.media3.exoplayer.source.MediaSource$Factory experimentalParseSubtitlesDuringExtraction(boolean p1)
    {
        return this.experimentalParseSubtitlesDuringExtraction(p1);
    }

    public androidx.media3.exoplayer.source.DefaultMediaSourceFactory experimentalSetCodecsToParseWithinGopSampleDependencies(int p2)
    {
        this.delegateFactoryLoader.setCodecsToParseWithinGopSampleDependencies(p2);
        return this;
    }

    public bridge synthetic androidx.media3.exoplayer.source.MediaSource$Factory experimentalSetCodecsToParseWithinGopSampleDependencies(int p1)
    {
        return this.experimentalSetCodecsToParseWithinGopSampleDependencies(p1);
    }

    public int[] getSupportedTypes()
    {
        return this.delegateFactoryLoader.getSupportedTypes();
    }

    public androidx.media3.exoplayer.source.DefaultMediaSourceFactory setAdViewProvider(androidx.media3.common.AdViewProvider p1)
    {
        this.adViewProvider = p1;
        return this;
    }

    public androidx.media3.exoplayer.source.DefaultMediaSourceFactory setAdsLoaderProvider(androidx.media3.exoplayer.source.ads.AdsLoader$Provider p1)
    {
        this.adsLoaderProvider = p1;
        return this;
    }

    public androidx.media3.exoplayer.source.DefaultMediaSourceFactory setCmcdConfigurationFactory(androidx.media3.exoplayer.upstream.CmcdConfiguration$Factory p2)
    {
        this.delegateFactoryLoader.setCmcdConfigurationFactory(((androidx.media3.exoplayer.upstream.CmcdConfiguration$Factory) S3.v.checkNotNull(p2)));
        return this;
    }

    public bridge synthetic androidx.media3.exoplayer.source.MediaSource$Factory setCmcdConfigurationFactory(androidx.media3.exoplayer.upstream.CmcdConfiguration$Factory p1)
    {
        return this.setCmcdConfigurationFactory(p1);
    }

    public androidx.media3.exoplayer.source.DefaultMediaSourceFactory setDataSourceFactory(androidx.media3.datasource.DataSource$Factory p2)
    {
        this.dataSourceFactory = p2;
        this.delegateFactoryLoader.setDataSourceFactory(p2);
        return this;
    }

    public androidx.media3.exoplayer.source.MediaSource$Factory setDownloadExecutor(S3.C p2)
    {
        this.delegateFactoryLoader.setDownloadExecutor(p2);
        return this;
    }

    public androidx.media3.exoplayer.source.DefaultMediaSourceFactory setDrmSessionManagerProvider(androidx.media3.exoplayer.drm.DrmSessionManagerProvider p3)
    {
        this.delegateFactoryLoader.setDrmSessionManagerProvider(((androidx.media3.exoplayer.drm.DrmSessionManagerProvider) S3.v.checkNotNull(p3, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.")));
        return this;
    }

    public bridge synthetic androidx.media3.exoplayer.source.MediaSource$Factory setDrmSessionManagerProvider(androidx.media3.exoplayer.drm.DrmSessionManagerProvider p1)
    {
        return this.setDrmSessionManagerProvider(p1);
    }

    public androidx.media3.exoplayer.source.DefaultMediaSourceFactory setExternalImageLoader(androidx.media3.exoplayer.source.ExternalLoader p1)
    {
        this.externalImageLoader = p1;
        return this;
    }

    public androidx.media3.exoplayer.source.DefaultMediaSourceFactory setLiveMaxOffsetMs(long p1)
    {
        this.liveMaxOffsetMs = p1;
        return this;
    }

    public androidx.media3.exoplayer.source.DefaultMediaSourceFactory setLiveMaxSpeed(float p1)
    {
        this.liveMaxSpeed = p1;
        return this;
    }

    public androidx.media3.exoplayer.source.DefaultMediaSourceFactory setLiveMinOffsetMs(long p1)
    {
        this.liveMinOffsetMs = p1;
        return this;
    }

    public androidx.media3.exoplayer.source.DefaultMediaSourceFactory setLiveMinSpeed(float p1)
    {
        this.liveMinSpeed = p1;
        return this;
    }

    public androidx.media3.exoplayer.source.DefaultMediaSourceFactory setLiveTargetOffsetMs(long p1)
    {
        this.liveTargetOffsetMs = p1;
        return this;
    }

    public androidx.media3.exoplayer.source.DefaultMediaSourceFactory setLoadErrorHandlingPolicy(androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy p2)
    {
        this.loadErrorHandlingPolicy = ((androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy) S3.v.checkNotNull(p2, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior."));
        this.delegateFactoryLoader.setLoadErrorHandlingPolicy(p2);
        return this;
    }

    public bridge synthetic androidx.media3.exoplayer.source.MediaSource$Factory setLoadErrorHandlingPolicy(androidx.media3.exoplayer.upstream.LoadErrorHandlingPolicy p1)
    {
        return this.setLoadErrorHandlingPolicy(p1);
    }

    public androidx.media3.exoplayer.source.DefaultMediaSourceFactory setLoadOnlySelectedTracks(boolean p2)
    {
        this.loadOnlySelectedTracks = p2;
        androidx.media3.exoplayer.source.DefaultMediaSourceFactory$DelegateFactoryLoader.access$000(this.delegateFactoryLoader, p2);
        return this;
    }

    public androidx.media3.exoplayer.source.DefaultMediaSourceFactory setLocalAdInsertionComponents(androidx.media3.exoplayer.source.ads.AdsLoader$Provider p1, androidx.media3.common.AdViewProvider p2)
    {
        this.adsLoaderProvider = ((androidx.media3.exoplayer.source.ads.AdsLoader$Provider) S3.v.checkNotNull(p1));
        this.adViewProvider = ((androidx.media3.common.AdViewProvider) S3.v.checkNotNull(p2));
        return this;
    }

    public androidx.media3.exoplayer.source.DefaultMediaSourceFactory setServerSideAdInsertionMediaSourceFactory(androidx.media3.exoplayer.source.MediaSource$Factory p1)
    {
        this.serverSideAdInsertionMediaSourceFactory = p1;
        return this;
    }

    public androidx.media3.exoplayer.source.DefaultMediaSourceFactory setSubtitleParserFactory(T0.q p2)
    {
        this.subtitleParserFactory = ((T0.q) S3.v.checkNotNull(p2));
        this.delegateFactoryLoader.setSubtitleParserFactory(p2);
        return this;
    }

    public bridge synthetic androidx.media3.exoplayer.source.MediaSource$Factory setSubtitleParserFactory(T0.q p1)
    {
        return this.setSubtitleParserFactory(p1);
    }
}
