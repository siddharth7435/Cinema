package E4;
public final class o {
    public com.uwetrottmann.trakt5.TraktV2 a;
    public final android.content.Context b;

    public o(android.content.Context p1)
    {
        this.b = p1;
        this.a();
        return;
    }

    public final void a()
    {
        if ((flix.com.vision.App.getInstance().s.getBoolean("trakt_user_logged_in", 0)) && (this.a == null)) {
            com.jakewharton.threetenabp.AndroidThreeTen.init(this.b);
            com.uwetrottmann.trakt5.TraktV2 v0_3 = new com.uwetrottmann.trakt5.TraktV2("39c944040d5f19862b77e7a66b6c419af653c1e3bf226cc691eb2abbb551730c", "86227e303a08cf769cd77dc1691477f3e24a65f890431115c71369becdfe85b6", "urn:ietf:wg:oauth:2.0:oob");
            this.a = v0_3;
            v0_3.accessToken(flix.com.vision.App.getInstance().s.getString("trakt_access_token", ""));
            this.a.refreshToken(flix.com.vision.App.getInstance().s.getString("trakt_refresh_token", ""));
        }
        return;
    }

    public io.reactivex.Completable addToCollection(flix.com.vision.models.Movie p3)
    {
        return io.reactivex.Completable.fromAction(new E4.l(this, p3, 0)).subscribeOn(io.reactivex.schedulers.Schedulers.io());
    }

    public io.reactivex.Completable addToHistory(flix.com.vision.models.Movie p3)
    {
        return io.reactivex.Completable.fromAction(new E4.l(this, p3, 3)).subscribeOn(io.reactivex.schedulers.Schedulers.io());
    }

    public io.reactivex.Completable addToWatchlist(flix.com.vision.models.Movie p3)
    {
        return io.reactivex.Completable.fromAction(new E4.l(this, p3, 4)).subscribeOn(io.reactivex.schedulers.Schedulers.io());
    }

    public io.reactivex.Completable checkInEpisode(flix.com.vision.models.Movie p2, int p3, int p4)
    {
        return io.reactivex.Completable.fromAction(new E4.m(this, p2, p3, p4)).subscribeOn(io.reactivex.schedulers.Schedulers.io());
    }

    public io.reactivex.Completable checkInMovie(flix.com.vision.models.Movie p3)
    {
        return io.reactivex.Completable.fromAction(new E4.l(this, p3, 2)).subscribeOn(io.reactivex.schedulers.Schedulers.io());
    }

    public io.reactivex.Completable removeActiveCheckin()
    {
        return io.reactivex.Completable.fromAction(new E4.n(this, 0)).onErrorComplete().subscribeOn(io.reactivex.schedulers.Schedulers.io());
    }

    public io.reactivex.Completable removeFromWatchlist(flix.com.vision.models.Movie p3)
    {
        return io.reactivex.Completable.fromAction(new E4.l(this, p3, 1)).subscribeOn(io.reactivex.schedulers.Schedulers.io());
    }

    public io.reactivex.Completable scrobble(flix.com.vision.models.Movie p8, int p9, int p10, float p11, flix.com.vision.api.TraktAPI$ScrobbleState p12)
    {
        return io.reactivex.Completable.fromAction(new E4.k(this, p8, p9, p10, p11, p12)).subscribeOn(io.reactivex.schedulers.Schedulers.io());
    }

    public io.reactivex.Completable syncUserHistoryWithTrakt()
    {
        return io.reactivex.Completable.fromAction(new E4.n(this, 1)).subscribeOn(io.reactivex.schedulers.Schedulers.io());
    }

    public void traktAddToWatchedHistoryEpisode(flix.com.vision.models.Movie p4, int p5, int p6)
    {
        if (flix.com.vision.App.getInstance().s.getBoolean("trakt_user_logged_in", 0)) {
            io.reactivex.Completable.fromAction(new E4.m(this, p6, p5, p4)).subscribeOn(io.reactivex.schedulers.Schedulers.io()).observeOn(io.reactivex.android.schedulers.AndroidSchedulers.mainThread()).subscribe(new C4.q(5), new B4.c(17));
            return;
        } else {
            return;
        }
    }
}
