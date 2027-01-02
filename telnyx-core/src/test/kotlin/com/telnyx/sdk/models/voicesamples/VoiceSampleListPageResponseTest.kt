// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.voicesamples

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import com.telnyx.sdk.models.voiceclones.VoiceDesignsPaginationMeta
import java.time.OffsetDateTime
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class VoiceSampleListPageResponseTest {

    @Test
    fun create() {
        val voiceSampleListPageResponse =
            VoiceSampleListPageResponse.builder()
                .addData(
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
                .meta(
                    VoiceDesignsPaginationMeta.builder()
                        .pageNumber(1L)
                        .pageSize(20L)
                        .totalPages(1L)
                        .totalResults(1L)
                        .build()
                )
                .build()

        assertThat(voiceSampleListPageResponse.data().getOrNull())
            .containsExactly(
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
        assertThat(voiceSampleListPageResponse.meta())
            .contains(
                VoiceDesignsPaginationMeta.builder()
                    .pageNumber(1L)
                    .pageSize(20L)
                    .totalPages(1L)
                    .totalResults(1L)
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val voiceSampleListPageResponse =
            VoiceSampleListPageResponse.builder()
                .addData(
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
                .meta(
                    VoiceDesignsPaginationMeta.builder()
                        .pageNumber(1L)
                        .pageSize(20L)
                        .totalPages(1L)
                        .totalResults(1L)
                        .build()
                )
                .build()

        val roundtrippedVoiceSampleListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(voiceSampleListPageResponse),
                jacksonTypeRef<VoiceSampleListPageResponse>(),
            )

        assertThat(roundtrippedVoiceSampleListPageResponse).isEqualTo(voiceSampleListPageResponse)
    }
}
