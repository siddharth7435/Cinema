package flix.com.vision.processors.english;
public final class B extends flix.com.vision.processors.english.m {
    public final flix.com.vision.models.Movie a;
    public final android.content.Context b;
    public android.webkit.WebView c;
    public boolean d;

    public B(android.content.Context p2, flix.com.vision.models.Movie p3, U4.f p4)
    {
        this.d = 0;
        this.b = p2;
        this.a = p3;
        this.callBack = p4;
        return;
    }

    public void process()
    {
        this.process(-1, -1);
        return;
    }

    public void process(int p4, int p5)
    {
        new android.os.Handler(android.os.Looper.getMainLooper()).post(new flix.com.vision.processors.english.r(this, p4, p5, 1));
        return;
    }
}
