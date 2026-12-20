package androidx.media3.common;
public final class PlaybackParameters {
    public static final androidx.media3.common.PlaybackParameters DEFAULT;
    private static final String FIELD_PITCH;
    private static final String FIELD_SPEED;
    public final float pitch;
    private final int scaledUsPerMs;
    public final float speed;

    static PlaybackParameters()
    {
        androidx.media3.common.PlaybackParameters.DEFAULT = new androidx.media3.common.PlaybackParameters(1065353216);
        androidx.media3.common.PlaybackParameters.FIELD_SPEED = androidx.media3.common.util.Util.intToStringMaxRadix(0);
        androidx.media3.common.PlaybackParameters.FIELD_PITCH = androidx.media3.common.util.Util.intToStringMaxRadix(1);
        return;
    }

    public PlaybackParameters(float p2)
    {
        this(p2, 1065353216);
        return;
    }

    public PlaybackParameters(float p5, float p6)
    {
        int v1_1;
        int v2 = 0;
        if (p5 <= 0) {
            v1_1 = 0;
        } else {
            v1_1 = 1;
        }
        S3.v.checkArgument(v1_1);
        if (p6 > 0) {
            v2 = 1;
        }
        S3.v.checkArgument(v2);
        this.speed = p5;
        this.pitch = p6;
        this.scaledUsPerMs = Math.round((p5 * 1148846080));
        return;
    }

    public static androidx.media3.common.PlaybackParameters fromBundle(android.os.Bundle p3)
    {
        return new androidx.media3.common.PlaybackParameters(p3.getFloat(androidx.media3.common.PlaybackParameters.FIELD_SPEED, 1065353216), p3.getFloat(androidx.media3.common.PlaybackParameters.FIELD_PITCH, 1065353216));
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 == 0) || ((androidx.media3.common.PlaybackParameters != p5.getClass()) || ((this.speed != ((androidx.media3.common.PlaybackParameters) p5).speed) || (this.pitch != ((androidx.media3.common.PlaybackParameters) p5).pitch)))) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 1;
        }
    }

    public long getMediaTimeUsForPlayoutTimeMs(long p3)
    {
        return (p3 * ((long) this.scaledUsPerMs));
    }

    public int hashCode()
    {
        return (Float.floatToRawIntBits(this.pitch) + ((Float.floatToRawIntBits(this.speed) + 527) * 31));
    }

    public android.os.Bundle toBundle()
    {
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putFloat(androidx.media3.common.PlaybackParameters.FIELD_SPEED, this.speed);
        v0_1.putFloat(androidx.media3.common.PlaybackParameters.FIELD_PITCH, this.pitch);
        return v0_1;
    }

    public String toString()
    {
        String v0_4 = Float.valueOf(this.speed);
        Float v1_1 = Float.valueOf(this.pitch);
        Object[] v2_1 = new Object[2];
        v2_1[0] = v0_4;
        v2_1[1] = v1_1;
        return androidx.media3.common.util.Util.formatInvariant("PlaybackParameters(speed=%.2f, pitch=%.2f)", v2_1);
    }

    public androidx.media3.common.PlaybackParameters withPitch(float p3)
    {
        return new androidx.media3.common.PlaybackParameters(this.speed, p3);
    }

    public androidx.media3.common.PlaybackParameters withSpeed(float p3)
    {
        return new androidx.media3.common.PlaybackParameters(p3, this.pitch);
    }
}
