package androidx.media3.exoplayer.source;
public abstract class CompositeMediaSource extends androidx.media3.exoplayer.source.BaseMediaSource {
    private final java.util.HashMap childSources;
    private android.os.Handler eventHandler;
    private androidx.media3.datasource.TransferListener mediaTransferListener;

    public CompositeMediaSource()
    {
        this.childSources = new java.util.HashMap();
        return;
    }

    public static synthetic void a(androidx.media3.exoplayer.source.CompositeMediaSource p0, Object p1, androidx.media3.exoplayer.source.MediaSource p2, androidx.media3.common.Timeline p3)
    {
        p0.lambda$prepareChildSource$0(p1, p2, p3);
        return;
    }

    private synthetic void lambda$prepareChildSource$0(Object p1, androidx.media3.exoplayer.source.MediaSource p2, androidx.media3.common.Timeline p3)
    {
        this.onChildSourceInfoRefreshed(p1, p2, p3);
        return;
    }

    public final void disableChildSource(Object p2)
    {
        androidx.media3.exoplayer.source.MediaSource$MediaSourceCaller v2_4 = ((androidx.media3.exoplayer.source.CompositeMediaSource$MediaSourceAndListener) S3.v.checkNotNull(((androidx.media3.exoplayer.source.CompositeMediaSource$MediaSourceAndListener) this.childSources.get(p2))));
        v2_4.mediaSource.disable(v2_4.caller);
        return;
    }

    public void disableInternal()
    {
        java.util.Iterator v0_2 = this.childSources.values().iterator();
        while (v0_2.hasNext()) {
            androidx.media3.exoplayer.source.MediaSource$MediaSourceCaller v1_1 = ((androidx.media3.exoplayer.source.CompositeMediaSource$MediaSourceAndListener) v0_2.next());
            v1_1.mediaSource.disable(v1_1.caller);
        }
        return;
    }

    public final void enableChildSource(Object p2)
    {
        androidx.media3.exoplayer.source.MediaSource$MediaSourceCaller v2_4 = ((androidx.media3.exoplayer.source.CompositeMediaSource$MediaSourceAndListener) S3.v.checkNotNull(((androidx.media3.exoplayer.source.CompositeMediaSource$MediaSourceAndListener) this.childSources.get(p2))));
        v2_4.mediaSource.enable(v2_4.caller);
        return;
    }

    public void enableInternal()
    {
        java.util.Iterator v0_2 = this.childSources.values().iterator();
        while (v0_2.hasNext()) {
            androidx.media3.exoplayer.source.MediaSource$MediaSourceCaller v1_1 = ((androidx.media3.exoplayer.source.CompositeMediaSource$MediaSourceAndListener) v0_2.next());
            v1_1.mediaSource.enable(v1_1.caller);
        }
        return;
    }

    public androidx.media3.exoplayer.source.MediaSource$MediaPeriodId getMediaPeriodIdForChildMediaPeriodId(Object p1, androidx.media3.exoplayer.source.MediaSource$MediaPeriodId p2)
    {
        return p2;
    }

    public long getMediaTimeForChildMediaTime(Object p1, long p2, androidx.media3.exoplayer.source.MediaSource$MediaPeriodId p4)
    {
        return p2;
    }

    public int getWindowIndexForChildWindowIndex(Object p1, int p2)
    {
        return p2;
    }

    public void maybeThrowSourceInfoRefreshError()
    {
        java.util.Iterator v0_2 = this.childSources.values().iterator();
        while (v0_2.hasNext()) {
            ((androidx.media3.exoplayer.source.CompositeMediaSource$MediaSourceAndListener) v0_2.next()).mediaSource.maybeThrowSourceInfoRefreshError();
        }
        return;
    }

    public abstract void onChildSourceInfoRefreshed(Object p0, androidx.media3.exoplayer.source.MediaSource p1, androidx.media3.common.Timeline p2);

    public final void prepareChildSource(Object p5, androidx.media3.exoplayer.source.MediaSource p6)
    {
        S3.v.checkArgument((this.childSources.containsKey(p5) ^ 1));
        androidx.media3.exoplayer.source.a v0_4 = new androidx.media3.exoplayer.source.a(this, p5);
        androidx.media3.exoplayer.analytics.PlayerId v1_2 = new androidx.media3.exoplayer.source.CompositeMediaSource$ForwardingEventListener(this, p5);
        this.childSources.put(p5, new androidx.media3.exoplayer.source.CompositeMediaSource$MediaSourceAndListener(p6, v0_4, v1_2));
        p6.addEventListener(((android.os.Handler) S3.v.checkNotNull(this.eventHandler)), v1_2);
        p6.addDrmEventListener(((android.os.Handler) S3.v.checkNotNull(this.eventHandler)), v1_2);
        p6.prepareSource(v0_4, this.mediaTransferListener, this.getPlayerId());
        if (!this.isEnabled()) {
            p6.disable(v0_4);
        }
        return;
    }

    public void prepareSourceInternal(androidx.media3.datasource.TransferListener p1)
    {
        this.mediaTransferListener = p1;
        this.eventHandler = androidx.media3.common.util.Util.createHandlerForCurrentLooper();
        return;
    }

    public final void releaseChildSource(Object p3)
    {
        androidx.media3.exoplayer.source.CompositeMediaSource$ForwardingEventListener v3_5 = ((androidx.media3.exoplayer.source.CompositeMediaSource$MediaSourceAndListener) S3.v.checkNotNull(((androidx.media3.exoplayer.source.CompositeMediaSource$MediaSourceAndListener) this.childSources.remove(p3))));
        v3_5.mediaSource.releaseSource(v3_5.caller);
        v3_5.mediaSource.removeEventListener(v3_5.eventListener);
        v3_5.mediaSource.removeDrmEventListener(v3_5.eventListener);
        return;
    }

    public void releaseSourceInternal()
    {
        java.util.HashMap v0_2 = this.childSources.values().iterator();
        while (v0_2.hasNext()) {
            androidx.media3.exoplayer.source.CompositeMediaSource$ForwardingEventListener v1_1 = ((androidx.media3.exoplayer.source.CompositeMediaSource$MediaSourceAndListener) v0_2.next());
            v1_1.mediaSource.releaseSource(v1_1.caller);
            v1_1.mediaSource.removeEventListener(v1_1.eventListener);
            v1_1.mediaSource.removeDrmEventListener(v1_1.eventListener);
        }
        this.childSources.clear();
        return;
    }
}
