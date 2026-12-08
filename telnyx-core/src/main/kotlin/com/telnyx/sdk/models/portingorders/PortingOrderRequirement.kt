// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.portingorders

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.telnyx.sdk.core.Enum
import com.telnyx.sdk.core.ExcludeMissing
import com.telnyx.sdk.core.JsonField
import com.telnyx.sdk.core.JsonMissing
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.errors.TelnyxInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class PortingOrderRequirement
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val fieldType: JsonField<FieldType>,
    private val fieldValue: JsonField<String>,
    private val missing: JsonField<Boolean>,
    private val recordType: JsonField<String>,
    private val required: JsonField<Boolean>,
    private val requirementStatus: JsonField<RequirementStatus>,
    private val requirementTypeId: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("field_type")
        @ExcludeMissing
        fieldType: JsonField<FieldType> = JsonMissing.of(),
        @JsonProperty("field_value")
        @ExcludeMissing
        fieldValue: JsonField<String> = JsonMissing.of(),
        @JsonProperty("missing") @ExcludeMissing missing: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("record_type")
        @ExcludeMissing
        recordType: JsonField<String> = JsonMissing.of(),
        @JsonProperty("required") @ExcludeMissing required: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("requirement_status")
        @ExcludeMissing
        requirementStatus: JsonField<RequirementStatus> = JsonMissing.of(),
        @JsonProperty("requirement_type_id")
        @ExcludeMissing
        requirementTypeId: JsonField<String> = JsonMissing.of(),
    ) : this(
        fieldType,
        fieldValue,
        missing,
        recordType,
        required,
        requirementStatus,
        requirementTypeId,
        mutableMapOf(),
    )

    /**
     * Type of value expected on field_value field
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun fieldType(): Optional<FieldType> = fieldType.getOptional("field_type")

    /**
     * Satisfying value for this requirement: the associated document's ID for document
     * requirements, the caller-provided text (for example an account number) for textual
     * requirements, or null for action requirements. Null, empty, or whitespace-only while the
     * requirement is missing.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun fieldValue(): Optional<String> = fieldValue.getOptional("field_value")

    /**
     * True when a required requirement is still in requirement-info-pending status with no usable
     * field value (null, empty, or whitespace-only). Bypassed requirements (required: false) are
     * never missing.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun missing(): Optional<Boolean> = missing.getOptional("missing")

    /**
     * Identifies the type of the resource.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun recordType(): Optional<String> = recordType.getOptional("record_type")

    /**
     * Whether the requirement must be satisfied before the porting order can be submitted.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun required(): Optional<Boolean> = required.getOptional("required")

    /**
     * Status of the requirement
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun requirementStatus(): Optional<RequirementStatus> =
        requirementStatus.getOptional("requirement_status")

    /**
     * Identifies the requirement type that meets this requirement
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun requirementTypeId(): Optional<String> = requirementTypeId.getOptional("requirement_type_id")

    /**
     * Returns the raw JSON value of [fieldType].
     *
     * Unlike [fieldType], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("field_type") @ExcludeMissing fun _fieldType(): JsonField<FieldType> = fieldType

    /**
     * Returns the raw JSON value of [fieldValue].
     *
     * Unlike [fieldValue], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("field_value") @ExcludeMissing fun _fieldValue(): JsonField<String> = fieldValue

    /**
     * Returns the raw JSON value of [missing].
     *
     * Unlike [missing], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("missing") @ExcludeMissing fun _missing(): JsonField<Boolean> = missing

    /**
     * Returns the raw JSON value of [recordType].
     *
     * Unlike [recordType], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("record_type") @ExcludeMissing fun _recordType(): JsonField<String> = recordType

    /**
     * Returns the raw JSON value of [required].
     *
     * Unlike [required], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("required") @ExcludeMissing fun _required(): JsonField<Boolean> = required

    /**
     * Returns the raw JSON value of [requirementStatus].
     *
     * Unlike [requirementStatus], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("requirement_status")
    @ExcludeMissing
    fun _requirementStatus(): JsonField<RequirementStatus> = requirementStatus

    /**
     * Returns the raw JSON value of [requirementTypeId].
     *
     * Unlike [requirementTypeId], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("requirement_type_id")
    @ExcludeMissing
    fun _requirementTypeId(): JsonField<String> = requirementTypeId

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

        /** Returns a mutable builder for constructing an instance of [PortingOrderRequirement]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [PortingOrderRequirement]. */
    class Builder internal constructor() {

        private var fieldType: JsonField<FieldType> = JsonMissing.of()
        private var fieldValue: JsonField<String> = JsonMissing.of()
        private var missing: JsonField<Boolean> = JsonMissing.of()
        private var recordType: JsonField<String> = JsonMissing.of()
        private var required: JsonField<Boolean> = JsonMissing.of()
        private var requirementStatus: JsonField<RequirementStatus> = JsonMissing.of()
        private var requirementTypeId: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(portingOrderRequirement: PortingOrderRequirement) = apply {
            fieldType = portingOrderRequirement.fieldType
            fieldValue = portingOrderRequirement.fieldValue
            missing = portingOrderRequirement.missing
            recordType = portingOrderRequirement.recordType
            required = portingOrderRequirement.required
            requirementStatus = portingOrderRequirement.requirementStatus
            requirementTypeId = portingOrderRequirement.requirementTypeId
            additionalProperties = portingOrderRequirement.additionalProperties.toMutableMap()
        }

        /** Type of value expected on field_value field */
        fun fieldType(fieldType: FieldType) = fieldType(JsonField.of(fieldType))

        /**
         * Sets [Builder.fieldType] to an arbitrary JSON value.
         *
         * You should usually call [Builder.fieldType] with a well-typed [FieldType] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun fieldType(fieldType: JsonField<FieldType>) = apply { this.fieldType = fieldType }

        /**
         * Satisfying value for this requirement: the associated document's ID for document
         * requirements, the caller-provided text (for example an account number) for textual
         * requirements, or null for action requirements. Null, empty, or whitespace-only while the
         * requirement is missing.
         */
        fun fieldValue(fieldValue: String?) = fieldValue(JsonField.ofNullable(fieldValue))

        /** Alias for calling [Builder.fieldValue] with `fieldValue.orElse(null)`. */
        fun fieldValue(fieldValue: Optional<String>) = fieldValue(fieldValue.getOrNull())

        /**
         * Sets [Builder.fieldValue] to an arbitrary JSON value.
         *
         * You should usually call [Builder.fieldValue] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun fieldValue(fieldValue: JsonField<String>) = apply { this.fieldValue = fieldValue }

        /**
         * True when a required requirement is still in requirement-info-pending status with no
         * usable field value (null, empty, or whitespace-only). Bypassed requirements (required:
         * false) are never missing.
         */
        fun missing(missing: Boolean) = missing(JsonField.of(missing))

        /**
         * Sets [Builder.missing] to an arbitrary JSON value.
         *
         * You should usually call [Builder.missing] with a well-typed [Boolean] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun missing(missing: JsonField<Boolean>) = apply { this.missing = missing }

        /** Identifies the type of the resource. */
        fun recordType(recordType: String) = recordType(JsonField.of(recordType))

        /**
         * Sets [Builder.recordType] to an arbitrary JSON value.
         *
         * You should usually call [Builder.recordType] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun recordType(recordType: JsonField<String>) = apply { this.recordType = recordType }

        /** Whether the requirement must be satisfied before the porting order can be submitted. */
        fun required(required: Boolean) = required(JsonField.of(required))

        /**
         * Sets [Builder.required] to an arbitrary JSON value.
         *
         * You should usually call [Builder.required] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun required(required: JsonField<Boolean>) = apply { this.required = required }

        /** Status of the requirement */
        fun requirementStatus(requirementStatus: RequirementStatus) =
            requirementStatus(JsonField.of(requirementStatus))

        /**
         * Sets [Builder.requirementStatus] to an arbitrary JSON value.
         *
         * You should usually call [Builder.requirementStatus] with a well-typed [RequirementStatus]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun requirementStatus(requirementStatus: JsonField<RequirementStatus>) = apply {
            this.requirementStatus = requirementStatus
        }

        /** Identifies the requirement type that meets this requirement */
        fun requirementTypeId(requirementTypeId: String) =
            requirementTypeId(JsonField.of(requirementTypeId))

        /**
         * Sets [Builder.requirementTypeId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.requirementTypeId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun requirementTypeId(requirementTypeId: JsonField<String>) = apply {
            this.requirementTypeId = requirementTypeId
        }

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
         * Returns an immutable instance of [PortingOrderRequirement].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): PortingOrderRequirement =
            PortingOrderRequirement(
                fieldType,
                fieldValue,
                missing,
                recordType,
                required,
                requirementStatus,
                requirementTypeId,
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
    fun validate(): PortingOrderRequirement = apply {
        if (validated) {
            return@apply
        }

        fieldType().ifPresent { it.validate() }
        fieldValue()
        missing()
        recordType()
        required()
        requirementStatus().ifPresent { it.validate() }
        requirementTypeId()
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
        (fieldType.asKnown().getOrNull()?.validity() ?: 0) +
            (if (fieldValue.asKnown().isPresent) 1 else 0) +
            (if (missing.asKnown().isPresent) 1 else 0) +
            (if (recordType.asKnown().isPresent) 1 else 0) +
            (if (required.asKnown().isPresent) 1 else 0) +
            (requirementStatus.asKnown().getOrNull()?.validity() ?: 0) +
            (if (requirementTypeId.asKnown().isPresent) 1 else 0)

    /** Type of value expected on field_value field */
    class FieldType @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val DOCUMENT = of("document")

            @JvmField val TEXTUAL = of("textual")

            @JvmField val ACTION = of("action")

            @JvmStatic fun of(value: String) = FieldType(JsonField.of(value))
        }

        /** An enum containing [FieldType]'s known values. */
        enum class Known {
            DOCUMENT,
            TEXTUAL,
            ACTION,
        }

        /**
         * An enum containing [FieldType]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [FieldType] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            DOCUMENT,
            TEXTUAL,
            ACTION,
            /**
             * An enum member indicating that [FieldType] was instantiated with an unknown value.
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
                DOCUMENT -> Value.DOCUMENT
                TEXTUAL -> Value.TEXTUAL
                ACTION -> Value.ACTION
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
                DOCUMENT -> Known.DOCUMENT
                TEXTUAL -> Known.TEXTUAL
                ACTION -> Known.ACTION
                else -> throw TelnyxInvalidDataException("Unknown FieldType: $value")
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
        fun validate(): FieldType = apply {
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

            return other is FieldType && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /** Status of the requirement */
    class RequirementStatus @JsonCreator private constructor(private val value: JsonField<String>) :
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

            @JvmField val REQUIREMENT_INFO_PENDING = of("requirement-info-pending")

            @JvmField val REQUIREMENT_INFO_UNDER_REVIEW = of("requirement-info-under-review")

            @JvmField val REQUIREMENT_INFO_EXCEPTION = of("requirement-info-exception")

            @JvmField val APPROVED = of("approved")

            @JvmStatic fun of(value: String) = RequirementStatus(JsonField.of(value))
        }

        /** An enum containing [RequirementStatus]'s known values. */
        enum class Known {
            REQUIREMENT_INFO_PENDING,
            REQUIREMENT_INFO_UNDER_REVIEW,
            REQUIREMENT_INFO_EXCEPTION,
            APPROVED,
        }

        /**
         * An enum containing [RequirementStatus]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [RequirementStatus] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            REQUIREMENT_INFO_PENDING,
            REQUIREMENT_INFO_UNDER_REVIEW,
            REQUIREMENT_INFO_EXCEPTION,
            APPROVED,
            /**
             * An enum member indicating that [RequirementStatus] was instantiated with an unknown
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
                REQUIREMENT_INFO_PENDING -> Value.REQUIREMENT_INFO_PENDING
                REQUIREMENT_INFO_UNDER_REVIEW -> Value.REQUIREMENT_INFO_UNDER_REVIEW
                REQUIREMENT_INFO_EXCEPTION -> Value.REQUIREMENT_INFO_EXCEPTION
                APPROVED -> Value.APPROVED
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
                REQUIREMENT_INFO_PENDING -> Known.REQUIREMENT_INFO_PENDING
                REQUIREMENT_INFO_UNDER_REVIEW -> Known.REQUIREMENT_INFO_UNDER_REVIEW
                REQUIREMENT_INFO_EXCEPTION -> Known.REQUIREMENT_INFO_EXCEPTION
                APPROVED -> Known.APPROVED
                else -> throw TelnyxInvalidDataException("Unknown RequirementStatus: $value")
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
        fun validate(): RequirementStatus = apply {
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

            return other is RequirementStatus && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is PortingOrderRequirement &&
            fieldType == other.fieldType &&
            fieldValue == other.fieldValue &&
            missing == other.missing &&
            recordType == other.recordType &&
            required == other.required &&
            requirementStatus == other.requirementStatus &&
            requirementTypeId == other.requirementTypeId &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            fieldType,
            fieldValue,
            missing,
            recordType,
            required,
            requirementStatus,
            requirementTypeId,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "PortingOrderRequirement{fieldType=$fieldType, fieldValue=$fieldValue, missing=$missing, recordType=$recordType, required=$required, requirementStatus=$requirementStatus, requirementTypeId=$requirementTypeId, additionalProperties=$additionalProperties}"
}
