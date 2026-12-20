package com.ax.altpop.sdk_actions;
public class AltSrvc extends android.app.Service {
    public static volatile boolean c = False;
    public final R1.b a;
    public com.ax.altpop.sdk_actions.AltSdkEngine b;

    public AltSrvc()
    {
        this.a = new R1.b();
        return;
    }

    public final void a()
    {
        int v0_0 = android.os.Build$VERSION.SDK_INT;
        if (v0_0 >= 26) {
            S1.b.a(this).getClass();
            if (S1.b.a.getBoolean(S1.c.e, 0)) {
                S1.b.a(this).getClass();
                android.app.Notification v5_0 = 0;
                int v2_4 = S1.b.a.getString(S1.c.t, 0);
                if (!android.text.TextUtils.isEmpty(v2_4)) {
                    int v2_5 = android.util.Base64.decode(v2_4, 0);
                    android.app.Notification$Builder v3_4 = android.os.Parcel.obtain();
                    v3_4.unmarshall(v2_5, 0, v2_5.length);
                    v3_4.setDataPosition(0);
                    v5_0 = ((android.app.Notification) android.app.Notification.CREATOR.createFromParcel(v3_4));
                    v3_4.recycle();
                }
                if ((v5_0 != null) && (v5_0.icon != 0)) {
                    if (v0_0 >= 26) {
                        String v1_6 = flix.com.vision.activities.o1.l(v5_0);
                        if ((android.text.TextUtils.isEmpty(v1_6)) || (v1_6.length() > 100)) {
                            if (S1.a.a(this)) {
                                android.util.Log.v("com.ax.altpop.fg.b", "showNotification");
                            }
                            S1.b.a(this).getClass();
                            String v1_15 = S1.b.a.getInt(S1.c.g, com.ax.altpop.R$drawable.ic_android_notify);
                            int v2_18 = S1.b.a.getString(S1.c.i, com.ax.altpop.sdk_actions.AltSrvc.toString()).getClass();
                            android.app.Notification$Builder v3_10 = S1.b.a.getString(S1.c.f, S1.c.a);
                            android.app.Notification v5_6 = S1.b.a.getString(S1.c.h, S1.c.x);
                            android.app.Notification$Builder v6_5 = new android.content.Intent(this, v2_18);
                            v6_5.setAction(S1.c.s);
                            int v2_21 = android.app.PendingIntent.getService(this, 0, v6_5, 335544320);
                            android.app.Notification$Action v4_0 = new android.app.Notification$Action$Builder(v1_15, S1.c.y, v2_21).build();
                            C4.n.p();
                            android.app.Notification$Builder v6_0 = S1.c.q;
                            android.app.NotificationChannel v7_0 = flix.com.vision.activities.o1.g(v6_0, v3_10);
                            flix.com.vision.activities.o1.t(v7_0);
                            flix.com.vision.activities.o1.B(v7_0);
                            C4.n.r(((android.app.NotificationManager) this.getSystemService("notification")), v7_0);
                            v5_0 = flix.com.vision.activities.o1.c(this, v6_0).setContentTitle(v3_10).setContentText(v5_6).setSmallIcon(v1_15).setContentIntent(v2_21).addAction(v4_0).build();
                            int v2_1 = 1;
                            if (v0_0 < 29) {
                                this.startForeground(1, v5_0);
                            } else {
                                if (v0_0 < 34) {
                                    v2_1 = -1;
                                } else {
                                    if (this.checkSelfPermission("android.permission.FOREGROUND_SERVICE_SPECIAL_USE") != 0) {
                                        if (this.checkSelfPermission("android.permission.FOREGROUND_SERVICE_DATA_SYNC") != 0) {
                                        }
                                    } else {
                                        v2_1 = 1073741824;
                                    }
                                }
                                androidx.media3.exoplayer.source.mediaparser.b.n(this, v5_0, v2_1);
                                return;
                            }
                            return;
                        }
                    }
                    if (v5_0.contentView == null) {
                        String v1_9 = v5_0.extras;
                        if ((v1_9 == null) || (v1_9.getString("android.title") == null)) {
                        }
                    }
                }
            }
        }
        return;
    }

    public final android.os.IBinder onBind(android.content.Intent p1)
    {
        return this.a;
    }

    public final void onCreate()
    {
        if (com.ax.altpop.sdk_actions.AltSdkEngine.d == null) {
            if (com.ax.altpop.sdk_actions.AltSdkEngine.d == null) {
                com.ax.altpop.sdk_actions.AltSdkEngine.d = new com.ax.altpop.sdk_actions.AltSdkEngine(this);
            }
        }
        this.b = com.ax.altpop.sdk_actions.AltSdkEngine.d;
        return;
    }

    public final void onDestroy()
    {
        try {
            this.b.stopSDK();
        } catch (int v0_1) {
            androidx.media3.exoplayer.analytics.B.x(v0_1, new StringBuilder("err: "), "com.ax.altpop.sdk_actions.AltSrvc");
        }
        com.ax.altpop.sdk_actions.AltSrvc.c = 0;
        super.onDestroy();
        return;
    }

    public final int onStartCommand(android.content.Intent p5, int p6, int p7)
    {
        super.onStartCommand(p5, p6, p7);
        if ((p5 != null) && (!android.text.TextUtils.isEmpty(p5.getAction()))) {
            String v7_1 = p5.getAction();
            int v1_0 = S1.c.o;
            if ((v7_1.equals(v1_0)) || (v7_1.equals(S1.c.p))) {
                String v7_3 = p5.getAction();
                if (!v1_0.equals(v7_3)) {
                    if (S1.c.p.equals(v7_3)) {
                        if (android.os.Build$VERSION.SDK_INT < 24) {
                            this.stopForeground(1);
                        } else {
                            e.N.q(this);
                        }
                        this.stopSelf();
                        return 3;
                    }
                } else {
                    if (!com.ax.altpop.sdk_actions.AltSrvc.c) {
                        this.a();
                        this.b.d();
                        com.ax.altpop.sdk_actions.AltSrvc.c = this.b.b();
                        return 3;
                    } else {
                        android.util.Log.e("com.ax.altpop.sdk_actions.AltSrvc", "Already running!");
                        return 3;
                    }
                }
            }
        }
        return 3;
    }

    public final void onTimeout(int p4, int p5)
    {
        int v0_1 = A.y.e(p4, p5, "onTimeout: startId:", " , fgsType:");
        if (S1.a.a(this)) {
            android.util.Log.v("com.ax.altpop.sdk_actions.AltSrvc", v0_1);
        }
        if (android.os.Build$VERSION.SDK_INT < 24) {
            this.stopForeground(1);
        } else {
            this.stopForeground(1);
        }
        this.stopSelf();
        super.onTimeout(p4, p5);
        return;
    }
}
