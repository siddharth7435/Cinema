package flix.com.vision.activities.player;
public class WebPlayerActivity extends e.v implements U4.m {
    public static final synthetic int N;
    public android.graphics.Typeface A;
    public android.graphics.Typeface B;
    public h5.i C;
    public String D;
    public android.widget.RelativeLayout E;
    public int F;
    public int G;
    public android.webkit.WebView H;
    public String I;
    public boolean J;
    public boolean K;
    public android.view.View L;
    public android.webkit.WebChromeClient$CustomViewCallback M;
    public android.view.animation.Animation a;
    public boolean b;
    public android.widget.FrameLayout c;
    public android.view.View d;
    public flix.com.vision.helpers.CursorLayout e;
    public int f;
    public android.widget.LinearLayout j;
    public String m;
    public flix.com.vision.models.Movie n;
    public android.view.View s;
    public android.widget.ImageView t;
    public android.widget.ImageView u;
    public android.widget.ImageView v;
    public android.widget.TextView w;
    public android.widget.TextView x;
    public android.widget.TextView y;
    public android.widget.TextView z;

    public WebPlayerActivity()
    {
        this.b = 0;
        this.f = 0;
        this.F = 0;
        this.J = 0;
        this.K = 0;
        return;
    }

    public void attachBaseContext(android.content.Context p2)
    {
        super.attachBaseContext(h5.m.onAttach(p2, "system"));
        return;
    }

    public final void e()
    {
        android.webkit.WebView v0_0 = this.c;
        if (v0_0 != null) {
            v0_0.removeAllViews();
            this.c.setVisibility(8);
        }
        this.L = 0;
        android.webkit.WebView v0_6 = this.M;
        if (v0_6 != null) {
            v0_6.onCustomViewHidden();
        }
        android.webkit.WebView v0_1 = this.H;
        if (v0_1 == null) {
            return;
        } else {
            v0_1.setVisibility(0);
            this.H.requestFocus();
            return;
        }
    }

    public void infoToggle(boolean p1)
    {
        return;
    }

    public void onBackPressed()
    {
        this.showDialog();
        return;
    }

    public void onCreate(android.os.Bundle p7)
    {
        android.widget.ImageView v7_116;
        h5.o.applyTheme(this);
        super.onCreate(p7);
        this.A = android.graphics.Typeface.createFromAsset(this.getAssets(), "fonts/pproduct_sans_rregular.ttf");
        this.B = android.graphics.Typeface.createFromAsset(this.getAssets(), "fonts/product_sans_bold.ttf");
        this.C = new h5.i();
        this.F = this.getIntent().getIntExtra("episode_number", 0);
        this.f = this.getIntent().getIntExtra("season_number", 0);
        this.n = ((flix.com.vision.models.Movie) this.getIntent().getSerializableExtra("movie"));
        this.G = this.getIntent().getIntExtra("runtime", 0);
        this.getIntent().getBooleanExtra("move_clock", 0);
        if (!flix.com.vision.App.K) {
            v7_116 = flix.com.vision.R$layout.activity_web_player_light;
        } else {
            v7_116 = flix.com.vision.R$layout.activity_web_player;
        }
        this.setContentView(v7_116);
        this.z = ((android.widget.TextView) this.findViewById(flix.com.vision.R$id.text_view_rating));
        this.c = ((android.widget.FrameLayout) this.findViewById(flix.com.vision.R$id.fullscreen_frame));
        android.widget.ImageView v7_124 = this.getIntent().getStringExtra("movie_rating");
        if (v7_124 != null) {
            this.z.setText(v7_124);
            this.z.setVisibility(0);
        }
        this.v = ((android.widget.ImageView) this.findViewById(flix.com.vision.R$id.title_poster_img));
        this.e = ((flix.com.vision.helpers.CursorLayout) this.findViewById(flix.com.vision.R$id.cursorLayout));
        this.u = ((android.widget.ImageView) this.findViewById(flix.com.vision.R$id.poster_image));
        this.d = this.findViewById(flix.com.vision.R$id.water_mark_view);
        this.x = ((android.widget.TextView) this.findViewById(flix.com.vision.R$id.undertitle));
        this.y = ((android.widget.TextView) this.findViewById(flix.com.vision.R$id.undertitle_episode));
        this.E = ((android.widget.RelativeLayout) this.findViewById(flix.com.vision.R$id.background_relative_layout));
        android.widget.ImageView v7_6 = this.e;
        try {
            if (v7_6 != null) {
                v7_6.setActivity(this);
                android.widget.ImageView v7_10 = this.getResources().getColor(flix.com.vision.App.getInstance().s.getInt("mouse_toggle_color", flix.com.vision.R$color.accent));
                this.e.setCursorColor(android.graphics.Color.red(v7_10), android.graphics.Color.green(v7_10), android.graphics.Color.blue(v7_10));
            }
        } catch (Exception) {
        }
        flix.com.vision.App.getInstance().s.getBoolean("pref_show_time", 1);
        this.findViewById(flix.com.vision.R$id.movie_title_container);
        this.w = ((android.widget.TextView) this.findViewById(flix.com.vision.R$id.movie_title_web_text));
        this.findViewById(flix.com.vision.R$id.mouse_imageview);
        this.getWindowManager().getDefaultDisplay().getMetrics(new android.util.DisplayMetrics());
        this.C.applyFontToView(this.w, this.B);
        this.C.applyFontToView(this.y, this.A);
        this.C.applyFontToView(this.x, this.A);
        new android.os.Handler();
        this.findViewById(flix.com.vision.R$id.mouse_pointer);
        this.H = ((android.webkit.WebView) this.findViewById(flix.com.vision.R$id.webview));
        try {
            android.widget.ImageView v7_39 = this.G;
        } catch (Exception) {
            this.t = ((android.widget.ImageView) this.findViewById(flix.com.vision.R$id.background_image_web));
            this.j = ((android.widget.LinearLayout) this.findViewById(flix.com.vision.R$id.progress_web));
            android.widget.ImageView v7_55 = this.getWindow().getDecorView();
            this.s = v7_55;
            v7_55.setSystemUiVisibility(1028);
            try {
                o4.D.get().load(this.n.getImage_url()).into(this.u, new C4.S(this));
            } catch (android.widget.ImageView v7_59) {
                v7_59.printStackTrace();
            }
            android.widget.ImageView v7_61 = this.getIntent().getStringExtra("poster");
            android.view.animation.Animation v0_24 = this.getIntent().getStringExtra("title");
            this.D = this.getIntent().getStringExtra("title_episode");
            if (this.n.isSeries()) {
                android.widget.TextView v3_18 = this.D;
                if (v3_18 == null) {
                    android.widget.TextView v3_20 = this.y;
                    String v4_10 = new StringBuilder("Episode ");
                    v4_10.append(this.F);
                    v3_20.setText(v4_10.toString());
                } else {
                    if (v3_18.isEmpty()) {
                    } else {
                        this.y.setText(this.D);
                    }
                }
                this.y.setVisibility(0);
            } else {
                if (this.n.anime) {
                }
            }
            if (v0_24 != null) {
                this.w.setText(v0_24);
            }
            if (v7_61 != null) {
                if (!v7_61.isEmpty()) {
                    try {
                        o4.D.get().load(v7_61).fit().centerCrop().into(this.t);
                    } catch (android.widget.ImageView v7_68) {
                        v7_68.printStackTrace();
                    }
                }
            }
            this.m = this.getIntent().getStringExtra("url");
            android.widget.ImageView v7_72 = this.n.logoUrl;
            this.I = v7_72;
            if (v7_72 == null) {
                this.j.setVisibility(0);
            } else {
                if (v7_72.isEmpty()) {
                } else {
                    this.j.setVisibility(8);
                    this.b = 1;
                    try {
                        o4.D.get().load(this.I).into(this.v);
                    } catch (android.widget.ImageView v7_79) {
                        v7_79.printStackTrace();
                    }
                    this.a = android.view.animation.AnimationUtils.loadAnimation(this.getApplicationContext(), flix.com.vision.R$anim.fade_in_infinite);
                    this.v.setAlpha(1065353216);
                    this.v.startAnimation(this.a);
                }
            }
            this.H.setBackgroundColor(-16777216);
            this.H.getSettings().setAllowFileAccessFromFileURLs(1);
            this.H.getSettings().setAllowUniversalAccessFromFileURLs(1);
            this.H.getSettings().setJavaScriptEnabled(1);
            this.H.getSettings().setDomStorageEnabled(1);
            this.H.getSettings().setMediaPlaybackRequiresUserGesture(0);
            this.H.getSettings().setUserAgentString("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36");
            this.H.getSettings().setDatabaseEnabled(1);
            this.H.getSettings().setJavaScriptCanOpenWindowsAutomatically(0);
            this.H.getSettings().setSupportMultipleWindows(1);
            this.H.getSettings().setRenderPriority(android.webkit.WebSettings$RenderPriority.HIGH);
            this.H.setWebChromeClient(new C4.V(this));
            this.H.setWebViewClient(new C4.U(this));
            android.widget.ImageView v7_111 = this.getIntent().getStringExtra("referer");
            if (v7_111 == null) {
                this.H.loadUrl(this.m);
            } else {
                if (v7_111.isEmpty()) {
                } else {
                    this.H.loadUrl(this.m, androidx.media3.exoplayer.analytics.B.r("Referer", v7_111));
                }
            }
            return;
        }
        if (v7_39 <= null) {
            this.x.setText(this.n.getYear());
        } else {
            android.widget.ImageView v7_43;
            if (v7_39 <= 60) {
                android.widget.ImageView v7_42 = new StringBuilder();
                v7_42.append(this.G);
                v7_42.append("m");
                v7_43 = v7_42.toString();
            } else {
                android.widget.ImageView v7_45 = new StringBuilder();
                v7_45.append((this.G / 60));
                v7_45.append("h ");
                v7_45.append((this.G % 60));
                v7_45.append("m");
                v7_43 = v7_45.toString();
            }
            android.view.animation.Animation v0_16 = this.x;
            android.widget.TextView v3_8 = new StringBuilder();
            v3_8.append(this.n.getYear());
            v3_8.append("  \u00b7  ");
            v3_8.append(v7_43);
            v0_16.setText(v3_8.toString());
        }
    }

    public void onDestroy()
    {
        super.onDestroy();
        return;
    }

    public void onResume()
    {
        super.onResume();
        if ((this.K) && (flix.com.vision.App.getInstance().s.getBoolean("pref_hide_watermark", 0))) {
            android.view.View v0_2 = new flix.com.vision.models.VideoSource();
            v0_2.streamUrl = this.m;
            if (v0_2.hasMultiSubtitles()) {
                this.d.setVisibility(0);
            }
        }
        return;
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
            this.s.setSystemUiVisibility(5894);
        }
        return;
    }

    public void showDialog()
    {
        if (!this.J) {
            Exception v0_2 = this.c;
            if ((v0_2 == null) || (v0_2.getVisibility() != 0)) {
                this.J = 1;
                Exception v0_1 = this.getFragmentManager();
                flix.com.vision.dialog.c v2 = flix.com.vision.dialog.c.newInstance(this, 0);
                v2.setTitle(this.getString(flix.com.vision.R$string.exit));
                v2.setCancelable(0);
                v2.setMessage(this.getString(flix.com.vision.R$string.do_you_really_want_to_stop_playback_and_));
                v2.setButton1("CANCEL", new C4.P(this, 0));
                v2.setButton2("YES", new C4.P(this, 1));
                try {
                    v2.show(v0_1, "");
                    return;
                } catch (Exception v0_3) {
                    this.J = 0;
                    v0_3.printStackTrace();
                }
            } else {
                this.e();
                return;
            }
        }
        return;
    }
}
