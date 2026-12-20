package flix.com.vision.processors.english;
public abstract class m {
    public U4.f callBack;
    android.content.Context context;
    public String domain;
    java.util.ArrayDeque ids;
    public int max_page;
    flix.com.vision.models.Movie movie;
    io.reactivex.disposables.Disposable request_all_debrid;
    boolean shouldSearch;
    public flix.com.vision.processors.english.BaseProcessor$TorrentServiceType torrentServiceType;

    public m()
    {
        this.max_page = 5;
        this.domain = "";
        this.ids = new java.util.ArrayDeque();
        return;
    }

    public static String[] b(com.google.gson.JsonObject p14)
    {
        if (p14.has("files")) {
            String[] v14_4 = p14.getAsJsonArray("files");
            int v1_1 = 0;
            boolean v5_0 = 0;
            String v6_0 = 0;
            long v7 = 0;
            while (v5_0 < v14_4.size()) {
                long v12_2;
                com.google.gson.JsonObject v9_2 = v14_4.get(v5_0).getAsJsonObject();
                if (!v9_2.has("name")) {
                    v12_2 = "";
                } else {
                    v12_2 = v9_2.get("name").getAsString().toLowerCase();
                }
                if ((v12_2.endsWith(".mp4")) || ((v12_2.endsWith(".mkv")) || (v12_2.endsWith(".avi")))) {
                    long v11_1;
                    if (!v9_2.has("size")) {
                        v11_1 = 0;
                    } else {
                        v11_1 = v9_2.get("size").getAsLong();
                    }
                    if (v11_1 > v7) {
                        if (!v9_2.has("id")) {
                            v6_0 = String.valueOf(v5_0);
                        } else {
                            v6_0 = v9_2.get("id").getAsString();
                        }
                        v7 = v11_1;
                    }
                }
                v5_0++;
            }
            if ((v6_0 == null) && (v14_4.size() > 0)) {
                while (v1_1 < v14_4.size()) {
                    long v12_0;
                    String v0_4 = v14_4.get(v1_1).getAsJsonObject();
                    if (!v0_4.has("size")) {
                        v12_0 = 0;
                    } else {
                        v12_0 = v0_4.get("size").getAsLong();
                    }
                    if (v12_0 > v7) {
                        String v0_5;
                        if (!v0_4.has("id")) {
                            v0_5 = String.valueOf(v1_1);
                        } else {
                            v0_5 = v0_4.get("id").getAsString();
                        }
                        v6_0 = v0_5;
                        v7 = v12_0;
                    }
                    v1_1++;
                }
            }
            if (v6_0 != null) {
                return new String[] {v6_0, String.valueOf(v7)});
            }
        }
        return 0;
    }

    public static boolean isEnglishlang(String p9, String p10)
    {
        if ((p9 != null) && (p9.length() >= 10)) {
            String v9_1 = p9.toLowerCase();
            String[] v1_1 = flix.com.vision.helpers.h.w;
            int v2_1 = v1_1.length;
            int v4 = 0;
            while (v4 < v2_1) {
                boolean v5_0 = v1_1[v4];
                StringBuilder v6_1 = new StringBuilder(".");
                v6_1.append(v5_0);
                v6_1.append(".");
                if (v9_1.contains(v6_1.toString())) {
                    StringBuilder v6_7 = new StringBuilder(" ");
                    v6_7.append(v5_0);
                    v6_7.append(" ");
                    if ((!p10.contains(v6_7.toString())) && ((!v9_1.contains("eng")) && (!v9_1.contains("english")))) {
                        return 0;
                    }
                } else {
                    StringBuilder v6_4 = v9_1.toLowerCase();
                    String v8_1 = new StringBuilder(" ");
                    v8_1.append(v5_0);
                    v8_1.append(" ");
                    if (v6_4.contains(v8_1.toString())) {
                    }
                }
                v4++;
            }
        }
        return 1;
    }

    public static String removeSpecialCharsOld(String p2)
    {
        return p2.replaceAll("[-+.^:,]", "");
    }

    public static void setRDQtyLabelNew(flix.com.vision.models.VideoSource p8)
    {
        if (p8 != null) {
            String v0_0 = p8.originalFileName;
            if (v0_0 != null) {
                if (!v0_0.contains("480p")) {
                    if (!p8.originalFileName.contains("720p")) {
                        if (!p8.originalFileName.contains("1080p")) {
                            if (!p8.originalFileName.contains("1440")) {
                                if (!p8.originalFileName.contains("2160p")) {
                                    if (!p8.originalFileName.contains("4320p")) {
                                        if (!p8.originalFileName.toLowerCase().contains(".sd")) {
                                            if (!p8.originalFileName.toLowerCase().contains(".4k")) {
                                                if (!p8.originalFileName.toLowerCase().contains(".hdtv")) {
                                                    if (p8.originalFileName.toLowerCase().contains(".hd")) {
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

    public final void a(int p3, String p4, String p5)
    {
        E4.a.exploreOffcloudTorrent(p5).subscribeOn(io.reactivex.schedulers.Schedulers.newThread()).observeOn(io.reactivex.android.schedulers.AndroidSchedulers.mainThread()).subscribe(new flix.com.vision.processors.english.h(p3, this, p4, p5), new flix.com.vision.activities.u1(22));
        return;
    }

    public void addLink(flix.com.vision.models.VideoSource p5)
    {
        U4.f v0_0 = p5.streamUrl;
        if ((v0_0 != null) && (v0_0.contains("mixdrop"))) {
            p5.isPremiumSupported = 1;
        }
        if (!p5.isPremiumSupported) {
            if ((p5.isPremiumSupported) && (p5.originalFileName == null)) {
                p5.originalFileName = this.getOriginalName(p5.streamUrl);
            }
            if ((p5.isPremiumSupported) || ((!p5.streamUrl.contains("streamango")) && ((!p5.streamUrl.contains("rapidvideo")) && ((!p5.streamUrl.contains("vidcloud")) && ((!p5.streamUrl.contains("loadvid")) && (!p5.label.toLowerCase().contains("hydrax"))))))) {
                if ((p5.streamable) || (!p5.isDoodlink())) {
                    if ((p5.streamable) || (!p5.isFileMoonlink())) {
                        if (!p5.external_link) {
                            if ((!p5.streamUrl.contains("openload")) && (!p5.streamUrl.contains("oload."))) {
                                if ((p5.streamUrl.contains("embed")) || (p5.streamUrl.contains("viduplayer"))) {
                                    p5.external_link = 1;
                                    p5.label = A.y.m(new StringBuilder(), p5.label, "- [EMBED]");
                                    this.callBack.OnSuccess(p5);
                                    return;
                                }
                            } else {
                                p5.external_link = 1;
                                p5.label = A.y.m(new StringBuilder(), p5.label, "- [EMBED]");
                            }
                            this.callBack.OnSuccess(p5);
                            return;
                        } else {
                            p5.label = A.y.m(new StringBuilder(), p5.label, "- [EMBED]");
                            if (p5.isHindi) {
                                p5.label = A.y.m(new StringBuilder(), p5.label, "- [HINDI]");
                            }
                            this.callBack.OnSuccess(p5);
                            return;
                        }
                    } else {
                        new flix.com.vision.extractors.FileMoonExtractor(this.context, this.callBack).fetchLinks(p5);
                        return;
                    }
                } else {
                    new flix.com.vision.extractors.DoodExtractorExtended(this.callBack).extract(p5.streamUrl);
                    return;
                }
            }
        } else {
            U4.f v0_1 = p5.streamUrl;
            if ((v0_1 == null) || (v0_1.contains("real-debrid"))) {
            } else {
                if (L4.b.a) {
                    this.unrestrictLinkTorbox(p5.streamUrl);
                }
                if (I4.b.a) {
                    this.unrestrictLinkOffcloud(p5.streamUrl);
                }
                if (flix.com.vision.api.premiumize.PremiumizeCommon.a) {
                    this.getMagnetPremiumize(p5.streamUrl);
                }
                if (((!L4.b.a) && ((!I4.b.a) && (!flix.com.vision.api.premiumize.PremiumizeCommon.a))) || ((flix.com.vision.api.realdebrid.RealDebridCommon.e) || (flix.com.vision.api.alldebrid.AllDebridCommon.c))) {
                }
            }
        }
        return;
    }

    public void addMagnetsAllDebrid(java.util.List p4)
    {
        E4.a.addMagnetAllDebrid(p4).observeOn(io.reactivex.android.schedulers.AndroidSchedulers.mainThread()).subscribeOn(io.reactivex.schedulers.Schedulers.newThread()).subscribe(new flix.com.vision.processors.english.j(this, 0), new flix.com.vision.activities.u1(20));
        return;
    }

    public void addlink(String p3)
    {
        flix.com.vision.models.VideoSource v0_1 = new flix.com.vision.models.VideoSource();
        v0_1.streamUrl = p3;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append(this.checkLinkLabel(p3));
        v1_1.append(" - [EMBED]");
        v0_1.label = v1_1.toString();
        this.addLink(v0_1);
        return;
    }

    public final void c(int p4)
    {
        io.reactivex.Observable v0_1 = new StringBuilder();
        v0_1.append(p4);
        v0_1.append("");
        E4.a.getMagnetStatusAllDebrid(v0_1.toString()).observeOn(io.reactivex.android.schedulers.AndroidSchedulers.mainThread()).subscribeOn(io.reactivex.schedulers.Schedulers.newThread()).subscribe(new flix.com.vision.processors.english.g(this, p4), new flix.com.vision.activities.u1(20));
        return;
    }

    public String checkLinkLabel(String p8)
    {
        String v0_1;
        String v3 = this.getDomainName(p8);
        int v4_2 = new java.util.Random().nextInt(10);
        if (v4_2 != 1) {
            if (v4_2 <= 3) {
                try {
                    StringBuilder v1_2 = new StringBuilder("1080p - [");
                    v1_2.append(v3);
                    v1_2.append("]");
                    v0_1 = v1_2.toString();
                } catch (StringBuilder v1_3) {
                    v1_3.printStackTrace();
                    StringBuilder v1_5 = new StringBuilder(v0_1);
                    v1_5.append(v3);
                    v1_5.append("]");
                    v0_1 = v1_5.toString();
                }
            } else {
                try {
                    String v0_3 = new StringBuilder("720p - [");
                    v0_3.append(v3);
                    v0_3.append("]");
                    v0_1 = v0_3.toString();
                } catch (String v0_4) {
                    v0_4.printStackTrace();
                    String v0_6 = new StringBuilder("720p - [");
                    v0_6.append(v3);
                    v0_6.append("]");
                    v0_1 = v0_6.toString();
                }
            }
        } else {
            try {
                String v0_8 = new StringBuilder("480p - [");
                v0_8.append(v3);
                v0_8.append("]");
                v0_1 = v0_8.toString();
            } catch (String v0_9) {
                v0_9.printStackTrace();
                String v0_11 = new StringBuilder("480p - [");
                v0_11.append(v3);
                v0_11.append("]");
                v0_1 = v0_11.toString();
            }
        }
        if (p8.contains(".m3u8")) {
            v0_1 = A.y.B(v0_1, "[HLS]");
        }
        return v0_1.replace("OPENLOAD", "OLOAD");
    }

    public final void d(int p9, String p10, String p11)
    {
        flix.com.vision.App.getInstance().getRequestQueue().add(new flix.com.vision.processors.english.k(0, A.y.i("https://api.torbox.app/v1/api/torrents/mylist?id=", p11), new androidx.media3.exoplayer.analytics.w(this, p10, p11, p9, 3), new c3.o(27)));
        return;
    }

    public String getDomainName(String p5)
    {
        String v0 = "";
        if ((!p5.contains("google")) && (!p5.contains("blogspot"))) {
            try {
                int v2_2 = new java.net.URI(p5).getHost();
                try {
                    if (!v2_2.startsWith("www.")) {
                        if (v2_2 != 0) {
                            v0 = v2_2;
                        }
                        if (v0.contains(".")) {
                            try {
                                Exception v5_6 = v0.split("\\.");
                                v0 = v5_6[(v5_6.length - 2)];
                            } catch (Exception v5_7) {
                                v5_7.printStackTrace();
                            }
                        }
                        return v0.toUpperCase();
                    } else {
                        v2_2 = v2_2.substring(4);
                    }
                } catch (String v3_0) {
                    v3_0.printStackTrace();
                    try {
                        v2_2 = p5.split("/")[2];
                    } catch (Exception v5_2) {
                        v5_2.printStackTrace();
                    }
                }
            } catch (String v3_0) {
            }
        } else {
            return "GOOGLEVIDEO";
        }
    }

    public String getEvalScriptFromHTML(j6.h p5)
    {
        try {
            org.jsoup.select.Elements v5_1 = p5.getElementsByTag("SCRIPT");
            int v1_1 = 0;
        } catch (Exception) {
            return 0;
        }
        while (v1_1 < v5_1.size()) {
            String v2_2 = ((org.jsoup.nodes.b) v5_1.get(v1_1)).toString();
            if (!v2_2.contains("function(p,a,c,k,e,d)")) {
                v1_1++;
            } else {
                return v2_2;
            }
        }
        return 0;
    }

    public void getMagnetOffcloud(String p4)
    {
        E4.a.addLinkOffcloud(p4).subscribeOn(io.reactivex.schedulers.Schedulers.newThread()).observeOn(io.reactivex.android.schedulers.AndroidSchedulers.mainThread()).subscribe(new flix.com.vision.processors.english.c(this, p4, 2), new flix.com.vision.activities.u1(26));
        return;
    }

    public void getMagnetPremiumize(String p6)
    {
        flix.com.vision.App.getInstance().getRequestQueue().add(new flix.com.vision.processors.english.l(A.y.i("https://www.premiumize.me/api/transfer/directdl?apikey=", flix.com.vision.api.premiumize.PremiumizeCommon.b), new flix.com.vision.activities.X1(2, this, p6), new B4.t(9), p6));
        return;
    }

    public void getMagnetTorBox(String p4)
    {
        E4.a.addMagnetTorbox(p4).subscribeOn(io.reactivex.schedulers.Schedulers.newThread()).observeOn(io.reactivex.android.schedulers.AndroidSchedulers.mainThread()).subscribe(new flix.com.vision.processors.english.c(this, p4, 1), new flix.com.vision.activities.u1(25));
        return;
    }

    public String getOriginalName(String p4)
    {
        try {
            String v4_2 = p4.split("/");
            String v4_3 = v4_2[(v4_2.length - 1)];
        } catch (Exception) {
            return 0;
        }
        if (v4_3.contains("magnet")) {
            String v0_2 = v4_3.split("=");
            if (v0_2.length > 2) {
                v4_3 = v0_2[2].replace("&tr", "");
            }
        }
        return v4_3;
    }

    public void handleException()
    {
        return;
    }

    public String removeSpecialChars(String p3)
    {
        return p3.replaceAll("[^a-zA-Z0-9]", "");
    }

    public void unlockLinkAllRebrid(String p4)
    {
        E4.a.unlockLinkAllDebrid(p4).observeOn(io.reactivex.android.schedulers.AndroidSchedulers.mainThread()).subscribeOn(io.reactivex.schedulers.Schedulers.newThread()).subscribe(new flix.com.vision.processors.english.j(this, 1), new flix.com.vision.activities.u1(20));
        return;
    }

    public void unrestrictLinkOffcloud(String p1)
    {
        this.getMagnetOffcloud(p1);
        return;
    }

    public void unrestrictLinkTorbox(String p4)
    {
        E4.a.addWebLinkTorbox(p4).subscribeOn(io.reactivex.schedulers.Schedulers.newThread()).observeOn(io.reactivex.android.schedulers.AndroidSchedulers.mainThread()).subscribe(new flix.com.vision.processors.english.c(this, p4, 0), new flix.com.vision.activities.u1(23));
        return;
    }
}
