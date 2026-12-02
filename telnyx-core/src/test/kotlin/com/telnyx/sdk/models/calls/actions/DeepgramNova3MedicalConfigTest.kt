// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.calls.actions

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class DeepgramNova3MedicalConfigTest {

    @Test
    fun create() {
        val deepgramNova3MedicalConfig =
            DeepgramNova3MedicalConfig.builder()
                .transcriptionEngine(DeepgramNova3MedicalConfig.TranscriptionEngine.DEEPGRAM)
                .transcriptionModel(
                    DeepgramNova3MedicalConfig.TranscriptionModel.DEEPGRAM_NOVA_3_MEDICAL
                )
                .interimResults(true)
                .keyterms(listOf("Telnyx", "LiveKit", "VoIP"))
                .keywordsBoosting(
                    DeepgramNova3MedicalConfig.KeywordsBoosting.builder()
                        .putAdditionalProperty("snuffleupagus", JsonValue.from(5))
                        .putAdditionalProperty("systrom", JsonValue.from(2))
                        .putAdditionalProperty("krieger", JsonValue.from(1))
                        .build()
                )
                .language(DeepgramEnglishTranscriptionLanguage.EN_US)
                .smartFormat(false)
                .utteranceEndMs(800L)
                .build()

        assertThat(deepgramNova3MedicalConfig.transcriptionEngine())
            .isEqualTo(DeepgramNova3MedicalConfig.TranscriptionEngine.DEEPGRAM)
        assertThat(deepgramNova3MedicalConfig.transcriptionModel())
            .isEqualTo(DeepgramNova3MedicalConfig.TranscriptionModel.DEEPGRAM_NOVA_3_MEDICAL)
        assertThat(deepgramNova3MedicalConfig.interimResults()).contains(true)
        assertThat(deepgramNova3MedicalConfig.keyterms().getOrNull())
            .containsExactly("Telnyx", "LiveKit", "VoIP")
        assertThat(deepgramNova3MedicalConfig.keywordsBoosting())
            .contains(
                DeepgramNova3MedicalConfig.KeywordsBoosting.builder()
                    .putAdditionalProperty("snuffleupagus", JsonValue.from(5))
                    .putAdditionalProperty("systrom", JsonValue.from(2))
                    .putAdditionalProperty("krieger", JsonValue.from(1))
                    .build()
            )
        assertThat(deepgramNova3MedicalConfig.language())
            .contains(DeepgramEnglishTranscriptionLanguage.EN_US)
        assertThat(deepgramNova3MedicalConfig.smartFormat()).contains(false)
        assertThat(deepgramNova3MedicalConfig.utteranceEndMs()).contains(800L)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val deepgramNova3MedicalConfig =
            DeepgramNova3MedicalConfig.builder()
                .transcriptionEngine(DeepgramNova3MedicalConfig.TranscriptionEngine.DEEPGRAM)
                .transcriptionModel(
                    DeepgramNova3MedicalConfig.TranscriptionModel.DEEPGRAM_NOVA_3_MEDICAL
                )
                .interimResults(true)
                .keyterms(listOf("Telnyx", "LiveKit", "VoIP"))
                .keywordsBoosting(
                    DeepgramNova3MedicalConfig.KeywordsBoosting.builder()
                        .putAdditionalProperty("snuffleupagus", JsonValue.from(5))
                        .putAdditionalProperty("systrom", JsonValue.from(2))
                        .putAdditionalProperty("krieger", JsonValue.from(1))
                        .build()
                )
                .language(DeepgramEnglishTranscriptionLanguage.EN_US)
                .smartFormat(false)
                .utteranceEndMs(800L)
                .build()

        val roundtrippedDeepgramNova3MedicalConfig =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(deepgramNova3MedicalConfig),
                jacksonTypeRef<DeepgramNova3MedicalConfig>(),
            )

        assertThat(roundtrippedDeepgramNova3MedicalConfig).isEqualTo(deepgramNova3MedicalConfig)
    }
}
