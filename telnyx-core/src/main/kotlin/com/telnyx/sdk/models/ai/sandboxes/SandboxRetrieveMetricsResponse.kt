// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.sandboxes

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
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class SandboxRetrieveMetricsResponse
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
     * Latest values plus the per-minute series for the requested range.
     *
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
         * Returns a mutable builder for constructing an instance of
         * [SandboxRetrieveMetricsResponse].
         *
         * The following fields are required:
         * ```java
         * .data()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [SandboxRetrieveMetricsResponse]. */
    class Builder internal constructor() {

        private var data: JsonField<Data>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(sandboxRetrieveMetricsResponse: SandboxRetrieveMetricsResponse) = apply {
            data = sandboxRetrieveMetricsResponse.data
            additionalProperties =
                sandboxRetrieveMetricsResponse.additionalProperties.toMutableMap()
        }

        /** Latest values plus the per-minute series for the requested range. */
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
         * Returns an immutable instance of [SandboxRetrieveMetricsResponse].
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
        fun build(): SandboxRetrieveMetricsResponse =
            SandboxRetrieveMetricsResponse(
                checkRequired("data", data),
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
    fun validate(): SandboxRetrieveMetricsResponse = apply {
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

    /** Latest values plus the per-minute series for the requested range. */
    class Data
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val from: JsonField<OffsetDateTime>,
        private val latest: JsonField<Latest>,
        private val sandboxId: JsonField<String>,
        private val series: JsonField<List<Series>>,
        private val stepSeconds: JsonField<Long>,
        private val to: JsonField<OffsetDateTime>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("from")
            @ExcludeMissing
            from: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("latest") @ExcludeMissing latest: JsonField<Latest> = JsonMissing.of(),
            @JsonProperty("sandbox_id")
            @ExcludeMissing
            sandboxId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("series")
            @ExcludeMissing
            series: JsonField<List<Series>> = JsonMissing.of(),
            @JsonProperty("step_seconds")
            @ExcludeMissing
            stepSeconds: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("to") @ExcludeMissing to: JsonField<OffsetDateTime> = JsonMissing.of(),
        ) : this(from, latest, sandboxId, series, stepSeconds, to, mutableMapOf())

        /**
         * Start of the range.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun from(): OffsetDateTime = from.getRequired("from")

        /**
         * The most recent sample (taken every 15 s).
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun latest(): Optional<Latest> = latest.getOptional("latest")

        /**
         * The sandbox.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun sandboxId(): String = sandboxId.getRequired("sandbox_id")

        /**
         * Per-minute samples in the range; empty when none are stored.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun series(): List<Series> = series.getRequired("series")

        /**
         * Series resolution in seconds (always 60).
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun stepSeconds(): Long = stepSeconds.getRequired("step_seconds")

        /**
         * End of the range.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun to(): OffsetDateTime = to.getRequired("to")

        /**
         * Returns the raw JSON value of [from].
         *
         * Unlike [from], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("from") @ExcludeMissing fun _from(): JsonField<OffsetDateTime> = from

        /**
         * Returns the raw JSON value of [latest].
         *
         * Unlike [latest], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("latest") @ExcludeMissing fun _latest(): JsonField<Latest> = latest

        /**
         * Returns the raw JSON value of [sandboxId].
         *
         * Unlike [sandboxId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("sandbox_id") @ExcludeMissing fun _sandboxId(): JsonField<String> = sandboxId

        /**
         * Returns the raw JSON value of [series].
         *
         * Unlike [series], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("series") @ExcludeMissing fun _series(): JsonField<List<Series>> = series

        /**
         * Returns the raw JSON value of [stepSeconds].
         *
         * Unlike [stepSeconds], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("step_seconds")
        @ExcludeMissing
        fun _stepSeconds(): JsonField<Long> = stepSeconds

        /**
         * Returns the raw JSON value of [to].
         *
         * Unlike [to], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("to") @ExcludeMissing fun _to(): JsonField<OffsetDateTime> = to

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
             * .from()
             * .latest()
             * .sandboxId()
             * .series()
             * .stepSeconds()
             * .to()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Data]. */
        class Builder internal constructor() {

            private var from: JsonField<OffsetDateTime>? = null
            private var latest: JsonField<Latest>? = null
            private var sandboxId: JsonField<String>? = null
            private var series: JsonField<MutableList<Series>>? = null
            private var stepSeconds: JsonField<Long>? = null
            private var to: JsonField<OffsetDateTime>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(data: Data) = apply {
                from = data.from
                latest = data.latest
                sandboxId = data.sandboxId
                series = data.series.map { it.toMutableList() }
                stepSeconds = data.stepSeconds
                to = data.to
                additionalProperties = data.additionalProperties.toMutableMap()
            }

            /** Start of the range. */
            fun from(from: OffsetDateTime) = from(JsonField.of(from))

            /**
             * Sets [Builder.from] to an arbitrary JSON value.
             *
             * You should usually call [Builder.from] with a well-typed [OffsetDateTime] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun from(from: JsonField<OffsetDateTime>) = apply { this.from = from }

            /** The most recent sample (taken every 15 s). */
            fun latest(latest: Latest?) = latest(JsonField.ofNullable(latest))

            /** Alias for calling [Builder.latest] with `latest.orElse(null)`. */
            fun latest(latest: Optional<Latest>) = latest(latest.getOrNull())

            /**
             * Sets [Builder.latest] to an arbitrary JSON value.
             *
             * You should usually call [Builder.latest] with a well-typed [Latest] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun latest(latest: JsonField<Latest>) = apply { this.latest = latest }

            /** The sandbox. */
            fun sandboxId(sandboxId: String) = sandboxId(JsonField.of(sandboxId))

            /**
             * Sets [Builder.sandboxId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.sandboxId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun sandboxId(sandboxId: JsonField<String>) = apply { this.sandboxId = sandboxId }

            /** Per-minute samples in the range; empty when none are stored. */
            fun series(series: List<Series>) = series(JsonField.of(series))

            /**
             * Sets [Builder.series] to an arbitrary JSON value.
             *
             * You should usually call [Builder.series] with a well-typed `List<Series>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun series(series: JsonField<List<Series>>) = apply {
                this.series = series.map { it.toMutableList() }
            }

            /**
             * Adds a single [Series] to [Builder.series].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addSeries(series: Series) = apply {
                this.series =
                    (this.series ?: JsonField.of(mutableListOf())).also {
                        checkKnown("series", it).add(series)
                    }
            }

            /** Series resolution in seconds (always 60). */
            fun stepSeconds(stepSeconds: Long) = stepSeconds(JsonField.of(stepSeconds))

            /**
             * Sets [Builder.stepSeconds] to an arbitrary JSON value.
             *
             * You should usually call [Builder.stepSeconds] with a well-typed [Long] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun stepSeconds(stepSeconds: JsonField<Long>) = apply { this.stepSeconds = stepSeconds }

            /** End of the range. */
            fun to(to: OffsetDateTime) = to(JsonField.of(to))

            /**
             * Sets [Builder.to] to an arbitrary JSON value.
             *
             * You should usually call [Builder.to] with a well-typed [OffsetDateTime] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun to(to: JsonField<OffsetDateTime>) = apply { this.to = to }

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
             * .from()
             * .latest()
             * .sandboxId()
             * .series()
             * .stepSeconds()
             * .to()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Data =
                Data(
                    checkRequired("from", from),
                    checkRequired("latest", latest),
                    checkRequired("sandboxId", sandboxId),
                    checkRequired("series", series).map { it.toImmutable() },
                    checkRequired("stepSeconds", stepSeconds),
                    checkRequired("to", to),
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

            from()
            latest().ifPresent { it.validate() }
            sandboxId()
            series().forEach { it.validate() }
            stepSeconds()
            to()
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
            (if (from.asKnown().isPresent) 1 else 0) +
                (latest.asKnown().getOrNull()?.validity() ?: 0) +
                (if (sandboxId.asKnown().isPresent) 1 else 0) +
                (series.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (if (stepSeconds.asKnown().isPresent) 1 else 0) +
                (if (to.asKnown().isPresent) 1 else 0)

        /** The most recent sample (taken every 15 s). */
        class Latest
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val cpuCores: JsonField<Double>,
            private val diskBytes: JsonField<Long>,
            private val gpus: JsonField<List<Gpu>>,
            private val memBytes: JsonField<Long>,
            private val netRxBytes: JsonField<Long>,
            private val netTxBytes: JsonField<Long>,
            private val ts: JsonField<OffsetDateTime>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("cpu_cores")
                @ExcludeMissing
                cpuCores: JsonField<Double> = JsonMissing.of(),
                @JsonProperty("disk_bytes")
                @ExcludeMissing
                diskBytes: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("gpus") @ExcludeMissing gpus: JsonField<List<Gpu>> = JsonMissing.of(),
                @JsonProperty("mem_bytes")
                @ExcludeMissing
                memBytes: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("net_rx_bytes")
                @ExcludeMissing
                netRxBytes: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("net_tx_bytes")
                @ExcludeMissing
                netTxBytes: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("ts") @ExcludeMissing ts: JsonField<OffsetDateTime> = JsonMissing.of(),
            ) : this(
                cpuCores,
                diskBytes,
                gpus,
                memBytes,
                netRxBytes,
                netTxBytes,
                ts,
                mutableMapOf(),
            )

            /**
             * Host-measured (trusted). Average since the previous sample (usually about 15 s
             * earlier; for the first, since the sandbox started), in cores: CPU used by the whole
             * sandbox VM, its virtualization overhead included, so a busy sandbox can read above
             * its `cpu`, by up to 1 core. `null` when not reported for this period.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun cpuCores(): Optional<Double> = cpuCores.getOptional("cpu_cores")

            /**
             * Bytes used on `/data`, the sandbox's disk, measured outside the sandbox every one to
             * two minutes; for display only. It doesn't include the root filesystem. `null` when
             * not measured.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun diskBytes(): Optional<Long> = diskBytes.getOptional("disk_bytes")

            /**
             * One entry per GPU, ordered by `index`; `null` when not reported for this period (for
             * example, sandboxes started before GPU metrics, or images without glibc).
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun gpus(): Optional<List<Gpu>> = gpus.getOptional("gpus")

            /**
             * Guest-reported, display only. Memory used inside the sandbox: its processes, page
             * cache in active use, and what it keeps in memory, such as files in `/dev/shm` and the
             * kept output of its execs. Not the sandbox VM's total. Bytes, at the latest sample.
             * `null` when not reported for this period.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun memBytes(): Optional<Long> = memBytes.getOptional("mem_bytes")

            /**
             * Host-measured (trusted). Bytes received by the sandbox since the previous sample
             * (usually about 15 s earlier; for the first, since the sandbox started). `null` when
             * not reported.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun netRxBytes(): Optional<Long> = netRxBytes.getOptional("net_rx_bytes")

            /**
             * Host-measured (trusted). Bytes sent from the sandbox since the previous sample
             * (usually about 15 s earlier; for the first, since the sandbox started). `null` when
             * not reported.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun netTxBytes(): Optional<Long> = netTxBytes.getOptional("net_tx_bytes")

            /**
             * When the latest sample was taken. Each value in `latest` is from within a minute of
             * it, except `disk_bytes`, which is refreshed every one to two minutes and shown for up
             * to four, and `gpus`; both may be newer than `ts`.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun ts(): OffsetDateTime = ts.getRequired("ts")

            /**
             * Returns the raw JSON value of [cpuCores].
             *
             * Unlike [cpuCores], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("cpu_cores") @ExcludeMissing fun _cpuCores(): JsonField<Double> = cpuCores

            /**
             * Returns the raw JSON value of [diskBytes].
             *
             * Unlike [diskBytes], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("disk_bytes")
            @ExcludeMissing
            fun _diskBytes(): JsonField<Long> = diskBytes

            /**
             * Returns the raw JSON value of [gpus].
             *
             * Unlike [gpus], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("gpus") @ExcludeMissing fun _gpus(): JsonField<List<Gpu>> = gpus

            /**
             * Returns the raw JSON value of [memBytes].
             *
             * Unlike [memBytes], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("mem_bytes") @ExcludeMissing fun _memBytes(): JsonField<Long> = memBytes

            /**
             * Returns the raw JSON value of [netRxBytes].
             *
             * Unlike [netRxBytes], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("net_rx_bytes")
            @ExcludeMissing
            fun _netRxBytes(): JsonField<Long> = netRxBytes

            /**
             * Returns the raw JSON value of [netTxBytes].
             *
             * Unlike [netTxBytes], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("net_tx_bytes")
            @ExcludeMissing
            fun _netTxBytes(): JsonField<Long> = netTxBytes

            /**
             * Returns the raw JSON value of [ts].
             *
             * Unlike [ts], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("ts") @ExcludeMissing fun _ts(): JsonField<OffsetDateTime> = ts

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
                 * Returns a mutable builder for constructing an instance of [Latest].
                 *
                 * The following fields are required:
                 * ```java
                 * .cpuCores()
                 * .diskBytes()
                 * .gpus()
                 * .memBytes()
                 * .netRxBytes()
                 * .netTxBytes()
                 * .ts()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Latest]. */
            class Builder internal constructor() {

                private var cpuCores: JsonField<Double>? = null
                private var diskBytes: JsonField<Long>? = null
                private var gpus: JsonField<MutableList<Gpu>>? = null
                private var memBytes: JsonField<Long>? = null
                private var netRxBytes: JsonField<Long>? = null
                private var netTxBytes: JsonField<Long>? = null
                private var ts: JsonField<OffsetDateTime>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(latest: Latest) = apply {
                    cpuCores = latest.cpuCores
                    diskBytes = latest.diskBytes
                    gpus = latest.gpus.map { it.toMutableList() }
                    memBytes = latest.memBytes
                    netRxBytes = latest.netRxBytes
                    netTxBytes = latest.netTxBytes
                    ts = latest.ts
                    additionalProperties = latest.additionalProperties.toMutableMap()
                }

                /**
                 * Host-measured (trusted). Average since the previous sample (usually about 15 s
                 * earlier; for the first, since the sandbox started), in cores: CPU used by the
                 * whole sandbox VM, its virtualization overhead included, so a busy sandbox can
                 * read above its `cpu`, by up to 1 core. `null` when not reported for this period.
                 */
                fun cpuCores(cpuCores: Double?) = cpuCores(JsonField.ofNullable(cpuCores))

                /**
                 * Alias for [Builder.cpuCores].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun cpuCores(cpuCores: Double) = cpuCores(cpuCores as Double?)

                /** Alias for calling [Builder.cpuCores] with `cpuCores.orElse(null)`. */
                fun cpuCores(cpuCores: Optional<Double>) = cpuCores(cpuCores.getOrNull())

                /**
                 * Sets [Builder.cpuCores] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.cpuCores] with a well-typed [Double] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun cpuCores(cpuCores: JsonField<Double>) = apply { this.cpuCores = cpuCores }

                /**
                 * Bytes used on `/data`, the sandbox's disk, measured outside the sandbox every one
                 * to two minutes; for display only. It doesn't include the root filesystem. `null`
                 * when not measured.
                 */
                fun diskBytes(diskBytes: Long?) = diskBytes(JsonField.ofNullable(diskBytes))

                /**
                 * Alias for [Builder.diskBytes].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun diskBytes(diskBytes: Long) = diskBytes(diskBytes as Long?)

                /** Alias for calling [Builder.diskBytes] with `diskBytes.orElse(null)`. */
                fun diskBytes(diskBytes: Optional<Long>) = diskBytes(diskBytes.getOrNull())

                /**
                 * Sets [Builder.diskBytes] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.diskBytes] with a well-typed [Long] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun diskBytes(diskBytes: JsonField<Long>) = apply { this.diskBytes = diskBytes }

                /**
                 * One entry per GPU, ordered by `index`; `null` when not reported for this period
                 * (for example, sandboxes started before GPU metrics, or images without glibc).
                 */
                fun gpus(gpus: List<Gpu>?) = gpus(JsonField.ofNullable(gpus))

                /** Alias for calling [Builder.gpus] with `gpus.orElse(null)`. */
                fun gpus(gpus: Optional<List<Gpu>>) = gpus(gpus.getOrNull())

                /**
                 * Sets [Builder.gpus] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.gpus] with a well-typed `List<Gpu>` value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun gpus(gpus: JsonField<List<Gpu>>) = apply {
                    this.gpus = gpus.map { it.toMutableList() }
                }

                /**
                 * Adds a single [Gpu] to [gpus].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addGpu(gpu: Gpu) = apply {
                    gpus =
                        (gpus ?: JsonField.of(mutableListOf())).also {
                            checkKnown("gpus", it).add(gpu)
                        }
                }

                /**
                 * Guest-reported, display only. Memory used inside the sandbox: its processes, page
                 * cache in active use, and what it keeps in memory, such as files in `/dev/shm` and
                 * the kept output of its execs. Not the sandbox VM's total. Bytes, at the latest
                 * sample. `null` when not reported for this period.
                 */
                fun memBytes(memBytes: Long?) = memBytes(JsonField.ofNullable(memBytes))

                /**
                 * Alias for [Builder.memBytes].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun memBytes(memBytes: Long) = memBytes(memBytes as Long?)

                /** Alias for calling [Builder.memBytes] with `memBytes.orElse(null)`. */
                fun memBytes(memBytes: Optional<Long>) = memBytes(memBytes.getOrNull())

                /**
                 * Sets [Builder.memBytes] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.memBytes] with a well-typed [Long] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun memBytes(memBytes: JsonField<Long>) = apply { this.memBytes = memBytes }

                /**
                 * Host-measured (trusted). Bytes received by the sandbox since the previous sample
                 * (usually about 15 s earlier; for the first, since the sandbox started). `null`
                 * when not reported.
                 */
                fun netRxBytes(netRxBytes: Long?) = netRxBytes(JsonField.ofNullable(netRxBytes))

                /**
                 * Alias for [Builder.netRxBytes].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun netRxBytes(netRxBytes: Long) = netRxBytes(netRxBytes as Long?)

                /** Alias for calling [Builder.netRxBytes] with `netRxBytes.orElse(null)`. */
                fun netRxBytes(netRxBytes: Optional<Long>) = netRxBytes(netRxBytes.getOrNull())

                /**
                 * Sets [Builder.netRxBytes] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.netRxBytes] with a well-typed [Long] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun netRxBytes(netRxBytes: JsonField<Long>) = apply { this.netRxBytes = netRxBytes }

                /**
                 * Host-measured (trusted). Bytes sent from the sandbox since the previous sample
                 * (usually about 15 s earlier; for the first, since the sandbox started). `null`
                 * when not reported.
                 */
                fun netTxBytes(netTxBytes: Long?) = netTxBytes(JsonField.ofNullable(netTxBytes))

                /**
                 * Alias for [Builder.netTxBytes].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun netTxBytes(netTxBytes: Long) = netTxBytes(netTxBytes as Long?)

                /** Alias for calling [Builder.netTxBytes] with `netTxBytes.orElse(null)`. */
                fun netTxBytes(netTxBytes: Optional<Long>) = netTxBytes(netTxBytes.getOrNull())

                /**
                 * Sets [Builder.netTxBytes] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.netTxBytes] with a well-typed [Long] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun netTxBytes(netTxBytes: JsonField<Long>) = apply { this.netTxBytes = netTxBytes }

                /**
                 * When the latest sample was taken. Each value in `latest` is from within a minute
                 * of it, except `disk_bytes`, which is refreshed every one to two minutes and shown
                 * for up to four, and `gpus`; both may be newer than `ts`.
                 */
                fun ts(ts: OffsetDateTime) = ts(JsonField.of(ts))

                /**
                 * Sets [Builder.ts] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.ts] with a well-typed [OffsetDateTime] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun ts(ts: JsonField<OffsetDateTime>) = apply { this.ts = ts }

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
                 * Returns an immutable instance of [Latest].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .cpuCores()
                 * .diskBytes()
                 * .gpus()
                 * .memBytes()
                 * .netRxBytes()
                 * .netTxBytes()
                 * .ts()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Latest =
                    Latest(
                        checkRequired("cpuCores", cpuCores),
                        checkRequired("diskBytes", diskBytes),
                        checkRequired("gpus", gpus).map { it.toImmutable() },
                        checkRequired("memBytes", memBytes),
                        checkRequired("netRxBytes", netRxBytes),
                        checkRequired("netTxBytes", netTxBytes),
                        checkRequired("ts", ts),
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
            fun validate(): Latest = apply {
                if (validated) {
                    return@apply
                }

                cpuCores()
                diskBytes()
                gpus().ifPresent { it.forEach { it.validate() } }
                memBytes()
                netRxBytes()
                netTxBytes()
                ts()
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
                (if (cpuCores.asKnown().isPresent) 1 else 0) +
                    (if (diskBytes.asKnown().isPresent) 1 else 0) +
                    (gpus.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                    (if (memBytes.asKnown().isPresent) 1 else 0) +
                    (if (netRxBytes.asKnown().isPresent) 1 else 0) +
                    (if (netTxBytes.asKnown().isPresent) 1 else 0) +
                    (if (ts.asKnown().isPresent) 1 else 0)

            /** One GPU in the latest sample. */
            class Gpu
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val index: JsonField<Long>,
                private val memBytes: JsonField<Long>,
                private val util: JsonField<Double>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("index")
                    @ExcludeMissing
                    index: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("mem_bytes")
                    @ExcludeMissing
                    memBytes: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("util") @ExcludeMissing util: JsonField<Double> = JsonMissing.of(),
                ) : this(index, memBytes, util, mutableMapOf())

                /**
                 * The GPU's number as `nvidia-smi` shows it inside the sandbox.
                 *
                 * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun index(): Long = index.getRequired("index")

                /**
                 * Guest-reported, display only. GPU memory in use, as `nvidia-smi` reports it (the
                 * driver's own allocations included), bytes, measured in MiB. `null` when not
                 * reported.
                 *
                 * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g.
                 *   if the server responded with an unexpected value).
                 */
                fun memBytes(): Optional<Long> = memBytes.getOptional("mem_bytes")

                /**
                 * Guest-reported, display only. Share of time a kernel was running on the GPU,
                 * percent, averaged over the GPU driver's recent samples before the reading; not
                 * how many of the GPU's cores were busy. `null` when not reported.
                 *
                 * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g.
                 *   if the server responded with an unexpected value).
                 */
                fun util(): Optional<Double> = util.getOptional("util")

                /**
                 * Returns the raw JSON value of [index].
                 *
                 * Unlike [index], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("index") @ExcludeMissing fun _index(): JsonField<Long> = index

                /**
                 * Returns the raw JSON value of [memBytes].
                 *
                 * Unlike [memBytes], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("mem_bytes")
                @ExcludeMissing
                fun _memBytes(): JsonField<Long> = memBytes

                /**
                 * Returns the raw JSON value of [util].
                 *
                 * Unlike [util], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("util") @ExcludeMissing fun _util(): JsonField<Double> = util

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
                     * Returns a mutable builder for constructing an instance of [Gpu].
                     *
                     * The following fields are required:
                     * ```java
                     * .index()
                     * .memBytes()
                     * .util()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [Gpu]. */
                class Builder internal constructor() {

                    private var index: JsonField<Long>? = null
                    private var memBytes: JsonField<Long>? = null
                    private var util: JsonField<Double>? = null
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(gpu: Gpu) = apply {
                        index = gpu.index
                        memBytes = gpu.memBytes
                        util = gpu.util
                        additionalProperties = gpu.additionalProperties.toMutableMap()
                    }

                    /** The GPU's number as `nvidia-smi` shows it inside the sandbox. */
                    fun index(index: Long) = index(JsonField.of(index))

                    /**
                     * Sets [Builder.index] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.index] with a well-typed [Long] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun index(index: JsonField<Long>) = apply { this.index = index }

                    /**
                     * Guest-reported, display only. GPU memory in use, as `nvidia-smi` reports it
                     * (the driver's own allocations included), bytes, measured in MiB. `null` when
                     * not reported.
                     */
                    fun memBytes(memBytes: Long?) = memBytes(JsonField.ofNullable(memBytes))

                    /**
                     * Alias for [Builder.memBytes].
                     *
                     * This unboxed primitive overload exists for backwards compatibility.
                     */
                    fun memBytes(memBytes: Long) = memBytes(memBytes as Long?)

                    /** Alias for calling [Builder.memBytes] with `memBytes.orElse(null)`. */
                    fun memBytes(memBytes: Optional<Long>) = memBytes(memBytes.getOrNull())

                    /**
                     * Sets [Builder.memBytes] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.memBytes] with a well-typed [Long] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun memBytes(memBytes: JsonField<Long>) = apply { this.memBytes = memBytes }

                    /**
                     * Guest-reported, display only. Share of time a kernel was running on the GPU,
                     * percent, averaged over the GPU driver's recent samples before the reading;
                     * not how many of the GPU's cores were busy. `null` when not reported.
                     */
                    fun util(util: Double?) = util(JsonField.ofNullable(util))

                    /**
                     * Alias for [Builder.util].
                     *
                     * This unboxed primitive overload exists for backwards compatibility.
                     */
                    fun util(util: Double) = util(util as Double?)

                    /** Alias for calling [Builder.util] with `util.orElse(null)`. */
                    fun util(util: Optional<Double>) = util(util.getOrNull())

                    /**
                     * Sets [Builder.util] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.util] with a well-typed [Double] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun util(util: JsonField<Double>) = apply { this.util = util }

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
                     * Returns an immutable instance of [Gpu].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .index()
                     * .memBytes()
                     * .util()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): Gpu =
                        Gpu(
                            checkRequired("index", index),
                            checkRequired("memBytes", memBytes),
                            checkRequired("util", util),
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
                 * @throws TelnyxInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): Gpu = apply {
                    if (validated) {
                        return@apply
                    }

                    index()
                    memBytes()
                    util()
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
                    (if (index.asKnown().isPresent) 1 else 0) +
                        (if (memBytes.asKnown().isPresent) 1 else 0) +
                        (if (util.asKnown().isPresent) 1 else 0)

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Gpu &&
                        index == other.index &&
                        memBytes == other.memBytes &&
                        util == other.util &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(index, memBytes, util, additionalProperties)
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "Gpu{index=$index, memBytes=$memBytes, util=$util, additionalProperties=$additionalProperties}"
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Latest &&
                    cpuCores == other.cpuCores &&
                    diskBytes == other.diskBytes &&
                    gpus == other.gpus &&
                    memBytes == other.memBytes &&
                    netRxBytes == other.netRxBytes &&
                    netTxBytes == other.netTxBytes &&
                    ts == other.ts &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    cpuCores,
                    diskBytes,
                    gpus,
                    memBytes,
                    netRxBytes,
                    netTxBytes,
                    ts,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Latest{cpuCores=$cpuCores, diskBytes=$diskBytes, gpus=$gpus, memBytes=$memBytes, netRxBytes=$netRxBytes, netTxBytes=$netTxBytes, ts=$ts, additionalProperties=$additionalProperties}"
        }

        /** One minute of usage. */
        class Series
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val cpuCoresAvg: JsonField<Double>,
            private val cpuCoresMax: JsonField<Double>,
            private val diskBytes: JsonField<Long>,
            private val gpus: JsonField<List<Gpu>>,
            private val memBytesAvg: JsonField<Long>,
            private val memBytesMax: JsonField<Long>,
            private val netRxBytes: JsonField<Long>,
            private val netTxBytes: JsonField<Long>,
            private val ts: JsonField<OffsetDateTime>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("cpu_cores_avg")
                @ExcludeMissing
                cpuCoresAvg: JsonField<Double> = JsonMissing.of(),
                @JsonProperty("cpu_cores_max")
                @ExcludeMissing
                cpuCoresMax: JsonField<Double> = JsonMissing.of(),
                @JsonProperty("disk_bytes")
                @ExcludeMissing
                diskBytes: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("gpus") @ExcludeMissing gpus: JsonField<List<Gpu>> = JsonMissing.of(),
                @JsonProperty("mem_bytes_avg")
                @ExcludeMissing
                memBytesAvg: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("mem_bytes_max")
                @ExcludeMissing
                memBytesMax: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("net_rx_bytes")
                @ExcludeMissing
                netRxBytes: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("net_tx_bytes")
                @ExcludeMissing
                netTxBytes: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("ts") @ExcludeMissing ts: JsonField<OffsetDateTime> = JsonMissing.of(),
            ) : this(
                cpuCoresAvg,
                cpuCoresMax,
                diskBytes,
                gpus,
                memBytesAvg,
                memBytesMax,
                netRxBytes,
                netTxBytes,
                ts,
                mutableMapOf(),
            )

            /**
             * Host-measured (trusted). Average over the minute, in cores: CPU used by the whole
             * sandbox VM, its virtualization overhead included, so a busy sandbox can read above
             * its `cpu`, by up to 1 core. `null` when not reported for this period.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun cpuCoresAvg(): Optional<Double> = cpuCoresAvg.getOptional("cpu_cores_avg")

            /**
             * Host-measured (trusted). Peak in the minute: the busiest interval between two samples
             * (about 15 s), in cores: CPU used by the whole sandbox VM, its virtualization overhead
             * included, so a busy sandbox can read above its `cpu`, by up to 1 core. `null` when
             * not reported for this period.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun cpuCoresMax(): Optional<Double> = cpuCoresMax.getOptional("cpu_cores_max")

            /**
             * Bytes used on `/data` at the minute's last measurement. `null` when not measured in
             * that minute.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun diskBytes(): Optional<Long> = diskBytes.getOptional("disk_bytes")

            /**
             * One entry per GPU, ordered by `index`; `null` when not reported for this period (for
             * example, sandboxes started before GPU metrics, or images without glibc).
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun gpus(): Optional<List<Gpu>> = gpus.getOptional("gpus")

            /**
             * Guest-reported, display only. Memory used inside the sandbox: its processes, page
             * cache in active use, and what it keeps in memory, such as files in `/dev/shm` and the
             * kept output of its execs. Not the sandbox VM's total. Average of the minute's samples
             * (about every 15 s), bytes. `null` when not reported for this period.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun memBytesAvg(): Optional<Long> = memBytesAvg.getOptional("mem_bytes_avg")

            /**
             * Guest-reported, display only. Memory used inside the sandbox: its processes, page
             * cache in active use, and what it keeps in memory, such as files in `/dev/shm` and the
             * kept output of its execs. Not the sandbox VM's total. Highest of the minute's
             * samples, bytes. `null` when not reported for this period.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun memBytesMax(): Optional<Long> = memBytesMax.getOptional("mem_bytes_max")

            /**
             * Host-measured (trusted). Bytes received by the sandbox in the minute. After a gap in
             * measurement, the gap's bytes are in the first minute measured after it. `null` when
             * not reported.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun netRxBytes(): Optional<Long> = netRxBytes.getOptional("net_rx_bytes")

            /**
             * Host-measured (trusted). Bytes sent from the sandbox in the minute. After a gap in
             * measurement, the gap's bytes are in the first minute measured after it. `null` when
             * not reported.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun netTxBytes(): Optional<Long> = netTxBytes.getOptional("net_tx_bytes")

            /**
             * Start of the minute.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun ts(): OffsetDateTime = ts.getRequired("ts")

            /**
             * Returns the raw JSON value of [cpuCoresAvg].
             *
             * Unlike [cpuCoresAvg], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("cpu_cores_avg")
            @ExcludeMissing
            fun _cpuCoresAvg(): JsonField<Double> = cpuCoresAvg

            /**
             * Returns the raw JSON value of [cpuCoresMax].
             *
             * Unlike [cpuCoresMax], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("cpu_cores_max")
            @ExcludeMissing
            fun _cpuCoresMax(): JsonField<Double> = cpuCoresMax

            /**
             * Returns the raw JSON value of [diskBytes].
             *
             * Unlike [diskBytes], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("disk_bytes")
            @ExcludeMissing
            fun _diskBytes(): JsonField<Long> = diskBytes

            /**
             * Returns the raw JSON value of [gpus].
             *
             * Unlike [gpus], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("gpus") @ExcludeMissing fun _gpus(): JsonField<List<Gpu>> = gpus

            /**
             * Returns the raw JSON value of [memBytesAvg].
             *
             * Unlike [memBytesAvg], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("mem_bytes_avg")
            @ExcludeMissing
            fun _memBytesAvg(): JsonField<Long> = memBytesAvg

            /**
             * Returns the raw JSON value of [memBytesMax].
             *
             * Unlike [memBytesMax], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("mem_bytes_max")
            @ExcludeMissing
            fun _memBytesMax(): JsonField<Long> = memBytesMax

            /**
             * Returns the raw JSON value of [netRxBytes].
             *
             * Unlike [netRxBytes], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("net_rx_bytes")
            @ExcludeMissing
            fun _netRxBytes(): JsonField<Long> = netRxBytes

            /**
             * Returns the raw JSON value of [netTxBytes].
             *
             * Unlike [netTxBytes], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("net_tx_bytes")
            @ExcludeMissing
            fun _netTxBytes(): JsonField<Long> = netTxBytes

            /**
             * Returns the raw JSON value of [ts].
             *
             * Unlike [ts], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("ts") @ExcludeMissing fun _ts(): JsonField<OffsetDateTime> = ts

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
                 * Returns a mutable builder for constructing an instance of [Series].
                 *
                 * The following fields are required:
                 * ```java
                 * .cpuCoresAvg()
                 * .cpuCoresMax()
                 * .diskBytes()
                 * .gpus()
                 * .memBytesAvg()
                 * .memBytesMax()
                 * .netRxBytes()
                 * .netTxBytes()
                 * .ts()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Series]. */
            class Builder internal constructor() {

                private var cpuCoresAvg: JsonField<Double>? = null
                private var cpuCoresMax: JsonField<Double>? = null
                private var diskBytes: JsonField<Long>? = null
                private var gpus: JsonField<MutableList<Gpu>>? = null
                private var memBytesAvg: JsonField<Long>? = null
                private var memBytesMax: JsonField<Long>? = null
                private var netRxBytes: JsonField<Long>? = null
                private var netTxBytes: JsonField<Long>? = null
                private var ts: JsonField<OffsetDateTime>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(series: Series) = apply {
                    cpuCoresAvg = series.cpuCoresAvg
                    cpuCoresMax = series.cpuCoresMax
                    diskBytes = series.diskBytes
                    gpus = series.gpus.map { it.toMutableList() }
                    memBytesAvg = series.memBytesAvg
                    memBytesMax = series.memBytesMax
                    netRxBytes = series.netRxBytes
                    netTxBytes = series.netTxBytes
                    ts = series.ts
                    additionalProperties = series.additionalProperties.toMutableMap()
                }

                /**
                 * Host-measured (trusted). Average over the minute, in cores: CPU used by the whole
                 * sandbox VM, its virtualization overhead included, so a busy sandbox can read
                 * above its `cpu`, by up to 1 core. `null` when not reported for this period.
                 */
                fun cpuCoresAvg(cpuCoresAvg: Double?) =
                    cpuCoresAvg(JsonField.ofNullable(cpuCoresAvg))

                /**
                 * Alias for [Builder.cpuCoresAvg].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun cpuCoresAvg(cpuCoresAvg: Double) = cpuCoresAvg(cpuCoresAvg as Double?)

                /** Alias for calling [Builder.cpuCoresAvg] with `cpuCoresAvg.orElse(null)`. */
                fun cpuCoresAvg(cpuCoresAvg: Optional<Double>) =
                    cpuCoresAvg(cpuCoresAvg.getOrNull())

                /**
                 * Sets [Builder.cpuCoresAvg] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.cpuCoresAvg] with a well-typed [Double] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun cpuCoresAvg(cpuCoresAvg: JsonField<Double>) = apply {
                    this.cpuCoresAvg = cpuCoresAvg
                }

                /**
                 * Host-measured (trusted). Peak in the minute: the busiest interval between two
                 * samples (about 15 s), in cores: CPU used by the whole sandbox VM, its
                 * virtualization overhead included, so a busy sandbox can read above its `cpu`, by
                 * up to 1 core. `null` when not reported for this period.
                 */
                fun cpuCoresMax(cpuCoresMax: Double?) =
                    cpuCoresMax(JsonField.ofNullable(cpuCoresMax))

                /**
                 * Alias for [Builder.cpuCoresMax].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun cpuCoresMax(cpuCoresMax: Double) = cpuCoresMax(cpuCoresMax as Double?)

                /** Alias for calling [Builder.cpuCoresMax] with `cpuCoresMax.orElse(null)`. */
                fun cpuCoresMax(cpuCoresMax: Optional<Double>) =
                    cpuCoresMax(cpuCoresMax.getOrNull())

                /**
                 * Sets [Builder.cpuCoresMax] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.cpuCoresMax] with a well-typed [Double] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun cpuCoresMax(cpuCoresMax: JsonField<Double>) = apply {
                    this.cpuCoresMax = cpuCoresMax
                }

                /**
                 * Bytes used on `/data` at the minute's last measurement. `null` when not measured
                 * in that minute.
                 */
                fun diskBytes(diskBytes: Long?) = diskBytes(JsonField.ofNullable(diskBytes))

                /**
                 * Alias for [Builder.diskBytes].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun diskBytes(diskBytes: Long) = diskBytes(diskBytes as Long?)

                /** Alias for calling [Builder.diskBytes] with `diskBytes.orElse(null)`. */
                fun diskBytes(diskBytes: Optional<Long>) = diskBytes(diskBytes.getOrNull())

                /**
                 * Sets [Builder.diskBytes] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.diskBytes] with a well-typed [Long] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun diskBytes(diskBytes: JsonField<Long>) = apply { this.diskBytes = diskBytes }

                /**
                 * One entry per GPU, ordered by `index`; `null` when not reported for this period
                 * (for example, sandboxes started before GPU metrics, or images without glibc).
                 */
                fun gpus(gpus: List<Gpu>?) = gpus(JsonField.ofNullable(gpus))

                /** Alias for calling [Builder.gpus] with `gpus.orElse(null)`. */
                fun gpus(gpus: Optional<List<Gpu>>) = gpus(gpus.getOrNull())

                /**
                 * Sets [Builder.gpus] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.gpus] with a well-typed `List<Gpu>` value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun gpus(gpus: JsonField<List<Gpu>>) = apply {
                    this.gpus = gpus.map { it.toMutableList() }
                }

                /**
                 * Adds a single [Gpu] to [gpus].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addGpu(gpu: Gpu) = apply {
                    gpus =
                        (gpus ?: JsonField.of(mutableListOf())).also {
                            checkKnown("gpus", it).add(gpu)
                        }
                }

                /**
                 * Guest-reported, display only. Memory used inside the sandbox: its processes, page
                 * cache in active use, and what it keeps in memory, such as files in `/dev/shm` and
                 * the kept output of its execs. Not the sandbox VM's total. Average of the minute's
                 * samples (about every 15 s), bytes. `null` when not reported for this period.
                 */
                fun memBytesAvg(memBytesAvg: Long?) = memBytesAvg(JsonField.ofNullable(memBytesAvg))

                /**
                 * Alias for [Builder.memBytesAvg].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun memBytesAvg(memBytesAvg: Long) = memBytesAvg(memBytesAvg as Long?)

                /** Alias for calling [Builder.memBytesAvg] with `memBytesAvg.orElse(null)`. */
                fun memBytesAvg(memBytesAvg: Optional<Long>) = memBytesAvg(memBytesAvg.getOrNull())

                /**
                 * Sets [Builder.memBytesAvg] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.memBytesAvg] with a well-typed [Long] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun memBytesAvg(memBytesAvg: JsonField<Long>) = apply {
                    this.memBytesAvg = memBytesAvg
                }

                /**
                 * Guest-reported, display only. Memory used inside the sandbox: its processes, page
                 * cache in active use, and what it keeps in memory, such as files in `/dev/shm` and
                 * the kept output of its execs. Not the sandbox VM's total. Highest of the minute's
                 * samples, bytes. `null` when not reported for this period.
                 */
                fun memBytesMax(memBytesMax: Long?) = memBytesMax(JsonField.ofNullable(memBytesMax))

                /**
                 * Alias for [Builder.memBytesMax].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun memBytesMax(memBytesMax: Long) = memBytesMax(memBytesMax as Long?)

                /** Alias for calling [Builder.memBytesMax] with `memBytesMax.orElse(null)`. */
                fun memBytesMax(memBytesMax: Optional<Long>) = memBytesMax(memBytesMax.getOrNull())

                /**
                 * Sets [Builder.memBytesMax] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.memBytesMax] with a well-typed [Long] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun memBytesMax(memBytesMax: JsonField<Long>) = apply {
                    this.memBytesMax = memBytesMax
                }

                /**
                 * Host-measured (trusted). Bytes received by the sandbox in the minute. After a gap
                 * in measurement, the gap's bytes are in the first minute measured after it. `null`
                 * when not reported.
                 */
                fun netRxBytes(netRxBytes: Long?) = netRxBytes(JsonField.ofNullable(netRxBytes))

                /**
                 * Alias for [Builder.netRxBytes].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun netRxBytes(netRxBytes: Long) = netRxBytes(netRxBytes as Long?)

                /** Alias for calling [Builder.netRxBytes] with `netRxBytes.orElse(null)`. */
                fun netRxBytes(netRxBytes: Optional<Long>) = netRxBytes(netRxBytes.getOrNull())

                /**
                 * Sets [Builder.netRxBytes] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.netRxBytes] with a well-typed [Long] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun netRxBytes(netRxBytes: JsonField<Long>) = apply { this.netRxBytes = netRxBytes }

                /**
                 * Host-measured (trusted). Bytes sent from the sandbox in the minute. After a gap
                 * in measurement, the gap's bytes are in the first minute measured after it. `null`
                 * when not reported.
                 */
                fun netTxBytes(netTxBytes: Long?) = netTxBytes(JsonField.ofNullable(netTxBytes))

                /**
                 * Alias for [Builder.netTxBytes].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun netTxBytes(netTxBytes: Long) = netTxBytes(netTxBytes as Long?)

                /** Alias for calling [Builder.netTxBytes] with `netTxBytes.orElse(null)`. */
                fun netTxBytes(netTxBytes: Optional<Long>) = netTxBytes(netTxBytes.getOrNull())

                /**
                 * Sets [Builder.netTxBytes] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.netTxBytes] with a well-typed [Long] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun netTxBytes(netTxBytes: JsonField<Long>) = apply { this.netTxBytes = netTxBytes }

                /** Start of the minute. */
                fun ts(ts: OffsetDateTime) = ts(JsonField.of(ts))

                /**
                 * Sets [Builder.ts] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.ts] with a well-typed [OffsetDateTime] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun ts(ts: JsonField<OffsetDateTime>) = apply { this.ts = ts }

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
                 * Returns an immutable instance of [Series].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .cpuCoresAvg()
                 * .cpuCoresMax()
                 * .diskBytes()
                 * .gpus()
                 * .memBytesAvg()
                 * .memBytesMax()
                 * .netRxBytes()
                 * .netTxBytes()
                 * .ts()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Series =
                    Series(
                        checkRequired("cpuCoresAvg", cpuCoresAvg),
                        checkRequired("cpuCoresMax", cpuCoresMax),
                        checkRequired("diskBytes", diskBytes),
                        checkRequired("gpus", gpus).map { it.toImmutable() },
                        checkRequired("memBytesAvg", memBytesAvg),
                        checkRequired("memBytesMax", memBytesMax),
                        checkRequired("netRxBytes", netRxBytes),
                        checkRequired("netTxBytes", netTxBytes),
                        checkRequired("ts", ts),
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
            fun validate(): Series = apply {
                if (validated) {
                    return@apply
                }

                cpuCoresAvg()
                cpuCoresMax()
                diskBytes()
                gpus().ifPresent { it.forEach { it.validate() } }
                memBytesAvg()
                memBytesMax()
                netRxBytes()
                netTxBytes()
                ts()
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
                (if (cpuCoresAvg.asKnown().isPresent) 1 else 0) +
                    (if (cpuCoresMax.asKnown().isPresent) 1 else 0) +
                    (if (diskBytes.asKnown().isPresent) 1 else 0) +
                    (gpus.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                    (if (memBytesAvg.asKnown().isPresent) 1 else 0) +
                    (if (memBytesMax.asKnown().isPresent) 1 else 0) +
                    (if (netRxBytes.asKnown().isPresent) 1 else 0) +
                    (if (netTxBytes.asKnown().isPresent) 1 else 0) +
                    (if (ts.asKnown().isPresent) 1 else 0)

            /** One GPU in a per-minute sample. */
            class Gpu
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val index: JsonField<Long>,
                private val memBytes: JsonField<Long>,
                private val memBytesMax: JsonField<Long>,
                private val utilAvg: JsonField<Double>,
                private val utilMax: JsonField<Double>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("index")
                    @ExcludeMissing
                    index: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("mem_bytes")
                    @ExcludeMissing
                    memBytes: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("mem_bytes_max")
                    @ExcludeMissing
                    memBytesMax: JsonField<Long> = JsonMissing.of(),
                    @JsonProperty("util_avg")
                    @ExcludeMissing
                    utilAvg: JsonField<Double> = JsonMissing.of(),
                    @JsonProperty("util_max")
                    @ExcludeMissing
                    utilMax: JsonField<Double> = JsonMissing.of(),
                ) : this(index, memBytes, memBytesMax, utilAvg, utilMax, mutableMapOf())

                /**
                 * The GPU's number as `nvidia-smi` shows it inside the sandbox.
                 *
                 * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
                 *   unexpectedly missing or null (e.g. if the server responded with an unexpected
                 *   value).
                 */
                fun index(): Long = index.getRequired("index")

                /**
                 * Guest-reported, display only. GPU memory in use, as `nvidia-smi` reports it (the
                 * driver's own allocations included), measured in MiB. Average of the minute's
                 * readings, bytes. `null` when not reported for this period.
                 *
                 * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g.
                 *   if the server responded with an unexpected value).
                 */
                fun memBytes(): Optional<Long> = memBytes.getOptional("mem_bytes")

                /**
                 * Guest-reported, display only. GPU memory in use, as `nvidia-smi` reports it (the
                 * driver's own allocations included), measured in MiB. Highest of the minute's
                 * readings, bytes. `null` when not reported for this period.
                 *
                 * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g.
                 *   if the server responded with an unexpected value).
                 */
                fun memBytesMax(): Optional<Long> = memBytesMax.getOptional("mem_bytes_max")

                /**
                 * Guest-reported, display only. Share of time a kernel was running on the GPU,
                 * percent, averaged over the GPU driver's recent samples before each reading; not
                 * how many of the GPU's cores were busy. Average of the minute's readings (about
                 * every 15 s), percent. `null` when not reported for this period.
                 *
                 * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g.
                 *   if the server responded with an unexpected value).
                 */
                fun utilAvg(): Optional<Double> = utilAvg.getOptional("util_avg")

                /**
                 * Guest-reported, display only. Share of time a kernel was running on the GPU,
                 * percent, averaged over the GPU driver's recent samples before each reading; not
                 * how many of the GPU's cores were busy. The minute's busiest reading, percent.
                 * `null` when not reported for this period.
                 *
                 * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g.
                 *   if the server responded with an unexpected value).
                 */
                fun utilMax(): Optional<Double> = utilMax.getOptional("util_max")

                /**
                 * Returns the raw JSON value of [index].
                 *
                 * Unlike [index], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("index") @ExcludeMissing fun _index(): JsonField<Long> = index

                /**
                 * Returns the raw JSON value of [memBytes].
                 *
                 * Unlike [memBytes], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("mem_bytes")
                @ExcludeMissing
                fun _memBytes(): JsonField<Long> = memBytes

                /**
                 * Returns the raw JSON value of [memBytesMax].
                 *
                 * Unlike [memBytesMax], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("mem_bytes_max")
                @ExcludeMissing
                fun _memBytesMax(): JsonField<Long> = memBytesMax

                /**
                 * Returns the raw JSON value of [utilAvg].
                 *
                 * Unlike [utilAvg], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("util_avg")
                @ExcludeMissing
                fun _utilAvg(): JsonField<Double> = utilAvg

                /**
                 * Returns the raw JSON value of [utilMax].
                 *
                 * Unlike [utilMax], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("util_max")
                @ExcludeMissing
                fun _utilMax(): JsonField<Double> = utilMax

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
                     * Returns a mutable builder for constructing an instance of [Gpu].
                     *
                     * The following fields are required:
                     * ```java
                     * .index()
                     * .memBytes()
                     * .memBytesMax()
                     * .utilAvg()
                     * .utilMax()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [Gpu]. */
                class Builder internal constructor() {

                    private var index: JsonField<Long>? = null
                    private var memBytes: JsonField<Long>? = null
                    private var memBytesMax: JsonField<Long>? = null
                    private var utilAvg: JsonField<Double>? = null
                    private var utilMax: JsonField<Double>? = null
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(gpu: Gpu) = apply {
                        index = gpu.index
                        memBytes = gpu.memBytes
                        memBytesMax = gpu.memBytesMax
                        utilAvg = gpu.utilAvg
                        utilMax = gpu.utilMax
                        additionalProperties = gpu.additionalProperties.toMutableMap()
                    }

                    /** The GPU's number as `nvidia-smi` shows it inside the sandbox. */
                    fun index(index: Long) = index(JsonField.of(index))

                    /**
                     * Sets [Builder.index] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.index] with a well-typed [Long] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun index(index: JsonField<Long>) = apply { this.index = index }

                    /**
                     * Guest-reported, display only. GPU memory in use, as `nvidia-smi` reports it
                     * (the driver's own allocations included), measured in MiB. Average of the
                     * minute's readings, bytes. `null` when not reported for this period.
                     */
                    fun memBytes(memBytes: Long?) = memBytes(JsonField.ofNullable(memBytes))

                    /**
                     * Alias for [Builder.memBytes].
                     *
                     * This unboxed primitive overload exists for backwards compatibility.
                     */
                    fun memBytes(memBytes: Long) = memBytes(memBytes as Long?)

                    /** Alias for calling [Builder.memBytes] with `memBytes.orElse(null)`. */
                    fun memBytes(memBytes: Optional<Long>) = memBytes(memBytes.getOrNull())

                    /**
                     * Sets [Builder.memBytes] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.memBytes] with a well-typed [Long] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun memBytes(memBytes: JsonField<Long>) = apply { this.memBytes = memBytes }

                    /**
                     * Guest-reported, display only. GPU memory in use, as `nvidia-smi` reports it
                     * (the driver's own allocations included), measured in MiB. Highest of the
                     * minute's readings, bytes. `null` when not reported for this period.
                     */
                    fun memBytesMax(memBytesMax: Long?) =
                        memBytesMax(JsonField.ofNullable(memBytesMax))

                    /**
                     * Alias for [Builder.memBytesMax].
                     *
                     * This unboxed primitive overload exists for backwards compatibility.
                     */
                    fun memBytesMax(memBytesMax: Long) = memBytesMax(memBytesMax as Long?)

                    /** Alias for calling [Builder.memBytesMax] with `memBytesMax.orElse(null)`. */
                    fun memBytesMax(memBytesMax: Optional<Long>) =
                        memBytesMax(memBytesMax.getOrNull())

                    /**
                     * Sets [Builder.memBytesMax] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.memBytesMax] with a well-typed [Long] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun memBytesMax(memBytesMax: JsonField<Long>) = apply {
                        this.memBytesMax = memBytesMax
                    }

                    /**
                     * Guest-reported, display only. Share of time a kernel was running on the GPU,
                     * percent, averaged over the GPU driver's recent samples before each reading;
                     * not how many of the GPU's cores were busy. Average of the minute's readings
                     * (about every 15 s), percent. `null` when not reported for this period.
                     */
                    fun utilAvg(utilAvg: Double?) = utilAvg(JsonField.ofNullable(utilAvg))

                    /**
                     * Alias for [Builder.utilAvg].
                     *
                     * This unboxed primitive overload exists for backwards compatibility.
                     */
                    fun utilAvg(utilAvg: Double) = utilAvg(utilAvg as Double?)

                    /** Alias for calling [Builder.utilAvg] with `utilAvg.orElse(null)`. */
                    fun utilAvg(utilAvg: Optional<Double>) = utilAvg(utilAvg.getOrNull())

                    /**
                     * Sets [Builder.utilAvg] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.utilAvg] with a well-typed [Double] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun utilAvg(utilAvg: JsonField<Double>) = apply { this.utilAvg = utilAvg }

                    /**
                     * Guest-reported, display only. Share of time a kernel was running on the GPU,
                     * percent, averaged over the GPU driver's recent samples before each reading;
                     * not how many of the GPU's cores were busy. The minute's busiest reading,
                     * percent. `null` when not reported for this period.
                     */
                    fun utilMax(utilMax: Double?) = utilMax(JsonField.ofNullable(utilMax))

                    /**
                     * Alias for [Builder.utilMax].
                     *
                     * This unboxed primitive overload exists for backwards compatibility.
                     */
                    fun utilMax(utilMax: Double) = utilMax(utilMax as Double?)

                    /** Alias for calling [Builder.utilMax] with `utilMax.orElse(null)`. */
                    fun utilMax(utilMax: Optional<Double>) = utilMax(utilMax.getOrNull())

                    /**
                     * Sets [Builder.utilMax] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.utilMax] with a well-typed [Double] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun utilMax(utilMax: JsonField<Double>) = apply { this.utilMax = utilMax }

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
                     * Returns an immutable instance of [Gpu].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .index()
                     * .memBytes()
                     * .memBytesMax()
                     * .utilAvg()
                     * .utilMax()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): Gpu =
                        Gpu(
                            checkRequired("index", index),
                            checkRequired("memBytes", memBytes),
                            checkRequired("memBytesMax", memBytesMax),
                            checkRequired("utilAvg", utilAvg),
                            checkRequired("utilMax", utilMax),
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
                 * @throws TelnyxInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): Gpu = apply {
                    if (validated) {
                        return@apply
                    }

                    index()
                    memBytes()
                    memBytesMax()
                    utilAvg()
                    utilMax()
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
                    (if (index.asKnown().isPresent) 1 else 0) +
                        (if (memBytes.asKnown().isPresent) 1 else 0) +
                        (if (memBytesMax.asKnown().isPresent) 1 else 0) +
                        (if (utilAvg.asKnown().isPresent) 1 else 0) +
                        (if (utilMax.asKnown().isPresent) 1 else 0)

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Gpu &&
                        index == other.index &&
                        memBytes == other.memBytes &&
                        memBytesMax == other.memBytesMax &&
                        utilAvg == other.utilAvg &&
                        utilMax == other.utilMax &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(
                        index,
                        memBytes,
                        memBytesMax,
                        utilAvg,
                        utilMax,
                        additionalProperties,
                    )
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "Gpu{index=$index, memBytes=$memBytes, memBytesMax=$memBytesMax, utilAvg=$utilAvg, utilMax=$utilMax, additionalProperties=$additionalProperties}"
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Series &&
                    cpuCoresAvg == other.cpuCoresAvg &&
                    cpuCoresMax == other.cpuCoresMax &&
                    diskBytes == other.diskBytes &&
                    gpus == other.gpus &&
                    memBytesAvg == other.memBytesAvg &&
                    memBytesMax == other.memBytesMax &&
                    netRxBytes == other.netRxBytes &&
                    netTxBytes == other.netTxBytes &&
                    ts == other.ts &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    cpuCoresAvg,
                    cpuCoresMax,
                    diskBytes,
                    gpus,
                    memBytesAvg,
                    memBytesMax,
                    netRxBytes,
                    netTxBytes,
                    ts,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Series{cpuCoresAvg=$cpuCoresAvg, cpuCoresMax=$cpuCoresMax, diskBytes=$diskBytes, gpus=$gpus, memBytesAvg=$memBytesAvg, memBytesMax=$memBytesMax, netRxBytes=$netRxBytes, netTxBytes=$netTxBytes, ts=$ts, additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Data &&
                from == other.from &&
                latest == other.latest &&
                sandboxId == other.sandboxId &&
                series == other.series &&
                stepSeconds == other.stepSeconds &&
                to == other.to &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(from, latest, sandboxId, series, stepSeconds, to, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Data{from=$from, latest=$latest, sandboxId=$sandboxId, series=$series, stepSeconds=$stepSeconds, to=$to, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is SandboxRetrieveMetricsResponse &&
            data == other.data &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(data, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "SandboxRetrieveMetricsResponse{data=$data, additionalProperties=$additionalProperties}"
}
