package p5;
public final class b {
    public final android.content.Context a;
    public com.android.volley.RequestQueue b;

    public b(android.content.Context p5)
    {
        this.a = p5;
        com.android.volley.RequestQueue v5_1 = this.getRequestQueue();
        this.b = v5_1;
        A2.a v1_1 = new A2.a();
        new android.util.LruCache(20);
        new j2.o(v5_1, v1_1);
        return;
    }

    public com.android.volley.RequestQueue getRequestQueue()
    {
        if (this.b == null) {
            this.b = j2.v.newRequestQueue(this.a.getApplicationContext());
        }
        return this.b;
    }

    public void start()
    {
        com.android.volley.RequestQueue v0 = this.b;
        if (v0 != null) {
            v0.start();
        }
        return;
    }

    public void stop()
    {
        com.android.volley.RequestQueue v0_0 = this.b;
        if (v0_0 != null) {
            v0_0.cancelAll(new p5.a());
            this.b.stop();
        }
        return;
    }
}
