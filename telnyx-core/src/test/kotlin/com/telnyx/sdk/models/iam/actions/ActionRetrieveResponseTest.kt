// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.actions

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ActionRetrieveResponseTest {

    @Test
    fun create() {
        val actionRetrieveResponse =
            ActionRetrieveResponse.builder()
                .data(
                    IamAction.builder()
                        .id("id")
                        .description("description")
                        .addEndpoint(
                            IamAction.Endpoint.builder().method("method").path("path").build()
                        )
                        .productId("product_id")
                        .recordType(IamAction.RecordType.ACTION)
                        .build()
                )
                .build()

        assertThat(actionRetrieveResponse.data())
            .isEqualTo(
                IamAction.builder()
                    .id("id")
                    .description("description")
                    .addEndpoint(IamAction.Endpoint.builder().method("method").path("path").build())
                    .productId("product_id")
                    .recordType(IamAction.RecordType.ACTION)
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val actionRetrieveResponse =
            ActionRetrieveResponse.builder()
                .data(
                    IamAction.builder()
                        .id("id")
                        .description("description")
                        .addEndpoint(
                            IamAction.Endpoint.builder().method("method").path("path").build()
                        )
                        .productId("product_id")
                        .recordType(IamAction.RecordType.ACTION)
                        .build()
                )
                .build()

        val roundtrippedActionRetrieveResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(actionRetrieveResponse),
                jacksonTypeRef<ActionRetrieveResponse>(),
            )

        assertThat(roundtrippedActionRetrieveResponse).isEqualTo(actionRetrieveResponse)
    }
}
