// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentrepos.namespaces.tokens

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.jsonMapper
import com.telnyx.sdk.models.ai.assistants.tests.testsuites.runs.Meta
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TokenCreateResponseTest {

    @Test
    fun create() {
        val tokenCreateResponse =
            TokenCreateResponse.builder()
                .data(
                    JsonValue.from(
                        mapOf(
                            "id" to "id",
                            "expires_at" to "2019-12-27T18:11:19.117Z",
                            "plaintext" to "plaintext",
                            "scope" to "scope",
                        )
                    )
                )
                .meta(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
                .build()

        assertThat(tokenCreateResponse._data())
            .isEqualTo(
                JsonValue.from(
                    mapOf(
                        "id" to "id",
                        "expires_at" to "2019-12-27T18:11:19.117Z",
                        "plaintext" to "plaintext",
                        "scope" to "scope",
                    )
                )
            )
        assertThat(tokenCreateResponse.meta())
            .contains(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val tokenCreateResponse =
            TokenCreateResponse.builder()
                .data(
                    JsonValue.from(
                        mapOf(
                            "id" to "id",
                            "expires_at" to "2019-12-27T18:11:19.117Z",
                            "plaintext" to "plaintext",
                            "scope" to "scope",
                        )
                    )
                )
                .meta(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
                .build()

        val roundtrippedTokenCreateResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(tokenCreateResponse),
                jacksonTypeRef<TokenCreateResponse>(),
            )

        assertThat(roundtrippedTokenCreateResponse).isEqualTo(tokenCreateResponse)
    }
}
