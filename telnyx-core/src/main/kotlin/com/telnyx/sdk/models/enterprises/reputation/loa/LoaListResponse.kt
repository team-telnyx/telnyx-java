// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.enterprises.reputation.loa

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
import kotlin.jvm.optionals.getOrNull

class LoaListResponse
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val data: JsonField<Data>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("data") @ExcludeMissing data: JsonField<Data> = JsonMissing.of()
    ) : this(data, mutableMapOf())

    /**
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun data(): Data = data.getRequired("data")

    /**
     * Returns the raw JSON value of [data].
     *
     * Unlike [data], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("data") @ExcludeMissing fun _data(): JsonField<Data> = data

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
         * Returns a mutable builder for constructing an instance of [LoaListResponse].
         *
         * The following fields are required:
         * ```java
         * .data()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [LoaListResponse]. */
    class Builder internal constructor() {

        private var data: JsonField<Data>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(loaListResponse: LoaListResponse) = apply {
            data = loaListResponse.data
            additionalProperties = loaListResponse.additionalProperties.toMutableMap()
        }

        fun data(data: Data) = data(JsonField.of(data))

        /**
         * Sets [Builder.data] to an arbitrary JSON value.
         *
         * You should usually call [Builder.data] with a well-typed [Data] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun data(data: JsonField<Data>) = apply { this.data = data }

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
         * Returns an immutable instance of [LoaListResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .data()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): LoaListResponse =
            LoaListResponse(checkRequired("data", data), additionalProperties.toMutableMap())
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
    fun validate(): LoaListResponse = apply {
        if (validated) {
            return@apply
        }

        data().validate()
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
    @JvmSynthetic internal fun validity(): Int = (data.asKnown().getOrNull()?.validity() ?: 0)

    class Data
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val rndCallerAgentAppointment: JsonField<Boolean>,
        private val templateVersion: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("rnd_caller_agent_appointment")
            @ExcludeMissing
            rndCallerAgentAppointment: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("template_version")
            @ExcludeMissing
            templateVersion: JsonField<String> = JsonMissing.of(),
        ) : this(rndCallerAgentAppointment, templateVersion, mutableMapOf())

        /**
         * `true` when the form appoints Telnyx as the enterprise's Caller Agent for the FCC
         * Reassigned Numbers Database (`reputation_loa_v2` and later). A signed LOA with this
         * appointment is required before numbers hosted with another provider can be verified.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun rndCallerAgentAppointment(): Boolean =
            rndCallerAgentAppointment.getRequired("rnd_caller_agent_appointment")

        /**
         * Name of the LOA form that `POST .../reputation/loa` renders today; the rendered PDF is
         * named `<template_version>.pdf`. Send it as `loa_template_version` with a document
         * generated from this form.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun templateVersion(): String = templateVersion.getRequired("template_version")

        /**
         * Returns the raw JSON value of [rndCallerAgentAppointment].
         *
         * Unlike [rndCallerAgentAppointment], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("rnd_caller_agent_appointment")
        @ExcludeMissing
        fun _rndCallerAgentAppointment(): JsonField<Boolean> = rndCallerAgentAppointment

        /**
         * Returns the raw JSON value of [templateVersion].
         *
         * Unlike [templateVersion], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("template_version")
        @ExcludeMissing
        fun _templateVersion(): JsonField<String> = templateVersion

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
             * Returns a mutable builder for constructing an instance of [Data].
             *
             * The following fields are required:
             * ```java
             * .rndCallerAgentAppointment()
             * .templateVersion()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Data]. */
        class Builder internal constructor() {

            private var rndCallerAgentAppointment: JsonField<Boolean>? = null
            private var templateVersion: JsonField<String>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(data: Data) = apply {
                rndCallerAgentAppointment = data.rndCallerAgentAppointment
                templateVersion = data.templateVersion
                additionalProperties = data.additionalProperties.toMutableMap()
            }

            /**
             * `true` when the form appoints Telnyx as the enterprise's Caller Agent for the FCC
             * Reassigned Numbers Database (`reputation_loa_v2` and later). A signed LOA with this
             * appointment is required before numbers hosted with another provider can be verified.
             */
            fun rndCallerAgentAppointment(rndCallerAgentAppointment: Boolean) =
                rndCallerAgentAppointment(JsonField.of(rndCallerAgentAppointment))

            /**
             * Sets [Builder.rndCallerAgentAppointment] to an arbitrary JSON value.
             *
             * You should usually call [Builder.rndCallerAgentAppointment] with a well-typed
             * [Boolean] value instead. This method is primarily for setting the field to an
             * undocumented or not yet supported value.
             */
            fun rndCallerAgentAppointment(rndCallerAgentAppointment: JsonField<Boolean>) = apply {
                this.rndCallerAgentAppointment = rndCallerAgentAppointment
            }

            /**
             * Name of the LOA form that `POST .../reputation/loa` renders today; the rendered PDF
             * is named `<template_version>.pdf`. Send it as `loa_template_version` with a document
             * generated from this form.
             */
            fun templateVersion(templateVersion: String) =
                templateVersion(JsonField.of(templateVersion))

            /**
             * Sets [Builder.templateVersion] to an arbitrary JSON value.
             *
             * You should usually call [Builder.templateVersion] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun templateVersion(templateVersion: JsonField<String>) = apply {
                this.templateVersion = templateVersion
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
             * Returns an immutable instance of [Data].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .rndCallerAgentAppointment()
             * .templateVersion()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Data =
                Data(
                    checkRequired("rndCallerAgentAppointment", rndCallerAgentAppointment),
                    checkRequired("templateVersion", templateVersion),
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
        fun validate(): Data = apply {
            if (validated) {
                return@apply
            }

            rndCallerAgentAppointment()
            templateVersion()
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
            (if (rndCallerAgentAppointment.asKnown().isPresent) 1 else 0) +
                (if (templateVersion.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Data &&
                rndCallerAgentAppointment == other.rndCallerAgentAppointment &&
                templateVersion == other.templateVersion &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(rndCallerAgentAppointment, templateVersion, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Data{rndCallerAgentAppointment=$rndCallerAgentAppointment, templateVersion=$templateVersion, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is LoaListResponse &&
            data == other.data &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(data, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "LoaListResponse{data=$data, additionalProperties=$additionalProperties}"
}
