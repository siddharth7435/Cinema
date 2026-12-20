package M4;
public final class m implements java.lang.Runnable {
    public final synthetic flix.com.vision.bvp.BetterVideoPlayer a;

    public m(flix.com.vision.bvp.BetterVideoPlayer p1)
    {
        this.a = p1;
        return;
    }

    public void run()
    {
        android.os.Handler v0_0 = this.a;
        if ((v0_0.L != null) && ((v0_0.H) && (v0_0.C != null))) {
            android.widget.ProgressBar v1_6 = v0_0.z;
            if (v1_6 != null) {
                android.widget.ProgressBar v1_1 = v1_6.getCurrentPosition();
                android.widget.ProgressBar v3_1 = v0_0.z.getDuration();
                if (v1_1 > v3_1) {
                    v1_1 = v3_1;
                }
                android.widget.TextView v5_1 = v0_0.p0;
                if ((v1_1 >= v5_1) || ((v5_1 - v1_1) >= 2000)) {
                    v0_0.p0 = v1_1;
                    v0_0.E.setText(O4.c.getDurationString(v1_1, 0));
                    if (!v0_0.W) {
                        v0_0.F.setText(O4.c.getDurationString((v3_1 - v1_1), 1));
                    } else {
                        v0_0.F.setText(O4.c.getDurationString(v3_1, 0));
                    }
                    android.widget.ProgressBar v1_3 = ((int) v1_1);
                    int v2 = ((int) v3_1);
                    v0_0.C.setProgress(v1_3);
                    v0_0.C.setMax(v2);
                    v0_0.D.setProgress(v1_3);
                    v0_0.D.setMax(v2);
                    android.os.Handler v0_1 = v0_0.L;
                    if (v0_1 != null) {
                        v0_1.postDelayed(this, 100);
                    }
                } else {
                    android.os.Handler v0_2 = v0_0.L;
                    if (v0_2 != null) {
                        v0_2.postDelayed(this, 100);
                        return;
                    }
                }
            }
        }
        return;
    }
}
