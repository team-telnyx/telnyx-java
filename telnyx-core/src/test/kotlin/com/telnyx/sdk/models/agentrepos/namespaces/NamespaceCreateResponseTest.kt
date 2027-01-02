// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentrepos.namespaces

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.jsonMapper
import com.telnyx.sdk.models.ai.assistants.tests.testsuites.runs.Meta
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class NamespaceCreateResponseTest {

    @Test
    fun create() {
        val namespaceCreateResponse =
            NamespaceCreateResponse.builder()
                .data(
                    JsonValue.from(
                        mapOf(
                            "created_at" to "2019-12-27T18:11:19.117Z",
                            "name" to "name",
                            "region" to "region",
                            "storage" to "customer",
                        )
                    )
                )
                .meta(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
                .build()

        assertThat(namespaceCreateResponse._data())
            .isEqualTo(
                JsonValue.from(
                    mapOf(
                        "created_at" to "2019-12-27T18:11:19.117Z",
                        "name" to "name",
                        "region" to "region",
                        "storage" to "customer",
                    )
                )
            )
        assertThat(namespaceCreateResponse.meta())
            .contains(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val namespaceCreateResponse =
            NamespaceCreateResponse.builder()
                .data(
                    JsonValue.from(
                        mapOf(
                            "created_at" to "2019-12-27T18:11:19.117Z",
                            "name" to "name",
                            "region" to "region",
                            "storage" to "customer",
                        )
                    )
                )
                .meta(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
                .build()

        val roundtrippedNamespaceCreateResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(namespaceCreateResponse),
                jacksonTypeRef<NamespaceCreateResponse>(),
            )

        assertThat(roundtrippedNamespaceCreateResponse).isEqualTo(namespaceCreateResponse)
    }
}
