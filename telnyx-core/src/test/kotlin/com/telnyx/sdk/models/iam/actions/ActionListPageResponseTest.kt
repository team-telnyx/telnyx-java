// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.actions

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ActionListPageResponseTest {

    @Test
    fun create() {
        val actionListPageResponse =
            ActionListPageResponse.builder()
                .addData(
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
                .meta(
                    IamPaginationMeta.builder()
                        .pageNumber(0L)
                        .pageSize(0L)
                        .totalPages(0L)
                        .totalResults(0L)
                        .build()
                )
                .build()

        assertThat(actionListPageResponse.data())
            .containsExactly(
                IamAction.builder()
                    .id("id")
                    .description("description")
                    .addEndpoint(IamAction.Endpoint.builder().method("method").path("path").build())
                    .productId("product_id")
                    .recordType(IamAction.RecordType.ACTION)
                    .build()
            )
        assertThat(actionListPageResponse.meta())
            .isEqualTo(
                IamPaginationMeta.builder()
                    .pageNumber(0L)
                    .pageSize(0L)
                    .totalPages(0L)
                    .totalResults(0L)
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val actionListPageResponse =
            ActionListPageResponse.builder()
                .addData(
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
                .meta(
                    IamPaginationMeta.builder()
                        .pageNumber(0L)
                        .pageSize(0L)
                        .totalPages(0L)
                        .totalResults(0L)
                        .build()
                )
                .build()

        val roundtrippedActionListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(actionListPageResponse),
                jacksonTypeRef<ActionListPageResponse>(),
            )

        assertThat(roundtrippedActionListPageResponse).isEqualTo(actionListPageResponse)
    }
}
