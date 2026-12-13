// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.assistants.scheduledevents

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

/**
 * Per-call telephony overrides applied when a scheduled phone-call event dispatches. Phone-call
 * events only. New per-call dispatch options should be added here rather than as top-level event
 * fields.
 */
class ScheduledCallSettings
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val sipRegion: JsonField<SipRegion>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("sip_region")
        @ExcludeMissing
        sipRegion: JsonField<SipRegion> = JsonMissing.of()
    ) : this(sipRegion, mutableMapOf())

    /**
     * SIP region passed to Telnyx when initiating an outbound call. Values match the Telnyx TeXML
     * `SipRegion` parameter exactly. Telnyx defaults to `US` when omitted.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun sipRegion(): Optional<SipRegion> = sipRegion.getOptional("sip_region")

    /**
     * Returns the raw JSON value of [sipRegion].
     *
     * Unlike [sipRegion], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("sip_region") @ExcludeMissing fun _sipRegion(): JsonField<SipRegion> = sipRegion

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

        /** Returns a mutable builder for constructing an instance of [ScheduledCallSettings]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ScheduledCallSettings]. */
    class Builder internal constructor() {

        private var sipRegion: JsonField<SipRegion> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(scheduledCallSettings: ScheduledCallSettings) = apply {
            sipRegion = scheduledCallSettings.sipRegion
            additionalProperties = scheduledCallSettings.additionalProperties.toMutableMap()
        }

        /**
         * SIP region passed to Telnyx when initiating an outbound call. Values match the Telnyx
         * TeXML `SipRegion` parameter exactly. Telnyx defaults to `US` when omitted.
         */
        fun sipRegion(sipRegion: SipRegion) = sipRegion(JsonField.of(sipRegion))

        /**
         * Sets [Builder.sipRegion] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sipRegion] with a well-typed [SipRegion] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun sipRegion(sipRegion: JsonField<SipRegion>) = apply { this.sipRegion = sipRegion }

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
         * Returns an immutable instance of [ScheduledCallSettings].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): ScheduledCallSettings =
            ScheduledCallSettings(sipRegion, additionalProperties.toMutableMap())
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
    fun validate(): ScheduledCallSettings = apply {
        if (validated) {
            return@apply
        }

        sipRegion().ifPresent { it.validate() }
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
    @JvmSynthetic internal fun validity(): Int = (sipRegion.asKnown().getOrNull()?.validity() ?: 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ScheduledCallSettings &&
            sipRegion == other.sipRegion &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(sipRegion, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "ScheduledCallSettings{sipRegion=$sipRegion, additionalProperties=$additionalProperties}"
}
