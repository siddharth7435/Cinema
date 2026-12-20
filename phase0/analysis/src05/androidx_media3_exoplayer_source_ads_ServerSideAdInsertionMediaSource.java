package androidx.media3.exoplayer.source.ads;
public final class ServerSideAdInsertionMediaSource extends androidx.media3.exoplayer.source.BaseMediaSource implements androidx.media3.exoplayer.source.MediaSource$MediaSourceCaller, androidx.media3.exoplayer.source.MediaSourceEventListener, androidx.media3.exoplayer.drm.DrmSessionEventListener {
    private final androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$AdPlaybackStateUpdater adPlaybackStateUpdater;
    private com.google.common.collect.ImmutableMap adPlaybackStates;
    private final androidx.media3.exoplayer.drm.DrmSessionEventListener$EventDispatcher drmEventDispatcherWithoutId;
    private androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$SharedMediaPeriod lastUsedMediaPeriod;
    private final T3.G mediaPeriods;
    private final androidx.media3.exoplayer.source.MediaSource mediaSource;
    private final androidx.media3.exoplayer.source.MediaSourceEventListener$EventDispatcher mediaSourceEventDispatcherWithoutId;
    private android.os.Handler playbackHandler;

    public ServerSideAdInsertionMediaSource(androidx.media3.exoplayer.source.MediaSource p1, androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$AdPlaybackStateUpdater p2)
    {
        this.mediaSource = p1;
        this.adPlaybackStateUpdater = p2;
        this.mediaPeriods = com.google.common.collect.ArrayListMultimap.create();
        this.adPlaybackStates = com.google.common.collect.ImmutableMap.of();
        this.mediaSourceEventDispatcherWithoutId = this.createEventDispatcher(0);
        this.drmEventDispatcherWithoutId = this.createDrmEventDispatcher(0);
        return;
    }

    public static synthetic void a(androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource p0, com.google.common.collect.ImmutableMap p1, androidx.media3.common.Timeline p2)
    {
        p0.lambda$setAdPlaybackStates$0(p1, p2);
        return;
    }

    public static synthetic long access$300(androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$MediaPeriodImpl p0, androidx.media3.common.AdPlaybackState p1)
    {
        return androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource.getMediaPeriodEndPositionUs(p0, p1);
    }

    public static synthetic androidx.media3.exoplayer.source.MediaLoadData access$400(androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$MediaPeriodImpl p0, androidx.media3.exoplayer.source.MediaLoadData p1, androidx.media3.common.AdPlaybackState p2)
    {
        return androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource.correctMediaLoadData(p0, p1, p2);
    }

    private static androidx.media3.exoplayer.source.MediaLoadData correctMediaLoadData(androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$MediaPeriodImpl p10, androidx.media3.exoplayer.source.MediaLoadData p11, androidx.media3.common.AdPlaybackState p12)
    {
        return new androidx.media3.exoplayer.source.MediaLoadData(p11.dataType, p11.trackType, p11.trackFormat, p11.trackSelectionReason, p11.trackSelectionData, androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource.correctMediaLoadDataPositionMs(p11.mediaStartTimeMs, p10, p12), androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource.correctMediaLoadDataPositionMs(p11.mediaEndTimeMs, p10, p12));
    }

    private static long correctMediaLoadDataPositionMs(long p3, androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$MediaPeriodImpl p5, androidx.media3.common.AdPlaybackState p6)
    {
        if (p3 != -9223372036854775807) {
            long v3_1;
            long v3_3 = androidx.media3.common.util.Util.msToUs(p3);
            int v5_2 = p5.mediaPeriodId;
            if (!v5_2.isAd()) {
                v3_1 = androidx.media3.exoplayer.source.ads.ServerSideAdInsertionUtil.getMediaPeriodPositionUsForContent(v3_3, -1, p6);
            } else {
                v3_1 = androidx.media3.exoplayer.source.ads.ServerSideAdInsertionUtil.getMediaPeriodPositionUsForAd(v3_3, v5_2.adGroupIndex, v5_2.adIndexInAdGroup, p6);
            }
            return androidx.media3.common.util.Util.usToMs(v3_1);
        } else {
            return -9223372036854775807;
        }
    }

    private static long getMediaPeriodEndPositionUs(androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$MediaPeriodImpl p4, androidx.media3.common.AdPlaybackState p5)
    {
        long v4_1 = p4.mediaPeriodId;
        if (!v4_1.isAd()) {
            long v4_6 = v4_1.nextAdGroupIndex;
            if (v4_6 != -1) {
                long v4_2 = p5.getAdGroup(v4_6).timeUs;
                if (v4_2 != -9223372036854775808) {
                    return v4_2;
                } else {
                    return 9223372036854775807;
                }
            } else {
                return 9223372036854775807;
            }
        } else {
            long[] v5_1 = p5.getAdGroup(v4_1.adGroupIndex);
            if (v5_1.count != -1) {
                return v5_1.durationsUs[v4_1.adIndexInAdGroup];
            } else {
                return 0;
            }
        }
    }

    private androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$MediaPeriodImpl getMediaPeriodForEvent(androidx.media3.exoplayer.source.MediaSource$MediaPeriodId p6, androidx.media3.exoplayer.source.MediaLoadData p7, boolean p8)
    {
        if (p6 != null) {
            androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$MediaPeriodImpl v6_1 = this.mediaPeriods.get(new android.util.Pair(Long.valueOf(p6.windowSequenceNumber), p6.periodUid));
            if (!v6_1.isEmpty()) {
                if (p8 == 0) {
                    int v0_1 = 0;
                    while (v0_1 < v6_1.size()) {
                        androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$MediaPeriodImpl v1_5 = ((androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$SharedMediaPeriod) v6_1.get(v0_1)).getMediaPeriodForEvent(p7);
                        if (v1_5 == null) {
                            v0_1++;
                        } else {
                            return v1_5;
                        }
                    }
                    return ((androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$MediaPeriodImpl) androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$SharedMediaPeriod.access$200(((androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$SharedMediaPeriod) v6_1.get(0))).get(0));
                } else {
                    androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$MediaPeriodImpl v6_8 = ((androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$SharedMediaPeriod) T3.A.getLast(v6_1));
                    if (androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$SharedMediaPeriod.access$100(v6_8) == null) {
                        return ((androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$MediaPeriodImpl) T3.A.getLast(androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$SharedMediaPeriod.access$200(v6_8)));
                    } else {
                        return androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$SharedMediaPeriod.access$100(v6_8);
                    }
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private synthetic void lambda$setAdPlaybackStates$0(com.google.common.collect.ImmutableMap p4, androidx.media3.common.Timeline p5)
    {
        androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$ServerSideAdInsertionTimeline v0_7 = this.mediaPeriods.values().iterator();
        while (v0_7.hasNext()) {
            androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$SharedMediaPeriod v1_2 = ((androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$SharedMediaPeriod) v0_7.next());
            androidx.media3.common.AdPlaybackState v2_2 = ((androidx.media3.common.AdPlaybackState) p4.get(androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$SharedMediaPeriod.access$000(v1_2)));
            if (v2_2 != null) {
                v1_2.updateAdPlaybackState(v2_2);
            }
        }
        androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$ServerSideAdInsertionTimeline v0_8 = this.lastUsedMediaPeriod;
        if (v0_8 != null) {
            androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$ServerSideAdInsertionTimeline v0_3 = ((androidx.media3.common.AdPlaybackState) p4.get(androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$SharedMediaPeriod.access$000(v0_8)));
            if (v0_3 != null) {
                this.lastUsedMediaPeriod.updateAdPlaybackState(v0_3);
            }
        }
        this.adPlaybackStates = p4;
        this.refreshSourceInfo(new androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$ServerSideAdInsertionTimeline(p5, p4));
        return;
    }

    private void releaseLastUsedMediaPeriod()
    {
        int v0_0 = this.lastUsedMediaPeriod;
        if (v0_0 != 0) {
            v0_0.release(this.mediaSource);
            this.lastUsedMediaPeriod = 0;
        }
        return;
    }

    public boolean canUpdateMediaItem(androidx.media3.common.MediaItem p2)
    {
        return this.mediaSource.canUpdateMediaItem(p2);
    }

    public androidx.media3.exoplayer.source.MediaPeriod createPeriod(androidx.media3.exoplayer.source.MediaSource$MediaPeriodId p12, androidx.media3.exoplayer.upstream.Allocator p13, long p14)
    {
        androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$SharedMediaPeriod v1_1;
        androidx.media3.exoplayer.source.MediaSourceEventListener$EventDispatcher v0_1 = new android.util.Pair(Long.valueOf(p12.windowSequenceNumber), p12.periodUid);
        androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$SharedMediaPeriod v1_14 = this.lastUsedMediaPeriod;
        int v3_1 = 0;
        if (v1_14 == null) {
            v1_1 = 0;
        } else {
            if (!androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$SharedMediaPeriod.access$000(v1_14).equals(p12.periodUid)) {
                this.lastUsedMediaPeriod.release(this.mediaSource);
                v1_1 = 0;
            } else {
                v1_1 = this.lastUsedMediaPeriod;
                this.mediaPeriods.put(v0_1, v1_1);
                v3_1 = 1;
            }
            this.lastUsedMediaPeriod = 0;
        }
        if (v1_1 == null) {
            v1_1 = ((androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$SharedMediaPeriod) T3.A.getLast(this.mediaPeriods.get(v0_1), 0));
            if ((v1_1 == null) || (!v1_1.canReuseMediaPeriod(p12, p14))) {
                androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$SharedMediaPeriod v1_13 = ((androidx.media3.common.AdPlaybackState) S3.v.checkNotNull(((androidx.media3.common.AdPlaybackState) this.adPlaybackStates.get(p12.periodUid))));
                androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$SharedMediaPeriod v2_4 = new androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$SharedMediaPeriod(this.mediaSource.createPeriod(new androidx.media3.exoplayer.source.MediaSource$MediaPeriodId(p12.periodUid, p12.windowSequenceNumber), p13, androidx.media3.exoplayer.source.ads.ServerSideAdInsertionUtil.getStreamPositionUs(p14, p12, v1_13)), p12.periodUid, v1_13);
                this.mediaPeriods.put(v0_1, v2_4);
                v1_1 = v2_4;
            }
        }
        T3.G v13_4 = new androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$MediaPeriodImpl(v1_1, p12, this.createEventDispatcher(p12), this.createDrmEventDispatcher(p12));
        v1_1.add(v13_4);
        if ((v3_1 != 0) && (v1_1.trackSelections.length > 0)) {
            v13_4.seekToUs(p14);
        }
        return v13_4;
    }

    public void disableInternal()
    {
        this.releaseLastUsedMediaPeriod();
        this.mediaSource.disable(this);
        return;
    }

    public void enableInternal()
    {
        this.mediaSource.enable(this);
        return;
    }

    public androidx.media3.common.MediaItem getMediaItem()
    {
        return this.mediaSource.getMediaItem();
    }

    public void maybeThrowSourceInfoRefreshError()
    {
        this.mediaSource.maybeThrowSourceInfoRefreshError();
        return;
    }

    public void onDownstreamFormatChanged(int p3, androidx.media3.exoplayer.source.MediaSource$MediaPeriodId p4, androidx.media3.exoplayer.source.MediaLoadData p5)
    {
        androidx.media3.exoplayer.source.MediaLoadData v3_2 = this.getMediaPeriodForEvent(p4, p5, 0);
        if (v3_2 != null) {
            v3_2.sharedPeriod.onDownstreamFormatChanged(v3_2, p5);
            v3_2.mediaSourceEventDispatcher.downstreamFormatChanged(androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource.correctMediaLoadData(v3_2, p5, ((androidx.media3.common.AdPlaybackState) S3.v.checkNotNull(((androidx.media3.common.AdPlaybackState) this.adPlaybackStates.get(v3_2.mediaPeriodId.periodUid))))));
            return;
        } else {
            this.mediaSourceEventDispatcherWithoutId.downstreamFormatChanged(p5);
            return;
        }
    }

    public final synthetic void onDrmKeysLoaded(int p1, androidx.media3.exoplayer.source.MediaSource$MediaPeriodId p2)
    {
        androidx.media3.exoplayer.drm.f.a(this, p1, p2);
        return;
    }

    public void onDrmKeysLoaded(int p2, androidx.media3.exoplayer.source.MediaSource$MediaPeriodId p3, androidx.media3.exoplayer.drm.KeyRequestInfo p4)
    {
        androidx.media3.exoplayer.drm.DrmSessionEventListener$EventDispatcher v2_1 = this.getMediaPeriodForEvent(p3, 0, 0);
        if (v2_1 != null) {
            v2_1.drmEventDispatcher.drmKeysLoaded(p4);
            return;
        } else {
            this.drmEventDispatcherWithoutId.drmKeysLoaded(p4);
            return;
        }
    }

    public void onDrmKeysRemoved(int p2, androidx.media3.exoplayer.source.MediaSource$MediaPeriodId p3)
    {
        androidx.media3.exoplayer.drm.DrmSessionEventListener$EventDispatcher v2_1 = this.getMediaPeriodForEvent(p3, 0, 0);
        if (v2_1 != null) {
            v2_1.drmEventDispatcher.drmKeysRemoved();
            return;
        } else {
            this.drmEventDispatcherWithoutId.drmKeysRemoved();
            return;
        }
    }

    public void onDrmKeysRestored(int p2, androidx.media3.exoplayer.source.MediaSource$MediaPeriodId p3)
    {
        androidx.media3.exoplayer.drm.DrmSessionEventListener$EventDispatcher v2_1 = this.getMediaPeriodForEvent(p3, 0, 0);
        if (v2_1 != null) {
            v2_1.drmEventDispatcher.drmKeysRestored();
            return;
        } else {
            this.drmEventDispatcherWithoutId.drmKeysRestored();
            return;
        }
    }

    public void onDrmSessionAcquired(int p2, androidx.media3.exoplayer.source.MediaSource$MediaPeriodId p3, int p4)
    {
        androidx.media3.exoplayer.drm.DrmSessionEventListener$EventDispatcher v2_1 = this.getMediaPeriodForEvent(p3, 0, 1);
        if (v2_1 != null) {
            v2_1.drmEventDispatcher.drmSessionAcquired(p4);
            return;
        } else {
            this.drmEventDispatcherWithoutId.drmSessionAcquired(p4);
            return;
        }
    }

    public void onDrmSessionManagerError(int p2, androidx.media3.exoplayer.source.MediaSource$MediaPeriodId p3, Exception p4)
    {
        androidx.media3.exoplayer.drm.DrmSessionEventListener$EventDispatcher v2_1 = this.getMediaPeriodForEvent(p3, 0, 0);
        if (v2_1 != null) {
            v2_1.drmEventDispatcher.drmSessionManagerError(p4);
            return;
        } else {
            this.drmEventDispatcherWithoutId.drmSessionManagerError(p4);
            return;
        }
    }

    public void onDrmSessionReleased(int p2, androidx.media3.exoplayer.source.MediaSource$MediaPeriodId p3)
    {
        androidx.media3.exoplayer.drm.DrmSessionEventListener$EventDispatcher v2_1 = this.getMediaPeriodForEvent(p3, 0, 0);
        if (v2_1 != null) {
            v2_1.drmEventDispatcher.drmSessionReleased();
            return;
        } else {
            this.drmEventDispatcherWithoutId.drmSessionReleased();
            return;
        }
    }

    public void onLoadCanceled(int p3, androidx.media3.exoplayer.source.MediaSource$MediaPeriodId p4, androidx.media3.exoplayer.source.LoadEventInfo p5, androidx.media3.exoplayer.source.MediaLoadData p6)
    {
        androidx.media3.exoplayer.source.MediaLoadData v3_2 = this.getMediaPeriodForEvent(p4, p6, 1);
        if (v3_2 != null) {
            v3_2.sharedPeriod.onLoadFinished(p5);
            v3_2.mediaSourceEventDispatcher.loadCanceled(p5, androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource.correctMediaLoadData(v3_2, p6, ((androidx.media3.common.AdPlaybackState) S3.v.checkNotNull(((androidx.media3.common.AdPlaybackState) this.adPlaybackStates.get(v3_2.mediaPeriodId.periodUid))))));
            return;
        } else {
            this.mediaSourceEventDispatcherWithoutId.loadCanceled(p5, p6);
            return;
        }
    }

    public void onLoadCompleted(int p3, androidx.media3.exoplayer.source.MediaSource$MediaPeriodId p4, androidx.media3.exoplayer.source.LoadEventInfo p5, androidx.media3.exoplayer.source.MediaLoadData p6)
    {
        androidx.media3.exoplayer.source.MediaLoadData v3_2 = this.getMediaPeriodForEvent(p4, p6, 1);
        if (v3_2 != null) {
            v3_2.sharedPeriod.onLoadFinished(p5);
            v3_2.mediaSourceEventDispatcher.loadCompleted(p5, androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource.correctMediaLoadData(v3_2, p6, ((androidx.media3.common.AdPlaybackState) S3.v.checkNotNull(((androidx.media3.common.AdPlaybackState) this.adPlaybackStates.get(v3_2.mediaPeriodId.periodUid))))));
            return;
        } else {
            this.mediaSourceEventDispatcherWithoutId.loadCompleted(p5, p6);
            return;
        }
    }

    public void onLoadError(int p3, androidx.media3.exoplayer.source.MediaSource$MediaPeriodId p4, androidx.media3.exoplayer.source.LoadEventInfo p5, androidx.media3.exoplayer.source.MediaLoadData p6, java.io.IOException p7, boolean p8)
    {
        androidx.media3.exoplayer.source.MediaLoadData v3_2 = this.getMediaPeriodForEvent(p4, p6, 1);
        if (v3_2 != null) {
            if (p8) {
                v3_2.sharedPeriod.onLoadFinished(p5);
            }
            v3_2.mediaSourceEventDispatcher.loadError(p5, androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource.correctMediaLoadData(v3_2, p6, ((androidx.media3.common.AdPlaybackState) S3.v.checkNotNull(((androidx.media3.common.AdPlaybackState) this.adPlaybackStates.get(v3_2.mediaPeriodId.periodUid))))), p7, p8);
            return;
        } else {
            this.mediaSourceEventDispatcherWithoutId.loadError(p5, p6, p7, p8);
            return;
        }
    }

    public void onLoadStarted(int p3, androidx.media3.exoplayer.source.MediaSource$MediaPeriodId p4, androidx.media3.exoplayer.source.LoadEventInfo p5, androidx.media3.exoplayer.source.MediaLoadData p6, int p7)
    {
        if (p7 == null) {
            androidx.media3.exoplayer.source.MediaLoadData v3_3 = this.getMediaPeriodForEvent(p4, p6, 1);
            if (v3_3 != null) {
                v3_3.sharedPeriod.onLoadStarted(p5, p6);
                v3_3.mediaSourceEventDispatcher.loadStarted(p5, androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource.correctMediaLoadData(v3_3, p6, ((androidx.media3.common.AdPlaybackState) S3.v.checkNotNull(((androidx.media3.common.AdPlaybackState) this.adPlaybackStates.get(v3_3.mediaPeriodId.periodUid))))), 0);
            } else {
                this.mediaSourceEventDispatcherWithoutId.loadStarted(p5, p6, 0);
                return;
            }
        }
        return;
    }

    public void onSourceInfoRefreshed(androidx.media3.exoplayer.source.MediaSource p2, androidx.media3.common.Timeline p3)
    {
        androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$ServerSideAdInsertionTimeline v2_0 = this.adPlaybackStateUpdater;
        if (((v2_0 == null) || (!v2_0.onAdPlaybackStateUpdateRequested(p3))) && (!this.adPlaybackStates.isEmpty())) {
            this.refreshSourceInfo(new androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$ServerSideAdInsertionTimeline(p3, this.adPlaybackStates));
        }
        return;
    }

    public void onUpstreamDiscarded(int p3, androidx.media3.exoplayer.source.MediaSource$MediaPeriodId p4, androidx.media3.exoplayer.source.MediaLoadData p5)
    {
        androidx.media3.exoplayer.source.MediaLoadData v3_3 = this.getMediaPeriodForEvent(p4, p5, 0);
        if (v3_3 != null) {
            v3_3.mediaSourceEventDispatcher.upstreamDiscarded(androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource.correctMediaLoadData(v3_3, p5, ((androidx.media3.common.AdPlaybackState) S3.v.checkNotNull(((androidx.media3.common.AdPlaybackState) this.adPlaybackStates.get(v3_3.mediaPeriodId.periodUid))))));
            return;
        } else {
            this.mediaSourceEventDispatcherWithoutId.upstreamDiscarded(p5);
            return;
        }
    }

    public void prepareSourceInternal(androidx.media3.datasource.TransferListener p3)
    {
        androidx.media3.exoplayer.source.MediaSource v0_0 = androidx.media3.common.util.Util.createHandlerForCurrentLooper();
        this.playbackHandler = v0_0;
        this.mediaSource.addEventListener(v0_0, this);
        this.mediaSource.addDrmEventListener(v0_0, this);
        this.mediaSource.prepareSource(this, p3, this.getPlayerId());
        return;
    }

    public void releasePeriod(androidx.media3.exoplayer.source.MediaPeriod p5)
    {
        ((androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$MediaPeriodImpl) p5).sharedPeriod.remove(((androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$MediaPeriodImpl) p5));
        if (((androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$MediaPeriodImpl) p5).sharedPeriod.isUnused()) {
            this.mediaPeriods.remove(new android.util.Pair(Long.valueOf(((androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$MediaPeriodImpl) p5).mediaPeriodId.windowSequenceNumber), ((androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$MediaPeriodImpl) p5).mediaPeriodId.periodUid), ((androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$MediaPeriodImpl) p5).sharedPeriod);
            if (!this.mediaPeriods.isEmpty()) {
                ((androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$MediaPeriodImpl) p5).sharedPeriod.release(this.mediaSource);
            } else {
                this.lastUsedMediaPeriod = ((androidx.media3.exoplayer.source.ads.ServerSideAdInsertionMediaSource$MediaPeriodImpl) p5).sharedPeriod;
                return;
            }
        }
        return;
    }

    public void releaseSourceInternal()
    {
        this.releaseLastUsedMediaPeriod();
        this.playbackHandler = 0;
        this.mediaSource.releaseSource(this);
        this.mediaSource.removeEventListener(this);
        this.mediaSource.removeDrmEventListener(this);
        return;
    }

    public void setAdPlaybackStates(com.google.common.collect.ImmutableMap p14, androidx.media3.common.Timeline p15)
    {
        S3.v.checkArgument((p14.isEmpty() ^ 1));
        android.os.Handler v0_4 = S3.v.checkNotNull(((androidx.media3.common.AdPlaybackState) p14.values().asList().get(0)).adsId);
        T3.x0 v3_1 = p14.entrySet().iterator();
        while (v3_1.hasNext()) {
            androidx.media3.common.AdPlaybackState v4_2 = ((java.util.Map$Entry) v3_1.next());
            androidx.media3.common.AdPlaybackState v5_0 = v4_2.getKey();
            androidx.media3.common.AdPlaybackState v4_4 = ((androidx.media3.common.AdPlaybackState) v4_2.getValue());
            S3.v.checkArgument(java.util.Objects.equals(v0_4, v4_4.adsId));
            androidx.media3.common.AdPlaybackState v5_2 = ((androidx.media3.common.AdPlaybackState) this.adPlaybackStates.get(v5_0));
            if (v5_2 != null) {
                int v6_3 = v4_4.removedAdGroupCount;
                while (v6_3 < v4_4.adGroupCount) {
                    int v7_1 = v4_4.getAdGroup(v6_3);
                    S3.v.checkArgument(v7_1.isServerSideInserted);
                    if ((v6_3 < v5_2.adGroupCount) && (androidx.media3.exoplayer.source.ads.ServerSideAdInsertionUtil.getAdCountInGroup(v4_4, v6_3) < androidx.media3.exoplayer.source.ads.ServerSideAdInsertionUtil.getAdCountInGroup(v5_2, v6_3))) {
                        long v9_4;
                        int v8_4 = v4_4.getAdGroup((v6_3 + 1));
                        if ((v7_1.contentResumeOffsetUs + v8_4.contentResumeOffsetUs) != v5_2.getAdGroup(v6_3).contentResumeOffsetUs) {
                            v9_4 = 0;
                        } else {
                            v9_4 = 1;
                        }
                        int v8_6;
                        S3.v.checkArgument(v9_4);
                        if ((v7_1.timeUs + v7_1.contentResumeOffsetUs) != v8_4.timeUs) {
                            v8_6 = 0;
                        } else {
                            v8_6 = 1;
                        }
                        S3.v.checkArgument(v8_6);
                    }
                    if (v7_1.timeUs == -9223372036854775808) {
                        int v7_5;
                        if (androidx.media3.exoplayer.source.ads.ServerSideAdInsertionUtil.getAdCountInGroup(v4_4, v6_3) != 0) {
                            v7_5 = 0;
                        } else {
                            v7_5 = 1;
                        }
                        S3.v.checkArgument(v7_5);
                    }
                    v6_3++;
                }
            }
        }
        android.os.Handler v0_5 = this.playbackHandler;
        if (v0_5 != null) {
            v0_5.post(new androidx.media3.exoplayer.source.ads.d(this, p14, p15, 1));
        } else {
            this.adPlaybackStates = p14;
        }
        return;
    }

    public void updateMediaItem(androidx.media3.common.MediaItem p2)
    {
        this.mediaSource.updateMediaItem(p2);
        return;
    }
}
