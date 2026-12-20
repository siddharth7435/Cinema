package o5;
public final class e {
    public static final String[] k;
    public final java.util.ArrayList a;
    public final String b;
    public final java.util.concurrent.ExecutorService c;
    public final android.os.Handler d;
    public final int e;
    public final String f;
    public final Object g;
    public final java.util.List h;
    public java.util.List i;
    public long j;

    static e()
    {
        o5.e.k = new String[] {"https://pubs.abnetworks.io/postconsent", "https://pubs.myrc.xyz/postconsent"});
        return;
    }

    public e(java.util.List p3, String p4)
    {
        this.c = java.util.concurrent.Executors.newSingleThreadExecutor();
        this.d = new android.os.Handler(android.os.Looper.getMainLooper());
        this.e = -1;
        this.f = "https://cloudflare-dns.com";
        this.g = new Object();
        java.util.ArrayList v0_3 = java.util.Collections.EMPTY_LIST;
        this.h = v0_3;
        this.i = v0_3;
        this.j = 0;
        this.a = new java.util.ArrayList(p3);
        this.b = p4;
        return;
    }

    public static String b(String p1)
    {
        try {
        } catch (Exception) {
        }
        return new java.net.URL(p1).getHost();
    }

    public static java.util.ArrayList c(String p9)
    {
        java.util.ArrayList v4_1 = new java.util.ArrayList();
        String v5_3 = o5.e.e(p9);
        v5_3.setConnectTimeout(10000);
        v5_3.setReadTimeout(10000);
        v5_3.setRequestMethod("GET");
        Integer v6_1 = v5_3.getResponseCode();
        if (v6_1 == 200) {
            Integer v6_3 = new java.io.BufferedReader(new java.io.InputStreamReader(v5_3.getInputStream()));
            while(true) {
                Object[] v7_3 = v6_3.readLine();
                if (v7_3 == null) {
                    break;
                }
                boolean v8_3;
                Object[] v7_5 = v7_3.trim();
                if (!android.text.TextUtils.isEmpty(v7_5)) {
                    v8_3 = v7_5.matches("^(\\d{1,3}\\.){3}\\d{1,3}$");
                } else {
                    v8_3 = 0;
                }
                if (v8_3) {
                    v4_1.add(v7_5);
                }
            }
            v6_3.close();
            v5_3.disconnect();
            Integer v6_5 = Integer.valueOf(v4_1.size());
            Object[] v7_4 = new Object[2];
            v7_4[0] = p9;
            v7_4[1] = v6_5;
            s5.b.d("SeedDiscovery", "Seed %s returned %d API IPs", v7_4);
            return v4_1;
        } else {
            Integer v6_6 = Integer.valueOf(v6_1);
            boolean v8_4 = new Object[2];
            v8_4[0] = p9;
            v8_4[1] = v6_6;
            s5.b.w("SeedDiscovery", "Seed %s returned HTTP %d", v8_4);
            v5_3.disconnect();
            return v4_1;
        }
    }

    public static java.net.HttpURLConnection e(String p6)
    {
        java.net.HttpURLConnection v6_2 = ((java.net.HttpURLConnection) new java.net.URL(p6).openConnection());
        if ((v6_2 instanceof javax.net.ssl.HttpsURLConnection)) {
            javax.net.ssl.HttpsURLConnection v1_4 = ((javax.net.ssl.HttpsURLConnection) v6_2);
            javax.net.ssl.TrustManager[] v3 = new javax.net.ssl.TrustManager[1];
            v3[0] = new o5.c();
            M4.d v2_3 = javax.net.ssl.SSLContext.getInstance("TLS");
            v2_3.init(0, v3, new java.security.SecureRandom());
            v1_4.setSSLSocketFactory(v2_3.getSocketFactory());
            v1_4.setHostnameVerifier(new M4.d(1));
        }
        return v6_2;
    }

    public final String a(String p4, String p5)
    {
        String v0_0 = this.e;
        if (v0_0 <= null) {
            return A.y.j("https://", p4, p5);
        } else {
            StringBuilder v1_1 = new StringBuilder("http://");
            v1_1.append(p4);
            v1_1.append(":");
            v1_1.append(v0_0);
            v1_1.append(p5);
            return v1_1.toString();
        }
    }

    public final java.util.List d()
    {
        String v3_4 = new java.util.ArrayList();
        int v4_7 = new java.util.ArrayList();
        java.util.ArrayList v5_3 = this.a.iterator();
        while (v5_3.hasNext()) {
            String v6_2 = ((String) v5_3.next());
            if (!v6_2.contains("://")) {
                String v7_4;
                if (!android.text.TextUtils.isEmpty(v6_2)) {
                    v7_4 = v6_2.matches("^(\\d{1,3}\\.){3}\\d{1,3}$");
                } else {
                    v7_4 = 0;
                }
                if (v7_4 == null) {
                    String v7_6 = new java.util.ArrayList();
                    org.json.JSONArray v8_1 = new StringBuilder();
                    v8_1.append(this.f);
                    v8_1.append("/dns-query?name=");
                    v8_1.append(v6_2);
                    v8_1.append("&type=A");
                    org.json.JSONArray v8_3 = o5.e.e(v8_1.toString());
                    v8_3.setRequestProperty("accept", "application/dns-json");
                    v8_3.setConnectTimeout(10000);
                    v8_3.setReadTimeout(10000);
                    v8_3.setRequestMethod("GET");
                    if (v8_3.getResponseCode() == 200) {
                        int v9_8 = new java.io.BufferedReader(new java.io.InputStreamReader(v8_3.getInputStream()));
                        String v10_5 = new StringBuilder();
                        while(true) {
                            boolean v11_1 = v9_8.readLine();
                            if (!v11_1) {
                                break;
                            }
                            v10_5.append(v11_1);
                        }
                        v9_8.close();
                        v8_3.disconnect();
                        org.json.JSONArray v8_5 = new org.json.JSONObject(v10_5.toString());
                        if (v8_5.optInt("Status", -1) == 0) {
                            org.json.JSONArray v8_6 = v8_5.optJSONArray("Answer");
                            if (v8_6 != null) {
                                int v9_13 = 0;
                                while (v9_13 < v8_6.length()) {
                                    String v10_8 = v8_6.getJSONObject(v9_13);
                                    if (v10_8.optInt("type", 0) == 1) {
                                        boolean v11_7;
                                        String v10_10 = v10_8.optString("data", "").trim();
                                        if (!android.text.TextUtils.isEmpty(v10_10)) {
                                            v11_7 = v10_10.matches("^(\\d{1,3}\\.){3}\\d{1,3}$");
                                        } else {
                                            v11_7 = 0;
                                        }
                                        if (v11_7) {
                                            v7_6.add(v10_10);
                                        }
                                    } else {
                                    }
                                    v9_13++;
                                }
                                org.json.JSONArray v8_10 = new Object[2];
                                v8_10[0] = v6_2;
                                v8_10[1] = v7_6;
                                s5.b.d("SeedDiscovery", "DoH %s -> %s", v8_10);
                                String v6_5 = v7_6.iterator();
                                while (v6_5.hasNext()) {
                                    String v7_10 = ((String) v6_5.next());
                                    v3_4.add(this.a(v7_10, "/v1/seeds"));
                                    v4_7.add(v7_10);
                                }
                            } else {
                            }
                        } else {
                        }
                    } else {
                        v8_3.disconnect();
                    }
                } else {
                    v3_4.add(this.a(v6_2, "/v1/seeds"));
                    v4_7.add(v6_2);
                    String v7_13 = new Object[1];
                    v7_13[0] = v6_2;
                    s5.b.d("SeedDiscovery", "Seed %s is a direct IP, skipping DoH", v7_13);
                }
            } else {
                String v7_14 = o5.e.b(v6_2);
                v3_4.add(v6_2);
                if (!android.text.TextUtils.isEmpty(v7_14)) {
                    v4_7.add(v7_14);
                }
                org.json.JSONArray v8_15 = new Object[2];
                v8_15[0] = v6_2;
                v8_15[1] = v7_14;
                s5.b.d("SeedDiscovery", "Seed entry is a full URL: %s (host=%s)", v8_15);
            }
        }
        java.util.ArrayList v5_1 = new java.util.ArrayList();
        if (!v3_4.isEmpty()) {
            new java.util.ArrayList(v4_7);
            String v3_1 = v3_4.iterator();
            while (v3_1.hasNext()) {
                int v4_2 = ((String) v3_1.next());
                String v6_8 = o5.e.c(v4_2);
                if (!v6_8.isEmpty()) {
                    o5.e.b(v4_2);
                    v5_1.addAll(v6_8);
                    break;
                }
            }
        } else {
            int v4_3 = new Object[1];
            v4_3[0] = this.a;
            s5.b.e("SeedDiscovery", "No seed endpoints available for %s", v4_3);
        }
        if ((v5_1.isEmpty()) && (!android.text.TextUtils.isEmpty(this.b))) {
            int v4_5 = new Object[1];
            v4_5[0] = this.b;
            s5.b.w("SeedDiscovery", "Seeds returned no API IPs; trying postconsent fallback for pub=%s", v4_5);
            int v4_6 = 0;
            while (v4_6 < 2) {
                String v6_11 = o5.e.k[v4_6];
                String v7_18 = A.y.r(v6_11, "?pub=");
                v7_18.append(this.b);
                v7_18.append("&key=9221346234fa4fb880caf324effcff004025a41a51d672a7");
                String v7_20 = o5.e.c(v7_18.toString());
                if (v7_20.isEmpty()) {
                    v4_6++;
                } else {
                    o5.e.b(v6_11);
                    v5_1.addAll(v7_20);
                    String v3_12 = o5.e.b(v6_11);
                    int v4_9 = Integer.valueOf(v7_20.size());
                    String v6_12 = this.b;
                    String v7_22 = new Object[3];
                    v7_22[0] = v3_12;
                    v7_22[1] = v4_9;
                    v7_22[2] = v6_12;
                    s5.b.i("SeedDiscovery", "FALLBACK USED: postconsent %s returned %d API IPs for pub=%s", v7_22);
                    break;
                }
            }
        }
        if (!v5_1.isEmpty()) {
            java.util.Collections.shuffle(v5_1);
            this.i = new java.util.ArrayList(v5_1);
            this.j = System.currentTimeMillis();
            String v0_1 = new Object[1];
            v0_1[0] = v5_1;
            s5.b.d("SeedDiscovery", "API IP cache refreshed: %s", v0_1);
            return new java.util.ArrayList(v5_1);
        } else {
            String v0_4 = new Object[0];
            s5.b.e("SeedDiscovery", "No API IPs from seeds or postconsent fallback", v0_4);
            return java.util.Collections.EMPTY_LIST;
        }
    }

    public void executeGet(String p3, o5.d p4)
    {
        this.c.execute(new o5.a(this, p3, 0, p4));
        return;
    }

    public void executePost(String p3, o5.d p4)
    {
        this.c.execute(new o5.a(this, p3, 1, p4));
        return;
    }

    public final String f(String p12, java.util.List p13, boolean p14)
    {
        java.util.Iterator v13_1 = p13.iterator();
        while (v13_1.hasNext()) {
            String v4_1 = ((String) v13_1.next());
            String v9;
            String v5_0 = this.a(v4_1, p12);
            Object[] v7_0 = "GET";
            if (!p14) {
                v9 = "GET";
            } else {
                v9 = "POST";
            }
            Object[] v10 = new Object[2];
            v10[0] = v9;
            v10[1] = v5_0;
            s5.b.d("SeedDiscovery", "%s %s", v10);
            String v5_1 = o5.e.e(v5_0);
            v5_1.setConnectTimeout(10000);
            v5_1.setReadTimeout(10000);
            if (p14) {
                v7_0 = "POST";
            }
            v5_1.setRequestMethod(v7_0);
            if (p14) {
                v5_1.setDoOutput(1);
                v5_1.getOutputStream().close();
            }
            String v6_3 = v5_1.getResponseCode();
            if (v6_3 < 500) {
                if (v6_3 == 200) {
                    String v6_5 = new java.io.BufferedReader(new java.io.InputStreamReader(v5_1.getInputStream()));
                    Object[] v7_6 = new StringBuilder();
                    while(true) {
                        String v8_2 = v6_5.readLine();
                        if (v8_2 == null) {
                            break;
                        }
                        v7_6.append(v8_2);
                    }
                    v6_5.close();
                    v5_1.disconnect();
                    String v5_3 = v7_6.toString().trim();
                    if (!v5_3.isEmpty()) {
                        Object[] v7_7 = new Object[1];
                        v7_7[0] = v4_1;
                        s5.b.d("SeedDiscovery", "Success from API IP %s", v7_7);
                        return v5_3;
                    } else {
                        String v6_8 = new Object[1];
                        v6_8[0] = v4_1;
                        s5.b.w("SeedDiscovery", "API IP %s returned empty body, trying next", v6_8);
                    }
                } else {
                    String v6_9 = Integer.valueOf(v6_3);
                    String v8_3 = new Object[2];
                    v8_3[0] = v4_1;
                    v8_3[1] = v6_9;
                    s5.b.w("SeedDiscovery", "API IP %s returned HTTP %d (no retry)", v8_3);
                    v5_1.disconnect();
                    break;
                }
            } else {
                String v6_10 = Integer.valueOf(v6_3);
                String v8_4 = new Object[2];
                v8_4[0] = v4_1;
                v8_4[1] = v6_10;
                s5.b.w("SeedDiscovery", "API IP %s returned HTTP %d, trying next", v8_4);
                v5_1.disconnect();
            }
        }
        return 0;
    }

    public java.util.List getCachedApiIps()
    {
        try {
            return new java.util.ArrayList(this.i);
        } catch (Throwable v1_2) {
            throw v1_2;
        }
    }

    public boolean isCacheFresh()
    {
        if ((this.i.isEmpty()) || ((System.currentTimeMillis() - this.j) >= 300000)) {
            int v1_2 = 0;
        } else {
            v1_2 = 1;
        }
        return v1_2;
    }
}
