package flix.com.vision.activities.player;
public class SimpleVideoPlayer extends e.v implements M4.c, U4.f, U4.g, M4.o, U4.j {
    public static boolean f1 = False;
    public android.view.View A;
    public android.view.animation.Animation A0;
    public flix.com.vision.bvp.BetterVideoPlayer B;
    public android.view.animation.Animation B0;
    public final flix.com.vision.helpers.l C;
    public android.view.animation.Animation C0;
    public android.os.Handler D;
    public android.view.animation.Animation D0;
    public android.widget.TextView E;
    public android.view.animation.Animation E0;
    public android.widget.TextView F;
    public boolean F0;
    public android.widget.TextView G;
    public boolean G0;
    public android.widget.TextView H;
    public flix.com.vision.dialog.c H0;
    public android.widget.TextView I;
    public com.google.android.gms.cast.framework.CastSession I0;
    public flix.com.vision.models.Movie J;
    public com.google.android.gms.cast.framework.SessionManager J0;
    public android.widget.ImageView K;
    public final C4.O K0;
    public android.widget.ImageView L;
    public boolean L0;
    public android.widget.ImageView M;
    public java.util.ArrayList M0;
    public android.widget.ImageView N;
    public int N0;
    public android.widget.LinearLayout O;
    public boolean O0;
    public android.widget.FrameLayout P;
    public boolean P0;
    public android.widget.FrameLayout Q;
    public android.view.animation.Animation Q0;
    public D4.w0 R;
    public android.view.animation.Animation R0;
    public final java.util.ArrayList S;
    public boolean S0;
    public android.widget.LinearLayout T;
    public boolean T0;
    public android.widget.TextView U;
    public boolean U0;
    public androidx.recyclerview.widget.RecyclerView V;
    public boolean V0;
    public D4.r0 W;
    public android.os.CountDownTimer W0;
    public final java.util.ArrayList X;
    public android.os.CountDownTimer X0;
    public boolean Y;
    public boolean Y0;
    public boolean Z;
    public boolean Z0;
    public boolean a;
    public com.google.android.gms.cast.framework.CastContext a0;
    public final CharSequence[] a1;
    public boolean b;
    public boolean b0;
    public final CharSequence[] b1;
    public android.widget.ImageView c;
    public boolean c0;
    public flix.com.vision.models.IntroDbResponse$Segment c1;
    public boolean d;
    public long d0;
    public flix.com.vision.models.IntroDbResponse$Segment d1;
    public boolean e;
    public final android.os.Handler e0;
    public float e1;
    public boolean f;
    public final C4.F f0;
    public int g0;
    public String h0;
    public int i0;
    public android.widget.TextClock j;
    public String j0;
    public String k0;
    public boolean l0;
    public androidx.mediarouter.app.MediaRouteButton m;
    public boolean m0;
    public android.widget.ImageView n;
    public final android.os.Handler n0;
    public final C4.H o0;
    public String p0;
    public String q0;
    public int r0;
    public java.util.ArrayList s;
    public int s0;
    public com.github.ybq.android.spinkit.SpinKitView t;
    public int t0;
    public android.widget.RelativeLayout u;
    public C4.r u0;
    public android.widget.RelativeLayout v;
    public boolean v0;
    public androidx.recyclerview.widget.RecyclerView w;
    public boolean w0;
    public android.graphics.Typeface x;
    public int x0;
    public h5.i y;
    public int y0;
    public String z;
    public String z0;

    public SimpleVideoPlayer()
    {
        this.a = 0;
        this.b = 1;
        this.d = 0;
        this.e = 0;
        this.f = 1;
        this.s = new java.util.ArrayList();
        this.C = new flix.com.vision.helpers.l();
        this.D = new android.os.Handler();
        this.S = new java.util.ArrayList();
        this.X = new java.util.ArrayList();
        this.Y = 0;
        this.Z = 0;
        this.b0 = 0;
        this.c0 = 0;
        this.d0 = -1;
        this.e0 = new android.os.Handler();
        this.f0 = new C4.F(this);
        this.i0 = 0;
        this.j0 = 0;
        this.k0 = 0;
        this.l0 = 0;
        this.m0 = 0;
        this.n0 = new android.os.Handler();
        this.o0 = new C4.H(this);
        this.v0 = 0;
        this.w0 = 0;
        this.x0 = 0;
        this.y0 = -1;
        this.z0 = 0;
        this.F0 = 0;
        this.G0 = 0;
        this.H0 = 0;
        this.K0 = new C4.O(this);
        this.L0 = 0;
        this.M0 = new java.util.ArrayList();
        this.N0 = -1;
        this.P0 = 0;
        this.S0 = 0;
        this.T0 = 0;
        this.U0 = 0;
        this.V0 = 0;
        this.Y0 = 0;
        this.Z0 = 0;
        CharSequence[] v3_5 = new CharSequence[7];
        v3_5[0] = "18sp";
        v3_5[1] = "23sp";
        v3_5[2] = "28sp";
        v3_5[3] = "33sp";
        v3_5[4] = "38sp";
        v3_5[5] = "48sp";
        v3_5[6] = "58sp";
        this.a1 = v3_5;
        CharSequence[] v3_7 = new CharSequence[46];
        v3_7[0] = "Default Charset";
        v3_7[1] = "UTF-8 utf-8";
        v3_7[2] = "UTF-16 LE utf-16 le";
        v3_7[3] = "UTF-16 BE utf-16 be";
        v3_7[4] = "Western (Windows 1252) windows-1252";
        v3_7[5] = "Western (ISO 8859-1) iso-8859-1";
        v3_7[6] = "Western (ISO 8859-3) iso-8859-3";
        v3_7[7] = "Western (ISO 8859-15) iso-8859-15";
        v3_7[8] = "Western (Mac Roman) macroman";
        v3_7[9] = "Arabic (Windows 1256) windows-1256";
        v3_7[10] = "Arabic (ISO 8859-6) iso-8859-6";
        v3_7[11] = "Baltic (Windows 1257) windows-1257";
        v3_7[12] = "Baltic (ISO 8859-4) iso-8859-4";
        v3_7[13] = "Celtic (ISO 8859-14) iso-8859-14";
        v3_7[14] = "Central European (Windows 1250) windows-1250";
        v3_7[15] = "Central European (ISO 8859-2) iso-8859-2";
        v3_7[16] = "Central European (CP 852) cp-852";
        v3_7[17] = "Cyrillic (Windows 1251) windows-1251";
        v3_7[18] = "Cyrillic (CP 866) cp-866";
        v3_7[19] = "Cyrillic (ISO 8859-5) iso-8859-5";
        v3_7[20] = "Cyrillic (KO18-R) koi8-r";
        v3_7[21] = "Cyrillic (KOI8-U) koi8-u";
        v3_7[22] = "Estonian (ISO 8859-13) iso-8859-13";
        v3_7[23] = "Greek (Windows 1253) windows-1253";
        v3_7[24] = "Greek (ISO 8859-7) iso-8859-7";
        v3_7[25] = "Hebrew (Windows 1255) windows-1255";
        v3_7[26] = "Hebrew (ISO 8859-8) iso-8859-8";
        v3_7[27] = "Nordic (ISO 8859-10) iso-8859-10";
        v3_7[28] = "Romanian (ISO 8859-16) iso-8859-16";
        v3_7[29] = "Turkish (Windows 1254) windows-1254";
        v3_7[30] = "Turkish (ISO 8859-9) iso-8859-9";
        v3_7[31] = "Vietnamese (Windows 1258) windows-1258";
        v3_7[32] = "Simplified Chinese (GBK) gbk";
        v3_7[33] = "Simplified Chinese (GB18030) gb18030";
        v3_7[34] = "Traditional Chinese (Big5) c950";
        v3_7[35] = "Traditional Chinese (Big5-HKSCS) big5-hkscs";
        v3_7[36] = "Japanese (Shift JIS) Shift_JIS";
        v3_7[37] = "Japanese (EUC-JP) EUC_JP_LINUX";
        v3_7[38] = "Korean (EUC-KR) euc-kr";
        v3_7[39] = "Thai (Windows 874) windows-874";
        v3_7[40] = "Latin/Thai (ISO 8859-11) iso-8859-11";
        v3_7[41] = "Cyrillic (KOI8-RU) koi8-ru";
        v3_7[42] = "Tajik (KO18-T) KOI8_R";
        v3_7[43] = "Simplified Chinese (GB 2312) EUC_CN";
        v3_7[44] = "Nordic DOS (CP 865) Cp865";
        v3_7[45] = "Western European DOS (CP 850) cp850";
        this.b1 = v3_7;
        this.e1 = 1065353216;
        return;
    }

    public static synthetic void e(flix.com.vision.activities.player.SimpleVideoPlayer p6, flix.com.vision.dialog.c p7)
    {
        p6.getClass();
        p7.dismiss();
        try {
            p6.k();
        } catch (Exception) {
            super.onBackPressed();
            p6.finish();
            return;
        }
        if (p6.j0 != null) {
            int v7_4 = p6.B;
            if (v7_4 != 0) {
                int v7_6 = ((int) v7_4.getCurrentPosition());
                flix.com.vision.models.Movie v0_1 = p6.B.getDuration();
                if ((v7_6 > 5000) && ((v0_1 <= 0) || (((((long) v7_6) * 100) / v0_1) <= 90))) {
                    flix.com.vision.App.getInstance().s.edit().putInt(p6.j0, v7_6).apply();
                    if (p6.J != null) {
                        flix.com.vision.App.getInstance().n.addtoWatching(p6.J);
                        e5.q.pushPlaybackProgress(p6.J, p6.j0, v7_6, p6.r0, p6.s0);
                    }
                }
            }
        }
        int v7_2 = p6.B;
        if (v7_2 == 0) {
            super.onBackPressed();
            p6.finish();
            return;
        } else {
            v7_2.stop();
            p6.B.release();
            p6.B = 0;
            super.onBackPressed();
            p6.finish();
            return;
        }
    }

    public static void f(flix.com.vision.activities.player.SimpleVideoPlayer p6)
    {
        try {
            android.view.MenuItem v1_0 = p6.B;
        } catch (String v6_4) {
            v6_4.printStackTrace();
            return;
        }
        if (v1_0 == null) {
            return;
        } else {
            if (v1_0.getToolbar() != null) {
                android.view.MenuItem v1_2 = p6.B.getToolbar().getMenu().findItem(flix.com.vision.R$id.audio_track_button);
                if (v1_2 == null) {
                    return;
                } else {
                    java.util.ArrayList v2_2 = p6.B.getAvailableAudioTracks();
                    int v4 = 1;
                    if (v2_2.size() <= 1) {
                        v4 = 0;
                    } else {
                    }
                    v1_2.setVisible(v4);
                    p6.h();
                    if (v4 == 0) {
                        return;
                    } else {
                        p6.F(v1_2, flix.com.vision.R$drawable.voice_chat_24px, 0);
                        String v6_2 = new StringBuilder("Audio Tracks Found: ");
                        v6_2.append(v2_2.size());
                        v6_2.append(". Showing button.");
                        Object[] v0_3 = new Object[0];
                        flix.com.vision.bvp.BetterVideoPlayer.LOG(v6_2.toString(), v0_3);
                        return;
                    }
                }
            } else {
                return;
            }
        }
    }

    public static void g(flix.com.vision.activities.player.SimpleVideoPlayer p2)
    {
        try {
            android.view.MenuItem v0_0 = p2.B;
        } catch (Exception) {
            return;
        }
        if (v0_0 == null) {
            return;
        } else {
            if (v0_0.getToolbar() != null) {
                android.view.MenuItem v0_1 = p2.B.getToolbar().getMenu().findItem(flix.com.vision.R$id.action_download);
                if (v0_1 == null) {
                    return;
                } else {
                    if ((p2.e) || (p2.d)) {
                        int v1_3 = 0;
                    } else {
                        v1_3 = 1;
                    }
                    v0_1.setVisible(v1_3);
                    p2.h();
                    return;
                }
            } else {
                return;
            }
        }
    }

    public final void A()
    {
        try {
            int v1_3 = this.J.logoUrl;
            int v2_24 = this.getIntent().getStringExtra("title");
        } catch (Exception) {
            return;
        }
        if ((v1_3 == 0) || (v1_3.isEmpty())) {
            android.widget.TextView v0_33 = this.N;
            if (v0_33 != null) {
                v0_33.setVisibility(8);
            }
            this.E.setVisibility(0);
            if ((!this.J.isSeries()) && (!this.J.isAnime())) {
                android.widget.TextView v0_56 = this.J;
                if (!v0_56.drama) {
                    if ((v0_56.getTitle() == null) || ((this.J.getTitle().isEmpty()) || (!this.e))) {
                        if (v2_24 != 0) {
                            this.E.setText(v2_24);
                        }
                    } else {
                        this.E.setText(this.J.getTitle());
                    }
                    this.F.setVisibility(8);
                    android.widget.TextView v0_39 = this.i0;
                    if (v0_39 <= null) {
                        this.G.setText(this.J.getYear());
                    } else {
                        android.widget.TextView v0_43;
                        if (v0_39 <= 60) {
                            android.widget.TextView v0_42 = new StringBuilder();
                            v0_42.append(this.i0);
                            v0_42.append("m");
                            v0_43 = v0_42.toString();
                        } else {
                            android.widget.TextView v0_45 = new StringBuilder();
                            v0_45.append((this.i0 / 60));
                            v0_45.append("h ");
                            v0_45.append((this.i0 % 60));
                            v0_45.append("m");
                            v0_43 = v0_45.toString();
                        }
                        int v1_15 = this.G;
                        int v2_15 = new StringBuilder();
                        v2_15.append(this.J.getYear());
                        v2_15.append("  \u00b7  ");
                        v2_15.append(v0_43);
                        v1_15.setText(v2_15.toString());
                    }
                    if (!this.e) {
                        this.G.setCompoundDrawables(0, 0, 0, 0);
                        return;
                    } else {
                        android.widget.TextView v0_52 = B.h.getDrawable(this, flix.com.vision.R$drawable.ic_download);
                        if (v0_52 == null) {
                            return;
                        } else {
                            v0_52.mutate();
                            v0_52.setBounds(0, 0, ((int) this.G.getTextSize()), ((int) this.G.getTextSize()));
                            v0_52.setTint(android.graphics.Color.parseColor("#B3FFFFFF"));
                            this.G.setCompoundDrawables(v0_52, 0, 0, 0);
                            this.G.setCompoundDrawablePadding(((int) (this.getResources().getDisplayMetrics().density * 1086324736)));
                            return;
                        }
                    }
                } else {
                }
            }
            if (this.e) {
                if ((this.J.getTitle() == null) || (this.J.getTitle().isEmpty())) {
                    if (v2_24 != 0) {
                        this.E.setText(v2_24);
                    }
                } else {
                    this.E.setText(this.J.getTitle());
                }
                if (this.r0 <= 0) {
                    this.F.setVisibility(8);
                } else {
                    this.F.setVisibility(0);
                    android.widget.TextView v0_76 = this.F;
                    int v1_28 = new StringBuilder("S");
                    v1_28.append(this.r0);
                    v1_28.append("E");
                    v1_28.append(this.s0);
                    v0_76.setText(v1_28.toString());
                }
            } else {
                android.widget.TextView v0_77 = this.E;
                int v1_31 = new StringBuilder();
                v1_31.append(this.J.getTitle());
                v1_31.append(" \u00b7 S");
                v1_31.append(this.r0);
                v1_31.append("E");
                v1_31.append(this.s0);
                v0_77.setText(v1_31.toString());
                android.widget.TextView v0_1 = this.q0;
                if ((v0_1 == null) || (v0_1.isEmpty())) {
                    this.q0 = this.getIntent().getStringExtra("title_episode");
                }
                android.widget.TextView v0_5 = this.q0;
                if ((v0_5 == null) || (v0_5.isEmpty())) {
                    this.F.setVisibility(8);
                } else {
                    this.F.setVisibility(0);
                    this.F.setText(this.q0);
                }
            }
        } else {
            android.widget.ImageView v8_1 = this.N;
            if (v8_1 == null) {
            } else {
                v8_1.setVisibility(0);
                this.E.setVisibility(8);
                if (!v1_3.startsWith("http")) {
                    v1_3 = "https://image.tmdb.org/t/p/w500".concat(v1_3);
                }
                ((com.bumptech.glide.m) ((com.bumptech.glide.m) com.bumptech.glide.c.with(this).load(v1_3).dontAnimate()).diskCacheStrategy(p2.u.a)).into(this.N);
                if ((!this.J.isSeries()) && (!this.J.isAnime())) {
                    if (!this.J.drama) {
                        this.F.setVisibility(8);
                    } else {
                    }
                }
                android.widget.TextView v0_23 = this.q0;
                if ((v0_23 == null) || (v0_23.isEmpty())) {
                    this.q0 = this.getIntent().getStringExtra("title_episode");
                }
                android.widget.TextView v0_27 = this.q0;
                if ((v0_27 == null) || ((v0_27.isEmpty()) || (this.e))) {
                    if ((!this.e) || (this.r0 <= 0)) {
                        this.F.setVisibility(8);
                    } else {
                        this.F.setVisibility(0);
                        android.widget.TextView v0_35 = this.F;
                        int v1_7 = new StringBuilder("S");
                        v1_7.append(this.r0);
                        v1_7.append("E");
                        v1_7.append(this.s0);
                        v0_35.setText(v1_7.toString());
                    }
                } else {
                    this.F.setVisibility(0);
                    android.widget.TextView v0_37 = this.F;
                    int v1_10 = new StringBuilder("S");
                    v1_10.append(this.r0);
                    v1_10.append("E");
                    v1_10.append(this.s0);
                    v1_10.append(" - ");
                    v1_10.append(this.q0);
                    v0_37.setText(v1_10.toString());
                }
            }
        }
    }

    public final void B()
    {
        if (android.os.Build$VERSION.SDK_INT >= 26) {
            android.app.PictureInPictureParams v0_2 = C4.n.c();
            float v1_7 = this.B;
            if ((v1_7 != 0) && (v1_7.getExoPlayer() != null)) {
                float v1_3 = this.B.getExoPlayer().getVideoSize();
                if ((v1_3.width > 0) && (v1_3.height > 0)) {
                    android.util.Rational v2_3 = new android.util.Rational(v1_3.width, v1_3.height);
                    float v1_5 = v2_3.floatValue();
                    if (v1_5 <= 1075377603) {
                        if (v1_5 < 1054226903) {
                            v2_3 = new android.util.Rational(100, 239);
                        }
                    } else {
                        v2_3 = new android.util.Rational(239, 100);
                    }
                    C4.n.s(v0_2, v2_3);
                }
            }
            C4.n.z(this, C4.n.d(v0_2));
        }
        return;
    }

    public final void C()
    {
        if (this.j0 == null) {
            this.B.getCurrentPosition();
            android.view.MenuItem v0_6 = this.B.getToolbar().getMenu().findItem(flix.com.vision.R$id.play_pause_button);
            if (v0_6 != null) {
                this.F(v0_6, flix.com.vision.R$drawable.play_circle_40px, 0);
                return;
            }
        } else {
            android.view.MenuItem v0_9 = ((int) this.B.getCurrentPosition());
            flix.com.vision.App.getInstance().s.edit().putInt(this.j0, v0_9).apply();
            flix.com.vision.App.getInstance().n.addtoWatching(this.J);
            e5.q.pushPlaybackProgress(this.J, this.j0, v0_9, this.r0, this.s0);
        }
        return;
    }

    public final void D()
    {
        java.util.ArrayList v0_0 = this.S;
        this.q();
        this.Y0 = 0;
        this.b = 1;
        this.T0 = 0;
        this.U0 = 0;
        this.b0 = 0;
        this.Z = 0;
        if (!this.c0) {
            this.c0 = 1;
            String v4_6 = this.W0;
            if (v4_6 != null) {
                v4_6.cancel();
            }
            this.m0 = 0;
            this.G0 = 0;
            this.c0 = 1;
            this.w();
            this.v0 = 0;
            this.T0 = 0;
            this.U0 = 0;
            this.B.hideControls();
            this.B.hideToolbar();
            this.B.pause();
            this.B.stop();
            this.B.reset();
            if ((this.s0 <= flix.com.vision.App.getInstance().z.size()) && (!flix.com.vision.App.getInstance().z.isEmpty())) {
                String v4_22 = this.s;
                if (v4_22 != null) {
                    v4_22.clear();
                } else {
                    this.s = new java.util.ArrayList();
                }
                flix.com.vision.App.C.clear();
                this.M0.clear();
                this.N0 = -1;
                this.O0 = 0;
                this.B.removeCaptions();
                this.O();
                this.F0 = 0;
                this.G0 = 0;
                this.Q.setVisibility(8);
                String v4_31 = new StringBuilder();
                v4_31.append(this.J.getMovieId());
                v4_31.append("");
                v4_31.append(this.r0);
                v4_31.append("");
                v4_31.append(this.s0);
                this.j0 = v4_31.toString();
                try {
                    String v4_36 = ((flix.com.vision.models.Episode) v0_0.get((this.s0 - 1)));
                } catch (Exception) {
                    String v4_0 = new StringBuilder("Episode ");
                    v4_0.append(this.s0);
                    this.q0 = v4_0.toString();
                    this.A();
                    if (this.w != null) {
                        flix.com.vision.models.VideoSource v1_5 = new D4.w0(this, v0_0, (this.s0 - 1));
                        this.R = v1_5;
                        this.w.setAdapter(v1_5);
                        this.w.scrollToPosition((this.s0 - 1));
                    }
                    this.K(0);
                    new android.os.Handler().postDelayed(new C4.r(this, 4), 2000);
                    java.util.ArrayList v0_5 = this.J;
                    flix.com.vision.models.VideoSource v1_13 = ((flix.com.vision.models.Episode) flix.com.vision.App.getInstance().z.get((this.s0 - 1)));
                    int v6_2 = this.r0;
                    int v7 = this.s0;
                    this.s.clear();
                    flix.com.vision.App.C.clear();
                    if (!v0_5.isDrama()) {
                        if (!v0_5.isAnime()) {
                            if ((v0_5.getImdbID() != null) && (!v0_5.getImdbID().isEmpty())) {
                                new android.os.Handler().postDelayed(new C4.w(this, v0_5, v6_2, v7), 2000);
                            }
                            if ((flix.com.vision.api.realdebrid.RealDebridCommon.e) || ((flix.com.vision.api.premiumize.PremiumizeCommon.a) || ((flix.com.vision.api.alldebrid.AllDebridCommon.c) || ((L4.b.a) || (I4.b.a))))) {
                                new a5.p(this, v0_5, this).process(v6_2, v7, 1);
                                new a5.l(this, v0_5, this).process(v6_2, v7, 1);
                                new a5.d(this, v0_5, this).process(v6_2, v7, 1);
                                new Z4.k(this, v0_5, this).process(v6_2, v7);
                                new Z4.b(this, v0_5, this).process(v6_2, v7);
                            }
                            flix.com.vision.models.VideoSource v1_35;
                            if (v0_5.seasons == null) {
                                v1_35 = 0;
                            } else {
                                v1_35 = v0_5.getSeason_count();
                            }
                            new flix.com.vision.processors.english.O(this, v0_5, this).process(v6_2, v7, v1_35, v0_5.last_air_date);
                            new flix.com.vision.processors.english.B(this, v0_5, this).process(v6_2, v7);
                            new flix.com.vision.processors.english.q(this, v0_5, this).process(v6_2, v7);
                            new flix.com.vision.extractors.VixSrcExtractor(this, this, v0_5).extractEpisode(v6_2, v7);
                            new flix.com.vision.processors.english.E(this, v0_5, this).process(v6_2, v7);
                            new flix.com.vision.processors.english.t(this, v0_5, this).process(v6_2, v7);
                            new flix.com.vision.processors.english.F(this, v0_5, this).process(v6_2, v7);
                            new flix.com.vision.processors.english.v(this, v0_5, this).process(v6_2, v7);
                            new flix.com.vision.processors.english.Q(this, v0_5, this).process(v6_2, v7);
                            if ((v0_5.getImdbID() != null) && (v0_5.getImdbID().length() > 0)) {
                                flix.com.vision.models.VideoSource v1_56 = new StringBuilder("https://vidsrc.sh/embed/tv/");
                                v1_56.append(v0_5.getImdbID());
                                v1_56.append("/");
                                v1_56.append(v6_2);
                                v1_56.append("/");
                                flix.com.vision.models.VideoSource v1_57 = A.y.k(v1_56, v7, "/");
                                String v5_2 = new flix.com.vision.models.VideoSource();
                                v5_2.streamUrl = v1_57;
                                v5_2.label = "1080p - 720p - 480p [FLIXVISION5-1]";
                                v5_2.is_embed = 1;
                                this.s.add(v5_2);
                                flix.com.vision.App.C.add(v5_2);
                                flix.com.vision.models.VideoSource v1_62 = new StringBuilder("https://vixsrc.to/tv/");
                                v1_62.append(v0_5.getImdbID());
                                v1_62.append("/");
                                v1_62.append(v6_2);
                                v1_62.append("/");
                                v1_62.append(v7);
                                flix.com.vision.models.VideoSource v1_63 = v1_62.toString();
                                String v5_6 = new flix.com.vision.models.VideoSource();
                                v5_6.streamUrl = v1_63;
                                v5_6.label = "1080p - 720p - 480p - [VIDRIFT]";
                                v5_6.is_embed = 1;
                                this.s.add(v5_6);
                                flix.com.vision.App.C.add(v5_6);
                                flix.com.vision.models.VideoSource v1_68 = new StringBuilder("https://vidsrc.cc/v2/embed/tv/");
                                v1_68.append(v0_5.getImdbID());
                                v1_68.append("/");
                                v1_68.append(v6_2);
                                v1_68.append("/");
                                v1_68.append(v7);
                                java.util.ArrayList v0_7 = v1_68.toString();
                                flix.com.vision.models.VideoSource v1_70 = new flix.com.vision.models.VideoSource();
                                v1_70.streamUrl = v0_7;
                                v1_70.label = "1080p - 720p - 480p - [FLIXER]";
                                v1_70.is_embed = 1;
                                this.s.add(v1_70);
                                flix.com.vision.App.C.add(v1_70);
                            }
                        } else {
                            flix.com.vision.models.VideoSource v1_71 = v1_13.url;
                            if (v1_71 != null) {
                                v1_71 = v1_71.replace("www9.gogoanime.io", "gogoanime.pe").replace("gogoanime.io", "gogoanime.pe");
                            }
                            if (v1_71 != null) {
                                new flix.com.vision.processors.english.b(this, this, v0_5).Process(v1_71);
                            }
                        }
                    } else {
                        new b5.b(this, v0_5, this).process(v1_13.url);
                    }
                    new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(new C4.r(this, 5), 8000);
                    new android.os.Handler().postDelayed(new C4.r(this, 6), 30000);
                    this.m0 = 0;
                    this.b0 = 0;
                    this.Z = 0;
                    java.util.ArrayList v0_16 = this.W0;
                    if (v0_16 != null) {
                        v0_16.cancel();
                    }
                }
                if (v4_36 == null) {
                    String v4_38 = new StringBuilder("Episode ");
                    v4_38.append(this.s0);
                    this.q0 = v4_38.toString();
                } else {
                    this.q0 = v4_36.title;
                }
            } else {
                h5.h.makeToast(this, this.getString(flix.com.vision.R$string.error_indexing_episodes_list), 1);
                return;
            }
        }
        return;
    }

    public final void E(flix.com.vision.models.VideoSource p6, boolean p7)
    {
        if (p6 != null) {
            this.z0 = p6.label;
            this.P();
        }
        if (this.c0) {
            this.x0 = 0;
        } else {
            java.util.HashMap v0_9 = this.B;
            if (v0_9 == null) {
            } else {
                java.util.HashMap v0_1 = ((int) v0_9.getCurrentPosition());
                if (v0_1 > 5000) {
                    this.x0 = v0_1;
                }
            }
        }
        java.util.HashMap v0_3;
        if (this.x0 <= 5000) {
            v0_3 = 0;
        } else {
            v0_3 = 1;
        }
        this.w0 = v0_3;
        java.util.HashMap v0_4 = this.B;
        if (v0_4 != null) {
            v0_4.stop();
            this.B.reset();
        }
        java.util.HashMap v0_7 = new java.util.HashMap();
        flix.com.vision.bvp.BetterVideoPlayer v1_0 = p6.headers;
        if ((v1_0 == null) || (!v1_0.containsKey("User-Agent"))) {
            v0_7.put("User-Agent", "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36");
        } else {
            v0_7.put("User-Agent", ((String) p6.headers.get("User-Agent")));
        }
        if (this.e) {
            v0_7.put("X-Offline-Mode", "true");
        }
        flix.com.vision.bvp.BetterVideoPlayer v1_8 = p6.referer;
        if ((v1_8 != null) && (!v1_8.isEmpty())) {
            v0_7.put("Referer", p6.referer);
        }
        flix.com.vision.bvp.BetterVideoPlayer v1_12 = p6.headers;
        if ((v1_12 != null) && (!v1_12.isEmpty())) {
            v0_7.putAll(p6.headers);
        }
        if (this.B != null) {
            flix.com.vision.bvp.BetterVideoPlayer v1_16 = p6.mimeType;
            if ((v1_16 == null) || (v1_16.isEmpty())) {
                this.B.setMimeType(0);
            } else {
                this.B.setMimeType(p6.mimeType);
            }
            this.B.setSource(android.net.Uri.parse(p6.streamUrl), v0_7);
            if (p7 != null) {
                this.B.removeCaptions();
            }
            Object[] v7_1 = new Object[0];
            flix.com.vision.bvp.BetterVideoPlayer.LOG("playSource: Preparing and starting playback", v7_1);
            this.B.prepare();
            this.B.start();
        }
        return;
    }

    public final void F(android.view.MenuItem p1, int p2, boolean p3)
    {
        android.graphics.drawable.Drawable v2_1 = B.h.getDrawable(this, p2);
        if (v2_1 != null) {
            android.content.res.ColorStateList v3_2;
            android.graphics.drawable.Drawable v2_3 = F.c.wrap(v2_1).mutate();
            if (p3 == null) {
                v3_2 = flix.com.vision.R$color.color_toolbar_icon;
            } else {
                v3_2 = flix.com.vision.R$color.color_toolbar_icon_active;
            }
            F.c.setTintList(v2_3, B.h.getColorStateList(this, v3_2));
            p1.setIcon(v2_3);
            return;
        } else {
            return;
        }
    }

    public final void G(boolean p2)
    {
        if (p2 == null) {
            if (!this.S0) {
                this.t.setVisibility(8);
                return;
            } else {
                this.y();
                return;
            }
        } else {
            if (!this.S0) {
                this.t.setVisibility(0);
                return;
            } else {
                this.M();
                return;
            }
        }
    }

    public final void H()
    {
        Exception v0_0 = this.getFragmentManager();
        flix.com.vision.dialog.c v1_1 = flix.com.vision.dialog.c.newInstance(this, 1);
        v1_1.setTitle(this.getString(flix.com.vision.R$string.exit));
        v1_1.setMessage(this.getString(flix.com.vision.R$string.do_you_really_want_to_stop_playback_and_));
        v1_1.setButton1("CANCEL", new B4.n(v1_1, 2));
        v1_1.setButton2("EXIT", new A4.k(3, this, v1_1));
        if ((!flix.com.vision.App.K) && (android.os.Build$VERSION.SDK_INT >= 26)) {
            v1_1.setButton3("MINIMIZE", new C4.p(this, 0));
        }
        try {
            v1_1.show(v0_0, "");
            return;
        } catch (Exception v0_1) {
            v0_1.printStackTrace();
            return;
        }
    }

    public final void I()
    {
        this.P0 = 0;
        Exception v0_2 = this.getFragmentManager();
        flix.com.vision.dialog.c v1_1 = flix.com.vision.dialog.c.newInstance(this, 1);
        v1_1.setTitle(this.getString(flix.com.vision.R$string.subtitle_not_found_via_api));
        v1_1.setMessage(this.getString(flix.com.vision.R$string.would_you_like_to_download_directly_from));
        v1_1.setButton2("CANCEL", new A4.s(3));
        v1_1.setButton1("YES, DOWNLOAD", new C4.p(this, 5));
        try {
            v1_1.show(v0_2, "");
            return;
        } catch (Exception v0_1) {
            v0_1.printStackTrace();
            return;
        }
    }

    public final void J()
    {
        if ((!this.J.isAnime()) && (!this.J.drama)) {
            Exception v0_4 = this.getFragmentManager();
            flix.com.vision.dialog.c v1_0 = flix.com.vision.dialog.c.newInstance(this, 1);
            String v2_1 = new StringBuilder();
            v2_1.append(flix.com.vision.App.getInstance().s.getString("sub_lang_name_1", "English"));
            v2_1.append(" Subtitles");
            v1_0.setTitle(v2_1.toString());
            v1_0.setMessage(this.getString(flix.com.vision.R$string.you_can_download_subtitles_from_opensubt));
            if (!this.B.isCaptionActive()) {
                String v2_7 = this.t();
                if ((v2_7 == null) || (!new java.io.File(v2_7).exists())) {
                    v1_0.setButton1("CANCEL", new A4.s(3));
                } else {
                    v1_0.setButton1("ENABLE", new A4.k(4, this, v2_7));
                }
            } else {
                v1_0.setMessage(this.getString(flix.com.vision.R$string.disable_change_subtitles_or_adjust_offse));
                v1_0.setButton1("DISABLE", new C4.p(this, 13));
            }
            String v2_17;
            String v2_15 = this.M0;
            if ((v2_15 == null) || (v2_15.isEmpty())) {
                v2_17 = "DOWNLOAD";
            } else {
                v2_17 = "SUBTITLES";
            }
            v1_0.setButton2(v2_17, new C4.p(this, 14));
            v1_0.setButton3("IMPORT", new C4.p(this, 15));
            try {
                v1_0.show(v0_4, "");
                return;
            } catch (Exception v0_5) {
                v0_5.printStackTrace();
            }
        }
        return;
    }

    public final void K(boolean p3)
    {
        if ((!this.S0) || (p3 != null)) {
            Exception v3_2 = this.getFragmentManager();
            flix.com.vision.dialog.c v0_3 = flix.com.vision.dialog.c.newInstance(this, 0);
            this.H0 = v0_3;
            v0_3.setloading();
            try {
                this.H0.show(v3_2, "");
                return;
            } catch (Exception v3_1) {
                v3_1.printStackTrace();
                return;
            }
        } else {
            this.M();
            return;
        }
    }

    public final void L()
    {
        if (!this.M0.isEmpty()) {
            A4.g v0_10 = new java.util.ArrayList();
            int v2_0 = 0;
            while (v2_0 < this.M0.size()) {
                android.text.style.ImageSpan v4_8;
                int v3_7 = ((flix.com.vision.subtitles.OpenSubtitles$Subtitle) this.M0.get(v2_0));
                android.text.style.ImageSpan v4_5 = v3_7.subFileName;
                if (v4_5 == null) {
                    android.text.style.ImageSpan v4_7 = new StringBuilder();
                    v4_7.append("SUBTITLE ");
                    v4_7.append((v2_0 + 1));
                    v4_8 = v4_7.toString();
                } else {
                    v4_8 = v4_5.toUpperCase(java.util.Locale.ROOT);
                }
                android.text.style.ImageSpan v4_15;
                int v6_1 = new StringBuilder();
                v6_1.append("   ");
                v6_1.append(v4_8);
                android.text.SpannableStringBuilder v5_4 = new android.text.SpannableStringBuilder(v6_1.toString());
                android.text.style.ImageSpan v4_10 = v3_7.subFileName;
                if ((v4_10 == null) || ((!v4_10.contains(" - [")) || (!v3_7.subFileName.toLowerCase().endsWith("].srt")))) {
                    v4_15 = 0;
                } else {
                    v4_15 = 1;
                }
                if (v4_15 == null) {
                    int v3_8 = v3_7.subFileName;
                    if ((v3_8 != 0) && (v3_8.contains("- ["))) {
                        v4_15 = 1;
                    }
                }
                int v3_11;
                if (v4_15 == null) {
                    v3_11 = flix.com.vision.R$drawable.subtitles_24px;
                } else {
                    v3_11 = flix.com.vision.R$drawable.ic_round_extension_24;
                }
                int v3_12 = B.h.getDrawable(this, v3_11);
                if (v3_12 != 0) {
                    v3_12.setBounds(0, 0, ((int) (this.getResources().getDisplayMetrics().density * 1098907648)), ((int) (this.getResources().getDisplayMetrics().density * 1098907648)));
                    if (v4_15 == null) {
                        v3_12.setTint(-1);
                    } else {
                        v3_12.setTint(android.graphics.Color.parseColor("#d81b60"));
                    }
                    v5_4.setSpan(new android.text.style.ImageSpan(v3_12, 0), 0, 1, 33);
                }
                v0_10.add(v5_4);
                v2_0++;
            }
            e.r v1_0 = new CharSequence[0];
            A4.g v0_5 = ((CharSequence[]) v0_10.toArray(v1_0));
            e.r v1_2 = new e.r(new android.view.ContextThemeWrapper(this, flix.com.vision.R$style.AlertDialogNoHeader));
            v1_2.setSingleChoiceItems(v0_5, this.N0, new C4.B(this, 0));
            v1_2.setOnDismissListener(new A4.g(5));
            v1_2.show();
            return;
        } else {
            h5.h.makeToast(this, this.getString(flix.com.vision.R$string.no_subtitle_found), 0);
            return;
        }
    }

    public final void M()
    {
        try {
            this.c.setAlpha(1065353216);
            this.v.setVisibility(0);
            this.c.startAnimation(this.C0);
        } catch (Exception) {
        }
        return;
    }

    public final void N(String p5)
    {
        android.app.FragmentManager v0 = this.getFragmentManager();
        flix.com.vision.dialog.c v1_1 = flix.com.vision.dialog.c.newInstance(this, 1);
        v1_1.setTitle(this.getString(flix.com.vision.R$string.an_error_occurred_try_external_player_if));
        String v2_0 = new StringBuilder("Message: ");
        v2_0.append(p5);
        v1_1.setMessage(v2_0.toString());
        v1_1.setButton1("GO BACK", new C4.p(this, 1));
        v1_1.setButton2("CHANGE STREAM", new C4.p(this, 2));
        try {
            v1_1.show(v0, "");
            return;
        } catch (Exception v5_7) {
            v5_7.printStackTrace();
            return;
        }
    }

    public final void O()
    {
        try {
            android.view.MenuItem v0_0 = this.B;
        } catch (android.view.MenuItem v0_11) {
            v0_11.printStackTrace();
            return;
        }
        if ((v0_0 != null) && (v0_0.getToolbar() != null)) {
            try {
                android.view.MenuItem v0_12 = this.B;
            } catch (android.view.MenuItem v0_5) {
                v0_5.printStackTrace();
                android.view.MenuItem v0_10 = this.B.getToolbar().getMenu().findItem(flix.com.vision.R$id.subtitle_button);
                if (v0_10 != null) {
                    if (this.B.isCaptionActive()) {
                        return;
                    } else {
                        this.F(v0_10, flix.com.vision.R$drawable.subtitles_24px, this.B.isCaptionActive());
                        return;
                    }
                } else {
                    return;
                }
            }
            if (v0_12 == null) {
            } else {
                if (v0_12.getToolbar() != null) {
                    android.view.MenuItem v0_4 = this.B.getToolbar().getMenu().findItem(flix.com.vision.R$id.subtitle_gear_button);
                    if (v0_4 == null) {
                    } else {
                        v0_4.setVisible(this.B.isCaptionActive());
                        this.h();
                    }
                } else {
                }
            }
        } else {
            return;
        }
    }

    public void OnError()
    {
        return;
    }

    public void OnM3USuccess(java.util.ArrayList p2)
    {
        this.s.addAll(p2);
        flix.com.vision.App.C.addAll(p2);
        return;
    }

    public void OnSuccess(flix.com.vision.models.VideoSource p3)
    {
        if (p3.streamable) {
            this.runOnUiThread(new B4.m(4, this, p3));
            return;
        } else {
            return;
        }
    }

    public void OnSuccess(java.util.ArrayList p3)
    {
        if (p3 != null) {
            java.util.Iterator v3_1 = p3.iterator();
            while (v3_1.hasNext()) {
                flix.com.vision.models.VideoSource v0_2 = ((flix.com.vision.models.VideoSource) v3_1.next());
                if ((v0_2 != null) && ((v0_2.streamable) && ((!v0_2.requireVLC) && (!v0_2.requireMXPlayer)))) {
                    this.s.add(v0_2);
                    flix.com.vision.App.C.add(v0_2);
                }
            }
        }
        return;
    }

    public final void P()
    {
        try {
            android.view.MenuItem v0_0 = this.B;
        } catch (Exception) {
            return;
        }
        if (v0_0 == null) {
            return;
        } else {
            if (v0_0.getToolbar() != null) {
                android.view.MenuItem v0_1 = this.B.getToolbar().getMenu().findItem(flix.com.vision.R$id.hd_button);
                if (v0_1 == null) {
                    return;
                } else {
                    int v1_1 = this.z0;
                    if (v1_1 != 0) {
                        if (!v1_1.toUpperCase().contains("4K")) {
                            if (!this.z0.contains("2160")) {
                                if (!this.z0.contains("1080")) {
                                    if (!this.z0.contains("720")) {
                                        if ((!this.z0.contains("480")) && (!this.z0.contains("250"))) {
                                            if (!this.z0.contains("360")) {
                                                this.F(v0_1, flix.com.vision.R$drawable.hd_40px, 0);
                                                return;
                                            } else {
                                            }
                                        }
                                        this.F(v0_1, flix.com.vision.R$drawable.sd_40px, 0);
                                        return;
                                    } else {
                                        this.F(v0_1, flix.com.vision.R$drawable.hd_40px, 0);
                                        return;
                                    }
                                } else {
                                    this.F(v0_1, flix.com.vision.R$drawable.full_hd_40px, 0);
                                    return;
                                }
                            } else {
                            }
                        }
                        this.F(v0_1, flix.com.vision.R$drawable.for_4k_24px, 0);
                        return;
                    } else {
                        return;
                    }
                }
            } else {
                return;
            }
        }
    }

    public final void Q(int p3)
    {
        int v3_2;
        flix.com.vision.bvp.BetterVideoPlayer v0 = this.B;
        if (p3 != 2) {
            if (p3 != 1) {
                if (p3 != 3) {
                    if (p3 != 4) {
                        if (p3 != 5) {
                            if (p3 != 6) {
                                if (p3 != 7) {
                                    v3_2 = this.getResources().getDimensionPixelSize(flix.com.vision.R$dimen.sub_size_normal);
                                } else {
                                    v3_2 = this.getResources().getDimensionPixelSize(flix.com.vision.R$dimen.sub_size_big_big_big_big_big);
                                }
                            } else {
                                v3_2 = this.getResources().getDimensionPixelSize(flix.com.vision.R$dimen.sub_size_big_big_big_big);
                            }
                        } else {
                            v3_2 = this.getResources().getDimensionPixelSize(flix.com.vision.R$dimen.sub_size_big_big_big);
                        }
                    } else {
                        v3_2 = this.getResources().getDimensionPixelSize(flix.com.vision.R$dimen.sub_size_big_big);
                    }
                } else {
                    v3_2 = this.getResources().getDimensionPixelSize(flix.com.vision.R$dimen.sub_size_big);
                }
            } else {
                v3_2 = this.getResources().getDimensionPixelSize(flix.com.vision.R$dimen.sub_size_small);
            }
        } else {
            v3_2 = this.getResources().getDimensionPixelSize(flix.com.vision.R$dimen.sub_size_normal);
        }
        v0.setSubSize(v3_2);
        return;
    }

    public final void R()
    {
        android.view.Menu v0_0 = this.B;
        if ((v0_0 != null) && (v0_0.getToolbar() != null)) {
            android.view.Menu v0_4 = this.B.getToolbar().getMenu();
            int v1 = 0;
            while (v1 < v0_4.size()) {
                android.view.MenuItem v2_1 = v0_4.getItem(v1);
                if (v2_1.getItemId() != flix.com.vision.R$id.media_route_menu_item) {
                    android.graphics.drawable.Drawable v3_1 = v2_1.getIcon();
                    if (v3_1 != null) {
                        android.graphics.drawable.Drawable v3_3 = F.c.wrap(v3_1).mutate();
                        F.c.setTintList(v3_3, B.h.getColorStateList(this, flix.com.vision.R$color.color_toolbar_icon));
                        v2_1.setIcon(v3_3);
                    }
                }
                v1++;
            }
            this.h();
        }
        return;
    }

    public void favoriteDeleted(int p1)
    {
        return;
    }

    public final void h()
    {
        androidx.appcompat.widget.Toolbar v0_0 = this.B;
        if ((v0_0 != null) && (v0_0.getToolbar() != null)) {
            androidx.appcompat.widget.Toolbar v0_3 = this.B.getToolbar();
            v0_3.postDelayed(new B4.m(6, this, v0_3), 50);
        }
        return;
    }

    public final void i()
    {
        this.b0 = 1;
        String v0_1 = this.W0;
        if (v0_1 != null) {
            v0_1.cancel();
        }
        this.w();
        try {
            P4.a.Success(this, "Auto-play cancelled", 0, 48, 0);
        } catch (Exception) {
        }
        return;
    }

    public final void j(String p10)
    {
        com.google.android.gms.cast.framework.media.RemoteMediaClient v1_0 = this.I0;
        if (v1_0 != null) {
            com.google.android.gms.cast.framework.media.RemoteMediaClient v1_1 = v1_0.getRemoteMediaClient();
            if (v1_1 != null) {
                long v2_0;
                v1_1.registerCallback(new C4.K(this, v1_1));
                long v2_11 = this.J;
                if (v2_11 == 0) {
                    v2_0 = 0;
                } else {
                    v2_0 = v2_11.getImage_url();
                }
                String v6_8;
                org.json.JSONObject v4_1 = new com.google.android.gms.cast.MediaMetadata(1);
                v4_1.putString("com.google.android.gms.cast.metadata.TITLE", this.E.getText().toString());
                v4_1.putString("com.google.android.gms.cast.metadata.SUBTITLE", this.G.getText().toString());
                if (p10.contains("hls")) {
                    v6_8 = "application/vnd.apple.mpegurl";
                } else {
                    v6_8 = "video/*";
                }
                Object v7_5 = this.p0;
                if ((v7_5 != null) && (v7_5.length() > 5)) {
                    v6_8 = this.p0;
                }
                if ((v2_0 != 0) && (v2_0.length() > 1)) {
                    v4_1.addImage(new com.google.android.gms.common.images.WebImage(android.net.Uri.parse(v2_0)));
                }
                long v2_9 = new com.google.android.gms.cast.MediaInfo$Builder(p10).setStreamType(1).setContentType(v6_8).setMetadata(v4_1).setStreamDuration((this.B.getDuration() * 1000));
                org.json.JSONObject v4_6 = new org.json.JSONObject();
                java.util.Iterator v5_2 = this.getIntent().getStringExtra("referer");
                if ((v5_2 != null) && (!v5_2.isEmpty())) {
                    v4_6.put("Referer", v5_2);
                }
                java.util.Iterator v5_3 = flix.com.vision.App.F;
                if ((v5_3 != null) && (!v5_3.isEmpty())) {
                    java.util.Iterator v5_5 = v5_3.entrySet().iterator();
                    while (v5_5.hasNext()) {
                        Object v7_1 = ((java.util.Map$Entry) v5_5.next());
                        if ((v7_1.getKey() != null) && (v7_1.getValue() != null)) {
                            v4_6.put(((String) v7_1.getKey()), v7_1.getValue());
                        }
                    }
                }
                if (p10.contains("fli.cx")) {
                    if (!v4_6.has("User-Agent")) {
                        v4_6.put("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/119.0.0.0 Safari/537.36");
                    }
                    if (!v4_6.has("Referer")) {
                        v4_6.put("Referer", "https://fli.cx/");
                    }
                }
                if (v4_6.length() <= 0) {
                    long v2_1;
                    String v10_11 = new com.google.android.gms.cast.MediaLoadRequestData$Builder().setMediaInfo(v2_9.build()).setActiveTrackIds(0);
                    flix.com.vision.bvp.BetterVideoPlayer v0_3 = this.B;
                    if ((v0_3 == null) || (!v0_3.isPrepared())) {
                        v2_1 = 0;
                    } else {
                        v2_1 = this.B.getCurrentPosition();
                    }
                    v1_1.load(v10_11.setCurrentTime(v2_1).build());
                    this.finish();
                    return;
                } else {
                    String v10_6 = new org.json.JSONObject();
                    v10_6.put("headers", v4_6);
                    v2_9.setCustomData(v10_6);
                }
            }
        }
        return;
    }

    public final void k()
    {
        try {
            if (this.J != null) {
                int v0_20 = this.B;
                if ((v0_20 != 0) && (v0_20.getCurrentPosition() != 0)) {
                    try {
                        int v0_5 = this.B.getCurrentPosition();
                        long v4_1 = this.B.getDuration();
                    } catch (int v0_19) {
                        v0_19.printStackTrace();
                    }
                    if (v4_1 > 0) {
                        int v0_22 = ((v0_5 * 100) / v4_1);
                        if (v0_22 > 90) {
                            int v2_6 = new StringBuilder("Watched threshold reached (");
                            v2_6.append(v0_22);
                            v2_6.append("%). Syncing...");
                            android.util.Log.d("Player", v2_6.toString());
                            if (flix.com.vision.App.getInstance().s.getBoolean("trakt_user_logged_in", 0)) {
                                if (!this.J.isSeries()) {
                                    flix.com.vision.App.getInstance().m.addToHistory(this.J).observeOn(io.reactivex.android.schedulers.AndroidSchedulers.mainThread()).subscribe(new C4.q(1), new B4.c(4));
                                } else {
                                    flix.com.vision.App.getInstance().m.traktAddToWatchedHistoryEpisode(this.J, this.r0, this.s0);
                                }
                            }
                            if (flix.com.vision.helpers.r.getInstance().isLoggedIn()) {
                                if (this.J.isSeries()) {
                                    E4.f.markEpisodeAsWatched(((int) this.J.getMovieId()), this.r0, this.s0);
                                }
                                if (!G4.a.getInstance().isLoggedIn()) {
                                    E4.f.markMovieAsWatched(((int) this.J.getMovieId()));
                                } else {
                                    G4.g.markEpisodeAsWatched(((int) this.J.getMovieId()), this.r0, this.s0);
                                }
                                if (G4.a.getInstance().isLoggedIn()) {
                                    G4.g.markMovieAsWatched(((int) this.J.getMovieId()));
                                }
                            }
                            if (!this.J.isSeries()) {
                                flix.com.vision.App.getInstance().n.removeFromWaching(this.J);
                            }
                            if (this.j0 != null) {
                                flix.com.vision.App.getInstance().s.edit().remove(this.j0).apply();
                                e5.q.removePlaybackProgress(this.J.getMovieId());
                                return;
                            }
                        }
                    }
                }
            }
        } catch (Exception) {
        }
        return;
    }

    public final void l()
    {
        boolean v0_0 = this.J;
        if ((!v0_0) || ((!v0_0.isAnime()) && (!this.J.drama))) {
            new android.os.Handler().postDelayed(new C4.z(this, flix.com.vision.App.getInstance().s.getInt("pref_resume_playback_behavior", 0), 0), 300);
            return;
        } else {
            return;
        }
    }

    public final void m(java.util.ArrayList p6)
    {
        this.x0 = ((int) this.B.getCurrentPosition());
        int v0_4 = new java.util.ArrayList();
        if (!flix.com.vision.App.C.isEmpty()) {
            p6 = flix.com.vision.App.C;
        }
        A4.g v6_1 = p6.iterator();
        while (v6_1.hasNext()) {
            int v1_9 = ((flix.com.vision.models.VideoSource) v6_1.next());
            if ((v1_9 != 0) && ((v1_9.streamable) && ((!v1_9.requireVLC) && (!v1_9.requireMXPlayer)))) {
                v0_4.add(v1_9);
            }
        }
        try {
            java.util.Collections.sort(v0_4);
            A4.g v6_3 = new java.util.ArrayList();
            int v1_1 = 0;
            int v2_0 = 0;
        } catch (Exception) {
            return;
        }
        while (v2_0 < v0_4.size()) {
            v6_3.add(((flix.com.vision.models.VideoSource) v0_4.get(v2_0)).label.toUpperCase(java.util.Locale.ROOT));
            v2_0++;
        }
        int v2_3 = this.B.getSource().toString();
        C4.y v3_1 = this.y0;
        if ((v3_1 < null) || ((v3_1 >= flix.com.vision.App.C.size()) || (!java.util.Objects.equals(((flix.com.vision.models.VideoSource) flix.com.vision.App.C.get(this.y0)).streamUrl, v2_3)))) {
            while (v1_1 < v0_4.size()) {
                if (!java.util.Objects.equals(((flix.com.vision.models.VideoSource) v0_4.get(v1_1)).streamUrl, v2_3)) {
                    v1_1++;
                } else {
                    this.y0 = v1_1;
                    break;
                }
            }
        } else {
        }
        int v1_3 = new CharSequence[v6_3.size()];
        A4.g v6_5 = ((CharSequence[]) v6_3.toArray(v1_3));
        int v1_5 = new e.r(new android.view.ContextThemeWrapper(this, flix.com.vision.R$style.AlertDialogNoHeader));
        v1_5.setSingleChoiceItems(v6_5, this.y0, new C4.y(this, v0_4, 0));
        v1_5.setOnDismissListener(new A4.g(5));
        v1_5.show();
        return;
    }

    public final void n(flix.com.vision.subtitles.OpenSubtitles$Subtitle p4)
    {
        this.K(1);
        new Thread(new B4.m(8, this, p4)).start();
        return;
    }

    public final void o(boolean p9)
    {
        this.P0 = 1;
        if (p9 != null) {
            this.K(1);
        }
        int v0_1 = "eng";
        if (flix.com.vision.App.getInstance().s.getInt("subtitle_source_index_2", 0) == 0) {
            v0_1 = flix.com.vision.App.getInstance().s.getString("sub_lang_code_1", "eng");
        }
        int v3;
        String v7 = v0_1;
        flix.com.vision.models.Movie v9_5 = this.J.getImdbID();
        if (v9_5 == null) {
            v3 = v9_5;
        } else {
            v9_5 = v9_5.replace("tt", "").trim();
            if ((!v9_5.equals("_")) && ((!v9_5.equalsIgnoreCase("null")) && (!v9_5.isEmpty()))) {
            } else {
                v3 = 0;
            }
        }
        int v4;
        if (v3 != 0) {
            v4 = 0;
        } else {
            v4 = this.J.getTitle();
        }
        if ((!this.J.isSeries()) && ((!this.J.isAnime()) && ((!this.J.drama) && (this.r0 <= 0)))) {
            flix.com.vision.models.Movie v9_18 = 0;
        } else {
            v9_18 = Integer.valueOf(this.r0);
        }
        if ((!this.J.isSeries()) && ((!this.J.isAnime()) && ((!this.J.drama) && (this.s0 <= 0)))) {
            C4.s v1_15 = 0;
        } else {
            v1_15 = Integer.valueOf(this.s0);
        }
        if ((v9_18 == null) || (v9_18.intValue() > 0)) {
            int v5 = v9_18;
        } else {
            v5 = 0;
        }
        if ((v1_15 == null) || (v1_15.intValue() > 0)) {
            int v6 = v1_15;
        } else {
            v6 = 0;
        }
        flix.com.vision.subtitles.StremioSubtitleFetcher.fetchSubtitles(this.J, v5, v6, new C4.s(this, v3, v4, v5, v6, v7));
        return;
    }

    public void onActivityResult(int p9, int p10, android.content.Intent p11)
    {
        if ((p9 == 12345) && (p10 == -1)) {
            int v1_4 = p11.getStringExtra("file_extra_data");
            if (v1_4 != 0) {
                int v3_0 = java.util.Locale.ROOT;
                if ((v1_4.toLowerCase(v3_0).endsWith(".srt")) || (v1_4.toLowerCase(v3_0).endsWith(".vtt"))) {
                    int v3_4;
                    if (!v1_4.toLowerCase(v3_0).endsWith(".srt")) {
                        v3_4 = flix.com.vision.bvp.subtitle.CaptionsView$CMime.b;
                    } else {
                        v3_4 = flix.com.vision.bvp.subtitle.CaptionsView$CMime.a;
                    }
                    this.B.setCaptionsPath(v1_4, v3_4, flix.com.vision.App.getInstance().s.getString("pref_subtitle_encoding_label", "utf-8"));
                    this.O();
                    if (this.J.isSeries()) {
                        int v3_8 = new StringBuilder();
                        v3_8.append(this.J.getMovieId());
                        v3_8.append("");
                        v3_8.append(this.r0);
                        v3_8.append("");
                        v3_8.append(this.s0);
                        String v0_3 = v3_8.toString();
                        int v3_11 = flix.com.vision.App.getInstance().s.edit();
                        StringBuilder v5_8 = new StringBuilder();
                        v5_8.append(v0_3);
                        v5_8.append("subtitle");
                        v3_11.putString(v5_8.toString(), v1_4).apply();
                    } else {
                        String v0_8 = flix.com.vision.App.getInstance().s.edit();
                        int v3_13 = new StringBuilder();
                        v3_13.append(this.J.getMovieId());
                        v3_13.append("subtitle");
                        v0_8.putString(v3_13.toString(), v1_4).apply();
                    }
                    P4.a.Success(this, "Subtitles Loaded", 0, 48, 0);
                } else {
                    h5.h.makeToast(this, this.getString(flix.com.vision.R$string.srt_vtt_only_sub), 1);
                    return;
                }
            } else {
                h5.h.makeToast(this, this.getString(flix.com.vision.R$string.file_path_not_found), 1);
                return;
            }
        }
        super.onActivityResult(p9, p10, p11);
        return;
    }

    public void onBackPressed()
    {
        int v0_0 = this.Y;
        if (v0_0 == 0) {
            int v0_5 = this.Q;
            if ((v0_5 == 0) || (v0_5.getVisibility() != 0)) {
                int v0_21 = this.P;
                if ((v0_21 == 0) || (v0_21.getVisibility() != 0)) {
                    int v0_2 = this.u;
                    if ((v0_2 == 0) || (v0_2.getVisibility() != 0)) {
                        int v0_4 = this.B;
                        if ((v0_4 == 0) || (!v0_4.isControlsShown())) {
                            if (this.S0) {
                                int v0_8 = this.v;
                                if ((v0_8 != 0) && (v0_8.getVisibility() == 0)) {
                                    this.v();
                                    return;
                                }
                            }
                            this.H();
                            return;
                        } else {
                            this.B.hideControls();
                            return;
                        }
                    } else {
                        this.z();
                        return;
                    }
                } else {
                    this.x();
                    return;
                }
            } else {
                this.i();
                return;
            }
        } else {
            if (v0_0 != 0) {
                this.Y = 0;
                this.Z = 1;
                int v0_13 = this.T;
                if (v0_13 != 0) {
                    v0_13.animate().alpha(0).translationY(1128792064).setDuration(300).setInterpolator(new android.view.animation.AccelerateInterpolator()).withEndAction(new C4.r(this, 0)).start();
                }
            }
            return;
        }
    }

    public void onBuffering(int p1)
    {
        return;
    }

    public void onCompletion(flix.com.vision.bvp.BetterVideoPlayer p7)
    {
        flix.com.vision.App.getInstance().m.scrobble(this.J, this.r0, this.s0, this.u(), flix.com.vision.api.TraktAPI$ScrobbleState.c).subscribeOn(io.reactivex.schedulers.Schedulers.io()).subscribe(new C4.q(0), new B4.c(3));
        return;
    }

    public void onConfigurationChanged(android.content.res.Configuration p2)
    {
        super.onConfigurationChanged(p2);
        if ((android.os.Build$VERSION.SDK_INT >= 26) && (C4.m.z(this))) {
            flix.com.vision.bvp.BetterVideoPlayer v2_3 = this.B;
            if (v2_3 != null) {
                v2_3.setResizeMode(0);
            }
        }
        return;
    }

    public void onCreate(android.os.Bundle p16)
    {
        h5.o.applyTheme(this);
        void v15_1 = super.onCreate(p16);
        if (android.os.Build$VERSION.SDK_INT >= 28) {
            C4.o.v(v15_1.getWindow().getAttributes());
        }
        v15_1.getWindow().addFlags(1024);
        v15_1.getWindow().addFlags(128);
        StringBuilder v4_8 = v15_1.S;
        if (!flix.com.vision.App.getInstance().z.isEmpty()) {
            v4_8.addAll(flix.com.vision.App.getInstance().z);
        }
        io.reactivex.Observable v0_0;
        v15_1.d = v15_1.getIntent().getBooleanExtra("is_torrent", 0);
        v15_1.e = v15_1.getIntent().getBooleanExtra("is_local", 0);
        flix.com.vision.App.getInstance().s.getBoolean("IS_RD_LOGGED_IN", 0);
        v15_1.f = flix.com.vision.App.getInstance().s.getBoolean("pref_show_time", 0);
        org.greenrobot.eventbus.EventBus.getDefault().register(v15_1);
        v15_1.A0 = android.view.animation.AnimationUtils.loadAnimation(v15_1.getApplicationContext(), flix.com.vision.R$anim.slide_up);
        v15_1.B0 = android.view.animation.AnimationUtils.loadAnimation(v15_1.getApplicationContext(), flix.com.vision.R$anim.slide_down);
        v15_1.C0 = android.view.animation.AnimationUtils.loadAnimation(v15_1.getApplicationContext(), flix.com.vision.R$anim.fade_in_infinite);
        v15_1.D0 = android.view.animation.AnimationUtils.loadAnimation(v15_1.getApplicationContext(), flix.com.vision.R$anim.fade_in_rated);
        v15_1.E0 = android.view.animation.AnimationUtils.loadAnimation(v15_1.getApplicationContext(), flix.com.vision.R$anim.fade_out_rated);
        v15_1.l0 = flix.com.vision.App.getInstance().s.getBoolean("pref_auto_play_next_ep", 1);
        if (!flix.com.vision.App.K) {
            v0_0 = flix.com.vision.R$layout.activity_player_light;
        } else {
            v0_0 = flix.com.vision.R$layout.activity_player;
        }
        v15_1.setContentView(v0_0);
        io.reactivex.Observable v0_2 = v15_1.getIntent().getParcelableArrayListExtra("sources");
        v15_1.s = v0_2;
        if (v0_2 == null) {
            v15_1.s = new java.util.ArrayList();
        }
        v15_1.y0 = v15_1.getIntent().getIntExtra("current_index", -1);
        android.graphics.Typeface.createFromAsset(v15_1.getAssets(), "fonts/pproduct_sans_rregular.ttf");
        v15_1.x = android.graphics.Typeface.createFromAsset(v15_1.getAssets(), "fonts/product_sans_bold.ttf");
        v15_1.y = new h5.i();
        v15_1.J = ((flix.com.vision.models.Movie) v15_1.getIntent().getSerializableExtra("movie"));
        v15_1.getIntent().getStringExtra("season_year");
        v15_1.c = ((android.widget.ImageView) v15_1.findViewById(flix.com.vision.R$id.title_poster_img));
        io.reactivex.Observable v0_21 = v15_1.J;
        if ((v0_21 != null) && ((!v0_21.drama) && ((!v0_21.isAnime()) && ((v15_1.c != null) && (flix.com.vision.App.getInstance().s.getBoolean("pref_logo_as_loading_players", 1)))))) {
            io.reactivex.Observable v0_27 = v15_1.J;
            v15_1.h0 = v0_27.logoUrl;
            io.reactivex.Observable v0_29 = v0_27.is_title_logo_available;
            v15_1.S0 = v0_29;
            if (v0_29 != null) {
                try {
                    o4.D.get().load(v15_1.h0).into(v15_1.c, new C4.M(v15_1));
                } catch (io.reactivex.Observable v0_32) {
                    v0_32.printStackTrace();
                }
            }
        }
        v15_1.i0 = v15_1.getIntent().getIntExtra("runtime", 0);
        v15_1.r0 = v15_1.getIntent().getIntExtra("season_number", 0);
        v15_1.s0 = v15_1.getIntent().getIntExtra("episode_number", 0);
        v15_1.t0 = v15_1.getIntent().getIntExtra("episode_count", 0);
        io.reactivex.Observable v0_44 = ((flix.com.vision.bvp.BetterVideoPlayer) v15_1.findViewById(flix.com.vision.R$id.player));
        v15_1.B = v0_44;
        v0_44.addListener(new C4.G(v15_1));
        v15_1.B.setProgressCallback(v15_1);
        io.reactivex.Observable v0_48 = ((android.widget.ImageView) v15_1.findViewById(flix.com.vision.R$id.btn_close_autoplay));
        if (v0_48 != null) {
            v0_48.setOnClickListener(new C4.p(v15_1, 8));
        }
        if (!flix.com.vision.App.K) {
            io.reactivex.Observable v0_52 = ((android.widget.ImageView) v15_1.findViewById(flix.com.vision.R$id.btn_close_episodes));
            if (v0_52 != null) {
                v0_52.setOnClickListener(new C4.p(v15_1, 9));
            }
        }
        v15_1.I = ((android.widget.TextView) v15_1.findViewById(flix.com.vision.R$id.rated_text_view));
        v15_1.findViewById(flix.com.vision.R$id.rated_layout);
        v15_1.v = ((android.widget.RelativeLayout) v15_1.findViewById(flix.com.vision.R$id.buffering_layout));
        v15_1.u = ((android.widget.RelativeLayout) v15_1.findViewById(flix.com.vision.R$id.episode_list));
        v15_1.w = ((androidx.recyclerview.widget.RecyclerView) v15_1.findViewById(flix.com.vision.R$id.recyclerview_episodes_list));
        v15_1.R = new D4.w0(v15_1, v4_8, (v15_1.s0 - 1));
        androidx.media3.exoplayer.analytics.B.v(v15_1.w, 5);
        v15_1.w.setLayoutManager(new flix.com.vision.helpers.CenterLayoutManager(v15_1, 1, 0));
        v15_1.w.setAdapter(v15_1.R);
        v15_1.Q0 = android.view.animation.AnimationUtils.loadAnimation(v15_1.getApplicationContext(), flix.com.vision.R$anim.slide_left);
        v15_1.R0 = android.view.animation.AnimationUtils.loadAnimation(v15_1.getApplicationContext(), flix.com.vision.R$anim.slide_right);
        v15_1.B.setEncoding(flix.com.vision.App.getInstance().s.getString("pref_subtitle_encoding_label", "utf-8"));
        v15_1.Q(flix.com.vision.App.getInstance().s.getInt("pref_subtitle_size", 3));
        v15_1.B.setSubColor(flix.com.vision.App.getInstance().s.getInt("subtitle_color", flix.com.vision.R$color.md_white_1));
        if (flix.com.vision.App.K) {
            v15_1.B.setEnableClick(0);
        }
        v15_1.B.C.setProgressTintList(android.content.res.ColorStateList.valueOf(h5.o.getAccentColor(v15_1)));
        v15_1.B.C.setThumbTintList(android.content.res.ColorStateList.valueOf(h5.o.getAccentColor(v15_1)));
        v15_1.t = ((com.github.ybq.android.spinkit.SpinKitView) v15_1.findViewById(flix.com.vision.R$id.buffering_view));
        v15_1.H = ((android.widget.TextView) v15_1.findViewById(flix.com.vision.R$id.text_view_rating));
        if (!flix.com.vision.App.K) {
            io.reactivex.Observable v0_101 = v15_1.J;
            if (v0_101 != null) {
                if ((!v0_101.isSeries()) && ((!v15_1.J.isAnime()) && (!v15_1.J.drama))) {
                    v15_1.g0 = flix.com.vision.R$menu.menu_simple_video_player_mobile;
                } else {
                    v15_1.g0 = flix.com.vision.R$menu.menu_simple_video_player_mobile_series;
                }
            } else {
                v15_1.g0 = flix.com.vision.R$menu.menu_simple_video_player_mobile;
            }
        } else {
            io.reactivex.Observable v0_111 = v15_1.J;
            if (v0_111 != null) {
                if (!v0_111.isSeries()) {
                    io.reactivex.Observable v0_113 = v15_1.J;
                    if ((!v0_113.drama) && (!v0_113.isAnime())) {
                        v15_1.g0 = flix.com.vision.R$menu.menu_simple_video_player;
                        v15_1.B.getToolbar().getMenu().clear();
                        v15_1.B.getToolbar().inflateMenu(v15_1.g0);
                        if ((v15_1.e) || (v15_1.d)) {
                            io.reactivex.Observable v0_128 = v15_1.B.getToolbar().getMenu();
                            StringBuilder v4_22 = v0_128.findItem(flix.com.vision.R$id.action_download);
                            if (v4_22 != null) {
                                v4_22.setVisible(0);
                            }
                            StringBuilder v4_24 = v0_128.findItem(flix.com.vision.R$id.media_route_menu_item);
                            if (v4_24 == null) {
                                v4_24 = v0_128.findItem(flix.com.vision.R$id.media_route_menu_item);
                            }
                            if (v4_24 != null) {
                                v4_24.setVisible(0);
                            }
                            StringBuilder v4_27 = v0_128.findItem(flix.com.vision.R$id.episodes_button);
                            if (v4_27 != null) {
                                v4_27.setVisible(0);
                            }
                            StringBuilder v4_29 = v0_128.findItem(flix.com.vision.R$id.skip_next_button);
                            if (v4_29 != null) {
                                v4_29.setVisible(0);
                            }
                            io.reactivex.Observable v0_130 = v0_128.findItem(flix.com.vision.R$id.hd_button);
                            if (v0_130 != null) {
                                v0_130.setVisible(0);
                            }
                            io.reactivex.Observable v0_131 = v15_1.m;
                            if (v0_131 != null) {
                                v0_131.setVisibility(8);
                            }
                        }
                        v15_1.R();
                        if (flix.com.vision.App.K) {
                            v15_1.l();
                        } else {
                            try {
                                if (com.google.android.gms.common.GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(v15_1) != 0) {
                                    io.reactivex.Observable v0_138 = v15_1.B.getToolbar().getMenu().findItem(flix.com.vision.R$id.media_route_menu_item);
                                    if (v0_138 != null) {
                                        v0_138.setVisible(0);
                                    }
                                } else {
                                    com.google.android.gms.cast.framework.CastButtonFactory.setUpMediaRouteButton(v15_1.getApplicationContext(), v15_1.B.getToolbar().getMenu(), flix.com.vision.R$id.media_route_menu_item);
                                }
                            } catch (Exception) {
                                android.util.Log.e("Cast", "Menu Cast button setup failed");
                            }
                            new android.os.Handler().postDelayed(new C4.r(v15_1, 11), 1000);
                        }
                        v15_1.B.getToolbar().setOnMenuItemClickListener(new B0.a(v15_1, 4));
                        v15_1.n = ((android.widget.ImageView) v15_1.findViewById(flix.com.vision.R$id.next_episode_button));
                        io.reactivex.Observable v0_152 = ((androidx.mediarouter.app.MediaRouteButton) v15_1.findViewById(flix.com.vision.R$id.media_route_button));
                        v15_1.m = v0_152;
                        if ((v0_152 != null) && (!flix.com.vision.App.K)) {
                            io.reactivex.Observable v0_156 = com.google.android.gms.common.GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(v15_1);
                            if (v0_156 != null) {
                                v15_1.m.setVisibility(8);
                                void v5_37 = new StringBuilder("GMS not available. Status: ");
                                v5_37.append(v0_156);
                                android.util.Log.d("Cast", v5_37.toString());
                            } else {
                                com.google.android.gms.cast.framework.CastButtonFactory.setUpMediaRouteButton(v15_1.getApplicationContext(), v15_1.m);
                                io.reactivex.Observable v0_159 = com.google.android.gms.cast.framework.CastContext.getSharedInstance(v15_1);
                                v15_1.a0 = v0_159;
                                v15_1.J0 = v0_159.getSessionManager();
                            }
                        }
                        v15_1.j = ((android.widget.TextClock) v15_1.findViewById(flix.com.vision.R$id.clock));
                        io.reactivex.Observable v0_167 = ((android.widget.ImageView) v15_1.findViewById(flix.com.vision.R$id.pause_icon));
                        v15_1.L = v0_167;
                        if ((v0_167 != null) && (!flix.com.vision.App.K)) {
                            v0_167.setOnClickListener(new C4.p(v15_1, 10));
                        }
                        v15_1.P = ((android.widget.FrameLayout) v15_1.findViewById(flix.com.vision.R$id.skip_intro_layout));
                        v15_1.O = ((android.widget.LinearLayout) v15_1.findViewById(flix.com.vision.R$id.movie_title_container));
                        v15_1.Q = ((android.widget.FrameLayout) v15_1.findViewById(flix.com.vision.R$id.next_episode_layout));
                        io.reactivex.Observable v0_181 = ((android.widget.ImageView) v15_1.findViewById(flix.com.vision.R$id.btn_close_player));
                        v15_1.M = v0_181;
                        if (v0_181 != null) {
                            v0_181.setOnClickListener(new C4.p(v15_1, 11));
                        }
                        C4.t v3_11;
                        v15_1.T = ((android.widget.LinearLayout) v15_1.findViewById(flix.com.vision.R$id.suggested_content_layout_tv));
                        v15_1.U = ((android.widget.TextView) v15_1.findViewById(flix.com.vision.R$id.suggested_content_title));
                        v15_1.V = ((androidx.recyclerview.widget.RecyclerView) v15_1.findViewById(flix.com.vision.R$id.recyclerview_suggested_content));
                        if (!flix.com.vision.App.K) {
                            v3_11 = 120;
                        } else {
                            v3_11 = 180;
                        }
                        v15_1.W = new D4.r0(v15_1, v15_1.X, v15_1, v3_11, v15_1, 0);
                        io.reactivex.Observable v0_194 = v15_1.V;
                        if (v0_194 != null) {
                            v0_194.setLayoutManager(new flix.com.vision.helpers.CenterLayoutManager(v15_1, 0, 0));
                            v15_1.V.addItemDecoration(new flix.com.vision.helpers.m(15, 0));
                            v15_1.V.setAdapter(v15_1.W);
                        }
                        v15_1.E = ((android.widget.TextView) v15_1.findViewById(flix.com.vision.R$id.movie_title_player_text));
                        v15_1.N = ((android.widget.ImageView) v15_1.findViewById(flix.com.vision.R$id.movie_title_logo));
                        io.reactivex.Observable v0_206 = ((android.widget.ImageView) v15_1.findViewById(flix.com.vision.R$id.poster_image));
                        v15_1.K = v0_206;
                        if (v0_206 != null) {
                            v0_206.setVisibility(8);
                        }
                        v15_1.F = ((android.widget.TextView) v15_1.findViewById(flix.com.vision.R$id.undertitle_episode));
                        v15_1.G = ((android.widget.TextView) v15_1.findViewById(flix.com.vision.R$id.undertitle));
                        v15_1.B.setAutoPlay(1);
                        v15_1.B.setBottomProgressBarVisibility(0);
                        v15_1.B.setHideControlsOnPlay(1);
                        v15_1.B.setHideControlsDuration(5000);
                        v15_1.B.setCallback(v15_1);
                        v15_1.B.enableSwipeGestures(v15_1.getWindow());
                        v15_1.D = new android.os.Handler();
                        v15_1.u0 = new C4.r(v15_1, 12);
                        v15_1.B.getToolbar().getMenu();
                        io.reactivex.Observable v0_227 = v15_1.getWindow().getDecorView();
                        v15_1.A = v0_227;
                        v0_227.setSystemUiVisibility(1028);
                        io.reactivex.Observable v0_230 = v15_1.getIntent().getStringExtra("movie_id");
                        v15_1.j0 = v0_230;
                        if (v0_230 != null) {
                            v15_1.x0 = flix.com.vision.App.getInstance().s.getInt(v15_1.j0, -1);
                        }
                        if (v15_1.x0 > 5000) {
                            v15_1.w0 = 1;
                        }
                        io.reactivex.Observable v0_236 = v15_1.getIntent().getStringExtra("movie_rating");
                        v15_1.k0 = v0_236;
                        if ((v0_236 == null) || ((v0_236.isEmpty()) || ((v15_1.e) || (v15_1.d)))) {
                            io.reactivex.Observable v0_241 = v15_1.H;
                            if (v0_241 != null) {
                                v0_241.setVisibility(8);
                            }
                        } else {
                            v15_1.H.setText(v15_1.k0);
                            v15_1.H.setVisibility(0);
                            if (v15_1.I != null) {
                                if (v15_1.k0.length() <= 1) {
                                    io.reactivex.Observable v0_247 = v15_1.I;
                                    C4.t v2_11 = new StringBuilder("RATED ");
                                    v2_11.append(v15_1.k0);
                                    v0_247.setText(v2_11.toString());
                                } else {
                                    v15_1.I.setText(v15_1.k0);
                                }
                                v15_1.b = 1;
                            }
                        }
                        if (v15_1.J == null) {
                            if ((v15_1.d) || (v15_1.e)) {
                                v15_1.K.setVisibility(8);
                                io.reactivex.Observable v0_255 = v15_1.getIntent().getStringExtra("title");
                                if (v0_255 != null) {
                                    v15_1.E.setText(v0_255);
                                }
                            }
                        } else {
                            v15_1.A();
                        }
                        v15_1.y.applyFontToView(v15_1.E, v15_1.x);
                        io.reactivex.Observable v0_257 = v15_1.J;
                        if ((v0_257 != null) && ((v15_1.l0) && ((v15_1.n != null) && (v0_257.isSeries())))) {
                            io.reactivex.Observable v0_260 = new C4.p(v15_1, 12);
                            v15_1.n.setOnClickListener(v0_260);
                            C4.t v2_20 = v15_1.Q;
                            if (v2_20 != null) {
                                v2_20.setOnClickListener(v0_260);
                            }
                        }
                        v15_1.z = v15_1.getIntent().getStringExtra("streamUrl");
                        v15_1.p0 = v15_1.getIntent().getStringExtra("mimeType");
                        io.reactivex.Observable v0_267 = v15_1.getIntent().getStringExtra("referer");
                        if (h5.n.notNull(v0_267)) {
                            C4.t v2_25 = flix.com.vision.App.F;
                            v2_25.clear();
                            v2_25.put("Referer", v0_267);
                        }
                        if (!flix.com.vision.App.K) {
                            new android.os.Handler().postDelayed(new C4.r(v15_1, 8), 1500);
                        } else {
                            if (v15_1.z != null) {
                                v15_1.P();
                                v15_1.playLink(v15_1.z, 1);
                            }
                        }
                        if ((v15_1.J != null) && (flix.com.vision.App.getInstance().s.getBoolean("pref_sub_auto_dl", 0))) {
                            io.reactivex.Observable v0_279 = v15_1.t();
                            if ((v0_279 == null) || (!new java.io.File(v0_279).exists())) {
                                v15_1.o(0);
                            }
                        }
                        v15_1.R();
                        v15_1.q();
                        io.reactivex.Observable v0_282 = v15_1.J;
                        if (v0_282 != null) {
                            if (v0_282.isSeries()) {
                                v15_1.r();
                            } else {
                                E4.a.getDetails(v15_1, "movie", v15_1.J.getMovieId()).subscribeOn(io.reactivex.schedulers.Schedulers.io()).observeOn(io.reactivex.android.schedulers.AndroidSchedulers.mainThread()).subscribe(new C4.t(v15_1, 0), new C4.t(v15_1, 1));
                            }
                        }
                        return;
                    }
                }
                v15_1.g0 = flix.com.vision.R$menu.menu_simple_video_player_series;
            } else {
                v15_1.g0 = flix.com.vision.R$menu.menu_simple_video_player;
            }
        }
    }

    public void onDestroy()
    {
        if (this.j0 != null) {
            android.os.CountDownTimer v0_4 = this.B;
            if (v0_4 != null) {
                android.os.CountDownTimer v0_11 = ((int) v0_4.getCurrentPosition());
                android.os.Handler v1_20 = this.B.getDuration();
                if ((v0_11 > 5000) && ((v1_20 <= 0) || (((((long) v0_11) * 100) / v1_20) <= 90))) {
                    flix.com.vision.App.getInstance().s.edit().putInt(this.j0, v0_11).apply();
                    flix.com.vision.App.getInstance().n.addtoWatching(this.J);
                    e5.q.pushPlaybackProgress(this.J, this.j0, v0_11, this.r0, this.s0);
                }
            }
        }
        if ((flix.com.vision.App.getInstance().s.getBoolean("trakt_user_logged_in", 0)) && (!flix.com.vision.activities.player.SimpleVideoPlayer.f1)) {
            flix.com.vision.App.getInstance().m.scrobble(this.J, this.r0, this.s0, this.u(), flix.com.vision.api.TraktAPI$ScrobbleState.c).subscribeOn(io.reactivex.schedulers.Schedulers.io()).subscribe(new C4.q(4), new B4.c(8));
        }
        if (flix.com.vision.helpers.r.getInstance().isLoggedIn()) {
            android.os.CountDownTimer v0_16 = this.B;
            if ((v0_16 != null) && (this.J != null)) {
                int v6_1;
                long v8_1 = v0_16.getCurrentPosition();
                long v10 = this.B.getDuration();
                int v4_4 = ((int) this.J.getMovieId());
                if (!this.J.isSeries()) {
                    v6_1 = 0;
                } else {
                    v6_1 = this.r0;
                }
                E4.f.scrobble("stop", v4_4, this.J.isSeries(), v6_1, this.s0, v8_1, v10);
                G4.g.scrobble("stop", v4_4, this.J.isSeries(), v6_1, this.s0, v8_1, v10);
            }
        }
        super.onDestroy();
        flix.com.vision.activities.player.SimpleVideoPlayer.f1 = 0;
        android.os.CountDownTimer v0_2 = this.e0;
        if (v0_2 != null) {
            v0_2.removeCallbacks(this.f0);
        }
        org.greenrobot.eventbus.EventBus.getDefault().unregister(this);
        android.os.Handler v1_2 = this.B;
        if (v1_2 != null) {
            new Thread(new C4.a(v1_2, 1)).start();
        }
        android.os.Handler v1_3 = this.D;
        if (v1_3 != null) {
            v1_3.removeCallbacksAndMessages(0);
        }
        android.os.Handler v1_4 = this.n0;
        if (v1_4 != null) {
            v1_4.removeCallbacksAndMessages(0);
        }
        if (v0_2 != null) {
            v0_2.removeCallbacksAndMessages(0);
        }
        android.os.CountDownTimer v0_3 = this.W0;
        if (v0_3 != null) {
            v0_3.cancel();
            this.W0 = 0;
        }
        return;
    }

    public void onError(flix.com.vision.bvp.BetterVideoPlayer p8, Exception p9)
    {
        this.G(0);
        if (flix.com.vision.App.getInstance().s.getBoolean("pref_auto_play_best_stream", 0)) {
            int v1_3 = flix.com.vision.App.C;
            if ((v1_3 != 0) && (!v1_3.isEmpty())) {
                flix.com.vision.models.VideoSource v8_9;
                if (p8.getSource() == null) {
                    v8_9 = "";
                } else {
                    v8_9 = p8.getSource().toString();
                }
                int v1_11 = this.y0;
                if ((v1_11 < 0) || ((v1_11 >= flix.com.vision.App.C.size()) || ((((flix.com.vision.models.VideoSource) flix.com.vision.App.C.get(this.y0)).streamUrl == null) || (!((flix.com.vision.models.VideoSource) flix.com.vision.App.C.get(this.y0)).streamUrl.replace(" ", "%20").equals(v8_9))))) {
                    int v1_24 = 0;
                    while (v1_24 < flix.com.vision.App.C.size()) {
                        if ((((flix.com.vision.models.VideoSource) flix.com.vision.App.C.get(v1_24)).streamUrl == null) || (!((flix.com.vision.models.VideoSource) flix.com.vision.App.C.get(v1_24)).streamUrl.replace(" ", "%20").equals(v8_9))) {
                            v1_24++;
                        } else {
                            this.y0 = v1_24;
                            break;
                        }
                    }
                }
                flix.com.vision.models.VideoSource v8_11 = this.y0;
                if (v8_11 < null) {
                    v8_11 = -1;
                }
                flix.com.vision.models.VideoSource v8_12 = (v8_11 + 1);
                while (v8_12 < flix.com.vision.App.C.size()) {
                    if (!((flix.com.vision.models.VideoSource) flix.com.vision.App.C.get(v8_12)).streamable) {
                        v8_12++;
                    }
                    if (v8_12 != -1) {
                        this.y0 = v8_12;
                        this.E(((flix.com.vision.models.VideoSource) flix.com.vision.App.C.get(v8_12)), 0);
                        return;
                    }
                }
                v8_12 = -1;
            }
        }
        if (p9 != null) {
            flix.com.vision.models.VideoSource v8_1 = p9.getMessage();
            if ((!this.e) || ((v8_1 == null) || (!v8_1.contains("Source error")))) {
                if ((p9.getCause() == null) || (!p9.getCause().getClass().getName().contains("UnrecognizedInputFormatException"))) {
                    if ((v8_1 == null) || (!v8_1.contains("Source error"))) {
                        if ((v8_1 == null) || (!v8_1.contains("MediaCodecAudioRenderer error"))) {
                            if ((v8_1 == null) || (!v8_1.contains("MediaCodecVideoRenderer error"))) {
                                if (v8_1 == null) {
                                    v8_1 = A.y.i("Unknown Playback Error: ", v8_1);
                                }
                                this.N(v8_1);
                            } else {
                                this.N("Video codec error. The device hardware decoder failed to process this stream\'s video format. Try choosing an external player in Settings.");
                            }
                        } else {
                            this.N("Audio codec error. The device hardware decoder failed to process this stream\'s audio format. Try choosing an external player in Settings (like VLC or MX Player).");
                        }
                    } else {
                        this.N("Unable to read video source. The file might be corrupted or the link expired.");
                    }
                } else {
                    flix.com.vision.models.VideoSource v8_5 = this.getFragmentManager();
                    java.util.ArrayList v9_11 = flix.com.vision.dialog.c.newInstance(this, 0);
                    v9_11.setTitle(this.getString(flix.com.vision.R$string.unsupported_video_format));
                    v9_11.setMessage(this.getString(flix.com.vision.R$string.our_internal_player_could_not_decode_the));
                    v9_11.setButton1("GOT IT", new C4.p(this, 6));
                    v9_11.b0 = 1;
                    v9_11.setButton2("OPEN SETTINGS", new C4.p(this, 7));
                    try {
                        v9_11.show(v8_5, "");
                    } catch (flix.com.vision.models.VideoSource v8_6) {
                        v8_6.printStackTrace();
                    }
                }
            } else {
                android.widget.Toast.makeText(this, "Download Incomplete: The local file ended unexpectedly.", 1).show();
                this.finish();
                return;
            }
        }
        return;
    }

    public boolean onKeyDown(int p9, android.view.KeyEvent p10)
    {
        int v0_0 = this.getCurrentFocus();
        if (v0_0 != 0) {
            v0_0.getParent();
        }
        if ((!this.Y) || (this.V == null)) {
            int v1_0;
            if (v0_0 == 0) {
                v1_0 = 0;
            } else {
                v1_0 = v0_0.getParent();
            }
            int v3 = 0;
            int v4 = 0;
            while (v1_0 != 0) {
                if (((v1_0 instanceof androidx.appcompat.widget.ActionMenuView)) || ((v1_0 instanceof androidx.appcompat.widget.Toolbar))) {
                    v3 = 1;
                }
                if (((v1_0 instanceof androidx.recyclerview.widget.RecyclerView)) && (((android.view.View) v1_0).getId() == flix.com.vision.R$id.recyclerview_episodes_list)) {
                    v4 = 1;
                }
                v1_0 = v1_0.getParent();
            }
            if ((p9 != 85) && ((p9 != 126) && ((p9 != 127) && ((p9 != 90) && ((p9 != 89) && ((v0_0 != 0) && (p9 != 4))))))) {
                if ((v3 == 0) && (v4 == 0)) {
                    int v1_6 = this.B;
                    if ((v1_6 == 0) || ((v1_6.C == null) || (v0_0.getId() != this.B.C.getId()))) {
                        flix.com.vision.bvp.BetterVideoPlayer v9_47 = this.C.getDirectionPressed(p10);
                        if ((v9_47 != 1) && ((v9_47 != 7) && ((v9_47 != 2) && (v9_47 != 6)))) {
                            if ((this.B.isControlsShown()) || (v9_47 != 4)) {
                                if (!this.B.isControlsShown()) {
                                    this.B.showControls();
                                }
                                if (v9_47 == 4) {
                                    this.B.toggleControls();
                                    return 1;
                                } else {
                                    if (v9_47 == 5) {
                                        flix.com.vision.bvp.BetterVideoPlayer v9_4 = this.B.getToolbar().getMenu().findItem(flix.com.vision.R$id.play_pause_button);
                                        if (!this.B.isPlaying()) {
                                            if (this.B.isPrepared()) {
                                                if (v9_4 != null) {
                                                    this.F(v9_4, flix.com.vision.R$drawable.pause_circle_40px, 0);
                                                }
                                                this.L.setVisibility(8);
                                                this.B.start();
                                            }
                                        } else {
                                            if (v9_4 != null) {
                                                this.F(v9_4, flix.com.vision.R$drawable.play_circle_40px, 0);
                                            }
                                            this.L.setVisibility(0);
                                            this.B.pause();
                                            if (this.j0 != null) {
                                                flix.com.vision.App.getInstance().s.edit().putInt(this.j0, ((int) this.B.getCurrentPosition())).apply();
                                            }
                                            this.requestAndDisplayAd();
                                        }
                                        this.B.showControls();
                                        return 1;
                                    } else {
                                        switch (v9_47) {
                                            case 10:
                                                flix.com.vision.bvp.BetterVideoPlayer v9_49 = this.Q;
                                                if ((v9_49 == null) || (v9_49.getVisibility() != 0)) {
                                                    if (this.u.getVisibility() != 0) {
                                                        flix.com.vision.bvp.BetterVideoPlayer v9_53 = this.B;
                                                        if ((v9_53 == null) || (!v9_53.isControlsShown())) {
                                                            this.H();
                                                            return 1;
                                                        } else {
                                                            this.B.hideControls();
                                                            return 1;
                                                        }
                                                    } else {
                                                        this.z();
                                                        return 1;
                                                    }
                                                } else {
                                                    this.i();
                                                    return 1;
                                                }
                                            case 11:
                                                break;
                                            default:
                                                return 0;
                                        }
                                    }
                                    return 1;
                                }
                            } else {
                                flix.com.vision.bvp.BetterVideoPlayer v9_19 = this.B.getToolbar().getMenu().findItem(flix.com.vision.R$id.play_pause_button);
                                if (v9_19 != null) {
                                    int v10_12;
                                    if (!this.B.isPlaying()) {
                                        v10_12 = flix.com.vision.R$drawable.play_circle_40px;
                                    } else {
                                        v10_12 = flix.com.vision.R$drawable.pause_circle_40px;
                                    }
                                    this.F(v9_19, v10_12, 0);
                                }
                                if (!this.B.isPlaying()) {
                                    if (!this.B.isPrepared()) {
                                        this.B.showControls();
                                        return 1;
                                    } else {
                                        if (!flix.com.vision.App.K) {
                                            flix.com.vision.bvp.BetterVideoPlayer v9_26 = this.L;
                                            if (v9_26 != null) {
                                                v9_26.setVisibility(8);
                                            }
                                        } else {
                                            flix.com.vision.bvp.BetterVideoPlayer v9_25 = this.L;
                                            if (v9_25 == null) {
                                            } else {
                                                v9_25.setImageResource(flix.com.vision.R$drawable.ic_play);
                                                new android.os.Handler().postDelayed(new C4.r(this, 14), 200);
                                            }
                                        }
                                        this.B.start();
                                        this.B.showControls();
                                        return 1;
                                    }
                                } else {
                                    this.B.pause();
                                    this.L.setVisibility(0);
                                    this.B.showControls();
                                    return 1;
                                }
                            }
                        } else {
                            if (this.d0 == -1) {
                                this.d0 = this.B.getCurrentPosition();
                                if (this.B.isPlaying()) {
                                    this.B.pause();
                                }
                            }
                            if ((v9_47 != 1) && (v9_47 != 7)) {
                                flix.com.vision.bvp.BetterVideoPlayer v9_34 = 1;
                            } else {
                                v9_34 = -1;
                            }
                            int v0_14 = (this.d0 + ((long) (v9_34 * 15000)));
                            this.d0 = v0_14;
                            if (v0_14 < 0) {
                                this.d0 = 0;
                            }
                            if (this.d0 > this.B.getDuration()) {
                                this.d0 = this.B.getDuration();
                            }
                            this.B.updateVisualSeek(this.d0);
                            flix.com.vision.bvp.BetterVideoPlayer v9_43 = this.e0;
                            int v10_16 = this.f0;
                            v9_43.removeCallbacks(v10_16);
                            v9_43.postDelayed(v10_16, 400);
                            return 1;
                        }
                    }
                }
                int v0_21 = this.B;
                if ((v0_21 != 0) && (v3 != 0)) {
                    v0_21.resetHideTimer();
                }
                return super.onKeyDown(p9, p10);
            }
        } else {
            return super.onKeyDown(p9, p10);
        }
    }

    public void onMediaSelected(flix.com.vision.models.Movie p3)
    {
        String v1_1;
        if (!flix.com.vision.App.K) {
            v1_1 = flix.com.vision.activities.ModernMovieDetailActivity;
        } else {
            v1_1 = flix.com.vision.activities.MovieDetailActivityLeanBack;
        }
        android.content.Intent v0_1 = new android.content.Intent(this, v1_1);
        v0_1.putExtra("movie", p3);
        this.startActivity(v0_1);
        this.finish();
        return;
    }

    public void onMessageEvent()
    {
        flix.com.vision.bvp.BetterVideoPlayer v0_0 = this.B;
        if ((v0_0 != null) && (v0_0.isControlsShown())) {
            this.B.hideControls();
        }
        return;
    }

    public void onMessageEvent(flix.com.vision.models.CastAction p9)
    {
        try {
            if (!this.O0) {
                this.O0 = 1;
                if (p9 != null) {
                    String v1_5 = p9.file;
                    if (v1_5 != null) {
                        if ((!v1_5.endsWith(".srt")) && (!p9.file.endsWith(".vtt"))) {
                            P4.a.Success(this, "Only SRT and VTT format are supported. Please choose another file", 0, 48, 1);
                            return;
                        } else {
                            int v2_2;
                            String v1_3 = p9.file;
                            if (!v1_3.contains(".srt")) {
                                v2_2 = flix.com.vision.bvp.subtitle.CaptionsView$CMime.b;
                            } else {
                                v2_2 = flix.com.vision.bvp.subtitle.CaptionsView$CMime.a;
                            }
                            this.B.setCaptionsPath(v1_3, v2_2, "");
                            this.O();
                            this.B.start();
                            this.L.setVisibility(8);
                            String v0_8 = this.B.getToolbar().getMenu().findItem(flix.com.vision.R$id.play_pause_button);
                            if (v0_8 != null) {
                                this.F(v0_8, flix.com.vision.R$drawable.pause_circle_40px, 0);
                            }
                            this.B.hideControls();
                            this.O.setVisibility(8);
                            if (this.J.isSeries()) {
                                String v0_14 = new StringBuilder();
                                v0_14.append(this.J.getMovieId());
                                v0_14.append("");
                                v0_14.append(this.r0);
                                v0_14.append("");
                                v0_14.append(this.s0);
                                flix.com.vision.App.getInstance().s.edit().putString(A.y.B(v0_14.toString(), "subtitle"), p9.file).apply();
                            } else {
                                String v0_19 = flix.com.vision.App.getInstance().s.edit();
                                android.content.SharedPreferences$Editor v5_7 = new StringBuilder();
                                v5_7.append(this.J.getMovieId());
                                v5_7.append("subtitle");
                                v0_19.putString(v5_7.toString(), p9.file).apply();
                            }
                            P4.a.Success(this, "Subtitles Loaded", 0, 48, 0);
                        }
                    }
                }
                if ((p9 != null) && (p9.file == null)) {
                    this.I();
                }
            }
        } catch (Exception) {
        }
        return;
    }

    public void onMessageEvent(flix.com.vision.models.PlayerEvent p4)
    {
        java.util.ArrayList v0_0 = p4.vs;
        if ((v0_0 != null) && ((this.c0) && (!this.G0))) {
            this.c0 = 0;
            this.G0 = 1;
            if (this.s.contains(v0_0)) {
                this.s.add(p4.vs);
            }
            if (!flix.com.vision.App.C.contains(p4.vs)) {
                flix.com.vision.App.C.add(p4.vs);
            }
            this.E(p4.vs, 1);
        }
        return;
    }

    public void onMessageEvent(flix.com.vision.models.SubEvent p3)
    {
        flix.com.vision.bvp.BetterVideoPlayer v0_0 = p3.color;
        if (v0_0 > null) {
            this.B.setSubColor(v0_0);
        }
        flix.com.vision.bvp.BetterVideoPlayer v0_3 = p3.size_index;
        if (v0_3 > null) {
            this.Q(v0_3);
        }
        flix.com.vision.bvp.BetterVideoPlayer v0_4 = this.B;
        if ((v0_4 != null) && (v0_4.isCaptionActive())) {
            this.B.changeEncoding(p3.encoding);
        }
        return;
    }

    public void onNewIntent(android.content.Intent p3)
    {
        super.onNewIntent(p3);
        this.setIntent(p3);
        this.z = p3.getStringExtra("streamUrl");
        this.J = ((flix.com.vision.models.Movie) p3.getSerializableExtra("movie"));
        this.s = p3.getParcelableArrayListExtra("sources");
        this.j0 = p3.getStringExtra("movie_id");
        int v3_2 = this.M0;
        if (v3_2 == 0) {
            this.M0 = new java.util.ArrayList();
        } else {
            v3_2.clear();
        }
        this.N0 = -1;
        this.O0 = 0;
        boolean v0_4 = this.B;
        if (v0_4) {
            v0_4.removeCaptions();
            this.O();
            this.m0 = 0;
            this.b0 = 0;
            this.Z = 0;
            boolean v0_5 = this.W0;
            if (v0_5) {
                v0_5.cancel();
            }
        }
        this.c0 = 0;
        this.G0 = 0;
        this.b0 = 0;
        this.Z = 0;
        this.A();
        if (this.z != null) {
            boolean v0_9 = new StringBuilder("onNewIntent: Loading new stream: ");
            v0_9.append(this.z);
            String v1_2 = new Object[0];
            flix.com.vision.bvp.BetterVideoPlayer.LOG(v0_9.toString(), v1_2);
            this.B.stop();
            this.B.reset();
            this.P();
            this.playLink(this.z, 1);
            if (flix.com.vision.App.getInstance().s.getBoolean("pref_sub_auto_dl", 0)) {
                this.o(0);
            }
        }
        return;
    }

    public void onPause()
    {
        super.onPause();
        if (android.os.Build$VERSION.SDK_INT < 24) {
            int v0_3 = this.B;
            if (v0_3 != 0) {
                v0_3.pause();
            }
        }
        int v0_4 = this.e0;
        if (v0_4 != 0) {
            v0_4.removeCallbacks(this.f0);
        }
        int v0_1 = this.J0;
        if (v0_1 != 0) {
            v0_1.removeSessionManagerListener(this.K0, com.google.android.gms.cast.framework.CastSession);
            this.I0 = 0;
        }
        return;
    }

    public void onPaused(flix.com.vision.bvp.BetterVideoPlayer p7)
    {
        this.C();
        if (flix.com.vision.App.getInstance().s.getBoolean("trakt_user_logged_in", 0)) {
            flix.com.vision.App.getInstance().m.scrobble(this.J, this.r0, this.s0, this.u(), flix.com.vision.api.TraktAPI$ScrobbleState.b).observeOn(io.reactivex.android.schedulers.AndroidSchedulers.mainThread()).subscribe(new C4.q(2), new B4.c(5));
        }
        return;
    }

    public void onPictureInPictureModeChanged(boolean p7, android.content.res.Configuration p8)
    {
        super.onPictureInPictureModeChanged(p7, p8);
        android.view.View v8_2 = this.B.getSubtitleView();
        flix.com.vision.activities.player.SimpleVideoPlayer.f1 = p7;
        try {
            if (p7 == null) {
                if ((this.L != null) && (!this.B.isPlaying())) {
                    this.L.setVisibility(0);
                }
                android.widget.RelativeLayout$LayoutParams v7_11 = this.B;
                if ((v7_11 != null) && (v7_11.isControlsShown())) {
                    this.O.setVisibility(0);
                }
                new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(new C4.r(this, 2), 300);
                this.Q(flix.com.vision.App.getInstance().s.getInt("pref_subtitle_size", 3));
                if (v8_2 != null) {
                    if ((v8_2 instanceof android.widget.TextView)) {
                        ((android.widget.TextView) v8_2).setLineSpacing(android.util.TypedValue.applyDimension(1, 1082130432, this.getResources().getDisplayMetrics()), 1065353216);
                    }
                    if ((v8_2.getLayoutParams() instanceof android.widget.RelativeLayout$LayoutParams)) {
                        android.widget.RelativeLayout$LayoutParams v7_25 = ((android.widget.RelativeLayout$LayoutParams) v8_2.getLayoutParams());
                        v7_25.bottomMargin = ((int) android.util.TypedValue.applyDimension(1, 1109393408, this.getResources().getDisplayMetrics()));
                        v8_2.setLayoutParams(v7_25);
                    }
                }
            } else {
                this.B.hideControls();
                this.B.hideToolbar();
                android.widget.RelativeLayout$LayoutParams v7_28 = this.L;
                if (v7_28 != null) {
                    v7_28.setVisibility(8);
                }
                this.B.setResizeMode(0);
                this.O.setVisibility(8);
                android.widget.RelativeLayout$LayoutParams v7_31 = this.j;
                if (v7_31 != null) {
                    v7_31.setVisibility(8);
                }
                android.widget.RelativeLayout$LayoutParams v7_32 = this.Q;
                if (v7_32 != null) {
                    v7_32.setVisibility(8);
                }
                this.B.setSubSize(((int) android.util.TypedValue.applyDimension(2, 1090519040, this.getResources().getDisplayMetrics())));
                if (v8_2 != null) {
                    if ((v8_2 instanceof android.widget.TextView)) {
                        ((android.widget.TextView) v8_2).setLineSpacing(0, 1065353216);
                        v8_2.setPadding(0, 0, 0, 0);
                    }
                    if ((v8_2.getLayoutParams() instanceof android.widget.RelativeLayout$LayoutParams)) {
                        android.widget.RelativeLayout$LayoutParams v7_8 = ((android.widget.RelativeLayout$LayoutParams) v8_2.getLayoutParams());
                        v7_8.bottomMargin = ((int) android.util.TypedValue.applyDimension(1, 1073741824, this.getResources().getDisplayMetrics()));
                        v7_8.topMargin = 0;
                        v8_2.setLayoutParams(v7_8);
                        return;
                    }
                }
            }
        } catch (Exception) {
        }
        return;
    }

    public void onPrepared(flix.com.vision.bvp.BetterVideoPlayer p5)
    {
        new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(new B4.m(5, this, p5), 200);
        return;
    }

    public void onPreparing()
    {
        return;
    }

    public void onProgressUpdateChanged(int p6, int p7)
    {
        android.widget.ProgressBar v7_0 = this.d1;
        if (v7_0 != null) {
            android.widget.ImageView v0_1 = v7_0.start_ms;
            if ((((float) p6) >= v0_1) && (((float) p6) < v7_0.end_ms)) {
                android.view.animation.Animation v1_0 = this.Y0;
                if ((v1_0 == null) && (!this.Z0)) {
                    if ((v1_0 == null) && (((float) this.B.getCurrentPosition()) <= this.d1.end_ms)) {
                        this.Y0 = 1;
                        android.widget.ProgressBar v7_6 = ((android.widget.ImageView) this.findViewById(flix.com.vision.R$id.btn_close_skip_intro));
                        android.widget.ImageView v0_4 = ((android.widget.ImageView) this.findViewById(flix.com.vision.R$id.skip_intro_button_1));
                        android.view.animation.Animation v1_4 = ((android.widget.TextView) this.findViewById(flix.com.vision.R$id.current_episode_name));
                        String v3_2 = new C4.p(this, 3);
                        if (v0_4 != null) {
                            v0_4.setOnClickListener(v3_2);
                        }
                        int v4_1 = this.P;
                        if (v4_1 != 0) {
                            v4_1.setOnClickListener(v3_2);
                        }
                        if (v7_6 != null) {
                            v7_6.setOnClickListener(new C4.p(this, 4));
                        }
                        if (v1_4 != null) {
                            v1_4.setText(((flix.com.vision.models.Episode) this.S.get((this.s0 - 1))).title);
                        }
                        android.widget.ProgressBar v7_13 = ((android.widget.ProgressBar) this.findViewById(flix.com.vision.R$id.skip_intro_countdown_progress));
                        if ((flix.com.vision.App.getInstance().s.getBoolean("skip_intro_enabled", 1)) && (this.P.getVisibility() != 0)) {
                            this.P.setVisibility(0);
                            this.P.startAnimation(this.A0);
                        }
                        if (v0_4 != null) {
                            v0_4.requestFocus();
                        }
                        android.os.CountDownTimer v6_14 = this.X0;
                        if (v6_14 != null) {
                            v6_14.cancel();
                        }
                        this.X0 = new C4.E(this, v7_13).start();
                        return;
                    }
                }
            }
            if (((((float) p6) < v0_1) || (((float) p6) >= v7_0.end_ms)) && (this.Y0)) {
                this.x();
                this.Y0 = 0;
            }
        }
        return;
    }

    public void onResume()
    {
        super.onResume();
        this.a = 0;
        C4.O v1_7 = this.B;
        if (v1_7 != null) {
            v1_7.setSubColor(flix.com.vision.App.getInstance().s.getInt("subtitle_color", flix.com.vision.R$color.md_white_1));
        }
        this.l0 = flix.com.vision.App.getInstance().s.getBoolean("pref_auto_play_next_ep", 1);
        if (flix.com.vision.App.getInstance().a) {
            C4.O v1_5 = this.B;
            if (v1_5 != null) {
                v1_5.removeCaptions();
            }
            this.N0 = -1;
            this.M0 = new java.util.ArrayList();
            flix.com.vision.App.getInstance().a = 0;
            this.O();
        }
        this.f = flix.com.vision.App.getInstance().s.getBoolean("pref_show_time", 0);
        com.google.android.gms.cast.framework.SessionManager v0_2 = this.J0;
        if (v0_2 != null) {
            this.I0 = v0_2.getCurrentCastSession();
            this.J0.addSessionManagerListener(this.K0, com.google.android.gms.cast.framework.CastSession);
        }
        return;
    }

    public void onStarted(flix.com.vision.bvp.BetterVideoPlayer p11)
    {
        if (flix.com.vision.App.getInstance().s.getBoolean("trakt_user_logged_in", 0)) {
            flix.com.vision.App.getInstance().m.scrobble(this.J, this.r0, this.s0, this.u(), flix.com.vision.api.TraktAPI$ScrobbleState.a).observeOn(io.reactivex.android.schedulers.AndroidSchedulers.mainThread()).subscribe(new C4.q(3), new B4.c(6));
        }
        if ((this.b) && (!this.T0)) {
            new android.os.Handler().postDelayed(new C4.r(this, 7), 10000);
        }
        int v1_9 = this.J;
        if ((v1_9 != 0) && ((v1_9.isSeries()) && ((this.l0) && (!this.v0)))) {
            this.v0 = 1;
        }
        if (this.w0) {
            try {
                int v1_16 = new StringBuilder("Resuming playback at: ");
                v1_16.append(this.x0);
                int v1_17 = new Object[0];
                flix.com.vision.bvp.BetterVideoPlayer.LOG(v1_16.toString(), v1_17);
                p11.seekTo(((long) (this.x0 + -1000)));
            } catch (int v0_6) {
                v0_6.printStackTrace();
            }
            this.w0 = 0;
        }
        this.c0 = 0;
        int v0_7 = this.n0;
        int v1_19 = this.o0;
        v0_7.removeCallbacks(v1_19);
        v0_7.post(v1_19);
        android.view.MenuItem v11_3 = p11.getToolbar().getMenu().findItem(flix.com.vision.R$id.play_pause_button);
        if (v11_3 != null) {
            this.F(v11_3, flix.com.vision.R$drawable.pause_circle_40px, 0);
        }
        return;
    }

    public void onStop()
    {
        super.onStop();
        if (android.os.Build$VERSION.SDK_INT >= 24) {
            flix.com.vision.bvp.BetterVideoPlayer v0_1 = this.B;
            if (v0_1 != null) {
                v0_1.pause();
            }
        }
        return;
    }

    public void onToggleControls(boolean p6)
    {
        this.O.animate().cancel();
        int v1_0 = 1065353216;
        this.O.setAlpha(1065353216);
        android.widget.ImageView v0_12 = this.j;
        boolean v2_0 = 8;
        if ((v0_12 != null) && (this.f)) {
            int v4_1;
            v0_12.setAlpha(1065353216);
            if (p6 == null) {
                v4_1 = 8;
            } else {
                v4_1 = 0;
            }
            this.j.setVisibility(v4_1);
        }
        int v4_2;
        if (p6 == null) {
            v4_2 = 8;
        } else {
            v4_2 = 0;
        }
        this.O.setVisibility(v4_2);
        android.widget.ImageView v0_4 = this.M;
        if (v0_4 != null) {
            if (p6 != null) {
                v2_0 = 0;
            }
            v0_4.setVisibility(v2_0);
            if (p6 != null) {
                if (this.V0) {
                    v1_0 = 0;
                }
                this.M.setAlpha(v1_0);
            }
        }
        if (p6 != null) {
            this.B.showToolbar();
            new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(new C4.r(this, 9), 100);
            this.D.removeCallbacks(this.u0);
            this.D.postDelayed(this.u0, 4000);
        }
        return;
    }

    public void onUserLeaveHint()
    {
        if (!this.a) {
            super.onUserLeaveHint();
            if ((!flix.com.vision.App.K) && (android.os.Build$VERSION.SDK_INT >= 26)) {
                boolean v0_4 = this.B;
                if ((v0_4) && (v0_4.isPlaying())) {
                    this.B();
                }
            }
        }
        return;
    }

    public void onVideoSizeChanged(int p2, int p3)
    {
        if ((p2 < 3800) && (p3 < 2100)) {
            if ((p2 < 1900) && (p3 < 1000)) {
                if ((p2 < 1200) && (p3 < 700)) {
                    this.z0 = "480p";
                } else {
                    this.z0 = "720p";
                }
            } else {
                this.z0 = "1080p";
            }
        } else {
            this.z0 = "4K";
        }
        this.runOnUiThread(new C4.r(this, 1));
        return;
    }

    public boolean onVideoSurfaceTouched()
    {
        int v0_0 = this.u;
        if ((v0_0 == 0) || (v0_0.getVisibility() != 0)) {
            return 0;
        } else {
            this.z();
            return 1;
        }
    }

    public void onWindowFocusChanged(boolean p2)
    {
        super.onWindowFocusChanged(p2);
        if (p2 != null) {
            this.getWindow().getDecorView().setSystemUiVisibility(5894);
        }
        return;
    }

    public void openEpisode(int p3)
    {
        this.B.hideControls();
        this.B.hideToolbar();
        flix.com.vision.App.C.clear();
        this.s.clear();
        this.s0 = (p3 + 1);
        this.z();
        if (this.J.isSeries()) {
            this.q0 = ((flix.com.vision.models.Episode) this.S.get(p3)).title;
        }
        this.D();
        if (flix.com.vision.App.getInstance().s.getBoolean("pref_sub_auto_dl", 0)) {
            this.o(0);
        }
        return;
    }

    public final void p()
    {
        if ((this.B.isPrepared()) && (this.B.isPlaying())) {
            this.B.pause();
            this.L.setVisibility(0);
            android.view.MenuItem v0_6 = this.B.getToolbar().getMenu().findItem(flix.com.vision.R$id.play_pause_button);
            if (v0_6 != null) {
                int v2_3;
                if (!this.B.isPlaying()) {
                    v2_3 = flix.com.vision.R$drawable.play_circle_40px;
                } else {
                    v2_3 = flix.com.vision.R$drawable.pause_circle_40px;
                }
                this.F(v0_6, v2_3, 0);
            }
        }
        android.view.MenuItem v0_8 = new android.content.Intent(this, flix.com.vision.subtitles.SubtitlesWebViewActivity);
        String v1_5 = A.y.s("https://www.opensubtitles.org/en/search/sublanguageid-", flix.com.vision.App.getInstance().s.getString("sub_lang_code_1", "eng"), "/imdbid-");
        v1_5.append(this.J.getImdbID().replace("tt", ""));
        String v1_6 = v1_5.toString();
        if (this.J.isSeries()) {
            flix.com.vision.App.getInstance().getClass();
        }
        v0_8.putExtra("url", v1_6);
        String v1_8 = this.J.getTitle();
        if (this.J.isSeries()) {
            String v1_9 = A.y.r(v1_8, " - S");
            v1_9.append(h5.n.formatSeasonnumber(this.r0));
            v1_9.append("E");
            v1_9.append(h5.n.formatSeasonnumber(this.s0));
            v1_8 = v1_9.toString();
        }
        v0_8.putExtra("title", v1_8);
        this.startActivity(v0_8);
        return;
    }

    public void playLink(String p6, boolean p7)
    {
        if (p6 != null) {
            String v1_2 = flix.com.vision.App.C;
            if (v1_2 != null) {
                String v1_7 = v1_2.iterator();
                while (v1_7.hasNext()) {
                    String v2_1 = ((flix.com.vision.models.VideoSource) v1_7.next());
                    if (p6.equals(v2_1.streamUrl)) {
                        this.z0 = v2_1.label;
                        this.P();
                        break;
                    }
                }
            }
            String v1_1 = this.s;
            if (v1_1 != null) {
                String v1_3 = v1_1.iterator();
                while (v1_3.hasNext()) {
                    String v2_5 = ((flix.com.vision.models.VideoSource) v1_3.next());
                    if (p6.equals(v2_5.streamUrl)) {
                        this.z0 = v2_5.label;
                        this.P();
                        break;
                    }
                }
            }
        }
        if (this.z0 != null) {
            this.P();
        }
        String v3_4 = new Object[0];
        flix.com.vision.bvp.BetterVideoPlayer.LOG("playLink: Stopping and resetting player", v3_4);
        this.B.stop();
        this.B.reset();
        this.w0 = 0;
        String v2_10 = new java.util.HashMap();
        String v3_6 = this.getIntent().getStringExtra("referer");
        if ((v3_6 != null) && (!v3_6.isEmpty())) {
            v2_10.put("Referer", v3_6);
        }
        String v3_7 = flix.com.vision.App.F;
        if ((v3_7 != null) && (!v3_7.isEmpty())) {
            v2_10.putAll(v3_7);
        }
        String v3_9 = new StringBuilder();
        v3_9.append("playLink: Setting source to ");
        v3_9.append(p6);
        Object[] v4_5 = new Object[0];
        flix.com.vision.bvp.BetterVideoPlayer.LOG(v3_9.toString(), v4_5);
        if (!v2_10.containsKey("User-Agent")) {
            v2_10.put("User-Agent", "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36");
        }
        if (this.e) {
            v2_10.put("X-Offline-Mode", "true");
        }
        flix.com.vision.bvp.subtitle.CaptionsView$CMime v0_7 = this.p0;
        if ((v0_7 == null) || (v0_7.isEmpty())) {
            this.B.setMimeType(0);
        } else {
            this.B.setMimeType(this.p0);
        }
        this.B.setSource(android.net.Uri.parse(p6), v2_10);
        this.B.removeCaptions();
        if (p7 != null) {
            String v6_2 = this.J;
            if ((v6_2 != null) && ((!v6_2.drama) && (!v6_2.isAnime()))) {
                String v6_4 = this.t();
                if ((v6_4 != null) && (new java.io.File(v6_4).exists())) {
                    this.B.setCaptionsPath(v6_4, flix.com.vision.bvp.subtitle.CaptionsView$CMime.a, "");
                    this.O();
                }
            }
        }
        this.B.prepare();
        this.B.start();
        return;
    }

    public final void q()
    {
        io.reactivex.Observable v0_0 = this.J;
        if (v0_0 != null) {
            B4.c v2_0;
            C4.t v1_0 = 0;
            this.d1 = 0;
            this.c1 = 0;
            io.reactivex.Observable v0_4 = v0_0.getImdbID();
            B4.c v2_4 = this.r0;
            int v3_2 = this.s0;
            int v4_1 = (this.J.isSeries() ^ 1);
            if (v2_4 <= null) {
                v2_0 = 0;
            } else {
                v2_0 = Integer.valueOf(v2_4);
            }
            if (v3_2 > 0) {
                v1_0 = Integer.valueOf(v3_2);
            }
            E4.a.getIntroSegment(v0_4, v2_0, v1_0, Boolean.valueOf(v4_1)).subscribeOn(io.reactivex.schedulers.Schedulers.io()).observeOn(io.reactivex.android.schedulers.AndroidSchedulers.mainThread()).subscribe(new C4.t(this, 2), new B4.c(7));
            return;
        } else {
            return;
        }
    }

    public final void r()
    {
        E4.a.getSeeAlso(this, this.J.getType(), this.J.getMovieId()).subscribeOn(io.reactivex.schedulers.Schedulers.io()).observeOn(io.reactivex.android.schedulers.AndroidSchedulers.mainThread()).subscribe(new C4.t(this, 5), new C4.t(this, 6));
        return;
    }

    public void requestAndDisplayAd()
    {
        return;
    }

    public final void s()
    {
        io.reactivex.Observable v0_5;
        io.reactivex.Observable v0_0 = this.J;
        if ((v0_0 == null) || (v0_0.getType() != 1)) {
            v0_5 = "movie";
        } else {
            v0_5 = "tv";
        }
        E4.a.gettabbedList(this, 1, v0_5, 0).subscribeOn(io.reactivex.schedulers.Schedulers.io()).observeOn(io.reactivex.android.schedulers.AndroidSchedulers.mainThread()).subscribe(new C4.t(this, 4), new B4.c(6));
        return;
    }

    public final String t()
    {
        String v0_0 = this.J;
        if ((v0_0 == null) || (v0_0.isSeries())) {
            if (this.J == null) {
                return 0;
            } else {
                String v0_2 = new StringBuilder();
                v0_2.append(this.J.getMovieId());
                v0_2.append("");
                v0_2.append(this.r0);
                v0_2.append("");
                v0_2.append(this.s0);
                String v0_3 = v0_2.toString();
                StringBuilder v4_2 = new StringBuilder();
                v4_2.append(v0_3);
                v4_2.append("subtitle");
                return flix.com.vision.App.getInstance().s.getString(v4_2.toString(), 0);
            }
        } else {
            android.content.SharedPreferences v3_7 = new StringBuilder();
            v3_7.append(this.J.getMovieId());
            v3_7.append("subtitle");
            return flix.com.vision.App.getInstance().s.getString(v3_7.toString(), 0);
        }
    }

    public final float u()
    {
        float v0_0 = this.B;
        if ((v0_0 != 0) && (v0_0.getDuration() > 0)) {
            return ((float) ((((double) this.B.getCurrentPosition()) * 4636737291354636288) / ((double) this.B.getDuration())));
        } else {
            return 0;
        }
    }

    public final void v()
    {
        boolean v0_0 = this.H0;
        try {
            if (v0_0) {
                v0_0.dismiss();
            }
        } catch (Exception) {
        }
        if (this.S0) {
            this.y();
        }
        return;
    }

    public final void w()
    {
        if (this.Q.getVisibility() != 8) {
            this.Q.animate().cancel();
            this.Q.startAnimation(this.B0);
            this.Q.setVisibility(8);
            return;
        } else {
            return;
        }
    }

    public final void x()
    {
        if (this.P.getVisibility() != 8) {
            this.P.animate().cancel();
            this.P.startAnimation(this.B0);
            this.P.setVisibility(8);
            return;
        } else {
            return;
        }
    }

    public final void y()
    {
        try {
            this.v.setVisibility(8);
            this.c.clearAnimation();
            this.c.setAlpha(1065353216);
        } catch (Exception) {
        }
        return;
    }

    public final void z()
    {
        this.u.startAnimation(this.R0);
        this.u.setVisibility(8);
        this.w.clearFocus();
        if (this.M != null) {
            android.widget.ImageView v0_1 = this.B;
            if ((v0_1 != null) && (v0_1.isControlsShown())) {
                this.M.setVisibility(0);
            }
        }
        return;
    }
}
