// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.actions

import com.telnyx.sdk.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ActionListParamsTest {

    @Test
    fun create() {
        ActionListParams.builder()
            .filterPath("filter[path]")
            .filterPathContains("filter[path][contains]")
            .filterProductId("filter[product_id]")
            .filterSearch("filter[search]")
            .pageNumber(1L)
            .pageSize(1L)
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            ActionListParams.builder()
                .filterPath("filter[path]")
                .filterPathContains("filter[path][contains]")
                .filterProductId("filter[product_id]")
                .filterSearch("filter[search]")
                .pageNumber(1L)
                .pageSize(1L)
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("filter[path]", "filter[path]")
                    .put("filter[path][contains]", "filter[path][contains]")
                    .put("filter[product_id]", "filter[product_id]")
                    .put("filter[search]", "filter[search]")
                    .put("page[number]", "1")
                    .put("page[size]", "1")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = ActionListParams.builder().build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
