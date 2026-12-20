package androidx.media3.common;
public final class TrackSelectionOverride {
    private static final String FIELD_TRACKS;
    private static final String FIELD_TRACK_GROUP;
    public final androidx.media3.common.TrackGroup mediaTrackGroup;
    public final com.google.common.collect.ImmutableList trackIndices;

    static TrackSelectionOverride()
    {
        androidx.media3.common.TrackSelectionOverride.FIELD_TRACK_GROUP = androidx.media3.common.util.Util.intToStringMaxRadix(0);
        androidx.media3.common.TrackSelectionOverride.FIELD_TRACKS = androidx.media3.common.util.Util.intToStringMaxRadix(1);
        return;
    }

    public TrackSelectionOverride(androidx.media3.common.TrackGroup p1, int p2)
    {
        this(p1, com.google.common.collect.ImmutableList.of(Integer.valueOf(p2)));
        return;
    }

    public TrackSelectionOverride(androidx.media3.common.TrackGroup p3, java.util.List p4)
    {
        if ((!p4.isEmpty()) && ((((Integer) java.util.Collections.min(p4)).intValue() < 0) || (((Integer) java.util.Collections.max(p4)).intValue() >= p3.length))) {
            throw new IndexOutOfBoundsException();
        } else {
            this.mediaTrackGroup = p3;
            this.trackIndices = com.google.common.collect.ImmutableList.copyOf(p4);
            return;
        }
    }

    public static androidx.media3.common.TrackSelectionOverride fromBundle(android.os.Bundle p2)
    {
        return new androidx.media3.common.TrackSelectionOverride(androidx.media3.common.TrackGroup.fromBundle(((android.os.Bundle) S3.v.checkNotNull(p2.getBundle(androidx.media3.common.TrackSelectionOverride.FIELD_TRACK_GROUP)))), com.google.common.primitives.a.asList(((int[]) S3.v.checkNotNull(p2.getIntArray(androidx.media3.common.TrackSelectionOverride.FIELD_TRACKS)))));
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((!p5) || ((androidx.media3.common.TrackSelectionOverride != p5.getClass()) || ((!this.mediaTrackGroup.equals(((androidx.media3.common.TrackSelectionOverride) p5).mediaTrackGroup)) || (!this.trackIndices.equals(((androidx.media3.common.TrackSelectionOverride) p5).trackIndices))))) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 1;
        }
    }

    public int getType()
    {
        return this.mediaTrackGroup.type;
    }

    public int hashCode()
    {
        return ((this.trackIndices.hashCode() * 31) + this.mediaTrackGroup.hashCode());
    }

    public android.os.Bundle toBundle()
    {
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putBundle(androidx.media3.common.TrackSelectionOverride.FIELD_TRACK_GROUP, this.mediaTrackGroup.toBundle());
        v0_1.putIntArray(androidx.media3.common.TrackSelectionOverride.FIELD_TRACKS, com.google.common.primitives.a.toArray(this.trackIndices));
        return v0_1;
    }
}
