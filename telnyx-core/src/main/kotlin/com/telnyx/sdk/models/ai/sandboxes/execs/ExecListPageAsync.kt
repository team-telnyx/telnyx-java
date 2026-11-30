// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.sandboxes.execs

import com.telnyx.sdk.core.AutoPagerAsync
import com.telnyx.sdk.core.PageAsync
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.models.ai.SandboxesMeta
import com.telnyx.sdk.services.async.ai.sandboxes.ExecServiceAsync
import java.util.Objects
import java.util.Optional
import java.util.concurrent.CompletableFuture
import java.util.concurrent.Executor
import kotlin.jvm.optionals.getOrDefault
import kotlin.jvm.optionals.getOrNull

/** @see ExecServiceAsync.list */
class ExecListPageAsync
private constructor(
    private val service: ExecServiceAsync,
    private val streamHandlerExecutor: Executor,
    private val params: ExecListParams,
    private val response: ExecListPageResponse,
) : PageAsync<Exec> {

    /**
     * Delegates to [ExecListPageResponse], but gracefully handles missing data.
     *
     * @see ExecListPageResponse.data
     */
    fun data(): List<Exec> = response._data().getOptional("data").getOrNull() ?: emptyList()

    /**
     * Delegates to [ExecListPageResponse], but gracefully handles missing data.
     *
     * @see ExecListPageResponse.meta
     */
    fun meta(): Optional<SandboxesMeta> = response._meta().getOptional("meta")

    override fun items(): List<Exec> = data()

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

    fun nextPageParams(): ExecListParams {
        val pageNumber = params.pageNumber().getOrDefault(1)
        return params.toBuilder().pageNumber(pageNumber + 1).build()
    }

    override fun nextPage(): CompletableFuture<ExecListPageAsync> = service.list(nextPageParams())

    fun autoPager(): AutoPagerAsync<Exec> = AutoPagerAsync.from(this, streamHandlerExecutor)

    /** The parameters that were used to request this page. */
    fun params(): ExecListParams = params

    /** The response that this page was parsed from. */
    fun response(): ExecListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [ExecListPageAsync].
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

    /** A builder for [ExecListPageAsync]. */
    class Builder internal constructor() {

        private var service: ExecServiceAsync? = null
        private var streamHandlerExecutor: Executor? = null
        private var params: ExecListParams? = null
        private var response: ExecListPageResponse? = null

        @JvmSynthetic
        internal fun from(execListPageAsync: ExecListPageAsync) = apply {
            service = execListPageAsync.service
            streamHandlerExecutor = execListPageAsync.streamHandlerExecutor
            params = execListPageAsync.params
            response = execListPageAsync.response
        }

        fun service(service: ExecServiceAsync) = apply { this.service = service }

        fun streamHandlerExecutor(streamHandlerExecutor: Executor) = apply {
            this.streamHandlerExecutor = streamHandlerExecutor
        }

        /** The parameters that were used to request this page. */
        fun params(params: ExecListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: ExecListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [ExecListPageAsync].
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
        fun build(): ExecListPageAsync =
            ExecListPageAsync(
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

        return other is ExecListPageAsync &&
            service == other.service &&
            streamHandlerExecutor == other.streamHandlerExecutor &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, streamHandlerExecutor, params, response)

    override fun toString() =
        "ExecListPageAsync{service=$service, streamHandlerExecutor=$streamHandlerExecutor, params=$params, response=$response}"
}
