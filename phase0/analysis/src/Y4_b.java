package Y4;
public final class b extends android.os.AsyncTask {
    public final synthetic String a;
    public final synthetic Y4.c b;

    public b(Y4.c p1, String p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public bridge synthetic Object doInBackground(Object[] p1)
    {
        return this.doInBackground(((Void[]) p1));
    }

    public varargs String doInBackground(Void[] p5)
    {
        try {
            com.android.volley.RequestQueue v0_0 = this.a;
            flix.com.vision.App.getInstance().getRequestQueue().add(new Y4.a(this, v0_0, new X4.a(1, this, v0_0), new B4.t(11)));
        } catch (int v5_1) {
            v5_1.toString();
        }
        return 0;
    }

    public bridge synthetic void onPostExecute(Object p1)
    {
        this.onPostExecute(((String) p1));
        return;
    }

    public void onPostExecute(String p1)
    {
        super.onPostExecute(p1);
        return;
    }
}
