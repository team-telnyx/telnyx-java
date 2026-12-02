// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.telnyx.sdk.core.ExcludeMissing
import com.telnyx.sdk.core.JsonField
import com.telnyx.sdk.core.JsonMissing
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.errors.TelnyxInvalidDataException
import java.util.Collections
import java.util.Objects

/** A whole-number resource per GPU. */
class IntRange
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val defaultValue: JsonField<Long>,
    private val max: JsonField<Long>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("default") @ExcludeMissing defaultValue: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("max") @ExcludeMissing max: JsonField<Long> = JsonMissing.of(),
    ) : this(defaultValue, max, mutableMapOf())

    /**
     * Per GPU: what a sandbox of this type gets, multiplied by its GPU count.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun defaultValue(): Long = defaultValue.getRequired("default")

    /**
     * Equal to `default`.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun max(): Long = max.getRequired("max")

    /**
     * Returns the raw JSON value of [defaultValue].
     *
     * Unlike [defaultValue], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("default") @ExcludeMissing fun _defaultValue(): JsonField<Long> = defaultValue

    /**
     * Returns the raw JSON value of [max].
     *
     * Unlike [max], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("max") @ExcludeMissing fun _max(): JsonField<Long> = max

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
         * Returns a mutable builder for constructing an instance of [IntRange].
         *
         * The following fields are required:
         * ```java
         * .defaultValue()
         * .max()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [IntRange]. */
    class Builder internal constructor() {

        private var defaultValue: JsonField<Long>? = null
        private var max: JsonField<Long>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(intRange: IntRange) = apply {
            defaultValue = intRange.defaultValue
            max = intRange.max
            additionalProperties = intRange.additionalProperties.toMutableMap()
        }

        /** Per GPU: what a sandbox of this type gets, multiplied by its GPU count. */
        fun defaultValue(defaultValue: Long) = defaultValue(JsonField.of(defaultValue))

        /**
         * Sets [Builder.defaultValue] to an arbitrary JSON value.
         *
         * You should usually call [Builder.defaultValue] with a well-typed [Long] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun defaultValue(defaultValue: JsonField<Long>) = apply { this.defaultValue = defaultValue }

        /** Equal to `default`. */
        fun max(max: Long) = max(JsonField.of(max))

        /**
         * Sets [Builder.max] to an arbitrary JSON value.
         *
         * You should usually call [Builder.max] with a well-typed [Long] value instead. This method
         * is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun max(max: JsonField<Long>) = apply { this.max = max }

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
         * Returns an immutable instance of [IntRange].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .defaultValue()
         * .max()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): IntRange =
            IntRange(
                checkRequired("defaultValue", defaultValue),
                checkRequired("max", max),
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
    fun validate(): IntRange = apply {
        if (validated) {
            return@apply
        }

        defaultValue()
        max()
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
        (if (defaultValue.asKnown().isPresent) 1 else 0) + (if (max.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is IntRange &&
            defaultValue == other.defaultValue &&
            max == other.max &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(defaultValue, max, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "IntRange{defaultValue=$defaultValue, max=$max, additionalProperties=$additionalProperties}"
}
