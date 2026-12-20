package flix.com.vision.api;
public interface SimklApi {

    public abstract io.reactivex.Observable addToHistory(String p0, String p1, H4.n p2);

    public abstract io.reactivex.Observable addToList(String p0, String p1, H4.n p2);

    public abstract io.reactivex.Observable getPlayback(String p0, String p1);

    public abstract io.reactivex.Observable getSimklList(String p0, String p1, String p2);

    public abstract io.reactivex.Observable removeFromList(String p0, String p1, H4.n p2);

    public abstract io.reactivex.Observable scrobble(String p0, String p1, String p2, H4.h p3);
}
