// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.actions

import com.telnyx.sdk.core.Params
import com.telnyx.sdk.core.http.QueryParams
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Lists the actions that routes declare and statements allow or deny, with the operations each
 * action covers. The catalog is the same for every organization. Search it by action ID,
 * description, or path, or filter it by product or by the path of an operation.
 *
 * Its action is `actions.read`. The organization owner can always call this endpoint. Once the
 * organization has enabled IAM, so can a user whose roles allow the action. Service account tokens
 * get `403`.
 */
class ActionListParams
private constructor(
    private val filterPath: String?,
    private val filterPathContains: String?,
    private val filterProductId: String?,
    private val filterSearch: String?,
    private val pageNumber: Long?,
    private val pageSize: Long?,
    private val additionalHeaders: com.telnyx.sdk.core.http.Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /** Keeps the actions with an operation at exactly this path. */
    fun filterPath(): Optional<String> = Optional.ofNullable(filterPath)

    /** Keeps the actions with an operation whose path contains this text. */
    fun filterPathContains(): Optional<String> = Optional.ofNullable(filterPathContains)

    /** Keeps the actions of one product. */
    fun filterProductId(): Optional<String> = Optional.ofNullable(filterProductId)

    /** Matches the action ID, its description, or the path of an operation it covers. */
    fun filterSearch(): Optional<String> = Optional.ofNullable(filterSearch)

    /** The page to return, counting from 1. */
    fun pageNumber(): Optional<Long> = Optional.ofNullable(pageNumber)

    /** The number of results per page. */
    fun pageSize(): Optional<Long> = Optional.ofNullable(pageSize)

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): com.telnyx.sdk.core.http.Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic fun none(): ActionListParams = builder().build()

        /** Returns a mutable builder for constructing an instance of [ActionListParams]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ActionListParams]. */
    class Builder internal constructor() {

        private var filterPath: String? = null
        private var filterPathContains: String? = null
        private var filterProductId: String? = null
        private var filterSearch: String? = null
        private var pageNumber: Long? = null
        private var pageSize: Long? = null
        private var additionalHeaders: com.telnyx.sdk.core.http.Headers.Builder =
            com.telnyx.sdk.core.http.Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(actionListParams: ActionListParams) = apply {
            filterPath = actionListParams.filterPath
            filterPathContains = actionListParams.filterPathContains
            filterProductId = actionListParams.filterProductId
            filterSearch = actionListParams.filterSearch
            pageNumber = actionListParams.pageNumber
            pageSize = actionListParams.pageSize
            additionalHeaders = actionListParams.additionalHeaders.toBuilder()
            additionalQueryParams = actionListParams.additionalQueryParams.toBuilder()
        }

        /** Keeps the actions with an operation at exactly this path. */
        fun filterPath(filterPath: String?) = apply { this.filterPath = filterPath }

        /** Alias for calling [Builder.filterPath] with `filterPath.orElse(null)`. */
        fun filterPath(filterPath: Optional<String>) = filterPath(filterPath.getOrNull())

        /** Keeps the actions with an operation whose path contains this text. */
        fun filterPathContains(filterPathContains: String?) = apply {
            this.filterPathContains = filterPathContains
        }

        /**
         * Alias for calling [Builder.filterPathContains] with `filterPathContains.orElse(null)`.
         */
        fun filterPathContains(filterPathContains: Optional<String>) =
            filterPathContains(filterPathContains.getOrNull())

        /** Keeps the actions of one product. */
        fun filterProductId(filterProductId: String?) = apply {
            this.filterProductId = filterProductId
        }

        /** Alias for calling [Builder.filterProductId] with `filterProductId.orElse(null)`. */
        fun filterProductId(filterProductId: Optional<String>) =
            filterProductId(filterProductId.getOrNull())

        /** Matches the action ID, its description, or the path of an operation it covers. */
        fun filterSearch(filterSearch: String?) = apply { this.filterSearch = filterSearch }

        /** Alias for calling [Builder.filterSearch] with `filterSearch.orElse(null)`. */
        fun filterSearch(filterSearch: Optional<String>) = filterSearch(filterSearch.getOrNull())

        /** The page to return, counting from 1. */
        fun pageNumber(pageNumber: Long?) = apply { this.pageNumber = pageNumber }

        /**
         * Alias for [Builder.pageNumber].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun pageNumber(pageNumber: Long) = pageNumber(pageNumber as Long?)

        /** Alias for calling [Builder.pageNumber] with `pageNumber.orElse(null)`. */
        fun pageNumber(pageNumber: Optional<Long>) = pageNumber(pageNumber.getOrNull())

        /** The number of results per page. */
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
         * Returns an immutable instance of [ActionListParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): ActionListParams =
            ActionListParams(
                filterPath,
                filterPathContains,
                filterProductId,
                filterSearch,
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
                filterPath?.let { put("filter[path]", it) }
                filterPathContains?.let { put("filter[path][contains]", it) }
                filterProductId?.let { put("filter[product_id]", it) }
                filterSearch?.let { put("filter[search]", it) }
                pageNumber?.let { put("page[number]", it.toString()) }
                pageSize?.let { put("page[size]", it.toString()) }
                putAll(additionalQueryParams)
            }
            .build()

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ActionListParams &&
            filterPath == other.filterPath &&
            filterPathContains == other.filterPathContains &&
            filterProductId == other.filterProductId &&
            filterSearch == other.filterSearch &&
            pageNumber == other.pageNumber &&
            pageSize == other.pageSize &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(
            filterPath,
            filterPathContains,
            filterProductId,
            filterSearch,
            pageNumber,
            pageSize,
            additionalHeaders,
            additionalQueryParams,
        )

    override fun toString() =
        "ActionListParams{filterPath=$filterPath, filterPathContains=$filterPathContains, filterProductId=$filterProductId, filterSearch=$filterSearch, pageNumber=$pageNumber, pageSize=$pageSize, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
