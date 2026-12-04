// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.usagereports

import com.telnyx.sdk.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UsageReportRetrieveSummaryParamsTest {

    @Test
    fun create() {
        UsageReportRetrieveSummaryParams.builder()
            .dateRange("date_range")
            .endDate("end_date")
            .startDate("start_date")
            .authorizationBearer("authorization_bearer")
            .build()
    }

    @Test
    fun headers() {
        val params =
            UsageReportRetrieveSummaryParams.builder()
                .dateRange("date_range")
                .endDate("end_date")
                .startDate("start_date")
                .authorizationBearer("authorization_bearer")
                .build()

        val headers = params._headers()

        assertThat(headers)
            .isEqualTo(
                com.telnyx.sdk.core.http.Headers.builder()
                    .put("authorization_bearer", "authorization_bearer")
                    .build()
            )
    }

    @Test
    fun headersWithoutOptionalFields() {
        val params = UsageReportRetrieveSummaryParams.builder().build()

        val headers = params._headers()

        assertThat(headers).isEqualTo(com.telnyx.sdk.core.http.Headers.builder().build())
    }

    @Test
    fun queryParams() {
        val params =
            UsageReportRetrieveSummaryParams.builder()
                .dateRange("date_range")
                .endDate("end_date")
                .startDate("start_date")
                .authorizationBearer("authorization_bearer")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("date_range", "date_range")
                    .put("end_date", "end_date")
                    .put("start_date", "start_date")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = UsageReportRetrieveSummaryParams.builder().build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
