// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.serviceaccounts

import com.telnyx.sdk.core.AutoPager
import com.telnyx.sdk.core.Page
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.models.iam.actions.IamPaginationMeta
import com.telnyx.sdk.services.blocking.iam.ServiceAccountService
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrDefault
import kotlin.jvm.optionals.getOrNull

/** @see ServiceAccountService.list */
class ServiceAccountListPage
private constructor(
    private val service: ServiceAccountService,
    private val params: ServiceAccountListParams,
    private val response: ServiceAccountListPageResponse,
) : Page<IamServiceAccount> {

    /**
     * Delegates to [ServiceAccountListPageResponse], but gracefully handles missing data.
     *
     * @see ServiceAccountListPageResponse.data
     */
    fun data(): List<IamServiceAccount> =
        response._data().getOptional("data").getOrNull() ?: emptyList()

    /**
     * Delegates to [ServiceAccountListPageResponse], but gracefully handles missing data.
     *
     * @see ServiceAccountListPageResponse.meta
     */
    fun meta(): Optional<IamPaginationMeta> = response._meta().getOptional("meta")

    override fun items(): List<IamServiceAccount> = data()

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

    fun nextPageParams(): ServiceAccountListParams {
        val pageNumber = params.pageNumber().getOrDefault(1)
        return params.toBuilder().pageNumber(pageNumber + 1).build()
    }

    override fun nextPage(): ServiceAccountListPage = service.list(nextPageParams())

    fun autoPager(): AutoPager<IamServiceAccount> = AutoPager.from(this)

    /** The parameters that were used to request this page. */
    fun params(): ServiceAccountListParams = params

    /** The response that this page was parsed from. */
    fun response(): ServiceAccountListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [ServiceAccountListPage].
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

    /** A builder for [ServiceAccountListPage]. */
    class Builder internal constructor() {

        private var service: ServiceAccountService? = null
        private var params: ServiceAccountListParams? = null
        private var response: ServiceAccountListPageResponse? = null

        @JvmSynthetic
        internal fun from(serviceAccountListPage: ServiceAccountListPage) = apply {
            service = serviceAccountListPage.service
            params = serviceAccountListPage.params
            response = serviceAccountListPage.response
        }

        fun service(service: ServiceAccountService) = apply { this.service = service }

        /** The parameters that were used to request this page. */
        fun params(params: ServiceAccountListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: ServiceAccountListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [ServiceAccountListPage].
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
        fun build(): ServiceAccountListPage =
            ServiceAccountListPage(
                checkRequired("service", service),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ServiceAccountListPage &&
            service == other.service &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, params, response)

    override fun toString() =
        "ServiceAccountListPage{service=$service, params=$params, response=$response}"
}
