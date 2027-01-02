// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.voicesamples

import com.telnyx.sdk.core.AutoPager
import com.telnyx.sdk.core.Page
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.models.voiceclones.VoiceDesignsPaginationMeta
import com.telnyx.sdk.services.blocking.VoiceSampleService
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrDefault
import kotlin.jvm.optionals.getOrNull

/** @see VoiceSampleService.list */
class VoiceSampleListPage
private constructor(
    private val service: VoiceSampleService,
    private val params: VoiceSampleListParams,
    private val response: VoiceSampleListPageResponse,
) : Page<VoiceSampleData> {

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

    override fun nextPage(): VoiceSampleListPage = service.list(nextPageParams())

    fun autoPager(): AutoPager<VoiceSampleData> = AutoPager.from(this)

    /** The parameters that were used to request this page. */
    fun params(): VoiceSampleListParams = params

    /** The response that this page was parsed from. */
    fun response(): VoiceSampleListPageResponse = response

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [VoiceSampleListPage].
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

    /** A builder for [VoiceSampleListPage]. */
    class Builder internal constructor() {

        private var service: VoiceSampleService? = null
        private var params: VoiceSampleListParams? = null
        private var response: VoiceSampleListPageResponse? = null

        @JvmSynthetic
        internal fun from(voiceSampleListPage: VoiceSampleListPage) = apply {
            service = voiceSampleListPage.service
            params = voiceSampleListPage.params
            response = voiceSampleListPage.response
        }

        fun service(service: VoiceSampleService) = apply { this.service = service }

        /** The parameters that were used to request this page. */
        fun params(params: VoiceSampleListParams) = apply { this.params = params }

        /** The response that this page was parsed from. */
        fun response(response: VoiceSampleListPageResponse) = apply { this.response = response }

        /**
         * Returns an immutable instance of [VoiceSampleListPage].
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
        fun build(): VoiceSampleListPage =
            VoiceSampleListPage(
                checkRequired("service", service),
                checkRequired("params", params),
                checkRequired("response", response),
            )
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is VoiceSampleListPage &&
            service == other.service &&
            params == other.params &&
            response == other.response
    }

    override fun hashCode(): Int = Objects.hash(service, params, response)

    override fun toString() =
        "VoiceSampleListPage{service=$service, params=$params, response=$response}"
}
