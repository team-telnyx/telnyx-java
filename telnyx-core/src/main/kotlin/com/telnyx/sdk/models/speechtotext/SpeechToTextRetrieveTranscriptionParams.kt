// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.speechtotext

import com.fasterxml.jackson.annotation.JsonCreator
import com.telnyx.sdk.core.Enum
import com.telnyx.sdk.core.JsonField
import com.telnyx.sdk.core.Params
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.core.http.QueryParams
import com.telnyx.sdk.errors.TelnyxInvalidDataException
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Open a WebSocket connection to stream audio and receive transcriptions in real-time.
 * Authentication is provided via the standard `Authorization: Bearer <API_KEY>` header.
 *
 * Supported engines: `Azure`, `Deepgram`, `Google`, `Telnyx`, `xAI`, `Speechmatics`, `Soniox`,
 * `Parakeet`, `Humain`, `Reson8`, `Cohere`, `FishAudio`.
 *
 * **Connection flow:**
 * 1. Open WebSocket with query parameters specifying engine, input format, and language.
 * 2. Send binary audio frames (mp3, wav, linear16, linear32, mulaw, or alaw format, per
 *    `input_format`).
 * 3. Receive JSON transcript frames with `transcript`, `is_final`, and `confidence` fields.
 * 4. Close connection when done.
 */
class SpeechToTextRetrieveTranscriptionParams
private constructor(
    private val inputFormat: InputFormat,
    private val transcriptionEngine: TranscriptionEngine,
    private val endpointing: Long?,
    private val interimResults: Boolean?,
    private val keyterm: String?,
    private val keywords: String?,
    private val language: String?,
    private val model: Model?,
    private val redact: String?,
    private val sampleRate: Long?,
    private val additionalHeaders: com.telnyx.sdk.core.http.Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /**
     * The format of input audio stream. Supported formats vary by engine and model; `mulaw` and
     * `alaw` are raw telephony encodings and need `sample_rate`. See
     * [Audio formats](https://developers.telnyx.com/docs/voice/stt/websocket-streaming/parameters/audio-formats).
     */
    fun inputFormat(): InputFormat = inputFormat

    /** The transcription engine to use for processing the audio stream. */
    fun transcriptionEngine(): TranscriptionEngine = transcriptionEngine

    /**
     * Silence duration (in milliseconds) that triggers end-of-speech detection. When set, the
     * engine uses this value to determine when a speaker has stopped talking. Supported by `xAI`,
     * `Deepgram`, `Google`, `Speechmatics` (`speechmatics/standard` only; `speechmatics/linden-1`
     * uses fixed service-side voice activity detection and ignores it), and `Soniox`. `Soniox`
     * accepts values between 500 and 3000. Other engines may not support this parameter.
     */
    fun endpointing(): Optional<Long> = Optional.ofNullable(endpointing)

    /** Whether to receive interim transcription results. */
    fun interimResults(): Optional<Boolean> = Optional.ofNullable(interimResults)

    /**
     * A key term to boost in the transcription. The engine will be more likely to recognize this
     * term. Can be specified multiple times for multiple terms.
     */
    fun keyterm(): Optional<String> = Optional.ofNullable(keyterm)

    /**
     * Comma-separated list of keywords to boost in the transcription. The engine will prioritize
     * recognition of these words.
     */
    fun keywords(): Optional<String> = Optional.ofNullable(keywords)

    /**
     * The language spoken in the audio stream. For `cohere/ar-stt`, this must be `ar` or `en` —
     * unlike other engines, Cohere does not auto-detect the language, and rejects unsupported
     * values including `auto`; omitting it defaults to `ar`. For `speechmatics/linden-1`, omitting
     * it defaults to `en`; `auto`, `auto_beta`, `multi`, or a language outside its supported list
     * is rejected when the connection is established. `speechmatics/linden-1` also accepts `en-US`,
     * `en-GB`, `en-AU`, `cmn-Hans`, and `cmn-Hant`, which select the spelling or script variant
     * (`en` alone uses the default spelling).
     */
    fun language(): Optional<String> = Optional.ofNullable(language)

    /** The specific model to use within the selected transcription engine. */
    fun model(): Optional<Model> = Optional.ofNullable(model)

    /**
     * Enable redaction of sensitive information (e.g., PCI data, SSN) from transcription results.
     * Supported values depend on the transcription engine.
     */
    fun redact(): Optional<String> = Optional.ofNullable(redact)

    /**
     * Audio sample rate in Hz. Required when `input_format` is a raw encoding (`linear16`,
     * `linear32`) — those formats carry no header metadata. Ignored for container formats (`mp3`,
     * `wav`), which self-describe their rate. `speechmatics/linden-1` accepts only `16000`.
     */
    fun sampleRate(): Optional<Long> = Optional.ofNullable(sampleRate)

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): com.telnyx.sdk.core.http.Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of
         * [SpeechToTextRetrieveTranscriptionParams].
         *
         * The following fields are required:
         * ```java
         * .inputFormat()
         * .transcriptionEngine()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [SpeechToTextRetrieveTranscriptionParams]. */
    class Builder internal constructor() {

        private var inputFormat: InputFormat? = null
        private var transcriptionEngine: TranscriptionEngine? = null
        private var endpointing: Long? = null
        private var interimResults: Boolean? = null
        private var keyterm: String? = null
        private var keywords: String? = null
        private var language: String? = null
        private var model: Model? = null
        private var redact: String? = null
        private var sampleRate: Long? = null
        private var additionalHeaders: com.telnyx.sdk.core.http.Headers.Builder =
            com.telnyx.sdk.core.http.Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(
            speechToTextRetrieveTranscriptionParams: SpeechToTextRetrieveTranscriptionParams
        ) = apply {
            inputFormat = speechToTextRetrieveTranscriptionParams.inputFormat
            transcriptionEngine = speechToTextRetrieveTranscriptionParams.transcriptionEngine
            endpointing = speechToTextRetrieveTranscriptionParams.endpointing
            interimResults = speechToTextRetrieveTranscriptionParams.interimResults
            keyterm = speechToTextRetrieveTranscriptionParams.keyterm
            keywords = speechToTextRetrieveTranscriptionParams.keywords
            language = speechToTextRetrieveTranscriptionParams.language
            model = speechToTextRetrieveTranscriptionParams.model
            redact = speechToTextRetrieveTranscriptionParams.redact
            sampleRate = speechToTextRetrieveTranscriptionParams.sampleRate
            additionalHeaders =
                speechToTextRetrieveTranscriptionParams.additionalHeaders.toBuilder()
            additionalQueryParams =
                speechToTextRetrieveTranscriptionParams.additionalQueryParams.toBuilder()
        }

        /**
         * The format of input audio stream. Supported formats vary by engine and model; `mulaw` and
         * `alaw` are raw telephony encodings and need `sample_rate`. See
         * [Audio formats](https://developers.telnyx.com/docs/voice/stt/websocket-streaming/parameters/audio-formats).
         */
        fun inputFormat(inputFormat: InputFormat) = apply { this.inputFormat = inputFormat }

        /** The transcription engine to use for processing the audio stream. */
        fun transcriptionEngine(transcriptionEngine: TranscriptionEngine) = apply {
            this.transcriptionEngine = transcriptionEngine
        }

        /**
         * Silence duration (in milliseconds) that triggers end-of-speech detection. When set, the
         * engine uses this value to determine when a speaker has stopped talking. Supported by
         * `xAI`, `Deepgram`, `Google`, `Speechmatics` (`speechmatics/standard` only;
         * `speechmatics/linden-1` uses fixed service-side voice activity detection and ignores it),
         * and `Soniox`. `Soniox` accepts values between 500 and 3000. Other engines may not support
         * this parameter.
         */
        fun endpointing(endpointing: Long?) = apply { this.endpointing = endpointing }

        /**
         * Alias for [Builder.endpointing].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun endpointing(endpointing: Long) = endpointing(endpointing as Long?)

        /** Alias for calling [Builder.endpointing] with `endpointing.orElse(null)`. */
        fun endpointing(endpointing: Optional<Long>) = endpointing(endpointing.getOrNull())

        /** Whether to receive interim transcription results. */
        fun interimResults(interimResults: Boolean?) = apply {
            this.interimResults = interimResults
        }

        /**
         * Alias for [Builder.interimResults].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun interimResults(interimResults: Boolean) = interimResults(interimResults as Boolean?)

        /** Alias for calling [Builder.interimResults] with `interimResults.orElse(null)`. */
        fun interimResults(interimResults: Optional<Boolean>) =
            interimResults(interimResults.getOrNull())

        /**
         * A key term to boost in the transcription. The engine will be more likely to recognize
         * this term. Can be specified multiple times for multiple terms.
         */
        fun keyterm(keyterm: String?) = apply { this.keyterm = keyterm }

        /** Alias for calling [Builder.keyterm] with `keyterm.orElse(null)`. */
        fun keyterm(keyterm: Optional<String>) = keyterm(keyterm.getOrNull())

        /**
         * Comma-separated list of keywords to boost in the transcription. The engine will
         * prioritize recognition of these words.
         */
        fun keywords(keywords: String?) = apply { this.keywords = keywords }

        /** Alias for calling [Builder.keywords] with `keywords.orElse(null)`. */
        fun keywords(keywords: Optional<String>) = keywords(keywords.getOrNull())

        /**
         * The language spoken in the audio stream. For `cohere/ar-stt`, this must be `ar` or `en` —
         * unlike other engines, Cohere does not auto-detect the language, and rejects unsupported
         * values including `auto`; omitting it defaults to `ar`. For `speechmatics/linden-1`,
         * omitting it defaults to `en`; `auto`, `auto_beta`, `multi`, or a language outside its
         * supported list is rejected when the connection is established. `speechmatics/linden-1`
         * also accepts `en-US`, `en-GB`, `en-AU`, `cmn-Hans`, and `cmn-Hant`, which select the
         * spelling or script variant (`en` alone uses the default spelling).
         */
        fun language(language: String?) = apply { this.language = language }

        /** Alias for calling [Builder.language] with `language.orElse(null)`. */
        fun language(language: Optional<String>) = language(language.getOrNull())

        /** The specific model to use within the selected transcription engine. */
        fun model(model: Model?) = apply { this.model = model }

        /** Alias for calling [Builder.model] with `model.orElse(null)`. */
        fun model(model: Optional<Model>) = model(model.getOrNull())

        /**
         * Enable redaction of sensitive information (e.g., PCI data, SSN) from transcription
         * results. Supported values depend on the transcription engine.
         */
        fun redact(redact: String?) = apply { this.redact = redact }

        /** Alias for calling [Builder.redact] with `redact.orElse(null)`. */
        fun redact(redact: Optional<String>) = redact(redact.getOrNull())

        /**
         * Audio sample rate in Hz. Required when `input_format` is a raw encoding (`linear16`,
         * `linear32`) — those formats carry no header metadata. Ignored for container formats
         * (`mp3`, `wav`), which self-describe their rate. `speechmatics/linden-1` accepts only
         * `16000`.
         */
        fun sampleRate(sampleRate: Long?) = apply { this.sampleRate = sampleRate }

        /**
         * Alias for [Builder.sampleRate].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun sampleRate(sampleRate: Long) = sampleRate(sampleRate as Long?)

        /** Alias for calling [Builder.sampleRate] with `sampleRate.orElse(null)`. */
        fun sampleRate(sampleRate: Optional<Long>) = sampleRate(sampleRate.getOrNull())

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
         * Returns an immutable instance of [SpeechToTextRetrieveTranscriptionParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .inputFormat()
         * .transcriptionEngine()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): SpeechToTextRetrieveTranscriptionParams =
            SpeechToTextRetrieveTranscriptionParams(
                checkRequired("inputFormat", inputFormat),
                checkRequired("transcriptionEngine", transcriptionEngine),
                endpointing,
                interimResults,
                keyterm,
                keywords,
                language,
                model,
                redact,
                sampleRate,
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    override fun _headers(): com.telnyx.sdk.core.http.Headers = additionalHeaders

    override fun _queryParams(): QueryParams =
        QueryParams.builder()
            .apply {
                put("input_format", inputFormat.toString())
                put("transcription_engine", transcriptionEngine.toString())
                endpointing?.let { put("endpointing", it.toString()) }
                interimResults?.let { put("interim_results", it.toString()) }
                keyterm?.let { put("keyterm", it) }
                keywords?.let { put("keywords", it) }
                language?.let { put("language", it) }
                model?.let { put("model", it.toString()) }
                redact?.let { put("redact", it) }
                sampleRate?.let { put("sample_rate", it.toString()) }
                putAll(additionalQueryParams)
            }
            .build()

    /**
     * The format of input audio stream. Supported formats vary by engine and model; `mulaw` and
     * `alaw` are raw telephony encodings and need `sample_rate`. See
     * [Audio formats](https://developers.telnyx.com/docs/voice/stt/websocket-streaming/parameters/audio-formats).
     */
    class InputFormat @JsonCreator private constructor(private val value: JsonField<String>) :
        Enum {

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

            @JvmField val MP3 = of("mp3")

            @JvmField val WAV = of("wav")

            @JvmField val LINEAR16 = of("linear16")

            @JvmField val LINEAR32 = of("linear32")

            @JvmField val MULAW = of("mulaw")

            @JvmField val ALAW = of("alaw")

            @JvmStatic fun of(value: String) = InputFormat(JsonField.of(value))
        }

        /** An enum containing [InputFormat]'s known values. */
        enum class Known {
            MP3,
            WAV,
            LINEAR16,
            LINEAR32,
            MULAW,
            ALAW,
        }

        /**
         * An enum containing [InputFormat]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [InputFormat] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            MP3,
            WAV,
            LINEAR16,
            LINEAR32,
            MULAW,
            ALAW,
            /**
             * An enum member indicating that [InputFormat] was instantiated with an unknown value.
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
                MP3 -> Value.MP3
                WAV -> Value.WAV
                LINEAR16 -> Value.LINEAR16
                LINEAR32 -> Value.LINEAR32
                MULAW -> Value.MULAW
                ALAW -> Value.ALAW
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
                MP3 -> Known.MP3
                WAV -> Known.WAV
                LINEAR16 -> Known.LINEAR16
                LINEAR32 -> Known.LINEAR32
                MULAW -> Known.MULAW
                ALAW -> Known.ALAW
                else -> throw TelnyxInvalidDataException("Unknown InputFormat: $value")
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
        fun validate(): InputFormat = apply {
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

            return other is InputFormat && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /** The transcription engine to use for processing the audio stream. */
    class TranscriptionEngine
    @JsonCreator
    private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val AZURE = of("Azure")

            @JvmField val DEEPGRAM = of("Deepgram")

            @JvmField val GOOGLE = of("Google")

            @JvmField val TELNYX = of("Telnyx")

            @JvmField val X_AI = of("xAI")

            @JvmField val SPEECHMATICS = of("Speechmatics")

            @JvmField val SONIOX = of("Soniox")

            @JvmField val PARAKEET = of("Parakeet")

            @JvmField val HUMAIN = of("Humain")

            @JvmField val RESON8 = of("Reson8")

            @JvmField val COHERE = of("Cohere")

            @JvmField val FISH_AUDIO = of("FishAudio")

            @JvmStatic fun of(value: String) = TranscriptionEngine(JsonField.of(value))
        }

        /** An enum containing [TranscriptionEngine]'s known values. */
        enum class Known {
            AZURE,
            DEEPGRAM,
            GOOGLE,
            TELNYX,
            X_AI,
            SPEECHMATICS,
            SONIOX,
            PARAKEET,
            HUMAIN,
            RESON8,
            COHERE,
            FISH_AUDIO,
        }

        /**
         * An enum containing [TranscriptionEngine]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [TranscriptionEngine] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            AZURE,
            DEEPGRAM,
            GOOGLE,
            TELNYX,
            X_AI,
            SPEECHMATICS,
            SONIOX,
            PARAKEET,
            HUMAIN,
            RESON8,
            COHERE,
            FISH_AUDIO,
            /**
             * An enum member indicating that [TranscriptionEngine] was instantiated with an unknown
             * value.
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
                AZURE -> Value.AZURE
                DEEPGRAM -> Value.DEEPGRAM
                GOOGLE -> Value.GOOGLE
                TELNYX -> Value.TELNYX
                X_AI -> Value.X_AI
                SPEECHMATICS -> Value.SPEECHMATICS
                SONIOX -> Value.SONIOX
                PARAKEET -> Value.PARAKEET
                HUMAIN -> Value.HUMAIN
                RESON8 -> Value.RESON8
                COHERE -> Value.COHERE
                FISH_AUDIO -> Value.FISH_AUDIO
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
                AZURE -> Known.AZURE
                DEEPGRAM -> Known.DEEPGRAM
                GOOGLE -> Known.GOOGLE
                TELNYX -> Known.TELNYX
                X_AI -> Known.X_AI
                SPEECHMATICS -> Known.SPEECHMATICS
                SONIOX -> Known.SONIOX
                PARAKEET -> Known.PARAKEET
                HUMAIN -> Known.HUMAIN
                RESON8 -> Known.RESON8
                COHERE -> Known.COHERE
                FISH_AUDIO -> Known.FISH_AUDIO
                else -> throw TelnyxInvalidDataException("Unknown TranscriptionEngine: $value")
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
        fun validate(): TranscriptionEngine = apply {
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

            return other is TranscriptionEngine && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /** The specific model to use within the selected transcription engine. */
    class Model @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val FAST = of("fast")

            @JvmField val DEEPGRAM_NOVA_2 = of("deepgram/nova-2")

            @JvmField val DEEPGRAM_NOVA_3 = of("deepgram/nova-3")

            @JvmField val LATEST_LONG = of("latest_long")

            @JvmField val LATEST_SHORT = of("latest_short")

            @JvmField val COMMAND_AND_SEARCH = of("command_and_search")

            @JvmField val PHONE_CALL = of("phone_call")

            @JvmField val VIDEO = of("video")

            @JvmField val DEFAULT = of("default")

            @JvmField val MEDICAL_CONVERSATION = of("medical_conversation")

            @JvmField val MEDICAL_DICTATION = of("medical_dictation")

            @JvmField val OPENAI_WHISPER_TINY = of("openai/whisper-tiny")

            @JvmField val OPENAI_WHISPER_LARGE_V3_TURBO = of("openai/whisper-large-v3-turbo")

            @JvmField val XAI_GROK_STT = of("xai/grok-stt")

            @JvmField val SPEECHMATICS_STANDARD = of("speechmatics/standard")

            @JvmField val SPEECHMATICS_LINDEN_1 = of("speechmatics/linden-1")

            @JvmField val SONIOX_STT_RT_V4 = of("soniox/stt-rt-v4")

            @JvmField val SONIOX_STT_RT_V6 = of("soniox/stt-rt-v6")

            @JvmField val NVIDIA_PARAKEET_V3 = of("nvidia/parakeet-v3")

            @JvmField val OMI_HEALTH_OMI_MED_STT_V1 = of("omi-health/omi-med-stt-v1")

            @JvmField val HUMAIN_REALTIME = of("humain/realtime")

            @JvmField val RESON8_TURNS = of("reson8/turns")

            @JvmField val FISH_TRANSCRIBE_STREAM_2 = of("fish/transcribe-stream-2")

            @JvmField val COHERE_AR_STT = of("cohere/ar-stt")

            @JvmStatic fun of(value: String) = Model(JsonField.of(value))
        }

        /** An enum containing [Model]'s known values. */
        enum class Known {
            FAST,
            DEEPGRAM_NOVA_2,
            DEEPGRAM_NOVA_3,
            LATEST_LONG,
            LATEST_SHORT,
            COMMAND_AND_SEARCH,
            PHONE_CALL,
            VIDEO,
            DEFAULT,
            MEDICAL_CONVERSATION,
            MEDICAL_DICTATION,
            OPENAI_WHISPER_TINY,
            OPENAI_WHISPER_LARGE_V3_TURBO,
            XAI_GROK_STT,
            SPEECHMATICS_STANDARD,
            SPEECHMATICS_LINDEN_1,
            SONIOX_STT_RT_V4,
            SONIOX_STT_RT_V6,
            NVIDIA_PARAKEET_V3,
            OMI_HEALTH_OMI_MED_STT_V1,
            HUMAIN_REALTIME,
            RESON8_TURNS,
            FISH_TRANSCRIBE_STREAM_2,
            COHERE_AR_STT,
        }

        /**
         * An enum containing [Model]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Model] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            FAST,
            DEEPGRAM_NOVA_2,
            DEEPGRAM_NOVA_3,
            LATEST_LONG,
            LATEST_SHORT,
            COMMAND_AND_SEARCH,
            PHONE_CALL,
            VIDEO,
            DEFAULT,
            MEDICAL_CONVERSATION,
            MEDICAL_DICTATION,
            OPENAI_WHISPER_TINY,
            OPENAI_WHISPER_LARGE_V3_TURBO,
            XAI_GROK_STT,
            SPEECHMATICS_STANDARD,
            SPEECHMATICS_LINDEN_1,
            SONIOX_STT_RT_V4,
            SONIOX_STT_RT_V6,
            NVIDIA_PARAKEET_V3,
            OMI_HEALTH_OMI_MED_STT_V1,
            HUMAIN_REALTIME,
            RESON8_TURNS,
            FISH_TRANSCRIBE_STREAM_2,
            COHERE_AR_STT,
            /** An enum member indicating that [Model] was instantiated with an unknown value. */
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
                FAST -> Value.FAST
                DEEPGRAM_NOVA_2 -> Value.DEEPGRAM_NOVA_2
                DEEPGRAM_NOVA_3 -> Value.DEEPGRAM_NOVA_3
                LATEST_LONG -> Value.LATEST_LONG
                LATEST_SHORT -> Value.LATEST_SHORT
                COMMAND_AND_SEARCH -> Value.COMMAND_AND_SEARCH
                PHONE_CALL -> Value.PHONE_CALL
                VIDEO -> Value.VIDEO
                DEFAULT -> Value.DEFAULT
                MEDICAL_CONVERSATION -> Value.MEDICAL_CONVERSATION
                MEDICAL_DICTATION -> Value.MEDICAL_DICTATION
                OPENAI_WHISPER_TINY -> Value.OPENAI_WHISPER_TINY
                OPENAI_WHISPER_LARGE_V3_TURBO -> Value.OPENAI_WHISPER_LARGE_V3_TURBO
                XAI_GROK_STT -> Value.XAI_GROK_STT
                SPEECHMATICS_STANDARD -> Value.SPEECHMATICS_STANDARD
                SPEECHMATICS_LINDEN_1 -> Value.SPEECHMATICS_LINDEN_1
                SONIOX_STT_RT_V4 -> Value.SONIOX_STT_RT_V4
                SONIOX_STT_RT_V6 -> Value.SONIOX_STT_RT_V6
                NVIDIA_PARAKEET_V3 -> Value.NVIDIA_PARAKEET_V3
                OMI_HEALTH_OMI_MED_STT_V1 -> Value.OMI_HEALTH_OMI_MED_STT_V1
                HUMAIN_REALTIME -> Value.HUMAIN_REALTIME
                RESON8_TURNS -> Value.RESON8_TURNS
                FISH_TRANSCRIBE_STREAM_2 -> Value.FISH_TRANSCRIBE_STREAM_2
                COHERE_AR_STT -> Value.COHERE_AR_STT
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
                FAST -> Known.FAST
                DEEPGRAM_NOVA_2 -> Known.DEEPGRAM_NOVA_2
                DEEPGRAM_NOVA_3 -> Known.DEEPGRAM_NOVA_3
                LATEST_LONG -> Known.LATEST_LONG
                LATEST_SHORT -> Known.LATEST_SHORT
                COMMAND_AND_SEARCH -> Known.COMMAND_AND_SEARCH
                PHONE_CALL -> Known.PHONE_CALL
                VIDEO -> Known.VIDEO
                DEFAULT -> Known.DEFAULT
                MEDICAL_CONVERSATION -> Known.MEDICAL_CONVERSATION
                MEDICAL_DICTATION -> Known.MEDICAL_DICTATION
                OPENAI_WHISPER_TINY -> Known.OPENAI_WHISPER_TINY
                OPENAI_WHISPER_LARGE_V3_TURBO -> Known.OPENAI_WHISPER_LARGE_V3_TURBO
                XAI_GROK_STT -> Known.XAI_GROK_STT
                SPEECHMATICS_STANDARD -> Known.SPEECHMATICS_STANDARD
                SPEECHMATICS_LINDEN_1 -> Known.SPEECHMATICS_LINDEN_1
                SONIOX_STT_RT_V4 -> Known.SONIOX_STT_RT_V4
                SONIOX_STT_RT_V6 -> Known.SONIOX_STT_RT_V6
                NVIDIA_PARAKEET_V3 -> Known.NVIDIA_PARAKEET_V3
                OMI_HEALTH_OMI_MED_STT_V1 -> Known.OMI_HEALTH_OMI_MED_STT_V1
                HUMAIN_REALTIME -> Known.HUMAIN_REALTIME
                RESON8_TURNS -> Known.RESON8_TURNS
                FISH_TRANSCRIBE_STREAM_2 -> Known.FISH_TRANSCRIBE_STREAM_2
                COHERE_AR_STT -> Known.COHERE_AR_STT
                else -> throw TelnyxInvalidDataException("Unknown Model: $value")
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
        fun validate(): Model = apply {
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

            return other is Model && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is SpeechToTextRetrieveTranscriptionParams &&
            inputFormat == other.inputFormat &&
            transcriptionEngine == other.transcriptionEngine &&
            endpointing == other.endpointing &&
            interimResults == other.interimResults &&
            keyterm == other.keyterm &&
            keywords == other.keywords &&
            language == other.language &&
            model == other.model &&
            redact == other.redact &&
            sampleRate == other.sampleRate &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(
            inputFormat,
            transcriptionEngine,
            endpointing,
            interimResults,
            keyterm,
            keywords,
            language,
            model,
            redact,
            sampleRate,
            additionalHeaders,
            additionalQueryParams,
        )

    override fun toString() =
        "SpeechToTextRetrieveTranscriptionParams{inputFormat=$inputFormat, transcriptionEngine=$transcriptionEngine, endpointing=$endpointing, interimResults=$interimResults, keyterm=$keyterm, keywords=$keywords, language=$language, model=$model, redact=$redact, sampleRate=$sampleRate, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
