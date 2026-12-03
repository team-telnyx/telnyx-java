// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.calls.actions

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class DeepgramFluxConfigTest {

    @Test
    fun create() {
        val deepgramFluxConfig =
            DeepgramFluxConfig.builder()
                .transcriptionEngine(DeepgramFluxConfig.TranscriptionEngine.DEEPGRAM)
                .transcriptionModel(DeepgramFluxConfig.TranscriptionModel.DEEPGRAM_FLUX)
                .interimResults(true)
                .keyterms(listOf("Telnyx", "LiveKit", "VoIP"))
                .language(DeepgramFluxConfig.Language.EN)
                .build()

        assertThat(deepgramFluxConfig.transcriptionEngine())
            .isEqualTo(DeepgramFluxConfig.TranscriptionEngine.DEEPGRAM)
        assertThat(deepgramFluxConfig.transcriptionModel())
            .isEqualTo(DeepgramFluxConfig.TranscriptionModel.DEEPGRAM_FLUX)
        assertThat(deepgramFluxConfig.interimResults()).contains(true)
        assertThat(deepgramFluxConfig.keyterms().getOrNull())
            .containsExactly("Telnyx", "LiveKit", "VoIP")
        assertThat(deepgramFluxConfig.language()).contains(DeepgramFluxConfig.Language.EN)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val deepgramFluxConfig =
            DeepgramFluxConfig.builder()
                .transcriptionEngine(DeepgramFluxConfig.TranscriptionEngine.DEEPGRAM)
                .transcriptionModel(DeepgramFluxConfig.TranscriptionModel.DEEPGRAM_FLUX)
                .interimResults(true)
                .keyterms(listOf("Telnyx", "LiveKit", "VoIP"))
                .language(DeepgramFluxConfig.Language.EN)
                .build()

        val roundtrippedDeepgramFluxConfig =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(deepgramFluxConfig),
                jacksonTypeRef<DeepgramFluxConfig>(),
            )

        assertThat(roundtrippedDeepgramFluxConfig).isEqualTo(deepgramFluxConfig)
    }
}
