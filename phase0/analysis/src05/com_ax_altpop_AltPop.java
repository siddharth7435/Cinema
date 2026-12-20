package com.ax.altpop;
public class AltPop {
    public final b.c a;

    public AltPop(android.content.Context p2)
    {
        this.a = new b.c(p2);
        return;
    }

    public static com.ax.altpop.AltPop initialize(android.content.Context p6, com.ax.altpop.AltConfig p7)
    {
        if ((p6 == null) || (p7 == null)) {
            throw new IllegalArgumentException("Context and config cannot have null values");
        } else {
            com.ax.altpop.AltPop v0_1 = new com.ax.altpop.AltPop(p6);
            String v1_11 = S1.b.a(p6);
            if ((p7.getPublisher() == null) || (p7.getPublisher().equalsIgnoreCase(""))) {
                throw new IllegalArgumentException("The publisher cannot be null or empty");
            } else {
                if (p7.getDelay() < 0) {
                    throw new IllegalArgumentException("The delay cannot have a negative value");
                } else {
                    if (p7.getBWLimit() < 0) {
                        throw new IllegalArgumentException("The bandwidth cannot have a negative value");
                    } else {
                        if ((p7.getBWLimit() > 0) && (p7.getTimeOut() <= 0)) {
                            throw new IllegalArgumentException("Timeout has to have positive value");
                        } else {
                            int v3_1 = p7.getPublisher();
                            v1_11.getClass();
                            S1.b.a(S1.c.d, v3_1);
                            S1.b.a(S1.c.c, p7.getLoggable());
                            if ((!p7.getFg()) || (android.os.Build$VERSION.SDK_INT < 26)) {
                                S1.b.a(S1.c.e, p7.getFg());
                                S1.b.a(S1.c.u, p7.getOnBoot());
                            } else {
                                try {
                                    String v6_20 = p6.getPackageManager().getPackageInfo(p6.getPackageName(), 4096).requestedPermissions;
                                } catch (Exception) {
                                    android.util.Log.e("com.ax.altpop.AltPop", "FG Permission Not Found");
                                    S1.b.a(S1.c.e, 0);
                                    S1.b.a(S1.c.u, 0);
                                }
                                if (v6_20 != null) {
                                    int v4_1 = 0;
                                    while (v4_1 < v6_20.length) {
                                        if (!"android.permission.FOREGROUND_SERVICE".equals(v6_20[v4_1])) {
                                            v4_1++;
                                        }
                                    }
                                } else {
                                }
                            }
                            S1.b.a(S1.c.j, p7.getDelay());
                            String v6_1 = S1.c.k;
                            S1.b.a(v6_1, p7.getBWLimit());
                            String v1_1 = S1.c.n;
                            S1.b.a(v1_1, p7.getTimeOut());
                            S1.b.a(v6_1, p7.getBWLimit());
                            S1.b.a(v1_1, p7.getTimeOut());
                            S1.b.a(p7.getNotification());
                            S1.b.a(S1.c.g, p7.getIcon());
                            S1.b.a(S1.c.f, p7.getAppName());
                            S1.b.a(S1.c.h, p7.getNotificationMessage());
                            S1.b.a(S1.c.i, p7.getActivityClass());
                            return v0_1;
                        }
                    }
                }
            }
        }
    }

    public Boolean start()
    {
        return this.a.c();
    }

    public void stop()
    {
        android.content.Context v0_0 = this.a;
        if (S1.a.a(v0_0.a)) {
            android.util.Log.v("a.b", "stop");
        }
        if (v0_0.c == null) {
            if (com.ax.altpop.sdk_actions.AltSrvc.c) {
                int v1_5 = v0_0.a;
                androidx.lifecycle.f v3_2 = new android.content.Intent();
                v3_2.setClass(v0_0.a, com.ax.altpop.sdk_actions.AltSrvc);
                v3_2.setAction(S1.c.p);
                v1_5.startService(v3_2);
            }
        } else {
            if (S1.a.a(v0_0.a)) {
                android.util.Log.i("a.b", "cancelling delayed start");
            }
            v0_0.c.cancel(1);
        }
        int v1_6 = com.ax.altpop.fg.b.d;
        if (v1_6 != 0) {
            androidx.lifecycle.o v2_4 = com.ax.altpop.fg.b.e;
            if (v2_4 != null) {
                v1_6.removeCallbacks(v2_4);
            }
        }
        com.ax.altpop.fg.b.d = 0;
        com.ax.altpop.fg.b.e = 0;
        androidx.lifecycle.o v2_5 = com.ax.altpop.fg.b.a;
        if (v2_5 != null) {
            androidx.lifecycle.f v3_4 = com.ax.altpop.fg.b.b;
            if (v3_4 != null) {
                v2_5.removeObserver(v3_4);
                com.ax.altpop.fg.b.b = 0;
            }
        }
        com.ax.altpop.fg.b.c = 0;
        return;
    }
}
