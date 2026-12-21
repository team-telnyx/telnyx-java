// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentgateways.cacertificates

import com.telnyx.sdk.core.AutoPagerAsync
import com.telnyx.sdk.core.PageAsync
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.models.ai.memory.namespaces.profiles.PageMeta
import com.telnyx.sdk.services.async.agentgateways.CaCertificateServiceAsync
import java.util.Objects
import java.util.Optional
import java.util.concurrent.CompletableFuture
import java.util.concurrent.Executor
import kotlin.jvm.optionals.getOrDefault
import kotlin.jvm.optionals.getOrNull

/** @see CaCertificateServiceAsync.list */
class CaCertificateListPageAsync
private constructor(
    private val service: CaCertificateServiceAsync,
    private val streamHandlerExecutor: Executor,
    private val params: CaCertificateListParams,
    private val response: CaCertificateListPageResponse,
) : PageAsync<AgentGatewayCaCertificate> {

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

    override fun nextPage(): CompletableFuture<CaCertificateListPageAsync> =
        service.list(nextPageParams())

    fun autoPager(): AutoPagerAsync<AgentGatewayCaCertificate> =
        AutoPagerAsync.from(this, streamHandlerExecutor)

    /** The parameters that were used to request this page. */
    fun params(): CaCertificateListParams = params

    /** The response that this page was parsed from. */
    fun response(): CaCertificateListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [CaCertificateListPageAsync].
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

    /** A builder for [CaCertificateListPageAsync]. */
    class Builder internal constructor() {

        private var service: CaCertificateServiceAsync? = null
        private var streamHandlerExecutor: Executor? = null
        private var params: CaCertificateListParams? = null
        private var response: CaCertificateListPageResponse? = null

        @JvmSynthetic
        internal fun from(caCertificateListPageAsync: CaCertificateListPageAsync) = apply {
            service = caCertificateListPageAsync.service
            streamHandlerExecutor = caCertificateListPageAsync.streamHandlerExecutor
            params = caCertificateListPageAsync.params
            response = caCertificateListPageAsync.response
        }

        fun service(service: CaCertificateServiceAsync) = apply { this.service = service }

        fun streamHandlerExecutor(streamHandlerExecutor: Executor) = apply {
            this.streamHandlerExecutor = streamHandlerExecutor
        }

        /** The parameters that were used to request this page. */
        fun params(params: CaCertificateListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: CaCertificateListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [CaCertificateListPageAsync].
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
        fun build(): CaCertificateListPageAsync =
            CaCertificateListPageAsync(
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

        return other is CaCertificateListPageAsync &&
            service == other.service &&
            streamHandlerExecutor == other.streamHandlerExecutor &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, streamHandlerExecutor, params, response)

    override fun toString() =
        "CaCertificateListPageAsync{service=$service, streamHandlerExecutor=$streamHandlerExecutor, params=$params, response=$response}"
}
