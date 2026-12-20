package flix.com.vision.activities;
public class LinksActivity extends flix.com.vision.activities.base.a implements U4.f, U4.h, U4.g {
    public static final synthetic int l0;
    public flix.com.vision.models.Movie A;
    public D4.X0 B;
    public android.widget.ImageView C;
    public android.widget.ImageView D;
    public android.widget.ImageView E;
    public int F;
    public int G;
    public int H;
    public String I;
    public android.widget.ImageView J;
    public android.widget.ImageView K;
    public android.widget.TextView L;
    public android.widget.TextView M;
    public android.widget.TextView N;
    public io.reactivex.disposables.Disposable O;
    public android.widget.RelativeLayout P;
    public android.widget.ImageView Q;
    public boolean R;
    public long S;
    public android.view.animation.Animation T;
    public String U;
    public android.os.Bundle V;
    public boolean W;
    public boolean X;
    public android.os.Handler Y;
    public flix.com.vision.activities.k0 Z;
    public final android.os.Handler a;
    public final java.util.ArrayList a0;
    public final flix.com.vision.activities.k0 b;
    public boolean b0;
    public android.widget.LinearLayout c;
    public boolean c0;
    public android.widget.RelativeLayout d;
    public boolean d0;
    public android.widget.RelativeLayout e;
    public int e0;
    public android.widget.RelativeLayout f;
    public String f0;
    public String g0;
    public int h0;
    public android.view.Menu i0;
    public android.widget.TextView j;
    public java.util.ArrayList j0;
    public flix.com.vision.dialog.c k0;
    public android.widget.TextView m;
    public android.widget.TextView n;
    public android.widget.TextView s;
    public android.widget.TextView t;
    public com.github.ybq.android.spinkit.SpinKitView u;
    public h5.i v;
    public android.graphics.Typeface w;
    public android.graphics.Typeface x;
    public androidx.recyclerview.widget.RecyclerView y;
    public flix.com.vision.models.MySourceArrayList z;

    public LinksActivity()
    {
        this.a = new android.os.Handler(android.os.Looper.getMainLooper());
        this.b = new flix.com.vision.activities.k0(this, 1);
        this.R = 0;
        this.S = 0;
        this.U = 0;
        flix.com.vision.App.getInstance();
        this.W = 0;
        this.a0 = new java.util.ArrayList();
        this.b0 = 0;
        this.c0 = 0;
        this.e0 = 0;
        this.g0 = "";
        this.j0 = new java.util.ArrayList();
        this.k0 = 0;
        return;
    }

    public static void PlayExternal(int p7, flix.com.vision.models.VideoSource p8, String p9, flix.com.vision.models.Movie p10, android.app.Activity p11, int p12)
    {
        if (p10 != null) {
            flix.com.vision.App.getInstance().b = 1;
            try {
                flix.com.vision.App.getInstance().n.addtoWatching(p10);
            } catch (Exception v0_3) {
                v0_3.printStackTrace();
            }
        }
        if (p7 == 1) {
            flix.com.vision.helpers.q.PlayMXPlayer(p11, p9, p8.streamUrl, 0, p8.referer, p12);
        } else {
            if (p7 == 2) {
                flix.com.vision.helpers.q.PlayVLC(p11, p9, p8.streamUrl, 0, p8.referer, p12);
            } else {
                if (p7 == 3) {
                    flix.com.vision.helpers.q.PlayXPlayer(p11, 0, p8.streamUrl);
                }
            }
        }
        return;
    }

    public static int getStreamScore(flix.com.vision.models.VideoSource p9)
    {
        if (p9 != 0) {
            String v1_2;
            String v1_1 = p9.label;
            if (v1_1 == null) {
                v1_2 = "";
            } else {
                v1_2 = v1_1.toLowerCase();
            }
            int v2_3;
            int v3 = 0;
            if ((!p9.is_embed) && (!v1_2.contains("embed"))) {
                if (!p9.streamable) {
                    v2_3 = 0;
                } else {
                    v2_3 = 500000000;
                }
            } else {
                v2_3 = -2000000000;
            }
            boolean v4_4 = p9.quality;
            if ((!v1_2.contains("4k")) && (!v1_2.contains("2160"))) {
                if (!v1_2.contains("1080")) {
                    if (!v1_2.contains("720")) {
                        if (!v1_2.contains("480")) {
                            if (v1_2.contains("360")) {
                                v4_4 = 360;
                            }
                        } else {
                            v4_4 = 480;
                        }
                    } else {
                        v4_4 = 720;
                    }
                } else {
                    v4_4 = 1080;
                }
            } else {
                v4_4 = 4000;
            }
            int v2_4 = (v2_3 + v4_4);
            try {
                if ((flix.com.vision.App.getInstance() == null) || (flix.com.vision.App.getInstance().s == null)) {
                    boolean v4_8 = 0;
                } else {
                    v4_8 = flix.com.vision.App.getInstance().s.getBoolean("pref_show_hindi_dubbed_direct", 0);
                    if ((v4_8) || ((!v1_2.contains("hindi")) && ((!v1_2.contains("tamil")) && ((!v1_2.contains("telugu")) && ((!v1_2.contains("malayalam")) && ((!v1_2.contains("kannada")) && (!v1_2.contains("bengali")))))))) {
                        if (v1_2.contains("english")) {
                            v2_4 += 10000;
                        }
                        try {
                            if ((flix.com.vision.App.getInstance() == null) || (flix.com.vision.App.getInstance().s == null)) {
                                boolean v4_1 = 1;
                            } else {
                                v4_1 = flix.com.vision.App.getInstance().s.getInt("pref_direct_stream_priority", 1);
                            }
                        } catch (Exception) {
                        }
                        int v5_13;
                        String v1_0 = v1_2.toLowerCase();
                        if ((!v1_0.contains("[real-debrid]")) && ((!v1_0.contains("[alldebrid]")) && ((!v1_0.contains("[premiumize]")) && ((!v1_0.contains("[torbox]")) && ((!v1_0.contains("[offcloud]")) && (!v1_0.contains("debrid"))))))) {
                            v5_13 = 0;
                        } else {
                            v5_13 = 1;
                        }
                        if ((!v1_0.contains("[fvstream")) && ((!v1_0.contains("[vidrift]")) && (!v1_0.contains("[flixer]")))) {
                            int v6_4 = 0;
                        } else {
                            v6_4 = 1;
                        }
                        if ((p9.isStremioAddon) || ((v1_0.contains("[addon]")) || ((v5_13 == 0) && (v6_4 == 0)))) {
                            v3 = 1;
                        }
                        if (((!v4_1) && (v6_4 != 0)) || (((v4_1 == 1) && (v3 != 0)) || ((v4_1 == 2) && (v5_13 != 0)))) {
                            v2_4 += 100000000;
                        }
                        int v9_23;
                        if (!v1_0.contains("[fvstream 6]")) {
                            if (!v1_0.contains("[fvstream 3]")) {
                                if (!v1_0.contains("[fvstream 5]")) {
                                    if ((!v1_0.contains("[fvstream 4]")) && (!v1_0.contains("[fvstream4]"))) {
                                        if (!v1_0.contains("[fvstream 2]")) {
                                            if (!v1_0.contains("[fvstream]")) {
                                                if (!v1_0.contains("[reelix]")) {
                                                    if (!v1_0.contains("[vidrift]")) {
                                                        if (v1_0.contains("[flixer]")) {
                                                            v9_23 = 10000000;
                                                            v2_4 += v9_23;
                                                        }
                                                    } else {
                                                        v9_23 = 15000000;
                                                    }
                                                } else {
                                                    v9_23 = 18000000;
                                                }
                                            } else {
                                                v9_23 = 20000000;
                                            }
                                        } else {
                                            v9_23 = 25000000;
                                        }
                                    } else {
                                        v9_23 = 30000000;
                                    }
                                } else {
                                    v9_23 = 35000000;
                                }
                            } else {
                                v9_23 = 40000000;
                            }
                        } else {
                            v9_23 = 45000000;
                        }
                        return v2_4;
                    } else {
                        return -1;
                    }
                }
            } catch (Exception) {
            }
        } else {
            return -1;
        }
    }

    public static void setRDQtyLabel(flix.com.vision.models.VideoSource p8)
    {
        if (p8 != null) {
            String v0_0 = p8.streamUrl;
            if (v0_0 != null) {
                if (!v0_0.contains("480p")) {
                    if (!p8.streamUrl.contains("720p")) {
                        if (!p8.streamUrl.contains("1080p")) {
                            if (!p8.streamUrl.contains("1440")) {
                                if (!p8.streamUrl.contains("2160p")) {
                                    if (!p8.streamUrl.contains("4320p")) {
                                        if (!p8.streamUrl.toLowerCase().contains(".sd")) {
                                            if (!p8.streamUrl.toLowerCase().contains(".4k")) {
                                                if (!p8.streamUrl.toLowerCase().contains(".hdtv")) {
                                                    if (p8.streamUrl.toLowerCase().contains(".hd")) {
                                                        p8.quality = 1080;
                                                        String v0_45 = new StringBuilder("1080p - ");
                                                        v0_45.append(p8.label);
                                                        p8.label = v0_45.toString();
                                                    }
                                                } else {
                                                    p8.quality = 1080;
                                                    String v0_49 = new StringBuilder("1080p - ");
                                                    v0_49.append(p8.label);
                                                    p8.label = v0_49.toString();
                                                    return;
                                                }
                                            } else {
                                                p8.quality = 4000;
                                                String v0_52 = new StringBuilder("4K - ");
                                                v0_52.append(p8.label);
                                                p8.label = v0_52.toString();
                                                return;
                                            }
                                        } else {
                                            p8.quality = 720;
                                            String v0_55 = new StringBuilder("720p - ");
                                            v0_55.append(p8.label);
                                            p8.label = v0_55.toString();
                                            return;
                                        }
                                    } else {
                                        p8.quality = 8000;
                                        String v0_4 = new StringBuilder("8K - ");
                                        v0_4.append(p8.label);
                                        p8.label = v0_4.toString();
                                        return;
                                    }
                                } else {
                                    p8.quality = 4000;
                                    String v0_7 = new StringBuilder("4K - ");
                                    v0_7.append(p8.label);
                                    p8.label = v0_7.toString();
                                    return;
                                }
                            } else {
                                p8.quality = 1440;
                                String v0_11 = new StringBuilder("1440 - ");
                                v0_11.append(p8.label);
                                p8.label = v0_11.toString();
                                return;
                            }
                        } else {
                            p8.quality = 1080;
                            String v0_14 = new StringBuilder("1080p - ");
                            v0_14.append(p8.label);
                            p8.label = v0_14.toString();
                            return;
                        }
                    } else {
                        p8.quality = 720;
                        String v0_18 = new StringBuilder("720p - ");
                        v0_18.append(p8.label);
                        p8.label = v0_18.toString();
                        return;
                    }
                } else {
                    String v0_21 = new StringBuilder("480p - ");
                    v0_21.append(p8.label);
                    p8.label = v0_21.toString();
                    p8.quality = 480;
                    return;
                }
            }
        }
        return;
    }

    public void OnError()
    {
        return;
    }

    public void OnM3USuccess(java.util.ArrayList p5)
    {
        int v0_0 = this.k0;
        try {
            if (v0_0 != 0) {
                v0_0.dismiss();
            }
        } catch (Exception) {
        }
        this.j0 = p5;
        try {
            int v0_5 = new java.util.ArrayList();
            e.r v1_4 = 0;
        } catch (Exception) {
            return;
        }
        while (v1_4 < p5.size()) {
            v0_5.add(((flix.com.vision.models.VideoSource) p5.get(v1_4)).label.toUpperCase(java.util.Locale.ROOT));
            v1_4++;
        }
        e.r v1_1 = new CharSequence[v0_5.size()];
        int v0_2 = ((CharSequence[]) v0_5.toArray(v1_1));
        e.r v1_3 = new e.r(new android.view.ContextThemeWrapper(this, flix.com.vision.R$style.AlertDialogNoHeader));
        v1_3.setSingleChoiceItems(v0_2, -1, new A4.f(6, this, p5));
        v1_3.setOnDismissListener(new A4.g(7));
        v1_3.show();
        return;
    }

    public void OnSuccess(flix.com.vision.models.VideoSource p6)
    {
        int v0_0 = p6.streamable;
        if (v0_0 == 0) {
            if (!p6.isPremiumSupported) {
                if ((v0_0 != 0) && ((!p6.isStremioAddon) && ((!p6.isPremiumize) && ((!p6.isRealDebrid) && ((!p6.isAllDebrid) && ((!p6.isTorbox) && (!p6.isOffCloud))))))) {
                    this.e0 = (this.e0 + 1);
                }
                this.z.add(p6);
                this.l();
                flix.com.vision.App.C.add(p6);
            } else {
                if ((flix.com.vision.api.realdebrid.RealDebridCommon.e) && ((p6.rd_checked) || (flix.com.vision.App.isRdSupported(p6.streamUrl)))) {
                    E4.a.getLinkRealDebrid(p6.streamUrl, flix.com.vision.api.realdebrid.RealDebridCommon.c, flix.com.vision.api.realdebrid.RealDebridCommon.a).observeOn(io.reactivex.android.schedulers.AndroidSchedulers.mainThread()).subscribeOn(io.reactivex.schedulers.Schedulers.newThread()).subscribe(new flix.com.vision.activities.l0(this, p6, 1), new flix.com.vision.activities.W1(p6, 2));
                }
                if (flix.com.vision.api.alldebrid.AllDebridCommon.c) {
                    this.unlockLinkAllRebrid(p6);
                }
            }
        } else {
            if ((!p6.isStremioAddon) && ((!p6.isPremiumize) && ((!p6.isRealDebrid) && ((!p6.isAllDebrid) && ((!p6.isTorbox) && (!p6.isOffCloud)))))) {
                this.e0 = (this.e0 + 1);
            }
            this.l();
            if (p6.label.contains("[FVSTREAM]")) {
                this.z.add(p6);
                flix.com.vision.App.C.add(p6);
            } else {
                this.z.add(0, p6);
                flix.com.vision.App.C.add(0, p6);
            }
            if (this.R) {
                this.f(p6);
            }
        }
        if (((p6.isPremiumize) || ((p6.isRealDebrid) || ((p6.isAllDebrid) || ((p6.isTorbox) || (p6.isOffCloud))))) && (p6.streamable)) {
            this.d0 = 1;
        }
        return;
    }

    public void OnSuccess(java.util.ArrayList p5)
    {
        if (p5.size() > 0) {
            java.util.Iterator v5_1 = p5.iterator();
            while (v5_1.hasNext()) {
                flix.com.vision.models.VideoSource v0_2 = ((flix.com.vision.models.VideoSource) v5_1.next());
                if (v0_2.streamUrl.contains("google")) {
                    v0_2.streamable = 1;
                    if (!new java.util.Random().nextBoolean()) {
                        int v1_7 = new StringBuilder("1080p -  ");
                        v1_7.append(v0_2.label);
                        v0_2.label = v1_7.toString();
                    } else {
                        int v1_10 = new StringBuilder("720p -  ");
                        v1_10.append(v0_2.label);
                        v0_2.label = v1_10.toString();
                    }
                }
                if ((v0_2.streamUrl.contains("loadvid")) || ((v0_2.streamUrl.contains("vidcloud")) || (v0_2.streamUrl.contains("vcstream")))) {
                    org.greenrobot.eventbus.EventBus.getDefault().post(v0_2);
                }
                if (!v0_2.label.contains("HLS")) {
                    if ((!v0_2.streamable) || (v0_2.label.contains("[FVSTREAM]"))) {
                        this.z.add(v0_2);
                        flix.com.vision.App.C.add(v0_2);
                    } else {
                        this.z.add(0, v0_2);
                        flix.com.vision.App.C.add(v0_2);
                    }
                } else {
                    this.z.add(v0_2);
                    flix.com.vision.App.C.add(v0_2);
                }
                if (v0_2.streamable) {
                    if ((!v0_2.isStremioAddon) && ((!v0_2.isPremiumize) && ((!v0_2.isRealDebrid) && ((!v0_2.isAllDebrid) && ((!v0_2.isTorbox) && (!v0_2.isOffCloud)))))) {
                        this.e0 = (this.e0 + 1);
                    }
                    if (this.R) {
                        this.f(v0_2);
                    }
                }
            }
        }
        return;
    }

    public boolean dispatchKeyEvent(android.view.KeyEvent p1)
    {
        this.resetInactivityTimer();
        return super.dispatchKeyEvent(p1);
    }

    public final void e(flix.com.vision.models.VideoSource p12, String p13)
    {
        long v4_7 = new androidx.media3.common.MediaItem$Builder().setUri(p13).setMediaId(p13);
        boolean v5_0 = p12.mimeType;
        if ((!v5_0) || (v5_0.isEmpty())) {
            if ((!p12.streamUrl.contains(".m3u8")) && ((!p12.streamUrl.contains("m3u8")) && ((!p12.streamUrl.contains("vixcloud")) && ((!p12.streamUrl.contains("vidplay")) && ((!p12.streamUrl.contains("filemoon")) && ((!p12.streamUrl.contains("streamingcommunity")) && ((!p12.streamUrl.contains("gogoanime")) && ((!p12.streamUrl.contains("dokicloud")) && ((!p12.streamUrl.contains("rabbitstream")) && (!p12.streamUrl.contains("etwatch"))))))))))) {
                if (!p12.streamUrl.contains("vidrift")) {
                    boolean v5_33 = p12.label;
                    if ((!v5_33) || ((!v5_33.toUpperCase().contains("HLS")) && ((!p12.label.toUpperCase().contains("FVSTREAM")) || (p12.streamUrl.contains(".mp4"))))) {
                        boolean v5_41 = p12.label;
                        if ((!v5_41) || (!v5_41.toUpperCase().contains("HLS"))) {
                            long v4_2;
                            long v4_1 = v4_7.build().localConfiguration;
                            if (v4_1 == 0) {
                                v4_2 = 0;
                            } else {
                                v4_2 = v4_1.mimeType;
                            }
                            boolean v5_4 = android.net.Uri.parse(p12.streamUrl).getHost();
                            if (!v5_4) {
                                android.content.SharedPreferences$Editor v0_13;
                                androidx.media3.exoplayer.offline.DownloadService.sendAddDownload(this, flix.com.vision.services.FVDownloadService, new androidx.media3.exoplayer.offline.DownloadRequest$Builder(p13, android.net.Uri.parse(p13)).setMimeType(v4_2).build(), 0);
                                Class v13_4 = new flix.com.vision.models.DownloadInfo();
                                v13_4.movieId = String.valueOf(this.A.getMovieId());
                                if (!this.A.isSeries()) {
                                    v0_13 = 0;
                                } else {
                                    v0_13 = this.F;
                                }
                                android.content.SharedPreferences$Editor v0_16;
                                v13_4.seasonNumber = v0_13;
                                if (!this.A.isSeries()) {
                                    v0_16 = 0;
                                } else {
                                    v0_16 = this.G;
                                }
                                v13_4.episodeNumber = v0_16;
                                v13_4.streamUrl = p12.streamUrl;
                                v13_4.videoSourceLabel = p12.label;
                                v13_4.movieJson = new com.google.gson.Gson().toJson(this.A);
                                v13_4.status = "Queued";
                                v13_4.progress = 0;
                                flix.com.vision.App.getInstance().n.addDownload(v13_4);
                                this.invalidateOptionsMenu();
                                Class v13_6 = new StringBuilder("Download Started: ");
                                v13_6.append(p12.label);
                                android.widget.Toast.makeText(this, v13_6.toString(), 0).show();
                                this.startActivity(new android.content.Intent(this, flix.com.vision.activities.DownloadsActivity));
                                return;
                            } else {
                                boolean v6_2;
                                boolean v6_1 = v5_4.split("\\.");
                                if (v6_1.length <= 2) {
                                    v6_2 = v5_4;
                                } else {
                                    String v7_2 = new StringBuilder();
                                    v7_2.append(v6_1[(v6_1.length - 2)]);
                                    v7_2.append(".");
                                    v7_2.append(v6_1[(v6_1.length - 1)]);
                                    v6_2 = v7_2.toString();
                                }
                                String v7_4 = new java.util.HashMap();
                                String v8_5 = p12.referer;
                                if ((v8_5 != null) && (!v8_5.isEmpty())) {
                                    v7_4.put("Referer", p12.referer);
                                }
                                String v8_8 = p12.headers;
                                if (v8_8 != null) {
                                    v7_4.putAll(v8_8);
                                }
                                if (!v7_4.containsKey("Origin")) {
                                    String v8_10 = p12.referer;
                                    if ((v8_10 != null) && (!v8_10.isEmpty())) {
                                        String v8_13 = android.net.Uri.parse(p12.referer);
                                        StringBuilder v9_4 = new StringBuilder();
                                        v9_4.append(v8_13.getScheme());
                                        v9_4.append("://");
                                        v9_4.append(v8_13.getHost());
                                        v7_4.put("Origin", v9_4.toString());
                                    }
                                }
                                android.content.SharedPreferences$Editor v0_3 = new com.google.gson.Gson().toJson(v7_4);
                                flix.com.vision.App.getInstance().s.edit().putString("DL_HEADERS_".concat(v5_4), v0_3).apply();
                                boolean v5_12 = flix.com.vision.App.getInstance().s.edit();
                                String v7_9 = new StringBuilder("DL_HEADERS_");
                                v7_9.append(v6_2);
                                v5_12.putString(v7_9.toString(), v0_3).apply();
                            }
                        } else {
                            v4_7.setMimeType("application/x-mpegURL");
                        }
                    } else {
                        v4_7.setMimeType("application/x-mpegURL");
                    }
                } else {
                }
            }
            v4_7.setMimeType("application/x-mpegURL");
        } else {
            v4_7.setMimeType(p12.mimeType);
        }
    }

    public final void f(flix.com.vision.models.VideoSource p5)
    {
        try {
            if (this.R) {
                if (!this.c0) {
                    if (flix.com.vision.activities.LinksActivity.getStreamScore(p5) >= 0) {
                        this.a0.add(p5);
                        if (!this.b0) {
                            this.b0 = 1;
                            new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(new flix.com.vision.activities.k0(this, 6), Math.max(2000, (5000 - (System.currentTimeMillis() - this.S))));
                        }
                    }
                } else {
                    java.util.Collections.sort(flix.com.vision.App.C);
                    java.util.Collections.sort(this.z);
                    android.os.Handler v5_6 = this.B;
                    if (v5_6 != null) {
                        v5_6.notifyDataSetChanged();
                        return;
                    }
                }
            }
        } catch (Exception) {
        }
        return;
    }

    public final void g(flix.com.vision.models.VideoSource p11)
    {
        if (!p11.requireMXPlayer) {
            if (!p11.requireVLC) {
                if ((p11.isSplitted) || ((!p11.isSplitable()) || (flix.com.vision.App.getInstance().s.getBoolean("pref_adult_zone_always_play_best", 1)))) {
                    String v4_13 = flix.com.vision.App.getInstance().s.getInt("player_index", 0);
                    if ((v4_13 <= null) || (v4_13 >= 4)) {
                        if (v4_13 != 4) {
                            this.h(p11);
                            return;
                        } else {
                            try {
                                flix.com.vision.App.getInstance().b = 1;
                                try {
                                    flix.com.vision.App.getInstance().n.addtoWatching(this.A);
                                } catch (android.content.Context v0_18) {
                                    v0_18.printStackTrace();
                                }
                                android.content.Context v11_13 = new android.content.Intent("android.intent.action.VIEW", android.net.Uri.parse(p11.streamUrl));
                                v11_13.setDataAndType(android.net.Uri.parse(p11.streamUrl), "video/mp4");
                                this.startActivity(v11_13);
                            } catch (android.content.Context v0_19) {
                                h5.h.makeToast(this, v0_19.getMessage(), 0);
                            }
                        }
                    } else {
                        android.content.Context v0_25 = this.A.getTitle();
                        if (this.A.isSeries()) {
                            android.content.Context v0_27 = A.y.r(v0_25, " - S");
                            v0_27.append(this.F);
                            v0_27.append("E");
                            v0_27.append(this.G);
                            v0_27.append(" - ");
                            v0_27.append(this.g0);
                            v0_25 = v0_27.toString();
                        }
                        try {
                            android.content.Intent v5_3 = p11;
                        } catch (Exception) {
                            v5_3 = p11;
                            androidx.media3.exoplayer.analytics.B.t(this.getBaseContext(), flix.com.vision.R$string.failed_to_load_external_player_make_sure, this.getBaseContext(), 1);
                            this.h(v5_3);
                        } catch (Exception) {
                        }
                        flix.com.vision.activities.LinksActivity.PlayExternal(v4_13, p11, v0_25, this.A, this, flix.com.vision.App.getInstance().s.getInt(this.U, -1));
                        return;
                    }
                } else {
                    android.content.Context v0_2 = this.getFragmentManager();
                    int v1_2 = flix.com.vision.dialog.c.newInstance(this, 0);
                    this.k0 = v1_2;
                    v1_2.setloading();
                    try {
                        this.k0.show(v0_2, "");
                    } catch (android.content.Context v0_4) {
                        v0_4.printStackTrace();
                    }
                    android.content.Context v0_6 = new Y4.c(this, this);
                    v0_6.setHindiM3uSpliCallBack(this);
                    v0_6.process(p11, p11.referer);
                }
            } else {
                android.content.Context v0_7 = this.getFragmentManager();
                flix.com.vision.dialog.c v3_0 = flix.com.vision.dialog.c.newInstance(this, 1);
                v3_0.setTitle(this.getString(flix.com.vision.R$string.play_with_vlc));
                v3_0.setMessage("This File Format can only be played with VLC. \nPlease make sure VLC is installed");
                v3_0.setButton1("CANCEL", new A4.s(8));
                v3_0.setButton2("PLAY WITH VLC", new flix.com.vision.activities.m0(this, p11, 4));
                try {
                    v3_0.show(v0_7, "");
                    return;
                } catch (android.content.Context v0_9) {
                    v0_9.printStackTrace();
                }
            }
        } else {
            android.content.Context v0_10 = this.getFragmentManager();
            flix.com.vision.dialog.c v3_1 = flix.com.vision.dialog.c.newInstance(this, 1);
            v3_1.setTitle(this.getString(flix.com.vision.R$string.play_with_mx_player));
            v3_1.setMessage("This File Format can only be played with MX Player. \nPlease make sure MX Player is installed");
            v3_1.setButton1("CANCEL", new A4.s(8));
            v3_1.setButton2("PLAY WITH MX Player", new flix.com.vision.activities.m0(this, p11, 3));
            try {
                v3_1.show(v0_10, "");
                return;
            } catch (android.content.Context v0_12) {
                v0_12.printStackTrace();
            }
        }
        return;
    }

    public final void h(flix.com.vision.models.VideoSource p6)
    {
        flix.com.vision.activities.k0 v0_19 = this.A.getTitle();
        if (this.A.isSeries()) {
            flix.com.vision.activities.k0 v0_27 = A.y.r(v0_19, " \u00b7 S");
            v0_27.append(this.F);
            v0_27.append("E");
            v0_27.append(this.G);
            v0_19 = v0_27.toString();
        }
        flix.com.vision.App.getInstance().b = 1;
        try {
            flix.com.vision.App.getInstance().n.addtoWatching(this.A);
        } catch (android.content.Intent v1_6) {
            v1_6.printStackTrace();
        }
        android.content.Intent v1_9 = new android.content.Intent(this, flix.com.vision.activities.player.SimpleVideoPlayer);
        v1_9.addFlags(335544320);
        v1_9.putExtra("mimeType", p6.mimeType);
        v1_9.putExtra("season_year", this.I);
        v1_9.putExtra("label", p6.label);
        v1_9.putExtra("movie", this.A);
        v1_9.putExtra("title", v0_19);
        v1_9.putExtra("language", p6.language);
        flix.com.vision.activities.k0 v0_25 = new java.util.ArrayList();
        if (!p6.isHindiDirect) {
            long v2_24 = this.z.iterator();
            while (v2_24.hasNext()) {
                flix.com.vision.models.VideoSource v3_10 = ((flix.com.vision.models.VideoSource) v2_24.next());
                if ((v3_10.streamable) && (!v3_10.requireVLC)) {
                    v0_25.add(v3_10);
                }
            }
        } else {
            long v2_26 = this.z.iterator();
            while (v2_26.hasNext()) {
                flix.com.vision.models.VideoSource v3_3 = ((flix.com.vision.models.VideoSource) v2_26.next());
                if ((v3_3.streamable) && ((v3_3.isHindiDirect) && (v3_3.isSplitted))) {
                    v0_25.add(v3_3);
                }
            }
            long v2_27 = this.j0;
            if (v2_27 != 0) {
                long v2_28 = v2_27.iterator();
                while (v2_28.hasNext()) {
                    flix.com.vision.models.VideoSource v3_1 = ((flix.com.vision.models.VideoSource) v2_28.next());
                    if ((v3_1.streamable) && ((v3_1.isHindiDirect) && (v3_1.isSplitted))) {
                        v0_25.add(v3_1);
                    }
                }
            }
        }
        v1_9.putExtra("current_index", v0_25.indexOf(p6));
        v1_9.putParcelableArrayListExtra("sources", v0_25);
        if ((this.A.isAnime()) || (this.A.drama)) {
            flix.com.vision.activities.k0 v0_32 = new StringBuilder("Episode ");
            v0_32.append(this.G);
            this.f0 = v0_32.toString();
        }
        v1_9.putExtra("title_episode", this.f0);
        v1_9.putExtra("season_number", this.F);
        v1_9.putExtra("episode_number", this.G);
        v1_9.putExtra("episode_count", this.H);
        v1_9.putExtra("episode", this.g0);
        flix.com.vision.activities.k0 v0_7 = this.h0;
        if (v0_7 <= null) {
            v0_7 = this.A.getDuration();
        }
        v1_9.putExtra("runtime", v0_7);
        v1_9.putExtra("streamUrl", p6.streamUrl);
        v1_9.putExtra("movie_id", this.U);
        if (h5.n.notNull(p6.referer)) {
            v1_9.putExtra("referer", p6.referer);
        }
        android.os.Handler v6_3 = this.A.certification;
        if ((v6_3 != null) && (!v6_3.isEmpty())) {
            android.os.Handler v6_6 = new StringBuilder();
            v6_6.append(this.A.certification);
            v6_6.append("");
            v1_9.putExtra("movie_rating", v6_6.toString());
        }
        android.os.Handler v6_9 = this.getIntent().getStringExtra("title_logo");
        if ((v6_9 == null) || (v6_9.isEmpty())) {
            android.os.Handler v6_11 = this.A.logoUrl;
            if ((v6_11 == null) || (v6_11.isEmpty())) {
                android.os.Handler v6_13 = this.A;
                if (v6_13.is_title_logo_available) {
                    v1_9.putExtra("title_logo", v6_13.logoUrl);
                }
            } else {
                v1_9.putExtra("title_logo", this.A.logoUrl);
            }
        } else {
            v1_9.putExtra("title_logo", v6_9);
        }
        android.os.Handler v6_17 = this.P;
        if ((v6_17 != null) && (v6_17.getVisibility() == 0)) {
            new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(new flix.com.vision.activities.k0(this, 5), 5000);
        }
        this.startActivity(v1_9);
        return;
    }

    public final void i(flix.com.vision.models.VideoSource p8)
    {
        if (!this.W) {
            flix.com.vision.activities.k0 v0_11 = this.A.getTitle();
            if (this.A.isSeries()) {
                flix.com.vision.activities.k0 v0_1 = A.y.r(v0_11, " \u00b7 S");
                v0_1.append(this.F);
                v0_1.append("E");
                v0_1.append(this.G);
                v0_11 = v0_1.toString();
            }
            flix.com.vision.App.getInstance().getClass();
            if (!p8.streamable) {
                android.content.Intent v1_6 = new android.content.Intent(this, flix.com.vision.activities.player.WebPlayerActivity);
                if ((p8.label.contains("FLIXVISION1")) || (p8.label.contains("CINEMAOS"))) {
                    v1_6 = new android.content.Intent(this, flix.com.vision.activities.player.WebPlayerActivitySuper);
                }
                long v2_16;
                if (this.A.getType() <= 2) {
                    v2_16 = this.A.getCover();
                } else {
                    v2_16 = this.A.getImage_url();
                }
                if (this.getResources().getConfiguration().orientation == 1) {
                    if (this.A.getImage_url() == null) {
                        v2_16 = this.A.getCover();
                    } else {
                        v2_16 = this.A.getImage_url().replace("w185", "w500").replace("w342", "w500");
                    }
                }
                String v3_9 = this.A;
                if (v3_9.is_title_logo_available) {
                    v1_6.putExtra("title_logo", v3_9.logoUrl);
                }
                String v3_12 = this.A.certification;
                if ((v3_12 != null) && (!v3_12.isEmpty())) {
                    String v3_15 = new StringBuilder();
                    v3_15.append(this.A.certification);
                    v3_15.append("");
                    v1_6.putExtra("movie_rating", v3_15.toString());
                }
                v1_6.putExtra("url", p8.streamUrl);
                v1_6.putExtra("move_clock", p8.move_clock_right);
                v1_6.putExtra("poster", v2_16);
                v1_6.putExtra("episode_number", this.G);
                v1_6.putExtra("season_number", this.F);
                v1_6.putExtra("title", v0_11);
                if ((this.A.isAnime()) || (this.A.drama)) {
                    android.os.Handler v8_11 = new StringBuilder("Episode ");
                    v8_11.append(this.G);
                    this.f0 = v8_11.toString();
                }
                v1_6.putExtra("title_episode", this.f0);
                v1_6.putExtra("movie_url", this.A.getUrl());
                v1_6.putExtra("movie", this.A);
                v1_6.putExtra("title_simple", this.A.getTitle());
                v1_6.putExtra("img_url", this.A.getImage_url());
                v1_6.putExtra("movie_url", this.A.getUrl());
                flix.com.vision.App.getInstance().b = 1;
                try {
                    flix.com.vision.App.getInstance().n.addtoWatching(this.A);
                } catch (android.os.Handler v8_26) {
                    v8_26.printStackTrace();
                }
                android.os.Handler v8_27 = this.h0;
                if (v8_27 <= null) {
                    v8_27 = this.A.getDuration();
                }
                v1_6.putExtra("runtime", v8_27);
                v1_6.putExtra("BIG_POSTER_URL", "");
                android.os.Handler v8_30 = this.P;
                if ((v8_30 != null) && (v8_30.getVisibility() == 0)) {
                    new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(new flix.com.vision.activities.k0(this, 2), 5000);
                }
                this.startActivity(v1_6);
                return;
            } else {
                this.g(p8);
                return;
            }
        } else {
            if ((p8.streamable) && (!p8.is_embed)) {
                this.k(p8);
                return;
            } else {
                android.widget.Toast.makeText(this, this.getString(flix.com.vision.R$string.embed_links_cannot_be_downloaded), 0).show();
                return;
            }
        }
    }

    public final void j(String p3, String p4, String p5, String p6)
    {
        this.f0 = p5;
        if ((this.K != null) && ((this.L != null) && (this.A.getType() == 1))) {
            if (p3.length() > 0) {
                try {
                    o4.D.get().load(p3).fit().centerCrop().into(this.K);
                } catch (android.widget.TextView v3_4) {
                    v3_4.printStackTrace();
                }
            }
            if (p4.length() > 0) {
                this.L.setText(p4);
            }
            if (p5.length() > 0) {
                android.widget.TextView v3_8 = this.M;
                String v4_2 = new StringBuilder("S");
                v4_2.append(this.F);
                v4_2.append("E");
                v4_2.append(this.G);
                v4_2.append(" \u00b7 ");
                v4_2.append(p5);
                v3_8.setText(v4_2.toString());
            }
            if ((p6 != null) && (p6.length() > 0)) {
                this.N.setText(p6);
            }
        }
        return;
    }

    public final void k(flix.com.vision.models.VideoSource p11)
    {
        boolean v2_7;
        boolean v2_2 = p11.label;
        if ((!p11.streamUrl.contains(".m3u8")) && ((!p11.streamUrl.contains("vixcloud")) && ((!p11.streamUrl.contains("vidplay")) && ((!p11.streamUrl.contains("filemoon")) && ((!p11.streamUrl.contains("etwatch")) && ((!p11.streamUrl.contains("vidrift")) && ((!p11.streamUrl.contains("rabbitstream")) && ((!p11.streamUrl.contains("streamingcommunity")) && ((!v2_2) || ((!v2_2.toUpperCase().contains("FVSTREAM")) || (p11.streamUrl.contains(".mp4")))))))))))) {
            v2_7 = 0;
        } else {
            v2_7 = 1;
        }
        String v3_22 = flix.com.vision.App.getInstance().s.getInt("pref_download_quality", 0);
        String v6_8 = new CharSequence[4];
        v6_8[0] = "Original (Best Quality)";
        v6_8[1] = "1080p (FHD)";
        v6_8[2] = "720p (HD)";
        v6_8[3] = "480p (SD)";
        int[] v5_5 = new int[] {2147483647, 1080, 720, 480});
        if (v3_22 > null) {
            String v3_23 = (v3_22 - 1);
            if ((v3_23 >= null) && (v3_23 < 4)) {
                if (v2_7) {
                    int v1_1 = v5_5[v3_23];
                    if (v1_1 != 2147483647) {
                        new Thread(new W4.c(this, p11, v1_1, 3)).start();
                        return;
                    } else {
                        this.e(p11, p11.streamUrl);
                        return;
                    }
                } else {
                    this.e(p11, p11.streamUrl);
                    return;
                }
            }
        }
        new e.r(new android.view.ContextThemeWrapper(this, flix.com.vision.R$style.AlertDialogCustom)).setTitle("Select Download Quality").setSingleChoiceItems(v6_8, -1, new flix.com.vision.activities.n0(this, v2_7, p11, v5_5)).show();
        return;
    }

    public final void l()
    {
        android.widget.TextView v0_0 = this.m;
        if (v0_0 != null) {
            int v2_2 = new StringBuilder("");
            v2_2.append(this.e0);
            v0_0.setText(v2_2.toString());
        }
        android.widget.TextView v0_1 = this.t;
        if ((v0_1 == null) || (this.z.addon_link_count <= 0)) {
            if (v0_1 != null) {
                v0_1.setVisibility(8);
            }
        } else {
            StringBuilder v3_4 = new StringBuilder();
            v3_4.append(this.z.addon_link_count);
            v3_4.append("");
            v0_1.setText(v3_4.toString());
            this.t.setVisibility(0);
        }
        android.widget.TextView v0_3 = this.s;
        if ((v0_3 != null) && (this.z.premium_link_count > 0)) {
            StringBuilder v3_9 = new StringBuilder();
            v3_9.append(this.z.premium_link_count);
            v3_9.append("");
            v0_3.setText(v3_9.toString());
        }
        if (this.d0) {
            android.widget.TextView v0_5 = this.s;
            if (v0_5 != null) {
                v0_5.setVisibility(0);
            }
        }
        return;
    }

    public void linkClicked(flix.com.vision.models.VideoSource p6, boolean p7)
    {
        if (p7 == null) {
            if ((this.R) || (flix.com.vision.App.getInstance().s.getBoolean("hint_auto_play_best_stream_shown", 0))) {
                this.i(p6);
                return;
            } else {
                flix.com.vision.App.getInstance().s.edit().putBoolean("hint_auto_play_best_stream_shown", 1).apply();
                android.app.FragmentManager v0_6 = this.getFragmentManager();
                flix.com.vision.dialog.c v2_1 = flix.com.vision.dialog.c.newInstance(this, 1);
                v2_1.setTitle(this.getString(flix.com.vision.R$string.auto_play_best_stream));
                v2_1.setMessage(this.getString(flix.com.vision.R$string.we_can_now_pick_the_best_stream_for_you_));
                v2_1.setButton1("Yes Activate Auto Play", new flix.com.vision.activities.m0(this, p6, p7, 1));
                v2_1.setButton2("Maybe Later", new flix.com.vision.activities.m0(this, p6, p7, 2));
                try {
                    v2_1.show(v0_6, "");
                    return;
                } catch (Exception v7_2) {
                    v7_2.printStackTrace();
                    this.i(p6);
                }
            }
        } else {
            if ((p6.streamable) && (!p6.is_embed)) {
                Exception v7_5 = this.getFragmentManager();
                android.app.FragmentManager v0_7 = flix.com.vision.dialog.c.newInstance(this, 1);
                v0_7.setTitle(this.getString(flix.com.vision.R$string.download_file));
                v0_7.setMessage(this.getString(flix.com.vision.R$string.do_you_want_to_download_this_file));
                v0_7.setButton1("Download", new flix.com.vision.activities.m0(this, p6, 0));
                v0_7.setButton2("Cancel", new A4.s(8));
                try {
                    v0_7.show(v7_5, "");
                    return;
                } catch (Exception v6_4) {
                    v6_4.printStackTrace();
                }
            } else {
                android.widget.Toast.makeText(this, this.getString(flix.com.vision.R$string.embed_links_cannot_be_downloaded), 0).show();
                return;
            }
        }
        return;
    }

    public void onActivityResult(int p12, int p13, android.content.Intent p14)
    {
        super.onActivityResult(p12, p13, p14);
        if (p12 != 6261) {
            if (p12 == 6565) {
                if (p13 != -1) {
                    if (p13 == null) {
                        h5.h.makeToast(this, this.getString(flix.com.vision.R$string.no_compatible_cpu_incorrect_vlc_abi_vari), 0);
                    } else {
                        if (p13 == 2) {
                            h5.h.makeToast(this, this.getString(flix.com.vision.R$string.connection_failed_to_audio_service), 0);
                            return;
                        } else {
                            if (p13 == 3) {
                                h5.h.makeToast(this, this.getString(flix.com.vision.R$string.error_with_hardware_acceleration_user_re), 0);
                                return;
                            } else {
                                if (p13 == 4) {
                                    h5.h.makeToast(this, this.getString(flix.com.vision.R$string.vlc_is_not_able_to_play_this_file_it_cou), 0);
                                    return;
                                } else {
                                    if (p13 == 5) {
                                        h5.h.makeToast(this, this.getString(flix.com.vision.R$string.vlc_continues_playback_but_for_audio_tra), 0);
                                        return;
                                    }
                                }
                            }
                        }
                    }
                } else {
                    if (p14 != null) {
                        android.content.SharedPreferences$Editor v12_39 = p14.getLongExtra("extra_position", -1);
                        if (v12_39 > 0) {
                            if ((((int) ((double) (((float) (100 * v12_39)) / ((float) (this.A.getDuration() * 60000))))) <= 95) || (this.A.isSeries())) {
                                android.content.SharedPreferences$Editor v14_22 = this.U;
                                if ((v14_22 != null) && (!v14_22.isEmpty())) {
                                    flix.com.vision.App.getInstance().s.edit().putInt(this.U, ((int) v12_39)).apply();
                                    return;
                                }
                            } else {
                                flix.com.vision.App.getInstance().n.markAsWatched(this.A);
                                flix.com.vision.App.getInstance().s.edit().remove(this.U).apply();
                                return;
                            }
                        }
                    }
                }
            }
        } else {
            if ((p13 == -1) && (p14 != null)) {
                android.content.SharedPreferences$Editor v12_2 = p14.getStringExtra("end_by");
                if (v12_2 != null) {
                    if (!v12_2.equals("user")) {
                        if ((v12_2.equals("playback_completion")) && (!this.A.isSeries())) {
                            flix.com.vision.App.getInstance().n.markAsWatched(this.A);
                            flix.com.vision.App.getInstance().s.edit().remove(this.U).apply();
                            h5.h.makeToast(this, this.getString(flix.com.vision.R$string.playback_completed_marking_as_watched), 0);
                            return;
                        }
                    } else {
                        android.content.SharedPreferences$Editor v12_15 = p14.getLongExtra("position", -1);
                        if (v12_15 > 0) {
                            if ((((int) ((double) (((float) (100 * v12_15)) / ((float) (this.A.getDuration() * 60000))))) <= 95) || (this.A.isSeries())) {
                                android.content.SharedPreferences$Editor v14_9 = this.U;
                                if ((v14_9 != null) && (!v14_9.isEmpty())) {
                                    flix.com.vision.App.getInstance().s.edit().putInt(this.U, ((int) v12_15)).apply();
                                    return;
                                }
                            } else {
                                flix.com.vision.App.getInstance().n.markAsWatched(this.A);
                                flix.com.vision.App.getInstance().s.edit().remove(this.U).apply();
                                return;
                            }
                        }
                    }
                }
            }
        }
        return;
    }

    public void onAdded()
    {
        S4.e v0_1 = new S4.e();
        v0_1.a = flix.com.vision.events.SystemEvent$ACTION.c;
        org.greenrobot.eventbus.EventBus.getDefault().post(v0_1);
        return;
    }

    public void onBackPressed()
    {
        java.util.HashSet v0_0 = this.y;
        if (v0_0 == null) {
            super.onBackPressed();
            org.greenrobot.eventbus.EventBus.getDefault().post(new flix.com.vision.helpers.f());
            if (flix.com.vision.api.alldebrid.AllDebridCommon.c) {
                java.util.HashSet v0_3 = flix.com.vision.api.alldebrid.AllDebridCommon.a;
                if ((v0_3 != null) && (v0_3.size() > 0)) {
                    flix.com.vision.App.deleteAllMagnetsAllDebrid();
                }
            }
            if (flix.com.vision.api.realdebrid.RealDebridCommon.e) {
                java.util.HashSet v0_6 = flix.com.vision.api.realdebrid.RealDebridCommon.d;
                if ((v0_6 != null) && (v0_6.size() > 0)) {
                    flix.com.vision.App.getInstance().deleteTorrentsRealDebridNew();
                }
            }
            if (L4.b.a) {
                java.util.HashSet v0_11 = L4.b.c;
                if ((v0_11 != null) && (v0_11.size() > 0)) {
                    java.util.HashSet v0_15 = L4.b.c.iterator();
                    while (v0_15.hasNext()) {
                        E4.a.deleteTorboxTorrent(((String) v0_15.next())).subscribeOn(io.reactivex.schedulers.Schedulers.io()).observeOn(io.reactivex.android.schedulers.AndroidSchedulers.mainThread()).subscribe(new R4.e(15), new R4.e(16));
                    }
                    L4.b.c.clear();
                }
            }
            if (I4.b.a) {
                java.util.HashSet v0_18 = I4.b.c;
                if ((v0_18 != null) && (v0_18.size() > 0)) {
                    E4.a.deleteOffcloudDownloads(I4.b.c).subscribeOn(io.reactivex.schedulers.Schedulers.io()).observeOn(io.reactivex.android.schedulers.AndroidSchedulers.mainThread()).subscribe(new R4.e(17), new R4.e(16));
                    I4.b.c.clear();
                }
            }
        } else {
            java.util.HashSet v0_13 = ((androidx.recyclerview.widget.LinearLayoutManager) v0_0.getLayoutManager());
            if ((v0_13 == null) || (v0_13.findFirstVisibleItemPosition() <= 0)) {
            } else {
                this.y.smoothScrollToPosition(0);
                java.util.HashSet v0_27 = this.c;
                if (v0_27 != null) {
                    v0_27.requestFocus();
                    return;
                }
            }
        }
        return;
    }

    public void onCreate(android.os.Bundle p21)
    {
        flix.com.vision.activities.LinksActivity v1 = this;
        h5.o.applyTheme(this);
        super.onCreate(p21);
        this.V = p21;
        this.W = this.getIntent().getBooleanExtra("is_download_mode", 0);
        if (p21 == null) {
            String v10_15 = flix.com.vision.App.J;
            if (v10_15 != null) {
                v10_15.clear();
            } else {
                flix.com.vision.App.J = new java.util.ArrayList();
            }
            if (flix.com.vision.App.getInstance().s.getBoolean("IS_RD_LOGGED_IN", 0)) {
                flix.com.vision.App.getInstance().refreshTokenRD();
            }
            if (flix.com.vision.App.getInstance().s.getBoolean("PREM_LOGGED_IN", 0)) {
                flix.com.vision.api.premiumize.PremiumizeCommon.a = 1;
                flix.com.vision.api.premiumize.PremiumizeCommon.b = flix.com.vision.App.getInstance().s.getString("prem_apikey", 0);
            }
            if (flix.com.vision.App.getInstance().s.getBoolean("ALL_DEBRID_LOGGED_IN", 0)) {
                flix.com.vision.api.alldebrid.AllDebridCommon.c = 1;
                flix.com.vision.api.alldebrid.AllDebridCommon.d = flix.com.vision.App.getInstance().s.getString("all_debrid_apikey", 0);
            }
        }
        flix.com.vision.App.C.clear();
        this.A = ((flix.com.vision.models.Movie) this.getIntent().getSerializableExtra("movie"));
        flix.com.vision.App.getInstance().s.getString("autoembed_url", "https://autoembed.co");
        flix.com.vision.api.realdebrid.RealDebridCommon.e = flix.com.vision.App.getInstance().s.getBoolean("IS_RD_LOGGED_IN", 0);
        android.widget.RelativeLayout v0_349 = this.A;
        if ((v0_349 == null) || (!v0_349.isSeries())) {
            this.setContentView(flix.com.vision.R$layout.activity_links_movies);
        } else {
            this.setContentView(flix.com.vision.R$layout.activity_links);
        }
        this.Y = new android.os.Handler();
        this.Z = new flix.com.vision.activities.k0(this, 7);
        flix.com.vision.App.getInstance().s.getInt("mouse_toggle_mode", 0);
        this.w = android.graphics.Typeface.createFromAsset(this.getAssets(), "fonts/pproduct_sans_rregular.ttf");
        this.x = android.graphics.Typeface.createFromAsset(this.getAssets(), "fonts/product_sans_bold.ttf");
        this.v = new h5.i();
        org.greenrobot.eventbus.EventBus.getDefault().register(this);
        this.E = ((android.widget.ImageView) this.findViewById(flix.com.vision.R$id.settings_image_view));
        android.widget.RelativeLayout v0_125 = flix.com.vision.App.getInstance().s.getBoolean("pref_auto_play_best_stream", 0);
        this.R = v0_125;
        if (v0_125 != null) {
            this.S = System.currentTimeMillis();
        }
        this.P = ((android.widget.RelativeLayout) this.findViewById(flix.com.vision.R$id.autoplay_loading_overlay));
        this.Q = ((android.widget.ImageView) this.findViewById(flix.com.vision.R$id.autoplay_loading_logo));
        if (this.R) {
            android.widget.RelativeLayout v0_134 = this.P;
            if (v0_134 != null) {
                v0_134.setVisibility(0);
                this.T = android.view.animation.AnimationUtils.loadAnimation(this.getApplicationContext(), flix.com.vision.R$anim.fade_in_infinite);
                android.widget.RelativeLayout v0_138 = this.A;
                if (v0_138 == null) {
                    android.widget.RelativeLayout v0_141 = this.A;
                    if ((v0_141 == null) || ((!v0_141.is_title_logo_available) || (v0_141.logoUrl == null))) {
                        if ((v0_141 != null) && (v0_141.getImage_url() != null)) {
                            o4.D.get().load(this.A.getImage_url()).into(this.Q);
                        }
                    } else {
                        o4.D.get().load(this.A.logoUrl).into(this.Q);
                    }
                } else {
                    android.widget.RelativeLayout v0_139 = v0_138.logoUrl;
                    if ((v0_139 == null) || (v0_139.isEmpty())) {
                    } else {
                        o4.D.get().load(this.A.logoUrl).into(this.Q);
                    }
                }
                this.Q.startAnimation(this.T);
                new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(new flix.com.vision.activities.k0(this, 9), 12000);
            }
        }
        this.c = ((android.widget.LinearLayout) this.findViewById(flix.com.vision.R$id.settings_button_movies_page));
        this.f = ((android.widget.RelativeLayout) this.findViewById(flix.com.vision.R$id.stop_rd_fetch_button));
        android.widget.RelativeLayout v0_159 = this.findViewById(flix.com.vision.R$id.addons_button_links_act);
        if (v0_159 != null) {
            v0_159.setOnClickListener(new flix.com.vision.activities.j0(this, 5));
            v0_159.setOnFocusChangeListener(new D4.u0(this, ((android.widget.ImageView) this.findViewById(flix.com.vision.R$id.addons_button_imageview)), v0_159, 1));
        }
        this.y = ((androidx.recyclerview.widget.RecyclerView) this.findViewById(flix.com.vision.R$id.listview_links));
        this.s = ((android.widget.TextView) this.findViewById(flix.com.vision.R$id.links_act_page_title_rd));
        this.t = ((android.widget.TextView) this.findViewById(flix.com.vision.R$id.links_act_page_title_addon));
        this.K = ((android.widget.ImageView) this.findViewById(flix.com.vision.R$id.mini_poster));
        this.C = ((android.widget.ImageView) this.findViewById(flix.com.vision.R$id.refresh_button_imageview));
        this.m = ((android.widget.TextView) this.findViewById(flix.com.vision.R$id.links_act_page_title));
        this.n = ((android.widget.TextView) this.findViewById(flix.com.vision.R$id.links_act_reload_text));
        this.D = ((android.widget.ImageView) this.findViewById(flix.com.vision.R$id.settings_button_imageview));
        this.d = ((android.widget.RelativeLayout) this.findViewById(flix.com.vision.R$id.settings_button_links_act));
        this.j = ((android.widget.TextView) this.findViewById(flix.com.vision.R$id.links_act__settings_text));
        this.L = ((android.widget.TextView) this.findViewById(flix.com.vision.R$id.plot_text));
        this.e = ((android.widget.RelativeLayout) this.findViewById(flix.com.vision.R$id.reload_button_links_act));
        this.u = ((com.github.ybq.android.spinkit.SpinKitView) this.findViewById(flix.com.vision.R$id.spin_kit_2));
        this.findViewById(flix.com.vision.R$id.left_panel);
        this.M = ((android.widget.TextView) this.findViewById(flix.com.vision.R$id.episode_title));
        this.N = ((android.widget.TextView) this.findViewById(flix.com.vision.R$id.aired_on));
        this.z = new flix.com.vision.models.MySourceArrayList(this);
        this.J = ((android.widget.ImageView) this.findViewById(flix.com.vision.R$id.background_image));
        if (p21 != null) {
            android.widget.RelativeLayout v0_212 = this.u;
            if (v0_212 != null) {
                v0_212.setVisibility(8);
                this.f.setVisibility(8);
            }
        }
        android.widget.RelativeLayout v0_215 = new D4.X0(this, this.z);
        this.B = v0_215;
        v0_215.setHasStableIds(1);
        this.y.setAdapter(this.B);
        this.y.setLayoutManager(new flix.com.vision.helpers.CenterLayoutManager(this, 1, 0));
        androidx.media3.exoplayer.analytics.B.v(this.y, 8);
        if (this.E != null) {
            this.c.setOnFocusChangeListener(new flix.com.vision.activities.i0(this, 0));
        }
        android.widget.RelativeLayout v0_221 = this.c;
        if (v0_221 != null) {
            v0_221.setOnClickListener(new flix.com.vision.activities.j0(this, 0));
        }
        android.widget.RelativeLayout v0_222 = this.A;
        if (v0_222 != null) {
            android.widget.RelativeLayout v0_225;
            if (v0_222.getType() <= 2) {
                v0_225 = this.A.getCover();
            } else {
                v0_225 = this.A.getImage_url();
            }
            if ((this.getResources().getConfiguration().orientation == 1) && (this.A.getImage_url() != null)) {
                v0_225 = this.A.getImage_url().replace("w185", "w500").replace("w342", "w500");
            }
            try {
                o4.D.get().load(v0_225).fit().centerCrop().into(this.J);
            } catch (android.widget.RelativeLayout v0_233) {
                v0_233.printStackTrace();
            }
            if (this.A.isSeries()) {
                android.widget.RelativeLayout v0_236 = this.O;
                if (v0_236 != null) {
                    v0_236.dispose();
                }
                android.widget.RelativeLayout v0_238 = new StringBuilder();
                v0_238.append(this.getIntent().getIntExtra("episode_id", -1));
                v0_238.append("");
                android.widget.RelativeLayout v0_239 = v0_238.toString();
                long v12_3 = new StringBuilder();
                v12_3.append(this.A.getMovieId());
                v12_3.append("");
                flix.com.vision.models.Movie v4_21 = v12_3.toString();
                int v5_4 = new StringBuilder();
                v5_4.append(this.getIntent().getIntExtra("season", -1));
                v5_4.append("");
                this.O = E4.a.getEpisode(this, v4_21, v5_4.toString(), v0_239).subscribeOn(io.reactivex.schedulers.Schedulers.newThread()).observeOn(io.reactivex.android.schedulers.AndroidSchedulers.mainThread()).subscribe(new flix.com.vision.activities.W1(this, 3), new R4.e(16));
            }
            if ((this.A.isSeries()) || ((this.A.isAnime()) || (this.A.drama))) {
                this.F = this.getIntent().getIntExtra("season", 0);
                this.G = this.getIntent().getIntExtra("episode_number", 0);
                this.I = this.getIntent().getStringExtra("season_year");
                this.H = this.getIntent().getIntExtra("episode_count", 0);
                this.A.season = A.y.k(new StringBuilder(), this.F, "");
            }
            try {
                if (p21 != null) {
                    this.z.addAll(p21.getParcelableArrayList("sources"));
                    this.B.notifyDataSetChanged();
                    this.y.setItemAnimator(0);
                    android.widget.RelativeLayout v0_263 = this.i0;
                    if (v0_263 != null) {
                        android.widget.RelativeLayout v0_264 = v0_263.findItem(flix.com.vision.R$id.action_count);
                        if (v0_264 != null) {
                            flix.com.vision.models.VideoSource v2_61 = new StringBuilder();
                            v2_61.append(this.z.size());
                            v2_61.append("");
                            v0_264.setTitle(v2_61.toString());
                        }
                    }
                } else {
                    if (this.A.getType() != 3) {
                        if (!this.A.isDrama()) {
                            if (!flix.com.vision.App.getInstance().s.getBoolean("pref_show_debrid_links_only", 0)) {
                                android.widget.RelativeLayout v0_274 = flix.com.vision.App.getInstance().s.getBoolean("hindi_include_english", 1);
                                if (this.A.getType() != 0) {
                                    if ((this.A.getMovieId() > 0) || ((this.A.getImdbID() != null) && (!this.A.getImdbID().isEmpty()))) {
                                        if ((this.A.getImdbID() == null) || (this.A.getImdbID().isEmpty())) {
                                            String.valueOf(this.A.getMovieId());
                                        } else {
                                            this.A.getImdbID();
                                        }
                                    }
                                    if ((this.A.getImdbID() != null) && (this.A.getImdbID().length() > 0)) {
                                        new android.os.Handler().postDelayed(new flix.com.vision.activities.k0(this, 4), 2000);
                                    }
                                    if ((flix.com.vision.api.realdebrid.RealDebridCommon.e) || ((flix.com.vision.api.premiumize.PremiumizeCommon.a) || ((flix.com.vision.api.alldebrid.AllDebridCommon.c) || ((L4.b.a) || (I4.b.a))))) {
                                        new Z4.u(this, this.A, this).process(1, v1.F, v1.G);
                                        new a5.l(this, this.A, this).process(this.F, this.G, 1);
                                        new Z4.k(this, v1.A, this).process(this.F, this.G);
                                        new Z4.b(v1, v1.A, v1).process(this.F, this.G);
                                    }
                                    android.widget.RelativeLayout v0_310;
                                    android.widget.RelativeLayout v0_309 = this.A;
                                    if (v0_309.seasons == null) {
                                        v0_310 = 0;
                                    } else {
                                        v0_310 = v0_309.getSeason_count();
                                    }
                                    new flix.com.vision.processors.english.O(this, this.A, this).process(this.F, this.G, v0_310, this.A.last_air_date);
                                    new flix.com.vision.processors.english.B(this, this.A, this).process(v1.F, v1.G);
                                    new flix.com.vision.extractors.VixSrcExtractor(this, this, this.A).extractEpisode(this.F, this.G);
                                    new flix.com.vision.processors.english.E(this, this.A, this).process(this.F, this.G);
                                    new flix.com.vision.processors.english.t(this, v1.A, this).process(this.F, this.G);
                                    new flix.com.vision.processors.english.F(v1, v1.A, v1).process(this.F, this.G);
                                    new flix.com.vision.processors.english.v(this, v1.A, this).process(this.F, this.G);
                                    new flix.com.vision.processors.english.Q(this, v1.A, this).process(this.F, this.G);
                                    this.A.getMovieId();
                                    if ((this.A.getImdbID() != null) && (this.A.getImdbID().length() > 0)) {
                                        android.widget.RelativeLayout v0_332 = new StringBuilder("https://vidsrc.sh/embed/tv/");
                                        v0_332.append(this.A.getImdbID());
                                        v0_332.append("/");
                                        v0_332.append(this.F);
                                        v0_332.append("/");
                                        android.widget.RelativeLayout v0_333 = A.y.k(v0_332, this.G, "/");
                                        int v6_19 = new flix.com.vision.models.VideoSource();
                                        v6_19.streamUrl = v0_333;
                                        v6_19.label = "1080p - 720p - 480p [FLIXVISION5-1]";
                                        v6_19.is_embed = 1;
                                        this.z.add(v6_19);
                                        android.widget.RelativeLayout v0_337 = new StringBuilder("https://vixsrc.to/tv/");
                                        v0_337.append(this.A.getImdbID());
                                        v0_337.append("/");
                                        v0_337.append(this.F);
                                        v0_337.append("/");
                                        v0_337.append(this.G);
                                        android.widget.RelativeLayout v0_338 = v0_337.toString();
                                        int v6_26 = new flix.com.vision.models.VideoSource();
                                        v6_26.streamUrl = v0_338;
                                        v6_26.label = "1080p - 720p - 480p - [VIDRIFT]";
                                        v6_26.is_embed = 1;
                                        this.z.add(v6_26);
                                        android.widget.RelativeLayout v0_341 = new flix.com.vision.models.VideoSource();
                                        int v5_15 = new StringBuilder("https://watched.cx/tv/");
                                        v5_15.append(this.A.getMovieId());
                                        v5_15.append("?s=");
                                        v5_15.append(this.F);
                                        v5_15.append("&e=");
                                        v5_15.append(this.G);
                                        v0_341.streamUrl = v5_15.toString();
                                        v0_341.label = "1080p - 720p - 480p - [WATCHED.CX]";
                                        v0_341.is_embed = 1;
                                        this.z.add(v0_341);
                                        android.widget.RelativeLayout v0_343 = new flix.com.vision.models.VideoSource();
                                        int v5_20 = new StringBuilder("https://7movies.ws/tv/");
                                        v5_20.append(this.A.getMovieId());
                                        v5_20.append("/watch?season=");
                                        v5_20.append(this.F);
                                        v5_20.append("&episode=");
                                        v5_20.append(this.G);
                                        v0_343.streamUrl = v5_20.toString();
                                        v0_343.label = "1080p - 720p - 480p - [7MOVIES.WS]";
                                        v0_343.is_embed = 1;
                                        this.z.add(v0_343);
                                        android.widget.RelativeLayout v0_345 = new StringBuilder("https://vidsrc.cc/v2/embed/tv/");
                                        v0_345.append(this.A.getImdbID());
                                        v0_345.append("/");
                                        v0_345.append(this.F);
                                        v0_345.append("/");
                                        v0_345.append(this.G);
                                        android.widget.RelativeLayout v0_346 = v0_345.toString();
                                        flix.com.vision.models.VideoSource v2_101 = new flix.com.vision.models.VideoSource();
                                        v2_101.streamUrl = v0_346;
                                        v2_101.label = "1080p - 720p - 480p - [FLIXER]";
                                        v2_101.is_embed = 1;
                                        this.z.add(v2_101);
                                    }
                                } else {
                                    if ((this.A.getMovieId() > 0) || ((this.A.getImdbID() != null) && (!this.A.getImdbID().isEmpty()))) {
                                        if ((this.A.getImdbID() == null) || (this.A.getImdbID().isEmpty())) {
                                            String.valueOf(this.A.getMovieId());
                                        } else {
                                            this.A.getImdbID();
                                        }
                                    }
                                    if ((this.A.getImdbID() != null) && (this.A.getImdbID().length() > 0)) {
                                        new android.os.Handler().postDelayed(new flix.com.vision.activities.k0(this, 3), 2000);
                                        flix.com.vision.models.VideoSource v2_124 = new StringBuilder("https://vidsrc-embed.ru/embed/movie/");
                                        v2_124.append(this.A.getImdbID());
                                        flix.com.vision.models.VideoSource v2_125 = v2_124.toString();
                                        int v6_45 = new flix.com.vision.models.VideoSource();
                                        v6_45.streamUrl = v2_125;
                                        v6_45.label = "1080p - 720p - 480p - [FLIXVISION1-1]";
                                        v6_45.is_embed = 1;
                                        this.z.add(v6_45);
                                        flix.com.vision.models.VideoSource v2_129 = new StringBuilder("https://vixsrc.to/movie/");
                                        v2_129.append(this.A.getImdbID());
                                        flix.com.vision.models.VideoSource v2_130 = v2_129.toString();
                                        int v6_50 = new flix.com.vision.models.VideoSource();
                                        v6_50.streamUrl = v2_130;
                                        v6_50.label = "1080p - 720p - 480p - [FLIXVISION1-11]";
                                        v6_50.is_embed = 1;
                                        this.z.add(v6_50);
                                        flix.com.vision.models.VideoSource v2_134 = new StringBuilder("https://embed.vidrift.net/embed/movie/");
                                        v2_134.append(this.A.getMovieId());
                                        flix.com.vision.models.VideoSource v2_135 = v2_134.toString();
                                        int v6_55 = new flix.com.vision.models.VideoSource();
                                        v6_55.streamUrl = v2_135;
                                        v6_55.label = "1080p - 720p - 480p - [VIDRIFT]";
                                        v6_55.is_embed = 1;
                                        this.z.add(v6_55);
                                        flix.com.vision.models.VideoSource v2_138 = new StringBuilder("https://flixer.gd/watch/movie/");
                                        v2_138.append(this.A.getMovieId());
                                        flix.com.vision.models.VideoSource v2_139 = v2_138.toString();
                                        int v5_32 = new flix.com.vision.models.VideoSource();
                                        v5_32.streamUrl = v2_139;
                                        v5_32.label = "1080p - 720p - 480p - [FLIXER]";
                                        v5_32.is_embed = 1;
                                        this.z.add(v5_32);
                                        flix.com.vision.models.VideoSource v2_142 = new StringBuilder("https://cno.to/watch/");
                                        v2_142.append(this.A.getMovieId());
                                        v2_142.append("?v=3");
                                        flix.com.vision.models.VideoSource v2_143 = v2_142.toString();
                                        flix.com.vision.models.Movie v4_35 = new flix.com.vision.models.VideoSource();
                                        v4_35.streamUrl = v2_143;
                                        v4_35.label = "1080p \u00b7 [CDNAUTO] \u00b7 [EMBED] \u00b7 ENGLISH";
                                        v4_35.is_embed = 1;
                                        this.z.add(0, v4_35);
                                    }
                                    if (flix.com.vision.App.getInstance().s.getBoolean("pref_show_hindi_dubbed", 0)) {
                                        new d5.f(this, this.A, this).process();
                                        new d5.h(this, this.A, this).process();
                                        new d5.b(this, this.A, this).process();
                                        new d5.d(this, this.A, this).process();
                                    }
                                    if (v0_274 != null) {
                                        if ((flix.com.vision.api.realdebrid.RealDebridCommon.e) || ((flix.com.vision.api.premiumize.PremiumizeCommon.a) || ((flix.com.vision.api.alldebrid.AllDebridCommon.c) || ((L4.b.a) || (I4.b.a))))) {
                                            new Z4.p(this, this.A, this).process(1);
                                            new a5.h(this, this.A, this).process(1);
                                            new Z4.f(this, this.A, this).process(1);
                                            new Z4.a(this, this.A, this).process(1);
                                        }
                                        new flix.com.vision.processors.english.K(this, this.A, this).process();
                                        new flix.com.vision.processors.english.B(this, this.A, this).process();
                                        new flix.com.vision.extractors.VixSrcExtractor(this, this, this.A).extract();
                                        new flix.com.vision.processors.english.E(this, this.A, this).process();
                                        new flix.com.vision.processors.english.t(this, this.A, this).process();
                                        new flix.com.vision.processors.english.F(this, this.A, this).process();
                                        new flix.com.vision.processors.english.v(this, this.A, this).process();
                                        new flix.com.vision.processors.english.Q(this, this.A, this).process();
                                    }
                                }
                            } else {
                                if (!this.A.isSeries()) {
                                    new c5.f(this, this, flix.com.vision.App.getInstance().s.getString("pref_ml_host", this.getString(flix.com.vision.R$string.ml_host))).process(this.A.getImdbID());
                                    if ((flix.com.vision.api.realdebrid.RealDebridCommon.e) || ((flix.com.vision.api.premiumize.PremiumizeCommon.a) || ((flix.com.vision.api.alldebrid.AllDebridCommon.c) || ((L4.b.a) || (I4.b.a))))) {
                                        new Z4.p(this, this.A, this).process(1);
                                        new a5.h(this, this.A, this).process(1);
                                        new Z4.f(this, this.A, this).process(1);
                                    }
                                } else {
                                    if ((this.A.getImdbID() != null) && (this.A.getImdbID().length() > 0)) {
                                        new c5.l(this, this, flix.com.vision.App.getInstance().s.getString("pref_ml_host", this.getString(flix.com.vision.R$string.ml_host))).process(v1.A.getImdbID(), v1.F, this.G);
                                    }
                                    if ((flix.com.vision.api.realdebrid.RealDebridCommon.e) || ((flix.com.vision.api.premiumize.PremiumizeCommon.a) || ((flix.com.vision.api.alldebrid.AllDebridCommon.c) || ((L4.b.a) || (I4.b.a))))) {
                                        new Z4.u(this, this.A, this).process(v1.F, v1.G, 1);
                                        new a5.l(this, this.A, this).process(this.F, this.G, 1);
                                        new Z4.k(this, v1.A, this).process(this.F, this.G);
                                    }
                                }
                            }
                        } else {
                            new b5.b(this, this.A, this).process(this.getIntent().getStringExtra("url"));
                        }
                    } else {
                        android.widget.RelativeLayout v0_68 = this.getIntent().getStringExtra("url");
                        if (v0_68 != null) {
                            v0_68 = v0_68.replace("www9.gogoanime.io", "gogoanime.pe").replace("gogoanime.io", "gogoanime.pe");
                        }
                        this.G = this.getIntent().getIntExtra("episode_number", 0);
                        if (v0_68 != null) {
                            new flix.com.vision.processors.english.b(this, this, this.A).Process(v0_68);
                        }
                    }
                }
            } catch (Exception) {
            }
            android.widget.RelativeLayout v0_71 = this.A;
            if (v0_71 != null) {
                if (v0_71.isSeries()) {
                    android.widget.RelativeLayout v0_74 = new StringBuilder();
                    v0_74.append(this.A.getMovieId());
                    v0_74.append("");
                    v0_74.append(this.F);
                    v0_74.append("");
                    v0_74.append(this.G);
                    this.U = v0_74.toString();
                } else {
                    android.widget.RelativeLayout v0_78 = new StringBuilder();
                    v0_78.append(this.A.getMovieId());
                    v0_78.append("");
                    this.U = v0_78.toString();
                }
            }
            this.y.requestFocus();
            android.widget.RelativeLayout v0_81 = this.n;
            if (v0_81 != null) {
                this.v.applyFontToView(v0_81, this.w);
            }
            android.widget.RelativeLayout v0_82 = this.j;
            if (v0_82 != null) {
                this.v.applyFontToView(v0_82, this.w);
            }
            android.widget.RelativeLayout v0_83 = this.m;
            if (v0_83 != null) {
                this.v.applyFontToView(v0_83, this.w);
                if (this.W) {
                    this.m.setText("Select a link to Download");
                }
            }
            this.v.applyFontToView(this.L, this.w);
            v1.v.applyFontToView(v1.M, v1.x);
            v1.v.applyFontToView(v1.N, v1.w);
            android.widget.RelativeLayout v0_91 = this.d;
            if (v0_91 != null) {
                v0_91.setOnClickListener(new flix.com.vision.activities.j0(this, 1));
            }
            if (this.e != null) {
                new android.os.Handler().postDelayed(new flix.com.vision.activities.k0(this, 0), 10000);
                this.e.setOnFocusChangeListener(new flix.com.vision.activities.i0(this, 1));
                this.d.setOnFocusChangeListener(new flix.com.vision.activities.i0(this, 2));
            }
            android.widget.RelativeLayout v0_98 = this.f;
            if (v0_98 != null) {
                v0_98.setOnClickListener(new flix.com.vision.activities.j0(this, 4));
            }
            if (flix.com.vision.api.realdebrid.RealDebridCommon.e) {
                android.widget.RelativeLayout v0_104 = 1;
            } else {
                if (flix.com.vision.api.alldebrid.AllDebridCommon.c) {
                } else {
                    if (flix.com.vision.api.premiumize.PremiumizeCommon.a) {
                    } else {
                        if (L4.b.a) {
                        } else {
                            if (!I4.b.a) {
                                v0_104 = 0;
                            }
                        }
                    }
                }
            }
            this.X = v0_104;
            if (v0_104 != null) {
                android.widget.RelativeLayout v0_106 = this.A;
                if (v0_106 != null) {
                    if (!v0_106.isAnime()) {
                        if (!this.A.isDrama()) {
                            android.widget.RelativeLayout v0_110 = this.f;
                            if (v0_110 != null) {
                                v0_110.setVisibility(0);
                            }
                        }
                    }
                }
            }
            if (!flix.com.vision.App.getInstance().s.getBoolean("hint_stream_addons_shown", 0)) {
                flix.com.vision.App.getInstance().s.edit().putBoolean("hint_stream_addons_shown", 1).apply();
                new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(new flix.com.vision.activities.k0(this, 8), 3000);
            }
        }
        return;
    }

    public boolean onCreateOptionsMenu(android.view.Menu p3)
    {
        this.getMenuInflater().inflate(flix.com.vision.R$menu.links, p3);
        this.i0 = p3;
        return 1;
    }

    public void onMessageEvent(S4.c p1)
    {
        throw 0;
    }

    public void onMessageEvent(S4.e p4)
    {
        try {
            android.os.Handler v4_1 = p4.a;
        } catch (Exception) {
            return;
        }
        if ((v4_1 != flix.com.vision.events.SystemEvent$ACTION.b) && (v4_1 != flix.com.vision.events.SystemEvent$ACTION.c)) {
            return;
        } else {
            java.util.Collections.sort(this.z);
            java.util.Collections.sort(flix.com.vision.App.C);
            this.B.notifyDataSetChanged();
            this.y.setItemAnimator(0);
            android.os.Handler v4_3 = this.u;
            if (v4_3 != null) {
                v4_3.setVisibility(0);
            }
            if (flix.com.vision.api.realdebrid.RealDebridCommon.e) {
                android.os.Handler v4_5 = this.f;
                if (v4_5 != null) {
                    v4_5.setVisibility(0);
                }
            }
            this.Y.removeCallbacks(this.Z);
            if (!this.X) {
                long v1_1 = 12000;
            } else {
                v1_1 = 35000;
            }
            this.Y.postDelayed(this.Z, v1_1);
            this.l();
            return;
        }
    }

    public void onMessageEvent(flix.com.vision.models.VideoSource p2)
    {
        if (p2.streamable) {
            if ((!p2.isStremioAddon) && ((!p2.isPremiumize) && ((!p2.isRealDebrid) && ((!p2.isAllDebrid) && ((!p2.isTorbox) && (!p2.isOffCloud)))))) {
                this.e0 = (this.e0 + 1);
            }
            if (this.R) {
                this.f(p2);
            }
        }
        this.z.add(p2);
        flix.com.vision.App.C.add(p2);
        this.l();
        return;
    }

    public boolean onOptionsItemSelected(android.view.MenuItem p4)
    {
        if (p4.getItemId() != flix.com.vision.R$id.action_downloads) {
            if (p4.getItemId() == 16908332) {
                this.finish();
                return 1;
            } else {
                return 1;
            }
        } else {
            this.startActivity(new android.content.Intent(this, flix.com.vision.activities.DownloadsActivity));
            return 1;
        }
    }

    public void onPause()
    {
        super.onPause();
        this.a.removeCallbacks(this.b);
        return;
    }

    public boolean onPrepareOptionsMenu(android.view.Menu p7)
    {
        android.view.MenuItem v0_1 = p7.findItem(flix.com.vision.R$id.action_downloads);
        if (v0_1 != null) {
            int v1 = 0;
            try {
                java.util.Iterator v2_0 = flix.com.vision.App.getInstance().n.getDownloads().iterator();
            } catch (Exception) {
                v0_1.setVisible(v1);
            }
            while (v2_0.hasNext()) {
                boolean v3_2 = ((flix.com.vision.models.DownloadInfo) v2_0.next());
                if ((v3_2.progress < 100) && ((!"Failed".equalsIgnoreCase(v3_2.status)) && (!"Completed".equalsIgnoreCase(v3_2.status)))) {
                    v1 = 1;
                    break;
                }
            }
        }
        return super.onPrepareOptionsMenu(p7);
    }

    public void onResume()
    {
        this.resetInactivityTimer();
        if ((this.V == null) && (flix.com.vision.App.getInstance().b)) {
            String v1_1 = new StringBuilder();
            v1_1.append(this.A.getMovieId());
            v1_1.append("");
            if ((((int) ((double) (((float) (flix.com.vision.App.getInstance().s.getInt(v1_1.toString(), -1) * 100)) / ((float) (this.A.getDuration() * 60000))))) > 95) && (!this.A.isSeries())) {
                flix.com.vision.App.getInstance().n.markAsWatched(this.A);
                flix.com.vision.App.getInstance().s.edit().remove(this.U).apply();
            }
        }
        super.onResume();
        return;
    }

    public void onSaveInstanceState(android.os.Bundle p3)
    {
        super.onSaveInstanceState(p3);
        p3.putParcelableArrayList("sources", this.z);
        return;
    }

    public void resetInactivityTimer()
    {
        android.os.Handler v0 = this.a;
        flix.com.vision.activities.k0 v1 = this.b;
        v0.removeCallbacks(v1);
        long v2_5 = flix.com.vision.App.getInstance().s.getInt("pref_screensaver_timer", 5);
        if (v2_5 > 0) {
            v0.postDelayed(v1, (((long) (v2_5 * 60)) * 1000));
        }
        return;
    }

    public void unlockLinkAllRebrid(flix.com.vision.models.VideoSource p4)
    {
        if (flix.com.vision.App.isADSupported(p4.streamUrl)) {
            p4.streamUrl.contains("rapidgator.net");
            E4.a.unlockLinkAllDebrid(p4.streamUrl).observeOn(io.reactivex.android.schedulers.AndroidSchedulers.mainThread()).subscribeOn(io.reactivex.schedulers.Schedulers.newThread()).subscribe(new flix.com.vision.activities.l0(this, p4, 0), new R4.e(16));
            return;
        } else {
            return;
        }
    }
}
