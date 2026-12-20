package androidx.media3.exoplayer;
public final class MetadataRetriever implements java.lang.AutoCloseable {
    public static final int DEFAULT_MAXIMUM_PARALLEL_RETRIEVALS = 5;
    private final androidx.media3.exoplayer.MetadataRetrieverInternal internalRetriever;

    private MetadataRetriever(androidx.media3.exoplayer.MetadataRetrieverInternal p1)
    {
        this.internalRetriever = p1;
        return;
    }

    public synthetic MetadataRetriever(androidx.media3.exoplayer.MetadataRetrieverInternal p1, androidx.media3.exoplayer.MetadataRetriever$1 p2)
    {
        this(p1);
        return;
    }

    public static Y3.F retrieveMetadata(android.content.Context p1, androidx.media3.common.MediaItem p2)
    {
        return androidx.media3.exoplayer.MetadataRetriever.retrieveMetadata(p1, p2, androidx.media3.common.util.Clock.DEFAULT);
    }

    public static Y3.F retrieveMetadata(android.content.Context p1, androidx.media3.common.MediaItem p2, androidx.media3.common.util.Clock p3)
    {
        Throwable v1_3 = new androidx.media3.exoplayer.MetadataRetriever$Builder(p1, p2).setClock(p3).build();
        try {
            Throwable v2_2 = v1_3.retrieveTrackGroups();
            v1_3.close();
            return v2_2;
        } catch (Throwable v2_1) {
            if (v1_3 != null) {
                try {
                    v1_3.close();
                } catch (Throwable v1_1) {
                    v2_1.addSuppressed(v1_1);
                }
            }
            throw v2_1;
        }
    }

    public static Y3.F retrieveMetadata(androidx.media3.exoplayer.source.MediaSource$Factory p1, androidx.media3.common.MediaItem p2)
    {
        return androidx.media3.exoplayer.MetadataRetriever.retrieveMetadata(p1, p2, androidx.media3.common.util.Clock.DEFAULT);
    }

    private static Y3.F retrieveMetadata(androidx.media3.exoplayer.source.MediaSource$Factory p2, androidx.media3.common.MediaItem p3, androidx.media3.common.util.Clock p4)
    {
        Throwable v2_4 = new androidx.media3.exoplayer.MetadataRetriever$Builder(0, p3).setMediaSourceFactory(p2).setClock(p4).build();
        try {
            Throwable v3_1 = v2_4.retrieveTrackGroups();
            v2_4.close();
            return v3_1;
        } catch (Throwable v3_2) {
            if (v2_4 != null) {
                try {
                    v2_4.close();
                } catch (Throwable v2_1) {
                    v3_2.addSuppressed(v2_1);
                }
            }
            throw v3_2;
        }
    }

    public static void setMaximumParallelRetrievals(int p1)
    {
        java.util.concurrent.atomic.AtomicInteger v0_0 = 1;
        if (p1 < 1) {
            v0_0 = 0;
        }
        S3.v.checkArgument(v0_0);
        androidx.media3.exoplayer.MetadataRetrieverInternal$SharedWorkerThread.MAX_PARALLEL_RETRIEVALS.set(p1);
        return;
    }

    public void close()
    {
        this.internalRetriever.close();
        return;
    }

    public Y3.F retrieveDurationUs()
    {
        return this.internalRetriever.retrieveDurationUs();
    }

    public Y3.F retrieveTimeline()
    {
        return this.internalRetriever.retrieveTimeline();
    }

    public Y3.F retrieveTrackGroups()
    {
        return this.internalRetriever.retrieveTrackGroups();
    }
}
