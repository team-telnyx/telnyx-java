// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.calls.actions

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class DeepgramFluxMultiConfigTest {

    @Test
    fun create() {
        val deepgramFluxMultiConfig =
            DeepgramFluxMultiConfig.builder()
                .transcriptionEngine(DeepgramFluxMultiConfig.TranscriptionEngine.DEEPGRAM)
                .transcriptionModel(DeepgramFluxMultiConfig.TranscriptionModel.DEEPGRAM_FLUX_MULTI)
                .interimResults(true)
                .keyterms(listOf("Telnyx", "LiveKit", "VoIP"))
                .language(DeepgramFluxMultiConfig.Language.ES)
                .build()

        assertThat(deepgramFluxMultiConfig.transcriptionEngine())
            .isEqualTo(DeepgramFluxMultiConfig.TranscriptionEngine.DEEPGRAM)
        assertThat(deepgramFluxMultiConfig.transcriptionModel())
            .isEqualTo(DeepgramFluxMultiConfig.TranscriptionModel.DEEPGRAM_FLUX_MULTI)
        assertThat(deepgramFluxMultiConfig.interimResults()).contains(true)
        assertThat(deepgramFluxMultiConfig.keyterms().getOrNull())
            .containsExactly("Telnyx", "LiveKit", "VoIP")
        assertThat(deepgramFluxMultiConfig.language()).contains(DeepgramFluxMultiConfig.Language.ES)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val deepgramFluxMultiConfig =
            DeepgramFluxMultiConfig.builder()
                .transcriptionEngine(DeepgramFluxMultiConfig.TranscriptionEngine.DEEPGRAM)
                .transcriptionModel(DeepgramFluxMultiConfig.TranscriptionModel.DEEPGRAM_FLUX_MULTI)
                .interimResults(true)
                .keyterms(listOf("Telnyx", "LiveKit", "VoIP"))
                .language(DeepgramFluxMultiConfig.Language.ES)
                .build()

        val roundtrippedDeepgramFluxMultiConfig =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(deepgramFluxMultiConfig),
                jacksonTypeRef<DeepgramFluxMultiConfig>(),
            )

        assertThat(roundtrippedDeepgramFluxMultiConfig).isEqualTo(deepgramFluxMultiConfig)
    }
}
