// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentrepos.namespaces.repos.branches

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.jsonMapper
import com.telnyx.sdk.models.ai.assistants.tests.testsuites.runs.Meta
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BranchCreateResponseTest {

    @Test
    fun create() {
        val branchCreateResponse =
            BranchCreateResponse.builder()
                .data(JsonValue.from(mapOf("hash" to "hash", "name" to "name")))
                .meta(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
                .build()

        assertThat(branchCreateResponse._data())
            .isEqualTo(JsonValue.from(mapOf("hash" to "hash", "name" to "name")))
        assertThat(branchCreateResponse.meta())
            .contains(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val branchCreateResponse =
            BranchCreateResponse.builder()
                .data(JsonValue.from(mapOf("hash" to "hash", "name" to "name")))
                .meta(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
                .build()

        val roundtrippedBranchCreateResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(branchCreateResponse),
                jacksonTypeRef<BranchCreateResponse>(),
            )

        assertThat(roundtrippedBranchCreateResponse).isEqualTo(branchCreateResponse)
    }
}
