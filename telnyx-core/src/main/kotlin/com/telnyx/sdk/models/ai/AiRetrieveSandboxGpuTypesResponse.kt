// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai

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
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class AiRetrieveSandboxGpuTypesResponse
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val data: JsonField<List<Data>>,
    private val meta: JsonField<SandboxesMeta>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("data") @ExcludeMissing data: JsonField<List<Data>> = JsonMissing.of(),
        @JsonProperty("meta") @ExcludeMissing meta: JsonField<SandboxesMeta> = JsonMissing.of(),
    ) : this(data, meta, mutableMapOf())

    /**
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun data(): List<Data> = data.getRequired("data")

    /**
     * Pagination metadata for page-number lists (`page[number]` / `page[size]`).
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun meta(): SandboxesMeta = meta.getRequired("meta")

    /**
     * Returns the raw JSON value of [data].
     *
     * Unlike [data], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("data") @ExcludeMissing fun _data(): JsonField<List<Data>> = data

    /**
     * Returns the raw JSON value of [meta].
     *
     * Unlike [meta], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("meta") @ExcludeMissing fun _meta(): JsonField<SandboxesMeta> = meta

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
         * Returns a mutable builder for constructing an instance of
         * [AiRetrieveSandboxGpuTypesResponse].
         *
         * The following fields are required:
         * ```java
         * .data()
         * .meta()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [AiRetrieveSandboxGpuTypesResponse]. */
    class Builder internal constructor() {

        private var data: JsonField<MutableList<Data>>? = null
        private var meta: JsonField<SandboxesMeta>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(aiRetrieveSandboxGpuTypesResponse: AiRetrieveSandboxGpuTypesResponse) =
            apply {
                data = aiRetrieveSandboxGpuTypesResponse.data.map { it.toMutableList() }
                meta = aiRetrieveSandboxGpuTypesResponse.meta
                additionalProperties =
                    aiRetrieveSandboxGpuTypesResponse.additionalProperties.toMutableMap()
            }

        fun data(data: List<Data>) = data(JsonField.of(data))

        /**
         * Sets [Builder.data] to an arbitrary JSON value.
         *
         * You should usually call [Builder.data] with a well-typed `List<Data>` value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun data(data: JsonField<List<Data>>) = apply {
            this.data = data.map { it.toMutableList() }
        }

        /**
         * Adds a single [Data] to [Builder.data].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addData(data: Data) = apply {
            this.data =
                (this.data ?: JsonField.of(mutableListOf())).also {
                    checkKnown("data", it).add(data)
                }
        }

        /** Pagination metadata for page-number lists (`page[number]` / `page[size]`). */
        fun meta(meta: SandboxesMeta) = meta(JsonField.of(meta))

        /**
         * Sets [Builder.meta] to an arbitrary JSON value.
         *
         * You should usually call [Builder.meta] with a well-typed [SandboxesMeta] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun meta(meta: JsonField<SandboxesMeta>) = apply { this.meta = meta }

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
         * Returns an immutable instance of [AiRetrieveSandboxGpuTypesResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .data()
         * .meta()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): AiRetrieveSandboxGpuTypesResponse =
            AiRetrieveSandboxGpuTypesResponse(
                checkRequired("data", data).map { it.toImmutable() },
                checkRequired("meta", meta),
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
    fun validate(): AiRetrieveSandboxGpuTypesResponse = apply {
        if (validated) {
            return@apply
        }

        data().forEach { it.validate() }
        meta().validate()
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
        (data.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (meta.asKnown().getOrNull()?.validity() ?: 0)

    /** A GPU type you can rent; only types you can rent now are listed. */
    class Data
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val allowedCounts: JsonField<List<Long>>,
        private val cpu: JsonField<Cpu>,
        private val diskGib: JsonField<IntRange>,
        private val memoryMib: JsonField<IntRange>,
        private val prices: JsonField<List<Price>>,
        private val rootDiskGib: JsonField<Long>,
        private val type: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("allowed_counts")
            @ExcludeMissing
            allowedCounts: JsonField<List<Long>> = JsonMissing.of(),
            @JsonProperty("cpu") @ExcludeMissing cpu: JsonField<Cpu> = JsonMissing.of(),
            @JsonProperty("disk_gib")
            @ExcludeMissing
            diskGib: JsonField<IntRange> = JsonMissing.of(),
            @JsonProperty("memory_mib")
            @ExcludeMissing
            memoryMib: JsonField<IntRange> = JsonMissing.of(),
            @JsonProperty("prices")
            @ExcludeMissing
            prices: JsonField<List<Price>> = JsonMissing.of(),
            @JsonProperty("root_disk_gib")
            @ExcludeMissing
            rootDiskGib: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("type") @ExcludeMissing type: JsonField<String> = JsonMissing.of(),
        ) : this(allowedCounts, cpu, diskGib, memoryMib, prices, rootDiskGib, type, mutableMapOf())

        /**
         * The GPU counts that can be requested as `gpu.count`, in ascending order. The largest is
         * the number of GPUs on a node of this type, so it rents the whole node. Read `gpu.count`
         * from this list rather than hard-coding it.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun allowedCounts(): List<Long> = allowedCounts.getRequired("allowed_counts")

        /**
         * CPU cores per GPU: a sandbox of this type gets `default` × its GPU count.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun cpu(): Cpu = cpu.getRequired("cpu")

        /**
         * Size in GiB of `/data`, the sandbox's own disk, per GPU: a sandbox of this type gets
         * `default` × its GPU count.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun diskGib(): IntRange = diskGib.getRequired("disk_gib")

        /**
         * Memory in MiB per GPU: a sandbox of this type gets `default` × its GPU count.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun memoryMib(): IntRange = memoryMib.getRequired("memory_mib")

        /**
         * Your organization's current price for this type, billed per second while a sandbox runs.
         * A sandbox costs `amount` × `gpu.count` per minute. Prices can change, and a change
         * applies to running sandboxes too. `null` when the price isn't available right now; it
         * doesn't mean the type is free.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun prices(): Optional<List<Price>> = prices.getOptional("prices")

        /**
         * Limit in GiB of the root filesystem: the image plus everything written outside `/data`.
         * It's for the whole sandbox, whatever its GPU count. Going past it ends the sandbox with
         * `disk_limit_exceeded`.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun rootDiskGib(): Long = rootDiskGib.getRequired("root_disk_gib")

        /**
         * GPU type, e.g. `B300`. Pass it as `gpu.type`.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun type(): String = type.getRequired("type")

        /**
         * Returns the raw JSON value of [allowedCounts].
         *
         * Unlike [allowedCounts], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("allowed_counts")
        @ExcludeMissing
        fun _allowedCounts(): JsonField<List<Long>> = allowedCounts

        /**
         * Returns the raw JSON value of [cpu].
         *
         * Unlike [cpu], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("cpu") @ExcludeMissing fun _cpu(): JsonField<Cpu> = cpu

        /**
         * Returns the raw JSON value of [diskGib].
         *
         * Unlike [diskGib], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("disk_gib") @ExcludeMissing fun _diskGib(): JsonField<IntRange> = diskGib

        /**
         * Returns the raw JSON value of [memoryMib].
         *
         * Unlike [memoryMib], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("memory_mib")
        @ExcludeMissing
        fun _memoryMib(): JsonField<IntRange> = memoryMib

        /**
         * Returns the raw JSON value of [prices].
         *
         * Unlike [prices], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("prices") @ExcludeMissing fun _prices(): JsonField<List<Price>> = prices

        /**
         * Returns the raw JSON value of [rootDiskGib].
         *
         * Unlike [rootDiskGib], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("root_disk_gib")
        @ExcludeMissing
        fun _rootDiskGib(): JsonField<Long> = rootDiskGib

        /**
         * Returns the raw JSON value of [type].
         *
         * Unlike [type], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<String> = type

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
             * .allowedCounts()
             * .cpu()
             * .diskGib()
             * .memoryMib()
             * .prices()
             * .rootDiskGib()
             * .type()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Data]. */
        class Builder internal constructor() {

            private var allowedCounts: JsonField<MutableList<Long>>? = null
            private var cpu: JsonField<Cpu>? = null
            private var diskGib: JsonField<IntRange>? = null
            private var memoryMib: JsonField<IntRange>? = null
            private var prices: JsonField<MutableList<Price>>? = null
            private var rootDiskGib: JsonField<Long>? = null
            private var type: JsonField<String>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(data: Data) = apply {
                allowedCounts = data.allowedCounts.map { it.toMutableList() }
                cpu = data.cpu
                diskGib = data.diskGib
                memoryMib = data.memoryMib
                prices = data.prices.map { it.toMutableList() }
                rootDiskGib = data.rootDiskGib
                type = data.type
                additionalProperties = data.additionalProperties.toMutableMap()
            }

            /**
             * The GPU counts that can be requested as `gpu.count`, in ascending order. The largest
             * is the number of GPUs on a node of this type, so it rents the whole node. Read
             * `gpu.count` from this list rather than hard-coding it.
             */
            fun allowedCounts(allowedCounts: List<Long>) =
                allowedCounts(JsonField.of(allowedCounts))

            /**
             * Sets [Builder.allowedCounts] to an arbitrary JSON value.
             *
             * You should usually call [Builder.allowedCounts] with a well-typed `List<Long>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun allowedCounts(allowedCounts: JsonField<List<Long>>) = apply {
                this.allowedCounts = allowedCounts.map { it.toMutableList() }
            }

            /**
             * Adds a single [Long] to [allowedCounts].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addAllowedCount(allowedCount: Long) = apply {
                allowedCounts =
                    (allowedCounts ?: JsonField.of(mutableListOf())).also {
                        checkKnown("allowedCounts", it).add(allowedCount)
                    }
            }

            /** CPU cores per GPU: a sandbox of this type gets `default` × its GPU count. */
            fun cpu(cpu: Cpu) = cpu(JsonField.of(cpu))

            /**
             * Sets [Builder.cpu] to an arbitrary JSON value.
             *
             * You should usually call [Builder.cpu] with a well-typed [Cpu] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun cpu(cpu: JsonField<Cpu>) = apply { this.cpu = cpu }

            /**
             * Size in GiB of `/data`, the sandbox's own disk, per GPU: a sandbox of this type gets
             * `default` × its GPU count.
             */
            fun diskGib(diskGib: IntRange) = diskGib(JsonField.of(diskGib))

            /**
             * Sets [Builder.diskGib] to an arbitrary JSON value.
             *
             * You should usually call [Builder.diskGib] with a well-typed [IntRange] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun diskGib(diskGib: JsonField<IntRange>) = apply { this.diskGib = diskGib }

            /** Memory in MiB per GPU: a sandbox of this type gets `default` × its GPU count. */
            fun memoryMib(memoryMib: IntRange) = memoryMib(JsonField.of(memoryMib))

            /**
             * Sets [Builder.memoryMib] to an arbitrary JSON value.
             *
             * You should usually call [Builder.memoryMib] with a well-typed [IntRange] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun memoryMib(memoryMib: JsonField<IntRange>) = apply { this.memoryMib = memoryMib }

            /**
             * Your organization's current price for this type, billed per second while a sandbox
             * runs. A sandbox costs `amount` × `gpu.count` per minute. Prices can change, and a
             * change applies to running sandboxes too. `null` when the price isn't available right
             * now; it doesn't mean the type is free.
             */
            fun prices(prices: List<Price>?) = prices(JsonField.ofNullable(prices))

            /** Alias for calling [Builder.prices] with `prices.orElse(null)`. */
            fun prices(prices: Optional<List<Price>>) = prices(prices.getOrNull())

            /**
             * Sets [Builder.prices] to an arbitrary JSON value.
             *
             * You should usually call [Builder.prices] with a well-typed `List<Price>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun prices(prices: JsonField<List<Price>>) = apply {
                this.prices = prices.map { it.toMutableList() }
            }

            /**
             * Adds a single [Price] to [prices].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addPrice(price: Price) = apply {
                prices =
                    (prices ?: JsonField.of(mutableListOf())).also {
                        checkKnown("prices", it).add(price)
                    }
            }

            /**
             * Limit in GiB of the root filesystem: the image plus everything written outside
             * `/data`. It's for the whole sandbox, whatever its GPU count. Going past it ends the
             * sandbox with `disk_limit_exceeded`.
             */
            fun rootDiskGib(rootDiskGib: Long) = rootDiskGib(JsonField.of(rootDiskGib))

            /**
             * Sets [Builder.rootDiskGib] to an arbitrary JSON value.
             *
             * You should usually call [Builder.rootDiskGib] with a well-typed [Long] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun rootDiskGib(rootDiskGib: JsonField<Long>) = apply { this.rootDiskGib = rootDiskGib }

            /** GPU type, e.g. `B300`. Pass it as `gpu.type`. */
            fun type(type: String) = type(JsonField.of(type))

            /**
             * Sets [Builder.type] to an arbitrary JSON value.
             *
             * You should usually call [Builder.type] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun type(type: JsonField<String>) = apply { this.type = type }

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
             * .allowedCounts()
             * .cpu()
             * .diskGib()
             * .memoryMib()
             * .prices()
             * .rootDiskGib()
             * .type()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Data =
                Data(
                    checkRequired("allowedCounts", allowedCounts).map { it.toImmutable() },
                    checkRequired("cpu", cpu),
                    checkRequired("diskGib", diskGib),
                    checkRequired("memoryMib", memoryMib),
                    checkRequired("prices", prices).map { it.toImmutable() },
                    checkRequired("rootDiskGib", rootDiskGib),
                    checkRequired("type", type),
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

            allowedCounts()
            cpu().validate()
            diskGib().validate()
            memoryMib().validate()
            prices().ifPresent { it.forEach { it.validate() } }
            rootDiskGib()
            type()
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
            (allowedCounts.asKnown().getOrNull()?.size ?: 0) +
                (cpu.asKnown().getOrNull()?.validity() ?: 0) +
                (diskGib.asKnown().getOrNull()?.validity() ?: 0) +
                (memoryMib.asKnown().getOrNull()?.validity() ?: 0) +
                (prices.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (if (rootDiskGib.asKnown().isPresent) 1 else 0) +
                (if (type.asKnown().isPresent) 1 else 0)

        /** CPU cores per GPU: a sandbox of this type gets `default` × its GPU count. */
        class Cpu
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val defaultValue: JsonField<Double>,
            private val max: JsonField<Double>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("default")
                @ExcludeMissing
                defaultValue: JsonField<Double> = JsonMissing.of(),
                @JsonProperty("max") @ExcludeMissing max: JsonField<Double> = JsonMissing.of(),
            ) : this(defaultValue, max, mutableMapOf())

            /**
             * Per GPU: what a sandbox of this type gets, multiplied by its GPU count.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun defaultValue(): Double = defaultValue.getRequired("default")

            /**
             * Equal to `default`.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun max(): Double = max.getRequired("max")

            /**
             * Returns the raw JSON value of [defaultValue].
             *
             * Unlike [defaultValue], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("default")
            @ExcludeMissing
            fun _defaultValue(): JsonField<Double> = defaultValue

            /**
             * Returns the raw JSON value of [max].
             *
             * Unlike [max], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("max") @ExcludeMissing fun _max(): JsonField<Double> = max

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
                 * Returns a mutable builder for constructing an instance of [Cpu].
                 *
                 * The following fields are required:
                 * ```java
                 * .defaultValue()
                 * .max()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Cpu]. */
            class Builder internal constructor() {

                private var defaultValue: JsonField<Double>? = null
                private var max: JsonField<Double>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(cpu: Cpu) = apply {
                    defaultValue = cpu.defaultValue
                    max = cpu.max
                    additionalProperties = cpu.additionalProperties.toMutableMap()
                }

                /** Per GPU: what a sandbox of this type gets, multiplied by its GPU count. */
                fun defaultValue(defaultValue: Double) = defaultValue(JsonField.of(defaultValue))

                /**
                 * Sets [Builder.defaultValue] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.defaultValue] with a well-typed [Double] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun defaultValue(defaultValue: JsonField<Double>) = apply {
                    this.defaultValue = defaultValue
                }

                /** Equal to `default`. */
                fun max(max: Double) = max(JsonField.of(max))

                /**
                 * Sets [Builder.max] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.max] with a well-typed [Double] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun max(max: JsonField<Double>) = apply { this.max = max }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [Cpu].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .defaultValue()
                 * .max()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Cpu =
                    Cpu(
                        checkRequired("defaultValue", defaultValue),
                        checkRequired("max", max),
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws TelnyxInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): Cpu = apply {
                if (validated) {
                    return@apply
                }

                defaultValue()
                max()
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
                (if (defaultValue.asKnown().isPresent) 1 else 0) +
                    (if (max.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Cpu &&
                    defaultValue == other.defaultValue &&
                    max == other.max &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(defaultValue, max, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Cpu{defaultValue=$defaultValue, max=$max, additionalProperties=$additionalProperties}"
        }

        /** What one unit of a type costs. */
        class Price
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val amount: JsonField<String>,
            private val currency: JsonField<String>,
            private val sku: JsonField<String>,
            private val unit: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("amount")
                @ExcludeMissing
                amount: JsonField<String> = JsonMissing.of(),
                @JsonProperty("currency")
                @ExcludeMissing
                currency: JsonField<String> = JsonMissing.of(),
                @JsonProperty("sku") @ExcludeMissing sku: JsonField<String> = JsonMissing.of(),
                @JsonProperty("unit") @ExcludeMissing unit: JsonField<String> = JsonMissing.of(),
            ) : this(amount, currency, sku, unit, mutableMapOf())

            /**
             * Price per unit, as a decimal string.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun amount(): String = amount.getRequired("amount")

            /**
             * ISO 4217 currency code, e.g. `USD`.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun currency(): String = currency.getRequired("currency")

            /**
             * Billing code the type is charged under, e.g. `SANDBOXES-B300-USA`.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun sku(): String = sku.getRequired("sku")

            /**
             * What `amount` pays for: `gpu-minute`, one GPU for one minute.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun unit(): String = unit.getRequired("unit")

            /**
             * Returns the raw JSON value of [amount].
             *
             * Unlike [amount], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("amount") @ExcludeMissing fun _amount(): JsonField<String> = amount

            /**
             * Returns the raw JSON value of [currency].
             *
             * Unlike [currency], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("currency") @ExcludeMissing fun _currency(): JsonField<String> = currency

            /**
             * Returns the raw JSON value of [sku].
             *
             * Unlike [sku], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("sku") @ExcludeMissing fun _sku(): JsonField<String> = sku

            /**
             * Returns the raw JSON value of [unit].
             *
             * Unlike [unit], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("unit") @ExcludeMissing fun _unit(): JsonField<String> = unit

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
                 * Returns a mutable builder for constructing an instance of [Price].
                 *
                 * The following fields are required:
                 * ```java
                 * .amount()
                 * .currency()
                 * .sku()
                 * .unit()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Price]. */
            class Builder internal constructor() {

                private var amount: JsonField<String>? = null
                private var currency: JsonField<String>? = null
                private var sku: JsonField<String>? = null
                private var unit: JsonField<String>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(price: Price) = apply {
                    amount = price.amount
                    currency = price.currency
                    sku = price.sku
                    unit = price.unit
                    additionalProperties = price.additionalProperties.toMutableMap()
                }

                /** Price per unit, as a decimal string. */
                fun amount(amount: String) = amount(JsonField.of(amount))

                /**
                 * Sets [Builder.amount] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.amount] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun amount(amount: JsonField<String>) = apply { this.amount = amount }

                /** ISO 4217 currency code, e.g. `USD`. */
                fun currency(currency: String) = currency(JsonField.of(currency))

                /**
                 * Sets [Builder.currency] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.currency] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun currency(currency: JsonField<String>) = apply { this.currency = currency }

                /** Billing code the type is charged under, e.g. `SANDBOXES-B300-USA`. */
                fun sku(sku: String) = sku(JsonField.of(sku))

                /**
                 * Sets [Builder.sku] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.sku] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun sku(sku: JsonField<String>) = apply { this.sku = sku }

                /** What `amount` pays for: `gpu-minute`, one GPU for one minute. */
                fun unit(unit: String) = unit(JsonField.of(unit))

                /**
                 * Sets [Builder.unit] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.unit] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun unit(unit: JsonField<String>) = apply { this.unit = unit }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [Price].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .amount()
                 * .currency()
                 * .sku()
                 * .unit()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Price =
                    Price(
                        checkRequired("amount", amount),
                        checkRequired("currency", currency),
                        checkRequired("sku", sku),
                        checkRequired("unit", unit),
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws TelnyxInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): Price = apply {
                if (validated) {
                    return@apply
                }

                amount()
                currency()
                sku()
                unit()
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
                (if (amount.asKnown().isPresent) 1 else 0) +
                    (if (currency.asKnown().isPresent) 1 else 0) +
                    (if (sku.asKnown().isPresent) 1 else 0) +
                    (if (unit.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Price &&
                    amount == other.amount &&
                    currency == other.currency &&
                    sku == other.sku &&
                    unit == other.unit &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(amount, currency, sku, unit, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Price{amount=$amount, currency=$currency, sku=$sku, unit=$unit, additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Data &&
                allowedCounts == other.allowedCounts &&
                cpu == other.cpu &&
                diskGib == other.diskGib &&
                memoryMib == other.memoryMib &&
                prices == other.prices &&
                rootDiskGib == other.rootDiskGib &&
                type == other.type &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                allowedCounts,
                cpu,
                diskGib,
                memoryMib,
                prices,
                rootDiskGib,
                type,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Data{allowedCounts=$allowedCounts, cpu=$cpu, diskGib=$diskGib, memoryMib=$memoryMib, prices=$prices, rootDiskGib=$rootDiskGib, type=$type, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is AiRetrieveSandboxGpuTypesResponse &&
            data == other.data &&
            meta == other.meta &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(data, meta, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "AiRetrieveSandboxGpuTypesResponse{data=$data, meta=$meta, additionalProperties=$additionalProperties}"
}
