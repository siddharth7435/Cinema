package c5;
public final class l extends flix.com.vision.processors.english.m {
    public final android.content.Context a;
    public String b;
    public String c;
    public int d;
    public int e;
    public final boolean f;
    public final String g;

    public l(android.content.Context p2, U4.f p3, String p4)
    {
        this.f = 1;
        this.g = "https://allmovieland.you/";
        this.a = p2;
        this.callBack = p3;
        new java.util.ArrayList();
        this.domain = p4;
        this.f = flix.com.vision.App.getInstance().s.getBoolean("pref_show_hindi_dubbed_direct", 0);
        this.g = flix.com.vision.App.getInstance().s.getString("pref_allmvland_hst", "https://allmovieland.you/");
        return;
    }

    public void GetStreamLinkHindi(String p5)
    {
        flix.com.vision.App.getInstance().getRequestQueue().add(new c5.i(this, p5, new c5.g(this, 0), new B4.t(9)));
        return;
    }

    public void GetStreamLinkHindi2(String p5)
    {
        flix.com.vision.App.getInstance().getRequestQueue().add(new c5.j(this, p5, new c5.g(this, 1), new B4.t(9)));
        return;
    }

    public void GetStreamLinkHindi3(flix.com.vision.models.hindi.PlaylistItem p5)
    {
        if (!this.f) {
            boolean v0_2 = p5.language;
            if ((v0_2) && (!v0_2.contains("English"))) {
                return;
            }
        }
        boolean v0_5 = new StringBuilder();
        v0_5.append(this.domain);
        v0_5.append("/playlist/");
        flix.com.vision.App.getInstance().getRequestQueue().add(new c5.k(this, A.y.m(v0_5, p5.file, ".txt"), new X4.a(21, this, p5), new B4.t(9)));
        return;
    }

    public void process(String p4, int p5, int p6)
    {
        this.b = A.y.n(new StringBuilder(), this.domain, "/play/", p4);
        this.d = p5;
        this.e = p6;
        Void[] v6_2 = new Void[0];
        new c5.h(this, p4).executeOnExecutor(android.os.AsyncTask.THREAD_POOL_EXECUTOR, v6_2);
        return;
    }
}
