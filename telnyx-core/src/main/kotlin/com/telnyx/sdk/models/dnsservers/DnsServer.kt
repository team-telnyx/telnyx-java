// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.dnsservers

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
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class DnsServer
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val address: JsonField<String>,
    private val createdAt: JsonField<OffsetDateTime>,
    private val forwardZones: JsonField<List<DnsForwardZone>>,
    private val forwarders: JsonField<List<String>>,
    private val name: JsonField<String>,
    private val networkId: JsonField<String>,
    private val recordType: JsonField<RecordType>,
    private val regionCode: JsonField<String>,
    private val status: JsonField<Status>,
    private val updatedAt: JsonField<OffsetDateTime>,
    private val zones: JsonField<List<String>>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("address") @ExcludeMissing address: JsonField<String> = JsonMissing.of(),
        @JsonProperty("created_at")
        @ExcludeMissing
        createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("forward_zones")
        @ExcludeMissing
        forwardZones: JsonField<List<DnsForwardZone>> = JsonMissing.of(),
        @JsonProperty("forwarders")
        @ExcludeMissing
        forwarders: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
        @JsonProperty("network_id") @ExcludeMissing networkId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("record_type")
        @ExcludeMissing
        recordType: JsonField<RecordType> = JsonMissing.of(),
        @JsonProperty("region_code")
        @ExcludeMissing
        regionCode: JsonField<String> = JsonMissing.of(),
        @JsonProperty("status") @ExcludeMissing status: JsonField<Status> = JsonMissing.of(),
        @JsonProperty("updated_at")
        @ExcludeMissing
        updatedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("zones") @ExcludeMissing zones: JsonField<List<String>> = JsonMissing.of(),
    ) : this(
        id,
        address,
        createdAt,
        forwardZones,
        forwarders,
        name,
        networkId,
        recordType,
        regionCode,
        status,
        updatedAt,
        zones,
        mutableMapOf(),
    )

    /**
     * The ID of the DNS server.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun id(): Optional<String> = id.getOptional("id")

    /**
     * The IPv4 address that hosts on the Network query. Assigned at creation and unchanged for the
     * lifetime of the server.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun address(): Optional<String> = address.getOptional("address")

    /**
     * The ISO 8601 timestamp when the DNS server was created.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun createdAt(): Optional<OffsetDateTime> = createdAt.getOptional("created_at")

    /**
     * Zones whose queries go to resolvers on the Network. These zones cannot overlap each other,
     * served zones, or `private.telnyxcompute.com`. Zones and forward zones together can contain at
     * most 19 names. Forward-zone resolvers must accept DNS over TCP port 53.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun forwardZones(): Optional<List<DnsForwardZone>> = forwardZones.getOptional("forward_zones")

    /**
     * Up to three IPv4 resolvers reachable through the Network for names outside the served and
     * forwarded zones. An omitted or empty list uses public upstream resolvers instead. Loopback,
     * unspecified, multicast, link-local, and DNS server addresses in `172.27.240.0/21` are not
     * allowed.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun forwarders(): Optional<List<String>> = forwarders.getOptional("forwarders")

    /**
     * A name for the DNS server. The name cannot contain only whitespace.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun name(): Optional<String> = name.getOptional("name")

    /**
     * The ID of the Network that owns the DNS server.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun networkId(): Optional<String> = networkId.getOptional("network_id")

    /**
     * The resource type.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun recordType(): Optional<RecordType> = recordType.getOptional("record_type")

    /**
     * The region in which to create the DNS server. The region must support DNS servers and be
     * available to the account.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun regionCode(): Optional<String> = regionCode.getOptional("region_code")

    /**
     * `provisioning`: deployment is queued or running. `provisioned`: the server serves the current
     * configuration. `failed`: deployment failed. `deleting`: removal is queued or running. If
     * deployment fails, send `PATCH /dns_servers/{id}` with `{}` to retry.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun status(): Optional<Status> = status.getOptional("status")

    /**
     * The ISO 8601 timestamp when the DNS server was last updated.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun updatedAt(): Optional<OffsetDateTime> = updatedAt.getOptional("updated_at")

    /**
     * Additional zones besides `private.telnyxcompute.com`, which every server serves. Names are
     * lowercased without a trailing dot. Zones cannot repeat, nest, or overlap the built-in zone or
     * a forward zone. Zones and forward zones together can contain at most 19 names.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun zones(): Optional<List<String>> = zones.getOptional("zones")

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [address].
     *
     * Unlike [address], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("address") @ExcludeMissing fun _address(): JsonField<String> = address

    /**
     * Returns the raw JSON value of [createdAt].
     *
     * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("created_at")
    @ExcludeMissing
    fun _createdAt(): JsonField<OffsetDateTime> = createdAt

    /**
     * Returns the raw JSON value of [forwardZones].
     *
     * Unlike [forwardZones], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("forward_zones")
    @ExcludeMissing
    fun _forwardZones(): JsonField<List<DnsForwardZone>> = forwardZones

    /**
     * Returns the raw JSON value of [forwarders].
     *
     * Unlike [forwarders], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("forwarders")
    @ExcludeMissing
    fun _forwarders(): JsonField<List<String>> = forwarders

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

    /**
     * Returns the raw JSON value of [networkId].
     *
     * Unlike [networkId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("network_id") @ExcludeMissing fun _networkId(): JsonField<String> = networkId

    /**
     * Returns the raw JSON value of [recordType].
     *
     * Unlike [recordType], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("record_type")
    @ExcludeMissing
    fun _recordType(): JsonField<RecordType> = recordType

    /**
     * Returns the raw JSON value of [regionCode].
     *
     * Unlike [regionCode], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("region_code") @ExcludeMissing fun _regionCode(): JsonField<String> = regionCode

    /**
     * Returns the raw JSON value of [status].
     *
     * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("status") @ExcludeMissing fun _status(): JsonField<Status> = status

    /**
     * Returns the raw JSON value of [updatedAt].
     *
     * Unlike [updatedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("updated_at")
    @ExcludeMissing
    fun _updatedAt(): JsonField<OffsetDateTime> = updatedAt

    /**
     * Returns the raw JSON value of [zones].
     *
     * Unlike [zones], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("zones") @ExcludeMissing fun _zones(): JsonField<List<String>> = zones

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

        /** Returns a mutable builder for constructing an instance of [DnsServer]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [DnsServer]. */
    class Builder internal constructor() {

        private var id: JsonField<String> = JsonMissing.of()
        private var address: JsonField<String> = JsonMissing.of()
        private var createdAt: JsonField<OffsetDateTime> = JsonMissing.of()
        private var forwardZones: JsonField<MutableList<DnsForwardZone>>? = null
        private var forwarders: JsonField<MutableList<String>>? = null
        private var name: JsonField<String> = JsonMissing.of()
        private var networkId: JsonField<String> = JsonMissing.of()
        private var recordType: JsonField<RecordType> = JsonMissing.of()
        private var regionCode: JsonField<String> = JsonMissing.of()
        private var status: JsonField<Status> = JsonMissing.of()
        private var updatedAt: JsonField<OffsetDateTime> = JsonMissing.of()
        private var zones: JsonField<MutableList<String>>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(dnsServer: DnsServer) = apply {
            id = dnsServer.id
            address = dnsServer.address
            createdAt = dnsServer.createdAt
            forwardZones = dnsServer.forwardZones.map { it.toMutableList() }
            forwarders = dnsServer.forwarders.map { it.toMutableList() }
            name = dnsServer.name
            networkId = dnsServer.networkId
            recordType = dnsServer.recordType
            regionCode = dnsServer.regionCode
            status = dnsServer.status
            updatedAt = dnsServer.updatedAt
            zones = dnsServer.zones.map { it.toMutableList() }
            additionalProperties = dnsServer.additionalProperties.toMutableMap()
        }

        /** The ID of the DNS server. */
        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        /**
         * The IPv4 address that hosts on the Network query. Assigned at creation and unchanged for
         * the lifetime of the server.
         */
        fun address(address: String) = address(JsonField.of(address))

        /**
         * Sets [Builder.address] to an arbitrary JSON value.
         *
         * You should usually call [Builder.address] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun address(address: JsonField<String>) = apply { this.address = address }

        /** The ISO 8601 timestamp when the DNS server was created. */
        fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

        /**
         * Sets [Builder.createdAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply { this.createdAt = createdAt }

        /**
         * Zones whose queries go to resolvers on the Network. These zones cannot overlap each
         * other, served zones, or `private.telnyxcompute.com`. Zones and forward zones together can
         * contain at most 19 names. Forward-zone resolvers must accept DNS over TCP port 53.
         */
        fun forwardZones(forwardZones: List<DnsForwardZone>) =
            forwardZones(JsonField.of(forwardZones))

        /**
         * Sets [Builder.forwardZones] to an arbitrary JSON value.
         *
         * You should usually call [Builder.forwardZones] with a well-typed `List<DnsForwardZone>`
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun forwardZones(forwardZones: JsonField<List<DnsForwardZone>>) = apply {
            this.forwardZones = forwardZones.map { it.toMutableList() }
        }

        /**
         * Adds a single [DnsForwardZone] to [forwardZones].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addForwardZone(forwardZone: DnsForwardZone) = apply {
            forwardZones =
                (forwardZones ?: JsonField.of(mutableListOf())).also {
                    checkKnown("forwardZones", it).add(forwardZone)
                }
        }

        /**
         * Up to three IPv4 resolvers reachable through the Network for names outside the served and
         * forwarded zones. An omitted or empty list uses public upstream resolvers instead.
         * Loopback, unspecified, multicast, link-local, and DNS server addresses in
         * `172.27.240.0/21` are not allowed.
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

        /** A name for the DNS server. The name cannot contain only whitespace. */
        fun name(name: String) = name(JsonField.of(name))

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<String>) = apply { this.name = name }

        /** The ID of the Network that owns the DNS server. */
        fun networkId(networkId: String) = networkId(JsonField.of(networkId))

        /**
         * Sets [Builder.networkId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.networkId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun networkId(networkId: JsonField<String>) = apply { this.networkId = networkId }

        /** The resource type. */
        fun recordType(recordType: RecordType) = recordType(JsonField.of(recordType))

        /**
         * Sets [Builder.recordType] to an arbitrary JSON value.
         *
         * You should usually call [Builder.recordType] with a well-typed [RecordType] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun recordType(recordType: JsonField<RecordType>) = apply { this.recordType = recordType }

        /**
         * The region in which to create the DNS server. The region must support DNS servers and be
         * available to the account.
         */
        fun regionCode(regionCode: String) = regionCode(JsonField.of(regionCode))

        /**
         * Sets [Builder.regionCode] to an arbitrary JSON value.
         *
         * You should usually call [Builder.regionCode] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun regionCode(regionCode: JsonField<String>) = apply { this.regionCode = regionCode }

        /**
         * `provisioning`: deployment is queued or running. `provisioned`: the server serves the
         * current configuration. `failed`: deployment failed. `deleting`: removal is queued or
         * running. If deployment fails, send `PATCH /dns_servers/{id}` with `{}` to retry.
         */
        fun status(status: Status) = status(JsonField.of(status))

        /**
         * Sets [Builder.status] to an arbitrary JSON value.
         *
         * You should usually call [Builder.status] with a well-typed [Status] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun status(status: JsonField<Status>) = apply { this.status = status }

        /** The ISO 8601 timestamp when the DNS server was last updated. */
        fun updatedAt(updatedAt: OffsetDateTime) = updatedAt(JsonField.of(updatedAt))

        /**
         * Sets [Builder.updatedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.updatedAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun updatedAt(updatedAt: JsonField<OffsetDateTime>) = apply { this.updatedAt = updatedAt }

        /**
         * Additional zones besides `private.telnyxcompute.com`, which every server serves. Names
         * are lowercased without a trailing dot. Zones cannot repeat, nest, or overlap the built-in
         * zone or a forward zone. Zones and forward zones together can contain at most 19 names.
         */
        fun zones(zones: List<String>) = zones(JsonField.of(zones))

        /**
         * Sets [Builder.zones] to an arbitrary JSON value.
         *
         * You should usually call [Builder.zones] with a well-typed `List<String>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun zones(zones: JsonField<List<String>>) = apply {
            this.zones = zones.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [zones].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addZone(zone: String) = apply {
            zones =
                (zones ?: JsonField.of(mutableListOf())).also { checkKnown("zones", it).add(zone) }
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
         * Returns an immutable instance of [DnsServer].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): DnsServer =
            DnsServer(
                id,
                address,
                createdAt,
                (forwardZones ?: JsonMissing.of()).map { it.toImmutable() },
                (forwarders ?: JsonMissing.of()).map { it.toImmutable() },
                name,
                networkId,
                recordType,
                regionCode,
                status,
                updatedAt,
                (zones ?: JsonMissing.of()).map { it.toImmutable() },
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
    fun validate(): DnsServer = apply {
        if (validated) {
            return@apply
        }

        id()
        address()
        createdAt()
        forwardZones().ifPresent { it.forEach { it.validate() } }
        forwarders()
        name()
        networkId()
        recordType().ifPresent { it.validate() }
        regionCode()
        status().ifPresent { it.validate() }
        updatedAt()
        zones()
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
        (if (id.asKnown().isPresent) 1 else 0) +
            (if (address.asKnown().isPresent) 1 else 0) +
            (if (createdAt.asKnown().isPresent) 1 else 0) +
            (forwardZones.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (forwarders.asKnown().getOrNull()?.size ?: 0) +
            (if (name.asKnown().isPresent) 1 else 0) +
            (if (networkId.asKnown().isPresent) 1 else 0) +
            (recordType.asKnown().getOrNull()?.validity() ?: 0) +
            (if (regionCode.asKnown().isPresent) 1 else 0) +
            (status.asKnown().getOrNull()?.validity() ?: 0) +
            (if (updatedAt.asKnown().isPresent) 1 else 0) +
            (zones.asKnown().getOrNull()?.size ?: 0)

    /** The resource type. */
    class RecordType @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val DNS_SERVER = of("dns_server")

            @JvmStatic fun of(value: String) = RecordType(JsonField.of(value))
        }

        /** An enum containing [RecordType]'s known values. */
        enum class Known {
            DNS_SERVER
        }

        /**
         * An enum containing [RecordType]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [RecordType] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            DNS_SERVER,
            /**
             * An enum member indicating that [RecordType] was instantiated with an unknown value.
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
                DNS_SERVER -> Value.DNS_SERVER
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
                DNS_SERVER -> Known.DNS_SERVER
                else -> throw TelnyxInvalidDataException("Unknown RecordType: $value")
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
        fun validate(): RecordType = apply {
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

            return other is RecordType && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /**
     * `provisioning`: deployment is queued or running. `provisioned`: the server serves the current
     * configuration. `failed`: deployment failed. `deleting`: removal is queued or running. If
     * deployment fails, send `PATCH /dns_servers/{id}` with `{}` to retry.
     */
    class Status @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val PROVISIONING = of("provisioning")

            @JvmField val PROVISIONED = of("provisioned")

            @JvmField val FAILED = of("failed")

            @JvmField val DELETING = of("deleting")

            @JvmStatic fun of(value: String) = Status(JsonField.of(value))
        }

        /** An enum containing [Status]'s known values. */
        enum class Known {
            PROVISIONING,
            PROVISIONED,
            FAILED,
            DELETING,
        }

        /**
         * An enum containing [Status]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Status] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            PROVISIONING,
            PROVISIONED,
            FAILED,
            DELETING,
            /** An enum member indicating that [Status] was instantiated with an unknown value. */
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
                PROVISIONING -> Value.PROVISIONING
                PROVISIONED -> Value.PROVISIONED
                FAILED -> Value.FAILED
                DELETING -> Value.DELETING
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
                PROVISIONING -> Known.PROVISIONING
                PROVISIONED -> Known.PROVISIONED
                FAILED -> Known.FAILED
                DELETING -> Known.DELETING
                else -> throw TelnyxInvalidDataException("Unknown Status: $value")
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
        fun validate(): Status = apply {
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

            return other is Status && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is DnsServer &&
            id == other.id &&
            address == other.address &&
            createdAt == other.createdAt &&
            forwardZones == other.forwardZones &&
            forwarders == other.forwarders &&
            name == other.name &&
            networkId == other.networkId &&
            recordType == other.recordType &&
            regionCode == other.regionCode &&
            status == other.status &&
            updatedAt == other.updatedAt &&
            zones == other.zones &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            address,
            createdAt,
            forwardZones,
            forwarders,
            name,
            networkId,
            recordType,
            regionCode,
            status,
            updatedAt,
            zones,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "DnsServer{id=$id, address=$address, createdAt=$createdAt, forwardZones=$forwardZones, forwarders=$forwarders, name=$name, networkId=$networkId, recordType=$recordType, regionCode=$regionCode, status=$status, updatedAt=$updatedAt, zones=$zones, additionalProperties=$additionalProperties}"
}
