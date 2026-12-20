package flix.com.vision.helpers;
public abstract class q {

    public static void PlayMXPlayer(android.app.Activity p1, String p2, String p3, String p4, String p5, int p6)
    {
        String v4_1 = new android.os.Bundle();
        if (p2 != null) {
            v4_1.putString("title", p2);
        }
        v4_1.putBoolean("secure_uri", 1);
        if (p6 > 10000) {
            v4_1.putInt("position", p6);
        }
        v4_1.putBoolean("return_result", 1);
        v4_1.putInt("video_zoom", 0);
        v4_1.putBoolean("sticky", 0);
        if ((p5 != null) && (!p5.isEmpty())) {
            v4_1.putStringArray("headers", new String[] {"Referer", p5}));
        }
        String[] v2_9 = new android.content.Intent("android.intent.action.VIEW");
        v2_9.putExtras(v4_1);
        v2_9.setDataAndType(android.net.Uri.parse(p3), "video/*");
        v2_9.setPackage(flix.com.vision.helpers.q.getMXPlayerPackage(p1));
        if (!(p1 instanceof flix.com.vision.activities.LinksActivity)) {
            p1.startActivity(v2_9);
            return;
        } else {
            p1.startActivityForResult(v2_9, 6261);
            return;
        }
    }

    public static void PlayVLC(android.app.Activity p4, String p5, String p6, String p7, String p8, int p9)
    {
        try {
            android.os.Bundle v1_1 = new android.os.Bundle();
        } catch (String v5_8) {
            h5.h.makeToast(p4, v5_8.getMessage(), 0);
            return;
        }
        if (p5 != null) {
            v1_1.putString("title", p5);
        }
        if (p9 <= 1000) {
            v1_1.putInt("position", 0);
            v1_1.putBoolean("from_start", 1);
        } else {
            v1_1.putInt("position", p9);
            v1_1.putBoolean("from_start", 0);
        }
        if ((p7 != null) && (!p7.isEmpty())) {
            v1_1.putStringArray("headers", new String[] {"User-Agent", p7}));
        }
        if ((p8 != null) && (!p8.isEmpty())) {
            v1_1.putStringArray("referrer", new String[] {"Referrer", p8}));
        }
        String v5_7 = new android.content.Intent("android.intent.action.VIEW");
        v5_7.putExtras(v1_1);
        v5_7.setDataAndType(android.net.Uri.parse(p6), "video/*");
        v5_7.setComponent(new android.content.ComponentName("org.videolan.vlc", "org.videolan.vlc.gui.video.VideoPlayerActivity"));
        if (!(p4 instanceof flix.com.vision.activities.LinksActivity)) {
            p4.startActivity(v5_7);
            return;
        } else {
            p4.startActivityForResult(v5_7, 6565);
            return;
        }
    }

    public static void PlayXPlayer(android.content.Context p2, String p3, String p4)
    {
        String v0_1 = new android.os.Bundle();
        if (p3 != null) {
            v0_1.putString("title", p3);
        }
        android.content.Intent v3_2 = new android.content.Intent("android.intent.action.VIEW");
        v3_2.putExtras(v0_1);
        v3_2.setDataAndType(android.net.Uri.parse(p4), "video/*");
        v3_2.setPackage("video.player.videoplayer");
        p2.startActivity(v3_2);
        return;
    }

    public static String getMXPlayerPackage(android.content.Context p1)
    {
        if (!flix.com.vision.helpers.q.isPackageInstalled(p1, "com.mxtech.videoplayer.pro")) {
            return "com.mxtech.videoplayer.ad";
        } else {
            return "com.mxtech.videoplayer.pro";
        }
    }

    public static boolean isPackageInstalled(android.content.Context p1, String p2)
    {
        try {
            p1.getPackageManager().getPackageInfo(p2, 0);
            return 1;
        } catch (android.content.pm.PackageManager$NameNotFoundException) {
            return 0;
        }
    }
}
