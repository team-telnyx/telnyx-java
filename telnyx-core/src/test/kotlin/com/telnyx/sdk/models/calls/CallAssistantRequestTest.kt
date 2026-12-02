// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.calls

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.jsonMapper
import com.telnyx.sdk.models.BookAppointmentTool
import com.telnyx.sdk.models.BookAppointmentToolParams
import com.telnyx.sdk.models.ai.assistants.VoiceSettings
import com.telnyx.sdk.models.calls.actions.TranscriptionConfig
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CallAssistantRequestTest {

    @Test
    fun create() {
        val callAssistantRequest =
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

        assertThat(callAssistantRequest.id()).isEqualTo("id")
        assertThat(callAssistantRequest.dynamicVariables())
            .contains(
                CallAssistantRequest.DynamicVariables.builder()
                    .putAdditionalProperty("customer_name", JsonValue.from("John"))
                    .putAdditionalProperty("account_id", JsonValue.from("ACC-12345"))
                    .build()
            )
        assertThat(callAssistantRequest.externalLlm())
            .contains(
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
        assertThat(callAssistantRequest.fallbackConfig())
            .contains(
                CallAssistantRequest.FallbackConfig.builder()
                    .externalLlm(
                        CallAssistantRequest.FallbackConfig.ExternalLlm.builder()
                            .authenticationMethod(
                                CallAssistantRequest.FallbackConfig.ExternalLlm.AuthenticationMethod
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
        assertThat(callAssistantRequest.greeting()).contains("greeting")
        assertThat(callAssistantRequest.instructions())
            .contains("You are a friendly voice assistant.")
        assertThat(callAssistantRequest.llmApiKeyRef()).contains("my_llm_api_key")
        assertThat(callAssistantRequest.mcpServers().getOrNull())
            .containsExactly(
                CallAssistantRequest.McpServer.builder()
                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                    .build()
            )
        assertThat(callAssistantRequest.model()).contains("gpt-4o")
        assertThat(callAssistantRequest.name()).contains("name")
        assertThat(callAssistantRequest.observabilitySettings())
            .contains(
                CallAssistantRequest.ObservabilitySettings.builder()
                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                    .build()
            )
        assertThat(callAssistantRequest.openaiApiKeyRef()).contains("my_openai_api_key")
        assertThat(callAssistantRequest.tools().getOrNull())
            .containsExactly(
                CallAssistantRequest.Tool.ofBookAppointment(
                    BookAppointmentTool.builder()
                        .bookAppointment(
                            BookAppointmentToolParams.builder()
                                .apiKeyRef("my_calcom_api_key")
                                .eventTypeId(0L)
                                .attendeeName("attendee_name")
                                .attendeeTimezone("attendee_timezone")
                                .build()
                        )
                        .type(BookAppointmentTool.Type.BOOK_APPOINTMENT)
                        .build()
                )
            )
        assertThat(callAssistantRequest.transcription())
            .contains(
                TranscriptionConfig.builder()
                    .apiKeyRef("api_key_ref")
                    .language("language")
                    .model(TranscriptionConfig.Model.DISTIL_WHISPER_DISTIL_LARGE_V2)
                    .build()
            )
        assertThat(callAssistantRequest.voiceSettings())
            .contains(
                VoiceSettings.builder()
                    .voice("voice")
                    .apiKeyRef("api_key_ref")
                    .backgroundAudio(
                        VoiceSettings.BackgroundAudio.PredefinedMedia.builder()
                            .value(
                                VoiceSettings.BackgroundAudio.PredefinedMedia.PredefinedMediaValue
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
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val callAssistantRequest =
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

        val roundtrippedCallAssistantRequest =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(callAssistantRequest),
                jacksonTypeRef<CallAssistantRequest>(),
            )

        assertThat(roundtrippedCallAssistantRequest).isEqualTo(callAssistantRequest)
    }
}
