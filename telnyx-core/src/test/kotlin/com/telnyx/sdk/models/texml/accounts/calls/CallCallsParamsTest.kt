// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.texml.accounts.calls

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CallCallsParamsTest {

    @Test
    fun create() {
        CallCallsParams.builder()
            .accountSid("f5586561-8ff0-4291-a51b-c7dfe4139ff9")
            .body(
                CallCallsParams.Body.WithUrl.builder()
                    .url("https://www.example.com/texml.xml")
                    .applicationSid("1293384261075731499")
                    .asyncAmd(true)
                    .asyncAmdStatusCallback("https://www.example.com/callback")
                    .asyncAmdStatusCallbackMethod(
                        CallCallsParams.Body.WithUrl.AsyncAmdStatusCallbackMethod.GET
                    )
                    .callerId("Info")
                    .cancelPlaybackOnDetectMessageEnd(false)
                    .cancelPlaybackOnMachineDetection(false)
                    .addCustomHeader(
                        CallCallsParams.Body.WithUrl.CustomHeader.builder()
                            .name("X-Custom-Header")
                            .value("custom-value")
                            .build()
                    )
                    .deepfakeDetection(CallCallsParams.Body.WithUrl.DeepfakeDetection.ENABLE)
                    .deepfakeDetectionCallbackMethod(
                        CallCallsParams.Body.WithUrl.DeepfakeDetectionCallbackMethod.GET
                    )
                    .deepfakeDetectionCallbackUrl("https://www.example.com/deepfake-callback")
                    .detectionMode(CallCallsParams.Body.WithUrl.DetectionMode.PREMIUM)
                    .fallbackUrl("https://www.example.com/instructions-fallback.xml")
                    .from("+13120001234")
                    .machineDetection(CallCallsParams.Body.WithUrl.MachineDetection.ENABLE)
                    .machineDetectionBeepMaxFrequency(2000)
                    .machineDetectionBeepMinFrequency(550)
                    .machineDetectionBeepMinToneDuration(300)
                    .machineDetectionBeepProfile(
                        CallCallsParams.Body.WithUrl.MachineDetectionBeepProfile.FREQ_ONLY
                    )
                    .machineDetectionBeepSpectralConfirmation(true)
                    .machineDetectionBeepSpectralMinPurity(0.8)
                    .machineDetectionBeepSpectralRejectFaxCng(true)
                    .machineDetectionBeepSpectralWindow(100)
                    .machineDetectionPromptEndTimeout(30000L)
                    .machineDetectionSilenceTimeout(2000L)
                    .machineDetectionSpeechEndThreshold(2000L)
                    .machineDetectionSpeechThreshold(2000L)
                    .machineDetectionTimeout(5000L)
                    .mediaEncryption(CallCallsParams.Body.WithUrl.MediaEncryption.DISABLED)
                    .preferredCodecs("PCMA,PCMU")
                    .record(false)
                    .recordingChannels(CallCallsParams.Body.WithUrl.RecordingChannels.DUAL)
                    .recordingRedaction("pci,pii")
                    .recordingStatusCallback("https://example.com/recording_status_callback")
                    .recordingStatusCallbackEvent("in-progress completed absent")
                    .recordingStatusCallbackMethod(
                        CallCallsParams.Body.WithUrl.RecordingStatusCallbackMethod.GET
                    )
                    .recordingTimeout(5L)
                    .recordingTrack(CallCallsParams.Body.WithUrl.RecordingTrack.INBOUND)
                    .sendDigits("wwww1234#")
                    .sendRecordingUrl(false)
                    .sipAuthPassword("1234")
                    .sipAuthUsername("user")
                    .sipRegion(CallCallsParams.Body.WithUrl.SipRegion.CANADA)
                    .statusCallback("https://www.example.com/statuscallback-listener")
                    .statusCallbackEvent("initiated answered")
                    .statusCallbackMethod(CallCallsParams.Body.WithUrl.StatusCallbackMethod.GET)
                    .streamAuthToken("your-auth-token")
                    .streamBidirectionalCodec(
                        CallCallsParams.Body.WithUrl.StreamBidirectionalCodec.G722
                    )
                    .streamBidirectionalMode(
                        CallCallsParams.Body.WithUrl.StreamBidirectionalMode.RTP
                    )
                    .streamBidirectionalSamplingRate(
                        CallCallsParams.Body.WithUrl.StreamBidirectionalSamplingRate.RATE_16000
                    )
                    .streamCodec(CallCallsParams.Body.WithUrl.StreamCodec.PCMA)
                    .streamEstablishBeforeCallOriginate(true)
                    .streamTrack(CallCallsParams.Body.WithUrl.StreamTrack.BOTH_TRACKS)
                    .streamUrl("wss://www.example.com/websocket")
                    .superviseCallSid("v3:MdI91X4lWFEs7IgbBEOT9M4AigoY08M0WWZFISt1Yw2axZ_IiE4pqg")
                    .supervisingRole(CallCallsParams.Body.WithUrl.SupervisingRole.MONITOR)
                    .texml("Texml")
                    .timeLimit(3600L)
                    .timeout(60L)
                    .to("+13121230000")
                    .trim(CallCallsParams.Body.WithUrl.Trim.TRIM_SILENCE)
                    .urlMethod(CallCallsParams.Body.WithUrl.UrlMethod.GET)
                    .build()
            )
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            CallCallsParams.builder()
                .accountSid("f5586561-8ff0-4291-a51b-c7dfe4139ff9")
                .body(
                    CallCallsParams.Body.WithUrl.builder()
                        .url("https://www.example.com/texml.xml")
                        .build()
                )
                .build()

        assertThat(params._pathParam(0)).isEqualTo("f5586561-8ff0-4291-a51b-c7dfe4139ff9")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            CallCallsParams.builder()
                .accountSid("f5586561-8ff0-4291-a51b-c7dfe4139ff9")
                .body(
                    CallCallsParams.Body.WithUrl.builder()
                        .url("https://www.example.com/texml.xml")
                        .applicationSid("1293384261075731499")
                        .asyncAmd(true)
                        .asyncAmdStatusCallback("https://www.example.com/callback")
                        .asyncAmdStatusCallbackMethod(
                            CallCallsParams.Body.WithUrl.AsyncAmdStatusCallbackMethod.GET
                        )
                        .callerId("Info")
                        .cancelPlaybackOnDetectMessageEnd(false)
                        .cancelPlaybackOnMachineDetection(false)
                        .addCustomHeader(
                            CallCallsParams.Body.WithUrl.CustomHeader.builder()
                                .name("X-Custom-Header")
                                .value("custom-value")
                                .build()
                        )
                        .deepfakeDetection(CallCallsParams.Body.WithUrl.DeepfakeDetection.ENABLE)
                        .deepfakeDetectionCallbackMethod(
                            CallCallsParams.Body.WithUrl.DeepfakeDetectionCallbackMethod.GET
                        )
                        .deepfakeDetectionCallbackUrl("https://www.example.com/deepfake-callback")
                        .detectionMode(CallCallsParams.Body.WithUrl.DetectionMode.PREMIUM)
                        .fallbackUrl("https://www.example.com/instructions-fallback.xml")
                        .from("+13120001234")
                        .machineDetection(CallCallsParams.Body.WithUrl.MachineDetection.ENABLE)
                        .machineDetectionBeepMaxFrequency(2000)
                        .machineDetectionBeepMinFrequency(550)
                        .machineDetectionBeepMinToneDuration(300)
                        .machineDetectionBeepProfile(
                            CallCallsParams.Body.WithUrl.MachineDetectionBeepProfile.FREQ_ONLY
                        )
                        .machineDetectionBeepSpectralConfirmation(true)
                        .machineDetectionBeepSpectralMinPurity(0.8)
                        .machineDetectionBeepSpectralRejectFaxCng(true)
                        .machineDetectionBeepSpectralWindow(100)
                        .machineDetectionPromptEndTimeout(30000L)
                        .machineDetectionSilenceTimeout(2000L)
                        .machineDetectionSpeechEndThreshold(2000L)
                        .machineDetectionSpeechThreshold(2000L)
                        .machineDetectionTimeout(5000L)
                        .mediaEncryption(CallCallsParams.Body.WithUrl.MediaEncryption.DISABLED)
                        .preferredCodecs("PCMA,PCMU")
                        .record(false)
                        .recordingChannels(CallCallsParams.Body.WithUrl.RecordingChannels.DUAL)
                        .recordingRedaction("pci,pii")
                        .recordingStatusCallback("https://example.com/recording_status_callback")
                        .recordingStatusCallbackEvent("in-progress completed absent")
                        .recordingStatusCallbackMethod(
                            CallCallsParams.Body.WithUrl.RecordingStatusCallbackMethod.GET
                        )
                        .recordingTimeout(5L)
                        .recordingTrack(CallCallsParams.Body.WithUrl.RecordingTrack.INBOUND)
                        .sendDigits("wwww1234#")
                        .sendRecordingUrl(false)
                        .sipAuthPassword("1234")
                        .sipAuthUsername("user")
                        .sipRegion(CallCallsParams.Body.WithUrl.SipRegion.CANADA)
                        .statusCallback("https://www.example.com/statuscallback-listener")
                        .statusCallbackEvent("initiated answered")
                        .statusCallbackMethod(CallCallsParams.Body.WithUrl.StatusCallbackMethod.GET)
                        .streamAuthToken("your-auth-token")
                        .streamBidirectionalCodec(
                            CallCallsParams.Body.WithUrl.StreamBidirectionalCodec.G722
                        )
                        .streamBidirectionalMode(
                            CallCallsParams.Body.WithUrl.StreamBidirectionalMode.RTP
                        )
                        .streamBidirectionalSamplingRate(
                            CallCallsParams.Body.WithUrl.StreamBidirectionalSamplingRate.RATE_16000
                        )
                        .streamCodec(CallCallsParams.Body.WithUrl.StreamCodec.PCMA)
                        .streamEstablishBeforeCallOriginate(true)
                        .streamTrack(CallCallsParams.Body.WithUrl.StreamTrack.BOTH_TRACKS)
                        .streamUrl("wss://www.example.com/websocket")
                        .superviseCallSid(
                            "v3:MdI91X4lWFEs7IgbBEOT9M4AigoY08M0WWZFISt1Yw2axZ_IiE4pqg"
                        )
                        .supervisingRole(CallCallsParams.Body.WithUrl.SupervisingRole.MONITOR)
                        .texml("Texml")
                        .timeLimit(3600L)
                        .timeout(60L)
                        .to("+13121230000")
                        .trim(CallCallsParams.Body.WithUrl.Trim.TRIM_SILENCE)
                        .urlMethod(CallCallsParams.Body.WithUrl.UrlMethod.GET)
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body)
            .isEqualTo(
                CallCallsParams.Body.ofWithUrl(
                    CallCallsParams.Body.WithUrl.builder()
                        .url("https://www.example.com/texml.xml")
                        .applicationSid("1293384261075731499")
                        .asyncAmd(true)
                        .asyncAmdStatusCallback("https://www.example.com/callback")
                        .asyncAmdStatusCallbackMethod(
                            CallCallsParams.Body.WithUrl.AsyncAmdStatusCallbackMethod.GET
                        )
                        .callerId("Info")
                        .cancelPlaybackOnDetectMessageEnd(false)
                        .cancelPlaybackOnMachineDetection(false)
                        .addCustomHeader(
                            CallCallsParams.Body.WithUrl.CustomHeader.builder()
                                .name("X-Custom-Header")
                                .value("custom-value")
                                .build()
                        )
                        .deepfakeDetection(CallCallsParams.Body.WithUrl.DeepfakeDetection.ENABLE)
                        .deepfakeDetectionCallbackMethod(
                            CallCallsParams.Body.WithUrl.DeepfakeDetectionCallbackMethod.GET
                        )
                        .deepfakeDetectionCallbackUrl("https://www.example.com/deepfake-callback")
                        .detectionMode(CallCallsParams.Body.WithUrl.DetectionMode.PREMIUM)
                        .fallbackUrl("https://www.example.com/instructions-fallback.xml")
                        .from("+13120001234")
                        .machineDetection(CallCallsParams.Body.WithUrl.MachineDetection.ENABLE)
                        .machineDetectionBeepMaxFrequency(2000)
                        .machineDetectionBeepMinFrequency(550)
                        .machineDetectionBeepMinToneDuration(300)
                        .machineDetectionBeepProfile(
                            CallCallsParams.Body.WithUrl.MachineDetectionBeepProfile.FREQ_ONLY
                        )
                        .machineDetectionBeepSpectralConfirmation(true)
                        .machineDetectionBeepSpectralMinPurity(0.8)
                        .machineDetectionBeepSpectralRejectFaxCng(true)
                        .machineDetectionBeepSpectralWindow(100)
                        .machineDetectionPromptEndTimeout(30000L)
                        .machineDetectionSilenceTimeout(2000L)
                        .machineDetectionSpeechEndThreshold(2000L)
                        .machineDetectionSpeechThreshold(2000L)
                        .machineDetectionTimeout(5000L)
                        .mediaEncryption(CallCallsParams.Body.WithUrl.MediaEncryption.DISABLED)
                        .preferredCodecs("PCMA,PCMU")
                        .record(false)
                        .recordingChannels(CallCallsParams.Body.WithUrl.RecordingChannels.DUAL)
                        .recordingRedaction("pci,pii")
                        .recordingStatusCallback("https://example.com/recording_status_callback")
                        .recordingStatusCallbackEvent("in-progress completed absent")
                        .recordingStatusCallbackMethod(
                            CallCallsParams.Body.WithUrl.RecordingStatusCallbackMethod.GET
                        )
                        .recordingTimeout(5L)
                        .recordingTrack(CallCallsParams.Body.WithUrl.RecordingTrack.INBOUND)
                        .sendDigits("wwww1234#")
                        .sendRecordingUrl(false)
                        .sipAuthPassword("1234")
                        .sipAuthUsername("user")
                        .sipRegion(CallCallsParams.Body.WithUrl.SipRegion.CANADA)
                        .statusCallback("https://www.example.com/statuscallback-listener")
                        .statusCallbackEvent("initiated answered")
                        .statusCallbackMethod(CallCallsParams.Body.WithUrl.StatusCallbackMethod.GET)
                        .streamAuthToken("your-auth-token")
                        .streamBidirectionalCodec(
                            CallCallsParams.Body.WithUrl.StreamBidirectionalCodec.G722
                        )
                        .streamBidirectionalMode(
                            CallCallsParams.Body.WithUrl.StreamBidirectionalMode.RTP
                        )
                        .streamBidirectionalSamplingRate(
                            CallCallsParams.Body.WithUrl.StreamBidirectionalSamplingRate.RATE_16000
                        )
                        .streamCodec(CallCallsParams.Body.WithUrl.StreamCodec.PCMA)
                        .streamEstablishBeforeCallOriginate(true)
                        .streamTrack(CallCallsParams.Body.WithUrl.StreamTrack.BOTH_TRACKS)
                        .streamUrl("wss://www.example.com/websocket")
                        .superviseCallSid(
                            "v3:MdI91X4lWFEs7IgbBEOT9M4AigoY08M0WWZFISt1Yw2axZ_IiE4pqg"
                        )
                        .supervisingRole(CallCallsParams.Body.WithUrl.SupervisingRole.MONITOR)
                        .texml("Texml")
                        .timeLimit(3600L)
                        .timeout(60L)
                        .to("+13121230000")
                        .trim(CallCallsParams.Body.WithUrl.Trim.TRIM_SILENCE)
                        .urlMethod(CallCallsParams.Body.WithUrl.UrlMethod.GET)
                        .build()
                )
            )
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            CallCallsParams.builder()
                .accountSid("f5586561-8ff0-4291-a51b-c7dfe4139ff9")
                .body(
                    CallCallsParams.Body.WithUrl.builder()
                        .url("https://www.example.com/texml.xml")
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body)
            .isEqualTo(
                CallCallsParams.Body.ofWithUrl(
                    CallCallsParams.Body.WithUrl.builder()
                        .url("https://www.example.com/texml.xml")
                        .build()
                )
            )
    }
}
