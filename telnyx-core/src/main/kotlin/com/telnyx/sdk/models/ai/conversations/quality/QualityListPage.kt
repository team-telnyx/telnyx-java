// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.conversations.quality

import com.telnyx.sdk.core.AutoPager
import com.telnyx.sdk.core.Page
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.models.ai.assistants.deleted.InferenceEmbeddingMeta
import com.telnyx.sdk.services.blocking.ai.conversations.QualityService
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrDefault
import kotlin.jvm.optionals.getOrNull

/** @see QualityService.list */
class QualityListPage
private constructor(
    private val service: QualityService,
    private val params: QualityListParams,
    private val response: QualityListPageResponse,
) : Page<ConversationQuality> {

    /**
     * Delegates to [QualityListPageResponse], but gracefully handles missing data.
     *
     * @see QualityListPageResponse.data
     */
    fun data(): List<ConversationQuality> =
        response._data().getOptional("data").getOrNull() ?: emptyList()

    /**
     * Delegates to [QualityListPageResponse], but gracefully handles missing data.
     *
     * @see QualityListPageResponse.meta
     */
    fun meta(): Optional<InferenceEmbeddingMeta> = response._meta().getOptional("meta")

    override fun items(): List<ConversationQuality> = data()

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

    fun nextPageParams(): QualityListParams {
        val pageNumber = params.pageNumber().getOrDefault(1)
        return params.toBuilder().pageNumber(pageNumber + 1).build()
    }

    override fun nextPage(): QualityListPage = service.list(nextPageParams())

    fun autoPager(): AutoPager<ConversationQuality> = AutoPager.from(this)

    /** The parameters that were used to request this page. */
    fun params(): QualityListParams = params

    /** The response that this page was parsed from. */
    fun response(): QualityListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [QualityListPage].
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

    /** A builder for [QualityListPage]. */
    class Builder internal constructor() {

        private var service: QualityService? = null
        private var params: QualityListParams? = null
        private var response: QualityListPageResponse? = null

        @JvmSynthetic
        internal fun from(qualityListPage: QualityListPage) = apply {
            service = qualityListPage.service
            params = qualityListPage.params
            response = qualityListPage.response
        }

        fun service(service: QualityService) = apply { this.service = service }

        /** The parameters that were used to request this page. */
        fun params(params: QualityListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: QualityListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [QualityListPage].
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
        fun build(): QualityListPage =
            QualityListPage(
                checkRequired("service", service),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is QualityListPage &&
            service == other.service &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, params, response)

    override fun toString() =
        "QualityListPage{service=$service, params=$params, response=$response}"
}
