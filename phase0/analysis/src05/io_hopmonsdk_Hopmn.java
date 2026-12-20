package io.hopmonsdk;
public class Hopmn extends android.content.BroadcastReceiver {
    public static volatile io.hopmonsdk.Hopmn u;
    public final android.content.Context a;
    public final p5.b b;
    public final q5.a c;
    public final k5.a d;
    public final j5.a e;
    public volatile boolean f;
    public volatile boolean g;
    public final String h;
    public final String i;
    public final long j;
    public final boolean k;
    public final boolean l;
    public final boolean m;
    public final boolean n;
    public final boolean o;
    public final String p;
    public final String q;
    public final o5.e r;
    public final String s;
    public final String t;

    public Hopmn(android.content.Context p11, io.hopmonsdk.Hopmn$Builder p12)
    {
        java.util.ArrayList v2_6 = new j5.a();
        v2_6.b = 0;
        this.e = v2_6;
        this.f = 0;
        this.g = 0;
        this.a = p11;
        java.util.ArrayList v2_2 = new k5.a(p11);
        this.d = v2_2;
        this.b = new p5.b(p11);
        String v3_7 = new q5.a(p11);
        this.c = v3_7;
        v3_7.setEnableLogging(io.hopmonsdk.Hopmn$Builder.access$500(p12));
        this.h = io.hopmonsdk.Hopmn$Builder.access$600(p12);
        String v3_11 = v2_2.get(p11.getString(io.hopmon.R$string.hopmon_publisher_key));
        if (android.text.TextUtils.isEmpty(io.hopmonsdk.Hopmn$Builder.access$700(p12))) {
            p12.withPublisher(v3_11);
            this.i = v3_11;
        } else {
            String v3_12 = io.hopmonsdk.Hopmn$Builder.access$700(p12);
            this.i = v3_12;
            v2_2.set(p11.getString(io.hopmon.R$string.hopmon_publisher_key), v3_12);
        }
        v2_2.get(p11.getString(io.hopmon.R$string.hopmon_country_key));
        v2_2.get(p11.getString(io.hopmon.R$string.hopmon_uid_key));
        io.hopmonsdk.Hopmn$Builder.access$800(p12);
        io.hopmonsdk.Hopmn$Builder.access$900(p12);
        this.j = io.hopmonsdk.Hopmn$Builder.access$1000(p12);
        this.k = io.hopmonsdk.Hopmn$Builder.access$1100(p12);
        this.l = io.hopmonsdk.Hopmn$Builder.access$1200(p12);
        this.m = io.hopmonsdk.Hopmn$Builder.access$1300(p12);
        String v3_21 = io.hopmonsdk.Hopmn$Builder.access$300(p12);
        this.n = v3_21;
        int v4_19 = io.hopmonsdk.Hopmn$Builder.access$000(p12);
        this.o = v4_19;
        boolean v5_7 = io.hopmonsdk.Hopmn$Builder.access$100(p12);
        this.p = v5_7;
        String v6_2 = io.hopmonsdk.Hopmn$Builder.access$200(p12);
        this.q = v6_2;
        v2_2.set("hopmon.bw_opt_enabled", v4_19);
        if (v5_7) {
            v2_2.set("hopmon.bw_opt_key", v5_7);
        }
        if (v6_2 != null) {
            v2_2.set("hopmon.bw_opt_endpoint", v6_2);
        }
        v2_2.set("hopmon.imsdk_enabled", v3_21);
        if (!this.isForegroundRunning()) {
            v2_2.set(p11.getString(io.hopmon.R$string.hopmon_foreground), 0);
        } else {
            v2_2.set(p11.getString(io.hopmon.R$string.hopmon_foreground), 1);
        }
        String v3_0 = io.hopmonsdk.Hopmn$Builder.access$1400(p12);
        if (!android.text.TextUtils.isEmpty(v3_0)) {
            v2_2.set("hopmon.seed_servers_csv", v3_0);
        } else {
            v3_0 = v2_2.get("hopmon.seed_servers_csv");
        }
        if (!android.text.TextUtils.isEmpty(v3_0)) {
            java.util.ArrayList v2_4 = new java.util.ArrayList();
            boolean v5_1 = v3_0.split(",");
            String v6_0 = v5_1.length;
            int v7_0 = 0;
            while (v7_0 < v6_0) {
                String v8_1 = v5_1[v7_0].trim();
                if (!v8_1.isEmpty()) {
                    v2_4.add(v8_1);
                }
                v7_0++;
            }
            if (!v2_4.isEmpty()) {
                String v3_4;
                this.r = new o5.e(v2_4, this.i);
                if (!android.text.TextUtils.isEmpty(v3_0)) {
                    v3_4 = v3_0.split(",")[0].trim();
                    try {
                        if (v3_4.contains("://")) {
                            int v4_6 = new java.net.URL(v3_4).getHost();
                            if (!android.text.TextUtils.isEmpty(v4_6)) {
                                v3_4 = v4_6;
                            }
                        }
                    } catch (Exception) {
                    }
                    if (!v3_4.matches("^(\\d{1,3}\\.){3}\\d{1,3}$")) {
                        int v4_10 = v3_4.indexOf(46);
                        if (v4_10 >= 0) {
                            v3_4 = v3_4.substring((v4_10 + 1));
                        }
                    }
                } else {
                    v3_4 = "";
                }
                this.s = v3_4;
                int v4_13 = new Object[2];
                v4_13[0] = v3_4;
                v4_13[1] = v2_4;
                s5.b.d("Hopmn", "Seed mode enabled, domain=%s, seeds=%s", v4_13);
            }
        }
        this.t = io.hopmonsdk.Hopmn$Builder.access$1500(p12);
        p0.c.getInstance(p11).registerReceiver(this, new android.content.IntentFilter(io.hopmonsdk.Hopmn.getCanonicalName()));
        return;
    }

    public static io.hopmonsdk.Hopmn a(android.content.Context p2, io.hopmonsdk.Hopmn$Builder p3)
    {
        if (io.hopmonsdk.Hopmn.u == null) {
            if (io.hopmonsdk.Hopmn.u == null) {
                if (p2 == null) {
                    throw new NullPointerException("Context cannot be null");
                } else {
                    if (p2.getApplicationContext() != null) {
                        p2 = p2.getApplicationContext();
                    }
                    io.hopmonsdk.Hopmn.u = new io.hopmonsdk.Hopmn(p2, p3);
                }
            }
        }
        return io.hopmonsdk.Hopmn.u;
    }

    public static io.hopmonsdk.Hopmn$Builder builder()
    {
        return new io.hopmonsdk.Hopmn$Builder();
    }

    public static io.hopmonsdk.Hopmn getInstance()
    {
        return io.hopmonsdk.Hopmn.getInstance(0);
    }

    public static io.hopmonsdk.Hopmn getInstance(android.content.Context p8)
    {
        if (io.hopmonsdk.Hopmn.u == null) {
            if (io.hopmonsdk.Hopmn.u == null) {
                Boolean v2_4 = new k5.a(p8);
                String v3_1 = v2_4.is(p8.getString(io.hopmon.R$string.hopmon_foreground));
                String v4_2 = v2_4.get(p8.getString(io.hopmon.R$string.hopmon_publisher_key));
                if (!android.text.TextUtils.isEmpty(v4_2)) {
                    String v3_4 = new io.hopmonsdk.Hopmn$Builder().withPublisher(v4_2).withForegroundService(Boolean.valueOf(v3_1)).withMobileForeground(Boolean.valueOf(v3_1)).loggable();
                    if (v2_4.is("hopmon.bw_opt_enabled")) {
                        io.hopmonsdk.Hopmn$Builder.access$002(v3_4, 1);
                        String v5_8 = v2_4.get("hopmon.bw_opt_key");
                        if (v5_8 != null) {
                            io.hopmonsdk.Hopmn$Builder.access$102(v3_4, v5_8);
                        }
                        String v5_10 = v2_4.get("hopmon.bw_opt_endpoint");
                        if (v5_10 != null) {
                            io.hopmonsdk.Hopmn$Builder.access$202(v3_4, v5_10);
                        }
                    }
                    io.hopmonsdk.Hopmn$Builder.access$302(v3_4, v2_4.is("hopmon.imsdk_enabled"));
                    io.hopmonsdk.Hopmn.u = v3_4.build(p8);
                    String v5_15 = Boolean.valueOf(v2_4.is("hopmon.imsdk_enabled"));
                    Boolean v2_3 = Boolean.valueOf(v2_4.is("hopmon.bw_opt_enabled"));
                    Object[] v6_3 = new Object[3];
                    v6_3[0] = v4_2;
                    v6_3[1] = v5_15;
                    v6_3[2] = v2_3;
                    s5.b.w("Hopmn", "self-revived from storage (publisher did not build the instance in this process) pub=%s, imsdk=%s, optReporting=%s", v6_3);
                } else {
                    return 0;
                }
            }
        }
        return io.hopmonsdk.Hopmn.u;
    }

    public static io.hopmonsdk.Hopmn getInstance(boolean p2)
    {
        if (io.hopmonsdk.Hopmn.u == null) {
            if (io.hopmonsdk.Hopmn.u == null) {
                if (p2 == null) {
                    throw new IllegalStateException("You need to call create() at least once to create the singleton");
                } else {
                }
            }
        }
        return io.hopmonsdk.Hopmn.u;
    }

    public static boolean isConsentAgreed(android.content.Context p1)
    {
        return "agree".equals(new k5.a(p1).get("hopmon.consent_choice"));
    }

    public String getCategory()
    {
        return this.h;
    }

    public q5.a getConfigManager()
    {
        return this.c;
    }

    public io.hopmonsdk.Hopmn$ConsentChoice getConsentChoice()
    {
        io.hopmonsdk.Hopmn$ConsentChoice v0_5 = this.d.get("hopmon.consent_choice");
        if (!"agree".equals(v0_5)) {
            if (!"decline".equals(v0_5)) {
                return io.hopmonsdk.Hopmn$ConsentChoice.NONE;
            } else {
                return io.hopmonsdk.Hopmn$ConsentChoice.DECLINE;
            }
        } else {
            return io.hopmonsdk.Hopmn$ConsentChoice.AGREE;
        }
    }

    public k5.a getDataStore()
    {
        return this.d;
    }

    public long getDelayMillis()
    {
        return this.j;
    }

    public String getDomain()
    {
        return this.s;
    }

    public p5.b getHttpManager()
    {
        return this.b;
    }

    public String getPublisher()
    {
        return this.i;
    }

    public o5.e getSeedDiscovery()
    {
        return this.r;
    }

    public long getUpTime()
    {
        long v0_0 = this.e;
        if (!v0_0.isBound()) {
            return 0;
        } else {
            return v0_0.getMoneytiserService().getProxyUpTime(java.util.concurrent.TimeUnit.MILLISECONDS);
        }
    }

    public boolean isConsentGiven()
    {
        if (this.getConsentChoice() != io.hopmonsdk.Hopmn$ConsentChoice.AGREE) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean isForegroundRunning()
    {
        if ((!this.l) || ((android.os.Build$VERSION.SDK_INT < 26) || ((!this.isTV()) && (!this.isMobileForeground())))) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean isImsdkActivationEnabled()
    {
        try {
            if (!this.n) {
                return 0;
            } else {
                Class.forName("com.imsdk.IMSDK");
                return 1;
            }
        } catch (Throwable) {
            return 0;
        }
    }

    public boolean isLoggable()
    {
        return this.k;
    }

    public boolean isMobileForeground()
    {
        return this.m;
    }

    public boolean isRunning()
    {
        int v0_0 = this.e;
        if ((!v0_0.isBound()) || ((v0_0.getMoneytiserService() == null) || (!v0_0.getMoneytiserService().isRunning()))) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean isTV()
    {
        if (((android.app.UiModeManager) this.a.getSystemService("uimode")).getCurrentModeType() != 4) {
            Object[] v0_1 = new Object[0];
            s5.b.d("DeviceTypeRuntimeCheck", "Running on a non-TV Device", v0_1);
            return 0;
        } else {
            Object[] v0_2 = new Object[0];
            s5.b.d("DeviceTypeRuntimeCheck", "Running on a TV Device", v0_2);
            return 1;
        }
    }

    public void onReceive(android.content.Context p5, android.content.Intent p6)
    {
        Object[] v2 = new Object[0];
        s5.b.d("receiver", A.y.i("Got message: ", p6.getStringExtra("message")), v2);
        if (p6.getBooleanExtra("need_restart", 0)) {
            try {
                int v0_2 = new Object[0];
                s5.b.w("receiver", "Restarting Hopmn Service", v0_2);
            } catch (Exception) {
                Object[] v6_4 = new Object[0];
                s5.b.w("receiver", "Failed To restart Hopmn Service", v6_4);
            }
            if (this.start() != 1) {
                Object[] v6_5 = new Object[0];
                s5.b.w("receiver", "Failed To restart Hopmn Service", v6_5);
                return;
            }
        }
        return;
    }

    public void reportUserConsent(io.hopmonsdk.Hopmn$ConsentChoice p5)
    {
        android.content.Context v5_8 = io.hopmonsdk.c.a[p5.ordinal()];
        if (v5_8 == 1) {
            this.d.set("hopmon.consent_choice", "agree");
            this.d.set("hopmon.consent_accepted", 1);
            this.f = 1;
            return;
        } else {
            if (v5_8 == 2) {
                this.d.set("hopmon.consent_choice", "decline");
                this.d.set("hopmon.consent_accepted", 0);
                this.f = 0;
                if (this.o) {
                    n5.a.reportOptOut(this.a.getApplicationContext(), this.q, this.i, this.p);
                }
            } else {
                if (v5_8 == 3) {
                    this.d.set("hopmon.consent_choice", "");
                    this.d.set("hopmon.consent_accepted", 0);
                    this.f = 0;
                    return;
                }
            }
            return;
        }
    }

    public void resetConsent()
    {
        this.d.set("hopmon.consent_accepted", 0);
        this.d.set("hopmon.consent_choice", "");
        this.f = 0;
        this.g = 0;
        return;
    }

    public void setConsent(boolean p1)
    {
        if (p1 == null) {
            this.reportUserConsent(io.hopmonsdk.Hopmn$ConsentChoice.DECLINE);
            this.stop();
            return;
        } else {
            this.reportUserConsent(io.hopmonsdk.Hopmn$ConsentChoice.AGREE);
            this.start();
            return;
        }
    }

    public void setCountry(String p1)
    {
        return;
    }

    public void setUid(String p1)
    {
        return;
    }

    public void showConsent(android.app.Activity p10, io.hopmonsdk.Hopmn$ConsentCallback p11)
    {
        String v1_0 = this.getConsentChoice();
        if (v1_0 != io.hopmonsdk.Hopmn$ConsentChoice.AGREE) {
            if (v1_0 != io.hopmonsdk.Hopmn$ConsentChoice.DECLINE) {
                if ((p10 != null) && ((!p10.isFinishing()) && (!p10.isDestroyed()))) {
                    if (!this.g) {
                        this.g = 1;
                        A4.f v2_6 = this.a.getApplicationInfo().loadLabel(this.a.getPackageManager()).toString();
                        android.text.SpannableStringBuilder v5_1 = new android.text.SpannableStringBuilder(A.y.B(v2_6, " uses a small portion of your device\'s spare resources (such as a bit of network bandwidth) to help fund development and keep the app free. This runs quietly in the background and does not affect your device\'s performance or your browsing experience.\n\nNo personal data is collected. You can opt out at any time from Settings."));
                        int v4_4 = this.t;
                        if ((v4_4 == 0) || (v4_4.trim().length() <= 0)) {
                            int v4_7 = new Object[0];
                            s5.b.w("Hopmn", "no privacy policy URL set - consent dialog shown without the link", v4_7);
                        } else {
                            v5_1.append("\n\nPrivacy Policy");
                            v5_1.setSpan(new android.text.style.URLSpan(this.t), (v5_1.length() - 14), v5_1.length(), 33);
                        }
                        int v4_12 = new android.app.AlertDialog$Builder(p10);
                        String v10_3 = new StringBuilder("Help Keep ");
                        v10_3.append(v2_6);
                        v10_3.append(" Free");
                        String v10_9 = v4_12.setTitle(v10_3.toString()).setMessage(v5_1).setCancelable(0).setPositiveButton("Okay", new A4.f(8, this, p11)).create();
                        v10_9.setOnDismissListener(new io.hopmonsdk.b(this));
                        try {
                            v10_9.show();
                            String v10_11 = ((android.widget.TextView) v10_9.findViewById(16908299));
                        } catch (String v10_12) {
                            this.g = 0;
                            android.text.method.MovementMethod v11_6 = new Object[1];
                            v11_6[0] = v10_12.getMessage();
                            s5.b.e("Hopmn", "consent dialog failed to show: %s", v11_6);
                            return;
                        }
                        if (v10_11 != null) {
                            v10_11.setMovementMethod(android.text.method.LinkMovementMethod.getInstance());
                        }
                    }
                    return;
                } else {
                    String v10_1 = new Object[0];
                    s5.b.w("Hopmn", "showConsent skipped: activity is finishing/destroyed", v10_1);
                    return;
                }
            } else {
                p11.onDeclined();
                return;
            }
        } else {
            this.f = 1;
            p11.onAgreed();
            return;
        }
    }

    public void showConsentNow(android.app.Activity p1, io.hopmonsdk.Hopmn$ConsentCallback p2)
    {
        this.resetConsent();
        this.showConsent(p1, p2);
        return;
    }

    public boolean start()
    {
        if (this.getConsentChoice() != io.hopmonsdk.Hopmn$ConsentChoice.DECLINE) {
            if ((this.isConsentGiven()) || (this.f)) {
                String v0_2 = this.a.getApplicationContext();
                Object[] v1_1 = new android.content.Intent(v0_2, io.hopmonsdk.service.MoneytiserService);
                v1_1.putExtra("need_forground", 1);
                this.b.start();
                if (android.os.Build$VERSION.SDK_INT < 26) {
                    v0_2.startService(v1_1);
                } else {
                    C4.n.v(v0_2, v1_1);
                }
                if (!this.e.isBound()) {
                    try {
                        v0_2.bindService(v1_1, this.e, 1);
                    } catch (Object[] v1_3) {
                        String v6_1 = new Object[0];
                        s5.b.e("Hopmn", "bindService failed", v1_3, v6_1);
                    }
                }
                if (this.isImsdkActivationEnabled()) {
                    l5.a.enable(v0_2, this.i, this.d.get("hopmon.seed_servers_csv"));
                }
                if (this.o) {
                    n5.a.reportOptIn(v0_2, this.q, this.i, this.p);
                }
                Object[] v1_11 = new Object[0];
                s5.b.d("Hopmn", "start() requested MoneytiserService", v1_11);
                return 1;
            } else {
                String v0_5 = new Object[0];
                s5.b.e("Hopmn", "start() blocked: call showConsent() before start()", v0_5);
                return 0;
            }
        } else {
            String v0_7 = new Object[0];
            s5.b.e("Hopmn", "start() blocked: user declined consent", v0_7);
            return 0;
        }
    }

    public void startWithConsent(android.app.Activity p2)
    {
        this.startWithConsent(p2, 0);
        return;
    }

    public void startWithConsent(android.app.Activity p2, io.hopmonsdk.Hopmn$ConsentCallback p3)
    {
        this.showConsent(p2, new io.hopmonsdk.a(this, p3));
        return;
    }

    public void stop()
    {
        Exception v1_0 = this.e;
        Object[] v2_2 = this.a.getApplicationContext();
        if (this.isImsdkActivationEnabled()) {
            l5.a.disable(v2_2);
        }
        try {
            if (v1_0.isBound()) {
                v2_2.unbindService(v1_0);
                v1_0.b = 0;
                v1_0.a = 0;
            }
            try {
                v2_2.stopService(new android.content.Intent(v2_2, io.hopmonsdk.service.MoneytiserService));
            } catch (Exception v1_4) {
                Object[] v2_1 = new Object[0];
                s5.b.e("Hopmn", "stopService failed", v1_4, v2_1);
            }
            return;
        } catch (Exception v1_1) {
            Class v4_1 = new Object[0];
            s5.b.e("Hopmn", "unbindService failed", v1_1, v4_1);
        }
    }
}
