// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.calls

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClientAsync
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.models.BookAppointmentToolParams
import com.telnyx.sdk.models.ai.assistants.Assistant
import com.telnyx.sdk.models.ai.assistants.VoiceSettings
import com.telnyx.sdk.models.calls.CallAssistantRequest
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
import com.telnyx.sdk.models.calls.actions.ActionAddAiAssistantMessagesParams
import com.telnyx.sdk.models.calls.actions.ActionAnswerParams
import com.telnyx.sdk.models.calls.actions.ActionBridgeParams
import com.telnyx.sdk.models.calls.actions.ActionEnqueueParams
import com.telnyx.sdk.models.calls.actions.ActionGatherParams
import com.telnyx.sdk.models.calls.actions.ActionGatherUsingAiParams
import com.telnyx.sdk.models.calls.actions.ActionGatherUsingAudioParams
import com.telnyx.sdk.models.calls.actions.ActionGatherUsingSpeakParams
import com.telnyx.sdk.models.calls.actions.ActionHangupParams
import com.telnyx.sdk.models.calls.actions.ActionJoinAiAssistantParams
import com.telnyx.sdk.models.calls.actions.ActionLeaveQueueParams
import com.telnyx.sdk.models.calls.actions.ActionPauseRecordingParams
import com.telnyx.sdk.models.calls.actions.ActionPayParams
import com.telnyx.sdk.models.calls.actions.ActionReferParams
import com.telnyx.sdk.models.calls.actions.ActionRejectParams
import com.telnyx.sdk.models.calls.actions.ActionResumeRecordingParams
import com.telnyx.sdk.models.calls.actions.ActionSendDtmfParams
import com.telnyx.sdk.models.calls.actions.ActionSendSipInfoParams
import com.telnyx.sdk.models.calls.actions.ActionSpeakParams
import com.telnyx.sdk.models.calls.actions.ActionStartAiAssistantParams
import com.telnyx.sdk.models.calls.actions.ActionStartConversationRelayParams
import com.telnyx.sdk.models.calls.actions.ActionStartForkingParams
import com.telnyx.sdk.models.calls.actions.ActionStartNoiseSuppressionParams
import com.telnyx.sdk.models.calls.actions.ActionStartPlaybackParams
import com.telnyx.sdk.models.calls.actions.ActionStartRecordingParams
import com.telnyx.sdk.models.calls.actions.ActionStartSiprecParams
import com.telnyx.sdk.models.calls.actions.ActionStartStreamingParams
import com.telnyx.sdk.models.calls.actions.ActionStartTranscriptionParams
import com.telnyx.sdk.models.calls.actions.ActionStopAiAssistantParams
import com.telnyx.sdk.models.calls.actions.ActionStopConversationRelayParams
import com.telnyx.sdk.models.calls.actions.ActionStopForkingParams
import com.telnyx.sdk.models.calls.actions.ActionStopGatherParams
import com.telnyx.sdk.models.calls.actions.ActionStopNoiseSuppressionParams
import com.telnyx.sdk.models.calls.actions.ActionStopPlaybackParams
import com.telnyx.sdk.models.calls.actions.ActionStopRecordingParams
import com.telnyx.sdk.models.calls.actions.ActionStopSiprecParams
import com.telnyx.sdk.models.calls.actions.ActionStopStreamingParams
import com.telnyx.sdk.models.calls.actions.ActionStopTranscriptionParams
import com.telnyx.sdk.models.calls.actions.ActionSwitchSupervisorRoleParams
import com.telnyx.sdk.models.calls.actions.ActionTransferParams
import com.telnyx.sdk.models.calls.actions.ActionUpdateClientStateParams
import com.telnyx.sdk.models.calls.actions.AiAssistantJoinParticipant
import com.telnyx.sdk.models.calls.actions.ConversationRelayBackgroundAudio
import com.telnyx.sdk.models.calls.actions.ConversationRelayInterruptible
import com.telnyx.sdk.models.calls.actions.ConversationRelayTranscriptionEngineConfig
import com.telnyx.sdk.models.calls.actions.ElevenLabsVoiceSettings
import com.telnyx.sdk.models.calls.actions.GoogleTranscriptionLanguage
import com.telnyx.sdk.models.calls.actions.InterruptionSettings
import com.telnyx.sdk.models.calls.actions.PayPromptValue
import com.telnyx.sdk.models.calls.actions.StopRecordingRequest
import com.telnyx.sdk.models.calls.actions.SystemMessage
import com.telnyx.sdk.models.calls.actions.TranscriptionConfig
import com.telnyx.sdk.models.calls.actions.TranscriptionEngineGoogleConfig
import com.telnyx.sdk.models.calls.actions.TranscriptionStartRequest
import com.telnyx.sdk.models.calls.actions.UserMessage
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class ActionServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun addAiAssistantMessages() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.calls().actions()

        val responseFuture =
            actionServiceAsync.addAiAssistantMessages(
                ActionAddAiAssistantMessagesParams.builder()
                    .callControlId("call_control_id")
                    .clientState("aGF2ZSBhIG5pY2UgZGF5ID1d")
                    .commandId("891510ac-f3e4-11e8-af5b-de00688a4901")
                    .addMessage(
                        SystemMessage.builder()
                            .content("Get the user's favorite color")
                            .role(SystemMessage.Role.SYSTEM)
                            .metadata(
                                SystemMessage.Metadata.builder()
                                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                                    .build()
                            )
                            .build()
                    )
                    .triggerResponse(false)
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun answer() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.calls().actions()

        val responseFuture =
            actionServiceAsync.answer(
                ActionAnswerParams.builder()
                    .callControlId("call_control_id")
                    .assistant(
                        CallAssistantRequest.builder()
                            .id("asst_123")
                            .dynamicVariables(
                                CallAssistantRequest.DynamicVariables.builder()
                                    .putAdditionalProperty("customer_name", JsonValue.from("John"))
                                    .putAdditionalProperty(
                                        "account_id",
                                        JsonValue.from("ACC-12345"),
                                    )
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
                    .billingGroupId("f5586561-8ff0-4291-a0ac-84fe544797bd")
                    .clientState("aGF2ZSBhIG5pY2UgZGF5ID1d")
                    .commandId("891510ac-f3e4-11e8-af5b-de00688a4901")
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
                                    .welcomeGreetingInterruptible(
                                        ConversationRelayInterruptible.SPEECH
                                    )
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
                                                        ConversationRelayBackgroundAudio
                                                            .PredefinedMedia
                                                            .Type
                                                            .PREDEFINED_MEDIA
                                                    )
                                                    .value(
                                                        ConversationRelayBackgroundAudio
                                                            .PredefinedMedia
                                                            .Value_
                                                            .OFFICE
                                                    )
                                                    .volume(
                                                        ConversationRelayBackgroundAudio
                                                            .PredefinedMedia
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
                    .addCustomHeader(
                        CustomSipHeader.builder().name("head_1").value("val_1").build()
                    )
                    .addCustomHeader(
                        CustomSipHeader.builder().name("head_2").value("val_2").build()
                    )
                    .deepfakeDetection(
                        ActionAnswerParams.DeepfakeDetection.builder()
                            .enabled(true)
                            .rtpTimeout(30)
                            .timeout(15)
                            .build()
                    )
                    .enableReconnect(true)
                    .preferredCodecs(
                        ActionAnswerParams.PreferredCodecs.G722_PCMU_PCMA_G729_OPUS_VP8_H264
                    )
                    .record(ActionAnswerParams.Record.RECORD_FROM_ANSWER)
                    .recordChannels(ActionAnswerParams.RecordChannels.SINGLE)
                    .recordCustomFileName("my_recording_file_name")
                    .recordFormat(ActionAnswerParams.RecordFormat.WAV)
                    .recordMaxLength(1000)
                    .addRecordRedaction(ActionAnswerParams.RecordRedaction.PCI)
                    .addRecordRedaction(ActionAnswerParams.RecordRedaction.PII)
                    .recordTimeoutSecs(100)
                    .recordTrack(ActionAnswerParams.RecordTrack.OUTBOUND)
                    .recordTrim(ActionAnswerParams.RecordTrim.TRIM_SILENCE)
                    .sendSilenceWhenIdle(true)
                    .addSipHeader(
                        SipHeader.builder().name(SipHeader.Name.USER_TO_USER).value("value").build()
                    )
                    .soundModifications(
                        SoundModifications.builder()
                            .octaves(0.1f)
                            .pitch(0.8f)
                            .semitone(-2.0f)
                            .track("both")
                            .build()
                    )
                    .streamBidirectionalCodec(StreamBidirectionalCodec.G722)
                    .streamBidirectionalMode(StreamBidirectionalMode.RTP)
                    .streamBidirectionalTargetLegs(StreamBidirectionalTargetLegs.BOTH)
                    .streamCodec(StreamCodec.PCMA)
                    .streamTrack(ActionAnswerParams.StreamTrack.BOTH_TRACKS)
                    .streamUrl("wss://www.example.com/websocket")
                    .transcription(true)
                    .transcriptionConfig(
                        TranscriptionStartRequest.builder()
                            .clientState("aGF2ZSBhIG5pY2UgZGF5ID1d")
                            .commandId("891510ac-f3e4-11e8-af5b-de00688a4901")
                            .transcriptionEngine(
                                TranscriptionStartRequest.TranscriptionEngine.GOOGLE
                            )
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
                        ActionAnswerParams.WebhookRetriesPolicies.builder()
                            .putAdditionalProperty(
                                "call.hangup",
                                JsonValue.from(mapOf("retries_ms" to listOf(1000, 2000, 5000))),
                            )
                            .build()
                    )
                    .webhookUrl("https://www.example.com/server-b/")
                    .webhookUrlMethod(ActionAnswerParams.WebhookUrlMethod.POST)
                    .webhookUrls(
                        ActionAnswerParams.WebhookUrls.builder()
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
                    .webhookUrlsMethod(ActionAnswerParams.WebhookUrlsMethod.POST)
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun bridge() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.calls().actions()

        val responseFuture =
            actionServiceAsync.bridge(
                ActionBridgeParams.builder()
                    .callControlIdToBridge("call_control_id")
                    .callControlId("v3:MdI91X4lWFEs7IgbBEOT9M4AigoY08M0WWZFISt1Yw2axZ_IiE4pqg")
                    .clientState("aGF2ZSBhIG5pY2UgZGF5ID1d")
                    .commandId("891510ac-f3e4-11e8-af5b-de00688a4901")
                    .holdAfterUnbridge(true)
                    .muteDtmf(ActionBridgeParams.MuteDtmf.OPPOSITE)
                    .parkAfterUnbridge(ActionBridgeParams.ParkAfterUnbridge.SELF)
                    .playRingtone(true)
                    .preventDoubleBridge(true)
                    .queue("support")
                    .record(ActionBridgeParams.Record.RECORD_FROM_ANSWER)
                    .recordChannels(ActionBridgeParams.RecordChannels.SINGLE)
                    .recordCustomFileName("my_recording_file_name")
                    .recordFormat(ActionBridgeParams.RecordFormat.WAV)
                    .recordMaxLength(1000)
                    .addRecordRedaction(ActionBridgeParams.RecordRedaction.PCI)
                    .addRecordRedaction(ActionBridgeParams.RecordRedaction.PII)
                    .recordTimeoutSecs(100)
                    .recordTrack(ActionBridgeParams.RecordTrack.OUTBOUND)
                    .recordTrim(ActionBridgeParams.RecordTrim.TRIM_SILENCE)
                    .ringtone(ActionBridgeParams.Ringtone.PL)
                    .videoRoomContext("Alice")
                    .videoRoomId("0ccc7b54-4df3-4bca-a65a-3da1ecc777f0")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun enqueue() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.calls().actions()

        val responseFuture =
            actionServiceAsync.enqueue(
                ActionEnqueueParams.builder()
                    .callControlId("call_control_id")
                    .queueName("support")
                    .clientState("aGF2ZSBhIG5pY2UgZGF5ID1d")
                    .commandId("891510ac-f3e4-11e8-af5b-de00688a4901")
                    .keepAfterHangup(true)
                    .maxSize(20L)
                    .maxWaitTimeSecs(600L)
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun gather() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.calls().actions()

        val responseFuture =
            actionServiceAsync.gather(
                ActionGatherParams.builder()
                    .callControlId("call_control_id")
                    .clientState("aGF2ZSBhIG5pY2UgZGF5ID1d")
                    .commandId("891510ac-f3e4-11e8-af5b-de00688a4901")
                    .gatherId("my_gather_id")
                    .initialTimeoutMillis(10000)
                    .interDigitTimeoutMillis(10000)
                    .maximumDigits(10)
                    .minimumDigits(1)
                    .terminatingDigit("#")
                    .timeoutMillis(60000)
                    .validDigits("123")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun gatherUsingAi() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.calls().actions()

        val responseFuture =
            actionServiceAsync.gatherUsingAi(
                ActionGatherUsingAiParams.builder()
                    .callControlId("call_control_id")
                    .parameters(
                        ActionGatherUsingAiParams.Parameters.builder()
                            .putAdditionalProperty("properties", JsonValue.from("bar"))
                            .putAdditionalProperty("required", JsonValue.from("bar"))
                            .putAdditionalProperty("type", JsonValue.from("bar"))
                            .build()
                    )
                    .assistant(
                        Assistant.builder()
                            .instructions("You are a friendly voice assistant.")
                            .model("Qwen/Qwen3-235B-A22B")
                            .openaiApiKeyRef("my_openai_api_key")
                            .addBookAppointmentTool(
                                BookAppointmentToolParams.builder()
                                    .apiKeyRef("my_calcom_api_key")
                                    .eventTypeId(0L)
                                    .attendeeName("attendee_name")
                                    .attendeeTimezone("attendee_timezone")
                                    .build()
                            )
                            .build()
                    )
                    .clientState("aGF2ZSBhIG5pY2UgZGF5ID1d")
                    .commandId("891510ac-f3e4-11e8-af5b-de00688a4901")
                    .gatherEndedSpeech("Thank you for providing the information.")
                    .greeting("Hello, can you tell me your age and where you live?")
                    .interruptionSettings(InterruptionSettings.builder().enable(true).build())
                    .language(GoogleTranscriptionLanguage.EN)
                    .addMessageHistory(
                        ActionGatherUsingAiParams.MessageHistory.builder()
                            .content("Hello, what's your name?")
                            .role(ActionGatherUsingAiParams.MessageHistory.Role.ASSISTANT)
                            .build()
                    )
                    .addMessageHistory(
                        ActionGatherUsingAiParams.MessageHistory.builder()
                            .content("Hello, I'm John.")
                            .role(ActionGatherUsingAiParams.MessageHistory.Role.USER)
                            .build()
                    )
                    .pronunciationDictId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .sendMessageHistoryUpdates(true)
                    .sendPartialResults(true)
                    .timeoutMillis(10000L)
                    .transcription(
                        TranscriptionConfig.builder()
                            .apiKeyRef("api_key_ref")
                            .language("language")
                            .model(TranscriptionConfig.Model.DISTIL_WHISPER_DISTIL_LARGE_V2)
                            .build()
                    )
                    .userResponseTimeoutMs(5000L)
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
                                        ConversationRelayBackgroundAudio.PredefinedMedia.Volume._0_5
                                    )
                                    .build()
                            )
                            .build()
                    )
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun gatherUsingAudio() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.calls().actions()

        val responseFuture =
            actionServiceAsync.gatherUsingAudio(
                ActionGatherUsingAudioParams.builder()
                    .callControlId("call_control_id")
                    .audioUrl("http://example.com/message.wav")
                    .clientState("aGF2ZSBhIG5pY2UgZGF5ID1d")
                    .commandId("891510ac-f3e4-11e8-af5b-de00688a4901")
                    .interDigitTimeoutMillis(10000)
                    .invalidAudioUrl("http://example.com/message.wav")
                    .invalidMediaName("my_media_uploaded_to_media_storage_api")
                    .maximumDigits(10)
                    .maximumTries(3)
                    .mediaName("my_media_uploaded_to_media_storage_api")
                    .minimumDigits(1)
                    .terminatingDigit("#")
                    .timeoutMillis(10000)
                    .validDigits("123")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun gatherUsingSpeak() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.calls().actions()

        val responseFuture =
            actionServiceAsync.gatherUsingSpeak(
                ActionGatherUsingSpeakParams.builder()
                    .callControlId("call_control_id")
                    .payload("say this on call")
                    .voice("male")
                    .clientState("aGF2ZSBhIG5pY2UgZGF5ID1d")
                    .commandId("891510ac-f3e4-11e8-af5b-de00688a4901")
                    .interDigitTimeoutMillis(10000)
                    .invalidPayload("say this on call")
                    .language(ActionGatherUsingSpeakParams.Language.ARB)
                    .maximumDigits(10)
                    .maximumTries(3)
                    .minimumDigits(1)
                    .payloadType(ActionGatherUsingSpeakParams.PayloadType.TEXT)
                    .serviceLevel(ActionGatherUsingSpeakParams.ServiceLevel.PREMIUM)
                    .terminatingDigit("#")
                    .timeoutMillis(60000)
                    .validDigits("123")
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
                                        ConversationRelayBackgroundAudio.PredefinedMedia.Volume._0_5
                                    )
                                    .build()
                            )
                            .build()
                    )
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun hangup() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.calls().actions()

        val responseFuture =
            actionServiceAsync.hangup(
                ActionHangupParams.builder()
                    .callControlId("call_control_id")
                    .clientState("aGF2ZSBhIG5pY2UgZGF5ID1d")
                    .commandId("891510ac-f3e4-11e8-af5b-de00688a4901")
                    .addCustomHeader(
                        CustomSipHeader.builder().name("head_1").value("val_1").build()
                    )
                    .addCustomHeader(
                        CustomSipHeader.builder().name("head_2").value("val_2").build()
                    )
                    .reason("Call completed elsewhere")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun joinAiAssistant() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.calls().actions()

        val responseFuture =
            actionServiceAsync.joinAiAssistant(
                ActionJoinAiAssistantParams.builder()
                    .callControlId("call_control_id")
                    .conversationId("v3:abc123")
                    .participant(
                        AiAssistantJoinParticipant.builder()
                            .id("v3:abc123def456")
                            .role(AiAssistantJoinParticipant.Role.USER)
                            .name("John Doe")
                            .onHangup(AiAssistantJoinParticipant.OnHangup.CONTINUE_CONVERSATION)
                            .build()
                    )
                    .clientState("aGF2ZSBhIG5pY2UgZGF5ID1d")
                    .commandId("891510ac-f3e4-11e8-af5b-de00688a4901")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun leaveQueue() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.calls().actions()

        val responseFuture =
            actionServiceAsync.leaveQueue(
                ActionLeaveQueueParams.builder()
                    .callControlId("call_control_id")
                    .clientState("aGF2ZSBhIG5pY2UgZGF5ID1d")
                    .commandId("891510ac-f3e4-11e8-af5b-de00688a4901")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun pauseRecording() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.calls().actions()

        val responseFuture =
            actionServiceAsync.pauseRecording(
                ActionPauseRecordingParams.builder()
                    .callControlId("call_control_id")
                    .clientState("aGF2ZSBhIG5pY2UgZGF5ID1d")
                    .commandId("891510ac-f3e4-11e8-af5b-de00688a4901")
                    .recordingId("6e00ab49-9487-4364-8ad6-23965965afb2")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun pay() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.calls().actions()

        val responseFuture =
            actionServiceAsync.pay(
                ActionPayParams.builder()
                    .callControlId("call_control_id")
                    .amount(10.5)
                    .clientState("aGF2ZSBhIG5pY2UgZGF5ID1d")
                    .commandId("891510ac-f3e4-11e8-af5b-de00688a4901")
                    .connectorName("Default")
                    .currency("USD")
                    .description("Order 12345")
                    .interDigitTimeoutMillis(5000)
                    .language("en-US")
                    .maxAttempts(3)
                    .metadata(
                        ActionPayParams.Metadata.builder()
                            .putAdditionalProperty("order_id", JsonValue.from("bar"))
                            .build()
                    )
                    .minPostalCodeLength(5L)
                    .parameters(
                        ActionPayParams.Parameters.builder()
                            .putAdditionalProperty("customer_id", JsonValue.from("bar"))
                            .build()
                    )
                    .paymentMethod(ActionPayParams.PaymentMethod.CREDIT_CARD)
                    .paymentToken("tok_abc123")
                    .postalCode(false)
                    .prompts(
                        ActionPayParams.Prompts.builder()
                            .bankAccountNumber("x")
                            .bankRoutingNumber("x")
                            .expirationDate("x")
                            .paymentCardNumberOfList(
                                listOf(
                                    PayPromptValue.PayPrompt.builder()
                                        .text("Please enter your card number.")
                                        .attempt("2 3")
                                        .cardType(PayPromptValue.PayPrompt.CardType.AMEX)
                                        .errorType(
                                            PayPromptValue.PayPrompt.ErrorType.INVALID_CARD_NUMBER
                                        )
                                        .build(),
                                    PayPromptValue.PayPrompt.builder()
                                        .text(
                                            "That card number was not accepted. Please try again."
                                        )
                                        .attempt("2 3")
                                        .cardType(PayPromptValue.PayPrompt.CardType.AMEX)
                                        .errorType(
                                            PayPromptValue.PayPrompt.ErrorType.INVALID_CARD_NUMBER
                                        )
                                        .build(),
                                )
                            )
                            .postalCode("x")
                            .securityCode("x")
                            .build()
                    )
                    .serviceLevel("service_level")
                    .timeoutMillis(5000)
                    .transactionType(ActionPayParams.TransactionType.CHARGE)
                    .addValidCardType(ActionPayParams.ValidCardType.VISA)
                    .addValidCardType(ActionPayParams.ValidCardType.MASTERCARD)
                    .voice("female")
                    .voiceSettings(
                        ActionPayParams.VoiceSettings.builder()
                            .apiKeyRef("my_elevenlabs_api_key")
                            .build()
                    )
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun refer() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.calls().actions()

        val responseFuture =
            actionServiceAsync.refer(
                ActionReferParams.builder()
                    .callControlId("call_control_id")
                    .sipAddress("sip:username@sip.non-telnyx-address.com")
                    .clientState("aGF2ZSBhIG5pY2UgZGF5ID1d")
                    .commandId("891510ac-f3e4-11e8-af5b-de00688a4901")
                    .addCustomHeader(
                        CustomSipHeader.builder().name("head_1").value("val_1").build()
                    )
                    .addCustomHeader(
                        CustomSipHeader.builder().name("head_2").value("val_2").build()
                    )
                    .sipAuthPassword("sip_auth_password")
                    .sipAuthUsername("sip_auth_username")
                    .addSipHeader(
                        SipHeader.builder().name(SipHeader.Name.USER_TO_USER).value("value").build()
                    )
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun reject() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.calls().actions()

        val responseFuture =
            actionServiceAsync.reject(
                ActionRejectParams.builder()
                    .callControlId("call_control_id")
                    .cause(ActionRejectParams.Cause.USER_BUSY)
                    .clientState("aGF2ZSBhIG5pY2UgZGF5ID1d")
                    .commandId("891510ac-f3e4-11e8-af5b-de00688a4901")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun resumeRecording() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.calls().actions()

        val responseFuture =
            actionServiceAsync.resumeRecording(
                ActionResumeRecordingParams.builder()
                    .callControlId("call_control_id")
                    .clientState("aGF2ZSBhIG5pY2UgZGF5ID1d")
                    .commandId("891510ac-f3e4-11e8-af5b-de00688a4901")
                    .recordingId("6e00ab49-9487-4364-8ad6-23965965afb2")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun sendDtmf() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.calls().actions()

        val responseFuture =
            actionServiceAsync.sendDtmf(
                ActionSendDtmfParams.builder()
                    .callControlId("call_control_id")
                    .digits("1www2WABCDw9")
                    .clientState("aGF2ZSBhIG5pY2UgZGF5ID1d")
                    .commandId("891510ac-f3e4-11e8-af5b-de00688a4901")
                    .durationMillis(500)
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun sendSipInfo() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.calls().actions()

        val responseFuture =
            actionServiceAsync.sendSipInfo(
                ActionSendSipInfoParams.builder()
                    .callControlId("call_control_id")
                    .sipInfoBody("{\"key\": \"value\", \"numValue\": 100}")
                    .contentType("application/json")
                    .clientState("aGF2ZSBhIG5pY2UgZGF5ID1d")
                    .commandId("891510ac-f3e4-11e8-af5b-de00688a4901")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun speak() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.calls().actions()

        val responseFuture =
            actionServiceAsync.speak(
                ActionSpeakParams.builder()
                    .callControlId("call_control_id")
                    .payload("Say this on the call")
                    .voice("female")
                    .clientState("aGF2ZSBhIG5pY2UgZGF5ID1d")
                    .commandId("891510ac-f3e4-11e8-af5b-de00688a4901")
                    .language(ActionSpeakParams.Language.ARB)
                    .loop("string")
                    .payloadType(ActionSpeakParams.PayloadType.TEXT)
                    .serviceLevel(ActionSpeakParams.ServiceLevel.BASIC)
                    .stop("current")
                    .targetLegs(ActionSpeakParams.TargetLegs.BOTH)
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
                                        ConversationRelayBackgroundAudio.PredefinedMedia.Volume._0_5
                                    )
                                    .build()
                            )
                            .build()
                    )
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun startAiAssistant() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.calls().actions()

        val responseFuture =
            actionServiceAsync.startAiAssistant(
                ActionStartAiAssistantParams.builder()
                    .callControlId("call_control_id")
                    .assistant(
                        CallAssistantRequest.builder()
                            .id("id")
                            .dynamicVariables(
                                CallAssistantRequest.DynamicVariables.builder()
                                    .putAdditionalProperty("customer_name", JsonValue.from("John"))
                                    .putAdditionalProperty(
                                        "account_id",
                                        JsonValue.from("ACC-12345"),
                                    )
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
                    .clientState("aGF2ZSBhIG5pY2UgZGF5ID1d")
                    .commandId("891510ac-f3e4-11e8-af5b-de00688a4901")
                    .greeting("Hello, can you tell me your age and where you live?")
                    .interruptionSettings(InterruptionSettings.builder().enable(true).build())
                    .addMessageHistory(
                        UserMessage.builder()
                            .content("Hello, I would like some help.")
                            .role(UserMessage.Role.USER)
                            .metadata(
                                UserMessage.Metadata.builder()
                                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                                    .build()
                            )
                            .build()
                    )
                    .addParticipant(
                        AiAssistantJoinParticipant.builder()
                            .id("v3:abc123def456")
                            .role(AiAssistantJoinParticipant.Role.USER)
                            .name("John Doe")
                            .onHangup(AiAssistantJoinParticipant.OnHangup.CONTINUE_CONVERSATION)
                            .build()
                    )
                    .sendMessageHistoryUpdates(true)
                    .transcription(
                        TranscriptionConfig.builder()
                            .apiKeyRef("api_key_ref")
                            .language("language")
                            .model(TranscriptionConfig.Model.DISTIL_WHISPER_DISTIL_LARGE_V2)
                            .build()
                    )
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun startConversationRelay() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.calls().actions()

        val responseFuture =
            actionServiceAsync.startConversationRelay(
                ActionStartConversationRelayParams.builder()
                    .callControlId("call_control_id")
                    .assistant(
                        ActionStartConversationRelayParams.Assistant.builder()
                            .dynamicVariables(
                                ActionStartConversationRelayParams.Assistant.DynamicVariables
                                    .builder()
                                    .putAdditionalProperty("customer_id", JsonValue.from("12345"))
                                    .putAdditionalProperty("tier", JsonValue.from("premium"))
                                    .build()
                            )
                            .build()
                    )
                    .clientState("aGF2ZSBhIG5pY2UgZGF5ID1d")
                    .commandId("891510ac-f3e4-11e8-af5b-de00688a4901")
                    .conversationRelayDtmfDetection(true)
                    .conversationRelaySettings(
                        ActionStartConversationRelayParams.ConversationRelaySettings.builder()
                            .url("wss://example.com/conversation-relay")
                            .dtmfDetection(true)
                            .addEvent("speaker-events")
                            .addEvent("tokens-played")
                            .interruptible(ConversationRelayInterruptible.SPEECH)
                            .interruptibleGreeting(ConversationRelayInterruptible.DTMF)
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
                                    .voice("Telnyx.KokoroTTS.af")
                                    .voiceSettings(
                                        ElevenLabsVoiceSettings.builder()
                                            .type(ElevenLabsVoiceSettings.Type.ELEVENLABS)
                                            .apiKeyRef("my_elevenlabs_api_key")
                                            .backgroundAudio(
                                                ConversationRelayBackgroundAudio.PredefinedMedia
                                                    .builder()
                                                    .type(
                                                        ConversationRelayBackgroundAudio
                                                            .PredefinedMedia
                                                            .Type
                                                            .PREDEFINED_MEDIA
                                                    )
                                                    .value(
                                                        ConversationRelayBackgroundAudio
                                                            .PredefinedMedia
                                                            .Value_
                                                            .OFFICE
                                                    )
                                                    .volume(
                                                        ConversationRelayBackgroundAudio
                                                            .PredefinedMedia
                                                            .Volume
                                                            ._0_5
                                                    )
                                                    .build()
                                            )
                                            .build()
                                    )
                                    .build()
                            )
                            .build()
                    )
                    .conversationRelayUrl("wss://example.com/conversation-relay")
                    .customParameters(
                        ActionStartConversationRelayParams.CustomParameters.builder()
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
                            .voice("Telnyx.KokoroTTS.af")
                            .voiceSettings(
                                ElevenLabsVoiceSettings.builder()
                                    .type(ElevenLabsVoiceSettings.Type.ELEVENLABS)
                                    .apiKeyRef("my_elevenlabs_api_key")
                                    .backgroundAudio(
                                        ConversationRelayBackgroundAudio.PredefinedMedia.builder()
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
                        ActionStartConversationRelayParams.StructuredProvider.builder()
                            .putAdditionalProperty("voice_id", JsonValue.from("bar"))
                            .putAdditionalProperty("model_id", JsonValue.from("bar"))
                            .build()
                    )
                    .transcription(
                        ActionStartConversationRelayParams.Transcription.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .build()
                    )
                    .transcriptionEngine(
                        ActionStartConversationRelayParams.TranscriptionEngine.GOOGLE
                    )
                    .transcriptionEngineConfig(
                        ConversationRelayTranscriptionEngineConfig.builder()
                            .eagerEotThreshold(0.5)
                            .eotThreshold(0.5)
                            .interimResults(true)
                            .build()
                    )
                    .ttsProvider("telnyx")
                    .url("wss://example.com/conversation-relay")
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
                                        ConversationRelayBackgroundAudio.PredefinedMedia.Volume._0_5
                                    )
                                    .build()
                            )
                            .build()
                    )
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun startForking() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.calls().actions()

        val responseFuture =
            actionServiceAsync.startForking(
                ActionStartForkingParams.builder()
                    .callControlId("call_control_id")
                    .clientState("aGF2ZSBhIG5pY2UgZGF5ID1d")
                    .commandId("891510ac-f3e4-11e8-af5b-de00688a4901")
                    .rx("udp:192.0.2.1:9000")
                    .streamType(ActionStartForkingParams.StreamType.DECRYPTED)
                    .tx("udp:192.0.2.1:9001")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun startNoiseSuppression() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.calls().actions()

        val responseFuture =
            actionServiceAsync.startNoiseSuppression(
                ActionStartNoiseSuppressionParams.builder()
                    .callControlId("call_control_id")
                    .clientState("aGF2ZSBhIG5pY2UgZGF5ID1d")
                    .commandId("891510ac-f3e4-11e8-af5b-de00688a4901")
                    .direction(ActionStartNoiseSuppressionParams.Direction.BOTH)
                    .noiseSuppressionEngine(
                        ActionStartNoiseSuppressionParams.NoiseSuppressionEngine.DEEP_FILTER_NET
                    )
                    .noiseSuppressionEngineConfig(
                        ActionStartNoiseSuppressionParams.NoiseSuppressionEngineConfig.builder()
                            .attenuationLimit(100L)
                            .enhancementLevel(0.5)
                            .family(
                                ActionStartNoiseSuppressionParams.NoiseSuppressionEngineConfig
                                    .Family
                                    .SPARROW
                            )
                            .mode(
                                ActionStartNoiseSuppressionParams.NoiseSuppressionEngineConfig.Mode
                                    .STANDARD
                            )
                            .model(
                                ActionStartNoiseSuppressionParams.NoiseSuppressionEngineConfig.Model
                                    .KRISP_VIVA_TEL_V2_KEF
                            )
                            .size(
                                ActionStartNoiseSuppressionParams.NoiseSuppressionEngineConfig.Size
                                    .L
                            )
                            .suppressionLevel(50.0)
                            .voiceGain(1.0)
                            .build()
                    )
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun startPlayback() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.calls().actions()

        val responseFuture =
            actionServiceAsync.startPlayback(
                ActionStartPlaybackParams.builder()
                    .callControlId("call_control_id")
                    .audioType(ActionStartPlaybackParams.AudioType.WAV)
                    .audioUrl("http://www.example.com/sounds/greeting.wav")
                    .cacheAudio(true)
                    .clientState("aGF2ZSBhIG5pY2UgZGF5ID1d")
                    .commandId("891510ac-f3e4-11e8-af5b-de00688a4901")
                    .loop("infinity")
                    .mediaName("my_media_uploaded_to_media_storage_api")
                    .overlay(true)
                    .playbackContent("SUQzAwAAAAADf1...")
                    .stop("current")
                    .targetLegs("self")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun startRecording() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.calls().actions()

        val responseFuture =
            actionServiceAsync.startRecording(
                ActionStartRecordingParams.builder()
                    .callControlId("call_control_id")
                    .channels(ActionStartRecordingParams.Channels.SINGLE)
                    .format(ActionStartRecordingParams.Format.WAV)
                    .clientState("aGF2ZSBhIG5pY2UgZGF5ID1d")
                    .commandId("891510ac-f3e4-11e8-af5b-de00688a4901")
                    .customFileName("my_recording_file_name")
                    .maxLength(0)
                    .playBeep(true)
                    .recordingTrack(ActionStartRecordingParams.RecordingTrack.OUTBOUND)
                    .addRedaction(ActionStartRecordingParams.Redaction.PCI)
                    .addRedaction(ActionStartRecordingParams.Redaction.PII)
                    .timeoutSecs(0)
                    .transcription(true)
                    .transcriptionEngine(ActionStartRecordingParams.TranscriptionEngine.B)
                    .transcriptionLanguage(ActionStartRecordingParams.TranscriptionLanguage.EN_US)
                    .transcriptionMaxSpeakerCount(4)
                    .transcriptionMinSpeakerCount(4)
                    .transcriptionProfanityFilter(true)
                    .transcriptionSpeakerDiarization(true)
                    .trim(ActionStartRecordingParams.Trim.TRIM_SILENCE)
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun startSiprec() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.calls().actions()

        val responseFuture =
            actionServiceAsync.startSiprec(
                ActionStartSiprecParams.builder()
                    .callControlId("call_control_id")
                    .clientState("aGF2ZSBhIG5pY2UgZGF5ID1d")
                    .connectorName("my-siprec-connector")
                    .includeMetadataCustomHeaders(
                        ActionStartSiprecParams.IncludeMetadataCustomHeaders.TRUE
                    )
                    .secure(ActionStartSiprecParams.Secure.TRUE)
                    .sessionTimeoutSecs(900L)
                    .sipTransport(ActionStartSiprecParams.SipTransport.TCP)
                    .siprecTrack(ActionStartSiprecParams.SiprecTrack.BOTH_TRACKS)
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun startStreaming() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.calls().actions()

        val responseFuture =
            actionServiceAsync.startStreaming(
                ActionStartStreamingParams.builder()
                    .callControlId("call_control_id")
                    .clientState("aGF2ZSBhIG5pY2UgZGF5ID1d")
                    .commandId("891510ac-f3e4-11e8-af5b-de00688a4901")
                    .addCustomParameter(
                        ActionStartStreamingParams.CustomParameter.builder()
                            .name("param1")
                            .value("value1")
                            .build()
                    )
                    .addCustomParameter(
                        ActionStartStreamingParams.CustomParameter.builder()
                            .name("param2")
                            .value("value2")
                            .build()
                    )
                    .dialogflowConfig(
                        DialogflowConfig.builder()
                            .analyzeSentiment(false)
                            .partialAutomatedAgentReply(false)
                            .build()
                    )
                    .enableDialogflow(false)
                    .enableReconnect(true)
                    .streamAuthToken("your-auth-token")
                    .streamBidirectionalCodec(StreamBidirectionalCodec.G722)
                    .streamBidirectionalMode(StreamBidirectionalMode.RTP)
                    .streamBidirectionalSamplingRate(StreamBidirectionalSamplingRate.RATE_16000)
                    .streamBidirectionalTargetLegs(StreamBidirectionalTargetLegs.BOTH)
                    .streamCodec(StreamCodec.PCMA)
                    .streamTrack(ActionStartStreamingParams.StreamTrack.BOTH_TRACKS)
                    .streamUrl("wss://www.example.com/websocket")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun startTranscription() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.calls().actions()

        val responseFuture =
            actionServiceAsync.startTranscription(
                ActionStartTranscriptionParams.builder()
                    .callControlId("call_control_id")
                    .transcriptionStartRequest(
                        TranscriptionStartRequest.builder()
                            .clientState("aGF2ZSBhIG5pY2UgZGF5ID1d")
                            .commandId("891510ac-f3e4-11e8-af5b-de00688a4901")
                            .transcriptionEngine(
                                TranscriptionStartRequest.TranscriptionEngine.GOOGLE
                            )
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
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun stopAiAssistant() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.calls().actions()

        val responseFuture =
            actionServiceAsync.stopAiAssistant(
                ActionStopAiAssistantParams.builder()
                    .callControlId("call_control_id")
                    .clientState("aGF2ZSBhIG5pY2UgZGF5ID1d")
                    .commandId("891510ac-f3e4-11e8-af5b-de00688a4901")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun stopConversationRelay() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.calls().actions()

        val responseFuture =
            actionServiceAsync.stopConversationRelay(
                ActionStopConversationRelayParams.builder()
                    .callControlId("call_control_id")
                    .clientState("aGF2ZSBhIG5pY2UgZGF5ID1d")
                    .commandId("891510ac-f3e4-11e8-af5b-de00688a4901")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun stopForking() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.calls().actions()

        val responseFuture =
            actionServiceAsync.stopForking(
                ActionStopForkingParams.builder()
                    .callControlId("call_control_id")
                    .clientState("aGF2ZSBhIG5pY2UgZGF5ID1d")
                    .commandId("891510ac-f3e4-11e8-af5b-de00688a4901")
                    .streamType(ActionStopForkingParams.StreamType.DECRYPTED)
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun stopGather() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.calls().actions()

        val responseFuture =
            actionServiceAsync.stopGather(
                ActionStopGatherParams.builder()
                    .callControlId("call_control_id")
                    .clientState("aGF2ZSBhIG5pY2UgZGF5ID1d")
                    .commandId("891510ac-f3e4-11e8-af5b-de00688a4901")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun stopNoiseSuppression() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.calls().actions()

        val responseFuture =
            actionServiceAsync.stopNoiseSuppression(
                ActionStopNoiseSuppressionParams.builder()
                    .callControlId("call_control_id")
                    .clientState("aGF2ZSBhIG5pY2UgZGF5ID1d")
                    .commandId("891510ac-f3e4-11e8-af5b-de00688a4901")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun stopPlayback() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.calls().actions()

        val responseFuture =
            actionServiceAsync.stopPlayback(
                ActionStopPlaybackParams.builder()
                    .callControlId("call_control_id")
                    .clientState("aGF2ZSBhIG5pY2UgZGF5ID1d")
                    .commandId("891510ac-f3e4-11e8-af5b-de00688a4901")
                    .overlay(false)
                    .stop("all")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun stopRecording() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.calls().actions()

        val responseFuture =
            actionServiceAsync.stopRecording(
                ActionStopRecordingParams.builder()
                    .callControlId("call_control_id")
                    .stopRecordingRequest(
                        StopRecordingRequest.builder()
                            .clientState("aGF2ZSBhIG5pY2UgZGF5ID1d")
                            .commandId("891510ac-f3e4-11e8-af5b-de00688a4901")
                            .recordingId("6e00ab49-9487-4364-8ad6-23965965afb2")
                            .build()
                    )
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun stopSiprec() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.calls().actions()

        val responseFuture =
            actionServiceAsync.stopSiprec(
                ActionStopSiprecParams.builder()
                    .callControlId("call_control_id")
                    .clientState("aGF2ZSBhIG5pY2UgZGF5ID1d")
                    .commandId("891510ac-f3e4-11e8-af5b-de00688a4901")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun stopStreaming() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.calls().actions()

        val responseFuture =
            actionServiceAsync.stopStreaming(
                ActionStopStreamingParams.builder()
                    .callControlId("call_control_id")
                    .clientState("aGF2ZSBhIG5pY2UgZGF5ID1d")
                    .commandId("891510ac-f3e4-11e8-af5b-de00688a4901")
                    .streamId("1edb94f9-7ef0-4150-b502-e0ebadfd9491")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun stopTranscription() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.calls().actions()

        val responseFuture =
            actionServiceAsync.stopTranscription(
                ActionStopTranscriptionParams.builder()
                    .callControlId("call_control_id")
                    .clientState("aGF2ZSBhIG5pY2UgZGF5ID1d")
                    .commandId("891510ac-f3e4-11e8-af5b-de00688a4901")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun switchSupervisorRole() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.calls().actions()

        val responseFuture =
            actionServiceAsync.switchSupervisorRole(
                ActionSwitchSupervisorRoleParams.builder()
                    .callControlId("call_control_id")
                    .role(ActionSwitchSupervisorRoleParams.Role.BARGE)
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun transfer() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.calls().actions()

        val responseFuture =
            actionServiceAsync.transfer(
                ActionTransferParams.builder()
                    .callControlId("call_control_id")
                    .to("+18005550100 or sip:username@sip.telnyx.com;secure=srtp")
                    .answeringMachineDetection(
                        ActionTransferParams.AnsweringMachineDetection.DETECT
                    )
                    .answeringMachineDetectionConfig(
                        ActionTransferParams.AnsweringMachineDetectionConfig.builder()
                            .afterGreetingSilenceMillis(1000)
                            .beepDetectionProfile(
                                ActionTransferParams.AnsweringMachineDetectionConfig
                                    .BeepDetectionProfile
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
                    .audioUrl("http://www.example.com/sounds/greeting.wav")
                    .clientState("aGF2ZSBhIG5pY2UgZGF5ID1d")
                    .commandId("891510ac-f3e4-11e8-af5b-de00688a4901")
                    .addCustomHeader(
                        CustomSipHeader.builder().name("head_1").value("val_1").build()
                    )
                    .addCustomHeader(
                        CustomSipHeader.builder().name("head_2").value("val_2").build()
                    )
                    .diversion("+18005550101")
                    .earlyMedia(true)
                    .from("+18005550101")
                    .fromDisplayName("Company Name")
                    .mediaEncryption(ActionTransferParams.MediaEncryption.SRTP)
                    .mediaName("my_media_uploaded_to_media_storage_api")
                    .muteDtmf(ActionTransferParams.MuteDtmf.OPPOSITE)
                    .parkAfterUnbridge(ActionTransferParams.ParkAfterUnbridge.SELF)
                    .preferredCodecs("G722,PCMU,PCMA,G729,OPUS,VP8,H264")
                    .privacy(ActionTransferParams.Privacy.ID)
                    .record(ActionTransferParams.Record.RECORD_FROM_ANSWER)
                    .recordChannels(ActionTransferParams.RecordChannels.SINGLE)
                    .recordCustomFileName("my_recording_file_name")
                    .recordFormat(ActionTransferParams.RecordFormat.WAV)
                    .recordMaxLength(1000)
                    .addRecordRedaction(ActionTransferParams.RecordRedaction.PCI)
                    .addRecordRedaction(ActionTransferParams.RecordRedaction.PII)
                    .recordTimeoutSecs(100)
                    .recordTrack(ActionTransferParams.RecordTrack.OUTBOUND)
                    .recordTrim(ActionTransferParams.RecordTrim.TRIM_SILENCE)
                    .sendDigitsOnAnswer("wwww200")
                    .sipAuthPassword("password")
                    .sipAuthUsername("username")
                    .addSipHeader(
                        SipHeader.builder().name(SipHeader.Name.USER_TO_USER).value("value").build()
                    )
                    .sipRegion(ActionTransferParams.SipRegion.CANADA)
                    .sipTransportProtocol(ActionTransferParams.SipTransportProtocol.TLS)
                    .soundModifications(
                        SoundModifications.builder()
                            .octaves(0.1f)
                            .pitch(0.8f)
                            .semitone(-2.0f)
                            .track("both")
                            .build()
                    )
                    .targetLegClientState("aGF2ZSBhIG5pY2UgZGF5ID1d")
                    .timeLimitSecs(60)
                    .timeoutSecs(60)
                    .webhookRetriesPolicies(
                        ActionTransferParams.WebhookRetriesPolicies.builder()
                            .putAdditionalProperty(
                                "call.answered",
                                JsonValue.from(mapOf("retries_ms" to listOf(1000, 2000, 5000))),
                            )
                            .build()
                    )
                    .webhookUrl("https://www.example.com/server-b/")
                    .webhookUrlMethod(ActionTransferParams.WebhookUrlMethod.POST)
                    .webhookUrls(
                        ActionTransferParams.WebhookUrls.builder()
                            .putAdditionalProperty(
                                "call.answered",
                                JsonValue.from(listOf("https://www.example.com/webhooks/answered")),
                            )
                            .putAdditionalProperty(
                                "call.hangup",
                                JsonValue.from(listOf("https://www.example.com/webhooks/hangup")),
                            )
                            .build()
                    )
                    .webhookUrlsMethod(ActionTransferParams.WebhookUrlsMethod.POST)
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun updateClientState() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.calls().actions()

        val responseFuture =
            actionServiceAsync.updateClientState(
                ActionUpdateClientStateParams.builder()
                    .callControlId("call_control_id")
                    .clientState("aGF2ZSBhIG5pY2UgZGF5ID1d")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }
}
