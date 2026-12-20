package com.ax.altpop.fg;
public abstract class b {
    public static androidx.lifecycle.o a = None;
    public static androidx.lifecycle.f b = None;
    public static boolean c = False;
    public static android.os.Handler d;
    public static com.ax.altpop.fg.a e;

    public static synthetic void a(android.content.Context p2, android.content.Intent p3)
    {
        androidx.lifecycle.o v0_1 = androidx.lifecycle.J.get().getLifecycle();
        com.ax.altpop.fg.b.a = v0_1;
        com.ax.altpop.fg.AppForegroundObserver$1 v1_1 = new com.ax.altpop.fg.AppForegroundObserver$1(p2, p3);
        com.ax.altpop.fg.b.b = v1_1;
        v0_1.addObserver(v1_1);
        return;
    }

    public static declared_synchronized void b(android.content.Context p4, android.content.Intent p5)
    {
        if (!com.ax.altpop.fg.b.c) {
            com.ax.altpop.fg.b.c = 1;
            android.content.Context v4_2 = p4.getApplicationContext();
            android.os.Handler v1_1 = new android.os.Handler(v4_2.getMainLooper());
            com.ax.altpop.fg.b.d = v1_1;
            com.ax.altpop.fg.a v2_1 = new com.ax.altpop.fg.a(0, v4_2, p5);
            com.ax.altpop.fg.b.e = v2_1;
            v1_1.post(v2_1);
            return;
        } else {
            return;
        }
    }
}
