// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.assistants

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
import com.telnyx.sdk.core.allMaxBy
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.core.getOrThrow
import com.telnyx.sdk.errors.TelnyxInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class InferenceEmbeddingVoiceSettings
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val voice: JsonField<String>,
    private val apiKeyRef: JsonField<String>,
    private val backgroundAudio: JsonField<BackgroundAudio>,
    private val expressiveMode: JsonField<Boolean>,
    private val language: JsonField<String>,
    private val languageBoost: JsonField<LanguageBoost>,
    private val similarityBoost: JsonField<Double>,
    private val speed: JsonField<Double>,
    private val style: JsonField<Double>,
    private val temperature: JsonField<Double>,
    private val toolCallAudio: JsonField<ToolCallAudio>,
    private val useSpeakerBoost: JsonField<Boolean>,
    private val voiceSpeed: JsonField<Double>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("voice") @ExcludeMissing voice: JsonField<String> = JsonMissing.of(),
        @JsonProperty("api_key_ref")
        @ExcludeMissing
        apiKeyRef: JsonField<String> = JsonMissing.of(),
        @JsonProperty("background_audio")
        @ExcludeMissing
        backgroundAudio: JsonField<BackgroundAudio> = JsonMissing.of(),
        @JsonProperty("expressive_mode")
        @ExcludeMissing
        expressiveMode: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("language") @ExcludeMissing language: JsonField<String> = JsonMissing.of(),
        @JsonProperty("language_boost")
        @ExcludeMissing
        languageBoost: JsonField<LanguageBoost> = JsonMissing.of(),
        @JsonProperty("similarity_boost")
        @ExcludeMissing
        similarityBoost: JsonField<Double> = JsonMissing.of(),
        @JsonProperty("speed") @ExcludeMissing speed: JsonField<Double> = JsonMissing.of(),
        @JsonProperty("style") @ExcludeMissing style: JsonField<Double> = JsonMissing.of(),
        @JsonProperty("temperature")
        @ExcludeMissing
        temperature: JsonField<Double> = JsonMissing.of(),
        @JsonProperty("tool_call_audio")
        @ExcludeMissing
        toolCallAudio: JsonField<ToolCallAudio> = JsonMissing.of(),
        @JsonProperty("use_speaker_boost")
        @ExcludeMissing
        useSpeakerBoost: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("voice_speed")
        @ExcludeMissing
        voiceSpeed: JsonField<Double> = JsonMissing.of(),
    ) : this(
        voice,
        apiKeyRef,
        backgroundAudio,
        expressiveMode,
        language,
        languageBoost,
        similarityBoost,
        speed,
        style,
        temperature,
        toolCallAudio,
        useSpeakerBoost,
        voiceSpeed,
        mutableMapOf(),
    )

    /**
     * The voice to be used by the voice assistant. Check the full list of
     * [available voices](https://developers.telnyx.com/docs/tts-stt/tts-available-voices) via our
     * voices API. To use ElevenLabs, you must reference your ElevenLabs API key as an integration
     * secret under the `api_key_ref` field. See
     * [integration secrets documentation](https://developers.telnyx.com/api-reference/integration-secrets/create-a-secret)
     * for details. For Telnyx voices, use `Telnyx.<model_id>.<voice_id>` (e.g.
     * Telnyx.KokoroTTS.af_heart). For Soniox voices, use `Soniox.tts-rt-v2.<voice_id>` (e.g.
     * Soniox.tts-rt-v2.Emma); every Soniox voice speaks all supported languages. The voice portion
     * of the identifier supports
     * [dynamic variables](https://developers.telnyx.com/docs/inference/ai-assistants/dynamic-variables)
     * using mustache syntax (e.g. `Telnyx.Ultra.{{voice_id}}`). The variable is resolved at call
     * time from your dynamic variables webhook, allowing you to select the voice dynamically per
     * call.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun voice(): String = voice.getRequired("voice")

    /**
     * The `identifier` for an integration secret
     * [/v2/integration_secrets](https://developers.telnyx.com/api-reference/integration-secrets/create-a-secret)
     * that refers to your ElevenLabs API key. Warning: Free plans are unlikely to work with this
     * integration.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun apiKeyRef(): Optional<String> = apiKeyRef.getOptional("api_key_ref")

    /**
     * Optional background audio to play on the call. Use a predefined media bed, or supply a looped
     * MP3 URL. If a media URL is chosen in the portal, customers can preview it before saving.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun backgroundAudio(): Optional<BackgroundAudio> =
        backgroundAudio.getOptional("background_audio")

    /**
     * Enables emotionally expressive speech using SSML emotion tags. When enabled, the assistant
     * uses audio tags like angry, excited, content, and sad to add emotional nuance. Only supported
     * for Telnyx Ultra voices.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun expressiveMode(): Optional<Boolean> = expressiveMode.getOptional("expressive_mode")

    /**
     * Two-letter ISO 639-1 code of the language the voice speaks, for example `es`. Only applicable
     * to Soniox voices, which speak every language of their model. When unset, the voice speaks
     * English.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun language(): Optional<String> = language.getOptional("language")

    /**
     * Enhances recognition for specific languages and dialects during MiniMax TTS synthesis.
     * Default is null (no boost). Set to 'auto' for automatic language detection. Only applicable
     * when using MiniMax voices.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun languageBoost(): Optional<LanguageBoost> = languageBoost.getOptional("language_boost")

    /**
     * Determines how closely the AI should adhere to the original voice when attempting to
     * replicate it. Only applicable when using ElevenLabs.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun similarityBoost(): Optional<Double> = similarityBoost.getOptional("similarity_boost")

    /**
     * Adjusts speech velocity. 1.0 is default speed; values less than 1.0 slow speech; values
     * greater than 1.0 accelerate it. Only applicable when using ElevenLabs.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun speed(): Optional<Double> = speed.getOptional("speed")

    /**
     * Determines the style exaggeration of the voice. Amplifies speaker style but consumes
     * additional resources when set above 0. Only applicable when using ElevenLabs.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun style(): Optional<Double> = style.getOptional("style")

    /**
     * Determines how stable the voice is and the randomness between each generation. Lower values
     * create a broader emotional range; higher values produce more consistent, monotonous output.
     * Only applicable when using ElevenLabs.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun temperature(): Optional<Double> = temperature.getOptional("temperature")

    /**
     * Optional sound played to the caller while the assistant runs a tool (for example a webhook or
     * MCP tool). It replaces the background audio until the tool responds, then the background
     * audio resumes. Defaults to null, which plays no sound; send `null` on update to clear it. Not
     * played in conference calls.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun toolCallAudio(): Optional<ToolCallAudio> = toolCallAudio.getOptional("tool_call_audio")

    /**
     * Amplifies similarity to the original speaker voice. Increases computational load and latency
     * slightly. Only applicable when using ElevenLabs.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun useSpeakerBoost(): Optional<Boolean> = useSpeakerBoost.getOptional("use_speaker_boost")

    /**
     * The speed of the voice in the range [0.6, 1.5]. 1.0 is the default speed. Larger numbers make
     * the voice faster, smaller numbers make it slower. Applies to Telnyx `Ultra` voices; values
     * outside this range are rejected by the synthesis engine. Soniox voices support a speed range
     * of 0.7 to 1.3.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun voiceSpeed(): Optional<Double> = voiceSpeed.getOptional("voice_speed")

    /**
     * Returns the raw JSON value of [voice].
     *
     * Unlike [voice], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("voice") @ExcludeMissing fun _voice(): JsonField<String> = voice

    /**
     * Returns the raw JSON value of [apiKeyRef].
     *
     * Unlike [apiKeyRef], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("api_key_ref") @ExcludeMissing fun _apiKeyRef(): JsonField<String> = apiKeyRef

    /**
     * Returns the raw JSON value of [backgroundAudio].
     *
     * Unlike [backgroundAudio], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("background_audio")
    @ExcludeMissing
    fun _backgroundAudio(): JsonField<BackgroundAudio> = backgroundAudio

    /**
     * Returns the raw JSON value of [expressiveMode].
     *
     * Unlike [expressiveMode], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("expressive_mode")
    @ExcludeMissing
    fun _expressiveMode(): JsonField<Boolean> = expressiveMode

    /**
     * Returns the raw JSON value of [language].
     *
     * Unlike [language], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("language") @ExcludeMissing fun _language(): JsonField<String> = language

    /**
     * Returns the raw JSON value of [languageBoost].
     *
     * Unlike [languageBoost], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("language_boost")
    @ExcludeMissing
    fun _languageBoost(): JsonField<LanguageBoost> = languageBoost

    /**
     * Returns the raw JSON value of [similarityBoost].
     *
     * Unlike [similarityBoost], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("similarity_boost")
    @ExcludeMissing
    fun _similarityBoost(): JsonField<Double> = similarityBoost

    /**
     * Returns the raw JSON value of [speed].
     *
     * Unlike [speed], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("speed") @ExcludeMissing fun _speed(): JsonField<Double> = speed

    /**
     * Returns the raw JSON value of [style].
     *
     * Unlike [style], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("style") @ExcludeMissing fun _style(): JsonField<Double> = style

    /**
     * Returns the raw JSON value of [temperature].
     *
     * Unlike [temperature], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("temperature") @ExcludeMissing fun _temperature(): JsonField<Double> = temperature

    /**
     * Returns the raw JSON value of [toolCallAudio].
     *
     * Unlike [toolCallAudio], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("tool_call_audio")
    @ExcludeMissing
    fun _toolCallAudio(): JsonField<ToolCallAudio> = toolCallAudio

    /**
     * Returns the raw JSON value of [useSpeakerBoost].
     *
     * Unlike [useSpeakerBoost], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("use_speaker_boost")
    @ExcludeMissing
    fun _useSpeakerBoost(): JsonField<Boolean> = useSpeakerBoost

    /**
     * Returns the raw JSON value of [voiceSpeed].
     *
     * Unlike [voiceSpeed], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("voice_speed") @ExcludeMissing fun _voiceSpeed(): JsonField<Double> = voiceSpeed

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
         * [InferenceEmbeddingVoiceSettings].
         *
         * The following fields are required:
         * ```java
         * .voice()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [InferenceEmbeddingVoiceSettings]. */
    class Builder internal constructor() {

        private var voice: JsonField<String>? = null
        private var apiKeyRef: JsonField<String> = JsonMissing.of()
        private var backgroundAudio: JsonField<BackgroundAudio> = JsonMissing.of()
        private var expressiveMode: JsonField<Boolean> = JsonMissing.of()
        private var language: JsonField<String> = JsonMissing.of()
        private var languageBoost: JsonField<LanguageBoost> = JsonMissing.of()
        private var similarityBoost: JsonField<Double> = JsonMissing.of()
        private var speed: JsonField<Double> = JsonMissing.of()
        private var style: JsonField<Double> = JsonMissing.of()
        private var temperature: JsonField<Double> = JsonMissing.of()
        private var toolCallAudio: JsonField<ToolCallAudio> = JsonMissing.of()
        private var useSpeakerBoost: JsonField<Boolean> = JsonMissing.of()
        private var voiceSpeed: JsonField<Double> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(inferenceEmbeddingVoiceSettings: InferenceEmbeddingVoiceSettings) =
            apply {
                voice = inferenceEmbeddingVoiceSettings.voice
                apiKeyRef = inferenceEmbeddingVoiceSettings.apiKeyRef
                backgroundAudio = inferenceEmbeddingVoiceSettings.backgroundAudio
                expressiveMode = inferenceEmbeddingVoiceSettings.expressiveMode
                language = inferenceEmbeddingVoiceSettings.language
                languageBoost = inferenceEmbeddingVoiceSettings.languageBoost
                similarityBoost = inferenceEmbeddingVoiceSettings.similarityBoost
                speed = inferenceEmbeddingVoiceSettings.speed
                style = inferenceEmbeddingVoiceSettings.style
                temperature = inferenceEmbeddingVoiceSettings.temperature
                toolCallAudio = inferenceEmbeddingVoiceSettings.toolCallAudio
                useSpeakerBoost = inferenceEmbeddingVoiceSettings.useSpeakerBoost
                voiceSpeed = inferenceEmbeddingVoiceSettings.voiceSpeed
                additionalProperties =
                    inferenceEmbeddingVoiceSettings.additionalProperties.toMutableMap()
            }

        /**
         * The voice to be used by the voice assistant. Check the full list of
         * [available voices](https://developers.telnyx.com/docs/tts-stt/tts-available-voices) via
         * our voices API. To use ElevenLabs, you must reference your ElevenLabs API key as an
         * integration secret under the `api_key_ref` field. See
         * [integration secrets documentation](https://developers.telnyx.com/api-reference/integration-secrets/create-a-secret)
         * for details. For Telnyx voices, use `Telnyx.<model_id>.<voice_id>` (e.g.
         * Telnyx.KokoroTTS.af_heart). For Soniox voices, use `Soniox.tts-rt-v2.<voice_id>` (e.g.
         * Soniox.tts-rt-v2.Emma); every Soniox voice speaks all supported languages. The voice
         * portion of the identifier supports
         * [dynamic variables](https://developers.telnyx.com/docs/inference/ai-assistants/dynamic-variables)
         * using mustache syntax (e.g. `Telnyx.Ultra.{{voice_id}}`). The variable is resolved at
         * call time from your dynamic variables webhook, allowing you to select the voice
         * dynamically per call.
         */
        fun voice(voice: String) = voice(JsonField.of(voice))

        /**
         * Sets [Builder.voice] to an arbitrary JSON value.
         *
         * You should usually call [Builder.voice] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun voice(voice: JsonField<String>) = apply { this.voice = voice }

        /**
         * The `identifier` for an integration secret
         * [/v2/integration_secrets](https://developers.telnyx.com/api-reference/integration-secrets/create-a-secret)
         * that refers to your ElevenLabs API key. Warning: Free plans are unlikely to work with
         * this integration.
         */
        fun apiKeyRef(apiKeyRef: String) = apiKeyRef(JsonField.of(apiKeyRef))

        /**
         * Sets [Builder.apiKeyRef] to an arbitrary JSON value.
         *
         * You should usually call [Builder.apiKeyRef] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun apiKeyRef(apiKeyRef: JsonField<String>) = apply { this.apiKeyRef = apiKeyRef }

        /**
         * Optional background audio to play on the call. Use a predefined media bed, or supply a
         * looped MP3 URL. If a media URL is chosen in the portal, customers can preview it before
         * saving.
         */
        fun backgroundAudio(backgroundAudio: BackgroundAudio) =
            backgroundAudio(JsonField.of(backgroundAudio))

        /**
         * Sets [Builder.backgroundAudio] to an arbitrary JSON value.
         *
         * You should usually call [Builder.backgroundAudio] with a well-typed [BackgroundAudio]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun backgroundAudio(backgroundAudio: JsonField<BackgroundAudio>) = apply {
            this.backgroundAudio = backgroundAudio
        }

        /**
         * Alias for calling [backgroundAudio] with `BackgroundAudio.ofUnionMember0(unionMember0)`.
         */
        fun backgroundAudio(unionMember0: BackgroundAudio.UnionMember0) =
            backgroundAudio(BackgroundAudio.ofUnionMember0(unionMember0))

        /**
         * Alias for calling [backgroundAudio] with `BackgroundAudio.ofUnionMember1(unionMember1)`.
         */
        fun backgroundAudio(unionMember1: BackgroundAudio.UnionMember1) =
            backgroundAudio(BackgroundAudio.ofUnionMember1(unionMember1))

        /**
         * Alias for calling [backgroundAudio] with `BackgroundAudio.ofUnionMember2(unionMember2)`.
         */
        fun backgroundAudio(unionMember2: BackgroundAudio.UnionMember2) =
            backgroundAudio(BackgroundAudio.ofUnionMember2(unionMember2))

        /**
         * Enables emotionally expressive speech using SSML emotion tags. When enabled, the
         * assistant uses audio tags like angry, excited, content, and sad to add emotional nuance.
         * Only supported for Telnyx Ultra voices.
         */
        fun expressiveMode(expressiveMode: Boolean) = expressiveMode(JsonField.of(expressiveMode))

        /**
         * Sets [Builder.expressiveMode] to an arbitrary JSON value.
         *
         * You should usually call [Builder.expressiveMode] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun expressiveMode(expressiveMode: JsonField<Boolean>) = apply {
            this.expressiveMode = expressiveMode
        }

        /**
         * Two-letter ISO 639-1 code of the language the voice speaks, for example `es`. Only
         * applicable to Soniox voices, which speak every language of their model. When unset, the
         * voice speaks English.
         */
        fun language(language: String?) = language(JsonField.ofNullable(language))

        /** Alias for calling [Builder.language] with `language.orElse(null)`. */
        fun language(language: Optional<String>) = language(language.getOrNull())

        /**
         * Sets [Builder.language] to an arbitrary JSON value.
         *
         * You should usually call [Builder.language] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun language(language: JsonField<String>) = apply { this.language = language }

        /**
         * Enhances recognition for specific languages and dialects during MiniMax TTS synthesis.
         * Default is null (no boost). Set to 'auto' for automatic language detection. Only
         * applicable when using MiniMax voices.
         */
        fun languageBoost(languageBoost: LanguageBoost?) =
            languageBoost(JsonField.ofNullable(languageBoost))

        /** Alias for calling [Builder.languageBoost] with `languageBoost.orElse(null)`. */
        fun languageBoost(languageBoost: Optional<LanguageBoost>) =
            languageBoost(languageBoost.getOrNull())

        /**
         * Sets [Builder.languageBoost] to an arbitrary JSON value.
         *
         * You should usually call [Builder.languageBoost] with a well-typed [LanguageBoost] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun languageBoost(languageBoost: JsonField<LanguageBoost>) = apply {
            this.languageBoost = languageBoost
        }

        /**
         * Determines how closely the AI should adhere to the original voice when attempting to
         * replicate it. Only applicable when using ElevenLabs.
         */
        fun similarityBoost(similarityBoost: Double) =
            similarityBoost(JsonField.of(similarityBoost))

        /**
         * Sets [Builder.similarityBoost] to an arbitrary JSON value.
         *
         * You should usually call [Builder.similarityBoost] with a well-typed [Double] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun similarityBoost(similarityBoost: JsonField<Double>) = apply {
            this.similarityBoost = similarityBoost
        }

        /**
         * Adjusts speech velocity. 1.0 is default speed; values less than 1.0 slow speech; values
         * greater than 1.0 accelerate it. Only applicable when using ElevenLabs.
         */
        fun speed(speed: Double) = speed(JsonField.of(speed))

        /**
         * Sets [Builder.speed] to an arbitrary JSON value.
         *
         * You should usually call [Builder.speed] with a well-typed [Double] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun speed(speed: JsonField<Double>) = apply { this.speed = speed }

        /**
         * Determines the style exaggeration of the voice. Amplifies speaker style but consumes
         * additional resources when set above 0. Only applicable when using ElevenLabs.
         */
        fun style(style: Double) = style(JsonField.of(style))

        /**
         * Sets [Builder.style] to an arbitrary JSON value.
         *
         * You should usually call [Builder.style] with a well-typed [Double] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun style(style: JsonField<Double>) = apply { this.style = style }

        /**
         * Determines how stable the voice is and the randomness between each generation. Lower
         * values create a broader emotional range; higher values produce more consistent,
         * monotonous output. Only applicable when using ElevenLabs.
         */
        fun temperature(temperature: Double) = temperature(JsonField.of(temperature))

        /**
         * Sets [Builder.temperature] to an arbitrary JSON value.
         *
         * You should usually call [Builder.temperature] with a well-typed [Double] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun temperature(temperature: JsonField<Double>) = apply { this.temperature = temperature }

        /**
         * Optional sound played to the caller while the assistant runs a tool (for example a
         * webhook or MCP tool). It replaces the background audio until the tool responds, then the
         * background audio resumes. Defaults to null, which plays no sound; send `null` on update
         * to clear it. Not played in conference calls.
         */
        fun toolCallAudio(toolCallAudio: ToolCallAudio?) =
            toolCallAudio(JsonField.ofNullable(toolCallAudio))

        /** Alias for calling [Builder.toolCallAudio] with `toolCallAudio.orElse(null)`. */
        fun toolCallAudio(toolCallAudio: Optional<ToolCallAudio>) =
            toolCallAudio(toolCallAudio.getOrNull())

        /**
         * Sets [Builder.toolCallAudio] to an arbitrary JSON value.
         *
         * You should usually call [Builder.toolCallAudio] with a well-typed [ToolCallAudio] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun toolCallAudio(toolCallAudio: JsonField<ToolCallAudio>) = apply {
            this.toolCallAudio = toolCallAudio
        }

        /** Alias for calling [toolCallAudio] with `ToolCallAudio.ofUnionMember0(unionMember0)`. */
        fun toolCallAudio(unionMember0: ToolCallAudio.UnionMember0) =
            toolCallAudio(ToolCallAudio.ofUnionMember0(unionMember0))

        /** Alias for calling [toolCallAudio] with `ToolCallAudio.ofUnionMember1(unionMember1)`. */
        fun toolCallAudio(unionMember1: ToolCallAudio.UnionMember1) =
            toolCallAudio(ToolCallAudio.ofUnionMember1(unionMember1))

        /**
         * Amplifies similarity to the original speaker voice. Increases computational load and
         * latency slightly. Only applicable when using ElevenLabs.
         */
        fun useSpeakerBoost(useSpeakerBoost: Boolean) =
            useSpeakerBoost(JsonField.of(useSpeakerBoost))

        /**
         * Sets [Builder.useSpeakerBoost] to an arbitrary JSON value.
         *
         * You should usually call [Builder.useSpeakerBoost] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun useSpeakerBoost(useSpeakerBoost: JsonField<Boolean>) = apply {
            this.useSpeakerBoost = useSpeakerBoost
        }

        /**
         * The speed of the voice in the range [0.6, 1.5]. 1.0 is the default speed. Larger numbers
         * make the voice faster, smaller numbers make it slower. Applies to Telnyx `Ultra` voices;
         * values outside this range are rejected by the synthesis engine. Soniox voices support a
         * speed range of 0.7 to 1.3.
         */
        fun voiceSpeed(voiceSpeed: Double) = voiceSpeed(JsonField.of(voiceSpeed))

        /**
         * Sets [Builder.voiceSpeed] to an arbitrary JSON value.
         *
         * You should usually call [Builder.voiceSpeed] with a well-typed [Double] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun voiceSpeed(voiceSpeed: JsonField<Double>) = apply { this.voiceSpeed = voiceSpeed }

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
         * Returns an immutable instance of [InferenceEmbeddingVoiceSettings].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .voice()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): InferenceEmbeddingVoiceSettings =
            InferenceEmbeddingVoiceSettings(
                checkRequired("voice", voice),
                apiKeyRef,
                backgroundAudio,
                expressiveMode,
                language,
                languageBoost,
                similarityBoost,
                speed,
                style,
                temperature,
                toolCallAudio,
                useSpeakerBoost,
                voiceSpeed,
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
    fun validate(): InferenceEmbeddingVoiceSettings = apply {
        if (validated) {
            return@apply
        }

        voice()
        apiKeyRef()
        backgroundAudio().ifPresent { it.validate() }
        expressiveMode()
        language()
        languageBoost().ifPresent { it.validate() }
        similarityBoost()
        speed()
        style()
        temperature()
        toolCallAudio().ifPresent { it.validate() }
        useSpeakerBoost()
        voiceSpeed()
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
        (if (voice.asKnown().isPresent) 1 else 0) +
            (if (apiKeyRef.asKnown().isPresent) 1 else 0) +
            (backgroundAudio.asKnown().getOrNull()?.validity() ?: 0) +
            (if (expressiveMode.asKnown().isPresent) 1 else 0) +
            (if (language.asKnown().isPresent) 1 else 0) +
            (languageBoost.asKnown().getOrNull()?.validity() ?: 0) +
            (if (similarityBoost.asKnown().isPresent) 1 else 0) +
            (if (speed.asKnown().isPresent) 1 else 0) +
            (if (style.asKnown().isPresent) 1 else 0) +
            (if (temperature.asKnown().isPresent) 1 else 0) +
            (toolCallAudio.asKnown().getOrNull()?.validity() ?: 0) +
            (if (useSpeakerBoost.asKnown().isPresent) 1 else 0) +
            (if (voiceSpeed.asKnown().isPresent) 1 else 0)

    /**
     * Optional background audio to play on the call. Use a predefined media bed, or supply a looped
     * MP3 URL. If a media URL is chosen in the portal, customers can preview it before saving.
     */
    @JsonDeserialize(using = BackgroundAudio.Deserializer::class)
    @JsonSerialize(using = BackgroundAudio.Serializer::class)
    class BackgroundAudio
    private constructor(
        private val unionMember0: UnionMember0? = null,
        private val unionMember1: UnionMember1? = null,
        private val unionMember2: UnionMember2? = null,
        private val _json: JsonValue? = null,
    ) {

        fun unionMember0(): Optional<UnionMember0> = Optional.ofNullable(unionMember0)

        fun unionMember1(): Optional<UnionMember1> = Optional.ofNullable(unionMember1)

        fun unionMember2(): Optional<UnionMember2> = Optional.ofNullable(unionMember2)

        fun isUnionMember0(): Boolean = unionMember0 != null

        fun isUnionMember1(): Boolean = unionMember1 != null

        fun isUnionMember2(): Boolean = unionMember2 != null

        fun asUnionMember0(): UnionMember0 = unionMember0.getOrThrow("unionMember0")

        fun asUnionMember1(): UnionMember1 = unionMember1.getOrThrow("unionMember1")

        fun asUnionMember2(): UnionMember2 = unionMember2.getOrThrow("unionMember2")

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
         * Optional<String> result = backgroundAudio.accept(new BackgroundAudio.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitUnionMember0(UnionMember0 unionMember0) {
         *         return Optional.of(unionMember0.toString());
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
                unionMember0 != null -> visitor.visitUnionMember0(unionMember0)
                unionMember1 != null -> visitor.visitUnionMember1(unionMember1)
                unionMember2 != null -> visitor.visitUnionMember2(unionMember2)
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
        fun validate(): BackgroundAudio = apply {
            if (validated) {
                return@apply
            }

            accept(
                object : Visitor<Unit> {
                    override fun visitUnionMember0(unionMember0: UnionMember0) {
                        unionMember0.validate()
                    }

                    override fun visitUnionMember1(unionMember1: UnionMember1) {
                        unionMember1.validate()
                    }

                    override fun visitUnionMember2(unionMember2: UnionMember2) {
                        unionMember2.validate()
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
                    override fun visitUnionMember0(unionMember0: UnionMember0) =
                        unionMember0.validity()

                    override fun visitUnionMember1(unionMember1: UnionMember1) =
                        unionMember1.validity()

                    override fun visitUnionMember2(unionMember2: UnionMember2) =
                        unionMember2.validity()

                    override fun unknown(json: JsonValue?) = 0
                }
            )

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is BackgroundAudio &&
                unionMember0 == other.unionMember0 &&
                unionMember1 == other.unionMember1 &&
                unionMember2 == other.unionMember2
        }

        override fun hashCode(): Int = Objects.hash(unionMember0, unionMember1, unionMember2)

        override fun toString(): String =
            when {
                unionMember0 != null -> "BackgroundAudio{unionMember0=$unionMember0}"
                unionMember1 != null -> "BackgroundAudio{unionMember1=$unionMember1}"
                unionMember2 != null -> "BackgroundAudio{unionMember2=$unionMember2}"
                _json != null -> "BackgroundAudio{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid BackgroundAudio")
            }

        companion object {

            @JvmStatic
            fun ofUnionMember0(unionMember0: UnionMember0) =
                BackgroundAudio(unionMember0 = unionMember0)

            @JvmStatic
            fun ofUnionMember1(unionMember1: UnionMember1) =
                BackgroundAudio(unionMember1 = unionMember1)

            @JvmStatic
            fun ofUnionMember2(unionMember2: UnionMember2) =
                BackgroundAudio(unionMember2 = unionMember2)
        }

        /**
         * An interface that defines how to map each variant of [BackgroundAudio] to a value of type
         * [T].
         */
        interface Visitor<out T> {

            fun visitUnionMember0(unionMember0: UnionMember0): T

            fun visitUnionMember1(unionMember1: UnionMember1): T

            fun visitUnionMember2(unionMember2: UnionMember2): T

            /**
             * Maps an unknown variant of [BackgroundAudio] to a value of type [T].
             *
             * An instance of [BackgroundAudio] can contain an unknown variant if it was
             * deserialized from data that doesn't match any known variant. For example, if the SDK
             * is on an older version than the API, then the API may respond with new variants that
             * the SDK is unaware of.
             *
             * @throws TelnyxInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw TelnyxInvalidDataException("Unknown BackgroundAudio: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<BackgroundAudio>(BackgroundAudio::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): BackgroundAudio {
                val json = JsonValue.fromJsonNode(node)

                val bestMatches =
                    sequenceOf(
                            tryDeserialize(node, jacksonTypeRef<UnionMember0>())?.let {
                                BackgroundAudio(unionMember0 = it, _json = json)
                            },
                            tryDeserialize(node, jacksonTypeRef<UnionMember1>())?.let {
                                BackgroundAudio(unionMember1 = it, _json = json)
                            },
                            tryDeserialize(node, jacksonTypeRef<UnionMember2>())?.let {
                                BackgroundAudio(unionMember2 = it, _json = json)
                            },
                        )
                        .filterNotNull()
                        .allMaxBy { it.validity() }
                        .toList()
                return when (bestMatches.size) {
                    // This can happen if what we're deserializing is completely incompatible with
                    // all the possible variants (e.g. deserializing from boolean).
                    0 -> BackgroundAudio(_json = json)
                    1 -> bestMatches.single()
                    // If there's more than one match with the highest validity, then use the first
                    // completely valid match, or simply the first match if none are completely
                    // valid.
                    else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                }
            }
        }

        internal class Serializer : BaseSerializer<BackgroundAudio>(BackgroundAudio::class) {

            override fun serialize(
                value: BackgroundAudio,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.unionMember0 != null -> generator.writeObject(value.unionMember0)
                    value.unionMember1 != null -> generator.writeObject(value.unionMember1)
                    value.unionMember2 != null -> generator.writeObject(value.unionMember2)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid BackgroundAudio")
                }
            }
        }

        class UnionMember0
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val type: JsonField<Type>,
            private val value: JsonField<PredefinedMediaValue>,
            private val volume: JsonField<Double>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of(),
                @JsonProperty("value")
                @ExcludeMissing
                value: JsonField<PredefinedMediaValue> = JsonMissing.of(),
                @JsonProperty("volume") @ExcludeMissing volume: JsonField<Double> = JsonMissing.of(),
            ) : this(type, value, volume, mutableMapOf())

            /**
             * Select from predefined media options.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun type(): Type = type.getRequired("type")

            /**
             * The predefined media to use. `silence` disables background audio.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun value(): PredefinedMediaValue = value.getRequired("value")

            /**
             * Volume level for the predefined background audio. Supports values from 0.1 to 1.0 in
             * 0.1 increments.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun volume(): Optional<Double> = volume.getOptional("volume")

            /**
             * Returns the raw JSON value of [type].
             *
             * Unlike [type], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<Type> = type

            /**
             * Returns the raw JSON value of [value].
             *
             * Unlike [value], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("value")
            @ExcludeMissing
            fun _value(): JsonField<PredefinedMediaValue> = value

            /**
             * Returns the raw JSON value of [volume].
             *
             * Unlike [volume], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("volume") @ExcludeMissing fun _volume(): JsonField<Double> = volume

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
                 * Returns a mutable builder for constructing an instance of [UnionMember0].
                 *
                 * The following fields are required:
                 * ```java
                 * .type()
                 * .value()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [UnionMember0]. */
            class Builder internal constructor() {

                private var type: JsonField<Type>? = null
                private var value: JsonField<PredefinedMediaValue>? = null
                private var volume: JsonField<Double> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(unionMember0: UnionMember0) = apply {
                    type = unionMember0.type
                    value = unionMember0.value
                    volume = unionMember0.volume
                    additionalProperties = unionMember0.additionalProperties.toMutableMap()
                }

                /** Select from predefined media options. */
                fun type(type: Type) = type(JsonField.of(type))

                /**
                 * Sets [Builder.type] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.type] with a well-typed [Type] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun type(type: JsonField<Type>) = apply { this.type = type }

                /** The predefined media to use. `silence` disables background audio. */
                fun value(value: PredefinedMediaValue) = value(JsonField.of(value))

                /**
                 * Sets [Builder.value] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.value] with a well-typed [PredefinedMediaValue]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun value(value: JsonField<PredefinedMediaValue>) = apply { this.value = value }

                /**
                 * Volume level for the predefined background audio. Supports values from 0.1 to 1.0
                 * in 0.1 increments.
                 */
                fun volume(volume: Double) = volume(JsonField.of(volume))

                /**
                 * Sets [Builder.volume] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.volume] with a well-typed [Double] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun volume(volume: JsonField<Double>) = apply { this.volume = volume }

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
                 * Returns an immutable instance of [UnionMember0].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .type()
                 * .value()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): UnionMember0 =
                    UnionMember0(
                        checkRequired("type", type),
                        checkRequired("value", value),
                        volume,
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
            fun validate(): UnionMember0 = apply {
                if (validated) {
                    return@apply
                }

                type().validate()
                value().validate()
                volume()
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
                (type.asKnown().getOrNull()?.validity() ?: 0) +
                    (value.asKnown().getOrNull()?.validity() ?: 0) +
                    (if (volume.asKnown().isPresent) 1 else 0)

            /** Select from predefined media options. */
            class Type @JsonCreator private constructor(private val value: JsonField<String>) :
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

                    @JvmField val PREDEFINED_MEDIA = of("predefined_media")

                    @JvmStatic fun of(value: String) = Type(JsonField.of(value))
                }

                /** An enum containing [Type]'s known values. */
                enum class Known {
                    PREDEFINED_MEDIA
                }

                /**
                 * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
                 *
                 * An instance of [Type] can contain an unknown value in a couple of cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    PREDEFINED_MEDIA,
                    /**
                     * An enum member indicating that [Type] was instantiated with an unknown value.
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
                        PREDEFINED_MEDIA -> Value.PREDEFINED_MEDIA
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
                        PREDEFINED_MEDIA -> Known.PREDEFINED_MEDIA
                        else -> throw TelnyxInvalidDataException("Unknown Type: $value")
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

            /** The predefined media to use. `silence` disables background audio. */
            class PredefinedMediaValue
            @JsonCreator
            private constructor(private val value: JsonField<String>) : Enum {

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

                    @JvmField val SILENCE = of("silence")

                    @JvmField val OFFICE = of("office")

                    @JvmStatic fun of(value: String) = PredefinedMediaValue(JsonField.of(value))
                }

                /** An enum containing [PredefinedMediaValue]'s known values. */
                enum class Known {
                    SILENCE,
                    OFFICE,
                }

                /**
                 * An enum containing [PredefinedMediaValue]'s known values, as well as an
                 * [_UNKNOWN] member.
                 *
                 * An instance of [PredefinedMediaValue] can contain an unknown value in a couple of
                 * cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    SILENCE,
                    OFFICE,
                    /**
                     * An enum member indicating that [PredefinedMediaValue] was instantiated with
                     * an unknown value.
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
                        SILENCE -> Value.SILENCE
                        OFFICE -> Value.OFFICE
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
                        SILENCE -> Known.SILENCE
                        OFFICE -> Known.OFFICE
                        else ->
                            throw TelnyxInvalidDataException("Unknown PredefinedMediaValue: $value")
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
                fun validate(): PredefinedMediaValue = apply {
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

                    return other is PredefinedMediaValue && value == other.value
                }

                override fun hashCode() = value.hashCode()

                override fun toString() = value.toString()
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is UnionMember0 &&
                    type == other.type &&
                    value == other.value &&
                    volume == other.volume &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(type, value, volume, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "UnionMember0{type=$type, value=$value, volume=$volume, additionalProperties=$additionalProperties}"
        }

        class UnionMember1
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val type: JsonField<Type>,
            private val value: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of(),
                @JsonProperty("value") @ExcludeMissing value: JsonField<String> = JsonMissing.of(),
            ) : this(type, value, mutableMapOf())

            /**
             * Provide a direct URL to an MP3 file. The audio will loop during the call.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun type(): Type = type.getRequired("type")

            /**
             * HTTPS URL to an MP3 file.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun value(): String = value.getRequired("value")

            /**
             * Returns the raw JSON value of [type].
             *
             * Unlike [type], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<Type> = type

            /**
             * Returns the raw JSON value of [value].
             *
             * Unlike [value], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("value") @ExcludeMissing fun _value(): JsonField<String> = value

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
                 * Returns a mutable builder for constructing an instance of [UnionMember1].
                 *
                 * The following fields are required:
                 * ```java
                 * .type()
                 * .value()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [UnionMember1]. */
            class Builder internal constructor() {

                private var type: JsonField<Type>? = null
                private var value: JsonField<String>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(unionMember1: UnionMember1) = apply {
                    type = unionMember1.type
                    value = unionMember1.value
                    additionalProperties = unionMember1.additionalProperties.toMutableMap()
                }

                /** Provide a direct URL to an MP3 file. The audio will loop during the call. */
                fun type(type: Type) = type(JsonField.of(type))

                /**
                 * Sets [Builder.type] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.type] with a well-typed [Type] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun type(type: JsonField<Type>) = apply { this.type = type }

                /** HTTPS URL to an MP3 file. */
                fun value(value: String) = value(JsonField.of(value))

                /**
                 * Sets [Builder.value] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.value] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun value(value: JsonField<String>) = apply { this.value = value }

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
                 * Returns an immutable instance of [UnionMember1].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .type()
                 * .value()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): UnionMember1 =
                    UnionMember1(
                        checkRequired("type", type),
                        checkRequired("value", value),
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
            fun validate(): UnionMember1 = apply {
                if (validated) {
                    return@apply
                }

                type().validate()
                value()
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
                (type.asKnown().getOrNull()?.validity() ?: 0) +
                    (if (value.asKnown().isPresent) 1 else 0)

            /** Provide a direct URL to an MP3 file. The audio will loop during the call. */
            class Type @JsonCreator private constructor(private val value: JsonField<String>) :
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

                    @JvmField val MEDIA_URL = of("media_url")

                    @JvmStatic fun of(value: String) = Type(JsonField.of(value))
                }

                /** An enum containing [Type]'s known values. */
                enum class Known {
                    MEDIA_URL
                }

                /**
                 * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
                 *
                 * An instance of [Type] can contain an unknown value in a couple of cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    MEDIA_URL,
                    /**
                     * An enum member indicating that [Type] was instantiated with an unknown value.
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
                        MEDIA_URL -> Value.MEDIA_URL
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
                        MEDIA_URL -> Known.MEDIA_URL
                        else -> throw TelnyxInvalidDataException("Unknown Type: $value")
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

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is UnionMember1 &&
                    type == other.type &&
                    value == other.value &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(type, value, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "UnionMember1{type=$type, value=$value, additionalProperties=$additionalProperties}"
        }

        class UnionMember2
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val type: JsonField<Type>,
            private val value: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of(),
                @JsonProperty("value") @ExcludeMissing value: JsonField<String> = JsonMissing.of(),
            ) : this(type, value, mutableMapOf())

            /**
             * Reference a previously uploaded media by its name from Telnyx Media Storage.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun type(): Type = type.getRequired("type")

            /**
             * The `name` of a media asset created via
             * [Media Storage API](https://developers.telnyx.com/api/media-storage/create-media-storage).
             * The audio will loop during the call.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun value(): String = value.getRequired("value")

            /**
             * Returns the raw JSON value of [type].
             *
             * Unlike [type], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<Type> = type

            /**
             * Returns the raw JSON value of [value].
             *
             * Unlike [value], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("value") @ExcludeMissing fun _value(): JsonField<String> = value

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
                 * Returns a mutable builder for constructing an instance of [UnionMember2].
                 *
                 * The following fields are required:
                 * ```java
                 * .type()
                 * .value()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [UnionMember2]. */
            class Builder internal constructor() {

                private var type: JsonField<Type>? = null
                private var value: JsonField<String>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(unionMember2: UnionMember2) = apply {
                    type = unionMember2.type
                    value = unionMember2.value
                    additionalProperties = unionMember2.additionalProperties.toMutableMap()
                }

                /** Reference a previously uploaded media by its name from Telnyx Media Storage. */
                fun type(type: Type) = type(JsonField.of(type))

                /**
                 * Sets [Builder.type] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.type] with a well-typed [Type] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun type(type: JsonField<Type>) = apply { this.type = type }

                /**
                 * The `name` of a media asset created via
                 * [Media Storage API](https://developers.telnyx.com/api/media-storage/create-media-storage).
                 * The audio will loop during the call.
                 */
                fun value(value: String) = value(JsonField.of(value))

                /**
                 * Sets [Builder.value] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.value] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun value(value: JsonField<String>) = apply { this.value = value }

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
                 * Returns an immutable instance of [UnionMember2].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .type()
                 * .value()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): UnionMember2 =
                    UnionMember2(
                        checkRequired("type", type),
                        checkRequired("value", value),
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
            fun validate(): UnionMember2 = apply {
                if (validated) {
                    return@apply
                }

                type().validate()
                value()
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
                (type.asKnown().getOrNull()?.validity() ?: 0) +
                    (if (value.asKnown().isPresent) 1 else 0)

            /** Reference a previously uploaded media by its name from Telnyx Media Storage. */
            class Type @JsonCreator private constructor(private val value: JsonField<String>) :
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

                    @JvmField val MEDIA_NAME = of("media_name")

                    @JvmStatic fun of(value: String) = Type(JsonField.of(value))
                }

                /** An enum containing [Type]'s known values. */
                enum class Known {
                    MEDIA_NAME
                }

                /**
                 * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
                 *
                 * An instance of [Type] can contain an unknown value in a couple of cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    MEDIA_NAME,
                    /**
                     * An enum member indicating that [Type] was instantiated with an unknown value.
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
                        MEDIA_NAME -> Value.MEDIA_NAME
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
                        MEDIA_NAME -> Known.MEDIA_NAME
                        else -> throw TelnyxInvalidDataException("Unknown Type: $value")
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

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is UnionMember2 &&
                    type == other.type &&
                    value == other.value &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(type, value, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "UnionMember2{type=$type, value=$value, additionalProperties=$additionalProperties}"
        }
    }

    /**
     * Enhances recognition for specific languages and dialects during MiniMax TTS synthesis.
     * Default is null (no boost). Set to 'auto' for automatic language detection. Only applicable
     * when using MiniMax voices.
     */
    class LanguageBoost @JsonCreator private constructor(private val value: JsonField<String>) :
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

            @JvmField val AUTO = of("auto")

            @JvmField val CHINESE = of("Chinese")

            @JvmField val CHINESE_YUE = of("Chinese,Yue")

            @JvmField val ENGLISH = of("English")

            @JvmField val ARABIC = of("Arabic")

            @JvmField val RUSSIAN = of("Russian")

            @JvmField val SPANISH = of("Spanish")

            @JvmField val FRENCH = of("French")

            @JvmField val PORTUGUESE = of("Portuguese")

            @JvmField val GERMAN = of("German")

            @JvmField val TURKISH = of("Turkish")

            @JvmField val DUTCH = of("Dutch")

            @JvmField val UKRAINIAN = of("Ukrainian")

            @JvmField val VIETNAMESE = of("Vietnamese")

            @JvmField val INDONESIAN = of("Indonesian")

            @JvmField val JAPANESE = of("Japanese")

            @JvmField val ITALIAN = of("Italian")

            @JvmField val KOREAN = of("Korean")

            @JvmField val THAI = of("Thai")

            @JvmField val POLISH = of("Polish")

            @JvmField val ROMANIAN = of("Romanian")

            @JvmField val GREEK = of("Greek")

            @JvmField val CZECH = of("Czech")

            @JvmField val FINNISH = of("Finnish")

            @JvmField val HINDI = of("Hindi")

            @JvmField val BULGARIAN = of("Bulgarian")

            @JvmField val DANISH = of("Danish")

            @JvmField val HEBREW = of("Hebrew")

            @JvmField val MALAY = of("Malay")

            @JvmField val PERSIAN = of("Persian")

            @JvmField val SLOVAK = of("Slovak")

            @JvmField val SWEDISH = of("Swedish")

            @JvmField val CROATIAN = of("Croatian")

            @JvmField val FILIPINO = of("Filipino")

            @JvmField val HUNGARIAN = of("Hungarian")

            @JvmField val NORWEGIAN = of("Norwegian")

            @JvmField val SLOVENIAN = of("Slovenian")

            @JvmField val CATALAN = of("Catalan")

            @JvmField val NYNORSK = of("Nynorsk")

            @JvmField val TAMIL = of("Tamil")

            @JvmField val AFRIKAANS = of("Afrikaans")

            @JvmStatic fun of(value: String) = LanguageBoost(JsonField.of(value))
        }

        /** An enum containing [LanguageBoost]'s known values. */
        enum class Known {
            AUTO,
            CHINESE,
            CHINESE_YUE,
            ENGLISH,
            ARABIC,
            RUSSIAN,
            SPANISH,
            FRENCH,
            PORTUGUESE,
            GERMAN,
            TURKISH,
            DUTCH,
            UKRAINIAN,
            VIETNAMESE,
            INDONESIAN,
            JAPANESE,
            ITALIAN,
            KOREAN,
            THAI,
            POLISH,
            ROMANIAN,
            GREEK,
            CZECH,
            FINNISH,
            HINDI,
            BULGARIAN,
            DANISH,
            HEBREW,
            MALAY,
            PERSIAN,
            SLOVAK,
            SWEDISH,
            CROATIAN,
            FILIPINO,
            HUNGARIAN,
            NORWEGIAN,
            SLOVENIAN,
            CATALAN,
            NYNORSK,
            TAMIL,
            AFRIKAANS,
        }

        /**
         * An enum containing [LanguageBoost]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [LanguageBoost] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            AUTO,
            CHINESE,
            CHINESE_YUE,
            ENGLISH,
            ARABIC,
            RUSSIAN,
            SPANISH,
            FRENCH,
            PORTUGUESE,
            GERMAN,
            TURKISH,
            DUTCH,
            UKRAINIAN,
            VIETNAMESE,
            INDONESIAN,
            JAPANESE,
            ITALIAN,
            KOREAN,
            THAI,
            POLISH,
            ROMANIAN,
            GREEK,
            CZECH,
            FINNISH,
            HINDI,
            BULGARIAN,
            DANISH,
            HEBREW,
            MALAY,
            PERSIAN,
            SLOVAK,
            SWEDISH,
            CROATIAN,
            FILIPINO,
            HUNGARIAN,
            NORWEGIAN,
            SLOVENIAN,
            CATALAN,
            NYNORSK,
            TAMIL,
            AFRIKAANS,
            /**
             * An enum member indicating that [LanguageBoost] was instantiated with an unknown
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
                AUTO -> Value.AUTO
                CHINESE -> Value.CHINESE
                CHINESE_YUE -> Value.CHINESE_YUE
                ENGLISH -> Value.ENGLISH
                ARABIC -> Value.ARABIC
                RUSSIAN -> Value.RUSSIAN
                SPANISH -> Value.SPANISH
                FRENCH -> Value.FRENCH
                PORTUGUESE -> Value.PORTUGUESE
                GERMAN -> Value.GERMAN
                TURKISH -> Value.TURKISH
                DUTCH -> Value.DUTCH
                UKRAINIAN -> Value.UKRAINIAN
                VIETNAMESE -> Value.VIETNAMESE
                INDONESIAN -> Value.INDONESIAN
                JAPANESE -> Value.JAPANESE
                ITALIAN -> Value.ITALIAN
                KOREAN -> Value.KOREAN
                THAI -> Value.THAI
                POLISH -> Value.POLISH
                ROMANIAN -> Value.ROMANIAN
                GREEK -> Value.GREEK
                CZECH -> Value.CZECH
                FINNISH -> Value.FINNISH
                HINDI -> Value.HINDI
                BULGARIAN -> Value.BULGARIAN
                DANISH -> Value.DANISH
                HEBREW -> Value.HEBREW
                MALAY -> Value.MALAY
                PERSIAN -> Value.PERSIAN
                SLOVAK -> Value.SLOVAK
                SWEDISH -> Value.SWEDISH
                CROATIAN -> Value.CROATIAN
                FILIPINO -> Value.FILIPINO
                HUNGARIAN -> Value.HUNGARIAN
                NORWEGIAN -> Value.NORWEGIAN
                SLOVENIAN -> Value.SLOVENIAN
                CATALAN -> Value.CATALAN
                NYNORSK -> Value.NYNORSK
                TAMIL -> Value.TAMIL
                AFRIKAANS -> Value.AFRIKAANS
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
                AUTO -> Known.AUTO
                CHINESE -> Known.CHINESE
                CHINESE_YUE -> Known.CHINESE_YUE
                ENGLISH -> Known.ENGLISH
                ARABIC -> Known.ARABIC
                RUSSIAN -> Known.RUSSIAN
                SPANISH -> Known.SPANISH
                FRENCH -> Known.FRENCH
                PORTUGUESE -> Known.PORTUGUESE
                GERMAN -> Known.GERMAN
                TURKISH -> Known.TURKISH
                DUTCH -> Known.DUTCH
                UKRAINIAN -> Known.UKRAINIAN
                VIETNAMESE -> Known.VIETNAMESE
                INDONESIAN -> Known.INDONESIAN
                JAPANESE -> Known.JAPANESE
                ITALIAN -> Known.ITALIAN
                KOREAN -> Known.KOREAN
                THAI -> Known.THAI
                POLISH -> Known.POLISH
                ROMANIAN -> Known.ROMANIAN
                GREEK -> Known.GREEK
                CZECH -> Known.CZECH
                FINNISH -> Known.FINNISH
                HINDI -> Known.HINDI
                BULGARIAN -> Known.BULGARIAN
                DANISH -> Known.DANISH
                HEBREW -> Known.HEBREW
                MALAY -> Known.MALAY
                PERSIAN -> Known.PERSIAN
                SLOVAK -> Known.SLOVAK
                SWEDISH -> Known.SWEDISH
                CROATIAN -> Known.CROATIAN
                FILIPINO -> Known.FILIPINO
                HUNGARIAN -> Known.HUNGARIAN
                NORWEGIAN -> Known.NORWEGIAN
                SLOVENIAN -> Known.SLOVENIAN
                CATALAN -> Known.CATALAN
                NYNORSK -> Known.NYNORSK
                TAMIL -> Known.TAMIL
                AFRIKAANS -> Known.AFRIKAANS
                else -> throw TelnyxInvalidDataException("Unknown LanguageBoost: $value")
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
        fun validate(): LanguageBoost = apply {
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

            return other is LanguageBoost && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /**
     * Optional sound played to the caller while the assistant runs a tool (for example a webhook or
     * MCP tool). It replaces the background audio until the tool responds, then the background
     * audio resumes. Defaults to null, which plays no sound; send `null` on update to clear it. Not
     * played in conference calls.
     */
    @JsonDeserialize(using = ToolCallAudio.Deserializer::class)
    @JsonSerialize(using = ToolCallAudio.Serializer::class)
    class ToolCallAudio
    private constructor(
        private val unionMember0: UnionMember0? = null,
        private val unionMember1: UnionMember1? = null,
        private val _json: JsonValue? = null,
    ) {

        fun unionMember0(): Optional<UnionMember0> = Optional.ofNullable(unionMember0)

        fun unionMember1(): Optional<UnionMember1> = Optional.ofNullable(unionMember1)

        fun isUnionMember0(): Boolean = unionMember0 != null

        fun isUnionMember1(): Boolean = unionMember1 != null

        fun asUnionMember0(): UnionMember0 = unionMember0.getOrThrow("unionMember0")

        fun asUnionMember1(): UnionMember1 = unionMember1.getOrThrow("unionMember1")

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
         * Optional<String> result = toolCallAudio.accept(new ToolCallAudio.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitUnionMember0(UnionMember0 unionMember0) {
         *         return Optional.of(unionMember0.toString());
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
                unionMember0 != null -> visitor.visitUnionMember0(unionMember0)
                unionMember1 != null -> visitor.visitUnionMember1(unionMember1)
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
        fun validate(): ToolCallAudio = apply {
            if (validated) {
                return@apply
            }

            accept(
                object : Visitor<Unit> {
                    override fun visitUnionMember0(unionMember0: UnionMember0) {
                        unionMember0.validate()
                    }

                    override fun visitUnionMember1(unionMember1: UnionMember1) {
                        unionMember1.validate()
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
                    override fun visitUnionMember0(unionMember0: UnionMember0) =
                        unionMember0.validity()

                    override fun visitUnionMember1(unionMember1: UnionMember1) =
                        unionMember1.validity()

                    override fun unknown(json: JsonValue?) = 0
                }
            )

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is ToolCallAudio &&
                unionMember0 == other.unionMember0 &&
                unionMember1 == other.unionMember1
        }

        override fun hashCode(): Int = Objects.hash(unionMember0, unionMember1)

        override fun toString(): String =
            when {
                unionMember0 != null -> "ToolCallAudio{unionMember0=$unionMember0}"
                unionMember1 != null -> "ToolCallAudio{unionMember1=$unionMember1}"
                _json != null -> "ToolCallAudio{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid ToolCallAudio")
            }

        companion object {

            @JvmStatic
            fun ofUnionMember0(unionMember0: UnionMember0) =
                ToolCallAudio(unionMember0 = unionMember0)

            @JvmStatic
            fun ofUnionMember1(unionMember1: UnionMember1) =
                ToolCallAudio(unionMember1 = unionMember1)
        }

        /**
         * An interface that defines how to map each variant of [ToolCallAudio] to a value of type
         * [T].
         */
        interface Visitor<out T> {

            fun visitUnionMember0(unionMember0: UnionMember0): T

            fun visitUnionMember1(unionMember1: UnionMember1): T

            /**
             * Maps an unknown variant of [ToolCallAudio] to a value of type [T].
             *
             * An instance of [ToolCallAudio] can contain an unknown variant if it was deserialized
             * from data that doesn't match any known variant. For example, if the SDK is on an
             * older version than the API, then the API may respond with new variants that the SDK
             * is unaware of.
             *
             * @throws TelnyxInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw TelnyxInvalidDataException("Unknown ToolCallAudio: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<ToolCallAudio>(ToolCallAudio::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): ToolCallAudio {
                val json = JsonValue.fromJsonNode(node)

                val bestMatches =
                    sequenceOf(
                            tryDeserialize(node, jacksonTypeRef<UnionMember0>())?.let {
                                ToolCallAudio(unionMember0 = it, _json = json)
                            },
                            tryDeserialize(node, jacksonTypeRef<UnionMember1>())?.let {
                                ToolCallAudio(unionMember1 = it, _json = json)
                            },
                        )
                        .filterNotNull()
                        .allMaxBy { it.validity() }
                        .toList()
                return when (bestMatches.size) {
                    // This can happen if what we're deserializing is completely incompatible with
                    // all the possible variants (e.g. deserializing from boolean).
                    0 -> ToolCallAudio(_json = json)
                    1 -> bestMatches.single()
                    // If there's more than one match with the highest validity, then use the first
                    // completely valid match, or simply the first match if none are completely
                    // valid.
                    else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                }
            }
        }

        internal class Serializer : BaseSerializer<ToolCallAudio>(ToolCallAudio::class) {

            override fun serialize(
                value: ToolCallAudio,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.unionMember0 != null -> generator.writeObject(value.unionMember0)
                    value.unionMember1 != null -> generator.writeObject(value.unionMember1)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid ToolCallAudio")
                }
            }
        }

        class UnionMember0
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val type: JsonField<Type>,
            private val value: JsonField<ToolCallPredefinedMediaValue>,
            private val volume: JsonField<Double>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of(),
                @JsonProperty("value")
                @ExcludeMissing
                value: JsonField<ToolCallPredefinedMediaValue> = JsonMissing.of(),
                @JsonProperty("volume") @ExcludeMissing volume: JsonField<Double> = JsonMissing.of(),
            ) : this(type, value, volume, mutableMapOf())

            /**
             * Select from predefined media options.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun type(): Type = type.getRequired("type")

            /**
             * The predefined media to use. `typing` plays a keyboard typing sound.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun value(): ToolCallPredefinedMediaValue = value.getRequired("value")

            /**
             * Volume level for the predefined media. Supports values from 0.0 to 1.0 in 0.1
             * increments. `0.0` plays no sound.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun volume(): Optional<Double> = volume.getOptional("volume")

            /**
             * Returns the raw JSON value of [type].
             *
             * Unlike [type], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<Type> = type

            /**
             * Returns the raw JSON value of [value].
             *
             * Unlike [value], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("value")
            @ExcludeMissing
            fun _value(): JsonField<ToolCallPredefinedMediaValue> = value

            /**
             * Returns the raw JSON value of [volume].
             *
             * Unlike [volume], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("volume") @ExcludeMissing fun _volume(): JsonField<Double> = volume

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
                 * Returns a mutable builder for constructing an instance of [UnionMember0].
                 *
                 * The following fields are required:
                 * ```java
                 * .type()
                 * .value()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [UnionMember0]. */
            class Builder internal constructor() {

                private var type: JsonField<Type>? = null
                private var value: JsonField<ToolCallPredefinedMediaValue>? = null
                private var volume: JsonField<Double> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(unionMember0: UnionMember0) = apply {
                    type = unionMember0.type
                    value = unionMember0.value
                    volume = unionMember0.volume
                    additionalProperties = unionMember0.additionalProperties.toMutableMap()
                }

                /** Select from predefined media options. */
                fun type(type: Type) = type(JsonField.of(type))

                /**
                 * Sets [Builder.type] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.type] with a well-typed [Type] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun type(type: JsonField<Type>) = apply { this.type = type }

                /** The predefined media to use. `typing` plays a keyboard typing sound. */
                fun value(value: ToolCallPredefinedMediaValue) = value(JsonField.of(value))

                /**
                 * Sets [Builder.value] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.value] with a well-typed
                 * [ToolCallPredefinedMediaValue] value instead. This method is primarily for
                 * setting the field to an undocumented or not yet supported value.
                 */
                fun value(value: JsonField<ToolCallPredefinedMediaValue>) = apply {
                    this.value = value
                }

                /**
                 * Volume level for the predefined media. Supports values from 0.0 to 1.0 in 0.1
                 * increments. `0.0` plays no sound.
                 */
                fun volume(volume: Double) = volume(JsonField.of(volume))

                /**
                 * Sets [Builder.volume] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.volume] with a well-typed [Double] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun volume(volume: JsonField<Double>) = apply { this.volume = volume }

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
                 * Returns an immutable instance of [UnionMember0].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .type()
                 * .value()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): UnionMember0 =
                    UnionMember0(
                        checkRequired("type", type),
                        checkRequired("value", value),
                        volume,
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
            fun validate(): UnionMember0 = apply {
                if (validated) {
                    return@apply
                }

                type().validate()
                value().validate()
                volume()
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
                (type.asKnown().getOrNull()?.validity() ?: 0) +
                    (value.asKnown().getOrNull()?.validity() ?: 0) +
                    (if (volume.asKnown().isPresent) 1 else 0)

            /** Select from predefined media options. */
            class Type @JsonCreator private constructor(private val value: JsonField<String>) :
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

                    @JvmField val PREDEFINED_MEDIA = of("predefined_media")

                    @JvmStatic fun of(value: String) = Type(JsonField.of(value))
                }

                /** An enum containing [Type]'s known values. */
                enum class Known {
                    PREDEFINED_MEDIA
                }

                /**
                 * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
                 *
                 * An instance of [Type] can contain an unknown value in a couple of cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    PREDEFINED_MEDIA,
                    /**
                     * An enum member indicating that [Type] was instantiated with an unknown value.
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
                        PREDEFINED_MEDIA -> Value.PREDEFINED_MEDIA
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
                        PREDEFINED_MEDIA -> Known.PREDEFINED_MEDIA
                        else -> throw TelnyxInvalidDataException("Unknown Type: $value")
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

            /** The predefined media to use. `typing` plays a keyboard typing sound. */
            class ToolCallPredefinedMediaValue
            @JsonCreator
            private constructor(private val value: JsonField<String>) : Enum {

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

                    @JvmField val TYPING = of("typing")

                    @JvmStatic
                    fun of(value: String) = ToolCallPredefinedMediaValue(JsonField.of(value))
                }

                /** An enum containing [ToolCallPredefinedMediaValue]'s known values. */
                enum class Known {
                    TYPING
                }

                /**
                 * An enum containing [ToolCallPredefinedMediaValue]'s known values, as well as an
                 * [_UNKNOWN] member.
                 *
                 * An instance of [ToolCallPredefinedMediaValue] can contain an unknown value in a
                 * couple of cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    TYPING,
                    /**
                     * An enum member indicating that [ToolCallPredefinedMediaValue] was
                     * instantiated with an unknown value.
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
                        TYPING -> Value.TYPING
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
                        TYPING -> Known.TYPING
                        else ->
                            throw TelnyxInvalidDataException(
                                "Unknown ToolCallPredefinedMediaValue: $value"
                            )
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
                fun validate(): ToolCallPredefinedMediaValue = apply {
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

                    return other is ToolCallPredefinedMediaValue && value == other.value
                }

                override fun hashCode() = value.hashCode()

                override fun toString() = value.toString()
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is UnionMember0 &&
                    type == other.type &&
                    value == other.value &&
                    volume == other.volume &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(type, value, volume, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "UnionMember0{type=$type, value=$value, volume=$volume, additionalProperties=$additionalProperties}"
        }

        class UnionMember1
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val type: JsonField<Type>,
            private val value: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of(),
                @JsonProperty("value") @ExcludeMissing value: JsonField<String> = JsonMissing.of(),
            ) : this(type, value, mutableMapOf())

            /**
             * Provide a direct URL to an MP3 file. The audio loops while the tool runs.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun type(): Type = type.getRequired("type")

            /**
             * HTTPS URL to an MP3 file.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun value(): String = value.getRequired("value")

            /**
             * Returns the raw JSON value of [type].
             *
             * Unlike [type], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<Type> = type

            /**
             * Returns the raw JSON value of [value].
             *
             * Unlike [value], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("value") @ExcludeMissing fun _value(): JsonField<String> = value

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
                 * Returns a mutable builder for constructing an instance of [UnionMember1].
                 *
                 * The following fields are required:
                 * ```java
                 * .type()
                 * .value()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [UnionMember1]. */
            class Builder internal constructor() {

                private var type: JsonField<Type>? = null
                private var value: JsonField<String>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(unionMember1: UnionMember1) = apply {
                    type = unionMember1.type
                    value = unionMember1.value
                    additionalProperties = unionMember1.additionalProperties.toMutableMap()
                }

                /** Provide a direct URL to an MP3 file. The audio loops while the tool runs. */
                fun type(type: Type) = type(JsonField.of(type))

                /**
                 * Sets [Builder.type] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.type] with a well-typed [Type] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun type(type: JsonField<Type>) = apply { this.type = type }

                /** HTTPS URL to an MP3 file. */
                fun value(value: String) = value(JsonField.of(value))

                /**
                 * Sets [Builder.value] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.value] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun value(value: JsonField<String>) = apply { this.value = value }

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
                 * Returns an immutable instance of [UnionMember1].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .type()
                 * .value()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): UnionMember1 =
                    UnionMember1(
                        checkRequired("type", type),
                        checkRequired("value", value),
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
            fun validate(): UnionMember1 = apply {
                if (validated) {
                    return@apply
                }

                type().validate()
                value()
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
                (type.asKnown().getOrNull()?.validity() ?: 0) +
                    (if (value.asKnown().isPresent) 1 else 0)

            /** Provide a direct URL to an MP3 file. The audio loops while the tool runs. */
            class Type @JsonCreator private constructor(private val value: JsonField<String>) :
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

                    @JvmField val MEDIA_URL = of("media_url")

                    @JvmStatic fun of(value: String) = Type(JsonField.of(value))
                }

                /** An enum containing [Type]'s known values. */
                enum class Known {
                    MEDIA_URL
                }

                /**
                 * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
                 *
                 * An instance of [Type] can contain an unknown value in a couple of cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    MEDIA_URL,
                    /**
                     * An enum member indicating that [Type] was instantiated with an unknown value.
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
                        MEDIA_URL -> Value.MEDIA_URL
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
                        MEDIA_URL -> Known.MEDIA_URL
                        else -> throw TelnyxInvalidDataException("Unknown Type: $value")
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

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is UnionMember1 &&
                    type == other.type &&
                    value == other.value &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(type, value, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "UnionMember1{type=$type, value=$value, additionalProperties=$additionalProperties}"
        }
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is InferenceEmbeddingVoiceSettings &&
            voice == other.voice &&
            apiKeyRef == other.apiKeyRef &&
            backgroundAudio == other.backgroundAudio &&
            expressiveMode == other.expressiveMode &&
            language == other.language &&
            languageBoost == other.languageBoost &&
            similarityBoost == other.similarityBoost &&
            speed == other.speed &&
            style == other.style &&
            temperature == other.temperature &&
            toolCallAudio == other.toolCallAudio &&
            useSpeakerBoost == other.useSpeakerBoost &&
            voiceSpeed == other.voiceSpeed &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            voice,
            apiKeyRef,
            backgroundAudio,
            expressiveMode,
            language,
            languageBoost,
            similarityBoost,
            speed,
            style,
            temperature,
            toolCallAudio,
            useSpeakerBoost,
            voiceSpeed,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "InferenceEmbeddingVoiceSettings{voice=$voice, apiKeyRef=$apiKeyRef, backgroundAudio=$backgroundAudio, expressiveMode=$expressiveMode, language=$language, languageBoost=$languageBoost, similarityBoost=$similarityBoost, speed=$speed, style=$style, temperature=$temperature, toolCallAudio=$toolCallAudio, useSpeakerBoost=$useSpeakerBoost, voiceSpeed=$voiceSpeed, additionalProperties=$additionalProperties}"
}
