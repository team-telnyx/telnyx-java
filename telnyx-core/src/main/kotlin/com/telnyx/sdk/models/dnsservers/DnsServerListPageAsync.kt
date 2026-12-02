// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.dnsservers

import com.telnyx.sdk.core.AutoPagerAsync
import com.telnyx.sdk.core.PageAsync
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.models.authenticationproviders.PaginationMeta
import com.telnyx.sdk.services.async.DnsServerServiceAsync
import java.util.Objects
import java.util.Optional
import java.util.concurrent.CompletableFuture
import java.util.concurrent.Executor
import kotlin.jvm.optionals.getOrDefault
import kotlin.jvm.optionals.getOrNull

/** @see DnsServerServiceAsync.list */
class DnsServerListPageAsync
private constructor(
    private val service: DnsServerServiceAsync,
    private val streamHandlerExecutor: Executor,
    private val params: DnsServerListParams,
    private val response: DnsServerListPageResponse,
) : PageAsync<DnsServer> {

    /**
     * Delegates to [DnsServerListPageResponse], but gracefully handles missing data.
     *
     * @see DnsServerListPageResponse.data
     */
    fun data(): List<DnsServer> = response._data().getOptional("data").getOrNull() ?: emptyList()

    /**
     * Delegates to [DnsServerListPageResponse], but gracefully handles missing data.
     *
     * @see DnsServerListPageResponse.meta
     */
    fun meta(): Optional<PaginationMeta> = response._meta().getOptional("meta")

    override fun items(): List<DnsServer> = data()

    override fun hasNextPage(): Boolean {
        if (items().isEmpty()) {
            return false
        }

        val pageNumber =
            response
                ._meta()
                .getOptional("meta")
                .flatMap { it._pageNumber().getOptional("page_number") }
                .getOrDefault(1)
        val pageCount =
            response
                ._meta()
                .getOptional("meta")
                .flatMap { it._totalPages().getOptional("total_pages") }
                .getOrNull()
        return pageCount == null || pageNumber < pageCount
    }

    fun nextPageParams(): DnsServerListParams {
        val pageNumber = params.pageNumber().getOrDefault(1)
        return params.toBuilder().pageNumber(pageNumber + 1).build()
    }

    override fun nextPage(): CompletableFuture<DnsServerListPageAsync> =
        service.list(nextPageParams())

    fun autoPager(): AutoPagerAsync<DnsServer> = AutoPagerAsync.from(this, streamHandlerExecutor)

    /** The parameters that were used to request this page. */
    fun params(): DnsServerListParams = params

    /** The response that this page was parsed from. */
    fun response(): DnsServerListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [DnsServerListPageAsync].
         *
         * The following fields are required:
         * ```java
         * .service()
         * .streamHandlerExecutor()
         * .params()
         * .response()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [DnsServerListPageAsync]. */
    class Builder internal constructor() {

        private var service: DnsServerServiceAsync? = null
        private var streamHandlerExecutor: Executor? = null
        private var params: DnsServerListParams? = null
        private var response: DnsServerListPageResponse? = null

        @JvmSynthetic
        internal fun from(dnsServerListPageAsync: DnsServerListPageAsync) = apply {
            service = dnsServerListPageAsync.service
            streamHandlerExecutor = dnsServerListPageAsync.streamHandlerExecutor
            params = dnsServerListPageAsync.params
            response = dnsServerListPageAsync.response
        }

        fun service(service: DnsServerServiceAsync) = apply { this.service = service }

        fun streamHandlerExecutor(streamHandlerExecutor: Executor) = apply {
            this.streamHandlerExecutor = streamHandlerExecutor
        }

        /** The parameters that were used to request this page. */
        fun params(params: DnsServerListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: DnsServerListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [DnsServerListPageAsync].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .service()
         * .streamHandlerExecutor()
         * .params()
         * .response()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): DnsServerListPageAsync =
            DnsServerListPageAsync(
                checkRequired("service", service),
                checkRequired("streamHandlerExecutor", streamHandlerExecutor),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is DnsServerListPageAsync &&
            service == other.service &&
            streamHandlerExecutor == other.streamHandlerExecutor &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, streamHandlerExecutor, params, response)

    override fun toString() =
        "DnsServerListPageAsync{service=$service, streamHandlerExecutor=$streamHandlerExecutor, params=$params, response=$response}"
}
