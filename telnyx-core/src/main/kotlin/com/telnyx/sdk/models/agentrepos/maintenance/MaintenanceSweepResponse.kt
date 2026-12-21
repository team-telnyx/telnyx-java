// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentrepos.maintenance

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
import com.telnyx.sdk.models.agentrepos.Envelope
import com.telnyx.sdk.models.ai.assistants.tests.testsuites.runs.Meta
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class MaintenanceSweepResponse
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val data: JsonValue,
    private val meta: JsonField<Meta>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("data") @ExcludeMissing data: JsonValue = JsonMissing.of(),
        @JsonProperty("meta") @ExcludeMissing meta: JsonField<Meta> = JsonMissing.of(),
    ) : this(data, meta, mutableMapOf())

    fun toEnvelope(): Envelope = Envelope.builder().data(data).meta(meta).build()

    /**
     * This arbitrary value can be deserialized into a custom type using the `convert` method:
     * ```java
     * MyClass myObject = maintenanceSweepResponse.data().convert(MyClass.class);
     * ```
     */
    @JsonProperty("data") @ExcludeMissing fun _data(): JsonValue = data

    /**
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun meta(): Optional<Meta> = meta.getOptional("meta")

    /**
     * Returns the raw JSON value of [meta].
     *
     * Unlike [meta], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("meta") @ExcludeMissing fun _meta(): JsonField<Meta> = meta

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
         * Returns a mutable builder for constructing an instance of [MaintenanceSweepResponse].
         *
         * The following fields are required:
         * ```java
         * .data()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [MaintenanceSweepResponse]. */
    class Builder internal constructor() {

        private var data: JsonValue? = null
        private var meta: JsonField<Meta> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(maintenanceSweepResponse: MaintenanceSweepResponse) = apply {
            data = maintenanceSweepResponse.data
            meta = maintenanceSweepResponse.meta
            additionalProperties = maintenanceSweepResponse.additionalProperties.toMutableMap()
        }

        fun data(data: JsonValue) = apply { this.data = data }

        fun meta(meta: Meta) = meta(JsonField.of(meta))

        /**
         * Sets [Builder.meta] to an arbitrary JSON value.
         *
         * You should usually call [Builder.meta] with a well-typed [Meta] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun meta(meta: JsonField<Meta>) = apply { this.meta = meta }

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
         * Returns an immutable instance of [MaintenanceSweepResponse].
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
        fun build(): MaintenanceSweepResponse =
            MaintenanceSweepResponse(
                checkRequired("data", data),
                meta,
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
    fun validate(): MaintenanceSweepResponse = apply {
        if (validated) {
            return@apply
        }

        meta().ifPresent { it.validate() }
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
    @JvmSynthetic internal fun validity(): Int = (meta.asKnown().getOrNull()?.validity() ?: 0)

    class Data
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val candidates: JsonField<Long>,
        private val deleted: JsonField<Long>,
        private val referenced: JsonField<Long>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("candidates")
            @ExcludeMissing
            candidates: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("deleted") @ExcludeMissing deleted: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("referenced")
            @ExcludeMissing
            referenced: JsonField<Long> = JsonMissing.of(),
        ) : this(candidates, deleted, referenced, mutableMapOf())

        /**
         * How many object files no manifest names.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun candidates(): Optional<Long> = candidates.getOptional("candidates")

        /**
         * How many candidate object files were old enough to be removed.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun deleted(): Optional<Long> = deleted.getOptional("deleted")

        /**
         * How many object files some manifest of the organization names.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun referenced(): Optional<Long> = referenced.getOptional("referenced")

        /**
         * Returns the raw JSON value of [candidates].
         *
         * Unlike [candidates], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("candidates") @ExcludeMissing fun _candidates(): JsonField<Long> = candidates

        /**
         * Returns the raw JSON value of [deleted].
         *
         * Unlike [deleted], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("deleted") @ExcludeMissing fun _deleted(): JsonField<Long> = deleted

        /**
         * Returns the raw JSON value of [referenced].
         *
         * Unlike [referenced], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("referenced") @ExcludeMissing fun _referenced(): JsonField<Long> = referenced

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

            /** Returns a mutable builder for constructing an instance of [Data]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Data]. */
        class Builder internal constructor() {

            private var candidates: JsonField<Long> = JsonMissing.of()
            private var deleted: JsonField<Long> = JsonMissing.of()
            private var referenced: JsonField<Long> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(data: Data) = apply {
                candidates = data.candidates
                deleted = data.deleted
                referenced = data.referenced
                additionalProperties = data.additionalProperties.toMutableMap()
            }

            /** How many object files no manifest names. */
            fun candidates(candidates: Long) = candidates(JsonField.of(candidates))

            /**
             * Sets [Builder.candidates] to an arbitrary JSON value.
             *
             * You should usually call [Builder.candidates] with a well-typed [Long] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun candidates(candidates: JsonField<Long>) = apply { this.candidates = candidates }

            /** How many candidate object files were old enough to be removed. */
            fun deleted(deleted: Long) = deleted(JsonField.of(deleted))

            /**
             * Sets [Builder.deleted] to an arbitrary JSON value.
             *
             * You should usually call [Builder.deleted] with a well-typed [Long] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun deleted(deleted: JsonField<Long>) = apply { this.deleted = deleted }

            /** How many object files some manifest of the organization names. */
            fun referenced(referenced: Long) = referenced(JsonField.of(referenced))

            /**
             * Sets [Builder.referenced] to an arbitrary JSON value.
             *
             * You should usually call [Builder.referenced] with a well-typed [Long] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun referenced(referenced: JsonField<Long>) = apply { this.referenced = referenced }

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
             */
            fun build(): Data =
                Data(candidates, deleted, referenced, additionalProperties.toMutableMap())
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

            candidates()
            deleted()
            referenced()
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
            (if (candidates.asKnown().isPresent) 1 else 0) +
                (if (deleted.asKnown().isPresent) 1 else 0) +
                (if (referenced.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Data &&
                candidates == other.candidates &&
                deleted == other.deleted &&
                referenced == other.referenced &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(candidates, deleted, referenced, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Data{candidates=$candidates, deleted=$deleted, referenced=$referenced, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is MaintenanceSweepResponse &&
            data == other.data &&
            meta == other.meta &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(data, meta, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "MaintenanceSweepResponse{data=$data, meta=$meta, additionalProperties=$additionalProperties}"
}
