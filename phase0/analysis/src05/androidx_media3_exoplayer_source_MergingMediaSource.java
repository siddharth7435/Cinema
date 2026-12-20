package androidx.media3.exoplayer.source;
public final class MergingMediaSource extends androidx.media3.exoplayer.source.CompositeMediaSource {
    private static final int PERIOD_COUNT_UNSET = 255;
    private static final androidx.media3.common.MediaItem PLACEHOLDER_MEDIA_ITEM;
    private final boolean adjustPeriodTimeOffsets;
    private final boolean clipDurations;
    private final java.util.Map clippedDurationsUs;
    private final T3.W clippedMediaPeriods;
    private final androidx.media3.exoplayer.source.CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory;
    private final java.util.List mediaPeriods;
    private final androidx.media3.exoplayer.source.MediaSource[] mediaSources;
    private androidx.media3.exoplayer.source.MergingMediaSource$IllegalMergeException mergeError;
    private final java.util.ArrayList pendingTimelineSources;
    private int periodCount;
    private long[][] periodTimeOffsetsUs;
    private final androidx.media3.common.Timeline[] timelines;

    static MergingMediaSource()
    {
        androidx.media3.exoplayer.source.MergingMediaSource.PLACEHOLDER_MEDIA_ITEM = new androidx.media3.common.MediaItem$Builder().setMediaId("MergingMediaSource").build();
        return;
    }

    public varargs MergingMediaSource(boolean p2, boolean p3, androidx.media3.exoplayer.source.CompositeSequenceableLoaderFactory p4, androidx.media3.exoplayer.source.MediaSource[] p5)
    {
        this.adjustPeriodTimeOffsets = p2;
        this.clipDurations = p3;
        this.mediaSources = p5;
        this.compositeSequenceableLoaderFactory = p4;
        this.pendingTimelineSources = new java.util.ArrayList(java.util.Arrays.asList(p5));
        this.periodCount = -1;
        this.mediaPeriods = new java.util.ArrayList(p5.length);
        androidx.media3.common.Timeline[] v3_2 = 0;
        while (v3_2 < p5.length) {
            this.mediaPeriods.add(new java.util.ArrayList());
            v3_2++;
        }
        androidx.media3.common.Timeline[] v3_4 = new androidx.media3.common.Timeline[p5.length];
        this.timelines = v3_4;
        T3.G v2_5 = new long[][0];
        this.periodTimeOffsetsUs = v2_5;
        this.clippedDurationsUs = new java.util.HashMap();
        this.clippedMediaPeriods = T3.a0.hashKeys().arrayListValues().build();
        return;
    }

    public varargs MergingMediaSource(boolean p2, boolean p3, androidx.media3.exoplayer.source.MediaSource[] p4)
    {
        this(p2, p3, new androidx.media3.exoplayer.source.DefaultCompositeSequenceableLoaderFactory(), p4);
        return;
    }

    public varargs MergingMediaSource(boolean p2, androidx.media3.exoplayer.source.MediaSource[] p3)
    {
        this(p2, 0, p3);
        return;
    }

    public varargs MergingMediaSource(androidx.media3.exoplayer.source.MediaSource[] p2)
    {
        this(0, p2);
        return;
    }

    private void computePeriodTimeOffsets()
    {
        androidx.media3.common.Timeline$Period v0_1 = new androidx.media3.common.Timeline$Period();
        int v2 = 0;
        while (v2 < this.periodCount) {
            int v5 = 1;
            while(true) {
                long v6_0 = this.timelines;
                if (v5 >= v6_0.length) {
                    break;
                }
                this.periodTimeOffsetsUs[v2][v5] = ((- this.timelines[0].getPeriod(v2, v0_1).getPositionInWindowUs()) - (- v6_0[v5].getPeriod(v2, v0_1).getPositionInWindowUs()));
                v5++;
            }
            v2++;
        }
        return;
    }

    private void updateClippedDuration()
    {
        androidx.media3.common.Timeline$Period v0_1 = new androidx.media3.common.Timeline$Period();
        int v2 = 0;
        while (v2 < this.periodCount) {
            int v5_1 = 0;
            long v6 = -9223372036854775808;
            while(true) {
                long v8_0 = this.timelines;
                if (v5_1 >= v8_0.length) {
                    break;
                }
                long v8_4 = v8_0[v5_1].getPeriod(v2, v0_1).getDurationUs();
                if (v8_4 != -9223372036854775807) {
                    long v8_5 = (v8_4 + this.periodTimeOffsetsUs[v2][v5_1]);
                    if ((v6 == -9223372036854775808) || (v8_5 < v6)) {
                        v6 = v8_5;
                    }
                }
                v5_1++;
            }
            java.util.Iterator v3_1 = v8_0[0].getUidOfPeriod(v2);
            this.clippedDurationsUs.put(v3_1, Long.valueOf(v6));
            java.util.Iterator v3_3 = this.clippedMediaPeriods.get(v3_1).iterator();
            while (v3_3.hasNext()) {
                ((androidx.media3.exoplayer.source.ClippingMediaPeriod) v3_3.next()).updateClipping(0, v6);
            }
            v2++;
        }
        return;
    }

    public boolean canUpdateMediaItem(androidx.media3.common.MediaItem p4)
    {
        androidx.media3.exoplayer.source.MediaSource v0_0 = this.mediaSources;
        if ((v0_0.length <= 0) || (!v0_0[0].canUpdateMediaItem(p4))) {
            return 0;
        } else {
            return 1;
        }
    }

    public androidx.media3.exoplayer.source.MediaPeriod createPeriod(androidx.media3.exoplayer.source.MediaSource$MediaPeriodId p12, androidx.media3.exoplayer.upstream.Allocator p13, long p14)
    {
        int v0_1 = this.mediaSources.length;
        androidx.media3.exoplayer.source.MediaPeriod[] v1 = new androidx.media3.exoplayer.source.MediaPeriod[v0_1];
        int v3 = 0;
        int v2_2 = this.timelines[0].getIndexOfPeriod(p12.periodUid);
        while (v3 < v0_1) {
            androidx.media3.exoplayer.source.ClippingMediaPeriod v4_5 = p12.copyWithPeriodUid(this.timelines[v3].getUidOfPeriod(v2_2));
            v1[v3] = this.mediaSources[v3].createPeriod(v4_5, p13, (p14 - this.periodTimeOffsetsUs[v2_2][v3]));
            ((java.util.List) this.mediaPeriods.get(v3)).add(new androidx.media3.exoplayer.source.MergingMediaSource$MediaPeriodAndId(v4_5, v1[v3], 0));
            v3++;
        }
        androidx.media3.exoplayer.source.MergingMediaPeriod v5_1 = new androidx.media3.exoplayer.source.MergingMediaPeriod(this.compositeSequenceableLoaderFactory, this.periodTimeOffsetsUs[v2_2], v1);
        if (!this.clipDurations) {
            return v5_1;
        } else {
            androidx.media3.exoplayer.source.ClippingMediaPeriod v4_1 = new androidx.media3.exoplayer.source.ClippingMediaPeriod(v5_1, 0, 0, ((Long) S3.v.checkNotNull(((Long) this.clippedDurationsUs.get(p12.periodUid)))).longValue());
            this.clippedMediaPeriods.put(p12.periodUid, v4_1);
            return v4_1;
        }
    }

    public androidx.media3.common.MediaItem getMediaItem()
    {
        androidx.media3.common.MediaItem v0_0 = this.mediaSources;
        if (v0_0.length <= 0) {
            return androidx.media3.exoplayer.source.MergingMediaSource.PLACEHOLDER_MEDIA_ITEM;
        } else {
            return v0_0[0].getMediaItem();
        }
    }

    public androidx.media3.exoplayer.source.MediaSource$MediaPeriodId getMediaPeriodIdForChildMediaPeriodId(Integer p4, androidx.media3.exoplayer.source.MediaSource$MediaPeriodId p5)
    {
        androidx.media3.exoplayer.source.MediaSource$MediaPeriodId v4_10 = ((java.util.List) this.mediaPeriods.get(p4.intValue()));
        int v1 = 0;
        while (v1 < v4_10.size()) {
            if (!androidx.media3.exoplayer.source.MergingMediaSource$MediaPeriodAndId.access$200(((androidx.media3.exoplayer.source.MergingMediaSource$MediaPeriodAndId) v4_10.get(v1))).equals(p5)) {
                v1++;
            } else {
                return androidx.media3.exoplayer.source.MergingMediaSource$MediaPeriodAndId.access$200(((androidx.media3.exoplayer.source.MergingMediaSource$MediaPeriodAndId) ((java.util.List) this.mediaPeriods.get(0)).get(v1)));
            }
        }
        return 0;
    }

    public bridge synthetic androidx.media3.exoplayer.source.MediaSource$MediaPeriodId getMediaPeriodIdForChildMediaPeriodId(Object p1, androidx.media3.exoplayer.source.MediaSource$MediaPeriodId p2)
    {
        return this.getMediaPeriodIdForChildMediaPeriodId(((Integer) p1), p2);
    }

    public void maybeThrowSourceInfoRefreshError()
    {
        androidx.media3.exoplayer.source.MergingMediaSource$IllegalMergeException v0 = this.mergeError;
        if (v0 != null) {
            throw v0;
        } else {
            super.maybeThrowSourceInfoRefreshError();
            return;
        }
    }

    public void onChildSourceInfoRefreshed(Integer p6, androidx.media3.exoplayer.source.MediaSource p7, androidx.media3.common.Timeline p8)
    {
        if (this.mergeError == null) {
            if (this.periodCount != -1) {
                if (p8.getPeriodCount() != this.periodCount) {
                    this.mergeError = new androidx.media3.exoplayer.source.MergingMediaSource$IllegalMergeException(0);
                    return;
                }
            } else {
                this.periodCount = p8.getPeriodCount();
            }
            if (this.periodTimeOffsetsUs.length == 0) {
                java.util.ArrayList v0_5 = this.periodCount;
                int[] v3_1 = new int[2];
                v3_1[1] = this.timelines.length;
                v3_1[0] = v0_5;
                this.periodTimeOffsetsUs = ((long[][]) reflect.Array.newInstance(Long.TYPE, v3_1));
            }
            this.pendingTimelineSources.remove(p7);
            this.timelines[p6.intValue()] = p8;
            if (this.pendingTimelineSources.isEmpty()) {
                if (this.adjustPeriodTimeOffsets) {
                    this.computePeriodTimeOffsets();
                }
                androidx.media3.exoplayer.source.MergingMediaSource$ClippedTimeline v6_8 = this.timelines[0];
                if (this.clipDurations) {
                    this.updateClippedDuration();
                    v6_8 = new androidx.media3.exoplayer.source.MergingMediaSource$ClippedTimeline(v6_8, this.clippedDurationsUs);
                }
                this.refreshSourceInfo(v6_8);
            }
        }
        return;
    }

    public bridge synthetic void onChildSourceInfoRefreshed(Object p1, androidx.media3.exoplayer.source.MediaSource p2, androidx.media3.common.Timeline p3)
    {
        this.onChildSourceInfoRefreshed(((Integer) p1), p2, p3);
        return;
    }

    public void prepareSourceInternal(androidx.media3.datasource.TransferListener p3)
    {
        super.prepareSourceInternal(p3);
        int v3_1 = 0;
        while (v3_1 < this.mediaSources.length) {
            this.prepareChildSource(Integer.valueOf(v3_1), this.mediaSources[v3_1]);
            v3_1++;
        }
        return;
    }

    public void releasePeriod(androidx.media3.exoplayer.source.MediaPeriod p7)
    {
        if (this.clipDurations) {
            T3.W v0_5 = this.clippedMediaPeriods.entries().iterator();
            while (v0_5.hasNext()) {
                int v1_1 = ((java.util.Map$Entry) v0_5.next());
                if (((androidx.media3.exoplayer.source.ClippingMediaPeriod) v1_1.getValue()).equals(((androidx.media3.exoplayer.source.ClippingMediaPeriod) p7))) {
                    this.clippedMediaPeriods.remove(v1_1.getKey(), v1_1.getValue());
                    break;
                }
            }
            p7 = ((androidx.media3.exoplayer.source.ClippingMediaPeriod) p7).mediaPeriod;
        }
        int v1_3 = 0;
        while (v1_3 < this.mediaSources.length) {
            androidx.media3.exoplayer.source.MediaSource v2_8 = ((java.util.List) this.mediaPeriods.get(v1_3));
            androidx.media3.exoplayer.source.MediaPeriod v3_0 = ((androidx.media3.exoplayer.source.MergingMediaPeriod) p7).getChildPeriod(v1_3);
            int v4 = 0;
            while (v4 < v2_8.size()) {
                if (!androidx.media3.exoplayer.source.MergingMediaSource$MediaPeriodAndId.access$100(((androidx.media3.exoplayer.source.MergingMediaSource$MediaPeriodAndId) v2_8.get(v4))).equals(v3_0)) {
                    v4++;
                } else {
                    v2_8.remove(v4);
                    break;
                }
            }
            this.mediaSources[v1_3].releasePeriod(((androidx.media3.exoplayer.source.MergingMediaPeriod) p7).getChildPeriod(v1_3));
            v1_3++;
        }
        return;
    }

    public void releaseSourceInternal()
    {
        super.releaseSourceInternal();
        java.util.Arrays.fill(this.timelines, 0);
        this.periodCount = -1;
        this.mergeError = 0;
        this.pendingTimelineSources.clear();
        java.util.Collections.addAll(this.pendingTimelineSources, this.mediaSources);
        return;
    }

    public void updateMediaItem(androidx.media3.common.MediaItem p3)
    {
        this.mediaSources[0].updateMediaItem(p3);
        return;
    }
}
