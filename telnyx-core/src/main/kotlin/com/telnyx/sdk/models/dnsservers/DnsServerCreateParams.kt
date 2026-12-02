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
import com.telnyx.sdk.core.Params
import com.telnyx.sdk.core.checkKnown
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.core.http.QueryParams
import com.telnyx.sdk.core.toImmutable
import com.telnyx.sdk.errors.TelnyxInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Creates a DNS server on a Network and queues deployment. Every server serves
 * `private.telnyxcompute.com` plus its additional zones. Names outside served and forwarded zones
 * go to the configured forwarders, or to public resolvers when forwarders are empty. Poll the
 * server until its status is `provisioned` before use.
 */
class DnsServerCreateParams
private constructor(
    private val body: Body,
    private val additionalHeaders: com.telnyx.sdk.core.http.Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /**
     * A name for the DNS server. The name cannot contain only whitespace.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun name(): String = body.name()

    /**
     * The ID of the Network that owns the DNS server.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun networkId(): String = body.networkId()

    /**
     * The region in which to create the DNS server. The region must support DNS servers and be
     * available to the account.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun regionCode(): String = body.regionCode()

    /**
     * Zones whose queries go to resolvers on the Network. These zones cannot overlap each other,
     * served zones, or `private.telnyxcompute.com`. Zones and forward zones together can contain at
     * most 19 names. Forward-zone resolvers must accept DNS over TCP port 53.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun forwardZones(): Optional<List<DnsForwardZone>> = body.forwardZones()

    /**
     * Up to three IPv4 resolvers reachable through the Network for names outside the served and
     * forwarded zones. An omitted or empty list uses public upstream resolvers instead. Loopback,
     * unspecified, multicast, link-local, and DNS server addresses in `172.27.240.0/21` are not
     * allowed.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun forwarders(): Optional<List<String>> = body.forwarders()

    /**
     * Additional zones besides `private.telnyxcompute.com`, which every server serves. Names are
     * lowercased without a trailing dot. Zones cannot repeat, nest, or overlap the built-in zone or
     * a forward zone. Zones and forward zones together can contain at most 19 names.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun zones(): Optional<List<String>> = body.zones()

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _name(): JsonField<String> = body._name()

    /**
     * Returns the raw JSON value of [networkId].
     *
     * Unlike [networkId], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _networkId(): JsonField<String> = body._networkId()

    /**
     * Returns the raw JSON value of [regionCode].
     *
     * Unlike [regionCode], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _regionCode(): JsonField<String> = body._regionCode()

    /**
     * Returns the raw JSON value of [forwardZones].
     *
     * Unlike [forwardZones], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _forwardZones(): JsonField<List<DnsForwardZone>> = body._forwardZones()

    /**
     * Returns the raw JSON value of [forwarders].
     *
     * Unlike [forwarders], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _forwarders(): JsonField<List<String>> = body._forwarders()

    /**
     * Returns the raw JSON value of [zones].
     *
     * Unlike [zones], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _zones(): JsonField<List<String>> = body._zones()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): com.telnyx.sdk.core.http.Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [DnsServerCreateParams].
         *
         * The following fields are required:
         * ```java
         * .name()
         * .networkId()
         * .regionCode()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [DnsServerCreateParams]. */
    class Builder internal constructor() {

        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: com.telnyx.sdk.core.http.Headers.Builder =
            com.telnyx.sdk.core.http.Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(dnsServerCreateParams: DnsServerCreateParams) = apply {
            body = dnsServerCreateParams.body.toBuilder()
            additionalHeaders = dnsServerCreateParams.additionalHeaders.toBuilder()
            additionalQueryParams = dnsServerCreateParams.additionalQueryParams.toBuilder()
        }

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [name]
         * - [networkId]
         * - [regionCode]
         * - [forwardZones]
         * - [forwarders]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /** A name for the DNS server. The name cannot contain only whitespace. */
        fun name(name: String) = apply { body.name(name) }

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<String>) = apply { body.name(name) }

        /** The ID of the Network that owns the DNS server. */
        fun networkId(networkId: String) = apply { body.networkId(networkId) }

        /**
         * Sets [Builder.networkId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.networkId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun networkId(networkId: JsonField<String>) = apply { body.networkId(networkId) }

        /**
         * The region in which to create the DNS server. The region must support DNS servers and be
         * available to the account.
         */
        fun regionCode(regionCode: String) = apply { body.regionCode(regionCode) }

        /**
         * Sets [Builder.regionCode] to an arbitrary JSON value.
         *
         * You should usually call [Builder.regionCode] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun regionCode(regionCode: JsonField<String>) = apply { body.regionCode(regionCode) }

        /**
         * Zones whose queries go to resolvers on the Network. These zones cannot overlap each
         * other, served zones, or `private.telnyxcompute.com`. Zones and forward zones together can
         * contain at most 19 names. Forward-zone resolvers must accept DNS over TCP port 53.
         */
        fun forwardZones(forwardZones: List<DnsForwardZone>) = apply {
            body.forwardZones(forwardZones)
        }

        /**
         * Sets [Builder.forwardZones] to an arbitrary JSON value.
         *
         * You should usually call [Builder.forwardZones] with a well-typed `List<DnsForwardZone>`
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun forwardZones(forwardZones: JsonField<List<DnsForwardZone>>) = apply {
            body.forwardZones(forwardZones)
        }

        /**
         * Adds a single [DnsForwardZone] to [forwardZones].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addForwardZone(forwardZone: DnsForwardZone) = apply { body.addForwardZone(forwardZone) }

        /**
         * Up to three IPv4 resolvers reachable through the Network for names outside the served and
         * forwarded zones. An omitted or empty list uses public upstream resolvers instead.
         * Loopback, unspecified, multicast, link-local, and DNS server addresses in
         * `172.27.240.0/21` are not allowed.
         */
        fun forwarders(forwarders: List<String>) = apply { body.forwarders(forwarders) }

        /**
         * Sets [Builder.forwarders] to an arbitrary JSON value.
         *
         * You should usually call [Builder.forwarders] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun forwarders(forwarders: JsonField<List<String>>) = apply { body.forwarders(forwarders) }

        /**
         * Adds a single [String] to [forwarders].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addForwarder(forwarder: String) = apply { body.addForwarder(forwarder) }

        /**
         * Additional zones besides `private.telnyxcompute.com`, which every server serves. Names
         * are lowercased without a trailing dot. Zones cannot repeat, nest, or overlap the built-in
         * zone or a forward zone. Zones and forward zones together can contain at most 19 names.
         */
        fun zones(zones: List<String>) = apply { body.zones(zones) }

        /**
         * Sets [Builder.zones] to an arbitrary JSON value.
         *
         * You should usually call [Builder.zones] with a well-typed `List<String>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun zones(zones: JsonField<List<String>>) = apply { body.zones(zones) }

        /**
         * Adds a single [String] to [zones].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addZone(zone: String) = apply { body.addZone(zone) }

        fun additionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) = apply {
            body.additionalProperties(additionalBodyProperties)
        }

        fun putAdditionalBodyProperty(key: String, value: JsonValue) = apply {
            body.putAdditionalProperty(key, value)
        }

        fun putAllAdditionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) =
            apply {
                body.putAllAdditionalProperties(additionalBodyProperties)
            }

        fun removeAdditionalBodyProperty(key: String) = apply { body.removeAdditionalProperty(key) }

        fun removeAllAdditionalBodyProperties(keys: Set<String>) = apply {
            body.removeAllAdditionalProperties(keys)
        }

        fun additionalHeaders(additionalHeaders: com.telnyx.sdk.core.http.Headers) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun additionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun putAdditionalHeader(name: String, value: String) = apply {
            additionalHeaders.put(name, value)
        }

        fun putAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.put(name, values)
        }

        fun putAllAdditionalHeaders(additionalHeaders: com.telnyx.sdk.core.http.Headers) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun replaceAdditionalHeaders(name: String, value: String) = apply {
            additionalHeaders.replace(name, value)
        }

        fun replaceAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.replace(name, values)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: com.telnyx.sdk.core.http.Headers) =
            apply {
                this.additionalHeaders.replaceAll(additionalHeaders)
            }

        fun replaceAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun removeAdditionalHeaders(name: String) = apply { additionalHeaders.remove(name) }

        fun removeAllAdditionalHeaders(names: Set<String>) = apply {
            additionalHeaders.removeAll(names)
        }

        fun additionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun additionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun putAdditionalQueryParam(key: String, value: String) = apply {
            additionalQueryParams.put(key, value)
        }

        fun putAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.put(key, values)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.putAll(additionalQueryParams)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.putAll(additionalQueryParams)
            }

        fun replaceAdditionalQueryParams(key: String, value: String) = apply {
            additionalQueryParams.replace(key, value)
        }

        fun replaceAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.replace(key, values)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.replaceAll(additionalQueryParams)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.replaceAll(additionalQueryParams)
            }

        fun removeAdditionalQueryParams(key: String) = apply { additionalQueryParams.remove(key) }

        fun removeAllAdditionalQueryParams(keys: Set<String>) = apply {
            additionalQueryParams.removeAll(keys)
        }

        /**
         * Returns an immutable instance of [DnsServerCreateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .name()
         * .networkId()
         * .regionCode()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): DnsServerCreateParams =
            DnsServerCreateParams(
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    override fun _headers(): com.telnyx.sdk.core.http.Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val name: JsonField<String>,
        private val networkId: JsonField<String>,
        private val regionCode: JsonField<String>,
        private val forwardZones: JsonField<List<DnsForwardZone>>,
        private val forwarders: JsonField<List<String>>,
        private val zones: JsonField<List<String>>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
            @JsonProperty("network_id")
            @ExcludeMissing
            networkId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("region_code")
            @ExcludeMissing
            regionCode: JsonField<String> = JsonMissing.of(),
            @JsonProperty("forward_zones")
            @ExcludeMissing
            forwardZones: JsonField<List<DnsForwardZone>> = JsonMissing.of(),
            @JsonProperty("forwarders")
            @ExcludeMissing
            forwarders: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("zones") @ExcludeMissing zones: JsonField<List<String>> = JsonMissing.of(),
        ) : this(name, networkId, regionCode, forwardZones, forwarders, zones, mutableMapOf())

        /**
         * A name for the DNS server. The name cannot contain only whitespace.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun name(): String = name.getRequired("name")

        /**
         * The ID of the Network that owns the DNS server.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun networkId(): String = networkId.getRequired("network_id")

        /**
         * The region in which to create the DNS server. The region must support DNS servers and be
         * available to the account.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun regionCode(): String = regionCode.getRequired("region_code")

        /**
         * Zones whose queries go to resolvers on the Network. These zones cannot overlap each
         * other, served zones, or `private.telnyxcompute.com`. Zones and forward zones together can
         * contain at most 19 names. Forward-zone resolvers must accept DNS over TCP port 53.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun forwardZones(): Optional<List<DnsForwardZone>> =
            forwardZones.getOptional("forward_zones")

        /**
         * Up to three IPv4 resolvers reachable through the Network for names outside the served and
         * forwarded zones. An omitted or empty list uses public upstream resolvers instead.
         * Loopback, unspecified, multicast, link-local, and DNS server addresses in
         * `172.27.240.0/21` are not allowed.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun forwarders(): Optional<List<String>> = forwarders.getOptional("forwarders")

        /**
         * Additional zones besides `private.telnyxcompute.com`, which every server serves. Names
         * are lowercased without a trailing dot. Zones cannot repeat, nest, or overlap the built-in
         * zone or a forward zone. Zones and forward zones together can contain at most 19 names.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun zones(): Optional<List<String>> = zones.getOptional("zones")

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
         * Returns the raw JSON value of [regionCode].
         *
         * Unlike [regionCode], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("region_code")
        @ExcludeMissing
        fun _regionCode(): JsonField<String> = regionCode

        /**
         * Returns the raw JSON value of [forwardZones].
         *
         * Unlike [forwardZones], this method doesn't throw if the JSON field has an unexpected
         * type.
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

            /**
             * Returns a mutable builder for constructing an instance of [Body].
             *
             * The following fields are required:
             * ```java
             * .name()
             * .networkId()
             * .regionCode()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var name: JsonField<String>? = null
            private var networkId: JsonField<String>? = null
            private var regionCode: JsonField<String>? = null
            private var forwardZones: JsonField<MutableList<DnsForwardZone>>? = null
            private var forwarders: JsonField<MutableList<String>>? = null
            private var zones: JsonField<MutableList<String>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                name = body.name
                networkId = body.networkId
                regionCode = body.regionCode
                forwardZones = body.forwardZones.map { it.toMutableList() }
                forwarders = body.forwarders.map { it.toMutableList() }
                zones = body.zones.map { it.toMutableList() }
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /** A name for the DNS server. The name cannot contain only whitespace. */
            fun name(name: String) = name(JsonField.of(name))

            /**
             * Sets [Builder.name] to an arbitrary JSON value.
             *
             * You should usually call [Builder.name] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun name(name: JsonField<String>) = apply { this.name = name }

            /** The ID of the Network that owns the DNS server. */
            fun networkId(networkId: String) = networkId(JsonField.of(networkId))

            /**
             * Sets [Builder.networkId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.networkId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun networkId(networkId: JsonField<String>) = apply { this.networkId = networkId }

            /**
             * The region in which to create the DNS server. The region must support DNS servers and
             * be available to the account.
             */
            fun regionCode(regionCode: String) = regionCode(JsonField.of(regionCode))

            /**
             * Sets [Builder.regionCode] to an arbitrary JSON value.
             *
             * You should usually call [Builder.regionCode] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun regionCode(regionCode: JsonField<String>) = apply { this.regionCode = regionCode }

            /**
             * Zones whose queries go to resolvers on the Network. These zones cannot overlap each
             * other, served zones, or `private.telnyxcompute.com`. Zones and forward zones together
             * can contain at most 19 names. Forward-zone resolvers must accept DNS over TCP
             * port 53.
             */
            fun forwardZones(forwardZones: List<DnsForwardZone>) =
                forwardZones(JsonField.of(forwardZones))

            /**
             * Sets [Builder.forwardZones] to an arbitrary JSON value.
             *
             * You should usually call [Builder.forwardZones] with a well-typed
             * `List<DnsForwardZone>` value instead. This method is primarily for setting the field
             * to an undocumented or not yet supported value.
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
             * Up to three IPv4 resolvers reachable through the Network for names outside the served
             * and forwarded zones. An omitted or empty list uses public upstream resolvers instead.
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

            /**
             * Additional zones besides `private.telnyxcompute.com`, which every server serves.
             * Names are lowercased without a trailing dot. Zones cannot repeat, nest, or overlap
             * the built-in zone or a forward zone. Zones and forward zones together can contain at
             * most 19 names.
             */
            fun zones(zones: List<String>) = zones(JsonField.of(zones))

            /**
             * Sets [Builder.zones] to an arbitrary JSON value.
             *
             * You should usually call [Builder.zones] with a well-typed `List<String>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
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
                    (zones ?: JsonField.of(mutableListOf())).also {
                        checkKnown("zones", it).add(zone)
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
             * Returns an immutable instance of [Body].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .name()
             * .networkId()
             * .regionCode()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Body =
                Body(
                    checkRequired("name", name),
                    checkRequired("networkId", networkId),
                    checkRequired("regionCode", regionCode),
                    (forwardZones ?: JsonMissing.of()).map { it.toImmutable() },
                    (forwarders ?: JsonMissing.of()).map { it.toImmutable() },
                    (zones ?: JsonMissing.of()).map { it.toImmutable() },
                    additionalProperties.toMutableMap(),
                )
        }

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
        fun validate(): Body = apply {
            if (validated) {
                return@apply
            }

            name()
            networkId()
            regionCode()
            forwardZones().ifPresent { it.forEach { it.validate() } }
            forwarders()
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
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            (if (name.asKnown().isPresent) 1 else 0) +
                (if (networkId.asKnown().isPresent) 1 else 0) +
                (if (regionCode.asKnown().isPresent) 1 else 0) +
                (forwardZones.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (forwarders.asKnown().getOrNull()?.size ?: 0) +
                (zones.asKnown().getOrNull()?.size ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                name == other.name &&
                networkId == other.networkId &&
                regionCode == other.regionCode &&
                forwardZones == other.forwardZones &&
                forwarders == other.forwarders &&
                zones == other.zones &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                name,
                networkId,
                regionCode,
                forwardZones,
                forwarders,
                zones,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{name=$name, networkId=$networkId, regionCode=$regionCode, forwardZones=$forwardZones, forwarders=$forwarders, zones=$zones, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is DnsServerCreateParams &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int = Objects.hash(body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "DnsServerCreateParams{body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
