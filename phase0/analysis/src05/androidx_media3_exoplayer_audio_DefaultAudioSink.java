package androidx.media3.exoplayer.audio;
public final class DefaultAudioSink implements androidx.media3.exoplayer.audio.AudioSink {
    private static final int AUDIO_OUTPUT_SMALLER_BUFFER_RETRY_SIZE = 1000000;
    private static final int AUDIO_OUTPUT_VOLUME_RAMP_TIME_MS = 20;
    public static final float DEFAULT_PLAYBACK_SPEED = 16256;
    private static final boolean DEFAULT_SKIP_SILENCE = False;
    public static final float MAX_PITCH = 65;
    public static final float MAX_PLAYBACK_SPEED = 65;
    private static final int MINIMUM_REPORT_SKIPPED_SILENCE_DURATION_US = 300000;
    public static final float MIN_PITCH = 1036831949;
    public static final float MIN_PLAYBACK_SPEED = 1036831949;
    public static final int OUTPUT_MODE_OFFLOAD = 1;
    public static final int OUTPUT_MODE_PASSTHROUGH = 2;
    public static final int OUTPUT_MODE_PCM = 0;
    private static final int REPORT_SKIPPED_SILENCE_DELAY_MS = 100;
    private static final String TAG = "DefaultAudioSink";
    private static final java.util.concurrent.atomic.AtomicInteger pendingReleaseCount;
    private long accumulatedSkippedSilenceDurationUs;
    private androidx.media3.exoplayer.audio.DefaultAudioSink$MediaPositionParameters afterDrainParameters;
    private androidx.media3.common.AudioAttributes audioAttributes;
    private final androidx.media3.exoplayer.ExoPlayer$AudioOffloadListener audioOffloadListener;
    private androidx.media3.exoplayer.audio.AudioOutput audioOutput;
    private androidx.media3.exoplayer.audio.DefaultAudioSink$AudioOutputListener audioOutputListener;
    private androidx.media3.exoplayer.audio.AudioOutputProvider audioOutputProvider;
    private androidx.media3.exoplayer.audio.AudioOutputProvider$Listener audioOutputProviderListener;
    private androidx.media3.common.audio.AudioProcessingPipeline audioProcessingPipeline;
    private final androidx.media3.common.audio.AudioProcessorChain audioProcessorChain;
    private int audioSessionId;
    private androidx.media3.common.AuxEffectInfo auxEffectInfo;
    private final com.google.common.collect.ImmutableList availableAudioProcessors;
    private final androidx.media3.exoplayer.audio.ChannelMappingAudioProcessor channelMappingAudioProcessor;
    private androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration configuration;
    private final android.content.Context context;
    private final boolean enableFloatOutput;
    private boolean externalAudioSessionIdProvided;
    private int framesPerEncodedSample;
    private boolean handledEndOfStream;
    private boolean handledOffloadOnPresentationEnded;
    private final androidx.media3.exoplayer.audio.DefaultAudioSink$PendingExceptionHolder initializationExceptionPendingExceptionHolder;
    private java.nio.ByteBuffer inputBuffer;
    private int inputBufferAccessUnitCount;
    private boolean isWaitingForOffloadEndOfStreamHandled;
    private long lastFeedElapsedRealtimeMs;
    private androidx.media3.exoplayer.audio.AudioSink$Listener listener;
    private androidx.media3.exoplayer.audio.DefaultAudioSink$MediaPositionParameters mediaPositionParameters;
    private final java.util.ArrayDeque mediaPositionParametersCheckpoints;
    private boolean offloadDisabledUntilNextConfiguration;
    private int offloadMode;
    private java.nio.ByteBuffer outputBuffer;
    private boolean pendingAudioSessionIdChangeConfirmation;
    private androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration pendingConfiguration;
    private androidx.media3.common.PlaybackParameters playbackParameters;
    private androidx.media3.exoplayer.analytics.PlayerId playerId;
    private boolean playing;
    private final boolean preferAudioOutputPlaybackParameters;
    private android.media.AudioDeviceInfo preferredDevice;
    private android.os.Handler reportSkippedSilenceHandler;
    private boolean skipSilenceEnabled;
    private long skippedOutputFrameCountAtLastPosition;
    private long startMediaTimeUs;
    private boolean startMediaTimeUsNeedsInit;
    private boolean startMediaTimeUsNeedsSync;
    private boolean stoppedAudioOutput;
    private long submittedEncodedFrames;
    private long submittedPcmBytes;
    private final androidx.media3.exoplayer.audio.ToFloatPcmAudioProcessor toFloatPcmAudioProcessor;
    private final androidx.media3.common.audio.ToInt16PcmAudioProcessor toInt16PcmAudioProcessor;
    private final androidx.media3.exoplayer.audio.TrimmingAudioProcessor trimmingAudioProcessor;
    private boolean tunneling;
    private int virtualDeviceId;
    private float volume;
    private final androidx.media3.exoplayer.audio.DefaultAudioSink$PendingExceptionHolder writeExceptionPendingExceptionHolder;
    private long writtenEncodedFrames;
    private long writtenPcmBytes;

    static DefaultAudioSink()
    {
        androidx.media3.exoplayer.audio.DefaultAudioSink.pendingReleaseCount = new java.util.concurrent.atomic.AtomicInteger();
        return;
    }

    private DefaultAudioSink(androidx.media3.exoplayer.audio.DefaultAudioSink$Builder p11)
    {
        android.content.Context v0_15;
        if (androidx.media3.exoplayer.audio.DefaultAudioSink$Builder.access$100(p11) != null) {
            v0_15 = androidx.media3.exoplayer.audio.DefaultAudioSink$Builder.access$100(p11).getApplicationContext();
        } else {
            v0_15 = 0;
        }
        int v11_2;
        this.context = v0_15;
        this.audioAttributes = androidx.media3.common.AudioAttributes.DEFAULT;
        this.audioProcessorChain = androidx.media3.exoplayer.audio.DefaultAudioSink$Builder.access$200(p11);
        this.enableFloatOutput = androidx.media3.exoplayer.audio.DefaultAudioSink$Builder.access$300(p11);
        this.preferAudioOutputPlaybackParameters = androidx.media3.exoplayer.audio.DefaultAudioSink$Builder.access$400(p11);
        this.offloadMode = 0;
        this.audioOutputProvider = androidx.media3.exoplayer.audio.DefaultAudioSink$Builder.access$500(p11);
        int v1_2 = new androidx.media3.exoplayer.audio.ChannelMappingAudioProcessor();
        this.channelMappingAudioProcessor = v1_2;
        int v2_1 = new androidx.media3.exoplayer.audio.TrimmingAudioProcessor();
        this.trimmingAudioProcessor = v2_1;
        this.toInt16PcmAudioProcessor = new androidx.media3.common.audio.ToInt16PcmAudioProcessor();
        this.toFloatPcmAudioProcessor = new androidx.media3.exoplayer.audio.ToFloatPcmAudioProcessor();
        this.availableAudioProcessors = com.google.common.collect.ImmutableList.of(v2_1, v1_2);
        this.volume = 1065353216;
        this.audioSessionId = 0;
        this.auxEffectInfo = new androidx.media3.common.AuxEffectInfo(0, 0);
        androidx.media3.common.PlaybackParameters v4 = androidx.media3.common.PlaybackParameters.DEFAULT;
        this.mediaPositionParameters = new androidx.media3.exoplayer.audio.DefaultAudioSink$MediaPositionParameters(v4, 0, 0, 0);
        this.playbackParameters = v4;
        this.skipSilenceEnabled = 0;
        this.mediaPositionParametersCheckpoints = new java.util.ArrayDeque();
        this.initializationExceptionPendingExceptionHolder = new androidx.media3.exoplayer.audio.DefaultAudioSink$PendingExceptionHolder();
        this.writeExceptionPendingExceptionHolder = new androidx.media3.exoplayer.audio.DefaultAudioSink$PendingExceptionHolder();
        this.audioOffloadListener = androidx.media3.exoplayer.audio.DefaultAudioSink$Builder.access$700(p11);
        if ((android.os.Build$VERSION.SDK_INT >= 34) && (androidx.media3.exoplayer.audio.DefaultAudioSink$Builder.access$100(p11) != null)) {
            v11_2 = androidx.media3.exoplayer.audio.DefaultAudioSink.getDeviceIdFromContext(androidx.media3.exoplayer.audio.DefaultAudioSink$Builder.access$100(p11));
        } else {
            v11_2 = -1;
        }
        this.virtualDeviceId = v11_2;
        return;
    }

    public synthetic DefaultAudioSink(androidx.media3.exoplayer.audio.DefaultAudioSink$Builder p1, androidx.media3.exoplayer.audio.DefaultAudioSink$1 p2)
    {
        this(p1);
        return;
    }

    public static synthetic void a(androidx.media3.exoplayer.audio.DefaultAudioSink p0)
    {
        p0.lambda$maybeAddAudioOutputProviderListener$0();
        return;
    }

    public static synthetic androidx.media3.exoplayer.audio.DefaultAudioSink$AudioOutputListener access$2200(androidx.media3.exoplayer.audio.DefaultAudioSink p0)
    {
        return p0.audioOutputListener;
    }

    public static synthetic androidx.media3.exoplayer.audio.AudioSink$Listener access$2300(androidx.media3.exoplayer.audio.DefaultAudioSink p0)
    {
        return p0.listener;
    }

    public static synthetic boolean access$2400(androidx.media3.exoplayer.audio.DefaultAudioSink p0)
    {
        return p0.playing;
    }

    public static synthetic boolean access$2502(androidx.media3.exoplayer.audio.DefaultAudioSink p0, boolean p1)
    {
        p0.handledOffloadOnPresentationEnded = p1;
        return p1;
    }

    public static synthetic androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration access$2600(androidx.media3.exoplayer.audio.DefaultAudioSink p0)
    {
        return p0.configuration;
    }

    public static synthetic androidx.media3.exoplayer.audio.AudioOutput access$2700(androidx.media3.exoplayer.audio.DefaultAudioSink p0)
    {
        return p0.audioOutput;
    }

    public static synthetic long access$2800(androidx.media3.exoplayer.audio.DefaultAudioSink p2)
    {
        return p2.lastFeedElapsedRealtimeMs;
    }

    public static synthetic java.util.concurrent.atomic.AtomicInteger access$2900()
    {
        return androidx.media3.exoplayer.audio.DefaultAudioSink.pendingReleaseCount;
    }

    public static synthetic boolean access$3000()
    {
        return androidx.media3.exoplayer.audio.DefaultAudioSink.hasPendingAudioOutputReleases();
    }

    private void applyAudioProcessorPlaybackParametersAndSkipSilence(long p9)
    {
        java.util.ArrayDeque v0_1;
        if (this.useAudioOutputPlaybackParams()) {
            v0_1 = androidx.media3.common.PlaybackParameters.DEFAULT;
        } else {
            if (!this.shouldApplyAudioProcessorPlaybackParameters()) {
                v0_1 = androidx.media3.common.PlaybackParameters.DEFAULT;
            } else {
                v0_1 = this.audioProcessorChain.applyPlaybackParameters(this.playbackParameters);
            }
            this.playbackParameters = v0_1;
        }
        androidx.media3.common.PlaybackParameters v2 = v0_1;
        java.util.ArrayDeque v0_3;
        if (!this.shouldApplyAudioProcessorPlaybackParameters()) {
            v0_3 = 0;
        } else {
            v0_3 = this.audioProcessorChain.applySkipSilenceEnabled(this.skipSilenceEnabled);
        }
        this.skipSilenceEnabled = v0_3;
        this.mediaPositionParametersCheckpoints.add(new androidx.media3.exoplayer.audio.DefaultAudioSink$MediaPositionParameters(v2, Math.max(0, p9), androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration.access$800(this.configuration, this.getWrittenFrames()), 0));
        this.setupAudioProcessors();
        androidx.media3.exoplayer.audio.AudioSink$Listener v9_2 = this.listener;
        if (v9_2 != null) {
            v9_2.onSkipSilenceEnabledChanged(this.skipSilenceEnabled);
        }
        return;
    }

    private long applyMediaPositionParameters(long p6)
    {
        while ((!this.mediaPositionParametersCheckpoints.isEmpty()) && (p6 >= ((androidx.media3.exoplayer.audio.DefaultAudioSink$MediaPositionParameters) this.mediaPositionParametersCheckpoints.getFirst()).audioOutputPositionUs)) {
            this.mediaPositionParameters = ((androidx.media3.exoplayer.audio.DefaultAudioSink$MediaPositionParameters) this.mediaPositionParametersCheckpoints.remove());
        }
        androidx.media3.exoplayer.audio.DefaultAudioSink$MediaPositionParameters v0_1 = this.mediaPositionParameters;
        long v6_1 = (p6 - v0_1.audioOutputPositionUs);
        androidx.media3.exoplayer.audio.DefaultAudioSink$MediaPositionParameters v0_4 = androidx.media3.common.util.Util.getMediaDurationForPlayoutDuration(v6_1, v0_1.playbackParameters.speed);
        if (!this.mediaPositionParametersCheckpoints.isEmpty()) {
            long v6_2 = this.mediaPositionParameters;
            return ((v6_2.mediaTimeUs + v0_4) + v6_2.mediaPositionDriftUs);
        } else {
            long v6_4 = this.audioProcessorChain.getMediaDuration(v6_1);
            long v2_6 = this.mediaPositionParameters;
            long v3_1 = (v2_6.mediaTimeUs + v6_4);
            v2_6.mediaPositionDriftUs = (v6_4 - v0_4);
            return v3_1;
        }
    }

    private long applySkipping(long p6)
    {
        long v0_1 = this.audioProcessorChain.getSkippedOutputFrameCount();
        long v6_1 = (p6 + androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration.access$800(this.configuration, v0_1));
        long v2_4 = this.skippedOutputFrameCountAtLastPosition;
        if (v0_1 > v2_4) {
            long v2_1 = androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration.access$800(this.configuration, (v0_1 - v2_4));
            this.skippedOutputFrameCountAtLastPosition = v0_1;
            this.handleSkippedSilence(v2_1);
        }
        return v6_1;
    }

    public static synthetic void b(androidx.media3.exoplayer.audio.DefaultAudioSink p0)
    {
        p0.maybeReportSkippedSilence();
        return;
    }

    private androidx.media3.exoplayer.audio.AudioOutput buildAudioOutput(androidx.media3.exoplayer.audio.AudioOutputProvider$OutputConfig p11)
    {
        try {
            androidx.media3.exoplayer.audio.AudioSink$Listener v11_2 = this.audioOutputProvider.getAudioOutput(p11);
            return v11_2;
        } catch (androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration v0_2) {
            androidx.media3.exoplayer.audio.AudioSink$InitializationException v1_0 = new androidx.media3.exoplayer.audio.AudioSink$InitializationException(0, v11_2.sampleRate, v11_2.channelMask, v11_2.encoding, v11_2.bufferSize, androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration.access$1300(this.configuration), v11_2.isOffload, v0_2);
            androidx.media3.exoplayer.audio.AudioSink$Listener v11_1 = this.listener;
            if (v11_1 != null) {
                v11_1.onAudioSinkError(v1_0);
            }
            throw v1_0;
        }
    }

    private androidx.media3.exoplayer.audio.AudioOutput buildAudioOutputWithRetry()
    {
        try {
            return this.buildAudioOutput(androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration.access$1100(this.configuration));
        } catch (androidx.media3.exoplayer.audio.AudioSink$InitializationException v0_3) {
            if (androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration.access$1100(this.configuration).bufferSize > 1000000) {
                androidx.media3.exoplayer.audio.AudioSink$InitializationException v1_5 = androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration.access$1100(this.configuration).buildUpon().setBufferSize(1000000).build();
                try {
                    androidx.media3.exoplayer.audio.AudioOutput v2_1 = this.buildAudioOutput(v1_5);
                    this.configuration = androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration.access$1500(this.configuration, v1_5);
                    return v2_1;
                } catch (androidx.media3.exoplayer.audio.AudioSink$InitializationException v1_7) {
                    v0_3.addSuppressed(v1_7);
                }
            }
            this.maybeDisableOffload();
            throw v0_3;
        }
    }

    private void drainOutputBuffer(long p9)
    {
        if ((this.outputBuffer != null) && (!this.writeExceptionPendingExceptionHolder.shouldWaitBeforeRetry())) {
            long v0_7 = this.outputBuffer.remaining();
            int v3 = 1;
            try {
                long v9_1 = this.audioOutput.write(this.outputBuffer, this.inputBufferAccessUnitCount, p9);
                this.lastFeedElapsedRealtimeMs = android.os.SystemClock.elapsedRealtime();
                this.writeExceptionPendingExceptionHolder.clear();
            } catch (long v9_2) {
                if (!v9_2.isRecoverable) {
                    v3 = 0;
                } else {
                    if (this.getWrittenFrames() <= 0) {
                        if (!this.audioOutput.isOffloadedPlayback()) {
                        } else {
                            this.maybeDisableOffload();
                        }
                    }
                }
                java.nio.ByteBuffer v10_8 = new androidx.media3.exoplayer.audio.AudioSink$WriteException(v9_2.errorCode, androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration.access$1300(this.configuration), v3);
                long v0_4 = this.listener;
                if (v0_4 != 0) {
                    v0_4.onAudioSinkError(v10_8);
                }
                if (v9_2.isRecoverable) {
                    throw v10_8;
                } else {
                    this.writeExceptionPendingExceptionHolder.throwExceptionIfDeadlineIsReached(v10_8);
                    return;
                }
            }
            if (this.audioOutput.isOffloadedPlayback()) {
                if (this.writtenEncodedFrames > 0) {
                    this.isWaitingForOffloadEndOfStreamHandled = 0;
                }
                if (this.playing) {
                    java.nio.ByteBuffer v10_11 = this.listener;
                    if ((v10_11 != null) && ((v9_1 == 0) && (!this.isWaitingForOffloadEndOfStreamHandled))) {
                        v10_11.onOffloadBufferFull();
                    }
                }
            }
            if (androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration.access$1700(this.configuration)) {
                this.writtenPcmBytes = (this.writtenPcmBytes + ((long) (v0_7 - this.outputBuffer.remaining())));
            }
            if (v9_1 != 0) {
                if (!androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration.access$1700(this.configuration)) {
                    if (this.outputBuffer != this.inputBuffer) {
                        v3 = 0;
                    }
                    S3.v.checkState(v3);
                    this.writtenEncodedFrames = ((((long) this.framesPerEncodedSample) * ((long) this.inputBufferAccessUnitCount)) + this.writtenEncodedFrames);
                }
                this.outputBuffer = 0;
            }
        }
        return;
    }

    private boolean drainToEndOfStream()
    {
        if (this.audioProcessingPipeline.isOperational()) {
            this.audioProcessingPipeline.queueEndOfStream();
            this.processBuffers(-9223372036854775808);
            if (this.audioProcessingPipeline.isEnded()) {
                boolean v0_3 = this.outputBuffer;
                if ((!v0_3) || (!v0_3.hasRemaining())) {
                    return 1;
                }
            }
            return 0;
        } else {
            this.drainOutputBuffer(-9223372036854775808);
            if (this.outputBuffer != null) {
                return 0;
            } else {
                return 1;
            }
        }
    }

    private static int getDeviceIdFromContext(android.content.Context p0)
    {
        return androidx.media3.exoplayer.audio.DefaultAudioSink.resolveDefaultVirtualDeviceIds(androidx.media3.exoplayer.audio.s.a(p0));
    }

    private androidx.media3.exoplayer.audio.AudioOutputProvider$FormatConfig getFormatConfig(androidx.media3.common.Format p2)
    {
        return this.getFormatConfig(p2, -1);
    }

    private androidx.media3.exoplayer.audio.AudioOutputProvider$FormatConfig getFormatConfig(androidx.media3.common.Format p2, int p3)
    {
        boolean v0_3;
        androidx.media3.exoplayer.audio.AudioOutputProvider$FormatConfig$Builder vtmp3 = new androidx.media3.exoplayer.audio.AudioOutputProvider$FormatConfig$Builder(p2).setAudioAttributes(this.audioAttributes).setEnableHighResolutionPcmOutput(this.enableFloatOutput).setEnablePlaybackParameters(this.preferAudioOutputPlaybackParameters);
        if (this.offloadMode == 0) {
            v0_3 = 0;
        } else {
            v0_3 = 1;
        }
        return vtmp3.setEnableOffload(v0_3).setPreferredDevice(this.preferredDevice).setAudioSessionId(this.audioSessionId).setEnableTunneling(this.tunneling).setPreferredBufferSize(p3).setVirtualDeviceId(this.virtualDeviceId).build();
    }

    public static int getFramesPerEncodedSample(int p2, java.nio.ByteBuffer p3)
    {
        if (p2 == 20) {
            return w0.c0.parseOggPacketAudioSampleCount(p3);
        } else {
            if (p2 != 30) {
                switch (p2) {
                    case 5:
                    case 6:
                        return w0.d.parseAc3SyncframeAudioSampleCount(p3);
                    case 7:
                    case 8:
                        break;
                    case 7:
                    case 8:
                        break;
                    case 9:
                        int v2_4 = w0.a0.parseMpegAudioFrameSampleCount(androidx.media3.common.util.Util.getBigEndianInt(p3, p3.position()));
                        if (v2_4 == -1) {
                            throw new IllegalArgumentException();
                        } else {
                            return v2_4;
                        }
                    case 10:
                        return 1024;
                    case 11:
                    case 12:
                        return 2048;
                    default:
                        switch (p2) {
                            case 14:
                                int v2_12 = w0.d.findTrueHdSyncframeOffset(p3);
                                if (v2_12 != -1) {
                                    return (w0.d.parseTrueHdSyncframeAudioSampleCount(p3, v2_12) * 16);
                                } else {
                                    return 0;
                                }
                            case 15:
                                return 512;
                            case 16:
                                return 1024;
                            case 17:
                                return w0.g.parseAc4SyncframeAudioSampleCount(p3);
                            default:
                                throw new IllegalStateException(A.y.f(p2, "Unexpected audio encoding: "));
                        }
                        return w0.d.parseAc3SyncframeAudioSampleCount(p3);
                }
            }
            return w0.B.parseDtsAudioSampleCount(p3);
        }
    }

    private static int getNonPcmMaximumEncodedRateBytesPerSecond(int p1)
    {
        int v0_1;
        int v1_1 = w0.H.getMaximumEncodedRateBytesPerSecond(p1);
        if (v1_1 == -2147483647) {
            v0_1 = 0;
        } else {
            v0_1 = 1;
        }
        S3.v.checkState(v0_1);
        return v1_1;
    }

    private long getSubmittedFrames()
    {
        if (!androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration.access$1700(this.configuration)) {
            return this.submittedEncodedFrames;
        } else {
            return (this.submittedPcmBytes / ((long) androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration.access$2000(this.configuration)));
        }
    }

    private long getWrittenFrames()
    {
        if (!androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration.access$1700(this.configuration)) {
            return this.writtenEncodedFrames;
        } else {
            return androidx.media3.common.util.Util.ceilDivide(this.writtenPcmBytes, ((long) androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration.access$2100(this.configuration)));
        }
    }

    private void handleSkippedSilence(long p3)
    {
        this.accumulatedSkippedSilenceDurationUs = (this.accumulatedSkippedSilenceDurationUs + p3);
        if (this.reportSkippedSilenceHandler == null) {
            this.reportSkippedSilenceHandler = new android.os.Handler(android.os.Looper.myLooper());
        }
        this.reportSkippedSilenceHandler.removeCallbacksAndMessages(0);
        this.reportSkippedSilenceHandler.postDelayed(new androidx.media3.exoplayer.audio.o(this, 1), 100);
        return;
    }

    private boolean hasAudioOutputPendingData(long p4)
    {
        if (p4 <= androidx.media3.common.util.Util.durationUsToSampleCount(this.audioOutput.getPositionUs(), ((androidx.media3.exoplayer.audio.AudioOutput) S3.v.checkNotNull(this.audioOutput)).getSampleRate())) {
            return 0;
        } else {
            return 1;
        }
    }

    private static boolean hasPendingAudioOutputReleases()
    {
        if (androidx.media3.exoplayer.audio.DefaultAudioSink.pendingReleaseCount.get() <= 0) {
            return 0;
        } else {
            return 1;
        }
    }

    private boolean initializeAudioOutput()
    {
        androidx.media3.exoplayer.audio.AudioSink$Listener v1_2 = 0;
        if (!this.initializationExceptionPendingExceptionHolder.shouldWaitBeforeRetry()) {
            this.audioOutput = this.buildAudioOutputWithRetry();
            int v0_1 = new androidx.media3.exoplayer.audio.DefaultAudioSink$AudioOutputListener(this, androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration.access$1100(this.configuration), 0);
            this.audioOutputListener = v0_1;
            this.audioOutput.addListener(v0_1);
            int v0_2 = this.audioOffloadListener;
            if (v0_2 != 0) {
                v0_2.onOffloadedPlayback(this.audioOutput.isOffloadedPlayback());
            }
            if ((this.audioOutput.isOffloadedPlayback()) && (androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration.access$1100(this.configuration).useOffloadGapless)) {
                this.audioOutput.setOffloadDelayPadding(androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration.access$1300(this.configuration).encoderDelay, androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration.access$1300(this.configuration).encoderPadding);
            }
            int v0_10 = this.playerId;
            if (v0_10 != 0) {
                this.audioOutput.setPlayerId(v0_10);
            }
            this.setVolumeInternal();
            int v0_12 = this.auxEffectInfo.effectId;
            if (v0_12 != 0) {
                this.audioOutput.attachAuxEffect(v0_12);
                this.audioOutput.setAuxEffectSendLevel(this.auxEffectInfo.sendLevel);
            }
            int v0_14 = this.preferredDevice;
            if (v0_14 != 0) {
                this.audioOutput.setPreferredDevice(v0_14);
            }
            this.startMediaTimeUsNeedsInit = 1;
            int v2_15 = this.audioOutput.getAudioSessionId();
            if (v2_15 != this.audioSessionId) {
                v1_2 = 1;
            }
            this.audioSessionId = v2_15;
            int v2_16 = this.listener;
            if (v2_16 != 0) {
                v2_16.onAudioTrackInitialized(androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration.access$1400(this.configuration));
                if (v1_2 != null) {
                    this.pendingAudioSessionIdChangeConfirmation = 1;
                    androidx.media3.exoplayer.audio.AudioSink$Listener v1_3 = this.configuration;
                    this.configuration = androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration.access$1500(v1_3, androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration.access$1100(v1_3).buildUpon().setAudioSessionId(this.audioSessionId).build());
                    androidx.media3.exoplayer.audio.AudioSink$Listener v1_5 = this.pendingConfiguration;
                    if (v1_5 != null) {
                        this.pendingConfiguration = androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration.access$1500(v1_5, androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration.access$1100(v1_5).buildUpon().setAudioSessionId(this.audioSessionId).build());
                    }
                    this.listener.onAudioSessionIdChanged(this.audioSessionId);
                }
            }
            return 1;
        } else {
            return 0;
        }
    }

    private boolean isAudioOutputInitialized()
    {
        if (this.audioOutput == null) {
            return 0;
        } else {
            return 1;
        }
    }

    private synthetic void lambda$maybeAddAudioOutputProviderListener$0()
    {
        androidx.media3.exoplayer.audio.AudioSink$Listener v0 = this.listener;
        if (v0 != null) {
            v0.onAudioCapabilitiesChanged();
        }
        return;
    }

    private void maybeAddAudioOutputProviderListener()
    {
        if ((this.audioOutputProviderListener == null) && (this.context != null)) {
            androidx.media3.exoplayer.audio.u v0_3 = new androidx.media3.exoplayer.audio.u(this);
            this.audioOutputProviderListener = v0_3;
            this.audioOutputProvider.addListener(v0_3);
        }
        return;
    }

    private void maybeDisableOffload()
    {
        if (androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration.access$1100(this.configuration).isOffload) {
            this.offloadDisabledUntilNextConfiguration = 1;
            return;
        } else {
            return;
        }
    }

    private java.nio.ByteBuffer maybeRampUpVolume(java.nio.ByteBuffer p6)
    {
        if (androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration.access$1700(this.configuration)) {
            int v0_2 = ((int) androidx.media3.common.util.Util.durationUsToSampleCount(androidx.media3.common.util.Util.msToUs(20), androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration.access$1100(this.configuration).sampleRate));
            int v1_0 = this.getWrittenFrames();
            if (v1_0 < ((long) v0_2)) {
                return androidx.media3.exoplayer.audio.PcmAudioUtil.rampUpVolume(p6, androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration.access$1100(this.configuration).encoding, androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration.access$2100(this.configuration), ((int) v1_0), v0_2);
            }
        }
        return p6;
    }

    private void maybeReportSkippedSilence()
    {
        if (this.accumulatedSkippedSilenceDurationUs >= 300000) {
            this.listener.onSilenceSkipped();
            this.accumulatedSkippedSilenceDurationUs = 0;
        }
        return;
    }

    private void playPendingData()
    {
        if (!this.stoppedAudioOutput) {
            this.stoppedAudioOutput = 1;
            if (this.audioOutput.isOffloadedPlayback()) {
                this.handledOffloadOnPresentationEnded = 0;
            }
            this.audioOutput.stop();
        }
        return;
    }

    private void processBuffers(long p3)
    {
        this.drainOutputBuffer(p3);
        if (this.outputBuffer == null) {
            if (!this.audioProcessingPipeline.isOperational()) {
                androidx.media3.common.audio.AudioProcessingPipeline v0_7 = this.inputBuffer;
                if (v0_7 == null) {
                    return;
                } else {
                    this.setOutputBuffer(v0_7);
                    this.drainOutputBuffer(p3);
                    return;
                }
            }
            while (!this.audioProcessingPipeline.isEnded()) {
                do {
                    androidx.media3.common.audio.AudioProcessingPipeline v0_2 = this.audioProcessingPipeline.getOutput();
                    if (!v0_2.hasRemaining()) {
                        androidx.media3.common.audio.AudioProcessingPipeline v0_3 = this.inputBuffer;
                        if ((v0_3 == null) || (!v0_3.hasRemaining())) {
                            break;
                        }
                        this.audioProcessingPipeline.queueInput(this.inputBuffer);
                    } else {
                        this.setOutputBuffer(v0_2);
                        this.drainOutputBuffer(p3);
                    }
                } while(this.outputBuffer == null);
            }
        }
        return;
    }

    private void reconfigureAndFlush()
    {
        if (this.configuration != null) {
            androidx.media3.exoplayer.audio.AudioOutputProvider$ConfigurationException v0_3 = this.pendingConfiguration;
            if (v0_3 != null) {
                this.configuration = v0_3;
                this.pendingConfiguration = 0;
            }
            try {
                this.configuration = new androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration(androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration.access$1300(this.configuration), androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration.access$1900(this.configuration), androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration.access$2000(this.configuration), androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration.access$2100(this.configuration), this.audioOutputProvider.getOutputConfig(this.getFormatConfig(androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration.access$1900(this.configuration))), androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration.access$1000(this.configuration), 0);
            } catch (androidx.media3.exoplayer.audio.AudioOutputProvider$ConfigurationException v0_7) {
                throw new IllegalStateException(new androidx.media3.exoplayer.audio.AudioSink$ConfigurationException(v0_7, androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration.access$1300(this.configuration)));
            }
        }
        this.flush();
        return;
    }

    private void resetSinkStateForFlush()
    {
        this.submittedPcmBytes = 0;
        this.submittedEncodedFrames = 0;
        this.writtenPcmBytes = 0;
        this.writtenEncodedFrames = 0;
        this.isWaitingForOffloadEndOfStreamHandled = 0;
        this.framesPerEncodedSample = 0;
        this.mediaPositionParameters = new androidx.media3.exoplayer.audio.DefaultAudioSink$MediaPositionParameters(this.playbackParameters, 0, 0, 0);
        this.startMediaTimeUs = 0;
        this.afterDrainParameters = 0;
        this.mediaPositionParametersCheckpoints.clear();
        this.inputBuffer = 0;
        this.inputBufferAccessUnitCount = 0;
        this.outputBuffer = 0;
        this.stoppedAudioOutput = 0;
        this.handledEndOfStream = 0;
        this.handledOffloadOnPresentationEnded = 0;
        this.trimmingAudioProcessor.resetTrimmedFrameCount();
        this.setupAudioProcessors();
        return;
    }

    private static int resolveDefaultVirtualDeviceIds(int p1)
    {
        if ((p1 == 0) || (p1 == -1)) {
            return -1;
        } else {
            return p1;
        }
    }

    private void setAudioOutputPlaybackParameters()
    {
        if (this.isAudioOutputInitialized()) {
            this.audioOutput.setPlaybackParameters(this.playbackParameters);
            this.playbackParameters = this.audioOutput.getPlaybackParameters();
        }
        return;
    }

    private void setAudioProcessorPlaybackParameters(androidx.media3.common.PlaybackParameters p8)
    {
        androidx.media3.exoplayer.audio.DefaultAudioSink$MediaPositionParameters v0_1 = new androidx.media3.exoplayer.audio.DefaultAudioSink$MediaPositionParameters(p8, -9223372036854775807, -9223372036854775807, 0);
        if (!this.isAudioOutputInitialized()) {
            this.mediaPositionParameters = v0_1;
            return;
        } else {
            this.afterDrainParameters = v0_1;
            return;
        }
    }

    private void setOutputBuffer(java.nio.ByteBuffer p2)
    {
        boolean v0_1;
        if (this.outputBuffer != null) {
            v0_1 = 0;
        } else {
            v0_1 = 1;
        }
        S3.v.checkState(v0_1);
        if (p2.hasRemaining()) {
            this.outputBuffer = this.maybeRampUpVolume(p2);
            return;
        } else {
            return;
        }
    }

    private void setVolumeInternal()
    {
        if (this.isAudioOutputInitialized()) {
            this.audioOutput.setVolume(this.volume);
        }
        return;
    }

    private void setupAudioProcessors()
    {
        androidx.media3.common.audio.AudioProcessingPipeline v0_1 = androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration.access$1000(this.configuration);
        this.audioProcessingPipeline = v0_1;
        v0_1.flush();
        return;
    }

    private boolean shouldApplyAudioProcessorPlaybackParameters()
    {
        if ((this.tunneling) || ((!androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration.access$1700(this.configuration)) || (this.shouldUseFloatOutput(androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration.access$1300(this.configuration).pcmEncoding)))) {
            return 0;
        } else {
            return 1;
        }
    }

    private boolean shouldUseFloatOutput(int p2)
    {
        if ((!this.enableFloatOutput) || (!androidx.media3.common.util.Util.isEncodingHighResolutionPcm(p2))) {
            return 0;
        } else {
            return 1;
        }
    }

    private boolean useAudioOutputPlaybackParams()
    {
        int v0_0 = this.configuration;
        if ((v0_0 == 0) || (!androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration.access$1100(v0_0).usePlaybackParameters)) {
            return 0;
        } else {
            return 1;
        }
    }

    public void configure(androidx.media3.common.Format p13, int p14, int[] p15)
    {
        androidx.media3.common.Format v6;
        int v7;
        androidx.media3.common.audio.AudioProcessingPipeline v3_0;
        int v8;
        this.maybeAddAudioOutputProviderListener();
        if (!"audio/raw".equals(p13.sampleMimeType)) {
            v3_0 = new androidx.media3.common.audio.AudioProcessingPipeline(com.google.common.collect.ImmutableList.of());
            v6 = p13;
            v7 = -1;
            v8 = -1;
        } else {
            S3.v.checkArgument(androidx.media3.common.util.Util.isEncodingLinearPcm(p13.pcmEncoding));
            androidx.media3.exoplayer.audio.AudioOutputProvider$ConfigurationException v0_4 = androidx.media3.common.util.Util.getPcmFrameSize(p13.pcmEncoding, p13.channelCount);
            androidx.media3.common.Format v2_2 = new T3.s();
            v2_2.addAll(this.availableAudioProcessors);
            if (!this.shouldUseFloatOutput(p13.pcmEncoding)) {
                v2_2.add(this.toInt16PcmAudioProcessor);
                v2_2.add(this.audioProcessorChain.getAudioProcessors());
            } else {
                v2_2.add(this.toFloatPcmAudioProcessor);
            }
            v3_0 = new androidx.media3.common.audio.AudioProcessingPipeline(v2_2.build());
            if (v3_0.equals(this.audioProcessingPipeline)) {
                v3_0 = this.audioProcessingPipeline;
            }
            this.trimmingAudioProcessor.setTrimFrameCount(p13.encoderDelay, p13.encoderPadding);
            this.channelMappingAudioProcessor.setChannelMap(p15);
            try {
                String v15_10 = v3_0.configure(new androidx.media3.common.audio.AudioProcessor$AudioFormat(p13));
                v8 = androidx.media3.common.util.Util.getPcmFrameSize(v15_10.encoding, v15_10.channelCount);
                v7 = v0_4;
                v6 = p13.buildUpon().setPcmEncoding(v15_10.encoding).setSampleRate(v15_10.sampleRate).setChannelCount(v15_10.channelCount).build();
            } catch (androidx.media3.exoplayer.audio.AudioOutputProvider$ConfigurationException v0_6) {
                throw new androidx.media3.exoplayer.audio.AudioSink$ConfigurationException(v0_6, p13);
            }
        }
        androidx.media3.common.audio.AudioProcessor[] v10 = v3_0;
        if (p14 == null) {
            p14 = -1;
        }
        androidx.media3.common.Format v14_5 = this.getFormatConfig(v6, p14);
        try {
            androidx.media3.exoplayer.audio.AudioOutputProvider$OutputConfig v9 = this.audioOutputProvider.getOutputConfig(v14_5);
        } catch (androidx.media3.exoplayer.audio.AudioOutputProvider$ConfigurationException v0_8) {
            throw new androidx.media3.exoplayer.audio.AudioSink$ConfigurationException(v0_8, p13);
        }
        if (v9.encoding == 0) {
            String v15_2 = new StringBuilder("Invalid output encoding (isOffload=");
            v15_2.append(v9.isOffload);
            v15_2.append(")");
            throw new androidx.media3.exoplayer.audio.AudioSink$ConfigurationException(v15_2.toString(), v14_5.format);
        } else {
            if (v9.channelMask == 0) {
                String v15_6 = new StringBuilder("Invalid output channel config (isOffload=");
                v15_6.append(v9.isOffload);
                v15_6.append(")");
                throw new androidx.media3.exoplayer.audio.AudioSink$ConfigurationException(v15_6.toString(), v14_5.format);
            } else {
                this.offloadDisabledUntilNextConfiguration = 0;
                androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration v4_1 = new androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration(p13, v6, v7, v8, v9, v10, 0);
                if (!this.isAudioOutputInitialized()) {
                    this.configuration = v4_1;
                    return;
                } else {
                    this.pendingConfiguration = v4_1;
                    return;
                }
            }
        }
    }

    public void disableTunneling()
    {
        if (this.tunneling) {
            this.tunneling = 0;
            this.reconfigureAndFlush();
        }
        return;
    }

    public void enableTunnelingV21()
    {
        S3.v.checkState(this.externalAudioSessionIdProvided);
        if (!this.tunneling) {
            this.tunneling = 1;
            this.reconfigureAndFlush();
        }
        return;
    }

    public void flush()
    {
        if (this.isAudioOutputInitialized()) {
            this.resetSinkStateForFlush();
            this.audioOutputListener = 0;
            android.os.Handler v0_8 = this.pendingConfiguration;
            if (v0_8 != null) {
                this.configuration = v0_8;
                this.pendingConfiguration = 0;
            }
            androidx.media3.exoplayer.audio.DefaultAudioSink.pendingReleaseCount.incrementAndGet();
            this.audioOutput.release();
            this.audioOutput = 0;
        }
        this.writeExceptionPendingExceptionHolder.clear();
        this.initializationExceptionPendingExceptionHolder.clear();
        this.skippedOutputFrameCountAtLastPosition = 0;
        this.accumulatedSkippedSilenceDurationUs = 0;
        android.os.Handler v0_5 = this.reportSkippedSilenceHandler;
        if (v0_5 != null) {
            ((android.os.Handler) S3.v.checkNotNull(v0_5)).removeCallbacksAndMessages(0);
        }
        return;
    }

    public androidx.media3.common.AudioAttributes getAudioAttributes()
    {
        return this.audioAttributes;
    }

    public long getAudioTrackBufferSizeUs()
    {
        if (this.isAudioOutputInitialized()) {
            if (!androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration.access$1700(this.configuration)) {
                return androidx.media3.common.util.Util.scaleLargeValue(this.audioOutput.getBufferSizeInFrames(), 1000000, ((long) androidx.media3.exoplayer.audio.DefaultAudioSink.getNonPcmMaximumEncodedRateBytesPerSecond(androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration.access$1100(this.configuration).encoding)), java.math.RoundingMode.DOWN);
            } else {
                return androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration.access$800(this.configuration, this.audioOutput.getBufferSizeInFrames());
            }
        } else {
            return -9223372036854775807;
        }
    }

    public long getCurrentPositionUs(boolean p5)
    {
        if ((this.isAudioOutputInitialized()) && (!this.startMediaTimeUsNeedsInit)) {
            return this.applySkipping(this.applyMediaPositionParameters(Math.min(this.audioOutput.getPositionUs(), androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration.access$800(this.configuration, this.getWrittenFrames()))));
        } else {
            return -9223372036854775808;
        }
    }

    public androidx.media3.exoplayer.audio.AudioOffloadSupport getFormatOffloadSupport(androidx.media3.common.Format p3)
    {
        if (!this.offloadDisabledUntilNextConfiguration) {
            androidx.media3.exoplayer.audio.AudioOffloadSupport v3_6 = this.audioOutputProvider.getFormatSupport(this.getFormatConfig(p3));
            return new androidx.media3.exoplayer.audio.AudioOffloadSupport$Builder().setIsFormatSupported(v3_6.isFormatSupportedForOffload).setIsGaplessSupported(v3_6.isGaplessSupportedForOffload).setIsSpeedChangeSupported(v3_6.isSpeedChangeSupportedForOffload).build();
        } else {
            return androidx.media3.exoplayer.audio.AudioOffloadSupport.DEFAULT_UNSUPPORTED;
        }
    }

    public int getFormatSupport(androidx.media3.common.Format p7)
    {
        int v4_1;
        if (!androidx.media3.common.util.Util.isEncodingLinearPcm(p7.pcmEncoding)) {
            v4_1 = 0;
        } else {
            int v0_1 = this.shouldUseFloatOutput(p7.pcmEncoding);
            if ((v0_1 == 0) || (p7.pcmEncoding == 4)) {
                v4_1 = 0;
            } else {
                p7 = p7.buildUpon().setPcmEncoding(4).build();
                v4_1 = 1;
            }
            if ((v0_1 == 0) && (p7.pcmEncoding != 2)) {
                p7 = p7.buildUpon().setPcmEncoding(2).build();
                v4_1 = 1;
            }
        }
        androidx.media3.common.Format v7_7 = this.audioOutputProvider.getFormatSupport(this.getFormatConfig(p7)).supportLevel;
        if (v7_7 == 1) {
            return 1;
        } else {
            if (v7_7 == 2) {
                if (v4_1 == 0) {
                    return 2;
                } else {
                    return 1;
                }
            } else {
                return 0;
            }
        }
    }

    public androidx.media3.common.PlaybackParameters getPlaybackParameters()
    {
        return this.playbackParameters;
    }

    public boolean getSkipSilenceEnabled()
    {
        return this.skipSilenceEnabled;
    }

    public boolean handleBuffer(java.nio.ByteBuffer p18, long p19, int p21)
    {
        int v5_0;
        void v1_0 = this;
        int v5_32 = this.inputBuffer;
        if ((v5_32 != 0) && (p18 != v5_32)) {
            v5_0 = 0;
        } else {
            v5_0 = 1;
        }
        S3.v.checkArgument(v5_0);
        if (this.pendingConfiguration != null) {
            if (this.drainToEndOfStream()) {
                if (androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration.access$1600(this.pendingConfiguration, this.configuration)) {
                    this.configuration = this.pendingConfiguration;
                    this.pendingConfiguration = 0;
                    int v5_25 = this.audioOutput;
                    if ((v5_25 != 0) && ((v5_25.isOffloadedPlayback()) && (androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration.access$1100(this.configuration).useOffloadGapless))) {
                        this.audioOutput.setOffloadEndOfStream();
                        this.audioOutput.setOffloadDelayPadding(androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration.access$1300(this.configuration).encoderDelay, androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration.access$1300(this.configuration).encoderPadding);
                        this.isWaitingForOffloadEndOfStreamHandled = 1;
                    }
                } else {
                    v1_0 = this.playPendingData();
                    if (!v1_0.hasPendingData()) {
                        v1_0.flush();
                    } else {
                        return 0;
                    }
                }
                v1_0 = v1_0.applyAudioProcessorPlaybackParametersAndSkipSilence(p19);
            } else {
                return 0;
            }
        }
        try {
            if ((v1_0.isAudioOutputInitialized()) || (v1_0.initializeAudioOutput())) {
                v1_0.initializationExceptionPendingExceptionHolder.clear();
                if (v1_0.startMediaTimeUsNeedsInit) {
                    v1_0.startMediaTimeUs = Math.max(0, p19);
                    v1_0.startMediaTimeUsNeedsSync = 0;
                    v1_0.startMediaTimeUsNeedsInit = 0;
                    if (v1_0.useAudioOutputPlaybackParams()) {
                        v1_0 = v1_0.setAudioOutputPlaybackParameters();
                    }
                    v1_0 = v1_0.applyAudioProcessorPlaybackParametersAndSkipSilence(p19);
                    if (v1_0.playing) {
                        v1_0.play();
                    }
                }
                if (v1_0.inputBuffer == null) {
                    int v5_42;
                    if (p18.order() != java.nio.ByteOrder.LITTLE_ENDIAN) {
                        v5_42 = 0;
                    } else {
                        v5_42 = 1;
                    }
                    S3.v.checkArgument(v5_42);
                    if (p18.hasRemaining()) {
                        if ((!androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration.access$1700(v1_0.configuration)) && (v1_0.framesPerEncodedSample == 0)) {
                            int v5_6 = androidx.media3.exoplayer.audio.DefaultAudioSink.getFramesPerEncodedSample(androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration.access$1100(v1_0.configuration).encoding, p18);
                            v1_0.framesPerEncodedSample = v5_6;
                            if (v5_6 == 0) {
                                return 1;
                            }
                        }
                        if (v1_0.afterDrainParameters != null) {
                            if (v1_0.drainToEndOfStream()) {
                                v1_0 = v1_0.applyAudioProcessorPlaybackParametersAndSkipSilence(p19);
                                v1_0.afterDrainParameters = 0;
                            } else {
                                return 0;
                            }
                        }
                        long v11_1 = (v1_0.startMediaTimeUs + androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration.access$1800(v1_0.configuration, (v1_0.getSubmittedFrames() - v1_0.trimmingAudioProcessor.getTrimmedFrameCount())));
                        if ((!v1_0.startMediaTimeUsNeedsSync) && (Math.abs((v11_1 - p19)) > 200000)) {
                            int v5_13 = v1_0.listener;
                            if (v5_13 != 0) {
                                v5_13.onAudioSinkError(new androidx.media3.exoplayer.audio.AudioSink$UnexpectedDiscontinuityException(p19, v11_1));
                            }
                            v1_0.startMediaTimeUsNeedsSync = 1;
                        }
                        if (v1_0.startMediaTimeUsNeedsSync) {
                            if (v1_0.drainToEndOfStream()) {
                                long v11_2 = (p19 - v11_1);
                                v1_0.startMediaTimeUs = (v1_0.startMediaTimeUs + v11_2);
                                v1_0.startMediaTimeUsNeedsSync = 0;
                                v1_0 = v1_0.applyAudioProcessorPlaybackParametersAndSkipSilence(p19);
                                int v5_16 = v1_0.listener;
                                if ((v5_16 != 0) && (v11_2 != 0)) {
                                    v5_16.onPositionDiscontinuity();
                                }
                            } else {
                                return 0;
                            }
                        }
                        if (!androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration.access$1700(v1_0.configuration)) {
                            v1_0.submittedEncodedFrames = ((((long) v1_0.framesPerEncodedSample) * ((long) p21)) + v1_0.submittedEncodedFrames);
                        } else {
                            v1_0.submittedPcmBytes = (v1_0.submittedPcmBytes + ((long) p18.remaining()));
                        }
                        v1_0.inputBuffer = p18;
                        v1_0.inputBufferAccessUnitCount = p21;
                    } else {
                        return 1;
                    }
                }
                void v1_1 = v1_0.processBuffers(p19);
                if (v1_1.inputBuffer.hasRemaining()) {
                    if (!v1_1.audioOutput.isStalled()) {
                        return 0;
                    } else {
                        androidx.media3.common.util.Log.w("DefaultAudioSink", "Resetting stalled audio output");
                        v1_1.flush();
                        return 1;
                    }
                } else {
                    v1_1.inputBuffer = 0;
                    v1_1.inputBufferAccessUnitCount = 0;
                    return 1;
                }
            } else {
                return 0;
            }
        } catch (String v0_6) {
            if (v0_6.isRecoverable) {
                throw v0_6;
            } else {
                v1_0.initializationExceptionPendingExceptionHolder.throwExceptionIfDeadlineIsReached(v0_6);
                return 0;
            }
        }
    }

    public void handleDiscontinuity()
    {
        this.startMediaTimeUsNeedsSync = 1;
        return;
    }

    public boolean hasPendingData()
    {
        if (((!this.isAudioOutputInitialized()) || ((android.os.Build$VERSION.SDK_INT >= 29) && ((this.audioOutput.isOffloadedPlayback()) && (this.handledOffloadOnPresentationEnded)))) || (!this.hasAudioOutputPendingData(this.getWrittenFrames()))) {
            return 0;
        } else {
            return 1;
        }
    }

    public boolean isEnded()
    {
        if ((this.isAudioOutputInitialized()) && ((!this.handledEndOfStream) || (this.hasPendingData()))) {
            return 0;
        } else {
            return 1;
        }
    }

    public void pause()
    {
        this.playing = 0;
        if (this.isAudioOutputInitialized()) {
            this.audioOutput.pause();
        }
        return;
    }

    public void play()
    {
        this.playing = 1;
        if (this.isAudioOutputInitialized()) {
            this.audioOutput.play();
        }
        return;
    }

    public void playToEndOfStream()
    {
        if ((!this.handledEndOfStream) && ((this.isAudioOutputInitialized()) && (this.drainToEndOfStream()))) {
            this.playPendingData();
            this.handledEndOfStream = 1;
        }
        return;
    }

    public void release()
    {
        this.audioOutputProvider.release();
        return;
    }

    public void reset()
    {
        this.flush();
        int v0_3 = this.availableAudioProcessors.iterator();
        while (v0_3.hasNext()) {
            ((androidx.media3.common.audio.AudioProcessor) v0_3.next()).reset();
        }
        this.toInt16PcmAudioProcessor.reset();
        this.toFloatPcmAudioProcessor.reset();
        int v0_1 = this.audioProcessingPipeline;
        if (v0_1 != 0) {
            v0_1.reset();
        }
        this.playing = 0;
        this.offloadDisabledUntilNextConfiguration = 0;
        return;
    }

    public void setAudioAttributes(androidx.media3.common.AudioAttributes p2)
    {
        if (!this.audioAttributes.equals(p2)) {
            this.audioAttributes = p2;
            if (!this.tunneling) {
                this.reconfigureAndFlush();
                return;
            }
        }
        return;
    }

    public void setAudioOutputProvider(androidx.media3.exoplayer.audio.AudioOutputProvider p2)
    {
        if (!p2.equals(this.audioOutputProvider)) {
            this.audioOutputProvider.release();
            this.audioOutputProvider = p2;
            androidx.media3.exoplayer.audio.AudioOutputProvider$Listener v0_3 = this.audioOutputProviderListener;
            if (v0_3 != null) {
                p2.addListener(v0_3);
            }
            this.reconfigureAndFlush();
            return;
        } else {
            return;
        }
    }

    public void setAudioSessionId(int p3)
    {
        int v1 = 0;
        if (!this.pendingAudioSessionIdChangeConfirmation) {
            if (this.audioSessionId != p3) {
                this.audioSessionId = p3;
                if (p3 != 0) {
                    v1 = 1;
                }
                this.externalAudioSessionIdProvided = v1;
                this.reconfigureAndFlush();
            }
        } else {
            if (this.audioSessionId == p3) {
                this.pendingAudioSessionIdChangeConfirmation = 0;
            }
        }
        return;
    }

    public void setAuxEffectInfo(androidx.media3.common.AuxEffectInfo p5)
    {
        if (!this.auxEffectInfo.equals(p5)) {
            androidx.media3.exoplayer.audio.AudioOutput v0_3 = p5.effectId;
            float v1 = p5.sendLevel;
            androidx.media3.exoplayer.audio.AudioOutput v2 = this.audioOutput;
            if (v2 != null) {
                if (this.auxEffectInfo.effectId != v0_3) {
                    v2.attachAuxEffect(v0_3);
                }
                if (v0_3 != null) {
                    this.audioOutput.setAuxEffectSendLevel(v1);
                }
            }
            this.auxEffectInfo = p5;
            return;
        } else {
            return;
        }
    }

    public void setClock(androidx.media3.common.util.Clock p2)
    {
        this.audioOutputProvider.setClock(p2);
        return;
    }

    public void setListener(androidx.media3.exoplayer.audio.AudioSink$Listener p1)
    {
        this.listener = p1;
        return;
    }

    public void setOffloadDelayPadding(int p2, int p3)
    {
        androidx.media3.exoplayer.audio.AudioOutput v0_0 = this.audioOutput;
        if ((v0_0 != null) && (v0_0.isOffloadedPlayback())) {
            androidx.media3.exoplayer.audio.AudioOutput v0_3 = this.configuration;
            if ((v0_3 != null) && (androidx.media3.exoplayer.audio.DefaultAudioSink$Configuration.access$1100(v0_3).useOffloadGapless)) {
                this.audioOutput.setOffloadDelayPadding(p2, p3);
            }
        }
        return;
    }

    public void setOffloadMode(int p3)
    {
        int v0_1;
        if (android.os.Build$VERSION.SDK_INT < 29) {
            v0_1 = 0;
        } else {
            v0_1 = 1;
        }
        S3.v.checkState(v0_1);
        this.offloadMode = p3;
        return;
    }

    public final synthetic void setOutputStreamOffsetUs(long p1)
    {
        androidx.media3.exoplayer.audio.k.g(this, p1);
        return;
    }

    public void setPlaybackParameters(androidx.media3.common.PlaybackParameters p6)
    {
        this.playbackParameters = new androidx.media3.common.PlaybackParameters(androidx.media3.common.util.Util.constrainValue(p6.speed, 1036831949, 1090519040), androidx.media3.common.util.Util.constrainValue(p6.pitch, 1036831949, 1090519040));
        if (!this.useAudioOutputPlaybackParams()) {
            this.setAudioProcessorPlaybackParameters(p6);
            return;
        } else {
            this.setAudioOutputPlaybackParameters();
            return;
        }
    }

    public void setPlayerId(androidx.media3.exoplayer.analytics.PlayerId p1)
    {
        this.playerId = p1;
        return;
    }

    public void setPreferredDevice(android.media.AudioDeviceInfo p2)
    {
        this.preferredDevice = p2;
        androidx.media3.exoplayer.audio.AudioOutput v0 = this.audioOutput;
        if (v0 != null) {
            v0.setPreferredDevice(p2);
        }
        return;
    }

    public void setSkipSilenceEnabled(boolean p1)
    {
        androidx.media3.common.PlaybackParameters v1_2;
        this.skipSilenceEnabled = p1;
        if (!this.useAudioOutputPlaybackParams()) {
            v1_2 = this.playbackParameters;
        } else {
            v1_2 = androidx.media3.common.PlaybackParameters.DEFAULT;
        }
        this.setAudioProcessorPlaybackParameters(v1_2);
        return;
    }

    public void setVirtualDeviceId(int p2)
    {
        int v2_1 = androidx.media3.exoplayer.audio.DefaultAudioSink.resolveDefaultVirtualDeviceIds(p2);
        if (this.virtualDeviceId != v2_1) {
            this.virtualDeviceId = v2_1;
            this.reconfigureAndFlush();
            return;
        } else {
            return;
        }
    }

    public void setVolume(float p2)
    {
        if (this.volume != p2) {
            this.volume = p2;
            this.setVolumeInternal();
        }
        return;
    }

    public boolean supportsFormat(androidx.media3.common.Format p1)
    {
        if (this.getFormatSupport(p1) == 0) {
            return 0;
        } else {
            return 1;
        }
    }
}
