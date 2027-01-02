// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.voicesamples

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class VoiceSampleResponseTest {

    @Test
    fun create() {
        val voiceSampleResponse =
            VoiceSampleResponse.builder()
                .data(
                    VoiceSampleData.builder()
                        .id("7a1c2e4b-5d6f-4a8b-9c0d-1e2f3a4b5c6d")
                        .createdAt(OffsetDateTime.parse("2024-01-01T00:00:00Z"))
                        .durationS(42.5)
                        .language("en")
                        .name("Narrator sample")
                        .recordType(VoiceSampleData.RecordType.VOICE_SAMPLE)
                        .refText(null)
                        .size(2040044L)
                        .source(VoiceSampleData.Source.UPLOAD)
                        .updatedAt(OffsetDateTime.parse("2024-01-01T00:00:00Z"))
                        .build()
                )
                .build()

        assertThat(voiceSampleResponse.data())
            .contains(
                VoiceSampleData.builder()
                    .id("7a1c2e4b-5d6f-4a8b-9c0d-1e2f3a4b5c6d")
                    .createdAt(OffsetDateTime.parse("2024-01-01T00:00:00Z"))
                    .durationS(42.5)
                    .language("en")
                    .name("Narrator sample")
                    .recordType(VoiceSampleData.RecordType.VOICE_SAMPLE)
                    .refText(null)
                    .size(2040044L)
                    .source(VoiceSampleData.Source.UPLOAD)
                    .updatedAt(OffsetDateTime.parse("2024-01-01T00:00:00Z"))
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val voiceSampleResponse =
            VoiceSampleResponse.builder()
                .data(
                    VoiceSampleData.builder()
                        .id("7a1c2e4b-5d6f-4a8b-9c0d-1e2f3a4b5c6d")
                        .createdAt(OffsetDateTime.parse("2024-01-01T00:00:00Z"))
                        .durationS(42.5)
                        .language("en")
                        .name("Narrator sample")
                        .recordType(VoiceSampleData.RecordType.VOICE_SAMPLE)
                        .refText(null)
                        .size(2040044L)
                        .source(VoiceSampleData.Source.UPLOAD)
                        .updatedAt(OffsetDateTime.parse("2024-01-01T00:00:00Z"))
                        .build()
                )
                .build()

        val roundtrippedVoiceSampleResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(voiceSampleResponse),
                jacksonTypeRef<VoiceSampleResponse>(),
            )

        assertThat(roundtrippedVoiceSampleResponse).isEqualTo(voiceSampleResponse)
    }
}
