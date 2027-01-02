// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentrepos.namespaces

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.jsonMapper
import com.telnyx.sdk.models.ai.assistants.tests.testsuites.runs.Meta
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class NamespaceListResponseTest {

    @Test
    fun create() {
        val namespaceListResponse =
            NamespaceListResponse.builder()
                .data(
                    JsonValue.from(
                        listOf(
                            mapOf(
                                "created_at" to "2019-12-27T18:11:19.117Z",
                                "name" to "name",
                                "region" to "region",
                                "storage" to "customer",
                            )
                        )
                    )
                )
                .meta(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
                .build()

        assertThat(namespaceListResponse._data())
            .isEqualTo(
                JsonValue.from(
                    listOf(
                        mapOf(
                            "created_at" to "2019-12-27T18:11:19.117Z",
                            "name" to "name",
                            "region" to "region",
                            "storage" to "customer",
                        )
                    )
                )
            )
        assertThat(namespaceListResponse.meta())
            .contains(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val namespaceListResponse =
            NamespaceListResponse.builder()
                .data(
                    JsonValue.from(
                        listOf(
                            mapOf(
                                "created_at" to "2019-12-27T18:11:19.117Z",
                                "name" to "name",
                                "region" to "region",
                                "storage" to "customer",
                            )
                        )
                    )
                )
                .meta(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
                .build()

        val roundtrippedNamespaceListResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(namespaceListResponse),
                jacksonTypeRef<NamespaceListResponse>(),
            )

        assertThat(roundtrippedNamespaceListResponse).isEqualTo(namespaceListResponse)
    }
}
