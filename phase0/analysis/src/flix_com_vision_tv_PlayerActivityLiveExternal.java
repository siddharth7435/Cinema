package flix.com.vision.tv;
public class PlayerActivityLiveExternal extends flix.com.vision.activities.base.a implements M4.c {
    public static final synthetic int J;
    public final android.os.Handler A;
    public boolean B;
    public com.tuyenmonkey.mkloader.MKLoader C;
    public boolean D;
    public boolean E;
    public int F;
    public flix.com.vision.tv.b G;
    public flix.com.vision.models.ChannelTv H;
    public boolean I;
    public D4.t a;
    public android.widget.ImageView b;
    public android.widget.Toast c;
    public final int d;
    public android.widget.RelativeLayout e;
    public androidx.recyclerview.widget.RecyclerView f;
    public android.view.animation.Animation j;
    public android.view.animation.Animation m;
    public android.view.animation.Animation n;
    public android.view.animation.Animation s;
    public android.view.animation.Animation t;
    public android.view.animation.Animation u;
    public java.util.ArrayList v;
    public int w;
    public android.view.View x;
    public flix.com.vision.bvp.BetterVideoPlayer y;
    public final flix.com.vision.helpers.l z;

    public PlayerActivityLiveExternal()
    {
        this.d = 1919;
        this.w = 0;
        this.z = new flix.com.vision.helpers.l();
        this.A = new android.os.Handler();
        this.B = 0;
        this.D = 1;
        this.E = 0;
        this.F = 0;
        this.I = 0;
        return;
    }

    public static synthetic void e(flix.com.vision.tv.PlayerActivityLiveExternal p0)
    {
        super.onBackPressed();
        return;
    }

    public final void f()
    {
        Exception v0_0 = this.getFragmentManager();
        flix.com.vision.dialog.c v1_1 = flix.com.vision.dialog.c.newInstance(this, 1);
        v1_1.setTitle(this.getString(flix.com.vision.R$string.exit));
        v1_1.setMessage(this.getString(flix.com.vision.R$string.do_you_really_want_to_stop_playback_and_));
        v1_1.setButton1("CANCEL", new A4.s(5));
        v1_1.setButton2("YES", new A4.r(this, 11));
        try {
            v1_1.show(v0_0, "");
            return;
        } catch (Exception v0_1) {
            v0_1.printStackTrace();
            return;
        }
    }

    public void onActivityResult(int p2, int p3, android.content.Intent p4)
    {
        super.onActivityResult(p2, p3, p4);
        if ((p2 != 3344) && (p2 != 2211)) {
            return;
        } else {
            if (p3 != -1) {
                this.setResult(8888, p4);
            } else {
                this.setResult(-1, p4);
            }
            this.setResult(1);
            this.finish();
            return;
        }
    }

    public void onBackPressed()
    {
        if (this.e.getVisibility() != 0) {
            if (!this.y.isControlsShown()) {
                this.y.showControls();
                this.f();
                return;
            } else {
                this.y.hideControls();
                return;
            }
        } else {
            this.e.startAnimation(this.s);
            this.e.setVisibility(8);
            return;
        }
    }

    public void onBuffering(int p1)
    {
        return;
    }

    public void onCompletion(flix.com.vision.bvp.BetterVideoPlayer p2)
    {
        android.net.Uri v0 = p2.getSource();
        if (v0 != null) {
            p2.reset();
            p2.setSource(v0);
            return;
        } else {
            return;
        }
    }

    public void onCreate(android.os.Bundle p11)
    {
        int v11_14;
        h5.o.applyTheme(this);
        super.onCreate(p11);
        this.setContentView(flix.com.vision.R$layout.activity_player_live2);
        if (flix.com.vision.App.getInstance().s.getInt("player_index", 0) == 0) {
            v11_14 = 0;
        } else {
            v11_14 = 1;
        }
        this.B = v11_14;
        this.b = ((android.widget.ImageView) this.findViewById(flix.com.vision.R$id.channel_image_loader));
        this.C = ((com.tuyenmonkey.mkloader.MKLoader) this.findViewById(flix.com.vision.R$id.loading_progress_tv));
        this.v = this.getIntent().getParcelableArrayListExtra("channels3g");
        this.w = this.getIntent().getIntExtra("index", 0);
        this.D = flix.com.vision.App.getInstance().s.getBoolean("prefs_show_channel_logo_tv", 1);
        this.c = android.widget.Toast.makeText(this.getApplicationContext(), "", 0);
        this.f = ((androidx.recyclerview.widget.RecyclerView) this.findViewById(flix.com.vision.R$id.listview));
        int v11_53 = ((flix.com.vision.bvp.BetterVideoPlayer) this.findViewById(flix.com.vision.R$id.video_view));
        this.y = v11_53;
        v11_53.setAutoPlay(1);
        this.y.setHideControlsOnPlay(1);
        this.y.setHideControlsDuration(5000);
        this.y.setCallback(this);
        this.y.enableSwipeGestures(this.getWindow());
        this.y.setTVMode(1);
        this.y.getToolbar().inflateMenu(flix.com.vision.R$menu.menu_live_tv);
        this.y.getToolbar().getMenu();
        this.y.getToolbar().setOnMenuItemClickListener(new f5.A(this));
        this.f.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
        D4.t v4_0 = new D4.t(this.getBaseContext(), this.v, this, this.d, 200);
        this.a = v4_0;
        this.f.setAdapter(v4_0);
        this.a.notifyDataSetChanged();
        this.e = ((android.widget.RelativeLayout) this.findViewById(flix.com.vision.R$id.channels_rel));
        this.findViewById(flix.com.vision.R$id.controls);
        this.x = this.getWindow().getDecorView();
        if (this.B) {
            this.y.setVisibility(8);
        }
        this.x.setSystemUiVisibility(1028);
        this.j = android.view.animation.AnimationUtils.loadAnimation(this.getApplicationContext(), flix.com.vision.R$anim.slide_down);
        this.m = android.view.animation.AnimationUtils.loadAnimation(this.getApplicationContext(), flix.com.vision.R$anim.slide_up);
        this.u = android.view.animation.AnimationUtils.loadAnimation(this.getApplicationContext(), flix.com.vision.R$anim.slide_down2);
        this.t = android.view.animation.AnimationUtils.loadAnimation(this.getApplicationContext(), flix.com.vision.R$anim.slide_up2);
        this.n = android.view.animation.AnimationUtils.loadAnimation(this.getApplicationContext(), flix.com.vision.R$anim.slide_left);
        this.s = android.view.animation.AnimationUtils.loadAnimation(this.getApplicationContext(), flix.com.vision.R$anim.slide_right);
        int v11_29 = this.getIntent().getIntExtra("index", 0);
        this.w = v11_29;
        if ((v11_29 < 0) || (v11_29 >= this.v.size())) {
            this.w = 0;
        }
        this.y.setTVMode(1);
        this.playChannel(this.w);
        return;
    }

    public void onDestroy()
    {
        super.onDestroy();
        return;
    }

    public void onError(flix.com.vision.bvp.BetterVideoPlayer p3, Exception p4)
    {
        if (this.v.size() != 0) {
            int v3_8 = (this.F + 1);
            this.F = v3_8;
            if (v3_8 <= 2) {
                new android.os.Handler().postDelayed(new f5.w(this, 1), 2000);
                return;
            } else {
                int v3_2 = this.c;
                int v4_3 = new StringBuilder("Failed to load ");
                v4_3.append(((flix.com.vision.models.ChannelTv) this.v.get(this.w)).label);
                v3_2.setText(v4_3.toString());
                this.c.show();
                this.F = 0;
                int v4_6 = (this.w + 1);
                this.w = v4_6;
                if (v4_6 >= this.v.size()) {
                    this.w = 0;
                }
                this.playChannel(this.w);
            }
        }
        return;
    }

    public boolean onKeyDown(int p4, android.view.KeyEvent p5)
    {
        android.widget.RelativeLayout v4_4 = this.z.getDirectionPressed(p5);
        if (v4_4 == 4) {
            if (this.e.getVisibility() != 0) {
                this.y.toggleControls();
                return 1;
            }
        } else {
            if (v4_4 == 5) {
                if (!this.y.isPlaying()) {
                    if (this.y.isPrepared()) {
                        this.y.start();
                    }
                } else {
                    this.y.pause();
                }
                this.y.showControls();
                return 1;
            } else {
                if (v4_4 == 10) {
                    if (this.e.getVisibility() != 0) {
                        if (!this.y.isControlsShown()) {
                            this.y.showControls();
                            this.f();
                            return 1;
                        } else {
                            this.y.hideControls();
                            return 0;
                        }
                    } else {
                        this.e.startAnimation(this.s);
                        this.e.setVisibility(8);
                        return 0;
                    }
                } else {
                    if (v4_4 == 11) {
                        if (this.e.getVisibility() != 0) {
                            try {
                                this.f.scrollToPosition(this.w);
                            } catch (android.widget.RelativeLayout v4_22) {
                                v4_22.printStackTrace();
                            }
                            this.e.setVisibility(0);
                            this.e.startAnimation(this.n);
                        } else {
                            this.e.startAnimation(this.s);
                            this.e.setVisibility(8);
                            return 1;
                        }
                    } else {
                        return 0;
                    }
                }
            }
            return 1;
        }
        return 0;
    }

    public void onMessageEvent()
    {
        if (this.y.isControlsShown()) {
            this.y.hideControls();
        }
        return;
    }

    public void onMessageEvent(S4.e p2)
    {
        if ((p2.a.ordinal() == 0) && (this.e.getVisibility() == 0)) {
            this.e.startAnimation(this.s);
            this.e.setVisibility(8);
        }
        return;
    }

    public void onMessageEvent(flix.com.vision.models.PlayerEvent p2)
    {
        p2.action.ordinal();
        return;
    }

    public void onMessageEvent(flix.com.vision.models.StreamUrl p14)
    {
        flix.com.vision.bvp.BetterVideoPlayer v0_0 = this.y;
        if (((v0_0 == null) || ((v0_0.getSource() == null) || (!this.y.getSource().toString().equals(p14.stream_url)))) && ((p14 != null) && (!this.I))) {
            flix.com.vision.tv.PlayerActivityLiveExternal v1_5;
            this.I = 1;
            ((flix.com.vision.models.ChannelTv) this.v.get(this.w)).is_streamable = 1;
            if (!this.B) {
                v1_5 = this;
                v1_5.y.reset();
                v1_5.y.setSource(android.net.Uri.parse(p14.stream_url), p14.getHeaders());
            } else {
                if (flix.com.vision.App.getInstance().s.getInt("player_index", 0) != 1) {
                    v1_5 = this;
                    if (flix.com.vision.App.getInstance().s.getInt("player_index", 0) != 2) {
                        if (flix.com.vision.App.getInstance().s.getInt("player_index", 0) != 3) {
                            this.y.reset();
                            this.y.setSource(android.net.Uri.parse(p14.stream_url), p14.getHeaders());
                        } else {
                            flix.com.vision.helpers.q.PlayXPlayer(this, this.H.label, p14.stream_url);
                        }
                    } else {
                        flix.com.vision.helpers.q.PlayVLC(this, this.H.label, p14.stream_url, p14.player_user_agent, p14.player_referer, -1);
                    }
                } else {
                    v1_5 = this;
                    flix.com.vision.helpers.q.PlayMXPlayer(this, this.H.label, p14.stream_url, p14.player_user_agent, p14.player_referer, -1);
                }
            }
            new android.os.Handler().postDelayed(new f5.w(this, 0), 1000);
        }
        return;
    }

    public void onPause()
    {
        super.onPause();
        return;
    }

    public void onPaused(flix.com.vision.bvp.BetterVideoPlayer p2)
    {
        try {
            Exception v2_0 = this.G;
        } catch (Exception v2_1) {
            v2_1.printStackTrace();
            this.Show();
            return;
        }
        if (v2_0 == null) {
            this.Show();
            return;
        } else {
            this.A.removeCallbacks(v2_0);
            this.Show();
            return;
        }
    }

    public void onPrepared(flix.com.vision.bvp.BetterVideoPlayer p5)
    {
        this.C.setVisibility(8);
        if (!this.D) {
            this.b.setVisibility(8);
        }
        this.F = 0;
        try {
            p5.getToolbar().setTitle(((flix.com.vision.models.ChannelTv) this.v.get(this.w)).label);
        } catch (Exception v0_2) {
            v0_2.printStackTrace();
        }
        if (!this.E) {
            this.E = 1;
            try {
                p5.setVolume(1065353216);
            } catch (Exception v0_5) {
                v0_5.printStackTrace();
            }
        }
        try {
            ((flix.com.vision.models.ChannelTv) this.v.get(this.w)).has_played = 1;
        } catch (Exception v0_10) {
            v0_10.printStackTrace();
        }
        new android.os.Handler().postDelayed(new C4.a(p5, 3), 200);
        this.Show();
        return;
    }

    public void onPreparing()
    {
        return;
    }

    public void onResume()
    {
        super.onResume();
        return;
    }

    public void onStart()
    {
        super.onStart();
        org.greenrobot.eventbus.EventBus.getDefault().register(this);
        return;
    }

    public void onStarted(flix.com.vision.bvp.BetterVideoPlayer p1)
    {
        return;
    }

    public void onStop()
    {
        super.onStop();
        org.greenrobot.eventbus.EventBus.getDefault().unregister(this);
        return;
    }

    public void onToggleControls(boolean p4)
    {
        if (p4 != null) {
            flix.com.vision.tv.b v4_1 = this.G;
            android.os.Handler v0 = this.A;
            if (v4_1 != null) {
                v0.removeCallbacks(v4_1);
            }
            flix.com.vision.tv.b v4_3 = new flix.com.vision.tv.b();
            this.G = v4_3;
            v0.postDelayed(v4_3, 5000);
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
            this.x.setSystemUiVisibility(5894);
        }
        return;
    }

    public void playChannel(int p5)
    {
        android.content.Context v0_2 = ((flix.com.vision.models.ChannelTv) this.v.get(p5));
        int v1_11 = v0_2.logoUrl;
        if ((v1_11 != 0) && (v1_11.length() > 10)) {
            try {
                o4.D.get().load(v0_2.logoUrl).fit().transform(new flix.com.vision.helpers.e()).centerCrop().into(this.b);
            } catch (int v1_5) {
                v1_5.printStackTrace();
            } catch (int v1_6) {
                v1_6.printStackTrace();
            }
        }
        this.C.setVisibility(0);
        this.b.setVisibility(0);
        this.w = p5;
        android.content.Context v5_1 = flix.com.vision.App.F;
        v5_1.clear();
        int v1_9 = this.H;
        if ((v1_9 != 0) && (v1_9.links.size() > 0)) {
            v5_1.put("User-Agent", ((flix.com.vision.models.StreamUrl) this.H.links.get(0)).player_user_agent);
            v5_1.put("Referer", ((flix.com.vision.models.StreamUrl) this.H.links.get(0)).player_referer);
        }
        this.H = v0_2;
        if (!v0_2.is_streamable) {
            if (v0_2.links.size() <= 0) {
                androidx.media3.exoplayer.analytics.B.t(this.getApplicationContext(), flix.com.vision.R$string.failed_to_load_channel, this.getApplicationContext(), 1);
                return;
            } else {
                f5.n.GetStreamLink(((flix.com.vision.models.StreamUrl) v0_2.links.get(0)), flix.com.vision.tv.Constant.a);
            }
        } else {
            try {
                this.w = this.v.indexOf(v0_2);
                this.y.reset();
                this.y.setSource(android.net.Uri.parse(v0_2.url));
            } catch (android.content.Context v5_13) {
                v5_13.printStackTrace();
            }
        }
        return;
    }
}
