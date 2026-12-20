package io.hopmonsdk.support;
public class NetworkStateReceiver extends android.content.BroadcastReceiver {

    public NetworkStateReceiver()
    {
        return;
    }

    public boolean isNetworkAvailable(android.content.Context p6)
    {
        if (p6) {
            boolean v6_10 = ((android.net.ConnectivityManager) p6.getSystemService("connectivity"));
            if (v6_10) {
                if (android.os.Build$VERSION.SDK_INT < 29) {
                    try {
                        boolean v6_1 = v6_10.getActiveNetworkInfo();
                    } catch (boolean v6_2) {
                        int v2_1 = new StringBuilder("");
                        v2_1.append(v6_2.getMessage());
                        int v2_2 = new Object[0];
                        s5.b.i("NetworkStateReceiver", v2_1.toString(), v2_2);
                    }
                    if ((v6_1) && (v6_1.isConnected())) {
                        return 1;
                    }
                } else {
                    boolean v6_6 = v6_10.getNetworkCapabilities(v6_10.getActiveNetwork());
                    if (v6_6) {
                        if (!v6_6.hasTransport(0)) {
                            if (!v6_6.hasTransport(1)) {
                                if (v6_6.hasTransport(3)) {
                                    return 1;
                                }
                            } else {
                                return 1;
                            }
                        } else {
                            return 1;
                        }
                    }
                }
            }
            boolean v6_9 = new Object[0];
            s5.b.i("NetworkStateReceiver", "Network is available : FALSE ", v6_9);
            return 0;
        } else {
            return 0;
        }
    }

    public void onReceive(android.content.Context p2, android.content.Intent p3)
    {
        String v3_1 = p3.getAction();
        if ((v3_1 != null) && ((v3_1.equals("android.net.conn.CONNECTIVITY_CHANGE")) && (this.isNetworkAvailable(p2)))) {
            Object[] v2_2 = new Object[0];
            s5.b.w("NetworkStateReceiver", "reconnect to network", v2_2);
        }
        return;
    }
}
