// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.services.async.reports.CdrUsageReportServiceAsync
import com.telnyx.sdk.services.async.reports.CdrUsageReportServiceAsyncImpl
import com.telnyx.sdk.services.async.reports.MdrUsageReportServiceAsync
import com.telnyx.sdk.services.async.reports.MdrUsageReportServiceAsyncImpl
import java.util.function.Consumer

class ReportServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    ReportServiceAsync {

    private val withRawResponse: ReportServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val cdrUsageReports: CdrUsageReportServiceAsync by lazy {
        CdrUsageReportServiceAsyncImpl(clientOptions)
    }

    private val mdrUsageReports: MdrUsageReportServiceAsync by lazy {
        MdrUsageReportServiceAsyncImpl(clientOptions)
    }

    override fun withRawResponse(): ReportServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): ReportServiceAsync =
        ReportServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    /** Voice usage reports */
    override fun cdrUsageReports(): CdrUsageReportServiceAsync = cdrUsageReports

    /** Messaging usage reports */
    override fun mdrUsageReports(): MdrUsageReportServiceAsync = mdrUsageReports

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        ReportServiceAsync.WithRawResponse {

        private val cdrUsageReports: CdrUsageReportServiceAsync.WithRawResponse by lazy {
            CdrUsageReportServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val mdrUsageReports: MdrUsageReportServiceAsync.WithRawResponse by lazy {
            MdrUsageReportServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ReportServiceAsync.WithRawResponse =
            ReportServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        /** Voice usage reports */
        override fun cdrUsageReports(): CdrUsageReportServiceAsync.WithRawResponse = cdrUsageReports

        /** Messaging usage reports */
        override fun mdrUsageReports(): MdrUsageReportServiceAsync.WithRawResponse = mdrUsageReports
    }
}
