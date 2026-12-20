package androidx.media3.exoplayer;
public class DefaultRenderersFactory implements androidx.media3.exoplayer.RenderersFactory {
    public static final long DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS = 5000;
    public static final int EXTENSION_RENDERER_MODE_OFF = 0;
    public static final int EXTENSION_RENDERER_MODE_ON = 1;
    public static final int EXTENSION_RENDERER_MODE_PREFER = 2;
    public static final int MAX_DROPPED_VIDEO_FRAME_COUNT_TO_NOTIFY = 50;
    private static final String TAG = "DefaultRenderersFactory";
    private long allowedVideoJoiningTimeMs;
    private final androidx.media3.exoplayer.mediacodec.DefaultMediaCodecAdapterFactory codecAdapterFactory;
    private final android.content.Context context;
    private boolean enableAudioOutputPlaybackParameters;
    private boolean enableDecoderFallback;
    private boolean enableFloatOutput;
    private boolean enableMediaCodecBufferDecodeOnlyFlag;
    private boolean enableMediaCodecVideoRendererPrewarming;
    private int extensionRendererMode;
    private long lateThresholdToDropDecoderInputUs;
    private androidx.media3.exoplayer.mediacodec.MediaCodecSelector mediaCodecSelector;
    private boolean parseAv1SampleDependencies;

    public DefaultRenderersFactory(android.content.Context p3)
    {
        this.context = p3;
        this.codecAdapterFactory = new androidx.media3.exoplayer.mediacodec.DefaultMediaCodecAdapterFactory(p3);
        this.extensionRendererMode = 0;
        this.allowedVideoJoiningTimeMs = 5000;
        this.mediaCodecSelector = androidx.media3.exoplayer.mediacodec.MediaCodecSelector.DEFAULT;
        this.lateThresholdToDropDecoderInputUs = -9223372036854775807;
        return;
    }

    public void buildAudioRenderers(android.content.Context p21, int p22, androidx.media3.exoplayer.mediacodec.MediaCodecSelector p23, boolean p24, androidx.media3.exoplayer.audio.AudioSink p25, android.os.Handler p26, androidx.media3.exoplayer.audio.AudioRendererEventListener p27, java.util.ArrayList p28)
    {
        p28.add(new androidx.media3.exoplayer.audio.MediaCodecAudioRenderer(p21, this.getCodecAdapterFactory(), p23, p24, p26, p27, p25));
        try {
            if (p22 != 0) {
                String v12_6 = p28.size();
                if (p22 == 2) {
                    v12_6--;
                }
                try {
                    Exception v0_25 = Class.forName("androidx.media3.decoder.midi.MidiRenderer");
                    int v13_3 = new Class[4];
                    v13_3[0] = android.content.Context;
                    v13_3[1] = android.os.Handler;
                    v13_3[2] = androidx.media3.exoplayer.audio.AudioRendererEventListener;
                    v13_3[3] = androidx.media3.exoplayer.audio.AudioSink;
                    Exception v0_26 = v0_25.getConstructor(v13_3);
                    int v13_4 = new Object[4];
                    v13_4[0] = p21;
                    v13_4[1] = p26;
                    v13_4[2] = p27;
                    v13_4[3] = p25;
                    int v13_5 = (v12_6 + 1);
                    try {
                        p28.add(v12_6, ((androidx.media3.exoplayer.Renderer) v0_26.newInstance(v13_4)));
                        androidx.media3.common.util.Log.i("DefaultRenderersFactory", "Loaded MidiRenderer.");
                        try {
                            Exception v0_32 = Class.forName("androidx.media3.decoder.opus.LibopusAudioRenderer");
                            String v12_7 = new Class[3];
                            v12_7[0] = android.os.Handler;
                            v12_7[1] = androidx.media3.exoplayer.audio.AudioRendererEventListener;
                            v12_7[2] = androidx.media3.exoplayer.audio.AudioSink;
                            Exception v0_33 = v0_32.getConstructor(v12_7);
                            String v12_8 = new Object[3];
                            v12_8[0] = p26;
                            v12_8[1] = p27;
                            v12_8[2] = p25;
                            String v12_0 = (v13_5 + 1);
                            try {
                                p28.add(v13_5, ((androidx.media3.exoplayer.Renderer) v0_33.newInstance(v12_8)));
                                androidx.media3.common.util.Log.i("DefaultRenderersFactory", "Loaded LibopusAudioRenderer.");
                                try {
                                    Exception v0_39 = Class.forName("androidx.media3.decoder.flac.LibflacAudioRenderer");
                                    int v13_6 = new Class[3];
                                    v13_6[0] = android.os.Handler;
                                    v13_6[1] = androidx.media3.exoplayer.audio.AudioRendererEventListener;
                                    v13_6[2] = androidx.media3.exoplayer.audio.AudioSink;
                                    Exception v0_40 = v0_39.getConstructor(v13_6);
                                    int v13_7 = new Object[3];
                                    v13_7[0] = p26;
                                    v13_7[1] = p27;
                                    v13_7[2] = p25;
                                    int v13_0 = (v12_0 + 1);
                                    try {
                                        p28.add(v12_0, ((androidx.media3.exoplayer.Renderer) v0_40.newInstance(v13_7)));
                                        androidx.media3.common.util.Log.i("DefaultRenderersFactory", "Loaded LibflacAudioRenderer.");
                                        try {
                                            Exception v0_4 = Class.forName("androidx.media3.decoder.ffmpeg.FfmpegAudioRenderer");
                                            String v12_1 = new Class[3];
                                            v12_1[0] = android.os.Handler;
                                            v12_1[1] = androidx.media3.exoplayer.audio.AudioRendererEventListener;
                                            v12_1[2] = androidx.media3.exoplayer.audio.AudioSink;
                                            Exception v0_5 = v0_4.getConstructor(v12_1);
                                            String v12_3 = new Object[3];
                                            v12_3[0] = p26;
                                            v12_3[1] = p27;
                                            v12_3[2] = p25;
                                            String v12_4 = (v13_0 + 1);
                                            try {
                                                p28.add(v13_0, ((androidx.media3.exoplayer.Renderer) v0_5.newInstance(v12_3)));
                                                androidx.media3.common.util.Log.i("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
                                                try {
                                                    Exception v0_11 = Class.forName("androidx.media3.decoder.iamf.LibiamfAudioRenderer");
                                                    int v13_1 = new Class[4];
                                                    v13_1[0] = android.content.Context;
                                                    v13_1[1] = android.os.Handler;
                                                    v13_1[2] = androidx.media3.exoplayer.audio.AudioRendererEventListener;
                                                    v13_1[3] = androidx.media3.exoplayer.audio.AudioSink;
                                                    Exception v0_12 = v0_11.getConstructor(v13_1);
                                                    String v2_2 = new Object[4];
                                                    v2_2[0] = p21;
                                                    v2_2[1] = p26;
                                                    v2_2[2] = p27;
                                                    v2_2[3] = p25;
                                                    String v2_3 = (v12_4 + 1);
                                                    try {
                                                        p28.add(v12_4, ((androidx.media3.exoplayer.Renderer) v0_12.newInstance(v2_2)));
                                                        androidx.media3.common.util.Log.i("DefaultRenderersFactory", "Loaded LibiamfAudioRenderer.");
                                                        try {
                                                            Exception v0_18 = Class.forName("androidx.media3.decoder.mpegh.MpeghAudioRenderer");
                                                            Class[] v7_0 = new Class[3];
                                                            v7_0[0] = android.os.Handler;
                                                            v7_0[1] = androidx.media3.exoplayer.audio.AudioRendererEventListener;
                                                            v7_0[2] = androidx.media3.exoplayer.audio.AudioSink;
                                                            Exception v0_19 = v0_18.getConstructor(v7_0);
                                                            Object[] v3_0 = new Object[3];
                                                            v3_0[0] = p26;
                                                            v3_0[1] = p27;
                                                            v3_0[2] = p25;
                                                            p28.add(v2_3, ((androidx.media3.exoplayer.Renderer) v0_19.newInstance(v3_0)));
                                                            androidx.media3.common.util.Log.i("DefaultRenderersFactory", "Loaded MpeghAudioRenderer.");
                                                        } catch (Exception v0_23) {
                                                            throw new IllegalStateException("Error instantiating MPEG-H extension", v0_23);
                                                        }
                                                    } catch (ClassNotFoundException) {
                                                        v12_4 = v2_3;
                                                        v2_3 = v12_4;
                                                    }
                                                } catch (ClassNotFoundException) {
                                                } catch (Exception v0_16) {
                                                    throw new IllegalStateException("Error instantiating IAMF extension", v0_16);
                                                }
                                            } catch (ClassNotFoundException) {
                                                v13_0 = v12_4;
                                                v12_4 = v13_0;
                                            }
                                        } catch (ClassNotFoundException) {
                                        } catch (Exception v0_9) {
                                            throw new IllegalStateException("Error instantiating FFmpeg extension", v0_9);
                                        }
                                    } catch (ClassNotFoundException) {
                                        v12_0 = v13_0;
                                        v13_0 = v12_0;
                                    }
                                } catch (ClassNotFoundException) {
                                } catch (Exception v0_2) {
                                    throw new IllegalStateException("Error instantiating FLAC extension", v0_2);
                                }
                            } catch (ClassNotFoundException) {
                                v13_5 = v12_0;
                                v12_0 = v13_5;
                            }
                        } catch (ClassNotFoundException) {
                        } catch (Exception v0_37) {
                            throw new IllegalStateException("Error instantiating Opus extension", v0_37);
                        }
                    } catch (ClassNotFoundException) {
                        v12_6 = v13_5;
                        v13_5 = v12_6;
                    }
                } catch (ClassNotFoundException) {
                } catch (Exception v0_30) {
                    throw new IllegalStateException("Error instantiating MIDI extension", v0_30);
                }
            }
        } catch (ClassNotFoundException) {
        }
        return;
    }

    public androidx.media3.exoplayer.audio.AudioSink buildAudioSink(android.content.Context p2, boolean p3, boolean p4)
    {
        return new androidx.media3.exoplayer.audio.DefaultAudioSink$Builder(p2).setEnableFloatOutput(p3).setEnableAudioOutputPlaybackParameters(p4).build();
    }

    public void buildCameraMotionRenderers(android.content.Context p1, int p2, java.util.ArrayList p3)
    {
        p3.add(new androidx.media3.exoplayer.video.spherical.CameraMotionRenderer());
        return;
    }

    public void buildImageRenderers(android.content.Context p1, java.util.ArrayList p2)
    {
        this.buildImageRenderers(p2);
        return;
    }

    public void buildImageRenderers(java.util.ArrayList p4)
    {
        p4.add(new androidx.media3.exoplayer.image.ImageRenderer(this.getImageDecoderFactory(this.context), 0));
        return;
    }

    public void buildMetadataRenderers(android.content.Context p1, androidx.media3.exoplayer.metadata.MetadataOutput p2, android.os.Looper p3, int p4, java.util.ArrayList p5)
    {
        p5.add(new androidx.media3.exoplayer.metadata.MetadataRenderer(p2, p3));
        p5.add(new androidx.media3.exoplayer.metadata.MetadataRenderer(p2, p3));
        return;
    }

    public void buildMiscellaneousRenderers(android.content.Context p1, android.os.Handler p2, int p3, java.util.ArrayList p4)
    {
        return;
    }

    public androidx.media3.exoplayer.Renderer buildSecondaryVideoRenderer(androidx.media3.exoplayer.Renderer p1, android.content.Context p2, int p3, androidx.media3.exoplayer.mediacodec.MediaCodecSelector p4, boolean p5, android.os.Handler p6, androidx.media3.exoplayer.video.VideoRendererEventListener p7, long p8)
    {
        if ((!this.enableMediaCodecVideoRendererPrewarming) || (p1.getClass() != androidx.media3.exoplayer.video.MediaCodecVideoRenderer)) {
            return 0;
        } else {
            androidx.media3.exoplayer.video.MediaCodecVideoRenderer v1_10 = new androidx.media3.exoplayer.video.MediaCodecVideoRenderer$Builder(p2).setCodecAdapterFactory(this.getCodecAdapterFactory()).setMediaCodecSelector(p4).setAllowedJoiningTimeMs(p8).setEnableDecoderFallback(p5).setEventHandler(p6).setEventListener(p7).setMaxDroppedFramesToNotify(50).experimentalSetParseAv1SampleDependencies(this.parseAv1SampleDependencies).experimentalSetLateThresholdToDropDecoderInputUs(this.lateThresholdToDropDecoderInputUs);
            if (android.os.Build$VERSION.SDK_INT >= 34) {
                v1_10 = v1_10.experimentalSetEnableMediaCodecBufferDecodeOnlyFlag(this.enableMediaCodecBufferDecodeOnlyFlag);
            }
            return v1_10.build();
        }
    }

    public void buildTextRenderers(android.content.Context p1, androidx.media3.exoplayer.text.TextOutput p2, android.os.Looper p3, int p4, java.util.ArrayList p5)
    {
        p5.add(new androidx.media3.exoplayer.text.TextRenderer(p2, p3));
        return;
    }

    public void buildVideoRenderers(android.content.Context p22, int p23, androidx.media3.exoplayer.mediacodec.MediaCodecSelector p24, boolean p25, android.os.Handler p26, androidx.media3.exoplayer.video.VideoRendererEventListener p27, long p28, java.util.ArrayList p30)
    {
        Class v11 = Integer.TYPE;
        Class v14 = Long.TYPE;
        int v5_10 = new androidx.media3.exoplayer.video.MediaCodecVideoRenderer$Builder(p22).setCodecAdapterFactory(this.getCodecAdapterFactory()).setMediaCodecSelector(p24).setAllowedJoiningTimeMs(p28).setEnableDecoderFallback(p25).setEventHandler(p26).setEventListener(p27);
        Integer v19 = Integer.valueOf(50);
        int v5_13 = v5_10.setMaxDroppedFramesToNotify(50).experimentalSetParseAv1SampleDependencies(this.parseAv1SampleDependencies).experimentalSetLateThresholdToDropDecoderInputUs(this.lateThresholdToDropDecoderInputUs);
        if (android.os.Build$VERSION.SDK_INT >= 34) {
            v5_13 = v5_13.experimentalSetEnableMediaCodecBufferDecodeOnlyFlag(this.enableMediaCodecBufferDecodeOnlyFlag);
        }
        p30.add(v5_13.build());
        try {
            if (p23 != 0) {
                int v5_15 = p30.size();
                if (p23 == 2) {
                    v5_15--;
                }
                try {
                    Exception v0_15 = Class.forName("androidx.media3.decoder.vp9.LibvpxVideoRenderer");
                    int v7_7 = new Class[4];
                    v7_7[0] = v14;
                    v7_7[1] = android.os.Handler;
                    v7_7[2] = androidx.media3.exoplayer.video.VideoRendererEventListener;
                    v7_7[3] = v11;
                    Exception v0_16 = v0_15.getConstructor(v7_7);
                    String v8_1 = new Object[4];
                    v8_1[0] = Long.valueOf(p28);
                    v8_1[1] = p26;
                    v8_1[2] = p27;
                    v8_1[3] = v19;
                    int v7_0 = (v5_15 + 1);
                    try {
                        p30.add(v5_15, ((androidx.media3.exoplayer.Renderer) v0_16.newInstance(v8_1)));
                        String v8_2 = "DefaultRenderersFactory";
                    } catch (ClassNotFoundException) {
                        v8_2 = "DefaultRenderersFactory";
                        v5_15 = v7_0;
                        v7_0 = v5_15;
                        try {
                            int v5_3;
                            Exception v0_1 = Class.forName("androidx.media3.decoder.av1.Libdav1dVideoRenderer");
                            int v5_0 = new Class[4];
                            v5_0[0] = v14;
                            v5_0[1] = android.os.Handler;
                            v5_0[2] = androidx.media3.exoplayer.video.VideoRendererEventListener;
                            v5_0[3] = v11;
                            Exception v0_2 = v0_1.getConstructor(v5_0);
                            int v22_1 = 1;
                        } catch (ClassNotFoundException) {
                            v22_1 = 1;
                            v5_3 = v7_0;
                            try {
                                Exception v0_8 = Class.forName("androidx.media3.decoder.ffmpeg.ExperimentalFfmpegVideoRenderer");
                                int v7_1 = new Class[4];
                                v7_1[0] = v14;
                                v7_1[v22_1] = android.os.Handler;
                                v7_1[2] = androidx.media3.exoplayer.video.VideoRendererEventListener;
                                v7_1[3] = v11;
                                Exception v0_9 = v0_8.getConstructor(v7_1);
                                Object[] v6_4 = new Object[4];
                                v6_4[0] = Long.valueOf(p28);
                                v6_4[v22_1] = p26;
                                v6_4[2] = p27;
                                v6_4[3] = v19;
                                p30.add(v5_3, ((androidx.media3.exoplayer.Renderer) v0_9.newInstance(v6_4)));
                                androidx.media3.common.util.Log.i(v8_2, "Loaded FfmpegVideoRenderer.");
                            } catch (Exception v0_13) {
                                throw new IllegalStateException("Error instantiating FFmpeg extension", v0_13);
                            }
                        } catch (Exception v0_6) {
                            throw new IllegalStateException("Error instantiating AV1 extension", v0_6);
                        } catch (ClassNotFoundException) {
                        }
                        Object[] v15_1 = new Object[4];
                        v15_1[0] = Long.valueOf(p28);
                        v15_1[1] = p26;
                        v15_1[2] = p27;
                        v15_1[3] = v19;
                        v5_3 = (v7_0 + 1);
                        try {
                            p30.add(v7_0, ((androidx.media3.exoplayer.Renderer) v0_2.newInstance(v15_1)));
                            androidx.media3.common.util.Log.i(v8_2, "Loaded Libdav1dVideoRenderer.");
                        } catch (ClassNotFoundException) {
                            v7_0 = v5_3;
                        }
                    } catch (ClassNotFoundException) {
                    }
                    androidx.media3.common.util.Log.i("DefaultRenderersFactory", "Loaded LibvpxVideoRenderer.");
                } catch (ClassNotFoundException) {
                    v8_2 = "DefaultRenderersFactory";
                } catch (Exception v0_20) {
                    throw new IllegalStateException("Error instantiating VP9 extension", v0_20);
                }
            }
        } catch (ClassNotFoundException) {
        }
        return;
    }

    public androidx.media3.exoplayer.Renderer[] createRenderers(android.os.Handler p11, androidx.media3.exoplayer.video.VideoRendererEventListener p12, androidx.media3.exoplayer.audio.AudioRendererEventListener p13, androidx.media3.exoplayer.text.TextOutput p14, androidx.media3.exoplayer.metadata.MetadataOutput p15)
    {
        androidx.media3.exoplayer.audio.AudioSink v6_0;
        androidx.media3.exoplayer.DefaultRenderersFactory v0 = this;
        java.util.ArrayList v9 = new java.util.ArrayList();
        this.buildVideoRenderers(this.context, this.extensionRendererMode, this.mediaCodecSelector, this.enableDecoderFallback, p11, p12, this.allowedVideoJoiningTimeMs, v9);
        java.util.ArrayList v8 = v9;
        androidx.media3.exoplayer.Renderer[] v11_2 = this.buildAudioSink(this.context, this.enableFloatOutput, this.enableAudioOutputPlaybackParameters);
        if (v11_2 == null) {
            v6_0 = p11;
        } else {
            v6_0 = p11;
            this.buildAudioRenderers(this.context, this.extensionRendererMode, this.mediaCodecSelector, this.enableDecoderFallback, v11_2, p11, p13, v8);
        }
        java.util.ArrayList v5_4 = v8;
        this.buildTextRenderers(this.context, p14, v6_0.getLooper(), v0.extensionRendererMode, v5_4);
        this.buildMetadataRenderers(this.context, p15, v6_0.getLooper(), v0.extensionRendererMode, v5_4);
        this.buildCameraMotionRenderers(v0.context, v0.extensionRendererMode, v5_4);
        this.buildImageRenderers(this.context, v5_4);
        this.buildMiscellaneousRenderers(this.context, v6_0, this.extensionRendererMode, v5_4);
        androidx.media3.exoplayer.Renderer[] v11_7 = new androidx.media3.exoplayer.Renderer[0];
        return ((androidx.media3.exoplayer.Renderer[]) v5_4.toArray(v11_7));
    }

    public androidx.media3.exoplayer.Renderer createSecondaryRenderer(androidx.media3.exoplayer.Renderer p11, android.os.Handler p12, androidx.media3.exoplayer.video.VideoRendererEventListener p13, androidx.media3.exoplayer.audio.AudioRendererEventListener p14, androidx.media3.exoplayer.text.TextOutput p15, androidx.media3.exoplayer.metadata.MetadataOutput p16)
    {
        if (p11.getTrackType() != 2) {
            return 0;
        } else {
            return this.buildSecondaryVideoRenderer(p11, this.context, this.extensionRendererMode, this.mediaCodecSelector, this.enableDecoderFallback, p12, p13, this.allowedVideoJoiningTimeMs);
        }
    }

    public androidx.media3.exoplayer.DefaultRenderersFactory experimentalSetEnableMediaCodecBufferDecodeOnlyFlag(boolean p1)
    {
        this.enableMediaCodecBufferDecodeOnlyFlag = p1;
        return this;
    }

    public final androidx.media3.exoplayer.DefaultRenderersFactory experimentalSetEnableMediaCodecVideoRendererPrewarming(boolean p1)
    {
        this.enableMediaCodecVideoRendererPrewarming = p1;
        return this;
    }

    public final androidx.media3.exoplayer.DefaultRenderersFactory experimentalSetLateThresholdToDropDecoderInputUs(long p1)
    {
        this.lateThresholdToDropDecoderInputUs = p1;
        return this;
    }

    public final androidx.media3.exoplayer.DefaultRenderersFactory experimentalSetMediaCodecAsyncCryptoFlagEnabled(boolean p2)
    {
        this.codecAdapterFactory.experimentalSetAsyncCryptoFlagEnabled(p2);
        return this;
    }

    public final androidx.media3.exoplayer.DefaultRenderersFactory experimentalSetParseAv1SampleDependencies(boolean p1)
    {
        this.parseAv1SampleDependencies = p1;
        return this;
    }

    public final androidx.media3.exoplayer.DefaultRenderersFactory forceDisableMediaCodecAsynchronousQueueing()
    {
        this.codecAdapterFactory.forceDisableAsynchronous();
        return this;
    }

    public final androidx.media3.exoplayer.DefaultRenderersFactory forceEnableMediaCodecAsynchronousQueueing()
    {
        this.codecAdapterFactory.forceEnableAsynchronous();
        return this;
    }

    public androidx.media3.exoplayer.mediacodec.MediaCodecAdapter$Factory getCodecAdapterFactory()
    {
        return this.codecAdapterFactory;
    }

    public androidx.media3.exoplayer.image.ImageDecoder$Factory getImageDecoderFactory(android.content.Context p2)
    {
        return new androidx.media3.exoplayer.image.BitmapFactoryImageDecoder$Factory(p2);
    }

    public final androidx.media3.exoplayer.DefaultRenderersFactory setAllowedVideoJoiningTimeMs(long p1)
    {
        this.allowedVideoJoiningTimeMs = p1;
        return this;
    }

    public final androidx.media3.exoplayer.DefaultRenderersFactory setEnableAudioFloatOutput(boolean p1)
    {
        this.enableFloatOutput = p1;
        return this;
    }

    public final androidx.media3.exoplayer.DefaultRenderersFactory setEnableAudioOutputPlaybackParameters(boolean p1)
    {
        this.enableAudioOutputPlaybackParameters = p1;
        return this;
    }

    public final androidx.media3.exoplayer.DefaultRenderersFactory setEnableAudioTrackPlaybackParams(boolean p1)
    {
        return this.setEnableAudioOutputPlaybackParameters(p1);
    }

    public final androidx.media3.exoplayer.DefaultRenderersFactory setEnableDecoderFallback(boolean p1)
    {
        this.enableDecoderFallback = p1;
        return this;
    }

    public final androidx.media3.exoplayer.DefaultRenderersFactory setExtensionRendererMode(int p1)
    {
        this.extensionRendererMode = p1;
        return this;
    }

    public final androidx.media3.exoplayer.DefaultRenderersFactory setMediaCodecSelector(androidx.media3.exoplayer.mediacodec.MediaCodecSelector p1)
    {
        this.mediaCodecSelector = p1;
        return this;
    }
}
