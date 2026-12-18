// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.voicesamples

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class VoiceSampleRetrieveReferenceResponseTest {

    @Test
    fun create() {
        val voiceSampleRetrieveReferenceResponse =
            VoiceSampleRetrieveReferenceResponse.builder()
                .data(
                    VoiceSampleRetrieveReferenceResponse.Data.builder()
                        .durationS(9.6)
                        .modelId("Qwen3TTS")
                        .provider("telnyx")
                        .recordType(
                            VoiceSampleRetrieveReferenceResponse.Data.RecordType
                                .VOICE_SAMPLE_REFERENCE
                        )
                        .refText("Thanks for calling. How can I help you today?")
                        .voiceSampleId("7a1c2e4b-5d6f-4a8b-9c0d-1e2f3a4b5c6d")
                        .build()
                )
                .build()

        assertThat(voiceSampleRetrieveReferenceResponse.data())
            .contains(
                VoiceSampleRetrieveReferenceResponse.Data.builder()
                    .durationS(9.6)
                    .modelId("Qwen3TTS")
                    .provider("telnyx")
                    .recordType(
                        VoiceSampleRetrieveReferenceResponse.Data.RecordType.VOICE_SAMPLE_REFERENCE
                    )
                    .refText("Thanks for calling. How can I help you today?")
                    .voiceSampleId("7a1c2e4b-5d6f-4a8b-9c0d-1e2f3a4b5c6d")
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val voiceSampleRetrieveReferenceResponse =
            VoiceSampleRetrieveReferenceResponse.builder()
                .data(
                    VoiceSampleRetrieveReferenceResponse.Data.builder()
                        .durationS(9.6)
                        .modelId("Qwen3TTS")
                        .provider("telnyx")
                        .recordType(
                            VoiceSampleRetrieveReferenceResponse.Data.RecordType
                                .VOICE_SAMPLE_REFERENCE
                        )
                        .refText("Thanks for calling. How can I help you today?")
                        .voiceSampleId("7a1c2e4b-5d6f-4a8b-9c0d-1e2f3a4b5c6d")
                        .build()
                )
                .build()

        val roundtrippedVoiceSampleRetrieveReferenceResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(voiceSampleRetrieveReferenceResponse),
                jacksonTypeRef<VoiceSampleRetrieveReferenceResponse>(),
            )

        assertThat(roundtrippedVoiceSampleRetrieveReferenceResponse)
            .isEqualTo(voiceSampleRetrieveReferenceResponse)
    }
}
