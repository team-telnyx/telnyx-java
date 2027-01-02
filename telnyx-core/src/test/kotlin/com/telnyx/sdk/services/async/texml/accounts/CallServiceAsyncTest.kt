// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.texml.accounts

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClientAsync
import com.telnyx.sdk.models.texml.accounts.calls.CallCallsParams
import com.telnyx.sdk.models.texml.accounts.calls.CallRetrieveCallsParams
import com.telnyx.sdk.models.texml.accounts.calls.CallRetrieveParams
import com.telnyx.sdk.models.texml.accounts.calls.CallSiprecJsonParams
import com.telnyx.sdk.models.texml.accounts.calls.CallStreamsJsonParams
import com.telnyx.sdk.models.texml.accounts.calls.CallUpdateParams
import com.telnyx.sdk.models.texml.accounts.calls.UpdateCall
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class CallServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieve() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val callServiceAsync = client.texml().accounts().calls()

        val callResourceFuture =
            callServiceAsync.retrieve(
                CallRetrieveParams.builder()
                    .accountSid("f5586561-8ff0-4291-a51b-c7dfe4139ff9")
                    .callSid("call_sid")
                    .build()
            )

        val callResource = callResourceFuture.get()
        callResource.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun update() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val callServiceAsync = client.texml().accounts().calls()

        val callResourceFuture =
            callServiceAsync.update(
                CallUpdateParams.builder()
                    .accountSid("f5586561-8ff0-4291-a51b-c7dfe4139ff9")
                    .callSid("call_sid")
                    .updateCall(
                        UpdateCall.builder()
                            .fallbackMethod(UpdateCall.FallbackMethod.GET)
                            .fallbackUrl("https://www.example.com/intruction-c.xml")
                            .method(UpdateCall.Method.GET)
                            .status("completed")
                            .statusCallback("https://www.example.com/callback")
                            .statusCallbackMethod(UpdateCall.StatusCallbackMethod.GET)
                            .texml(
                                "<?xml version=\"1.0\" encoding=\"UTF-8\"?><Response><Say>Hello</Say></Response>"
                            )
                            .url("https://www.example.com/intruction-b.xml")
                            .build()
                    )
                    .build()
            )

        val callResource = callResourceFuture.get()
        callResource.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun calls() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val callServiceAsync = client.texml().accounts().calls()

        val responseFuture =
            callServiceAsync.calls(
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
                            .deepfakeDetection(
                                CallCallsParams.Body.WithUrl.DeepfakeDetection.ENABLE
                            )
                            .deepfakeDetectionCallbackMethod(
                                CallCallsParams.Body.WithUrl.DeepfakeDetectionCallbackMethod.GET
                            )
                            .deepfakeDetectionCallbackUrl(
                                "https://www.example.com/deepfake-callback"
                            )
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
                            .recordingStatusCallback(
                                "https://example.com/recording_status_callback"
                            )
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
                            .statusCallbackMethod(
                                CallCallsParams.Body.WithUrl.StatusCallbackMethod.GET
                            )
                            .streamAuthToken("your-auth-token")
                            .streamBidirectionalCodec(
                                CallCallsParams.Body.WithUrl.StreamBidirectionalCodec.G722
                            )
                            .streamBidirectionalMode(
                                CallCallsParams.Body.WithUrl.StreamBidirectionalMode.RTP
                            )
                            .streamBidirectionalSamplingRate(
                                CallCallsParams.Body.WithUrl.StreamBidirectionalSamplingRate
                                    .RATE_16000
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
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieveCalls() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val callServiceAsync = client.texml().accounts().calls()

        val responseFuture =
            callServiceAsync.retrieveCalls(
                CallRetrieveCallsParams.builder()
                    .accountSid("f5586561-8ff0-4291-a51b-c7dfe4139ff9")
                    .endTime("EndTime")
                    .endTimeLt("EndTime<")
                    .endTimeGt("EndTime>")
                    .from("From")
                    .page(0L)
                    .pageSize(0L)
                    .pageToken("PageToken")
                    .startTime("StartTime")
                    .startTimeLt("StartTime<")
                    .startTimeGt("StartTime>")
                    .status(CallRetrieveCallsParams.Status.CANCELED)
                    .to("To")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun siprecJson() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val callServiceAsync = client.texml().accounts().calls()

        val responseFuture =
            callServiceAsync.siprecJson(
                CallSiprecJsonParams.builder()
                    .accountSid("f5586561-8ff0-4291-a51b-c7dfe4139ff9")
                    .callSid("call_sid")
                    .connectorName("my_connector")
                    .includeMetadataCustomHeaders(
                        CallSiprecJsonParams.IncludeMetadataCustomHeaders.TRUE
                    )
                    .name("my_siprec_session")
                    .secure(CallSiprecJsonParams.Secure.TRUE)
                    .sessionTimeoutSecs(900L)
                    .sipTransport(CallSiprecJsonParams.SipTransport.TCP)
                    .statusCallback("https://www.example.com/callback")
                    .statusCallbackMethod(CallSiprecJsonParams.StatusCallbackMethod.GET)
                    .track(CallSiprecJsonParams.Track.BOTH_TRACKS)
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun streamsJson() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val callServiceAsync = client.texml().accounts().calls()

        val responseFuture =
            callServiceAsync.streamsJson(
                CallStreamsJsonParams.builder()
                    .accountSid("f5586561-8ff0-4291-a51b-c7dfe4139ff9")
                    .callSid("call_sid")
                    .bidirectionalCodec(CallStreamsJsonParams.BidirectionalCodec.G722)
                    .bidirectionalMode(CallStreamsJsonParams.BidirectionalMode.RTP)
                    .name("My stream")
                    .statusCallback("http://webhook.com/callback")
                    .statusCallbackMethod(CallStreamsJsonParams.StatusCallbackMethod.GET)
                    .track(CallStreamsJsonParams.Track.BOTH_TRACKS)
                    .url("wss://www.example.com/websocket")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }
}
