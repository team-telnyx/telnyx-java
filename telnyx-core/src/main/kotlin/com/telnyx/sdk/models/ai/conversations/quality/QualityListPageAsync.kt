// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.conversations.quality

import com.telnyx.sdk.core.AutoPagerAsync
import com.telnyx.sdk.core.PageAsync
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.models.ai.assistants.deleted.InferenceEmbeddingMeta
import com.telnyx.sdk.services.async.ai.conversations.QualityServiceAsync
import java.util.Objects
import java.util.Optional
import java.util.concurrent.CompletableFuture
import java.util.concurrent.Executor
import kotlin.jvm.optionals.getOrDefault
import kotlin.jvm.optionals.getOrNull

/** @see QualityServiceAsync.list */
class QualityListPageAsync
private constructor(
    private val service: QualityServiceAsync,
    private val streamHandlerExecutor: Executor,
    private val params: QualityListParams,
    private val response: QualityListPageResponse,
) : PageAsync<ConversationQuality> {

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

    override fun nextPage(): CompletableFuture<QualityListPageAsync> =
        service.list(nextPageParams())

    fun autoPager(): AutoPagerAsync<ConversationQuality> =
        AutoPagerAsync.from(this, streamHandlerExecutor)

    /** The parameters that were used to request this page. */
    fun params(): QualityListParams = params

    /** The response that this page was parsed from. */
    fun response(): QualityListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [QualityListPageAsync].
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

    /** A builder for [QualityListPageAsync]. */
    class Builder internal constructor() {

        private var service: QualityServiceAsync? = null
        private var streamHandlerExecutor: Executor? = null
        private var params: QualityListParams? = null
        private var response: QualityListPageResponse? = null

        @JvmSynthetic
        internal fun from(qualityListPageAsync: QualityListPageAsync) = apply {
            service = qualityListPageAsync.service
            streamHandlerExecutor = qualityListPageAsync.streamHandlerExecutor
            params = qualityListPageAsync.params
            response = qualityListPageAsync.response
        }

        fun service(service: QualityServiceAsync) = apply { this.service = service }

        fun streamHandlerExecutor(streamHandlerExecutor: Executor) = apply {
            this.streamHandlerExecutor = streamHandlerExecutor
        }

        /** The parameters that were used to request this page. */
        fun params(params: QualityListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: QualityListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [QualityListPageAsync].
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
        fun build(): QualityListPageAsync =
            QualityListPageAsync(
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

        return other is QualityListPageAsync &&
            service == other.service &&
            streamHandlerExecutor == other.streamHandlerExecutor &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, streamHandlerExecutor, params, response)

    override fun toString() =
        "QualityListPageAsync{service=$service, streamHandlerExecutor=$streamHandlerExecutor, params=$params, response=$response}"
}
