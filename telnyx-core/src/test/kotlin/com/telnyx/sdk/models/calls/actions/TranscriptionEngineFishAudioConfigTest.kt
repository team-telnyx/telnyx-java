// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.calls.actions

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TranscriptionEngineFishAudioConfigTest {

    @Test
    fun create() {
        val transcriptionEngineFishAudioConfig =
            TranscriptionEngineFishAudioConfig.builder()
                .keyterms(listOf("Telnyx", "VoIP", "SIP"))
                .language("auto")
                .transcriptionEngine(
                    TranscriptionEngineFishAudioConfig.TranscriptionEngine.FISH_AUDIO
                )
                .transcriptionModel(
                    TranscriptionEngineFishAudioConfig.TranscriptionModel.FISH_TRANSCRIBE_STREAM_2
                )
                .build()

        assertThat(transcriptionEngineFishAudioConfig.keyterms().getOrNull())
            .containsExactly("Telnyx", "VoIP", "SIP")
        assertThat(transcriptionEngineFishAudioConfig.language()).contains("auto")
        assertThat(transcriptionEngineFishAudioConfig.transcriptionEngine())
            .contains(TranscriptionEngineFishAudioConfig.TranscriptionEngine.FISH_AUDIO)
        assertThat(transcriptionEngineFishAudioConfig.transcriptionModel())
            .contains(
                TranscriptionEngineFishAudioConfig.TranscriptionModel.FISH_TRANSCRIBE_STREAM_2
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val transcriptionEngineFishAudioConfig =
            TranscriptionEngineFishAudioConfig.builder()
                .keyterms(listOf("Telnyx", "VoIP", "SIP"))
                .language("auto")
                .transcriptionEngine(
                    TranscriptionEngineFishAudioConfig.TranscriptionEngine.FISH_AUDIO
                )
                .transcriptionModel(
                    TranscriptionEngineFishAudioConfig.TranscriptionModel.FISH_TRANSCRIBE_STREAM_2
                )
                .build()

        val roundtrippedTranscriptionEngineFishAudioConfig =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(transcriptionEngineFishAudioConfig),
                jacksonTypeRef<TranscriptionEngineFishAudioConfig>(),
            )

        assertThat(roundtrippedTranscriptionEngineFishAudioConfig)
            .isEqualTo(transcriptionEngineFishAudioConfig)
    }
}
