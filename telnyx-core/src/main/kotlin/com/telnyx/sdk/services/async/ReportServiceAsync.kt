// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.services.async.reports.CdrUsageReportServiceAsync
import com.telnyx.sdk.services.async.reports.MdrUsageReportServiceAsync
import java.util.function.Consumer

interface ReportServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ReportServiceAsync

    /** Voice usage reports */
    fun cdrUsageReports(): CdrUsageReportServiceAsync

    /** Messaging usage reports */
    fun mdrUsageReports(): MdrUsageReportServiceAsync

    /**
     * A view of [ReportServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ReportServiceAsync.WithRawResponse

        /** Voice usage reports */
        fun cdrUsageReports(): CdrUsageReportServiceAsync.WithRawResponse

        /** Messaging usage reports */
        fun mdrUsageReports(): MdrUsageReportServiceAsync.WithRawResponse
    }
}
