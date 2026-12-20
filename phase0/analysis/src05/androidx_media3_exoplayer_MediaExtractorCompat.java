package androidx.media3.exoplayer;
public final class MediaExtractorCompat {
    public static final int SEEK_TO_CLOSEST_SYNC = 2;
    public static final int SEEK_TO_NEXT_SYNC = 1;
    public static final int SEEK_TO_PREVIOUS_SYNC;
    private final androidx.media3.exoplayer.MediaExtractorCompatInternal delegate;

    public MediaExtractorCompat(android.content.Context p3)
    {
        this(new w0.y(), new androidx.media3.datasource.DefaultDataSource$Factory(p3));
        return;
    }

    public MediaExtractorCompat(w0.J p2, androidx.media3.datasource.DataSource$Factory p3)
    {
        this.delegate = new androidx.media3.exoplayer.MediaExtractorCompatInternal(p2, p3);
        return;
    }

    public boolean advance()
    {
        return this.delegate.advance();
    }

    public androidx.media3.exoplayer.upstream.Allocator getAllocator()
    {
        return this.delegate.getAllocator();
    }

    public long getCachedDuration()
    {
        return this.delegate.getCachedDuration();
    }

    public androidx.media3.common.DrmInitData getDrmInitData()
    {
        return this.delegate.getDrmInitData();
    }

    public android.media.metrics.LogSessionId getLogSessionId()
    {
        return this.delegate.getLogSessionId();
    }

    public android.os.PersistableBundle getMetrics()
    {
        return this.delegate.getMetrics();
    }

    public java.util.Map getPsshInfo()
    {
        return this.delegate.getPsshInfo();
    }

    public boolean getSampleCryptoInfo(android.media.MediaCodec$CryptoInfo p2)
    {
        return this.delegate.getSampleCryptoInfo(p2);
    }

    public int getSampleFlags()
    {
        return this.delegate.getSampleFlags();
    }

    public long getSampleSize()
    {
        return this.delegate.getSampleSize();
    }

    public long getSampleTime()
    {
        return this.delegate.getSampleTime();
    }

    public int getSampleTrackIndex()
    {
        return this.delegate.getSampleTrackIndex();
    }

    public int getTrackCount()
    {
        return this.delegate.getTrackCount();
    }

    public android.media.MediaFormat getTrackFormat(int p2)
    {
        return this.delegate.getTrackFormat(p2);
    }

    public boolean hasCacheReachedEndOfStream()
    {
        return this.delegate.hasCacheReachedEndOfStream();
    }

    public int readSampleData(java.nio.ByteBuffer p2, int p3)
    {
        return this.delegate.readSampleData(p2, p3);
    }

    public void release()
    {
        this.delegate.release();
        return;
    }

    public void seekTo(long p2, int p4)
    {
        this.delegate.seekTo(p2, p4);
        return;
    }

    public void selectTrack(int p2)
    {
        this.delegate.selectTrack(p2);
        return;
    }

    public void setDataSource(android.content.Context p2, android.net.Uri p3, java.util.Map p4)
    {
        this.delegate.setDataSource(p2, p3, p4);
        return;
    }

    public void setDataSource(android.content.res.AssetFileDescriptor p2)
    {
        this.delegate.setDataSource(p2);
        return;
    }

    public void setDataSource(android.media.MediaDataSource p2)
    {
        this.delegate.setDataSource(p2);
        return;
    }

    public void setDataSource(android.net.Uri p2, long p3)
    {
        this.delegate.setDataSource(p2, p3);
        return;
    }

    public void setDataSource(java.io.FileDescriptor p2)
    {
        this.delegate.setDataSource(p2);
        return;
    }

    public void setDataSource(java.io.FileDescriptor p7, long p8, long p10)
    {
        this.delegate.setDataSource(p7, p8, p10);
        return;
    }

    public void setDataSource(String p2)
    {
        this.delegate.setDataSource(p2);
        return;
    }

    public void setDataSource(String p2, java.util.Map p3)
    {
        this.delegate.setDataSource(p2, p3);
        return;
    }

    public void setLogSessionId(android.media.metrics.LogSessionId p2)
    {
        this.delegate.setLogSessionId(p2);
        return;
    }

    public void unselectTrack(int p2)
    {
        this.delegate.unselectTrack(p2);
        return;
    }
}
