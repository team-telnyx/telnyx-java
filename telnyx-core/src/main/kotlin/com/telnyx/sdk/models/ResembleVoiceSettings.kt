// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.telnyx.sdk.core.Enum
import com.telnyx.sdk.core.ExcludeMissing
import com.telnyx.sdk.core.JsonField
import com.telnyx.sdk.core.JsonMissing
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.errors.TelnyxInvalidDataException
import com.telnyx.sdk.models.calls.actions.ConversationRelayBackgroundAudio
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class ResembleVoiceSettings
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val type: JsonField<Type>,
    private val backgroundAudio: JsonField<ConversationRelayBackgroundAudio>,
    private val format: JsonField<Format>,
    private val precision: JsonField<Precision>,
    private val sampleRate: JsonField<SampleRate>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of(),
        @JsonProperty("background_audio")
        @ExcludeMissing
        backgroundAudio: JsonField<ConversationRelayBackgroundAudio> = JsonMissing.of(),
        @JsonProperty("format") @ExcludeMissing format: JsonField<Format> = JsonMissing.of(),
        @JsonProperty("precision")
        @ExcludeMissing
        precision: JsonField<Precision> = JsonMissing.of(),
        @JsonProperty("sample_rate")
        @ExcludeMissing
        sampleRate: JsonField<SampleRate> = JsonMissing.of(),
    ) : this(type, backgroundAudio, format, precision, sampleRate, mutableMapOf())

    /**
     * Voice settings provider type
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun type(): Type = type.getRequired("type")

    /**
     * Only applicable to Conversation Relay.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun backgroundAudio(): Optional<ConversationRelayBackgroundAudio> =
        backgroundAudio.getOptional("background_audio")

    /**
     * Output audio format.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun format(): Optional<Format> = format.getOptional("format")

    /**
     * Audio precision format.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun precision(): Optional<Precision> = precision.getOptional("precision")

    /**
     * Audio sample rate in Hz.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun sampleRate(): Optional<SampleRate> = sampleRate.getOptional("sample_rate")

    /**
     * Returns the raw JSON value of [type].
     *
     * Unlike [type], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<Type> = type

    /**
     * Returns the raw JSON value of [backgroundAudio].
     *
     * Unlike [backgroundAudio], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("background_audio")
    @ExcludeMissing
    fun _backgroundAudio(): JsonField<ConversationRelayBackgroundAudio> = backgroundAudio

    /**
     * Returns the raw JSON value of [format].
     *
     * Unlike [format], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("format") @ExcludeMissing fun _format(): JsonField<Format> = format

    /**
     * Returns the raw JSON value of [precision].
     *
     * Unlike [precision], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("precision") @ExcludeMissing fun _precision(): JsonField<Precision> = precision

    /**
     * Returns the raw JSON value of [sampleRate].
     *
     * Unlike [sampleRate], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("sample_rate")
    @ExcludeMissing
    fun _sampleRate(): JsonField<SampleRate> = sampleRate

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
         * Returns a mutable builder for constructing an instance of [ResembleVoiceSettings].
         *
         * The following fields are required:
         * ```java
         * .type()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ResembleVoiceSettings]. */
    class Builder internal constructor() {

        private var type: JsonField<Type>? = null
        private var backgroundAudio: JsonField<ConversationRelayBackgroundAudio> = JsonMissing.of()
        private var format: JsonField<Format> = JsonMissing.of()
        private var precision: JsonField<Precision> = JsonMissing.of()
        private var sampleRate: JsonField<SampleRate> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(resembleVoiceSettings: ResembleVoiceSettings) = apply {
            type = resembleVoiceSettings.type
            backgroundAudio = resembleVoiceSettings.backgroundAudio
            format = resembleVoiceSettings.format
            precision = resembleVoiceSettings.precision
            sampleRate = resembleVoiceSettings.sampleRate
            additionalProperties = resembleVoiceSettings.additionalProperties.toMutableMap()
        }

        /** Voice settings provider type */
        fun type(type: Type) = type(JsonField.of(type))

        /**
         * Sets [Builder.type] to an arbitrary JSON value.
         *
         * You should usually call [Builder.type] with a well-typed [Type] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun type(type: JsonField<Type>) = apply { this.type = type }

        /** Only applicable to Conversation Relay. */
        fun backgroundAudio(backgroundAudio: ConversationRelayBackgroundAudio) =
            backgroundAudio(JsonField.of(backgroundAudio))

        /**
         * Sets [Builder.backgroundAudio] to an arbitrary JSON value.
         *
         * You should usually call [Builder.backgroundAudio] with a well-typed
         * [ConversationRelayBackgroundAudio] value instead. This method is primarily for setting
         * the field to an undocumented or not yet supported value.
         */
        fun backgroundAudio(backgroundAudio: JsonField<ConversationRelayBackgroundAudio>) = apply {
            this.backgroundAudio = backgroundAudio
        }

        /**
         * Alias for calling [backgroundAudio] with
         * `ConversationRelayBackgroundAudio.ofPredefinedMedia(predefinedMedia)`.
         */
        fun backgroundAudio(predefinedMedia: ConversationRelayBackgroundAudio.PredefinedMedia) =
            backgroundAudio(ConversationRelayBackgroundAudio.ofPredefinedMedia(predefinedMedia))

        /**
         * Alias for calling [backgroundAudio] with
         * `ConversationRelayBackgroundAudio.ofMediaUrl(mediaUrl)`.
         */
        fun backgroundAudio(mediaUrl: ConversationRelayBackgroundAudio.MediaUrl) =
            backgroundAudio(ConversationRelayBackgroundAudio.ofMediaUrl(mediaUrl))

        /**
         * Alias for calling [backgroundAudio] with
         * `ConversationRelayBackgroundAudio.ofMediaName(mediaName)`.
         */
        fun backgroundAudio(mediaName: ConversationRelayBackgroundAudio.MediaName) =
            backgroundAudio(ConversationRelayBackgroundAudio.ofMediaName(mediaName))

        /** Output audio format. */
        fun format(format: Format) = format(JsonField.of(format))

        /**
         * Sets [Builder.format] to an arbitrary JSON value.
         *
         * You should usually call [Builder.format] with a well-typed [Format] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun format(format: JsonField<Format>) = apply { this.format = format }

        /** Audio precision format. */
        fun precision(precision: Precision) = precision(JsonField.of(precision))

        /**
         * Sets [Builder.precision] to an arbitrary JSON value.
         *
         * You should usually call [Builder.precision] with a well-typed [Precision] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun precision(precision: JsonField<Precision>) = apply { this.precision = precision }

        /** Audio sample rate in Hz. */
        fun sampleRate(sampleRate: SampleRate) = sampleRate(JsonField.of(sampleRate))

        /**
         * Sets [Builder.sampleRate] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sampleRate] with a well-typed [SampleRate] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun sampleRate(sampleRate: JsonField<SampleRate>) = apply { this.sampleRate = sampleRate }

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
         * Returns an immutable instance of [ResembleVoiceSettings].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .type()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): ResembleVoiceSettings =
            ResembleVoiceSettings(
                checkRequired("type", type),
                backgroundAudio,
                format,
                precision,
                sampleRate,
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
    fun validate(): ResembleVoiceSettings = apply {
        if (validated) {
            return@apply
        }

        type().validate()
        backgroundAudio().ifPresent { it.validate() }
        format().ifPresent { it.validate() }
        precision().ifPresent { it.validate() }
        sampleRate().ifPresent { it.validate() }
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
        (type.asKnown().getOrNull()?.validity() ?: 0) +
            (backgroundAudio.asKnown().getOrNull()?.validity() ?: 0) +
            (format.asKnown().getOrNull()?.validity() ?: 0) +
            (precision.asKnown().getOrNull()?.validity() ?: 0) +
            (sampleRate.asKnown().getOrNull()?.validity() ?: 0)

    /** Voice settings provider type */
    class Type @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            @JvmField val RESEMBLE = of("resemble")

            @JvmStatic fun of(value: String) = Type(JsonField.of(value))
        }

        /** An enum containing [Type]'s known values. */
        enum class Known {
            RESEMBLE
        }

        /**
         * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Type] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            RESEMBLE,
            /** An enum member indicating that [Type] was instantiated with an unknown value. */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                RESEMBLE -> Value.RESEMBLE
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws TelnyxInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                RESEMBLE -> Known.RESEMBLE
                else -> throw TelnyxInvalidDataException("Unknown Type: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws TelnyxInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asString(): String =
            _value().asString().orElseThrow { TelnyxInvalidDataException("Value is not a String") }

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
        fun validate(): Type = apply {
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

            return other is Type && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /** Output audio format. */
    class Format @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            @JvmField val WAV = of("wav")

            @JvmField val MP3 = of("mp3")

            @JvmStatic fun of(value: String) = Format(JsonField.of(value))
        }

        /** An enum containing [Format]'s known values. */
        enum class Known {
            WAV,
            MP3,
        }

        /**
         * An enum containing [Format]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Format] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            WAV,
            MP3,
            /** An enum member indicating that [Format] was instantiated with an unknown value. */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                WAV -> Value.WAV
                MP3 -> Value.MP3
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws TelnyxInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                WAV -> Known.WAV
                MP3 -> Known.MP3
                else -> throw TelnyxInvalidDataException("Unknown Format: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws TelnyxInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asString(): String =
            _value().asString().orElseThrow { TelnyxInvalidDataException("Value is not a String") }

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
        fun validate(): Format = apply {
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

            return other is Format && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /** Audio precision format. */
    class Precision @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            @JvmField val PCM_16 = of("PCM_16")

            @JvmField val PCM_24 = of("PCM_24")

            @JvmField val PCM_32 = of("PCM_32")

            @JvmField val MULAW = of("MULAW")

            @JvmStatic fun of(value: String) = Precision(JsonField.of(value))
        }

        /** An enum containing [Precision]'s known values. */
        enum class Known {
            PCM_16,
            PCM_24,
            PCM_32,
            MULAW,
        }

        /**
         * An enum containing [Precision]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Precision] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            PCM_16,
            PCM_24,
            PCM_32,
            MULAW,
            /**
             * An enum member indicating that [Precision] was instantiated with an unknown value.
             */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                PCM_16 -> Value.PCM_16
                PCM_24 -> Value.PCM_24
                PCM_32 -> Value.PCM_32
                MULAW -> Value.MULAW
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws TelnyxInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                PCM_16 -> Known.PCM_16
                PCM_24 -> Known.PCM_24
                PCM_32 -> Known.PCM_32
                MULAW -> Known.MULAW
                else -> throw TelnyxInvalidDataException("Unknown Precision: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws TelnyxInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asString(): String =
            _value().asString().orElseThrow { TelnyxInvalidDataException("Value is not a String") }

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
        fun validate(): Precision = apply {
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

            return other is Precision && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /** Audio sample rate in Hz. */
    class SampleRate @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            @JvmField val SAMPLE_RATE_8000 = of("8000")

            @JvmField val SAMPLE_RATE_16000 = of("16000")

            @JvmField val SAMPLE_RATE_22050 = of("22050")

            @JvmField val SAMPLE_RATE_32000 = of("32000")

            @JvmField val SAMPLE_RATE_44100 = of("44100")

            @JvmField val SAMPLE_RATE_48000 = of("48000")

            @JvmStatic fun of(value: String) = SampleRate(JsonField.of(value))
        }

        /** An enum containing [SampleRate]'s known values. */
        enum class Known {
            SAMPLE_RATE_8000,
            SAMPLE_RATE_16000,
            SAMPLE_RATE_22050,
            SAMPLE_RATE_32000,
            SAMPLE_RATE_44100,
            SAMPLE_RATE_48000,
        }

        /**
         * An enum containing [SampleRate]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [SampleRate] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            SAMPLE_RATE_8000,
            SAMPLE_RATE_16000,
            SAMPLE_RATE_22050,
            SAMPLE_RATE_32000,
            SAMPLE_RATE_44100,
            SAMPLE_RATE_48000,
            /**
             * An enum member indicating that [SampleRate] was instantiated with an unknown value.
             */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                SAMPLE_RATE_8000 -> Value.SAMPLE_RATE_8000
                SAMPLE_RATE_16000 -> Value.SAMPLE_RATE_16000
                SAMPLE_RATE_22050 -> Value.SAMPLE_RATE_22050
                SAMPLE_RATE_32000 -> Value.SAMPLE_RATE_32000
                SAMPLE_RATE_44100 -> Value.SAMPLE_RATE_44100
                SAMPLE_RATE_48000 -> Value.SAMPLE_RATE_48000
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws TelnyxInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                SAMPLE_RATE_8000 -> Known.SAMPLE_RATE_8000
                SAMPLE_RATE_16000 -> Known.SAMPLE_RATE_16000
                SAMPLE_RATE_22050 -> Known.SAMPLE_RATE_22050
                SAMPLE_RATE_32000 -> Known.SAMPLE_RATE_32000
                SAMPLE_RATE_44100 -> Known.SAMPLE_RATE_44100
                SAMPLE_RATE_48000 -> Known.SAMPLE_RATE_48000
                else -> throw TelnyxInvalidDataException("Unknown SampleRate: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws TelnyxInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asString(): String =
            _value().asString().orElseThrow { TelnyxInvalidDataException("Value is not a String") }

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
        fun validate(): SampleRate = apply {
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

            return other is SampleRate && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ResembleVoiceSettings &&
            type == other.type &&
            backgroundAudio == other.backgroundAudio &&
            format == other.format &&
            precision == other.precision &&
            sampleRate == other.sampleRate &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(type, backgroundAudio, format, precision, sampleRate, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "ResembleVoiceSettings{type=$type, backgroundAudio=$backgroundAudio, format=$format, precision=$precision, sampleRate=$sampleRate, additionalProperties=$additionalProperties}"
}
