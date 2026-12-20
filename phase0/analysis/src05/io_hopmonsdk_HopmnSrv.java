package io.hopmonsdk;
public abstract class HopmnSrv {

    static HopmnSrv()
    {
        try {
            System.loadLibrary("hopmn");
            android.util.Log.d("HopmnProxy", "Library loaded");
            return;
        } catch (UnsatisfiedLinkError v1_2) {
            android.util.Log.e("HopmnProxy", "Failed to load native library", v1_2);
            return;
        }
    }

    public static native void reload();

    public static native int start(String[] p0);

    public static native void stop();
}
