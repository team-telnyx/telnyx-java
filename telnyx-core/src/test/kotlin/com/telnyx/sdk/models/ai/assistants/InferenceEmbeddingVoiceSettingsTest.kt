// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.assistants

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class InferenceEmbeddingVoiceSettingsTest {

    @Test
    fun create() {
        val inferenceEmbeddingVoiceSettings =
            InferenceEmbeddingVoiceSettings.builder()
                .voice("voice")
                .apiKeyRef("api_key_ref")
                .backgroundAudio(
                    InferenceEmbeddingVoiceSettings.BackgroundAudio.PredefinedMedia.builder()
                        .type(
                            InferenceEmbeddingVoiceSettings.BackgroundAudio.PredefinedMedia.Type
                                .PREDEFINED_MEDIA
                        )
                        .value(
                            InferenceEmbeddingVoiceSettings.BackgroundAudio.PredefinedMedia
                                .PredefinedMediaValue
                                .SILENCE
                        )
                        .volume(0.1)
                        .build()
                )
                .expressiveMode(true)
                .language("language")
                .languageBoost(InferenceEmbeddingVoiceSettings.LanguageBoost.AUTO)
                .addLanguageVoice(
                    InferenceEmbeddingVoiceSettings.LanguageVoice.builder()
                        .language("se")
                        .voice("voice")
                        .apiKeyRef("api_key_ref")
                        .expressiveMode(true)
                        .languageBoost(
                            InferenceEmbeddingVoiceSettings.LanguageVoice.LanguageBoost.AUTO
                        )
                        .region(InferenceEmbeddingVoiceSettings.LanguageVoice.Region.GLOBAL)
                        .repetitionPenalty(1.0)
                        .similarityBoost(0.0)
                        .style(0.0)
                        .temperature(0.0)
                        .topP(1.0)
                        .useSpeakerBoost(true)
                        .voiceSpeed(1.0)
                        .build()
                )
                .similarityBoost(0.0)
                .style(0.0)
                .temperature(0.0)
                .toolCallAudio(
                    InferenceEmbeddingVoiceSettings.ToolCallAudio.PredefinedMedia.builder()
                        .type(
                            InferenceEmbeddingVoiceSettings.ToolCallAudio.PredefinedMedia.Type
                                .PREDEFINED_MEDIA
                        )
                        .value(
                            InferenceEmbeddingVoiceSettings.ToolCallAudio.PredefinedMedia
                                .ToolCallPredefinedMediaValue
                                .TYPING
                        )
                        .volume(0.5)
                        .build()
                )
                .useSpeakerBoost(true)
                .voiceSpeed(0.0)
                .build()

        assertThat(inferenceEmbeddingVoiceSettings.voice()).isEqualTo("voice")
        assertThat(inferenceEmbeddingVoiceSettings.apiKeyRef()).contains("api_key_ref")
        assertThat(inferenceEmbeddingVoiceSettings.backgroundAudio())
            .contains(
                InferenceEmbeddingVoiceSettings.BackgroundAudio.ofPredefinedMedia(
                    InferenceEmbeddingVoiceSettings.BackgroundAudio.PredefinedMedia.builder()
                        .type(
                            InferenceEmbeddingVoiceSettings.BackgroundAudio.PredefinedMedia.Type
                                .PREDEFINED_MEDIA
                        )
                        .value(
                            InferenceEmbeddingVoiceSettings.BackgroundAudio.PredefinedMedia
                                .PredefinedMediaValue
                                .SILENCE
                        )
                        .volume(0.1)
                        .build()
                )
            )
        assertThat(inferenceEmbeddingVoiceSettings.expressiveMode()).contains(true)
        assertThat(inferenceEmbeddingVoiceSettings.language()).contains("language")
        assertThat(inferenceEmbeddingVoiceSettings.languageBoost())
            .contains(InferenceEmbeddingVoiceSettings.LanguageBoost.AUTO)
        assertThat(inferenceEmbeddingVoiceSettings.languageVoices().getOrNull())
            .containsExactly(
                InferenceEmbeddingVoiceSettings.LanguageVoice.builder()
                    .language("se")
                    .voice("voice")
                    .apiKeyRef("api_key_ref")
                    .expressiveMode(true)
                    .languageBoost(InferenceEmbeddingVoiceSettings.LanguageVoice.LanguageBoost.AUTO)
                    .region(InferenceEmbeddingVoiceSettings.LanguageVoice.Region.GLOBAL)
                    .repetitionPenalty(1.0)
                    .similarityBoost(0.0)
                    .style(0.0)
                    .temperature(0.0)
                    .topP(1.0)
                    .useSpeakerBoost(true)
                    .voiceSpeed(1.0)
                    .build()
            )
        assertThat(inferenceEmbeddingVoiceSettings.similarityBoost()).contains(0.0)
        assertThat(inferenceEmbeddingVoiceSettings.style()).contains(0.0)
        assertThat(inferenceEmbeddingVoiceSettings.temperature()).contains(0.0)
        assertThat(inferenceEmbeddingVoiceSettings.toolCallAudio())
            .contains(
                InferenceEmbeddingVoiceSettings.ToolCallAudio.ofPredefinedMedia(
                    InferenceEmbeddingVoiceSettings.ToolCallAudio.PredefinedMedia.builder()
                        .type(
                            InferenceEmbeddingVoiceSettings.ToolCallAudio.PredefinedMedia.Type
                                .PREDEFINED_MEDIA
                        )
                        .value(
                            InferenceEmbeddingVoiceSettings.ToolCallAudio.PredefinedMedia
                                .ToolCallPredefinedMediaValue
                                .TYPING
                        )
                        .volume(0.5)
                        .build()
                )
            )
        assertThat(inferenceEmbeddingVoiceSettings.useSpeakerBoost()).contains(true)
        assertThat(inferenceEmbeddingVoiceSettings.voiceSpeed()).contains(0.0)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val inferenceEmbeddingVoiceSettings =
            InferenceEmbeddingVoiceSettings.builder()
                .voice("voice")
                .apiKeyRef("api_key_ref")
                .backgroundAudio(
                    InferenceEmbeddingVoiceSettings.BackgroundAudio.PredefinedMedia.builder()
                        .type(
                            InferenceEmbeddingVoiceSettings.BackgroundAudio.PredefinedMedia.Type
                                .PREDEFINED_MEDIA
                        )
                        .value(
                            InferenceEmbeddingVoiceSettings.BackgroundAudio.PredefinedMedia
                                .PredefinedMediaValue
                                .SILENCE
                        )
                        .volume(0.1)
                        .build()
                )
                .expressiveMode(true)
                .language("language")
                .languageBoost(InferenceEmbeddingVoiceSettings.LanguageBoost.AUTO)
                .addLanguageVoice(
                    InferenceEmbeddingVoiceSettings.LanguageVoice.builder()
                        .language("se")
                        .voice("voice")
                        .apiKeyRef("api_key_ref")
                        .expressiveMode(true)
                        .languageBoost(
                            InferenceEmbeddingVoiceSettings.LanguageVoice.LanguageBoost.AUTO
                        )
                        .region(InferenceEmbeddingVoiceSettings.LanguageVoice.Region.GLOBAL)
                        .repetitionPenalty(1.0)
                        .similarityBoost(0.0)
                        .style(0.0)
                        .temperature(0.0)
                        .topP(1.0)
                        .useSpeakerBoost(true)
                        .voiceSpeed(1.0)
                        .build()
                )
                .similarityBoost(0.0)
                .style(0.0)
                .temperature(0.0)
                .toolCallAudio(
                    InferenceEmbeddingVoiceSettings.ToolCallAudio.PredefinedMedia.builder()
                        .type(
                            InferenceEmbeddingVoiceSettings.ToolCallAudio.PredefinedMedia.Type
                                .PREDEFINED_MEDIA
                        )
                        .value(
                            InferenceEmbeddingVoiceSettings.ToolCallAudio.PredefinedMedia
                                .ToolCallPredefinedMediaValue
                                .TYPING
                        )
                        .volume(0.5)
                        .build()
                )
                .useSpeakerBoost(true)
                .voiceSpeed(0.0)
                .build()

        val roundtrippedInferenceEmbeddingVoiceSettings =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(inferenceEmbeddingVoiceSettings),
                jacksonTypeRef<InferenceEmbeddingVoiceSettings>(),
            )

        assertThat(roundtrippedInferenceEmbeddingVoiceSettings)
            .isEqualTo(inferenceEmbeddingVoiceSettings)
    }
}
