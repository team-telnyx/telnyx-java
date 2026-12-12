// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.settings

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.telnyx.sdk.core.ExcludeMissing
import com.telnyx.sdk.core.JsonField
import com.telnyx.sdk.core.JsonMissing
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.errors.TelnyxInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class IamServiceAccountTokenRules
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val maxLifetimeDays: JsonField<Long>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("max_lifetime_days")
        @ExcludeMissing
        maxLifetimeDays: JsonField<Long> = JsonMissing.of()
    ) : this(maxLifetimeDays, mutableMapOf())

    /**
     * Maximum lifetime in days from creation. Null clears the cap; omission preserves it. Requires
     * an explicit expires_at when enforced.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun maxLifetimeDays(): Optional<Long> = maxLifetimeDays.getOptional("max_lifetime_days")

    /**
     * Returns the raw JSON value of [maxLifetimeDays].
     *
     * Unlike [maxLifetimeDays], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("max_lifetime_days")
    @ExcludeMissing
    fun _maxLifetimeDays(): JsonField<Long> = maxLifetimeDays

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
         * Returns a mutable builder for constructing an instance of [IamServiceAccountTokenRules].
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [IamServiceAccountTokenRules]. */
    class Builder internal constructor() {

        private var maxLifetimeDays: JsonField<Long> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(iamServiceAccountTokenRules: IamServiceAccountTokenRules) = apply {
            maxLifetimeDays = iamServiceAccountTokenRules.maxLifetimeDays
            additionalProperties = iamServiceAccountTokenRules.additionalProperties.toMutableMap()
        }

        /**
         * Maximum lifetime in days from creation. Null clears the cap; omission preserves it.
         * Requires an explicit expires_at when enforced.
         */
        fun maxLifetimeDays(maxLifetimeDays: Long?) =
            maxLifetimeDays(JsonField.ofNullable(maxLifetimeDays))

        /**
         * Alias for [Builder.maxLifetimeDays].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun maxLifetimeDays(maxLifetimeDays: Long) = maxLifetimeDays(maxLifetimeDays as Long?)

        /** Alias for calling [Builder.maxLifetimeDays] with `maxLifetimeDays.orElse(null)`. */
        fun maxLifetimeDays(maxLifetimeDays: Optional<Long>) =
            maxLifetimeDays(maxLifetimeDays.getOrNull())

        /**
         * Sets [Builder.maxLifetimeDays] to an arbitrary JSON value.
         *
         * You should usually call [Builder.maxLifetimeDays] with a well-typed [Long] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun maxLifetimeDays(maxLifetimeDays: JsonField<Long>) = apply {
            this.maxLifetimeDays = maxLifetimeDays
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
         * Returns an immutable instance of [IamServiceAccountTokenRules].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): IamServiceAccountTokenRules =
            IamServiceAccountTokenRules(maxLifetimeDays, additionalProperties.toMutableMap())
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
    fun validate(): IamServiceAccountTokenRules = apply {
        if (validated) {
            return@apply
        }

        maxLifetimeDays()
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
    @JvmSynthetic internal fun validity(): Int = (if (maxLifetimeDays.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is IamServiceAccountTokenRules &&
            maxLifetimeDays == other.maxLifetimeDays &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(maxLifetimeDays, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "IamServiceAccountTokenRules{maxLifetimeDays=$maxLifetimeDays, additionalProperties=$additionalProperties}"
}
