package flix.com.vision.activities.player;
public class YouTubeWebviewActivity extends flix.com.vision.activities.base.a implements U4.m {
    public static final synthetic int t;
    public String a;
    public flix.com.vision.helpers.l b;
    public android.view.animation.Animation c;
    public android.widget.RelativeLayout d;
    public com.github.ybq.android.spinkit.SpinKitView e;
    public android.webkit.WebView f;
    public android.view.View j;
    public android.widget.ImageView m;
    public android.widget.ImageView n;
    public boolean s;

    public YouTubeWebviewActivity()
    {
        this.s = 0;
        return;
    }

    public void infoToggle(boolean p1)
    {
        return;
    }

    public void onBackPressed()
    {
        this.finish();
        super.onBackPressed();
        return;
    }

    public void onCreate(android.os.Bundle p11)
    {
        h5.o.applyTheme(this);
        super.onCreate(p11);
        this.setContentView(flix.com.vision.R$layout.activity_you_tube_webview);
        String v11_33 = this.getWindow().getDecorView();
        this.j = v11_33;
        if (v11_33 != null) {
            v11_33.setSystemUiVisibility(1028);
        }
        this.b = new flix.com.vision.helpers.l();
        this.n = ((android.widget.ImageView) this.findViewById(flix.com.vision.R$id.title_poster_img));
        this.d = ((android.widget.RelativeLayout) this.findViewById(flix.com.vision.R$id.buffering_layout));
        this.m = ((android.widget.ImageView) this.findViewById(flix.com.vision.R$id.poster_yt));
        this.e = ((com.github.ybq.android.spinkit.SpinKitView) this.findViewById(flix.com.vision.R$id.loader));
        this.f = ((android.webkit.WebView) this.findViewById(flix.com.vision.R$id.webview));
        String v11_24 = ((flix.com.vision.helpers.CursorLayout) this.findViewById(flix.com.vision.R$id.cursorLayout));
        if (v11_24 != null) {
            v11_24.setActivity(this);
        }
        this.f.setWebViewClient(new android.webkit.WebViewClient());
        this.f.getSettings().setAllowFileAccessFromFileURLs(1);
        this.f.getSettings().setAllowUniversalAccessFromFileURLs(1);
        String v11_31 = this.getIntent().getStringExtra("video_id");
        android.widget.ImageView v0_45 = this.getIntent().getStringExtra("poster");
        if ((v0_45 != null) && (!v0_45.isEmpty())) {
            try {
                o4.D.get().load(v0_45).fit().centerCrop().into(this.m);
            } catch (android.widget.ImageView v0_49) {
                v0_49.printStackTrace();
            }
        }
        android.widget.ImageView v0_51 = this.getIntent().getStringExtra("title_logo");
        this.a = v0_51;
        try {
            if ((v0_51 != null) && ((!v0_51.isEmpty()) && (this.d != null))) {
                this.s = 1;
                try {
                    o4.D.get().load(this.a).into(this.n);
                } catch (android.widget.ImageView v0_2) {
                    v0_2.printStackTrace();
                }
                this.c = android.view.animation.AnimationUtils.loadAnimation(this.getApplicationContext(), flix.com.vision.R$anim.fade_in_infinite);
                this.e.setVisibility(8);
                this.n.setAlpha(1065353216);
                this.d.setVisibility(0);
                this.n.startAnimation(this.c);
            }
        } catch (Exception) {
        }
        this.f.setWebViewClient(new C4.a0(this));
        this.f.getSettings().setJavaScriptCanOpenWindowsAutomatically(1);
        this.f.getSettings().setSupportMultipleWindows(1);
        this.f.getSettings().setAllowFileAccess(1);
        this.f.getSettings().setJavaScriptEnabled(1);
        this.f.getSettings().setAllowContentAccess(1);
        this.f.getSettings().setMediaPlaybackRequiresUserGesture(0);
        this.f.getSettings().setDomStorageEnabled(1);
        this.f.setWebChromeClient(new android.webkit.WebChromeClient());
        this.f.getSettings().setMixedContentMode(0);
        android.widget.ImageView v0_28 = android.webkit.CookieManager.getInstance();
        v0_28.setAcceptCookie(1);
        v0_28.setAcceptThirdPartyCookies(this.f, 1);
        android.widget.ImageView v0_30 = this.getAssets().open("goyt2.html");
        android.view.animation.Animation v3_13 = new byte[v0_30.available()];
        v0_30.read(v3_13);
        v0_30.close();
        String v11_4 = new String(v3_13, "UTF-8").replace("INJECT_VIDEO_ID_HERE", v11_31);
        if (flix.com.vision.App.K) {
            v11_4 = v11_4.replace("/* INJECT_TV_CSS_HERE */", "#closeBtn { display: none !important; }");
        }
        android.widget.ImageView v0_36 = (h5.o.getAccentColor(this) & 16777215);
        String v5_0 = new Object[1];
        v5_0[0] = Integer.valueOf(v0_36);
        android.view.animation.Animation v3_17 = String.format("#%06X", v5_0);
        Object[] v2_1 = new Object[1];
        v2_1[0] = Integer.valueOf(v0_36);
        String vtmp44 = v11_4.replace("rgba(1, 163, 248, 0.75)", String.format("#BF%06X", v2_1)).replace("#01A3F8", v3_17);
        android.webkit.WebView v4_4 = this.f;
        if (v4_4 == null) {
            return;
        } else {
            v4_4.loadDataWithBaseURL("https://localhost", vtmp44, "text/html", "UTF-8", 0);
            return;
        }
    }

    public boolean onKeyDown(int p3, android.view.KeyEvent p4)
    {
        if (this.b.getDirectionPressed(p4) == 10) {
            if (p4.getRepeatCount() == 0) {
                this.showDialog();
            }
            return 1;
        } else {
            return super.onKeyDown(p3, p4);
        }
    }

    public void onStop()
    {
        super.onStop();
        return;
    }

    public void onWindowFocusChanged(boolean p2)
    {
        super.onWindowFocusChanged(p2);
        if (p2 != null) {
            this.j.setSystemUiVisibility(5894);
        }
        return;
    }

    public void showDialog()
    {
        Exception v0_0 = this.getFragmentManager();
        if (v0_0.findFragmentByTag("EXIT_DIALOG") == null) {
            flix.com.vision.dialog.c v2_2 = flix.com.vision.dialog.c.newInstance(this, 1);
            v2_2.setTitle(this.getString(flix.com.vision.R$string.exit));
            v2_2.setMessage(this.getString(flix.com.vision.R$string.do_you_really_want_to_and_exit_trailer));
            v2_2.setButton1("CANCEL", new A4.s(4));
            v2_2.setButton2("YES", new A4.r(this, 3));
            try {
                v2_2.show(v0_0, "EXIT_DIALOG");
                return;
            } catch (Exception v0_1) {
                v0_1.printStackTrace();
            }
        }
        return;
    }
}
