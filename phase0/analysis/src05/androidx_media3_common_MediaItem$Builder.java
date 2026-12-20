package androidx.media3.common;
public final class MediaItem$Builder {
    private androidx.media3.common.MediaItem$AdsConfiguration adsConfiguration;
    private androidx.media3.common.MediaItem$ClippingConfiguration$Builder clippingConfiguration;
    private String customCacheKey;
    private androidx.media3.common.MediaItem$DrmConfiguration$Builder drmConfiguration;
    private long imageDurationMs;
    private androidx.media3.common.MediaItem$LiveConfiguration$Builder liveConfiguration;
    private String mediaId;
    private androidx.media3.common.MediaMetadata mediaMetadata;
    private String mimeType;
    private androidx.media3.common.MediaItem$RequestMetadata requestMetadata;
    private java.util.List streamKeys;
    private com.google.common.collect.ImmutableList subtitleConfigurations;
    private Object tag;
    private android.net.Uri uri;

    public MediaItem$Builder()
    {
        this.clippingConfiguration = new androidx.media3.common.MediaItem$ClippingConfiguration$Builder();
        this.drmConfiguration = new androidx.media3.common.MediaItem$DrmConfiguration$Builder(0);
        this.streamKeys = java.util.Collections.EMPTY_LIST;
        this.subtitleConfigurations = com.google.common.collect.ImmutableList.of();
        this.liveConfiguration = new androidx.media3.common.MediaItem$LiveConfiguration$Builder();
        this.requestMetadata = androidx.media3.common.MediaItem$RequestMetadata.EMPTY;
        this.imageDurationMs = -9223372036854775807;
        return;
    }

    private MediaItem$Builder(androidx.media3.common.MediaItem p3)
    {
        this.clippingConfiguration = p3.clippingConfiguration.buildUpon();
        this.mediaId = p3.mediaId;
        this.mediaMetadata = p3.mediaMetadata;
        this.liveConfiguration = p3.liveConfiguration.buildUpon();
        this.requestMetadata = p3.requestMetadata;
        androidx.media3.common.MediaItem$LocalConfiguration v3_1 = p3.localConfiguration;
        if (v3_1 != null) {
            long v0_12;
            this.customCacheKey = v3_1.customCacheKey;
            this.mimeType = v3_1.mimeType;
            this.uri = v3_1.uri;
            this.streamKeys = v3_1.streamKeys;
            this.subtitleConfigurations = v3_1.subtitleConfigurations;
            this.tag = v3_1.tag;
            long v0_9 = v3_1.drmConfiguration;
            if (v0_9 == 0) {
                v0_12 = new androidx.media3.common.MediaItem$DrmConfiguration$Builder(0);
            } else {
                v0_12 = v0_9.buildUpon();
            }
            this.drmConfiguration = v0_12;
            this.adsConfiguration = v3_1.adsConfiguration;
            this.imageDurationMs = v3_1.imageDurationMs;
        }
        return;
    }

    public synthetic MediaItem$Builder(androidx.media3.common.MediaItem p1, androidx.media3.common.MediaItem$1 p2)
    {
        this(p1);
        return;
    }

    public androidx.media3.common.MediaItem build()
    {
        if ((androidx.media3.common.MediaItem$DrmConfiguration$Builder.access$200(this.drmConfiguration) != null) && (androidx.media3.common.MediaItem$DrmConfiguration$Builder.access$300(this.drmConfiguration) == null)) {
            androidx.media3.common.MediaMetadata v0_10 = 0;
        } else {
            v0_10 = 1;
        }
        androidx.media3.common.MediaItem$LocalConfiguration v5_0;
        S3.v.checkState(v0_10);
        androidx.media3.common.MediaItem v2_0 = this.uri;
        androidx.media3.common.MediaMetadata v0_1 = 0;
        if (v2_0 == null) {
            v5_0 = 0;
        } else {
            String v3_0 = this.mimeType;
            if (androidx.media3.common.MediaItem$DrmConfiguration$Builder.access$300(this.drmConfiguration) != null) {
                v0_1 = this.drmConfiguration.build();
            }
            v5_0 = new androidx.media3.common.MediaItem$LocalConfiguration(v2_0, v3_0, v0_1, this.adsConfiguration, this.streamKeys, this.customCacheKey, this.subtitleConfigurations, this.tag, this.imageDurationMs, 0);
        }
        androidx.media3.common.MediaMetadata v0_4 = this.mediaId;
        if (v0_4 == null) {
            v0_4 = "";
        }
        String v3_1 = v0_4;
        androidx.media3.common.MediaItem$ClippingProperties v4_3 = this.clippingConfiguration.buildClippingProperties();
        androidx.media3.common.MediaItem$LiveConfiguration vtmp6 = this.liveConfiguration.build();
        androidx.media3.common.MediaMetadata v0_8 = this.mediaMetadata;
        if (v0_8 == null) {
            v0_8 = androidx.media3.common.MediaMetadata.EMPTY;
        }
        return new androidx.media3.common.MediaItem(v3_1, v4_3, v5_0, vtmp6, v0_8, this.requestMetadata, 0);
    }

    public androidx.media3.common.MediaItem$Builder setAdTagUri(android.net.Uri p2)
    {
        return this.setAdTagUri(p2, 0);
    }

    public androidx.media3.common.MediaItem$Builder setAdTagUri(android.net.Uri p2, Object p3)
    {
        int v2_1;
        if (p2 == 0) {
            v2_1 = 0;
        } else {
            v2_1 = new androidx.media3.common.MediaItem$AdsConfiguration$Builder(p2).setAdsId(p3).build();
        }
        this.adsConfiguration = v2_1;
        return this;
    }

    public androidx.media3.common.MediaItem$Builder setAdTagUri(String p1)
    {
        androidx.media3.common.MediaItem$Builder v1_1;
        if (p1 == null) {
            v1_1 = 0;
        } else {
            v1_1 = android.net.Uri.parse(p1);
        }
        return this.setAdTagUri(v1_1);
    }

    public androidx.media3.common.MediaItem$Builder setAdsConfiguration(androidx.media3.common.MediaItem$AdsConfiguration p1)
    {
        this.adsConfiguration = p1;
        return this;
    }

    public androidx.media3.common.MediaItem$Builder setClipEndPositionMs(long p2)
    {
        this.clippingConfiguration.setEndPositionMs(p2);
        return this;
    }

    public androidx.media3.common.MediaItem$Builder setClipRelativeToDefaultPosition(boolean p2)
    {
        this.clippingConfiguration.setRelativeToDefaultPosition(p2);
        return this;
    }

    public androidx.media3.common.MediaItem$Builder setClipRelativeToLiveWindow(boolean p2)
    {
        this.clippingConfiguration.setRelativeToLiveWindow(p2);
        return this;
    }

    public androidx.media3.common.MediaItem$Builder setClipStartPositionMs(long p2)
    {
        this.clippingConfiguration.setStartPositionMs(p2);
        return this;
    }

    public androidx.media3.common.MediaItem$Builder setClipStartsAtKeyFrame(boolean p2)
    {
        this.clippingConfiguration.setStartsAtKeyFrame(p2);
        return this;
    }

    public androidx.media3.common.MediaItem$Builder setClippingConfiguration(androidx.media3.common.MediaItem$ClippingConfiguration p1)
    {
        this.clippingConfiguration = p1.buildUpon();
        return this;
    }

    public androidx.media3.common.MediaItem$Builder setCustomCacheKey(String p1)
    {
        this.customCacheKey = p1;
        return this;
    }

    public androidx.media3.common.MediaItem$Builder setDrmConfiguration(androidx.media3.common.MediaItem$DrmConfiguration p2)
    {
        androidx.media3.common.MediaItem$DrmConfiguration$Builder v2_2;
        if (p2 == null) {
            v2_2 = new androidx.media3.common.MediaItem$DrmConfiguration$Builder(0);
        } else {
            v2_2 = p2.buildUpon();
        }
        this.drmConfiguration = v2_2;
        return this;
    }

    public androidx.media3.common.MediaItem$Builder setDrmForceDefaultLicenseUri(boolean p2)
    {
        this.drmConfiguration.setForceDefaultLicenseUri(p2);
        return this;
    }

    public androidx.media3.common.MediaItem$Builder setDrmKeySetId(byte[] p2)
    {
        this.drmConfiguration.setKeySetId(p2);
        return this;
    }

    public androidx.media3.common.MediaItem$Builder setDrmLicenseRequestHeaders(java.util.Map p2)
    {
        androidx.media3.common.MediaItem$DrmConfiguration$Builder v0 = this.drmConfiguration;
        if (p2 == null) {
            p2 = com.google.common.collect.ImmutableMap.of();
        }
        v0.setLicenseRequestHeaders(p2);
        return this;
    }

    public androidx.media3.common.MediaItem$Builder setDrmLicenseUri(android.net.Uri p2)
    {
        this.drmConfiguration.setLicenseUri(p2);
        return this;
    }

    public androidx.media3.common.MediaItem$Builder setDrmLicenseUri(String p2)
    {
        this.drmConfiguration.setLicenseUri(p2);
        return this;
    }

    public androidx.media3.common.MediaItem$Builder setDrmMultiSession(boolean p2)
    {
        this.drmConfiguration.setMultiSession(p2);
        return this;
    }

    public androidx.media3.common.MediaItem$Builder setDrmPlayClearContentWithoutKey(boolean p2)
    {
        this.drmConfiguration.setPlayClearContentWithoutKey(p2);
        return this;
    }

    public androidx.media3.common.MediaItem$Builder setDrmSessionForClearPeriods(boolean p2)
    {
        this.drmConfiguration.setForceSessionsForAudioAndVideoTracks(p2);
        return this;
    }

    public androidx.media3.common.MediaItem$Builder setDrmSessionForClearTypes(java.util.List p2)
    {
        androidx.media3.common.MediaItem$DrmConfiguration$Builder v0 = this.drmConfiguration;
        if (p2 == null) {
            p2 = com.google.common.collect.ImmutableList.of();
        }
        v0.setForcedSessionTrackTypes(p2);
        return this;
    }

    public androidx.media3.common.MediaItem$Builder setDrmUuid(java.util.UUID p2)
    {
        androidx.media3.common.MediaItem$DrmConfiguration$Builder.access$100(this.drmConfiguration, p2);
        return this;
    }

    public androidx.media3.common.MediaItem$Builder setImageDurationMs(long p3)
    {
        if ((p3 <= 0) && (p3 != -9223372036854775807)) {
            int v0_4 = 0;
        } else {
            v0_4 = 1;
        }
        S3.v.checkArgument(v0_4);
        this.imageDurationMs = p3;
        return this;
    }

    public androidx.media3.common.MediaItem$Builder setLiveConfiguration(androidx.media3.common.MediaItem$LiveConfiguration p1)
    {
        this.liveConfiguration = p1.buildUpon();
        return this;
    }

    public androidx.media3.common.MediaItem$Builder setLiveMaxOffsetMs(long p2)
    {
        this.liveConfiguration.setMaxOffsetMs(p2);
        return this;
    }

    public androidx.media3.common.MediaItem$Builder setLiveMaxPlaybackSpeed(float p2)
    {
        this.liveConfiguration.setMaxPlaybackSpeed(p2);
        return this;
    }

    public androidx.media3.common.MediaItem$Builder setLiveMinOffsetMs(long p2)
    {
        this.liveConfiguration.setMinOffsetMs(p2);
        return this;
    }

    public androidx.media3.common.MediaItem$Builder setLiveMinPlaybackSpeed(float p2)
    {
        this.liveConfiguration.setMinPlaybackSpeed(p2);
        return this;
    }

    public androidx.media3.common.MediaItem$Builder setLiveTargetOffsetMs(long p2)
    {
        this.liveConfiguration.setTargetOffsetMs(p2);
        return this;
    }

    public androidx.media3.common.MediaItem$Builder setMediaId(String p1)
    {
        this.mediaId = ((String) S3.v.checkNotNull(p1));
        return this;
    }

    public androidx.media3.common.MediaItem$Builder setMediaMetadata(androidx.media3.common.MediaMetadata p1)
    {
        this.mediaMetadata = p1;
        return this;
    }

    public androidx.media3.common.MediaItem$Builder setMimeType(String p1)
    {
        this.mimeType = p1;
        return this;
    }

    public androidx.media3.common.MediaItem$Builder setRequestMetadata(androidx.media3.common.MediaItem$RequestMetadata p1)
    {
        this.requestMetadata = p1;
        return this;
    }

    public androidx.media3.common.MediaItem$Builder setStreamKeys(java.util.List p2)
    {
        if ((p2 == null) || (p2.isEmpty())) {
            java.util.List v2_1 = java.util.Collections.EMPTY_LIST;
        } else {
            v2_1 = java.util.Collections.unmodifiableList(new java.util.ArrayList(p2));
        }
        this.streamKeys = v2_1;
        return this;
    }

    public androidx.media3.common.MediaItem$Builder setSubtitleConfigurations(java.util.List p1)
    {
        this.subtitleConfigurations = com.google.common.collect.ImmutableList.copyOf(p1);
        return this;
    }

    public androidx.media3.common.MediaItem$Builder setSubtitles(java.util.List p1)
    {
        com.google.common.collect.ImmutableList v1_1;
        if (p1 == null) {
            v1_1 = com.google.common.collect.ImmutableList.of();
        } else {
            v1_1 = com.google.common.collect.ImmutableList.copyOf(p1);
        }
        this.subtitleConfigurations = v1_1;
        return this;
    }

    public androidx.media3.common.MediaItem$Builder setTag(Object p1)
    {
        this.tag = p1;
        return this;
    }

    public androidx.media3.common.MediaItem$Builder setUri(android.net.Uri p1)
    {
        this.uri = p1;
        return this;
    }

    public androidx.media3.common.MediaItem$Builder setUri(String p1)
    {
        androidx.media3.common.MediaItem$Builder v1_1;
        if (p1 != null) {
            v1_1 = android.net.Uri.parse(p1);
        } else {
            v1_1 = 0;
        }
        return this.setUri(v1_1);
    }
}
