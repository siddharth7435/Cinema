package Y4;
public final class c {
    public boolean a;
    public final java.util.ArrayList b;
    public final U4.f c;
    public U4.g d;
    public flix.com.vision.models.VideoSource e;
    public String f;

    public c(android.content.Context p1, U4.f p2)
    {
        this.c = p2;
        this.b = new java.util.ArrayList();
        return;
    }

    public void addLink(String p5, String p6, String p7)
    {
        if (this.d == null) {
            int v1_3;
            flix.com.vision.models.VideoSource v0_2 = new flix.com.vision.models.VideoSource();
            if (this.a) {
                v1_3 = " - [GOGOSTREAM] - [DIRECT]";
            } else {
                v1_3 = " - [FVSTREAM] - [DIRECT] - English";
            }
            v0_2.label = A.y.B(p6, v1_3);
            v0_2.source = "FVSTREAM";
            v0_2.streamable = 1;
            v0_2.quality = Integer.parseInt(p6.replace("p", "").trim());
            v0_2.isSplitted = 1;
            v0_2.streamUrl = p5;
            v0_2.referer = p7;
            if (p6 == null) {
                this.b.add(v0_2);
            } else {
                if (!p6.contains("1080")) {
                } else {
                    this.e = v0_2;
                    v0_2.quality = 1080;
                }
            }
            return;
        } else {
            this.addLinkHindiSplit(p5, p6, p7);
            return;
        }
    }

    public void addLinkHindiSplit(String p4, String p5, String p6)
    {
        flix.com.vision.models.VideoSource v0_1 = new flix.com.vision.models.VideoSource();
        v0_1.label = p5;
        v0_1.streamable = 1;
        v0_1.isHindi = 1;
        v0_1.referer = p6;
        v0_1.quality = Integer.parseInt(p5.replace("p", "").trim());
        v0_1.isHindiDirect = 1;
        v0_1.isSplitted = 1;
        v0_1.streamUrl = p4;
        if (p5 == null) {
            this.b.add(v0_1);
        } else {
            if (!p5.contains("1080")) {
            } else {
                this.e = v0_1;
            }
        }
        return;
    }

    public void process(flix.com.vision.models.VideoSource p3, String p4)
    {
        Void[] v1_1 = new Void[0];
        new Y4.b(this, p3.streamUrl).executeOnExecutor(android.os.AsyncTask.THREAD_POOL_EXECUTOR, v1_1);
        this.f = p4;
        return;
    }

    public void setHindiM3uSpliCallBack(U4.g p1)
    {
        this.d = p1;
        return;
    }
}
