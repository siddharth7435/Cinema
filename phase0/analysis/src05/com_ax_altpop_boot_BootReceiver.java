package com.ax.altpop.boot;
public class BootReceiver extends android.content.BroadcastReceiver {
    private static final String TAG = "com.ax.altpop.boot.BootReceiver";

    public BootReceiver()
    {
        return;
    }

    public void onReceive(android.content.Context p6, android.content.Intent p7)
    {
        try {
            if ("android.intent.action.BOOT_COMPLETED".equals(p7.getAction())) {
                android.content.SharedPreferences v2_6 = new StringBuilder("On Boot ");
                v2_6.append(p7.getAction());
                android.util.Log.d(com.ax.altpop.boot.BootReceiver.TAG, v2_6.toString());
                if ((S1.b.a(p6) != null) && (S1.b.a.getBoolean(S1.c.u, 0))) {
                    boolean v7_6 = S1.c.e;
                    if (S1.b.a.getBoolean(v7_6, 0)) {
                        com.ax.altpop.AltConfig v0_5 = new com.ax.altpop.AltConfig();
                        v0_5.setPublisher(S1.b.a.getString(S1.c.d, 0));
                        v0_5.setFg(S1.b.a.getBoolean(v7_6, 0));
                        v0_5.setLoggable(S1.b.a.getBoolean(S1.c.c, 0));
                        com.ax.altpop.AltPop.initialize(p6.getApplicationContext(), v0_5).start();
                    }
                }
            }
        } catch (Exception) {
        }
        return;
    }
}
