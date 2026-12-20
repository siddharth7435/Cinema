package androidx.media3.common;
public class TrackSelectionParameters$Builder {
    private androidx.media3.common.TrackSelectionParameters$AudioOffloadPreferences audioOffloadPreferences;
    private java.util.HashSet disabledTrackTypes;
    private boolean forceHighestSupportedBitrate;
    private boolean forceLowestBitrate;
    private int ignoredTextSelectionFlags;
    private boolean isPrioritizeImageOverVideoEnabled;
    private boolean isViewportSizeLimitedByPhysicalDisplaySize;
    private int maxAudioBitrate;
    private int maxAudioChannelCount;
    private int maxVideoBitrate;
    private int maxVideoFrameRate;
    private int maxVideoHeight;
    private int maxVideoWidth;
    private int minVideoBitrate;
    private int minVideoFrameRate;
    private int minVideoHeight;
    private int minVideoWidth;
    private java.util.HashMap overrides;
    private com.google.common.collect.ImmutableList preferredAudioLabels;
    private com.google.common.collect.ImmutableList preferredAudioLanguages;
    private com.google.common.collect.ImmutableList preferredAudioMimeTypes;
    private int preferredAudioRoleFlags;
    private com.google.common.collect.ImmutableList preferredTextLabels;
    private com.google.common.collect.ImmutableList preferredTextLanguages;
    private int preferredTextRoleFlags;
    private com.google.common.collect.ImmutableList preferredVideoLabels;
    private com.google.common.collect.ImmutableList preferredVideoLanguages;
    private com.google.common.collect.ImmutableList preferredVideoMimeTypes;
    private int preferredVideoRoleFlags;
    private boolean selectTextByDefault;
    private boolean selectUndeterminedTextLanguage;
    private boolean usePreferredTextLanguagesAndRoleFlagsFromCaptioningManager;
    private int viewportHeight;
    private boolean viewportOrientationMayChange;
    private int viewportWidth;

    public TrackSelectionParameters$Builder()
    {
        this.maxVideoWidth = 2147483647;
        this.maxVideoHeight = 2147483647;
        this.maxVideoFrameRate = 2147483647;
        this.maxVideoBitrate = 2147483647;
        this.viewportWidth = 2147483647;
        this.viewportHeight = 2147483647;
        this.isViewportSizeLimitedByPhysicalDisplaySize = 1;
        this.viewportOrientationMayChange = 1;
        this.preferredVideoMimeTypes = com.google.common.collect.ImmutableList.of();
        this.preferredVideoLabels = com.google.common.collect.ImmutableList.of();
        this.preferredVideoLanguages = com.google.common.collect.ImmutableList.of();
        this.preferredVideoRoleFlags = 0;
        this.preferredAudioLanguages = com.google.common.collect.ImmutableList.of();
        this.preferredAudioLabels = com.google.common.collect.ImmutableList.of();
        this.preferredAudioRoleFlags = 0;
        this.maxAudioChannelCount = 2147483647;
        this.maxAudioBitrate = 2147483647;
        this.preferredAudioMimeTypes = com.google.common.collect.ImmutableList.of();
        this.audioOffloadPreferences = androidx.media3.common.TrackSelectionParameters$AudioOffloadPreferences.DEFAULT;
        this.selectTextByDefault = 0;
        this.preferredTextLanguages = com.google.common.collect.ImmutableList.of();
        this.preferredTextRoleFlags = 0;
        this.usePreferredTextLanguagesAndRoleFlagsFromCaptioningManager = 1;
        this.preferredTextLabels = com.google.common.collect.ImmutableList.of();
        this.ignoredTextSelectionFlags = 0;
        this.selectUndeterminedTextLanguage = 0;
        this.isPrioritizeImageOverVideoEnabled = 0;
        this.forceLowestBitrate = 0;
        this.forceHighestSupportedBitrate = 0;
        this.overrides = new java.util.HashMap();
        this.disabledTrackTypes = new java.util.HashSet();
        return;
    }

    public TrackSelectionParameters$Builder(android.content.Context p1)
    {
        return;
    }

    public TrackSelectionParameters$Builder(android.os.Bundle p7)
    {
        int v0_90;
        Integer v1_8 = androidx.media3.common.TrackSelectionParameters.DEFAULT;
        this.maxVideoWidth = p7.getInt(androidx.media3.common.TrackSelectionParameters.access$000(), v1_8.maxVideoWidth);
        this.maxVideoHeight = p7.getInt(androidx.media3.common.TrackSelectionParameters.access$100(), v1_8.maxVideoHeight);
        this.maxVideoFrameRate = p7.getInt(androidx.media3.common.TrackSelectionParameters.access$200(), v1_8.maxVideoFrameRate);
        this.maxVideoBitrate = p7.getInt(androidx.media3.common.TrackSelectionParameters.access$300(), v1_8.maxVideoBitrate);
        this.minVideoWidth = p7.getInt(androidx.media3.common.TrackSelectionParameters.access$400(), v1_8.minVideoWidth);
        this.minVideoHeight = p7.getInt(androidx.media3.common.TrackSelectionParameters.access$500(), v1_8.minVideoHeight);
        this.minVideoFrameRate = p7.getInt(androidx.media3.common.TrackSelectionParameters.access$600(), v1_8.minVideoFrameRate);
        this.minVideoBitrate = p7.getInt(androidx.media3.common.TrackSelectionParameters.access$700(), v1_8.minVideoBitrate);
        this.viewportWidth = p7.getInt(androidx.media3.common.TrackSelectionParameters.access$800(), v1_8.viewportWidth);
        int v0_87 = p7.getInt(androidx.media3.common.TrackSelectionParameters.access$900(), v1_8.viewportHeight);
        this.viewportHeight = v0_87;
        java.util.HashMap v3_0 = 1;
        int v4 = 0;
        if ((this.viewportWidth != 2147483647) || ((v0_87 != 2147483647) || (!p7.getBoolean(androidx.media3.common.TrackSelectionParameters.access$1000(), v1_8.isViewportSizeLimitedByPhysicalDisplaySize)))) {
            v0_90 = 0;
        } else {
            v0_90 = 1;
        }
        this.isViewportSizeLimitedByPhysicalDisplaySize = v0_90;
        this.viewportOrientationMayChange = p7.getBoolean(androidx.media3.common.TrackSelectionParameters.access$1100(), v1_8.viewportOrientationMayChange);
        java.util.HashSet v2_35 = new String[0];
        this.preferredVideoMimeTypes = com.google.common.collect.ImmutableList.copyOf(((String[]) S3.t.firstNonNull(p7.getStringArray(androidx.media3.common.TrackSelectionParameters.access$1200()), v2_35)));
        java.util.HashSet v2_36 = new String[0];
        this.preferredVideoLabels = com.google.common.collect.ImmutableList.copyOf(((String[]) S3.t.firstNonNull(p7.getStringArray(androidx.media3.common.TrackSelectionParameters.access$1300()), v2_36)));
        java.util.HashSet v2_1 = new String[0];
        this.preferredVideoLanguages = com.google.common.collect.ImmutableList.copyOf(((String[]) S3.t.firstNonNull(p7.getStringArray(androidx.media3.common.TrackSelectionParameters.access$1400()), v2_1)));
        this.preferredVideoRoleFlags = p7.getInt(androidx.media3.common.TrackSelectionParameters.access$1500(), v1_8.preferredVideoRoleFlags);
        java.util.HashSet v2_3 = new String[0];
        this.preferredAudioLanguages = androidx.media3.common.TrackSelectionParameters$Builder.normalizeLanguageCodes(((String[]) S3.t.firstNonNull(p7.getStringArray(androidx.media3.common.TrackSelectionParameters.access$1600()), v2_3)));
        java.util.HashSet v2_4 = new String[0];
        this.preferredAudioLabels = com.google.common.collect.ImmutableList.copyOf(((String[]) S3.t.firstNonNull(p7.getStringArray(androidx.media3.common.TrackSelectionParameters.access$1700()), v2_4)));
        this.preferredAudioRoleFlags = p7.getInt(androidx.media3.common.TrackSelectionParameters.access$1800(), v1_8.preferredAudioRoleFlags);
        this.maxAudioChannelCount = p7.getInt(androidx.media3.common.TrackSelectionParameters.access$1900(), v1_8.maxAudioChannelCount);
        this.maxAudioBitrate = p7.getInt(androidx.media3.common.TrackSelectionParameters.access$2000(), v1_8.maxAudioBitrate);
        java.util.HashSet v2_9 = new String[0];
        this.preferredAudioMimeTypes = com.google.common.collect.ImmutableList.copyOf(((String[]) S3.t.firstNonNull(p7.getStringArray(androidx.media3.common.TrackSelectionParameters.access$2100()), v2_9)));
        this.audioOffloadPreferences = androidx.media3.common.TrackSelectionParameters$Builder.getAudioOffloadPreferencesFromBundle(p7);
        this.selectTextByDefault = p7.getBoolean(androidx.media3.common.TrackSelectionParameters.access$2200(), v1_8.selectTextByDefault);
        java.util.HashSet v2_11 = new String[0];
        this.preferredTextLanguages = androidx.media3.common.TrackSelectionParameters$Builder.normalizeLanguageCodes(((String[]) S3.t.firstNonNull(p7.getStringArray(androidx.media3.common.TrackSelectionParameters.access$2300()), v2_11)));
        this.preferredTextRoleFlags = p7.getInt(androidx.media3.common.TrackSelectionParameters.access$2400(), v1_8.preferredTextRoleFlags);
        if ((!this.preferredTextLanguages.isEmpty()) || ((this.preferredTextRoleFlags != 0) || (!p7.getBoolean(androidx.media3.common.TrackSelectionParameters.access$2500(), v1_8.usePreferredTextLanguagesAndRoleFlagsFromCaptioningManager)))) {
            v3_0 = 0;
        }
        int v0_69;
        this.usePreferredTextLanguagesAndRoleFlagsFromCaptioningManager = v3_0;
        this.ignoredTextSelectionFlags = p7.getInt(androidx.media3.common.TrackSelectionParameters.access$2600(), v1_8.ignoredTextSelectionFlags);
        java.util.HashSet v2_16 = new String[0];
        this.preferredTextLabels = com.google.common.collect.ImmutableList.copyOf(((String[]) S3.t.firstNonNull(p7.getStringArray(androidx.media3.common.TrackSelectionParameters.access$2700()), v2_16)));
        this.selectUndeterminedTextLanguage = p7.getBoolean(androidx.media3.common.TrackSelectionParameters.access$2800(), v1_8.selectUndeterminedTextLanguage);
        this.isPrioritizeImageOverVideoEnabled = p7.getBoolean(androidx.media3.common.TrackSelectionParameters.access$2900(), v1_8.isPrioritizeImageOverVideoEnabled);
        this.forceLowestBitrate = p7.getBoolean(androidx.media3.common.TrackSelectionParameters.access$3000(), v1_8.forceLowestBitrate);
        this.forceHighestSupportedBitrate = p7.getBoolean(androidx.media3.common.TrackSelectionParameters.access$3100(), v1_8.forceHighestSupportedBitrate);
        int v0_68 = p7.getParcelableArrayList(androidx.media3.common.TrackSelectionParameters.access$3200());
        if (v0_68 != 0) {
            v0_69 = androidx.media3.common.util.BundleCollectionUtil.fromBundleList(new Q0.y(16), v0_68);
        } else {
            v0_69 = com.google.common.collect.ImmutableList.of();
        }
        this.overrides = new java.util.HashMap();
        Integer v1_5 = 0;
        while (v1_5 < v0_69.size()) {
            java.util.HashSet v2_25 = ((androidx.media3.common.TrackSelectionOverride) v0_69.get(v1_5));
            this.overrides.put(v2_25.mediaTrackGroup, v2_25);
            v1_5++;
        }
        int v0_72 = new int[0];
        int[] v7_3 = ((int[]) S3.t.firstNonNull(p7.getIntArray(androidx.media3.common.TrackSelectionParameters.access$3300()), v0_72));
        this.disabledTrackTypes = new java.util.HashSet();
        int v0_75 = v7_3.length;
        while (v4 < v0_75) {
            this.disabledTrackTypes.add(Integer.valueOf(v7_3[v4]));
            v4++;
        }
        return;
    }

    public TrackSelectionParameters$Builder(androidx.media3.common.TrackSelectionParameters p1)
    {
        this.init(p1);
        return;
    }

    public static synthetic int access$4200(androidx.media3.common.TrackSelectionParameters$Builder p0)
    {
        return p0.maxVideoWidth;
    }

    public static synthetic int access$4300(androidx.media3.common.TrackSelectionParameters$Builder p0)
    {
        return p0.maxVideoHeight;
    }

    public static synthetic int access$4400(androidx.media3.common.TrackSelectionParameters$Builder p0)
    {
        return p0.maxVideoFrameRate;
    }

    public static synthetic int access$4500(androidx.media3.common.TrackSelectionParameters$Builder p0)
    {
        return p0.maxVideoBitrate;
    }

    public static synthetic int access$4600(androidx.media3.common.TrackSelectionParameters$Builder p0)
    {
        return p0.minVideoWidth;
    }

    public static synthetic int access$4700(androidx.media3.common.TrackSelectionParameters$Builder p0)
    {
        return p0.minVideoHeight;
    }

    public static synthetic int access$4800(androidx.media3.common.TrackSelectionParameters$Builder p0)
    {
        return p0.minVideoFrameRate;
    }

    public static synthetic int access$4900(androidx.media3.common.TrackSelectionParameters$Builder p0)
    {
        return p0.minVideoBitrate;
    }

    public static synthetic int access$5000(androidx.media3.common.TrackSelectionParameters$Builder p0)
    {
        return p0.viewportWidth;
    }

    public static synthetic int access$5100(androidx.media3.common.TrackSelectionParameters$Builder p0)
    {
        return p0.viewportHeight;
    }

    public static synthetic boolean access$5200(androidx.media3.common.TrackSelectionParameters$Builder p0)
    {
        return p0.isViewportSizeLimitedByPhysicalDisplaySize;
    }

    public static synthetic boolean access$5300(androidx.media3.common.TrackSelectionParameters$Builder p0)
    {
        return p0.viewportOrientationMayChange;
    }

    public static synthetic com.google.common.collect.ImmutableList access$5400(androidx.media3.common.TrackSelectionParameters$Builder p0)
    {
        return p0.preferredVideoMimeTypes;
    }

    public static synthetic com.google.common.collect.ImmutableList access$5500(androidx.media3.common.TrackSelectionParameters$Builder p0)
    {
        return p0.preferredVideoLabels;
    }

    public static synthetic com.google.common.collect.ImmutableList access$5600(androidx.media3.common.TrackSelectionParameters$Builder p0)
    {
        return p0.preferredVideoLanguages;
    }

    public static synthetic int access$5700(androidx.media3.common.TrackSelectionParameters$Builder p0)
    {
        return p0.preferredVideoRoleFlags;
    }

    public static synthetic com.google.common.collect.ImmutableList access$5800(androidx.media3.common.TrackSelectionParameters$Builder p0)
    {
        return p0.preferredAudioLanguages;
    }

    public static synthetic int access$5900(androidx.media3.common.TrackSelectionParameters$Builder p0)
    {
        return p0.preferredAudioRoleFlags;
    }

    public static synthetic int access$6000(androidx.media3.common.TrackSelectionParameters$Builder p0)
    {
        return p0.maxAudioChannelCount;
    }

    public static synthetic com.google.common.collect.ImmutableList access$6100(androidx.media3.common.TrackSelectionParameters$Builder p0)
    {
        return p0.preferredAudioLabels;
    }

    public static synthetic int access$6200(androidx.media3.common.TrackSelectionParameters$Builder p0)
    {
        return p0.maxAudioBitrate;
    }

    public static synthetic com.google.common.collect.ImmutableList access$6300(androidx.media3.common.TrackSelectionParameters$Builder p0)
    {
        return p0.preferredAudioMimeTypes;
    }

    public static synthetic androidx.media3.common.TrackSelectionParameters$AudioOffloadPreferences access$6400(androidx.media3.common.TrackSelectionParameters$Builder p0)
    {
        return p0.audioOffloadPreferences;
    }

    public static synthetic boolean access$6500(androidx.media3.common.TrackSelectionParameters$Builder p0)
    {
        return p0.selectTextByDefault;
    }

    public static synthetic com.google.common.collect.ImmutableList access$6600(androidx.media3.common.TrackSelectionParameters$Builder p0)
    {
        return p0.preferredTextLanguages;
    }

    public static synthetic int access$6700(androidx.media3.common.TrackSelectionParameters$Builder p0)
    {
        return p0.preferredTextRoleFlags;
    }

    public static synthetic boolean access$6800(androidx.media3.common.TrackSelectionParameters$Builder p0)
    {
        return p0.usePreferredTextLanguagesAndRoleFlagsFromCaptioningManager;
    }

    public static synthetic com.google.common.collect.ImmutableList access$6900(androidx.media3.common.TrackSelectionParameters$Builder p0)
    {
        return p0.preferredTextLabels;
    }

    public static synthetic int access$7000(androidx.media3.common.TrackSelectionParameters$Builder p0)
    {
        return p0.ignoredTextSelectionFlags;
    }

    public static synthetic boolean access$7100(androidx.media3.common.TrackSelectionParameters$Builder p0)
    {
        return p0.selectUndeterminedTextLanguage;
    }

    public static synthetic boolean access$7200(androidx.media3.common.TrackSelectionParameters$Builder p0)
    {
        return p0.isPrioritizeImageOverVideoEnabled;
    }

    public static synthetic boolean access$7300(androidx.media3.common.TrackSelectionParameters$Builder p0)
    {
        return p0.forceLowestBitrate;
    }

    public static synthetic boolean access$7400(androidx.media3.common.TrackSelectionParameters$Builder p0)
    {
        return p0.forceHighestSupportedBitrate;
    }

    public static synthetic java.util.HashMap access$7500(androidx.media3.common.TrackSelectionParameters$Builder p0)
    {
        return p0.overrides;
    }

    public static synthetic java.util.HashSet access$7600(androidx.media3.common.TrackSelectionParameters$Builder p0)
    {
        return p0.disabledTrackTypes;
    }

    private static androidx.media3.common.TrackSelectionParameters$AudioOffloadPreferences getAudioOffloadPreferencesFromBundle(android.os.Bundle p4)
    {
        androidx.media3.common.TrackSelectionParameters$AudioOffloadPreferences$Builder v0_3 = p4.getBundle(androidx.media3.common.TrackSelectionParameters.access$3400());
        if (v0_3 == null) {
            boolean v2_1 = androidx.media3.common.TrackSelectionParameters$AudioOffloadPreferences.DEFAULT;
            return new androidx.media3.common.TrackSelectionParameters$AudioOffloadPreferences$Builder().setAudioOffloadMode(p4.getInt(androidx.media3.common.TrackSelectionParameters.access$3700(), v2_1.audioOffloadMode)).setIsGaplessSupportRequired(p4.getBoolean(androidx.media3.common.TrackSelectionParameters.access$3600(), v2_1.isGaplessSupportRequired)).setIsSpeedChangeSupportRequired(p4.getBoolean(androidx.media3.common.TrackSelectionParameters.access$3500(), v2_1.isSpeedChangeSupportRequired)).build();
        } else {
            return androidx.media3.common.TrackSelectionParameters$AudioOffloadPreferences.fromBundle(v0_3);
        }
    }

    private void init(androidx.media3.common.TrackSelectionParameters p3)
    {
        this.maxVideoWidth = p3.maxVideoWidth;
        this.maxVideoHeight = p3.maxVideoHeight;
        this.maxVideoFrameRate = p3.maxVideoFrameRate;
        this.maxVideoBitrate = p3.maxVideoBitrate;
        this.minVideoWidth = p3.minVideoWidth;
        this.minVideoHeight = p3.minVideoHeight;
        this.minVideoFrameRate = p3.minVideoFrameRate;
        this.minVideoBitrate = p3.minVideoBitrate;
        this.viewportWidth = p3.viewportWidth;
        this.viewportHeight = p3.viewportHeight;
        this.isViewportSizeLimitedByPhysicalDisplaySize = p3.isViewportSizeLimitedByPhysicalDisplaySize;
        this.viewportOrientationMayChange = p3.viewportOrientationMayChange;
        this.preferredVideoLabels = p3.preferredVideoLabels;
        this.preferredVideoMimeTypes = p3.preferredVideoMimeTypes;
        this.preferredVideoLanguages = p3.preferredVideoLanguages;
        this.preferredVideoRoleFlags = p3.preferredVideoRoleFlags;
        this.preferredAudioLanguages = p3.preferredAudioLanguages;
        this.preferredAudioRoleFlags = p3.preferredAudioRoleFlags;
        this.preferredAudioLabels = p3.preferredAudioLabels;
        this.maxAudioChannelCount = p3.maxAudioChannelCount;
        this.maxAudioBitrate = p3.maxAudioBitrate;
        this.preferredAudioMimeTypes = p3.preferredAudioMimeTypes;
        this.audioOffloadPreferences = p3.audioOffloadPreferences;
        this.selectTextByDefault = p3.selectTextByDefault;
        this.preferredTextLanguages = p3.preferredTextLanguages;
        this.preferredTextRoleFlags = p3.preferredTextRoleFlags;
        this.usePreferredTextLanguagesAndRoleFlagsFromCaptioningManager = p3.usePreferredTextLanguagesAndRoleFlagsFromCaptioningManager;
        this.preferredTextLabels = p3.preferredTextLabels;
        this.ignoredTextSelectionFlags = p3.ignoredTextSelectionFlags;
        this.selectUndeterminedTextLanguage = p3.selectUndeterminedTextLanguage;
        this.isPrioritizeImageOverVideoEnabled = p3.isPrioritizeImageOverVideoEnabled;
        this.forceLowestBitrate = p3.forceLowestBitrate;
        this.forceHighestSupportedBitrate = p3.forceHighestSupportedBitrate;
        this.disabledTrackTypes = new java.util.HashSet(p3.disabledTrackTypes);
        this.overrides = new java.util.HashMap(p3.overrides);
        return;
    }

    private static com.google.common.collect.ImmutableList normalizeLanguageCodes(String[] p4)
    {
        T3.s v0 = com.google.common.collect.ImmutableList.builder();
        com.google.common.collect.ImmutableList v4_2 = ((String[]) S3.v.checkNotNull(p4));
        int v1 = v4_2.length;
        int v2 = 0;
        while (v2 < v1) {
            v0.add(androidx.media3.common.util.Util.normalizeLanguageCode(((String) S3.v.checkNotNull(v4_2[v2]))));
            v2++;
        }
        return v0.build();
    }

    public androidx.media3.common.TrackSelectionParameters$Builder addOverride(androidx.media3.common.TrackSelectionOverride p3)
    {
        this.overrides.put(p3.mediaTrackGroup, p3);
        return this;
    }

    public androidx.media3.common.TrackSelectionParameters build()
    {
        return new androidx.media3.common.TrackSelectionParameters(this);
    }

    public androidx.media3.common.TrackSelectionParameters$Builder clearOverride(androidx.media3.common.TrackGroup p2)
    {
        this.overrides.remove(p2);
        return this;
    }

    public androidx.media3.common.TrackSelectionParameters$Builder clearOverrides()
    {
        this.overrides.clear();
        return this;
    }

    public androidx.media3.common.TrackSelectionParameters$Builder clearOverridesOfType(int p3)
    {
        java.util.Iterator v0_2 = this.overrides.values().iterator();
        while (v0_2.hasNext()) {
            if (((androidx.media3.common.TrackSelectionOverride) v0_2.next()).getType() == p3) {
                v0_2.remove();
            }
        }
        return this;
    }

    public androidx.media3.common.TrackSelectionParameters$Builder clearVideoSizeConstraints()
    {
        return this.setMaxVideoSize(2147483647, 2147483647);
    }

    public androidx.media3.common.TrackSelectionParameters$Builder clearViewportSizeConstraints()
    {
        return this.setViewportSize(2147483647, 2147483647, 1);
    }

    public androidx.media3.common.TrackSelectionParameters$Builder set(androidx.media3.common.TrackSelectionParameters p1)
    {
        this.init(p1);
        return this;
    }

    public androidx.media3.common.TrackSelectionParameters$Builder setAudioOffloadPreferences(androidx.media3.common.TrackSelectionParameters$AudioOffloadPreferences p1)
    {
        this.audioOffloadPreferences = p1;
        return this;
    }

    public androidx.media3.common.TrackSelectionParameters$Builder setDisabledTrackTypes(java.util.Set p2)
    {
        this.disabledTrackTypes.clear();
        this.disabledTrackTypes.addAll(p2);
        return this;
    }

    public androidx.media3.common.TrackSelectionParameters$Builder setForceHighestSupportedBitrate(boolean p1)
    {
        this.forceHighestSupportedBitrate = p1;
        return this;
    }

    public androidx.media3.common.TrackSelectionParameters$Builder setForceLowestBitrate(boolean p1)
    {
        this.forceLowestBitrate = p1;
        return this;
    }

    public androidx.media3.common.TrackSelectionParameters$Builder setIgnoredTextSelectionFlags(int p1)
    {
        this.ignoredTextSelectionFlags = p1;
        return this;
    }

    public androidx.media3.common.TrackSelectionParameters$Builder setMaxAudioBitrate(int p1)
    {
        this.maxAudioBitrate = p1;
        return this;
    }

    public androidx.media3.common.TrackSelectionParameters$Builder setMaxAudioChannelCount(int p1)
    {
        this.maxAudioChannelCount = p1;
        return this;
    }

    public androidx.media3.common.TrackSelectionParameters$Builder setMaxVideoBitrate(int p1)
    {
        this.maxVideoBitrate = p1;
        return this;
    }

    public androidx.media3.common.TrackSelectionParameters$Builder setMaxVideoFrameRate(int p1)
    {
        this.maxVideoFrameRate = p1;
        return this;
    }

    public androidx.media3.common.TrackSelectionParameters$Builder setMaxVideoSize(int p1, int p2)
    {
        this.maxVideoWidth = p1;
        this.maxVideoHeight = p2;
        return this;
    }

    public androidx.media3.common.TrackSelectionParameters$Builder setMaxVideoSizeSd()
    {
        return this.setMaxVideoSize(1279, 719);
    }

    public androidx.media3.common.TrackSelectionParameters$Builder setMinVideoBitrate(int p1)
    {
        this.minVideoBitrate = p1;
        return this;
    }

    public androidx.media3.common.TrackSelectionParameters$Builder setMinVideoFrameRate(int p1)
    {
        this.minVideoFrameRate = p1;
        return this;
    }

    public androidx.media3.common.TrackSelectionParameters$Builder setMinVideoSize(int p1, int p2)
    {
        this.minVideoWidth = p1;
        this.minVideoHeight = p2;
        return this;
    }

    public androidx.media3.common.TrackSelectionParameters$Builder setOverrideForType(androidx.media3.common.TrackSelectionOverride p3)
    {
        this.clearOverridesOfType(p3.getType());
        this.overrides.put(p3.mediaTrackGroup, p3);
        return this;
    }

    public varargs androidx.media3.common.TrackSelectionParameters$Builder setPreferredAudioLabels(String[] p1)
    {
        this.preferredAudioLabels = com.google.common.collect.ImmutableList.copyOf(p1);
        return this;
    }

    public androidx.media3.common.TrackSelectionParameters$Builder setPreferredAudioLanguage(String p1)
    {
        if (p1 != null) {
            return this.setPreferredAudioLanguages(new String[] {p1}));
        } else {
            androidx.media3.common.TrackSelectionParameters$Builder v1_4 = new String[0];
            return this.setPreferredAudioLanguages(v1_4);
        }
    }

    public varargs androidx.media3.common.TrackSelectionParameters$Builder setPreferredAudioLanguages(String[] p1)
    {
        this.preferredAudioLanguages = androidx.media3.common.TrackSelectionParameters$Builder.normalizeLanguageCodes(p1);
        return this;
    }

    public androidx.media3.common.TrackSelectionParameters$Builder setPreferredAudioMimeType(String p1)
    {
        if (p1 != null) {
            return this.setPreferredAudioMimeTypes(new String[] {p1}));
        } else {
            androidx.media3.common.TrackSelectionParameters$Builder v1_4 = new String[0];
            return this.setPreferredAudioMimeTypes(v1_4);
        }
    }

    public varargs androidx.media3.common.TrackSelectionParameters$Builder setPreferredAudioMimeTypes(String[] p1)
    {
        this.preferredAudioMimeTypes = com.google.common.collect.ImmutableList.copyOf(p1);
        return this;
    }

    public androidx.media3.common.TrackSelectionParameters$Builder setPreferredAudioRoleFlags(int p1)
    {
        this.preferredAudioRoleFlags = p1;
        return this;
    }

    public varargs androidx.media3.common.TrackSelectionParameters$Builder setPreferredTextLabels(String[] p1)
    {
        this.preferredTextLabels = com.google.common.collect.ImmutableList.copyOf(p1);
        return this;
    }

    public androidx.media3.common.TrackSelectionParameters$Builder setPreferredTextLanguage(String p1)
    {
        if (p1 != null) {
            return this.setPreferredTextLanguages(new String[] {p1}));
        } else {
            androidx.media3.common.TrackSelectionParameters$Builder v1_4 = new String[0];
            return this.setPreferredTextLanguages(v1_4);
        }
    }

    public androidx.media3.common.TrackSelectionParameters$Builder setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettings()
    {
        this.usePreferredTextLanguagesAndRoleFlagsFromCaptioningManager = 1;
        this.preferredTextLanguages = com.google.common.collect.ImmutableList.of();
        this.preferredTextRoleFlags = 0;
        return this;
    }

    public androidx.media3.common.TrackSelectionParameters$Builder setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettings(android.content.Context p1)
    {
        return this.setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettings();
    }

    public varargs androidx.media3.common.TrackSelectionParameters$Builder setPreferredTextLanguages(String[] p1)
    {
        this.preferredTextLanguages = androidx.media3.common.TrackSelectionParameters$Builder.normalizeLanguageCodes(p1);
        this.usePreferredTextLanguagesAndRoleFlagsFromCaptioningManager = 0;
        return this;
    }

    public androidx.media3.common.TrackSelectionParameters$Builder setPreferredTextRoleFlags(int p1)
    {
        this.preferredTextRoleFlags = p1;
        this.usePreferredTextLanguagesAndRoleFlagsFromCaptioningManager = 0;
        return this;
    }

    public varargs androidx.media3.common.TrackSelectionParameters$Builder setPreferredVideoLabels(String[] p1)
    {
        this.preferredVideoLabels = com.google.common.collect.ImmutableList.copyOf(p1);
        return this;
    }

    public androidx.media3.common.TrackSelectionParameters$Builder setPreferredVideoLanguage(String p1)
    {
        if (p1 != null) {
            return this.setPreferredVideoLanguages(new String[] {p1}));
        } else {
            androidx.media3.common.TrackSelectionParameters$Builder v1_4 = new String[0];
            return this.setPreferredVideoLanguages(v1_4);
        }
    }

    public varargs androidx.media3.common.TrackSelectionParameters$Builder setPreferredVideoLanguages(String[] p1)
    {
        this.preferredVideoLanguages = androidx.media3.common.TrackSelectionParameters$Builder.normalizeLanguageCodes(p1);
        return this;
    }

    public androidx.media3.common.TrackSelectionParameters$Builder setPreferredVideoMimeType(String p1)
    {
        if (p1 != null) {
            return this.setPreferredVideoMimeTypes(new String[] {p1}));
        } else {
            androidx.media3.common.TrackSelectionParameters$Builder v1_4 = new String[0];
            return this.setPreferredVideoMimeTypes(v1_4);
        }
    }

    public varargs androidx.media3.common.TrackSelectionParameters$Builder setPreferredVideoMimeTypes(String[] p1)
    {
        this.preferredVideoMimeTypes = com.google.common.collect.ImmutableList.copyOf(p1);
        return this;
    }

    public androidx.media3.common.TrackSelectionParameters$Builder setPreferredVideoRoleFlags(int p1)
    {
        this.preferredVideoRoleFlags = p1;
        return this;
    }

    public androidx.media3.common.TrackSelectionParameters$Builder setPrioritizeImageOverVideoEnabled(boolean p1)
    {
        this.isPrioritizeImageOverVideoEnabled = p1;
        return this;
    }

    public androidx.media3.common.TrackSelectionParameters$Builder setSelectTextByDefault(boolean p1)
    {
        this.selectTextByDefault = p1;
        return this;
    }

    public androidx.media3.common.TrackSelectionParameters$Builder setSelectUndeterminedTextLanguage(boolean p1)
    {
        this.selectUndeterminedTextLanguage = p1;
        return this;
    }

    public androidx.media3.common.TrackSelectionParameters$Builder setTrackTypeDisabled(int p1, boolean p2)
    {
        if (p2 == null) {
            this.disabledTrackTypes.remove(Integer.valueOf(p1));
            return this;
        } else {
            this.disabledTrackTypes.add(Integer.valueOf(p1));
            return this;
        }
    }

    public androidx.media3.common.TrackSelectionParameters$Builder setViewportSize(int p1, int p2, boolean p3)
    {
        this.viewportWidth = p1;
        this.viewportHeight = p2;
        this.viewportOrientationMayChange = p3;
        this.isViewportSizeLimitedByPhysicalDisplaySize = 0;
        return this;
    }

    public androidx.media3.common.TrackSelectionParameters$Builder setViewportSizeToPhysicalDisplaySize(android.content.Context p1, boolean p2)
    {
        return this.setViewportSizeToPhysicalDisplaySize(p2);
    }

    public androidx.media3.common.TrackSelectionParameters$Builder setViewportSizeToPhysicalDisplaySize(boolean p2)
    {
        this.isViewportSizeLimitedByPhysicalDisplaySize = 1;
        this.viewportOrientationMayChange = p2;
        this.viewportHeight = 2147483647;
        this.viewportWidth = 2147483647;
        return this;
    }
}
