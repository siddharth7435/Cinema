package androidx.media3.exoplayer.source;
public final class ClippingMediaSource$Builder {
    private boolean allowDynamicClippingUpdates;
    private boolean allowUnseekableMedia;
    private boolean buildCalled;
    private boolean enableInitialDiscontinuity;
    private long endPositionUs;
    private final androidx.media3.exoplayer.source.MediaSource mediaSource;
    private boolean relativeToDefaultPosition;
    private long startPositionUs;

    public ClippingMediaSource$Builder(androidx.media3.exoplayer.source.MediaSource p3)
    {
        this.mediaSource = ((androidx.media3.exoplayer.source.MediaSource) S3.v.checkNotNull(p3));
        this.enableInitialDiscontinuity = 1;
        this.endPositionUs = -9223372036854775808;
        return;
    }

    public static synthetic androidx.media3.exoplayer.source.MediaSource access$100(androidx.media3.exoplayer.source.ClippingMediaSource$Builder p0)
    {
        return p0.mediaSource;
    }

    public static synthetic long access$200(androidx.media3.exoplayer.source.ClippingMediaSource$Builder p2)
    {
        return p2.startPositionUs;
    }

    public static synthetic long access$300(androidx.media3.exoplayer.source.ClippingMediaSource$Builder p2)
    {
        return p2.endPositionUs;
    }

    public static synthetic boolean access$400(androidx.media3.exoplayer.source.ClippingMediaSource$Builder p0)
    {
        return p0.enableInitialDiscontinuity;
    }

    public static synthetic boolean access$500(androidx.media3.exoplayer.source.ClippingMediaSource$Builder p0)
    {
        return p0.allowDynamicClippingUpdates;
    }

    public static synthetic boolean access$600(androidx.media3.exoplayer.source.ClippingMediaSource$Builder p0)
    {
        return p0.relativeToDefaultPosition;
    }

    public static synthetic boolean access$700(androidx.media3.exoplayer.source.ClippingMediaSource$Builder p0)
    {
        return p0.allowUnseekableMedia;
    }

    public androidx.media3.exoplayer.source.ClippingMediaSource build()
    {
        this.buildCalled = 1;
        return new androidx.media3.exoplayer.source.ClippingMediaSource(this, 0);
    }

    public androidx.media3.exoplayer.source.ClippingMediaSource$Builder setAllowDynamicClippingUpdates(boolean p2)
    {
        S3.v.checkState((this.buildCalled ^ 1));
        this.allowDynamicClippingUpdates = p2;
        return this;
    }

    public androidx.media3.exoplayer.source.ClippingMediaSource$Builder setAllowUnseekableMedia(boolean p2)
    {
        S3.v.checkState((this.buildCalled ^ 1));
        this.allowUnseekableMedia = p2;
        return this;
    }

    public androidx.media3.exoplayer.source.ClippingMediaSource$Builder setEnableInitialDiscontinuity(boolean p2)
    {
        S3.v.checkState((this.buildCalled ^ 1));
        this.enableInitialDiscontinuity = p2;
        return this;
    }

    public androidx.media3.exoplayer.source.ClippingMediaSource$Builder setEndPositionMs(long p1)
    {
        return this.setEndPositionUs(androidx.media3.common.util.Util.msToUs(p1));
    }

    public androidx.media3.exoplayer.source.ClippingMediaSource$Builder setEndPositionUs(long p2)
    {
        S3.v.checkState((this.buildCalled ^ 1));
        this.endPositionUs = p2;
        return this;
    }

    public androidx.media3.exoplayer.source.ClippingMediaSource$Builder setRelativeToDefaultPosition(boolean p2)
    {
        S3.v.checkState((this.buildCalled ^ 1));
        this.relativeToDefaultPosition = p2;
        return this;
    }

    public androidx.media3.exoplayer.source.ClippingMediaSource$Builder setStartPositionMs(long p1)
    {
        return this.setStartPositionUs(androidx.media3.common.util.Util.msToUs(p1));
    }

    public androidx.media3.exoplayer.source.ClippingMediaSource$Builder setStartPositionUs(long p3)
    {
        int v0_2;
        if (p3 < 0) {
            v0_2 = 0;
        } else {
            v0_2 = 1;
        }
        S3.v.checkArgument(v0_2);
        S3.v.checkState((this.buildCalled ^ 1));
        this.startPositionUs = p3;
        return this;
    }
}
