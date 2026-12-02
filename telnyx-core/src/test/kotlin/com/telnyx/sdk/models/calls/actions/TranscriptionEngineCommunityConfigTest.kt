// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.calls.actions

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TranscriptionEngineCommunityConfigTest {

    @Test
    fun create() {
        val transcriptionEngineCommunityConfig =
            TranscriptionEngineCommunityConfig.builder()
                .apiKeyRef("my-engine-key")
                .interimResults(true)
                .language("en")
                .transcriptionModel("large-v3")
                .build()

        assertThat(transcriptionEngineCommunityConfig.apiKeyRef()).isEqualTo("my-engine-key")
        assertThat(transcriptionEngineCommunityConfig.interimResults()).contains(true)
        assertThat(transcriptionEngineCommunityConfig.language()).contains("en")
        assertThat(transcriptionEngineCommunityConfig.transcriptionModel()).contains("large-v3")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val transcriptionEngineCommunityConfig =
            TranscriptionEngineCommunityConfig.builder()
                .apiKeyRef("my-engine-key")
                .interimResults(true)
                .language("en")
                .transcriptionModel("large-v3")
                .build()

        val roundtrippedTranscriptionEngineCommunityConfig =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(transcriptionEngineCommunityConfig),
                jacksonTypeRef<TranscriptionEngineCommunityConfig>(),
            )

        assertThat(roundtrippedTranscriptionEngineCommunityConfig)
            .isEqualTo(transcriptionEngineCommunityConfig)
    }
}
