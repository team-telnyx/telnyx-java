// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.dnsservers

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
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

class DnsForwardZone
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val forwarders: JsonField<List<String>>,
    private val zone: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("forwarders")
        @ExcludeMissing
        forwarders: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("zone") @ExcludeMissing zone: JsonField<String> = JsonMissing.of(),
    ) : this(forwarders, zone, mutableMapOf())

    /**
     * One to three IPv4 resolvers reachable through the Network. Public addresses are not allowed.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun forwarders(): List<String> = forwarders.getRequired("forwarders")

    /**
     * The domain to forward, normalized to lowercase without a trailing dot.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun zone(): String = zone.getRequired("zone")

    /**
     * Returns the raw JSON value of [forwarders].
     *
     * Unlike [forwarders], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("forwarders")
    @ExcludeMissing
    fun _forwarders(): JsonField<List<String>> = forwarders

    /**
     * Returns the raw JSON value of [zone].
     *
     * Unlike [zone], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("zone") @ExcludeMissing fun _zone(): JsonField<String> = zone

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
         * Returns a mutable builder for constructing an instance of [DnsForwardZone].
         *
         * The following fields are required:
         * ```java
         * .forwarders()
         * .zone()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [DnsForwardZone]. */
    class Builder internal constructor() {

        private var forwarders: JsonField<MutableList<String>>? = null
        private var zone: JsonField<String>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(dnsForwardZone: DnsForwardZone) = apply {
            forwarders = dnsForwardZone.forwarders.map { it.toMutableList() }
            zone = dnsForwardZone.zone
            additionalProperties = dnsForwardZone.additionalProperties.toMutableMap()
        }

        /**
         * One to three IPv4 resolvers reachable through the Network. Public addresses are not
         * allowed.
         */
        fun forwarders(forwarders: List<String>) = forwarders(JsonField.of(forwarders))

        /**
         * Sets [Builder.forwarders] to an arbitrary JSON value.
         *
         * You should usually call [Builder.forwarders] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun forwarders(forwarders: JsonField<List<String>>) = apply {
            this.forwarders = forwarders.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [forwarders].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addForwarder(forwarder: String) = apply {
            forwarders =
                (forwarders ?: JsonField.of(mutableListOf())).also {
                    checkKnown("forwarders", it).add(forwarder)
                }
        }

        /** The domain to forward, normalized to lowercase without a trailing dot. */
        fun zone(zone: String) = zone(JsonField.of(zone))

        /**
         * Sets [Builder.zone] to an arbitrary JSON value.
         *
         * You should usually call [Builder.zone] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun zone(zone: JsonField<String>) = apply { this.zone = zone }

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
         * Returns an immutable instance of [DnsForwardZone].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .forwarders()
         * .zone()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): DnsForwardZone =
            DnsForwardZone(
                checkRequired("forwarders", forwarders).map { it.toImmutable() },
                checkRequired("zone", zone),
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
    fun validate(): DnsForwardZone = apply {
        if (validated) {
            return@apply
        }

        forwarders()
        zone()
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
        (forwarders.asKnown().getOrNull()?.size ?: 0) + (if (zone.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is DnsForwardZone &&
            forwarders == other.forwarders &&
            zone == other.zone &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(forwarders, zone, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "DnsForwardZone{forwarders=$forwarders, zone=$zone, additionalProperties=$additionalProperties}"
}
