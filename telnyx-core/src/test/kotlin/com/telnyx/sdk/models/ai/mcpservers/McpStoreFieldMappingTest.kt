// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.mcpservers

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class McpStoreFieldMappingTest {

    @Test
    fun create() {
        val mcpStoreFieldMapping =
            McpStoreFieldMapping.builder()
                .name("customer_email")
                .toolName("lookup_customer")
                .valuePath("customer.email")
                .build()

        assertThat(mcpStoreFieldMapping.name()).isEqualTo("customer_email")
        assertThat(mcpStoreFieldMapping.toolName()).isEqualTo("lookup_customer")
        assertThat(mcpStoreFieldMapping.valuePath()).isEqualTo("customer.email")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val mcpStoreFieldMapping =
            McpStoreFieldMapping.builder()
                .name("customer_email")
                .toolName("lookup_customer")
                .valuePath("customer.email")
                .build()

        val roundtrippedMcpStoreFieldMapping =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(mcpStoreFieldMapping),
                jacksonTypeRef<McpStoreFieldMapping>(),
            )

        assertThat(roundtrippedMcpStoreFieldMapping).isEqualTo(mcpStoreFieldMapping)
    }
}
