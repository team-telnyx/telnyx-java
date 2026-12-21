// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentgateways.cacertificates

import com.telnyx.sdk.core.AutoPager
import com.telnyx.sdk.core.Page
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.models.ai.memory.namespaces.profiles.PageMeta
import com.telnyx.sdk.services.blocking.agentgateways.CaCertificateService
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrDefault
import kotlin.jvm.optionals.getOrNull

/** @see CaCertificateService.list */
class CaCertificateListPage
private constructor(
    private val service: CaCertificateService,
    private val params: CaCertificateListParams,
    private val response: CaCertificateListPageResponse,
) : Page<AgentGatewayCaCertificate> {

    /**
     * Delegates to [CaCertificateListPageResponse], but gracefully handles missing data.
     *
     * @see CaCertificateListPageResponse.data
     */
    fun data(): List<AgentGatewayCaCertificate> =
        response._data().getOptional("data").getOrNull() ?: emptyList()

    /**
     * Delegates to [CaCertificateListPageResponse], but gracefully handles missing data.
     *
     * @see CaCertificateListPageResponse.meta
     */
    fun meta(): Optional<PageMeta> = response._meta().getOptional("meta")

    override fun items(): List<AgentGatewayCaCertificate> = data()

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

    fun nextPageParams(): CaCertificateListParams {
        val pageNumber = params.pageNumber().getOrDefault(1)
        return params.toBuilder().pageNumber(pageNumber + 1).build()
    }

    override fun nextPage(): CaCertificateListPage = service.list(nextPageParams())

    fun autoPager(): AutoPager<AgentGatewayCaCertificate> = AutoPager.from(this)

    /** The parameters that were used to request this page. */
    fun params(): CaCertificateListParams = params

    /** The response that this page was parsed from. */
    fun response(): CaCertificateListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [CaCertificateListPage].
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

    /** A builder for [CaCertificateListPage]. */
    class Builder internal constructor() {

        private var service: CaCertificateService? = null
        private var params: CaCertificateListParams? = null
        private var response: CaCertificateListPageResponse? = null

        @JvmSynthetic
        internal fun from(caCertificateListPage: CaCertificateListPage) = apply {
            service = caCertificateListPage.service
            params = caCertificateListPage.params
            response = caCertificateListPage.response
        }

        fun service(service: CaCertificateService) = apply { this.service = service }

        /** The parameters that were used to request this page. */
        fun params(params: CaCertificateListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: CaCertificateListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [CaCertificateListPage].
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
        fun build(): CaCertificateListPage =
            CaCertificateListPage(
                checkRequired("service", service),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is CaCertificateListPage &&
            service == other.service &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, params, response)

    override fun toString() =
        "CaCertificateListPage{service=$service, params=$params, response=$response}"
}
