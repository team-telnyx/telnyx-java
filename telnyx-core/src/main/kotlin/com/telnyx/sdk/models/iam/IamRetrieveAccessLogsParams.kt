// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam

import com.fasterxml.jackson.annotation.JsonCreator
import com.telnyx.sdk.core.Enum
import com.telnyx.sdk.core.JsonField
import com.telnyx.sdk.core.Params
import com.telnyx.sdk.core.http.QueryParams
import com.telnyx.sdk.core.toImmutable
import com.telnyx.sdk.errors.TelnyxInvalidDataException
import java.time.OffsetDateTime
import java.time.format.DateTimeFormatter
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Lists the organization's requests that IAM allowed or denied, oldest first, with the action each
 * needed, the decision, the reason, and the roles behind it. Requests IAM does not decide are not
 * listed. The organization owner's requests appear only when IAM refuses them, and an organization
 * that has not enabled IAM has entries only for the seven actions a signed-in user always keeps,
 * apart from requests sent into it from a manager organization.
 *
 * A request sent into a managed organization with `X-Managed-Account-Id` is decided for its sender
 * but listed in the managed organization's access logs, with the managed organization's ID as
 * `user_id`. For such a request, the sender's organization lists only a refused
 * `managed_account.impersonate`.
 *
 * The time range runs from `start_time` to `end_time` and spans at most 14 days. `end_time`
 * defaults to now, and `start_time` to 14 days before `end_time`. Pages hold up to 500 entries, 249
 * by default. Pass `metadata.cursors.after` as `page[after]` to get the next page.
 *
 * Its action is `iam_access_logs.read`. The organization owner can always call this endpoint. Once
 * the organization has enabled IAM, so can a user whose roles allow the action. Service account
 * tokens get `403`.
 */
class IamRetrieveAccessLogsParams
private constructor(
    private val endTime: OffsetDateTime?,
    private val filterAction: List<String>?,
    private val filterCredId: List<String>?,
    private val filterDecisionReason: List<String>?,
    private val filterDecision: FilterDecision?,
    private val filterRequestId: List<String>?,
    private val filterRoleId: List<String>?,
    private val filterServiceAccountId: List<String>?,
    private val filterUserId: List<String>?,
    private val pageAfter: String?,
    private val pageSize: Long?,
    private val startTime: OffsetDateTime?,
    private val additionalHeaders: com.telnyx.sdk.core.http.Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /** The end of the time range, in ISO 8601. Defaults to now. */
    fun endTime(): Optional<OffsetDateTime> = Optional.ofNullable(endTime)

    /** Keeps the entries for these actions. One value, or several separated by commas. */
    fun filterAction(): Optional<List<String>> = Optional.ofNullable(filterAction)

    /**
     * Keeps the requests made with these credentials, such as an API key ID. One value, or several
     * separated by commas.
     */
    fun filterCredId(): Optional<List<String>> = Optional.ofNullable(filterCredId)

    /** Keeps the entries with these reasons. One value, or several separated by commas. */
    fun filterDecisionReason(): Optional<List<String>> = Optional.ofNullable(filterDecisionReason)

    /** Keeps the allowed or the refused requests. */
    fun filterDecision(): Optional<FilterDecision> = Optional.ofNullable(filterDecision)

    /** Keeps the entries of these requests. One value, or several separated by commas. */
    fun filterRequestId(): Optional<List<String>> = Optional.ofNullable(filterRequestId)

    /**
     * Keeps the entries where these roles allowed or denied the request. One value, or several
     * separated by commas.
     */
    fun filterRoleId(): Optional<List<String>> = Optional.ofNullable(filterRoleId)

    /** Keeps the requests of these service accounts. One value, or several separated by commas. */
    fun filterServiceAccountId(): Optional<List<String>> =
        Optional.ofNullable(filterServiceAccountId)

    /** Keeps the requests of these users. One value, or several separated by commas. */
    fun filterUserId(): Optional<List<String>> = Optional.ofNullable(filterUserId)

    /** The cursor of the next page, from `metadata.cursors.after`. */
    fun pageAfter(): Optional<String> = Optional.ofNullable(pageAfter)

    /** The number of entries per page. */
    fun pageSize(): Optional<Long> = Optional.ofNullable(pageSize)

    /** The start of the time range, in ISO 8601. Defaults to 14 days before `end_time`. */
    fun startTime(): Optional<OffsetDateTime> = Optional.ofNullable(startTime)

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): com.telnyx.sdk.core.http.Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic fun none(): IamRetrieveAccessLogsParams = builder().build()

        /**
         * Returns a mutable builder for constructing an instance of [IamRetrieveAccessLogsParams].
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [IamRetrieveAccessLogsParams]. */
    class Builder internal constructor() {

        private var endTime: OffsetDateTime? = null
        private var filterAction: MutableList<String>? = null
        private var filterCredId: MutableList<String>? = null
        private var filterDecisionReason: MutableList<String>? = null
        private var filterDecision: FilterDecision? = null
        private var filterRequestId: MutableList<String>? = null
        private var filterRoleId: MutableList<String>? = null
        private var filterServiceAccountId: MutableList<String>? = null
        private var filterUserId: MutableList<String>? = null
        private var pageAfter: String? = null
        private var pageSize: Long? = null
        private var startTime: OffsetDateTime? = null
        private var additionalHeaders: com.telnyx.sdk.core.http.Headers.Builder =
            com.telnyx.sdk.core.http.Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(iamRetrieveAccessLogsParams: IamRetrieveAccessLogsParams) = apply {
            endTime = iamRetrieveAccessLogsParams.endTime
            filterAction = iamRetrieveAccessLogsParams.filterAction?.toMutableList()
            filterCredId = iamRetrieveAccessLogsParams.filterCredId?.toMutableList()
            filterDecisionReason = iamRetrieveAccessLogsParams.filterDecisionReason?.toMutableList()
            filterDecision = iamRetrieveAccessLogsParams.filterDecision
            filterRequestId = iamRetrieveAccessLogsParams.filterRequestId?.toMutableList()
            filterRoleId = iamRetrieveAccessLogsParams.filterRoleId?.toMutableList()
            filterServiceAccountId =
                iamRetrieveAccessLogsParams.filterServiceAccountId?.toMutableList()
            filterUserId = iamRetrieveAccessLogsParams.filterUserId?.toMutableList()
            pageAfter = iamRetrieveAccessLogsParams.pageAfter
            pageSize = iamRetrieveAccessLogsParams.pageSize
            startTime = iamRetrieveAccessLogsParams.startTime
            additionalHeaders = iamRetrieveAccessLogsParams.additionalHeaders.toBuilder()
            additionalQueryParams = iamRetrieveAccessLogsParams.additionalQueryParams.toBuilder()
        }

        /** The end of the time range, in ISO 8601. Defaults to now. */
        fun endTime(endTime: OffsetDateTime?) = apply { this.endTime = endTime }

        /** Alias for calling [Builder.endTime] with `endTime.orElse(null)`. */
        fun endTime(endTime: Optional<OffsetDateTime>) = endTime(endTime.getOrNull())

        /** Keeps the entries for these actions. One value, or several separated by commas. */
        fun filterAction(filterAction: List<String>?) = apply {
            this.filterAction = filterAction?.toMutableList()
        }

        /** Alias for calling [Builder.filterAction] with `filterAction.orElse(null)`. */
        fun filterAction(filterAction: Optional<List<String>>) =
            filterAction(filterAction.getOrNull())

        /**
         * Adds a single [String] to [Builder.filterAction].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addFilterAction(filterAction: String) = apply {
            this.filterAction = (this.filterAction ?: mutableListOf()).apply { add(filterAction) }
        }

        /**
         * Keeps the requests made with these credentials, such as an API key ID. One value, or
         * several separated by commas.
         */
        fun filterCredId(filterCredId: List<String>?) = apply {
            this.filterCredId = filterCredId?.toMutableList()
        }

        /** Alias for calling [Builder.filterCredId] with `filterCredId.orElse(null)`. */
        fun filterCredId(filterCredId: Optional<List<String>>) =
            filterCredId(filterCredId.getOrNull())

        /**
         * Adds a single [String] to [Builder.filterCredId].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addFilterCredId(filterCredId: String) = apply {
            this.filterCredId = (this.filterCredId ?: mutableListOf()).apply { add(filterCredId) }
        }

        /** Keeps the entries with these reasons. One value, or several separated by commas. */
        fun filterDecisionReason(filterDecisionReason: List<String>?) = apply {
            this.filterDecisionReason = filterDecisionReason?.toMutableList()
        }

        /**
         * Alias for calling [Builder.filterDecisionReason] with
         * `filterDecisionReason.orElse(null)`.
         */
        fun filterDecisionReason(filterDecisionReason: Optional<List<String>>) =
            filterDecisionReason(filterDecisionReason.getOrNull())

        /**
         * Adds a single [String] to [Builder.filterDecisionReason].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addFilterDecisionReason(filterDecisionReason: String) = apply {
            this.filterDecisionReason =
                (this.filterDecisionReason ?: mutableListOf()).apply { add(filterDecisionReason) }
        }

        /** Keeps the allowed or the refused requests. */
        fun filterDecision(filterDecision: FilterDecision?) = apply {
            this.filterDecision = filterDecision
        }

        /** Alias for calling [Builder.filterDecision] with `filterDecision.orElse(null)`. */
        fun filterDecision(filterDecision: Optional<FilterDecision>) =
            filterDecision(filterDecision.getOrNull())

        /** Keeps the entries of these requests. One value, or several separated by commas. */
        fun filterRequestId(filterRequestId: List<String>?) = apply {
            this.filterRequestId = filterRequestId?.toMutableList()
        }

        /** Alias for calling [Builder.filterRequestId] with `filterRequestId.orElse(null)`. */
        fun filterRequestId(filterRequestId: Optional<List<String>>) =
            filterRequestId(filterRequestId.getOrNull())

        /**
         * Adds a single [String] to [Builder.filterRequestId].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addFilterRequestId(filterRequestId: String) = apply {
            this.filterRequestId =
                (this.filterRequestId ?: mutableListOf()).apply { add(filterRequestId) }
        }

        /**
         * Keeps the entries where these roles allowed or denied the request. One value, or several
         * separated by commas.
         */
        fun filterRoleId(filterRoleId: List<String>?) = apply {
            this.filterRoleId = filterRoleId?.toMutableList()
        }

        /** Alias for calling [Builder.filterRoleId] with `filterRoleId.orElse(null)`. */
        fun filterRoleId(filterRoleId: Optional<List<String>>) =
            filterRoleId(filterRoleId.getOrNull())

        /**
         * Adds a single [String] to [Builder.filterRoleId].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addFilterRoleId(filterRoleId: String) = apply {
            this.filterRoleId = (this.filterRoleId ?: mutableListOf()).apply { add(filterRoleId) }
        }

        /**
         * Keeps the requests of these service accounts. One value, or several separated by commas.
         */
        fun filterServiceAccountId(filterServiceAccountId: List<String>?) = apply {
            this.filterServiceAccountId = filterServiceAccountId?.toMutableList()
        }

        /**
         * Alias for calling [Builder.filterServiceAccountId] with
         * `filterServiceAccountId.orElse(null)`.
         */
        fun filterServiceAccountId(filterServiceAccountId: Optional<List<String>>) =
            filterServiceAccountId(filterServiceAccountId.getOrNull())

        /**
         * Adds a single [String] to [Builder.filterServiceAccountId].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addFilterServiceAccountId(filterServiceAccountId: String) = apply {
            this.filterServiceAccountId =
                (this.filterServiceAccountId ?: mutableListOf()).apply {
                    add(filterServiceAccountId)
                }
        }

        /** Keeps the requests of these users. One value, or several separated by commas. */
        fun filterUserId(filterUserId: List<String>?) = apply {
            this.filterUserId = filterUserId?.toMutableList()
        }

        /** Alias for calling [Builder.filterUserId] with `filterUserId.orElse(null)`. */
        fun filterUserId(filterUserId: Optional<List<String>>) =
            filterUserId(filterUserId.getOrNull())

        /**
         * Adds a single [String] to [Builder.filterUserId].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addFilterUserId(filterUserId: String) = apply {
            this.filterUserId = (this.filterUserId ?: mutableListOf()).apply { add(filterUserId) }
        }

        /** The cursor of the next page, from `metadata.cursors.after`. */
        fun pageAfter(pageAfter: String?) = apply { this.pageAfter = pageAfter }

        /** Alias for calling [Builder.pageAfter] with `pageAfter.orElse(null)`. */
        fun pageAfter(pageAfter: Optional<String>) = pageAfter(pageAfter.getOrNull())

        /** The number of entries per page. */
        fun pageSize(pageSize: Long?) = apply { this.pageSize = pageSize }

        /**
         * Alias for [Builder.pageSize].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun pageSize(pageSize: Long) = pageSize(pageSize as Long?)

        /** Alias for calling [Builder.pageSize] with `pageSize.orElse(null)`. */
        fun pageSize(pageSize: Optional<Long>) = pageSize(pageSize.getOrNull())

        /** The start of the time range, in ISO 8601. Defaults to 14 days before `end_time`. */
        fun startTime(startTime: OffsetDateTime?) = apply { this.startTime = startTime }

        /** Alias for calling [Builder.startTime] with `startTime.orElse(null)`. */
        fun startTime(startTime: Optional<OffsetDateTime>) = startTime(startTime.getOrNull())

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
         * Returns an immutable instance of [IamRetrieveAccessLogsParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): IamRetrieveAccessLogsParams =
            IamRetrieveAccessLogsParams(
                endTime,
                filterAction?.toImmutable(),
                filterCredId?.toImmutable(),
                filterDecisionReason?.toImmutable(),
                filterDecision,
                filterRequestId?.toImmutable(),
                filterRoleId?.toImmutable(),
                filterServiceAccountId?.toImmutable(),
                filterUserId?.toImmutable(),
                pageAfter,
                pageSize,
                startTime,
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    override fun _headers(): com.telnyx.sdk.core.http.Headers = additionalHeaders

    override fun _queryParams(): QueryParams =
        QueryParams.builder()
            .apply {
                endTime?.let { put("end_time", DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(it)) }
                filterAction?.let { put("filter[action]", it.joinToString(",")) }
                filterCredId?.let { put("filter[cred_id]", it.joinToString(",")) }
                filterDecisionReason?.let { put("filter[decision_reason]", it.joinToString(",")) }
                filterDecision?.let { put("filter[decision]", it.toString()) }
                filterRequestId?.let { put("filter[request_id]", it.joinToString(",")) }
                filterRoleId?.let { put("filter[role_id]", it.joinToString(",")) }
                filterServiceAccountId?.let {
                    put("filter[service_account_id]", it.joinToString(","))
                }
                filterUserId?.let { put("filter[user_id]", it.joinToString(",")) }
                pageAfter?.let { put("page[after]", it) }
                pageSize?.let { put("page[size]", it.toString()) }
                startTime?.let {
                    put("start_time", DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(it))
                }
                putAll(additionalQueryParams)
            }
            .build()

    /** Keeps the allowed or the refused requests. */
    class FilterDecision @JsonCreator private constructor(private val value: JsonField<String>) :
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

            @JvmField val ALLOW = of("allow")

            @JvmField val DENY = of("deny")

            @JvmStatic fun of(value: String) = FilterDecision(JsonField.of(value))
        }

        /** An enum containing [FilterDecision]'s known values. */
        enum class Known {
            ALLOW,
            DENY,
        }

        /**
         * An enum containing [FilterDecision]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [FilterDecision] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            ALLOW,
            DENY,
            /**
             * An enum member indicating that [FilterDecision] was instantiated with an unknown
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
                ALLOW -> Value.ALLOW
                DENY -> Value.DENY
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
                ALLOW -> Known.ALLOW
                DENY -> Known.DENY
                else -> throw TelnyxInvalidDataException("Unknown FilterDecision: $value")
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
        fun validate(): FilterDecision = apply {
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

            return other is FilterDecision && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is IamRetrieveAccessLogsParams &&
            endTime == other.endTime &&
            filterAction == other.filterAction &&
            filterCredId == other.filterCredId &&
            filterDecisionReason == other.filterDecisionReason &&
            filterDecision == other.filterDecision &&
            filterRequestId == other.filterRequestId &&
            filterRoleId == other.filterRoleId &&
            filterServiceAccountId == other.filterServiceAccountId &&
            filterUserId == other.filterUserId &&
            pageAfter == other.pageAfter &&
            pageSize == other.pageSize &&
            startTime == other.startTime &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(
            endTime,
            filterAction,
            filterCredId,
            filterDecisionReason,
            filterDecision,
            filterRequestId,
            filterRoleId,
            filterServiceAccountId,
            filterUserId,
            pageAfter,
            pageSize,
            startTime,
            additionalHeaders,
            additionalQueryParams,
        )

    override fun toString() =
        "IamRetrieveAccessLogsParams{endTime=$endTime, filterAction=$filterAction, filterCredId=$filterCredId, filterDecisionReason=$filterDecisionReason, filterDecision=$filterDecision, filterRequestId=$filterRequestId, filterRoleId=$filterRoleId, filterServiceAccountId=$filterServiceAccountId, filterUserId=$filterUserId, pageAfter=$pageAfter, pageSize=$pageSize, startTime=$startTime, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
