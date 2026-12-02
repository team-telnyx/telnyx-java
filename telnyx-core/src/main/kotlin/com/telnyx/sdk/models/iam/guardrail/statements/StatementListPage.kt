// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.guardrail.statements

import com.telnyx.sdk.core.AutoPager
import com.telnyx.sdk.core.Page
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.models.iam.actions.IamPaginationMeta
import com.telnyx.sdk.services.blocking.iam.guardrail.StatementService
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrDefault
import kotlin.jvm.optionals.getOrNull

/** @see StatementService.list */
class StatementListPage
private constructor(
    private val service: StatementService,
    private val params: StatementListParams,
    private val response: StatementListPageResponse,
) : Page<IamGuardrailStatement> {

    /**
     * Delegates to [StatementListPageResponse], but gracefully handles missing data.
     *
     * @see StatementListPageResponse.data
     */
    fun data(): List<IamGuardrailStatement> =
        response._data().getOptional("data").getOrNull() ?: emptyList()

    /**
     * Delegates to [StatementListPageResponse], but gracefully handles missing data.
     *
     * @see StatementListPageResponse.meta
     */
    fun meta(): Optional<IamPaginationMeta> = response._meta().getOptional("meta")

    override fun items(): List<IamGuardrailStatement> = data()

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

    fun nextPageParams(): StatementListParams {
        val pageNumber = params.pageNumber().getOrDefault(1)
        return params.toBuilder().pageNumber(pageNumber + 1).build()
    }

    override fun nextPage(): StatementListPage = service.list(nextPageParams())

    fun autoPager(): AutoPager<IamGuardrailStatement> = AutoPager.from(this)

    /** The parameters that were used to request this page. */
    fun params(): StatementListParams = params

    /** The response that this page was parsed from. */
    fun response(): StatementListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [StatementListPage].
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

    /** A builder for [StatementListPage]. */
    class Builder internal constructor() {

        private var service: StatementService? = null
        private var params: StatementListParams? = null
        private var response: StatementListPageResponse? = null

        @JvmSynthetic
        internal fun from(statementListPage: StatementListPage) = apply {
            service = statementListPage.service
            params = statementListPage.params
            response = statementListPage.response
        }

        fun service(service: StatementService) = apply { this.service = service }

        /** The parameters that were used to request this page. */
        fun params(params: StatementListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: StatementListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [StatementListPage].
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
        fun build(): StatementListPage =
            StatementListPage(
                checkRequired("service", service),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is StatementListPage &&
            service == other.service &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, params, response)

    override fun toString() =
        "StatementListPage{service=$service, params=$params, response=$response}"
}
