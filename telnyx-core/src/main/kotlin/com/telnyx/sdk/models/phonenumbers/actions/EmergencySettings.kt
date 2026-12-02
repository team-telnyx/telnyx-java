// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.phonenumbers.actions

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

/** The emergency services settings for a phone number. */
class EmergencySettings
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val emergencyAddressId: JsonField<String>,
    private val emergencyEnabled: JsonField<Boolean>,
    private val emergencyStatus: JsonField<EmergencyStatus>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("emergency_address_id")
        @ExcludeMissing
        emergencyAddressId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("emergency_enabled")
        @ExcludeMissing
        emergencyEnabled: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("emergency_status")
        @ExcludeMissing
        emergencyStatus: JsonField<EmergencyStatus> = JsonMissing.of(),
    ) : this(emergencyAddressId, emergencyEnabled, emergencyStatus, mutableMapOf())

    /**
     * Identifies the address to be used with emergency services.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun emergencyAddressId(): Optional<String> =
        emergencyAddressId.getOptional("emergency_address_id")

    /**
     * Allows you to enable or disable emergency services on the phone number. In order to enable
     * emergency services, you must also set an emergency_address_id.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun emergencyEnabled(): Optional<Boolean> = emergencyEnabled.getOptional("emergency_enabled")

    /**
     * Represents the state of the number regarding emergency activation.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun emergencyStatus(): Optional<EmergencyStatus> =
        emergencyStatus.getOptional("emergency_status")

    /**
     * Returns the raw JSON value of [emergencyAddressId].
     *
     * Unlike [emergencyAddressId], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("emergency_address_id")
    @ExcludeMissing
    fun _emergencyAddressId(): JsonField<String> = emergencyAddressId

    /**
     * Returns the raw JSON value of [emergencyEnabled].
     *
     * Unlike [emergencyEnabled], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("emergency_enabled")
    @ExcludeMissing
    fun _emergencyEnabled(): JsonField<Boolean> = emergencyEnabled

    /**
     * Returns the raw JSON value of [emergencyStatus].
     *
     * Unlike [emergencyStatus], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("emergency_status")
    @ExcludeMissing
    fun _emergencyStatus(): JsonField<EmergencyStatus> = emergencyStatus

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

        /** Returns a mutable builder for constructing an instance of [EmergencySettings]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [EmergencySettings]. */
    class Builder internal constructor() {

        private var emergencyAddressId: JsonField<String> = JsonMissing.of()
        private var emergencyEnabled: JsonField<Boolean> = JsonMissing.of()
        private var emergencyStatus: JsonField<EmergencyStatus> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(emergencySettings: EmergencySettings) = apply {
            emergencyAddressId = emergencySettings.emergencyAddressId
            emergencyEnabled = emergencySettings.emergencyEnabled
            emergencyStatus = emergencySettings.emergencyStatus
            additionalProperties = emergencySettings.additionalProperties.toMutableMap()
        }

        /** Identifies the address to be used with emergency services. */
        fun emergencyAddressId(emergencyAddressId: String) =
            emergencyAddressId(JsonField.of(emergencyAddressId))

        /**
         * Sets [Builder.emergencyAddressId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.emergencyAddressId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun emergencyAddressId(emergencyAddressId: JsonField<String>) = apply {
            this.emergencyAddressId = emergencyAddressId
        }

        /**
         * Allows you to enable or disable emergency services on the phone number. In order to
         * enable emergency services, you must also set an emergency_address_id.
         */
        fun emergencyEnabled(emergencyEnabled: Boolean) =
            emergencyEnabled(JsonField.of(emergencyEnabled))

        /**
         * Sets [Builder.emergencyEnabled] to an arbitrary JSON value.
         *
         * You should usually call [Builder.emergencyEnabled] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun emergencyEnabled(emergencyEnabled: JsonField<Boolean>) = apply {
            this.emergencyEnabled = emergencyEnabled
        }

        /** Represents the state of the number regarding emergency activation. */
        fun emergencyStatus(emergencyStatus: EmergencyStatus) =
            emergencyStatus(JsonField.of(emergencyStatus))

        /**
         * Sets [Builder.emergencyStatus] to an arbitrary JSON value.
         *
         * You should usually call [Builder.emergencyStatus] with a well-typed [EmergencyStatus]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun emergencyStatus(emergencyStatus: JsonField<EmergencyStatus>) = apply {
            this.emergencyStatus = emergencyStatus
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
         * Returns an immutable instance of [EmergencySettings].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): EmergencySettings =
            EmergencySettings(
                emergencyAddressId,
                emergencyEnabled,
                emergencyStatus,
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
    fun validate(): EmergencySettings = apply {
        if (validated) {
            return@apply
        }

        emergencyAddressId()
        emergencyEnabled()
        emergencyStatus().ifPresent { it.validate() }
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
        (if (emergencyAddressId.asKnown().isPresent) 1 else 0) +
            (if (emergencyEnabled.asKnown().isPresent) 1 else 0) +
            (emergencyStatus.asKnown().getOrNull()?.validity() ?: 0)

    /** Represents the state of the number regarding emergency activation. */
    class EmergencyStatus @JsonCreator private constructor(private val value: JsonField<String>) :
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

            @JvmField val DISABLED = of("disabled")

            @JvmField val ACTIVE = of("active")

            @JvmField val PROVISIONING = of("provisioning")

            @JvmField val DEPROVISIONING = of("deprovisioning")

            @JvmField val PROVISIONING_FAILED = of("provisioning-failed")

            @JvmStatic fun of(value: String) = EmergencyStatus(JsonField.of(value))
        }

        /** An enum containing [EmergencyStatus]'s known values. */
        enum class Known {
            DISABLED,
            ACTIVE,
            PROVISIONING,
            DEPROVISIONING,
            PROVISIONING_FAILED,
        }

        /**
         * An enum containing [EmergencyStatus]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [EmergencyStatus] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            DISABLED,
            ACTIVE,
            PROVISIONING,
            DEPROVISIONING,
            PROVISIONING_FAILED,
            /**
             * An enum member indicating that [EmergencyStatus] was instantiated with an unknown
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
                DISABLED -> Value.DISABLED
                ACTIVE -> Value.ACTIVE
                PROVISIONING -> Value.PROVISIONING
                DEPROVISIONING -> Value.DEPROVISIONING
                PROVISIONING_FAILED -> Value.PROVISIONING_FAILED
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
                DISABLED -> Known.DISABLED
                ACTIVE -> Known.ACTIVE
                PROVISIONING -> Known.PROVISIONING
                DEPROVISIONING -> Known.DEPROVISIONING
                PROVISIONING_FAILED -> Known.PROVISIONING_FAILED
                else -> throw TelnyxInvalidDataException("Unknown EmergencyStatus: $value")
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
        fun validate(): EmergencyStatus = apply {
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

            return other is EmergencyStatus && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is EmergencySettings &&
            emergencyAddressId == other.emergencyAddressId &&
            emergencyEnabled == other.emergencyEnabled &&
            emergencyStatus == other.emergencyStatus &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(emergencyAddressId, emergencyEnabled, emergencyStatus, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "EmergencySettings{emergencyAddressId=$emergencyAddressId, emergencyEnabled=$emergencyEnabled, emergencyStatus=$emergencyStatus, additionalProperties=$additionalProperties}"
}
