// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.voicesamples

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class VoiceSampleDataTest {

    @Test
    fun create() {
        val voiceSampleData =
            VoiceSampleData.builder()
                .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .durationS(0.0)
                .language("language")
                .name("name")
                .recordType(VoiceSampleData.RecordType.VOICE_SAMPLE)
                .refText("ref_text")
                .size(0L)
                .source(VoiceSampleData.Source.UPLOAD)
                .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        assertThat(voiceSampleData.id()).contains("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(voiceSampleData.createdAt())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(voiceSampleData.durationS()).contains(0.0)
        assertThat(voiceSampleData.language()).contains("language")
        assertThat(voiceSampleData.name()).contains("name")
        assertThat(voiceSampleData.recordType()).contains(VoiceSampleData.RecordType.VOICE_SAMPLE)
        assertThat(voiceSampleData.refText()).contains("ref_text")
        assertThat(voiceSampleData.size()).contains(0L)
        assertThat(voiceSampleData.source()).contains(VoiceSampleData.Source.UPLOAD)
        assertThat(voiceSampleData.updatedAt())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val voiceSampleData =
            VoiceSampleData.builder()
                .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .durationS(0.0)
                .language("language")
                .name("name")
                .recordType(VoiceSampleData.RecordType.VOICE_SAMPLE)
                .refText("ref_text")
                .size(0L)
                .source(VoiceSampleData.Source.UPLOAD)
                .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val roundtrippedVoiceSampleData =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(voiceSampleData),
                jacksonTypeRef<VoiceSampleData>(),
            )

        assertThat(roundtrippedVoiceSampleData).isEqualTo(voiceSampleData)
    }
}
