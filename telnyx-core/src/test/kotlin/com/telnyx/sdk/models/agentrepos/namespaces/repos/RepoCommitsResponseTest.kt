// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentrepos.namespaces.repos

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.jsonMapper
import com.telnyx.sdk.models.ai.assistants.tests.testsuites.runs.Meta
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class RepoCommitsResponseTest {

    @Test
    fun create() {
        val repoCommitsResponse =
            RepoCommitsResponse.builder()
                .data(
                    JsonValue.from(
                        mapOf("branch" to "branch", "hash" to "hash", "parent" to "parent")
                    )
                )
                .meta(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
                .build()

        assertThat(repoCommitsResponse._data())
            .isEqualTo(
                JsonValue.from(mapOf("branch" to "branch", "hash" to "hash", "parent" to "parent"))
            )
        assertThat(repoCommitsResponse.meta())
            .contains(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val repoCommitsResponse =
            RepoCommitsResponse.builder()
                .data(
                    JsonValue.from(
                        mapOf("branch" to "branch", "hash" to "hash", "parent" to "parent")
                    )
                )
                .meta(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
                .build()

        val roundtrippedRepoCommitsResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(repoCommitsResponse),
                jacksonTypeRef<RepoCommitsResponse>(),
            )

        assertThat(roundtrippedRepoCommitsResponse).isEqualTo(repoCommitsResponse)
    }
}
