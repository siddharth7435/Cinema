package d5;
public final class f extends flix.com.vision.processors.english.m {
    public final flix.com.vision.models.Movie a;

    public f(android.content.Context p1, flix.com.vision.models.Movie p2, U4.f p3)
    {
        this.a = p2;
        this.callBack = p3;
        new java.util.ArrayList();
        this.domain = "https://ww9.watchmovierulz.ws/";
        return;
    }

    public void process()
    {
        this.domain = flix.com.vision.App.getInstance().s.getString("MovieRulzHindi_url", this.domain);
        java.util.concurrent.Executor v0_9 = this.a;
        String v1_3 = v0_9.getTitle().replace(",", "").replace("(", "").replace(")", "");
        if ((v1_3.toLowerCase().contains("birds of prey")) && (v0_9.year.equals("2020"))) {
            v1_3 = "Birds Of Prey";
        }
        v1_3.replace(" ", "+");
        java.util.concurrent.Executor v0_4 = flix.com.vision.processors.english.m.removeSpecialCharsOld(v0_9.getTitle()).replace(" ", "+");
        String v1_6 = new StringBuilder();
        v1_6.append(this.domain);
        v1_6.append("search_movies?s=");
        v1_6.append(v0_4.trim());
        Void[] v2_12 = new Void[0];
        new d5.e(this, v1_6.toString()).executeOnExecutor(android.os.AsyncTask.THREAD_POOL_EXECUTOR, v2_12);
        return;
    }
}
