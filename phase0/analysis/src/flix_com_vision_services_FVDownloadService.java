package flix.com.vision.services;
public class FVDownloadService extends androidx.media3.exoplayer.offline.DownloadService {
    public androidx.media3.exoplayer.offline.DownloadNotificationHelper a;

    public FVDownloadService()
    {
        super(1, 1000, "download_channel", flix.com.vision.R$string.download_label, 0);
        return;
    }

    public androidx.media3.exoplayer.offline.DownloadManager getDownloadManager()
    {
        return flix.com.vision.services.b.getDownloadManager(this);
    }

    public android.app.Notification getForegroundNotification(java.util.List p8, int p9)
    {
        return this.a.buildProgressNotification(this, flix.com.vision.R$drawable.ic_download, 0, 0, p8, p9);
    }

    public androidx.media3.exoplayer.scheduler.Scheduler getScheduler()
    {
        return new androidx.media3.exoplayer.scheduler.PlatformScheduler(this, 1);
    }

    public void onCreate()
    {
        super.onCreate();
        this.a = new androidx.media3.exoplayer.offline.DownloadNotificationHelper(this, "download_channel");
        return;
    }
}
