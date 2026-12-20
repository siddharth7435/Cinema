package flix.com.vision.helpers;
public abstract class h {
    public static final String a;
    public static final String b;
    public static final String c;
    public static final String d;
    public static final String e;
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public static final String j;
    public static final String k;
    public static final String l;
    public static final String m;
    public static final String n;
    public static final String o;
    public static final String p;
    public static final String q;
    public static final String r;
    public static final String s;
    public static final String[] t;
    public static final String[] u;
    public static final String[] v;
    public static final String[] w;

    static h()
    {
        flix.com.vision.App.getInstance();
        flix.com.vision.helpers.h.a = "https://t.ly/nlELZ";
        flix.com.vision.helpers.h.b = "ZY19uYW1l";
        flix.com.vision.helpers.h.c = "rY19pZA==";
        flix.com.vision.helpers.h.d = "Xd2l6X25hbWU=";
        flix.com.vision.helpers.h.e = "Qc3RyZWFtX2xpc3Q=";
        flix.com.vision.helpers.h.f = "cc3RyZWFtX2lk";
        flix.com.vision.helpers.h.g = "Bc3RyZWFtX3VybA==";
        flix.com.vision.helpers.h.h = "AdG9rZW4=";
        flix.com.vision.helpers.h.i = "cat_id";
        flix.com.vision.helpers.h.j = "country_id";
        flix.com.vision.helpers.h.k = "status";
        flix.com.vision.helpers.h.l = "cat_name";
        flix.com.vision.helpers.h.m = "country_name";
        flix.com.vision.helpers.h.n = "abG9nb191cmw=";
        flix.com.vision.helpers.h.o = "referer";
        flix.com.vision.helpers.h.p = "player_headers";
        flix.com.vision.helpers.h.q = "player_user_agent";
        flix.com.vision.helpers.h.r = "player_referer";
        flix.com.vision.helpers.h.s = "user_agent";
        String v18 = "123925";
        String v3 = "486101";
        String v5 = "91253";
        String v7 = "88408";
        String v9 = "62459";
        String v11 = "102229";
        String v13 = "155724";
        String v15 = "66586";
        String v19 = "88713";
        flix.com.vision.helpers.h.t = new String[] {"119927", "33025"});
        String v14 = "649918";
        v3 = "85021";
        v5 = "119826";
        v7 = "70496";
        v9 = "70384";
        v11 = "87108";
        v15 = "91445";
        flix.com.vision.helpers.h.u = new String[] {"70484", "124477"});
        flix.com.vision.helpers.h.v = new String[] {"66980", "83936", "135323", "109357"});
        v7 = "latino";
        v3 = "ita";
        v5 = "finnish";
        flix.com.vision.helpers.h.w = new String[] {"rus", "hun"});
        return;
    }

    public static String decode(String p2)
    {
        try {
            return new String(android.util.Base64.decode(p2.trim().substring(1), 0), java.nio.charset.StandardCharsets.UTF_8);
        } catch (Exception) {
            return "";
        }
    }

    public static String decode2(String p3)
    {
        try {
            return new String(android.util.Base64.decode(p3.trim().substring(0, (p3.length() - 1)), 0), java.nio.charset.StandardCharsets.UTF_8);
        } catch (Exception) {
            return "";
        }
    }

    public static java.util.ArrayList filterFlaggedContent(java.util.ArrayList p6)
    {
        try {
            java.util.ArrayList v0_1 = new java.util.ArrayList();
            v0_1.addAll(new java.util.ArrayList(java.util.Arrays.asList(flix.com.vision.helpers.h.t)));
            v0_1.addAll(new java.util.ArrayList(java.util.Arrays.asList(flix.com.vision.helpers.h.u)));
            v0_1.addAll(new java.util.ArrayList(java.util.Arrays.asList(flix.com.vision.helpers.h.v)));
            java.util.ArrayList v1_5 = new java.util.ArrayList();
            java.util.Iterator v2_3 = p6.iterator();
        } catch (Exception) {
            return p6;
        }
        while (v2_3.hasNext()) {
            flix.com.vision.models.Movie v3_2 = ((flix.com.vision.models.Movie) v2_3.next());
            if (!v0_1.contains(String.valueOf(v3_2.getMovieId()))) {
                v1_5.add(v3_2);
            }
        }
        return v1_5;
    }

    public static String getGenre(int p2, int p3)
    {
        java.util.Iterator v3_1;
        if (p3 != null) {
            v3_1 = flix.com.vision.helpers.h.getSeriesCategories();
        } else {
            v3_1 = flix.com.vision.helpers.h.getMovieCategories();
        }
        java.util.Iterator v3_2 = v3_1.iterator();
        while (v3_2.hasNext()) {
            flix.com.vision.models.Genre v0_1 = ((flix.com.vision.models.Genre) v3_2.next());
            if (v0_1.id == p2) {
                return v0_1.name;
            }
        }
        return "";
    }

    public static java.util.ArrayList getMovieCategories()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        v0_1.add(new flix.com.vision.models.Genre(28, "Action"));
        v0_1.add(new flix.com.vision.models.Genre(12, "Adventure"));
        v0_1.add(new flix.com.vision.models.Genre(16, "Animation"));
        v0_1.add(new flix.com.vision.models.Genre(35, "Comedy"));
        v0_1.add(new flix.com.vision.models.Genre(80, "Crime"));
        v0_1.add(new flix.com.vision.models.Genre(99, "Documentary"));
        v0_1.add(new flix.com.vision.models.Genre(18, "Drama"));
        v0_1.add(new flix.com.vision.models.Genre(10751, "Family"));
        v0_1.add(new flix.com.vision.models.Genre(14, "Fantasy"));
        v0_1.add(new flix.com.vision.models.Genre(36, "History"));
        v0_1.add(new flix.com.vision.models.Genre(27, "Horror"));
        v0_1.add(new flix.com.vision.models.Genre(10402, "Music"));
        v0_1.add(new flix.com.vision.models.Genre(9648, "Mystery"));
        v0_1.add(new flix.com.vision.models.Genre(10749, "Romance"));
        v0_1.add(new flix.com.vision.models.Genre(878, "Science Fiction"));
        v0_1.add(new flix.com.vision.models.Genre(10770, "TV Movie"));
        v0_1.add(new flix.com.vision.models.Genre(53, "Thriller"));
        v0_1.add(new flix.com.vision.models.Genre(10752, "War"));
        v0_1.add(new flix.com.vision.models.Genre(37, "Western"));
        return v0_1;
    }

    public static java.util.ArrayList getNetworks()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        v0_1.add(new flix.com.vision.models.tmdb.Network(213, "Netflix", 0, flix.com.vision.R$drawable.netflix));
        v0_1.add(new flix.com.vision.models.tmdb.Network(2739, "Disney+", 0, flix.com.vision.R$drawable.disney));
        v0_1.add(new flix.com.vision.models.tmdb.Network(1024, "Prime Video", 0, flix.com.vision.R$drawable.prime));
        v0_1.add(new flix.com.vision.models.tmdb.Network(2552, "Apple TV+", 0, flix.com.vision.R$drawable.appletvplus));
        v0_1.add(new flix.com.vision.models.tmdb.Network(4330, "Paramount+", 0, flix.com.vision.R$drawable.paramount));
        v0_1.add(new flix.com.vision.models.tmdb.Network(49, "HBO Max", 0, flix.com.vision.R$drawable.hbomax));
        v0_1.add(new flix.com.vision.models.tmdb.Network(453, "Hulu", 0, flix.com.vision.R$drawable.hulu));
        v0_1.add(new flix.com.vision.models.tmdb.Network(318, "Starz", 0, flix.com.vision.R$drawable.starz));
        v0_1.add(new flix.com.vision.models.tmdb.Network(999, "Bollywood", 0, flix.com.vision.R$drawable.bollywood_logo));
        v0_1.add(new flix.com.vision.models.tmdb.Network(4353, "Discovery+", 0, flix.com.vision.R$drawable.discovery_logo));
        v0_1.add(new flix.com.vision.models.tmdb.Network(2, "ABC", 0, flix.com.vision.R$drawable.abc_image));
        v0_1.add(new flix.com.vision.models.tmdb.Network(16, "CBS", 0, flix.com.vision.R$drawable.cbs_image));
        v0_1.add(new flix.com.vision.models.tmdb.Network(174, "AMC", 0, flix.com.vision.R$drawable.amc_image));
        v0_1.add(new flix.com.vision.models.tmdb.Network(3353, "Peacock", 0, flix.com.vision.R$drawable.peacock));
        v0_1.add(new flix.com.vision.models.tmdb.Network(9999, "Marvel Studios", 0, flix.com.vision.R$drawable.marvel));
        v0_1.add(new flix.com.vision.models.tmdb.Network(3343, "BET+", 0, flix.com.vision.R$drawable.bet_plus_2));
        v0_1.add(new flix.com.vision.models.tmdb.Network(4025, "BritBox", 0, flix.com.vision.R$drawable.brit_box));
        v0_1.add(new flix.com.vision.models.tmdb.Network(6219, "MGM+", 0, flix.com.vision.R$drawable.mgm_plus_logo));
        return v0_1;
    }

    public static java.util.ArrayList getSeriesCategories()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        v0_1.add(new flix.com.vision.models.Genre(10759, "Action & Adventure"));
        v0_1.add(new flix.com.vision.models.Genre(16, "Animation"));
        v0_1.add(new flix.com.vision.models.Genre(35, "Comedy"));
        v0_1.add(new flix.com.vision.models.Genre(80, "Crime"));
        v0_1.add(new flix.com.vision.models.Genre(99, "Documentary"));
        v0_1.add(new flix.com.vision.models.Genre(18, "Drama"));
        v0_1.add(new flix.com.vision.models.Genre(10751, "Family"));
        v0_1.add(new flix.com.vision.models.Genre(10762, "Kids"));
        v0_1.add(new flix.com.vision.models.Genre(9648, "Mystery"));
        v0_1.add(new flix.com.vision.models.Genre(10763, "News"));
        v0_1.add(new flix.com.vision.models.Genre(10764, "Reality"));
        v0_1.add(new flix.com.vision.models.Genre(10765, "Sci-Fi & Fantasy"));
        v0_1.add(new flix.com.vision.models.Genre(10766, "Soap"));
        v0_1.add(new flix.com.vision.models.Genre(10767, "Talk"));
        v0_1.add(new flix.com.vision.models.Genre(10768, "War & Politics"));
        v0_1.add(new flix.com.vision.models.Genre(37, "Western"));
        return v0_1;
    }

    public static String readJSON(java.io.InputStream p3)
    {
        try {
            String v0 = "";
            java.io.BufferedReader v1_1 = new java.io.BufferedReader(new java.io.InputStreamReader(p3));
        } catch (java.io.IOException) {
            return 0;
        }
        while(true) {
            String v3_1 = v1_1.readLine();
            if (v3_1 == null) {
                break;
            }
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append(v0);
            v2_1.append(v3_1);
            v0 = v2_1.toString();
        }
        return v0;
    }
}
