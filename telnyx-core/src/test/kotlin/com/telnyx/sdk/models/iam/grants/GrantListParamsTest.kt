// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.grants

import com.telnyx.sdk.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class GrantListParamsTest {

    @Test
    fun create() {
        GrantListParams.builder()
            .filterPrincipalId("filter[principal_id]")
            .filterPrincipalType(GrantListParams.FilterPrincipalType.USER)
            .filterRoleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
            .pageNumber(1L)
            .pageSize(1L)
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            GrantListParams.builder()
                .filterPrincipalId("filter[principal_id]")
                .filterPrincipalType(GrantListParams.FilterPrincipalType.USER)
                .filterRoleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .pageNumber(1L)
                .pageSize(1L)
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("filter[principal_id]", "filter[principal_id]")
                    .put("filter[principal_type]", "user")
                    .put("filter[role_id]", "182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .put("page[number]", "1")
                    .put("page[size]", "1")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = GrantListParams.builder().build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
