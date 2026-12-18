// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentrepos.namespaces.tokens

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.jsonMapper
import com.telnyx.sdk.models.ai.assistants.tests.testsuites.runs.Meta
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TokenDeleteResponseTest {

    @Test
    fun create() {
        val tokenDeleteResponse =
            TokenDeleteResponse.builder()
                .data(JsonValue.from(mapOf("id" to "id")))
                .meta(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
                .build()

        assertThat(tokenDeleteResponse._data()).isEqualTo(JsonValue.from(mapOf("id" to "id")))
        assertThat(tokenDeleteResponse.meta())
            .contains(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val tokenDeleteResponse =
            TokenDeleteResponse.builder()
                .data(JsonValue.from(mapOf("id" to "id")))
                .meta(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
                .build()

        val roundtrippedTokenDeleteResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(tokenDeleteResponse),
                jacksonTypeRef<TokenDeleteResponse>(),
            )

        assertThat(roundtrippedTokenDeleteResponse).isEqualTo(tokenDeleteResponse)
    }
}
