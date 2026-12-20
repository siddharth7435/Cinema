package flix.com.vision.api.mdblist;
public interface MdbListApi {

    public abstract io.reactivex.Observable addToCollection(String p0, G4.f p1);

    public abstract io.reactivex.Observable addToHistory(String p0, G4.f p1);

    public abstract io.reactivex.Observable addToWatchlist(String p0, G4.f p1);

    public abstract io.reactivex.Observable getHistory(String p0);

    public abstract io.reactivex.Observable getPlayback(String p0);

    public abstract io.reactivex.Observable getWatchlist(String p0);

    public abstract io.reactivex.Observable removeFromCollection(String p0, G4.f p1);

    public abstract io.reactivex.Observable removeFromWatchlist(String p0, G4.f p1);

    public abstract io.reactivex.Observable scrobble(String p0, String p1, G4.d p2);
}
