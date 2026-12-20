package androidx.media3.exoplayer.source.ads;
public final class AdsMediaSource extends androidx.media3.exoplayer.source.CompositeMediaSource {
    private static final androidx.media3.exoplayer.source.MediaSource$MediaPeriodId CHILD_SOURCE_MEDIA_PERIOD_ID;
    private final androidx.media3.exoplayer.source.MediaSource$Factory adMediaSourceFactory;
    private androidx.media3.exoplayer.source.ads.AdsMediaSource$AdMediaSourceHolder[][] adMediaSourceHolders;
    private androidx.media3.common.AdPlaybackState adPlaybackState;
    private final androidx.media3.datasource.DataSpec adTagDataSpec;
    private final androidx.media3.common.AdViewProvider adViewProvider;
    private final Object adsId;
    private final androidx.media3.exoplayer.source.ads.AdsLoader adsLoader;
    private androidx.media3.exoplayer.source.ads.AdsMediaSource$ComponentListener componentListener;
    final androidx.media3.common.MediaItem$DrmConfiguration contentDrmConfiguration;
    private final androidx.media3.exoplayer.source.MaskingMediaSource contentMediaSource;
    private androidx.media3.common.Timeline contentTimeline;
    private final android.os.Handler mainHandler;
    private final androidx.media3.common.Timeline$Period period;
    private android.os.Handler playerHandler;
    private final boolean useLazyContentSourcePreparation;

    static AdsMediaSource()
    {
        androidx.media3.exoplayer.source.ads.AdsMediaSource.CHILD_SOURCE_MEDIA_PERIOD_ID = new androidx.media3.exoplayer.source.MediaSource$MediaPeriodId(new Object());
        return;
    }

    public AdsMediaSource(androidx.media3.exoplayer.source.MediaSource p9, androidx.media3.datasource.DataSpec p10, Object p11, androidx.media3.exoplayer.source.MediaSource$Factory p12, androidx.media3.exoplayer.source.ads.AdsLoader p13, androidx.media3.common.AdViewProvider p14)
    {
        this(p9, p10, p11, p12, p13, p14, 1);
        return;
    }

    public AdsMediaSource(androidx.media3.exoplayer.source.MediaSource p2, androidx.media3.datasource.DataSpec p3, Object p4, androidx.media3.exoplayer.source.MediaSource$Factory p5, androidx.media3.exoplayer.source.ads.AdsLoader p6, androidx.media3.common.AdViewProvider p7, boolean p8)
    {
        this.useLazyContentSourcePreparation = p8;
        this.contentMediaSource = new androidx.media3.exoplayer.source.MaskingMediaSource(p2, p8);
        this.contentDrmConfiguration = ((androidx.media3.common.MediaItem$LocalConfiguration) S3.v.checkNotNull(p2.getMediaItem().localConfiguration)).drmConfiguration;
        this.adMediaSourceFactory = p5;
        this.adsLoader = p6;
        this.adViewProvider = p7;
        this.adTagDataSpec = p3;
        this.adsId = p4;
        this.mainHandler = new android.os.Handler(android.os.Looper.getMainLooper());
        this.period = new androidx.media3.common.Timeline$Period();
        int[] v2_8 = new androidx.media3.exoplayer.source.ads.AdsMediaSource$AdMediaSourceHolder[][0];
        this.adMediaSourceHolders = v2_8;
        p6.setSupportedContentTypes(p5.getSupportedTypes());
        return;
    }

    public static synthetic androidx.media3.exoplayer.source.MediaSourceEventListener$EventDispatcher access$000(androidx.media3.exoplayer.source.ads.AdsMediaSource p0, androidx.media3.exoplayer.source.MediaSource$MediaPeriodId p1)
    {
        return p0.createEventDispatcher(p1);
    }

    public static synthetic void access$100(androidx.media3.exoplayer.source.ads.AdsMediaSource p0, androidx.media3.common.AdPlaybackState p1)
    {
        p0.onAdPlaybackState(p1);
        return;
    }

    public static synthetic android.os.Handler access$200(androidx.media3.exoplayer.source.ads.AdsMediaSource p0)
    {
        return p0.mainHandler;
    }

    public static synthetic androidx.media3.exoplayer.source.MediaSourceEventListener$EventDispatcher access$300(androidx.media3.exoplayer.source.ads.AdsMediaSource p0, androidx.media3.exoplayer.source.MediaSource$MediaPeriodId p1)
    {
        return p0.createEventDispatcher(p1);
    }

    public static synthetic androidx.media3.exoplayer.source.ads.AdsLoader access$400(androidx.media3.exoplayer.source.ads.AdsMediaSource p0)
    {
        return p0.adsLoader;
    }

    public static synthetic void access$500(androidx.media3.exoplayer.source.ads.AdsMediaSource p0, Object p1, androidx.media3.exoplayer.source.MediaSource p2)
    {
        p0.prepareChildSource(p1, p2);
        return;
    }

    public static synthetic androidx.media3.common.Timeline$Period access$600(androidx.media3.exoplayer.source.ads.AdsMediaSource p0)
    {
        return p0.period;
    }

    public static synthetic void access$700(androidx.media3.exoplayer.source.ads.AdsMediaSource p0, Object p1)
    {
        p0.releaseChildSource(p1);
        return;
    }

    public static synthetic void b(androidx.media3.exoplayer.source.ads.AdsMediaSource p0, androidx.media3.exoplayer.source.ads.AdsMediaSource$ComponentListener p1)
    {
        p0.lambda$prepareSourceInternal$0(p1);
        return;
    }

    public static synthetic void c(androidx.media3.exoplayer.source.ads.AdsMediaSource p0, androidx.media3.common.Timeline p1)
    {
        p0.lambda$onChildSourceInfoRefreshed$2(p1);
        return;
    }

    private static int checkValidAdPlaybackStateUpdate(androidx.media3.common.AdPlaybackState p10, androidx.media3.common.AdPlaybackState p11)
    {
        int v0_3;
        int v2 = 0;
        if (p10.endsWithLivePostrollPlaceHolder() != p11.endsWithLivePostrollPlaceHolder()) {
            v0_3 = 0;
        } else {
            v0_3 = 1;
        }
        int v1_1;
        S3.v.checkState(v0_3);
        int v0_2 = (p11.adGroupCount - p10.adGroupCount);
        if (v0_2 < 0) {
            v1_1 = 0;
        } else {
            v1_1 = 1;
        }
        S3.v.checkState(v1_1);
        int v1_2 = p11.removedAdGroupCount;
        while (v1_2 < p10.adGroupCount) {
            androidx.media3.common.AdPlaybackState$AdGroup v4_1 = p10.getAdGroup(v1_2);
            if (!v4_1.isLivePostrollPlaceholder()) {
                int v6_1;
                androidx.media3.common.AdPlaybackState$AdGroup v5_1 = p11.getAdGroup(v1_2);
                if (v4_1.count > v5_1.count) {
                    v6_1 = 0;
                } else {
                    v6_1 = 1;
                }
                int v6_4;
                S3.v.checkState(v6_1);
                if (v4_1.timeUs != v5_1.timeUs) {
                    v6_4 = 0;
                } else {
                    v6_4 = 1;
                }
                S3.v.checkState(v6_4);
                int v6_5 = 0;
                while (v6_5 < v4_1.count) {
                    boolean v7_3 = v4_1.mediaItems[v6_5];
                    if (v7_3) {
                        S3.v.checkState(v7_3.equals(v5_1.mediaItems[v6_5]));
                    }
                    v6_5++;
                }
                v1_2++;
            } else {
                if (v1_2 == (p10.adGroupCount - 1)) {
                    v2 = 1;
                }
                S3.v.checkState(v2);
                return v0_2;
            }
        }
        return v0_2;
    }

    public static synthetic void d(androidx.media3.exoplayer.source.ads.AdsMediaSource p0)
    {
        p0.maybeUpdateSourceInfo();
        return;
    }

    public static synthetic void e(androidx.media3.exoplayer.source.ads.AdsMediaSource p0, androidx.media3.exoplayer.source.ads.AdsMediaSource$ComponentListener p1)
    {
        p0.lambda$releaseSourceInternal$1(p1);
        return;
    }

    private long[][] getAdDurationsUs()
    {
        long[] v0_4 = ((androidx.media3.common.AdPlaybackState) S3.v.checkNotNull(this.adPlaybackState)).endsWithLivePostrollPlaceHolder();
        int v1_3 = (this.adMediaSourceHolders.length + v0_4);
        long[][] v2 = new long[][v1_3];
        int v4 = 0;
        while(true) {
            int v5_0 = this.adMediaSourceHolders;
            if (v4 >= v5_0.length) {
                break;
            }
            int v5_3 = new long[v5_0[v4].length];
            v2[v4] = v5_3;
            int v5_4 = 0;
            while(true) {
                androidx.media3.exoplayer.source.ads.AdsMediaSource$AdMediaSourceHolder v6_2 = this.adMediaSourceHolders[v4];
                if (v5_4 >= v6_2.length) {
                    break;
                }
                long v8;
                androidx.media3.exoplayer.source.ads.AdsMediaSource$AdMediaSourceHolder v6_3 = v6_2[v5_4];
                long[] v7_1 = v2[v4];
                if (v6_3 != null) {
                    v8 = v6_3.getDurationUs();
                } else {
                    v8 = -9223372036854775807;
                }
                v7_1[v5_4] = v8;
                v5_4++;
            }
            v4++;
        }
        if (v0_4 != null) {
            long[] v0_1 = new long[0];
            v2[(v1_3 - 1)] = v0_1;
        }
        return v2;
    }

    private static androidx.media3.common.MediaItem$AdsConfiguration getAdsConfiguration(androidx.media3.common.MediaItem p0)
    {
        androidx.media3.common.MediaItem$AdsConfiguration v0_1 = p0.localConfiguration;
        if (v0_1 != null) {
            return v0_1.adsConfiguration;
        } else {
            return 0;
        }
    }

    private static androidx.media3.exoplayer.source.ads.AdsMediaSource$AdMediaSourceHolder[][] growAdMediaSourceHolderGrid(androidx.media3.exoplayer.source.ads.AdsMediaSource$AdMediaSourceHolder[][] p3, int p4)
    {
        int v0_1 = (p3.length + p4);
        androidx.media3.exoplayer.source.ads.AdsMediaSource$AdMediaSourceHolder[][] v4_1 = new androidx.media3.exoplayer.source.ads.AdsMediaSource$AdMediaSourceHolder[][v0_1];
        System.arraycopy(p3, 0, v4_1, 0, p3.length);
        int v3_1 = p3.length;
        while (v3_1 < v0_1) {
            androidx.media3.exoplayer.source.ads.AdsMediaSource$AdMediaSourceHolder[] v1_1 = new androidx.media3.exoplayer.source.ads.AdsMediaSource$AdMediaSourceHolder[0];
            v4_1[v3_1] = v1_1;
            v3_1++;
        }
        return v4_1;
    }

    private synthetic void lambda$onChildSourceInfoRefreshed$2(androidx.media3.common.Timeline p3)
    {
        A4.h v0_4;
        android.os.Handler v3_5 = this.adsLoader.handleContentTimelineChanged(this, p3);
        if ((v3_5 != null) && (this.useLazyContentSourcePreparation)) {
            v0_4 = 0;
        } else {
            v0_4 = 1;
        }
        S3.v.checkState(v0_4);
        if ((v3_5 == null) && (!this.useLazyContentSourcePreparation)) {
            ((android.os.Handler) S3.v.checkNotNull(this.playerHandler)).post(new A4.h(this, 25));
        }
        return;
    }

    private synthetic void lambda$prepareSourceInternal$0(androidx.media3.exoplayer.source.ads.AdsMediaSource$ComponentListener p7)
    {
        this.adsLoader.start(this, this.adTagDataSpec, this.adsId, this.adViewProvider, p7);
        return;
    }

    private synthetic void lambda$releaseSourceInternal$1(androidx.media3.exoplayer.source.ads.AdsMediaSource$ComponentListener p2)
    {
        this.adsLoader.stop(this, p2);
        return;
    }

    private void maybeUpdateAdMediaSources()
    {
        androidx.media3.common.AdPlaybackState v0 = this.adPlaybackState;
        if (v0 != null) {
            int v2 = 0;
            while (v2 < this.adMediaSourceHolders.length) {
                int v3_0 = 0;
                while(true) {
                    androidx.media3.exoplayer.source.ads.AdsMediaSource$AdMediaSourceHolder v4_2 = this.adMediaSourceHolders[v2];
                    if (v3_0 >= v4_2.length) {
                        break;
                    }
                    androidx.media3.exoplayer.source.ads.AdsMediaSource$AdMediaSourceHolder v4_0 = v4_2[v3_0];
                    androidx.media3.common.MediaItem v5_1 = v0.getAdGroup(v2);
                    if ((v4_0 != null) && (!v4_0.hasMediaSource())) {
                        androidx.media3.common.MediaItem v5_2 = v5_1.mediaItems;
                        if (v3_0 < v5_2.length) {
                            androidx.media3.common.MediaItem v5_3 = v5_2[v3_0];
                            if (v5_3 != null) {
                                if (this.contentDrmConfiguration != null) {
                                    v5_3 = v5_3.buildUpon().setDrmConfiguration(this.contentDrmConfiguration).build();
                                }
                                v4_0.initializeWithMediaSource(this.adMediaSourceFactory.createMediaSource(v5_3), v5_3);
                            }
                        }
                    }
                    v3_0++;
                }
                v2++;
            }
        }
        return;
    }

    private void maybeUpdateSourceInfo()
    {
        androidx.media3.common.Timeline v0 = this.contentTimeline;
        androidx.media3.exoplayer.source.ads.SinglePeriodAdTimeline v1_0 = this.adPlaybackState;
        if ((v1_0 != null) && (v0 != null)) {
            if (v1_0.adGroupCount != 0) {
                this.adPlaybackState = v1_0.withAdDurationsUs(this.getAdDurationsUs());
                this.refreshSourceInfo(new androidx.media3.exoplayer.source.ads.SinglePeriodAdTimeline(v0, this.adPlaybackState));
            } else {
                this.refreshSourceInfo(v0);
                return;
            }
        }
        return;
    }

    private void onAdPlaybackState(androidx.media3.common.AdPlaybackState p3)
    {
        androidx.media3.exoplayer.source.ads.AdsMediaSource$AdMediaSourceHolder[][] v0_0 = this.adPlaybackState;
        if (v0_0 != null) {
            androidx.media3.exoplayer.source.ads.AdsMediaSource$AdMediaSourceHolder[][] v0_3 = androidx.media3.exoplayer.source.ads.AdsMediaSource.checkValidAdPlaybackStateUpdate(v0_0, p3);
            if (v0_3 > null) {
                this.adMediaSourceHolders = androidx.media3.exoplayer.source.ads.AdsMediaSource.growAdMediaSourceHolderGrid(this.adMediaSourceHolders, v0_3);
            }
        } else {
            androidx.media3.exoplayer.source.ads.AdsMediaSource$AdMediaSourceHolder[][] v0_2 = new androidx.media3.exoplayer.source.ads.AdsMediaSource$AdMediaSourceHolder[][(p3.adGroupCount - p3.endsWithLivePostrollPlaceHolder())];
            this.adMediaSourceHolders = v0_2;
            androidx.media3.exoplayer.source.ads.AdsMediaSource$AdMediaSourceHolder[][] v1_2 = new androidx.media3.exoplayer.source.ads.AdsMediaSource$AdMediaSourceHolder[0];
            java.util.Arrays.fill(v0_2, v1_2);
        }
        this.adPlaybackState = p3;
        this.maybeUpdateAdMediaSources();
        this.maybeUpdateSourceInfo();
        return;
    }

    public boolean canUpdateMediaItem(androidx.media3.common.MediaItem p3)
    {
        if ((!java.util.Objects.equals(androidx.media3.exoplayer.source.ads.AdsMediaSource.getAdsConfiguration(this.getMediaItem()), androidx.media3.exoplayer.source.ads.AdsMediaSource.getAdsConfiguration(p3))) || (!this.contentMediaSource.canUpdateMediaItem(p3))) {
            return 0;
        } else {
            return 1;
        }
    }

    public androidx.media3.exoplayer.source.MediaPeriod createPeriod(androidx.media3.exoplayer.source.MediaSource$MediaPeriodId p6, androidx.media3.exoplayer.upstream.Allocator p7, long p8)
    {
        if ((((androidx.media3.common.AdPlaybackState) S3.v.checkNotNull(this.adPlaybackState)).adGroupCount <= 0) || (!p6.isAd())) {
            androidx.media3.exoplayer.source.ads.AdsMediaSource$AdMediaSourceHolder[] v0_1 = new androidx.media3.exoplayer.source.MaskingMediaPeriod(p6, p7, p8);
            v0_1.setMediaSource(this.contentMediaSource);
            v0_1.createPeriod(p6);
            return v0_1;
        } else {
            androidx.media3.exoplayer.source.ads.AdsMediaSource$AdMediaSourceHolder[] v0_2 = p6.adGroupIndex;
            int v1 = p6.adIndexInAdGroup;
            androidx.media3.exoplayer.source.ads.AdsMediaSource$AdMediaSourceHolder v2_0 = this.adMediaSourceHolders;
            androidx.media3.exoplayer.source.ads.AdsMediaSource$AdMediaSourceHolder[][] v3_0 = v2_0[v0_2];
            if (v3_0.length <= v1) {
                v2_0[v0_2] = ((androidx.media3.exoplayer.source.ads.AdsMediaSource$AdMediaSourceHolder[]) java.util.Arrays.copyOf(v3_0, (v1 + 1)));
            }
            androidx.media3.exoplayer.source.ads.AdsMediaSource$AdMediaSourceHolder v2_3 = this.adMediaSourceHolders[v0_2][v1];
            if (v2_3 == null) {
                v2_3 = new androidx.media3.exoplayer.source.ads.AdsMediaSource$AdMediaSourceHolder(this, p6);
                this.adMediaSourceHolders[v0_2][v1] = v2_3;
                this.maybeUpdateAdMediaSources();
            }
            return v2_3.createMediaPeriod(p6, p7, p8);
        }
    }

    public Object getAdsId()
    {
        return this.adsId;
    }

    public androidx.media3.common.MediaItem getMediaItem()
    {
        return this.contentMediaSource.getMediaItem();
    }

    public androidx.media3.exoplayer.source.MediaSource$MediaPeriodId getMediaPeriodIdForChildMediaPeriodId(androidx.media3.exoplayer.source.MediaSource$MediaPeriodId p2, androidx.media3.exoplayer.source.MediaSource$MediaPeriodId p3)
    {
        if (!p2.isAd()) {
            return p3;
        } else {
            return p2;
        }
    }

    public bridge synthetic androidx.media3.exoplayer.source.MediaSource$MediaPeriodId getMediaPeriodIdForChildMediaPeriodId(Object p1, androidx.media3.exoplayer.source.MediaSource$MediaPeriodId p2)
    {
        return this.getMediaPeriodIdForChildMediaPeriodId(((androidx.media3.exoplayer.source.MediaSource$MediaPeriodId) p1), p2);
    }

    public void onChildSourceInfoRefreshed(androidx.media3.exoplayer.source.MediaSource$MediaPeriodId p2, androidx.media3.exoplayer.source.MediaSource p3, androidx.media3.common.Timeline p4)
    {
        if (!p2.isAd()) {
            androidx.media3.exoplayer.source.ads.e v3_5 = 1;
            if (p4.getPeriodCount() != 1) {
                v3_5 = 0;
            }
            S3.v.checkArgument(v3_5);
            this.contentTimeline = p4;
            this.mainHandler.post(new androidx.media3.exoplayer.source.ads.e(2, this, p4));
            if (this.useLazyContentSourcePreparation) {
                this.maybeUpdateSourceInfo();
            }
            return;
        } else {
            ((androidx.media3.exoplayer.source.ads.AdsMediaSource$AdMediaSourceHolder) S3.v.checkNotNull(this.adMediaSourceHolders[p2.adGroupIndex][p2.adIndexInAdGroup])).handleSourceInfoRefresh(p4);
            this.maybeUpdateSourceInfo();
            return;
        }
    }

    public bridge synthetic void onChildSourceInfoRefreshed(Object p1, androidx.media3.exoplayer.source.MediaSource p2, androidx.media3.common.Timeline p3)
    {
        this.onChildSourceInfoRefreshed(((androidx.media3.exoplayer.source.MediaSource$MediaPeriodId) p1), p2, p3);
        return;
    }

    public void prepareSourceInternal(androidx.media3.datasource.TransferListener p4)
    {
        super.prepareSourceInternal(p4);
        android.os.Handler v4_3 = androidx.media3.common.util.Util.createHandlerForCurrentLooper();
        this.playerHandler = v4_3;
        androidx.media3.exoplayer.source.ads.AdsMediaSource$ComponentListener v0_1 = new androidx.media3.exoplayer.source.ads.AdsMediaSource$ComponentListener(this, v4_3);
        this.componentListener = v0_1;
        this.contentTimeline = this.contentMediaSource.getTimeline();
        this.prepareChildSource(androidx.media3.exoplayer.source.ads.AdsMediaSource.CHILD_SOURCE_MEDIA_PERIOD_ID, this.contentMediaSource);
        this.mainHandler.post(new androidx.media3.exoplayer.source.ads.c(this, v0_1, 0));
        return;
    }

    public void releasePeriod(androidx.media3.exoplayer.source.MediaPeriod p4)
    {
        int v0_0 = ((androidx.media3.exoplayer.source.MaskingMediaPeriod) p4).id;
        if (!v0_0.isAd()) {
            ((androidx.media3.exoplayer.source.MaskingMediaPeriod) p4).releasePeriod();
            return;
        } else {
            int v1_2 = ((androidx.media3.exoplayer.source.ads.AdsMediaSource$AdMediaSourceHolder) S3.v.checkNotNull(this.adMediaSourceHolders[v0_0.adGroupIndex][v0_0.adIndexInAdGroup]));
            v1_2.releaseMediaPeriod(((androidx.media3.exoplayer.source.MaskingMediaPeriod) p4));
            if (v1_2.isInactive()) {
                v1_2.release();
                this.adMediaSourceHolders[v0_0.adGroupIndex][v0_0.adIndexInAdGroup] = 0;
            }
            return;
        }
    }

    public void releaseSourceInternal()
    {
        super.releaseSourceInternal();
        androidx.media3.exoplayer.source.ads.AdsMediaSource$ComponentListener v0_2 = ((androidx.media3.exoplayer.source.ads.AdsMediaSource$ComponentListener) S3.v.checkNotNull(this.componentListener));
        this.componentListener = 0;
        this.playerHandler = 0;
        v0_2.stop();
        this.contentTimeline = 0;
        this.adPlaybackState = 0;
        android.os.Handler v1_1 = new androidx.media3.exoplayer.source.ads.AdsMediaSource$AdMediaSourceHolder[][0];
        this.adMediaSourceHolders = v1_1;
        this.mainHandler.post(new androidx.media3.exoplayer.source.ads.c(this, v0_2, 1));
        return;
    }

    public void updateMediaItem(androidx.media3.common.MediaItem p2)
    {
        this.contentMediaSource.updateMediaItem(p2);
        return;
    }
}
