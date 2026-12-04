// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.usagereports

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UsageReportRetrieveSummaryResponseTest {

    @Test
    fun create() {
        val usageReportRetrieveSummaryResponse =
            UsageReportRetrieveSummaryResponse.builder()
                .addData(
                    UsageReportRetrieveSummaryResponse.Data.builder()
                        .addCost(
                            UsageReportRetrieveSummaryResponse.Data.Cost.builder()
                                .amount(12.345)
                                .currency("USD")
                                .build()
                        )
                        .product("messaging")
                        .recordCount(1520L)
                        .build()
                )
                .meta(
                    UsageReportRetrieveSummaryResponse.Meta.builder()
                        .endTime("2024-03-01T00:00:00.000Z")
                        .startTime("2024-02-01T00:00:00.000Z")
                        .build()
                )
                .build()

        assertThat(usageReportRetrieveSummaryResponse.data().getOrNull())
            .containsExactly(
                UsageReportRetrieveSummaryResponse.Data.builder()
                    .addCost(
                        UsageReportRetrieveSummaryResponse.Data.Cost.builder()
                            .amount(12.345)
                            .currency("USD")
                            .build()
                    )
                    .product("messaging")
                    .recordCount(1520L)
                    .build()
            )
        assertThat(usageReportRetrieveSummaryResponse.meta())
            .contains(
                UsageReportRetrieveSummaryResponse.Meta.builder()
                    .endTime("2024-03-01T00:00:00.000Z")
                    .startTime("2024-02-01T00:00:00.000Z")
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val usageReportRetrieveSummaryResponse =
            UsageReportRetrieveSummaryResponse.builder()
                .addData(
                    UsageReportRetrieveSummaryResponse.Data.builder()
                        .addCost(
                            UsageReportRetrieveSummaryResponse.Data.Cost.builder()
                                .amount(12.345)
                                .currency("USD")
                                .build()
                        )
                        .product("messaging")
                        .recordCount(1520L)
                        .build()
                )
                .meta(
                    UsageReportRetrieveSummaryResponse.Meta.builder()
                        .endTime("2024-03-01T00:00:00.000Z")
                        .startTime("2024-02-01T00:00:00.000Z")
                        .build()
                )
                .build()

        val roundtrippedUsageReportRetrieveSummaryResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(usageReportRetrieveSummaryResponse),
                jacksonTypeRef<UsageReportRetrieveSummaryResponse>(),
            )

        assertThat(roundtrippedUsageReportRetrieveSummaryResponse)
            .isEqualTo(usageReportRetrieveSummaryResponse)
    }
}
