// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentrepos.namespaces.repos

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.jsonMapper
import com.telnyx.sdk.models.ai.assistants.tests.testsuites.runs.Meta
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class RepoRetrieveLogResponseTest {

    @Test
    fun create() {
        val repoRetrieveLogResponse =
            RepoRetrieveLogResponse.builder()
                .data(
                    JsonValue.from(
                        listOf(
                            mapOf(
                                "author_email" to "author_email",
                                "author_name" to "author_name",
                                "authored_at" to "2019-12-27T18:11:19.117Z",
                                "committed_at" to "2019-12-27T18:11:19.117Z",
                                "committer_email" to "committer_email",
                                "committer_name" to "committer_name",
                                "hash" to "hash",
                                "message" to "message",
                                "parents" to listOf("string"),
                            )
                        )
                    )
                )
                .meta(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
                .build()

        assertThat(repoRetrieveLogResponse._data())
            .isEqualTo(
                JsonValue.from(
                    listOf(
                        mapOf(
                            "author_email" to "author_email",
                            "author_name" to "author_name",
                            "authored_at" to "2019-12-27T18:11:19.117Z",
                            "committed_at" to "2019-12-27T18:11:19.117Z",
                            "committer_email" to "committer_email",
                            "committer_name" to "committer_name",
                            "hash" to "hash",
                            "message" to "message",
                            "parents" to listOf("string"),
                        )
                    )
                )
            )
        assertThat(repoRetrieveLogResponse.meta())
            .contains(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val repoRetrieveLogResponse =
            RepoRetrieveLogResponse.builder()
                .data(
                    JsonValue.from(
                        listOf(
                            mapOf(
                                "author_email" to "author_email",
                                "author_name" to "author_name",
                                "authored_at" to "2019-12-27T18:11:19.117Z",
                                "committed_at" to "2019-12-27T18:11:19.117Z",
                                "committer_email" to "committer_email",
                                "committer_name" to "committer_name",
                                "hash" to "hash",
                                "message" to "message",
                                "parents" to listOf("string"),
                            )
                        )
                    )
                )
                .meta(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
                .build()

        val roundtrippedRepoRetrieveLogResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(repoRetrieveLogResponse),
                jacksonTypeRef<RepoRetrieveLogResponse>(),
            )

        assertThat(roundtrippedRepoRetrieveLogResponse).isEqualTo(repoRetrieveLogResponse)
    }
}
