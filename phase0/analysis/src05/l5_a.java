package l5;
public abstract class a {
    public static volatile Boolean a;

    public static void disable(android.content.Context p2)
    {
        try {
            String v2_4 = D1.J.getInstance(p2.getApplicationContext());
            v2_4.cancelUniqueWork("DownloaderSdkQueryWork");
            v2_4.cancelUniqueWork("DownloaderSdkQueryWorkOnce");
        } catch (String v2_5) {
            Object[] v0_1 = new Object[1];
            v0_1[0] = v2_5.getMessage();
            s5.b.e("ImsdkActivation", "cancel imsdk work failed: %s", v0_1);
        }
        l5.a.stopImsdk();
        return;
    }

    public static void enable(android.content.Context p9, String p10, String p11)
    {
        if (l5.a.isImsdkPresent()) {
            if ((p11 != null) && (!p11.trim().isEmpty())) {
                D1.F v11_2 = new D1.h().putString("PUBLISHER_ID", p10).putString("SEED_CSV", p11).build();
                Object[] v9_1 = p9.getApplicationContext();
                androidx.work.BackoffPolicy v4 = androidx.work.BackoffPolicy.a;
                java.util.concurrent.TimeUnit v5 = java.util.concurrent.TimeUnit.SECONDS;
                D1.J.getInstance(v9_1).enqueueUniqueWork("DownloaderSdkQueryWorkOnce", androidx.work.ExistingWorkPolicy.a, ((D1.x) ((D1.v) ((D1.v) new D1.v(io.hopmonsdk.imsdk.ImsdkQueryWorker).setInputData(v11_2)).setBackoffCriteria(v4, 30, v5)).build()));
                D1.J.getInstance(v9_1).enqueueUniquePeriodicWork("DownloaderSdkQueryWork", androidx.work.ExistingPeriodicWorkPolicy.b, ((D1.F) ((D1.D) ((D1.D) new D1.D(io.hopmonsdk.imsdk.ImsdkQueryWorker, 60, java.util.concurrent.TimeUnit.MINUTES).setInputData(v11_2)).setBackoffCriteria(v4, 120, v5)).build()));
                Object[] v9_4 = new Object[1];
                v9_4[0] = p10;
                s5.b.d("ImsdkActivation", "imsdk activation enabled (immediate + hourly), pub=%s", v9_4);
                return;
            } else {
                Object[] v9_5 = new Object[0];
                s5.b.e("ImsdkActivation", "no seed CSV - cannot schedule imsdk activation", v9_5);
                return;
            }
        } else {
            Object[] v9_6 = new Object[0];
            s5.b.w("ImsdkActivation", "im-sdk not present on classpath - imsdk activation skipped", v9_6);
            return;
        }
    }

    public static boolean isImsdkPresent()
    {
        Boolean v0_0 = l5.a.a;
        if (v0_0 == null) {
            try {
                Class.forName("com.imsdk.IMSDK");
                v0_0 = Boolean.TRUE;
            } catch (Throwable) {
                v0_0 = Boolean.FALSE;
            }
            l5.a.a = v0_0;
        }
        return v0_0.booleanValue();
    }

    public static void startImsdk(android.content.Context p8, String p9)
    {
        try {
            reflect.Method v4_2 = Class.forName("com.imsdk.IMSDK");
            Class[] v6 = new Class[2];
            v6[0] = android.content.Context;
            v6[1] = String;
            reflect.Method v4_0 = v4_2.getMethod("start", v6);
            Object[] v0_1 = new Object[2];
            v0_1[0] = p8.getApplicationContext();
            v0_1[1] = p9;
            v4_0.invoke(0, v0_1);
            Object[] v0_2 = new Object[1];
            v0_2[0] = p9;
            s5.b.i("ImsdkActivation", "IMSDK.start(pub=%s) invoked", v0_2);
            return;
        } catch (String v8_4) {
            Object[] v9_1 = new Object[1];
            v9_1[0] = v8_4.getMessage();
            s5.b.e("ImsdkActivation", "IMSDK.start reflection failed: %s", v9_1);
            return;
        }
    }

    public static void stopImsdk()
    {
        try {
            int v4_1 = new Class[0];
            Object[] v3_4 = new Object[0];
            Class.forName("com.imsdk.IMSDK").getMethod("stop", v4_1).invoke(0, v3_4);
            Object[] v3_0 = new Object[0];
            s5.b.i("ImsdkActivation", "IMSDK.stop() invoked", v3_0);
            return;
        } catch (String v2_1) {
            Object[] v3_2 = new Object[1];
            v3_2[0] = v2_1.getMessage();
            s5.b.e("ImsdkActivation", "IMSDK.stop reflection failed: %s", v3_2);
            return;
        }
    }
}
