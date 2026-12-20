package c5;
public final class f extends flix.com.vision.processors.english.m {
    public final android.content.Context a;
    public String b;
    public String c;
    public final String d;
    public final boolean e;

    public f(android.content.Context p3, U4.f p4, String p5)
    {
        this.d = "https://allmovieland.you/";
        this.e = 1;
        this.a = p3;
        this.callBack = p4;
        new java.util.ArrayList();
        this.domain = p5;
        this.e = flix.com.vision.App.getInstance().s.getBoolean("pref_show_hindi_dubbed_direct", 0);
        this.d = flix.com.vision.App.getInstance().s.getString("pref_allmvland_hst", "https://allmovieland.you/");
        return;
    }

    public void GetStreamLinkHindi(String p5)
    {
        flix.com.vision.App.getInstance().getRequestQueue().add(new c5.c(this, p5, new c5.a(this, 0), new B4.t(9)));
        return;
    }

    public void GetStreamLinkHindi2(String p5)
    {
        flix.com.vision.App.getInstance().getRequestQueue().add(new c5.d(this, p5, new c5.a(this, 1), new B4.t(9)));
        return;
    }

    public void GetStreamLinkHindi3(flix.com.vision.models.hindi.PlaylistItem p5)
    {
        if (!this.e) {
            boolean v0_2 = p5.language;
            if ((v0_2) && (!v0_2.contains("English"))) {
                return;
            }
        }
        boolean v0_5 = new StringBuilder();
        v0_5.append(this.domain);
        v0_5.append("/playlist/");
        flix.com.vision.App.getInstance().getRequestQueue().add(new c5.e(this, A.y.m(v0_5, p5.file, ".txt"), new X4.a(20, this, p5), new B4.t(9)));
        return;
    }

    public void process(String p4)
    {
        this.b = A.y.n(new StringBuilder(), this.domain, "/play/", p4);
        Void[] v1_1 = new Void[0];
        new c5.b(this, p4).executeOnExecutor(android.os.AsyncTask.THREAD_POOL_EXECUTOR, v1_1);
        return;
    }
}
