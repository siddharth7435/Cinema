package androidx.media3.common;
public final class AdPlaybackState {
    public static final int AD_STATE_AVAILABLE = 1;
    public static final int AD_STATE_ERROR = 4;
    public static final int AD_STATE_PLAYED = 3;
    public static final int AD_STATE_SKIPPED = 2;
    public static final int AD_STATE_UNAVAILABLE;
    private static final String FIELD_AD_GROUPS;
    private static final String FIELD_AD_RESUME_POSITION_US;
    private static final String FIELD_CONTENT_DURATION_US;
    private static final String FIELD_REMOVED_AD_GROUP_COUNT;
    public static final androidx.media3.common.AdPlaybackState NONE;
    private static final androidx.media3.common.AdPlaybackState$AdGroup REMOVED_AD_GROUP;
    public final int adGroupCount;
    private final androidx.media3.common.AdPlaybackState$AdGroup[] adGroups;
    public final long adResumePositionUs;
    public final Object adsId;
    public final long contentDurationUs;
    public final int removedAdGroupCount;

    static AdPlaybackState()
    {
        androidx.media3.common.AdPlaybackState$AdGroup[] v2 = new androidx.media3.common.AdPlaybackState$AdGroup[0];
        androidx.media3.common.AdPlaybackState.NONE = new androidx.media3.common.AdPlaybackState(0, v2, 0, -9223372036854775807, 0);
        androidx.media3.common.AdPlaybackState.REMOVED_AD_GROUP = new androidx.media3.common.AdPlaybackState$AdGroup(0).withAdCount(0);
        androidx.media3.common.AdPlaybackState.FIELD_AD_GROUPS = androidx.media3.common.util.Util.intToStringMaxRadix(1);
        androidx.media3.common.AdPlaybackState.FIELD_AD_RESUME_POSITION_US = androidx.media3.common.util.Util.intToStringMaxRadix(2);
        androidx.media3.common.AdPlaybackState.FIELD_CONTENT_DURATION_US = androidx.media3.common.util.Util.intToStringMaxRadix(3);
        androidx.media3.common.AdPlaybackState.FIELD_REMOVED_AD_GROUP_COUNT = androidx.media3.common.util.Util.intToStringMaxRadix(4);
        return;
    }

    public varargs AdPlaybackState(Object p9, long[] p10)
    {
        this(p9, androidx.media3.common.AdPlaybackState.createEmptyAdGroups(p10), 0, -9223372036854775807, 0);
        return;
    }

    private AdPlaybackState(Object p1, androidx.media3.common.AdPlaybackState$AdGroup[] p2, long p3, long p5, int p7)
    {
        this.adsId = p1;
        this.adResumePositionUs = p3;
        this.contentDurationUs = p5;
        this.adGroupCount = (p2.length + p7);
        this.adGroups = p2;
        this.removedAdGroupCount = p7;
        return;
    }

    private static androidx.media3.common.AdPlaybackState$AdGroup[] createEmptyAdGroups(long[] p6)
    {
        int v0 = p6.length;
        androidx.media3.common.AdPlaybackState$AdGroup[] v1 = new androidx.media3.common.AdPlaybackState$AdGroup[v0];
        int v2 = 0;
        while (v2 < v0) {
            v1[v2] = new androidx.media3.common.AdPlaybackState$AdGroup(p6[v2]);
            v2++;
        }
        return v1;
    }

    public static androidx.media3.common.AdPlaybackState fromAdPlaybackState(Object p21, androidx.media3.common.AdPlaybackState p22)
    {
        int v1_1 = (p22.adGroupCount - p22.removedAdGroupCount);
        androidx.media3.common.AdPlaybackState$AdGroup[] v4 = new androidx.media3.common.AdPlaybackState$AdGroup[v1_1];
        androidx.media3.common.AdPlaybackState v2_2 = 0;
        while (v2_2 < v1_1) {
            Object v3_2 = p22.adGroups[v2_2];
            int[] v10_0 = v3_2.states;
            androidx.media3.common.MediaItem[] v11_1 = v3_2.mediaItems;
            long[] v12_1 = v3_2.durationsUs;
            int v20 = v1_1;
            v4[v2_2] = new androidx.media3.common.AdPlaybackState$AdGroup(v3_2.timeUs, v3_2.count, v3_2.originalCount, java.util.Arrays.copyOf(v10_0, v10_0.length), ((androidx.media3.common.MediaItem[]) java.util.Arrays.copyOf(v11_1, v11_1.length)), java.util.Arrays.copyOf(v12_1, v12_1.length), v3_2.contentResumeOffsetUs, v3_2.isServerSideInserted, v3_2.ids, v3_2.skipInfos, v3_2.isPlaceholder, 0);
            v2_2++;
            v1_1 = v20;
        }
        return new androidx.media3.common.AdPlaybackState(p21, v4, p22.adResumePositionUs, p22.contentDurationUs, p22.removedAdGroupCount);
    }

    public static androidx.media3.common.AdPlaybackState fromBundle(android.os.Bundle p11)
    {
        long v5;
        String v0_2 = p11.getParcelableArrayList(androidx.media3.common.AdPlaybackState.FIELD_AD_GROUPS);
        int v1_0 = 0;
        if (v0_2 != null) {
            long v2_3 = new androidx.media3.common.AdPlaybackState$AdGroup[v0_2.size()];
            while (v1_0 < v0_2.size()) {
                v2_3[v1_0] = androidx.media3.common.AdPlaybackState$AdGroup.fromBundle(((android.os.Bundle) v0_2.get(v1_0)));
                v1_0++;
            }
            v5 = v2_3;
        } else {
            String v0_1 = new androidx.media3.common.AdPlaybackState$AdGroup[0];
            v5 = v0_1;
        }
        int v1_1 = androidx.media3.common.AdPlaybackState.NONE;
        return new androidx.media3.common.AdPlaybackState(0, v5, p11.getLong(androidx.media3.common.AdPlaybackState.FIELD_AD_RESUME_POSITION_US, v1_1.adResumePositionUs), p11.getLong(androidx.media3.common.AdPlaybackState.FIELD_CONTENT_DURATION_US, v1_1.contentDurationUs), p11.getInt(androidx.media3.common.AdPlaybackState.FIELD_REMOVED_AD_GROUP_COUNT, v1_1.removedAdGroupCount));
    }

    private boolean isPositionBeforeAdGroup(long p7, long p9, int p11)
    {
        if (p7 != -9223372036854775808) {
            boolean v11_2 = this.getAdGroup(p11);
            long v4_1 = v11_2.timeUs;
            if (v4_1 != -9223372036854775808) {
                if (p7 >= v4_1) {
                    return 0;
                } else {
                    return 1;
                }
            } else {
                if ((p9 != -9223372036854775807) && ((!v11_2.isLivePostrollPlaceholder()) && (p7 >= p9))) {
                    return 0;
                } else {
                    return 1;
                }
            }
        } else {
            return 0;
        }
    }

    public androidx.media3.common.AdPlaybackState copy()
    {
        int v0_1 = this.adGroups.length;
        androidx.media3.common.AdPlaybackState$AdGroup[] v3 = new androidx.media3.common.AdPlaybackState$AdGroup[v0_1];
        androidx.media3.common.AdPlaybackState v1_1 = 0;
        while (v1_1 < v0_1) {
            v3[v1_1] = this.adGroups[v1_1].copy();
            v1_1++;
        }
        return new androidx.media3.common.AdPlaybackState(this.adsId, v3, this.adResumePositionUs, this.contentDurationUs, this.removedAdGroupCount);
    }

    public boolean endsWithLivePostrollPlaceHolder()
    {
        int v0_1 = (this.adGroupCount - 1);
        if ((v0_1 < 0) || (!this.isLivePostrollPlaceholder(v0_1))) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean endsWithLivePostrollPlaceHolder(boolean p3)
    {
        int v0_1 = (this.adGroupCount - 1);
        if ((v0_1 < 0) || (!this.isLivePostrollPlaceholder(v0_1, p3))) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean equals(Object p7)
    {
        if (this != p7) {
            if ((!p7) || ((androidx.media3.common.AdPlaybackState != p7.getClass()) || ((!java.util.Objects.equals(this.adsId, ((androidx.media3.common.AdPlaybackState) p7).adsId)) || ((this.adGroupCount != ((androidx.media3.common.AdPlaybackState) p7).adGroupCount) || ((this.adResumePositionUs != ((androidx.media3.common.AdPlaybackState) p7).adResumePositionUs) || ((this.contentDurationUs != ((androidx.media3.common.AdPlaybackState) p7).contentDurationUs) || ((this.removedAdGroupCount != ((androidx.media3.common.AdPlaybackState) p7).removedAdGroupCount) || (!java.util.Arrays.equals(this.adGroups, ((androidx.media3.common.AdPlaybackState) p7).adGroups))))))))) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 1;
        }
    }

    public androidx.media3.common.AdPlaybackState$AdGroup getAdGroup(int p3)
    {
        int v0 = this.removedAdGroupCount;
        if (p3 >= v0) {
            return this.adGroups[(p3 - v0)];
        } else {
            return androidx.media3.common.AdPlaybackState.REMOVED_AD_GROUP;
        }
    }

    public int getAdGroupIndexAfterPositionUs(long p8, long p10)
    {
        if (p8 != -9223372036854775808) {
            long v2_1 = p10 cmp -9223372036854775807;
            if ((v2_1 == 0) || (p8 < p10)) {
                int v4_0 = this.removedAdGroupCount;
                while ((v4_0 < this.adGroupCount) && (((this.getAdGroup(v4_0).timeUs != -9223372036854775808) && (this.getAdGroup(v4_0).timeUs <= p8)) || (!this.getAdGroup(v4_0).shouldPlayAdGroup()))) {
                    v4_0++;
                }
                if ((v4_0 < this.adGroupCount) && ((v2_1 == 0) || (this.getAdGroup(v4_0).timeUs <= p10))) {
                    return v4_0;
                }
            }
        }
        return -1;
    }

    public int getAdGroupIndexForPositionUs(long p8, long p10)
    {
        int v0_1 = (this.adGroupCount - 1);
        int v6 = (v0_1 - this.isLivePostrollPlaceholder(v0_1));
        while ((v6 >= 0) && (this.isPositionBeforeAdGroup(p8, p10, v6))) {
            v6--;
        }
        if ((v6 < 0) || (!this.getAdGroup(v6).hasUnplayedAds())) {
            return -1;
        } else {
            return v6;
        }
    }

    public int getAdIndexOfAdId(int p1, String p2)
    {
        return this.getAdGroup(p1).getIndexOfAdId(p2);
    }

    public int hashCode()
    {
        int v1_8;
        int v0_1 = (this.adGroupCount * 31);
        int v1_4 = this.adsId;
        if (v1_4 != 0) {
            v1_8 = v1_4.hashCode();
        } else {
            v1_8 = 0;
        }
        return (java.util.Arrays.hashCode(this.adGroups) + ((((((((v0_1 + v1_8) * 31) + ((int) this.adResumePositionUs)) * 31) + ((int) this.contentDurationUs)) * 31) + this.removedAdGroupCount) * 31));
    }

    public boolean isAdInErrorState(int p4, int p5)
    {
        if (p4 < this.adGroupCount) {
            int v4_3 = this.getAdGroup(p4);
            int v0_1 = v4_3.count;
            if ((v0_1 == -1) || ((p5 >= v0_1) || (v4_3.states[p5] != 4))) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    public boolean isLivePostrollPlaceholder(int p3)
    {
        if ((p3 != (this.adGroupCount - 1)) || (!this.getAdGroup(p3).isLivePostrollPlaceholder())) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean isLivePostrollPlaceholder(int p3, boolean p4)
    {
        if ((p3 != (this.adGroupCount - 1)) || (!this.getAdGroup(p3).isLivePostrollPlaceholder(p4))) {
            return 0;
        } else {
            return 1;
        }
    }

    public android.os.Bundle toBundle()
    {
        android.os.Bundle v0_1 = new android.os.Bundle();
        int v1_4 = new java.util.ArrayList();
        String v2_3 = this.adGroups;
        androidx.media3.common.AdPlaybackState v3_1 = v2_3.length;
        String v4_6 = 0;
        while (v4_6 < v3_1) {
            v1_4.add(v2_3[v4_6].toBundle());
            v4_6++;
        }
        if (!v1_4.isEmpty()) {
            v0_1.putParcelableArrayList(androidx.media3.common.AdPlaybackState.FIELD_AD_GROUPS, v1_4);
        }
        int v1_0 = this.adResumePositionUs;
        androidx.media3.common.AdPlaybackState v3_0 = androidx.media3.common.AdPlaybackState.NONE;
        if (v1_0 != v3_0.adResumePositionUs) {
            v0_1.putLong(androidx.media3.common.AdPlaybackState.FIELD_AD_RESUME_POSITION_US, v1_0);
        }
        int v1_2 = this.contentDurationUs;
        if (v1_2 != v3_0.contentDurationUs) {
            v0_1.putLong(androidx.media3.common.AdPlaybackState.FIELD_CONTENT_DURATION_US, v1_2);
        }
        int v1_3 = this.removedAdGroupCount;
        if (v1_3 != v3_0.removedAdGroupCount) {
            v0_1.putInt(androidx.media3.common.AdPlaybackState.FIELD_REMOVED_AD_GROUP_COUNT, v1_3);
        }
        return v0_1;
    }

    public String toString()
    {
        String v0_2 = new StringBuilder("AdPlaybackState(adsId=");
        v0_2.append(this.adsId);
        v0_2.append(", adResumePositionUs=");
        v0_2.append(this.adResumePositionUs);
        v0_2.append(", adGroups=[");
        int v2 = 0;
        while (v2 < this.adGroups.length) {
            v0_2.append("adGroup(timeUs=");
            v0_2.append(this.adGroups[v2].timeUs);
            v0_2.append(", ads=[");
            int v3_6 = 0;
            while (v3_6 < this.adGroups[v2].states.length) {
                v0_2.append("ad(state=");
                int v5_9 = this.adGroups[v2].states[v3_6];
                if (v5_9 == 0) {
                    v0_2.append(95);
                } else {
                    if (v5_9 == 1) {
                        v0_2.append(82);
                    } else {
                        if (v5_9 == 2) {
                            v0_2.append(83);
                        } else {
                            if (v5_9 == 3) {
                                v0_2.append(80);
                            } else {
                                if (v5_9 == 4) {
                                    v0_2.append(33);
                                } else {
                                    v0_2.append(63);
                                }
                            }
                        }
                    }
                }
                v0_2.append(", durationUs=");
                v0_2.append(this.adGroups[v2].durationsUs[v3_6]);
                v0_2.append(41);
                if (v3_6 < (this.adGroups[v2].states.length - 1)) {
                    v0_2.append(", ");
                }
                v3_6++;
            }
            v0_2.append("])");
            if (v2 < (this.adGroups.length - 1)) {
                v0_2.append(", ");
            }
            v2++;
        }
        v0_2.append("])");
        return v0_2.toString();
    }

    public androidx.media3.common.AdPlaybackState withAdCount(int p10, int p11)
    {
        androidx.media3.common.AdPlaybackState$AdGroup v0_0;
        if (p11 <= null) {
            v0_0 = 0;
        } else {
            v0_0 = 1;
        }
        S3.v.checkArgument(v0_0);
        int v10_1 = (p10 - this.removedAdGroupCount);
        androidx.media3.common.AdPlaybackState$AdGroup v0_5 = this.adGroups;
        if (v0_5[v10_1].count != p11) {
            androidx.media3.common.AdPlaybackState$AdGroup[] v3_1 = ((androidx.media3.common.AdPlaybackState$AdGroup[]) androidx.media3.common.util.Util.nullSafeArrayCopy(v0_5, v0_5.length));
            v3_1[v10_1] = this.adGroups[v10_1].withAdCount(p11);
            return new androidx.media3.common.AdPlaybackState(this.adsId, v3_1, this.adResumePositionUs, this.contentDurationUs, this.removedAdGroupCount);
        } else {
            return this;
        }
    }

    public varargs androidx.media3.common.AdPlaybackState withAdDurationsUs(int p10, long[] p11)
    {
        int v10_1 = (p10 - this.removedAdGroupCount);
        androidx.media3.common.AdPlaybackState$AdGroup v0_1 = this.adGroups;
        androidx.media3.common.AdPlaybackState$AdGroup[] v3_1 = ((androidx.media3.common.AdPlaybackState$AdGroup[]) androidx.media3.common.util.Util.nullSafeArrayCopy(v0_1, v0_1.length));
        v3_1[v10_1] = v3_1[v10_1].withAdDurationsUs(p11);
        return new androidx.media3.common.AdPlaybackState(this.adsId, v3_1, this.adResumePositionUs, this.contentDurationUs, this.removedAdGroupCount);
    }

    public androidx.media3.common.AdPlaybackState withAdDurationsUs(long[][] p12)
    {
        androidx.media3.common.AdPlaybackState$AdGroup v0_6;
        int v2 = 0;
        if (p12.length != this.adGroupCount) {
            v0_6 = 0;
        } else {
            v0_6 = 1;
        }
        S3.v.checkArgument(v0_6);
        androidx.media3.common.AdPlaybackState$AdGroup v0_7 = this.adGroups;
        androidx.media3.common.AdPlaybackState$AdGroup[] v5_1 = ((androidx.media3.common.AdPlaybackState$AdGroup[]) androidx.media3.common.util.Util.nullSafeArrayCopy(v0_7, v0_7.length));
        while(true) {
            int v10_0 = this.removedAdGroupCount;
            if (v2 >= (this.adGroupCount - v10_0)) {
                break;
            }
            v5_1[v2] = v5_1[v2].withAdDurationsUs(p12[(v10_0 + v2)]);
            v2++;
        }
        return new androidx.media3.common.AdPlaybackState(this.adsId, v5_1, this.adResumePositionUs, this.contentDurationUs, v10_0);
    }

    public androidx.media3.common.AdPlaybackState withAdGroupTimeUs(int p10, long p11)
    {
        int v10_1 = (p10 - this.removedAdGroupCount);
        androidx.media3.common.AdPlaybackState$AdGroup v0_1 = this.adGroups;
        androidx.media3.common.AdPlaybackState$AdGroup[] v3_1 = ((androidx.media3.common.AdPlaybackState$AdGroup[]) androidx.media3.common.util.Util.nullSafeArrayCopy(v0_1, v0_1.length));
        v3_1[v10_1] = this.adGroups[v10_1].withTimeUs(p11);
        return new androidx.media3.common.AdPlaybackState(this.adsId, v3_1, this.adResumePositionUs, this.contentDurationUs, this.removedAdGroupCount);
    }

    public androidx.media3.common.AdPlaybackState withAdId(int p10, int p11, String p12)
    {
        int v10_1 = (p10 - this.removedAdGroupCount);
        androidx.media3.common.AdPlaybackState$AdGroup v0_1 = this.adGroups;
        androidx.media3.common.AdPlaybackState$AdGroup[] v3_1 = ((androidx.media3.common.AdPlaybackState$AdGroup[]) androidx.media3.common.util.Util.nullSafeArrayCopy(v0_1, v0_1.length));
        v3_1[v10_1] = v3_1[v10_1].withAdId(p12, p11);
        return new androidx.media3.common.AdPlaybackState(this.adsId, v3_1, this.adResumePositionUs, this.contentDurationUs, this.removedAdGroupCount);
    }

    public androidx.media3.common.AdPlaybackState withAdLoadError(int p10, int p11)
    {
        int v10_1 = (p10 - this.removedAdGroupCount);
        androidx.media3.common.AdPlaybackState$AdGroup v0_1 = this.adGroups;
        androidx.media3.common.AdPlaybackState$AdGroup[] v3_1 = ((androidx.media3.common.AdPlaybackState$AdGroup[]) androidx.media3.common.util.Util.nullSafeArrayCopy(v0_1, v0_1.length));
        v3_1[v10_1] = v3_1[v10_1].withAdState(4, p11);
        return new androidx.media3.common.AdPlaybackState(this.adsId, v3_1, this.adResumePositionUs, this.contentDurationUs, this.removedAdGroupCount);
    }

    public androidx.media3.common.AdPlaybackState withAdResumePositionUs(long p10)
    {
        if (this.adResumePositionUs != p10) {
            return new androidx.media3.common.AdPlaybackState(this.adsId, this.adGroups, p10, this.contentDurationUs, this.removedAdGroupCount);
        } else {
            return this;
        }
    }

    public androidx.media3.common.AdPlaybackState withAdSkipInfo(int p10, int p11, androidx.media3.common.AdPlaybackState$SkipInfo p12)
    {
        int v10_1 = (p10 - this.removedAdGroupCount);
        androidx.media3.common.AdPlaybackState$AdGroup v0_1 = this.adGroups;
        androidx.media3.common.AdPlaybackState$AdGroup[] v3_1 = ((androidx.media3.common.AdPlaybackState$AdGroup[]) androidx.media3.common.util.Util.nullSafeArrayCopy(v0_1, v0_1.length));
        v3_1[v10_1] = v3_1[v10_1].withAdSkipInfo(p12, p11);
        return new androidx.media3.common.AdPlaybackState(this.adsId, v3_1, this.adResumePositionUs, this.contentDurationUs, this.removedAdGroupCount);
    }

    public androidx.media3.common.AdPlaybackState withAdsId(Object p9)
    {
        return new androidx.media3.common.AdPlaybackState(p9, this.adGroups, this.adResumePositionUs, this.contentDurationUs, this.removedAdGroupCount);
    }

    public androidx.media3.common.AdPlaybackState withAvailableAd(int p2, int p3)
    {
        return this.withAvailableAdMediaItem(p2, p3, androidx.media3.common.MediaItem.fromUri(android.net.Uri.EMPTY));
    }

    public androidx.media3.common.AdPlaybackState withAvailableAdMediaItem(int p10, int p11, androidx.media3.common.MediaItem p12)
    {
        androidx.media3.common.AdPlaybackState$AdGroup v0_4;
        int v10_1 = (p10 - this.removedAdGroupCount);
        androidx.media3.common.AdPlaybackState$AdGroup v0_5 = this.adGroups;
        androidx.media3.common.AdPlaybackState$AdGroup[] v3_1 = ((androidx.media3.common.AdPlaybackState$AdGroup[]) androidx.media3.common.util.Util.nullSafeArrayCopy(v0_5, v0_5.length));
        if (v3_1[v10_1].isServerSideInserted) {
            v0_4 = 1;
        } else {
            androidx.media3.common.AdPlaybackState$AdGroup v0_1 = p12.localConfiguration;
            if ((v0_1 == null) || (v0_1.uri.equals(android.net.Uri.EMPTY))) {
                v0_4 = 0;
            }
        }
        S3.v.checkState(v0_4);
        v3_1[v10_1] = v3_1[v10_1].withAdMediaItem(p12, p11);
        return new androidx.media3.common.AdPlaybackState(this.adsId, v3_1, this.adResumePositionUs, this.contentDurationUs, this.removedAdGroupCount);
    }

    public androidx.media3.common.AdPlaybackState withAvailableAdUri(int p1, int p2, android.net.Uri p3)
    {
        return this.withAvailableAdMediaItem(p1, p2, androidx.media3.common.MediaItem.fromUri(p3));
    }

    public androidx.media3.common.AdPlaybackState withContentDurationUs(long p10)
    {
        if (this.contentDurationUs != p10) {
            return new androidx.media3.common.AdPlaybackState(this.adsId, this.adGroups, this.adResumePositionUs, p10, this.removedAdGroupCount);
        } else {
            return this;
        }
    }

    public androidx.media3.common.AdPlaybackState withContentResumeOffsetUs(int p10, long p11)
    {
        int v10_1 = (p10 - this.removedAdGroupCount);
        androidx.media3.common.AdPlaybackState$AdGroup v0_2 = this.adGroups;
        if (v0_2[v10_1].contentResumeOffsetUs != p11) {
            androidx.media3.common.AdPlaybackState$AdGroup[] v3_1 = ((androidx.media3.common.AdPlaybackState$AdGroup[]) androidx.media3.common.util.Util.nullSafeArrayCopy(v0_2, v0_2.length));
            v3_1[v10_1] = v3_1[v10_1].withContentResumeOffsetUs(p11);
            return new androidx.media3.common.AdPlaybackState(this.adsId, v3_1, this.adResumePositionUs, this.contentDurationUs, this.removedAdGroupCount);
        } else {
            return this;
        }
    }

    public androidx.media3.common.AdPlaybackState withIsPlaceholder(int p10, boolean p11, boolean p12)
    {
        int v10_1 = (p10 - this.removedAdGroupCount);
        androidx.media3.common.AdPlaybackState$AdGroup v0_3 = this.adGroups;
        androidx.media3.common.AdPlaybackState v1_2 = v0_3[v10_1];
        if ((v1_2.isPlaceholder != p11) || (v1_2.isServerSideInserted != p12)) {
            androidx.media3.common.AdPlaybackState$AdGroup[] v3_1 = ((androidx.media3.common.AdPlaybackState$AdGroup[]) androidx.media3.common.util.Util.nullSafeArrayCopy(v0_3, v0_3.length));
            v3_1[v10_1] = androidx.media3.common.AdPlaybackState$AdGroup.access$000(v3_1[v10_1], p11, p12);
            return new androidx.media3.common.AdPlaybackState(this.adsId, v3_1, this.adResumePositionUs, this.contentDurationUs, this.removedAdGroupCount);
        } else {
            return this;
        }
    }

    public androidx.media3.common.AdPlaybackState withIsServerSideInserted(int p10, boolean p11)
    {
        int v10_1 = (p10 - this.removedAdGroupCount);
        androidx.media3.common.AdPlaybackState$AdGroup v0_2 = this.adGroups;
        if (v0_2[v10_1].isServerSideInserted != p11) {
            androidx.media3.common.AdPlaybackState$AdGroup[] v3_0 = ((androidx.media3.common.AdPlaybackState$AdGroup[]) androidx.media3.common.util.Util.nullSafeArrayCopy(v0_2, v0_2.length));
            v3_0[v10_1] = v3_0[v10_1].withIsServerSideInserted(p11);
            return new androidx.media3.common.AdPlaybackState(this.adsId, v3_0, this.adResumePositionUs, this.contentDurationUs, this.removedAdGroupCount);
        } else {
            return this;
        }
    }

    public androidx.media3.common.AdPlaybackState withLastAdRemoved(int p10)
    {
        int v10_1 = (p10 - this.removedAdGroupCount);
        androidx.media3.common.AdPlaybackState$AdGroup v0_2 = this.adGroups;
        androidx.media3.common.AdPlaybackState$AdGroup[] v3_1 = ((androidx.media3.common.AdPlaybackState$AdGroup[]) androidx.media3.common.util.Util.nullSafeArrayCopy(v0_2, v0_2.length));
        v3_1[v10_1] = v3_1[v10_1].withLastAdRemoved();
        return new androidx.media3.common.AdPlaybackState(this.adsId, v3_1, this.adResumePositionUs, this.contentDurationUs, this.removedAdGroupCount);
    }

    public androidx.media3.common.AdPlaybackState withLivePostrollPlaceholderAppended()
    {
        return this.withLivePostrollPlaceholderAppended(1);
    }

    public androidx.media3.common.AdPlaybackState withLivePostrollPlaceholderAppended(boolean p4)
    {
        return this.withNewAdGroup(this.adGroupCount, -9223372036854775808).withIsPlaceholder(this.adGroupCount, 1, p4);
    }

    public androidx.media3.common.AdPlaybackState withNewAdGroup(int p10, long p11)
    {
        int v10_1 = (p10 - this.removedAdGroupCount);
        androidx.media3.common.AdPlaybackState$AdGroup v0_2 = new androidx.media3.common.AdPlaybackState$AdGroup(p11);
        androidx.media3.common.AdPlaybackState$AdGroup[] v3_1 = ((androidx.media3.common.AdPlaybackState$AdGroup[]) androidx.media3.common.util.Util.nullSafeArrayAppend(this.adGroups, v0_2));
        System.arraycopy(v3_1, v10_1, v3_1, (v10_1 + 1), (this.adGroups.length - v10_1));
        v3_1[v10_1] = v0_2;
        return new androidx.media3.common.AdPlaybackState(this.adsId, v3_1, this.adResumePositionUs, this.contentDurationUs, this.removedAdGroupCount);
    }

    public androidx.media3.common.AdPlaybackState withOriginalAdCount(int p10, int p11)
    {
        int v10_1 = (p10 - this.removedAdGroupCount);
        androidx.media3.common.AdPlaybackState$AdGroup v0_2 = this.adGroups;
        if (v0_2[v10_1].originalCount != p11) {
            androidx.media3.common.AdPlaybackState$AdGroup[] v3_0 = ((androidx.media3.common.AdPlaybackState$AdGroup[]) androidx.media3.common.util.Util.nullSafeArrayCopy(v0_2, v0_2.length));
            v3_0[v10_1] = v3_0[v10_1].withOriginalAdCount(p11);
            return new androidx.media3.common.AdPlaybackState(this.adsId, v3_0, this.adResumePositionUs, this.contentDurationUs, this.removedAdGroupCount);
        } else {
            return this;
        }
    }

    public androidx.media3.common.AdPlaybackState withPlayedAd(int p10, int p11)
    {
        int v10_1 = (p10 - this.removedAdGroupCount);
        androidx.media3.common.AdPlaybackState$AdGroup v0_1 = this.adGroups;
        androidx.media3.common.AdPlaybackState$AdGroup[] v3_1 = ((androidx.media3.common.AdPlaybackState$AdGroup[]) androidx.media3.common.util.Util.nullSafeArrayCopy(v0_1, v0_1.length));
        v3_1[v10_1] = v3_1[v10_1].withAdState(3, p11);
        return new androidx.media3.common.AdPlaybackState(this.adsId, v3_1, this.adResumePositionUs, this.contentDurationUs, this.removedAdGroupCount);
    }

    public androidx.media3.common.AdPlaybackState withRemovedAdGroupCount(int p11)
    {
        int v0_0 = this.removedAdGroupCount;
        if (v0_0 != p11) {
            int v0_1;
            if (p11 <= v0_0) {
                v0_1 = 0;
            } else {
                v0_1 = 1;
            }
            S3.v.checkArgument(v0_1);
            int v0_3 = (this.adGroupCount - p11);
            androidx.media3.common.AdPlaybackState$AdGroup[] v4 = new androidx.media3.common.AdPlaybackState$AdGroup[v0_3];
            System.arraycopy(this.adGroups, (p11 - this.removedAdGroupCount), v4, 0, v0_3);
            return new androidx.media3.common.AdPlaybackState(this.adsId, v4, this.adResumePositionUs, this.contentDurationUs, p11);
        } else {
            return this;
        }
    }

    public androidx.media3.common.AdPlaybackState withRemovedAdGroupCountBefore(long p6)
    {
        int v0 = this.removedAdGroupCount;
        while (v0 < this.adGroupCount) {
            long v1_2 = this.getAdGroup(v0).timeUs;
            if ((p6 <= v1_2) || (v1_2 == -9223372036854775808)) {
                break;
            }
            v0++;
        }
        return this.withRemovedAdGroupCount(v0);
    }

    public androidx.media3.common.AdPlaybackState withResetAdGroup(int p10)
    {
        int v10_1 = (p10 - this.removedAdGroupCount);
        androidx.media3.common.AdPlaybackState$AdGroup v0_2 = this.adGroups;
        androidx.media3.common.AdPlaybackState$AdGroup[] v3_1 = ((androidx.media3.common.AdPlaybackState$AdGroup[]) androidx.media3.common.util.Util.nullSafeArrayCopy(v0_2, v0_2.length));
        v3_1[v10_1] = v3_1[v10_1].withAllAdsReset();
        return new androidx.media3.common.AdPlaybackState(this.adsId, v3_1, this.adResumePositionUs, this.contentDurationUs, this.removedAdGroupCount);
    }

    public androidx.media3.common.AdPlaybackState withSkippedAd(int p10, int p11)
    {
        int v10_1 = (p10 - this.removedAdGroupCount);
        androidx.media3.common.AdPlaybackState$AdGroup v0_1 = this.adGroups;
        androidx.media3.common.AdPlaybackState$AdGroup[] v3_1 = ((androidx.media3.common.AdPlaybackState$AdGroup[]) androidx.media3.common.util.Util.nullSafeArrayCopy(v0_1, v0_1.length));
        v3_1[v10_1] = v3_1[v10_1].withAdState(2, p11);
        return new androidx.media3.common.AdPlaybackState(this.adsId, v3_1, this.adResumePositionUs, this.contentDurationUs, this.removedAdGroupCount);
    }

    public androidx.media3.common.AdPlaybackState withSkippedAdGroup(int p10)
    {
        int v10_1 = (p10 - this.removedAdGroupCount);
        androidx.media3.common.AdPlaybackState$AdGroup v0_2 = this.adGroups;
        androidx.media3.common.AdPlaybackState$AdGroup[] v3_1 = ((androidx.media3.common.AdPlaybackState$AdGroup[]) androidx.media3.common.util.Util.nullSafeArrayCopy(v0_2, v0_2.length));
        v3_1[v10_1] = v3_1[v10_1].withAllAdsSkipped();
        return new androidx.media3.common.AdPlaybackState(this.adsId, v3_1, this.adResumePositionUs, this.contentDurationUs, this.removedAdGroupCount);
    }
}
