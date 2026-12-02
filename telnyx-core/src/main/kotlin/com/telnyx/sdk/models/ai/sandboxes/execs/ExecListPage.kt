// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.sandboxes.execs

import com.telnyx.sdk.core.AutoPager
import com.telnyx.sdk.core.Page
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.models.ai.SandboxesMeta
import com.telnyx.sdk.services.blocking.ai.sandboxes.ExecService
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrDefault
import kotlin.jvm.optionals.getOrNull

/** @see ExecService.list */
class ExecListPage
private constructor(
    private val service: ExecService,
    private val params: ExecListParams,
    private val response: ExecListPageResponse,
) : Page<Exec> {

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

    override fun nextPage(): ExecListPage = service.list(nextPageParams())

    fun autoPager(): AutoPager<Exec> = AutoPager.from(this)

    /** The parameters that were used to request this page. */
    fun params(): ExecListParams = params

    /** The response that this page was parsed from. */
    fun response(): ExecListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [ExecListPage].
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

    /** A builder for [ExecListPage]. */
    class Builder internal constructor() {

        private var service: ExecService? = null
        private var params: ExecListParams? = null
        private var response: ExecListPageResponse? = null

        @JvmSynthetic
        internal fun from(execListPage: ExecListPage) = apply {
            service = execListPage.service
            params = execListPage.params
            response = execListPage.response
        }

        fun service(service: ExecService) = apply { this.service = service }

        /** The parameters that were used to request this page. */
        fun params(params: ExecListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: ExecListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [ExecListPage].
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
        fun build(): ExecListPage =
            ExecListPage(
                checkRequired("service", service),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ExecListPage &&
            service == other.service &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, params, response)

    override fun toString() = "ExecListPage{service=$service, params=$params, response=$response}"
}
