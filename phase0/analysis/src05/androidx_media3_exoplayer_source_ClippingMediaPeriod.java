package androidx.media3.exoplayer.source;
public final class ClippingMediaPeriod implements androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.MediaPeriod$Callback {
    private androidx.media3.exoplayer.source.MediaPeriod$Callback callback;
    private androidx.media3.exoplayer.source.ClippingMediaSource$IllegalClippingException clippingError;
    long endUs;
    private long lastReportedDiscontinuityUs;
    public final androidx.media3.exoplayer.source.MediaPeriod mediaPeriod;
    private long pendingInitialDiscontinuityPositionUs;
    private androidx.media3.exoplayer.source.ClippingMediaPeriod$ClippingSampleStream[] sampleStreams;
    long startUs;

    public ClippingMediaPeriod(androidx.media3.exoplayer.source.MediaPeriod p3, boolean p4, long p5, long p7)
    {
        long v3_3;
        this.mediaPeriod = p3;
        long v3_2 = new androidx.media3.exoplayer.source.ClippingMediaPeriod$ClippingSampleStream[0];
        this.sampleStreams = v3_2;
        if (!p4) {
            v3_3 = -9223372036854775807;
        } else {
            v3_3 = p5;
        }
        this.pendingInitialDiscontinuityPositionUs = v3_3;
        this.lastReportedDiscontinuityUs = -9223372036854775807;
        this.startUs = p5;
        this.endUs = p7;
        return;
    }

    private androidx.media3.exoplayer.SeekParameters clipSeekParameters(long p9, androidx.media3.exoplayer.SeekParameters p11)
    {
        long v9_1;
        long v0_1 = androidx.media3.common.util.Util.constrainValue(p11.toleranceBeforeUs, 0, (p9 - this.startUs));
        long v4_2 = this.endUs;
        if (v4_2 != -9223372036854775808) {
            v9_1 = (v4_2 - p9);
        } else {
            v9_1 = 9223372036854775807;
        }
        long v9_2 = androidx.media3.common.util.Util.constrainValue(p11.toleranceAfterUs, 0, v9_1);
        if ((v0_1 != p11.toleranceBeforeUs) || (v9_2 != p11.toleranceAfterUs)) {
            return new androidx.media3.exoplayer.SeekParameters(v0_1, v9_2);
        } else {
            return p11;
        }
    }

    private static long enforceClippingRange(long p0, long p2, long p4)
    {
        long v0_1 = Math.max(p0, p2);
        if (p4 != -9223372036854775808) {
            v0_1 = Math.min(v0_1, p4);
        }
        return v0_1;
    }

    private static boolean shouldKeepInitialDiscontinuity(long p2, long p4, androidx.media3.exoplayer.trackselection.ExoTrackSelection[] p6)
    {
        if (p2 >= p4) {
            if (p2 != 0) {
                int v2_2 = p6.length;
                int v4_2 = 0;
                while (v4_2 < v2_2) {
                    boolean v0_0 = p6[v4_2];
                    if (v0_0) {
                        boolean v0_1 = v0_0.getSelectedFormat();
                        if (!androidx.media3.common.MimeTypes.allSamplesAreSyncSamples(v0_1.sampleMimeType, v0_1.codecs)) {
                            return 1;
                        }
                    }
                    v4_2++;
                }
            }
            return 0;
        } else {
            return 1;
        }
    }

    public boolean continueLoading(androidx.media3.exoplayer.LoadingInfo p2)
    {
        return this.mediaPeriod.continueLoading(p2);
    }

    public void discardBuffer(long p2, boolean p4)
    {
        this.mediaPeriod.discardBuffer(p2, p4);
        return;
    }

    public long getAdjustedSeekPositionUs(long p4, androidx.media3.exoplayer.SeekParameters p6)
    {
        androidx.media3.exoplayer.source.MediaPeriod v0_0 = this.startUs;
        if (p4 != v0_0) {
            return this.mediaPeriod.getAdjustedSeekPositionUs(p4, this.clipSeekParameters(p4, p6));
        } else {
            return v0_0;
        }
    }

    public long getBufferedPositionUs()
    {
        long v0_1 = this.mediaPeriod.getBufferedPositionUs();
        if (v0_1 != -9223372036854775808) {
            long v4_1 = this.endUs;
            if ((v4_1 == -9223372036854775808) || (v0_1 < v4_1)) {
                return v0_1;
            }
        }
        return -9223372036854775808;
    }

    public long getNextLoadPositionUs()
    {
        long v0_1 = this.mediaPeriod.getNextLoadPositionUs();
        if (v0_1 != -9223372036854775808) {
            long v4_1 = this.endUs;
            if ((v4_1 == -9223372036854775808) || (v0_1 < v4_1)) {
                return v0_1;
            }
        }
        return -9223372036854775808;
    }

    public java.util.List getStreamKeys(java.util.List p2)
    {
        return this.mediaPeriod.getStreamKeys(p2);
    }

    public androidx.media3.exoplayer.source.TrackGroupArray getTrackGroups()
    {
        return this.mediaPeriod.getTrackGroups();
    }

    public boolean isLoading()
    {
        return this.mediaPeriod.isLoading();
    }

    public boolean isPendingInitialDiscontinuity()
    {
        if (this.pendingInitialDiscontinuityPositionUs == -9223372036854775807) {
            return 0;
        } else {
            return 1;
        }
    }

    public void maybeThrowPrepareError()
    {
        androidx.media3.exoplayer.source.MediaPeriod v0_0 = this.clippingError;
        if (v0_0 != null) {
            throw v0_0;
        } else {
            this.mediaPeriod.maybeThrowPrepareError();
            return;
        }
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

    public void onPrepared(androidx.media3.exoplayer.source.MediaPeriod p1)
    {
        if (this.clippingError == null) {
            ((androidx.media3.exoplayer.source.MediaPeriod$Callback) S3.v.checkNotNull(this.callback)).onPrepared(this);
            return;
        } else {
            return;
        }
    }

    public void prepare(androidx.media3.exoplayer.source.MediaPeriod$Callback p1, long p2)
    {
        this.callback = p1;
        this.mediaPeriod.prepare(this, p2);
        return;
    }

    public long readDiscontinuity()
    {
        if (!this.isPendingInitialDiscontinuity()) {
            long v3_2 = this.mediaPeriod.readDiscontinuity();
            if (v3_2 != -9223372036854775807) {
                long v3_0 = androidx.media3.exoplayer.source.ClippingMediaPeriod.enforceClippingRange(v3_2, this.startUs, this.endUs);
                if (v3_0 != this.lastReportedDiscontinuityUs) {
                    this.lastReportedDiscontinuityUs = v3_0;
                    return v3_0;
                } else {
                    return -9223372036854775807;
                }
            } else {
                return -9223372036854775807;
            }
        } else {
            long v3_1 = this.pendingInitialDiscontinuityPositionUs;
            this.pendingInitialDiscontinuityPositionUs = -9223372036854775807;
            this.lastReportedDiscontinuityUs = v3_1;
            long v5_1 = this.readDiscontinuity();
            if (v5_1 == -9223372036854775807) {
                return v3_1;
            } else {
                return v5_1;
            }
        }
    }

    public void reevaluateBuffer(long p2)
    {
        this.mediaPeriod.reevaluateBuffer(p2);
        return;
    }

    public long seekToUs(long p8)
    {
        this.pendingInitialDiscontinuityPositionUs = -9223372036854775807;
        androidx.media3.exoplayer.source.MediaPeriod v0_1 = this.sampleStreams;
        long v1_0 = v0_1.length;
        int v2 = 0;
        while (v2 < v1_0) {
            long v3_0 = v0_1[v2];
            if (v3_0 != 0) {
                v3_0.clearSentEos();
            }
            v2++;
        }
        return androidx.media3.exoplayer.source.ClippingMediaPeriod.enforceClippingRange(this.mediaPeriod.seekToUs(p8), this.startUs, this.endUs);
    }

    public long selectTracks(androidx.media3.exoplayer.trackselection.ExoTrackSelection[] p18, boolean[] p19, androidx.media3.exoplayer.source.SampleStream[] p20, boolean[] p21, long p22)
    {
        int v2_1 = new androidx.media3.exoplayer.source.ClippingMediaPeriod$ClippingSampleStream[p20.length];
        this.sampleStreams = v2_1;
        androidx.media3.exoplayer.source.SampleStream[] v6 = new androidx.media3.exoplayer.source.SampleStream[p20.length];
        int v2_3 = 0;
        int v3_3 = 0;
        while(true) {
            androidx.media3.exoplayer.source.SampleStream v10 = 0;
            if (v3_3 >= p20.length) {
                break;
            }
            androidx.media3.exoplayer.source.ClippingMediaPeriod$ClippingSampleStream v5_10 = ((androidx.media3.exoplayer.source.ClippingMediaPeriod$ClippingSampleStream) p20[v3_3]);
            this.sampleStreams[v3_3] = v5_10;
            if (v5_10 != null) {
                v10 = v5_10.childStream;
            }
            v6[v3_3] = v10;
            v3_3++;
        }
        androidx.media3.exoplayer.source.ClippingMediaPeriod$ClippingSampleStream[] v7_1;
        long v11 = this.mediaPeriod.selectTracks(p18, p19, v6, p21, p22);
        int v3_2 = androidx.media3.exoplayer.source.ClippingMediaPeriod.enforceClippingRange(v11, p22, this.endUs);
        if ((!this.isPendingInitialDiscontinuity()) || (!androidx.media3.exoplayer.source.ClippingMediaPeriod.shouldKeepInitialDiscontinuity(v11, p22, p18))) {
            v7_1 = -9223372036854775807;
        } else {
            v7_1 = v3_2;
        }
        this.pendingInitialDiscontinuityPositionUs = v7_1;
        while (v2_3 < p20.length) {
            androidx.media3.exoplayer.source.ClippingMediaPeriod$ClippingSampleStream v5_5 = v6[v2_3];
            if (v5_5 != null) {
                androidx.media3.exoplayer.source.ClippingMediaPeriod$ClippingSampleStream[] v7_2 = this.sampleStreams;
                androidx.media3.exoplayer.source.ClippingMediaPeriod$ClippingSampleStream v8_1 = v7_2[v2_3];
                if ((v8_1 == null) || (v8_1.childStream != v5_5)) {
                    v7_2[v2_3] = new androidx.media3.exoplayer.source.ClippingMediaPeriod$ClippingSampleStream(this, v5_5);
                }
            } else {
                this.sampleStreams[v2_3] = 0;
            }
            p20[v2_3] = this.sampleStreams[v2_3];
            v2_3++;
        }
        return v3_2;
    }

    public void setClippingError(androidx.media3.exoplayer.source.ClippingMediaSource$IllegalClippingException p1)
    {
        this.clippingError = p1;
        return;
    }

    public void updateClipping(long p1, long p3)
    {
        this.startUs = p1;
        this.endUs = p3;
        return;
    }
}
