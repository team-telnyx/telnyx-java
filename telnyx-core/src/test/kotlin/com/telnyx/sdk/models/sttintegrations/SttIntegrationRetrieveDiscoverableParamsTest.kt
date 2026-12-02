// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.sttintegrations

import com.telnyx.sdk.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SttIntegrationRetrieveDiscoverableParamsTest {

    @Test
    fun create() {
        SttIntegrationRetrieveDiscoverableParams.builder()
            .page(
                SttIntegrationRetrieveDiscoverableParams.Page.builder().number(1L).size(20L).build()
            )
            .status(CommunitySttEngineStatus.DRAFT)
            .visibility(CommunitySttEngineVisibility.PRIVATE)
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            SttIntegrationRetrieveDiscoverableParams.builder()
                .page(
                    SttIntegrationRetrieveDiscoverableParams.Page.builder()
                        .number(1L)
                        .size(20L)
                        .build()
                )
                .status(CommunitySttEngineStatus.DRAFT)
                .visibility(CommunitySttEngineVisibility.PRIVATE)
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("page[number]", "1")
                    .put("page[size]", "20")
                    .put("status", "draft")
                    .put("visibility", "private")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = SttIntegrationRetrieveDiscoverableParams.builder().build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
