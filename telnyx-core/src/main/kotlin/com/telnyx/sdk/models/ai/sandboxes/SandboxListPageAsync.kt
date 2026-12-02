// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.sandboxes

import com.telnyx.sdk.core.AutoPagerAsync
import com.telnyx.sdk.core.PageAsync
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.models.ai.SandboxesMeta
import com.telnyx.sdk.services.async.ai.SandboxServiceAsync
import java.util.Objects
import java.util.Optional
import java.util.concurrent.CompletableFuture
import java.util.concurrent.Executor
import kotlin.jvm.optionals.getOrDefault
import kotlin.jvm.optionals.getOrNull

/** @see SandboxServiceAsync.list */
class SandboxListPageAsync
private constructor(
    private val service: SandboxServiceAsync,
    private val streamHandlerExecutor: Executor,
    private val params: SandboxListParams,
    private val response: SandboxListPageResponse,
) : PageAsync<Sandbox> {

    /**
     * Delegates to [SandboxListPageResponse], but gracefully handles missing data.
     *
     * @see SandboxListPageResponse.data
     */
    fun data(): List<Sandbox> = response._data().getOptional("data").getOrNull() ?: emptyList()

    /**
     * Delegates to [SandboxListPageResponse], but gracefully handles missing data.
     *
     * @see SandboxListPageResponse.meta
     */
    fun meta(): Optional<SandboxesMeta> = response._meta().getOptional("meta")

    override fun items(): List<Sandbox> = data()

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

    fun nextPageParams(): SandboxListParams {
        val pageNumber = params.pageNumber().getOrDefault(1)
        return params.toBuilder().pageNumber(pageNumber + 1).build()
    }

    override fun nextPage(): CompletableFuture<SandboxListPageAsync> =
        service.list(nextPageParams())

    fun autoPager(): AutoPagerAsync<Sandbox> = AutoPagerAsync.from(this, streamHandlerExecutor)

    /** The parameters that were used to request this page. */
    fun params(): SandboxListParams = params

    /** The response that this page was parsed from. */
    fun response(): SandboxListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [SandboxListPageAsync].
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

    /** A builder for [SandboxListPageAsync]. */
    class Builder internal constructor() {

        private var service: SandboxServiceAsync? = null
        private var streamHandlerExecutor: Executor? = null
        private var params: SandboxListParams? = null
        private var response: SandboxListPageResponse? = null

        @JvmSynthetic
        internal fun from(sandboxListPageAsync: SandboxListPageAsync) = apply {
            service = sandboxListPageAsync.service
            streamHandlerExecutor = sandboxListPageAsync.streamHandlerExecutor
            params = sandboxListPageAsync.params
            response = sandboxListPageAsync.response
        }

        fun service(service: SandboxServiceAsync) = apply { this.service = service }

        fun streamHandlerExecutor(streamHandlerExecutor: Executor) = apply {
            this.streamHandlerExecutor = streamHandlerExecutor
        }

        /** The parameters that were used to request this page. */
        fun params(params: SandboxListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: SandboxListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [SandboxListPageAsync].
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
        fun build(): SandboxListPageAsync =
            SandboxListPageAsync(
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

        return other is SandboxListPageAsync &&
            service == other.service &&
            streamHandlerExecutor == other.streamHandlerExecutor &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, streamHandlerExecutor, params, response)

    override fun toString() =
        "SandboxListPageAsync{service=$service, streamHandlerExecutor=$streamHandlerExecutor, params=$params, response=$response}"
}
