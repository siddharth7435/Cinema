package androidx.media3.exoplayer.source;
public interface MediaPeriod implements androidx.media3.exoplayer.source.SequenceableLoader {

    public abstract boolean continueLoading(androidx.media3.exoplayer.LoadingInfo p0);

    public abstract void discardBuffer(long p0, boolean p1);

    public abstract long getAdjustedSeekPositionUs(long p0, androidx.media3.exoplayer.SeekParameters p1);

    public abstract long getBufferedPositionUs();

    public abstract long getNextLoadPositionUs();

    public abstract java.util.List getStreamKeys(java.util.List p0);

    public abstract androidx.media3.exoplayer.source.TrackGroupArray getTrackGroups();

    public abstract boolean isLoading();

    public abstract void maybeThrowPrepareError();

    public abstract void prepare(androidx.media3.exoplayer.source.MediaPeriod$Callback p0, long p1);

    public abstract long readDiscontinuity();

    public abstract void reevaluateBuffer(long p0);

    public abstract long seekToUs(long p0);

    public abstract long selectTracks(androidx.media3.exoplayer.trackselection.ExoTrackSelection[] p0, boolean[] p1, androidx.media3.exoplayer.source.SampleStream[] p2, boolean[] p3, long p4);
}
