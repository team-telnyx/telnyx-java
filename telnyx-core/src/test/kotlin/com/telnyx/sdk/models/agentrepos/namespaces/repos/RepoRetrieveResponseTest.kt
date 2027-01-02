// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentrepos.namespaces.repos

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.jsonMapper
import com.telnyx.sdk.models.ai.assistants.tests.testsuites.runs.Meta
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class RepoRetrieveResponseTest {

    @Test
    fun create() {
        val repoRetrieveResponse =
            RepoRetrieveResponse.builder()
                .data(
                    JsonValue.from(
                        mapOf(
                            "id" to "id",
                            "created_at" to "2019-12-27T18:11:19.117Z",
                            "default_branch" to "default_branch",
                            "description" to "description",
                            "last_push_at" to "2019-12-27T18:11:19.117Z",
                            "name" to "name",
                            "namespace" to "namespace",
                            "read_only" to true,
                            "remote" to "remote",
                            "source" to "source",
                            "status" to "status",
                            "updated_at" to "2019-12-27T18:11:19.117Z",
                        )
                    )
                )
                .meta(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
                .build()

        assertThat(repoRetrieveResponse._data())
            .isEqualTo(
                JsonValue.from(
                    mapOf(
                        "id" to "id",
                        "created_at" to "2019-12-27T18:11:19.117Z",
                        "default_branch" to "default_branch",
                        "description" to "description",
                        "last_push_at" to "2019-12-27T18:11:19.117Z",
                        "name" to "name",
                        "namespace" to "namespace",
                        "read_only" to true,
                        "remote" to "remote",
                        "source" to "source",
                        "status" to "status",
                        "updated_at" to "2019-12-27T18:11:19.117Z",
                    )
                )
            )
        assertThat(repoRetrieveResponse.meta())
            .contains(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val repoRetrieveResponse =
            RepoRetrieveResponse.builder()
                .data(
                    JsonValue.from(
                        mapOf(
                            "id" to "id",
                            "created_at" to "2019-12-27T18:11:19.117Z",
                            "default_branch" to "default_branch",
                            "description" to "description",
                            "last_push_at" to "2019-12-27T18:11:19.117Z",
                            "name" to "name",
                            "namespace" to "namespace",
                            "read_only" to true,
                            "remote" to "remote",
                            "source" to "source",
                            "status" to "status",
                            "updated_at" to "2019-12-27T18:11:19.117Z",
                        )
                    )
                )
                .meta(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
                .build()

        val roundtrippedRepoRetrieveResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(repoRetrieveResponse),
                jacksonTypeRef<RepoRetrieveResponse>(),
            )

        assertThat(roundtrippedRepoRetrieveResponse).isEqualTo(repoRetrieveResponse)
    }
}
