package flix.com.vision.bvp;
public class BetterVideoPlayer extends android.widget.RelativeLayout implements android.view.SurfaceHolder$Callback, android.view.View$OnClickListener, android.widget.SeekBar$OnSeekBarChangeListener {
    public static final synthetic int t0;
    public M4.f A;
    public android.view.SurfaceView B;
    public android.widget.SeekBar C;
    public android.widget.ProgressBar D;
    public android.widget.TextView E;
    public android.widget.TextView F;
    public android.widget.ImageButton G;
    public boolean H;
    public boolean I;
    public int J;
    public int K;
    public android.os.Handler L;
    public int M;
    public android.net.Uri N;
    public String O;
    public java.util.Map P;
    public M4.c Q;
    public android.graphics.drawable.Drawable R;
    public android.graphics.drawable.Drawable S;
    public android.graphics.drawable.Drawable T;
    public boolean U;
    public boolean V;
    public boolean W;
    public int a;
    public boolean a0;
    public android.widget.TextView b;
    public boolean b0;
    public android.widget.TextView c;
    public boolean c0;
    public android.widget.TextView d;
    public boolean d0;
    public flix.com.vision.bvp.subtitle.CaptionsView e;
    public boolean e0;
    public android.media.AudioManager f;
    public int f0;
    public long g0;
    public int h0;
    public final int i0;
    public androidx.appcompat.widget.Toolbar j;
    public final android.view.GestureDetector j0;
    public int k0;
    public boolean l0;
    public String m;
    public final M4.l m0;
    public int n;
    public final flix.com.vision.bvp.a n0;
    public boolean o0;
    public long p0;
    public final M4.m q0;
    public long r0;
    public int s;
    public M4.o s0;
    public android.content.Context t;
    public android.view.Window u;
    public android.view.View v;
    public android.view.View w;
    public android.widget.FrameLayout x;
    public android.view.View y;
    public androidx.media3.exoplayer.ExoPlayer z;

    public BetterVideoPlayer(android.content.Context p7, android.util.AttributeSet p8)
    {
        super(p7, p8);
        super.a = 0;
        super.U = 0;
        super.V = 0;
        super.W = 1;
        super.a0 = 0;
        super.b0 = 1;
        super.c0 = 0;
        super.d0 = 0;
        super.e0 = 0;
        super.f0 = 7;
        super.g0 = -1;
        super.h0 = 2000;
        super.i0 = 10000;
        super.j0 = new android.view.GestureDetector(super.t, new M4.i(super));
        super.k0 = 0;
        super.l0 = 0;
        super.m0 = new M4.l(super);
        super.n0 = new flix.com.vision.bvp.a(super);
        super.o0 = 0;
        super.p0 = -1;
        super.q0 = new M4.m(super);
        super.r0 = -1;
        try {
            super.g(p7, p8);
            return;
        } catch (Exception v7_1) {
            v7_1.printStackTrace();
            return;
        }
    }

    public static varargs void LOG(String p1, Object[] p2)
    {
        if ((p2 != null) && (p2.length > 0)) {
            String.format(p1, p2);
        }
        return;
    }

    public static void a(flix.com.vision.bvp.BetterVideoPlayer p2, boolean p3)
    {
        p2.getClass();
        if (p3 == null) {
            int v1_1 = new Object[0];
            flix.com.vision.bvp.BetterVideoPlayer.LOG("Buffering completed", v1_1);
            android.widget.SeekBar v3_4 = p2.Q;
            if (v3_4 != null) {
                v3_4.onBuffering(100);
            }
            android.widget.SeekBar v3_1 = p2.C;
            if (v3_1 != null) {
                v3_1.setSecondaryProgress(0);
                p2.D.setSecondaryProgress(0);
            }
        } else {
            int v1_0 = new Object[0];
            flix.com.vision.bvp.BetterVideoPlayer.LOG("Buffering started", v1_0);
            android.widget.ProgressBar v2_2 = p2.Q;
            if (v2_2 != null) {
                v2_2.onBuffering(0);
                return;
            }
        }
        return;
    }

    public static void b(flix.com.vision.bvp.BetterVideoPlayer p9)
    {
        p9.getClass();
        int v1_1 = new Object[0];
        flix.com.vision.bvp.BetterVideoPlayer.LOG("onPrepared()", v1_1);
        if (p9.z != null) {
            if ((!p9.H) && (!p9.o0)) {
                p9.showControls();
            }
            p9.H = 1;
            long v2_0 = p9.Q;
            if (v2_0 != 0) {
                v2_0.onPrepared(p9);
            }
            long v2_2 = p9.z.getDuration();
            p9.E.setText(h5.n.getDurationString(0));
            p9.F.setText(h5.n.getDurationString(v2_2));
            p9.C.setProgress(0);
            try {
                p9.C.setMax(((int) (v2_2 / 1000)));
            } catch (long v0_2) {
                v0_2.printStackTrace();
            }
            Exception v9_1 = p9.setControlsEnabled(1);
            if (!v9_1.d0) {
                try {
                    v9_1.z.play();
                    v9_1.z.pause();
                } catch (Exception v9_3) {
                    v9_3.printStackTrace();
                }
            } else {
                v9_1.start();
                long v0_5 = v9_1.g0;
                if (v0_5 > 0) {
                    v9_1.seekTo(v0_5);
                    v9_1.g0 = -1;
                }
            }
        }
        return;
    }

    private void setControlsEnabled(boolean p3)
    {
        android.widget.FrameLayout v0_0 = this.C;
        if (v0_0 != null) {
            int v1;
            v0_0.setEnabled(p3);
            this.G.setEnabled(p3);
            if (!p3) {
                v1 = 1053609165;
            } else {
                v1 = 1065353216;
            }
            this.G.setAlpha(v1);
            this.x.setEnabled(p3);
            return;
        } else {
            return;
        }
    }

    public void addListener(androidx.media3.common.Player$Listener p2)
    {
        if (p2 != null) {
            this.z.addListener(p2);
        }
        return;
    }

    public final void c(int p10, int p11, int p12, int p13)
    {
        if ((p12 > 0) && ((p13 > 0) && ((p10 > null) && (p11 > null)))) {
            int v12_1;
            int v13_1;
            StringBuilder v0_6 = (((double) p12) / ((double) p13));
            double v4_2 = (((double) p10) / ((double) p11));
            if (p10 >= (this.getResources().getDisplayMetrics().widthPixels / 2)) {
                int v6_4 = this.a;
                if (v6_4 == 1) {
                    if (v0_6 > v4_2) {
                        v12_1 = ((int) (((double) p11) * v0_6));
                        v13_1 = p11;
                        StringBuilder v0_1 = this.B.getLayoutParams();
                        if (!(v0_1 instanceof android.widget.FrameLayout$LayoutParams)) {
                            v0_1.width = v12_1;
                            v0_1.height = v13_1;
                            this.B.setLayoutParams(v0_1);
                        } else {
                            StringBuilder v0_3 = ((android.widget.FrameLayout$LayoutParams) v0_1);
                            v0_3.width = v12_1;
                            v0_3.height = v13_1;
                            v0_3.gravity = 17;
                            this.B.setLayoutParams(v0_3);
                        }
                        StringBuilder v0_5 = new StringBuilder("AspectRatio Applied: Mode=");
                        v0_5.append(this.a);
                        v0_5.append(" View=");
                        v0_5.append(p10);
                        v0_5.append("x");
                        v0_5.append(p11);
                        v0_5.append(" Surface=");
                        v0_5.append(v12_1);
                        v0_5.append("x");
                        v0_5.append(v13_1);
                        Object[] v11_3 = new Object[0];
                        flix.com.vision.bvp.BetterVideoPlayer.LOG(v0_5.toString(), v11_3);
                        return;
                    }
                } else {
                    if (v6_4 == 2) {
                        v12_1 = p10;
                    } else {
                        if (v0_6 <= v4_2) {
                        }
                    }
                }
                v13_1 = ((int) (((double) p10) / v0_6));
                v12_1 = p10;
            }
        }
        return;
    }

    public void changeEncoding(String p2)
    {
        this.e.changeEncoding(p2);
        return;
    }

    public final void d(android.view.View p2, int p3)
    {
        M4.j v0_0;
        if (p3 <= null) {
            v0_0 = 4;
        } else {
            v0_0 = 0;
        }
        this.M = v0_0;
        p2.animate().alpha(((float) p3)).setListener(new M4.j(this, p2));
        return;
    }

    public void disableControls()
    {
        this.e0 = 1;
        this.v.setVisibility(8);
        this.y.setVisibility(8);
        this.x.setOnTouchListener(0);
        this.x.setClickable(0);
        return;
    }

    public final androidx.media3.datasource.cache.CacheDataSource$Factory e(java.util.Map p8)
    {
        androidx.media3.datasource.cache.Cache v2_7 = java.util.concurrent.TimeUnit.SECONDS;
        androidx.media3.datasource.FileDataSource$Factory v1_1 = new okhttp3.OkHttpClient$Builder().connectTimeout(15, v2_7).readTimeout(30, v2_7).connectionPool(new okhttp3.ConnectionPool(5, 5, java.util.concurrent.TimeUnit.MINUTES));
        int v4_1 = 0;
        if (android.os.Build$VERSION.SDK_INT < 28) {
            try {
                android.content.Context v3_2 = new javax.net.ssl.TrustManager[1];
                v3_2[0] = new M4.g();
                androidx.media3.datasource.cache.Cache v2_6 = javax.net.ssl.SSLContext.getInstance("SSL");
                v2_6.init(0, v3_2, new java.security.SecureRandom());
                v1_1.sslSocketFactory(v2_6.getSocketFactory(), ((javax.net.ssl.X509TrustManager) v3_2[0]));
                v1_1.hostnameVerifier(new M4.d(0));
            } catch (androidx.media3.datasource.cache.Cache v2_11) {
                v2_11.printStackTrace();
            }
        }
        androidx.media3.datasource.cache.Cache v2_13 = new androidx.media3.datasource.okhttp.OkHttpDataSource$Factory(v1_1.build());
        androidx.media3.datasource.FileDataSource$Factory v1_5 = androidx.media3.common.util.Util.getUserAgent(this.t, "FlixVision");
        if ((p8 != null) && (p8.containsKey("User-Agent"))) {
            v1_5 = ((String) p8.get("User-Agent"));
        }
        v2_13.setUserAgent(v1_5);
        if ((p8 != null) && (!p8.isEmpty())) {
            v2_13.setDefaultRequestProperties(p8);
        }
        androidx.media3.datasource.FileDataSource$Factory v1_10 = new androidx.media3.datasource.DefaultDataSource$Factory(this.t, v2_13);
        if ((p8 != null) && (p8.containsKey("X-Offline-Mode"))) {
            v4_1 = 1;
        }
        androidx.media3.datasource.cache.CacheDataSource$Factory v8_7 = new androidx.media3.datasource.cache.CacheDataSource$Factory().setCache(flix.com.vision.services.b.getCache(this.t)).setUpstreamDataSourceFactory(v1_10).setCacheReadDataSourceFactory(new androidx.media3.datasource.FileDataSource$Factory()).setCacheWriteDataSinkFactory(0);
        if (v4_1 == 0) {
            v8_7.setFlags(2);
        } else {
            v8_7.setUpstreamDataSourceFactory(0);
            v8_7.setFlags(1);
        }
        return v8_7;
    }

    public void enableControls()
    {
        this.e0 = 0;
        this.x.setClickable(1);
        this.x.setOnTouchListener(this.n0);
        return;
    }

    public void enableSwipeGestures(android.view.Window p2)
    {
        this.c0 = 1;
        this.u = p2;
        return;
    }

    public final androidx.media3.exoplayer.source.MediaSource f(android.net.Uri p9, java.util.Map p10)
    {
        String v0_3 = p9.toString().toLowerCase();
        androidx.media3.datasource.cache.CacheDataSource$Factory v1 = this.e(p10);
        androidx.media3.common.MediaItem v2_3 = new androidx.media3.common.MediaItem$Builder().setUri(p9);
        String v3_0 = this.O;
        if (v3_0 != null) {
            v2_3.setMimeType(v3_0);
        }
        String v3_3;
        androidx.media3.common.MediaItem v2_0 = v2_3.build();
        String v3_1 = this.O;
        if ((v3_1 == null) || (!v3_1.contains("mpegURL"))) {
            v3_3 = androidx.media3.common.util.Util.inferContentType(p9);
        } else {
            v3_3 = 2;
        }
        int v4_25;
        int v6 = 0;
        if (v3_3 == 2) {
            v4_25 = 1;
        } else {
            int v4_1 = this.O;
            if (((v4_1 != 0) && (v4_1.contains("mpegURL"))) || ((v0_3.contains(".m3u8")) || ((v0_3.startsWith("data:application")) || ((v0_3.contains("/m3u8/")) || ((v0_3.contains("/hls/")) || ((v0_3.contains("playlist")) || ((v0_3.endsWith("m3u8")) || ((v0_3.contains("proxy?data=")) || ((v0_3.contains("/api/s/")) || ((v0_3.contains("carwashonline.site")) || (v0_3.contains("nectronincllc.store")))))))))))) {
            } else {
                if (!v0_3.contains("buswashsolarpanel.click")) {
                    v4_25 = 0;
                } else {
                }
            }
        }
        if ((v3_3 == null) || (v0_3.contains(".mpd"))) {
            v6 = 1;
        }
        if ((p10 == null) || (!p10.containsKey("X-Offline-Mode"))) {
            if (v4_25 == 0) {
                if (v6 == 0) {
                    return new androidx.media3.exoplayer.source.ProgressiveMediaSource$Factory(v1).createMediaSource(v2_0);
                } else {
                    return new androidx.media3.exoplayer.dash.DashMediaSource$Factory(v1).createMediaSource(v2_0);
                }
            } else {
                return new androidx.media3.exoplayer.hls.HlsMediaSource$Factory(v1).setExtractorFactory(new androidx.media3.exoplayer.hls.DefaultHlsExtractorFactory(1, 1)).setAllowChunklessPreparation(1).createMediaSource(v2_0);
            }
        } else {
            return androidx.media3.exoplayer.offline.DownloadHelper.createMediaSource(new androidx.media3.exoplayer.offline.DownloadRequest$Builder(p9.toString(), p9).setMimeType(this.O).build(), v1);
        }
    }

    public final void g(android.content.Context p9, android.util.AttributeSet p10)
    {
        Object[] v0_0 = "Exception ";
        this.setBackgroundColor(-16777216);
        if (!flix.com.vision.App.K) {
            this.a = 1;
        }
        this.t = p9;
        if (p10 == null) {
            this.n = this.getResources().getDimensionPixelSize(flix.com.vision.R$dimen.bvp_subtitle_size);
            this.s = B.h.getColor(p9, flix.com.vision.R$color.bvp_subtitle_color);
        } else {
            Object[] v10_27 = p9.getTheme().obtainStyledAttributes(p10, flix.com.vision.R$styleable.BetterVideoPlayer, 0, 0);
            androidx.media3.exoplayer.DefaultLoadControl v3_16 = v10_27.getString(flix.com.vision.R$styleable.BetterVideoPlayer_bvp_source);
            if ((v3_16 != null) && (!v3_16.trim().isEmpty())) {
                this.N = android.net.Uri.parse(v3_16);
            }
            androidx.media3.exoplayer.DefaultLoadControl v3_19 = v10_27.getString(flix.com.vision.R$styleable.BetterVideoPlayer_bvp_title);
            if ((v3_19 != null) && (!v3_19.trim().isEmpty())) {
                this.m = v3_19;
            }
            this.R = v10_27.getDrawable(flix.com.vision.R$styleable.BetterVideoPlayer_bvp_playDrawable);
            this.S = v10_27.getDrawable(flix.com.vision.R$styleable.BetterVideoPlayer_bvp_pauseDrawable);
            this.T = v10_27.getDrawable(flix.com.vision.R$styleable.BetterVideoPlayer_bvp_restartDrawable);
            this.f0 = 7;
            this.h0 = v10_27.getInteger(flix.com.vision.R$styleable.BetterVideoPlayer_bvp_hideControlsDuration, this.h0);
            this.V = v10_27.getBoolean(flix.com.vision.R$styleable.BetterVideoPlayer_bvp_hideControlsOnPlay, 0);
            this.d0 = v10_27.getBoolean(flix.com.vision.R$styleable.BetterVideoPlayer_bvp_autoPlay, 0);
            this.U = v10_27.getBoolean(flix.com.vision.R$styleable.BetterVideoPlayer_bvp_loop, 0);
            this.W = v10_27.getBoolean(flix.com.vision.R$styleable.BetterVideoPlayer_bvp_showTotalDuration, 0);
            this.a0 = v10_27.getBoolean(flix.com.vision.R$styleable.BetterVideoPlayer_bvp_showBottomProgressBar, 0);
            this.c0 = v10_27.getBoolean(flix.com.vision.R$styleable.BetterVideoPlayer_bvp_swipeGesturesEnabled, 0);
            this.b0 = v10_27.getBoolean(flix.com.vision.R$styleable.BetterVideoPlayer_bvp_showToolbar, 1);
            this.e0 = v10_27.getBoolean(flix.com.vision.R$styleable.BetterVideoPlayer_bvp_disableControls, 0);
            this.n = v10_27.getDimensionPixelSize(flix.com.vision.R$styleable.BetterVideoPlayer_bvp_captionSize, this.getResources().getDimensionPixelSize(flix.com.vision.R$dimen.bvp_subtitle_size));
            this.s = v10_27.getColor(flix.com.vision.R$styleable.BetterVideoPlayer_bvp_captionColor, B.h.getColor(p9, flix.com.vision.R$color.bvp_subtitle_color));
            v10_27.recycle();
        }
        if (this.R == null) {
            this.R = B.h.getDrawable(p9, flix.com.vision.R$drawable.bvp_action_play);
        }
        if (this.S == null) {
            this.S = B.h.getDrawable(p9, flix.com.vision.R$drawable.bvp_action_pause);
        }
        if (this.T == null) {
            this.T = B.h.getDrawable(p9, flix.com.vision.R$drawable.bvp_action_restart);
        }
        this.Q = new O4.b();
        String v9_4 = this.z;
        if (v9_4 != null) {
            v9_4.release();
        }
        String v9_6 = new androidx.media3.exoplayer.DefaultRenderersFactory(this.t);
        v9_6.setExtensionRendererMode(1);
        v9_6.setEnableDecoderFallback(1);
        v9_6.setEnableAudioFloatOutput(0);
        Object[] v10_14 = new androidx.media3.exoplayer.trackselection.DefaultTrackSelector(this.t);
        v10_14.setParameters(v10_14.buildUponParameters().setPreferredVideoMimeType("video/hevc").setPreferredAudioLanguage("en").setTunnelingEnabled(0).build());
        String v9_9 = new androidx.media3.exoplayer.ExoPlayer$Builder(this.t).setLoadControl(new androidx.media3.exoplayer.DefaultLoadControl$Builder().setAllocator(new androidx.media3.exoplayer.upstream.DefaultAllocator(1, 524288)).setBufferDurationsMs(40000, 90000, 2000, 10000).setTargetBufferBytes(134217728).setPrioritizeTimeOverSizeThresholds(1).build()).setRenderersFactory(v9_6).setTrackSelector(v10_14).build();
        this.z = v9_9;
        v9_9.setAudioAttributes(new androidx.media3.common.AudioAttributes$Builder().setUsage(1).setContentType(3).build(), 1);
        String v9_11 = new M4.f(this);
        this.A = v9_11;
        this.z.addListener(v9_11);
        String v9_12 = this.e;
        if (v9_12 != null) {
            v9_12.setPlayer(this.z);
        }
        Object[] v10_26 = new Object[0];
        flix.com.vision.bvp.BetterVideoPlayer.LOG("Media3 ExoPlayer initialized (Standard Config)", v10_26);
        return;
    }

    public java.util.ArrayList getAvailableAudioTracks()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        androidx.media3.common.Tracks v1_0 = this.z;
        if (v1_0 != null) {
            androidx.media3.common.Tracks v1_1 = v1_0.getCurrentTracks();
            int v3 = 0;
            while (v3 < v1_1.getGroups().size()) {
                androidx.media3.common.Tracks$Group v4_3 = ((androidx.media3.common.Tracks$Group) v1_1.getGroups().get(v3));
                if (v4_3.getType() == 1) {
                    int v5_1 = 0;
                    while (v5_1 < v4_3.length) {
                        M4.n v7_1;
                        String v6_2 = v4_3.getTrackFormat(v5_1);
                        M4.n v7_0 = v6_2.language;
                        if (v7_0 == null) {
                            v7_1 = "Unknown";
                        } else {
                            v7_1 = v7_0.toUpperCase();
                        }
                        String v6_4;
                        String v6_3 = v6_2.sampleMimeType;
                        if (v6_3 == null) {
                            v6_4 = "raw";
                        } else {
                            v6_4 = v6_3.replace("audio/", "");
                        }
                        boolean v8_2 = new StringBuilder();
                        v8_2.append(v7_1);
                        v8_2.append(" (");
                        v8_2.append(v6_4);
                        v8_2.append(")");
                        v0_1.add(new M4.n(v3, v5_1, v8_2.toString(), v4_3.isTrackSelected(v5_1)));
                        v5_1++;
                    }
                }
                v3++;
            }
        }
        return v0_1;
    }

    public flix.com.vision.bvp.subtitle.CaptionsView getCaptionsView()
    {
        return this.e;
    }

    public long getCurrentPosition()
    {
        long v0_0 = this.z;
        if (v0_0 != 0) {
            return v0_0.getCurrentPosition();
        } else {
            return -1;
        }
    }

    public long getDuration()
    {
        long v0_0 = this.z;
        if (v0_0 != 0) {
            return v0_0.getDuration();
        } else {
            return -1;
        }
    }

    public androidx.media3.common.Player getExoPlayer()
    {
        return this.z;
    }

    public int getHideControlsDuration()
    {
        return this.h0;
    }

    public long getOffset()
    {
        return this.e.m;
    }

    public float getPlaybackSpeed()
    {
        float v0_0 = this.z;
        if (v0_0 != 0) {
            return v0_0.getPlaybackParameters().speed;
        } else {
            return 1065353216;
        }
    }

    public android.net.Uri getSource()
    {
        return this.N;
    }

    public android.view.View getSubtitleView()
    {
        return this.e;
    }

    public android.view.SurfaceView getSurfaceView()
    {
        return this.B;
    }

    public androidx.appcompat.widget.Toolbar getToolbar()
    {
        return this.j;
    }

    public void getTracks()
    {
        try {
            T3.x0 v0_0 = this.z;
        } catch (T3.x0 v0_1) {
            v0_1.printStackTrace();
            return;
        }
        if (v0_0 != null) {
            T3.x0 v0_4 = v0_0.getCurrentTracks().getGroups().iterator();
            while (v0_4.hasNext()) {
                androidx.media3.common.Tracks$Group v1_1 = ((androidx.media3.common.Tracks$Group) v0_4.next());
                if (v1_1.getType() == 3) {
                    int v2_1 = 0;
                    while (v2_1 < v1_1.length) {
                        v1_1.getTrackFormat(v2_1);
                        v2_1++;
                    }
                }
            }
            return;
        } else {
            return;
        }
    }

    public androidx.media3.exoplayer.ExoPlayer getVideoView()
    {
        return this.z;
    }

    public void hideControls()
    {
        int v1 = 0;
        this.Q.onToggleControls(0);
        if ((!this.e0) && ((this.isControlsShown()) && (this.C != null))) {
            this.v.animate().cancel();
            this.v.setAlpha(1065353216);
            this.v.setTranslationY(0);
            this.v.setVisibility(0);
            this.v.animate().alpha(0).translationY(((float) this.v.getHeight())).setInterpolator(new android.view.animation.DecelerateInterpolator()).setListener(new M4.k(this)).start();
            android.view.View v0_13 = this.e;
            if (v0_13 != null) {
                android.view.View v0_16 = android.animation.ValueAnimator.ofInt(new int[] {v0_13.getPaddingBottom(), ((int) (this.getResources().getDisplayMetrics().density * 1101004800))}));
                v0_16.setDuration(300);
                v0_16.setInterpolator(new android.view.animation.DecelerateInterpolator());
                v0_16.addUpdateListener(new M4.e(this, 1));
                v0_16.start();
            }
            if (this.a0) {
                this.D.animate().cancel();
                this.D.setAlpha(0);
                this.D.animate().alpha(1065353216).start();
            }
            if (this.y.getVisibility() == 0) {
                if (!this.b0) {
                    v1 = 8;
                }
                this.y.setVisibility(v1);
            }
        }
        return;
    }

    public void hideToolbar()
    {
        int v0 = 0;
        this.b0 = 0;
        if (this.y.getVisibility() == 0) {
            if (!this.b0) {
                v0 = 8;
            }
            this.y.setVisibility(v0);
        }
        return;
    }

    public void hideVisualSeek()
    {
        long v0_0 = this.c;
        if (v0_0 != 0) {
            this.d(v0_0, 0);
        }
        long v0_1 = this.d;
        if (v0_1 != 0) {
            this.d(v0_1, 0);
        }
        this.r0 = -1;
        return;
    }

    public boolean isCaptionActive()
    {
        return this.l0;
    }

    public boolean isControlsShown()
    {
        if (!this.e0) {
            int v0_4 = this.v;
            if ((v0_4 != 0) && ((v0_4.getVisibility() == 0) && (this.v.getAlpha() > 1056964608))) {
                return 1;
            }
        }
        return 0;
    }

    public boolean isPlaying()
    {
        int v0_0 = this.z;
        if ((v0_0 == 0) || (!v0_0.isPlaying())) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean isPrepared()
    {
        if ((this.z == null) || (!this.H)) {
            return 0;
        } else {
            return 1;
        }
    }

    public void onAttachedToWindow()
    {
        super.onAttachedToWindow();
        String v1_0 = new Object[0];
        flix.com.vision.bvp.BetterVideoPlayer.LOG("Attached to window", v1_0);
        if (this.z != null) {
            Object[] v0_1 = new Object[0];
            flix.com.vision.bvp.BetterVideoPlayer.LOG("player not null on attach", v0_1);
        }
        return;
    }

    public void onClick(android.view.View p3)
    {
        if (p3.getId() != flix.com.vision.R$id.btnPlayPause) {
            if (p3.getId() == flix.com.vision.R$id.duration) {
                this.W = (this.W ^ 1);
            }
            return;
        } else {
            if (!this.z.isPlaying()) {
                this.start();
                return;
            } else {
                this.pause();
                return;
            }
        }
    }

    public void onDetachedFromWindow()
    {
        super.onDetachedFromWindow();
        int v0_1 = new Object[0];
        flix.com.vision.bvp.BetterVideoPlayer.LOG("Detached from window", v0_1);
        this.release();
        this.C = 0;
        this.E = 0;
        this.F = 0;
        this.G = 0;
        this.v = 0;
        this.x = 0;
        this.w = 0;
        android.os.Handler v1_0 = this.L;
        if (v1_0 != null) {
            v1_0.removeCallbacks(this.q0);
            this.L = 0;
        }
        return;
    }

    public void onFinishInflate()
    {
        super.onFinishInflate();
        boolean v0_18 = android.view.LayoutInflater.from(this.getContext());
        android.graphics.drawable.Drawable v1_33 = v0_18.inflate(flix.com.vision.R$layout.bvp_include_surface, this, 0);
        this.addView(v1_33);
        this.setKeepScreenOn(1);
        this.L = new android.os.Handler();
        this.f = ((android.media.AudioManager) this.getContext().getSystemService("audio"));
        new android.os.Handler();
        long v4_23 = ((android.view.SurfaceView) v1_33.findViewById(flix.com.vision.R$id.textureview));
        this.B = v4_23;
        if (v4_23 != 0) {
            v4_23.setZOrderOnTop(0);
            this.B.setZOrderMediaOverlay(0);
        }
        long v4_5;
        this.B.getHolder().addCallback(this);
        v1_33.findViewById(flix.com.vision.R$id.channel_logo);
        this.c = ((android.widget.TextView) v1_33.findViewById(flix.com.vision.R$id.view_forward));
        this.d = ((android.widget.TextView) v1_33.findViewById(flix.com.vision.R$id.view_backward));
        android.graphics.drawable.Drawable v1_23 = v0_18.inflate(flix.com.vision.R$layout.bvp_include_progress, this, 0);
        this.w = v1_23;
        this.D = ((android.widget.ProgressBar) v1_23.findViewById(flix.com.vision.R$id.progressBarBottom));
        this.setLoadingStyle(this.f0);
        android.graphics.drawable.Drawable v1_29 = ((android.widget.TextView) this.w.findViewById(flix.com.vision.R$id.position_textview));
        this.b = v1_29;
        v1_29.setShadowLayer(1077936128, 1077936128, 1077936128, -16777216);
        this.addView(this.w);
        android.graphics.drawable.Drawable v1_32 = new android.widget.FrameLayout(this.getContext());
        this.x = v1_32;
        v1_32.setForeground(O4.c.resolveDrawable(this.getContext(), 16843534));
        this.addView(this.x, new android.view.ViewGroup$LayoutParams(-1, -1));
        android.graphics.drawable.Drawable v1_36 = v0_18.inflate(flix.com.vision.R$layout.bvp_include_controls, this, 0);
        this.v = v1_36;
        v1_36.setFocusable(1);
        this.v.setId(flix.com.vision.R$id.bvp_include_relativelayout);
        android.graphics.drawable.Drawable v1_39 = new android.widget.RelativeLayout$LayoutParams(-1, -2);
        v1_39.addRule(12);
        this.addView(this.v, v1_39);
        android.graphics.drawable.Drawable v1_1 = v0_18.inflate(flix.com.vision.R$layout.bvp_include_topbar, this, 0);
        this.y = v1_1;
        android.graphics.drawable.Drawable v1_3 = ((androidx.appcompat.widget.Toolbar) v1_1.findViewById(flix.com.vision.R$id.toolbar));
        this.j = v1_3;
        v1_3.setTitle(this.m);
        if (!this.b0) {
            v4_5 = 8;
        } else {
            v4_5 = 0;
        }
        this.y.setVisibility(v4_5);
        android.graphics.drawable.Drawable v1_7 = ((android.widget.FrameLayout) this.v.findViewById(flix.com.vision.R$id.toolbar_container));
        if (v1_7 == null) {
            this.addView(this.y);
        } else {
            v1_7.addView(this.y);
        }
        boolean v0_0 = v0_18.inflate(flix.com.vision.R$layout.bvp_include_subtitle, this, 0);
        android.graphics.drawable.Drawable v1_11 = new android.widget.RelativeLayout$LayoutParams(-1, -1);
        long v4_12 = ((flix.com.vision.bvp.subtitle.CaptionsView) v0_0.findViewById(flix.com.vision.R$id.subs_box));
        this.e = v4_12;
        v4_12.setLayoutParams(new android.widget.FrameLayout$LayoutParams(-1, -1));
        long v4_13 = this.z;
        if (v4_13 != 0) {
            this.e.setPlayer(v4_13);
        }
        this.e.setTextSize(0, ((float) this.n));
        this.e.setTextColor(this.s);
        this.addView(v0_0, v1_11);
        boolean v0_3 = ((android.widget.SeekBar) this.v.findViewById(flix.com.vision.R$id.seeker));
        this.C = v0_3;
        v0_3.setOnSeekBarChangeListener(this);
        boolean v0_6 = ((android.widget.TextView) this.v.findViewById(flix.com.vision.R$id.position));
        this.E = v0_6;
        v0_6.setText(O4.c.getDurationString(0, 0));
        boolean v0_9 = ((android.widget.TextView) this.v.findViewById(flix.com.vision.R$id.duration));
        this.F = v0_9;
        v0_9.setText(O4.c.getDurationString(0, 1));
        this.F.setOnClickListener(this);
        boolean v0_13 = ((android.widget.ImageButton) this.v.findViewById(flix.com.vision.R$id.btnPlayPause));
        this.G = v0_13;
        v0_13.setOnClickListener(this);
        this.G.setImageDrawable(this.R);
        if (!this.e0) {
            this.enableControls();
        } else {
            this.disableControls();
        }
        this.setBottomProgressBarVisibility(this.a0);
        this.setControlsEnabled(0);
        this.prepare();
        return;
    }

    public void onProgressChanged(android.widget.SeekBar p3, int p4, boolean p5)
    {
        if (p5 != 0) {
            this.seekTo(((long) p4));
            this.b.setText(O4.c.getDurationString(((long) p4), 0));
        }
        M4.o v3_1 = this.s0;
        if (v3_1 != null) {
            v3_1.onProgressUpdateChanged(p4, -1);
        }
        return;
    }

    public void onStartTrackingTouch(android.widget.SeekBar p2)
    {
        android.widget.TextView v2_0 = this.isPlaying();
        this.I = v2_0;
        if (v2_0 != null) {
            this.z.pause();
        }
        this.b.setVisibility(0);
        return;
    }

    public void onStopTrackingTouch(android.widget.SeekBar p2)
    {
        if (this.I) {
            this.z.play();
        }
        this.b.setVisibility(8);
        return;
    }

    public void pause()
    {
        if ((this.z != null) && (this.isPlaying())) {
            this.z.pause();
            this.Q.onPaused(this);
            android.widget.ImageButton v0_6 = this.L;
            if (v0_6 != null) {
                v0_6.removeCallbacks(this.m0);
                this.L.removeCallbacks(this.q0);
                this.G.setImageDrawable(this.R);
            }
        }
        return;
    }

    public void prepare()
    {
        if ((this.N != null) && (this.z != null)) {
            this.hideControls();
            this.Q.onPreparing();
            androidx.media3.exoplayer.ExoPlayer v2_10 = this.B;
            if ((v2_10 != null) && (v2_10.getHolder().getSurface().isValid())) {
                this.z.setVideoSurfaceHolder(this.B.getHolder());
            }
            androidx.media3.exoplayer.ExoPlayer v2_8 = this.f(this.N, this.P);
            android.view.SurfaceHolder v3_6 = new StringBuilder("Preparing media source: ");
            v3_6.append(this.N.toString());
            android.view.SurfaceHolder v3_7 = new Object[0];
            flix.com.vision.bvp.BetterVideoPlayer.LOG(v3_6.toString(), v3_7);
            this.z.setMediaSource(v2_8);
            this.z.prepare();
            return;
        }
        return;
    }

    public void release()
    {
        this.H = 0;
        String v1_2 = this.z;
        if (v1_2 != null) {
            try {
                M4.m v3_1 = this.A;
            } catch (Throwable) {
                this.z = 0;
            }
            if (v3_1 != null) {
                v1_2.removeListener(v3_1);
            }
            this.z.release();
            this.z = 0;
        }
        String v1_0 = this.L;
        if (v1_0 != null) {
            v1_0.removeCallbacks(this.q0);
            this.L = 0;
        }
        Object[] v0_1 = new Object[0];
        flix.com.vision.bvp.BetterVideoPlayer.LOG("Released player and Handler", v0_1);
        return;
    }

    public void removeCaptions()
    {
        this.setCaptions(0, 0, 0);
        this.l0 = 0;
        return;
    }

    public void reset()
    {
        int v0_0 = this.z;
        if (v0_0 != 0) {
            this.H = 0;
            try {
                v0_0.stop();
                this.z.clearMediaItems();
            } catch (int v0_5) {
                StringBuilder v2_0 = new StringBuilder("Error resetting player: ");
                v2_0.append(v0_5.getMessage());
                Object[] v1_0 = new Object[0];
                flix.com.vision.bvp.BetterVideoPlayer.LOG(v2_0.toString(), v1_0);
            }
            this.N = 0;
            return;
        } else {
            return;
        }
    }

    public void resetHideTimer()
    {
        if (this.h0 >= 0) {
            try {
                android.os.Handler v0_3 = this.L;
            } catch (android.os.Handler v0_1) {
                v0_1.printStackTrace();
            }
            if (v0_3 != null) {
                int v1_1 = this.m0;
                v0_3.removeCallbacks(v1_1);
                this.L.postDelayed(v1_1, ((long) this.h0));
            }
        }
        android.os.Handler v0_2 = this.Q;
        if (v0_2 != null) {
            v0_2.onToggleControls(1);
        }
        return;
    }

    public void seekTo(long p3)
    {
        StringBuilder v0_0 = this.z;
        if (v0_0 != null) {
            v0_0.seekTo(p3);
            StringBuilder v0_2 = new StringBuilder("Seeking to position: ");
            v0_2.append(p3);
            M4.m v4_0 = new Object[0];
            flix.com.vision.bvp.BetterVideoPlayer.LOG(v0_2.toString(), v4_0);
            android.os.Handler v3_1 = this.L;
            if (v3_1 != null) {
                M4.m v4_1 = this.q0;
                v3_1.removeCallbacks(v4_1);
                this.L.post(v4_1);
            }
        }
        return;
    }

    public void setAudioTrack(M4.n p6)
    {
        androidx.media3.exoplayer.ExoPlayer v0 = this.z;
        if (v0 != null) {
            v0.setTrackSelectionParameters(v0.getTrackSelectionParameters().buildUpon().setOverrideForType(new androidx.media3.common.TrackSelectionOverride(((androidx.media3.common.Tracks$Group) this.z.getCurrentTracks().getGroups().get(p6.a)).getMediaTrackGroup(), p6.b)).build());
            return;
        } else {
            return;
        }
    }

    public void setAutoPlay(boolean p1)
    {
        this.d0 = p1;
        return;
    }

    public void setBottomProgressBarVisibility(boolean p2)
    {
        this.a0 = p2;
        if (p2 == null) {
            this.D.setVisibility(8);
            return;
        } else {
            this.D.setVisibility(0);
            return;
        }
    }

    public void setCallback(M4.c p1)
    {
        this.Q = p1;
        return;
    }

    public void setCaptionLoadListener(N4.b p2)
    {
        this.e.setCaptionsViewLoadListener(p2);
        return;
    }

    public void setCaptions(android.net.Uri p2, flix.com.vision.bvp.subtitle.CaptionsView$CMime p3, String p4)
    {
        this.e.setCaptionsSource(p2, p3, p4);
        this.e.m = 0;
        this.l0 = 1;
        return;
    }

    public void setCaptionsPath(String p2, flix.com.vision.bvp.subtitle.CaptionsView$CMime p3, String p4)
    {
        this.e.setCaptionsSource(p2, p3, p4);
        this.e.m = 0;
        this.l0 = 1;
        return;
    }

    public void setDoubleTap(int p3)
    {
        this.x.setOnTouchListener(new M3.i(this, 1));
        return;
    }

    public void setEnableClick(boolean p2)
    {
        if (p2 == null) {
            this.x.setVisibility(8);
        }
        return;
    }

    public void setEncoding(String p1)
    {
        if (p1 != null) {
            try {
                flix.com.vision.bvp.subtitle.CaptionsView.w = p1;
                return;
            } catch (Exception v1_1) {
                v1_1.printStackTrace();
            }
        }
        return;
    }

    public void setHideControlsDuration(int p1)
    {
        this.h0 = p1;
        return;
    }

    public void setHideControlsOnPlay(boolean p1)
    {
        this.V = p1;
        return;
    }

    public void setInitialPosition(int p3)
    {
        this.g0 = ((long) p3);
        return;
    }

    public void setLoadingStyle(int p1)
    {
        switch (p1) {
            case 0:
                new Q2.h();
                return;
            case 1:
                new Q2.r();
                return;
            case 2:
                new Q2.x();
                return;
            case 3:
                new Q2.v();
                return;
            case 4:
                new Q2.o();
                return;
            case 5:
                new Q2.b();
                return;
            case 6:
                new Q2.t();
                return;
            case 7:
                new Q2.d();
                return;
            case 8:
                new Q2.f();
                return;
            case 9:
                new Q2.j();
                return;
            case 10:
                new Q2.q();
                return;
            default:
                new Q2.t();
                return;
        }
    }

    public void setLoop(boolean p1)
    {
        this.U = p1;
        return;
    }

    public void setMimeType(String p1)
    {
        this.O = p1;
        return;
    }

    public void setOffSet(long p2)
    {
        this.e.m = p2;
        return;
    }

    public void setPlaybackSpeed(float p2)
    {
        if (this.z != null) {
            this.z.setPlaybackParameters(new androidx.media3.common.PlaybackParameters(p2));
            return;
        } else {
            return;
        }
    }

    public void setPreviewImage(android.graphics.Bitmap p2)
    {
        Object[] v2_1 = new Object[0];
        flix.com.vision.bvp.BetterVideoPlayer.LOG("Preview image set (stored for future use)", v2_1);
        return;
    }

    public void setProgressCallback(M4.o p1)
    {
        this.s0 = p1;
        return;
    }

    public void setProgressCallback(M4.z p1)
    {
        return;
    }

    public void setResizeMode(int p2)
    {
        this.a = p2;
        this.post(new C4.a(this, 2));
        return;
    }

    public void setSource(android.net.Uri p3)
    {
        this.N = p3;
        this.p0 = -1;
        if (this.z != null) {
            this.prepare();
        }
        return;
    }

    public void setSource(android.net.Uri p1, java.util.Map p2)
    {
        this.P = p2;
        this.setSource(p1);
        return;
    }

    public void setSubColor(int p3)
    {
        try {
            this.e.setTextColor(B.h.getColor(this.t, p3));
            return;
        } catch (android.content.res.Resources$NotFoundException) {
            this.e.setTextColor(p3);
            return;
        }
    }

    public void setSubSize(int p3)
    {
        this.e.setTextSize(0, ((float) p3));
        return;
    }

    public void setTVMode(boolean p2)
    {
        this.v.setVisibility(8);
        this.C.setVisibility(8);
        this.E.setVisibility(8);
        this.F.setVisibility(8);
        this.D.setVisibility(8);
        this.o0 = 1;
        this.setLoop(1);
        this.setBackgroundColor(-16777216);
        return;
    }

    public void setVideoView(androidx.media3.exoplayer.ExoPlayer p1)
    {
        this.z = p1;
        return;
    }

    public void setVolume(float p3)
    {
        androidx.media3.exoplayer.ExoPlayer v0 = this.z;
        if ((v0 != null) && (this.H)) {
            v0.setVolume(p3);
        }
        return;
    }

    public void showControls()
    {
        if ((!this.e0) && ((!this.isControlsShown()) && (this.C != null))) {
            this.Q.onToggleControls(1);
            this.v.animate().cancel();
            this.v.setAlpha(0);
            int v2 = 0;
            this.v.setVisibility(0);
            this.v.animate().alpha(1065353216).translationY(0).setListener(0).setInterpolator(new android.view.animation.DecelerateInterpolator()).start();
            ((android.view.View) this.e.getParent()).animate().cancel();
            if (this.e != null) {
                android.view.View v0_24 = android.animation.ValueAnimator.ofInt(new int[] {((int) (this.getResources().getDisplayMetrics().density * 1101004800)), (this.v.getHeight() + ((int) (this.getResources().getDisplayMetrics().density * 1106247680)))}));
                v0_24.setDuration(300);
                v0_24.setInterpolator(new android.view.animation.DecelerateInterpolator());
                v0_24.addUpdateListener(new M4.e(this, 0));
                v0_24.start();
            }
            if (this.a0) {
                this.D.animate().cancel();
                this.D.setAlpha(1065353216);
                this.D.animate().alpha(0).start();
            }
            android.view.View v0_33 = this.b0;
            if (v0_33 != null) {
                if (v0_33 == null) {
                    v2 = 8;
                }
                this.y.setVisibility(v2);
            }
            this.v.requestFocus();
        }
        return;
    }

    public void showToolbar()
    {
        this.b0 = 1;
        return;
    }

    public void start()
    {
        android.os.Handler v0_0 = this.z;
        if (v0_0 != null) {
            if ((this.V) && ((!this.e0) && (!v0_0.isPlaying()))) {
                this.L.postDelayed(this.m0, 500);
            }
            this.z.play();
            this.Q.onStarted(this);
            if (this.L == null) {
                this.L = new android.os.Handler();
            }
            this.L.post(this.q0);
            this.G.setImageDrawable(this.S);
            return;
        } else {
            return;
        }
    }

    public void stop()
    {
        android.widget.ImageButton v0_0 = this.z;
        if (v0_0 != null) {
            v0_0.stop();
            android.widget.ImageButton v0_2 = this.L;
            if (v0_2 != null) {
                v0_2.removeCallbacks(this.m0);
                this.L.removeCallbacks(this.q0);
                this.G.setImageDrawable(this.S);
                return;
            }
        }
        return;
    }

    public void surfaceChanged(android.view.SurfaceHolder p3, int p4, int p5, int p6)
    {
        int v3_0 = Integer.valueOf(p5);
        int v4_1 = Integer.valueOf(p6);
        Object[] v0_1 = new Object[2];
        v0_1[0] = v3_0;
        v0_1[1] = v4_1;
        flix.com.vision.bvp.BetterVideoPlayer.LOG("Surface changed: %dx%d", v0_1);
        if ((this.J == 0) || (this.K == 0)) {
            this.J = p5;
            this.K = p6;
        }
        int v3_4 = this.z;
        if ((v3_4 != 0) && (v3_4.getVideoFormat() != null)) {
            int v3_7 = this.z.getVideoFormat();
            int v4_0 = v3_7.width;
            if (v4_0 > 0) {
                int v3_8 = v3_7.height;
                if (v3_8 > 0) {
                    this.c(p5, p6, v4_0, v3_8);
                }
            }
        }
        return;
    }

    public void surfaceCreated(android.view.SurfaceHolder p3)
    {
        androidx.media3.exoplayer.ExoPlayer v0_1 = new Object[0];
        flix.com.vision.bvp.BetterVideoPlayer.LOG("Surface created", v0_1);
        androidx.media3.exoplayer.ExoPlayer v0_2 = this.z;
        if (v0_2 != null) {
            v0_2.setVideoSurfaceHolder(p3);
        }
        if (!this.H) {
            this.prepare();
        }
        return;
    }

    public void surfaceDestroyed(android.view.SurfaceHolder p3)
    {
        androidx.media3.exoplayer.ExoPlayer v0_1 = new Object[0];
        flix.com.vision.bvp.BetterVideoPlayer.LOG("Surface destroyed", v0_1);
        androidx.media3.exoplayer.ExoPlayer v0_2 = this.z;
        if (v0_2 != null) {
            v0_2.clearVideoSurfaceHolder(p3);
        }
        return;
    }

    public int toggleAspectRatio()
    {
        int v0_1 = (this.a + 1);
        this.a = v0_1;
        if (v0_1 > 2) {
            this.a = 0;
        }
        int v0_8 = this.z;
        if ((v0_8 != 0) && (v0_8.getVideoFormat() != null)) {
            int v0_4 = this.z.getVideoFormat();
            int v1_0 = v0_4.width;
            if (v1_0 > 0) {
                int v0_5 = v0_4.height;
                if (v0_5 > 0) {
                    this.c(this.J, this.K, v1_0, v0_5);
                }
            }
        }
        return this.a;
    }

    public void toggleControls()
    {
        if (!this.e0) {
            if (!this.isControlsShown()) {
                if (this.h0 >= 0) {
                    try {
                        M4.l v1 = this.m0;
                    } catch (android.os.Handler v0_2) {
                        v0_2.printStackTrace();
                    }
                    this.L.removeCallbacks(v1);
                    this.L.postDelayed(v1, ((long) this.h0));
                }
                this.showControls();
            } else {
                this.hideControls();
                return;
            }
        }
        return;
    }

    public void updateVisualSeek(long p5)
    {
        if ((this.C != null) && (this.E != null)) {
            String v0_4 = this.L;
            if (v0_4 != null) {
                v0_4.removeCallbacks(this.q0);
            }
            this.C.setProgress(((int) p5));
            this.E.setText(O4.c.getDurationString(p5, 0));
            String v0_2 = O4.c.getDurationString(p5, 0);
            if ((this.c.getVisibility() != 0) && (this.d.getVisibility() != 0)) {
                this.r0 = this.z.getCurrentPosition();
            }
            if (p5 < this.r0) {
                android.widget.TextView v5_2 = this.d;
                if (v5_2 != null) {
                    v5_2.setVisibility(0);
                    this.d.setText(v0_2);
                    this.d.animate().cancel();
                    this.d.setAlpha(1065353216);
                }
                android.widget.TextView v5_7 = this.c;
                if (v5_7 != null) {
                    v5_7.setVisibility(8);
                }
            } else {
                android.widget.TextView v5_8 = this.c;
                if (v5_8 != null) {
                    v5_8.setVisibility(0);
                    this.c.setText(v0_2);
                    this.c.animate().cancel();
                    this.c.setAlpha(1065353216);
                }
                android.widget.TextView v5_13 = this.d;
                if (v5_13 != null) {
                    v5_13.setVisibility(8);
                    return;
                }
            }
        }
        return;
    }
}
