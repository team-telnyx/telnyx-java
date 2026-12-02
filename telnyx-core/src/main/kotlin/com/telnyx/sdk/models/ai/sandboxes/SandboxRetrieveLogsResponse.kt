// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.sandboxes

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.ObjectCodec
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.SerializerProvider
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.BaseDeserializer
import com.telnyx.sdk.core.BaseSerializer
import com.telnyx.sdk.core.Enum
import com.telnyx.sdk.core.ExcludeMissing
import com.telnyx.sdk.core.JsonField
import com.telnyx.sdk.core.JsonMissing
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.checkKnown
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.core.getOrThrow
import com.telnyx.sdk.core.toImmutable
import com.telnyx.sdk.errors.TelnyxInvalidDataException
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * A page of stored output, in order. Paged by cursor: pass `meta.next_page_after` as `page[after]`
 * for the next page.
 */
class SandboxRetrieveLogsResponse
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val data: JsonField<List<Data>>,
    private val meta: JsonField<Meta>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("data") @ExcludeMissing data: JsonField<List<Data>> = JsonMissing.of(),
        @JsonProperty("meta") @ExcludeMissing meta: JsonField<Meta> = JsonMissing.of(),
    ) : this(data, meta, mutableMapOf())

    /**
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun data(): List<Data> = data.getRequired("data")

    /**
     * Pagination metadata for log reads, which page by cursor. A growing log can't be numbered or
     * counted stably, so there's no `page_number`, `total_pages` or `total_results`.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun meta(): Meta = meta.getRequired("meta")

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
         * Returns a mutable builder for constructing an instance of [SandboxRetrieveLogsResponse].
         *
         * The following fields are required:
         * ```java
         * .data()
         * .meta()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [SandboxRetrieveLogsResponse]. */
    class Builder internal constructor() {

        private var data: JsonField<MutableList<Data>>? = null
        private var meta: JsonField<Meta>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(sandboxRetrieveLogsResponse: SandboxRetrieveLogsResponse) = apply {
            data = sandboxRetrieveLogsResponse.data.map { it.toMutableList() }
            meta = sandboxRetrieveLogsResponse.meta
            additionalProperties = sandboxRetrieveLogsResponse.additionalProperties.toMutableMap()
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

        /** Alias for calling [addData] with `Data.ofLine(line)`. */
        fun addData(line: Data.Line) = addData(Data.ofLine(line))

        /** Alias for calling [addData] with `Data.ofGap(gap)`. */
        fun addData(gap: Data.Gap) = addData(Data.ofGap(gap))

        /**
         * Pagination metadata for log reads, which page by cursor. A growing log can't be numbered
         * or counted stably, so there's no `page_number`, `total_pages` or `total_results`.
         */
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
         * Returns an immutable instance of [SandboxRetrieveLogsResponse].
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
        fun build(): SandboxRetrieveLogsResponse =
            SandboxRetrieveLogsResponse(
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
    fun validate(): SandboxRetrieveLogsResponse = apply {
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

    /** One line of the sandbox's output. */
    @JsonDeserialize(using = Data.Deserializer::class)
    @JsonSerialize(using = Data.Serializer::class)
    class Data
    private constructor(
        private val line: Line? = null,
        private val gap: Gap? = null,
        private val _json: JsonValue? = null,
    ) {

        /** One line of the sandbox's output. */
        fun line(): Optional<Line> = Optional.ofNullable(line)

        /** Output that isn't available, reported in place instead of being skipped. */
        fun gap(): Optional<Gap> = Optional.ofNullable(gap)

        fun isLine(): Boolean = line != null

        fun isGap(): Boolean = gap != null

        /** One line of the sandbox's output. */
        fun asLine(): Line = line.getOrThrow("line")

        /** Output that isn't available, reported in place instead of being skipped. */
        fun asGap(): Gap = gap.getOrThrow("gap")

        fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

        /**
         * Maps this instance's current variant to a value of type [T] using the given [visitor].
         *
         * Note that this method is _not_ forwards compatible with new variants from the API, unless
         * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of
         * the SDK gracefully, consider overriding [Visitor.unknown]:
         * ```java
         * import com.telnyx.sdk.core.JsonValue;
         * import java.util.Optional;
         *
         * Optional<String> result = data.accept(new Data.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitLine(Line line) {
         *         return Optional.of(line.toString());
         *     }
         *
         *     // ...
         *
         *     @Override
         *     public Optional<String> unknown(JsonValue json) {
         *         // Or inspect the `json`.
         *         return Optional.empty();
         *     }
         * });
         * ```
         *
         * @throws TelnyxInvalidDataException if [Visitor.unknown] is not overridden in [visitor]
         *   and the current variant is unknown.
         */
        fun <T> accept(visitor: Visitor<T>): T =
            when {
                line != null -> visitor.visitLine(line)
                gap != null -> visitor.visitGap(gap)
                else -> visitor.unknown(_json)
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

            accept(
                object : Visitor<Unit> {
                    override fun visitLine(line: Line) {
                        line.validate()
                    }

                    override fun visitGap(gap: Gap) {
                        gap.validate()
                    }
                }
            )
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
            accept(
                object : Visitor<Int> {
                    override fun visitLine(line: Line) = line.validity()

                    override fun visitGap(gap: Gap) = gap.validity()

                    override fun unknown(json: JsonValue?) = 0
                }
            )

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Data && line == other.line && gap == other.gap
        }

        override fun hashCode(): Int = Objects.hash(line, gap)

        override fun toString(): String =
            when {
                line != null -> "Data{line=$line}"
                gap != null -> "Data{gap=$gap}"
                _json != null -> "Data{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Data")
            }

        companion object {

            /** One line of the sandbox's output. */
            @JvmStatic fun ofLine(line: Line) = Data(line = line)

            /** Output that isn't available, reported in place instead of being skipped. */
            @JvmStatic fun ofGap(gap: Gap) = Data(gap = gap)
        }

        /** An interface that defines how to map each variant of [Data] to a value of type [T]. */
        interface Visitor<out T> {

            /** One line of the sandbox's output. */
            fun visitLine(line: Line): T

            /** Output that isn't available, reported in place instead of being skipped. */
            fun visitGap(gap: Gap): T

            /**
             * Maps an unknown variant of [Data] to a value of type [T].
             *
             * An instance of [Data] can contain an unknown variant if it was deserialized from data
             * that doesn't match any known variant. For example, if the SDK is on an older version
             * than the API, then the API may respond with new variants that the SDK is unaware of.
             *
             * @throws TelnyxInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw TelnyxInvalidDataException("Unknown Data: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Data>(Data::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Data {
                val json = JsonValue.fromJsonNode(node)
                val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

                when (type) {
                    "line" -> {
                        return tryDeserialize(node, jacksonTypeRef<Line>())?.let {
                            Data(line = it, _json = json)
                        } ?: Data(_json = json)
                    }
                    "gap" -> {
                        return tryDeserialize(node, jacksonTypeRef<Gap>())?.let {
                            Data(gap = it, _json = json)
                        } ?: Data(_json = json)
                    }
                }

                return Data(_json = json)
            }
        }

        internal class Serializer : BaseSerializer<Data>(Data::class) {

            override fun serialize(
                value: Data,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.line != null -> generator.writeObject(value.line)
                    value.gap != null -> generator.writeObject(value.gap)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid Data")
                }
            }
        }

        /** One line of the sandbox's output. */
        class Line
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val line: JsonField<String>,
            private val position: JsonField<String>,
            private val stream: JsonField<LogStream>,
            private val ts: JsonField<OffsetDateTime>,
            private val type: JsonValue,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("line") @ExcludeMissing line: JsonField<String> = JsonMissing.of(),
                @JsonProperty("position")
                @ExcludeMissing
                position: JsonField<String> = JsonMissing.of(),
                @JsonProperty("stream")
                @ExcludeMissing
                stream: JsonField<LogStream> = JsonMissing.of(),
                @JsonProperty("ts")
                @ExcludeMissing
                ts: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
            ) : this(line, position, stream, ts, type, mutableMapOf())

            /**
             * The text, without its newline. Lines are cut at 256 KiB, and bytes that weren't valid
             * UTF-8 appear as U+FFFD.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun line(): String = line.getRequired("line")

            /**
             * Opaque position of this line; pass it as `page[after]` (or `Last-Event-ID`) to
             * continue right after it.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun position(): String = position.getRequired("position")

            /**
             * `stdout` or `stderr`.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun stream(): LogStream = stream.getRequired("stream")

            /**
             * When the container runtime wrote the line.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun ts(): OffsetDateTime = ts.getRequired("ts")

            /**
             * Expected to always return the following:
             * ```java
             * JsonValue.from("line")
             * ```
             *
             * However, this method can be useful for debugging and logging (e.g. if the server
             * responded with an unexpected value).
             */
            @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

            /**
             * Returns the raw JSON value of [line].
             *
             * Unlike [line], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("line") @ExcludeMissing fun _line(): JsonField<String> = line

            /**
             * Returns the raw JSON value of [position].
             *
             * Unlike [position], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("position") @ExcludeMissing fun _position(): JsonField<String> = position

            /**
             * Returns the raw JSON value of [stream].
             *
             * Unlike [stream], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("stream") @ExcludeMissing fun _stream(): JsonField<LogStream> = stream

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
                 * Returns a mutable builder for constructing an instance of [Line].
                 *
                 * The following fields are required:
                 * ```java
                 * .line()
                 * .position()
                 * .stream()
                 * .ts()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Line]. */
            class Builder internal constructor() {

                private var line: JsonField<String>? = null
                private var position: JsonField<String>? = null
                private var stream: JsonField<LogStream>? = null
                private var ts: JsonField<OffsetDateTime>? = null
                private var type: JsonValue = JsonValue.from("line")
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(line: Line) = apply {
                    this.line = line.line
                    position = line.position
                    stream = line.stream
                    ts = line.ts
                    type = line.type
                    additionalProperties = line.additionalProperties.toMutableMap()
                }

                /**
                 * The text, without its newline. Lines are cut at 256 KiB, and bytes that weren't
                 * valid UTF-8 appear as U+FFFD.
                 */
                fun line(line: String) = line(JsonField.of(line))

                /**
                 * Sets [Builder.line] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.line] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun line(line: JsonField<String>) = apply { this.line = line }

                /**
                 * Opaque position of this line; pass it as `page[after]` (or `Last-Event-ID`) to
                 * continue right after it.
                 */
                fun position(position: String) = position(JsonField.of(position))

                /**
                 * Sets [Builder.position] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.position] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun position(position: JsonField<String>) = apply { this.position = position }

                /** `stdout` or `stderr`. */
                fun stream(stream: LogStream) = stream(JsonField.of(stream))

                /**
                 * Sets [Builder.stream] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.stream] with a well-typed [LogStream] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun stream(stream: JsonField<LogStream>) = apply { this.stream = stream }

                /** When the container runtime wrote the line. */
                fun ts(ts: OffsetDateTime) = ts(JsonField.of(ts))

                /**
                 * Sets [Builder.ts] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.ts] with a well-typed [OffsetDateTime] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun ts(ts: JsonField<OffsetDateTime>) = apply { this.ts = ts }

                /**
                 * Sets the field to an arbitrary JSON value.
                 *
                 * It is usually unnecessary to call this method because the field defaults to the
                 * following:
                 * ```java
                 * JsonValue.from("line")
                 * ```
                 *
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun type(type: JsonValue) = apply { this.type = type }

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
                 * Returns an immutable instance of [Line].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .line()
                 * .position()
                 * .stream()
                 * .ts()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Line =
                    Line(
                        checkRequired("line", line),
                        checkRequired("position", position),
                        checkRequired("stream", stream),
                        checkRequired("ts", ts),
                        type,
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
            fun validate(): Line = apply {
                if (validated) {
                    return@apply
                }

                line()
                position()
                stream().validate()
                ts()
                _type().let {
                    if (it != JsonValue.from("line")) {
                        throw TelnyxInvalidDataException("'type' is invalid, received $it")
                    }
                }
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
                (if (line.asKnown().isPresent) 1 else 0) +
                    (if (position.asKnown().isPresent) 1 else 0) +
                    (stream.asKnown().getOrNull()?.validity() ?: 0) +
                    (if (ts.asKnown().isPresent) 1 else 0) +
                    type.let { if (it == JsonValue.from("line")) 1 else 0 }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Line &&
                    line == other.line &&
                    position == other.position &&
                    stream == other.stream &&
                    ts == other.ts &&
                    type == other.type &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(line, position, stream, ts, type, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Line{line=$line, position=$position, stream=$stream, ts=$ts, type=$type, additionalProperties=$additionalProperties}"
        }

        /** Output that isn't available, reported in place instead of being skipped. */
        class Gap
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val fromTs: JsonField<OffsetDateTime>,
            private val position: JsonField<String>,
            private val reason: JsonField<Reason>,
            private val records: JsonField<Long>,
            private val stream: JsonField<LogStream>,
            private val toTs: JsonField<OffsetDateTime>,
            private val type: JsonValue,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("from_ts")
                @ExcludeMissing
                fromTs: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("position")
                @ExcludeMissing
                position: JsonField<String> = JsonMissing.of(),
                @JsonProperty("reason")
                @ExcludeMissing
                reason: JsonField<Reason> = JsonMissing.of(),
                @JsonProperty("records")
                @ExcludeMissing
                records: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("stream")
                @ExcludeMissing
                stream: JsonField<LogStream> = JsonMissing.of(),
                @JsonProperty("to_ts")
                @ExcludeMissing
                toTs: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
            ) : this(fromTs, position, reason, records, stream, toTs, type, mutableMapOf())

            /**
             * Start of the missing range; `null` when unknown.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun fromTs(): Optional<OffsetDateTime> = fromTs.getOptional("from_ts")

            /**
             * Opaque position of the gap; pass it as `page[after]` (or `Last-Event-ID`) to continue
             * right after it.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun position(): String = position.getRequired("position")

            /**
             * Why the output isn't there: `expired` (past its retention, removed from your bucket,
             * or changed there), `log_bucket_unavailable` (your log bucket couldn't be written, so
             * the output wasn't stored), or `size_cap_reached` (the sandbox's output passed the
             * size cap).
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun reason(): Reason = reason.getRequired("reason")

            /**
             * How many lines are missing; `null` when unknown.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun records(): Optional<Long> = records.getOptional("records")

            /**
             * Which output stream a line came from.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun stream(): Optional<LogStream> = stream.getOptional("stream")

            /**
             * End of the missing range; `null` when unknown.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun toTs(): Optional<OffsetDateTime> = toTs.getOptional("to_ts")

            /**
             * Expected to always return the following:
             * ```java
             * JsonValue.from("gap")
             * ```
             *
             * However, this method can be useful for debugging and logging (e.g. if the server
             * responded with an unexpected value).
             */
            @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

            /**
             * Returns the raw JSON value of [fromTs].
             *
             * Unlike [fromTs], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("from_ts")
            @ExcludeMissing
            fun _fromTs(): JsonField<OffsetDateTime> = fromTs

            /**
             * Returns the raw JSON value of [position].
             *
             * Unlike [position], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("position") @ExcludeMissing fun _position(): JsonField<String> = position

            /**
             * Returns the raw JSON value of [reason].
             *
             * Unlike [reason], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("reason") @ExcludeMissing fun _reason(): JsonField<Reason> = reason

            /**
             * Returns the raw JSON value of [records].
             *
             * Unlike [records], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("records") @ExcludeMissing fun _records(): JsonField<Long> = records

            /**
             * Returns the raw JSON value of [stream].
             *
             * Unlike [stream], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("stream") @ExcludeMissing fun _stream(): JsonField<LogStream> = stream

            /**
             * Returns the raw JSON value of [toTs].
             *
             * Unlike [toTs], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("to_ts") @ExcludeMissing fun _toTs(): JsonField<OffsetDateTime> = toTs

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
                 * Returns a mutable builder for constructing an instance of [Gap].
                 *
                 * The following fields are required:
                 * ```java
                 * .fromTs()
                 * .position()
                 * .reason()
                 * .records()
                 * .stream()
                 * .toTs()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Gap]. */
            class Builder internal constructor() {

                private var fromTs: JsonField<OffsetDateTime>? = null
                private var position: JsonField<String>? = null
                private var reason: JsonField<Reason>? = null
                private var records: JsonField<Long>? = null
                private var stream: JsonField<LogStream>? = null
                private var toTs: JsonField<OffsetDateTime>? = null
                private var type: JsonValue = JsonValue.from("gap")
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(gap: Gap) = apply {
                    fromTs = gap.fromTs
                    position = gap.position
                    reason = gap.reason
                    records = gap.records
                    stream = gap.stream
                    toTs = gap.toTs
                    type = gap.type
                    additionalProperties = gap.additionalProperties.toMutableMap()
                }

                /** Start of the missing range; `null` when unknown. */
                fun fromTs(fromTs: OffsetDateTime?) = fromTs(JsonField.ofNullable(fromTs))

                /** Alias for calling [Builder.fromTs] with `fromTs.orElse(null)`. */
                fun fromTs(fromTs: Optional<OffsetDateTime>) = fromTs(fromTs.getOrNull())

                /**
                 * Sets [Builder.fromTs] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.fromTs] with a well-typed [OffsetDateTime] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun fromTs(fromTs: JsonField<OffsetDateTime>) = apply { this.fromTs = fromTs }

                /**
                 * Opaque position of the gap; pass it as `page[after]` (or `Last-Event-ID`) to
                 * continue right after it.
                 */
                fun position(position: String) = position(JsonField.of(position))

                /**
                 * Sets [Builder.position] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.position] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun position(position: JsonField<String>) = apply { this.position = position }

                /**
                 * Why the output isn't there: `expired` (past its retention, removed from your
                 * bucket, or changed there), `log_bucket_unavailable` (your log bucket couldn't be
                 * written, so the output wasn't stored), or `size_cap_reached` (the sandbox's
                 * output passed the size cap).
                 */
                fun reason(reason: Reason) = reason(JsonField.of(reason))

                /**
                 * Sets [Builder.reason] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.reason] with a well-typed [Reason] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun reason(reason: JsonField<Reason>) = apply { this.reason = reason }

                /** How many lines are missing; `null` when unknown. */
                fun records(records: Long?) = records(JsonField.ofNullable(records))

                /**
                 * Alias for [Builder.records].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun records(records: Long) = records(records as Long?)

                /** Alias for calling [Builder.records] with `records.orElse(null)`. */
                fun records(records: Optional<Long>) = records(records.getOrNull())

                /**
                 * Sets [Builder.records] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.records] with a well-typed [Long] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun records(records: JsonField<Long>) = apply { this.records = records }

                /** Which output stream a line came from. */
                fun stream(stream: LogStream?) = stream(JsonField.ofNullable(stream))

                /** Alias for calling [Builder.stream] with `stream.orElse(null)`. */
                fun stream(stream: Optional<LogStream>) = stream(stream.getOrNull())

                /**
                 * Sets [Builder.stream] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.stream] with a well-typed [LogStream] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun stream(stream: JsonField<LogStream>) = apply { this.stream = stream }

                /** End of the missing range; `null` when unknown. */
                fun toTs(toTs: OffsetDateTime?) = toTs(JsonField.ofNullable(toTs))

                /** Alias for calling [Builder.toTs] with `toTs.orElse(null)`. */
                fun toTs(toTs: Optional<OffsetDateTime>) = toTs(toTs.getOrNull())

                /**
                 * Sets [Builder.toTs] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.toTs] with a well-typed [OffsetDateTime] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun toTs(toTs: JsonField<OffsetDateTime>) = apply { this.toTs = toTs }

                /**
                 * Sets the field to an arbitrary JSON value.
                 *
                 * It is usually unnecessary to call this method because the field defaults to the
                 * following:
                 * ```java
                 * JsonValue.from("gap")
                 * ```
                 *
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun type(type: JsonValue) = apply { this.type = type }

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
                 * Returns an immutable instance of [Gap].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .fromTs()
                 * .position()
                 * .reason()
                 * .records()
                 * .stream()
                 * .toTs()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Gap =
                    Gap(
                        checkRequired("fromTs", fromTs),
                        checkRequired("position", position),
                        checkRequired("reason", reason),
                        checkRequired("records", records),
                        checkRequired("stream", stream),
                        checkRequired("toTs", toTs),
                        type,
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
            fun validate(): Gap = apply {
                if (validated) {
                    return@apply
                }

                fromTs()
                position()
                reason().validate()
                records()
                stream().ifPresent { it.validate() }
                toTs()
                _type().let {
                    if (it != JsonValue.from("gap")) {
                        throw TelnyxInvalidDataException("'type' is invalid, received $it")
                    }
                }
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
                (if (fromTs.asKnown().isPresent) 1 else 0) +
                    (if (position.asKnown().isPresent) 1 else 0) +
                    (reason.asKnown().getOrNull()?.validity() ?: 0) +
                    (if (records.asKnown().isPresent) 1 else 0) +
                    (stream.asKnown().getOrNull()?.validity() ?: 0) +
                    (if (toTs.asKnown().isPresent) 1 else 0) +
                    type.let { if (it == JsonValue.from("gap")) 1 else 0 }

            /**
             * Why the output isn't there: `expired` (past its retention, removed from your bucket,
             * or changed there), `log_bucket_unavailable` (your log bucket couldn't be written, so
             * the output wasn't stored), or `size_cap_reached` (the sandbox's output passed the
             * size cap).
             */
            class Reason @JsonCreator private constructor(private val value: JsonField<String>) :
                Enum {

                /**
                 * Returns this class instance's raw value.
                 *
                 * This is usually only useful if this instance was deserialized from data that
                 * doesn't match any known member, and you want to know that value. For example, if
                 * the SDK is on an older version than the API, then the API may respond with new
                 * members that the SDK is unaware of.
                 */
                @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

                companion object {

                    @JvmField val EXPIRED = of("expired")

                    @JvmField val LOG_BUCKET_UNAVAILABLE = of("log_bucket_unavailable")

                    @JvmField val SIZE_CAP_REACHED = of("size_cap_reached")

                    @JvmStatic fun of(value: String) = Reason(JsonField.of(value))
                }

                /** An enum containing [Reason]'s known values. */
                enum class Known {
                    EXPIRED,
                    LOG_BUCKET_UNAVAILABLE,
                    SIZE_CAP_REACHED,
                }

                /**
                 * An enum containing [Reason]'s known values, as well as an [_UNKNOWN] member.
                 *
                 * An instance of [Reason] can contain an unknown value in a couple of cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    EXPIRED,
                    LOG_BUCKET_UNAVAILABLE,
                    SIZE_CAP_REACHED,
                    /**
                     * An enum member indicating that [Reason] was instantiated with an unknown
                     * value.
                     */
                    _UNKNOWN,
                }

                /**
                 * Returns an enum member corresponding to this class instance's value, or
                 * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                 *
                 * Use the [known] method instead if you're certain the value is always known or if
                 * you want to throw for the unknown case.
                 */
                fun value(): Value =
                    when (this) {
                        EXPIRED -> Value.EXPIRED
                        LOG_BUCKET_UNAVAILABLE -> Value.LOG_BUCKET_UNAVAILABLE
                        SIZE_CAP_REACHED -> Value.SIZE_CAP_REACHED
                        else -> Value._UNKNOWN
                    }

                /**
                 * Returns an enum member corresponding to this class instance's value.
                 *
                 * Use the [value] method instead if you're uncertain the value is always known and
                 * don't want to throw for the unknown case.
                 *
                 * @throws TelnyxInvalidDataException if this class instance's value is a not a
                 *   known member.
                 */
                fun known(): Known =
                    when (this) {
                        EXPIRED -> Known.EXPIRED
                        LOG_BUCKET_UNAVAILABLE -> Known.LOG_BUCKET_UNAVAILABLE
                        SIZE_CAP_REACHED -> Known.SIZE_CAP_REACHED
                        else -> throw TelnyxInvalidDataException("Unknown Reason: $value")
                    }

                /**
                 * Returns this class instance's primitive wire representation.
                 *
                 * This differs from the [toString] method because that method is primarily for
                 * debugging and generally doesn't throw.
                 *
                 * @throws TelnyxInvalidDataException if this class instance's value does not have
                 *   the expected primitive type.
                 */
                fun asString(): String =
                    _value().asString().orElseThrow {
                        TelnyxInvalidDataException("Value is not a String")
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
                fun validate(): Reason = apply {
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

                    return other is Reason && value == other.value
                }

                override fun hashCode() = value.hashCode()

                override fun toString() = value.toString()
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Gap &&
                    fromTs == other.fromTs &&
                    position == other.position &&
                    reason == other.reason &&
                    records == other.records &&
                    stream == other.stream &&
                    toTs == other.toTs &&
                    type == other.type &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    fromTs,
                    position,
                    reason,
                    records,
                    stream,
                    toTs,
                    type,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Gap{fromTs=$fromTs, position=$position, reason=$reason, records=$records, stream=$stream, toTs=$toTs, type=$type, additionalProperties=$additionalProperties}"
        }
    }

    /**
     * Pagination metadata for log reads, which page by cursor. A growing log can't be numbered or
     * counted stably, so there's no `page_number`, `total_pages` or `total_results`.
     */
    class Meta
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val nextPageAfter: JsonField<String>,
        private val pageSize: JsonField<Long>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("next_page_after")
            @ExcludeMissing
            nextPageAfter: JsonField<String> = JsonMissing.of(),
            @JsonProperty("page_size") @ExcludeMissing pageSize: JsonField<Long> = JsonMissing.of(),
        ) : this(nextPageAfter, pageSize, mutableMapOf())

        /**
         * Value to pass as `page[after]` to get the next page. `null` means you have reached the
         * end of the output available so far.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun nextPageAfter(): Optional<String> = nextPageAfter.getOptional("next_page_after")

        /**
         * Records per page.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun pageSize(): Long = pageSize.getRequired("page_size")

        /**
         * Returns the raw JSON value of [nextPageAfter].
         *
         * Unlike [nextPageAfter], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("next_page_after")
        @ExcludeMissing
        fun _nextPageAfter(): JsonField<String> = nextPageAfter

        /**
         * Returns the raw JSON value of [pageSize].
         *
         * Unlike [pageSize], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("page_size") @ExcludeMissing fun _pageSize(): JsonField<Long> = pageSize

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
             * Returns a mutable builder for constructing an instance of [Meta].
             *
             * The following fields are required:
             * ```java
             * .nextPageAfter()
             * .pageSize()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Meta]. */
        class Builder internal constructor() {

            private var nextPageAfter: JsonField<String>? = null
            private var pageSize: JsonField<Long>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(meta: Meta) = apply {
                nextPageAfter = meta.nextPageAfter
                pageSize = meta.pageSize
                additionalProperties = meta.additionalProperties.toMutableMap()
            }

            /**
             * Value to pass as `page[after]` to get the next page. `null` means you have reached
             * the end of the output available so far.
             */
            fun nextPageAfter(nextPageAfter: String?) =
                nextPageAfter(JsonField.ofNullable(nextPageAfter))

            /** Alias for calling [Builder.nextPageAfter] with `nextPageAfter.orElse(null)`. */
            fun nextPageAfter(nextPageAfter: Optional<String>) =
                nextPageAfter(nextPageAfter.getOrNull())

            /**
             * Sets [Builder.nextPageAfter] to an arbitrary JSON value.
             *
             * You should usually call [Builder.nextPageAfter] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun nextPageAfter(nextPageAfter: JsonField<String>) = apply {
                this.nextPageAfter = nextPageAfter
            }

            /** Records per page. */
            fun pageSize(pageSize: Long) = pageSize(JsonField.of(pageSize))

            /**
             * Sets [Builder.pageSize] to an arbitrary JSON value.
             *
             * You should usually call [Builder.pageSize] with a well-typed [Long] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun pageSize(pageSize: JsonField<Long>) = apply { this.pageSize = pageSize }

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
             * Returns an immutable instance of [Meta].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .nextPageAfter()
             * .pageSize()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Meta =
                Meta(
                    checkRequired("nextPageAfter", nextPageAfter),
                    checkRequired("pageSize", pageSize),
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
        fun validate(): Meta = apply {
            if (validated) {
                return@apply
            }

            nextPageAfter()
            pageSize()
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
            (if (nextPageAfter.asKnown().isPresent) 1 else 0) +
                (if (pageSize.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Meta &&
                nextPageAfter == other.nextPageAfter &&
                pageSize == other.pageSize &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(nextPageAfter, pageSize, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Meta{nextPageAfter=$nextPageAfter, pageSize=$pageSize, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is SandboxRetrieveLogsResponse &&
            data == other.data &&
            meta == other.meta &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(data, meta, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "SandboxRetrieveLogsResponse{data=$data, meta=$meta, additionalProperties=$additionalProperties}"
}
