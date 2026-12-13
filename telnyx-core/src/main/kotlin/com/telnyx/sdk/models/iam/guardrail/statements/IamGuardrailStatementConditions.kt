// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.guardrail.statements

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
import com.telnyx.sdk.core.toImmutable
import com.telnyx.sdk.errors.TelnyxInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class IamGuardrailStatementConditions
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val authMethods: JsonField<List<AuthMethod>>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("auth_methods")
        @ExcludeMissing
        authMethods: JsonField<List<AuthMethod>> = JsonMissing.of()
    ) : this(authMethods, mutableMapOf())

    /**
     * Methods matching the statement. Null or omission means unconditional; unknown condition
     * fields are ignored.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun authMethods(): Optional<List<AuthMethod>> = authMethods.getOptional("auth_methods")

    /**
     * Returns the raw JSON value of [authMethods].
     *
     * Unlike [authMethods], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("auth_methods")
    @ExcludeMissing
    fun _authMethods(): JsonField<List<AuthMethod>> = authMethods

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
         * Returns a mutable builder for constructing an instance of
         * [IamGuardrailStatementConditions].
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [IamGuardrailStatementConditions]. */
    class Builder internal constructor() {

        private var authMethods: JsonField<MutableList<AuthMethod>>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(iamGuardrailStatementConditions: IamGuardrailStatementConditions) =
            apply {
                authMethods = iamGuardrailStatementConditions.authMethods.map { it.toMutableList() }
                additionalProperties =
                    iamGuardrailStatementConditions.additionalProperties.toMutableMap()
            }

        /**
         * Methods matching the statement. Null or omission means unconditional; unknown condition
         * fields are ignored.
         */
        fun authMethods(authMethods: List<AuthMethod>?) =
            authMethods(JsonField.ofNullable(authMethods))

        /** Alias for calling [Builder.authMethods] with `authMethods.orElse(null)`. */
        fun authMethods(authMethods: Optional<List<AuthMethod>>) =
            authMethods(authMethods.getOrNull())

        /**
         * Sets [Builder.authMethods] to an arbitrary JSON value.
         *
         * You should usually call [Builder.authMethods] with a well-typed `List<AuthMethod>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun authMethods(authMethods: JsonField<List<AuthMethod>>) = apply {
            this.authMethods = authMethods.map { it.toMutableList() }
        }

        /**
         * Adds a single [AuthMethod] to [authMethods].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addAuthMethod(authMethod: AuthMethod) = apply {
            authMethods =
                (authMethods ?: JsonField.of(mutableListOf())).also {
                    checkKnown("authMethods", it).add(authMethod)
                }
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
         * Returns an immutable instance of [IamGuardrailStatementConditions].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): IamGuardrailStatementConditions =
            IamGuardrailStatementConditions(
                (authMethods ?: JsonMissing.of()).map { it.toImmutable() },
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
    fun validate(): IamGuardrailStatementConditions = apply {
        if (validated) {
            return@apply
        }

        authMethods().ifPresent { it.forEach { it.validate() } }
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
        (authMethods.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

    class AuthMethod @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val V2_API_KEY = of("v2_api_key")

            @JvmStatic fun of(value: String) = AuthMethod(JsonField.of(value))
        }

        /** An enum containing [AuthMethod]'s known values. */
        enum class Known {
            V2_API_KEY
        }

        /**
         * An enum containing [AuthMethod]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [AuthMethod] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            V2_API_KEY,
            /**
             * An enum member indicating that [AuthMethod] was instantiated with an unknown value.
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
                V2_API_KEY -> Value.V2_API_KEY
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
                V2_API_KEY -> Known.V2_API_KEY
                else -> throw TelnyxInvalidDataException("Unknown AuthMethod: $value")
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
        fun validate(): AuthMethod = apply {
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

            return other is AuthMethod && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is IamGuardrailStatementConditions &&
            authMethods == other.authMethods &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(authMethods, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "IamGuardrailStatementConditions{authMethods=$authMethods, additionalProperties=$additionalProperties}"
}
