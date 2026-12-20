package M4;
public interface c {

    public abstract void onBuffering(int p0);

    public abstract void onCompletion(flix.com.vision.bvp.BetterVideoPlayer p0);

    public abstract void onError(flix.com.vision.bvp.BetterVideoPlayer p0, Exception p1);

    public abstract void onPaused(flix.com.vision.bvp.BetterVideoPlayer p0);

    public abstract void onPrepared(flix.com.vision.bvp.BetterVideoPlayer p0);

    public abstract void onPreparing();

    public abstract void onStarted(flix.com.vision.bvp.BetterVideoPlayer p0);

    public abstract void onToggleControls(boolean p0);

    public abstract void onVideoSizeChanged(int p0, int p1);

    public abstract boolean onVideoSurfaceTouched();
}
