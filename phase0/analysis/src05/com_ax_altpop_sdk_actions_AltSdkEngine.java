package com.ax.altpop.sdk_actions;
public class AltSdkEngine {
    public static final Object c;
    public static volatile com.ax.altpop.sdk_actions.AltSdkEngine d;
    public final com.ax.altpop.sdk_actions.AltSrvc a;
    public java.util.Timer b;

    static AltSdkEngine()
    {
        com.ax.altpop.sdk_actions.AltSdkEngine.c = new Object();
        return;
    }

    public AltSdkEngine(com.ax.altpop.sdk_actions.AltSrvc p1)
    {
        this.a = p1;
        try {
            System.loadLibrary(S1.c.r);
        } catch (UnsatisfiedLinkError) {
        }
        return;
    }

    private native boolean getParamBool(String p0);

    private native long getParamLong(String p0);

    private native boolean setParam(String p0, double p1);

    private native boolean setParam(String p0, long p1);

    private native boolean setParam(String p0, String p1);

    private native boolean setParam(String p0, boolean p1);

    public final long a()
    {
        return this.getParamLong(x4.a.a(33));
    }

    public final boolean b()
    {
        return this.getParamBool(x4.a.a(36));
    }

    public final void c()
    {
        S1.b v0_1 = S1.b.a(this.a);
        v0_1.getClass();
        if (S1.b.a.getInt(S1.c.k, -1) > 0) {
            this.b = new java.util.Timer();
            this.b.schedule(new R1.a(this, v0_1), 60000, 60000);
            return;
        } else {
            return;
        }
    }

    public final void d()
    {
        try {
            int v0_4 = S1.b.a(this.a);
            android.content.SharedPreferences v1_10 = x4.a.a(29);
            v0_4.getClass();
            this.setParam(v1_10, S1.b.a.getString(S1.c.d, 0));
            this.setParam(x4.a.a(30), this.a.getFilesDir().toString());
            this.setParam(x4.a.a(31), S1.b.a.getBoolean(S1.c.c, 0));
            this.setParam(x4.a.a(32), S1.b.a.getBoolean(S1.c.e, 0));
            android.content.SharedPreferences v1_9 = this.a;
        } catch (Exception) {
            return;
        }
        if (this.setParam(x4.a.a(28), 1)) {
            if (S1.a.a(v1_9)) {
                android.util.Log.v("com.ax.altpop.sdk_actions.AltSdkEngine", "start");
            }
        } else {
            if (S1.a.a(v1_9)) {
                android.util.Log.v("com.ax.altpop.sdk_actions.AltSdkEngine", "param not valid");
            }
        }
        if ((com.ax.altpop.sdk_actions.AltSdkEngine.d == null) || (S1.b.a.getInt(S1.c.k, -1) <= 0)) {
            return;
        } else {
            this.c();
            return;
        }
    }

    public void stopSDK()
    {
        try {
            this.setParam(x4.a.a(28), 0);
            java.util.Timer v0_2 = this.b;
        } catch (Exception) {
            return;
        }
        if (v0_2 == null) {
            return;
        } else {
            v0_2.cancel();
            return;
        }
    }
}
