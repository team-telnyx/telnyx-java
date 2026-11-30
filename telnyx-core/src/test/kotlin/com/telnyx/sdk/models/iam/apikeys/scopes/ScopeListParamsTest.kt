// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.apikeys.scopes

import com.telnyx.sdk.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ScopeListParamsTest {

    @Test
    fun create() {
        ScopeListParams.builder()
            .id("KEY019A6C2E5B7D4F1A8C3E9B0D2F4A6C8E")
            .pageNumber(1L)
            .pageSize(1L)
            .build()
    }

    @Test
    fun pathParams() {
        val params = ScopeListParams.builder().id("KEY019A6C2E5B7D4F1A8C3E9B0D2F4A6C8E").build()

        assertThat(params._pathParam(0)).isEqualTo("KEY019A6C2E5B7D4F1A8C3E9B0D2F4A6C8E")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun queryParams() {
        val params =
            ScopeListParams.builder()
                .id("KEY019A6C2E5B7D4F1A8C3E9B0D2F4A6C8E")
                .pageNumber(1L)
                .pageSize(1L)
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder().put("page[number]", "1").put("page[size]", "1").build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = ScopeListParams.builder().id("KEY019A6C2E5B7D4F1A8C3E9B0D2F4A6C8E").build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
