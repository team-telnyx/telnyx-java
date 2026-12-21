// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentrepos.namespaces.repos

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.jsonMapper
import com.telnyx.sdk.models.ai.assistants.tests.testsuites.runs.Meta
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class RepoRetrieveGet3ResponseTest {

    @Test
    fun create() {
        val repoRetrieveGet3Response =
            RepoRetrieveGet3Response.builder()
                .data(
                    JsonValue.from(
                        listOf(
                            mapOf(
                                "hash" to "hash",
                                "mode" to "mode",
                                "name" to "name",
                                "type" to "blob",
                            )
                        )
                    )
                )
                .meta(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
                .build()

        assertThat(repoRetrieveGet3Response._data())
            .isEqualTo(
                JsonValue.from(
                    listOf(
                        mapOf(
                            "hash" to "hash",
                            "mode" to "mode",
                            "name" to "name",
                            "type" to "blob",
                        )
                    )
                )
            )
        assertThat(repoRetrieveGet3Response.meta())
            .contains(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val repoRetrieveGet3Response =
            RepoRetrieveGet3Response.builder()
                .data(
                    JsonValue.from(
                        listOf(
                            mapOf(
                                "hash" to "hash",
                                "mode" to "mode",
                                "name" to "name",
                                "type" to "blob",
                            )
                        )
                    )
                )
                .meta(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
                .build()

        val roundtrippedRepoRetrieveGet3Response =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(repoRetrieveGet3Response),
                jacksonTypeRef<RepoRetrieveGet3Response>(),
            )

        assertThat(roundtrippedRepoRetrieveGet3Response).isEqualTo(repoRetrieveGet3Response)
    }
}
