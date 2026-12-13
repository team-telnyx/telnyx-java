// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.serviceaccounts.federatedcredentials

import com.telnyx.sdk.core.AutoPagerAsync
import com.telnyx.sdk.core.PageAsync
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.models.iam.actions.IamPaginationMeta
import com.telnyx.sdk.services.async.iam.serviceaccounts.FederatedCredentialServiceAsync
import java.util.Objects
import java.util.Optional
import java.util.concurrent.CompletableFuture
import java.util.concurrent.Executor
import kotlin.jvm.optionals.getOrDefault
import kotlin.jvm.optionals.getOrNull

/** @see FederatedCredentialServiceAsync.list */
class FederatedCredentialListPageAsync
private constructor(
    private val service: FederatedCredentialServiceAsync,
    private val streamHandlerExecutor: Executor,
    private val params: FederatedCredentialListParams,
    private val response: FederatedCredentialListPageResponse,
) : PageAsync<IamServiceAccountFederatedCredential> {

    /**
     * Delegates to [FederatedCredentialListPageResponse], but gracefully handles missing data.
     *
     * @see FederatedCredentialListPageResponse.data
     */
    fun data(): List<IamServiceAccountFederatedCredential> =
        response._data().getOptional("data").getOrNull() ?: emptyList()

    /**
     * Delegates to [FederatedCredentialListPageResponse], but gracefully handles missing data.
     *
     * @see FederatedCredentialListPageResponse.meta
     */
    fun meta(): Optional<IamPaginationMeta> = response._meta().getOptional("meta")

    override fun items(): List<IamServiceAccountFederatedCredential> = data()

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

    fun nextPageParams(): FederatedCredentialListParams {
        val pageNumber = params.pageNumber().getOrDefault(1)
        return params.toBuilder().pageNumber(pageNumber + 1).build()
    }

    override fun nextPage(): CompletableFuture<FederatedCredentialListPageAsync> =
        service.list(nextPageParams())

    fun autoPager(): AutoPagerAsync<IamServiceAccountFederatedCredential> =
        AutoPagerAsync.from(this, streamHandlerExecutor)

    /** The parameters that were used to request this page. */
    fun params(): FederatedCredentialListParams = params

    /** The response that this page was parsed from. */
    fun response(): FederatedCredentialListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of
         * [FederatedCredentialListPageAsync].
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

    /** A builder for [FederatedCredentialListPageAsync]. */
    class Builder internal constructor() {

        private var service: FederatedCredentialServiceAsync? = null
        private var streamHandlerExecutor: Executor? = null
        private var params: FederatedCredentialListParams? = null
        private var response: FederatedCredentialListPageResponse? = null

        @JvmSynthetic
        internal fun from(federatedCredentialListPageAsync: FederatedCredentialListPageAsync) =
            apply {
                service = federatedCredentialListPageAsync.service
                streamHandlerExecutor = federatedCredentialListPageAsync.streamHandlerExecutor
                params = federatedCredentialListPageAsync.params
                response = federatedCredentialListPageAsync.response
            }

        fun service(service: FederatedCredentialServiceAsync) = apply { this.service = service }

        fun streamHandlerExecutor(streamHandlerExecutor: Executor) = apply {
            this.streamHandlerExecutor = streamHandlerExecutor
        }

        /** The parameters that were used to request this page. */
        fun params(params: FederatedCredentialListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: FederatedCredentialListPageResponse) = apply {
            this.response = response
        }

        /**
         * Returns an immutable instance of [FederatedCredentialListPageAsync].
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
        fun build(): FederatedCredentialListPageAsync =
            FederatedCredentialListPageAsync(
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

        return other is FederatedCredentialListPageAsync &&
            service == other.service &&
            streamHandlerExecutor == other.streamHandlerExecutor &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, streamHandlerExecutor, params, response)

    override fun toString() =
        "FederatedCredentialListPageAsync{service=$service, streamHandlerExecutor=$streamHandlerExecutor, params=$params, response=$response}"
}
