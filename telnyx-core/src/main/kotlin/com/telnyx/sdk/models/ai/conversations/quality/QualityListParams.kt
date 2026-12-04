// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.conversations.quality

import com.telnyx.sdk.core.Params
import com.telnyx.sdk.core.http.QueryParams
import java.time.OffsetDateTime
import java.time.format.DateTimeFormatter
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * List per-call quality records of AI Assistant voice calls, newest call first, filtered by
 * assistant, assistant version and the time the call ended. See
 * [Call quality signals](https://developers.telnyx.com/docs/inference/ai-insights/call-quality) for
 * definitions.
 */
class QualityListParams
private constructor(
    private val assistantId: String?,
    private val assistantVersionId: String?,
    private val endedAtGte: OffsetDateTime?,
    private val endedAtLte: OffsetDateTime?,
    private val pageNumber: Long?,
    private val pageSize: Long?,
    private val additionalHeaders: com.telnyx.sdk.core.http.Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /** Only calls handled by this assistant. */
    fun assistantId(): Optional<String> = Optional.ofNullable(assistantId)

    /** Only calls that ran this assistant version. */
    fun assistantVersionId(): Optional<String> = Optional.ofNullable(assistantVersionId)

    /** Only calls that ended at or after this time (ISO 8601). */
    fun endedAtGte(): Optional<OffsetDateTime> = Optional.ofNullable(endedAtGte)

    /** Only calls that ended at or before this time (ISO 8601). */
    fun endedAtLte(): Optional<OffsetDateTime> = Optional.ofNullable(endedAtLte)

    /** Page number (1-based). */
    fun pageNumber(): Optional<Long> = Optional.ofNullable(pageNumber)

    /** Records per page. */
    fun pageSize(): Optional<Long> = Optional.ofNullable(pageSize)

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): com.telnyx.sdk.core.http.Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic fun none(): QualityListParams = builder().build()

        /** Returns a mutable builder for constructing an instance of [QualityListParams]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [QualityListParams]. */
    class Builder internal constructor() {

        private var assistantId: String? = null
        private var assistantVersionId: String? = null
        private var endedAtGte: OffsetDateTime? = null
        private var endedAtLte: OffsetDateTime? = null
        private var pageNumber: Long? = null
        private var pageSize: Long? = null
        private var additionalHeaders: com.telnyx.sdk.core.http.Headers.Builder =
            com.telnyx.sdk.core.http.Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(qualityListParams: QualityListParams) = apply {
            assistantId = qualityListParams.assistantId
            assistantVersionId = qualityListParams.assistantVersionId
            endedAtGte = qualityListParams.endedAtGte
            endedAtLte = qualityListParams.endedAtLte
            pageNumber = qualityListParams.pageNumber
            pageSize = qualityListParams.pageSize
            additionalHeaders = qualityListParams.additionalHeaders.toBuilder()
            additionalQueryParams = qualityListParams.additionalQueryParams.toBuilder()
        }

        /** Only calls handled by this assistant. */
        fun assistantId(assistantId: String?) = apply { this.assistantId = assistantId }

        /** Alias for calling [Builder.assistantId] with `assistantId.orElse(null)`. */
        fun assistantId(assistantId: Optional<String>) = assistantId(assistantId.getOrNull())

        /** Only calls that ran this assistant version. */
        fun assistantVersionId(assistantVersionId: String?) = apply {
            this.assistantVersionId = assistantVersionId
        }

        /**
         * Alias for calling [Builder.assistantVersionId] with `assistantVersionId.orElse(null)`.
         */
        fun assistantVersionId(assistantVersionId: Optional<String>) =
            assistantVersionId(assistantVersionId.getOrNull())

        /** Only calls that ended at or after this time (ISO 8601). */
        fun endedAtGte(endedAtGte: OffsetDateTime?) = apply { this.endedAtGte = endedAtGte }

        /** Alias for calling [Builder.endedAtGte] with `endedAtGte.orElse(null)`. */
        fun endedAtGte(endedAtGte: Optional<OffsetDateTime>) = endedAtGte(endedAtGte.getOrNull())

        /** Only calls that ended at or before this time (ISO 8601). */
        fun endedAtLte(endedAtLte: OffsetDateTime?) = apply { this.endedAtLte = endedAtLte }

        /** Alias for calling [Builder.endedAtLte] with `endedAtLte.orElse(null)`. */
        fun endedAtLte(endedAtLte: Optional<OffsetDateTime>) = endedAtLte(endedAtLte.getOrNull())

        /** Page number (1-based). */
        fun pageNumber(pageNumber: Long?) = apply { this.pageNumber = pageNumber }

        /**
         * Alias for [Builder.pageNumber].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun pageNumber(pageNumber: Long) = pageNumber(pageNumber as Long?)

        /** Alias for calling [Builder.pageNumber] with `pageNumber.orElse(null)`. */
        fun pageNumber(pageNumber: Optional<Long>) = pageNumber(pageNumber.getOrNull())

        /** Records per page. */
        fun pageSize(pageSize: Long?) = apply { this.pageSize = pageSize }

        /**
         * Alias for [Builder.pageSize].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun pageSize(pageSize: Long) = pageSize(pageSize as Long?)

        /** Alias for calling [Builder.pageSize] with `pageSize.orElse(null)`. */
        fun pageSize(pageSize: Optional<Long>) = pageSize(pageSize.getOrNull())

        fun additionalHeaders(additionalHeaders: com.telnyx.sdk.core.http.Headers) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun additionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun putAdditionalHeader(name: String, value: String) = apply {
            additionalHeaders.put(name, value)
        }

        fun putAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.put(name, values)
        }

        fun putAllAdditionalHeaders(additionalHeaders: com.telnyx.sdk.core.http.Headers) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun replaceAdditionalHeaders(name: String, value: String) = apply {
            additionalHeaders.replace(name, value)
        }

        fun replaceAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.replace(name, values)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: com.telnyx.sdk.core.http.Headers) =
            apply {
                this.additionalHeaders.replaceAll(additionalHeaders)
            }

        fun replaceAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun removeAdditionalHeaders(name: String) = apply { additionalHeaders.remove(name) }

        fun removeAllAdditionalHeaders(names: Set<String>) = apply {
            additionalHeaders.removeAll(names)
        }

        fun additionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun additionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun putAdditionalQueryParam(key: String, value: String) = apply {
            additionalQueryParams.put(key, value)
        }

        fun putAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.put(key, values)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.putAll(additionalQueryParams)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.putAll(additionalQueryParams)
            }

        fun replaceAdditionalQueryParams(key: String, value: String) = apply {
            additionalQueryParams.replace(key, value)
        }

        fun replaceAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.replace(key, values)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.replaceAll(additionalQueryParams)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.replaceAll(additionalQueryParams)
            }

        fun removeAdditionalQueryParams(key: String) = apply { additionalQueryParams.remove(key) }

        fun removeAllAdditionalQueryParams(keys: Set<String>) = apply {
            additionalQueryParams.removeAll(keys)
        }

        /**
         * Returns an immutable instance of [QualityListParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): QualityListParams =
            QualityListParams(
                assistantId,
                assistantVersionId,
                endedAtGte,
                endedAtLte,
                pageNumber,
                pageSize,
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    override fun _headers(): com.telnyx.sdk.core.http.Headers = additionalHeaders

    override fun _queryParams(): QueryParams =
        QueryParams.builder()
            .apply {
                assistantId?.let { put("assistant_id", it) }
                assistantVersionId?.let { put("assistant_version_id", it) }
                endedAtGte?.let {
                    put("ended_at[gte]", DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(it))
                }
                endedAtLte?.let {
                    put("ended_at[lte]", DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(it))
                }
                pageNumber?.let { put("page[number]", it.toString()) }
                pageSize?.let { put("page[size]", it.toString()) }
                putAll(additionalQueryParams)
            }
            .build()

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is QualityListParams &&
            assistantId == other.assistantId &&
            assistantVersionId == other.assistantVersionId &&
            endedAtGte == other.endedAtGte &&
            endedAtLte == other.endedAtLte &&
            pageNumber == other.pageNumber &&
            pageSize == other.pageSize &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(
            assistantId,
            assistantVersionId,
            endedAtGte,
            endedAtLte,
            pageNumber,
            pageSize,
            additionalHeaders,
            additionalQueryParams,
        )

    override fun toString() =
        "QualityListParams{assistantId=$assistantId, assistantVersionId=$assistantVersionId, endedAtGte=$endedAtGte, endedAtLte=$endedAtLte, pageNumber=$pageNumber, pageSize=$pageSize, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
