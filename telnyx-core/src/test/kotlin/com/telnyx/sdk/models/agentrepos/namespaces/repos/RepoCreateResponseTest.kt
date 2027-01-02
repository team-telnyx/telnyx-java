// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentrepos.namespaces.repos

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.jsonMapper
import com.telnyx.sdk.models.ai.assistants.tests.testsuites.runs.Meta
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class RepoCreateResponseTest {

    @Test
    fun create() {
        val repoCreateResponse =
            RepoCreateResponse.builder()
                .data(
                    JsonValue.from(
                        mapOf(
                            "id" to "id",
                            "token" to "token",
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
                            "token_expires_at" to "2019-12-27T18:11:19.117Z",
                            "updated_at" to "2019-12-27T18:11:19.117Z",
                        )
                    )
                )
                .meta(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
                .build()

        assertThat(repoCreateResponse._data())
            .isEqualTo(
                JsonValue.from(
                    mapOf(
                        "id" to "id",
                        "token" to "token",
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
                        "token_expires_at" to "2019-12-27T18:11:19.117Z",
                        "updated_at" to "2019-12-27T18:11:19.117Z",
                    )
                )
            )
        assertThat(repoCreateResponse.meta())
            .contains(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val repoCreateResponse =
            RepoCreateResponse.builder()
                .data(
                    JsonValue.from(
                        mapOf(
                            "id" to "id",
                            "token" to "token",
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
                            "token_expires_at" to "2019-12-27T18:11:19.117Z",
                            "updated_at" to "2019-12-27T18:11:19.117Z",
                        )
                    )
                )
                .meta(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
                .build()

        val roundtrippedRepoCreateResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(repoCreateResponse),
                jacksonTypeRef<RepoCreateResponse>(),
            )

        assertThat(roundtrippedRepoCreateResponse).isEqualTo(repoCreateResponse)
    }
}
