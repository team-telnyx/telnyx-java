// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.sandboxes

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

/**
 * The container image to run. The image must be publicly pullable and have a `linux/amd64` variant.
 */
class ImageSpec
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val ref: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("ref") @ExcludeMissing ref: JsonField<String> = JsonMissing.of()
    ) : this(ref, mutableMapOf())

    /**
     * Image reference, e.g. `ghcr.io/acme/trainer:1.4`. The image must be publicly pullable and
     * have a `linux/amd64` variant. The registry must be a public DNS name; IP literals,
     * `localhost`, single-label hosts and internal registries fail with `registry_not_allowed`.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun ref(): String = ref.getRequired("ref")

    /**
     * Returns the raw JSON value of [ref].
     *
     * Unlike [ref], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("ref") @ExcludeMissing fun _ref(): JsonField<String> = ref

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
         * Returns a mutable builder for constructing an instance of [ImageSpec].
         *
         * The following fields are required:
         * ```java
         * .ref()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ImageSpec]. */
    class Builder internal constructor() {

        private var ref: JsonField<String>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(imageSpec: ImageSpec) = apply {
            ref = imageSpec.ref
            additionalProperties = imageSpec.additionalProperties.toMutableMap()
        }

        /**
         * Image reference, e.g. `ghcr.io/acme/trainer:1.4`. The image must be publicly pullable and
         * have a `linux/amd64` variant. The registry must be a public DNS name; IP literals,
         * `localhost`, single-label hosts and internal registries fail with `registry_not_allowed`.
         */
        fun ref(ref: String) = ref(JsonField.of(ref))

        /**
         * Sets [Builder.ref] to an arbitrary JSON value.
         *
         * You should usually call [Builder.ref] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun ref(ref: JsonField<String>) = apply { this.ref = ref }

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
         * Returns an immutable instance of [ImageSpec].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .ref()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): ImageSpec =
            ImageSpec(checkRequired("ref", ref), additionalProperties.toMutableMap())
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
    fun validate(): ImageSpec = apply {
        if (validated) {
            return@apply
        }

        ref()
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
    @JvmSynthetic internal fun validity(): Int = (if (ref.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ImageSpec &&
            ref == other.ref &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(ref, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() = "ImageSpec{ref=$ref, additionalProperties=$additionalProperties}"
}
