// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AiRetrieveSandboxAccessResponseTest {

    @Test
    fun create() {
        val aiRetrieveSandboxAccessResponse =
            AiRetrieveSandboxAccessResponse.builder()
                .data(AiRetrieveSandboxAccessResponse.Data.builder().whitelisted(true).build())
                .build()

        assertThat(aiRetrieveSandboxAccessResponse.data())
            .isEqualTo(AiRetrieveSandboxAccessResponse.Data.builder().whitelisted(true).build())
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val aiRetrieveSandboxAccessResponse =
            AiRetrieveSandboxAccessResponse.builder()
                .data(AiRetrieveSandboxAccessResponse.Data.builder().whitelisted(true).build())
                .build()

        val roundtrippedAiRetrieveSandboxAccessResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(aiRetrieveSandboxAccessResponse),
                jacksonTypeRef<AiRetrieveSandboxAccessResponse>(),
            )

        assertThat(roundtrippedAiRetrieveSandboxAccessResponse)
            .isEqualTo(aiRetrieveSandboxAccessResponse)
    }
}
