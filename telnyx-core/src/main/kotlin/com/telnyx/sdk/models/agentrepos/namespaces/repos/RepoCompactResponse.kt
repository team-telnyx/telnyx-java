// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentrepos.namespaces.repos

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

class RepoCompactResponse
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
     * MyClass myObject = repoCompactResponse.data().convert(MyClass.class);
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
         * Returns a mutable builder for constructing an instance of [RepoCompactResponse].
         *
         * The following fields are required:
         * ```java
         * .data()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [RepoCompactResponse]. */
    class Builder internal constructor() {

        private var data: JsonValue? = null
        private var meta: JsonField<Meta> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(repoCompactResponse: RepoCompactResponse) = apply {
            data = repoCompactResponse.data
            meta = repoCompactResponse.meta
            additionalProperties = repoCompactResponse.additionalProperties.toMutableMap()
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
         * Returns an immutable instance of [RepoCompactResponse].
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
        fun build(): RepoCompactResponse =
            RepoCompactResponse(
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
    fun validate(): RepoCompactResponse = apply {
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
        private val bytesAfter: JsonField<Long>,
        private val bytesBefore: JsonField<Long>,
        private val packsAfter: JsonField<Long>,
        private val packsBefore: JsonField<Long>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("bytes_after")
            @ExcludeMissing
            bytesAfter: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("bytes_before")
            @ExcludeMissing
            bytesBefore: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("packs_after")
            @ExcludeMissing
            packsAfter: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("packs_before")
            @ExcludeMissing
            packsBefore: JsonField<Long> = JsonMissing.of(),
        ) : this(bytesAfter, bytesBefore, packsAfter, packsBefore, mutableMapOf())

        /**
         * sum of the pack file sizes after the compaction, in bytes
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun bytesAfter(): Long = bytesAfter.getRequired("bytes_after")

        /**
         * sum of the pack file sizes before the compaction, in bytes
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun bytesBefore(): Long = bytesBefore.getRequired("bytes_before")

        /**
         * number of pack files after the compaction
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun packsAfter(): Long = packsAfter.getRequired("packs_after")

        /**
         * number of pack files before the compaction
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun packsBefore(): Long = packsBefore.getRequired("packs_before")

        /**
         * Returns the raw JSON value of [bytesAfter].
         *
         * Unlike [bytesAfter], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("bytes_after") @ExcludeMissing fun _bytesAfter(): JsonField<Long> = bytesAfter

        /**
         * Returns the raw JSON value of [bytesBefore].
         *
         * Unlike [bytesBefore], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("bytes_before")
        @ExcludeMissing
        fun _bytesBefore(): JsonField<Long> = bytesBefore

        /**
         * Returns the raw JSON value of [packsAfter].
         *
         * Unlike [packsAfter], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("packs_after") @ExcludeMissing fun _packsAfter(): JsonField<Long> = packsAfter

        /**
         * Returns the raw JSON value of [packsBefore].
         *
         * Unlike [packsBefore], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("packs_before")
        @ExcludeMissing
        fun _packsBefore(): JsonField<Long> = packsBefore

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
             * .bytesAfter()
             * .bytesBefore()
             * .packsAfter()
             * .packsBefore()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Data]. */
        class Builder internal constructor() {

            private var bytesAfter: JsonField<Long>? = null
            private var bytesBefore: JsonField<Long>? = null
            private var packsAfter: JsonField<Long>? = null
            private var packsBefore: JsonField<Long>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(data: Data) = apply {
                bytesAfter = data.bytesAfter
                bytesBefore = data.bytesBefore
                packsAfter = data.packsAfter
                packsBefore = data.packsBefore
                additionalProperties = data.additionalProperties.toMutableMap()
            }

            /** sum of the pack file sizes after the compaction, in bytes */
            fun bytesAfter(bytesAfter: Long) = bytesAfter(JsonField.of(bytesAfter))

            /**
             * Sets [Builder.bytesAfter] to an arbitrary JSON value.
             *
             * You should usually call [Builder.bytesAfter] with a well-typed [Long] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun bytesAfter(bytesAfter: JsonField<Long>) = apply { this.bytesAfter = bytesAfter }

            /** sum of the pack file sizes before the compaction, in bytes */
            fun bytesBefore(bytesBefore: Long) = bytesBefore(JsonField.of(bytesBefore))

            /**
             * Sets [Builder.bytesBefore] to an arbitrary JSON value.
             *
             * You should usually call [Builder.bytesBefore] with a well-typed [Long] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun bytesBefore(bytesBefore: JsonField<Long>) = apply { this.bytesBefore = bytesBefore }

            /** number of pack files after the compaction */
            fun packsAfter(packsAfter: Long) = packsAfter(JsonField.of(packsAfter))

            /**
             * Sets [Builder.packsAfter] to an arbitrary JSON value.
             *
             * You should usually call [Builder.packsAfter] with a well-typed [Long] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun packsAfter(packsAfter: JsonField<Long>) = apply { this.packsAfter = packsAfter }

            /** number of pack files before the compaction */
            fun packsBefore(packsBefore: Long) = packsBefore(JsonField.of(packsBefore))

            /**
             * Sets [Builder.packsBefore] to an arbitrary JSON value.
             *
             * You should usually call [Builder.packsBefore] with a well-typed [Long] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun packsBefore(packsBefore: JsonField<Long>) = apply { this.packsBefore = packsBefore }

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
             * .bytesAfter()
             * .bytesBefore()
             * .packsAfter()
             * .packsBefore()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Data =
                Data(
                    checkRequired("bytesAfter", bytesAfter),
                    checkRequired("bytesBefore", bytesBefore),
                    checkRequired("packsAfter", packsAfter),
                    checkRequired("packsBefore", packsBefore),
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

            bytesAfter()
            bytesBefore()
            packsAfter()
            packsBefore()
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
            (if (bytesAfter.asKnown().isPresent) 1 else 0) +
                (if (bytesBefore.asKnown().isPresent) 1 else 0) +
                (if (packsAfter.asKnown().isPresent) 1 else 0) +
                (if (packsBefore.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Data &&
                bytesAfter == other.bytesAfter &&
                bytesBefore == other.bytesBefore &&
                packsAfter == other.packsAfter &&
                packsBefore == other.packsBefore &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(bytesAfter, bytesBefore, packsAfter, packsBefore, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Data{bytesAfter=$bytesAfter, bytesBefore=$bytesBefore, packsAfter=$packsAfter, packsBefore=$packsBefore, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is RepoCompactResponse &&
            data == other.data &&
            meta == other.meta &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(data, meta, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "RepoCompactResponse{data=$data, meta=$meta, additionalProperties=$additionalProperties}"
}
