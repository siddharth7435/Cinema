package flix.com.vision.bvp.subtitle;
public class CaptionsView extends androidx.appcompat.widget.AppCompatTextView implements java.lang.Runnable {
    public static String w;
    public long m;
    public androidx.media3.exoplayer.ExoPlayer n;
    public java.util.TreeMap s;
    public flix.com.vision.bvp.subtitle.CaptionsView$CMime t;
    public android.net.Uri u;
    public String v;

    public CaptionsView(android.content.Context p1, android.util.AttributeSet p2)
    {
        super(p1, p2);
        super.m = 0;
        super.u = 0;
        super.v = 0;
        return;
    }

    public static long p(String p11)
    {
        String v11_3 = p11.split(":");
        long v0_4 = v11_3[2].split(",");
        return (((Long.parseLong(v0_4[0].trim()) * 1000) + ((Long.parseLong(v11_3[1].trim()) * 60000) + (Long.parseLong(v11_3[0].trim()) * 3600000))) + Long.parseLong(v0_4[1].trim()));
    }

    public static java.util.TreeMap parse(java.io.InputStream p1, flix.com.vision.bvp.subtitle.CaptionsView$CMime p2)
    {
        if (p2 != flix.com.vision.bvp.subtitle.CaptionsView$CMime.a) {
            if (p2 != flix.com.vision.bvp.subtitle.CaptionsView$CMime.b) {
                return flix.com.vision.bvp.subtitle.CaptionsView.parseSrt(p1);
            } else {
                return flix.com.vision.bvp.subtitle.CaptionsView.parseVtt(p1);
            }
        } else {
            return flix.com.vision.bvp.subtitle.CaptionsView.parseSrt(p1);
        }
    }

    public static java.util.TreeMap parseSrt(java.io.InputStream p24)
    {
        boolean v2_11;
        if (flix.com.vision.bvp.subtitle.CaptionsView.w != null) {
            v2_11 = new java.io.InputStreamReader(p24, flix.com.vision.bvp.subtitle.CaptionsView.w);
        } else {
            v2_11 = new java.io.InputStreamReader(p24);
        }
        int v1_1 = new java.io.LineNumberReader(v2_11);
        Long v0_3 = new java.util.TreeMap();
        boolean v2_1 = new StringBuilder();
        boolean v3_0 = flix.com.vision.bvp.subtitle.CaptionsView$TrackParseState.a;
        java.util.TreeMap v8_1 = v3_0;
        int v6 = 0;
        int v7 = 0;
        while(true) {
            String v9 = v1_1.readLine();
            if (v9 == null) {
                break;
            }
            boolean v21_0;
            int v23;
            java.util.TreeMap v8_6;
            boolean v3_5;
            java.util.TreeMap v22;
            java.io.LineNumberReader v17 = v1_1;
            v7++;
            java.util.TreeMap v20 = v0_3;
            Long v0_25 = flix.com.vision.bvp.subtitle.CaptionsView$TrackParseState.b;
            if (v8_1 != v3_0) {
                v22 = v0_25;
                v21_0 = v3_0;
                v23 = v8_1;
                v8_6 = v20;
                Long v0_17 = flix.com.vision.bvp.subtitle.CaptionsView$TrackParseState.c;
                v3_5 = v23;
                if (v3_5 == v22) {
                    String v4_2 = v9.split("-->");
                    if (v4_2.length != 2) {
                        String v4_4 = new StringBuilder("No time-code found at line: ");
                        v4_4.append(v7);
                        android.util.Log.w("SubtitleView", v4_4.toString());
                    } else {
                        v8_1 = v0_17;
                        v0_3 = v8_6;
                        v6 = new N4.c(flix.com.vision.bvp.subtitle.CaptionsView.p(v4_2[0]), flix.com.vision.bvp.subtitle.CaptionsView.p(v4_2[1]));
                        v1_1 = v17;
                        v3_0 = v21_0;
                    }
                }
                if (v3_5 != v0_17) {
                    v0_3 = v8_6;
                    v1_1 = v17;
                    v8_1 = v3_5;
                } else {
                    if (v9.isEmpty()) {
                        v0_3 = v8_6;
                        v1_1 = v17;
                        v3_0 = v21_0;
                        v8_1 = v3_0;
                    } else {
                        v2_1.append(v9);
                        v2_1.append("<br/>");
                    }
                }
            } else {
                if (!v9.isEmpty()) {
                    if (!v9.isEmpty()) {
                        v22 = v0_25;
                        v21_0 = v3_0;
                        boolean v3_3 = 0;
                        while (v3_3 < v9.length()) {
                            if (v3_3) {
                                v23 = v8_1;
                                if (Character.digit(v9.charAt(v3_3), 10) < 0) {
                                    if (v2_1.length() <= 0) {
                                        Long v0_15 = new StringBuilder("No cue number found at line: ");
                                        v0_15.append(v7);
                                        android.util.Log.w("SubtitleView", v0_15.toString());
                                    } else {
                                        v2_1.append(v9);
                                        v2_1.append("<br/>");
                                        v8_6 = v20;
                                        v3_5 = v23;
                                    }
                                }
                            } else {
                                v23 = v8_1;
                                if (v9.charAt(v3_3) != 45) {
                                } else {
                                    if (v9.length() == 1) {
                                    }
                                }
                            }
                            v3_3++;
                            v8_1 = v23;
                        }
                        if ((v6 == 0) || (v2_1.length() <= 0)) {
                            v0_3 = v20;
                            v1_1 = v17;
                            v3_0 = v21_0;
                            v8_1 = v22;
                        } else {
                            java.util.TreeMap v8_2;
                            Long v0_4 = v2_1.toString();
                            int v1_2 = v0_4.toLowerCase();
                            if ((!v1_2.contains("vip member")) && (!v1_2.contains("support us"))) {
                                Long v0_5;
                                boolean v3_2 = v6.a;
                                if ((v0_4.contains("OpenSubtitles")) || ((v0_4.contains("elsubtitle.com")) || ((v0_4.contains("addic7ed.")) || (v0_4.contains("FlixTor."))))) {
                                    v8_2 = v20;
                                    v0_5 = "Like the App? Join us on X and Discord <br/>at @FlixVisionApp to stay in the loop!";
                                } else {
                                    if (!v0_4.contains("db.link")) {
                                        v6.setText(v0_4.substring(0, (v0_4.length() - 5)));
                                        v8_2 = v20;
                                        v8_2.put(Long.valueOf(v3_2), v6);
                                        v2_1.setLength(0);
                                        v0_3 = v8_2;
                                        v1_1 = v17;
                                        v3_0 = v21_0;
                                        v8_1 = v22;
                                        v6 = 0;
                                    } else {
                                        v0_5 = "Like the App? Join us on X and Discord <br/>at @FlixVisionApp to stay in the loop!";
                                        v8_2 = v20;
                                    }
                                }
                                v6.setText(v0_5);
                                v8_2.put(Long.valueOf(v3_2), v6);
                            } else {
                                v8_2 = v20;
                            }
                        }
                    } else {
                        v22 = v0_25;
                        v21_0 = v3_0;
                        v23 = v8_1;
                    }
                } else {
                    v21_0 = v3_0;
                    v3_5 = v8_1;
                    v8_6 = v20;
                }
            }
        }
        java.util.TreeMap v8_7 = v0_3;
        if ((v6 != 0) && (v2_1.length() > 0)) {
            int v1_16 = v2_1.toString();
            boolean v2_3 = v1_16.toLowerCase();
            if ((!v2_3.contains("vip member")) && (!v2_3.contains("support us"))) {
                boolean v3_9 = v6.a;
                if ((!v1_16.contains("OpenSubtitles")) && ((!v1_16.contains("elsubtitle.com")) && ((!v1_16.contains("addic7ed.")) && ((!v1_16.contains("FlixTor.")) && (!v1_16.contains("db.link")))))) {
                    v6.setText(v1_16.substring(0, (v1_16.length() - 5)));
                    v8_7.put(Long.valueOf(v3_9), v6);
                    return v8_7;
                } else {
                    v6.setText("Like the App? Join us on X and Discord <br/>at @FlixVisionApp to stay in the loop!");
                    v8_7.put(Long.valueOf(v3_9), v6);
                }
            }
        }
        return v8_7;
    }

    public static java.util.TreeMap parseVtt(java.io.InputStream p11)
    {
        java.io.LineNumberReader v0_1 = new java.io.LineNumberReader(new java.io.InputStreamReader(p11, java.nio.charset.StandardCharsets.UTF_8));
        java.util.TreeMap v11_2 = new java.util.TreeMap();
        v0_1.readLine();
        v0_1.readLine();
        do {
            Long v1_1 = v0_1.readLine();
            if (v1_1 == null) {
                return v11_2;
            } else {
                String v3_0 = "";
                while(true) {
                    int v4_0 = v0_1.readLine();
                    if ((v4_0 == 0) || (v4_0.trim().equals(""))) {
                        break;
                    }
                    v3_0 = A.y.C(v3_0, v4_0, "<br/>");
                }
                String v10 = A.y.d(5, 0, v3_0);
                Long v1_2 = v1_1.split(" --> ");
            }
        } while(v1_2.length != 2);
        long v6 = flix.com.vision.bvp.subtitle.CaptionsView.q(v1_2[0]);
        v11_2.put(Long.valueOf(v6), new N4.c(v6, flix.com.vision.bvp.subtitle.CaptionsView.q(v1_2[1]), v10));
    }

    public static long q(String p15)
    {
        String v15_4 = p15.split(":");
        if (v15_4.length != 3) {
            long v0_2 = v15_4[1].split("\\.");
            return (((Long.parseLong(v0_2[0].trim()) * 1000) + (Long.parseLong(v15_4[0].trim()) * 60000)) + Long.parseLong(v0_2[1].trim()));
        } else {
            long v0_7 = v15_4[2].split("\\.");
            return (((Long.parseLong(v0_7[0].trim()) * 1000) + ((Long.parseLong(v15_4[1].trim()) * 60000) + (Long.parseLong(v15_4[0].trim()) * 3600000))) + Long.parseLong(v0_7[1].trim()));
        }
    }

    public void changeEncoding(String p4)
    {
        N4.f v0_0 = this.u;
        if ((v0_0 != null) || (this.v != null)) {
            flix.com.vision.bvp.subtitle.CaptionsView.w = p4;
            if (v0_0 == null) {
                NullPointerException v4_10 = this.v;
                if (v4_10 != null) {
                    this.s = this.n(v4_10);
                }
            } else {
                if (!M4.A.isRemotePath(v0_0)) {
                    this.s = this.n(this.u.toString());
                    return;
                } else {
                    try {
                        NullPointerException v4_6 = new java.net.URL(this.u.toString());
                        new N4.f(this.getContext(), new N4.a(this, v4_6)).execute(new String[] {v4_6.toString(), "subtitle.srt"}));
                        return;
                    } catch (NullPointerException v4_9) {
                        v4_9.printStackTrace();
                    } catch (NullPointerException v4_9) {
                    }
                }
            }
        }
        return;
    }

    public java.util.TreeMap getTrack()
    {
        return this.s;
    }

    public final java.util.TreeMap n(String p4)
    {
        java.io.IOException v0_0 = 0;
        try {
            int v1_1 = new java.io.FileInputStream(new java.io.File(p4));
            try {
                java.io.IOException v4_1 = flix.com.vision.bvp.subtitle.CaptionsView.parse(v1_1, this.t);
                try {
                    v1_1.close();
                    return v4_1;
                } catch (java.io.IOException v0_2) {
                    v0_2.printStackTrace();
                    return v4_1;
                }
            } catch (java.io.IOException v4_2) {
                v4_2.printStackTrace();
                if (v1_1 != 0) {
                    try {
                        v1_1.close();
                    } catch (java.io.IOException v4_4) {
                        v4_4.printStackTrace();
                    }
                }
                return 0;
            }
            v1_1.close();
            return v4_1;
        } catch (java.io.IOException v4_2) {
            v1_1 = 0;
        } catch (java.io.IOException v4_3) {
            if (v0_0 != null) {
                try {
                    v0_0.close();
                } catch (java.io.IOException v0_1) {
                    v0_1.printStackTrace();
                }
            }
            throw v4_3;
        } catch (java.io.IOException v4_3) {
            v0_0 = v1_1;
        }
    }

    public final String o(long p6)
    {
        long v6_1 = (p6 + this.m);
        java.util.Iterator v0_3 = this.s.entrySet().iterator();
        String v1_2 = "";
        while (v0_3.hasNext()) {
            java.util.Map$Entry v2_1 = ((java.util.Map$Entry) v0_3.next());
            if (v6_1 < ((Long) v2_1.getKey()).longValue()) {
                break;
            }
            if (v6_1 < ((N4.c) v2_1.getValue()).b) {
                v1_2 = ((N4.c) v2_1.getValue()).c;
            }
        }
        return v1_2;
    }

    public void onAttachedToWindow()
    {
        super.onAttachedToWindow();
        this.postDelayed(this, 300);
        this.setShadowLayer(1086324736, 1086324736, 1086324736, -16777216);
        return;
    }

    public void onDetachedFromWindow()
    {
        super.onDetachedFromWindow();
        this.removeCallbacks(this);
        return;
    }

    public void run()
    {
        android.text.Spanned v0_0 = this.n;
        if ((v0_0 != null) && (this.s != null)) {
            android.text.Spanned v0_1 = this.o(v0_0.getCurrentPosition());
            if ((v0_1 == null) || (v0_1.isEmpty())) {
                this.setText("");
            } else {
                String v2_3;
                if (!v0_1.toLowerCase().contains("{\\an8}")) {
                    v2_3 = 81;
                } else {
                    v0_1 = v0_1.replaceAll("(?i)\\{\\\\an8\\}", "");
                    v2_3 = 49;
                }
                if (this.getGravity() != v2_3) {
                    this.setGravity(v2_3);
                }
                if (v0_1.contains("{\\")) {
                    v0_1 = v0_1.replaceAll("\\{\\\\.*?\\}", "");
                }
                this.setText(android.text.Html.fromHtml(v0_1));
            }
        }
        this.postDelayed(this, 50);
        return;
    }

    public void setCaptionsSource(android.net.Uri p2, flix.com.vision.bvp.subtitle.CaptionsView$CMime p3, String p4)
    {
        this.u = 0;
        this.v = 0;
        this.t = p3;
        if (p2 != null) {
            this.u = p2;
            if (!M4.A.isRemotePath(p2)) {
                this.s = this.n(p2.toString());
            } else {
                try {
                    String[] v3_2 = new java.net.URL(p2.toString());
                    new N4.f(this.getContext(), new N4.a(this, v3_2)).execute(new String[] {v3_2.toString(), "subtitle.srt"}));
                } catch (NullPointerException v2_6) {
                    v2_6.printStackTrace();
                } catch (NullPointerException v2_6) {
                }
            }
            this.removeCallbacks(this);
            this.post(this);
            return;
        } else {
            this.s = new java.util.TreeMap();
            return;
        }
    }

    public void setCaptionsSource(String p1, flix.com.vision.bvp.subtitle.CaptionsView$CMime p2, String p3)
    {
        this.u = 0;
        this.v = 0;
        this.t = p2;
        if (p1 != null) {
            this.v = p1;
            this.s = this.n(p1);
            return;
        } else {
            this.s = new java.util.TreeMap();
            return;
        }
    }

    public void setCaptionsViewLoadListener(N4.b p1)
    {
        return;
    }

    public void setEncoding(String p1)
    {
        return;
    }

    public void setPlayer(androidx.media3.exoplayer.ExoPlayer p1)
    {
        this.n = p1;
        this.removeCallbacks(this);
        this.post(this);
        return;
    }
}
