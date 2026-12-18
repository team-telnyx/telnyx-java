// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentrepos.namespaces.repos

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.jsonMapper
import com.telnyx.sdk.models.ai.assistants.tests.testsuites.runs.Meta
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class RepoCompactResponseTest {

    @Test
    fun create() {
        val repoCompactResponse =
            RepoCompactResponse.builder()
                .data(
                    JsonValue.from(
                        mapOf(
                            "bytes_after" to 0,
                            "bytes_before" to 0,
                            "packs_after" to 0,
                            "packs_before" to 0,
                        )
                    )
                )
                .meta(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
                .build()

        assertThat(repoCompactResponse._data())
            .isEqualTo(
                JsonValue.from(
                    mapOf(
                        "bytes_after" to 0,
                        "bytes_before" to 0,
                        "packs_after" to 0,
                        "packs_before" to 0,
                    )
                )
            )
        assertThat(repoCompactResponse.meta())
            .contains(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val repoCompactResponse =
            RepoCompactResponse.builder()
                .data(
                    JsonValue.from(
                        mapOf(
                            "bytes_after" to 0,
                            "bytes_before" to 0,
                            "packs_after" to 0,
                            "packs_before" to 0,
                        )
                    )
                )
                .meta(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
                .build()

        val roundtrippedRepoCompactResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(repoCompactResponse),
                jacksonTypeRef<RepoCompactResponse>(),
            )

        assertThat(roundtrippedRepoCompactResponse).isEqualTo(repoCompactResponse)
    }
}
