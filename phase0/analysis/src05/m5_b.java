package m5;
public final class b implements java.lang.Runnable {
    public final android.content.Context a;
    public final q5.a b;
    public r5.a c;
    public final android.os.Handler d;
    public final android.os.PowerManager$WakeLock e;
    public int f;
    public String j;
    public String m;
    public boolean n;
    public boolean s;

    public b(android.content.Context p3, android.os.PowerManager$WakeLock p4)
    {
        this.d = new android.os.Handler();
        this.f = 0;
        this.n = 0;
        this.s = 0;
        try {
            io.hopmonsdk.Hopmn v1 = io.hopmonsdk.Hopmn.getInstance(p3);
            this.a = p3;
            this.e = p4;
            this.b = v1.getConfigManager();
            v1.getHttpManager();
            new java.util.ArrayList(10);
            return;
        } catch (String v3_3) {
            Object[] v4_3 = new Object[1];
            v4_3[0] = v3_3.getMessage();
            s5.b.e("ConfigSyncJob", "create ConfigSyncJob failed! Error = %s ", v4_3);
            return;
        }
    }

    public static void a(m5.b p8, String p9)
    {
        p8.f = (p8.f + 1);
        android.os.Handler v2_2 = p8.d;
        v2_2.removeCallbacks(p8);
        Long v3_2 = p8.f;
        if (v3_2 < 10) {
            long v6 = 2000;
            if (v3_2 > 1) {
                v6 = (2000 * ((long) v3_2));
            }
            Object[] v4_1 = new Object[2];
            v4_1[0] = Long.valueOf(v6);
            v4_1[1] = p9;
            s5.b.w("ConfigSyncJob", "Scheduling retry in %d ms due to %s", v4_1);
            v2_2.postDelayed(p8, v6);
            return;
        } else {
            Object[] v1_1 = new Object[1];
            v1_1[0] = p9;
            s5.b.w("ConfigSyncJob", "Retry limit reached after %s. Waiting 5 minutes.", v1_1);
            p8.f = 0;
            v2_2.postDelayed(p8, 300000);
            return;
        }
    }

    public final void b(io.hopmonsdk.Hopmn p9)
    {
        String v0_4;
        if (p9.getPublisher() != null) {
            v0_4 = p9.getPublisher();
        } else {
            v0_4 = "syncjobnullpub";
        }
        m5.a v1_5 = this.j;
        if (v1_5 == null) {
            v1_5 = "syncjobnulluid";
        }
        String v3_2;
        String v2_1 = String.valueOf(p9.isForegroundRunning());
        String v3_0 = this.m;
        if ((v3_0 != null) && (!v3_0.isEmpty())) {
            v3_2 = this.m;
        } else {
            v3_2 = "CC";
        }
        m5.a v1_0 = A.y.t("/?domain=", p9.getDomain(), "&uid=", v1_5, "&pub=");
        v1_0.append(v0_4);
        v1_0.append("&foreground=");
        v1_0.append(v2_1);
        v1_0.append("&ver=15.0.17&get=1&cc=");
        v1_0.append(v3_2);
        String v0_3 = v1_0.toString();
        m5.a v1_2 = new Object[1];
        v1_2[0] = v0_3;
        s5.b.d("ConfigSyncJob", "Seed-mode config sync, path: %s", v1_2);
        p9.getSeedDiscovery().executeGet(v0_3, new m5.a(this));
        return;
    }

    public long getUpTime(java.util.concurrent.TimeUnit p3)
    {
        long v0_0 = this.c;
        if (v0_0 == 0) {
            return 0;
        } else {
            return v0_0.getUpTime(p3);
        }
    }

    public boolean isRunning()
    {
        int v0_0 = this.c;
        if ((v0_0 == 0) || (!v0_0.isRunning())) {
            return 0;
        } else {
            return 1;
        }
    }

    public void run()
    {
        String v2_0 = this.s;
        if ((v2_0 == null) && (this.n)) {
            try {
                String v2_5 = io.hopmonsdk.Hopmn.getInstance(this.a);
                long v4_1 = (v2_5.getDelayMillis() - (android.os.SystemClock.elapsedRealtime() % 1000));
                this.d.postDelayed(this, v4_1);
                this.e.acquire(v4_1);
                this.b(v2_5);
                return;
            } catch (String v2_1) {
                Object[] v1_1 = new Object[1];
                v1_1[0] = v2_1.getMessage();
                s5.b.e("ConfigSyncJob", "run ConfigSyncJob failed! Error = %s ", v1_1);
                return;
            }
        } else {
            String v2_3 = String.valueOf(v2_0);
            long v4_3 = String.valueOf(this.n);
            Object[] v5_1 = new Object[2];
            v5_1[0] = v2_3;
            v5_1[1] = v4_3;
            s5.b.d("ConfigSyncJob", "ConfigSyncJob run ignored. shutdown=%s scheduled=%s", v5_1);
            return;
        }
    }

    public void schedule(String p2, String p3)
    {
        this.j = p2;
        this.m = p3;
        if (!this.s) {
            if (!this.n) {
                this.n = 1;
                Object[] v2_1 = this.d;
                v2_1.removeCallbacks(this);
                v2_1.post(this);
                Object[] v2_2 = new Object[0];
                s5.b.d("ConfigSyncJob", "Scheduled configuration synchronization job", v2_2);
                return;
            } else {
                Object[] v2_3 = new Object[0];
                s5.b.d("ConfigSyncJob", "ConfigSyncJob already scheduled - skipping duplicate schedule", v2_3);
                return;
            }
        } else {
            Object[] v2_5 = new Object[0];
            s5.b.w("ConfigSyncJob", "ConfigSyncJob is shutdown - ignoring schedule", v2_5);
            return;
        }
    }

    public void shutdown()
    {
        int v1_0 = new Object[0];
        s5.b.d("ConfigSyncJob", "Shutdown configuration synchronization job", v1_0);
        this.s = 1;
        this.n = 0;
        this.d.removeCallbacks(this);
        int v0_1 = this.e;
        if ((v0_1 != 0) && (v0_1.isHeld())) {
            v0_1.release();
        }
        if (this.c != null) {
            io.hopmonsdk.HopmnSrv.stop();
            this.c.cancel(1);
            this.c = 0;
        }
        return;
    }
}
