// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.apikeys

import com.telnyx.sdk.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ApiKeyListParamsTest {

    @Test
    fun create() {
        ApiKeyListParams.builder()
            .addFilterStatus(ApiKeyListParams.FilterStatus.ACTIVE)
            .filterStatusNe(ApiKeyListParams.FilterStatusNe.ACTIVE)
            .filterUserId("filter[user_id]")
            .pageNumber(1L)
            .pageSize(1L)
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            ApiKeyListParams.builder()
                .addFilterStatus(ApiKeyListParams.FilterStatus.ACTIVE)
                .filterStatusNe(ApiKeyListParams.FilterStatusNe.ACTIVE)
                .filterUserId("filter[user_id]")
                .pageNumber(1L)
                .pageSize(1L)
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("filter[status]", listOf("active").joinToString(","))
                    .put("filter[status][ne]", "active")
                    .put("filter[user_id]", "filter[user_id]")
                    .put("page[number]", "1")
                    .put("page[size]", "1")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = ApiKeyListParams.builder().build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
