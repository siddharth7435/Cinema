package flix.com.vision.services;
public abstract class b {
    public static androidx.media3.datasource.cache.SimpleCache a;
    public static androidx.media3.exoplayer.offline.DownloadManager b;
    public static u0.b c;
    public static java.io.File d;

    public static declared_synchronized java.io.File a(android.content.Context p2)
    {
        if (flix.com.vision.services.b.d == null) {
            java.io.File v1_2 = p2.getExternalFilesDir(0);
            flix.com.vision.services.b.d = v1_2;
            if (v1_2 == null) {
                flix.com.vision.services.b.d = p2.getFilesDir();
            }
        }
        return flix.com.vision.services.b.d;
    }

    public static declared_synchronized androidx.media3.datasource.cache.Cache getCache(android.content.Context p4)
    {
        if (flix.com.vision.services.b.a == null) {
            flix.com.vision.services.b.a = new androidx.media3.datasource.cache.SimpleCache(new java.io.File(flix.com.vision.services.b.a(p4), "downloads"), new androidx.media3.datasource.cache.NoOpCacheEvictor(), flix.com.vision.services.b.getDatabaseProvider(p4));
        }
        return flix.com.vision.services.b.a;
    }

    public static declared_synchronized u0.a getDatabaseProvider(android.content.Context p2)
    {
        if (flix.com.vision.services.b.c == null) {
            flix.com.vision.services.b.c = new u0.b(p2);
        }
        return flix.com.vision.services.b.c;
    }

    public static declared_synchronized androidx.media3.exoplayer.offline.DownloadManager getDownloadManager(android.content.Context p11)
    {
        if (flix.com.vision.services.b.b == null) {
            androidx.media3.datasource.DefaultDataSource$Factory v9_1 = new androidx.media3.datasource.DefaultDataSource$Factory(p11, new androidx.media3.datasource.ResolvingDataSource$Factory(new androidx.media3.datasource.DefaultHttpDataSource$Factory().setUserAgent("Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36").setAllowCrossProtocolRedirects(1), new flix.com.vision.services.DownloadUtil$1()));
            new androidx.media3.datasource.cache.CacheDataSource$Factory().setCache(flix.com.vision.services.b.getCache(p11)).setUpstreamDataSourceFactory(v9_1).setCacheWriteDataSinkFactory(0);
            androidx.media3.exoplayer.offline.DownloadManager v5_1 = new androidx.media3.exoplayer.offline.DownloadManager(p11, flix.com.vision.services.b.getDatabaseProvider(p11), flix.com.vision.services.b.getCache(p11), v9_1, java.util.concurrent.Executors.newFixedThreadPool(6));
            flix.com.vision.services.b.b = v5_1;
            v5_1.setMaxParallelDownloads(1);
            flix.com.vision.services.b.b.addListener(new flix.com.vision.services.a(p11));
        }
        return flix.com.vision.services.b.b;
    }
}
