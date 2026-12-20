package androidx.media3.exoplayer.source;
final class MergingMediaPeriod implements androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.MediaPeriod$Callback {
    private androidx.media3.exoplayer.source.MediaPeriod$Callback callback;
    private final java.util.HashMap childTrackGroupByMergedTrackGroup;
    private final java.util.ArrayList childrenPendingPreparation;
    private androidx.media3.exoplayer.source.SequenceableLoader compositeSequenceableLoader;
    private final androidx.media3.exoplayer.source.CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory;
    private androidx.media3.exoplayer.source.MediaPeriod[] enabledPeriods;
    private final androidx.media3.exoplayer.source.MediaPeriod[] periods;
    private final boolean[] periodsWithTimeOffsets;
    private final java.util.IdentityHashMap streamPeriodIndices;
    private androidx.media3.exoplayer.source.TrackGroupArray trackGroups;

    public varargs MergingMediaPeriod(androidx.media3.exoplayer.source.CompositeSequenceableLoaderFactory p6, long[] p7, androidx.media3.exoplayer.source.MediaPeriod[] p8)
    {
        this.compositeSequenceableLoaderFactory = p6;
        this.periods = p8;
        this.childrenPendingPreparation = new java.util.ArrayList();
        this.childTrackGroupByMergedTrackGroup = new java.util.HashMap();
        this.compositeSequenceableLoader = p6.empty();
        this.streamPeriodIndices = new java.util.IdentityHashMap();
        int v6_4 = 0;
        long v0_0 = new androidx.media3.exoplayer.source.MediaPeriod[0];
        this.enabledPeriods = v0_0;
        long v0_2 = new boolean[p8.length];
        this.periodsWithTimeOffsets = v0_2;
        while (v6_4 < p8.length) {
            long v0_4 = p7[v6_4];
            if (v0_4 != 0) {
                this.periodsWithTimeOffsets[v6_4] = 1;
                this.periods[v6_4] = new androidx.media3.exoplayer.source.TimeOffsetMediaPeriod(p8[v6_4], v0_4);
            }
            v6_4++;
        }
        return;
    }

    public static synthetic java.util.List a(androidx.media3.exoplayer.source.MediaPeriod p0)
    {
        return androidx.media3.exoplayer.source.MergingMediaPeriod.lambda$selectTracks$0(p0);
    }

    private static synthetic java.util.List lambda$selectTracks$0(androidx.media3.exoplayer.source.MediaPeriod p0)
    {
        return p0.getTrackGroups().getTrackTypes();
    }

    public boolean continueLoading(androidx.media3.exoplayer.LoadingInfo p5)
    {
        if (this.childrenPendingPreparation.isEmpty()) {
            return this.compositeSequenceableLoader.continueLoading(p5);
        } else {
            androidx.media3.exoplayer.source.SequenceableLoader v0_1 = this.childrenPendingPreparation.size();
            int v2 = 0;
            while (v2 < v0_1) {
                ((androidx.media3.exoplayer.source.MediaPeriod) this.childrenPendingPreparation.get(v2)).continueLoading(p5);
                v2++;
            }
            return 0;
        }
    }

    public void discardBuffer(long p5, boolean p7)
    {
        androidx.media3.exoplayer.source.MediaPeriod[] v0 = this.enabledPeriods;
        int v1 = v0.length;
        int v2 = 0;
        while (v2 < v1) {
            v0[v2].discardBuffer(p5, p7);
            v2++;
        }
        return;
    }

    public long getAdjustedSeekPositionUs(long p4, androidx.media3.exoplayer.SeekParameters p6)
    {
        androidx.media3.exoplayer.source.MediaPeriod v0_2;
        androidx.media3.exoplayer.source.MediaPeriod v0_0 = this.enabledPeriods;
        if (v0_0.length <= 0) {
            v0_2 = this.periods[0];
        } else {
            v0_2 = v0_0[0];
        }
        return v0_2.getAdjustedSeekPositionUs(p4, p6);
    }

    public long getBufferedPositionUs()
    {
        return this.compositeSequenceableLoader.getBufferedPositionUs();
    }

    public androidx.media3.exoplayer.source.MediaPeriod getChildPeriod(int p2)
    {
        if (!this.periodsWithTimeOffsets[p2]) {
            return this.periods[p2];
        } else {
            return ((androidx.media3.exoplayer.source.TimeOffsetMediaPeriod) this.periods[p2]).getWrappedMediaPeriod();
        }
    }

    public long getNextLoadPositionUs()
    {
        return this.compositeSequenceableLoader.getNextLoadPositionUs();
    }

    public final synthetic java.util.List getStreamKeys(java.util.List p1)
    {
        return androidx.media3.exoplayer.source.f.a(this, p1);
    }

    public androidx.media3.exoplayer.source.TrackGroupArray getTrackGroups()
    {
        return ((androidx.media3.exoplayer.source.TrackGroupArray) S3.v.checkNotNull(this.trackGroups));
    }

    public boolean isLoading()
    {
        return this.compositeSequenceableLoader.isLoading();
    }

    public void maybeThrowPrepareError()
    {
        androidx.media3.exoplayer.source.MediaPeriod[] v0 = this.periods;
        int v1 = v0.length;
        int v2 = 0;
        while (v2 < v1) {
            v0[v2].maybeThrowPrepareError();
            v2++;
        }
        return;
    }

    public void onContinueLoadingRequested(androidx.media3.exoplayer.source.MediaPeriod p1)
    {
        ((androidx.media3.exoplayer.source.MediaPeriod$Callback) S3.v.checkNotNull(this.callback)).onContinueLoadingRequested(this);
        return;
    }

    public bridge synthetic void onContinueLoadingRequested(androidx.media3.exoplayer.source.SequenceableLoader p1)
    {
        this.onContinueLoadingRequested(((androidx.media3.exoplayer.source.MediaPeriod) p1));
        return;
    }

    public void onPrepared(androidx.media3.exoplayer.source.MediaPeriod p14)
    {
        this.childrenPendingPreparation.remove(p14);
        if (this.childrenPendingPreparation.isEmpty()) {
            androidx.media3.exoplayer.source.MediaPeriod$Callback v14_7 = this.periods;
            int v2_1 = 0;
            androidx.media3.exoplayer.source.TrackGroupArray v3_0 = 0;
            while (v2_1 < v14_7.length) {
                v3_0 += v14_7[v2_1].getTrackGroups().length;
                v2_1++;
            }
            androidx.media3.exoplayer.source.MediaPeriod$Callback v14_1 = new androidx.media3.common.TrackGroup[v3_0];
            int v0_1 = 0;
            int v2_0 = 0;
            while(true) {
                androidx.media3.exoplayer.source.TrackGroupArray v3_1 = this.periods;
                if (v0_1 >= v3_1.length) {
                    break;
                }
                androidx.media3.exoplayer.source.TrackGroupArray v3_3 = v3_1[v0_1].getTrackGroups();
                int v4_1 = v3_3.length;
                int v5 = 0;
                while (v5 < v4_1) {
                    int v6_0 = v3_3.get(v5);
                    java.util.HashMap v7_1 = new androidx.media3.common.Format[v6_0.length];
                    int v8_0 = 0;
                    while (v8_0 < v6_0.length) {
                        androidx.media3.common.Format v9_4 = v6_0.getFormat(v8_0);
                        androidx.media3.common.Format$Builder v11 = v9_4.buildUpon();
                        StringBuilder v12_1 = new StringBuilder();
                        v12_1.append(v0_1);
                        v12_1.append(":");
                        androidx.media3.common.Format v9_5 = v9_4.id;
                        if (v9_5 == null) {
                            v9_5 = "";
                        }
                        v12_1.append(v9_5);
                        v7_1[v8_0] = v11.setId(v12_1.toString()).build();
                        v8_0++;
                    }
                    androidx.media3.common.Format v9_2 = new StringBuilder();
                    v9_2.append(v0_1);
                    v9_2.append(":");
                    v9_2.append(v6_0.id);
                    int v8_2 = new androidx.media3.common.TrackGroup(v9_2.toString(), v7_1);
                    this.childTrackGroupByMergedTrackGroup.put(v8_2, v6_0);
                    int v6_1 = (v2_0 + 1);
                    v14_1[v2_0] = v8_2;
                    v5++;
                    v2_0 = v6_1;
                }
                v0_1++;
            }
            this.trackGroups = new androidx.media3.exoplayer.source.TrackGroupArray(v14_1);
            ((androidx.media3.exoplayer.source.MediaPeriod$Callback) S3.v.checkNotNull(this.callback)).onPrepared(this);
            return;
        } else {
            return;
        }
    }

    public void prepare(androidx.media3.exoplayer.source.MediaPeriod$Callback p4, long p5)
    {
        this.callback = p4;
        java.util.Collections.addAll(this.childrenPendingPreparation, this.periods);
        androidx.media3.exoplayer.source.MediaPeriod[] v4_2 = this.periods;
        int v0_1 = v4_2.length;
        int v1 = 0;
        while (v1 < v0_1) {
            v4_2[v1].prepare(this, p5);
            v1++;
        }
        return;
    }

    public long readDiscontinuity()
    {
        IllegalStateException v0_0 = this.enabledPeriods;
        String v1_0 = v0_0.length;
        long v6_1 = -9223372036854775807;
        int v5 = 0;
        while (v5 < v1_0) {
            long v8_3 = v0_0[v5];
            long v9_0 = v8_3.readDiscontinuity();
            if (v9_0 == -9223372036854775807) {
                if ((v6_1 != -9223372036854775807) && (v8_3.seekToUs(v6_1) != v6_1)) {
                    throw new IllegalStateException("Unexpected child seekToUs result.");
                }
            } else {
                if (v6_1 != -9223372036854775807) {
                    if (v9_0 != v6_1) {
                        throw new IllegalStateException("Conflicting discontinuities.");
                    }
                } else {
                    long v6_0 = this.enabledPeriods;
                    int v11_2 = 0;
                    while (v11_2 < v6_0.length) {
                        long v13_0 = v6_0[v11_2];
                        if (v13_0 == v8_3) {
                            break;
                        }
                        if (v13_0.seekToUs(v9_0) != v9_0) {
                            throw new IllegalStateException("Unexpected child seekToUs result.");
                        } else {
                            v11_2++;
                        }
                    }
                    v6_1 = v9_0;
                }
            }
            v5++;
        }
        return v6_1;
    }

    public void reevaluateBuffer(long p2)
    {
        this.compositeSequenceableLoader.reevaluateBuffer(p2);
        return;
    }

    public long seekToUs(long p4)
    {
        IllegalStateException v4_3 = this.enabledPeriods[0].seekToUs(p4);
        int v0_1 = 1;
        while(true) {
            long v1_4 = this.enabledPeriods;
            if (v0_1 >= v1_4.length) {
                break;
            }
            if (v1_4[v0_1].seekToUs(v4_3) != v4_3) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            } else {
                v0_1++;
            }
        }
        return v4_3;
    }

    public long selectTracks(androidx.media3.exoplayer.trackselection.ExoTrackSelection[] p21, boolean[] p22, androidx.media3.exoplayer.source.SampleStream[] p23, boolean[] p24, long p25)
    {
        int v3_2 = new int[p21.length];
        int[] v4_1 = new int[p21.length];
        int v5_8 = 0;
        int v6_2 = 0;
        while (v6_2 < p21.length) {
            int v8_5;
            int v7_0 = p23[v6_2];
            if (v7_0 != 0) {
                v8_5 = ((Integer) this.streamPeriodIndices.get(v7_0));
            } else {
                v8_5 = 0;
            }
            int v8_6;
            if (v8_5 != 0) {
                v8_6 = v8_5.intValue();
            } else {
                v8_6 = -1;
            }
            v3_2[v6_2] = v8_6;
            int v8_7 = p21[v6_2];
            if (v8_7 == 0) {
                v4_1[v6_2] = -1;
            } else {
                int v7_5 = v8_7.getTrackGroup().id;
                v4_1[v6_2] = Integer.parseInt(v7_5.substring(0, v7_5.indexOf(":")));
            }
            v6_2++;
        }
        this.streamPeriodIndices.clear();
        int v6_1 = p21.length;
        int v7_3 = new androidx.media3.exoplayer.source.SampleStream[v6_1];
        androidx.media3.exoplayer.source.SampleStream[] v13 = new androidx.media3.exoplayer.source.SampleStream[p21.length];
        androidx.media3.exoplayer.trackselection.ExoTrackSelection[] v11 = new androidx.media3.exoplayer.trackselection.ExoTrackSelection[p21.length];
        java.util.ArrayList v9_3 = new java.util.ArrayList(this.periods.length);
        long v15 = p25;
        int v10_2 = 0;
        while (v10_2 < this.periods.length) {
            androidx.media3.exoplayer.source.SampleStream v12_0 = v5_8;
            while (v12_0 < p21.length) {
                int v14_0;
                if (v3_2[v12_0] != v10_2) {
                    v14_0 = 0;
                } else {
                    v14_0 = p23[v12_0];
                }
                v13[v12_0] = v14_0;
                if (v4_1[v12_0] != v10_2) {
                    v11[v12_0] = 0;
                } else {
                    int v14_4 = ((androidx.media3.exoplayer.trackselection.ExoTrackSelection) S3.v.checkNotNull(p21[v12_0]));
                    v11[v12_0] = new androidx.media3.exoplayer.source.MergingMediaPeriod$MergingMediaPeriodTrackSelection(v14_4, ((androidx.media3.common.TrackGroup) S3.v.checkNotNull(((androidx.media3.common.TrackGroup) this.childTrackGroupByMergedTrackGroup.get(v14_4.getTrackGroup())))));
                }
                v12_0++;
            }
            int v5_7 = v10_2;
            long v18 = this.periods[v10_2].selectTracks(v11, p22, v13, p24, v15);
            if (v5_7 != 0) {
                if (v18 != v15) {
                    throw new IllegalStateException("Children enabled at different positions.");
                }
            } else {
                v15 = v18;
            }
            int v8_11 = 0;
            int v10_4 = 0;
            while (v8_11 < p21.length) {
                if (v4_1[v8_11] != v5_7) {
                    if (v3_2[v8_11] == v5_7) {
                        int v14_7;
                        if (v13[v8_11] != null) {
                            v14_7 = 0;
                        } else {
                            v14_7 = 1;
                        }
                        S3.v.checkState(v14_7);
                    }
                } else {
                    int v10_7 = ((androidx.media3.exoplayer.source.SampleStream) S3.v.checkNotNull(v13[v8_11]));
                    v7_3[v8_11] = v13[v8_11];
                    this.streamPeriodIndices.put(v10_7, Integer.valueOf(v5_7));
                    v10_4 = 1;
                }
                v8_11++;
            }
            if (v10_4 != 0) {
                v9_3.add(this.periods[v5_7]);
            }
            v10_2 = (v5_7 + 1);
            v5_8 = 0;
        }
        IllegalStateException v1_1 = v5_8;
        System.arraycopy(v7_3, v1_1, p23, v1_1, v6_1);
        IllegalStateException v1_2 = new androidx.media3.exoplayer.source.MediaPeriod[v1_1];
        this.enabledPeriods = ((androidx.media3.exoplayer.source.MediaPeriod[]) v9_3.toArray(v1_2));
        this.compositeSequenceableLoader = this.compositeSequenceableLoaderFactory.create(v9_3, com.google.common.collect.B.transform(v9_3, new androidx.media3.exoplayer.source.k(0)));
        return v15;
    }
}
