package flix.com.vision.activities.player;
public class PlayerActivityLiveTV extends flix.com.vision.activities.base.a implements M4.c {
    public static final synthetic int K;
    public final android.os.Handler A;
    public android.widget.TextView B;
    public final android.os.Handler C;
    public android.widget.LinearLayout D;
    public String E;
    public android.view.animation.Animation F;
    public C4.f G;
    public boolean H;
    public B4.m I;
    public final android.os.Handler J;
    public final java.util.ArrayList a;
    public com.github.ybq.android.spinkit.SpinKitView b;
    public D4.t c;
    public final int d;
    public android.widget.RelativeLayout e;
    public androidx.recyclerview.widget.RecyclerView f;
    public android.view.animation.Animation j;
    public android.view.animation.Animation m;
    public android.view.animation.Animation n;
    public android.view.animation.Animation s;
    public android.view.animation.Animation t;
    public int u;
    public android.view.View v;
    public flix.com.vision.bvp.BetterVideoPlayer w;
    public android.widget.TextView x;
    public android.widget.ImageView y;
    public final flix.com.vision.helpers.l z;

    public PlayerActivityLiveTV()
    {
        this.a = new java.util.ArrayList();
        this.d = 1919;
        this.u = 0;
        this.z = new flix.com.vision.helpers.l();
        this.A = new android.os.Handler();
        this.C = new android.os.Handler();
        this.E = "-1";
        this.H = 0;
        this.J = new android.os.Handler();
        return;
    }

    public final void e(int p5)
    {
        flix.com.vision.models.ChannelTv v0_0 = this.a;
        if (!v0_0.isEmpty()) {
            android.os.Handler v1_0 = (this.u + p5);
            if (v1_0 >= null) {
                if (v1_0 >= v0_0.size()) {
                    v1_0 = 0;
                }
            } else {
                v1_0 = (v0_0.size() - 1);
            }
            this.u = v1_0;
            flix.com.vision.models.ChannelTv v0_2 = ((flix.com.vision.models.ChannelTv) v0_0.get(v1_0));
            android.os.Handler v1_2 = this.w;
            if ((v1_2 != null) && (v1_2.getToolbar() != null)) {
                android.os.Handler v1_5 = this.x;
                if (v1_5 != null) {
                    v1_5.setText(v0_2.label);
                }
            }
            this.h(v0_2.label);
            android.os.Handler v1_7 = this.b;
            if (v1_7 != null) {
                v1_7.setVisibility(0);
            }
            try {
                B4.m v5_1 = this.w;
            } catch (Exception) {
                B4.m v5_2 = this.I;
                android.os.Handler v1_8 = this.J;
                if (v5_2 != null) {
                    v1_8.removeCallbacks(v5_2);
                }
                B4.m v5_4 = new B4.m(2, this, v0_2);
                this.I = v5_4;
                v1_8.postDelayed(v5_4, 700);
                return;
            }
            if (v5_1 == null) {
            } else {
                v5_1.stop();
            }
        } else {
            return;
        }
    }

    public final void f()
    {
        if (this.y != null) {
            android.widget.ImageView v0_3 = this.w;
            if ((v0_3 != null) && (v0_3.isControlsShown())) {
                this.y.setVisibility(0);
            }
        }
        this.e.startAnimation(this.n);
        this.e.setVisibility(8);
        return;
    }

    public final void g()
    {
        androidx.recyclerview.widget.RecyclerView v0_0 = this.y;
        if (v0_0 != null) {
            v0_0.setVisibility(8);
        }
        this.e.setVisibility(0);
        this.e.startAnimation(this.m);
        this.f.requestFocus();
        return;
    }

    public final void h(String p4)
    {
        C4.e v0_0 = this.B;
        if (v0_0 != null) {
            v0_0.setText(p4);
            this.B.setVisibility(0);
            this.B.setAlpha(1065353216);
            android.os.Handler v4_3 = this.C;
            v4_3.removeCallbacksAndMessages(0);
            v4_3.postDelayed(new C4.e(this, 6), 1500);
            return;
        } else {
            return;
        }
    }

    public final void i()
    {
        Exception v0_0 = this.getFragmentManager();
        flix.com.vision.dialog.c v1_1 = flix.com.vision.dialog.c.newInstance(this, 1);
        v1_1.setTitle(this.getString(flix.com.vision.R$string.exit));
        v1_1.setMessage(this.getString(flix.com.vision.R$string.do_you_really_want_to_stop_playback_and_));
        v1_1.setButton1("CANCEL", new C4.g());
        v1_1.setButton2("YES", new C4.h(this));
        try {
            v1_1.show(v0_0, "");
            return;
        } catch (Exception v0_1) {
            v0_1.printStackTrace();
            return;
        }
    }

    public void onActivityResult(int p1, int p2, android.content.Intent p3)
    {
        super.onActivityResult(p1, p2, p3);
        return;
    }

    public void onBackPressed()
    {
        if (this.e.getVisibility() != 0) {
            if (!this.w.isControlsShown()) {
                this.w.showControls();
                try {
                    this.w.stop();
                    this.w.release();
                } catch (Exception) {
                }
                super.onBackPressed();
                this.finish();
                return;
            } else {
                this.w.hideControls();
                return;
            }
        } else {
            this.e.startAnimation(this.n);
            this.e.setVisibility(8);
            return;
        }
    }

    public void onBuffering(int p2)
    {
        if (p2 >= 100) {
            com.github.ybq.android.spinkit.SpinKitView v2_1 = this.b;
            if (v2_1 != null) {
                v2_1.setVisibility(8);
            }
        } else {
            com.github.ybq.android.spinkit.SpinKitView v2_2 = this.b;
            if (v2_2 != null) {
                v2_2.setVisibility(0);
                return;
            }
        }
        return;
    }

    public void onCompletion(flix.com.vision.bvp.BetterVideoPlayer p4)
    {
        java.util.ArrayList v1 = this.a;
        if (this.u < v1.size()) {
            android.net.Uri v0_5 = ((flix.com.vision.models.ChannelTv) v1.get(this.u)).url;
            p4.reset();
            p4.setSource(android.net.Uri.parse(v0_5));
            return;
        } else {
            return;
        }
    }

    public void onCreate(android.os.Bundle p11)
    {
        h5.o.applyTheme(this);
        super.onCreate(p11);
        this.setContentView(flix.com.vision.R$layout.activity_exo_media);
        android.os.Handler v11_103 = this.getIntent().getStringExtra("type");
        this.E = v11_103;
        if (v11_103 == null) {
            this.E = "1";
        }
        if ((flix.com.vision.App.getInstance().s.getInt("player_index", 0) == 0) || (this.E.equalsIgnoreCase("3"))) {
            android.os.Handler v11_58 = 0;
        } else {
            v11_58 = 1;
        }
        this.H = v11_58;
        android.widget.Toast.makeText(this.getApplicationContext(), "", 0);
        org.greenrobot.eventbus.EventBus.getDefault().register(this);
        this.b = ((com.github.ybq.android.spinkit.SpinKitView) this.findViewById(flix.com.vision.R$id.buffering_view));
        this.f = ((androidx.recyclerview.widget.RecyclerView) this.findViewById(flix.com.vision.R$id.listview));
        this.B = ((android.widget.TextView) this.findViewById(flix.com.vision.R$id.channel_toast_text));
        this.D = ((android.widget.LinearLayout) this.findViewById(flix.com.vision.R$id.tutorial_overlay));
        this.w = ((flix.com.vision.bvp.BetterVideoPlayer) this.findViewById(flix.com.vision.R$id.video_view));
        this.findViewById(flix.com.vision.R$id.pause_icon);
        this.x = ((android.widget.TextView) this.findViewById(flix.com.vision.R$id.channel_name_label));
        this.y = ((android.widget.ImageView) this.findViewById(flix.com.vision.R$id.btn_close_player));
        this.w.setAutoPlay(1);
        this.w.setHideControlsOnPlay(1);
        this.w.setHideControlsDuration(5000);
        this.w.setCallback(this);
        this.w.enableSwipeGestures(this.getWindow());
        this.w.setTVMode(1);
        this.w.C.setProgressTintList(android.content.res.ColorStateList.valueOf(h5.o.getAccentColor(this)));
        this.w.C.setThumbTintList(android.content.res.ColorStateList.valueOf(h5.o.getAccentColor(this)));
        this.v = this.getWindow().getDecorView();
        android.os.Handler v11_4 = this.w;
        if ((v11_4 != null) && (v11_4.getSurfaceView() != null)) {
            this.w.getSurfaceView().getHolder().setFormat(-2);
        }
        this.w.getToolbar().inflateMenu(flix.com.vision.R$menu.menu_live_tv);
        android.os.Handler v11_13 = this.w.getToolbar().getMenu();
        if (flix.com.vision.App.K) {
            v11_13.clear();
        }
        android.os.Handler v11_14 = this.w;
        if ((v11_14 != null) && (v11_14.getToolbar() != null)) {
            android.os.Handler v11_18 = this.w.getToolbar();
            v11_18.postDelayed(new B4.m(3, this, v11_18), 50);
        }
        android.os.Handler v11_19 = this.y;
        if (v11_19 != null) {
            v11_19.setOnClickListener(new A4.r(this, 2));
        }
        this.w.getToolbar().setOnMenuItemClickListener(new B0.a(this, 3));
        this.f.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
        java.util.ArrayList v6 = this.a;
        flix.com.vision.models.ChannelTv v4_5 = new D4.t(this.getBaseContext(), v6, this, this.d, 200);
        this.c = v4_5;
        this.f.setAdapter(v4_5);
        this.c.notifyDataSetChanged();
        this.e = ((android.widget.RelativeLayout) this.findViewById(flix.com.vision.R$id.channels_rel));
        this.v = this.getWindow().getDecorView();
        android.os.Handler v11_31 = this.w;
        if ((v11_31 != null) && (v11_31.getSurfaceView() != null)) {
            this.w.getSurfaceView().getHolder().setFormat(-2);
        }
        android.os.Handler v11_55;
        this.v.setSystemUiVisibility(1028);
        this.F = android.view.animation.AnimationUtils.loadAnimation(this.getApplicationContext(), flix.com.vision.R$anim.slide_down);
        this.j = android.view.animation.AnimationUtils.loadAnimation(this.getApplicationContext(), flix.com.vision.R$anim.slide_up);
        this.t = android.view.animation.AnimationUtils.loadAnimation(this.getApplicationContext(), flix.com.vision.R$anim.slide_down2);
        this.s = android.view.animation.AnimationUtils.loadAnimation(this.getApplicationContext(), flix.com.vision.R$anim.slide_up2);
        this.m = android.view.animation.AnimationUtils.loadAnimation(this.getApplicationContext(), flix.com.vision.R$anim.slide_left);
        this.n = android.view.animation.AnimationUtils.loadAnimation(this.getApplicationContext(), flix.com.vision.R$anim.slide_right);
        if (!this.getIntent().getBooleanExtra("from_favorites", 0)) {
            v11_55 = flix.com.vision.App.getInstance().e;
        } else {
            v11_55 = flix.com.vision.App.getInstance().f;
        }
        String v2_13 = this.getIntent().getIntExtra("actual_index", 0);
        int v3_13 = ((flix.com.vision.models.ChannelTv) this.getIntent().getParcelableExtra("channel"));
        if (v3_13 != 0) {
            v2_13 = v11_55.indexOf(v3_13);
        }
        if ((v2_13 < null) || (v2_13 >= v11_55.size())) {
            v2_13 = 0;
        }
        v6.clear();
        int v3_16 = Math.min((v2_13 + 100), v11_55.size());
        while (v2_13 < v3_16) {
            v6.add(((flix.com.vision.models.ChannelTv) v11_55.get(v2_13)));
            v2_13++;
        }
        this.u = 0;
        android.os.Handler v11_59 = this.c;
        if (v11_59 != null) {
            v11_59.notifyDataSetChanged();
        }
        if (!v6.isEmpty()) {
            this.playChannel(((flix.com.vision.models.ChannelTv) v6.get(this.u)), 0);
        }
        this.F = android.view.animation.AnimationUtils.loadAnimation(this.getApplicationContext(), flix.com.vision.R$anim.slide_down);
        if (!flix.com.vision.App.getInstance().s.getBoolean("hint_tv_player_updown_shown", 0)) {
            flix.com.vision.App.getInstance().s.edit().putBoolean("hint_tv_player_updown_shown", 1).apply();
            new android.os.Handler().postDelayed(new C4.e(this, 3), 3000);
        }
        return;
    }

    public void onDestroy()
    {
        if (!this.H) {
            super.onDestroy();
            return;
        } else {
            super.onDestroy();
            return;
        }
    }

    public void onError(flix.com.vision.bvp.BetterVideoPlayer p3, Exception p4)
    {
        android.os.Handler v3_0 = this.b;
        if (v3_0 != null) {
            v3_0.setVisibility(8);
        }
        android.os.Handler v3_4 = this.a;
        if (v3_4.size() != 0) {
            if ((this.u >= v3_4.size()) || (this.u < 0)) {
                this.u = 0;
            }
            C4.e v4_2 = new StringBuilder("Failed: ");
            v4_2.append(((flix.com.vision.models.ChannelTv) v3_4.get(this.u)).label);
            this.h(v4_2.toString());
            C4.e v4_6 = (this.u + 1);
            this.u = v4_6;
            if (v4_6 >= v3_4.size()) {
                this.u = 0;
            }
            new android.os.Handler().postDelayed(new C4.e(this, 4), 1200);
            return;
        } else {
            return;
        }
    }

    public boolean onKeyDown(int p4, android.view.KeyEvent p5)
    {
        flix.com.vision.bvp.BetterVideoPlayer v4_14 = this.z.getDirectionPressed(p5);
        if (v4_14 == null) {
            if (this.e.getVisibility() != 0) {
                if (!this.w.isControlsShown()) {
                    this.e(-1);
                }
                return 1;
            }
        } else {
            if (v4_14 == 1) {
                if ((this.e.getVisibility() != 0) && (!this.w.isControlsShown())) {
                    this.w.showControls();
                    return 1;
                }
            } else {
                if (v4_14 == 2) {
                    if (this.e.getVisibility() != 0) {
                        if (this.e.getVisibility() == 8) {
                            this.g();
                        }
                    } else {
                        this.e.startAnimation(this.n);
                        this.e.setVisibility(8);
                    }
                    return 1;
                } else {
                    if (v4_14 == 3) {
                        if (this.e.getVisibility() != 0) {
                            if (!this.w.isControlsShown()) {
                                this.e(1);
                            }
                            return 1;
                        }
                    } else {
                        if ((v4_14 == 4) || (v4_14 == 5)) {
                            if (this.e.getVisibility() != 0) {
                                if (!this.w.isPlaying()) {
                                    if (!this.w.isPrepared()) {
                                        this.w.showControls();
                                    } else {
                                        this.w.start();
                                    }
                                } else {
                                    this.w.pause();
                                }
                                return 1;
                            } else {
                                return 0;
                            }
                        } else {
                            if (v4_14 == 10) {
                                if (this.e.getVisibility() != 0) {
                                    if (!this.w.isControlsShown()) {
                                        this.w.showControls();
                                        try {
                                            this.w.stop();
                                            this.w.release();
                                        } catch (Exception) {
                                        }
                                        super.onBackPressed();
                                        this.finish();
                                        return 1;
                                    } else {
                                        this.w.hideControls();
                                        return 1;
                                    }
                                } else {
                                    this.e.startAnimation(this.n);
                                    this.e.setVisibility(8);
                                    return 1;
                                }
                            } else {
                                if (v4_14 == 11) {
                                    if (this.e.getVisibility() != 0) {
                                        try {
                                            this.f.scrollToPosition(this.u);
                                        } catch (flix.com.vision.bvp.BetterVideoPlayer v4_9) {
                                            v4_9.printStackTrace();
                                        }
                                        this.g();
                                    } else {
                                        this.e.startAnimation(this.n);
                                        this.e.setVisibility(8);
                                    }
                                    return 1;
                                }
                            }
                        }
                    }
                }
            }
        }
        return 0;
    }

    public void onMessageEvent()
    {
        if (this.w.isControlsShown()) {
            this.w.hideControls();
        }
        return;
    }

    public void onMessageEvent(S4.e p1)
    {
        if ((p1.a.ordinal() == 0) && (this.e.getVisibility() == 0)) {
            this.f();
        }
        return;
    }

    public void onMessageEvent(flix.com.vision.models.PlayerEvent p2)
    {
        p2.action.ordinal();
        return;
    }

    public void onPaused(flix.com.vision.bvp.BetterVideoPlayer p5)
    {
        try {
            android.os.Handler v0_0 = this.G;
        } catch (android.os.Handler v0_1) {
            v0_1.printStackTrace();
            new android.os.Handler().postDelayed(new C4.i(this, p5), 2000);
            return;
        }
        if (v0_0 == null) {
            new android.os.Handler().postDelayed(new C4.i(this, p5), 2000);
            return;
        } else {
            this.A.removeCallbacks(v0_0);
            new android.os.Handler().postDelayed(new C4.i(this, p5), 2000);
            return;
        }
    }

    public void onPrepared(flix.com.vision.bvp.BetterVideoPlayer p5)
    {
        android.os.Handler v0_0 = this.a;
        C4.j v1_0 = this.b;
        if (v1_0 != null) {
            v1_0.setVisibility(8);
        }
        try {
            C4.j v1_5 = this.x;
        } catch (C4.j v1_6) {
            v1_6.printStackTrace();
            try {
                ((flix.com.vision.models.ChannelTv) v0_0.get(this.u)).has_played = 1;
            } catch (android.os.Handler v0_3) {
                v0_3.printStackTrace();
            }
            new android.os.Handler().postDelayed(new C4.j(p5), 200);
            return;
        }
        if (v1_5 == null) {
        } else {
            v1_5.setText(((flix.com.vision.models.ChannelTv) v0_0.get(this.u)).label);
        }
    }

    public void onPreparing()
    {
        com.github.ybq.android.spinkit.SpinKitView v0 = this.b;
        if (v0 != null) {
            v0.setVisibility(0);
        }
        return;
    }

    public void onStarted(flix.com.vision.bvp.BetterVideoPlayer p2)
    {
        p2 = this.b;
        if (p2 != null) {
            p2.setVisibility(8);
        }
        return;
    }

    public void onToggleControls(boolean p4)
    {
        C4.e v0_0 = this.x;
        long v1_0 = 8;
        if (v0_0 != null) {
            v0_0.setVisibility(8);
        }
        C4.e v0_5 = this.y;
        if (v0_5 != null) {
            if (!flix.com.vision.App.K) {
                if ((p4 != null) && (this.e.getVisibility() != 0)) {
                    v1_0 = 0;
                }
                v0_5.setVisibility(v1_0);
            } else {
                v0_5.setVisibility(8);
            }
        }
        if (p4 != null) {
            android.os.Handler v4_1 = this.G;
            C4.e v0_1 = this.A;
            if (v4_1 != null) {
                v0_1.removeCallbacks(v4_1);
            }
            android.os.Handler v4_3 = new C4.f(0);
            this.G = v4_3;
            v0_1.postDelayed(v4_3, 5000);
            if (flix.com.vision.App.K) {
                new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(new C4.e(this, 5), 100);
            }
        }
        return;
    }

    public final synthetic void onVideoSizeChanged(int p1, int p2)
    {
        M4.a.a(this, p1, p2);
        return;
    }

    public final synthetic boolean onVideoSurfaceTouched()
    {
        return M4.a.b(this);
    }

    public void onWindowFocusChanged(boolean p2)
    {
        super.onWindowFocusChanged(p2);
        if (p2 != null) {
            this.v.setSystemUiVisibility(5894);
        }
        return;
    }

    public void playChannel(flix.com.vision.models.ChannelTv p4, boolean p5)
    {
        C4.k v0_0 = this.b;
        if (v0_0 != null) {
            v0_0.setVisibility(0);
        }
        if (p4 != null) {
            C4.k v0_8 = this.x;
            if (v0_8 != null) {
                v0_8.setText(p4.label);
            }
        }
        if (p5 == null) {
            this.u = this.a.indexOf(p4);
        }
        try {
            this.w.reset();
            this.w.setSource(android.net.Uri.parse(p4.url));
        } catch (C4.k v0_5) {
            v0_5.printStackTrace();
        }
        if (p5 == null) {
            new android.os.Handler().postDelayed(new C4.k(this, p4), 4000);
        }
        return;
    }
}
