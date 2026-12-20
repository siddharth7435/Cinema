package io.hopmonsdk.imsdk;
public class ImsdkQueryWorker extends androidx.work.Worker {
    public static boolean f = True;
    public static volatile o5.e j;

    public ImsdkQueryWorker(android.content.Context p1, androidx.work.WorkerParameters p2)
    {
        super(p1, p2);
        return;
    }

    public static o5.e a(String p6, String p7)
    {
        if (io.hopmonsdk.imsdk.ImsdkQueryWorker.j == null) {
            if (io.hopmonsdk.imsdk.ImsdkQueryWorker.j == null) {
                java.util.ArrayList v1_2 = new java.util.ArrayList();
                o5.e v6_5 = p6.split(",");
                int v2_0 = v6_5.length;
                int v3 = 0;
                while (v3 < v2_0) {
                    String v4_1 = v6_5[v3].trim();
                    if (!v4_1.isEmpty()) {
                        v1_2.add(v4_1);
                    }
                    v3++;
                }
                io.hopmonsdk.imsdk.ImsdkQueryWorker.j = new o5.e(v1_2, p7);
            }
        }
        return io.hopmonsdk.imsdk.ImsdkQueryWorker.j;
    }

    public D1.r doWork()
    {
        Object[] v1_5 = this.getApplicationContext();
        if (io.hopmonsdk.Hopmn.isConsentAgreed(v1_5)) {
            String v2_2 = this.getInputData().getString("PUBLISHER_ID");
            Object[] v6_2 = this.getInputData().getString("SEED_CSV");
            String v7_2 = android.provider.Settings$Secure.getString(v1_5.getContentResolver(), "android_id");
            if (v6_2 != null) {
                if (!v6_2.trim().isEmpty()) {
                    Object[] v6_3 = io.hopmonsdk.imsdk.ImsdkQueryWorker.a(v6_2, v2_2);
                    String v8_4 = new StringBuilder("/active.php?app=imsdk2&app2=appgain&pub=");
                    v8_4.append(v2_2);
                    v8_4.append("&deviceid=");
                    v8_4.append(v7_2);
                    v8_4.append("&ver=extpub");
                    D1.r v0_15 = v8_4.toString();
                    String v2_5 = new java.util.concurrent.CountDownLatch(1);
                    String v8_5 = 0;
                    String v7_4 = new java.util.concurrent.atomic.AtomicReference(0);
                    String v9_1 = new java.util.concurrent.atomic.AtomicReference(0);
                    v6_3.executeGet(v0_15, new l5.b(v7_4, v2_5, v9_1));
                    if (v2_5.await(90, java.util.concurrent.TimeUnit.SECONDS)) {
                        D1.r v0_19 = ((String) v7_4.get());
                        if (v0_19 != null) {
                            D1.r v0_20 = v0_19.trim();
                            String v2_6 = "btv";
                            if (v0_20.startsWith("{")) {
                                Object[] v6_7 = new org.json.JSONObject(v0_20);
                                String v7_6 = v6_7.optString("status", 0);
                                v8_5 = v6_7.optString("publisher", 0);
                                v0_20 = v7_6;
                            }
                            if (!"OK".equalsIgnoreCase(v0_20)) {
                                Object[] v1_6 = new Object[0];
                                s5.b.i("ImsdkQueryWorker", "active INACTIVE - stop imsdk", v1_6);
                                l5.a.stopImsdk();
                                io.hopmonsdk.imsdk.ImsdkQueryWorker.f = 1;
                            } else {
                                if (v8_5 != null) {
                                    if (!v8_5.trim().isEmpty()) {
                                        v2_6 = v8_5;
                                    } else {
                                    }
                                }
                                Object[] v6_9 = new Object[1];
                                v6_9[0] = v2_6;
                                s5.b.i("ImsdkQueryWorker", "active OK, publisher=%s", v6_9);
                                if (io.hopmonsdk.imsdk.ImsdkQueryWorker.f) {
                                    l5.a.startImsdk(v1_5, v2_6);
                                    io.hopmonsdk.imsdk.ImsdkQueryWorker.f = 0;
                                }
                            }
                            return D1.r.success();
                        } else {
                            String v2_1 = new Object[1];
                            v2_1[0] = v9_1.get();
                            s5.b.e("ImsdkQueryWorker", "active check failed: %s", v2_1);
                        }
                    } else {
                        Object[] v1_1 = new Object[0];
                        s5.b.e("ImsdkQueryWorker", "active check timed out", v1_1);
                    }
                    return D1.r.retry();
                } else {
                }
            }
            Object[] v1_3 = new Object[0];
            s5.b.e("ImsdkQueryWorker", "No seed CSV - cannot resolve API server", v1_3);
            return D1.r.failure();
        } else {
            D1.r v0_11 = new Object[0];
            s5.b.i("ImsdkQueryWorker", "Consent not granted - skip active check and stop imsdk", v0_11);
            l5.a.stopImsdk();
            io.hopmonsdk.imsdk.ImsdkQueryWorker.f = 1;
            return D1.r.success();
        }
    }
}
