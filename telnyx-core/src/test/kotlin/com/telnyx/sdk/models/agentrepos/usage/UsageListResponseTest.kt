// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentrepos.usage

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.jsonMapper
import com.telnyx.sdk.models.ai.assistants.tests.testsuites.runs.Meta
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UsageListResponseTest {

    @Test
    fun create() {
        val usageListResponse =
            UsageListResponse.builder()
                .data(
                    JsonValue.from(
                        mapOf("bytes" to 0, "namespaces" to 0, "object_files" to 0, "repos" to 0)
                    )
                )
                .meta(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
                .build()

        assertThat(usageListResponse._data())
            .isEqualTo(
                JsonValue.from(
                    mapOf("bytes" to 0, "namespaces" to 0, "object_files" to 0, "repos" to 0)
                )
            )
        assertThat(usageListResponse.meta())
            .contains(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val usageListResponse =
            UsageListResponse.builder()
                .data(
                    JsonValue.from(
                        mapOf("bytes" to 0, "namespaces" to 0, "object_files" to 0, "repos" to 0)
                    )
                )
                .meta(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
                .build()

        val roundtrippedUsageListResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(usageListResponse),
                jacksonTypeRef<UsageListResponse>(),
            )

        assertThat(roundtrippedUsageListResponse).isEqualTo(usageListResponse)
    }
}
