// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentgateways.cacertificates

import com.telnyx.sdk.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CaCertificateListParamsTest {

    @Test
    fun create() {
        CaCertificateListParams.builder()
            .instanceId("4c11a359-ce65-4daf-b754-af9e2f321c20")
            .pageNumber(1L)
            .pageSize(1L)
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            CaCertificateListParams.builder()
                .instanceId("4c11a359-ce65-4daf-b754-af9e2f321c20")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("4c11a359-ce65-4daf-b754-af9e2f321c20")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun queryParams() {
        val params =
            CaCertificateListParams.builder()
                .instanceId("4c11a359-ce65-4daf-b754-af9e2f321c20")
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
        val params =
            CaCertificateListParams.builder()
                .instanceId("4c11a359-ce65-4daf-b754-af9e2f321c20")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
