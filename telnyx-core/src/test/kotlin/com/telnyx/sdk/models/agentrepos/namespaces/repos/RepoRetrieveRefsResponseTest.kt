// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentrepos.namespaces.repos

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.jsonMapper
import com.telnyx.sdk.models.ai.assistants.tests.testsuites.runs.Meta
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class RepoRetrieveRefsResponseTest {

    @Test
    fun create() {
        val repoRetrieveRefsResponse =
            RepoRetrieveRefsResponse.builder()
                .data(
                    JsonValue.from(
                        listOf(
                            mapOf(
                                "hash" to "hash",
                                "name" to "name",
                                "target" to "target",
                                "type" to "branch",
                            )
                        )
                    )
                )
                .meta(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
                .build()

        assertThat(repoRetrieveRefsResponse._data())
            .isEqualTo(
                JsonValue.from(
                    listOf(
                        mapOf(
                            "hash" to "hash",
                            "name" to "name",
                            "target" to "target",
                            "type" to "branch",
                        )
                    )
                )
            )
        assertThat(repoRetrieveRefsResponse.meta())
            .contains(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val repoRetrieveRefsResponse =
            RepoRetrieveRefsResponse.builder()
                .data(
                    JsonValue.from(
                        listOf(
                            mapOf(
                                "hash" to "hash",
                                "name" to "name",
                                "target" to "target",
                                "type" to "branch",
                            )
                        )
                    )
                )
                .meta(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
                .build()

        val roundtrippedRepoRetrieveRefsResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(repoRetrieveRefsResponse),
                jacksonTypeRef<RepoRetrieveRefsResponse>(),
            )

        assertThat(roundtrippedRepoRetrieveRefsResponse).isEqualTo(repoRetrieveRefsResponse)
    }
}
