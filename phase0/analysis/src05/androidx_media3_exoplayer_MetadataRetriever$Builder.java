package androidx.media3.exoplayer;
public final class MetadataRetriever$Builder {
    private androidx.media3.common.util.Clock clock;
    private final android.content.Context context;
    private final androidx.media3.common.MediaItem mediaItem;
    private androidx.media3.exoplayer.source.MediaSource$Factory mediaSourceFactory;

    public MetadataRetriever$Builder(android.content.Context p1, androidx.media3.common.MediaItem p2)
    {
        androidx.media3.common.util.Clock v1_2;
        if (p1 == null) {
            v1_2 = 0;
        } else {
            v1_2 = p1.getApplicationContext();
        }
        this.context = v1_2;
        this.mediaItem = ((androidx.media3.common.MediaItem) S3.v.checkNotNull(p2));
        this.clock = androidx.media3.common.util.Clock.DEFAULT;
        return;
    }

    public androidx.media3.exoplayer.MetadataRetriever build()
    {
        if (this.mediaSourceFactory == null) {
            w0.y v0_5;
            if (this.context == null) {
                v0_5 = 0;
            } else {
                v0_5 = 1;
            }
            S3.v.checkState(v0_5, "Context must be provided if MediaSource.Factory is not set.");
            this.mediaSourceFactory = new androidx.media3.exoplayer.source.DefaultMediaSourceFactory(this.context, new w0.y().setMp4ExtractorFlags(260));
        }
        return new androidx.media3.exoplayer.MetadataRetriever(new androidx.media3.exoplayer.MetadataRetrieverInternal(this.mediaItem, ((androidx.media3.exoplayer.source.MediaSource$Factory) S3.v.checkNotNull(this.mediaSourceFactory)), this.clock), 0);
    }

    public androidx.media3.exoplayer.MetadataRetriever$Builder setClock(androidx.media3.common.util.Clock p1)
    {
        this.clock = ((androidx.media3.common.util.Clock) S3.v.checkNotNull(p1));
        return this;
    }

    public androidx.media3.exoplayer.MetadataRetriever$Builder setMediaSourceFactory(androidx.media3.exoplayer.source.MediaSource$Factory p1)
    {
        this.mediaSourceFactory = ((androidx.media3.exoplayer.source.MediaSource$Factory) S3.v.checkNotNull(p1));
        return this;
    }
}
