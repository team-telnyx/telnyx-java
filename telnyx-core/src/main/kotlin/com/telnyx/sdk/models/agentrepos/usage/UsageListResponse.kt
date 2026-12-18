// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentrepos.usage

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

class UsageListResponse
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
     * MyClass myObject = usageListResponse.data().convert(MyClass.class);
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
         * Returns a mutable builder for constructing an instance of [UsageListResponse].
         *
         * The following fields are required:
         * ```java
         * .data()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [UsageListResponse]. */
    class Builder internal constructor() {

        private var data: JsonValue? = null
        private var meta: JsonField<Meta> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(usageListResponse: UsageListResponse) = apply {
            data = usageListResponse.data
            meta = usageListResponse.meta
            additionalProperties = usageListResponse.additionalProperties.toMutableMap()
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
         * Returns an immutable instance of [UsageListResponse].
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
        fun build(): UsageListResponse =
            UsageListResponse(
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
    fun validate(): UsageListResponse = apply {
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
        private val bytes: JsonField<Long>,
        private val namespaces: JsonField<Long>,
        private val objectFiles: JsonField<Long>,
        private val repos: JsonField<Long>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("bytes") @ExcludeMissing bytes: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("namespaces")
            @ExcludeMissing
            namespaces: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("object_files")
            @ExcludeMissing
            objectFiles: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("repos") @ExcludeMissing repos: JsonField<Long> = JsonMissing.of(),
        ) : this(bytes, namespaces, objectFiles, repos, mutableMapOf())

        /**
         * How many bytes of object files the organization stores.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun bytes(): Optional<Long> = bytes.getOptional("bytes")

        /**
         * How many namespaces the organization has.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun namespaces(): Optional<Long> = namespaces.getOptional("namespaces")

        /**
         * How many object files the organization stores; files shared with a fork are one file.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun objectFiles(): Optional<Long> = objectFiles.getOptional("object_files")

        /**
         * How many repositories the organization has.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun repos(): Optional<Long> = repos.getOptional("repos")

        /**
         * Returns the raw JSON value of [bytes].
         *
         * Unlike [bytes], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("bytes") @ExcludeMissing fun _bytes(): JsonField<Long> = bytes

        /**
         * Returns the raw JSON value of [namespaces].
         *
         * Unlike [namespaces], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("namespaces") @ExcludeMissing fun _namespaces(): JsonField<Long> = namespaces

        /**
         * Returns the raw JSON value of [objectFiles].
         *
         * Unlike [objectFiles], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("object_files")
        @ExcludeMissing
        fun _objectFiles(): JsonField<Long> = objectFiles

        /**
         * Returns the raw JSON value of [repos].
         *
         * Unlike [repos], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("repos") @ExcludeMissing fun _repos(): JsonField<Long> = repos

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

            private var bytes: JsonField<Long> = JsonMissing.of()
            private var namespaces: JsonField<Long> = JsonMissing.of()
            private var objectFiles: JsonField<Long> = JsonMissing.of()
            private var repos: JsonField<Long> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(data: Data) = apply {
                bytes = data.bytes
                namespaces = data.namespaces
                objectFiles = data.objectFiles
                repos = data.repos
                additionalProperties = data.additionalProperties.toMutableMap()
            }

            /** How many bytes of object files the organization stores. */
            fun bytes(bytes: Long) = bytes(JsonField.of(bytes))

            /**
             * Sets [Builder.bytes] to an arbitrary JSON value.
             *
             * You should usually call [Builder.bytes] with a well-typed [Long] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun bytes(bytes: JsonField<Long>) = apply { this.bytes = bytes }

            /** How many namespaces the organization has. */
            fun namespaces(namespaces: Long) = namespaces(JsonField.of(namespaces))

            /**
             * Sets [Builder.namespaces] to an arbitrary JSON value.
             *
             * You should usually call [Builder.namespaces] with a well-typed [Long] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun namespaces(namespaces: JsonField<Long>) = apply { this.namespaces = namespaces }

            /**
             * How many object files the organization stores; files shared with a fork are one file.
             */
            fun objectFiles(objectFiles: Long) = objectFiles(JsonField.of(objectFiles))

            /**
             * Sets [Builder.objectFiles] to an arbitrary JSON value.
             *
             * You should usually call [Builder.objectFiles] with a well-typed [Long] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun objectFiles(objectFiles: JsonField<Long>) = apply { this.objectFiles = objectFiles }

            /** How many repositories the organization has. */
            fun repos(repos: Long) = repos(JsonField.of(repos))

            /**
             * Sets [Builder.repos] to an arbitrary JSON value.
             *
             * You should usually call [Builder.repos] with a well-typed [Long] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun repos(repos: JsonField<Long>) = apply { this.repos = repos }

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
                Data(bytes, namespaces, objectFiles, repos, additionalProperties.toMutableMap())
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

            bytes()
            namespaces()
            objectFiles()
            repos()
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
            (if (bytes.asKnown().isPresent) 1 else 0) +
                (if (namespaces.asKnown().isPresent) 1 else 0) +
                (if (objectFiles.asKnown().isPresent) 1 else 0) +
                (if (repos.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Data &&
                bytes == other.bytes &&
                namespaces == other.namespaces &&
                objectFiles == other.objectFiles &&
                repos == other.repos &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(bytes, namespaces, objectFiles, repos, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Data{bytes=$bytes, namespaces=$namespaces, objectFiles=$objectFiles, repos=$repos, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is UsageListResponse &&
            data == other.data &&
            meta == other.meta &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(data, meta, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "UsageListResponse{data=$data, meta=$meta, additionalProperties=$additionalProperties}"
}
