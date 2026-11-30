// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.dnsservers

import com.telnyx.sdk.core.AutoPager
import com.telnyx.sdk.core.Page
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.models.authenticationproviders.PaginationMeta
import com.telnyx.sdk.services.blocking.DnsServerService
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrDefault
import kotlin.jvm.optionals.getOrNull

/** @see DnsServerService.list */
class DnsServerListPage
private constructor(
    private val service: DnsServerService,
    private val params: DnsServerListParams,
    private val response: DnsServerListPageResponse,
) : Page<DnsServer> {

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

    override fun nextPage(): DnsServerListPage = service.list(nextPageParams())

    fun autoPager(): AutoPager<DnsServer> = AutoPager.from(this)

    /** The parameters that were used to request this page. */
    fun params(): DnsServerListParams = params

    /** The response that this page was parsed from. */
    fun response(): DnsServerListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [DnsServerListPage].
         *
         * The following fields are required:
         * ```java
         * .service()
         * .params()
         * .response()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [DnsServerListPage]. */
    class Builder internal constructor() {

        private var service: DnsServerService? = null
        private var params: DnsServerListParams? = null
        private var response: DnsServerListPageResponse? = null

        @JvmSynthetic
        internal fun from(dnsServerListPage: DnsServerListPage) = apply {
            service = dnsServerListPage.service
            params = dnsServerListPage.params
            response = dnsServerListPage.response
        }

        fun service(service: DnsServerService) = apply { this.service = service }

        /** The parameters that were used to request this page. */
        fun params(params: DnsServerListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: DnsServerListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [DnsServerListPage].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .service()
         * .params()
         * .response()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): DnsServerListPage =
            DnsServerListPage(
                checkRequired("service", service),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is DnsServerListPage &&
            service == other.service &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, params, response)

    override fun toString() =
        "DnsServerListPage{service=$service, params=$params, response=$response}"
}
