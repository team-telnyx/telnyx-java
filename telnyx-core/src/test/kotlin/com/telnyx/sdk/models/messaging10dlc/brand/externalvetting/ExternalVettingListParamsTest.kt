// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.messaging10dlc.brand.externalvetting

import com.telnyx.sdk.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ExternalVettingListParamsTest {

    @Test
    fun create() {
        ExternalVettingListParams.builder()
            .brandId("brandId")
            .addVettingStatus(ExternalVettingListParams.VettingStatus.PENDING)
            .build()
    }

    @Test
    fun pathParams() {
        val params = ExternalVettingListParams.builder().brandId("brandId").build()

        assertThat(params._pathParam(0)).isEqualTo("brandId")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun queryParams() {
        val params =
            ExternalVettingListParams.builder()
                .brandId("brandId")
                .addVettingStatus(ExternalVettingListParams.VettingStatus.PENDING)
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("vettingStatus", listOf("PENDING").joinToString(","))
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = ExternalVettingListParams.builder().brandId("brandId").build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
