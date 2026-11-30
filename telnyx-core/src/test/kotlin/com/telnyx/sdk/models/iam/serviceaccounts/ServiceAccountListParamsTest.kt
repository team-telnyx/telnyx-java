// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.serviceaccounts

import com.telnyx.sdk.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ServiceAccountListParamsTest {

    @Test
    fun create() {
        ServiceAccountListParams.builder()
            .filterNameContains("filter[name][contains]")
            .addFilterStatus(ServiceAccountListParams.FilterStatus.ACTIVE)
            .pageNumber(1L)
            .pageSize(1L)
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            ServiceAccountListParams.builder()
                .filterNameContains("filter[name][contains]")
                .addFilterStatus(ServiceAccountListParams.FilterStatus.ACTIVE)
                .pageNumber(1L)
                .pageSize(1L)
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("filter[name][contains]", "filter[name][contains]")
                    .put("filter[status]", listOf("active").joinToString(","))
                    .put("page[number]", "1")
                    .put("page[size]", "1")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = ServiceAccountListParams.builder().build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
