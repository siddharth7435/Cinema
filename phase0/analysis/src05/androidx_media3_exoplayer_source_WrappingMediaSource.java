package androidx.media3.exoplayer.source;
public abstract class WrappingMediaSource extends androidx.media3.exoplayer.source.CompositeMediaSource {
    private static final Void CHILD_SOURCE_ID;
    protected final androidx.media3.exoplayer.source.MediaSource mediaSource;

    public WrappingMediaSource(androidx.media3.exoplayer.source.MediaSource p1)
    {
        this.mediaSource = p1;
        return;
    }

    public boolean canUpdateMediaItem(androidx.media3.common.MediaItem p2)
    {
        return this.mediaSource.canUpdateMediaItem(p2);
    }

    public androidx.media3.exoplayer.source.MediaPeriod createPeriod(androidx.media3.exoplayer.source.MediaSource$MediaPeriodId p2, androidx.media3.exoplayer.upstream.Allocator p3, long p4)
    {
        return this.mediaSource.createPeriod(p2, p3, p4);
    }

    public final void disableChildSource()
    {
        this.disableChildSource(androidx.media3.exoplayer.source.WrappingMediaSource.CHILD_SOURCE_ID);
        return;
    }

    public final void enableChildSource()
    {
        this.enableChildSource(androidx.media3.exoplayer.source.WrappingMediaSource.CHILD_SOURCE_ID);
        return;
    }

    public androidx.media3.common.Timeline getInitialTimeline()
    {
        return this.mediaSource.getInitialTimeline();
    }

    public androidx.media3.common.MediaItem getMediaItem()
    {
        return this.mediaSource.getMediaItem();
    }

    public androidx.media3.exoplayer.source.MediaSource$MediaPeriodId getMediaPeriodIdForChildMediaPeriodId(androidx.media3.exoplayer.source.MediaSource$MediaPeriodId p1)
    {
        return p1;
    }

    public bridge synthetic androidx.media3.exoplayer.source.MediaSource$MediaPeriodId getMediaPeriodIdForChildMediaPeriodId(Object p1, androidx.media3.exoplayer.source.MediaSource$MediaPeriodId p2)
    {
        return this.getMediaPeriodIdForChildMediaPeriodId(((Void) p1), p2);
    }

    public final androidx.media3.exoplayer.source.MediaSource$MediaPeriodId getMediaPeriodIdForChildMediaPeriodId(Void p1, androidx.media3.exoplayer.source.MediaSource$MediaPeriodId p2)
    {
        return this.getMediaPeriodIdForChildMediaPeriodId(p2);
    }

    public long getMediaTimeForChildMediaTime(long p1, androidx.media3.exoplayer.source.MediaSource$MediaPeriodId p3)
    {
        return p1;
    }

    public bridge synthetic long getMediaTimeForChildMediaTime(Object p1, long p2, androidx.media3.exoplayer.source.MediaSource$MediaPeriodId p4)
    {
        return this.getMediaTimeForChildMediaTime(((Void) p1), p2, p4);
    }

    public final long getMediaTimeForChildMediaTime(Void p1, long p2, androidx.media3.exoplayer.source.MediaSource$MediaPeriodId p4)
    {
        return this.getMediaTimeForChildMediaTime(p2, p4);
    }

    public int getWindowIndexForChildWindowIndex(int p1)
    {
        return p1;
    }

    public bridge synthetic int getWindowIndexForChildWindowIndex(Object p1, int p2)
    {
        return this.getWindowIndexForChildWindowIndex(((Void) p1), p2);
    }

    public final int getWindowIndexForChildWindowIndex(Void p1, int p2)
    {
        return this.getWindowIndexForChildWindowIndex(p2);
    }

    public boolean isSingleWindow()
    {
        return this.mediaSource.isSingleWindow();
    }

    public void onChildSourceInfoRefreshed(androidx.media3.common.Timeline p1)
    {
        this.refreshSourceInfo(p1);
        return;
    }

    public bridge synthetic void onChildSourceInfoRefreshed(Object p1, androidx.media3.exoplayer.source.MediaSource p2, androidx.media3.common.Timeline p3)
    {
        this.onChildSourceInfoRefreshed(((Void) p1), p2, p3);
        return;
    }

    public final void onChildSourceInfoRefreshed(Void p1, androidx.media3.exoplayer.source.MediaSource p2, androidx.media3.common.Timeline p3)
    {
        this.onChildSourceInfoRefreshed(p3);
        return;
    }

    public final void prepareChildSource()
    {
        this.prepareChildSource(androidx.media3.exoplayer.source.WrappingMediaSource.CHILD_SOURCE_ID, this.mediaSource);
        return;
    }

    public void prepareSourceInternal()
    {
        this.prepareChildSource();
        return;
    }

    public final void prepareSourceInternal(androidx.media3.datasource.TransferListener p1)
    {
        super.prepareSourceInternal(p1);
        this.prepareSourceInternal();
        return;
    }

    public final void releaseChildSource()
    {
        this.releaseChildSource(androidx.media3.exoplayer.source.WrappingMediaSource.CHILD_SOURCE_ID);
        return;
    }

    public void releasePeriod(androidx.media3.exoplayer.source.MediaPeriod p2)
    {
        this.mediaSource.releasePeriod(p2);
        return;
    }

    public void updateMediaItem(androidx.media3.common.MediaItem p2)
    {
        this.mediaSource.updateMediaItem(p2);
        return;
    }
}
