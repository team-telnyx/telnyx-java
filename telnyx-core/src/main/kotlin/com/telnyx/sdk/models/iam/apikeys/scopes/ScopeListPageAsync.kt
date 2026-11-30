// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.apikeys.scopes

import com.telnyx.sdk.core.AutoPagerAsync
import com.telnyx.sdk.core.PageAsync
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.models.iam.actions.IamPaginationMeta
import com.telnyx.sdk.services.async.iam.apikeys.ScopeServiceAsync
import java.util.Objects
import java.util.Optional
import java.util.concurrent.CompletableFuture
import java.util.concurrent.Executor
import kotlin.jvm.optionals.getOrDefault
import kotlin.jvm.optionals.getOrNull

/** @see ScopeServiceAsync.list */
class ScopeListPageAsync
private constructor(
    private val service: ScopeServiceAsync,
    private val streamHandlerExecutor: Executor,
    private val params: ScopeListParams,
    private val response: ScopeListPageResponse,
) : PageAsync<IamApiKeyScope> {

    /**
     * Delegates to [ScopeListPageResponse], but gracefully handles missing data.
     *
     * @see ScopeListPageResponse.data
     */
    fun data(): List<IamApiKeyScope> =
        response._data().getOptional("data").getOrNull() ?: emptyList()

    /**
     * Delegates to [ScopeListPageResponse], but gracefully handles missing data.
     *
     * @see ScopeListPageResponse.meta
     */
    fun meta(): Optional<IamPaginationMeta> = response._meta().getOptional("meta")

    override fun items(): List<IamApiKeyScope> = data()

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

    fun nextPageParams(): ScopeListParams {
        val pageNumber = params.pageNumber().getOrDefault(1)
        return params.toBuilder().pageNumber(pageNumber + 1).build()
    }

    override fun nextPage(): CompletableFuture<ScopeListPageAsync> = service.list(nextPageParams())

    fun autoPager(): AutoPagerAsync<IamApiKeyScope> =
        AutoPagerAsync.from(this, streamHandlerExecutor)

    /** The parameters that were used to request this page. */
    fun params(): ScopeListParams = params

    /** The response that this page was parsed from. */
    fun response(): ScopeListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [ScopeListPageAsync].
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

    /** A builder for [ScopeListPageAsync]. */
    class Builder internal constructor() {

        private var service: ScopeServiceAsync? = null
        private var streamHandlerExecutor: Executor? = null
        private var params: ScopeListParams? = null
        private var response: ScopeListPageResponse? = null

        @JvmSynthetic
        internal fun from(scopeListPageAsync: ScopeListPageAsync) = apply {
            service = scopeListPageAsync.service
            streamHandlerExecutor = scopeListPageAsync.streamHandlerExecutor
            params = scopeListPageAsync.params
            response = scopeListPageAsync.response
        }

        fun service(service: ScopeServiceAsync) = apply { this.service = service }

        fun streamHandlerExecutor(streamHandlerExecutor: Executor) = apply {
            this.streamHandlerExecutor = streamHandlerExecutor
        }

        /** The parameters that were used to request this page. */
        fun params(params: ScopeListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: ScopeListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [ScopeListPageAsync].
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
        fun build(): ScopeListPageAsync =
            ScopeListPageAsync(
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

        return other is ScopeListPageAsync &&
            service == other.service &&
            streamHandlerExecutor == other.streamHandlerExecutor &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, streamHandlerExecutor, params, response)

    override fun toString() =
        "ScopeListPageAsync{service=$service, streamHandlerExecutor=$streamHandlerExecutor, params=$params, response=$response}"
}
