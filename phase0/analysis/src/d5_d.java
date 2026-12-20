package d5;
public final class d extends flix.com.vision.processors.english.m {
    public final flix.com.vision.models.Movie a;

    public d(android.content.Context p1, flix.com.vision.models.Movie p2, U4.f p3)
    {
        this.a = p2;
        this.callBack = p3;
        new java.util.ArrayList();
        this.domain = "https://www.hindimoviestv.com/";
        return;
    }

    public void process()
    {
        java.util.concurrent.Executor v0_0 = this.a;
        String v1_0 = v0_0.getTitle().replace(",", "").replace("(", "").replace(")", "");
        if ((v1_0.toLowerCase().contains("birds of prey")) && (v0_0.year.equals("2020"))) {
            v1_0 = "Birds Of Prey";
        }
        v1_0.replace(" ", "+");
        Void[] v2_9 = new Void[0];
        new d5.c(this, A.y.n(new StringBuilder(), this.domain, "?s=", flix.com.vision.processors.english.m.removeSpecialCharsOld(v0_0.getTitle()).replace(" ", "+"))).executeOnExecutor(android.os.AsyncTask.THREAD_POOL_EXECUTOR, v2_9);
        return;
    }
}
