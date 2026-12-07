// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.legacy.reporting.batchdetailrecords.messaging

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import com.telnyx.sdk.models.legacy.reporting.batchdetailrecords.Filter
import java.time.OffsetDateTime
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class MessagingListPageResponseTest {

    @Test
    fun create() {
        val messagingListPageResponse =
            MessagingListPageResponse.builder()
                .addData(
                    MdrDetailReportResponse.builder()
                        .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .addConnection(0L)
                        .createdAt(OffsetDateTime.parse("2020-07-01T00:00:00-06:00"))
                        .addDirection(MdrDetailReportResponse.Direction.INBOUND)
                        .endDate(OffsetDateTime.parse("2020-07-01T00:00:00-06:00"))
                        .addFilter(
                            Filter.builder()
                                .billingGroup("adfaa016-f921-4b6c-97bb-e4c1dad231c5")
                                .cld("+13129457420")
                                .cldFilter(Filter.CldFilter.CONTAINS)
                                .cli("+13129457420")
                                .cliFilter(Filter.CliFilter.CONTAINS)
                                .filterType(Filter.FilterType.AND)
                                .tagsList("tag1")
                                .build()
                        )
                        .addProfile("3fa85f64-5717-4562-b3fc-2c963f66afa6")
                        .addProfile("7d4e3f8a-9b2c-4e1d-8f5a-1a2b3c4d5e6f")
                        .recordType("mdr_report")
                        .addRecordType(MdrDetailReportResponse.RecordType.INCOMPLETE)
                        .reportName("report_name_8hvb45Gu")
                        .reportUrl("http://portal.telnyx.com/downloads/report_name_8hvb45Gu.csv")
                        .startDate(OffsetDateTime.parse("2020-07-01T00:00:00-06:00"))
                        .status(MdrDetailReportResponse.Status.PENDING)
                        .updatedAt(OffsetDateTime.parse("2020-07-01T00:00:00-06:00"))
                        .build()
                )
                .meta(
                    BatchCsvPaginationMeta705dfa7312.builder()
                        .pageNumber(2)
                        .pageSize(25)
                        .totalPages(3)
                        .totalResults(55)
                        .build()
                )
                .build()

        assertThat(messagingListPageResponse.data().getOrNull())
            .containsExactly(
                MdrDetailReportResponse.builder()
                    .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .addConnection(0L)
                    .createdAt(OffsetDateTime.parse("2020-07-01T00:00:00-06:00"))
                    .addDirection(MdrDetailReportResponse.Direction.INBOUND)
                    .endDate(OffsetDateTime.parse("2020-07-01T00:00:00-06:00"))
                    .addFilter(
                        Filter.builder()
                            .billingGroup("adfaa016-f921-4b6c-97bb-e4c1dad231c5")
                            .cld("+13129457420")
                            .cldFilter(Filter.CldFilter.CONTAINS)
                            .cli("+13129457420")
                            .cliFilter(Filter.CliFilter.CONTAINS)
                            .filterType(Filter.FilterType.AND)
                            .tagsList("tag1")
                            .build()
                    )
                    .addProfile("3fa85f64-5717-4562-b3fc-2c963f66afa6")
                    .addProfile("7d4e3f8a-9b2c-4e1d-8f5a-1a2b3c4d5e6f")
                    .recordType("mdr_report")
                    .addRecordType(MdrDetailReportResponse.RecordType.INCOMPLETE)
                    .reportName("report_name_8hvb45Gu")
                    .reportUrl("http://portal.telnyx.com/downloads/report_name_8hvb45Gu.csv")
                    .startDate(OffsetDateTime.parse("2020-07-01T00:00:00-06:00"))
                    .status(MdrDetailReportResponse.Status.PENDING)
                    .updatedAt(OffsetDateTime.parse("2020-07-01T00:00:00-06:00"))
                    .build()
            )
        assertThat(messagingListPageResponse.meta())
            .contains(
                BatchCsvPaginationMeta705dfa7312.builder()
                    .pageNumber(2)
                    .pageSize(25)
                    .totalPages(3)
                    .totalResults(55)
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val messagingListPageResponse =
            MessagingListPageResponse.builder()
                .addData(
                    MdrDetailReportResponse.builder()
                        .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .addConnection(0L)
                        .createdAt(OffsetDateTime.parse("2020-07-01T00:00:00-06:00"))
                        .addDirection(MdrDetailReportResponse.Direction.INBOUND)
                        .endDate(OffsetDateTime.parse("2020-07-01T00:00:00-06:00"))
                        .addFilter(
                            Filter.builder()
                                .billingGroup("adfaa016-f921-4b6c-97bb-e4c1dad231c5")
                                .cld("+13129457420")
                                .cldFilter(Filter.CldFilter.CONTAINS)
                                .cli("+13129457420")
                                .cliFilter(Filter.CliFilter.CONTAINS)
                                .filterType(Filter.FilterType.AND)
                                .tagsList("tag1")
                                .build()
                        )
                        .addProfile("3fa85f64-5717-4562-b3fc-2c963f66afa6")
                        .addProfile("7d4e3f8a-9b2c-4e1d-8f5a-1a2b3c4d5e6f")
                        .recordType("mdr_report")
                        .addRecordType(MdrDetailReportResponse.RecordType.INCOMPLETE)
                        .reportName("report_name_8hvb45Gu")
                        .reportUrl("http://portal.telnyx.com/downloads/report_name_8hvb45Gu.csv")
                        .startDate(OffsetDateTime.parse("2020-07-01T00:00:00-06:00"))
                        .status(MdrDetailReportResponse.Status.PENDING)
                        .updatedAt(OffsetDateTime.parse("2020-07-01T00:00:00-06:00"))
                        .build()
                )
                .meta(
                    BatchCsvPaginationMeta705dfa7312.builder()
                        .pageNumber(2)
                        .pageSize(25)
                        .totalPages(3)
                        .totalResults(55)
                        .build()
                )
                .build()

        val roundtrippedMessagingListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(messagingListPageResponse),
                jacksonTypeRef<MessagingListPageResponse>(),
            )

        assertThat(roundtrippedMessagingListPageResponse).isEqualTo(messagingListPageResponse)
    }
}
