package j5;
public final class a implements android.content.ServiceConnection {
    public io.hopmonsdk.service.MoneytiserService a;
    public boolean b;

    public io.hopmonsdk.service.MoneytiserService getMoneytiserService()
    {
        return this.a;
    }

    public boolean isBound()
    {
        return this.b;
    }

    public void onServiceConnected(android.content.ComponentName p1, android.os.IBinder p2)
    {
        this.a = ((p5.d) p2).getService();
        this.b = 1;
        return;
    }

    public void onServiceDisconnected(android.content.ComponentName p1)
    {
        this.b = 0;
        return;
    }
}
