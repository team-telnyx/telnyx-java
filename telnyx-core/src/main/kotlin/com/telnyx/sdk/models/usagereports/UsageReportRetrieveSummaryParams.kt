// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.usagereports

import com.telnyx.sdk.core.Params
import com.telnyx.sdk.core.http.QueryParams
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * List the products the account has usage on in the time range, with the record count and the total
 * cost in each currency. Products with no usage are omitted. Use it to find which products to
 * request from the usage reports endpoint.
 *
 * Provide either `date_range` or both `start_date` and `end_date`. The time range can span at most
 * 31 days. Usage is counted by the hour, so the range is widened to whole UTC hours, and `meta`
 * returns the range that was counted.
 */
class UsageReportRetrieveSummaryParams
private constructor(
    private val dateRange: String?,
    private val endDate: String?,
    private val startDate: String?,
    private val authorizationBearer: String?,
    private val additionalHeaders: com.telnyx.sdk.core.http.Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /**
     * A date literal that sets the time range, used instead of `start_date` and `end_date`. The
     * range it resolves to can span at most 31 days.
     */
    fun dateRange(): Optional<String> = Optional.ofNullable(dateRange)

    /**
     * The end of the time range (exclusive). Usage is counted by the hour, so an hour that starts
     * before the end is included in full. The maximum time range is 31 days. Format:
     * YYYY-MM-DDTHH:mm:ssZ
     */
    fun endDate(): Optional<String> = Optional.ofNullable(endDate)

    /**
     * The start of the time range. Usage is counted by the hour, so the start is rounded down to
     * the hour. The maximum time range is 31 days. Format: YYYY-MM-DDTHH:mm:ssZ
     */
    fun startDate(): Optional<String> = Optional.ofNullable(startDate)

    /** Authenticates the request with your Telnyx API V2 KEY */
    fun authorizationBearer(): Optional<String> = Optional.ofNullable(authorizationBearer)

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): com.telnyx.sdk.core.http.Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic fun none(): UsageReportRetrieveSummaryParams = builder().build()

        /**
         * Returns a mutable builder for constructing an instance of
         * [UsageReportRetrieveSummaryParams].
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [UsageReportRetrieveSummaryParams]. */
    class Builder internal constructor() {

        private var dateRange: String? = null
        private var endDate: String? = null
        private var startDate: String? = null
        private var authorizationBearer: String? = null
        private var additionalHeaders: com.telnyx.sdk.core.http.Headers.Builder =
            com.telnyx.sdk.core.http.Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(usageReportRetrieveSummaryParams: UsageReportRetrieveSummaryParams) =
            apply {
                dateRange = usageReportRetrieveSummaryParams.dateRange
                endDate = usageReportRetrieveSummaryParams.endDate
                startDate = usageReportRetrieveSummaryParams.startDate
                authorizationBearer = usageReportRetrieveSummaryParams.authorizationBearer
                additionalHeaders = usageReportRetrieveSummaryParams.additionalHeaders.toBuilder()
                additionalQueryParams =
                    usageReportRetrieveSummaryParams.additionalQueryParams.toBuilder()
            }

        /**
         * A date literal that sets the time range, used instead of `start_date` and `end_date`. The
         * range it resolves to can span at most 31 days.
         */
        fun dateRange(dateRange: String?) = apply { this.dateRange = dateRange }

        /** Alias for calling [Builder.dateRange] with `dateRange.orElse(null)`. */
        fun dateRange(dateRange: Optional<String>) = dateRange(dateRange.getOrNull())

        /**
         * The end of the time range (exclusive). Usage is counted by the hour, so an hour that
         * starts before the end is included in full. The maximum time range is 31 days. Format:
         * YYYY-MM-DDTHH:mm:ssZ
         */
        fun endDate(endDate: String?) = apply { this.endDate = endDate }

        /** Alias for calling [Builder.endDate] with `endDate.orElse(null)`. */
        fun endDate(endDate: Optional<String>) = endDate(endDate.getOrNull())

        /**
         * The start of the time range. Usage is counted by the hour, so the start is rounded down
         * to the hour. The maximum time range is 31 days. Format: YYYY-MM-DDTHH:mm:ssZ
         */
        fun startDate(startDate: String?) = apply { this.startDate = startDate }

        /** Alias for calling [Builder.startDate] with `startDate.orElse(null)`. */
        fun startDate(startDate: Optional<String>) = startDate(startDate.getOrNull())

        /** Authenticates the request with your Telnyx API V2 KEY */
        fun authorizationBearer(authorizationBearer: String?) = apply {
            this.authorizationBearer = authorizationBearer
        }

        /**
         * Alias for calling [Builder.authorizationBearer] with `authorizationBearer.orElse(null)`.
         */
        fun authorizationBearer(authorizationBearer: Optional<String>) =
            authorizationBearer(authorizationBearer.getOrNull())

        fun additionalHeaders(additionalHeaders: com.telnyx.sdk.core.http.Headers) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun additionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun putAdditionalHeader(name: String, value: String) = apply {
            additionalHeaders.put(name, value)
        }

        fun putAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.put(name, values)
        }

        fun putAllAdditionalHeaders(additionalHeaders: com.telnyx.sdk.core.http.Headers) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun replaceAdditionalHeaders(name: String, value: String) = apply {
            additionalHeaders.replace(name, value)
        }

        fun replaceAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.replace(name, values)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: com.telnyx.sdk.core.http.Headers) =
            apply {
                this.additionalHeaders.replaceAll(additionalHeaders)
            }

        fun replaceAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun removeAdditionalHeaders(name: String) = apply { additionalHeaders.remove(name) }

        fun removeAllAdditionalHeaders(names: Set<String>) = apply {
            additionalHeaders.removeAll(names)
        }

        fun additionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun additionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun putAdditionalQueryParam(key: String, value: String) = apply {
            additionalQueryParams.put(key, value)
        }

        fun putAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.put(key, values)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.putAll(additionalQueryParams)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.putAll(additionalQueryParams)
            }

        fun replaceAdditionalQueryParams(key: String, value: String) = apply {
            additionalQueryParams.replace(key, value)
        }

        fun replaceAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.replace(key, values)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.replaceAll(additionalQueryParams)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.replaceAll(additionalQueryParams)
            }

        fun removeAdditionalQueryParams(key: String) = apply { additionalQueryParams.remove(key) }

        fun removeAllAdditionalQueryParams(keys: Set<String>) = apply {
            additionalQueryParams.removeAll(keys)
        }

        /**
         * Returns an immutable instance of [UsageReportRetrieveSummaryParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): UsageReportRetrieveSummaryParams =
            UsageReportRetrieveSummaryParams(
                dateRange,
                endDate,
                startDate,
                authorizationBearer,
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    override fun _headers(): com.telnyx.sdk.core.http.Headers =
        com.telnyx.sdk.core.http.Headers.builder()
            .apply {
                authorizationBearer?.let { put("authorization_bearer", it) }
                putAll(additionalHeaders)
            }
            .build()

    override fun _queryParams(): QueryParams =
        QueryParams.builder()
            .apply {
                dateRange?.let { put("date_range", it) }
                endDate?.let { put("end_date", it) }
                startDate?.let { put("start_date", it) }
                putAll(additionalQueryParams)
            }
            .build()

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is UsageReportRetrieveSummaryParams &&
            dateRange == other.dateRange &&
            endDate == other.endDate &&
            startDate == other.startDate &&
            authorizationBearer == other.authorizationBearer &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(
            dateRange,
            endDate,
            startDate,
            authorizationBearer,
            additionalHeaders,
            additionalQueryParams,
        )

    override fun toString() =
        "UsageReportRetrieveSummaryParams{dateRange=$dateRange, endDate=$endDate, startDate=$startDate, authorizationBearer=$authorizationBearer, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
