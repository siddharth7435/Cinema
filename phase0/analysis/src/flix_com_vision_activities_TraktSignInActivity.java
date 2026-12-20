package flix.com.vision.activities;
public class TraktSignInActivity extends e.v {
    public static final synthetic int y;
    public h5.i a;
    public android.graphics.Typeface b;
    public flix.com.vision.activities.W2 c;
    public String d;
    public String e;
    public int f;
    public int j;
    public android.widget.LinearLayout m;
    public com.github.ybq.android.spinkit.SpinKitView n;
    public android.widget.TextView s;
    public android.widget.TextView t;
    public android.widget.TextView u;
    public android.widget.TextView v;
    public android.widget.TextView w;
    public boolean x;

    public TraktSignInActivity()
    {
        this.x = 0;
        return;
    }

    public void attachBaseContext(android.content.Context p2)
    {
        super.attachBaseContext(h5.m.onAttach(p2, "system"));
        return;
    }

    public void onBackPressed()
    {
        super.onBackPressed();
        try {
            this.c.cancel();
            return;
        } catch (Exception v0_1) {
            v0_1.printStackTrace();
            return;
        }
    }

    public void onCreate(android.os.Bundle p7)
    {
        h5.o.applyTheme(this);
        super.onCreate(p7);
        this.setContentView(flix.com.vision.R$layout.activity_trakt_activation);
        this.b = android.graphics.Typeface.createFromAsset(this.getAssets(), "fonts/pproduct_sans_rregular.ttf");
        this.a = new h5.i();
        this.m = ((android.widget.LinearLayout) this.findViewById(flix.com.vision.R$id.main_content));
        this.n = ((com.github.ybq.android.spinkit.SpinKitView) this.findViewById(flix.com.vision.R$id.loader));
        this.s = ((android.widget.TextView) this.findViewById(flix.com.vision.R$id.activation_code_text));
        this.t = ((android.widget.TextView) this.findViewById(flix.com.vision.R$id.trakt_text_1));
        this.u = ((android.widget.TextView) this.findViewById(flix.com.vision.R$id.trakt_text_2));
        this.v = ((android.widget.TextView) this.findViewById(flix.com.vision.R$id.trakt_text_3));
        this.w = ((android.widget.TextView) this.findViewById(flix.com.vision.R$id.trakt_text_4));
        this.a.applyFontToView(this.t, this.b);
        this.a.applyFontToView(this.u, this.b);
        this.a.applyFontToView(this.v, this.b);
        this.a.applyFontToView(this.w, this.b);
        this.a.applyFontToView(this.s, this.b);
        try {
            com.android.volley.RequestQueue v7_32 = new org.json.JSONObject("{\n    \"client_id\": \"39c944040d5f19862b77e7a66b6c419af653c1e3bf226cc691eb2abbb551730c\"\n}");
        } catch (flix.com.vision.activities.S2 v0_7) {
            v0_7.printStackTrace();
            v7_32 = 0;
        }
        int v3 = v7_32;
        if (v3 != 0) {
            flix.com.vision.App.getInstance().getRequestQueue().add(new flix.com.vision.activities.S2(1, "https://api.trakt.tv/oauth/device/code", v3, new flix.com.vision.activities.R2(this, 0), new c3.o(25)));
        }
        return;
    }
}
