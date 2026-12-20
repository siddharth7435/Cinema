package androidx.media3.exoplayer.source;
public final class SilenceMediaSource$Factory {
    private long durationUs;
    private Object tag;

    public SilenceMediaSource$Factory()
    {
        return;
    }

    public androidx.media3.exoplayer.source.SilenceMediaSource createMediaSource()
    {
        androidx.media3.exoplayer.source.SilenceMediaSource v0_3;
        if (this.durationUs <= 0) {
            v0_3 = 0;
        } else {
            v0_3 = 1;
        }
        S3.v.checkState(v0_3);
        return new androidx.media3.exoplayer.source.SilenceMediaSource(this.durationUs, androidx.media3.exoplayer.source.SilenceMediaSource.access$000().buildUpon().setTag(this.tag).build(), 0);
    }

    public androidx.media3.exoplayer.source.SilenceMediaSource$Factory setDurationUs(long p1)
    {
        this.durationUs = p1;
        return this;
    }

    public androidx.media3.exoplayer.source.SilenceMediaSource$Factory setTag(Object p1)
    {
        this.tag = p1;
        return this;
    }
}
