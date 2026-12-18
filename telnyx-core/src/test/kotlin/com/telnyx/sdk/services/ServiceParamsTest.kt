// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services

import com.github.tomakehurst.wiremock.client.WireMock.anyUrl
import com.github.tomakehurst.wiremock.client.WireMock.equalTo
import com.github.tomakehurst.wiremock.client.WireMock.matchingJsonPath
import com.github.tomakehurst.wiremock.client.WireMock.ok
import com.github.tomakehurst.wiremock.client.WireMock.post
import com.github.tomakehurst.wiremock.client.WireMock.postRequestedFor
import com.github.tomakehurst.wiremock.client.WireMock.stubFor
import com.github.tomakehurst.wiremock.client.WireMock.verify
import com.github.tomakehurst.wiremock.junit5.WireMockRuntimeInfo
import com.github.tomakehurst.wiremock.junit5.WireMockTest
import com.telnyx.sdk.client.TelnyxClient
import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClient
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.models.BookAppointmentToolParams
import com.telnyx.sdk.models.ai.assistants.VoiceSettings
import com.telnyx.sdk.models.calls.CallAssistantRequest
import com.telnyx.sdk.models.calls.CallDialParams
import com.telnyx.sdk.models.calls.ConversationRelayEmbeddedConfig
import com.telnyx.sdk.models.calls.ConversationRelayInterruptionSettings
import com.telnyx.sdk.models.calls.ConversationRelayLanguage
import com.telnyx.sdk.models.calls.CustomSipHeader
import com.telnyx.sdk.models.calls.DialogflowConfig
import com.telnyx.sdk.models.calls.SipHeader
import com.telnyx.sdk.models.calls.SoundModifications
import com.telnyx.sdk.models.calls.StreamBidirectionalCodec
import com.telnyx.sdk.models.calls.StreamBidirectionalMode
import com.telnyx.sdk.models.calls.StreamBidirectionalSamplingRate
import com.telnyx.sdk.models.calls.StreamBidirectionalTargetLegs
import com.telnyx.sdk.models.calls.StreamCodec
import com.telnyx.sdk.models.calls.actions.ConversationRelayBackgroundAudio
import com.telnyx.sdk.models.calls.actions.ConversationRelayInterruptible
import com.telnyx.sdk.models.calls.actions.ConversationRelayTranscriptionEngineConfig
import com.telnyx.sdk.models.calls.actions.ElevenLabsVoiceSettings
import com.telnyx.sdk.models.calls.actions.GoogleTranscriptionLanguage
import com.telnyx.sdk.models.calls.actions.TranscriptionConfig
import com.telnyx.sdk.models.calls.actions.TranscriptionEngineGoogleConfig
import com.telnyx.sdk.models.calls.actions.TranscriptionStartRequest
import com.telnyx.sdk.models.numberorders.NumberOrderCreateParams
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.parallel.ResourceLock

@WireMockTest
@ResourceLock("https://github.com/wiremock/wiremock/issues/169")
internal class ServiceParamsTest {

    private lateinit var client: TelnyxClient

    @BeforeEach
    fun beforeEach(wmRuntimeInfo: WireMockRuntimeInfo) {
        client =
            TelnyxOkHttpClient.builder()
                .baseUrl(wmRuntimeInfo.httpBaseUrl)
                .apiKey("My API Key")
                .build()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val numberOrderService = client.numberOrders()
        stubFor(post(anyUrl()).willReturn(ok("{}")))

        numberOrderService.create(
            NumberOrderCreateParams.builder()
                .billingGroupId("abc85f64-5717-4562-b3fc-2c9600")
                .connectionId("346789098765567")
                .customerReference("MY REF 001")
                .messagingProfileId("abc85f64-5717-4562-b3fc-2c9600")
                .addPhoneNumber(
                    NumberOrderCreateParams.PhoneNumber.builder()
                        .phoneNumber("+19705555098")
                        .bundleId("bc8e4d67-33a0-4cbb-af74-7b58f05bd494")
                        .requirementGroupId("dbbd94ee-9079-488f-80ba-f566b247fd7")
                        .build()
                )
                .addPhoneNumber(
                    NumberOrderCreateParams.PhoneNumber.builder()
                        .phoneNumber("+492111609539")
                        .bundleId("bc8e4d67-33a0-4cbb-af74-7b58f05bd494")
                        .requirementGroupId("dbbd94ee-9079-488f-80ba-f566b247fd79")
                        .build()
                )
                .putAdditionalHeader("Secret-Header", "42")
                .putAdditionalQueryParam("secret_query_param", "42")
                .putAdditionalBodyProperty("secretProperty", JsonValue.from("42"))
                .build()
        )

        verify(
            postRequestedFor(anyUrl())
                .withHeader("Secret-Header", equalTo("42"))
                .withQueryParam("secret_query_param", equalTo("42"))
                .withRequestBody(matchingJsonPath("$.secretProperty", equalTo("42")))
        )
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun dial() {
        val callService = client.calls()
        stubFor(post(anyUrl()).willReturn(ok("{}")))

        callService.dial(
            CallDialParams.builder()
                .connectionId("7267xxxxxxxxxxxxxx")
                .from("+18005550101")
                .to("+18005550100 or sip:username@sip.telnyx.com;secure=srtp")
                .answeringMachineDetection(CallDialParams.AnsweringMachineDetection.DETECT)
                .answeringMachineDetectionConfig(
                    CallDialParams.AnsweringMachineDetectionConfig.builder()
                        .afterGreetingSilenceMillis(1000)
                        .beepDetectionProfile(
                            CallDialParams.AnsweringMachineDetectionConfig.BeepDetectionProfile
                                .FREQ_ONLY
                        )
                        .beepMaxFrequencyHz(2000)
                        .beepMinFrequencyHz(550)
                        .beepMinToneDurationMillis(300)
                        .beepSpectralConfirmation(true)
                        .beepSpectralMinPurity(0.8)
                        .beepSpectralRejectFaxCng(true)
                        .beepSpectralWindowMillis(100)
                        .betweenWordsSilenceMillis(1000)
                        .greetingDurationMillis(1000)
                        .greetingSilenceDurationMillis(2000)
                        .greetingTotalAnalysisTimeMillis(50000)
                        .initialSilenceMillis(1000)
                        .maximumNumberOfWords(1000)
                        .maximumWordLengthMillis(2000)
                        .promptEndTimeoutMillis(30000)
                        .silenceThreshold(512)
                        .totalAnalysisTimeMillis(5000)
                        .build()
                )
                .assistant(
                    CallAssistantRequest.builder()
                        .id("id")
                        .dynamicVariables(
                            CallAssistantRequest.DynamicVariables.builder()
                                .putAdditionalProperty("customer_name", JsonValue.from("John"))
                                .putAdditionalProperty("account_id", JsonValue.from("ACC-12345"))
                                .build()
                        )
                        .externalLlm(
                            CallAssistantRequest.ExternalLlm.builder()
                                .authenticationMethod(
                                    CallAssistantRequest.ExternalLlm.AuthenticationMethod.TOKEN
                                )
                                .baseUrl("base_url")
                                .certificateRef("certificate_ref")
                                .forwardMetadata(true)
                                .llmApiKeyRef("llm_api_key_ref")
                                .model("model")
                                .tokenRetrievalUrl("token_retrieval_url")
                                .build()
                        )
                        .fallbackConfig(
                            CallAssistantRequest.FallbackConfig.builder()
                                .externalLlm(
                                    CallAssistantRequest.FallbackConfig.ExternalLlm.builder()
                                        .authenticationMethod(
                                            CallAssistantRequest.FallbackConfig.ExternalLlm
                                                .AuthenticationMethod
                                                .TOKEN
                                        )
                                        .baseUrl("base_url")
                                        .certificateRef("certificate_ref")
                                        .forwardMetadata(true)
                                        .llmApiKeyRef("llm_api_key_ref")
                                        .model("model")
                                        .tokenRetrievalUrl("token_retrieval_url")
                                        .build()
                                )
                                .llmApiKeyRef("llm_api_key_ref")
                                .model("model")
                                .build()
                        )
                        .greeting("greeting")
                        .instructions("You are a friendly voice assistant.")
                        .llmApiKeyRef("my_llm_api_key")
                        .addMcpServer(
                            CallAssistantRequest.McpServer.builder()
                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                .build()
                        )
                        .model("gpt-4o")
                        .name("name")
                        .observabilitySettings(
                            CallAssistantRequest.ObservabilitySettings.builder()
                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                .build()
                        )
                        .openaiApiKeyRef("my_openai_api_key")
                        .addBookAppointmentTool(
                            BookAppointmentToolParams.builder()
                                .apiKeyRef("my_calcom_api_key")
                                .eventTypeId(0L)
                                .attendeeName("attendee_name")
                                .attendeeTimezone("attendee_timezone")
                                .build()
                        )
                        .transcription(
                            TranscriptionConfig.builder()
                                .apiKeyRef("api_key_ref")
                                .language("language")
                                .model(TranscriptionConfig.Model.DISTIL_WHISPER_DISTIL_LARGE_V2)
                                .build()
                        )
                        .voiceSettings(
                            VoiceSettings.builder()
                                .voice("voice")
                                .apiKeyRef("api_key_ref")
                                .backgroundAudio(
                                    VoiceSettings.BackgroundAudio.PredefinedMedia.builder()
                                        .value(
                                            VoiceSettings.BackgroundAudio.PredefinedMedia
                                                .PredefinedMediaValue
                                                .SILENCE
                                        )
                                        .volume(0.1)
                                        .build()
                                )
                                .expressiveMode(true)
                                .languageBoost(VoiceSettings.LanguageBoost.AUTO)
                                .similarityBoost(0.0)
                                .speed(0.0)
                                .style(0.0)
                                .temperature(0.0)
                                .useSpeakerBoost(true)
                                .voiceSpeed(0.0)
                                .build()
                        )
                        .build()
                )
                .audioUrl("http://www.example.com/sounds/greeting.wav")
                .billingGroupId("f5586561-8ff0-4291-a0ac-84fe544797bd")
                .bridgeIntent(true)
                .bridgeOnAnswer(true)
                .clientState("aGF2ZSBhIG5pY2UgZGF5ID1d")
                .commandId("891510ac-f3e4-11e8-af5b-de00688a4901")
                .conferenceConfig(
                    CallDialParams.ConferenceConfig.builder()
                        .id("0ccc7b54-4df3-4bca-a65a-3da1ecc777f0")
                        .beepEnabled(CallDialParams.ConferenceConfig.BeepEnabled.ON_EXIT)
                        .conferenceName("telnyx-conference")
                        .earlyMedia(false)
                        .endConferenceOnExit(true)
                        .hold(true)
                        .holdAudioUrl("http://example.com/message.wav")
                        .holdMediaName("my_media_uploaded_to_media_storage_api")
                        .mute(true)
                        .softEndConferenceOnExit(true)
                        .startConferenceOnCreate(false)
                        .startConferenceOnEnter(true)
                        .supervisorRole(CallDialParams.ConferenceConfig.SupervisorRole.WHISPER)
                        .addWhisperCallControlId(
                            "v2:Sg1xxxQ_U3ixxxyXT_VDNI3xxxazZdg6Vxxxs4-GNYxxxVaJPOhFMRQ"
                        )
                        .addWhisperCallControlId(
                            "v2:qqpb0mmvd-ovhhBr0BUQQn0fld5jIboaaX3-De0DkqXHzbf8d75xkw"
                        )
                        .build()
                )
                .conversationRelayConfig(
                    ConversationRelayEmbeddedConfig.builder()
                        .url("wss://example.com/conversation-relay")
                        .customParameters(
                            ConversationRelayEmbeddedConfig.CustomParameters.builder()
                                .putAdditionalProperty("customer_id", JsonValue.from("bar"))
                                .build()
                        )
                        .dtmfDetection(true)
                        .addEvent("speaker-events")
                        .addEvent("tokens-played")
                        .greeting("Hi! Ask me anything!")
                        .interruptible(ConversationRelayInterruptible.SPEECH)
                        .interruptibleGreeting(ConversationRelayInterruptible.DTMF)
                        .interruptionSettings(
                            ConversationRelayInterruptionSettings.builder()
                                .enable(true)
                                .interruptible(ConversationRelayInterruptible.SPEECH)
                                .interruptibleGreeting(ConversationRelayInterruptible.SPEECH)
                                .welcomeGreetingInterruptible(ConversationRelayInterruptible.SPEECH)
                                .build()
                        )
                        .language("en-US")
                        .addLanguage(
                            ConversationRelayLanguage.builder()
                                .language("en-US")
                                .speechModel("nova-3")
                                .transcriptionEngine(
                                    ConversationRelayLanguage.TranscriptionEngine.DEEPGRAM
                                )
                                .transcriptionEngineConfig(
                                    ConversationRelayTranscriptionEngineConfig.builder()
                                        .eagerEotThreshold(0.5)
                                        .eotThreshold(0.5)
                                        .interimResults(true)
                                        .build()
                                )
                                .transcriptionProvider("Deepgram")
                                .ttsProvider("telnyx")
                                .voice("Telnyx.Ultra.alloy")
                                .voiceSettings(
                                    ElevenLabsVoiceSettings.builder()
                                        .type(ElevenLabsVoiceSettings.Type.ELEVENLABS)
                                        .apiKeyRef("my_elevenlabs_api_key")
                                        .backgroundAudio(
                                            ConversationRelayBackgroundAudio.PredefinedMedia
                                                .builder()
                                                .type(
                                                    ConversationRelayBackgroundAudio.PredefinedMedia
                                                        .Type
                                                        .PREDEFINED_MEDIA
                                                )
                                                .value(
                                                    ConversationRelayBackgroundAudio.PredefinedMedia
                                                        .Value_
                                                        .OFFICE
                                                )
                                                .volume(
                                                    ConversationRelayBackgroundAudio.PredefinedMedia
                                                        .Volume
                                                        ._0_5
                                                )
                                                .build()
                                        )
                                        .build()
                                )
                                .build()
                        )
                        .provider("elevenlabs")
                        .structuredProvider(
                            ConversationRelayEmbeddedConfig.StructuredProvider.builder()
                                .putAdditionalProperty("voice_id", JsonValue.from("bar"))
                                .putAdditionalProperty("model_id", JsonValue.from("bar"))
                                .build()
                        )
                        .transcriptionEngine(
                            ConversationRelayEmbeddedConfig.TranscriptionEngine.GOOGLE
                        )
                        .transcriptionEngineConfig(
                            ConversationRelayTranscriptionEngineConfig.builder()
                                .eagerEotThreshold(0.5)
                                .eotThreshold(0.5)
                                .interimResults(true)
                                .build()
                        )
                        .ttsProvider("telnyx")
                        .voice("Telnyx.KokoroTTS.af")
                        .voiceSettings(
                            ElevenLabsVoiceSettings.builder()
                                .type(ElevenLabsVoiceSettings.Type.ELEVENLABS)
                                .apiKeyRef("my_elevenlabs_api_key")
                                .backgroundAudio(
                                    ConversationRelayBackgroundAudio.PredefinedMedia.builder()
                                        .type(
                                            ConversationRelayBackgroundAudio.PredefinedMedia.Type
                                                .PREDEFINED_MEDIA
                                        )
                                        .value(
                                            ConversationRelayBackgroundAudio.PredefinedMedia.Value_
                                                .OFFICE
                                        )
                                        .volume(
                                            ConversationRelayBackgroundAudio.PredefinedMedia.Volume
                                                ._0_5
                                        )
                                        .build()
                                )
                                .build()
                        )
                        .build()
                )
                .addCustomHeader(CustomSipHeader.builder().name("head_1").value("val_1").build())
                .addCustomHeader(CustomSipHeader.builder().name("head_2").value("val_2").build())
                .deepfakeDetection(
                    CallDialParams.DeepfakeDetection.builder()
                        .enabled(true)
                        .rtpTimeout(30)
                        .timeout(15)
                        .build()
                )
                .dialogflowConfig(
                    DialogflowConfig.builder()
                        .analyzeSentiment(false)
                        .partialAutomatedAgentReply(false)
                        .build()
                )
                .diversion("+18005550101")
                .enableDialogflow(false)
                .enableReconnect(true)
                .fromDisplayName("Company Name")
                .linkTo("ilditnZK_eVysupV21KzmzN_sM29ygfauQojpm4BgFtfX5hXAcjotg==")
                .mediaEncryption(CallDialParams.MediaEncryption.SRTP)
                .mediaName("my_media_uploaded_to_media_storage_api")
                .parkAfterUnbridge(CallDialParams.ParkAfterUnbridge.SELF)
                .preferredCodecs("G722,PCMU,PCMA,G729,OPUS,VP8,H264")
                .preventDoubleBridge(true)
                .privacy(CallDialParams.Privacy.ID)
                .record(CallDialParams.Record.RECORD_FROM_ANSWER)
                .recordChannels(CallDialParams.RecordChannels.SINGLE)
                .recordCustomFileName("my_recording_file_name")
                .recordFormat(CallDialParams.RecordFormat.WAV)
                .recordMaxLength(1000)
                .addRecordRedaction(CallDialParams.RecordRedaction.PCI)
                .addRecordRedaction(CallDialParams.RecordRedaction.PII)
                .recordTimeoutSecs(100)
                .recordTrack(CallDialParams.RecordTrack.OUTBOUND)
                .recordTrim(CallDialParams.RecordTrim.TRIM_SILENCE)
                .retryOnTimeout(true)
                .routeToMobile(true)
                .sendDigitsOnAnswer("wwww200")
                .sendSilenceWhenIdle(true)
                .sipAuthPassword("password")
                .sipAuthUsername("username")
                .addSipHeader(
                    SipHeader.builder().name(SipHeader.Name.USER_TO_USER).value("12345").build()
                )
                .sipRegion(CallDialParams.SipRegion.CANADA)
                .sipTransportProtocol(CallDialParams.SipTransportProtocol.TLS)
                .soundModifications(
                    SoundModifications.builder()
                        .octaves(0.1f)
                        .pitch(0.8f)
                        .semitone(-2.0f)
                        .track("both")
                        .build()
                )
                .streamAuthToken("your-auth-token")
                .streamBidirectionalCodec(StreamBidirectionalCodec.G722)
                .streamBidirectionalMode(StreamBidirectionalMode.RTP)
                .streamBidirectionalSamplingRate(StreamBidirectionalSamplingRate.RATE_16000)
                .streamBidirectionalTargetLegs(StreamBidirectionalTargetLegs.BOTH)
                .streamCodec(StreamCodec.PCMA)
                .streamEstablishBeforeCallOriginate(true)
                .streamTrack(CallDialParams.StreamTrack.BOTH_TRACKS)
                .streamUrl("wss://www.example.com/websocket")
                .superviseCallControlId("v3:MdI91X4lWFEs7IgbBEOT9M4AigoY08M0WWZFISt1Yw2axZ_IiE4pqg")
                .supervisorRole(CallDialParams.SupervisorRole.BARGE)
                .timeLimitSecs(60)
                .timeoutSecs(60)
                .transcription(true)
                .transcriptionConfig(
                    TranscriptionStartRequest.builder()
                        .clientState("aGF2ZSBhIG5pY2UgZGF5ID1d")
                        .commandId("891510ac-f3e4-11e8-af5b-de00688a4901")
                        .transcriptionEngine(TranscriptionStartRequest.TranscriptionEngine.GOOGLE)
                        .transcriptionEngineConfig(
                            TranscriptionEngineGoogleConfig.builder()
                                .enableSpeakerDiarization(true)
                                .addHint("string")
                                .interimResults(true)
                                .language(GoogleTranscriptionLanguage.EN)
                                .maxSpeakerCount(4)
                                .minSpeakerCount(4)
                                .model(TranscriptionEngineGoogleConfig.Model.LATEST_LONG)
                                .profanityFilter(true)
                                .addSpeechContext(
                                    TranscriptionEngineGoogleConfig.SpeechContext.builder()
                                        .boost(1.0)
                                        .addPhrase("string")
                                        .build()
                                )
                                .transcriptionEngine(
                                    TranscriptionEngineGoogleConfig.TranscriptionEngine.GOOGLE
                                )
                                .useEnhanced(true)
                                .build()
                        )
                        .transcriptionTracks("both")
                        .build()
                )
                .webhookRetriesPolicies(
                    CallDialParams.WebhookRetriesPolicies.builder()
                        .putAdditionalProperty(
                            "call.hangup",
                            JsonValue.from(mapOf("retries_ms" to listOf(1000, 2000, 5000))),
                        )
                        .build()
                )
                .webhookUrl("https://www.example.com/server-b/")
                .webhookUrlMethod(CallDialParams.WebhookUrlMethod.POST)
                .webhookUrls(
                    CallDialParams.WebhookUrls.builder()
                        .putAdditionalProperty(
                            "call.hangup",
                            JsonValue.from(listOf("https://www.example.com/webhooks/hangup")),
                        )
                        .putAdditionalProperty(
                            "call.bridge",
                            JsonValue.from(listOf("https://www.example.com/webhooks/bridge")),
                        )
                        .build()
                )
                .webhookUrlsMethod(CallDialParams.WebhookUrlsMethod.POST)
                .putAdditionalHeader("Secret-Header", "42")
                .putAdditionalQueryParam("secret_query_param", "42")
                .putAdditionalBodyProperty("secretProperty", JsonValue.from("42"))
                .build()
        )

        verify(
            postRequestedFor(anyUrl())
                .withHeader("Secret-Header", equalTo("42"))
                .withQueryParam("secret_query_param", equalTo("42"))
                .withRequestBody(matchingJsonPath("$.secretProperty", equalTo("42")))
        )
    }
}
