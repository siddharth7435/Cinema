package com.flixvision.fusion.android

import android.content.Context
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.exoplayer.source.DefaultMediaSourceFactory
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.flixvision.fusion.core.AudioTrackInfo
import com.flixvision.fusion.core.CompatibilityGate
import com.flixvision.fusion.core.FusionPair
import com.flixvision.fusion.core.MediaMetadata
import com.flixvision.fusion.core.SourceDescriptor
import com.flixvision.fusion.core.TimelineMap
import com.flixvision.fusion.core.TimelineSegment
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import java.io.BufferedReader
import java.io.InputStreamReader
import java.net.InetAddress
import java.net.ServerSocket
import java.net.Socket

/**
 * Mark I.1 playback integration tests (Android instrumentation).
 *
 * Media: the real, self-made assets produced by `mark1/tools/make_test_media.sh`
 * and copied into `mark1/android/src/androidTest/assets/` by
 * `mark1/tools/sync_test_assets.sh`. No third-party or unauthorised content.
 *
 * STATUS: **none of these tests ran.** This sandbox has no Android SDK, no
 * emulator/device and no Gradle. They are written to run on a real Android TV or
 * emulator once the FlixVision project is built. See
 * `mark1/docs/MARK1.1_TEST_RESULTS.md`.
 */
@RunWith(AndroidJUnit4::class)
class FusionDeviceTests {

    private lateinit var context: Context
    private lateinit var player: ExoPlayer
    private lateinit var session: HindiAudioSession
    private lateinit var factory: DefaultMediaSourceFactory

    // ---- assets ------------------------------------------------------------

    private fun assetBytes(name: String): ByteArray =
        context.assets.open(name).use { it.readBytes() }

    private fun assetUri(name: String): String = "file:///android_asset/$name"

    // ---- lifecycle --------------------------------------------------------

    @Before
    fun setUp() {
        context = ApplicationProvider.getApplicationContext()
        player = ExoPlayer.Builder(context).build()
        factory = DefaultMediaSourceFactory(context)
        session = HindiAudioSession(
            player = player,
            videoFactory = factory,
            audioFactory = factory,
            analyzer = AndroidMediaMetadataAnalyzer(context, factory, factory)
        )
    }

    @After
    fun tearDown() {
        player.release()
    }

    private fun prepareAsset(name: String) {
        player.setMediaItem(MediaItem.fromUri(assetUri(name)))
        player.prepare()
        player.playWhenReady = false
        awaitState(Player.STATE_READY)
    }

    private fun awaitState(vararg accepted: Int, timeoutMs: Long = 15_000) {
        val deadline = System.currentTimeMillis() + timeoutMs
        while (System.currentTimeMillis() < deadline) {
            if (player.playbackState in accepted) return
            Thread.sleep(50)
        }
        throw AssertionError("timeout waiting for state in ${accepted.toList()}, was ${player.playbackState}")
    }

    private fun audioTracks(): List<AudioTrackInfo> =
        Media3Mappings.audioTracks(player.currentTracks)

    private fun selectedLanguage(): String? =
        audioTracks().firstOrNull { it.selected }?.languageTag

    // ---- Mode A on the real multi-track asset ------------------------------

    @Test
    fun modeA_realMultiTrackAsset_exposesTwoAudioTracks() {
        prepareAsset("multitrack_hindi_english.mkv")
        val tracks = audioTracks()
        assertEquals("expected two audio tracks in the real asset", 2, tracks.size)
        assertTrue(tracks.any { it.languageTag == "hi" })
        assertTrue(tracks.any { it.languageTag == "eng" })
    }

    @Test
    fun modeA_selectsHindi_fromRealAsset() {
        prepareAsset("multitrack_hindi_english.mkv")
        assertTrue(session.tryModeA())
        assertEquals(HindiAudioSession.Status.MODE_A, session.status)
        assertEquals("hi", selectedLanguage())
        assertTrue(session.isVerifiedHindiPlayback())
    }

    @Test
    fun modeA_restoresOriginalTrack_afterHindiSelection() {
        prepareAsset("multitrack_hindi_english.mkv")
        session.rememberOriginal()
        val original = selectedLanguage()
        assertTrue(session.tryModeA())
        assertEquals("hi", selectedLanguage())
        assertTrue(session.restoreOriginalTrack())
        assertEquals(HindiAudioSession.Status.ORIGINAL, session.status)
        assertEquals("original track must be restored", original, selectedLanguage())
    }

    @Test
    fun modeA_hindiSelection_survivesSeekAndResume() {
        prepareAsset("multitrack_hindi_english.mkv")
        assertTrue(session.tryModeA())
        player.seekTo(2_000L)
        player.playWhenReady = true
        awaitState(Player.STATE_READY)
        Thread.sleep(300)
        assertEquals("hi", selectedLanguage())
        player.playWhenReady = false
        player.seekTo(4_000L)
        assertEquals("override must survive a seek/resume", "hi", selectedLanguage())
    }

    @Test
    fun modeA_noHindiTrack_reportsAndKeepsOriginal() {
        // English-only asset: the source has language metadata but no Hindi track.
        prepareAsset("audio_english.mkv")
        assertFalse(session.tryModeA())
        assertEquals(HindiAudioSession.Status.MODE_A_FAILED, session.status)
        assertTrue(session.userMessage.isNotBlank())
        assertEquals("eng", selectedLanguage())
    }

    // ---- Mode B: verified compatible pair ----------------------------------

    @Test
    fun modeB_mergesCompatiblePair_andActuallyPrepares() {
        prepareAsset("video_4k_noaudio.mp4")
        session.rememberOriginal()
        val positionBefore = player.currentPosition

        val ok = session.tryModeB(
            videoSource = SourceDescriptor(assetUri("video_4k_noaudio.mp4"), "video/mp4"),
            audioSource = SourceDescriptor(assetUri("audio_hindi.mkv"), "video/x-matroska"),
            edition = null,
            headers = emptyMap()
        )

        assertTrue("a verified T1 pair must merge", ok)
        assertEquals(HindiAudioSession.Status.MODE_B, session.status)
        awaitState(Player.STATE_READY)
        assertTrue(session.isVerifiedHindiPlayback())
        // The player must really be prepared, not just flagged.
        assertTrue(player.playbackState == Player.STATE_READY || player.playbackState == Player.STATE_BUFFERING)
        assertEquals("position must be preserved", positionBefore, player.currentPosition)
    }

    @Test
    fun modeB_shorterAudio_doesNotClaimFullVideoDuration() {
        // 5.00 s video + 4.95 s audio: a 1% difference is a T2 clip, which
        // clipDurations applies. The merged duration must be the SHORTER side.
        val videoDurUs = 5_000_000L
        val audioDurUs = 4_950_000L
        val timeline = TimelineMap(listOf(TimelineSegment(0, videoDurUs, 0, audioDurUs)))
        assertEquals(audioDurUs, timeline.mergedDurationUs)
        assertTrue("merged duration must not exceed the audio", timeline.mergedDurationUs < videoDurUs)
        assertTrue(timeline.lostVideoTailUs > 0L)

        prepareAsset("video_4k_noaudio.mp4")
        session.rememberOriginal()
        val ok = session.tryModeB(
            videoSource = SourceDescriptor(assetUri("video_4k_noaudio.mp4"), "video/mp4"),
            audioSource = SourceDescriptor(assetUri("audio_hindi_4_95s.mkv"), "video/x-matroska"),
            edition = null,
            headers = emptyMap()
        )
        if (ok) {
            assertEquals(audioDurUs, session.mergedDurationUs)
            assertTrue("must not present the full video runtime", session.mergedDurationUs!! < videoDurUs)
        }
    }

    // ---- Mode B: refusals and real fallback -------------------------------

    @Test
    fun modeB_incompatiblePair_isRejected_andOriginalSourceRestored() {
        prepareAsset("video_10s_noaudio.mp4")
        session.rememberOriginal()
        val originalItem = player.currentMediaItem
        val positionBefore = player.currentPosition

        // 10 s video vs 4 s audio: >2% runtime difference, no segment map -> T4.
        val ok = session.tryModeB(
            videoSource = SourceDescriptor(assetUri("video_10s_noaudio.mp4"), "video/mp4"),
            audioSource = SourceDescriptor(assetUri("audio_hindi_short.mkv"), "video/x-matroska"),
            edition = null,
            headers = emptyMap()
        )

        assertFalse("an incompatible pair must never be merged", ok)
        assertEquals(HindiAudioSession.Status.MODE_B_FAILED, session.status)
        assertTrue(session.userMessage.isNotBlank())
        assertFalse(session.isVerifiedHindiPlayback())
        // The fallback must restore the ORIGINAL SOURCE, not just a message.
        assertEquals("original MediaItem must be restored", originalItem, player.currentMediaItem)
        assertTrue(
            "player must still be prepared after fallback",
            player.playbackState == Player.STATE_READY || player.playbackState == Player.STATE_BUFFERING
        )
        assertEquals(positionBefore, player.currentPosition)
    }

    @Test
    fun gate_neverMergesDifferentEditions() {
        // Two genuinely different edition ids must be rejected.
        val video = MediaMetadata(url = "v", durationUs = 10_000_000L, videoCodec = "video/avc")
        val audio = MediaMetadata(url = "a", durationUs = 10_000_000L, audioCodec = "audio/mp4a-latm", languageTag = "hi", hasLanguageMetadata = true)
        fun pair(v: String?, a: String?) = FusionPair(
            id = "p", video = SourceDescriptor("v"), audio = SourceDescriptor("a"),
            authorised = true, audioInManifest = false, videoEditionId = v, audioEditionId = a
        )
        val gate = CompatibilityGate()

        val different = gate.evaluate(CompatibilityGate.Input(pair("edition-A", "edition-B"), video, audio))
        assertEquals(CompatibilityGate.Tier.T4, different.tier)
        assertFalse(different.playbackReady)

        val same = gate.evaluate(CompatibilityGate.Input(pair("edition-A", "edition-A"), video, audio))
        assertNotEquals(CompatibilityGate.Tier.T4, same.tier)
    }

    @Test
    fun modeB_offsetPair_isRejected_notSilentlyIgnored() {
        // MergingMediaSource cannot apply an arbitrary initial offset.
        val video = MediaMetadata(url = "v", durationUs = 10_000_000L, videoCodec = "video/avc")
        val audio = MediaMetadata(url = "a", durationUs = 10_000_000L, audioCodec = "audio/mp4a-latm", languageTag = "hi", hasLanguageMetadata = true)
        val pair = FusionPair(
            id = "p", video = SourceDescriptor("v"), audio = SourceDescriptor("a"),
            authorised = true, audioInManifest = false,
            videoEditionId = "e1", audioEditionId = "e1", initialOffsetUs = 1_500L
        )
        val report = CompatibilityGate().evaluate(CompatibilityGate.Input(pair, video, audio))
        assertEquals(CompatibilityGate.Tier.T4, report.tier)

        // And the session must leave the original source playing.
        prepareAsset("video_10s_noaudio.mp4")
        session.rememberOriginal()
        val originalItem = player.currentMediaItem
        session.restoreOriginalPlayback()
        assertEquals(originalItem, player.currentMediaItem)
    }

    @Test
    fun modeB_drmAudio_isRejected() {
        val video = MediaMetadata(url = "v", durationUs = 10_000_000L, videoCodec = "video/avc")
        val audio = MediaMetadata(url = "a", durationUs = 10_000_000L, audioCodec = "audio/mp4a-latm", languageTag = "hi", hasLanguageMetadata = true, hasDrm = true)
        val pair = FusionPair(
            id = "p", video = SourceDescriptor("v"), audio = SourceDescriptor("a"),
            authorised = true, audioInManifest = false, videoEditionId = "e1", audioEditionId = "e1"
        )
        val report = CompatibilityGate().evaluate(CompatibilityGate.Input(pair, video, audio))
        assertEquals(CompatibilityGate.Tier.T4, report.tier)
    }

    @Test
    fun modeB_metadataFailure_fallsBackToOriginalSource() {
        prepareAsset("video_10s_noaudio.mp4")
        session.rememberOriginal()
        val originalItem = player.currentMediaItem

        val ok = session.tryModeB(
            videoSource = SourceDescriptor(assetUri("video_10s_noaudio.mp4"), "video/mp4"),
            audioSource = SourceDescriptor("file:///does/not/exist.mkv", "video/x-matroska"),
            edition = null,
            headers = emptyMap()
        )
        assertFalse(ok)
        assertEquals(HindiAudioSession.Status.MODE_B_FAILED, session.status)
        assertEquals("fallback must restore the original source", originalItem, player.currentMediaItem)
        assertTrue(session.userMessage.isNotBlank())
    }

    @Test
    fun modeB_doesNotClaimSuccessWhenMetadataUnverified() {
        prepareAsset("video_10s_noaudio.mp4")
        session.rememberOriginal()
        session.tryModeB(
            videoSource = SourceDescriptor("file:///missing/video.mp4", "video/mp4"),
            audioSource = SourceDescriptor("file:///missing/audio.mkv", "video/x-matroska"),
            edition = null,
            headers = emptyMap()
        )
        assertFalse(session.isVerifiedHindiPlayback())
        assertNotEquals(HindiAudioSession.Status.MODE_B, session.status)
    }

    // ---- Headers reach BOTH source factories ------------------------------

    @Test
    fun modeB_headersReachBothVideoAndAudioSources() {
        val videoBytes = assetBytes("video_10s_noaudio.mp4")
        val audioBytes = assetBytes("audio_hindi_10s.mkv")
        val server = HeaderRecordingServer()
        server.put("/video.mp4", videoBytes)
        server.put("/audio.mkv", audioBytes)
        server.start()
        try {
            val headers = mapOf("Referer" to "https://authorised.example", "Authorization" to "Bearer test-token")

            // Build the header-aware factory exactly as the integration would.
            val headerFactory = FusionSourceFactoryBuilder.build(
                context = context,
                headers = headers,
                cache = null,
                drmSessionManager = null,
                userAgent = "FlixVision-test"
            )
            val headerSession = HindiAudioSession(
                player = player,
                videoFactory = headerFactory,
                audioFactory = headerFactory,
                analyzer = AndroidMediaMetadataAnalyzer(context, headerFactory, headerFactory)
            )
            prepareAsset("video_10s_noaudio.mp4")
            headerSession.rememberOriginal()

            val ok = headerSession.tryModeB(
                videoSource = SourceDescriptor("http://127.0.0.1:${server.port}/video.mp4", "video/mp4", headers),
                audioSource = SourceDescriptor("http://127.0.0.1:${server.port}/audio.mkv", "video/x-matroska", headers),
                edition = null,
                headers = headers
            )
            assertTrue(ok)
            awaitState(Player.STATE_READY)

            val videoRequest = server.awaitPath("/video.mp4")
            val audioRequest = server.awaitPath("/audio.mkv")
            assertEquals("https://authorised.example", videoRequest["referer"])
            assertEquals("Bearer test-token", videoRequest["authorization"])
            assertEquals("https://authorised.example", audioRequest["referer"])
            assertEquals("Bearer test-token", audioRequest["authorization"])
        } finally {
            server.stop()
        }
    }

    // ---- helper ------------------------------------------------------------

    /**
     * Minimal loopback HTTP server that records the request headers per path and
     * serves fixed bytes. Used to prove that headers reach both source factories.
     */
    private class HeaderRecordingServer {
        private val serverSocket = ServerSocket(0, 0, InetAddress.getByName("127.0.0.1"))
        private val bytes = mutableMapOf<String, ByteArray>()
        private val recorded = mutableListOf<Pair<String, Map<String, String>>>()
        private val thread = Thread {
            while (!serverSocket.isClosed) {
                try {
                    val socket = serverSocket.accept()
                    handle(socket)
                } catch (_: Exception) {
                    break
                }
            }
        }

        val port: Int get() = serverSocket.localPort

        fun put(path: String, data: ByteArray) {
            bytes[path] = data
        }

        fun start() {
            thread.start()
        }

        fun stop() {
            try {
                serverSocket.close()
            } catch (_: Exception) {
            }
        }

        fun awaitPath(path: String, timeoutMs: Long = 10_000): Map<String, String> {
            val deadline = System.currentTimeMillis() + timeoutMs
            while (System.currentTimeMillis() < deadline) {
                synchronized(recorded) {
                    recorded.firstOrNull { it.first == path }?.let { return it.second }
                }
                Thread.sleep(50)
            }
            throw AssertionError("no request recorded for $path")
        }

        private fun handle(socket: Socket) {
            try {
                socket.soTimeout = 5_000
                val reader = BufferedReader(InputStreamReader(socket.getInputStream()))
                val requestLine = reader.readLine() ?: return
                val path = requestLine.split(" ").getOrNull(1) ?: "/"
                val headers = mutableMapOf<String, String>()
                while (true) {
                    val line = reader.readLine() ?: break
                    if (line.isEmpty()) break
                    val i = line.indexOf(':')
                    if (i > 0) {
                        headers[line.substring(0, i).trim().lowercase()] = line.substring(i + 1).trim()
                    }
                }
                synchronized(recorded) { recorded += path to headers }
                val body = bytes[path] ?: ByteArray(0)
                val out = socket.getOutputStream()
                val head = "HTTP/1.1 200 OK\r\nContent-Type: application/octet-stream\r\n" +
                    "Content-Length: ${body.size}\r\nConnection: close\r\n\r\n"
                out.write(head.toByteArray())
                out.write(body)
                out.flush()
            } catch (_: Exception) {
            } finally {
                try {
                    socket.close()
                } catch (_: Exception) {
                }
            }
        }
    }
}
