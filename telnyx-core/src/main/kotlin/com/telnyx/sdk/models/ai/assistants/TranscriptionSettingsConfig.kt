// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.assistants

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.telnyx.sdk.core.ExcludeMissing
import com.telnyx.sdk.core.JsonField
import com.telnyx.sdk.core.JsonMissing
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.checkKnown
import com.telnyx.sdk.core.toImmutable
import com.telnyx.sdk.errors.TelnyxInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class TranscriptionSettingsConfig
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val context: JsonField<String>,
    private val eagerEotThreshold: JsonField<Double>,
    private val enableEndpointDetection: JsonField<Boolean>,
    private val endOfTurnConfidenceThreshold: JsonField<Double>,
    private val eotThreshold: JsonField<Double>,
    private val eotTimeoutMs: JsonField<Long>,
    private val interimResults: JsonField<Boolean>,
    private val keyterm: JsonField<String>,
    private val languageHints: JsonField<List<String>>,
    private val maxEndpointDelayMs: JsonField<Long>,
    private val maxTurnSilence: JsonField<Long>,
    private val minTurnSilence: JsonField<Long>,
    private val numerals: JsonField<Boolean>,
    private val prompt: JsonField<String>,
    private val removeDisfluencies: JsonField<Boolean>,
    private val smartFormat: JsonField<Boolean>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("context") @ExcludeMissing context: JsonField<String> = JsonMissing.of(),
        @JsonProperty("eager_eot_threshold")
        @ExcludeMissing
        eagerEotThreshold: JsonField<Double> = JsonMissing.of(),
        @JsonProperty("enable_endpoint_detection")
        @ExcludeMissing
        enableEndpointDetection: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("end_of_turn_confidence_threshold")
        @ExcludeMissing
        endOfTurnConfidenceThreshold: JsonField<Double> = JsonMissing.of(),
        @JsonProperty("eot_threshold")
        @ExcludeMissing
        eotThreshold: JsonField<Double> = JsonMissing.of(),
        @JsonProperty("eot_timeout_ms")
        @ExcludeMissing
        eotTimeoutMs: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("interim_results")
        @ExcludeMissing
        interimResults: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("keyterm") @ExcludeMissing keyterm: JsonField<String> = JsonMissing.of(),
        @JsonProperty("language_hints")
        @ExcludeMissing
        languageHints: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("max_endpoint_delay_ms")
        @ExcludeMissing
        maxEndpointDelayMs: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("max_turn_silence")
        @ExcludeMissing
        maxTurnSilence: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("min_turn_silence")
        @ExcludeMissing
        minTurnSilence: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("numerals") @ExcludeMissing numerals: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("prompt") @ExcludeMissing prompt: JsonField<String> = JsonMissing.of(),
        @JsonProperty("remove_disfluencies")
        @ExcludeMissing
        removeDisfluencies: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("smart_format")
        @ExcludeMissing
        smartFormat: JsonField<Boolean> = JsonMissing.of(),
    ) : this(
        context,
        eagerEotThreshold,
        enableEndpointDetection,
        endOfTurnConfidenceThreshold,
        eotThreshold,
        eotTimeoutMs,
        interimResults,
        keyterm,
        languageHints,
        maxEndpointDelayMs,
        maxTurnSilence,
        minTurnSilence,
        numerals,
        prompt,
        removeDisfluencies,
        smartFormat,
        mutableMapOf(),
    )

    /**
     * Available only for soniox/stt-rt-v4, soniox/stt-rt-v5, and soniox/stt-rt-v6. A
     * comma-separated list of terms to boost for recognition during transcription, for staff names,
     * building names, or other domain-specific vocabulary. This field may be templated with
     * [dynamic variables](https://developers.telnyx.com/docs/inference/ai-assistants/dynamic-variables)
     * using mustache syntax (e.g. `Telnyx,{{customer_name}},VoIP`). Variables are resolved at call
     * time before the value is sent to Soniox.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun context(): Optional<String> = context.getOptional("context")

    /**
     * Available only for deepgram/flux. Confidence threshold for eager end of turn detection. Must
     * be lower than or equal to eot_threshold. Setting this equal to eot_threshold effectively
     * disables eager end of turn.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun eagerEotThreshold(): Optional<Double> = eagerEotThreshold.getOptional("eager_eot_threshold")

    /**
     * Available only for soniox/stt-rt-v4, soniox/stt-rt-v5, and soniox/stt-rt-v6. When true,
     * Soniox emits end-of-utterance events at the cadence configured by `max_endpoint_delay_ms`.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun enableEndpointDetection(): Optional<Boolean> =
        enableEndpointDetection.getOptional("enable_endpoint_detection")

    /**
     * Deprecated and ignored. Accepted for backwards compatibility. AssemblyAI turn detection is
     * configured with min_turn_silence and max_turn_silence.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    @Deprecated(
        "Ignored. Configure AssemblyAI turn detection with min_turn_silence and max_turn_silence instead."
    )
    fun endOfTurnConfidenceThreshold(): Optional<Double> =
        endOfTurnConfidenceThreshold.getOptional("end_of_turn_confidence_threshold")

    /**
     * Available only for deepgram/flux. Confidence required to trigger an end of turn. Higher
     * values = more reliable turn detection but slightly increased latency.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun eotThreshold(): Optional<Double> = eotThreshold.getOptional("eot_threshold")

    /**
     * Available only for deepgram/flux. Maximum milliseconds of silence before forcing an end of
     * turn, regardless of confidence. Telnyx passes this value to Deepgram Flux, which applies it
     * only after it has detected the start of a turn: it caps the silence that follows speech
     * inside that turn. It does not bound silence when no turn was detected, for example when the
     * caller has not spoken.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun eotTimeoutMs(): Optional<Long> = eotTimeoutMs.getOptional("eot_timeout_ms")

    /**
     * Available only for soniox/stt-rt-v4, soniox/stt-rt-v5, and soniox/stt-rt-v6. When true,
     * Soniox streams interim (non-final) results in addition to finalized transcripts.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun interimResults(): Optional<Boolean> = interimResults.getOptional("interim_results")

    /**
     * A comma-separated list of key terms to boost for recognition during transcription, used by
     * Deepgram, Reson8, Speechmatics Linden 1, AssemblyAI and Fish Audio fish/transcribe-stream-2
     * models. Helps improve accuracy for domain-specific terminology, proper nouns, or uncommon
     * words. At most 1000 characters in total. For assemblyai/stt-3-7-realtime-agent (and its
     * legacy aliases assemblyai/universal-3-6-pro, assemblyai/universal-3-5-pro, and
     * assemblyai/universal-streaming), also at most 100 terms of up to 50 characters each. For
     * fish/transcribe-stream-2, the first 100 distinct terms are used, each shortened to 32
     * characters. This field may be templated with
     * [dynamic variables](https://developers.telnyx.com/docs/inference/ai-assistants/dynamic-variables)
     * using mustache syntax (e.g. `Telnyx,{{customer_name}},VoIP`). Variables are resolved at call
     * time before the value is sent to the speech-to-text engine.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun keyterm(): Optional<String> = keyterm.getOptional("keyterm")

    /**
     * Available only for soniox/stt-rt-v4, soniox/stt-rt-v5, and soniox/stt-rt-v6. A list of ISO
     * 639-1 language codes (e.g. `["nl", "fr"]`) to pin recognition to multiple languages at once,
     * overriding the single hint derived from `language`.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun languageHints(): Optional<List<String>> = languageHints.getOptional("language_hints")

    /**
     * Available only for soniox/stt-rt-v4, soniox/stt-rt-v5, and soniox/stt-rt-v6. Maximum silence
     * (in milliseconds) before Soniox emits an end-of-utterance event. Only honored when
     * `enable_endpoint_detection` is true.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun maxEndpointDelayMs(): Optional<Long> =
        maxEndpointDelayMs.getOptional("max_endpoint_delay_ms")

    /**
     * Available only for assemblyai/stt-3-7-realtime-agent (and its legacy aliases
     * assemblyai/universal-3-6-pro, assemblyai/universal-3-5-pro, and
     * assemblyai/universal-streaming). Maximum duration of silence in milliseconds before forcing
     * an end of turn.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun maxTurnSilence(): Optional<Long> = maxTurnSilence.getOptional("max_turn_silence")

    /**
     * Available only for assemblyai/stt-3-7-realtime-agent (and its legacy aliases
     * assemblyai/universal-3-6-pro, assemblyai/universal-3-5-pro, and
     * assemblyai/universal-streaming). Minimum duration of silence in milliseconds before a turn
     * can end. Must be less than or equal to max_turn_silence.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun minTurnSilence(): Optional<Long> = minTurnSilence.getOptional("min_turn_silence")

    /**
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun numerals(): Optional<Boolean> = numerals.getOptional("numerals")

    /**
     * Available only for assemblyai/stt-3-7-realtime-agent (and its legacy aliases
     * assemblyai/universal-3-6-pro, assemblyai/universal-3-5-pro, and
     * assemblyai/universal-streaming). Context about the conversation (domain, names, terms) to
     * improve transcription; describe the content, do not give instructions. Leave empty unless
     * needed. At most 1750 characters.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun prompt(): Optional<String> = prompt.getOptional("prompt")

    /**
     * Available only for speechmatics/linden-1. When true, filler words such as "um" and "uh" are
     * removed from the transcript. Disfluency removal is supported only for `ar`, `cmn`, `da`,
     * `de`, `el`, `en`, `es`, `fr`, `he`, `hi`, `hu`, `it`, `ja`, `nl`, `pl`, `pt`, and `ru`,
     * determined by the base language (so `en-US`, `en-GB`, `en-AU`, `cmn-Hans`, and `cmn-Hant` are
     * supported); for other languages, filler words remain in the transcript.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun removeDisfluencies(): Optional<Boolean> =
        removeDisfluencies.getOptional("remove_disfluencies")

    /**
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun smartFormat(): Optional<Boolean> = smartFormat.getOptional("smart_format")

    /**
     * Returns the raw JSON value of [context].
     *
     * Unlike [context], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("context") @ExcludeMissing fun _context(): JsonField<String> = context

    /**
     * Returns the raw JSON value of [eagerEotThreshold].
     *
     * Unlike [eagerEotThreshold], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("eager_eot_threshold")
    @ExcludeMissing
    fun _eagerEotThreshold(): JsonField<Double> = eagerEotThreshold

    /**
     * Returns the raw JSON value of [enableEndpointDetection].
     *
     * Unlike [enableEndpointDetection], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("enable_endpoint_detection")
    @ExcludeMissing
    fun _enableEndpointDetection(): JsonField<Boolean> = enableEndpointDetection

    /**
     * Returns the raw JSON value of [endOfTurnConfidenceThreshold].
     *
     * Unlike [endOfTurnConfidenceThreshold], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @Deprecated(
        "Ignored. Configure AssemblyAI turn detection with min_turn_silence and max_turn_silence instead."
    )
    @JsonProperty("end_of_turn_confidence_threshold")
    @ExcludeMissing
    fun _endOfTurnConfidenceThreshold(): JsonField<Double> = endOfTurnConfidenceThreshold

    /**
     * Returns the raw JSON value of [eotThreshold].
     *
     * Unlike [eotThreshold], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("eot_threshold")
    @ExcludeMissing
    fun _eotThreshold(): JsonField<Double> = eotThreshold

    /**
     * Returns the raw JSON value of [eotTimeoutMs].
     *
     * Unlike [eotTimeoutMs], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("eot_timeout_ms")
    @ExcludeMissing
    fun _eotTimeoutMs(): JsonField<Long> = eotTimeoutMs

    /**
     * Returns the raw JSON value of [interimResults].
     *
     * Unlike [interimResults], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("interim_results")
    @ExcludeMissing
    fun _interimResults(): JsonField<Boolean> = interimResults

    /**
     * Returns the raw JSON value of [keyterm].
     *
     * Unlike [keyterm], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("keyterm") @ExcludeMissing fun _keyterm(): JsonField<String> = keyterm

    /**
     * Returns the raw JSON value of [languageHints].
     *
     * Unlike [languageHints], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("language_hints")
    @ExcludeMissing
    fun _languageHints(): JsonField<List<String>> = languageHints

    /**
     * Returns the raw JSON value of [maxEndpointDelayMs].
     *
     * Unlike [maxEndpointDelayMs], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("max_endpoint_delay_ms")
    @ExcludeMissing
    fun _maxEndpointDelayMs(): JsonField<Long> = maxEndpointDelayMs

    /**
     * Returns the raw JSON value of [maxTurnSilence].
     *
     * Unlike [maxTurnSilence], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("max_turn_silence")
    @ExcludeMissing
    fun _maxTurnSilence(): JsonField<Long> = maxTurnSilence

    /**
     * Returns the raw JSON value of [minTurnSilence].
     *
     * Unlike [minTurnSilence], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("min_turn_silence")
    @ExcludeMissing
    fun _minTurnSilence(): JsonField<Long> = minTurnSilence

    /**
     * Returns the raw JSON value of [numerals].
     *
     * Unlike [numerals], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("numerals") @ExcludeMissing fun _numerals(): JsonField<Boolean> = numerals

    /**
     * Returns the raw JSON value of [prompt].
     *
     * Unlike [prompt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("prompt") @ExcludeMissing fun _prompt(): JsonField<String> = prompt

    /**
     * Returns the raw JSON value of [removeDisfluencies].
     *
     * Unlike [removeDisfluencies], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("remove_disfluencies")
    @ExcludeMissing
    fun _removeDisfluencies(): JsonField<Boolean> = removeDisfluencies

    /**
     * Returns the raw JSON value of [smartFormat].
     *
     * Unlike [smartFormat], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("smart_format")
    @ExcludeMissing
    fun _smartFormat(): JsonField<Boolean> = smartFormat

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
         * Returns a mutable builder for constructing an instance of [TranscriptionSettingsConfig].
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [TranscriptionSettingsConfig]. */
    class Builder internal constructor() {

        private var context: JsonField<String> = JsonMissing.of()
        private var eagerEotThreshold: JsonField<Double> = JsonMissing.of()
        private var enableEndpointDetection: JsonField<Boolean> = JsonMissing.of()
        private var endOfTurnConfidenceThreshold: JsonField<Double> = JsonMissing.of()
        private var eotThreshold: JsonField<Double> = JsonMissing.of()
        private var eotTimeoutMs: JsonField<Long> = JsonMissing.of()
        private var interimResults: JsonField<Boolean> = JsonMissing.of()
        private var keyterm: JsonField<String> = JsonMissing.of()
        private var languageHints: JsonField<MutableList<String>>? = null
        private var maxEndpointDelayMs: JsonField<Long> = JsonMissing.of()
        private var maxTurnSilence: JsonField<Long> = JsonMissing.of()
        private var minTurnSilence: JsonField<Long> = JsonMissing.of()
        private var numerals: JsonField<Boolean> = JsonMissing.of()
        private var prompt: JsonField<String> = JsonMissing.of()
        private var removeDisfluencies: JsonField<Boolean> = JsonMissing.of()
        private var smartFormat: JsonField<Boolean> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(transcriptionSettingsConfig: TranscriptionSettingsConfig) = apply {
            context = transcriptionSettingsConfig.context
            eagerEotThreshold = transcriptionSettingsConfig.eagerEotThreshold
            enableEndpointDetection = transcriptionSettingsConfig.enableEndpointDetection
            endOfTurnConfidenceThreshold = transcriptionSettingsConfig.endOfTurnConfidenceThreshold
            eotThreshold = transcriptionSettingsConfig.eotThreshold
            eotTimeoutMs = transcriptionSettingsConfig.eotTimeoutMs
            interimResults = transcriptionSettingsConfig.interimResults
            keyterm = transcriptionSettingsConfig.keyterm
            languageHints = transcriptionSettingsConfig.languageHints.map { it.toMutableList() }
            maxEndpointDelayMs = transcriptionSettingsConfig.maxEndpointDelayMs
            maxTurnSilence = transcriptionSettingsConfig.maxTurnSilence
            minTurnSilence = transcriptionSettingsConfig.minTurnSilence
            numerals = transcriptionSettingsConfig.numerals
            prompt = transcriptionSettingsConfig.prompt
            removeDisfluencies = transcriptionSettingsConfig.removeDisfluencies
            smartFormat = transcriptionSettingsConfig.smartFormat
            additionalProperties = transcriptionSettingsConfig.additionalProperties.toMutableMap()
        }

        /**
         * Available only for soniox/stt-rt-v4, soniox/stt-rt-v5, and soniox/stt-rt-v6. A
         * comma-separated list of terms to boost for recognition during transcription, for staff
         * names, building names, or other domain-specific vocabulary. This field may be templated
         * with
         * [dynamic variables](https://developers.telnyx.com/docs/inference/ai-assistants/dynamic-variables)
         * using mustache syntax (e.g. `Telnyx,{{customer_name}},VoIP`). Variables are resolved at
         * call time before the value is sent to Soniox.
         */
        fun context(context: String) = context(JsonField.of(context))

        /**
         * Sets [Builder.context] to an arbitrary JSON value.
         *
         * You should usually call [Builder.context] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun context(context: JsonField<String>) = apply { this.context = context }

        /**
         * Available only for deepgram/flux. Confidence threshold for eager end of turn detection.
         * Must be lower than or equal to eot_threshold. Setting this equal to eot_threshold
         * effectively disables eager end of turn.
         */
        fun eagerEotThreshold(eagerEotThreshold: Double) =
            eagerEotThreshold(JsonField.of(eagerEotThreshold))

        /**
         * Sets [Builder.eagerEotThreshold] to an arbitrary JSON value.
         *
         * You should usually call [Builder.eagerEotThreshold] with a well-typed [Double] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun eagerEotThreshold(eagerEotThreshold: JsonField<Double>) = apply {
            this.eagerEotThreshold = eagerEotThreshold
        }

        /**
         * Available only for soniox/stt-rt-v4, soniox/stt-rt-v5, and soniox/stt-rt-v6. When true,
         * Soniox emits end-of-utterance events at the cadence configured by
         * `max_endpoint_delay_ms`.
         */
        fun enableEndpointDetection(enableEndpointDetection: Boolean) =
            enableEndpointDetection(JsonField.of(enableEndpointDetection))

        /**
         * Sets [Builder.enableEndpointDetection] to an arbitrary JSON value.
         *
         * You should usually call [Builder.enableEndpointDetection] with a well-typed [Boolean]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun enableEndpointDetection(enableEndpointDetection: JsonField<Boolean>) = apply {
            this.enableEndpointDetection = enableEndpointDetection
        }

        /**
         * Deprecated and ignored. Accepted for backwards compatibility. AssemblyAI turn detection
         * is configured with min_turn_silence and max_turn_silence.
         */
        @Deprecated(
            "Ignored. Configure AssemblyAI turn detection with min_turn_silence and max_turn_silence instead."
        )
        fun endOfTurnConfidenceThreshold(endOfTurnConfidenceThreshold: Double) =
            endOfTurnConfidenceThreshold(JsonField.of(endOfTurnConfidenceThreshold))

        /**
         * Sets [Builder.endOfTurnConfidenceThreshold] to an arbitrary JSON value.
         *
         * You should usually call [Builder.endOfTurnConfidenceThreshold] with a well-typed [Double]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        @Deprecated(
            "Ignored. Configure AssemblyAI turn detection with min_turn_silence and max_turn_silence instead."
        )
        fun endOfTurnConfidenceThreshold(endOfTurnConfidenceThreshold: JsonField<Double>) = apply {
            this.endOfTurnConfidenceThreshold = endOfTurnConfidenceThreshold
        }

        /**
         * Available only for deepgram/flux. Confidence required to trigger an end of turn. Higher
         * values = more reliable turn detection but slightly increased latency.
         */
        fun eotThreshold(eotThreshold: Double) = eotThreshold(JsonField.of(eotThreshold))

        /**
         * Sets [Builder.eotThreshold] to an arbitrary JSON value.
         *
         * You should usually call [Builder.eotThreshold] with a well-typed [Double] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun eotThreshold(eotThreshold: JsonField<Double>) = apply {
            this.eotThreshold = eotThreshold
        }

        /**
         * Available only for deepgram/flux. Maximum milliseconds of silence before forcing an end
         * of turn, regardless of confidence. Telnyx passes this value to Deepgram Flux, which
         * applies it only after it has detected the start of a turn: it caps the silence that
         * follows speech inside that turn. It does not bound silence when no turn was detected, for
         * example when the caller has not spoken.
         */
        fun eotTimeoutMs(eotTimeoutMs: Long) = eotTimeoutMs(JsonField.of(eotTimeoutMs))

        /**
         * Sets [Builder.eotTimeoutMs] to an arbitrary JSON value.
         *
         * You should usually call [Builder.eotTimeoutMs] with a well-typed [Long] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun eotTimeoutMs(eotTimeoutMs: JsonField<Long>) = apply { this.eotTimeoutMs = eotTimeoutMs }

        /**
         * Available only for soniox/stt-rt-v4, soniox/stt-rt-v5, and soniox/stt-rt-v6. When true,
         * Soniox streams interim (non-final) results in addition to finalized transcripts.
         */
        fun interimResults(interimResults: Boolean) = interimResults(JsonField.of(interimResults))

        /**
         * Sets [Builder.interimResults] to an arbitrary JSON value.
         *
         * You should usually call [Builder.interimResults] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun interimResults(interimResults: JsonField<Boolean>) = apply {
            this.interimResults = interimResults
        }

        /**
         * A comma-separated list of key terms to boost for recognition during transcription, used
         * by Deepgram, Reson8, Speechmatics Linden 1, AssemblyAI and Fish Audio
         * fish/transcribe-stream-2 models. Helps improve accuracy for domain-specific terminology,
         * proper nouns, or uncommon words. At most 1000 characters in total. For
         * assemblyai/stt-3-7-realtime-agent (and its legacy aliases assemblyai/universal-3-6-pro,
         * assemblyai/universal-3-5-pro, and assemblyai/universal-streaming), also at most 100 terms
         * of up to 50 characters each. For fish/transcribe-stream-2, the first 100 distinct terms
         * are used, each shortened to 32 characters. This field may be templated with
         * [dynamic variables](https://developers.telnyx.com/docs/inference/ai-assistants/dynamic-variables)
         * using mustache syntax (e.g. `Telnyx,{{customer_name}},VoIP`). Variables are resolved at
         * call time before the value is sent to the speech-to-text engine.
         */
        fun keyterm(keyterm: String) = keyterm(JsonField.of(keyterm))

        /**
         * Sets [Builder.keyterm] to an arbitrary JSON value.
         *
         * You should usually call [Builder.keyterm] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun keyterm(keyterm: JsonField<String>) = apply { this.keyterm = keyterm }

        /**
         * Available only for soniox/stt-rt-v4, soniox/stt-rt-v5, and soniox/stt-rt-v6. A list of
         * ISO 639-1 language codes (e.g. `["nl", "fr"]`) to pin recognition to multiple languages
         * at once, overriding the single hint derived from `language`.
         */
        fun languageHints(languageHints: List<String>) = languageHints(JsonField.of(languageHints))

        /**
         * Sets [Builder.languageHints] to an arbitrary JSON value.
         *
         * You should usually call [Builder.languageHints] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun languageHints(languageHints: JsonField<List<String>>) = apply {
            this.languageHints = languageHints.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [languageHints].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addLanguageHint(languageHint: String) = apply {
            languageHints =
                (languageHints ?: JsonField.of(mutableListOf())).also {
                    checkKnown("languageHints", it).add(languageHint)
                }
        }

        /**
         * Available only for soniox/stt-rt-v4, soniox/stt-rt-v5, and soniox/stt-rt-v6. Maximum
         * silence (in milliseconds) before Soniox emits an end-of-utterance event. Only honored
         * when `enable_endpoint_detection` is true.
         */
        fun maxEndpointDelayMs(maxEndpointDelayMs: Long) =
            maxEndpointDelayMs(JsonField.of(maxEndpointDelayMs))

        /**
         * Sets [Builder.maxEndpointDelayMs] to an arbitrary JSON value.
         *
         * You should usually call [Builder.maxEndpointDelayMs] with a well-typed [Long] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun maxEndpointDelayMs(maxEndpointDelayMs: JsonField<Long>) = apply {
            this.maxEndpointDelayMs = maxEndpointDelayMs
        }

        /**
         * Available only for assemblyai/stt-3-7-realtime-agent (and its legacy aliases
         * assemblyai/universal-3-6-pro, assemblyai/universal-3-5-pro, and
         * assemblyai/universal-streaming). Maximum duration of silence in milliseconds before
         * forcing an end of turn.
         */
        fun maxTurnSilence(maxTurnSilence: Long) = maxTurnSilence(JsonField.of(maxTurnSilence))

        /**
         * Sets [Builder.maxTurnSilence] to an arbitrary JSON value.
         *
         * You should usually call [Builder.maxTurnSilence] with a well-typed [Long] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun maxTurnSilence(maxTurnSilence: JsonField<Long>) = apply {
            this.maxTurnSilence = maxTurnSilence
        }

        /**
         * Available only for assemblyai/stt-3-7-realtime-agent (and its legacy aliases
         * assemblyai/universal-3-6-pro, assemblyai/universal-3-5-pro, and
         * assemblyai/universal-streaming). Minimum duration of silence in milliseconds before a
         * turn can end. Must be less than or equal to max_turn_silence.
         */
        fun minTurnSilence(minTurnSilence: Long) = minTurnSilence(JsonField.of(minTurnSilence))

        /**
         * Sets [Builder.minTurnSilence] to an arbitrary JSON value.
         *
         * You should usually call [Builder.minTurnSilence] with a well-typed [Long] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun minTurnSilence(minTurnSilence: JsonField<Long>) = apply {
            this.minTurnSilence = minTurnSilence
        }

        fun numerals(numerals: Boolean) = numerals(JsonField.of(numerals))

        /**
         * Sets [Builder.numerals] to an arbitrary JSON value.
         *
         * You should usually call [Builder.numerals] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun numerals(numerals: JsonField<Boolean>) = apply { this.numerals = numerals }

        /**
         * Available only for assemblyai/stt-3-7-realtime-agent (and its legacy aliases
         * assemblyai/universal-3-6-pro, assemblyai/universal-3-5-pro, and
         * assemblyai/universal-streaming). Context about the conversation (domain, names, terms) to
         * improve transcription; describe the content, do not give instructions. Leave empty unless
         * needed. At most 1750 characters.
         */
        fun prompt(prompt: String) = prompt(JsonField.of(prompt))

        /**
         * Sets [Builder.prompt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.prompt] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun prompt(prompt: JsonField<String>) = apply { this.prompt = prompt }

        /**
         * Available only for speechmatics/linden-1. When true, filler words such as "um" and "uh"
         * are removed from the transcript. Disfluency removal is supported only for `ar`, `cmn`,
         * `da`, `de`, `el`, `en`, `es`, `fr`, `he`, `hi`, `hu`, `it`, `ja`, `nl`, `pl`, `pt`, and
         * `ru`, determined by the base language (so `en-US`, `en-GB`, `en-AU`, `cmn-Hans`, and
         * `cmn-Hant` are supported); for other languages, filler words remain in the transcript.
         */
        fun removeDisfluencies(removeDisfluencies: Boolean) =
            removeDisfluencies(JsonField.of(removeDisfluencies))

        /**
         * Sets [Builder.removeDisfluencies] to an arbitrary JSON value.
         *
         * You should usually call [Builder.removeDisfluencies] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun removeDisfluencies(removeDisfluencies: JsonField<Boolean>) = apply {
            this.removeDisfluencies = removeDisfluencies
        }

        fun smartFormat(smartFormat: Boolean) = smartFormat(JsonField.of(smartFormat))

        /**
         * Sets [Builder.smartFormat] to an arbitrary JSON value.
         *
         * You should usually call [Builder.smartFormat] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun smartFormat(smartFormat: JsonField<Boolean>) = apply { this.smartFormat = smartFormat }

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
         * Returns an immutable instance of [TranscriptionSettingsConfig].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): TranscriptionSettingsConfig =
            TranscriptionSettingsConfig(
                context,
                eagerEotThreshold,
                enableEndpointDetection,
                endOfTurnConfidenceThreshold,
                eotThreshold,
                eotTimeoutMs,
                interimResults,
                keyterm,
                (languageHints ?: JsonMissing.of()).map { it.toImmutable() },
                maxEndpointDelayMs,
                maxTurnSilence,
                minTurnSilence,
                numerals,
                prompt,
                removeDisfluencies,
                smartFormat,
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
    fun validate(): TranscriptionSettingsConfig = apply {
        if (validated) {
            return@apply
        }

        context()
        eagerEotThreshold()
        enableEndpointDetection()
        endOfTurnConfidenceThreshold()
        eotThreshold()
        eotTimeoutMs()
        interimResults()
        keyterm()
        languageHints()
        maxEndpointDelayMs()
        maxTurnSilence()
        minTurnSilence()
        numerals()
        prompt()
        removeDisfluencies()
        smartFormat()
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
        (if (context.asKnown().isPresent) 1 else 0) +
            (if (eagerEotThreshold.asKnown().isPresent) 1 else 0) +
            (if (enableEndpointDetection.asKnown().isPresent) 1 else 0) +
            (if (endOfTurnConfidenceThreshold.asKnown().isPresent) 1 else 0) +
            (if (eotThreshold.asKnown().isPresent) 1 else 0) +
            (if (eotTimeoutMs.asKnown().isPresent) 1 else 0) +
            (if (interimResults.asKnown().isPresent) 1 else 0) +
            (if (keyterm.asKnown().isPresent) 1 else 0) +
            (languageHints.asKnown().getOrNull()?.size ?: 0) +
            (if (maxEndpointDelayMs.asKnown().isPresent) 1 else 0) +
            (if (maxTurnSilence.asKnown().isPresent) 1 else 0) +
            (if (minTurnSilence.asKnown().isPresent) 1 else 0) +
            (if (numerals.asKnown().isPresent) 1 else 0) +
            (if (prompt.asKnown().isPresent) 1 else 0) +
            (if (removeDisfluencies.asKnown().isPresent) 1 else 0) +
            (if (smartFormat.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is TranscriptionSettingsConfig &&
            context == other.context &&
            eagerEotThreshold == other.eagerEotThreshold &&
            enableEndpointDetection == other.enableEndpointDetection &&
            endOfTurnConfidenceThreshold == other.endOfTurnConfidenceThreshold &&
            eotThreshold == other.eotThreshold &&
            eotTimeoutMs == other.eotTimeoutMs &&
            interimResults == other.interimResults &&
            keyterm == other.keyterm &&
            languageHints == other.languageHints &&
            maxEndpointDelayMs == other.maxEndpointDelayMs &&
            maxTurnSilence == other.maxTurnSilence &&
            minTurnSilence == other.minTurnSilence &&
            numerals == other.numerals &&
            prompt == other.prompt &&
            removeDisfluencies == other.removeDisfluencies &&
            smartFormat == other.smartFormat &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            context,
            eagerEotThreshold,
            enableEndpointDetection,
            endOfTurnConfidenceThreshold,
            eotThreshold,
            eotTimeoutMs,
            interimResults,
            keyterm,
            languageHints,
            maxEndpointDelayMs,
            maxTurnSilence,
            minTurnSilence,
            numerals,
            prompt,
            removeDisfluencies,
            smartFormat,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "TranscriptionSettingsConfig{context=$context, eagerEotThreshold=$eagerEotThreshold, enableEndpointDetection=$enableEndpointDetection, endOfTurnConfidenceThreshold=$endOfTurnConfidenceThreshold, eotThreshold=$eotThreshold, eotTimeoutMs=$eotTimeoutMs, interimResults=$interimResults, keyterm=$keyterm, languageHints=$languageHints, maxEndpointDelayMs=$maxEndpointDelayMs, maxTurnSilence=$maxTurnSilence, minTurnSilence=$minTurnSilence, numerals=$numerals, prompt=$prompt, removeDisfluencies=$removeDisfluencies, smartFormat=$smartFormat, additionalProperties=$additionalProperties}"
}
