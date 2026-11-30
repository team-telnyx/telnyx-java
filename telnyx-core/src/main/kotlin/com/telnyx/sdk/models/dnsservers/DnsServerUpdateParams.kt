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
import com.telnyx.sdk.core.http.QueryParams
import com.telnyx.sdk.core.toImmutable
import com.telnyx.sdk.errors.TelnyxInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Updates the name, zones, forwarders, or forward zones and queues deployment. Each supplied list
 * replaces the stored list. Send an empty object `{}` to retry a failed deployment with the stored
 * configuration. Updates require status `provisioned` or `failed`. The Network and region cannot
 * change.
 */
class DnsServerUpdateParams
private constructor(
    private val id: String?,
    private val body: Body,
    private val additionalHeaders: com.telnyx.sdk.core.http.Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun id(): Optional<String> = Optional.ofNullable(id)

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
     * A name for the DNS server. The name cannot contain only whitespace.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun name(): Optional<String> = body.name()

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
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _name(): JsonField<String> = body._name()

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

        @JvmStatic fun none(): DnsServerUpdateParams = builder().build()

        /** Returns a mutable builder for constructing an instance of [DnsServerUpdateParams]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [DnsServerUpdateParams]. */
    class Builder internal constructor() {

        private var id: String? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: com.telnyx.sdk.core.http.Headers.Builder =
            com.telnyx.sdk.core.http.Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(dnsServerUpdateParams: DnsServerUpdateParams) = apply {
            id = dnsServerUpdateParams.id
            body = dnsServerUpdateParams.body.toBuilder()
            additionalHeaders = dnsServerUpdateParams.additionalHeaders.toBuilder()
            additionalQueryParams = dnsServerUpdateParams.additionalQueryParams.toBuilder()
        }

        fun id(id: String?) = apply { this.id = id }

        /** Alias for calling [Builder.id] with `id.orElse(null)`. */
        fun id(id: Optional<String>) = id(id.getOrNull())

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [forwardZones]
         * - [forwarders]
         * - [name]
         * - [zones]
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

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

        /** A name for the DNS server. The name cannot contain only whitespace. */
        fun name(name: String) = apply { body.name(name) }

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<String>) = apply { body.name(name) }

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
         * Returns an immutable instance of [DnsServerUpdateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): DnsServerUpdateParams =
            DnsServerUpdateParams(
                id,
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> id ?: ""
            else -> ""
        }

    override fun _headers(): com.telnyx.sdk.core.http.Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    /**
     * Each field is optional. Each supplied list replaces the stored list. An empty object retries
     * deployment with the stored configuration.
     */
    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val forwardZones: JsonField<List<DnsForwardZone>>,
        private val forwarders: JsonField<List<String>>,
        private val name: JsonField<String>,
        private val zones: JsonField<List<String>>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("forward_zones")
            @ExcludeMissing
            forwardZones: JsonField<List<DnsForwardZone>> = JsonMissing.of(),
            @JsonProperty("forwarders")
            @ExcludeMissing
            forwarders: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
            @JsonProperty("zones") @ExcludeMissing zones: JsonField<List<String>> = JsonMissing.of(),
        ) : this(forwardZones, forwarders, name, zones, mutableMapOf())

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
         * A name for the DNS server. The name cannot contain only whitespace.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun name(): Optional<String> = name.getOptional("name")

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
         * Returns the raw JSON value of [name].
         *
         * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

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

            /** Returns a mutable builder for constructing an instance of [Body]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var forwardZones: JsonField<MutableList<DnsForwardZone>>? = null
            private var forwarders: JsonField<MutableList<String>>? = null
            private var name: JsonField<String> = JsonMissing.of()
            private var zones: JsonField<MutableList<String>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                forwardZones = body.forwardZones.map { it.toMutableList() }
                forwarders = body.forwarders.map { it.toMutableList() }
                name = body.name
                zones = body.zones.map { it.toMutableList() }
                additionalProperties = body.additionalProperties.toMutableMap()
            }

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
             */
            fun build(): Body =
                Body(
                    (forwardZones ?: JsonMissing.of()).map { it.toImmutable() },
                    (forwarders ?: JsonMissing.of()).map { it.toImmutable() },
                    name,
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

            forwardZones().ifPresent { it.forEach { it.validate() } }
            forwarders()
            name()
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
            (forwardZones.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (forwarders.asKnown().getOrNull()?.size ?: 0) +
                (if (name.asKnown().isPresent) 1 else 0) +
                (zones.asKnown().getOrNull()?.size ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                forwardZones == other.forwardZones &&
                forwarders == other.forwarders &&
                name == other.name &&
                zones == other.zones &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(forwardZones, forwarders, name, zones, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{forwardZones=$forwardZones, forwarders=$forwarders, name=$name, zones=$zones, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is DnsServerUpdateParams &&
            id == other.id &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int = Objects.hash(id, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "DnsServerUpdateParams{id=$id, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
