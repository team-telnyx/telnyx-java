// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.sandboxes

import com.fasterxml.jackson.annotation.JsonCreator
import com.telnyx.sdk.core.Enum
import com.telnyx.sdk.core.JsonField
import com.telnyx.sdk.errors.TelnyxInvalidDataException

/**
 * Lifecycle state: `queued` → `preparing` (GPU preparation, when needed) → `scheduled` → `starting`
 * (pulling the image) → `running` → `terminated`. Any non-terminal state can go straight to
 * `terminated`, which is final.
 */
class SandboxState @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

    /**
     * Returns this class instance's raw value.
     *
     * This is usually only useful if this instance was deserialized from data that doesn't match
     * any known member, and you want to know that value. For example, if the SDK is on an older
     * version than the API, then the API may respond with new members that the SDK is unaware of.
     */
    @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

    companion object {

        @JvmField val QUEUED = of("queued")

        @JvmField val PREPARING = of("preparing")

        @JvmField val SCHEDULED = of("scheduled")

        @JvmField val STARTING = of("starting")

        @JvmField val RUNNING = of("running")

        @JvmField val TERMINATED = of("terminated")

        @JvmStatic fun of(value: String) = SandboxState(JsonField.of(value))
    }

    /** An enum containing [SandboxState]'s known values. */
    enum class Known {
        QUEUED,
        PREPARING,
        SCHEDULED,
        STARTING,
        RUNNING,
        TERMINATED,
    }

    /**
     * An enum containing [SandboxState]'s known values, as well as an [_UNKNOWN] member.
     *
     * An instance of [SandboxState] can contain an unknown value in a couple of cases:
     * - It was deserialized from data that doesn't match any known member. For example, if the SDK
     *   is on an older version than the API, then the API may respond with new members that the SDK
     *   is unaware of.
     * - It was constructed with an arbitrary value using the [of] method.
     */
    enum class Value {
        QUEUED,
        PREPARING,
        SCHEDULED,
        STARTING,
        RUNNING,
        TERMINATED,
        /** An enum member indicating that [SandboxState] was instantiated with an unknown value. */
        _UNKNOWN,
    }

    /**
     * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN] if
     * the class was instantiated with an unknown value.
     *
     * Use the [known] method instead if you're certain the value is always known or if you want to
     * throw for the unknown case.
     */
    fun value(): Value =
        when (this) {
            QUEUED -> Value.QUEUED
            PREPARING -> Value.PREPARING
            SCHEDULED -> Value.SCHEDULED
            STARTING -> Value.STARTING
            RUNNING -> Value.RUNNING
            TERMINATED -> Value.TERMINATED
            else -> Value._UNKNOWN
        }

    /**
     * Returns an enum member corresponding to this class instance's value.
     *
     * Use the [value] method instead if you're uncertain the value is always known and don't want
     * to throw for the unknown case.
     *
     * @throws TelnyxInvalidDataException if this class instance's value is a not a known member.
     */
    fun known(): Known =
        when (this) {
            QUEUED -> Known.QUEUED
            PREPARING -> Known.PREPARING
            SCHEDULED -> Known.SCHEDULED
            STARTING -> Known.STARTING
            RUNNING -> Known.RUNNING
            TERMINATED -> Known.TERMINATED
            else -> throw TelnyxInvalidDataException("Unknown SandboxState: $value")
        }

    /**
     * Returns this class instance's primitive wire representation.
     *
     * This differs from the [toString] method because that method is primarily for debugging and
     * generally doesn't throw.
     *
     * @throws TelnyxInvalidDataException if this class instance's value does not have the expected
     *   primitive type.
     */
    fun asString(): String =
        _value().asString().orElseThrow { TelnyxInvalidDataException("Value is not a String") }

    private var validated: Boolean = false

    /**
     * Validates that the types of all values in this object match their expected types recursively.
     *
     * This method is _not_ forwards compatible with new types from the API for existing fields.
     *
     * @throws TelnyxInvalidDataException if any value type in this object doesn't match its
     *   expected type.
     */
    fun validate(): SandboxState = apply {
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
     * Returns a score indicating how many valid values are contained in this object recursively.
     *
     * Used for best match union deserialization.
     */
    @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is SandboxState && value == other.value
    }

    override fun hashCode() = value.hashCode()

    override fun toString() = value.toString()
}
