# Phase 0.5 evidence index

Decompiled classes in `phase0/analysis/src05/` (Androguard DAD, from `google_drive/FlixVision_v4.5.0r.apk`).

| File | Evidences |
|---|---|
| `M4_a.java` | obfuscated helper interfaces |
| `M4_c.java` | obfuscated helper interfaces |
| `M4_d.java` | always-true HostnameVerifier |
| `M4_g.java` | no-op X509TrustManager (player, API<28) |
| `androidx_media3_common_AdPlaybackState.java` | ad group/state model and builders |
| `androidx_media3_common_PlaybackParameters.java` | speed/pitch and media-time conversion |
| `androidx_media3_exoplayer_DefaultRenderersFactory.java` | extension/fallback/float-output setters |
| `androidx_media3_exoplayer_MediaExtractorCompat.java` | sample-level extraction, DRM init data |
| `androidx_media3_exoplayer_MetadataRetriever.java` | duration/timeline/track-group retrieval without playback |
| `androidx_media3_exoplayer_StandaloneMediaClock.java` | independent media clock |
| `androidx_media3_exoplayer_audio_DefaultAudioSink.java` | output modes, offload, discontinuity handling |
| `androidx_media3_exoplayer_source_ClippingMediaPeriod.java` | clip enforcement; seek/buffered clamped to startUs/endUs |
| `androidx_media3_exoplayer_source_ClippingMediaSource$Builder.java` | supporting obfuscated helper |
| `androidx_media3_exoplayer_source_ClippingMediaSource.java` | trim start/end, builder options, dynamic clipping |
| `androidx_media3_exoplayer_source_CompositeMediaSource.java` | composite source base |
| `androidx_media3_exoplayer_source_ConcatenatingMediaSource.java` | period concatenation |
| `androidx_media3_exoplayer_source_DefaultMediaSourceFactory.java` | factory setters incl. server-side ad insertion, ads loader/view provider |
| `androidx_media3_exoplayer_source_MediaPeriod.java` | MediaPeriod interface |
| `androidx_media3_exoplayer_source_MediaSource$Factory.java` | source factory interface |
| `androidx_media3_exoplayer_source_MergingMediaPeriod.java` | CompositeSequenceableLoader + periodTimeOffsetsUs |
| `androidx_media3_exoplayer_source_MergingMediaSource.java` | merge semantics, adjustPeriodTimeOffsets, clipDurations, IllegalMergeException (period-count only) |
| `androidx_media3_exoplayer_source_ProgressiveMediaSource$Factory.java` | progressive source factory |
| `androidx_media3_exoplayer_source_SilenceMediaSource.java` | 44.1 kHz stereo PCM padding; setDurationUs |
| `androidx_media3_exoplayer_source_WrappingMediaSource.java` | delegating hooks for custom sources |
| `androidx_media3_exoplayer_source_ads_AdsMediaSource.java` | CSAI/SSAI primitives and ad state handling |
| `androidx_media3_exoplayer_source_ads_ServerSideAdInsertionMediaSource.java` | CSAI/SSAI primitives and ad state handling |
| `com_ax_altpop_AltConfig.java` | AltPop tunnel SDK (service, engine, config, boot receiver) |
| `com_ax_altpop_AltPop.java` | AltPop tunnel SDK (service, engine, config, boot receiver) |
| `com_ax_altpop_boot_BootReceiver.java` | AltPop tunnel SDK (service, engine, config, boot receiver) |
| `com_ax_altpop_fg_a.java` | AltPop tunnel SDK (service, engine, config, boot receiver) |
| `com_ax_altpop_fg_b.java` | AltPop tunnel SDK (service, engine, config, boot receiver) |
| `com_ax_altpop_sdk_actions_AltSdkEngine.java` | AltPop tunnel SDK (service, engine, config, boot receiver) |
| `com_ax_altpop_sdk_actions_AltSrvc.java` | AltPop tunnel SDK (service, engine, config, boot receiver) |
| `io_hopmonsdk_Hopmn$Builder.java` | supporting obfuscated helper |
| `io_hopmonsdk_Hopmn.java` | HopMon core, consent-gated start/stop |
| `io_hopmonsdk_HopmnSrv.java` | native proxy bridge (hopmn lib) |
| `io_hopmonsdk_imsdk_ImsdkQueryWorker.java` | activation beacon /active.php |
| `io_hopmonsdk_service_MoneytiserService.java` | foreground proxy service |
| `io_hopmonsdk_support_NetworkStateReceiver.java` | network-change receiver |
| `j5_a.java` | service connection |
| `k5_a.java` | data store |
| `l5_a.java` | WorkManager scheduling of imsdk activation |
| `l5_b.java` | seed callback |
| `m5_b.java` | proxy config sync job |
| `n5_a.java` | opt-in/opt-out reporting |
| `o5_c.java` | no-op X509TrustManager (seed discovery) |
| `o5_e.java` | seed discovery, DoH, postconsent fallback, trust-all TLS |
| `p5_b.java` | Volley queue for HopMon |
| `p5_d.java` | binder to MoneytiserService |
| `q5_a.java` | hopmnproxy.cfg writer |
