// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.sandboxes

import com.telnyx.sdk.core.AutoPager
import com.telnyx.sdk.core.Page
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.models.ai.SandboxesMeta
import com.telnyx.sdk.services.blocking.ai.SandboxService
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrDefault
import kotlin.jvm.optionals.getOrNull

/** @see SandboxService.list */
class SandboxListPage
private constructor(
    private val service: SandboxService,
    private val params: SandboxListParams,
    private val response: SandboxListPageResponse,
) : Page<Sandbox> {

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

    override fun nextPage(): SandboxListPage = service.list(nextPageParams())

    fun autoPager(): AutoPager<Sandbox> = AutoPager.from(this)

    /** The parameters that were used to request this page. */
    fun params(): SandboxListParams = params

    /** The response that this page was parsed from. */
    fun response(): SandboxListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [SandboxListPage].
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

    /** A builder for [SandboxListPage]. */
    class Builder internal constructor() {

        private var service: SandboxService? = null
        private var params: SandboxListParams? = null
        private var response: SandboxListPageResponse? = null

        @JvmSynthetic
        internal fun from(sandboxListPage: SandboxListPage) = apply {
            service = sandboxListPage.service
            params = sandboxListPage.params
            response = sandboxListPage.response
        }

        fun service(service: SandboxService) = apply { this.service = service }

        /** The parameters that were used to request this page. */
        fun params(params: SandboxListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: SandboxListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [SandboxListPage].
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
        fun build(): SandboxListPage =
            SandboxListPage(
                checkRequired("service", service),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is SandboxListPage &&
            service == other.service &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, params, response)

    override fun toString() =
        "SandboxListPage{service=$service, params=$params, response=$response}"
}
