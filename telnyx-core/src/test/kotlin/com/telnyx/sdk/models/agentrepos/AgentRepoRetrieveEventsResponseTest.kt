// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentrepos

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.jsonMapper
import com.telnyx.sdk.models.ai.assistants.tests.testsuites.runs.Meta
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AgentRepoRetrieveEventsResponseTest {

    @Test
    fun create() {
        val agentRepoRetrieveEventsResponse =
            AgentRepoRetrieveEventsResponse.builder()
                .data(
                    JsonValue.from(
                        listOf(
                            mapOf(
                                "id" to "id",
                                "namespace" to "namespace",
                                "occurred_at" to "2019-12-27T18:11:19.117Z",
                                "payload" to mapOf("foo" to "bar"),
                                "repo" to "repo",
                                "type" to "type",
                            )
                        )
                    )
                )
                .meta(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
                .build()

        assertThat(agentRepoRetrieveEventsResponse._data())
            .isEqualTo(
                JsonValue.from(
                    listOf(
                        mapOf(
                            "id" to "id",
                            "namespace" to "namespace",
                            "occurred_at" to "2019-12-27T18:11:19.117Z",
                            "payload" to mapOf("foo" to "bar"),
                            "repo" to "repo",
                            "type" to "type",
                        )
                    )
                )
            )
        assertThat(agentRepoRetrieveEventsResponse.meta())
            .contains(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val agentRepoRetrieveEventsResponse =
            AgentRepoRetrieveEventsResponse.builder()
                .data(
                    JsonValue.from(
                        listOf(
                            mapOf(
                                "id" to "id",
                                "namespace" to "namespace",
                                "occurred_at" to "2019-12-27T18:11:19.117Z",
                                "payload" to mapOf("foo" to "bar"),
                                "repo" to "repo",
                                "type" to "type",
                            )
                        )
                    )
                )
                .meta(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
                .build()

        val roundtrippedAgentRepoRetrieveEventsResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(agentRepoRetrieveEventsResponse),
                jacksonTypeRef<AgentRepoRetrieveEventsResponse>(),
            )

        assertThat(roundtrippedAgentRepoRetrieveEventsResponse)
            .isEqualTo(agentRepoRetrieveEventsResponse)
    }
}
