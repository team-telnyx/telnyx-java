// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentrepos.namespaces.repos

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.jsonMapper
import com.telnyx.sdk.models.ai.assistants.tests.testsuites.runs.Meta
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class RepoDeleteResponseTest {

    @Test
    fun create() {
        val repoDeleteResponse =
            RepoDeleteResponse.builder()
                .data(JsonValue.from(mapOf("id" to "id", "name" to "name")))
                .meta(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
                .build()

        assertThat(repoDeleteResponse._data())
            .isEqualTo(JsonValue.from(mapOf("id" to "id", "name" to "name")))
        assertThat(repoDeleteResponse.meta())
            .contains(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val repoDeleteResponse =
            RepoDeleteResponse.builder()
                .data(JsonValue.from(mapOf("id" to "id", "name" to "name")))
                .meta(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
                .build()

        val roundtrippedRepoDeleteResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(repoDeleteResponse),
                jacksonTypeRef<RepoDeleteResponse>(),
            )

        assertThat(roundtrippedRepoDeleteResponse).isEqualTo(repoDeleteResponse)
    }
}
