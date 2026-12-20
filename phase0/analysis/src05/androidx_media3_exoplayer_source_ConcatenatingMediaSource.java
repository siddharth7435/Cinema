package androidx.media3.exoplayer.source;
public final class ConcatenatingMediaSource extends androidx.media3.exoplayer.source.CompositeMediaSource {
    private static final int MSG_ADD = 1;
    private static final int MSG_MOVE = 3;
    private static final int MSG_ON_COMPLETION = 6;
    private static final int MSG_REMOVE = 2;
    private static final int MSG_SET_SHUFFLE_ORDER = 4;
    private static final int MSG_UPDATE_TIMELINE = 5;
    private static final androidx.media3.common.MediaItem PLACEHOLDER_MEDIA_ITEM;
    private final java.util.Set enabledMediaSourceHolders;
    private final boolean isAtomic;
    private final java.util.IdentityHashMap mediaSourceByMediaPeriod;
    private final java.util.Map mediaSourceByUid;
    private final java.util.List mediaSourceHolders;
    private final java.util.List mediaSourcesPublic;
    private java.util.Set nextTimelineUpdateOnCompletionActions;
    private final java.util.Set pendingOnCompletionActions;
    private android.os.Handler playbackThreadHandler;
    private androidx.media3.exoplayer.source.ShuffleOrder shuffleOrder;
    private boolean timelineUpdateScheduled;
    private final boolean useLazyPreparation;

    static ConcatenatingMediaSource()
    {
        androidx.media3.exoplayer.source.ConcatenatingMediaSource.PLACEHOLDER_MEDIA_ITEM = new androidx.media3.common.MediaItem$Builder().setUri(android.net.Uri.EMPTY).build();
        return;
    }

    public varargs ConcatenatingMediaSource(boolean p2, androidx.media3.exoplayer.source.ShuffleOrder p3, androidx.media3.exoplayer.source.MediaSource[] p4)
    {
        this(p2, 0, p3, p4);
        return;
    }

    public varargs ConcatenatingMediaSource(boolean p4, boolean p5, androidx.media3.exoplayer.source.ShuffleOrder p6, androidx.media3.exoplayer.source.MediaSource[] p7)
    {
        int v0_0 = p7.length;
        int v1 = 0;
        while (v1 < v0_0) {
            S3.v.checkNotNull(p7[v1]);
            v1++;
        }
        if (p6.getLength() > 0) {
            p6 = p6.cloneAndClear();
        }
        this.shuffleOrder = p6;
        this.mediaSourceByMediaPeriod = new java.util.IdentityHashMap();
        this.mediaSourceByUid = new java.util.HashMap();
        this.mediaSourcesPublic = new java.util.ArrayList();
        this.mediaSourceHolders = new java.util.ArrayList();
        this.nextTimelineUpdateOnCompletionActions = new java.util.HashSet();
        this.pendingOnCompletionActions = new java.util.HashSet();
        this.enabledMediaSourceHolders = new java.util.HashSet();
        this.isAtomic = p4;
        this.useLazyPreparation = p5;
        this.addMediaSources(java.util.Arrays.asList(p7));
        return;
    }

    public varargs ConcatenatingMediaSource(boolean p3, androidx.media3.exoplayer.source.MediaSource[] p4)
    {
        this(p3, new androidx.media3.exoplayer.source.ShuffleOrder$DefaultShuffleOrder(0), p4);
        return;
    }

    public varargs ConcatenatingMediaSource(androidx.media3.exoplayer.source.MediaSource[] p2)
    {
        this(0, p2);
        return;
    }

    public static synthetic androidx.media3.common.MediaItem access$100()
    {
        return androidx.media3.exoplayer.source.ConcatenatingMediaSource.PLACEHOLDER_MEDIA_ITEM;
    }

    private void addMediaSourceInternal(int p3, androidx.media3.exoplayer.source.ConcatenatingMediaSource$MediaSourceHolder p4)
    {
        if (p3 <= null) {
            p4.reset(p3, 0);
        } else {
            Object v0_9 = ((androidx.media3.exoplayer.source.ConcatenatingMediaSource$MediaSourceHolder) this.mediaSourceHolders.get((p3 - 1)));
            p4.reset(p3, (v0_9.mediaSource.getTimeline().getWindowCount() + v0_9.firstWindowIndexInChild));
        }
        this.correctOffsets(p3, 1, p4.mediaSource.getTimeline().getWindowCount());
        this.mediaSourceHolders.add(p3, p4);
        this.mediaSourceByUid.put(p4.uid, p4);
        this.prepareChildSource(p4, p4.mediaSource);
        if ((!this.isEnabled()) || (!this.mediaSourceByMediaPeriod.isEmpty())) {
            this.disableChildSource(p4);
            return;
        } else {
            this.enabledMediaSourceHolders.add(p4);
            return;
        }
    }

    private void addMediaSourcesInternal(int p3, java.util.Collection p4)
    {
        java.util.Iterator v4_1 = p4.iterator();
        while (v4_1.hasNext()) {
            int v1 = (p3 + 1);
            this.addMediaSourceInternal(p3, ((androidx.media3.exoplayer.source.ConcatenatingMediaSource$MediaSourceHolder) v4_1.next()));
            p3 = v1;
        }
        return;
    }

    private void addPublicMediaSources(int p8, java.util.Collection p9, android.os.Handler p10, Runnable p11)
    {
        java.util.ArrayList v2_3;
        android.os.Handler v0_0 = 0;
        if (p10 != null) {
            v2_3 = 0;
        } else {
            v2_3 = 1;
        }
        java.util.List v3_6;
        if (p11 != null) {
            v3_6 = 0;
        } else {
            v3_6 = 1;
        }
        if (v2_3 == v3_6) {
            v0_0 = 1;
        }
        S3.v.checkArgument(v0_0);
        android.os.Handler v0_1 = this.playbackThreadHandler;
        java.util.ArrayList v2_0 = p9.iterator();
        while (v2_0.hasNext()) {
            S3.v.checkNotNull(((androidx.media3.exoplayer.source.MediaSource) v2_0.next()));
        }
        java.util.ArrayList v2_2 = new java.util.ArrayList(p9.size());
        java.util.List v3_2 = p9.iterator();
        while (v3_2.hasNext()) {
            v2_2.add(new androidx.media3.exoplayer.source.ConcatenatingMediaSource$MediaSourceHolder(((androidx.media3.exoplayer.source.MediaSource) v3_2.next()), this.useLazyPreparation));
        }
        this.mediaSourcesPublic.addAll(p8, v2_2);
        if ((v0_1 == null) || (p9.isEmpty())) {
            if ((p11 != null) && (p10 != null)) {
                p10.post(p11);
            }
            return;
        } else {
            v0_1.obtainMessage(1, new androidx.media3.exoplayer.source.ConcatenatingMediaSource$MessageData(p8, v2_2, this.createOnCompletionAction(p10, p11))).sendToTarget();
            return;
        }
    }

    public static synthetic boolean b(androidx.media3.exoplayer.source.ConcatenatingMediaSource p0, android.os.Message p1)
    {
        return p0.handleMessage(p1);
    }

    private void correctOffsets(int p3, int p4, int p5)
    {
        while (p3 < this.mediaSourceHolders.size()) {
            androidx.media3.exoplayer.source.ConcatenatingMediaSource$MediaSourceHolder v0_4 = ((androidx.media3.exoplayer.source.ConcatenatingMediaSource$MediaSourceHolder) this.mediaSourceHolders.get(p3));
            v0_4.childIndex = (v0_4.childIndex + p4);
            v0_4.firstWindowIndexInChild = (v0_4.firstWindowIndexInChild + p5);
            p3++;
        }
        return;
    }

    private androidx.media3.exoplayer.source.ConcatenatingMediaSource$HandlerAndRunnable createOnCompletionAction(android.os.Handler p2, Runnable p3)
    {
        if ((p2 != null) && (p3 != null)) {
            androidx.media3.exoplayer.source.ConcatenatingMediaSource$HandlerAndRunnable v0_1 = new androidx.media3.exoplayer.source.ConcatenatingMediaSource$HandlerAndRunnable(p2, p3);
            this.pendingOnCompletionActions.add(v0_1);
            return v0_1;
        } else {
            return 0;
        }
    }

    private void disableUnusedMediaSources()
    {
        java.util.Iterator v0_1 = this.enabledMediaSourceHolders.iterator();
        while (v0_1.hasNext()) {
            androidx.media3.exoplayer.source.ConcatenatingMediaSource$MediaSourceHolder v1_2 = ((androidx.media3.exoplayer.source.ConcatenatingMediaSource$MediaSourceHolder) v0_1.next());
            if (v1_2.activeMediaPeriodIds.isEmpty()) {
                this.disableChildSource(v1_2);
                v0_1.remove();
            }
        }
        return;
    }

    private declared_synchronized void dispatchOnCompletionActions(java.util.Set p3)
    {
        java.util.Set v0_0 = p3.iterator();
        while (v0_0.hasNext()) {
            ((androidx.media3.exoplayer.source.ConcatenatingMediaSource$HandlerAndRunnable) v0_0.next()).dispatch();
        }
        this.pendingOnCompletionActions.removeAll(p3);
        return;
    }

    private void enableMediaSource(androidx.media3.exoplayer.source.ConcatenatingMediaSource$MediaSourceHolder p2)
    {
        this.enabledMediaSourceHolders.add(p2);
        this.enableChildSource(p2);
        return;
    }

    private static Object getChildPeriodUid(Object p0)
    {
        return androidx.media3.exoplayer.AbstractConcatenatedTimeline.getChildPeriodUidFromConcatenatedUid(p0);
    }

    private static Object getMediaSourceHolderUid(Object p0)
    {
        return androidx.media3.exoplayer.AbstractConcatenatedTimeline.getChildTimelineUidFromConcatenatedUid(p0);
    }

    private static Object getPeriodUid(androidx.media3.exoplayer.source.ConcatenatingMediaSource$MediaSourceHolder p0, Object p1)
    {
        return androidx.media3.exoplayer.AbstractConcatenatedTimeline.getConcatenatedUid(p0.uid, p1);
    }

    private android.os.Handler getPlaybackThreadHandlerOnPlaybackThread()
    {
        return ((android.os.Handler) S3.v.checkNotNull(this.playbackThreadHandler));
    }

    private boolean handleMessage(android.os.Message p5)
    {
        switch (p5.what) {
            case 1:
                androidx.media3.exoplayer.source.ConcatenatingMediaSource$HandlerAndRunnable v5_17 = ((androidx.media3.exoplayer.source.ConcatenatingMediaSource$MessageData) androidx.media3.common.util.Util.castNonNull(p5.obj));
                this.shuffleOrder = this.shuffleOrder.cloneAndInsert(v5_17.index, ((java.util.Collection) v5_17.customData).size());
                this.addMediaSourcesInternal(v5_17.index, ((java.util.Collection) v5_17.customData));
                this.scheduleTimelineUpdate(v5_17.onCompletionAction);
                break;
            case 2:
                androidx.media3.exoplayer.source.ConcatenatingMediaSource$HandlerAndRunnable v5_11 = ((androidx.media3.exoplayer.source.ConcatenatingMediaSource$MessageData) androidx.media3.common.util.Util.castNonNull(p5.obj));
                androidx.media3.exoplayer.source.ShuffleOrder v0_7 = v5_11.index;
                int v2_9 = ((Integer) v5_11.customData).intValue();
                if ((v0_7 != null) || (v2_9 != this.shuffleOrder.getLength())) {
                    this.shuffleOrder = this.shuffleOrder.cloneAndRemove(v0_7, v2_9);
                } else {
                    this.shuffleOrder = this.shuffleOrder.cloneAndClear();
                }
                int v2_10 = (v2_9 - 1);
                while (v2_10 >= v0_7) {
                    this.removeMediaSourceInternal(v2_10);
                    v2_10--;
                }
                this.scheduleTimelineUpdate(v5_11.onCompletionAction);
                break;
            case 3:
                androidx.media3.exoplayer.source.ConcatenatingMediaSource$HandlerAndRunnable v5_6 = ((androidx.media3.exoplayer.source.ConcatenatingMediaSource$MessageData) androidx.media3.common.util.Util.castNonNull(p5.obj));
                int v2_0 = v5_6.index;
                androidx.media3.exoplayer.source.ShuffleOrder v0_4 = this.shuffleOrder.cloneAndRemove(v2_0, (v2_0 + 1));
                this.shuffleOrder = v0_4;
                this.shuffleOrder = v0_4.cloneAndInsert(((Integer) v5_6.customData).intValue(), 1);
                this.moveMediaSourceInternal(v5_6.index, ((Integer) v5_6.customData).intValue());
                this.scheduleTimelineUpdate(v5_6.onCompletionAction);
                break;
            case 4:
                androidx.media3.exoplayer.source.ConcatenatingMediaSource$HandlerAndRunnable v5_2 = ((androidx.media3.exoplayer.source.ConcatenatingMediaSource$MessageData) androidx.media3.common.util.Util.castNonNull(p5.obj));
                this.shuffleOrder = ((androidx.media3.exoplayer.source.ShuffleOrder) v5_2.customData);
                this.scheduleTimelineUpdate(v5_2.onCompletionAction);
                break;
            case 5:
                this.updateTimelineAndScheduleOnCompletionActions();
                break;
            case 6:
                this.dispatchOnCompletionActions(((java.util.Set) androidx.media3.common.util.Util.castNonNull(p5.obj)));
                break;
            default:
                throw new IllegalStateException();
        }
        return 1;
    }

    private void maybeReleaseChildSource(androidx.media3.exoplayer.source.ConcatenatingMediaSource$MediaSourceHolder p2)
    {
        if ((p2.isRemoved) && (p2.activeMediaPeriodIds.isEmpty())) {
            this.enabledMediaSourceHolders.remove(p2);
            this.releaseChildSource(p2);
        }
        return;
    }

    private void moveMediaSourceInternal(int p5, int p6)
    {
        int v0 = Math.min(p5, p6);
        int v1 = Math.max(p5, p6);
        int v2_0 = ((androidx.media3.exoplayer.source.ConcatenatingMediaSource$MediaSourceHolder) this.mediaSourceHolders.get(v0)).firstWindowIndexInChild;
        java.util.List v3 = this.mediaSourceHolders;
        v3.add(p6, ((androidx.media3.exoplayer.source.ConcatenatingMediaSource$MediaSourceHolder) v3.remove(p5)));
        while (v0 <= v1) {
            int v5_5 = ((androidx.media3.exoplayer.source.ConcatenatingMediaSource$MediaSourceHolder) this.mediaSourceHolders.get(v0));
            v5_5.childIndex = v0;
            v5_5.firstWindowIndexInChild = v2_0;
            v2_0 += v5_5.mediaSource.getTimeline().getWindowCount();
            v0++;
        }
        return;
    }

    private void movePublicMediaSource(int p5, int p6, android.os.Handler p7, Runnable p8)
    {
        androidx.media3.exoplayer.source.ConcatenatingMediaSource$MediaSourceHolder v2_2;
        android.os.Handler v0_0 = 0;
        if (p7 != null) {
            v2_2 = 0;
        } else {
            v2_2 = 1;
        }
        int v3;
        if (p8 != null) {
            v3 = 0;
        } else {
            v3 = 1;
        }
        if (v2_2 == v3) {
            v0_0 = 1;
        }
        S3.v.checkArgument(v0_0);
        android.os.Handler v0_1 = this.playbackThreadHandler;
        java.util.List v1_1 = this.mediaSourcesPublic;
        v1_1.add(p6, ((androidx.media3.exoplayer.source.ConcatenatingMediaSource$MediaSourceHolder) v1_1.remove(p5)));
        if (v0_1 == null) {
            if ((p8 != null) && (p7 != null)) {
                p7.post(p8);
            }
            return;
        } else {
            v0_1.obtainMessage(3, new androidx.media3.exoplayer.source.ConcatenatingMediaSource$MessageData(p5, Integer.valueOf(p6), this.createOnCompletionAction(p7, p8))).sendToTarget();
            return;
        }
    }

    private void removeMediaSourceInternal(int p4)
    {
        androidx.media3.exoplayer.source.ConcatenatingMediaSource$MediaSourceHolder v0_2 = ((androidx.media3.exoplayer.source.ConcatenatingMediaSource$MediaSourceHolder) this.mediaSourceHolders.remove(p4));
        this.mediaSourceByUid.remove(v0_2.uid);
        this.correctOffsets(p4, -1, (- v0_2.mediaSource.getTimeline().getWindowCount()));
        v0_2.isRemoved = 1;
        this.maybeReleaseChildSource(v0_2);
        return;
    }

    private void removePublicMediaSources(int p5, int p6, android.os.Handler p7, Runnable p8)
    {
        int v2;
        android.os.Handler v0_0 = 0;
        if (p7 != null) {
            v2 = 0;
        } else {
            v2 = 1;
        }
        int v3;
        if (p8 != null) {
            v3 = 0;
        } else {
            v3 = 1;
        }
        if (v2 == v3) {
            v0_0 = 1;
        }
        S3.v.checkArgument(v0_0);
        android.os.Handler v0_1 = this.playbackThreadHandler;
        androidx.media3.common.util.Util.removeRange(this.mediaSourcesPublic, p5, p6);
        if (v0_1 == null) {
            if ((p8 != null) && (p7 != null)) {
                p7.post(p8);
            }
            return;
        } else {
            v0_1.obtainMessage(2, new androidx.media3.exoplayer.source.ConcatenatingMediaSource$MessageData(p5, Integer.valueOf(p6), this.createOnCompletionAction(p7, p8))).sendToTarget();
            return;
        }
    }

    private void scheduleTimelineUpdate()
    {
        this.scheduleTimelineUpdate(0);
        return;
    }

    private void scheduleTimelineUpdate(androidx.media3.exoplayer.source.ConcatenatingMediaSource$HandlerAndRunnable p3)
    {
        if (!this.timelineUpdateScheduled) {
            this.getPlaybackThreadHandlerOnPlaybackThread().obtainMessage(5).sendToTarget();
            this.timelineUpdateScheduled = 1;
        }
        if (p3 != null) {
            this.nextTimelineUpdateOnCompletionActions.add(p3);
        }
        return;
    }

    private void setPublicShuffleOrder(androidx.media3.exoplayer.source.ShuffleOrder p5, android.os.Handler p6, Runnable p7)
    {
        int v2_1;
        int v0_0 = 1;
        if (p6 != null) {
            v2_1 = 0;
        } else {
            v2_1 = 1;
        }
        int v3_1;
        if (p7 != null) {
            v3_1 = 0;
        } else {
            v3_1 = 1;
        }
        if (v2_1 != v3_1) {
            v0_0 = 0;
        }
        S3.v.checkArgument(v0_0);
        int v0_1 = this.playbackThreadHandler;
        if (v0_1 == 0) {
            if (p5.getLength() > 0) {
                p5 = p5.cloneAndClear();
            }
            this.shuffleOrder = p5;
            if ((p7 != null) && (p6 != null)) {
                p6.post(p7);
            }
            return;
        } else {
            int v2_0 = this.getSize();
            if (p5.getLength() != v2_0) {
                p5 = p5.cloneAndClear().cloneAndInsert(0, v2_0);
            }
            v0_1.obtainMessage(4, new androidx.media3.exoplayer.source.ConcatenatingMediaSource$MessageData(0, p5, this.createOnCompletionAction(p6, p7))).sendToTarget();
            return;
        }
    }

    private void updateMediaSourceInternal(androidx.media3.exoplayer.source.ConcatenatingMediaSource$MediaSourceHolder p3, androidx.media3.common.Timeline p4)
    {
        if ((p3.childIndex + 1) < this.mediaSourceHolders.size()) {
            int v4_2 = (p4.getWindowCount() - (((androidx.media3.exoplayer.source.ConcatenatingMediaSource$MediaSourceHolder) this.mediaSourceHolders.get((p3.childIndex + 1))).firstWindowIndexInChild - p3.firstWindowIndexInChild));
            if (v4_2 != 0) {
                this.correctOffsets((p3.childIndex + 1), 0, v4_2);
            }
        }
        this.scheduleTimelineUpdate();
        return;
    }

    private void updateTimelineAndScheduleOnCompletionActions()
    {
        this.timelineUpdateScheduled = 0;
        android.os.Message v0_2 = this.nextTimelineUpdateOnCompletionActions;
        this.nextTimelineUpdateOnCompletionActions = new java.util.HashSet();
        this.refreshSourceInfo(new androidx.media3.exoplayer.source.ConcatenatingMediaSource$ConcatenatedTimeline(this.mediaSourceHolders, this.shuffleOrder, this.isAtomic));
        this.getPlaybackThreadHandlerOnPlaybackThread().obtainMessage(6, v0_2).sendToTarget();
        return;
    }

    public declared_synchronized void addMediaSource(int p2, androidx.media3.exoplayer.source.MediaSource p3)
    {
        this.addPublicMediaSources(p2, java.util.Collections.singletonList(p3), 0, 0);
        return;
    }

    public declared_synchronized void addMediaSource(int p1, androidx.media3.exoplayer.source.MediaSource p2, android.os.Handler p3, Runnable p4)
    {
        this.addPublicMediaSources(p1, java.util.Collections.singletonList(p2), p3, p4);
        return;
    }

    public declared_synchronized void addMediaSource(androidx.media3.exoplayer.source.MediaSource p2)
    {
        this.addMediaSource(this.mediaSourcesPublic.size(), p2);
        return;
    }

    public declared_synchronized void addMediaSource(androidx.media3.exoplayer.source.MediaSource p2, android.os.Handler p3, Runnable p4)
    {
        this.addMediaSource(this.mediaSourcesPublic.size(), p2, p3, p4);
        return;
    }

    public declared_synchronized void addMediaSources(int p2, java.util.Collection p3)
    {
        this.addPublicMediaSources(p2, p3, 0, 0);
        return;
    }

    public declared_synchronized void addMediaSources(int p1, java.util.Collection p2, android.os.Handler p3, Runnable p4)
    {
        this.addPublicMediaSources(p1, p2, p3, p4);
        return;
    }

    public declared_synchronized void addMediaSources(java.util.Collection p3)
    {
        this.addPublicMediaSources(this.mediaSourcesPublic.size(), p3, 0, 0);
        return;
    }

    public declared_synchronized void addMediaSources(java.util.Collection p2, android.os.Handler p3, Runnable p4)
    {
        this.addPublicMediaSources(this.mediaSourcesPublic.size(), p2, p3, p4);
        return;
    }

    public declared_synchronized void clear()
    {
        this.removeMediaSourceRange(0, this.getSize());
        return;
    }

    public declared_synchronized void clear(android.os.Handler p3, Runnable p4)
    {
        this.removeMediaSourceRange(0, this.getSize(), p3, p4);
        return;
    }

    public androidx.media3.exoplayer.source.MediaPeriod createPeriod(androidx.media3.exoplayer.source.MediaSource$MediaPeriodId p4, androidx.media3.exoplayer.upstream.Allocator p5, long p6)
    {
        androidx.media3.exoplayer.source.ConcatenatingMediaSource$MediaSourceHolder v0_4 = androidx.media3.exoplayer.source.ConcatenatingMediaSource.getMediaSourceHolderUid(p4.periodUid);
        androidx.media3.exoplayer.source.MaskingMediaPeriod v4_2 = p4.copyWithPeriodUid(androidx.media3.exoplayer.source.ConcatenatingMediaSource.getChildPeriodUid(p4.periodUid));
        androidx.media3.exoplayer.source.ConcatenatingMediaSource$MediaSourceHolder v0_2 = ((androidx.media3.exoplayer.source.ConcatenatingMediaSource$MediaSourceHolder) this.mediaSourceByUid.get(v0_4));
        if (v0_2 == null) {
            v0_2 = new androidx.media3.exoplayer.source.ConcatenatingMediaSource$MediaSourceHolder(new androidx.media3.exoplayer.source.ConcatenatingMediaSource$FakeMediaSource(0), this.useLazyPreparation);
            v0_2.isRemoved = 1;
            this.prepareChildSource(v0_2, v0_2.mediaSource);
        }
        this.enableMediaSource(v0_2);
        v0_2.activeMediaPeriodIds.add(v4_2);
        androidx.media3.exoplayer.source.MaskingMediaPeriod v4_1 = v0_2.mediaSource.createPeriod(v4_2, p5, p6);
        this.mediaSourceByMediaPeriod.put(v4_1, v0_2);
        this.disableUnusedMediaSources();
        return v4_1;
    }

    public void disableInternal()
    {
        super.disableInternal();
        this.enabledMediaSourceHolders.clear();
        return;
    }

    public void enableInternal()
    {
        return;
    }

    public declared_synchronized androidx.media3.common.Timeline getInitialTimeline()
    {
        androidx.media3.exoplayer.source.ShuffleOrder v0_2;
        if (this.shuffleOrder.getLength() == this.mediaSourcesPublic.size()) {
            v0_2 = this.shuffleOrder;
        } else {
            v0_2 = this.shuffleOrder.cloneAndClear().cloneAndInsert(0, this.mediaSourcesPublic.size());
        }
        return new androidx.media3.exoplayer.source.ConcatenatingMediaSource$ConcatenatedTimeline(this.mediaSourcesPublic, v0_2, this.isAtomic);
    }

    public androidx.media3.common.MediaItem getMediaItem()
    {
        return androidx.media3.exoplayer.source.ConcatenatingMediaSource.PLACEHOLDER_MEDIA_ITEM;
    }

    public androidx.media3.exoplayer.source.MediaSource$MediaPeriodId getMediaPeriodIdForChildMediaPeriodId(androidx.media3.exoplayer.source.ConcatenatingMediaSource$MediaSourceHolder p6, androidx.media3.exoplayer.source.MediaSource$MediaPeriodId p7)
    {
        int v0_0 = 0;
        while (v0_0 < p6.activeMediaPeriodIds.size()) {
            if (((androidx.media3.exoplayer.source.MediaSource$MediaPeriodId) p6.activeMediaPeriodIds.get(v0_0)).windowSequenceNumber != p7.windowSequenceNumber) {
                v0_0++;
            } else {
                return p7.copyWithPeriodUid(androidx.media3.exoplayer.source.ConcatenatingMediaSource.getPeriodUid(p6, p7.periodUid));
            }
        }
        return 0;
    }

    public bridge synthetic androidx.media3.exoplayer.source.MediaSource$MediaPeriodId getMediaPeriodIdForChildMediaPeriodId(Object p1, androidx.media3.exoplayer.source.MediaSource$MediaPeriodId p2)
    {
        return this.getMediaPeriodIdForChildMediaPeriodId(((androidx.media3.exoplayer.source.ConcatenatingMediaSource$MediaSourceHolder) p1), p2);
    }

    public declared_synchronized androidx.media3.exoplayer.source.MediaSource getMediaSource(int p2)
    {
        return ((androidx.media3.exoplayer.source.ConcatenatingMediaSource$MediaSourceHolder) this.mediaSourcesPublic.get(p2)).mediaSource;
    }

    public declared_synchronized int getSize()
    {
        return this.mediaSourcesPublic.size();
    }

    public int getWindowIndexForChildWindowIndex(androidx.media3.exoplayer.source.ConcatenatingMediaSource$MediaSourceHolder p1, int p2)
    {
        return (p2 + p1.firstWindowIndexInChild);
    }

    public bridge synthetic int getWindowIndexForChildWindowIndex(Object p1, int p2)
    {
        return this.getWindowIndexForChildWindowIndex(((androidx.media3.exoplayer.source.ConcatenatingMediaSource$MediaSourceHolder) p1), p2);
    }

    public boolean isSingleWindow()
    {
        return 0;
    }

    public declared_synchronized void moveMediaSource(int p2, int p3)
    {
        this.movePublicMediaSource(p2, p3, 0, 0);
        return;
    }

    public declared_synchronized void moveMediaSource(int p1, int p2, android.os.Handler p3, Runnable p4)
    {
        this.movePublicMediaSource(p1, p2, p3, p4);
        return;
    }

    public void onChildSourceInfoRefreshed(androidx.media3.exoplayer.source.ConcatenatingMediaSource$MediaSourceHolder p1, androidx.media3.exoplayer.source.MediaSource p2, androidx.media3.common.Timeline p3)
    {
        this.updateMediaSourceInternal(p1, p3);
        return;
    }

    public bridge synthetic void onChildSourceInfoRefreshed(Object p1, androidx.media3.exoplayer.source.MediaSource p2, androidx.media3.common.Timeline p3)
    {
        this.onChildSourceInfoRefreshed(((androidx.media3.exoplayer.source.ConcatenatingMediaSource$MediaSourceHolder) p1), p2, p3);
        return;
    }

    public declared_synchronized void prepareSourceInternal(androidx.media3.datasource.TransferListener p3)
    {
        super.prepareSourceInternal(p3);
        this.playbackThreadHandler = new android.os.Handler(new androidx.media3.exoplayer.source.b(this, 0));
        if (!this.mediaSourcesPublic.isEmpty()) {
            this.shuffleOrder = this.shuffleOrder.cloneAndInsert(0, this.mediaSourcesPublic.size());
            this.addMediaSourcesInternal(0, this.mediaSourcesPublic);
            this.scheduleTimelineUpdate();
        } else {
            this.updateTimelineAndScheduleOnCompletionActions();
        }
        return;
    }

    public void releasePeriod(androidx.media3.exoplayer.source.MediaPeriod p3)
    {
        androidx.media3.exoplayer.source.ConcatenatingMediaSource$MediaSourceHolder v0_4 = ((androidx.media3.exoplayer.source.ConcatenatingMediaSource$MediaSourceHolder) S3.v.checkNotNull(((androidx.media3.exoplayer.source.ConcatenatingMediaSource$MediaSourceHolder) this.mediaSourceByMediaPeriod.remove(p3))));
        v0_4.mediaSource.releasePeriod(p3);
        v0_4.activeMediaPeriodIds.remove(((androidx.media3.exoplayer.source.MaskingMediaPeriod) p3).id);
        if (!this.mediaSourceByMediaPeriod.isEmpty()) {
            this.disableUnusedMediaSources();
        }
        this.maybeReleaseChildSource(v0_4);
        return;
    }

    public declared_synchronized void releaseSourceInternal()
    {
        super.releaseSourceInternal();
        this.mediaSourceHolders.clear();
        this.enabledMediaSourceHolders.clear();
        this.mediaSourceByUid.clear();
        this.shuffleOrder = this.shuffleOrder.cloneAndClear();
        java.util.Set v0_1 = this.playbackThreadHandler;
        if (v0_1 != null) {
            v0_1.removeCallbacksAndMessages(0);
            this.playbackThreadHandler = 0;
        }
        this.timelineUpdateScheduled = 0;
        this.nextTimelineUpdateOnCompletionActions.clear();
        this.dispatchOnCompletionActions(this.pendingOnCompletionActions);
        return;
    }

    public declared_synchronized androidx.media3.exoplayer.source.MediaSource removeMediaSource(int p4)
    {
        androidx.media3.exoplayer.source.MediaSource v0 = this.getMediaSource(p4);
        this.removePublicMediaSources(p4, (p4 + 1), 0, 0);
        return v0;
    }

    public declared_synchronized androidx.media3.exoplayer.source.MediaSource removeMediaSource(int p3, android.os.Handler p4, Runnable p5)
    {
        androidx.media3.exoplayer.source.MediaSource v0 = this.getMediaSource(p3);
        this.removePublicMediaSources(p3, (p3 + 1), p4, p5);
        return v0;
    }

    public declared_synchronized void removeMediaSourceRange(int p2, int p3)
    {
        this.removePublicMediaSources(p2, p3, 0, 0);
        return;
    }

    public declared_synchronized void removeMediaSourceRange(int p1, int p2, android.os.Handler p3, Runnable p4)
    {
        this.removePublicMediaSources(p1, p2, p3, p4);
        return;
    }

    public declared_synchronized void setShuffleOrder(androidx.media3.exoplayer.source.ShuffleOrder p2)
    {
        this.setPublicShuffleOrder(p2, 0, 0);
        return;
    }

    public declared_synchronized void setShuffleOrder(androidx.media3.exoplayer.source.ShuffleOrder p1, android.os.Handler p2, Runnable p3)
    {
        this.setPublicShuffleOrder(p1, p2, p3);
        return;
    }
}
