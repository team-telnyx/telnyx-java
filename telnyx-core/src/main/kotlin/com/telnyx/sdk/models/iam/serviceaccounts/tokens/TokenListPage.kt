// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.serviceaccounts.tokens

import com.telnyx.sdk.core.AutoPager
import com.telnyx.sdk.core.Page
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.models.iam.actions.IamPaginationMeta
import com.telnyx.sdk.services.blocking.iam.serviceaccounts.TokenService
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrDefault
import kotlin.jvm.optionals.getOrNull

/** @see TokenService.list */
class TokenListPage
private constructor(
    private val service: TokenService,
    private val params: TokenListParams,
    private val response: TokenListPageResponse,
) : Page<IamServiceAccountToken> {

    /**
     * Delegates to [TokenListPageResponse], but gracefully handles missing data.
     *
     * @see TokenListPageResponse.data
     */
    fun data(): List<IamServiceAccountToken> =
        response._data().getOptional("data").getOrNull() ?: emptyList()

    /**
     * Delegates to [TokenListPageResponse], but gracefully handles missing data.
     *
     * @see TokenListPageResponse.meta
     */
    fun meta(): Optional<IamPaginationMeta> = response._meta().getOptional("meta")

    override fun items(): List<IamServiceAccountToken> = data()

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

    fun nextPageParams(): TokenListParams {
        val pageNumber = params.pageNumber().getOrDefault(1)
        return params.toBuilder().pageNumber(pageNumber + 1).build()
    }

    override fun nextPage(): TokenListPage = service.list(nextPageParams())

    fun autoPager(): AutoPager<IamServiceAccountToken> = AutoPager.from(this)

    /** The parameters that were used to request this page. */
    fun params(): TokenListParams = params

    /** The response that this page was parsed from. */
    fun response(): TokenListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [TokenListPage].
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

    /** A builder for [TokenListPage]. */
    class Builder internal constructor() {

        private var service: TokenService? = null
        private var params: TokenListParams? = null
        private var response: TokenListPageResponse? = null

        @JvmSynthetic
        internal fun from(tokenListPage: TokenListPage) = apply {
            service = tokenListPage.service
            params = tokenListPage.params
            response = tokenListPage.response
        }

        fun service(service: TokenService) = apply { this.service = service }

        /** The parameters that were used to request this page. */
        fun params(params: TokenListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: TokenListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [TokenListPage].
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
        fun build(): TokenListPage =
            TokenListPage(
                checkRequired("service", service),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is TokenListPage &&
            service == other.service &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, params, response)

    override fun toString() = "TokenListPage{service=$service, params=$params, response=$response}"
}
