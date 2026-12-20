package flix.com.vision.activities.player;
public class AdultVideoPlayerActivity extends flix.com.vision.activities.base.a implements M4.c, U4.b, U4.c, U4.a {
    public static final synthetic int B;
    public final java.util.ArrayList A;
    public com.github.ybq.android.spinkit.SpinKitView a;
    public String b;
    public android.widget.RelativeLayout c;
    public androidx.recyclerview.widget.RecyclerView d;
    public android.view.animation.Animation e;
    public android.view.animation.Animation f;
    public android.view.View j;
    public flix.com.vision.bvp.BetterVideoPlayer m;
    public final flix.com.vision.helpers.l n;
    public long s;
    public final android.os.Handler t;
    public final C4.b u;
    public boolean v;
    public String w;
    public final java.util.ArrayList x;
    public final java.util.ArrayList y;
    public D4.h z;

    public AdultVideoPlayerActivity()
    {
        this.n = new flix.com.vision.helpers.l();
        new android.os.Handler();
        this.s = -1;
        this.t = new android.os.Handler();
        this.u = new C4.b(this);
        this.v = 1;
        this.x = new java.util.ArrayList();
        this.y = new java.util.ArrayList();
        this.A = new java.util.ArrayList();
        return;
    }

    public static synthetic void e(flix.com.vision.activities.player.AdultVideoPlayerActivity p1)
    {
        p1.getClass();
        try {
            p1.m.stop();
            p1.m.release();
            super.onBackPressed();
            p1.finish();
        } catch (Exception) {
        }
        return;
    }

    public void OnStreamResolvedSuccess(java.util.ArrayList p3)
    {
        org.greenrobot.eventbus.EventBus v0_0 = this.a;
        if (v0_0 != null) {
            v0_0.setVisibility(8);
        }
        org.greenrobot.eventbus.EventBus v0_2 = this.y;
        v0_2.clear();
        v0_2.addAll(p3);
        C4.d v3_2 = new C4.d(this);
        v3_2.a = 1;
        org.greenrobot.eventbus.EventBus.getDefault().post(v3_2);
        return;
    }

    public void OnVideoListSuccess(java.util.ArrayList p2)
    {
        C4.d v0_1 = new C4.d(this);
        v0_1.b = p2;
        v0_1.a = 0;
        org.greenrobot.eventbus.EventBus.getDefault().post(v0_1);
        return;
    }

    public final void f(flix.com.vision.models.adult.AdultVideo p4)
    {
        try {
            if (p4 != null) {
                flix.com.vision.App.getInstance().n.addAdultHistory(p4);
            } else {
                R4.f v4_4 = this.getIntent().getStringExtra("videoUrl");
                R4.f v0_1 = this.getIntent().getStringExtra("title");
                String v1_2 = this.getIntent().getStringExtra("image_url");
                flix.com.vision.models.adult.AdultVideo v2_2 = new flix.com.vision.models.adult.AdultVideo();
                v2_2.title = v0_1;
                v2_2.img_url = v1_2;
                v2_2.url = v4_4;
                if ((v0_1 != null) && (v4_4 != null)) {
                    flix.com.vision.App.getInstance().n.addAdultHistory(v2_2);
                    return;
                }
            }
        } catch (Exception) {
        }
        return;
    }

    public final void g()
    {
        if (this.v) {
            this.c.startAnimation(this.f);
            this.c.setVisibility(8);
            this.d.clearFocus();
            return;
        } else {
            return;
        }
    }

    public void getVideos()
    {
        if (this.v) {
            new X4.g(this, this).process(this.w);
            return;
        } else {
            return;
        }
    }

    public final void h()
    {
        Exception v0_0 = this.getFragmentManager();
        flix.com.vision.dialog.c v1_1 = flix.com.vision.dialog.c.newInstance(this, 1);
        v1_1.setTitle(this.getString(flix.com.vision.R$string.exit));
        v1_1.setMessage(this.getString(flix.com.vision.R$string.do_you_really_want_to_stop_playback_and_));
        v1_1.setButton1("CANCEL", new A4.s(2));
        v1_1.setButton2("YES", new A4.r(this, 1));
        try {
            v1_1.show(v0_0, "");
            return;
        } catch (Exception v0_1) {
            v0_1.printStackTrace();
            return;
        }
    }

    public final void i()
    {
        if (this.v) {
            this.c.setVisibility(0);
            this.c.startAnimation(this.e);
            this.d.requestFocus();
            return;
        } else {
            return;
        }
    }

    public void onBackPressed()
    {
        super.onBackPressed();
        if (!this.m.isControlsShown()) {
            this.h();
            return;
        } else {
            this.m.hideControls();
            return;
        }
    }

    public void onBuffering(int p2)
    {
        com.github.ybq.android.spinkit.SpinKitView v2_0 = this.a;
        if ((v2_0 != null) && ((v2_0.getVisibility() == 8) && (!this.m.isPlaying()))) {
            this.a.setVisibility(0);
        }
        return;
    }

    public void onCompletion(flix.com.vision.bvp.BetterVideoPlayer p1)
    {
        try {
            p1.start();
        } catch (Exception) {
        }
        return;
    }

    public void onCreate(android.os.Bundle p4)
    {
        h5.o.applyTheme(this);
        super.onCreate(p4);
        org.greenrobot.eventbus.EventBus.getDefault().register(this);
        this.setContentView(flix.com.vision.R$layout.activity_player_adult);
        this.a = ((com.github.ybq.android.spinkit.SpinKitView) this.findViewById(flix.com.vision.R$id.buffering_view));
        this.c = ((android.widget.RelativeLayout) this.findViewById(flix.com.vision.R$id.relativeview_videos));
        String v4_21 = ((androidx.recyclerview.widget.RecyclerView) this.findViewById(flix.com.vision.R$id.recyclerview_videos));
        this.d = v4_21;
        androidx.media3.exoplayer.analytics.B.v(v4_21, 5);
        this.d.setLayoutManager(new flix.com.vision.helpers.CenterLayoutManager(this, 1, 0));
        String v4_25 = new D4.h(this, this, this.A);
        this.z = v4_25;
        this.d.setAdapter(v4_25);
        this.v = flix.com.vision.App.getInstance().s.getBoolean("pref_show_adult_zone_hide_related", 1);
        String v4_31 = ((flix.com.vision.bvp.BetterVideoPlayer) this.findViewById(flix.com.vision.R$id.video_view));
        this.m = v4_31;
        v4_31.addListener(new C4.c(this));
        this.f(0);
        this.m.setAutoPlay(1);
        this.m.setBottomProgressBarVisibility(1);
        this.m.setHideControlsOnPlay(1);
        this.m.setHideControlsDuration(10000);
        this.m.setCallback(this);
        this.m.enableSwipeGestures(this.getWindow());
        this.m.C.setProgressTintList(android.content.res.ColorStateList.valueOf(h5.o.getAccentColor(this)));
        this.m.C.setThumbTintList(android.content.res.ColorStateList.valueOf(h5.o.getAccentColor(this)));
        this.m.getToolbar().inflateMenu(flix.com.vision.R$menu.menu_simple_video_player_adult);
        this.m.getToolbar().setOnMenuItemClickListener(new B0.a(this, 2));
        this.m.getToolbar().getMenu();
        String v4_2 = this.getWindow().getDecorView();
        this.j = v4_2;
        v4_2.setSystemUiVisibility(1028);
        this.e = android.view.animation.AnimationUtils.loadAnimation(this.getApplicationContext(), flix.com.vision.R$anim.slide_left);
        this.f = android.view.animation.AnimationUtils.loadAnimation(this.getApplicationContext(), flix.com.vision.R$anim.slide_right);
        this.b = this.getIntent().getStringExtra("url");
        this.w = this.getIntent().getStringExtra("videoUrl");
        this.m.getToolbar().setTitle(this.getIntent().getStringExtra("title"));
        String v4_15 = new flix.com.vision.models.adult.AdultVideo();
        v4_15.url = this.w;
        this.x.add(v4_15);
        String v4_17 = this.b;
        if (v4_17 != null) {
            this.playAdultLink(v4_17);
        }
        this.getVideos();
        return;
    }

    public void onDestroy()
    {
        super.onDestroy();
        return;
    }

    public void onError(flix.com.vision.bvp.BetterVideoPlayer p1, Exception p2)
    {
        h5.h.makeToast(this, p2.getMessage(), 1);
        return;
    }

    public boolean onKeyDown(int p6, android.view.KeyEvent p7)
    {
        long v2_7;
        C4.b v0_7 = this.n.getDirectionPressed(p7);
        long v1_11 = this.getCurrentFocus();
        if (v1_11 == 0) {
            v2_7 = 0;
        } else {
            v2_7 = v1_11.getParent();
        }
        if ((v1_11 == 0) || ((p6 == 4) || ((!(v2_7 instanceof androidx.appcompat.widget.ActionMenuView)) && (v1_11.getId() != this.m.C.getId())))) {
            if ((v0_7 != 1) && ((v0_7 != 7) && ((v0_7 != 2) && (v0_7 != 6)))) {
                if ((this.m.isControlsShown()) || (v0_7 != 4)) {
                    if (!this.m.isControlsShown()) {
                        this.m.showControls();
                    }
                    if ((v0_7 == null) || (v0_7 == 3)) {
                        if (this.c.getVisibility() != 0) {
                            this.i();
                            return 1;
                        }
                    } else {
                        if (v0_7 == 4) {
                            this.m.toggleControls();
                            return 1;
                        } else {
                            if (v0_7 != 5) {
                                switch (v0_7) {
                                    case 8:
                                    case 9:
                                    case 8:
                                    case 9:
                                        break;
                                    case 10:
                                        if (!this.m.isControlsShown()) {
                                            this.h();
                                            return 1;
                                        } else {
                                            this.m.hideControls();
                                            return 1;
                                        }
                                    case 11:
                                        if (this.c.getVisibility() != 0) {
                                            this.i();
                                            return 1;
                                        } else {
                                            this.g();
                                            return 1;
                                        }
                                    default:
                                        return 0;
                                }
                            }
                            if (!this.m.isPlaying()) {
                                if (this.m.isPrepared()) {
                                    this.m.start();
                                }
                            } else {
                                this.m.pause();
                            }
                            this.m.showControls();
                            return 1;
                        }
                    }
                    return 0;
                } else {
                    if (!this.m.isPlaying()) {
                        if (this.m.isPrepared()) {
                            this.m.start();
                        }
                    } else {
                        this.m.pause();
                    }
                    this.m.showControls();
                    return 1;
                }
            } else {
                if (this.s == -1) {
                    this.s = this.m.getCurrentPosition();
                    if (this.m.isPlaying()) {
                        this.m.pause();
                    }
                }
                if ((v0_7 != 1) && (v0_7 != 7)) {
                    flix.com.vision.bvp.BetterVideoPlayer v6_5 = 1;
                } else {
                    v6_5 = -1;
                }
                long v2_2 = (this.s + ((long) (v6_5 * 15000)));
                this.s = v2_2;
                if (v2_2 < 0) {
                    this.s = 0;
                }
                if (this.s > this.m.getDuration()) {
                    this.s = this.m.getDuration();
                }
                this.m.updateVisualSeek(this.s);
                flix.com.vision.bvp.BetterVideoPlayer v6_12 = this.t;
                C4.b v0_6 = this.u;
                v6_12.removeCallbacks(v0_6);
                v6_12.postDelayed(v0_6, 400);
                return 1;
            }
        } else {
            return super.onKeyDown(p6, p7);
        }
    }

    public void onMessageEvent()
    {
        if (this.m.isControlsShown()) {
            this.m.hideControls();
        }
        return;
    }

    public void onMessageEvent(C4.d p5)
    {
        int v0_0 = p5.b;
        e.r v1_0 = 0;
        if ((v0_0 == 0) || (v0_0.size() <= 0)) {
            if (p5.a) {
                A4.g v5_11 = this.y;
                if ((!flix.com.vision.App.getInstance().s.getBoolean("pref_adult_zone_always_play_best", 1)) || (v5_11.size() <= 0)) {
                    int v0_6 = new java.util.ArrayList();
                    while (v1_0 < v5_11.size()) {
                        v0_6.add(((flix.com.vision.models.adult.AdultLink) v5_11.get(v1_0)).label.toUpperCase(java.util.Locale.ROOT));
                        v1_0++;
                    }
                    e.r v1_2 = new CharSequence[v0_6.size()];
                    int v0_8 = ((CharSequence[]) v0_6.toArray(v1_2));
                    e.r v1_4 = new e.r(new android.view.ContextThemeWrapper(this, flix.com.vision.R$style.AlertDialogCustom));
                    v1_4.setSingleChoiceItems(v0_8, -1, new A4.f(4, this, v5_11));
                    v1_4.setOnDismissListener(new A4.g(4));
                    v1_4.show();
                } else {
                    this.playAdultLink(((flix.com.vision.models.adult.AdultLink) v5_11.get(0)).stream_url);
                    return;
                }
            }
            return;
        } else {
            int v0_11 = this.A;
            v0_11.clear();
            v0_11.addAll(p5.b);
            this.z.notifyDataSetChanged();
            this.d.scrollToPosition(0);
            return;
        }
    }

    public void onPaused(flix.com.vision.bvp.BetterVideoPlayer p5)
    {
        new android.os.Handler().postDelayed(new B4.m(1, this, p5), 2000);
        return;
    }

    public void onPrepared(flix.com.vision.bvp.BetterVideoPlayer p5)
    {
        android.os.Handler v0_0 = this.a;
        if (v0_0 != null) {
            v0_0.setVisibility(8);
        }
        new android.os.Handler().postDelayed(new C4.a(p5, 0), 200);
        return;
    }

    public void onPreparing()
    {
        return;
    }

    public void onStarted(flix.com.vision.bvp.BetterVideoPlayer p1)
    {
        return;
    }

    public void onToggleControls(boolean p2)
    {
        if (this.A.size() > 0) {
            if (p2 == 0) {
                if (this.c.getVisibility() == 0) {
                    this.g();
                }
            } else {
                if (this.c.getVisibility() != 0) {
                    this.i();
                    return;
                }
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
            this.j.setSystemUiVisibility(5894);
        }
        return;
    }

    public void openAdultVideo(int p5)
    {
        String v0_0 = this.x;
        java.util.ArrayList v2 = this.A;
        if ((v0_0.size() == 0) || (androidx.media3.exoplayer.analytics.B.g(1, v0_0) != v2.get(p5))) {
            v0_0.add(((flix.com.vision.models.adult.AdultVideo) v2.get(p5)));
        }
        this.m.getToolbar().setTitle(((flix.com.vision.models.adult.AdultVideo) v2.get(p5)).title);
        this.g();
        String v0_3 = this.a;
        if (v0_3 != null) {
            v0_3.setVisibility(0);
        }
        this.w = ((flix.com.vision.models.adult.AdultVideo) v2.get(p5)).url;
        this.f(((flix.com.vision.models.adult.AdultVideo) v2.get(p5)));
        new X4.c(this, this).process(this.w);
        this.getVideos();
        return;
    }

    public void playAdultLink(String p2)
    {
        try {
            this.m.reset();
            this.m.setSource(android.net.Uri.parse(p2));
            return;
        } catch (Exception v2_2) {
            v2_2.printStackTrace();
            return;
        }
    }
}
