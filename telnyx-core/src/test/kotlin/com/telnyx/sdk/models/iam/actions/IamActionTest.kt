// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.actions

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class IamActionTest {

    @Test
    fun create() {
        val iamAction =
            IamAction.builder()
                .id("id")
                .description("description")
                .addEndpoint(IamAction.Endpoint.builder().method("method").path("path").build())
                .productId("product_id")
                .recordType(IamAction.RecordType.ACTION)
                .build()

        assertThat(iamAction.id()).isEqualTo("id")
        assertThat(iamAction.description()).isEqualTo("description")
        assertThat(iamAction.endpoints())
            .containsExactly(IamAction.Endpoint.builder().method("method").path("path").build())
        assertThat(iamAction.productId()).contains("product_id")
        assertThat(iamAction.recordType()).isEqualTo(IamAction.RecordType.ACTION)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val iamAction =
            IamAction.builder()
                .id("id")
                .description("description")
                .addEndpoint(IamAction.Endpoint.builder().method("method").path("path").build())
                .productId("product_id")
                .recordType(IamAction.RecordType.ACTION)
                .build()

        val roundtrippedIamAction =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(iamAction),
                jacksonTypeRef<IamAction>(),
            )

        assertThat(roundtrippedIamAction).isEqualTo(iamAction)
    }
}
