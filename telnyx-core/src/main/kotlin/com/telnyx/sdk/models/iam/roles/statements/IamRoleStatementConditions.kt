// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.roles.statements

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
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

/** Conditions a request must meet for the statement to apply to it. */
class IamRoleStatementConditions
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val ip: JsonField<List<String>>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("ip") @ExcludeMissing ip: JsonField<List<String>> = JsonMissing.of()
    ) : this(ip, mutableMapOf())

    /**
     * IPv4 or IPv6 addresses or CIDR ranges, such as `203.0.113.0/24`. The statement applies only
     * to requests from one of them. A bare address is a single host. `null` means no IP condition.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun ip(): Optional<List<String>> = ip.getOptional("ip")

    /**
     * Returns the raw JSON value of [ip].
     *
     * Unlike [ip], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("ip") @ExcludeMissing fun _ip(): JsonField<List<String>> = ip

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
         * Returns a mutable builder for constructing an instance of [IamRoleStatementConditions].
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [IamRoleStatementConditions]. */
    class Builder internal constructor() {

        private var ip: JsonField<MutableList<String>>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(iamRoleStatementConditions: IamRoleStatementConditions) = apply {
            ip = iamRoleStatementConditions.ip.map { it.toMutableList() }
            additionalProperties = iamRoleStatementConditions.additionalProperties.toMutableMap()
        }

        /**
         * IPv4 or IPv6 addresses or CIDR ranges, such as `203.0.113.0/24`. The statement applies
         * only to requests from one of them. A bare address is a single host. `null` means no IP
         * condition.
         */
        fun ip(ip: List<String>?) = ip(JsonField.ofNullable(ip))

        /** Alias for calling [Builder.ip] with `ip.orElse(null)`. */
        fun ip(ip: Optional<List<String>>) = ip(ip.getOrNull())

        /**
         * Sets [Builder.ip] to an arbitrary JSON value.
         *
         * You should usually call [Builder.ip] with a well-typed `List<String>` value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun ip(ip: JsonField<List<String>>) = apply { this.ip = ip.map { it.toMutableList() } }

        /**
         * Adds a single [String] to [Builder.ip].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addIp(ip: String) = apply {
            this.ip =
                (this.ip ?: JsonField.of(mutableListOf())).also { checkKnown("ip", it).add(ip) }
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
         * Returns an immutable instance of [IamRoleStatementConditions].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): IamRoleStatementConditions =
            IamRoleStatementConditions(
                (ip ?: JsonMissing.of()).map { it.toImmutable() },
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
    fun validate(): IamRoleStatementConditions = apply {
        if (validated) {
            return@apply
        }

        ip()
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
    @JvmSynthetic internal fun validity(): Int = (ip.asKnown().getOrNull()?.size ?: 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is IamRoleStatementConditions &&
            ip == other.ip &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(ip, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "IamRoleStatementConditions{ip=$ip, additionalProperties=$additionalProperties}"
}
