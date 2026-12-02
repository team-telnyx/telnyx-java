// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.apikeys.scopes

import com.telnyx.sdk.core.AutoPager
import com.telnyx.sdk.core.Page
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.models.iam.actions.IamPaginationMeta
import com.telnyx.sdk.services.blocking.iam.apikeys.ScopeService
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrDefault
import kotlin.jvm.optionals.getOrNull

/** @see ScopeService.list */
class ScopeListPage
private constructor(
    private val service: ScopeService,
    private val params: ScopeListParams,
    private val response: ScopeListPageResponse,
) : Page<IamApiKeyScope> {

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

    override fun nextPage(): ScopeListPage = service.list(nextPageParams())

    fun autoPager(): AutoPager<IamApiKeyScope> = AutoPager.from(this)

    /** The parameters that were used to request this page. */
    fun params(): ScopeListParams = params

    /** The response that this page was parsed from. */
    fun response(): ScopeListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [ScopeListPage].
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

    /** A builder for [ScopeListPage]. */
    class Builder internal constructor() {

        private var service: ScopeService? = null
        private var params: ScopeListParams? = null
        private var response: ScopeListPageResponse? = null

        @JvmSynthetic
        internal fun from(scopeListPage: ScopeListPage) = apply {
            service = scopeListPage.service
            params = scopeListPage.params
            response = scopeListPage.response
        }

        fun service(service: ScopeService) = apply { this.service = service }

        /** The parameters that were used to request this page. */
        fun params(params: ScopeListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: ScopeListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [ScopeListPage].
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
        fun build(): ScopeListPage =
            ScopeListPage(
                checkRequired("service", service),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ScopeListPage &&
            service == other.service &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, params, response)

    override fun toString() = "ScopeListPage{service=$service, params=$params, response=$response}"
}
