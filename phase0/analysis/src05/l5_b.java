package l5;
public final class b implements o5.d {
    public final synthetic java.util.concurrent.atomic.AtomicReference a;
    public final synthetic java.util.concurrent.CountDownLatch b;
    public final synthetic java.util.concurrent.atomic.AtomicReference c;

    public b(java.util.concurrent.atomic.AtomicReference p1, java.util.concurrent.CountDownLatch p2, java.util.concurrent.atomic.AtomicReference p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void onFailure(String p2)
    {
        this.c.set(p2);
        this.b.countDown();
        return;
    }

    public void onSuccess(String p2)
    {
        this.a.set(p2);
        this.b.countDown();
        return;
    }
}
