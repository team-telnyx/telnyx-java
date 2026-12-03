// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.calls.actions

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class DeepgramNova2SpecialtyConfigTest {

    @Test
    fun create() {
        val deepgramNova2SpecialtyConfig =
            DeepgramNova2SpecialtyConfig.builder()
                .transcriptionEngine(DeepgramNova2SpecialtyConfig.TranscriptionEngine.DEEPGRAM)
                .transcriptionModel(
                    DeepgramNova2SpecialtyConfig.TranscriptionModel.DEEPGRAM_NOVA_2_MEDICAL
                )
                .hints(listOf("Telnyx", "LiveKit", "VoIP"))
                .interimResults(true)
                .keywordsBoosting(
                    DeepgramNova2SpecialtyConfig.KeywordsBoosting.builder()
                        .putAdditionalProperty("snuffleupagus", JsonValue.from(5))
                        .putAdditionalProperty("systrom", JsonValue.from(2))
                        .putAdditionalProperty("krieger", JsonValue.from(1))
                        .build()
                )
                .language(DeepgramEnglishTranscriptionLanguage.EN_US)
                .smartFormat(false)
                .utteranceEndMs(800L)
                .build()

        assertThat(deepgramNova2SpecialtyConfig.transcriptionEngine())
            .isEqualTo(DeepgramNova2SpecialtyConfig.TranscriptionEngine.DEEPGRAM)
        assertThat(deepgramNova2SpecialtyConfig.transcriptionModel())
            .isEqualTo(DeepgramNova2SpecialtyConfig.TranscriptionModel.DEEPGRAM_NOVA_2_MEDICAL)
        assertThat(deepgramNova2SpecialtyConfig.hints().getOrNull())
            .containsExactly("Telnyx", "LiveKit", "VoIP")
        assertThat(deepgramNova2SpecialtyConfig.interimResults()).contains(true)
        assertThat(deepgramNova2SpecialtyConfig.keywordsBoosting())
            .contains(
                DeepgramNova2SpecialtyConfig.KeywordsBoosting.builder()
                    .putAdditionalProperty("snuffleupagus", JsonValue.from(5))
                    .putAdditionalProperty("systrom", JsonValue.from(2))
                    .putAdditionalProperty("krieger", JsonValue.from(1))
                    .build()
            )
        assertThat(deepgramNova2SpecialtyConfig.language())
            .contains(DeepgramEnglishTranscriptionLanguage.EN_US)
        assertThat(deepgramNova2SpecialtyConfig.smartFormat()).contains(false)
        assertThat(deepgramNova2SpecialtyConfig.utteranceEndMs()).contains(800L)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val deepgramNova2SpecialtyConfig =
            DeepgramNova2SpecialtyConfig.builder()
                .transcriptionEngine(DeepgramNova2SpecialtyConfig.TranscriptionEngine.DEEPGRAM)
                .transcriptionModel(
                    DeepgramNova2SpecialtyConfig.TranscriptionModel.DEEPGRAM_NOVA_2_MEDICAL
                )
                .hints(listOf("Telnyx", "LiveKit", "VoIP"))
                .interimResults(true)
                .keywordsBoosting(
                    DeepgramNova2SpecialtyConfig.KeywordsBoosting.builder()
                        .putAdditionalProperty("snuffleupagus", JsonValue.from(5))
                        .putAdditionalProperty("systrom", JsonValue.from(2))
                        .putAdditionalProperty("krieger", JsonValue.from(1))
                        .build()
                )
                .language(DeepgramEnglishTranscriptionLanguage.EN_US)
                .smartFormat(false)
                .utteranceEndMs(800L)
                .build()

        val roundtrippedDeepgramNova2SpecialtyConfig =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(deepgramNova2SpecialtyConfig),
                jacksonTypeRef<DeepgramNova2SpecialtyConfig>(),
            )

        assertThat(roundtrippedDeepgramNova2SpecialtyConfig).isEqualTo(deepgramNova2SpecialtyConfig)
    }
}
