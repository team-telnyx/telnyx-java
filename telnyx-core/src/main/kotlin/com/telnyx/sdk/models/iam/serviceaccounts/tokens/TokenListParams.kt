// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.serviceaccounts.tokens

import com.fasterxml.jackson.annotation.JsonCreator
import com.telnyx.sdk.core.Enum
import com.telnyx.sdk.core.JsonField
import com.telnyx.sdk.core.Params
import com.telnyx.sdk.core.http.QueryParams
import com.telnyx.sdk.core.toImmutable
import com.telnyx.sdk.errors.TelnyxInvalidDataException
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Lists a service account's tokens, newest first, without their values. Deleted tokens are not
 * listed.
 *
 * Its action is `service_account_tokens.read`. The organization owner can always call this
 * endpoint. Once the organization has enabled IAM, so can a user whose roles allow the action.
 * Service account tokens get `403`.
 */
class TokenListParams
private constructor(
    private val id: String?,
    private val filterNameContains: String?,
    private val filterStatus: List<FilterStatus>?,
    private val filterTagsOverlaps: List<String>?,
    private val filterUsed: Boolean?,
    private val pageNumber: Long?,
    private val pageSize: Long?,
    private val additionalHeaders: com.telnyx.sdk.core.http.Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun id(): Optional<String> = Optional.ofNullable(id)

    /** Keeps the tokens whose name contains this text, without regard to case. */
    fun filterNameContains(): Optional<String> = Optional.ofNullable(filterNameContains)

    /** Keeps the tokens with these statuses. One value, or several separated by commas. */
    fun filterStatus(): Optional<List<FilterStatus>> = Optional.ofNullable(filterStatus)

    /** Keeps the tokens with at least one of these tags. Repeat the parameter for each tag. */
    fun filterTagsOverlaps(): Optional<List<String>> = Optional.ofNullable(filterTagsOverlaps)

    /**
     * `true` keeps the tokens that have authenticated a request, and `false` the tokens never used.
     */
    fun filterUsed(): Optional<Boolean> = Optional.ofNullable(filterUsed)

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

        @JvmStatic fun none(): TokenListParams = builder().build()

        /** Returns a mutable builder for constructing an instance of [TokenListParams]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [TokenListParams]. */
    class Builder internal constructor() {

        private var id: String? = null
        private var filterNameContains: String? = null
        private var filterStatus: MutableList<FilterStatus>? = null
        private var filterTagsOverlaps: MutableList<String>? = null
        private var filterUsed: Boolean? = null
        private var pageNumber: Long? = null
        private var pageSize: Long? = null
        private var additionalHeaders: com.telnyx.sdk.core.http.Headers.Builder =
            com.telnyx.sdk.core.http.Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(tokenListParams: TokenListParams) = apply {
            id = tokenListParams.id
            filterNameContains = tokenListParams.filterNameContains
            filterStatus = tokenListParams.filterStatus?.toMutableList()
            filterTagsOverlaps = tokenListParams.filterTagsOverlaps?.toMutableList()
            filterUsed = tokenListParams.filterUsed
            pageNumber = tokenListParams.pageNumber
            pageSize = tokenListParams.pageSize
            additionalHeaders = tokenListParams.additionalHeaders.toBuilder()
            additionalQueryParams = tokenListParams.additionalQueryParams.toBuilder()
        }

        fun id(id: String?) = apply { this.id = id }

        /** Alias for calling [Builder.id] with `id.orElse(null)`. */
        fun id(id: Optional<String>) = id(id.getOrNull())

        /** Keeps the tokens whose name contains this text, without regard to case. */
        fun filterNameContains(filterNameContains: String?) = apply {
            this.filterNameContains = filterNameContains
        }

        /**
         * Alias for calling [Builder.filterNameContains] with `filterNameContains.orElse(null)`.
         */
        fun filterNameContains(filterNameContains: Optional<String>) =
            filterNameContains(filterNameContains.getOrNull())

        /** Keeps the tokens with these statuses. One value, or several separated by commas. */
        fun filterStatus(filterStatus: List<FilterStatus>?) = apply {
            this.filterStatus = filterStatus?.toMutableList()
        }

        /** Alias for calling [Builder.filterStatus] with `filterStatus.orElse(null)`. */
        fun filterStatus(filterStatus: Optional<List<FilterStatus>>) =
            filterStatus(filterStatus.getOrNull())

        /**
         * Adds a single [FilterStatus] to [Builder.filterStatus].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addFilterStatus(filterStatus: FilterStatus) = apply {
            this.filterStatus = (this.filterStatus ?: mutableListOf()).apply { add(filterStatus) }
        }

        /** Keeps the tokens with at least one of these tags. Repeat the parameter for each tag. */
        fun filterTagsOverlaps(filterTagsOverlaps: List<String>?) = apply {
            this.filterTagsOverlaps = filterTagsOverlaps?.toMutableList()
        }

        /**
         * Alias for calling [Builder.filterTagsOverlaps] with `filterTagsOverlaps.orElse(null)`.
         */
        fun filterTagsOverlaps(filterTagsOverlaps: Optional<List<String>>) =
            filterTagsOverlaps(filterTagsOverlaps.getOrNull())

        /**
         * Adds a single [String] to [filterTagsOverlaps].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addFilterTagsOverlap(filterTagsOverlap: String) = apply {
            filterTagsOverlaps =
                (filterTagsOverlaps ?: mutableListOf()).apply { add(filterTagsOverlap) }
        }

        /**
         * `true` keeps the tokens that have authenticated a request, and `false` the tokens never
         * used.
         */
        fun filterUsed(filterUsed: Boolean?) = apply { this.filterUsed = filterUsed }

        /**
         * Alias for [Builder.filterUsed].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun filterUsed(filterUsed: Boolean) = filterUsed(filterUsed as Boolean?)

        /** Alias for calling [Builder.filterUsed] with `filterUsed.orElse(null)`. */
        fun filterUsed(filterUsed: Optional<Boolean>) = filterUsed(filterUsed.getOrNull())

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
         * Returns an immutable instance of [TokenListParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): TokenListParams =
            TokenListParams(
                id,
                filterNameContains,
                filterStatus?.toImmutable(),
                filterTagsOverlaps?.toImmutable(),
                filterUsed,
                pageNumber,
                pageSize,
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> id ?: ""
            else -> ""
        }

    override fun _headers(): com.telnyx.sdk.core.http.Headers = additionalHeaders

    override fun _queryParams(): QueryParams =
        QueryParams.builder()
            .apply {
                filterNameContains?.let { put("filter[name][contains]", it) }
                filterStatus?.let { put("filter[status]", it.joinToString(",") { it.toString() }) }
                filterTagsOverlaps?.let { put("filter[tags][overlaps]", it.joinToString(",")) }
                filterUsed?.let { put("filter[used]", it.toString()) }
                pageNumber?.let { put("page[number]", it.toString()) }
                pageSize?.let { put("page[size]", it.toString()) }
                putAll(additionalQueryParams)
            }
            .build()

    class FilterStatus @JsonCreator private constructor(private val value: JsonField<String>) :
        Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            @JvmField val ACTIVE = of("active")

            @JvmField val INACTIVE = of("inactive")

            @JvmField val EXPIRED = of("expired")

            @JvmStatic fun of(value: String) = FilterStatus(JsonField.of(value))
        }

        /** An enum containing [FilterStatus]'s known values. */
        enum class Known {
            ACTIVE,
            INACTIVE,
            EXPIRED,
        }

        /**
         * An enum containing [FilterStatus]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [FilterStatus] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            ACTIVE,
            INACTIVE,
            EXPIRED,
            /**
             * An enum member indicating that [FilterStatus] was instantiated with an unknown value.
             */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                ACTIVE -> Value.ACTIVE
                INACTIVE -> Value.INACTIVE
                EXPIRED -> Value.EXPIRED
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws TelnyxInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                ACTIVE -> Known.ACTIVE
                INACTIVE -> Known.INACTIVE
                EXPIRED -> Known.EXPIRED
                else -> throw TelnyxInvalidDataException("Unknown FilterStatus: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws TelnyxInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asString(): String =
            _value().asString().orElseThrow { TelnyxInvalidDataException("Value is not a String") }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws TelnyxInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): FilterStatus = apply {
            if (validated) {
                return@apply
            }

            known()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: TelnyxInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is FilterStatus && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is TokenListParams &&
            id == other.id &&
            filterNameContains == other.filterNameContains &&
            filterStatus == other.filterStatus &&
            filterTagsOverlaps == other.filterTagsOverlaps &&
            filterUsed == other.filterUsed &&
            pageNumber == other.pageNumber &&
            pageSize == other.pageSize &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(
            id,
            filterNameContains,
            filterStatus,
            filterTagsOverlaps,
            filterUsed,
            pageNumber,
            pageSize,
            additionalHeaders,
            additionalQueryParams,
        )

    override fun toString() =
        "TokenListParams{id=$id, filterNameContains=$filterNameContains, filterStatus=$filterStatus, filterTagsOverlaps=$filterTagsOverlaps, filterUsed=$filterUsed, pageNumber=$pageNumber, pageSize=$pageSize, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
