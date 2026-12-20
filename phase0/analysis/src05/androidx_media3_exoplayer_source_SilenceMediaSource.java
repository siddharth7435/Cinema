package androidx.media3.exoplayer.source;
public final class SilenceMediaSource extends androidx.media3.exoplayer.source.BaseMediaSource {
    private static final int CHANNEL_COUNT = 2;
    private static final androidx.media3.common.Format FORMAT = None;
    public static final String MEDIA_ID = "SilenceMediaSource";
    private static final androidx.media3.common.MediaItem MEDIA_ITEM = None;
    private static final int PCM_ENCODING = 2;
    private static final int SAMPLE_RATE_HZ = 44100;
    private static final byte[] SILENCE_SAMPLE;
    private final long durationUs;
    private androidx.media3.common.MediaItem mediaItem;

    static SilenceMediaSource()
    {
        byte[] v0_4 = new androidx.media3.common.Format$Builder().setSampleMimeType("audio/raw").setChannelCount(2).setSampleRate(44100).setPcmEncoding(2).build();
        androidx.media3.exoplayer.source.SilenceMediaSource.FORMAT = v0_4;
        androidx.media3.exoplayer.source.SilenceMediaSource.MEDIA_ITEM = new androidx.media3.common.MediaItem$Builder().setMediaId("SilenceMediaSource").setUri(android.net.Uri.EMPTY).setMimeType(v0_4.sampleMimeType).build();
        byte[] v0_10 = new byte[(androidx.media3.common.util.Util.getPcmFrameSize(2, 2) * 1024)];
        androidx.media3.exoplayer.source.SilenceMediaSource.SILENCE_SAMPLE = v0_10;
        return;
    }

    public SilenceMediaSource(long p2)
    {
        this(p2, androidx.media3.exoplayer.source.SilenceMediaSource.MEDIA_ITEM);
        return;
    }

    private SilenceMediaSource(long p3, androidx.media3.common.MediaItem p5)
    {
        int v0_2;
        if (p3 < 0) {
            v0_2 = 0;
        } else {
            v0_2 = 1;
        }
        S3.v.checkArgument(v0_2);
        this.durationUs = p3;
        this.mediaItem = p5;
        return;
    }

    public synthetic SilenceMediaSource(long p1, androidx.media3.common.MediaItem p3, androidx.media3.exoplayer.source.SilenceMediaSource$1 p4)
    {
        this(p1, p3);
        return;
    }

    public static synthetic androidx.media3.common.MediaItem access$000()
    {
        return androidx.media3.exoplayer.source.SilenceMediaSource.MEDIA_ITEM;
    }

    public static synthetic androidx.media3.common.Format access$200()
    {
        return androidx.media3.exoplayer.source.SilenceMediaSource.FORMAT;
    }

    public static synthetic long access$300(long p0)
    {
        return androidx.media3.exoplayer.source.SilenceMediaSource.getAudioByteCount(p0);
    }

    public static synthetic long access$400(long p0)
    {
        return androidx.media3.exoplayer.source.SilenceMediaSource.getAudioPositionUs(p0);
    }

    public static synthetic byte[] access$500()
    {
        return androidx.media3.exoplayer.source.SilenceMediaSource.SILENCE_SAMPLE;
    }

    private static long getAudioByteCount(long p2)
    {
        return (((long) androidx.media3.common.util.Util.getPcmFrameSize(2, 2)) * androidx.media3.common.util.Util.durationUsToSampleCount(p2, 44100));
    }

    private static long getAudioPositionUs(long p2)
    {
        return androidx.media3.common.util.Util.sampleCountToDurationUs((p2 / ((long) androidx.media3.common.util.Util.getPcmFrameSize(2, 2))), 44100);
    }

    public boolean canUpdateMediaItem(androidx.media3.common.MediaItem p1)
    {
        return 1;
    }

    public androidx.media3.exoplayer.source.MediaPeriod createPeriod(androidx.media3.exoplayer.source.MediaSource$MediaPeriodId p1, androidx.media3.exoplayer.upstream.Allocator p2, long p3)
    {
        return new androidx.media3.exoplayer.source.SilenceMediaSource$SilenceMediaPeriod(this.durationUs);
    }

    public declared_synchronized androidx.media3.common.MediaItem getMediaItem()
    {
        return this.mediaItem;
    }

    public void maybeThrowSourceInfoRefreshError()
    {
        return;
    }

    public void prepareSourceInternal(androidx.media3.datasource.TransferListener p9)
    {
        this.refreshSourceInfo(new androidx.media3.exoplayer.source.SinglePeriodTimeline(this.durationUs, 1, 0, 0, 0, this.getMediaItem()));
        return;
    }

    public void releasePeriod(androidx.media3.exoplayer.source.MediaPeriod p1)
    {
        return;
    }

    public void releaseSourceInternal()
    {
        return;
    }

    public declared_synchronized void updateMediaItem(androidx.media3.common.MediaItem p1)
    {
        this.mediaItem = p1;
        return;
    }
}
