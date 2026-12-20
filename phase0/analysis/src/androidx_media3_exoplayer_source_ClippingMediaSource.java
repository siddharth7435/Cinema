package androidx.media3.exoplayer.source;
public final class ClippingMediaSource extends androidx.media3.exoplayer.source.WrappingMediaSource {
    private final boolean allowDynamicClippingUpdates;
    private final boolean allowUnseekableMedia;
    private androidx.media3.exoplayer.source.ClippingMediaSource$IllegalClippingException clippingError;
    private androidx.media3.exoplayer.source.ClippingMediaSource$ClippingTimeline clippingTimeline;
    private final boolean enableInitialDiscontinuity;
    private final long endUs;
    private final java.util.ArrayList mediaPeriods;
    private long periodEndUs;
    private long periodStartUs;
    private final boolean relativeToDefaultPosition;
    private final long startUs;
    private final androidx.media3.common.Timeline$Window window;

    private ClippingMediaSource(androidx.media3.exoplayer.source.ClippingMediaSource$Builder p3)
    {
        super(androidx.media3.exoplayer.source.ClippingMediaSource$Builder.access$100(p3));
        super.startUs = androidx.media3.exoplayer.source.ClippingMediaSource$Builder.access$200(p3);
        super.endUs = androidx.media3.exoplayer.source.ClippingMediaSource$Builder.access$300(p3);
        super.enableInitialDiscontinuity = androidx.media3.exoplayer.source.ClippingMediaSource$Builder.access$400(p3);
        super.allowDynamicClippingUpdates = androidx.media3.exoplayer.source.ClippingMediaSource$Builder.access$500(p3);
        super.relativeToDefaultPosition = androidx.media3.exoplayer.source.ClippingMediaSource$Builder.access$600(p3);
        super.allowUnseekableMedia = androidx.media3.exoplayer.source.ClippingMediaSource$Builder.access$700(p3);
        super.mediaPeriods = new java.util.ArrayList();
        super.window = new androidx.media3.common.Timeline$Window();
        return;
    }

    public synthetic ClippingMediaSource(androidx.media3.exoplayer.source.ClippingMediaSource$Builder p1, androidx.media3.exoplayer.source.ClippingMediaSource$1 p2)
    {
        this(p1);
        return;
    }

    public ClippingMediaSource(androidx.media3.exoplayer.source.MediaSource p2, long p3)
    {
        this(new androidx.media3.exoplayer.source.ClippingMediaSource$Builder(p2).setEndPositionUs(p3).setRelativeToDefaultPosition(1));
        return;
    }

    public ClippingMediaSource(androidx.media3.exoplayer.source.MediaSource p2, long p3, long p5)
    {
        this(new androidx.media3.exoplayer.source.ClippingMediaSource$Builder(p2).setStartPositionUs(p3).setEndPositionUs(p5));
        return;
    }

    public ClippingMediaSource(androidx.media3.exoplayer.source.MediaSource p2, long p3, long p5, boolean p7, boolean p8, boolean p9)
    {
        this(new androidx.media3.exoplayer.source.ClippingMediaSource$Builder(p2).setStartPositionUs(p3).setEndPositionUs(p5).setEnableInitialDiscontinuity(p7).setAllowDynamicClippingUpdates(p8).setRelativeToDefaultPosition(p9));
        return;
    }

    private void refreshClippedTimeline(androidx.media3.common.Timeline p15)
    {
        boolean v8_1;
        int v1 = 0;
        p15.getWindow(0, this.window);
        androidx.media3.exoplayer.source.ClippingMediaPeriod v4_1 = this.window.getPositionInFirstPeriodUs();
        long v6_1 = -9223372036854775808;
        if ((this.clippingTimeline != null) && ((!this.mediaPeriods.isEmpty()) && (!this.allowDynamicClippingUpdates))) {
            v8_1 = (this.periodStartUs - v4_1);
            if (this.endUs != -9223372036854775808) {
                v6_1 = (this.periodEndUs - v4_1);
            }
        } else {
            v8_1 = this.startUs;
            long v10_1 = this.endUs;
            if (this.relativeToDefaultPosition) {
                long v12_0 = this.window.getDefaultPositionUs();
                v8_1 += v12_0;
                v10_1 += v12_0;
            }
            this.periodStartUs = (v4_1 + v8_1);
            if (this.endUs != -9223372036854775808) {
                v6_1 = (v4_1 + v10_1);
            }
            this.periodEndUs = v6_1;
            androidx.media3.exoplayer.source.ClippingMediaPeriod v0_10 = this.mediaPeriods.size();
            androidx.media3.exoplayer.source.ClippingMediaSource$IllegalClippingException v2_0 = 0;
            while (v2_0 < v0_10) {
                ((androidx.media3.exoplayer.source.ClippingMediaPeriod) this.mediaPeriods.get(v2_0)).updateClipping(this.periodStartUs, this.periodEndUs);
                v2_0++;
            }
            v6_1 = v10_1;
        }
        try {
            androidx.media3.exoplayer.source.ClippingMediaSource$IllegalClippingException v2_2 = new androidx.media3.exoplayer.source.ClippingMediaSource$ClippingTimeline(p15, v8_1, v6_1, this.allowUnseekableMedia);
            this.clippingTimeline = v2_2;
            this.refreshSourceInfo(v2_2);
            return;
        } catch (androidx.media3.exoplayer.source.ClippingMediaPeriod v0_11) {
            this.clippingError = v0_11;
        }
    }

    public boolean canUpdateMediaItem(androidx.media3.common.MediaItem p3)
    {
        if ((!this.getMediaItem().clippingConfiguration.equals(p3.clippingConfiguration)) || (!this.mediaSource.canUpdateMediaItem(p3))) {
            return 0;
        } else {
            return 1;
        }
    }

    public androidx.media3.exoplayer.source.MediaPeriod createPeriod(androidx.media3.exoplayer.source.MediaSource$MediaPeriodId p8, androidx.media3.exoplayer.upstream.Allocator p9, long p10)
    {
        androidx.media3.exoplayer.source.ClippingMediaPeriod v0_1 = new androidx.media3.exoplayer.source.ClippingMediaPeriod(this.mediaSource.createPeriod(p8, p9, p10), this.enableInitialDiscontinuity, this.periodStartUs, this.periodEndUs);
        this.mediaPeriods.add(v0_1);
        return v0_1;
    }

    public void maybeThrowSourceInfoRefreshError()
    {
        androidx.media3.exoplayer.source.ClippingMediaSource$IllegalClippingException v0 = this.clippingError;
        if (v0 != null) {
            throw v0;
        } else {
            super.maybeThrowSourceInfoRefreshError();
            return;
        }
    }

    public void onChildSourceInfoRefreshed(androidx.media3.common.Timeline p2)
    {
        if (this.clippingError == null) {
            this.refreshClippedTimeline(p2);
            return;
        } else {
            return;
        }
    }

    public void releasePeriod(androidx.media3.exoplayer.source.MediaPeriod p2)
    {
        S3.v.checkState(this.mediaPeriods.remove(p2));
        this.mediaSource.releasePeriod(((androidx.media3.exoplayer.source.ClippingMediaPeriod) p2).mediaPeriod);
        if ((this.mediaPeriods.isEmpty()) && (!this.allowDynamicClippingUpdates)) {
            this.refreshClippedTimeline(((androidx.media3.exoplayer.source.ClippingMediaSource$ClippingTimeline) S3.v.checkNotNull(this.clippingTimeline)).timeline);
        }
        return;
    }

    public void releaseSourceInternal()
    {
        super.releaseSourceInternal();
        this.clippingError = 0;
        this.clippingTimeline = 0;
        return;
    }
}
