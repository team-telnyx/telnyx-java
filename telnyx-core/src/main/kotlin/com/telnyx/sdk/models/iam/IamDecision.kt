// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.telnyx.sdk.core.Enum
import com.telnyx.sdk.core.ExcludeMissing
import com.telnyx.sdk.core.JsonField
import com.telnyx.sdk.core.JsonMissing
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.checkKnown
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.core.toImmutable
import com.telnyx.sdk.errors.TelnyxInvalidDataException
import java.util.Collections
import java.util.Objects
import kotlin.jvm.optionals.getOrNull

class IamDecision
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val action: JsonField<String>,
    private val allowedRoleIds: JsonField<List<String>>,
    private val decision: JsonField<Decision>,
    private val deniedRoleIds: JsonField<List<String>>,
    private val detail: JsonField<String>,
    private val reason: JsonField<String>,
    private val recordType: JsonField<RecordType>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("action") @ExcludeMissing action: JsonField<String> = JsonMissing.of(),
        @JsonProperty("allowed_role_ids")
        @ExcludeMissing
        allowedRoleIds: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("decision") @ExcludeMissing decision: JsonField<Decision> = JsonMissing.of(),
        @JsonProperty("denied_role_ids")
        @ExcludeMissing
        deniedRoleIds: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("detail") @ExcludeMissing detail: JsonField<String> = JsonMissing.of(),
        @JsonProperty("reason") @ExcludeMissing reason: JsonField<String> = JsonMissing.of(),
        @JsonProperty("record_type")
        @ExcludeMissing
        recordType: JsonField<RecordType> = JsonMissing.of(),
    ) : this(
        action,
        allowedRoleIds,
        decision,
        deniedRoleIds,
        detail,
        reason,
        recordType,
        mutableMapOf(),
    )

    /**
     * The action decided.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun action(): String = action.getRequired("action")

    /**
     * The roles with an allow statement for the action.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun allowedRoleIds(): List<String> = allowedRoleIds.getRequired("allowed_role_ids")

    /**
     * `allow` or `deny`, or `not_iam_managed` when IAM does not decide the request: the
     * organization has not enabled IAM, or the principal is the organization owner.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun decision(): Decision = decision.getRequired("decision")

    /**
     * The roles with a deny statement for the action. A deny wins, so both lists are filled when
     * roles conflict.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun deniedRoleIds(): List<String> = deniedRoleIds.getRequired("denied_role_ids")

    /**
     * The reason, in words.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun detail(): String = detail.getRequired("detail")

    /**
     * Why, as a code. `action_allowed` when the action is allowed, `action_denied` when a role
     * denies it, and `action_not_granted` when no role allows it. `guardrail_denied` when a
     * statement of the organization's guardrail denies it, and `guardrail_not_allowed` when the
     * guardrail has statements and none allows it. The guardrail applies to the organization owner
     * too. `iam_disabled` when the organization has not enabled IAM, and `organization_owner` when
     * the principal is the organization owner, who holds no roles.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun reason(): String = reason.getRequired("reason")

    /**
     * Identifies the type of the resource.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun recordType(): RecordType = recordType.getRequired("record_type")

    /**
     * Returns the raw JSON value of [action].
     *
     * Unlike [action], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("action") @ExcludeMissing fun _action(): JsonField<String> = action

    /**
     * Returns the raw JSON value of [allowedRoleIds].
     *
     * Unlike [allowedRoleIds], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("allowed_role_ids")
    @ExcludeMissing
    fun _allowedRoleIds(): JsonField<List<String>> = allowedRoleIds

    /**
     * Returns the raw JSON value of [decision].
     *
     * Unlike [decision], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("decision") @ExcludeMissing fun _decision(): JsonField<Decision> = decision

    /**
     * Returns the raw JSON value of [deniedRoleIds].
     *
     * Unlike [deniedRoleIds], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("denied_role_ids")
    @ExcludeMissing
    fun _deniedRoleIds(): JsonField<List<String>> = deniedRoleIds

    /**
     * Returns the raw JSON value of [detail].
     *
     * Unlike [detail], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("detail") @ExcludeMissing fun _detail(): JsonField<String> = detail

    /**
     * Returns the raw JSON value of [reason].
     *
     * Unlike [reason], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("reason") @ExcludeMissing fun _reason(): JsonField<String> = reason

    /**
     * Returns the raw JSON value of [recordType].
     *
     * Unlike [recordType], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("record_type")
    @ExcludeMissing
    fun _recordType(): JsonField<RecordType> = recordType

    @JsonAnySetter
    private fun putAdditionalProperty(key: String, value: JsonValue) {
        additionalProperties.put(key, value)
    }

    @JsonAnyGetter
    @ExcludeMissing
    fun _additionalProperties(): Map<String, JsonValue> =
        Collections.unmodifiableMap(additionalProperties)

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [IamDecision].
         *
         * The following fields are required:
         * ```java
         * .action()
         * .allowedRoleIds()
         * .decision()
         * .deniedRoleIds()
         * .detail()
         * .reason()
         * .recordType()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [IamDecision]. */
    class Builder internal constructor() {

        private var action: JsonField<String>? = null
        private var allowedRoleIds: JsonField<MutableList<String>>? = null
        private var decision: JsonField<Decision>? = null
        private var deniedRoleIds: JsonField<MutableList<String>>? = null
        private var detail: JsonField<String>? = null
        private var reason: JsonField<String>? = null
        private var recordType: JsonField<RecordType>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(iamDecision: IamDecision) = apply {
            action = iamDecision.action
            allowedRoleIds = iamDecision.allowedRoleIds.map { it.toMutableList() }
            decision = iamDecision.decision
            deniedRoleIds = iamDecision.deniedRoleIds.map { it.toMutableList() }
            detail = iamDecision.detail
            reason = iamDecision.reason
            recordType = iamDecision.recordType
            additionalProperties = iamDecision.additionalProperties.toMutableMap()
        }

        /** The action decided. */
        fun action(action: String) = action(JsonField.of(action))

        /**
         * Sets [Builder.action] to an arbitrary JSON value.
         *
         * You should usually call [Builder.action] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun action(action: JsonField<String>) = apply { this.action = action }

        /** The roles with an allow statement for the action. */
        fun allowedRoleIds(allowedRoleIds: List<String>) =
            allowedRoleIds(JsonField.of(allowedRoleIds))

        /**
         * Sets [Builder.allowedRoleIds] to an arbitrary JSON value.
         *
         * You should usually call [Builder.allowedRoleIds] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun allowedRoleIds(allowedRoleIds: JsonField<List<String>>) = apply {
            this.allowedRoleIds = allowedRoleIds.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [allowedRoleIds].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addAllowedRoleId(allowedRoleId: String) = apply {
            allowedRoleIds =
                (allowedRoleIds ?: JsonField.of(mutableListOf())).also {
                    checkKnown("allowedRoleIds", it).add(allowedRoleId)
                }
        }

        /**
         * `allow` or `deny`, or `not_iam_managed` when IAM does not decide the request: the
         * organization has not enabled IAM, or the principal is the organization owner.
         */
        fun decision(decision: Decision) = decision(JsonField.of(decision))

        /**
         * Sets [Builder.decision] to an arbitrary JSON value.
         *
         * You should usually call [Builder.decision] with a well-typed [Decision] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun decision(decision: JsonField<Decision>) = apply { this.decision = decision }

        /**
         * The roles with a deny statement for the action. A deny wins, so both lists are filled
         * when roles conflict.
         */
        fun deniedRoleIds(deniedRoleIds: List<String>) = deniedRoleIds(JsonField.of(deniedRoleIds))

        /**
         * Sets [Builder.deniedRoleIds] to an arbitrary JSON value.
         *
         * You should usually call [Builder.deniedRoleIds] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun deniedRoleIds(deniedRoleIds: JsonField<List<String>>) = apply {
            this.deniedRoleIds = deniedRoleIds.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [deniedRoleIds].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addDeniedRoleId(deniedRoleId: String) = apply {
            deniedRoleIds =
                (deniedRoleIds ?: JsonField.of(mutableListOf())).also {
                    checkKnown("deniedRoleIds", it).add(deniedRoleId)
                }
        }

        /** The reason, in words. */
        fun detail(detail: String) = detail(JsonField.of(detail))

        /**
         * Sets [Builder.detail] to an arbitrary JSON value.
         *
         * You should usually call [Builder.detail] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun detail(detail: JsonField<String>) = apply { this.detail = detail }

        /**
         * Why, as a code. `action_allowed` when the action is allowed, `action_denied` when a role
         * denies it, and `action_not_granted` when no role allows it. `guardrail_denied` when a
         * statement of the organization's guardrail denies it, and `guardrail_not_allowed` when the
         * guardrail has statements and none allows it. The guardrail applies to the organization
         * owner too. `iam_disabled` when the organization has not enabled IAM, and
         * `organization_owner` when the principal is the organization owner, who holds no roles.
         */
        fun reason(reason: String) = reason(JsonField.of(reason))

        /**
         * Sets [Builder.reason] to an arbitrary JSON value.
         *
         * You should usually call [Builder.reason] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun reason(reason: JsonField<String>) = apply { this.reason = reason }

        /** Identifies the type of the resource. */
        fun recordType(recordType: RecordType) = recordType(JsonField.of(recordType))

        /**
         * Sets [Builder.recordType] to an arbitrary JSON value.
         *
         * You should usually call [Builder.recordType] with a well-typed [RecordType] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun recordType(recordType: JsonField<RecordType>) = apply { this.recordType = recordType }

        fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
            this.additionalProperties.clear()
            putAllAdditionalProperties(additionalProperties)
        }

        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
            additionalProperties.put(key, value)
        }

        fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
            this.additionalProperties.putAll(additionalProperties)
        }

        fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
            keys.forEach(::removeAdditionalProperty)
        }

        /**
         * Returns an immutable instance of [IamDecision].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .action()
         * .allowedRoleIds()
         * .decision()
         * .deniedRoleIds()
         * .detail()
         * .reason()
         * .recordType()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): IamDecision =
            IamDecision(
                checkRequired("action", action),
                checkRequired("allowedRoleIds", allowedRoleIds).map { it.toImmutable() },
                checkRequired("decision", decision),
                checkRequired("deniedRoleIds", deniedRoleIds).map { it.toImmutable() },
                checkRequired("detail", detail),
                checkRequired("reason", reason),
                checkRequired("recordType", recordType),
                additionalProperties.toMutableMap(),
            )
    }

    private var validated: Boolean = false

    /**
     * Validates that the types of all values in this object match their expected types recursively.
     *
     * This method is _not_ forwards compatible with new types from the API for existing fields.
     *
     * @throws TelnyxInvalidDataException if any value type in this object doesn't match its
     *   expected type.
     */
    fun validate(): IamDecision = apply {
        if (validated) {
            return@apply
        }

        action()
        allowedRoleIds()
        decision().validate()
        deniedRoleIds()
        detail()
        reason()
        recordType().validate()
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
     * Returns a score indicating how many valid values are contained in this object recursively.
     *
     * Used for best match union deserialization.
     */
    @JvmSynthetic
    internal fun validity(): Int =
        (if (action.asKnown().isPresent) 1 else 0) +
            (allowedRoleIds.asKnown().getOrNull()?.size ?: 0) +
            (decision.asKnown().getOrNull()?.validity() ?: 0) +
            (deniedRoleIds.asKnown().getOrNull()?.size ?: 0) +
            (if (detail.asKnown().isPresent) 1 else 0) +
            (if (reason.asKnown().isPresent) 1 else 0) +
            (recordType.asKnown().getOrNull()?.validity() ?: 0)

    /**
     * `allow` or `deny`, or `not_iam_managed` when IAM does not decide the request: the
     * organization has not enabled IAM, or the principal is the organization owner.
     */
    class Decision @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val NOT_IAM_MANAGED = of("not_iam_managed")

            @JvmStatic fun of(value: String) = Decision(JsonField.of(value))
        }

        /** An enum containing [Decision]'s known values. */
        enum class Known {
            ALLOW,
            DENY,
            NOT_IAM_MANAGED,
        }

        /**
         * An enum containing [Decision]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Decision] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            ALLOW,
            DENY,
            NOT_IAM_MANAGED,
            /** An enum member indicating that [Decision] was instantiated with an unknown value. */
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
                NOT_IAM_MANAGED -> Value.NOT_IAM_MANAGED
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
                NOT_IAM_MANAGED -> Known.NOT_IAM_MANAGED
                else -> throw TelnyxInvalidDataException("Unknown Decision: $value")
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
        fun validate(): Decision = apply {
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

            return other is Decision && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /** Identifies the type of the resource. */
    class RecordType @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val IAM_DECISION = of("iam_decision")

            @JvmStatic fun of(value: String) = RecordType(JsonField.of(value))
        }

        /** An enum containing [RecordType]'s known values. */
        enum class Known {
            IAM_DECISION
        }

        /**
         * An enum containing [RecordType]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [RecordType] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            IAM_DECISION,
            /**
             * An enum member indicating that [RecordType] was instantiated with an unknown value.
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
                IAM_DECISION -> Value.IAM_DECISION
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
                IAM_DECISION -> Known.IAM_DECISION
                else -> throw TelnyxInvalidDataException("Unknown RecordType: $value")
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
        fun validate(): RecordType = apply {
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

            return other is RecordType && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is IamDecision &&
            action == other.action &&
            allowedRoleIds == other.allowedRoleIds &&
            decision == other.decision &&
            deniedRoleIds == other.deniedRoleIds &&
            detail == other.detail &&
            reason == other.reason &&
            recordType == other.recordType &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            action,
            allowedRoleIds,
            decision,
            deniedRoleIds,
            detail,
            reason,
            recordType,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "IamDecision{action=$action, allowedRoleIds=$allowedRoleIds, decision=$decision, deniedRoleIds=$deniedRoleIds, detail=$detail, reason=$reason, recordType=$recordType, additionalProperties=$additionalProperties}"
}
