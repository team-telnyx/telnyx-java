// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.audiowatermarkdetections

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
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.core.toImmutable
import com.telnyx.sdk.errors.TelnyxInvalidDataException
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import kotlin.jvm.optionals.getOrNull

class AudioWatermarkDetectionCreateResponse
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
     * The result of one watermark detection.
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
         * [AudioWatermarkDetectionCreateResponse].
         *
         * The following fields are required:
         * ```java
         * .data()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [AudioWatermarkDetectionCreateResponse]. */
    class Builder internal constructor() {

        private var data: JsonField<Data>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            audioWatermarkDetectionCreateResponse: AudioWatermarkDetectionCreateResponse
        ) = apply {
            data = audioWatermarkDetectionCreateResponse.data
            additionalProperties =
                audioWatermarkDetectionCreateResponse.additionalProperties.toMutableMap()
        }

        /** The result of one watermark detection. */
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
         * Returns an immutable instance of [AudioWatermarkDetectionCreateResponse].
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
        fun build(): AudioWatermarkDetectionCreateResponse =
            AudioWatermarkDetectionCreateResponse(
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
    fun validate(): AudioWatermarkDetectionCreateResponse = apply {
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

    /** The result of one watermark detection. */
    class Data
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val id: JsonField<String>,
        private val audio: JsonField<Audio>,
        private val channels: JsonField<List<Channel>>,
        private val confidence: JsonField<Confidence>,
        private val createdAt: JsonField<OffsetDateTime>,
        private val recordType: JsonField<RecordType>,
        private val watermarkDetected: JsonField<Boolean>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
            @JsonProperty("audio") @ExcludeMissing audio: JsonField<Audio> = JsonMissing.of(),
            @JsonProperty("channels")
            @ExcludeMissing
            channels: JsonField<List<Channel>> = JsonMissing.of(),
            @JsonProperty("confidence")
            @ExcludeMissing
            confidence: JsonField<Confidence> = JsonMissing.of(),
            @JsonProperty("created_at")
            @ExcludeMissing
            createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("record_type")
            @ExcludeMissing
            recordType: JsonField<RecordType> = JsonMissing.of(),
            @JsonProperty("watermark_detected")
            @ExcludeMissing
            watermarkDetected: JsonField<Boolean> = JsonMissing.of(),
        ) : this(
            id,
            audio,
            channels,
            confidence,
            createdAt,
            recordType,
            watermarkDetected,
            mutableMapOf(),
        )

        /**
         * Unique identifier of this detection. Detections are not stored, so it cannot be retrieved
         * later; quote it when you contact support.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun id(): String = id.getRequired("id")

        /**
         * What was read.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun audio(): Audio = audio.getRequired("audio")

        /**
         * The result for each channel of the audio, in channel order.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun channels(): List<Channel> = channels.getRequired("channels")

        /**
         * How much to rely on `watermark_detected`. When a watermark was detected, the confidence
         * of the best channel; otherwise the confidence of the least certain channel.
         * - `high`: the watermark read directly; or no watermark and no sign of one in at least 20
         *   seconds of audio, or in a channel of digital silence.
         * - `medium`: the watermark read only after a wider search, for example after skipping
         *   unmarked stretches; or no watermark and no sign of one in less than 20 seconds of
         *   audio.
         * - `low`: no watermark could be read, but the audio shows signs of one (for example,
         *   marked audio too damaged by compression to read); or less than 2 seconds of audio.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun confidence(): Confidence = confidence.getRequired("confidence")

        /**
         * ISO 8601 timestamp of the detection, in UTC with millisecond precision.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun createdAt(): OffsetDateTime = createdAt.getRequired("created_at")

        /**
         * Identifies the type of the resource.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun recordType(): RecordType = recordType.getRequired("record_type")

        /**
         * `true` when the Telnyx TTS watermark was read on at least one channel. A `true` result is
         * very unlikely to be wrong: the watermark carries a checksum that must match. `false`
         * means no watermark was read; it does not prove the audio is not synthetic.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun watermarkDetected(): Boolean = watermarkDetected.getRequired("watermark_detected")

        /**
         * Returns the raw JSON value of [id].
         *
         * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

        /**
         * Returns the raw JSON value of [audio].
         *
         * Unlike [audio], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("audio") @ExcludeMissing fun _audio(): JsonField<Audio> = audio

        /**
         * Returns the raw JSON value of [channels].
         *
         * Unlike [channels], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("channels")
        @ExcludeMissing
        fun _channels(): JsonField<List<Channel>> = channels

        /**
         * Returns the raw JSON value of [confidence].
         *
         * Unlike [confidence], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("confidence")
        @ExcludeMissing
        fun _confidence(): JsonField<Confidence> = confidence

        /**
         * Returns the raw JSON value of [createdAt].
         *
         * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("created_at")
        @ExcludeMissing
        fun _createdAt(): JsonField<OffsetDateTime> = createdAt

        /**
         * Returns the raw JSON value of [recordType].
         *
         * Unlike [recordType], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("record_type")
        @ExcludeMissing
        fun _recordType(): JsonField<RecordType> = recordType

        /**
         * Returns the raw JSON value of [watermarkDetected].
         *
         * Unlike [watermarkDetected], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("watermark_detected")
        @ExcludeMissing
        fun _watermarkDetected(): JsonField<Boolean> = watermarkDetected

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
             * .id()
             * .audio()
             * .channels()
             * .confidence()
             * .createdAt()
             * .recordType()
             * .watermarkDetected()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Data]. */
        class Builder internal constructor() {

            private var id: JsonField<String>? = null
            private var audio: JsonField<Audio>? = null
            private var channels: JsonField<MutableList<Channel>>? = null
            private var confidence: JsonField<Confidence>? = null
            private var createdAt: JsonField<OffsetDateTime>? = null
            private var recordType: JsonField<RecordType>? = null
            private var watermarkDetected: JsonField<Boolean>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(data: Data) = apply {
                id = data.id
                audio = data.audio
                channels = data.channels.map { it.toMutableList() }
                confidence = data.confidence
                createdAt = data.createdAt
                recordType = data.recordType
                watermarkDetected = data.watermarkDetected
                additionalProperties = data.additionalProperties.toMutableMap()
            }

            /**
             * Unique identifier of this detection. Detections are not stored, so it cannot be
             * retrieved later; quote it when you contact support.
             */
            fun id(id: String) = id(JsonField.of(id))

            /**
             * Sets [Builder.id] to an arbitrary JSON value.
             *
             * You should usually call [Builder.id] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun id(id: JsonField<String>) = apply { this.id = id }

            /** What was read. */
            fun audio(audio: Audio) = audio(JsonField.of(audio))

            /**
             * Sets [Builder.audio] to an arbitrary JSON value.
             *
             * You should usually call [Builder.audio] with a well-typed [Audio] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun audio(audio: JsonField<Audio>) = apply { this.audio = audio }

            /** The result for each channel of the audio, in channel order. */
            fun channels(channels: List<Channel>) = channels(JsonField.of(channels))

            /**
             * Sets [Builder.channels] to an arbitrary JSON value.
             *
             * You should usually call [Builder.channels] with a well-typed `List<Channel>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun channels(channels: JsonField<List<Channel>>) = apply {
                this.channels = channels.map { it.toMutableList() }
            }

            /**
             * Adds a single [Channel] to [channels].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addChannel(channel: Channel) = apply {
                channels =
                    (channels ?: JsonField.of(mutableListOf())).also {
                        checkKnown("channels", it).add(channel)
                    }
            }

            /**
             * How much to rely on `watermark_detected`. When a watermark was detected, the
             * confidence of the best channel; otherwise the confidence of the least certain
             * channel.
             * - `high`: the watermark read directly; or no watermark and no sign of one in at least
             *   20 seconds of audio, or in a channel of digital silence.
             * - `medium`: the watermark read only after a wider search, for example after skipping
             *   unmarked stretches; or no watermark and no sign of one in less than 20 seconds of
             *   audio.
             * - `low`: no watermark could be read, but the audio shows signs of one (for example,
             *   marked audio too damaged by compression to read); or less than 2 seconds of audio.
             */
            fun confidence(confidence: Confidence) = confidence(JsonField.of(confidence))

            /**
             * Sets [Builder.confidence] to an arbitrary JSON value.
             *
             * You should usually call [Builder.confidence] with a well-typed [Confidence] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun confidence(confidence: JsonField<Confidence>) = apply {
                this.confidence = confidence
            }

            /** ISO 8601 timestamp of the detection, in UTC with millisecond precision. */
            fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

            /**
             * Sets [Builder.createdAt] to an arbitrary JSON value.
             *
             * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply {
                this.createdAt = createdAt
            }

            /** Identifies the type of the resource. */
            fun recordType(recordType: RecordType) = recordType(JsonField.of(recordType))

            /**
             * Sets [Builder.recordType] to an arbitrary JSON value.
             *
             * You should usually call [Builder.recordType] with a well-typed [RecordType] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun recordType(recordType: JsonField<RecordType>) = apply {
                this.recordType = recordType
            }

            /**
             * `true` when the Telnyx TTS watermark was read on at least one channel. A `true`
             * result is very unlikely to be wrong: the watermark carries a checksum that must
             * match. `false` means no watermark was read; it does not prove the audio is not
             * synthetic.
             */
            fun watermarkDetected(watermarkDetected: Boolean) =
                watermarkDetected(JsonField.of(watermarkDetected))

            /**
             * Sets [Builder.watermarkDetected] to an arbitrary JSON value.
             *
             * You should usually call [Builder.watermarkDetected] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun watermarkDetected(watermarkDetected: JsonField<Boolean>) = apply {
                this.watermarkDetected = watermarkDetected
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
             * .id()
             * .audio()
             * .channels()
             * .confidence()
             * .createdAt()
             * .recordType()
             * .watermarkDetected()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Data =
                Data(
                    checkRequired("id", id),
                    checkRequired("audio", audio),
                    checkRequired("channels", channels).map { it.toImmutable() },
                    checkRequired("confidence", confidence),
                    checkRequired("createdAt", createdAt),
                    checkRequired("recordType", recordType),
                    checkRequired("watermarkDetected", watermarkDetected),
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

            id()
            audio().validate()
            channels().forEach { it.validate() }
            confidence().validate()
            createdAt()
            recordType().validate()
            watermarkDetected()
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
            (if (id.asKnown().isPresent) 1 else 0) +
                (audio.asKnown().getOrNull()?.validity() ?: 0) +
                (channels.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (confidence.asKnown().getOrNull()?.validity() ?: 0) +
                (if (createdAt.asKnown().isPresent) 1 else 0) +
                (recordType.asKnown().getOrNull()?.validity() ?: 0) +
                (if (watermarkDetected.asKnown().isPresent) 1 else 0)

        /** What was read. */
        class Audio
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val channels: JsonField<Long>,
            private val durationMillis: JsonField<Long>,
            private val format: JsonField<String>,
            private val sampleRate: JsonField<Long>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("channels")
                @ExcludeMissing
                channels: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("duration_millis")
                @ExcludeMissing
                durationMillis: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("format")
                @ExcludeMissing
                format: JsonField<String> = JsonMissing.of(),
                @JsonProperty("sample_rate")
                @ExcludeMissing
                sampleRate: JsonField<Long> = JsonMissing.of(),
            ) : this(channels, durationMillis, format, sampleRate, mutableMapOf())

            /**
             * Number of channels read.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun channels(): Long = channels.getRequired("channels")

            /**
             * Duration of the audio, in milliseconds.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun durationMillis(): Long = durationMillis.getRequired("duration_millis")

            /**
             * Container format of the file as detected, in lower case: for example `wav`, `mp3`,
             * `flac`, `ogg` or `aiff`. On the WebSocket stream, the `format` query parameter.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun format(): String = format.getRequired("format")

            /**
             * Sample rate the audio was read at, in Hz. It is the file's own rate from 8000 to
             * 48000, and 24000 for files resampled from a rate outside that range.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun sampleRate(): Long = sampleRate.getRequired("sample_rate")

            /**
             * Returns the raw JSON value of [channels].
             *
             * Unlike [channels], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("channels") @ExcludeMissing fun _channels(): JsonField<Long> = channels

            /**
             * Returns the raw JSON value of [durationMillis].
             *
             * Unlike [durationMillis], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("duration_millis")
            @ExcludeMissing
            fun _durationMillis(): JsonField<Long> = durationMillis

            /**
             * Returns the raw JSON value of [format].
             *
             * Unlike [format], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("format") @ExcludeMissing fun _format(): JsonField<String> = format

            /**
             * Returns the raw JSON value of [sampleRate].
             *
             * Unlike [sampleRate], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("sample_rate")
            @ExcludeMissing
            fun _sampleRate(): JsonField<Long> = sampleRate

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
                 * Returns a mutable builder for constructing an instance of [Audio].
                 *
                 * The following fields are required:
                 * ```java
                 * .channels()
                 * .durationMillis()
                 * .format()
                 * .sampleRate()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Audio]. */
            class Builder internal constructor() {

                private var channels: JsonField<Long>? = null
                private var durationMillis: JsonField<Long>? = null
                private var format: JsonField<String>? = null
                private var sampleRate: JsonField<Long>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(audio: Audio) = apply {
                    channels = audio.channels
                    durationMillis = audio.durationMillis
                    format = audio.format
                    sampleRate = audio.sampleRate
                    additionalProperties = audio.additionalProperties.toMutableMap()
                }

                /** Number of channels read. */
                fun channels(channels: Long) = channels(JsonField.of(channels))

                /**
                 * Sets [Builder.channels] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.channels] with a well-typed [Long] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun channels(channels: JsonField<Long>) = apply { this.channels = channels }

                /** Duration of the audio, in milliseconds. */
                fun durationMillis(durationMillis: Long) =
                    durationMillis(JsonField.of(durationMillis))

                /**
                 * Sets [Builder.durationMillis] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.durationMillis] with a well-typed [Long] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun durationMillis(durationMillis: JsonField<Long>) = apply {
                    this.durationMillis = durationMillis
                }

                /**
                 * Container format of the file as detected, in lower case: for example `wav`,
                 * `mp3`, `flac`, `ogg` or `aiff`. On the WebSocket stream, the `format` query
                 * parameter.
                 */
                fun format(format: String) = format(JsonField.of(format))

                /**
                 * Sets [Builder.format] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.format] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun format(format: JsonField<String>) = apply { this.format = format }

                /**
                 * Sample rate the audio was read at, in Hz. It is the file's own rate from 8000 to
                 * 48000, and 24000 for files resampled from a rate outside that range.
                 */
                fun sampleRate(sampleRate: Long) = sampleRate(JsonField.of(sampleRate))

                /**
                 * Sets [Builder.sampleRate] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.sampleRate] with a well-typed [Long] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun sampleRate(sampleRate: JsonField<Long>) = apply { this.sampleRate = sampleRate }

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
                 * Returns an immutable instance of [Audio].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .channels()
                 * .durationMillis()
                 * .format()
                 * .sampleRate()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Audio =
                    Audio(
                        checkRequired("channels", channels),
                        checkRequired("durationMillis", durationMillis),
                        checkRequired("format", format),
                        checkRequired("sampleRate", sampleRate),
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
            fun validate(): Audio = apply {
                if (validated) {
                    return@apply
                }

                channels()
                durationMillis()
                format()
                sampleRate()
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
                (if (channels.asKnown().isPresent) 1 else 0) +
                    (if (durationMillis.asKnown().isPresent) 1 else 0) +
                    (if (format.asKnown().isPresent) 1 else 0) +
                    (if (sampleRate.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Audio &&
                    channels == other.channels &&
                    durationMillis == other.durationMillis &&
                    format == other.format &&
                    sampleRate == other.sampleRate &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(channels, durationMillis, format, sampleRate, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Audio{channels=$channels, durationMillis=$durationMillis, format=$format, sampleRate=$sampleRate, additionalProperties=$additionalProperties}"
        }

        class Channel
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val channel: JsonField<Long>,
            private val watermarkDetected: JsonField<Boolean>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("channel")
                @ExcludeMissing
                channel: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("watermark_detected")
                @ExcludeMissing
                watermarkDetected: JsonField<Boolean> = JsonMissing.of(),
            ) : this(channel, watermarkDetected, mutableMapOf())

            /**
             * Zero-based channel index.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun channel(): Long = channel.getRequired("channel")

            /**
             * `true` when the watermark was read on this channel.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun watermarkDetected(): Boolean = watermarkDetected.getRequired("watermark_detected")

            /**
             * Returns the raw JSON value of [channel].
             *
             * Unlike [channel], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("channel") @ExcludeMissing fun _channel(): JsonField<Long> = channel

            /**
             * Returns the raw JSON value of [watermarkDetected].
             *
             * Unlike [watermarkDetected], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("watermark_detected")
            @ExcludeMissing
            fun _watermarkDetected(): JsonField<Boolean> = watermarkDetected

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
                 * Returns a mutable builder for constructing an instance of [Channel].
                 *
                 * The following fields are required:
                 * ```java
                 * .channel()
                 * .watermarkDetected()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Channel]. */
            class Builder internal constructor() {

                private var channel: JsonField<Long>? = null
                private var watermarkDetected: JsonField<Boolean>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(channel: Channel) = apply {
                    this.channel = channel.channel
                    watermarkDetected = channel.watermarkDetected
                    additionalProperties = channel.additionalProperties.toMutableMap()
                }

                /** Zero-based channel index. */
                fun channel(channel: Long) = channel(JsonField.of(channel))

                /**
                 * Sets [Builder.channel] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.channel] with a well-typed [Long] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun channel(channel: JsonField<Long>) = apply { this.channel = channel }

                /** `true` when the watermark was read on this channel. */
                fun watermarkDetected(watermarkDetected: Boolean) =
                    watermarkDetected(JsonField.of(watermarkDetected))

                /**
                 * Sets [Builder.watermarkDetected] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.watermarkDetected] with a well-typed [Boolean]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun watermarkDetected(watermarkDetected: JsonField<Boolean>) = apply {
                    this.watermarkDetected = watermarkDetected
                }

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
                 * Returns an immutable instance of [Channel].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .channel()
                 * .watermarkDetected()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Channel =
                    Channel(
                        checkRequired("channel", channel),
                        checkRequired("watermarkDetected", watermarkDetected),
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
            fun validate(): Channel = apply {
                if (validated) {
                    return@apply
                }

                channel()
                watermarkDetected()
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
                (if (channel.asKnown().isPresent) 1 else 0) +
                    (if (watermarkDetected.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Channel &&
                    channel == other.channel &&
                    watermarkDetected == other.watermarkDetected &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(channel, watermarkDetected, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Channel{channel=$channel, watermarkDetected=$watermarkDetected, additionalProperties=$additionalProperties}"
        }

        /**
         * How much to rely on `watermark_detected`. When a watermark was detected, the confidence
         * of the best channel; otherwise the confidence of the least certain channel.
         * - `high`: the watermark read directly; or no watermark and no sign of one in at least 20
         *   seconds of audio, or in a channel of digital silence.
         * - `medium`: the watermark read only after a wider search, for example after skipping
         *   unmarked stretches; or no watermark and no sign of one in less than 20 seconds of
         *   audio.
         * - `low`: no watermark could be read, but the audio shows signs of one (for example,
         *   marked audio too damaged by compression to read); or less than 2 seconds of audio.
         */
        class Confidence @JsonCreator private constructor(private val value: JsonField<String>) :
            Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val HIGH = of("high")

                @JvmField val MEDIUM = of("medium")

                @JvmField val LOW = of("low")

                @JvmStatic fun of(value: String) = Confidence(JsonField.of(value))
            }

            /** An enum containing [Confidence]'s known values. */
            enum class Known {
                HIGH,
                MEDIUM,
                LOW,
            }

            /**
             * An enum containing [Confidence]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [Confidence] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                HIGH,
                MEDIUM,
                LOW,
                /**
                 * An enum member indicating that [Confidence] was instantiated with an unknown
                 * value.
                 */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    HIGH -> Value.HIGH
                    MEDIUM -> Value.MEDIUM
                    LOW -> Value.LOW
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws TelnyxInvalidDataException if this class instance's value is a not a known
             *   member.
             */
            fun known(): Known =
                when (this) {
                    HIGH -> Known.HIGH
                    MEDIUM -> Known.MEDIUM
                    LOW -> Known.LOW
                    else -> throw TelnyxInvalidDataException("Unknown Confidence: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws TelnyxInvalidDataException if this class instance's value does not have the
             *   expected primitive type.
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
             * @throws TelnyxInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): Confidence = apply {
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

                return other is Confidence && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        /** Identifies the type of the resource. */
        class RecordType @JsonCreator private constructor(private val value: JsonField<String>) :
            Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val AUDIO_WATERMARK_DETECTION = of("audio_watermark_detection")

                @JvmStatic fun of(value: String) = RecordType(JsonField.of(value))
            }

            /** An enum containing [RecordType]'s known values. */
            enum class Known {
                AUDIO_WATERMARK_DETECTION
            }

            /**
             * An enum containing [RecordType]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [RecordType] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                AUDIO_WATERMARK_DETECTION,
                /**
                 * An enum member indicating that [RecordType] was instantiated with an unknown
                 * value.
                 */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    AUDIO_WATERMARK_DETECTION -> Value.AUDIO_WATERMARK_DETECTION
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws TelnyxInvalidDataException if this class instance's value is a not a known
             *   member.
             */
            fun known(): Known =
                when (this) {
                    AUDIO_WATERMARK_DETECTION -> Known.AUDIO_WATERMARK_DETECTION
                    else -> throw TelnyxInvalidDataException("Unknown RecordType: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws TelnyxInvalidDataException if this class instance's value does not have the
             *   expected primitive type.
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

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Data &&
                id == other.id &&
                audio == other.audio &&
                channels == other.channels &&
                confidence == other.confidence &&
                createdAt == other.createdAt &&
                recordType == other.recordType &&
                watermarkDetected == other.watermarkDetected &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                id,
                audio,
                channels,
                confidence,
                createdAt,
                recordType,
                watermarkDetected,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Data{id=$id, audio=$audio, channels=$channels, confidence=$confidence, createdAt=$createdAt, recordType=$recordType, watermarkDetected=$watermarkDetected, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is AudioWatermarkDetectionCreateResponse &&
            data == other.data &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(data, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "AudioWatermarkDetectionCreateResponse{data=$data, additionalProperties=$additionalProperties}"
}
