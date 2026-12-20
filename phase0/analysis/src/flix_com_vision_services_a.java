package flix.com.vision.services;
public final class a implements androidx.media3.exoplayer.offline.DownloadManager$Listener {
    public final synthetic android.content.Context a;

    public a(android.content.Context p1)
    {
        this.a = p1;
        return;
    }

    public void onDownloadChanged(androidx.media3.exoplayer.offline.DownloadManager p3, androidx.media3.exoplayer.offline.Download p4, Exception p5)
    {
        String v3_1;
        String v3_0 = p4.state;
        int v5_4 = ((int) p4.getPercentDownloaded());
        if (v3_0 != 3) {
            if (v3_0 != 4) {
                if (v3_0 != null) {
                    if (v3_0 != 1) {
                        v3_1 = "Downloading";
                    } else {
                        v3_1 = "Stopped";
                    }
                } else {
                    v3_1 = "Queued";
                }
            } else {
                v3_1 = "Failed";
            }
        } else {
            new android.os.Handler(android.os.Looper.getMainLooper()).post(new com.ax.altpop.fg.a(p4, this.a, 19));
            v3_1 = "Completed";
            v5_4 = 100;
        }
        flix.com.vision.App.getInstance().n.updateDownloadProgress(p4.request.id, v5_4, v3_1, 0);
        return;
    }

    public final synthetic void onDownloadRemoved(androidx.media3.exoplayer.offline.DownloadManager p1, androidx.media3.exoplayer.offline.Download p2)
    {
        androidx.media3.exoplayer.offline.g.b(this, p1, p2);
        return;
    }

    public final synthetic void onDownloadsPausedChanged(androidx.media3.exoplayer.offline.DownloadManager p1, boolean p2)
    {
        androidx.media3.exoplayer.offline.g.c(this, p1, p2);
        return;
    }

    public final synthetic void onIdle(androidx.media3.exoplayer.offline.DownloadManager p1)
    {
        androidx.media3.exoplayer.offline.g.d(this, p1);
        return;
    }

    public final synthetic void onInitialized(androidx.media3.exoplayer.offline.DownloadManager p1)
    {
        androidx.media3.exoplayer.offline.g.e(this, p1);
        return;
    }

    public final synthetic void onRequirementsStateChanged(androidx.media3.exoplayer.offline.DownloadManager p1, androidx.media3.exoplayer.scheduler.Requirements p2, int p3)
    {
        androidx.media3.exoplayer.offline.g.f(this, p1, p2, p3);
        return;
    }

    public final synthetic void onWaitingForRequirementsChanged(androidx.media3.exoplayer.offline.DownloadManager p1, boolean p2)
    {
        androidx.media3.exoplayer.offline.g.g(this, p1, p2);
        return;
    }
}
