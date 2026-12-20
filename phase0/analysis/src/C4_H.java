package C4;
public final class H implements java.lang.Runnable {
    public final synthetic flix.com.vision.activities.player.SimpleVideoPlayer a;

    public H(flix.com.vision.activities.player.SimpleVideoPlayer p1)
    {
        this.a = p1;
        return;
    }

    public void run()
    {
        android.os.Handler v0_0 = this.a;
        android.os.CountDownTimer v1_0 = v0_0.B;
        if ((v1_0 != null) && ((!v0_0.m0) && ((!v0_0.Y) && (!v0_0.Z)))) {
            android.os.CountDownTimer v1_1 = v1_0.getCurrentPosition();
            android.view.animation.Animation v3_2 = v0_0.B.getDuration();
            if (v3_2 > 0) {
                String v7_1 = v0_0.c1;
                if ((v7_1 == null) || (v7_1.start_ms <= 0)) {
                    long v10_3;
                    android.view.animation.Animation v3_9 = (v3_2 - v1_1);
                    String v7_6 = flix.com.vision.App.getInstance().s.getInt("pref_auto_play_minutes", 3);
                    if (v7_6 > null) {
                        v10_3 = (((long) v7_6) * 60000);
                    } else {
                        v10_3 = 0;
                    }
                    String v7_8 = A.y.q(v3_9, "Checking Manual Threshold. Remaining: ", " Target: ");
                    v7_8.append(v10_3);
                    android.util.Log.d("AutoPlay", v7_8.toString());
                    if (v10_3 <= 0) {
                        v10_3 = 180000;
                    }
                    if ((v3_9 > v10_3) || (v1_1 <= 180000)) {
                        v0_0.n0.postDelayed(this, 3000);
                        return;
                    } else {
                        android.util.Log.d("AutoPlay", "Manual Threshold Triggered!");
                    }
                } else {
                    android.widget.ProgressBar v5_10 = A.y.q(v1_1, "Checking IntroDB Outro. Current: ", " Target: ");
                    v5_10.append(v0_0.c1.start_ms);
                    android.util.Log.d("AutoPlay", v5_10.toString());
                    if ((v1_1 <= (v3_2 / 2)) || (((float) v1_1) < v0_0.c1.start_ms)) {
                        v0_0.n0.postDelayed(this, 3000);
                        return;
                    } else {
                        android.util.Log.d("AutoPlay", "IntroDB Triggered!");
                    }
                }
                android.os.CountDownTimer v1_34 = v0_0.J;
                if ((v1_34 == null) || ((!v1_34.isSeries()) || (v0_0.s0 >= v0_0.t0))) {
                    if ((flix.com.vision.App.getInstance().s.getBoolean("pref_show_suggested_content", 1)) && (!v0_0.Y)) {
                        v0_0.Y = 1;
                        if (v0_0.X.isEmpty()) {
                            v0_0.s();
                        }
                        v0_0.runOnUiThread(new C4.r(v0_0, 3));
                    }
                } else {
                    android.os.CountDownTimer v1_3 = v0_0.l0;
                    if (v1_3 != null) {
                        if (v1_3 != null) {
                            if (!v0_0.m0) {
                                if (!v0_0.c0) {
                                    android.os.CountDownTimer v1_6 = v0_0.S;
                                    if ((v1_6 != null) && (!v1_6.isEmpty())) {
                                        if ((v0_0.s0 < v1_6.size()) && (v0_0.s0 < v0_0.t0)) {
                                            android.widget.TextView v4_4 = new StringBuilder("SUCCESS: Triggering prompt for Episode index: ");
                                            v4_4.append(v0_0.s0);
                                            android.util.Log.d("AutoPlay", v4_4.toString());
                                            v0_0.m0 = 1;
                                            android.widget.TextView v2_3 = ((android.widget.TextView) v0_0.findViewById(flix.com.vision.R$id.next_episode_title));
                                            android.widget.TextView v4_8 = ((android.widget.TextView) v0_0.findViewById(flix.com.vision.R$id.next_episode_name));
                                            android.widget.ProgressBar v5_7 = ((android.widget.ProgressBar) v0_0.findViewById(flix.com.vision.R$id.next_episode_countdown_progress));
                                            try {
                                                android.os.CountDownTimer v1_8 = ((flix.com.vision.models.Episode) v1_6.get(v0_0.s0));
                                            } catch (Exception) {
                                                if (v4_8 == null) {
                                                    if (v0_0.Q.getVisibility() != 0) {
                                                        android.os.CountDownTimer v1_14 = v0_0.n;
                                                        if (v1_14 != null) {
                                                            v1_14.requestFocus();
                                                        }
                                                        v0_0.Q.setVisibility(0);
                                                        v0_0.Q.startAnimation(v0_0.A0);
                                                    }
                                                    android.os.CountDownTimer v1_17 = v0_0.W0;
                                                    if (v1_17 != null) {
                                                        v1_17.cancel();
                                                    }
                                                    v0_0.W0 = new C4.N(v0_0, v2_3, v5_7).start();
                                                } else {
                                                    v4_8.setText("Next Episode");
                                                }
                                            }
                                            if (v4_8 == null) {
                                            } else {
                                                StringBuilder v6_2 = new StringBuilder("S");
                                                v6_2.append(v0_0.r0);
                                                v6_2.append("E");
                                                v6_2.append(v1_8.number);
                                                v6_2.append(": ");
                                                v6_2.append(v1_8.title);
                                                v4_8.setText(v6_2.toString());
                                            }
                                        } else {
                                            android.os.CountDownTimer v1_22 = new StringBuilder("Abort: Reached end of season. Ep: ");
                                            v1_22.append(v0_0.s0);
                                            v1_22.append(" Count: ");
                                            v1_22.append(v0_0.t0);
                                            android.util.Log.d("AutoPlay", v1_22.toString());
                                        }
                                    } else {
                                        android.util.Log.d("AutoPlay", "Abort: Episodes list is null or empty");
                                    }
                                } else {
                                    android.util.Log.d("AutoPlay", "Abort: Already loading next link");
                                }
                            } else {
                                android.util.Log.d("AutoPlay", "Abort: Prompt already shown");
                            }
                        } else {
                            android.util.Log.d("AutoPlay", "Abort: Feature disabled in settings");
                        }
                    }
                }
            }
        }
        v0_0.n0.postDelayed(this, 3000);
        return;
    }
}
