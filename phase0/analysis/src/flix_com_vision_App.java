package flix.com.vision;
public class App extends android.app.Application {
    public static final java.util.ArrayList A;
    public static java.util.ArrayList B;
    public static java.util.ArrayList C;
    public static final int D;
    public static String E;
    public static final java.util.HashMap F;
    public static flix.com.vision.App G;
    public static boolean H;
    public static boolean I;
    public static java.util.ArrayList J;
    public static boolean K;
    public static final java.util.ArrayList L;
    public static java.util.ArrayList M;
    public static java.util.ArrayList N;
    public static java.util.ArrayList O;
    public static boolean P;
    public boolean a;
    public boolean b;
    public String c;
    public java.util.ArrayList d;
    public java.util.ArrayList e;
    public java.util.ArrayList f;
    public java.util.ArrayList j;
    public E4.o m;
    public R4.f n;
    public android.content.SharedPreferences s;
    public com.android.volley.RequestQueue t;
    public boolean u;
    public final z4.e v;
    public final java.util.ArrayDeque w;
    public String x;
    public String y;
    public java.util.ArrayList z;

    static App()
    {
        flix.com.vision.App.A = new java.util.ArrayList();
        flix.com.vision.App.B = new java.util.ArrayList();
        flix.com.vision.App.C = new java.util.ArrayList();
        flix.com.vision.App.D = 30000;
        flix.com.vision.App.E = "";
        new java.util.HashSet();
        flix.com.vision.App.F = new java.util.HashMap();
        flix.com.vision.App.H = 0;
        flix.com.vision.App.I = 0;
        flix.com.vision.App.J = new java.util.ArrayList();
        flix.com.vision.App.K = 0;
        flix.com.vision.App.L = new java.util.ArrayList();
        new java.util.ArrayList();
        flix.com.vision.App.P = 0;
        return;
    }

    public App()
    {
        this.a = 0;
        this.b = 0;
        this.u = 1;
        this.v = new z4.e();
        this.w = new java.util.ArrayDeque();
        this.x = "http://185.112.144.240";
        this.y = "https://github.com/fvision8/fv1/releases/download/11/adult.json";
        this.z = new java.util.ArrayList();
        return;
    }

    public static void RefreshAllDebridHosts()
    {
        if (flix.com.vision.App.O == null) {
            flix.com.vision.App.O = new java.util.ArrayList();
        }
        flix.com.vision.App.getInstance().getRequestQueue().add(new j2.t(0, flix.com.vision.api.alldebrid.AllDebridCommon.b, new w0.v(9), new w0.v(10)));
        return;
    }

    public static void RefreshPremHosts(String p4, int p5)
    {
        if (flix.com.vision.App.N == null) {
            flix.com.vision.App.N = new java.util.ArrayList();
        }
        flix.com.vision.App.getInstance().getRequestQueue().add(new j2.t(p5, A.y.i("https://www.premiumize.me/api/services/list?apikey=", p4), new w0.v(7), new w0.v(8)));
        return;
    }

    public static void RefreshRDHosts(String p4, int p5)
    {
        if (flix.com.vision.App.M == null) {
            flix.com.vision.App.M = new java.util.ArrayList();
        }
        flix.com.vision.App.getInstance().getRequestQueue().add(new j2.t(p5, p4, new w0.v(11), new w0.v(12)));
        return;
    }

    public static void a(String p2, String p3)
    {
        flix.com.vision.App.L.add(new flix.com.vision.models.ReleaseInfo(p2, p3));
        return;
    }

    public static void deleteAllMagnetsAllDebrid()
    {
        E4.a.getAllMagnetAllDebrid().observeOn(io.reactivex.android.schedulers.AndroidSchedulers.mainThread()).subscribeOn(io.reactivex.schedulers.Schedulers.newThread()).subscribe(new flix.com.vision.activities.u1(29), new z4.f(0));
        return;
    }

    public static declared_synchronized void deleteMagnetsAllDebrid(String p4)
    {
        E4.a.deleteMagnetAllDebrid(p4).observeOn(io.reactivex.android.schedulers.AndroidSchedulers.mainThread()).subscribeOn(io.reactivex.schedulers.Schedulers.newThread()).subscribe(new flix.com.vision.activities.u1(27), new z4.f(0));
        return;
    }

    public static void e()
    {
        if (flix.com.vision.App.M == null) {
            flix.com.vision.App.M = new java.util.ArrayList();
        }
        if (flix.com.vision.App.M.size() <= 0) {
            java.util.Collections.addAll(flix.com.vision.App.M, flix.com.vision.App.getInstance().getResources().getStringArray(flix.com.vision.R$array.hosts));
            return;
        } else {
            return;
        }
    }

    public static void extractDominantColor(android.view.View p5)
    {
        try {
            A4.e v1_4 = new android.animation.ArgbEvaluator();
            int v2_1 = Integer.valueOf(0);
            Integer v3_1 = Integer.valueOf(2505092);
            Object[] v4_1 = new Object[2];
            v4_1[0] = v2_1;
            v4_1[1] = v3_1;
            android.animation.ValueAnimator v0_2 = android.animation.ValueAnimator.ofObject(v1_4, v4_1);
            v0_2.setDuration(2000);
            v0_2.addUpdateListener(new A4.e(p5, 11));
            v0_2.addListener(new z4.h());
            v0_2.start();
        } catch (Exception) {
        }
        return;
    }

    public static okhttp3.Response get(String p3, String p4)
    {
        try {
            return new okhttp3.OkHttpClient().newCall(new okhttp3.Request$Builder().header("Referer", p4).header("User-Agent", flix.com.vision.helpers.h.s).url(p3).build()).execute();
        } catch (Exception) {
            return 0;
        }
    }

    public static okhttp3.Response getAjax(String p4)
    {
        try {
            return new okhttp3.OkHttpClient().newCall(new okhttp3.Request$Builder().header("X-Requested-With", "XMLHttpRequest").header("User-Agent", flix.com.vision.helpers.h.s).url(p4).build()).execute();
        } catch (Exception) {
            return 0;
        }
    }

    public static declared_synchronized flix.com.vision.App getInstance()
    {
        return flix.com.vision.App.G;
    }

    public static boolean isADSupported(String p3)
    {
        java.util.Iterator v0_0 = flix.com.vision.App.O;
        if ((v0_0 != null) && (v0_0.size() >= 10)) {
            java.util.Iterator v0_3 = flix.com.vision.App.O.iterator();
            while (v0_3.hasNext()) {
                if (p3.contains(((String) v0_3.next()))) {
                    return 1;
                }
            }
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean isRdSupported(String p3)
    {
        java.util.Iterator v0_0 = flix.com.vision.App.M;
        if ((v0_0 != null) && (v0_0.size() >= 10)) {
            java.util.Iterator v0_3 = flix.com.vision.App.M.iterator();
            while (v0_3.hasNext()) {
                if (p3.contains(((String) v0_3.next()))) {
                    return 1;
                }
            }
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean isXmasPeriod()
    {
        int v0_0 = java.util.Calendar.getInstance();
        int v1_1 = v0_0.get(2);
        int v0_2 = v0_0.get(5);
        if ((v1_1 != 11) || (v0_2 < 21)) {
            if ((v1_1 != 0) || (v0_2 > 1)) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 1;
        }
    }

    public boolean addHash(String p3)
    {
        int v3_1 = h5.n.getHashFromMagnet(p3);
        if (v3_1 != 0) {
            int v3_3 = v3_1.toLowerCase();
            if (flix.com.vision.App.J == null) {
                flix.com.vision.App.J = new java.util.ArrayList();
            }
            if (!flix.com.vision.App.J.contains(v3_3)) {
                flix.com.vision.App.J.add(v3_3);
                return 1;
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public void addToRequestQueue(com.android.volley.Request p4, String p5)
    {
        if (android.text.TextUtils.isEmpty(p5)) {
            p5 = com.android.volley.VolleyLog.TAG;
        }
        p4.setTag(p5);
        p4.setRetryPolicy(new com.android.volley.DefaultRetryPolicy(flix.com.vision.App.D, 1, 1065353216));
        this.getRequestQueue().add(p4);
        return;
    }

    public void attachBaseContext(android.content.Context p2)
    {
        super.attachBaseContext(h5.m.onAttach(p2, "system"));
        return;
    }

    public final void b()
    {
        if (this.s.getBoolean("IS_RD_LOGGED_IN", 0)) {
            flix.com.vision.App.getInstance().refreshTokenRD();
            flix.com.vision.api.realdebrid.RealDebridCommon.e = 1;
            flix.com.vision.App.RefreshRDHosts("https://api.real-debrid.com/rest/1.0/hosts", 0);
        }
        if (this.s.getBoolean("PREM_LOGGED_IN", 0)) {
            flix.com.vision.api.premiumize.PremiumizeCommon.a = 1;
            android.os.Handler v0_6 = flix.com.vision.App.getInstance().s.getString("prem_apikey", 0);
            flix.com.vision.api.premiumize.PremiumizeCommon.b = v0_6;
            flix.com.vision.App.RefreshPremHosts(v0_6, 0);
        }
        if (this.s.getBoolean("ALL_DEBRID_LOGGED_IN", 0)) {
            flix.com.vision.api.alldebrid.AllDebridCommon.c = 1;
            flix.com.vision.api.alldebrid.AllDebridCommon.d = flix.com.vision.App.getInstance().s.getString("all_debrid_apikey", 0);
            flix.com.vision.App.RefreshAllDebridHosts();
        }
        if (this.s.getBoolean("torbox_logged_in", 0)) {
            L4.b.a = 1;
            L4.b.b = flix.com.vision.App.getInstance().s.getString("torbox_apikey", 0);
        }
        if (this.s.getBoolean("offcloud_logged_in", 0)) {
            I4.b.a = 1;
            I4.b.b = flix.com.vision.App.getInstance().s.getString("offcloud_apikey", 0);
        }
        if ((flix.com.vision.api.realdebrid.RealDebridCommon.e) && (!this.s.getBoolean("RD_CLEANED", 0))) {
            new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(new z4.b(this, 0), 5000);
        }
        return;
    }

    public final void c(String p4, String p5, boolean p6)
    {
        try {
            java.io.BufferedReader v0_1 = new StringBuilder();
            v0_1.append(p4);
            v0_1.append(p5);
            try {
                int v1_0 = new java.io.FileReader(new java.io.File(v0_1.toString()));
            } catch (java.io.BufferedReader v0_2) {
                v0_2.printStackTrace();
                v1_0 = 0;
            }
            java.io.BufferedReader v0_4 = new java.io.BufferedReader(v1_0);
            int v1_2 = new StringBuilder();
            try {
                String v4_1 = v0_4.readLine();
            } catch (java.io.IOException v2_0) {
                v2_0.printStackTrace();
            }
            while (v4_1 != null) {
                v1_2.append(v4_1);
                v1_2.append("\n");
                try {
                    v4_1 = v0_4.readLine();
                } catch (java.io.IOException v2_2) {
                    v2_2.printStackTrace();
                }
            }
            try {
                v0_4.close();
            } catch (String v4_2) {
                v4_2.printStackTrace();
            }
            String v4_3 = v1_2.toString();
            if (v4_3 == null) {
                return;
            } else {
                this.f(v4_3, p5, p6);
                return;
            }
        } catch (Exception) {
            return;
        }
    }

    public void cleanTorrentsRealDebrid()
    {
        E4.a.getMagnetsRealDebridAll(flix.com.vision.api.realdebrid.RealDebridCommon.c, flix.com.vision.api.realdebrid.RealDebridCommon.a, 2500).subscribeOn(io.reactivex.schedulers.Schedulers.newThread()).observeOn(io.reactivex.android.schedulers.AndroidSchedulers.mainThread()).subscribe(new z4.c(this, 0), new z4.f(0));
        return;
    }

    public final void d()
    {
        try {
            o4.D v0_6 = new java.io.File(this.getCacheDir(), "picasso-cache");
        } catch (Exception) {
            return;
        }
        if (!v0_6.exists()) {
            v0_6.mkdirs();
        }
        o4.D v0_3 = new okhttp3.OkHttpClient$Builder().cache(new okhttp3.Cache(v0_6, 104857600)).retryOnConnectionFailure(1).build();
        o4.z v1_4 = new o4.z(this);
        v1_4.downloader(new o4.x(v0_3));
        v1_4.defaultBitmapConfig(android.graphics.Bitmap$Config.RGB_565);
        o4.D.setSingletonInstance(v1_4.build());
        return;
    }

    public void deleteTorrentsRealDebrid(String p4)
    {
        E4.a.deleteMagnetRealDebrid(p4, flix.com.vision.api.realdebrid.RealDebridCommon.c, flix.com.vision.api.realdebrid.RealDebridCommon.a).subscribeOn(io.reactivex.schedulers.Schedulers.newThread()).observeOn(io.reactivex.android.schedulers.AndroidSchedulers.mainThread()).subscribe(new z4.c(this, 1), new z4.c(this, 2));
        return;
    }

    public void deleteTorrentsRealDebridNew()
    {
        E4.a.getMagnetsRealDebridAll(flix.com.vision.api.realdebrid.RealDebridCommon.c, flix.com.vision.api.realdebrid.RealDebridCommon.a, 30).subscribeOn(io.reactivex.schedulers.Schedulers.newThread()).observeOn(io.reactivex.android.schedulers.AndroidSchedulers.mainThread()).subscribe(new z4.d(this, new java.util.ArrayDeque(), 1), new z4.f(0));
        return;
    }

    public declared_synchronized void deleteTorrentsRealDebridNewNew(java.util.ArrayDeque p5)
    {
        E4.a.deleteMagnetRealDebrid(((String) p5.pop()), flix.com.vision.api.realdebrid.RealDebridCommon.c, flix.com.vision.api.realdebrid.RealDebridCommon.a).subscribeOn(io.reactivex.schedulers.Schedulers.newThread()).observeOn(io.reactivex.android.schedulers.AndroidSchedulers.mainThread()).subscribe(new flix.com.vision.activities.u1(28), new z4.d(this, p5, 0));
        return;
    }

    public boolean downloadFileAndUnzipNew(String p10, boolean p11)
    {
        try {
            String v1_8 = new StringBuilder();
            v1_8.append(this.getApplicationContext().getExternalCacheDir().getAbsolutePath());
            v1_8.append("/files/");
            String v0_4 = v1_8.toString();
            String v1_6 = new java.io.File(v0_4);
        } catch (String v1_7) {
            v1_7.printStackTrace();
            try {
                String v1_12 = ((java.net.HttpURLConnection) new java.net.URL(p10).openConnection());
            } catch (java.util.Iterator v10_4) {
                v10_4.printStackTrace();
                return 0;
            }
            if (v1_12.getResponseCode() != 200) {
                v1_12.disconnect();
                return 0;
            } else {
                java.util.Iterator v10_5;
                byte[] v3_4 = v1_12.getHeaderField("Content-Disposition");
                v1_12.getContentType();
                v1_12.getContentLength();
                if (v3_4 == null) {
                    v10_5 = p10.substring((p10.lastIndexOf("/") + 1));
                } else {
                    java.util.Iterator v10_7 = v3_4.indexOf("filename=");
                    if (v10_7 <= null) {
                        v10_5 = "";
                    } else {
                        v10_5 = A.y.d(1, (v10_7 + 10), v3_4);
                    }
                }
                byte[] v3_8 = v1_12.getInputStream();
                if (v10_5.endsWith(".zi")) {
                    v10_5 = v10_5.concat("p");
                }
                z4.i v5_13 = A.y.B(v0_4, v10_5);
                try {
                    String v6_3 = new java.io.File(v5_13);
                } catch (Exception) {
                    String v6_5 = new java.io.FileOutputStream(v5_13);
                    z4.i v5_15 = new byte[4096];
                }
                if (!v6_3.exists()) {
                } else {
                    v6_3.delete();
                }
            }
        }
        if (v1_6.exists()) {
        } else {
            v1_6.mkdir();
        }
    }

    public final void f(String p10, String p11, boolean p12)
    {
        int v0 = 0;
        try {
            if (((p12 != 0) && (p11.contains("anime"))) || ((p11.contains("anime")) && (!this.s.getBoolean("data_type10", 0)))) {
                z4.b v11_4 = new java.util.ArrayList();
                try {
                    org.json.JSONArray v2_1 = new org.json.JSONArray(p10);
                } catch (android.os.Handler v10_2) {
                    v10_2.printStackTrace();
                }
                while (v0 < v2_1.length()) {
                    android.os.Handler v10_9 = v2_1.getJSONObject(v0);
                    String v3_1 = v10_9.getString("url");
                    String v4_1 = v10_9.getString("title_with_year");
                    String v5_1 = v10_9.getString("genres");
                    String v6_1 = v10_9.getString("title");
                    String v7_1 = v10_9.getString("img_url");
                    android.os.Handler v10_10 = v10_9.getString("plot");
                    flix.com.vision.models.AnimeItem v8_2 = new flix.com.vision.models.AnimeItem();
                    v8_2.url = v3_1;
                    v8_2.title = v6_1;
                    v8_2.title_with_year = v4_1;
                    v8_2.genres = v5_1;
                    v8_2.plot = v10_10;
                    v8_2.img_url = v7_1;
                    v11_4.add(v8_2);
                    v0++;
                }
                if ((v11_4.size() > 0) && ((this.n.AddAnimeItem(v11_4)) && (p12 == 0))) {
                    A.y.x(this.s, "data_type10", 1);
                    new android.os.Handler(android.os.Looper.getMainLooper()).post(new z4.b(this, 1));
                }
            }
        } catch (Exception) {
        }
        return;
    }

    public void fetchReleaseNote()
    {
        String v0_0 = flix.com.vision.App.A;
        v0_0.clear();
        flix.com.vision.App.L.clear();
        flix.com.vision.App.a("v4.5.0r", "\u1f9e9 1. Stremio Addons Integration (NEW!)\n\u2022 \u1f680 Community Addons: Added full Stremio Addons support for Streams and Subtitles!\n\u2022 \u2601\ufe0f Cloud Sync: Added real-time FV Sync support for your installed Addons across all devices.\n\n\u1f3ac 2. Streaming & Player Upgrades\n\u2022 \u1f31f New FVSTREAM 8: Added a brand new, lightning-fast direct stream provider.\n\u2022 \u26a1 Stream Fixes: Fully restored and fixed FVSTREAM 2, FVSTREAM 6, and FVSTREAM 7.\n\u2022 \u2699\ufe0f Source Priority: Added a new setting to manage and prioritize your stream sorting preference (FVSTREAM, Addons, or Debrid).\n\u2022 \u1f3a7 Audio Tracks: Improved the default audio track selection\u2014English is now pre-selected automatically when multi-language audio is available.\n\u2022 \u23ef\ufe0f Resume Behavior: You can now configure how the player handles Playback Resume/Start Over prompts directly in Settings.\n\n\u2b07\ufe0f 3. Downloads & Offline Viewing\n\u2022 \u1f39b\ufe0f Resolution Selection: You can now choose your preferred download quality (Original, 1080p, 720p, 480p) before downloading movies/episodes.\n\u2022 \u23f8\ufe0f Pause/Resume: Fixed a bug where pausing/resuming a download was disconnected from the download engine.\n\u2022 \u1f41e 99% Bug Fixed: Resolved an issue with parallel downloads where a file would get permanently stuck at 99% and throw an error.\n\n\u1f3a8 4. UI, Navigation & TV Enhancements\n\u2022 \u1f3ae TV Filter Navigation: Fixed a long-standing Android TV bug where pressing \'Up\' on the D-Pad from the movie grid would trap your focus and prevent you from reaching the top toolbar.\n\u2022 \u1f3f7\ufe0f Redesigned Stream Badges: The stream list UI now renders beautiful, uniform provider badges for Debrid links (Real-Debrid, TorBox, etc.) and all native FVSTREAM iterations.\n\u2022 \u1f5bc\ufe0f Screensaver Expansion: The inactivity screensaver now successfully protects against screen burn-in while idling on the TV Movie Details and Links screens.\n\u2022 \u1f37f In Theaters Row:Added a new row for movies currently playing in cinemas.\n\u2022 \u1f4fa TV Layout Switch: Added a manual Layout Switch in Settings for Mobile devices and older Android boxes lacking the native Leanback library.\n\n\u1f6e0\ufe0f 5. Fixes & Under-The-Hood\n\u2022 \u1f504 App Updater: Improved the internal APK download manager for smoother updates.\n\u2022 \u1f4fa Continue Watching Fixes: fixed a bug where an entire TV show would disappear from the row after finishing a single episode.\n\u2022 \u2601\ufe0f Sync Dashboard: Improved the overall FV Sync dashboard presentation and reliability.\n\u2022 \u1f6e1\ufe0f Stability: Improved overall app stability and squashed numerous minor bugs.\n");
        v0_0.add("\u1f9e9 1. Stremio Addons Integration (NEW!)\n\u2022 \u1f680 Community Addons: Added full Stremio Addons support for Streams and Subtitles!\n\u2022 \u2601\ufe0f Cloud Sync: Added real-time FV Sync support for your installed Addons across all devices.\n\n\u1f3ac 2. Streaming & Player Upgrades\n\u2022 \u1f31f New FVSTREAM 8: Added a brand new, lightning-fast direct stream provider.\n\u2022 \u26a1 Stream Fixes: Fully restored and fixed FVSTREAM 2, FVSTREAM 6, and FVSTREAM 7.\n\u2022 \u2699\ufe0f Source Priority: Added a new setting to manage and prioritize your stream sorting preference (FVSTREAM, Addons, or Debrid).\n\u2022 \u1f3a7 Audio Tracks: Improved the default audio track selection\u2014English is now pre-selected automatically when multi-language audio is available.\n\u2022 \u23ef\ufe0f Resume Behavior: You can now configure how the player handles Playback Resume/Start Over prompts directly in Settings.\n\n\u2b07\ufe0f 3. Downloads & Offline Viewing\n\u2022 \u1f39b\ufe0f Resolution Selection: You can now choose your preferred download quality (Original, 1080p, 720p, 480p) before downloading movies/episodes.\n\u2022 \u23f8\ufe0f Pause/Resume: Fixed a bug where pausing/resuming a download was disconnected from the download engine.\n\u2022 \u1f41e 99% Bug Fixed: Resolved an issue with parallel downloads where a file would get permanently stuck at 99% and throw an error.\n\n\u1f3a8 4. UI, Navigation & TV Enhancements\n\u2022 \u1f3ae TV Filter Navigation: Fixed a long-standing Android TV bug where pressing \'Up\' on the D-Pad from the movie grid would trap your focus and prevent you from reaching the top toolbar.\n\u2022 \u1f3f7\ufe0f Redesigned Stream Badges: The stream list UI now renders beautiful, uniform provider badges for Debrid links (Real-Debrid, TorBox, etc.) and all native FVSTREAM iterations.\n\u2022 \u1f5bc\ufe0f Screensaver Expansion: The inactivity screensaver now successfully protects against screen burn-in while idling on the TV Movie Details and Links screens.\n\u2022 \u1f37f In Theaters Row:Added a new row for movies currently playing in cinemas.\n\u2022 \u1f4fa TV Layout Switch: Added a manual Layout Switch in Settings for Mobile devices and older Android boxes lacking the native Leanback library.\n\n\u1f6e0\ufe0f 5. Fixes & Under-The-Hood\n\u2022 \u1f504 App Updater: Improved the internal APK download manager for smoother updates.\n\u2022 \u1f4fa Continue Watching Fixes: fixed a bug where an entire TV show would disappear from the row after finishing a single episode.\n\u2022 \u2601\ufe0f Sync Dashboard: Improved the overall FV Sync dashboard presentation and reliability.\n\u2022 \u1f6e1\ufe0f Stability: Improved overall app stability and squashed numerous minor bugs.\n");
        flix.com.vision.App.a("v4.4.0r", "\u1f3ac 1. Streaming & Player Upgrades\n\u2022 \u1f31f New FVSTREAM 7: Added a brand new direct stream provider for reliable, high-quality links.\n\u2022 \u26a1 Stream Fixes: Fully restored and fixed FVSTREAM 5 and FVSTREAM 6 with 4K support.\n\u2022 \u1f9e0 Auto-Play Fixed: Resolved issues with the Auto-Play Best Stream feature to ensure it picks the best link flawlessly.\n\u2022 \u1f4fa Live TV Player: Improved the Live TV playback and zapping experience.\n\n\u1f3a8 2. UI, Themes & Customization\n\u2022 \u1f58c\ufe0f App Themes: Added a brand new Theme Selection feature in Settings. Customize FlixVision to match your style!\n\u2022 \u1f5bc\ufe0f Screensaver Controls: You can now adjust the Screensaver idle timer in Settings, or completely disable it.\n\u2022 \u1f4fa Classic TV Layout: By popular demand, you can now toggle back to the highly improved \'Classic\' TV layout via Settings.\n\u2022 \u1f4f1 Richer Home Screen: Added more dynamic content rows to the TV Home Screen to match the mobile experience.\n\n\u2601\ufe0f 3. Browsing & Tracking\n\u2022 \u1f50d Advanced Filtering: Upgraded the Movie and Series filter logic so you can easily browse and sort by Release Year.\n\u2022 \u2665\ufe0f Instant Tracking UI: Improved the Favorites and Watchlist buttons so their states update instantly and reliably.\n\n\u1f6e0\ufe0f 4. Fixes & Under-The-Hood\n\u2022 \u1f504 App Updater: Improved the internal APK download and update installation logic for a smoother upgrade experience.\n\u2022 \u1f6ab Screensaver Bug: Fixed an annoying issue where the screensaver would activate while reading release notes or updating the app.\n\u2022 \u1f4c2 Storage Permissions: Fixed a fatal crash on Android 11+ Smart TVs when requesting storage permissions.\n\u2022 \u1f6e1\ufe0f Core Stability: Squashed dozens of deep-level bugs including TV grid crashes, player timeout freezes, and background networking errors.\n");
        flix.com.vision.App.a("v4.3.0r", "\u1f3ac 1. Streaming & Links\n\u2022 \u1f31f New FVSTREAM 6: Added the brand new FVSTREAM 6 direct provider with lightning fast streams up to 4K resolution!\n\u2022 \u26a1 Stream Fixes: Fixed FVSTREAM 2, 3, 4, and 5 direct stream providers.\n\u2022 \u1f517 Debrid Improvements: Fixed an issue with Debrid links not coming up or showing too few results.\n\n\u2601\ufe0f 2. Cloud Sync & Tracking\n\u2022 \u1f4da Watchlist Collection: Added Watchlist collection to track your \"Want to Watch\" items.\n\u2022 \u1f504 FV Sync Improvements: General improvements and stability upgrades to the FV Sync service.\n\u2022 \u1f310 My Library: Added \"My Library\" section to the Sync web portal.\n\n\u1f3a8 3. UI/UX Modernization\n\u2022 \u1f3a6 Smart Quality Icon: The player now automatically detects and displays the precise resolution icon (SD, HD, FHD, 4K) of your active stream.\n\u2022 \u2328\ufe0f Search Keyboard: Improved the on-screen Search keyboard experience.\n\u2022 \u2b50 Movie Reviews: Added a dedicated Movie Reviews row in the movie and series detail pages.\n\u2022 \u1f384 Festive Intro Toggle: The Festive Intro Video setting is now properly displayed across all devices.\n\n\u1f6e0\ufe0f 4. Fixes & Under-The-Hood\n\u2022 \u1f3a7 Subtitle Search: Improved the subtitle search system with multi-language fallback.\n\u2022 \u1f6e1\ufe0f Stability: Fixed many underlying crashes and improved overall app stability.\n");
        flix.com.vision.App.a("v4.2.0r", "\u2b07\ufe0f 1. Offline Downloads\n\u2022 \u1f4e5 Added Offline Download: You can now download movies and episodes for offline viewing.\n\n\u1f3ac 2. Built-in Player Upgrades\n\u2022 \u2728 Revamped Player: Experience a completely new and redesigned built-in video player.\n\u2022 \u1f3a7 Subtitles Sync By Ear: Easily adjust subtitle timings by ear directly in the player.\n\u2022 \u1f9e0 Auto-Play: Improved the Auto-Play best stream feature.\n\n\u2601\ufe0f 3. Cloud Sync & Web Updates\n\u2022 \u1f504 Realtime Sync: Added Realtime Sync for your Favourites across devices.\n\u2022 \u1f310 FV Sync Website: Added email password reset and account deletion in the FV sync website.\n\n\u1f6e0\ufe0f 4. Fixes & Improvements\n\u2022 \u1f30d App Language: You can now change the App language in Settings.\n\u2022 \u26a1 Stream Fixes: Fixed FVSTREAM 4.\n\u2022 \u1f41e Continue Watching: Fixed issue where the Continue Watching Bar will not show up after restarting the App.\n\u2022 \u1f6d1 Suggested Content: Fixed issue where the suggested content bottom bar at video end will keep popping up after dismiss.\n\u2022 \u1f6e1\ufe0f Stability: Improved overall App stability and minor fixes.\n");
        flix.com.vision.App.a("v4.1.0r", "\u2601\ufe0f 1. Real-Time Cloud Sync & Tracking\n\u2022 \u1f504 Instant Cross-Device Sync: Actions like \'Mark as Watched\', \'Delete\', or progressing through a movie in the Continue Watching row now sync across all your mobile and TV devices in real-time!\n\u2022 \u1f6e0\ufe0f Leanback Sync Fix: Resolved an issue on Android TV where the Continue Watching row would randomly disappear on startup due to lightning-fast cloud syncs.\n\n\u1f3ac 2. Smart Player & Streaming Upgrades\n\u2022 \u1f9e0 Auto Play Best Stream: Added a powerful new setting that automatically evaluates language, server speed, and resolution to instantly play the absolute best stream available.\n\u2022 \u23ed\ufe0f Post-Credit Suggestions: The player now intelligently recommends similar movies and collections as soon as the end credits begin rolling.\n\u2022 \u26a1 FVSTREAM Upgrades: Fixed and upgraded multiple direct stream providers, including expanded provider versions for FVSTREAM 4 and FVSTREAM 5.\n\u2022 \u1f3a8 Subtitle Colors: You can now customize subtitle colors in Settings, and they update instantly upon returning to the player.\n\u2022 \u23f1\ufe0f Subtitle Syncing: Added long-press support to the Subtitle Sync (+ / -) tool for much faster offset adjustments.\n\u2022 \u1f41e Math Overflow Fix: Fixed a critical bug where long movies would incorrectly reset their progress to 0% due to an integer overflow during calculation.\n\n\u1f3a8 3. UI/UX Modernization\n\u2022 \u1f4fa Quick Actions: Restored the \'Delete\' button in the Android TV long-press dialog. You can also now long-press to mark as watched or add to favorites directly from the main screen.\n\u1f51e 4. Live TV & AdultZone Enhancements\n\u2022 \u1f4fa Live TV Favorites Fix: Fixed an issue where Live TV channels pinned to favorites would sometimes not correctly appear on the Favorites page.\n\u2022 \u1f504 AdultZone UI: Added a proper buffering indicator to the adult video player and improved overall content presentation.\n\u2022 \u1f441\ufe0f Privacy Fix: Fixed an issue on mobile where hiding the AdultZone menu from Settings wouldn\'t take effect properly.\n\n\u1f6e0\ufe0f 5. Under-The-Hood Stability\n\u2022 \u1f6e1\ufe0f Crash Prevention: Squashed multiple reported bugs causing delayed background crashes, raising the crash-free session rate even higher!\n");
        flix.com.vision.App.a("v4.0.0r", "\u2601\ufe0f 1. All-New Custom Cloud Sync System\n\u2022 \u1f4f1 Cross-Device Sync: Users can now create a free FlixVision account to sync their Watch History, Progress, AdultZone Data, Live TV, Favorites, and Settings across all mobile and TV devices via our custom backend.\n\u2022 \u1f4fa TV Pairing Portal: Built a brand new TV login screen with QR codes and 6-digit pairing codes. The web portal (https://total-c8612.web.app) now seamlessly links accounts to the TV.\n\u2022 \u1f44b Smart Onboarding: Added a non-intrusive \"Never Lose Your Data\" promo dialog that pops up on a user\'s first launch to introduce the feature.\n\u2022 \u2699\ufe0f Account Management: Users can now view their sync status, manually push/pull data, and use a bulletproof \"Clear Data & Logout\" feature for a fresh start.\n\n\u1f525 2. Complete SIMKL\u2122 Integration & MDBList\n\u2022 \u1f510 Secure TV Login: Fully native integration! You can now log in to SIMKL securely via Device Code (no typing passwords on TV).\n\u2022 \u23f1\ufe0f Real-Time Scrobbling: The player now talks to SIMKL in real-time (Play, Pause, Stop actions are tracked).\n\u2022 \u1f4ca My SIMKL Dashboard: Added a dedicated \"My Simkl\" screen featuring your Continue Watching, Watchlist, and History.\n\u2022 \u1f195 MDBList Integration: Full integration is finally here! You now have a dedicated MDBList dashboard featuring your Continue Watching, Watchlist, and History, plus full scrobbling support!\n\n\u1f4c8 3. Tracking Dashboard Enhancements (Trakt, SIMKL, MDBList)\n\u2022 \u2728 Long-Press Quick Actions: You can now long-press any movie/show card inside your Trakt, SIMKL, or MDBList dashboards! A new pop-up menu lets you instantly \"Mark as Watched\", or \"Add/Remove from Favorites\". This syncs directly with your cloud profiles and auto-updates the UI on the fly!\n\u2022 \u1f5bc\ufe0f Redesigned \"Continue Watching\" Row: Replaced standard posters with premium 16:9 Backdrops.\n\u2022 \u1f3f7\ufe0f Smart Badges: Added floating \"Minutes Left\" badges for paused movies, and \"Episodes Left\" badges for TV shows.\n\u2022 \u1f504 Manual Refresh & Auto-Sync: Added a new \"Refresh\" icon to the top right of all tracking dashboards to instantly pull your latest synced data. Watchlists and History are now perfectly sorted chronologically.\n\u2022 \u1f6e0\ufe0f Trakt Token Fix: Squashed the pesky \"401 Unauthorized\" bug that caused Trakt token refreshes to crash in the background. Missing TV Shows from History and Continue Watching rows have also been fixed.\n\n\u1f3ac 4. Player: Skip Intro & Smart Outros\n\u2022 \u23ed\ufe0f \"Skip Intro\" Button: Integrated the IntroDB API. When you start an episode with a known intro, a \"Skip Intro\" button will dynamically pop up on the player.\n\u2022 \u1f9e0 Smart \"Next Episode\" Prompt: The player now uses IntroDB\'s Outro/Credits timestamps. Instead of relying on a generic 2-minute timer, the \"Next Episode\" prompt triggers exactly when the credits start rolling!\n\u2022 \u1f48a Netflix-Style Player Prompts: Completely redesigned the \"Skip Intro\" and \"Next Episode\" auto-play buttons. They are now modern, pill-shaped buttons with an internal progress bar that fills up smoothly.\n\u2022 \u1f6d1 Auto-Play Cancellation Fix: Fixed a bug where hitting \"Back\" during the Next Episode prompt didn\'t actually kill the timer, causing the next episode to randomly play in the background.\n\n\u1f3a8 5. Massive TV & Mobile UI Modernization\n\u2022 \u2699\ufe0f Settings Page Overhaul: Ripped out the legacy 2021 settings UI. Replaced it with a modern, dark-themed (#050505) layout featuring floating, rounded cards, better text wrapping, and a dedicated \"TRACKING\" category to cleanly house Trakt, SIMKL, and MDBList.\n\u2022 \u1f9f9 Decluttered Side Menu: We\u2019ve cleaned up the left-hand navigation drawer! The redundant \"Movies\" and \"TV Shows\" tabs are gone. Just hit Discover (now matching the Android TV planet icon) to dynamically jump into the filter screen.\n\u2022 \u1f31f TMDB Title Logos: The TV Home Screen and Movie Details pages now automatically fetch and display beautiful, transparent Title Logos instead of plain text!\n\u2022 \u1f3f7\ufe0f New Dynamic Badges: Added \'New Season Available\' badge for TV shows, and \'Coming Soon\' / \'New Release\' badges for movies across Home, Details, and Slideshow screens!\n\u2022 \u1f3ac Animated Network Cards: Hovering over networks (like Netflix) on TV now plays a sleek animated GIF logo. (Note: Fixed a major Leanback UI bug where TV network cards were getting \"stuck\" showing GIF frames without being focused).\n\u2022 \u1f4d0 Left-Edge TV Clipping Fixed: Fixed the long-standing Leanback bug where the left edge of 16:9 cards got cut off when zoomed/focused!\n\u2022 \u1fa9f Frosted Glass Links: The Video Links page has been redesigned. Links now sit in 80% opacity dark-grey floating cards with 4dp spacing, creating a sleek \"frosted glass\" effect.\n\u2022 \u2195\ufe0f Cross-Platform Network Reordering: You can now drag-and-drop to reorder your Network lists on Mobile, which syncs perfectly with Android TV.\n\u2022 \u2728 Detail Screen Polish: Fixed the meta-info text (Year \u2022 Duration \u2022 Genre) on the Modern UI Details screen to be perfectly centered, single-line, and boldly styled to match the classic aesthetic perfectly.\n\n\u1f51e 6. Adult Zone Updates\n\u2022 \u23f1\ufe0f Minimum Video Duration Filter in AdultZone: Tired of useless 30-second clips? You can now set a minimum video length (e.g., 2, 5, 10+ mins) in Settings! Shorter videos will be automatically filtered out of your feed and search results.\n\u2022 \u2699\ufe0f Smart Settings Navigation in AdultZone: Clicking the Settings (gear) icon inside the Adult Zone now magically auto-scrolls you straight down to the Adult Zone section on the Settings page!\n\n\u1f6e0\ufe0f 7. Streaming, Scraper & Database Improvements\n\u2022 \u1f5c4\ufe0f Database Uniqueness Fix: Fixed a massive underlying SQLite bug where movies with the exact same title would overwrite each other in your local database. They now save safely using their unique IDs!\n\u2022 \u26a1 New Lightning-Fast Scraper: Added a new background API scraper (Dexter) for ultra-fast link resolution. We temporarily removed a broken stream provider that recently added aggressive anti-scraping blocks to eliminate dead network calls and speed up link loading. (Note: We are actively working on a brand new direct stream provider that will be introduced in a future beta update!)\n\u2022 \u1f9e0 Smarter Embed Handling: The scrapers now intelligently differentiate between direct HLS streams and third-party Web Embeds, routing them to the correct player.\n\u2022 \u1f3a8 Link Color Leaking: Fixed a RecyclerView bug in the Source Links list where Embed links were accidentally inheriting the orange \"Real-Debrid\" colors.\n\u2022 \u1f6e1\ufe0f Cloudflare Bypasses: Upgraded our WebViews to better handle Cloudflare Turnstile challenges\n\u2022 \u25b6\ufe0f Playback Speed Options: Added Playback Speed option to the built-in Player (0.5x   0.75x   1.0x   1.25x   1.5x   2.0x)\n\u2022 \u25b6\ufe0f ExoPlayer M3U8 Fix: Fixed an issue where the player would crash on hidden .m3u8 playlists by implementing smart MimeType sniffing.\n\u2022 \u1f50a Audio Track Visibility: Fixed an issue where the Audio Track icon on the TV player was invisible when focused.\n\u2022 \u1f3af Strict Title Matching (Movies): Movies with similar names will no longer pull in incorrect links from sequels or spin-offs, thanks to strict release-year validation.\n\u2022 \u1f6e1\ufe0f Internal Player Link Filtering: Fixed a critical bug in the internal video player\'s Resolution/HD dropdown menu. It now strictly filters out unplayable [EMBED] links and external-only links.\n\u2022 \u1f4fa Live TV Buffering Indicator: Added a proper spinning loading/buffering dialog to the Live TV Player so users know when a channel is actively connecting.\n\u2022 \u1f4fa CH+/CH- Zapping: Added ability to use UP/DOWN and CH-/CH+ key on the remote to switch tv channels.\n\u2022 \u2601\ufe0f Debrid Cloud Cleanup: Improved exit-handling on the Links screen so that TorBox and Offcloud torrent transfers are reliably cleared from your cloud storage when backing out.\n\u2022 \u2699\ufe0f Settings Crash Fixed: Resolved a fatal crash that occurred when trying to open the Settings menu on Android TV and landscape tablets.\n\u2022 \u1f504 TV Layout Auto-Restart: Switching between the \"Modern\" and \"Classic\" TV Layout in Settings now shows a countdown toast and automatically restarts the app to apply the changes seamlessly.\n\u2022 \u1f4fa TV Categories Grid Fixed: Corrected a layout bug in the TV Categories screen where the folder thumbnails were stretched and spaced too far apart.\n\u2022 \u1f4f1 Dialog Backgrounds (Mobile): Fixed an ongoing visual bug where the background gradient on popup dialogs (FVDialog) would not fill the entire screen, making the UI look broken.\n\u2022 \u1f504 API Key Persistance: Fixed issue with Torbox and some other debrid services loosing their API key after restarting the App.\n\u2022 \u1f1ee\u1f1f3 Hindi Streams: Hindi direct stream links will no longer be fetched per default. You will have to turn them on in the settings.\n\u2022 \u1f38c TV Categories: Added country flag to the TV Categories in the live tv section.");
        flix.com.vision.App.a("v3.9.0r", "\u2022 Added OffCloud debrid service for a faster and smoother steaming experience\n\u2022 Added user torrent management to OffCloud.See User Torrent from main screen when account lined\n\u2022 Added Skip Intro to the built-in Player\n\u2022 Fixed Auto-Play next Episode\n\u2022 New Trakt integration with scrobbling and more features.\n\u2022 Added a new Direct Stream Provider.\n\u2022 AImproved Live TV Section.\n\u2022 Added PiP (Picture-in-Picture) to the built-in Player. You can now minimize the player and switch to different App while watching\n\u2022 Fixed issue with Player playing in background when App in background.\n\u2022 Improved Backup & Restore functionality.You can now make multiple Backup with Timestamp\n\u2022 Fixed App crash while casting to TV.\n\u2022 Improved UI with better responsiveness\n");
        flix.com.vision.App.a("v3.8.0r", "\u2022 Fixed [FVSTREAM] direct links for Movies and TV Series\n\u2022 Improved TorBox integration\n\u2022 Added MGM+ to Streaming Service Row\n\u2022 Upgraded the built-in Player to ExoPlayer 1.11 with better support fo HDR 4k\n\u2022 [Misc] Minor performance Improvements.\n\u2022 [Misc] Introduced the new consent to support the App development\n\u2022 [Misc] Many bug fixed.\n");
        flix.com.vision.App.a("v3.7.0r", "\u2022 [Trailer Player] Fixed double exit popup when closing the Trailer\n\u2022 [Trailer Player] Fixed player state issue, improved navigation and UI.\n\u2022 Added a more detailed movie info  Page in the Movie Detail Screen. \n\u2022 Added TorBox API for faster streaming (Beta).\n\u2022 [Dynamic Home Screen] Your popular services highlighted title will now be updated in real time. We also added caching for better performance\n\u2022 Fixed most embed providers.\n\u2022 Many other minor improvements.\n");
        flix.com.vision.App.a("v3.6.3r", "\u2022 [STREAMING SERVICES] Now you will be able to also browse Movies from Popular Services. Not just TV Shows like it was in the past\n\u2022 [STREAM] Fixed the issue with [FVSTREAM1] links not coming up for Movies and Series\n\u2022 [STREAM] Fixed the issue with [FVSTREAM2] links not coming up for Movies and Series\n\u2022 [STREAM] Fixed the issue with [FVSTREAM5] links not coming up for Movies and Series\n\u2022 [AppUpdate] Finally Fixed the issue with permission when trying to Update the App internally\n\n\u2022 [AdultZone] Improved video search\n\u2022 [UI] Improved Movie title logo download and cache\n\u2022 [Misc] Minor performance Improvements.\n");
        flix.com.vision.App.a("v3.6.2r", "\u2022 [Subtitles] Fixed Subtitles download via OpenSubtitles API\n\u2022 [Subtitles] You can now change subtitle Encoding directly in the Built-In Player during playback\n\u2022 [AutoPlay Next Episode] fixed issue with Auto-Play next episode still popping when disabled in Settings.\n\u2022 [Trailer] Fixed issue with Trailer not working on some low-end Devices\n\u2022 [Embed Links] Improved mouse Navigation on Embed Links\n\u2022 [Misc] Minor performance Improvements.\n");
        flix.com.vision.App.a("v3.6.1r", "\u2022 [Subtitles] Fixed OpenSubtitles: Moved away from the web-based API integration to the legacy Rest API since OpenSubtitles is now charging to use their new REST API.\n\u2022 [App Crash] Fixed issue with the App crashing after you reorder the Popular Services row by long press. Big Thanks to Sam(sagar9711) for spotting this issue.\n\u2022 [AutoPlay Next Episode] You can now set in Settings, the amount of minutes left before the next episode prompt is shown.\n\u2022 Minor performance Improvements.\n");
        flix.com.vision.App.a("v3.6.0r", "\u2022 [Player] Introduced Audio Track Selection: You can now choose your preferred audio language if the video stream provides multiple options.\n\u2022 [Subtitles] Smart Positioning: Subtitles now support \'Gravity\' markers. They will automatically shift to the top of the screen when necessary to stay visible over movie credits or text.\n\u2022 [Subtitles] Improved subtitle import from local storage.\n\u2022 [Navigation] Fixed a critical focus issue on the Filter page where selection would get lost when moving from the filter row to the grid.\n\u2022 [Resilience] Updated the video parser to be more forgiving with malformed stream headers, preventing mid-playback crashes.\n\u2022 [Auto-Play Next Episode] Complete rewrite of the transition logic. The app now monitors real-time playback to prompt for the next episode perfectly, even after seeking.\n\u2022 [UI] Introduced a sleek, semi-transparent \'Next Episode\' card with a circular countdown and episode metadata. Added a \'Close\' button to easily skip the transition.\n\u2022 [Optimization] Balanced the internal video buffer to improve performance on low-memory FireTV and Android TV devices.\n\u2022 [DirectStream] Improved direct stream extraction logic to handle more complex link protection methods.\n\u2022 [DirectStream] Improved direct stream extraction logic to handle more complex link protection methods.\n\u2022 [AdultZone] Removed the Previous-Video navigation feature as requested by the community \n\u2022 [Backup/Restore] Complete engine overhaul: Switched from binary to JSON serialization. This makes backups smaller, faster, and compatible across different app versions.\n\u2022 [File Picker] Context-Aware Filtering: The browser now intelligently filters files based on what you are doing (shows .json for backups, .m3u for IPTV).\n\u2022 [File Picker] Smart Start Path: Now opens the \'Downloads\' folder by default, where 90% of TV users store their files.\n\u2022 [Permissions] Added support for \'All Files Access\' (Android 11+) while maintaining a robust fallback for legacy 3rd party Android boxes.\n\u2022 Many minor bug fixes and performance enhancements.");
        flix.com.vision.App.a("v3.5.1r", "\u2022 Migrated FV Player from ExoMedia to Media3 which is more powerful\n\u2022 Fixed Images not loading. Added internal cache handling for Picasso\n\u2022 Fixed issue with 4K Video causing crashes in FV Player on low-memory devices\n\u2022 Improved the rewind & fast forward feature in the FV Player. \n\u2022 Added Change Log of release history to Settings: Bottom of the Page \n\u2022 Fixed issue with TV Channel not opening on Mobile & Tablets \n\u2022 Replaced AdBlockWebview with our own Ad-blocking logic on the Standard Webview \n\u2022 Added new built-in File Picker for importing M3u8 Playlists \n\u2022 Improved in-Player Episode selection and Playback  \n\u2022 Improved App startup speed \n\u2022 Improved Filter & Cast Movies Page navigation \n\u2022 Many minor improvements \n");
        flix.com.vision.App.a("v3.4.0r", "\u2022 Major UI improvements\n\u2022 Added ability to load subtitles automatically. (turn it on in Settings\n\u2022 Fixed issue with RD links not loading sometimes\n\u2022 Fixed [FLIXVISION1]. Will also load faster now\n\u2022 AdultZone categories will now load faster\n\u2022 Links fetched after opening the Player will now be reflected in the Player link list\n\u2022 Improved in-player Episode selection and Playback\n\u2022 Fixed Trailer Playback issue\n\u2022 Improved Trailer Player. Will load faster now\n\u2022 Improved On screen search Keyboard\n\u2022 You can now turn off \'watched history\' in Settings for AdultZone\n\u2022 Improved internal and external cache calculation. Cache size will now match system calculation\n\u2022 Improved stability");
        flix.com.vision.App.a("v3.3.0r", "\u2022 Fixed issue with FVSTREAM Direct links\n\u2022 Added DIRECT STREAM category to Services for Movies/Series available with direct stream links\n\u2022 Now you can reorder Services in the main screen with long press and move (TV ONLY)\n\u2022 Added Netflix-Style Screen Saver. You can use the CENTER button on the remote to access the current Item\n\u2022 Fixed ADULTZONE issue with index navigation in built-in Player \n\u2022 Improved the Movie Trailer Player \n\u2022 Fixed issue with Embed links not loading \n\u2022 Many minor fixes and improvements \n\u2022 Improved stability and performance");
        flix.com.vision.App.a("v3.2.0r", "\u2022 Fixed issue with missing Thumbnails\n\u2022 Fixed mobile data usage issue (removed TraffMoneytizer SDK)\n\u2022 Fixed issues with subtitles download\n\u2022 Added Discovery+ to streaming services\n\u2022 Added more direct link providers for TV Shows \n\u2022 Fixed issue with Embed links not loading \n\u2022 Added new providers for Debrid links \n\u2022 Improved stability and performance");
        flix.com.vision.App.a("v3.1.2r", "\u2022 Fixed FVSTREAM Movie Server\n\u2022 Added More TV Channels\n\u2022 Added new Embed Provider\n\u2022 Many bug fixes");
        flix.com.vision.App.a("v3.1.1r", "\u2022 Fixed FVSTREAM Server\n\u2022 Added more Embed Providers\n\u2022 Improved Built-in Player\n\u2022 Many minor bugs fixed");
        flix.com.vision.App.a("v3.0.2r", "\u2022 Fixed direct links for the Anime section\n\u2022 Added ability to remove a single Item from your Watched list\n\u2022 Added ability to remove an item from \"Continue Watching\" without marking it as Watched \n\u2022 Fixed issue with App crashing on FireTV OS 5.0 at start-up\n\u2022 Improved the Ads Blocker for Embed links\n\u2022 Added Option in Settings to load Posters and Backdrop Images in higher resolution. \n\u2022 Fixed resuming and progress tracking issue when switching between VLC and the Internal Player\n\u2022 Fixed issue with year 2025 missing in the Filter Page \n\u2022 Improved On Screen Keyboard in the search Page\n\u2022 Added more customization to the Youtube Trailer Player (e.g Replay Button) \n\u2022 Added some minor UI Improvements\n\u2022 Improved stability and performance\n\u2022 Many minor Bugs fixed");
        flix.com.vision.App.a("v3.0.1r", "\u2022 Fixed issue with missing Poster and original Title Poster for some Movies/Series \n\u2022 Removed Shimmer effect in Movie Detail Page due to issue on some old devices\n\u2022 Added more resolvers for FVSTREAMS\n\u2022 Fixed AdultZone issue with wrong message about VPN being required\n\u2022 Improved stability and performance\n\u2022 Many minor Bugs fixed");
        flix.com.vision.App.a("v3.0.0r", "\u2022 Added Original Link Source Name to Debrid Direct Links\n\u2022 Fixed issue with direct links for TV Shows not being pulled up \n\u2022 Fixed [OPENSTREAM], [FILEMOON] and [DOOD] direct links \n\u2022 Fixed Moflix Provider \n\u2022 Added Title Logo Animation to Built-In Player \n\u2022 Added \"Netflix Style\" Movie Rating Animation to Built-In Player  \n\u2022 Fixed issue with Channel Logo being wrongly cropped\n\u2022 Added Shimmer Effect to Movie Detail Page Loading\n\u2022 Many UI Improvements\n\u2022 Improved Performance and Stability\n\u2022 Minor bug fixes");
        flix.com.vision.App.a("v2.9.3r", "\u2022 [ADULTZONE] Fixed issue with videos not loading and from categories and search\n\u2022 Minor bug fixes");
        flix.com.vision.App.a("v2.9.2r", "\u2022 Improved subtitles syncing in Internal Player \n\u2022 [ADULTZONE] Added Option in Settings to show bigger thumbnails for AdultZone videos\n\u2022 [ADULTZONE] You can now remove a specific item from your History\n\u2022 [ADULTZONE] You can now remove a specific item from your Favorites\n\u2022 Improved Chromecast playback and meta data support\n\u2022 Fixed issue with App crashing on FireTV when opening the TV Shows Detail Page in v2.9.1r\n\u2022 Many other bug fixes");
        flix.com.vision.App.a("v2.9.1r", "\u2022 Added a new stable multi server Embed Player [FLIXVISION 1]. Give it a try\n\u2022 [LIVE TV] You can now add TV Categories to favorite for easier access\n\u2022 [LIVE TV] Removed duplicates in TV Categories\n\u2022 [LIVE TV] You will now see progress percentage when loading Live TV Channels\n\u2022 Added more providers for Real-Debrid, AllDebrid and Premiumize\n\u2022 Fixed issue with subtitles failing to load due to missing episode title on OpenSubtitles meta data\n\u2022 Added remaining episodes count to TV Show detail page\n\u2022 Added remaining runtime to Continue Watching\n\u2022 Fixed issue with {\\an8} showing in front of Subtitle text in built-in Player\n\u2022 Added K-Drama to main menu on Mobile & Tablets\n\u2022 Added playback resume for user Torrents (internal Player only) (RD, Premiumize and AllDebrid)\n\u2022 Fixed all issues with the movie/series Filter (finally)\n\u2022 Fixed issue with App crashing when trying to Play user torrent item with Internal Player\n\u2022 Fixed issue with whole show getting marked as Watched when an episode is completed (a nasty Bug)\n\u2022 Many other minor improvements and bug fixes");
        flix.com.vision.App.a("v2.9.0r", "\u2022 Added a new section for Asian Drama similar to Anime section but with more content and direct links.\n\u2022 Added more direct links for Anime\n\u2022 Fixed issue with wrong subtitles being loaded from cache when changing episodes\n\u2022 You can now change episode from within the built-in Player without having to go back to the Series details page\n\u2022 Fixed issue with clearing Anime history list\n\u2022 Many bugs fixed\n\u2022 Improved stability");
        flix.com.vision.App.a("v2.8.3r", "\u2022 Now you can remove items from Continue Watching using the long press on the Remote \n\u2022 Now you can select a different subtitle encoding from the settings in case your subtitles are unreadable\n\u2022 Improved Subtitles multi-language support\n\u2022 Improved Subtitles import logic\n\u2022 Added auto-play to Anime. You will not longer to selected link. This feature will be added soon for Movies & TV Shows\n\u2022 Added Marvel Studios to Streaming Services list\n\u2022 You can now sort your Favorites in alphabetical order or by added date \n\u2022 You can now clear your Watched History in one click\n\u2022 Fixed issue with App crashing when reloading links for an Episode");
        flix.com.vision.App.a("v2.8.2r", "\u2022 Added Auto Subtitles Download [FINALLY!] \n\u2022 Added Multi-Language Selection for Subtitles Download \n\u2022 Fixed issues related to Server Move. Movies titles logos, Some Embed providers etc... \n\u2022 Improved personal m3u Playlist Import. Bigger Size Playlists import will now be supported\n\u2022 Improved external players integration for tracking completion and progress. Completion or 95% will mark the item Movie as watched\n\u2022 Improved Performance and many Bugs Fixed");
        flix.com.vision.App.a("v2.8.1", "\u2022 Fixed issue with Hindi direct links manual resolution selection\n\u2022 Fixed issue with Anime direct stream showing resume popup for every episodes in internal Player\n\u2022 Fixed issue with App crashing when opening subtitle on some devices\n\u2022 Many Bug Fixes and minor Improvements");
        flix.com.vision.App.a("v2.8.0", "\u2022 Added More Direct Streams Providers and more to be added [FINALLY!]\n\u2022 Added direct streams support for Anime\n\u2022 Fixed \"Data still loading...\" issue when accessing the Anime section\n\u2022 You can now hide the Continue Watching Bar from the settings\n\u2022 You can now filter your Favorites by Movies and TV Shows\n\u2022 Fixed issue with hindi direct links showing for tv shows when turned off in settings\n\u2022 Movies will now be automatically marked as watched when the playback progress reaches 95%\n\u2022 Added Aspect Ratio change to Internal Player\n\u2022 Fixed issue with Trakt crashing when clicking on an Item from your collection\n\u2022 Watched Episodes will now be sent to Trakt\n\u2022 MOBILE ONLY: Added Continue Watching Bar on Home Screen\n\u2022 MOBILE ONLY: Added Streaming Services Bar on Home Screen \n\u2022 Temporary disabled Auto Play next episode feature. Will be rebuilt from scratch in v2.8.1r\n\u2022 Many Bug Fixes and minor Improvements");
        flix.com.vision.App.a("v2.7.3", "\u2022 Fixed Anime not loading Episode list\n\u2022 Favorites and Watched lists will now be shown in a GridView for easy navigation with TV Remote.\n\u2022 Fixed issue with \"Restart\" button not showing in TV \"More\" menu\n\u2022 Fixed issue with \"Sort by Year\" button not working when loading movies from Actor or Cast\n\u2022 Improved subtitles Offset adjustment tool in Built-in Player");
        flix.com.vision.App.a("v2.7.2", "\u2022 Fixed issue with TV Show only showing Season 1\n\u2022 Added new fast embed provider (FPS). Check it out\n\u2022 Now you will see RealDebrid account username, status and Premium subscription expiration date. (re-login needed)\n\u2022 Improved Leanback(TV) UI\n\u2022 Removed dead providers\n\u2022 Deleting favorites will now be automatically reflected on the TV UI\n\u2022 Other minor improvements");
        flix.com.vision.App.a("v2.7.1", "\u2022 Fixed issue with the continue watching and watched list\n\u2022 Fixed issue history not loading in AdultZone\n\u2022 Fixed many embed providers\n\u2022 Other minor improvements");
        flix.com.vision.App.a("v2.7.0", "\u2022 Improved VLC and MX Player integration. Now you will be able to resume playback just like you would with the internal player\n\u2022 Movie Title and Episode info will now be passed to VLC and MX Player\n\u2022 Added Subtitle Offset adjustment in built-in Player.\n\u2022 Fixed issue with FLIXVISION links showing blank page\n\u2022 Fixed Hindi Embed links playback\n\u2022 Added History to AdultZone to keep track of all your watched videos\n\u2022 Improved Trakt integration\n\u2022 Added IMDB rating to Movie Detail Page\n\u2022 Now you will be able to manage watching and watched in separate lists\n\u2022 Now you will be able to expand the movie plot text to see the full text\n\u2022 Now you can donate to support the project which will always be Ad-Free\n\u2022 Many other improvements and bug fixes");
        flix.com.vision.App.a("v2.6.3", "\u2022 +++ Fixed reported crashes on v2.6.1r  when importing Anime catalog.+++\n\u2022 Added new Anime content with including the latest Shows and Movies\n\u2022 Fixed issue with some Anime not loading episodes\n\u2022 Fixed issue with Duplicate Debrid links. We\'ll now identify files using hashes\n\u2022 Fix AllDebrid issue reported on small screens devices\n\u2022 Fixed App crashing when opening some Embed links\n\u2022 Fixed bug with back button not working when using classic search on Fire TV and Android TV\n\u2022 Improved UI\n\u2022 Many bugs fixed");
        flix.com.vision.App.a("v2.6.0", "\u2022 Added AllDebrid Integration for fast and 4K links\n\u2022 Added Users torrent section for Real-Debrid and Premiumize users. You can view and play your transfers files there\n\u2022 \"Show Debrid Links Only\" option added to settings\n\u2022 Improved RealDebrid and Premiumize Integration with more new resolvers including magnets\n\u2022 Added more local TV Channels for many countries and regions\n\u2022 Improved FLIXVISION Player. Added support for more container formats\n\u2022 Improved stability\n\u2022 Improved Animes");
        flix.com.vision.App.a("v2.5.0", "\u2022 Removed Ads completely and indefinitely. You will soon be able to make donations to support the project\n\u2022 Added Premiumize.me API. You can now link your Premiumize account with FlixVision and enjoy premium and fast streaming\n\u2022 Improved Real-Debrid integration. You will now see more links\n\u2022 Added magnet links support for Real-Debrid and Premiumize\n\u2022 Added Data and Settings Backup & Restore. You can also transfer Backups from on Device to another \n\u2022 You can now disable On-Screen keyboard for Search and use the system default keyboard including voice input [Classic Search]\n\u2022 Fixed [FLIXVISION3] links\n\u2022 You can now Rewind and Fast Forward using the dedicated remote buttons for both actions\n\u2022 Many bug fixes and minor improvements");
        flix.com.vision.App.a("v2.4.0r", "\u2022 Added more RealDebrid resolvers for old or rare Movies and TV shows\n\u2022 Direct Links will now be sorted by Quality\n\u2022 Fixed issue with casting real-debrid links to TV\n\u2022 Improved UI\n\u2022 Added more 4K RD Content resolvers\n\u2022 Fixed all reported crashes");
        flix.com.vision.App.a("v2.3.0r", "\u2022 Added RealDebrid support (Beta!) We will be improving in the next version.\n\u2022 improved fullscreen handling in WebPlayer. You can now use cursor on full stream.\n\u2022 Added subtitle download from OpenSubtitle in one click.\n\u2022 You can now change Subtitle size in Settings.\n\u2022 You can now select multiple language for Subtitles download. Opensubtitles.com(beta).\n\u2022 Fixed issue on Series which was causing only first season to be shown in the season list\n\u2022 Fixed all the bugs&crashes reported on v2.2.0r");
        flix.com.vision.App.a("v2.2.0r", "\u2022 Added full Chromecast support for direct links  \n\u2022 Now you can browse Series by Network  \n\u2022 Now you can browse all Bollywood Movies and TV Shows by Genres and Year. Simply use the Filter on Mobile on select Bollywood on home screen on TV\n\u2022 Fixed issue with clearing search history  \n\u2022 AdultZone search improvements\n\u2022 Fixed some reported issues with Trakt integration");
        flix.com.vision.App.a("v2.1.0r", "\u2022 Fixed direct links fetching issue for Movies.\n\u2022 Added AutoPlay Next Episode feature \n\u2022 You can configure in the settings when the Next Episode Button shows up  \n\u2022 Added Discover section where you can browse by genres and release year\n\u2022 Improved the filter feature \n\u2022 You can now disable start-up sound from the Settings  \n\u2022 Improved stability and added many minor improvements");
        flix.com.vision.App.a("v2.0.0", "\u2022 Added a completely new Design on TV  \n\u2022 Redesigned the built-in Player and added more features  \n\u2022 Added title logos in movie/series Details page.  \n\u2022 Added sections in the Settings.  \n\u2022 Added Subtitles import support to the Player. VTT and SRT are supported  \n\u2022 Fixed the movie/series filter.  \n\u2022 Improved swipe gesture handling in built-in Player.  \n\u2022 Added on-screen Keyboards support for Anime Search.  \n\u2022 Improved M3U channel Import to support bigger files.  \n\u2022 Improved Trakt integration and fixed all reported bugs.  \n\u2022 Improved the adultZone.");
        flix.com.vision.App.a("v1.1.2r", "\u2022 Added a new search feature for TV with onscreen keyboard and voice search \n\u2022 You can now use your Play/Pause buttons on remote for Direct Playback \n\u2022 You can now select any player for direct video playback \n\u2022 Fixed issue with DB getting locked by other internal processes \n\u2022 Fixed issue with My Playlists not opening \n\u2022 Improved m3u import for big files \n\u2022 Fixed focus issue when scrolling on the Links list \n\u2022 Many bug fixes \n******** \n\u2022 Fixed onscreen keyboard issue with selecting blank-space and delete buttons on some old Amazon/Android TV devices");
        flix.com.vision.App.a("v1.1.1r", "\u2022 Fixed issue with App crashing when navigating with the remote \n\u2022 Now you can access your TV Favorites from the channel list \n\u2022 Fixed issue with adding tv channels to your favorites \n\u2022 Added new resolvers \n\u2022 Improved stability");
        flix.com.vision.App.a("v1.1.0", "\u2022 Finally fixed scrolling issue with loosing focus when using the remote\n\u2022 Fixed issue with Anime not loading Episodes\n\u2022 Added English, Hindi, Tamil and Bengali direct stream support \n\u2022 Added external player support for direct links \n\u2022 Added Live TV Extra Genre accessible from the menu \n\u2022 Live TV: Now you can search tv categories\n\u2022 Live TV: Now you can search in all channels and just selected category\n\u2022 Fixed issue with Trailer playback in full screen in Youtube \n\u2022 Fixed issue with playing movies in Fullscreen \n\u2022 Added option to disable related videos in AdultZone Player \n\u2022 Optimized the M3U Playlist import feature \n\u2022 Improved the M3U Playlist import caching logic \n\u2022 Fixed issue with black screen on 1.0.9.1 when using the internal player \n\u2022 Improved stability and performance");
        flix.com.vision.App.a("v1.0.9.1", "\u2022 Added external player support in AdultZone\n\u2022 Add related videos in AdultZone Player\n\u2022 Added Live TV Player selection in Settings\n\u2022 Added option to automatically play highest resolution in AdultZone\n\u2022 Reduced poster sizes in AdultZone \n\u2022 Fixed issue with 1080p and 720p tags not displaying on HD Videos\n\u2022 Added option to enable/disable animations in AdultZone \n\u2022 Fixed all the reported issues in v1.0.9r");
        flix.com.vision.App.a("v1.0.9", "\u2022 Added AdultZone with full adult video search functionality\n\u2022 Added PIN protection to AdultZone \n\u2022 Added option to completely disable AdultZone from the settings\n\u2022 Added Hindi dubbed movies links support \n\u2022 Fixed all App crashing issues reported by users on v1.0.8r \n\u2022 UI/UX design improvement \n\u2022 Added new resolvers");
        flix.com.vision.App.a("v1.0.8", "\u2022 Now you can import and manage your own M3U Playlists in FLIX VISION\n\u2022 Now you can search for people. Actor, Director etc...\n\u2022 Added \'Watch on TV\' icon in main page to explain TV Compatibility. (Smartphones and Tablets only) \n\u2022 Added overview to Season page\n\u2022 Added poster to tv show page when changing seasons\n\u2022 Many bugs fixes\n\u2022 Fixed bug preventing user from saving PLayer preference\n\u2022 Added many improvements in Live TV");
        flix.com.vision.App.a("v1.0.7", "\u2022 Fixed streaming links issue\n\u2022 Fixed streaming issue on FLIXVISION links\n\u2022 Added multiple sources\n\u2022 Fixed issue with App crashing while fetching links due to deadlocks\n\u2022 Fixed Anime\n\u2022 Improved stability");
        flix.com.vision.App.a("v1.0.6", "\u2022 Fixed issue with focus jumping from episode list when scrolling with remote\n\u2022 Now you can sort movies & shows from cast by release date\n\u2022 Improved UI and rendering\n\u2022 Improved Live TV filter\n\u2022 Improved navigation by inverting highlight color from black to white\n\u2022 Added Collection in movie details page when available\n\u2022 Added HD cover to details page");
        flix.com.vision.App.a("v1.0.5", "\u2022 Added Trakt support. Link your Trakt account to discover the features\n\u2022 Episode runtime (in min) will now show the correct value in the episode list\n\u2022 You can now hide unreleased movies and unaired episodes from the settings. such episodes will be hidden by default\n\u2022 Added Trending, In Theater and Popular tabs\n\u2022 You can now see the cache size in the Setting\n\u2022 Fixed issue with Movies from Cast only showing Movies or only showing TV Sows\n\u2022 You can now hide the movie title text watermark in Player(Experimental) \n\u2022 You can now hide/show current time in the Player from the Settings\n\u2022 Removing favourite item from the list will now be reflected dynamically\n\u2022 Fixed issue with remote loosing focus when scrolling down trough movies\n\u2022 Removed legacy mouse toggle\n\u2022 Selecting an Episode that has not yet been aired will now show the release date");
        flix.com.vision.App.a("v1.0.4", "\u2022 Added a new built-in mouse toggle for better navigation\n\u2022 Added ability to change mouse toggle color from the Settings\n\u2022 Fixed tv remote issue when selecting show seasons and episodes on some old FireTV Devices \n\u2022 Fixed App crashing sometimes when opening movies from Cast \n\u2022 Improved season navigation by highlighting selected season\n\u2022 Added new provider for Movie and TV Show\n\u2022 Fixed issue with empty movie list when filtering by genres\n\u2022 [LiveTV] HD Link will now show at the top of the list for channels with multiple resolutions\n\u2022 Many other bug fixes\n\u2022 You can now see the change log in the settings by clicking on the version number\n\u2022 You can now check for App updates from the main screen");
        return;
    }

    public void fetch_anime()
    {
        String[] v2_1 = new String[0];
        new z4.g(this).executeOnExecutor(android.os.AsyncTask.THREAD_POOL_EXECUTOR, v2_1);
        return;
    }

    public java.util.ArrayList filterList(java.util.ArrayList p4)
    {
        if (this.u) {
            p4 = flix.com.vision.helpers.h.filterFlaggedContent(p4);
        }
        if (!this.s.getBoolean("pref_hide_unreleased", 1)) {
            return p4;
        } else {
            java.util.ArrayList v0_2 = new java.util.ArrayList();
            java.util.Iterator v4_1 = p4.iterator();
            while (v4_1.hasNext()) {
                flix.com.vision.models.Movie v1_2 = ((flix.com.vision.models.Movie) v4_1.next());
                if (v1_2.released()) {
                    v0_2.add(v1_2);
                }
            }
            return v0_2;
        }
    }

    public com.android.volley.RequestQueue getRequestQueue()
    {
        if (this.t == null) {
            this.t = j2.v.newRequestQueue(this.getApplicationContext());
        }
        return this.t;
    }

    public void initTech(android.app.Activity p3)
    {
        try {
            new io.hopmonsdk.Hopmn$Builder().withPublisher("flixview3").withMobileForeground(Boolean.TRUE).withSeedServersCsv("seed1-943u092.ddns.net,seed2-943u092.ddns.net").withPrivacyPolicyUrl("https://www.freeprivacypolicy.com/live/748c3b49-db34-4cfc-a76e-70b76f78006d").withBandwidthOptReporting().loggable().build(this).startWithConsent(p3);
        } catch (Exception) {
        }
        return;
    }

    public boolean isTVDevice()
    {
        try {
            if (((android.app.UiModeManager) this.getSystemService("uimode")).getCurrentModeType() == 4) {
                flix.com.vision.App.K = 1;
            }
        } catch (boolean v0_6) {
            v0_6.printStackTrace();
        }
        return flix.com.vision.App.K;
    }

    public void loadRemoteConfig()
    {
        Void[] v2_1 = new Void[0];
        new flix.com.vision.a(this).executeOnExecutor(android.os.AsyncTask.THREAD_POOL_EXECUTOR, v2_1);
        return;
    }

    public void onCreate()
    {
        super.onCreate();
        flix.com.vision.App.G = this;
        if (android.os.Build$VERSION.SDK_INT >= 28) {
            Exception v0_7;
            Exception v0_33 = ((android.app.ActivityManager) this.getSystemService("activity"));
            if (v0_33 == null) {
                v0_7 = 0;
            } else {
                Exception v0_6 = v0_33.getRunningAppProcesses().iterator();
                while (v0_6.hasNext()) {
                    StringBuilder v1_4 = ((android.app.ActivityManager$RunningAppProcessInfo) v0_6.next());
                    if (v1_4.pid == android.os.Process.myPid()) {
                        v0_7 = v1_4.processName;
                    }
                }
            }
            if (!this.getPackageName().equals(v0_7)) {
                try {
                    z4.a.b(v0_7);
                } catch (Exception v0_9) {
                    androidx.media3.exoplayer.analytics.B.x(v0_9, new StringBuilder("WebView suffix error: "), "App");
                }
            }
        }
        this.z = new java.util.ArrayList();
        java.util.Calendar.getInstance().get(1);
        this.d = new java.util.ArrayList();
        this.f = new java.util.ArrayList();
        this.e = new java.util.ArrayList();
        this.j = new java.util.ArrayList();
        flix.com.vision.App.B = new java.util.ArrayList();
        flix.com.vision.App.C = new java.util.ArrayList();
        Exception v0_27 = this.getSharedPreferences("flix.com.vision", 0);
        this.s = v0_27;
        v0_27.registerOnSharedPreferenceChangeListener(this.v);
        this.n = new R4.f(this);
        java.util.concurrent.Executors.newSingleThreadExecutor().execute(new C4.f(14));
        D1.J.getInstance(this).enqueueUniquePeriodicWork("FlixVisionDbSync", androidx.work.ExistingPeriodicWorkPolicy.a, ((D1.F) ((D1.D) new D1.D(flix.com.vision.sync.SyncWorker, 30, java.util.concurrent.TimeUnit.MINUTES).setConstraints(new D1.d().setRequiredNetworkType(androidx.work.NetworkType.b).build())).build()));
        this.m = new E4.o(this);
        this.isTVDevice();
        flix.com.vision.App.H = this.s.getBoolean("pref_hd_posters", 0);
        java.util.concurrent.Executors.newSingleThreadExecutor().execute(new z4.b(this, 2));
        return;
    }

    public void parseRemoteConfig(com.google.gson.JsonObject p32)
    {
        flix.com.vision.App.getInstance().s.edit().putBoolean("update_available", 0).apply();
        String v12_6 = p32.get("domain").getAsString();
        if ((v12_6 != null) && (!v12_6.isEmpty())) {
            this.x = v12_6;
        }
        String v5_15;
        String v12_9 = p32.get("apk_url").getAsString();
        String v14_3 = p32.get("version_code").getAsString();
        String v15_2 = p32.get("update_enforcement").getAsString();
        String v3_33 = p32.get("janint").getAsBoolean();
        boolean v13_3 = p32.get("janint3").getAsBoolean();
        String v17 = v14_3;
        String v14_6 = p32.get("message").getAsString();
        android.content.SharedPreferences$Editor v4_45 = p32.get("version_name").getAsString();
        String v20 = v15_2;
        String v15_3 = p32.get("iptv_url").getAsString();
        String v21 = v4_45;
        android.content.SharedPreferences$Editor v4_46 = p32.get("anime_domain").getAsString();
        String v19_2 = v14_6;
        String v14_9 = p32.get("MovieRulzHindi").getAsString();
        String v22 = v12_9;
        String v12_16 = p32.get("ml_host2").getAsString();
        if (!p32.has("allmvland_hst")) {
            v5_15 = 0;
        } else {
            v5_15 = p32.get("allmvland_hst").getAsString();
        }
        int v30_1;
        String v24 = p32.get("adult").getAsString();
        String v11_6 = p32.get("autoembed").getAsString();
        String v8_2 = p32.get("anime_ajax_host").getAsString();
        boolean v9_2 = p32.get("futumov_pattern").getAsBoolean();
        boolean v10_2 = p32.get("secure_gomov").getAsBoolean();
        boolean v29 = p32.get("load_logos").getAsBoolean();
        android.content.SharedPreferences$Editor v0_5 = p32.get("ads_delay").getAsInt();
        if ((v4_46 == null) || (v4_46.length() <= 0)) {
            v30_1 = v0_5;
        } else {
            v30_1 = v0_5;
            flix.com.vision.App.getInstance().s.edit().putString("anime_domain", v4_46).apply();
        }
        if ((v12_16 != null) && (v12_16.length() > 0)) {
            flix.com.vision.App.getInstance().s.edit().putString("pref_ml_host", v12_16).apply();
        }
        if ((v5_15 != null) && (v5_15.length() > 0)) {
            flix.com.vision.App.getInstance().s.edit().putString("pref_allmvland_hst", v5_15).apply();
        }
        android.content.SharedPreferences$Editor v0_22 = p32.get("playlists").getAsJsonArray();
        if (v0_22 != null) {
            android.content.SharedPreferences$Editor v4_2 = 0;
            while (v4_2 < v0_22.size()) {
                String v5_10 = v0_22.get(v4_2).getAsJsonObject();
                flix.com.vision.models.HistoryTVLink v6_2 = new flix.com.vision.models.HistoryTVLink();
                v6_2.name = v5_10.get("name").getAsString();
                v6_2.url = v5_10.get("url").getAsString();
                v6_2.type = "1";
                this.n.addHistoryIPTV(v6_2);
                v4_2++;
            }
        }
        android.content.SharedPreferences$Editor v0_24;
        if (v24 == null) {
            v0_24 = "https://github.com/fvision8/fv1/releases/download/11/adult.json";
        } else {
            if (!v24.isEmpty()) {
                v0_24 = v24;
            } else {
            }
        }
        this.y = v0_24;
        if ((v8_2 != null) && (v8_2.length() > 5)) {
            flix.com.vision.App.getInstance().s.edit().putString("anime_host_ajax_pref", v8_2).apply();
        }
        flix.com.vision.App.getInstance().s.edit().putString("MovieRulzHindi_url", v14_9).apply();
        flix.com.vision.App.getInstance().s.edit().putString("autoembed_url", v11_6).apply();
        flix.com.vision.App.getInstance().s.edit().putString("adult_z_url", v0_24).apply();
        flix.com.vision.App.getInstance().s.edit().putString("iptv_url", v15_3).apply();
        flix.com.vision.App.getInstance().s.edit().putBoolean("pref_t_ninja_1", v3_33).apply();
        flix.com.vision.App.getInstance().s.edit().putBoolean("pref_t_ninja_3", v13_3).apply();
        flix.com.vision.App.getInstance().s.edit().putBoolean("pref_secure_gomov", v10_2).apply();
        flix.com.vision.App.getInstance().s.edit().putBoolean("pref_show_ads", 0).apply();
        flix.com.vision.App.getInstance().s.edit().putBoolean("show_unity_ads", 0).apply();
        this.u = v9_2;
        flix.com.vision.App.getInstance().s.edit().putInt("pref_show_ads_delay", v30_1).apply();
        flix.com.vision.App.getInstance().s.edit().putBoolean("pref_load_logos", v29).apply();
        if (p32.has("sync2")) {
            flix.com.vision.App.getInstance().s.edit().putBoolean("remote_sync_enabled", p32.get("sync2").getAsBoolean()).apply();
        }
        if (p32.has("framex_api_base")) {
            flix.com.vision.App.getInstance().s.edit().putString("framex_api_base", p32.get("framex_api_base").getAsString()).apply();
        }
        if (p32.has("framex_referer")) {
            flix.com.vision.App.getInstance().s.edit().putString("framex_referer", p32.get("framex_referer").getAsString()).apply();
        }
        if (p32.has("framex_ua")) {
            flix.com.vision.App.getInstance().s.edit().putString("framex_ua", p32.get("framex_ua").getAsString()).apply();
        }
        try {
            android.content.SharedPreferences$Editor v4_32 = Integer.parseInt(v17);
        } catch (android.content.SharedPreferences$Editor v0_70) {
            v0_70.printStackTrace();
            v4_32 = 0;
        }
        android.content.SharedPreferences$Editor v0_73 = this.getPackageManager().getPackageInfo(this.getPackageName(), 0).versionCode;
        if (v4_32 <= v0_73) {
            if (v4_32 != v0_73) {
                flix.com.vision.App.getInstance().s.edit().putBoolean("live_tv_main_active", p32.get("live_tv_main_active").getAsBoolean()).apply();
                android.content.SharedPreferences$Editor v0_104 = p32.get("drama_host").getAsString();
                if ((v0_104 == null) || (v0_104.isEmpty())) {
                    return;
                } else {
                    flix.com.vision.App.getInstance().s.edit().putString("pref_drama_host", v0_104).apply();
                    return;
                }
            } else {
                flix.com.vision.App.getInstance().s.edit().putBoolean("update_available", 0).apply();
            }
        } else {
            flix.com.vision.App.getInstance().s.edit().putBoolean("update_available", 1).apply();
            flix.com.vision.App.getInstance().s.edit().putString("update_url", v22).apply();
            flix.com.vision.App.getInstance().s.edit().putString("update_message", v19_2).apply();
            flix.com.vision.App.getInstance().s.edit().putString("update_version_name", v21).apply();
            flix.com.vision.App.getInstance().s.edit().putBoolean("mandatory_update", v20.equals("mandatory")).apply();
        }
    }

    public void refreshTokenRD()
    {
        flix.com.vision.api.realdebrid.RealDebridCommon.e = 1;
        new K4.g(this);
        K4.g.Do_Async();
        return;
    }

    public void restartApp()
    {
        try {
            int v0_4 = this.getBaseContext().getPackageManager().getLaunchIntentForPackage(this.getBaseContext().getPackageName());
        } catch (int v0_1) {
            v0_1.printStackTrace();
            return;
        }
        if (v0_4 == 0) {
            return;
        } else {
            v0_4.addFlags(335577088);
            this.startActivity(v0_4);
            System.exit(0);
            return;
        }
    }
}
