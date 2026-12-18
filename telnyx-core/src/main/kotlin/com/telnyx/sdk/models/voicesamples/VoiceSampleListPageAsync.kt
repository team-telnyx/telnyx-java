// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.voicesamples

import com.telnyx.sdk.core.AutoPagerAsync
import com.telnyx.sdk.core.PageAsync
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.models.voiceclones.VoiceDesignsPaginationMeta
import com.telnyx.sdk.services.async.VoiceSampleServiceAsync
import java.util.Objects
import java.util.Optional
import java.util.concurrent.CompletableFuture
import java.util.concurrent.Executor
import kotlin.jvm.optionals.getOrDefault
import kotlin.jvm.optionals.getOrNull

/** @see VoiceSampleServiceAsync.list */
class VoiceSampleListPageAsync
private constructor(
    private val service: VoiceSampleServiceAsync,
    private val streamHandlerExecutor: Executor,
    private val params: VoiceSampleListParams,
    private val response: VoiceSampleListPageResponse,
) : PageAsync<VoiceSampleData> {

    /**
     * Delegates to [VoiceSampleListPageResponse], but gracefully handles missing data.
     *
     * @see VoiceSampleListPageResponse.data
     */
    fun data(): List<VoiceSampleData> =
        response._data().getOptional("data").getOrNull() ?: emptyList()

    /**
     * Delegates to [VoiceSampleListPageResponse], but gracefully handles missing data.
     *
     * @see VoiceSampleListPageResponse.meta
     */
    fun meta(): Optional<VoiceDesignsPaginationMeta> = response._meta().getOptional("meta")

    override fun items(): List<VoiceSampleData> = data()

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

    fun nextPageParams(): VoiceSampleListParams {
        val pageNumber = params.pageNumber().getOrDefault(1)
        return params.toBuilder().pageNumber(pageNumber + 1).build()
    }

    override fun nextPage(): CompletableFuture<VoiceSampleListPageAsync> =
        service.list(nextPageParams())

    fun autoPager(): AutoPagerAsync<VoiceSampleData> =
        AutoPagerAsync.from(this, streamHandlerExecutor)

    /** The parameters that were used to request this page. */
    fun params(): VoiceSampleListParams = params

    /** The response that this page was parsed from. */
    fun response(): VoiceSampleListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [VoiceSampleListPageAsync].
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

    /** A builder for [VoiceSampleListPageAsync]. */
    class Builder internal constructor() {

        private var service: VoiceSampleServiceAsync? = null
        private var streamHandlerExecutor: Executor? = null
        private var params: VoiceSampleListParams? = null
        private var response: VoiceSampleListPageResponse? = null

        @JvmSynthetic
        internal fun from(voiceSampleListPageAsync: VoiceSampleListPageAsync) = apply {
            service = voiceSampleListPageAsync.service
            streamHandlerExecutor = voiceSampleListPageAsync.streamHandlerExecutor
            params = voiceSampleListPageAsync.params
            response = voiceSampleListPageAsync.response
        }

        fun service(service: VoiceSampleServiceAsync) = apply { this.service = service }

        fun streamHandlerExecutor(streamHandlerExecutor: Executor) = apply {
            this.streamHandlerExecutor = streamHandlerExecutor
        }

        /** The parameters that were used to request this page. */
        fun params(params: VoiceSampleListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: VoiceSampleListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [VoiceSampleListPageAsync].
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
        fun build(): VoiceSampleListPageAsync =
            VoiceSampleListPageAsync(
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

        return other is VoiceSampleListPageAsync &&
            service == other.service &&
            streamHandlerExecutor == other.streamHandlerExecutor &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, streamHandlerExecutor, params, response)

    override fun toString() =
        "VoiceSampleListPageAsync{service=$service, streamHandlerExecutor=$streamHandlerExecutor, params=$params, response=$response}"
}
