// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.voiceclones

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class VoiceCloneFromSampleParamsTest {

    @Test
    fun create() {
        VoiceCloneFromSampleParams.builder()
            .name("Narrator (Qwen3TTS)")
            .voiceSampleId("7a1c2e4b-5d6f-4a8b-9c0d-1e2f3a4b5c6d")
            .gender(VoiceCloneFromSampleParams.Gender.FEMALE)
            .label("label")
            .language("language")
            .modelId(VoiceCloneFromSampleParams.ModelId.QWEN3_TTS)
            .provider(VoiceCloneFromSampleParams.Provider.TELNYX)
            .refText("ref_text")
            .build()
    }

    @Test
    fun body() {
        val params =
            VoiceCloneFromSampleParams.builder()
                .name("Narrator (Qwen3TTS)")
                .voiceSampleId("7a1c2e4b-5d6f-4a8b-9c0d-1e2f3a4b5c6d")
                .gender(VoiceCloneFromSampleParams.Gender.FEMALE)
                .label("label")
                .language("language")
                .modelId(VoiceCloneFromSampleParams.ModelId.QWEN3_TTS)
                .provider(VoiceCloneFromSampleParams.Provider.TELNYX)
                .refText("ref_text")
                .build()

        val body = params._body()

        assertThat(body.name()).isEqualTo("Narrator (Qwen3TTS)")
        assertThat(body.voiceSampleId()).isEqualTo("7a1c2e4b-5d6f-4a8b-9c0d-1e2f3a4b5c6d")
        assertThat(body.gender()).contains(VoiceCloneFromSampleParams.Gender.FEMALE)
        assertThat(body.label()).contains("label")
        assertThat(body.language()).contains("language")
        assertThat(body.modelId()).contains(VoiceCloneFromSampleParams.ModelId.QWEN3_TTS)
        assertThat(body.provider()).contains(VoiceCloneFromSampleParams.Provider.TELNYX)
        assertThat(body.refText()).contains("ref_text")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            VoiceCloneFromSampleParams.builder()
                .name("Narrator (Qwen3TTS)")
                .voiceSampleId("7a1c2e4b-5d6f-4a8b-9c0d-1e2f3a4b5c6d")
                .build()

        val body = params._body()

        assertThat(body.name()).isEqualTo("Narrator (Qwen3TTS)")
        assertThat(body.voiceSampleId()).isEqualTo("7a1c2e4b-5d6f-4a8b-9c0d-1e2f3a4b5c6d")
    }
}
