// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentrepos.namespaces.repos

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.jsonMapper
import com.telnyx.sdk.models.ai.assistants.tests.testsuites.runs.Meta
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class RepoRetrieveGetResponseTest {

    @Test
    fun create() {
        val repoRetrieveGetResponse =
            RepoRetrieveGetResponse.builder()
                .data(
                    JsonValue.from(
                        mapOf(
                            "author" to
                                mapOf(
                                    "date" to "2019-12-27T18:11:19.117Z",
                                    "email" to "email",
                                    "name" to "name",
                                ),
                            "committer" to
                                mapOf(
                                    "date" to "2019-12-27T18:11:19.117Z",
                                    "email" to "email",
                                    "name" to "name",
                                ),
                            "hash" to "hash",
                            "message" to "message",
                            "parents" to listOf("string"),
                            "tree" to "tree",
                        )
                    )
                )
                .meta(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
                .build()

        assertThat(repoRetrieveGetResponse._data())
            .isEqualTo(
                JsonValue.from(
                    mapOf(
                        "author" to
                            mapOf(
                                "date" to "2019-12-27T18:11:19.117Z",
                                "email" to "email",
                                "name" to "name",
                            ),
                        "committer" to
                            mapOf(
                                "date" to "2019-12-27T18:11:19.117Z",
                                "email" to "email",
                                "name" to "name",
                            ),
                        "hash" to "hash",
                        "message" to "message",
                        "parents" to listOf("string"),
                        "tree" to "tree",
                    )
                )
            )
        assertThat(repoRetrieveGetResponse.meta())
            .contains(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val repoRetrieveGetResponse =
            RepoRetrieveGetResponse.builder()
                .data(
                    JsonValue.from(
                        mapOf(
                            "author" to
                                mapOf(
                                    "date" to "2019-12-27T18:11:19.117Z",
                                    "email" to "email",
                                    "name" to "name",
                                ),
                            "committer" to
                                mapOf(
                                    "date" to "2019-12-27T18:11:19.117Z",
                                    "email" to "email",
                                    "name" to "name",
                                ),
                            "hash" to "hash",
                            "message" to "message",
                            "parents" to listOf("string"),
                            "tree" to "tree",
                        )
                    )
                )
                .meta(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
                .build()

        val roundtrippedRepoRetrieveGetResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(repoRetrieveGetResponse),
                jacksonTypeRef<RepoRetrieveGetResponse>(),
            )

        assertThat(roundtrippedRepoRetrieveGetResponse).isEqualTo(repoRetrieveGetResponse)
    }
}
