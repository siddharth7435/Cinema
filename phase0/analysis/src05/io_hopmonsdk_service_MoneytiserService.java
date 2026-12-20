package io.hopmonsdk.service;
public class MoneytiserService extends android.app.Service {
    public static final synthetic int e;
    public m5.b a;
    public p5.b b;
    public final p5.d c;
    public final android.os.Handler d;

    public MoneytiserService()
    {
        this.c = new p5.d(this);
        this.d = new android.os.Handler(android.os.Looper.getMainLooper());
        return;
    }

    public final android.app.Notification a()
    {
        android.app.Notification v0_9 = ((android.app.NotificationManager) this.getSystemService(android.app.NotificationManager));
        if ((v0_9 != null) && (flix.com.vision.activities.o1.e(v0_9) == null)) {
            C4.n.r(v0_9, flix.com.vision.activities.o1.d());
        }
        return new A.D(this, "hopmn_service_chan_fallback").setContentTitle("Background service is running").setSmallIcon(17301628).setOngoing(1).setPriority(-1).build();
    }

    public final boolean b()
    {
        if (android.os.Build$VERSION.SDK_INT >= 26) {
            try {
                Object[] v3_4 = new Object[0];
                s5.b.d("MoneytiserService", "foreground Service - create notification", v3_4);
                this.d();
                return 1;
            } catch (String v2_0) {
                Object[] v3_0 = new Object[1];
                v3_0[0] = v2_0.getMessage();
                s5.b.e("MoneytiserService", "showNotification failed, using fallback: %s", v3_0);
                try {
                    this.e(this.a());
                    Object[] v3_1 = new Object[0];
                    s5.b.w("MoneytiserService", "entered foreground with fallback notification", v3_1);
                } catch (String v2_6) {
                    Object[] v3_2 = new Object[1];
                    v3_2[0] = v2_6.getMessage();
                    s5.b.e("MoneytiserService", "startForeground failed entirely: %s", v3_2);
                    return 0;
                }
            }
        }
        return 1;
    }

    public final void c(int p12, String p13)
    {
        try {
            io.hopmonsdk.Hopmn v5 = io.hopmonsdk.Hopmn.getInstance(this);
            Integer v6_2 = v5.getPublisher();
            Integer v7_0 = v5.getCategory();
            Object[] v8_0 = v5.getDomain();
            String v9_1 = String.valueOf(v5.isForegroundRunning());
            StringBuilder v10_1 = new StringBuilder("/?domain=");
            v10_1.append(v8_0);
            v10_1.append("&uid=");
            v10_1.append(p13);
            v10_1.append("&pub=");
            v10_1.append(v6_2);
            v10_1.append("&foreground=");
            v10_1.append(v9_1);
            v10_1.append("&ver=15.0.17&regcc=1&cid=");
            v10_1.append(v7_0);
            String v3_1 = v10_1.toString();
            Integer v6_1 = Integer.valueOf((p12 + 1));
            Integer v7_2 = Integer.valueOf(6);
            Object[] v8_2 = new Object[3];
            v8_2[0] = v6_1;
            v8_2[1] = v7_2;
            v8_2[2] = v3_1;
            s5.b.d("MoneytiserService", "Seed-mode registration attempt %d/%d, path: %s", v8_2);
            v5.getSeedDiscovery().executePost(v3_1, new p5.c(this, p13, v5, p12));
            return;
        } catch (Exception v12_1) {
            Object[] v13_1 = new Object[0];
            s5.b.e("MoneytiserService", "registerWithSeedMode exception: ", v12_1, v13_1);
            return;
        }
    }

    public final void d()
    {
        android.app.Notification v0_0 = k5.a.getInstance(this);
        Object[] v1_1 = v0_0.get("APPNAME", "Hopmn");
        String v2_7 = v0_0.get("MESSAGE", "Background service is running");
        String v3_2 = ((android.app.NotificationManager) this.getSystemService(android.app.NotificationManager));
        if (flix.com.vision.activities.o1.z(v3_2) == null) {
            String v4_1 = flix.com.vision.activities.o1.f(v1_1);
            com.fasterxml.jackson.databind.ext.a.u(v4_1);
            flix.com.vision.activities.o1.C(v4_1);
            flix.com.vision.activities.o1.D(v4_1);
            C4.n.r(v3_2, v4_1);
        }
        String v3_4;
        String v4_3 = v0_0.get("ICON_NAME", 0);
        try {
            if (v4_3 == null) {
                android.app.Notification v0_1 = v0_0.getInt("ICON", io.hopmon.R$drawable.ic_android_notify);
                this.getResources().getResourceName(v0_1);
                v3_4 = v0_1;
            } else {
                String v4_4 = this.getResources().getIdentifier(v4_3, "drawable", this.getPackageName());
                if (v4_4 == null) {
                } else {
                    v3_4 = v4_4;
                }
            }
        } catch (android.content.res.Resources$NotFoundException) {
        }
        android.app.Notification v0_5 = android.app.PendingIntent.getService(this, 0, new android.content.Intent(this, io.hopmonsdk.service.MoneytiserService).setAction("ACTION_NOTIFY_CLICKED"), 335544320);
        Object[] v1_7 = new A.D(this, "hopmn_service_chan").setContentTitle(v1_1).setContentText(v2_7).setSmallIcon(v3_4).setContentIntent(v0_5).setOngoing(1).setPriority(-1);
        v1_7.addAction(new A.A(17301560, "Close", v0_5));
        android.app.Notification v0_6 = v1_7.build();
        Object[] v1_8 = new Object[0];
        s5.b.d("MoneytiserService", "foreground Service - REGULAR FOREGROUND", v1_8);
        this.e(v0_6);
        return;
    }

    public final void e(android.app.Notification p6)
    {
        String v1_0 = android.os.Build$VERSION.SDK_INT;
        if (v1_0 < 34) {
            if (v1_0 < 29) {
                this.startForeground(1, p6);
                return;
            } else {
                try {
                    androidx.media3.exoplayer.source.mediaparser.b.z(this, p6);
                    return;
                } catch (String v1_1) {
                    Object[] v2_0 = new Object[1];
                    v2_0[0] = v1_1.getMessage();
                    s5.b.w("MoneytiserService", "typed startForeground(DATA_SYNC) refused, retrying untyped: %s", v2_0);
                }
            }
        } else {
            try {
                androidx.media3.exoplayer.source.mediaparser.b.o(this, p6);
                return;
            } catch (String v1_3) {
                Object[] v2_2 = new Object[1];
                v2_2[0] = v1_3.getMessage();
                s5.b.w("MoneytiserService", "typed startForeground(SPECIAL_USE) refused, retrying untyped: %s", v2_2);
            }
        }
        this.startForeground(1, p6);
        return;
    }

    public long getProxyUpTime(java.util.concurrent.TimeUnit p3)
    {
        long v0_0 = this.a;
        if (v0_0 == 0) {
            return 0;
        } else {
            return v0_0.getUpTime(p3);
        }
    }

    public boolean isRunning()
    {
        int v0_0 = this.a;
        if ((v0_0 == 0) || (!v0_0.isRunning())) {
            return 0;
        } else {
            return 1;
        }
    }

    public android.os.IBinder onBind(android.content.Intent p1)
    {
        return this.c;
    }

    public void onCreate()
    {
        this.b();
        String v1_5 = ((android.os.PowerManager) this.getSystemService("power"));
        try {
            Object[] v3_5 = io.hopmonsdk.Hopmn.getInstance(this);
        } catch (String v1_0) {
            Object[] v2_0 = new Object[0];
            s5.b.e("MoneytiserService", "Failed to getInstance on MoneytiserService onCreate: ", v1_0, v2_0);
            return;
        }
        if (v3_5 == null) {
            return;
        } else {
            this.b = v3_5.getHttpManager();
            this.a = new m5.b(this, v1_5.newWakeLock(1, "MoneytiserService"));
            Object[] v3_4 = new Object[0];
            s5.b.d("MoneytiserService", "Service was created", v3_4);
            return;
        }
    }

    public void onDestroy()
    {
        super.onDestroy();
        Object[] v0_0 = this.b;
        if (v0_0 != null) {
            v0_0.stop();
        }
        Object[] v0_1 = this.a;
        if (v0_1 != null) {
            v0_1.shutdown();
        }
        Object[] v0_3 = new Object[0];
        s5.b.w("MoneytiserService", "Service was stopped", v0_3);
        return;
    }

    public void onLowMemory()
    {
        super.onLowMemory();
        Object[] v0_1 = new Object[0];
        s5.b.d("MoneytiserService", "Detected low memory", v0_1);
        return;
    }

    public int onStartCommand(android.content.Intent p10, int p11, int p12)
    {
        Boolean v2_0 = new Object[0];
        s5.b.d("MoneytiserService", "onStartCommand called", v2_0);
        super.onStartCommand(p10, p11, p12);
        if (this.b()) {
            m5.b v10_2 = io.hopmonsdk.Hopmn.getInstance(this);
            if (v10_2 != null) {
                if (this.a == null) {
                    this.a = new m5.b(this, ((android.os.PowerManager) this.getSystemService("power")).newWakeLock(1, "MoneytiserService"));
                }
                m5.b v10_3 = v10_2.getDataStore();
                String v12_9 = v10_3.get(this.getString(io.hopmon.R$string.hopmon_uid_key));
                Boolean v2_5 = v10_3.get(this.getString(io.hopmon.R$string.hopmon_country_key));
                try {
                    long v7_1 = this.getPackageManager().getPackageInfo(this.getPackageName(), 0).firstInstallTime;
                } catch (Exception) {
                    v7_1 = 0;
                }
                Object[] v5_3;
                Object[] v5_1 = v10_3.getLong("hopmon.registered_at", 0);
                String vtmp16 = v10_3.get("hopmon.registered_version");
                if (v7_1 <= v5_1) {
                    v5_3 = 0;
                } else {
                    v5_3 = 1;
                }
                m5.b v10_5 = "15.0.17".equals(vtmp16);
                Boolean v3_6 = (v10_5 ^ 1);
                if ((v12_9 != null) && ((v2_5 != null) && (v5_3 == null))) {
                    if (v10_5 != null) {
                        Object[] v11_1 = new Object[2];
                        v11_1[0] = v12_9;
                        v11_1[1] = v2_5;
                        s5.b.d("MoneytiserService", "Device already registered, uid=%s cc=%s", v11_1);
                        this.a.schedule(v12_9, v2_5);
                        return 1;
                    } else {
                    }
                }
                Boolean v2_6 = Boolean.valueOf(v5_3);
                Boolean v3_7 = Boolean.valueOf(v3_6);
                Object[] v5_5 = new Object[3];
                v5_5[0] = v12_9;
                v5_5[1] = v2_6;
                v5_5[2] = v3_7;
                s5.b.d("MoneytiserService", "Registering device \u2014 uid=%s freshInstall=%s versionChanged=%s", v5_5);
                this.c(0, java.util.UUID.randomUUID().toString());
                return 1;
            } else {
                String v12_10 = new Object[0];
                s5.b.e("MoneytiserService", "Hopmn instance is null, cannot start service logic - stopping", v12_10);
                this.stopSelf();
                return 2;
            }
        } else {
            m5.b v10_1 = new Object[0];
            s5.b.e("MoneytiserService", "could not enter foreground, stopping service", v10_1);
            this.stopSelf();
            return 2;
        }
    }

    public void onTaskRemoved(android.content.Intent p3)
    {
        super.onTaskRemoved(p3);
        Object[] v3_2 = new Object[0];
        s5.b.d("MoneytiserService", "Task removed", v3_2);
        return;
    }

    public void onTimeout(int p4)
    {
        int v1_1 = new Object[1];
        v1_1[0] = Integer.valueOf(p4);
        s5.b.w("MoneytiserService", "FGS onTimeout(startId=%d) \u2014 stopping to comply with platform limit", v1_1);
        try {
            if (android.os.Build$VERSION.SDK_INT < 24) {
                this.stopForeground(1);
            } else {
                e.N.r(this);
            }
        } catch (Exception) {
        }
        this.stopSelf();
        return;
    }

    public void onTimeout(int p3, int p4)
    {
        int v3_1 = Integer.valueOf(p3);
        int v4_3 = Integer.valueOf(p4);
        int v0_2 = new Object[2];
        v0_2[0] = v3_1;
        v0_2[1] = v4_3;
        s5.b.w("MoneytiserService", "FGS onTimeout(startId=%d, type=%d) \u2014 stopping to comply with Android 15 dataSync limit", v0_2);
        try {
            if (android.os.Build$VERSION.SDK_INT < 24) {
                this.stopForeground(1);
            } else {
                e.N.r(this);
            }
        } catch (Exception) {
        }
        this.stopSelf();
        return;
    }
}
