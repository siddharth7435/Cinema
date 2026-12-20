package androidx.media3.exoplayer;
public final class StandaloneMediaClock implements androidx.media3.exoplayer.MediaClock {
    private long baseElapsedMs;
    private long baseUs;
    private final androidx.media3.common.util.Clock clock;
    private androidx.media3.common.PlaybackParameters playbackParameters;
    private boolean started;

    public StandaloneMediaClock(androidx.media3.common.util.Clock p1)
    {
        this.clock = p1;
        this.playbackParameters = androidx.media3.common.PlaybackParameters.DEFAULT;
        return;
    }

    public androidx.media3.common.PlaybackParameters getPlaybackParameters()
    {
        return this.playbackParameters;
    }

    public long getPositionUs()
    {
        long v0 = this.baseUs;
        if (!this.started) {
            return v0;
        } else {
            long v2_1;
            long v2_5 = (this.clock.elapsedRealtime() - this.baseElapsedMs);
            androidx.media3.common.PlaybackParameters v4_1 = this.playbackParameters;
            if (v4_1.speed != 1065353216) {
                v2_1 = v4_1.getMediaTimeUsForPlayoutTimeMs(v2_5);
            } else {
                v2_1 = androidx.media3.common.util.Util.msToUs(v2_5);
            }
            return (v2_1 + v0);
        }
    }

    public final synthetic boolean hasSkippedSilenceSinceLastCall()
    {
        return androidx.media3.exoplayer.L.a(this);
    }

    public void resetPosition(long p1)
    {
        this.baseUs = p1;
        if (this.started) {
            this.baseElapsedMs = this.clock.elapsedRealtime();
        }
        return;
    }

    public void setPlaybackParameters(androidx.media3.common.PlaybackParameters p3)
    {
        if (this.started) {
            this.resetPosition(this.getPositionUs());
        }
        this.playbackParameters = p3;
        return;
    }

    public void start()
    {
        if (!this.started) {
            this.baseElapsedMs = this.clock.elapsedRealtime();
            this.started = 1;
        }
        return;
    }

    public void stop()
    {
        if (this.started) {
            this.resetPosition(this.getPositionUs());
            this.started = 0;
        }
        return;
    }
}
