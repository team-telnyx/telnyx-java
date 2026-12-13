// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.grants

import com.fasterxml.jackson.annotation.JsonCreator
import com.telnyx.sdk.core.Enum
import com.telnyx.sdk.core.JsonField
import com.telnyx.sdk.core.Params
import com.telnyx.sdk.core.http.QueryParams
import com.telnyx.sdk.errors.TelnyxInvalidDataException
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Lists the organization's grants, newest first. Filter by role to see who holds it, or by
 * principal to see the roles a user or a service account holds.
 *
 * Its action is `iam_grants.read`. The organization owner can always call this endpoint. Once the
 * organization has enabled IAM, so can a user whose roles allow the action. Service account tokens
 * get `403`.
 */
class GrantListParams
private constructor(
    private val filterPrincipalId: String?,
    private val filterPrincipalType: FilterPrincipalType?,
    private val filterRoleId: String?,
    private val pageNumber: Long?,
    private val pageSize: Long?,
    private val additionalHeaders: com.telnyx.sdk.core.http.Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /** Keeps the grants to this user or service account. */
    fun filterPrincipalId(): Optional<String> = Optional.ofNullable(filterPrincipalId)

    /** Keep grants for this principal type: `user`, `service_account`, or `group`. */
    fun filterPrincipalType(): Optional<FilterPrincipalType> =
        Optional.ofNullable(filterPrincipalType)

    /** Keeps the grants of this role. */
    fun filterRoleId(): Optional<String> = Optional.ofNullable(filterRoleId)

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

        @JvmStatic fun none(): GrantListParams = builder().build()

        /** Returns a mutable builder for constructing an instance of [GrantListParams]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [GrantListParams]. */
    class Builder internal constructor() {

        private var filterPrincipalId: String? = null
        private var filterPrincipalType: FilterPrincipalType? = null
        private var filterRoleId: String? = null
        private var pageNumber: Long? = null
        private var pageSize: Long? = null
        private var additionalHeaders: com.telnyx.sdk.core.http.Headers.Builder =
            com.telnyx.sdk.core.http.Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(grantListParams: GrantListParams) = apply {
            filterPrincipalId = grantListParams.filterPrincipalId
            filterPrincipalType = grantListParams.filterPrincipalType
            filterRoleId = grantListParams.filterRoleId
            pageNumber = grantListParams.pageNumber
            pageSize = grantListParams.pageSize
            additionalHeaders = grantListParams.additionalHeaders.toBuilder()
            additionalQueryParams = grantListParams.additionalQueryParams.toBuilder()
        }

        /** Keeps the grants to this user or service account. */
        fun filterPrincipalId(filterPrincipalId: String?) = apply {
            this.filterPrincipalId = filterPrincipalId
        }

        /** Alias for calling [Builder.filterPrincipalId] with `filterPrincipalId.orElse(null)`. */
        fun filterPrincipalId(filterPrincipalId: Optional<String>) =
            filterPrincipalId(filterPrincipalId.getOrNull())

        /** Keep grants for this principal type: `user`, `service_account`, or `group`. */
        fun filterPrincipalType(filterPrincipalType: FilterPrincipalType?) = apply {
            this.filterPrincipalType = filterPrincipalType
        }

        /**
         * Alias for calling [Builder.filterPrincipalType] with `filterPrincipalType.orElse(null)`.
         */
        fun filterPrincipalType(filterPrincipalType: Optional<FilterPrincipalType>) =
            filterPrincipalType(filterPrincipalType.getOrNull())

        /** Keeps the grants of this role. */
        fun filterRoleId(filterRoleId: String?) = apply { this.filterRoleId = filterRoleId }

        /** Alias for calling [Builder.filterRoleId] with `filterRoleId.orElse(null)`. */
        fun filterRoleId(filterRoleId: Optional<String>) = filterRoleId(filterRoleId.getOrNull())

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
         * Returns an immutable instance of [GrantListParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): GrantListParams =
            GrantListParams(
                filterPrincipalId,
                filterPrincipalType,
                filterRoleId,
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
                filterPrincipalId?.let { put("filter[principal_id]", it) }
                filterPrincipalType?.let { put("filter[principal_type]", it.toString()) }
                filterRoleId?.let { put("filter[role_id]", it) }
                pageNumber?.let { put("page[number]", it.toString()) }
                pageSize?.let { put("page[size]", it.toString()) }
                putAll(additionalQueryParams)
            }
            .build()

    /** Keep grants for this principal type: `user`, `service_account`, or `group`. */
    class FilterPrincipalType
    @JsonCreator
    private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val USER = of("user")

            @JvmField val SERVICE_ACCOUNT = of("service_account")

            @JvmField val GROUP = of("group")

            @JvmStatic fun of(value: String) = FilterPrincipalType(JsonField.of(value))
        }

        /** An enum containing [FilterPrincipalType]'s known values. */
        enum class Known {
            USER,
            SERVICE_ACCOUNT,
            GROUP,
        }

        /**
         * An enum containing [FilterPrincipalType]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [FilterPrincipalType] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            USER,
            SERVICE_ACCOUNT,
            GROUP,
            /**
             * An enum member indicating that [FilterPrincipalType] was instantiated with an unknown
             * value.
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
                USER -> Value.USER
                SERVICE_ACCOUNT -> Value.SERVICE_ACCOUNT
                GROUP -> Value.GROUP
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
                USER -> Known.USER
                SERVICE_ACCOUNT -> Known.SERVICE_ACCOUNT
                GROUP -> Known.GROUP
                else -> throw TelnyxInvalidDataException("Unknown FilterPrincipalType: $value")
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
        fun validate(): FilterPrincipalType = apply {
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

            return other is FilterPrincipalType && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is GrantListParams &&
            filterPrincipalId == other.filterPrincipalId &&
            filterPrincipalType == other.filterPrincipalType &&
            filterRoleId == other.filterRoleId &&
            pageNumber == other.pageNumber &&
            pageSize == other.pageSize &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(
            filterPrincipalId,
            filterPrincipalType,
            filterRoleId,
            pageNumber,
            pageSize,
            additionalHeaders,
            additionalQueryParams,
        )

    override fun toString() =
        "GrantListParams{filterPrincipalId=$filterPrincipalId, filterPrincipalType=$filterPrincipalType, filterRoleId=$filterRoleId, pageNumber=$pageNumber, pageSize=$pageSize, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
