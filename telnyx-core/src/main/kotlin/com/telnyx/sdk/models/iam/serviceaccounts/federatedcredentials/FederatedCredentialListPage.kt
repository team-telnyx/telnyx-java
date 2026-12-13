// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.serviceaccounts.federatedcredentials

import com.telnyx.sdk.core.AutoPager
import com.telnyx.sdk.core.Page
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.models.iam.actions.IamPaginationMeta
import com.telnyx.sdk.services.blocking.iam.serviceaccounts.FederatedCredentialService
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrDefault
import kotlin.jvm.optionals.getOrNull

/** @see FederatedCredentialService.list */
class FederatedCredentialListPage
private constructor(
    private val service: FederatedCredentialService,
    private val params: FederatedCredentialListParams,
    private val response: FederatedCredentialListPageResponse,
) : Page<IamServiceAccountFederatedCredential> {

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

    override fun nextPage(): FederatedCredentialListPage = service.list(nextPageParams())

    fun autoPager(): AutoPager<IamServiceAccountFederatedCredential> = AutoPager.from(this)

    /** The parameters that were used to request this page. */
    fun params(): FederatedCredentialListParams = params

    /** The response that this page was parsed from. */
    fun response(): FederatedCredentialListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [FederatedCredentialListPage].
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

    /** A builder for [FederatedCredentialListPage]. */
    class Builder internal constructor() {

        private var service: FederatedCredentialService? = null
        private var params: FederatedCredentialListParams? = null
        private var response: FederatedCredentialListPageResponse? = null

        @JvmSynthetic
        internal fun from(federatedCredentialListPage: FederatedCredentialListPage) = apply {
            service = federatedCredentialListPage.service
            params = federatedCredentialListPage.params
            response = federatedCredentialListPage.response
        }

        fun service(service: FederatedCredentialService) = apply { this.service = service }

        /** The parameters that were used to request this page. */
        fun params(params: FederatedCredentialListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: FederatedCredentialListPageResponse) = apply {
            this.response = response
        }

        /**
         * Returns an immutable instance of [FederatedCredentialListPage].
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
        fun build(): FederatedCredentialListPage =
            FederatedCredentialListPage(
                checkRequired("service", service),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is FederatedCredentialListPage &&
            service == other.service &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, params, response)

    override fun toString() =
        "FederatedCredentialListPage{service=$service, params=$params, response=$response}"
}
