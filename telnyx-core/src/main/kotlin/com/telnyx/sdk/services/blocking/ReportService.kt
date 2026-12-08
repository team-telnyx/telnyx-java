// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.services.blocking.reports.CdrUsageReportService
import com.telnyx.sdk.services.blocking.reports.MdrUsageReportService
import java.util.function.Consumer

interface ReportService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ReportService

    /** Voice usage reports */
    fun cdrUsageReports(): CdrUsageReportService

    /** Messaging usage reports */
    fun mdrUsageReports(): MdrUsageReportService

    /** A view of [ReportService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): ReportService.WithRawResponse

        /** Voice usage reports */
        fun cdrUsageReports(): CdrUsageReportService.WithRawResponse

        /** Messaging usage reports */
        fun mdrUsageReports(): MdrUsageReportService.WithRawResponse
    }
}
