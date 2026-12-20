package E4;
public abstract class q {
    public static flix.com.vision.api.iAPIMovieInterface a;
    public static flix.com.vision.api.iAPIMovieInterface b;
    public static flix.com.vision.api.iAPIMovieInterface c;
    public static flix.com.vision.api.iAPIMovieInterface d;
    public static flix.com.vision.api.torbox.TorboxApi e;
    public static flix.com.vision.api.offcloud.OffcloudApi f;
    public static flix.com.vision.api.IntroDbApi g;

    public static flix.com.vision.api.iAPIMovieInterface getInstanceAllDebridAPI()
    {
        if (E4.q.b == null) {
            flix.com.vision.api.iAPIMovieInterface v0_6 = new okhttp3.logging.HttpLoggingInterceptor();
            v0_6.setLevel(okhttp3.logging.HttpLoggingInterceptor$Level.BODY);
            E4.q.b = ((flix.com.vision.api.iAPIMovieInterface) new retrofit2.Retrofit$Builder().baseUrl("https://api.alldebrid.com").addConverterFactory(retrofit2.converter.gson.GsonConverterFactory.create()).addCallAdapterFactory(retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory.create()).client(new okhttp3.OkHttpClient$Builder().addInterceptor(v0_6).build()).build().create(flix.com.vision.api.iAPIMovieInterface));
        }
        return E4.q.b;
    }

    public static flix.com.vision.api.iAPIMovieInterface getInstanceDebrid()
    {
        if (E4.q.c == null) {
            flix.com.vision.api.iAPIMovieInterface v0_6 = new okhttp3.logging.HttpLoggingInterceptor();
            v0_6.setLevel(okhttp3.logging.HttpLoggingInterceptor$Level.BODY);
            E4.q.c = ((flix.com.vision.api.iAPIMovieInterface) new retrofit2.Retrofit$Builder().baseUrl("https://api.real-debrid.com").addConverterFactory(retrofit2.converter.gson.GsonConverterFactory.create()).addCallAdapterFactory(retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory.create()).client(new okhttp3.OkHttpClient$Builder().addInterceptor(v0_6).build()).build().create(flix.com.vision.api.iAPIMovieInterface));
        }
        return E4.q.c;
    }

    public static flix.com.vision.api.iAPIMovieInterface getInstanceFlix(String p2)
    {
        flix.com.vision.api.iAPIMovieInterface v2_6 = ((flix.com.vision.api.iAPIMovieInterface) new retrofit2.Retrofit$Builder().baseUrl(p2).addConverterFactory(retrofit2.converter.gson.GsonConverterFactory.create(new com.google.gson.GsonBuilder().setLenient().create())).addCallAdapterFactory(retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory.create()).client(new okhttp3.OkHttpClient$Builder().addInterceptor(new E4.p()).build()).build().create(flix.com.vision.api.iAPIMovieInterface));
        E4.q.a = v2_6;
        return v2_6;
    }

    public static flix.com.vision.api.IntroDbApi getInstanceIntroDBAPI()
    {
        if (E4.q.g == null) {
            E4.q.g = ((flix.com.vision.api.IntroDbApi) new retrofit2.Retrofit$Builder().baseUrl("https://api.introdb.app/").addConverterFactory(retrofit2.converter.gson.GsonConverterFactory.create()).addCallAdapterFactory(retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory.create()).build().create(flix.com.vision.api.IntroDbApi));
        }
        return E4.q.g;
    }

    public static flix.com.vision.api.offcloud.OffcloudApi getInstanceOffcloudAPI()
    {
        if (E4.q.f == null) {
            E4.q.f = ((flix.com.vision.api.offcloud.OffcloudApi) new retrofit2.Retrofit$Builder().baseUrl("https://offcloud.com/").addConverterFactory(retrofit2.converter.gson.GsonConverterFactory.create()).addCallAdapterFactory(retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory.create()).build().create(flix.com.vision.api.offcloud.OffcloudApi));
        }
        return E4.q.f;
    }

    public static flix.com.vision.api.iAPIMovieInterface getInstancePremiumizeAPI()
    {
        if (E4.q.b == null) {
            flix.com.vision.api.iAPIMovieInterface v0_6 = new okhttp3.logging.HttpLoggingInterceptor();
            v0_6.setLevel(okhttp3.logging.HttpLoggingInterceptor$Level.BODY);
            E4.q.b = ((flix.com.vision.api.iAPIMovieInterface) new retrofit2.Retrofit$Builder().baseUrl("https://www.premiumize.me").addConverterFactory(retrofit2.converter.gson.GsonConverterFactory.create()).addCallAdapterFactory(retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory.create()).client(new okhttp3.OkHttpClient$Builder().addInterceptor(v0_6).build()).build().create(flix.com.vision.api.iAPIMovieInterface));
        }
        return E4.q.b;
    }

    public static flix.com.vision.api.torbox.TorboxApi getInstanceTorboxAPI()
    {
        if (E4.q.e == null) {
            E4.q.e = ((flix.com.vision.api.torbox.TorboxApi) new retrofit2.Retrofit$Builder().baseUrl("https://api.torbox.app/").addConverterFactory(retrofit2.converter.gson.GsonConverterFactory.create()).addCallAdapterFactory(retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory.create()).build().create(flix.com.vision.api.torbox.TorboxApi));
        }
        return E4.q.e;
    }

    public static flix.com.vision.api.mdblist.MdbListApi getMdbListApi()
    {
        return ((flix.com.vision.api.mdblist.MdbListApi) new retrofit2.Retrofit$Builder().baseUrl("https://api.mdblist.com/").addConverterFactory(retrofit2.converter.gson.GsonConverterFactory.create()).addCallAdapterFactory(retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory.create()).build().create(flix.com.vision.api.mdblist.MdbListApi));
    }

    public static okhttp3.OkHttpClient getNewHttpClient()
    {
        okhttp3.OkHttpClient v0_1 = new okhttp3.logging.HttpLoggingInterceptor();
        v0_1.setLevel(okhttp3.logging.HttpLoggingInterceptor$Level.BODY);
        return new okhttp3.OkHttpClient$Builder().addInterceptor(v0_1).build();
    }

    public static flix.com.vision.api.iAPIMovieInterface getRequestTmdb()
    {
        if (E4.q.d == null) {
            E4.q.d = ((flix.com.vision.api.iAPIMovieInterface) new retrofit2.Retrofit$Builder().baseUrl("https://api.themoviedb.org").addConverterFactory(retrofit2.converter.gson.GsonConverterFactory.create()).addCallAdapterFactory(retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory.create()).client(E4.q.getNewHttpClient()).build().create(flix.com.vision.api.iAPIMovieInterface));
        }
        return E4.q.d;
    }

    public static flix.com.vision.api.SimklApi getSimklApi()
    {
        return ((flix.com.vision.api.SimklApi) new retrofit2.Retrofit$Builder().baseUrl("https://api.simkl.com/").addConverterFactory(retrofit2.converter.gson.GsonConverterFactory.create()).addCallAdapterFactory(retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory.create()).build().create(flix.com.vision.api.SimklApi));
    }
}
