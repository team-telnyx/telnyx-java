// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentrepos.usage

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.jsonMapper
import com.telnyx.sdk.models.ai.assistants.tests.testsuites.runs.Meta
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UsageRetrieveOperationsResponseTest {

    @Test
    fun create() {
        val usageRetrieveOperationsResponse =
            UsageRetrieveOperationsResponse.builder()
                .data(
                    JsonValue.from(
                        mapOf(
                            "from" to "2019-12-27T18:11:19.117Z",
                            "operations" to
                                mapOf(
                                    "token" to 0,
                                    "clone" to 0,
                                    "create" to 0,
                                    "delete" to 0,
                                    "fetch" to 0,
                                    "fork" to 0,
                                    "import" to 0,
                                    "push" to 0,
                                    "read" to 0,
                                ),
                            "to" to "2019-12-27T18:11:19.117Z",
                        )
                    )
                )
                .meta(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
                .build()

        assertThat(usageRetrieveOperationsResponse._data())
            .isEqualTo(
                JsonValue.from(
                    mapOf(
                        "from" to "2019-12-27T18:11:19.117Z",
                        "operations" to
                            mapOf(
                                "token" to 0,
                                "clone" to 0,
                                "create" to 0,
                                "delete" to 0,
                                "fetch" to 0,
                                "fork" to 0,
                                "import" to 0,
                                "push" to 0,
                                "read" to 0,
                            ),
                        "to" to "2019-12-27T18:11:19.117Z",
                    )
                )
            )
        assertThat(usageRetrieveOperationsResponse.meta())
            .contains(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val usageRetrieveOperationsResponse =
            UsageRetrieveOperationsResponse.builder()
                .data(
                    JsonValue.from(
                        mapOf(
                            "from" to "2019-12-27T18:11:19.117Z",
                            "operations" to
                                mapOf(
                                    "token" to 0,
                                    "clone" to 0,
                                    "create" to 0,
                                    "delete" to 0,
                                    "fetch" to 0,
                                    "fork" to 0,
                                    "import" to 0,
                                    "push" to 0,
                                    "read" to 0,
                                ),
                            "to" to "2019-12-27T18:11:19.117Z",
                        )
                    )
                )
                .meta(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
                .build()

        val roundtrippedUsageRetrieveOperationsResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(usageRetrieveOperationsResponse),
                jacksonTypeRef<UsageRetrieveOperationsResponse>(),
            )

        assertThat(roundtrippedUsageRetrieveOperationsResponse)
            .isEqualTo(usageRetrieveOperationsResponse)
    }
}
