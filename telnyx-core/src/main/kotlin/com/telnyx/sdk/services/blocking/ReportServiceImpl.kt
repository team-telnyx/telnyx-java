// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.services.blocking.reports.CdrUsageReportService
import com.telnyx.sdk.services.blocking.reports.CdrUsageReportServiceImpl
import com.telnyx.sdk.services.blocking.reports.MdrUsageReportService
import com.telnyx.sdk.services.blocking.reports.MdrUsageReportServiceImpl
import java.util.function.Consumer

class ReportServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    ReportService {

    private val withRawResponse: ReportService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val cdrUsageReports: CdrUsageReportService by lazy {
        CdrUsageReportServiceImpl(clientOptions)
    }

    private val mdrUsageReports: MdrUsageReportService by lazy {
        MdrUsageReportServiceImpl(clientOptions)
    }

    override fun withRawResponse(): ReportService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): ReportService =
        ReportServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    /** Voice usage reports */
    override fun cdrUsageReports(): CdrUsageReportService = cdrUsageReports

    /** Messaging usage reports */
    override fun mdrUsageReports(): MdrUsageReportService = mdrUsageReports

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        ReportService.WithRawResponse {

        private val cdrUsageReports: CdrUsageReportService.WithRawResponse by lazy {
            CdrUsageReportServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val mdrUsageReports: MdrUsageReportService.WithRawResponse by lazy {
            MdrUsageReportServiceImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ReportService.WithRawResponse =
            ReportServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        /** Voice usage reports */
        override fun cdrUsageReports(): CdrUsageReportService.WithRawResponse = cdrUsageReports

        /** Messaging usage reports */
        override fun mdrUsageReports(): MdrUsageReportService.WithRawResponse = mdrUsageReports
    }
}
