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
import com.telnyx.sdk.core.checkKnown
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.core.getOrThrow
import com.telnyx.sdk.core.toImmutable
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
    private val languageVoices: JsonField<List<LanguageVoice>>,
    private val similarityBoost: JsonField<Double>,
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
        @JsonProperty("language_voices")
        @ExcludeMissing
        languageVoices: JsonField<List<LanguageVoice>> = JsonMissing.of(),
        @JsonProperty("similarity_boost")
        @ExcludeMissing
        similarityBoost: JsonField<Double> = JsonMissing.of(),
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
        languageVoices,
        similarityBoost,
        style,
        temperature,
        toolCallAudio,
        useSpeakerBoost,
        voiceSpeed,
        mutableMapOf(),
    )

    /**
     * The voice to be used by the voice assistant. Check the full list of
     * [available voices](https://developers.telnyx.com/docs/voice/tts/available-voices) via our
     * voices API. To use ElevenLabs, you must reference your ElevenLabs API key as an integration
     * secret under the `api_key_ref` field. See
     * [integration secrets documentation](https://developers.telnyx.com/api-reference/integration-secrets/create-a-secret)
     * for details. For Telnyx voices, use `Telnyx.<model_id>.<voice_id>` (e.g.
     * Telnyx.KokoroTTS.af_heart). For Soniox voices, use `Soniox.tts-rt-v2.<voice_id>` (e.g.
     * Soniox.tts-rt-v2.Emma); every Soniox voice speaks all supported languages. For ElevenLabs
     * voices, use `ElevenLabs.<model_id>.<voice_id>` (e.g.
     * `ElevenLabs.eleven_flash_v2_5.cgSgspJ2msm6clMCkdW9`), with the `ElevenLabs` prefix written
     * exactly as shown. The voice must exist in the ElevenLabs account behind `api_key_ref`, and
     * `<model_id>` must be a model that voice supports: list the exact identifiers with the
     * [Voices API](https://developers.telnyx.com/api-reference/text-to-speech-commands/list-available-voices)
     * by passing `provider=elevenlabs` and your ElevenLabs API key. Voices that list no models,
     * such as instant clones and designed voices, also accept `ElevenLabs.<voice_id>`, which uses
     * ElevenLabs' default model. With `eleven_v3` and `eleven_v4` models only `temperature` is
     * applied; `similarity_boost`, `style`, `use_speaker_boost` and `voice_speed` have no effect.
     * The voice portion of the identifier supports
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
     * Two-letter ISO 639-1 code of the language the voice synthesizes, for example `es`. Applies to
     * Soniox and AssemblyAI voices, which speak every language of their model (AssemblyAI voices
     * speak `en`, `es`, `de`, `fr`, `it`, `pt`). When unset, the voice synthesizes English.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun language(): Optional<String> = language.getOptional("language")

    /**
     * Language hint for speech synthesis. Default is null (no hint). Set to `auto` for automatic
     * language detection. Used by Telnyx Ultra (`Telnyx.Ultra.*`), Telnyx Qwen3TTS
     * (`Telnyx.Qwen3TTS.*`) and MiniMax (`Minimax.*`) voices. The accepted values depend on the
     * voice, and a value the voice does not support is rejected with a `400`. Telnyx Ultra accepts
     * every listed value except `Afrikaans`, `Catalan`, `Chinese,Yue`, `Filipino`, `Nynorsk`,
     * `Persian` and `Slovenian`; `Georgian`, `Kannada`, `Malayalam` and `Tagalog` are accepted only
     * for Telnyx Ultra. Telnyx Qwen3TTS accepts `auto`, `Chinese`, `English`, `French`, `German`,
     * `Italian`, `Japanese`, `Korean`, `Portuguese`, `Russian` and `Spanish`. MiniMax accepts the
     * plain language names except `Bengali`, `Georgian`, `Gujarati`, `Kannada`, `Malayalam`,
     * `Marathi`, `Māori`, `Punjabi`, `Tagalog` and `Telugu`. For any other voice, the API accepts
     * every plain language name except the four that are Telnyx Ultra only; whether the hint has an
     * effect depends on the voice provider. The regional locales in this list are accepted only by
     * Telnyx Ultra voices; other voices reject them with a `400`. Supports dynamic variable
     * templates like `{{caller_language}}`, resolved from the assistant's dynamic variables at
     * fetch time.
     *
     * Only Telnyx Ultra voices additionally accept regional locales in `<base>-<REGION>` form
     * (`es-MX`, `en-GB`, `pt-BR`, …) — the regional locales Cartesia's Sonic 3 synthesis supports,
     * used to select an accent where the voice offers one. A regional value is matched
     * case-insensitively and with underscores normalized (`ES-mx` and `es_mx` both save as
     * `es-MX`); a value that is not a supported locale is rejected with a `400`. This list mirrors
     * the accepted regional locales; the plain names above stay accepted.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun languageBoost(): Optional<LanguageBoost> = languageBoost.getOptional("language_boost")

    /**
     * Per-language voice settings for AI Assistants: when the caller's language is detected, the
     * assistant switches to the matching entry for the rest of the call. Each entry is a voice
     * settings object plus the two-letter ISO 639-1 `language` it applies to; fields the entry
     * leaves unset are inherited from these voice settings, and a detected language with no entry
     * keeps these voice settings. Set `language_voices` only on the assistant's `voice_settings`,
     * not on a conversation-flow node. Voice switching runs only while the transcription language
     * is `auto`, `auto_beta`, or `multi`, and only detections at or above the runtime confidence
     * gate (default 0.7) switch the voice. Entries cannot use OpenAI Live, PersonaPlex,
     * NemotronLabs VoiceChat, or Grok voices, and the same restriction applies to the assistant's
     * own voice: setting `language_voices` is rejected when the assistant's voice is one of these.
     * An entry's `language` must be a language its voice speaks, and for Soniox and AssemblyAI
     * voices it is also the synthesis language. At most 10 entries.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun languageVoices(): Optional<List<LanguageVoice>> =
        languageVoices.getOptional("language_voices")

    /**
     * Determines how closely the AI should adhere to the original voice when attempting to
     * replicate it. Only applicable when using ElevenLabs.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun similarityBoost(): Optional<Double> = similarityBoost.getOptional("similarity_boost")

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
     * Only applicable when using ElevenLabs, where it sets the voice's stability. When unset, the
     * stability saved on the voice in your ElevenLabs account applies.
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
     * of 0.7 to 1.3. For ElevenLabs voices this sets the ElevenLabs speed, limited to 0.7 to 1.2:
     * values outside that range are clamped to the nearest bound.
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
     * Returns the raw JSON value of [languageVoices].
     *
     * Unlike [languageVoices], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("language_voices")
    @ExcludeMissing
    fun _languageVoices(): JsonField<List<LanguageVoice>> = languageVoices

    /**
     * Returns the raw JSON value of [similarityBoost].
     *
     * Unlike [similarityBoost], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("similarity_boost")
    @ExcludeMissing
    fun _similarityBoost(): JsonField<Double> = similarityBoost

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
        private var languageVoices: JsonField<MutableList<LanguageVoice>>? = null
        private var similarityBoost: JsonField<Double> = JsonMissing.of()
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
                languageVoices =
                    inferenceEmbeddingVoiceSettings.languageVoices.map { it.toMutableList() }
                similarityBoost = inferenceEmbeddingVoiceSettings.similarityBoost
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
         * [available voices](https://developers.telnyx.com/docs/voice/tts/available-voices) via our
         * voices API. To use ElevenLabs, you must reference your ElevenLabs API key as an
         * integration secret under the `api_key_ref` field. See
         * [integration secrets documentation](https://developers.telnyx.com/api-reference/integration-secrets/create-a-secret)
         * for details. For Telnyx voices, use `Telnyx.<model_id>.<voice_id>` (e.g.
         * Telnyx.KokoroTTS.af_heart). For Soniox voices, use `Soniox.tts-rt-v2.<voice_id>` (e.g.
         * Soniox.tts-rt-v2.Emma); every Soniox voice speaks all supported languages. For ElevenLabs
         * voices, use `ElevenLabs.<model_id>.<voice_id>` (e.g.
         * `ElevenLabs.eleven_flash_v2_5.cgSgspJ2msm6clMCkdW9`), with the `ElevenLabs` prefix
         * written exactly as shown. The voice must exist in the ElevenLabs account behind
         * `api_key_ref`, and `<model_id>` must be a model that voice supports: list the exact
         * identifiers with the
         * [Voices API](https://developers.telnyx.com/api-reference/text-to-speech-commands/list-available-voices)
         * by passing `provider=elevenlabs` and your ElevenLabs API key. Voices that list no models,
         * such as instant clones and designed voices, also accept `ElevenLabs.<voice_id>`, which
         * uses ElevenLabs' default model. With `eleven_v3` and `eleven_v4` models only
         * `temperature` is applied; `similarity_boost`, `style`, `use_speaker_boost` and
         * `voice_speed` have no effect. The voice portion of the identifier supports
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
         * Alias for calling [backgroundAudio] with
         * `BackgroundAudio.ofPredefinedMedia(predefinedMedia)`.
         */
        fun backgroundAudio(predefinedMedia: BackgroundAudio.PredefinedMedia) =
            backgroundAudio(BackgroundAudio.ofPredefinedMedia(predefinedMedia))

        /** Alias for calling [backgroundAudio] with `BackgroundAudio.ofMediaUrl(mediaUrl)`. */
        fun backgroundAudio(mediaUrl: BackgroundAudio.MediaUrl) =
            backgroundAudio(BackgroundAudio.ofMediaUrl(mediaUrl))

        /** Alias for calling [backgroundAudio] with `BackgroundAudio.ofMediaName(mediaName)`. */
        fun backgroundAudio(mediaName: BackgroundAudio.MediaName) =
            backgroundAudio(BackgroundAudio.ofMediaName(mediaName))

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
         * Two-letter ISO 639-1 code of the language the voice synthesizes, for example `es`.
         * Applies to Soniox and AssemblyAI voices, which speak every language of their model
         * (AssemblyAI voices speak `en`, `es`, `de`, `fr`, `it`, `pt`). When unset, the voice
         * synthesizes English.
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
         * Language hint for speech synthesis. Default is null (no hint). Set to `auto` for
         * automatic language detection. Used by Telnyx Ultra (`Telnyx.Ultra.*`), Telnyx Qwen3TTS
         * (`Telnyx.Qwen3TTS.*`) and MiniMax (`Minimax.*`) voices. The accepted values depend on the
         * voice, and a value the voice does not support is rejected with a `400`. Telnyx Ultra
         * accepts every listed value except `Afrikaans`, `Catalan`, `Chinese,Yue`, `Filipino`,
         * `Nynorsk`, `Persian` and `Slovenian`; `Georgian`, `Kannada`, `Malayalam` and `Tagalog`
         * are accepted only for Telnyx Ultra. Telnyx Qwen3TTS accepts `auto`, `Chinese`, `English`,
         * `French`, `German`, `Italian`, `Japanese`, `Korean`, `Portuguese`, `Russian` and
         * `Spanish`. MiniMax accepts the plain language names except `Bengali`, `Georgian`,
         * `Gujarati`, `Kannada`, `Malayalam`, `Marathi`, `Māori`, `Punjabi`, `Tagalog` and
         * `Telugu`. For any other voice, the API accepts every plain language name except the four
         * that are Telnyx Ultra only; whether the hint has an effect depends on the voice provider.
         * The regional locales in this list are accepted only by Telnyx Ultra voices; other voices
         * reject them with a `400`. Supports dynamic variable templates like `{{caller_language}}`,
         * resolved from the assistant's dynamic variables at fetch time.
         *
         * Only Telnyx Ultra voices additionally accept regional locales in `<base>-<REGION>` form
         * (`es-MX`, `en-GB`, `pt-BR`, …) — the regional locales Cartesia's Sonic 3 synthesis
         * supports, used to select an accent where the voice offers one. A regional value is
         * matched case-insensitively and with underscores normalized (`ES-mx` and `es_mx` both save
         * as `es-MX`); a value that is not a supported locale is rejected with a `400`. This list
         * mirrors the accepted regional locales; the plain names above stay accepted.
         */
        fun languageBoost(languageBoost: LanguageBoost) = languageBoost(JsonField.of(languageBoost))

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
         * Sets [languageBoost] to an arbitrary [String].
         *
         * You should usually call [languageBoost] with a well-typed [LanguageBoost] constant
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun languageBoost(value: String) = languageBoost(LanguageBoost.of(value))

        /**
         * Per-language voice settings for AI Assistants: when the caller's language is detected,
         * the assistant switches to the matching entry for the rest of the call. Each entry is a
         * voice settings object plus the two-letter ISO 639-1 `language` it applies to; fields the
         * entry leaves unset are inherited from these voice settings, and a detected language with
         * no entry keeps these voice settings. Set `language_voices` only on the assistant's
         * `voice_settings`, not on a conversation-flow node. Voice switching runs only while the
         * transcription language is `auto`, `auto_beta`, or `multi`, and only detections at or
         * above the runtime confidence gate (default 0.7) switch the voice. Entries cannot use
         * OpenAI Live, PersonaPlex, NemotronLabs VoiceChat, or Grok voices, and the same
         * restriction applies to the assistant's own voice: setting `language_voices` is rejected
         * when the assistant's voice is one of these. An entry's `language` must be a language its
         * voice speaks, and for Soniox and AssemblyAI voices it is also the synthesis language. At
         * most 10 entries.
         */
        fun languageVoices(languageVoices: List<LanguageVoice>?) =
            languageVoices(JsonField.ofNullable(languageVoices))

        /** Alias for calling [Builder.languageVoices] with `languageVoices.orElse(null)`. */
        fun languageVoices(languageVoices: Optional<List<LanguageVoice>>) =
            languageVoices(languageVoices.getOrNull())

        /**
         * Sets [Builder.languageVoices] to an arbitrary JSON value.
         *
         * You should usually call [Builder.languageVoices] with a well-typed `List<LanguageVoice>`
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun languageVoices(languageVoices: JsonField<List<LanguageVoice>>) = apply {
            this.languageVoices = languageVoices.map { it.toMutableList() }
        }

        /**
         * Adds a single [LanguageVoice] to [languageVoices].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addLanguageVoice(languageVoice: LanguageVoice) = apply {
            languageVoices =
                (languageVoices ?: JsonField.of(mutableListOf())).also {
                    checkKnown("languageVoices", it).add(languageVoice)
                }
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
         * monotonous output. Only applicable when using ElevenLabs, where it sets the voice's
         * stability. When unset, the stability saved on the voice in your ElevenLabs account
         * applies.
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

        /**
         * Alias for calling [toolCallAudio] with
         * `ToolCallAudio.ofPredefinedMedia(predefinedMedia)`.
         */
        fun toolCallAudio(predefinedMedia: ToolCallAudio.PredefinedMedia) =
            toolCallAudio(ToolCallAudio.ofPredefinedMedia(predefinedMedia))

        /** Alias for calling [toolCallAudio] with `ToolCallAudio.ofMediaUrl(mediaUrl)`. */
        fun toolCallAudio(mediaUrl: ToolCallAudio.MediaUrl) =
            toolCallAudio(ToolCallAudio.ofMediaUrl(mediaUrl))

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
         * speed range of 0.7 to 1.3. For ElevenLabs voices this sets the ElevenLabs speed, limited
         * to 0.7 to 1.2: values outside that range are clamped to the nearest bound.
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
                (languageVoices ?: JsonMissing.of()).map { it.toImmutable() },
                similarityBoost,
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
        languageBoost()
        languageVoices().ifPresent { it.forEach { it.validate() } }
        similarityBoost()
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
            (if (languageBoost.asKnown().isPresent) 1 else 0) +
            (languageVoices.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (if (similarityBoost.asKnown().isPresent) 1 else 0) +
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
        private val predefinedMedia: PredefinedMedia? = null,
        private val mediaUrl: MediaUrl? = null,
        private val mediaName: MediaName? = null,
        private val _json: JsonValue? = null,
    ) {

        fun predefinedMedia(): Optional<PredefinedMedia> = Optional.ofNullable(predefinedMedia)

        fun mediaUrl(): Optional<MediaUrl> = Optional.ofNullable(mediaUrl)

        fun mediaName(): Optional<MediaName> = Optional.ofNullable(mediaName)

        fun isPredefinedMedia(): Boolean = predefinedMedia != null

        fun isMediaUrl(): Boolean = mediaUrl != null

        fun isMediaName(): Boolean = mediaName != null

        fun asPredefinedMedia(): PredefinedMedia = predefinedMedia.getOrThrow("predefinedMedia")

        fun asMediaUrl(): MediaUrl = mediaUrl.getOrThrow("mediaUrl")

        fun asMediaName(): MediaName = mediaName.getOrThrow("mediaName")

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
         *     public Optional<String> visitPredefinedMedia(PredefinedMedia predefinedMedia) {
         *         return Optional.of(predefinedMedia.toString());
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
                predefinedMedia != null -> visitor.visitPredefinedMedia(predefinedMedia)
                mediaUrl != null -> visitor.visitMediaUrl(mediaUrl)
                mediaName != null -> visitor.visitMediaName(mediaName)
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
                    override fun visitPredefinedMedia(predefinedMedia: PredefinedMedia) {
                        predefinedMedia.validate()
                    }

                    override fun visitMediaUrl(mediaUrl: MediaUrl) {
                        mediaUrl.validate()
                    }

                    override fun visitMediaName(mediaName: MediaName) {
                        mediaName.validate()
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
                    override fun visitPredefinedMedia(predefinedMedia: PredefinedMedia) =
                        predefinedMedia.validity()

                    override fun visitMediaUrl(mediaUrl: MediaUrl) = mediaUrl.validity()

                    override fun visitMediaName(mediaName: MediaName) = mediaName.validity()

                    override fun unknown(json: JsonValue?) = 0
                }
            )

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is BackgroundAudio &&
                predefinedMedia == other.predefinedMedia &&
                mediaUrl == other.mediaUrl &&
                mediaName == other.mediaName
        }

        override fun hashCode(): Int = Objects.hash(predefinedMedia, mediaUrl, mediaName)

        override fun toString(): String =
            when {
                predefinedMedia != null -> "BackgroundAudio{predefinedMedia=$predefinedMedia}"
                mediaUrl != null -> "BackgroundAudio{mediaUrl=$mediaUrl}"
                mediaName != null -> "BackgroundAudio{mediaName=$mediaName}"
                _json != null -> "BackgroundAudio{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid BackgroundAudio")
            }

        companion object {

            @JvmStatic
            fun ofPredefinedMedia(predefinedMedia: PredefinedMedia) =
                BackgroundAudio(predefinedMedia = predefinedMedia)

            @JvmStatic fun ofMediaUrl(mediaUrl: MediaUrl) = BackgroundAudio(mediaUrl = mediaUrl)

            @JvmStatic
            fun ofMediaName(mediaName: MediaName) = BackgroundAudio(mediaName = mediaName)
        }

        /**
         * An interface that defines how to map each variant of [BackgroundAudio] to a value of type
         * [T].
         */
        interface Visitor<out T> {

            fun visitPredefinedMedia(predefinedMedia: PredefinedMedia): T

            fun visitMediaUrl(mediaUrl: MediaUrl): T

            fun visitMediaName(mediaName: MediaName): T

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
                            tryDeserialize(node, jacksonTypeRef<PredefinedMedia>())?.let {
                                BackgroundAudio(predefinedMedia = it, _json = json)
                            },
                            tryDeserialize(node, jacksonTypeRef<MediaUrl>())?.let {
                                BackgroundAudio(mediaUrl = it, _json = json)
                            },
                            tryDeserialize(node, jacksonTypeRef<MediaName>())?.let {
                                BackgroundAudio(mediaName = it, _json = json)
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
                    value.predefinedMedia != null -> generator.writeObject(value.predefinedMedia)
                    value.mediaUrl != null -> generator.writeObject(value.mediaUrl)
                    value.mediaName != null -> generator.writeObject(value.mediaName)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid BackgroundAudio")
                }
            }
        }

        class PredefinedMedia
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
                 * Returns a mutable builder for constructing an instance of [PredefinedMedia].
                 *
                 * The following fields are required:
                 * ```java
                 * .type()
                 * .value()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [PredefinedMedia]. */
            class Builder internal constructor() {

                private var type: JsonField<Type>? = null
                private var value: JsonField<PredefinedMediaValue>? = null
                private var volume: JsonField<Double> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(predefinedMedia: PredefinedMedia) = apply {
                    type = predefinedMedia.type
                    value = predefinedMedia.value
                    volume = predefinedMedia.volume
                    additionalProperties = predefinedMedia.additionalProperties.toMutableMap()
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
                 * Returns an immutable instance of [PredefinedMedia].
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
                fun build(): PredefinedMedia =
                    PredefinedMedia(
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
            fun validate(): PredefinedMedia = apply {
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

                return other is PredefinedMedia &&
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
                "PredefinedMedia{type=$type, value=$value, volume=$volume, additionalProperties=$additionalProperties}"
        }

        class MediaUrl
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
                 * Returns a mutable builder for constructing an instance of [MediaUrl].
                 *
                 * The following fields are required:
                 * ```java
                 * .type()
                 * .value()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [MediaUrl]. */
            class Builder internal constructor() {

                private var type: JsonField<Type>? = null
                private var value: JsonField<String>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(mediaUrl: MediaUrl) = apply {
                    type = mediaUrl.type
                    value = mediaUrl.value
                    additionalProperties = mediaUrl.additionalProperties.toMutableMap()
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
                 * Returns an immutable instance of [MediaUrl].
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
                fun build(): MediaUrl =
                    MediaUrl(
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
            fun validate(): MediaUrl = apply {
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

                return other is MediaUrl &&
                    type == other.type &&
                    value == other.value &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(type, value, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "MediaUrl{type=$type, value=$value, additionalProperties=$additionalProperties}"
        }

        class MediaName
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
                 * Returns a mutable builder for constructing an instance of [MediaName].
                 *
                 * The following fields are required:
                 * ```java
                 * .type()
                 * .value()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [MediaName]. */
            class Builder internal constructor() {

                private var type: JsonField<Type>? = null
                private var value: JsonField<String>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(mediaName: MediaName) = apply {
                    type = mediaName.type
                    value = mediaName.value
                    additionalProperties = mediaName.additionalProperties.toMutableMap()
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
                 * Returns an immutable instance of [MediaName].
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
                fun build(): MediaName =
                    MediaName(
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
            fun validate(): MediaName = apply {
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

                return other is MediaName &&
                    type == other.type &&
                    value == other.value &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(type, value, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "MediaName{type=$type, value=$value, additionalProperties=$additionalProperties}"
        }
    }

    /**
     * Language hint for speech synthesis. Default is null (no hint). Set to `auto` for automatic
     * language detection. Used by Telnyx Ultra (`Telnyx.Ultra.*`), Telnyx Qwen3TTS
     * (`Telnyx.Qwen3TTS.*`) and MiniMax (`Minimax.*`) voices. The accepted values depend on the
     * voice, and a value the voice does not support is rejected with a `400`. Telnyx Ultra accepts
     * every listed value except `Afrikaans`, `Catalan`, `Chinese,Yue`, `Filipino`, `Nynorsk`,
     * `Persian` and `Slovenian`; `Georgian`, `Kannada`, `Malayalam` and `Tagalog` are accepted only
     * for Telnyx Ultra. Telnyx Qwen3TTS accepts `auto`, `Chinese`, `English`, `French`, `German`,
     * `Italian`, `Japanese`, `Korean`, `Portuguese`, `Russian` and `Spanish`. MiniMax accepts the
     * plain language names except `Bengali`, `Georgian`, `Gujarati`, `Kannada`, `Malayalam`,
     * `Marathi`, `Māori`, `Punjabi`, `Tagalog` and `Telugu`. For any other voice, the API accepts
     * every plain language name except the four that are Telnyx Ultra only; whether the hint has an
     * effect depends on the voice provider. The regional locales in this list are accepted only by
     * Telnyx Ultra voices; other voices reject them with a `400`. Supports dynamic variable
     * templates like `{{caller_language}}`, resolved from the assistant's dynamic variables at
     * fetch time.
     *
     * Only Telnyx Ultra voices additionally accept regional locales in `<base>-<REGION>` form
     * (`es-MX`, `en-GB`, `pt-BR`, …) — the regional locales Cartesia's Sonic 3 synthesis supports,
     * used to select an accent where the voice offers one. A regional value is matched
     * case-insensitively and with underscores normalized (`ES-mx` and `es_mx` both save as
     * `es-MX`); a value that is not a supported locale is rejected with a `400`. This list mirrors
     * the accepted regional locales; the plain names above stay accepted.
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

            @JvmField val BENGALI = of("Bengali")

            @JvmField val GEORGIAN = of("Georgian")

            @JvmField val GUJARATI = of("Gujarati")

            @JvmField val KANNADA = of("Kannada")

            @JvmField val MALAYALAM = of("Malayalam")

            @JvmField val MARATHI = of("Marathi")

            @JvmField val M_ORI = of("Māori")

            @JvmField val PUNJABI = of("Punjabi")

            @JvmField val TAGALOG = of("Tagalog")

            @JvmField val TELUGU = of("Telugu")

            @JvmField val BG_BG = of("bg-BG")

            @JvmField val BN_IN = of("bn-IN")

            @JvmField val CS_CZ = of("cs-CZ")

            @JvmField val DA_DK = of("da-DK")

            @JvmField val DE_DE = of("de-DE")

            @JvmField val EL_GR = of("el-GR")

            @JvmField val EN_AU = of("en-AU")

            @JvmField val EN_CA = of("en-CA")

            @JvmField val EN_GB = of("en-GB")

            @JvmField val EN_IE = of("en-IE")

            @JvmField val EN_IN = of("en-IN")

            @JvmField val EN_NZ = of("en-NZ")

            @JvmField val EN_SG = of("en-SG")

            @JvmField val EN_US = of("en-US")

            @JvmField val EN_ZA = of("en-ZA")

            @JvmField val ES_ES = of("es-ES")

            @JvmField val ES_MX = of("es-MX")

            @JvmField val ES_US = of("es-US")

            @JvmField val FI_FI = of("fi-FI")

            @JvmField val FR_CA = of("fr-CA")

            @JvmField val FR_FR = of("fr-FR")

            @JvmField val GU_IN = of("gu-IN")

            @JvmField val HE_IL = of("he-IL")

            @JvmField val HI_IN = of("hi-IN")

            @JvmField val HR_HR = of("hr-HR")

            @JvmField val HU_HU = of("hu-HU")

            @JvmField val ID_ID = of("id-ID")

            @JvmField val IT_IT = of("it-IT")

            @JvmField val JA_JP = of("ja-JP")

            @JvmField val KA_GE = of("ka-GE")

            @JvmField val KN_IN = of("kn-IN")

            @JvmField val KO_KR = of("ko-KR")

            @JvmField val ML_IN = of("ml-IN")

            @JvmField val MR_IN = of("mr-IN")

            @JvmField val MS_MY = of("ms-MY")

            @JvmField val NL_BE = of("nl-BE")

            @JvmField val NL_NL = of("nl-NL")

            @JvmField val NO_NO = of("no-NO")

            @JvmField val OR_IN = of("or-IN")

            @JvmField val PA_IN = of("pa-IN")

            @JvmField val PL_PL = of("pl-PL")

            @JvmField val PT_BR = of("pt-BR")

            @JvmField val PT_PT = of("pt-PT")

            @JvmField val RO_RO = of("ro-RO")

            @JvmField val RU_RU = of("ru-RU")

            @JvmField val SK_SK = of("sk-SK")

            @JvmField val SV_SE = of("sv-SE")

            @JvmField val TA_IN = of("ta-IN")

            @JvmField val TE_IN = of("te-IN")

            @JvmField val TH_TH = of("th-TH")

            @JvmField val TL_PH = of("tl-PH")

            @JvmField val TR_TR = of("tr-TR")

            @JvmField val UK_UA = of("uk-UA")

            @JvmField val UR_IN = of("ur-IN")

            @JvmField val VI_VN = of("vi-VN")

            @JvmField val ZH_CN = of("zh-CN")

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
            BENGALI,
            GEORGIAN,
            GUJARATI,
            KANNADA,
            MALAYALAM,
            MARATHI,
            M_ORI,
            PUNJABI,
            TAGALOG,
            TELUGU,
            BG_BG,
            BN_IN,
            CS_CZ,
            DA_DK,
            DE_DE,
            EL_GR,
            EN_AU,
            EN_CA,
            EN_GB,
            EN_IE,
            EN_IN,
            EN_NZ,
            EN_SG,
            EN_US,
            EN_ZA,
            ES_ES,
            ES_MX,
            ES_US,
            FI_FI,
            FR_CA,
            FR_FR,
            GU_IN,
            HE_IL,
            HI_IN,
            HR_HR,
            HU_HU,
            ID_ID,
            IT_IT,
            JA_JP,
            KA_GE,
            KN_IN,
            KO_KR,
            ML_IN,
            MR_IN,
            MS_MY,
            NL_BE,
            NL_NL,
            NO_NO,
            OR_IN,
            PA_IN,
            PL_PL,
            PT_BR,
            PT_PT,
            RO_RO,
            RU_RU,
            SK_SK,
            SV_SE,
            TA_IN,
            TE_IN,
            TH_TH,
            TL_PH,
            TR_TR,
            UK_UA,
            UR_IN,
            VI_VN,
            ZH_CN,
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
            BENGALI,
            GEORGIAN,
            GUJARATI,
            KANNADA,
            MALAYALAM,
            MARATHI,
            M_ORI,
            PUNJABI,
            TAGALOG,
            TELUGU,
            BG_BG,
            BN_IN,
            CS_CZ,
            DA_DK,
            DE_DE,
            EL_GR,
            EN_AU,
            EN_CA,
            EN_GB,
            EN_IE,
            EN_IN,
            EN_NZ,
            EN_SG,
            EN_US,
            EN_ZA,
            ES_ES,
            ES_MX,
            ES_US,
            FI_FI,
            FR_CA,
            FR_FR,
            GU_IN,
            HE_IL,
            HI_IN,
            HR_HR,
            HU_HU,
            ID_ID,
            IT_IT,
            JA_JP,
            KA_GE,
            KN_IN,
            KO_KR,
            ML_IN,
            MR_IN,
            MS_MY,
            NL_BE,
            NL_NL,
            NO_NO,
            OR_IN,
            PA_IN,
            PL_PL,
            PT_BR,
            PT_PT,
            RO_RO,
            RU_RU,
            SK_SK,
            SV_SE,
            TA_IN,
            TE_IN,
            TH_TH,
            TL_PH,
            TR_TR,
            UK_UA,
            UR_IN,
            VI_VN,
            ZH_CN,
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
                BENGALI -> Value.BENGALI
                GEORGIAN -> Value.GEORGIAN
                GUJARATI -> Value.GUJARATI
                KANNADA -> Value.KANNADA
                MALAYALAM -> Value.MALAYALAM
                MARATHI -> Value.MARATHI
                M_ORI -> Value.M_ORI
                PUNJABI -> Value.PUNJABI
                TAGALOG -> Value.TAGALOG
                TELUGU -> Value.TELUGU
                BG_BG -> Value.BG_BG
                BN_IN -> Value.BN_IN
                CS_CZ -> Value.CS_CZ
                DA_DK -> Value.DA_DK
                DE_DE -> Value.DE_DE
                EL_GR -> Value.EL_GR
                EN_AU -> Value.EN_AU
                EN_CA -> Value.EN_CA
                EN_GB -> Value.EN_GB
                EN_IE -> Value.EN_IE
                EN_IN -> Value.EN_IN
                EN_NZ -> Value.EN_NZ
                EN_SG -> Value.EN_SG
                EN_US -> Value.EN_US
                EN_ZA -> Value.EN_ZA
                ES_ES -> Value.ES_ES
                ES_MX -> Value.ES_MX
                ES_US -> Value.ES_US
                FI_FI -> Value.FI_FI
                FR_CA -> Value.FR_CA
                FR_FR -> Value.FR_FR
                GU_IN -> Value.GU_IN
                HE_IL -> Value.HE_IL
                HI_IN -> Value.HI_IN
                HR_HR -> Value.HR_HR
                HU_HU -> Value.HU_HU
                ID_ID -> Value.ID_ID
                IT_IT -> Value.IT_IT
                JA_JP -> Value.JA_JP
                KA_GE -> Value.KA_GE
                KN_IN -> Value.KN_IN
                KO_KR -> Value.KO_KR
                ML_IN -> Value.ML_IN
                MR_IN -> Value.MR_IN
                MS_MY -> Value.MS_MY
                NL_BE -> Value.NL_BE
                NL_NL -> Value.NL_NL
                NO_NO -> Value.NO_NO
                OR_IN -> Value.OR_IN
                PA_IN -> Value.PA_IN
                PL_PL -> Value.PL_PL
                PT_BR -> Value.PT_BR
                PT_PT -> Value.PT_PT
                RO_RO -> Value.RO_RO
                RU_RU -> Value.RU_RU
                SK_SK -> Value.SK_SK
                SV_SE -> Value.SV_SE
                TA_IN -> Value.TA_IN
                TE_IN -> Value.TE_IN
                TH_TH -> Value.TH_TH
                TL_PH -> Value.TL_PH
                TR_TR -> Value.TR_TR
                UK_UA -> Value.UK_UA
                UR_IN -> Value.UR_IN
                VI_VN -> Value.VI_VN
                ZH_CN -> Value.ZH_CN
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
                BENGALI -> Known.BENGALI
                GEORGIAN -> Known.GEORGIAN
                GUJARATI -> Known.GUJARATI
                KANNADA -> Known.KANNADA
                MALAYALAM -> Known.MALAYALAM
                MARATHI -> Known.MARATHI
                M_ORI -> Known.M_ORI
                PUNJABI -> Known.PUNJABI
                TAGALOG -> Known.TAGALOG
                TELUGU -> Known.TELUGU
                BG_BG -> Known.BG_BG
                BN_IN -> Known.BN_IN
                CS_CZ -> Known.CS_CZ
                DA_DK -> Known.DA_DK
                DE_DE -> Known.DE_DE
                EL_GR -> Known.EL_GR
                EN_AU -> Known.EN_AU
                EN_CA -> Known.EN_CA
                EN_GB -> Known.EN_GB
                EN_IE -> Known.EN_IE
                EN_IN -> Known.EN_IN
                EN_NZ -> Known.EN_NZ
                EN_SG -> Known.EN_SG
                EN_US -> Known.EN_US
                EN_ZA -> Known.EN_ZA
                ES_ES -> Known.ES_ES
                ES_MX -> Known.ES_MX
                ES_US -> Known.ES_US
                FI_FI -> Known.FI_FI
                FR_CA -> Known.FR_CA
                FR_FR -> Known.FR_FR
                GU_IN -> Known.GU_IN
                HE_IL -> Known.HE_IL
                HI_IN -> Known.HI_IN
                HR_HR -> Known.HR_HR
                HU_HU -> Known.HU_HU
                ID_ID -> Known.ID_ID
                IT_IT -> Known.IT_IT
                JA_JP -> Known.JA_JP
                KA_GE -> Known.KA_GE
                KN_IN -> Known.KN_IN
                KO_KR -> Known.KO_KR
                ML_IN -> Known.ML_IN
                MR_IN -> Known.MR_IN
                MS_MY -> Known.MS_MY
                NL_BE -> Known.NL_BE
                NL_NL -> Known.NL_NL
                NO_NO -> Known.NO_NO
                OR_IN -> Known.OR_IN
                PA_IN -> Known.PA_IN
                PL_PL -> Known.PL_PL
                PT_BR -> Known.PT_BR
                PT_PT -> Known.PT_PT
                RO_RO -> Known.RO_RO
                RU_RU -> Known.RU_RU
                SK_SK -> Known.SK_SK
                SV_SE -> Known.SV_SE
                TA_IN -> Known.TA_IN
                TE_IN -> Known.TE_IN
                TH_TH -> Known.TH_TH
                TL_PH -> Known.TL_PH
                TR_TR -> Known.TR_TR
                UK_UA -> Known.UK_UA
                UR_IN -> Known.UR_IN
                VI_VN -> Known.VI_VN
                ZH_CN -> Known.ZH_CN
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
     * Voice settings the assistant switches to when the caller's language is detected. Fields left
     * unset are inherited from the parent voice_settings.
     */
    class LanguageVoice
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val language: JsonField<String>,
        private val voice: JsonField<String>,
        private val apiKeyRef: JsonField<String>,
        private val expressiveMode: JsonField<Boolean>,
        private val languageBoost: JsonField<LanguageBoost>,
        private val region: JsonField<Region>,
        private val repetitionPenalty: JsonField<Double>,
        private val similarityBoost: JsonField<Double>,
        private val style: JsonField<Double>,
        private val temperature: JsonField<Double>,
        private val topP: JsonField<Double>,
        private val useSpeakerBoost: JsonField<Boolean>,
        private val voiceSpeed: JsonField<Double>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("language")
            @ExcludeMissing
            language: JsonField<String> = JsonMissing.of(),
            @JsonProperty("voice") @ExcludeMissing voice: JsonField<String> = JsonMissing.of(),
            @JsonProperty("api_key_ref")
            @ExcludeMissing
            apiKeyRef: JsonField<String> = JsonMissing.of(),
            @JsonProperty("expressive_mode")
            @ExcludeMissing
            expressiveMode: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("language_boost")
            @ExcludeMissing
            languageBoost: JsonField<LanguageBoost> = JsonMissing.of(),
            @JsonProperty("region") @ExcludeMissing region: JsonField<Region> = JsonMissing.of(),
            @JsonProperty("repetition_penalty")
            @ExcludeMissing
            repetitionPenalty: JsonField<Double> = JsonMissing.of(),
            @JsonProperty("similarity_boost")
            @ExcludeMissing
            similarityBoost: JsonField<Double> = JsonMissing.of(),
            @JsonProperty("style") @ExcludeMissing style: JsonField<Double> = JsonMissing.of(),
            @JsonProperty("temperature")
            @ExcludeMissing
            temperature: JsonField<Double> = JsonMissing.of(),
            @JsonProperty("top_p") @ExcludeMissing topP: JsonField<Double> = JsonMissing.of(),
            @JsonProperty("use_speaker_boost")
            @ExcludeMissing
            useSpeakerBoost: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("voice_speed")
            @ExcludeMissing
            voiceSpeed: JsonField<Double> = JsonMissing.of(),
        ) : this(
            language,
            voice,
            apiKeyRef,
            expressiveMode,
            languageBoost,
            region,
            repetitionPenalty,
            similarityBoost,
            style,
            temperature,
            topP,
            useSpeakerBoost,
            voiceSpeed,
            mutableMapOf(),
        )

        /**
         * Two-letter ISO 639-1 code of the detected language this entry applies to (e.g. `es`).
         * Also the synthesis language for Soniox and AssemblyAI voices.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun language(): String = language.getRequired("language")

        /**
         * Voice to speak with, in the same format as voice_settings.voice. Cannot use OpenAI Live,
         * PersonaPlex, NemotronLabs VoiceChat, or Grok voices.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun voice(): String = voice.getRequired("voice")

        /**
         * The `identifier` for an integration secret that refers to this entry's voice provider API
         * key, when the entry uses a different provider key than the parent voice settings. Blank
         * or null inherits the parent key.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun apiKeyRef(): Optional<String> = apiKeyRef.getOptional("api_key_ref")

        /**
         * Expressive Mode for the entry's voice, as in voice_settings.expressive_mode. Only
         * supported for Telnyx Ultra and xAI voices.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun expressiveMode(): Optional<Boolean> = expressiveMode.getOptional("expressive_mode")

        /**
         * Language boost for the entry's voice. The accepted values depend on the entry's voice
         * (the common set below is the superset; the API rejects a value the entry's voice does not
         * accept). Set to `auto` for automatic language detection. Dynamic variable templates are
         * only supported on the assistant-level `voice_settings.language_boost`, not on an entry.
         *
         * The plain language names here are the common superset; the regional locales in this list
         * are accepted only when the entry's voice is a Telnyx Ultra voice (`Telnyx.Ultra.*`),
         * which also accepts them in `<base>-<REGION>` form (`es-MX`, `en-GB`, …), canonicalized
         * the same way as the parent `voice_settings.language_boost`.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun languageBoost(): Optional<LanguageBoost> = languageBoost.getOptional("language_boost")

        /**
         * ElevenLabs data residency stack that this entry's `api_key_ref` belongs to: `global` or a
         * two-letter region code (e.g. `eu`). Requires the entry's own `api_key_ref`.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun region(): Optional<Region> = region.getOptional("region")

        /**
         * Repetition penalty for the entry's voice; values must be at least 1.0 and at most 2.0.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun repetitionPenalty(): Optional<Double> =
            repetitionPenalty.getOptional("repetition_penalty")

        /**
         * Similarity boost for the entry's voice, as in voice_settings.similarity_boost.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun similarityBoost(): Optional<Double> = similarityBoost.getOptional("similarity_boost")

        /**
         * Style exaggeration for the entry's voice, as in voice_settings.style.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun style(): Optional<Double> = style.getOptional("style")

        /**
         * Stability of the entry's voice, as in voice_settings.temperature.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun temperature(): Optional<Double> = temperature.getOptional("temperature")

        /**
         * Top-p sampling for the entry's voice; values must be greater than 0 and at most 1.0.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun topP(): Optional<Double> = topP.getOptional("top_p")

        /**
         * Speaker boost for the entry's voice, as in voice_settings.use_speaker_boost.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun useSpeakerBoost(): Optional<Boolean> = useSpeakerBoost.getOptional("use_speaker_boost")

        /**
         * The speed of the voice; unset entries inherit the parent voice_speed. Values must be
         * greater than 0 and at most 2.0.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun voiceSpeed(): Optional<Double> = voiceSpeed.getOptional("voice_speed")

        /**
         * Returns the raw JSON value of [language].
         *
         * Unlike [language], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("language") @ExcludeMissing fun _language(): JsonField<String> = language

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
         * Returns the raw JSON value of [expressiveMode].
         *
         * Unlike [expressiveMode], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("expressive_mode")
        @ExcludeMissing
        fun _expressiveMode(): JsonField<Boolean> = expressiveMode

        /**
         * Returns the raw JSON value of [languageBoost].
         *
         * Unlike [languageBoost], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("language_boost")
        @ExcludeMissing
        fun _languageBoost(): JsonField<LanguageBoost> = languageBoost

        /**
         * Returns the raw JSON value of [region].
         *
         * Unlike [region], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("region") @ExcludeMissing fun _region(): JsonField<Region> = region

        /**
         * Returns the raw JSON value of [repetitionPenalty].
         *
         * Unlike [repetitionPenalty], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("repetition_penalty")
        @ExcludeMissing
        fun _repetitionPenalty(): JsonField<Double> = repetitionPenalty

        /**
         * Returns the raw JSON value of [similarityBoost].
         *
         * Unlike [similarityBoost], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("similarity_boost")
        @ExcludeMissing
        fun _similarityBoost(): JsonField<Double> = similarityBoost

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
        @JsonProperty("temperature")
        @ExcludeMissing
        fun _temperature(): JsonField<Double> = temperature

        /**
         * Returns the raw JSON value of [topP].
         *
         * Unlike [topP], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("top_p") @ExcludeMissing fun _topP(): JsonField<Double> = topP

        /**
         * Returns the raw JSON value of [useSpeakerBoost].
         *
         * Unlike [useSpeakerBoost], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("use_speaker_boost")
        @ExcludeMissing
        fun _useSpeakerBoost(): JsonField<Boolean> = useSpeakerBoost

        /**
         * Returns the raw JSON value of [voiceSpeed].
         *
         * Unlike [voiceSpeed], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("voice_speed")
        @ExcludeMissing
        fun _voiceSpeed(): JsonField<Double> = voiceSpeed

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
             * Returns a mutable builder for constructing an instance of [LanguageVoice].
             *
             * The following fields are required:
             * ```java
             * .language()
             * .voice()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [LanguageVoice]. */
        class Builder internal constructor() {

            private var language: JsonField<String>? = null
            private var voice: JsonField<String>? = null
            private var apiKeyRef: JsonField<String> = JsonMissing.of()
            private var expressiveMode: JsonField<Boolean> = JsonMissing.of()
            private var languageBoost: JsonField<LanguageBoost> = JsonMissing.of()
            private var region: JsonField<Region> = JsonMissing.of()
            private var repetitionPenalty: JsonField<Double> = JsonMissing.of()
            private var similarityBoost: JsonField<Double> = JsonMissing.of()
            private var style: JsonField<Double> = JsonMissing.of()
            private var temperature: JsonField<Double> = JsonMissing.of()
            private var topP: JsonField<Double> = JsonMissing.of()
            private var useSpeakerBoost: JsonField<Boolean> = JsonMissing.of()
            private var voiceSpeed: JsonField<Double> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(languageVoice: LanguageVoice) = apply {
                language = languageVoice.language
                voice = languageVoice.voice
                apiKeyRef = languageVoice.apiKeyRef
                expressiveMode = languageVoice.expressiveMode
                languageBoost = languageVoice.languageBoost
                region = languageVoice.region
                repetitionPenalty = languageVoice.repetitionPenalty
                similarityBoost = languageVoice.similarityBoost
                style = languageVoice.style
                temperature = languageVoice.temperature
                topP = languageVoice.topP
                useSpeakerBoost = languageVoice.useSpeakerBoost
                voiceSpeed = languageVoice.voiceSpeed
                additionalProperties = languageVoice.additionalProperties.toMutableMap()
            }

            /**
             * Two-letter ISO 639-1 code of the detected language this entry applies to (e.g. `es`).
             * Also the synthesis language for Soniox and AssemblyAI voices.
             */
            fun language(language: String) = language(JsonField.of(language))

            /**
             * Sets [Builder.language] to an arbitrary JSON value.
             *
             * You should usually call [Builder.language] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun language(language: JsonField<String>) = apply { this.language = language }

            /**
             * Voice to speak with, in the same format as voice_settings.voice. Cannot use OpenAI
             * Live, PersonaPlex, NemotronLabs VoiceChat, or Grok voices.
             */
            fun voice(voice: String) = voice(JsonField.of(voice))

            /**
             * Sets [Builder.voice] to an arbitrary JSON value.
             *
             * You should usually call [Builder.voice] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun voice(voice: JsonField<String>) = apply { this.voice = voice }

            /**
             * The `identifier` for an integration secret that refers to this entry's voice provider
             * API key, when the entry uses a different provider key than the parent voice settings.
             * Blank or null inherits the parent key.
             */
            fun apiKeyRef(apiKeyRef: String?) = apiKeyRef(JsonField.ofNullable(apiKeyRef))

            /** Alias for calling [Builder.apiKeyRef] with `apiKeyRef.orElse(null)`. */
            fun apiKeyRef(apiKeyRef: Optional<String>) = apiKeyRef(apiKeyRef.getOrNull())

            /**
             * Sets [Builder.apiKeyRef] to an arbitrary JSON value.
             *
             * You should usually call [Builder.apiKeyRef] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun apiKeyRef(apiKeyRef: JsonField<String>) = apply { this.apiKeyRef = apiKeyRef }

            /**
             * Expressive Mode for the entry's voice, as in voice_settings.expressive_mode. Only
             * supported for Telnyx Ultra and xAI voices.
             */
            fun expressiveMode(expressiveMode: Boolean?) =
                expressiveMode(JsonField.ofNullable(expressiveMode))

            /**
             * Alias for [Builder.expressiveMode].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun expressiveMode(expressiveMode: Boolean) = expressiveMode(expressiveMode as Boolean?)

            /** Alias for calling [Builder.expressiveMode] with `expressiveMode.orElse(null)`. */
            fun expressiveMode(expressiveMode: Optional<Boolean>) =
                expressiveMode(expressiveMode.getOrNull())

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
             * Language boost for the entry's voice. The accepted values depend on the entry's voice
             * (the common set below is the superset; the API rejects a value the entry's voice does
             * not accept). Set to `auto` for automatic language detection. Dynamic variable
             * templates are only supported on the assistant-level `voice_settings.language_boost`,
             * not on an entry.
             *
             * The plain language names here are the common superset; the regional locales in this
             * list are accepted only when the entry's voice is a Telnyx Ultra voice
             * (`Telnyx.Ultra.*`), which also accepts them in `<base>-<REGION>` form (`es-MX`,
             * `en-GB`, …), canonicalized the same way as the parent
             * `voice_settings.language_boost`.
             */
            fun languageBoost(languageBoost: LanguageBoost?) =
                languageBoost(JsonField.ofNullable(languageBoost))

            /** Alias for calling [Builder.languageBoost] with `languageBoost.orElse(null)`. */
            fun languageBoost(languageBoost: Optional<LanguageBoost>) =
                languageBoost(languageBoost.getOrNull())

            /**
             * Sets [Builder.languageBoost] to an arbitrary JSON value.
             *
             * You should usually call [Builder.languageBoost] with a well-typed [LanguageBoost]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun languageBoost(languageBoost: JsonField<LanguageBoost>) = apply {
                this.languageBoost = languageBoost
            }

            /**
             * ElevenLabs data residency stack that this entry's `api_key_ref` belongs to: `global`
             * or a two-letter region code (e.g. `eu`). Requires the entry's own `api_key_ref`.
             */
            fun region(region: Region) = region(JsonField.of(region))

            /**
             * Sets [Builder.region] to an arbitrary JSON value.
             *
             * You should usually call [Builder.region] with a well-typed [Region] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun region(region: JsonField<Region>) = apply { this.region = region }

            /**
             * Sets [region] to an arbitrary [String].
             *
             * You should usually call [region] with a well-typed [Region] constant instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun region(value: String) = region(Region.of(value))

            /**
             * Repetition penalty for the entry's voice; values must be at least 1.0 and at most
             * 2.0.
             */
            fun repetitionPenalty(repetitionPenalty: Double?) =
                repetitionPenalty(JsonField.ofNullable(repetitionPenalty))

            /**
             * Alias for [Builder.repetitionPenalty].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun repetitionPenalty(repetitionPenalty: Double) =
                repetitionPenalty(repetitionPenalty as Double?)

            /**
             * Alias for calling [Builder.repetitionPenalty] with `repetitionPenalty.orElse(null)`.
             */
            fun repetitionPenalty(repetitionPenalty: Optional<Double>) =
                repetitionPenalty(repetitionPenalty.getOrNull())

            /**
             * Sets [Builder.repetitionPenalty] to an arbitrary JSON value.
             *
             * You should usually call [Builder.repetitionPenalty] with a well-typed [Double] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun repetitionPenalty(repetitionPenalty: JsonField<Double>) = apply {
                this.repetitionPenalty = repetitionPenalty
            }

            /** Similarity boost for the entry's voice, as in voice_settings.similarity_boost. */
            fun similarityBoost(similarityBoost: Double?) =
                similarityBoost(JsonField.ofNullable(similarityBoost))

            /**
             * Alias for [Builder.similarityBoost].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun similarityBoost(similarityBoost: Double) =
                similarityBoost(similarityBoost as Double?)

            /** Alias for calling [Builder.similarityBoost] with `similarityBoost.orElse(null)`. */
            fun similarityBoost(similarityBoost: Optional<Double>) =
                similarityBoost(similarityBoost.getOrNull())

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

            /** Style exaggeration for the entry's voice, as in voice_settings.style. */
            fun style(style: Double?) = style(JsonField.ofNullable(style))

            /**
             * Alias for [Builder.style].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun style(style: Double) = style(style as Double?)

            /** Alias for calling [Builder.style] with `style.orElse(null)`. */
            fun style(style: Optional<Double>) = style(style.getOrNull())

            /**
             * Sets [Builder.style] to an arbitrary JSON value.
             *
             * You should usually call [Builder.style] with a well-typed [Double] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun style(style: JsonField<Double>) = apply { this.style = style }

            /** Stability of the entry's voice, as in voice_settings.temperature. */
            fun temperature(temperature: Double?) = temperature(JsonField.ofNullable(temperature))

            /**
             * Alias for [Builder.temperature].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun temperature(temperature: Double) = temperature(temperature as Double?)

            /** Alias for calling [Builder.temperature] with `temperature.orElse(null)`. */
            fun temperature(temperature: Optional<Double>) = temperature(temperature.getOrNull())

            /**
             * Sets [Builder.temperature] to an arbitrary JSON value.
             *
             * You should usually call [Builder.temperature] with a well-typed [Double] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun temperature(temperature: JsonField<Double>) = apply {
                this.temperature = temperature
            }

            /**
             * Top-p sampling for the entry's voice; values must be greater than 0 and at most 1.0.
             */
            fun topP(topP: Double?) = topP(JsonField.ofNullable(topP))

            /**
             * Alias for [Builder.topP].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun topP(topP: Double) = topP(topP as Double?)

            /** Alias for calling [Builder.topP] with `topP.orElse(null)`. */
            fun topP(topP: Optional<Double>) = topP(topP.getOrNull())

            /**
             * Sets [Builder.topP] to an arbitrary JSON value.
             *
             * You should usually call [Builder.topP] with a well-typed [Double] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun topP(topP: JsonField<Double>) = apply { this.topP = topP }

            /** Speaker boost for the entry's voice, as in voice_settings.use_speaker_boost. */
            fun useSpeakerBoost(useSpeakerBoost: Boolean?) =
                useSpeakerBoost(JsonField.ofNullable(useSpeakerBoost))

            /**
             * Alias for [Builder.useSpeakerBoost].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun useSpeakerBoost(useSpeakerBoost: Boolean) =
                useSpeakerBoost(useSpeakerBoost as Boolean?)

            /** Alias for calling [Builder.useSpeakerBoost] with `useSpeakerBoost.orElse(null)`. */
            fun useSpeakerBoost(useSpeakerBoost: Optional<Boolean>) =
                useSpeakerBoost(useSpeakerBoost.getOrNull())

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
             * The speed of the voice; unset entries inherit the parent voice_speed. Values must be
             * greater than 0 and at most 2.0.
             */
            fun voiceSpeed(voiceSpeed: Double?) = voiceSpeed(JsonField.ofNullable(voiceSpeed))

            /**
             * Alias for [Builder.voiceSpeed].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun voiceSpeed(voiceSpeed: Double) = voiceSpeed(voiceSpeed as Double?)

            /** Alias for calling [Builder.voiceSpeed] with `voiceSpeed.orElse(null)`. */
            fun voiceSpeed(voiceSpeed: Optional<Double>) = voiceSpeed(voiceSpeed.getOrNull())

            /**
             * Sets [Builder.voiceSpeed] to an arbitrary JSON value.
             *
             * You should usually call [Builder.voiceSpeed] with a well-typed [Double] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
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
             * Returns an immutable instance of [LanguageVoice].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .language()
             * .voice()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): LanguageVoice =
                LanguageVoice(
                    checkRequired("language", language),
                    checkRequired("voice", voice),
                    apiKeyRef,
                    expressiveMode,
                    languageBoost,
                    region,
                    repetitionPenalty,
                    similarityBoost,
                    style,
                    temperature,
                    topP,
                    useSpeakerBoost,
                    voiceSpeed,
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
        fun validate(): LanguageVoice = apply {
            if (validated) {
                return@apply
            }

            language()
            voice()
            apiKeyRef()
            expressiveMode()
            languageBoost().ifPresent { it.validate() }
            region()
            repetitionPenalty()
            similarityBoost()
            style()
            temperature()
            topP()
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
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            (if (language.asKnown().isPresent) 1 else 0) +
                (if (voice.asKnown().isPresent) 1 else 0) +
                (if (apiKeyRef.asKnown().isPresent) 1 else 0) +
                (if (expressiveMode.asKnown().isPresent) 1 else 0) +
                (languageBoost.asKnown().getOrNull()?.validity() ?: 0) +
                (if (region.asKnown().isPresent) 1 else 0) +
                (if (repetitionPenalty.asKnown().isPresent) 1 else 0) +
                (if (similarityBoost.asKnown().isPresent) 1 else 0) +
                (if (style.asKnown().isPresent) 1 else 0) +
                (if (temperature.asKnown().isPresent) 1 else 0) +
                (if (topP.asKnown().isPresent) 1 else 0) +
                (if (useSpeakerBoost.asKnown().isPresent) 1 else 0) +
                (if (voiceSpeed.asKnown().isPresent) 1 else 0)

        /**
         * Language boost for the entry's voice. The accepted values depend on the entry's voice
         * (the common set below is the superset; the API rejects a value the entry's voice does not
         * accept). Set to `auto` for automatic language detection. Dynamic variable templates are
         * only supported on the assistant-level `voice_settings.language_boost`, not on an entry.
         *
         * The plain language names here are the common superset; the regional locales in this list
         * are accepted only when the entry's voice is a Telnyx Ultra voice (`Telnyx.Ultra.*`),
         * which also accepts them in `<base>-<REGION>` form (`es-MX`, `en-GB`, …), canonicalized
         * the same way as the parent `voice_settings.language_boost`.
         */
        class LanguageBoost @JsonCreator private constructor(private val value: JsonField<String>) :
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

                @JvmField val AUTO = of("auto")

                @JvmField val AFRIKAANS = of("Afrikaans")

                @JvmField val ARABIC = of("Arabic")

                @JvmField val BENGALI = of("Bengali")

                @JvmField val BULGARIAN = of("Bulgarian")

                @JvmField val CATALAN = of("Catalan")

                @JvmField val CHINESE = of("Chinese")

                @JvmField val CHINESE_YUE = of("Chinese,Yue")

                @JvmField val CROATIAN = of("Croatian")

                @JvmField val CZECH = of("Czech")

                @JvmField val DANISH = of("Danish")

                @JvmField val DUTCH = of("Dutch")

                @JvmField val ENGLISH = of("English")

                @JvmField val FILIPINO = of("Filipino")

                @JvmField val FINNISH = of("Finnish")

                @JvmField val FRENCH = of("French")

                @JvmField val GEORGIAN = of("Georgian")

                @JvmField val GERMAN = of("German")

                @JvmField val GREEK = of("Greek")

                @JvmField val GUJARATI = of("Gujarati")

                @JvmField val HEBREW = of("Hebrew")

                @JvmField val HINDI = of("Hindi")

                @JvmField val HUNGARIAN = of("Hungarian")

                @JvmField val INDONESIAN = of("Indonesian")

                @JvmField val ITALIAN = of("Italian")

                @JvmField val JAPANESE = of("Japanese")

                @JvmField val KANNADA = of("Kannada")

                @JvmField val KOREAN = of("Korean")

                @JvmField val MALAY = of("Malay")

                @JvmField val MALAYALAM = of("Malayalam")

                @JvmField val MARATHI = of("Marathi")

                @JvmField val M_ORI = of("Māori")

                @JvmField val NORWEGIAN = of("Norwegian")

                @JvmField val NYNORSK = of("Nynorsk")

                @JvmField val PERSIAN = of("Persian")

                @JvmField val POLISH = of("Polish")

                @JvmField val PORTUGUESE = of("Portuguese")

                @JvmField val PUNJABI = of("Punjabi")

                @JvmField val ROMANIAN = of("Romanian")

                @JvmField val RUSSIAN = of("Russian")

                @JvmField val SLOVAK = of("Slovak")

                @JvmField val SLOVENIAN = of("Slovenian")

                @JvmField val SPANISH = of("Spanish")

                @JvmField val SWEDISH = of("Swedish")

                @JvmField val TAGALOG = of("Tagalog")

                @JvmField val TAMIL = of("Tamil")

                @JvmField val TELUGU = of("Telugu")

                @JvmField val THAI = of("Thai")

                @JvmField val TURKISH = of("Turkish")

                @JvmField val UKRAINIAN = of("Ukrainian")

                @JvmField val VIETNAMESE = of("Vietnamese")

                @JvmField val BG_BG = of("bg-BG")

                @JvmField val BN_IN = of("bn-IN")

                @JvmField val CS_CZ = of("cs-CZ")

                @JvmField val DA_DK = of("da-DK")

                @JvmField val DE_DE = of("de-DE")

                @JvmField val EL_GR = of("el-GR")

                @JvmField val EN_AU = of("en-AU")

                @JvmField val EN_CA = of("en-CA")

                @JvmField val EN_GB = of("en-GB")

                @JvmField val EN_IE = of("en-IE")

                @JvmField val EN_IN = of("en-IN")

                @JvmField val EN_NZ = of("en-NZ")

                @JvmField val EN_SG = of("en-SG")

                @JvmField val EN_US = of("en-US")

                @JvmField val EN_ZA = of("en-ZA")

                @JvmField val ES_ES = of("es-ES")

                @JvmField val ES_MX = of("es-MX")

                @JvmField val ES_US = of("es-US")

                @JvmField val FI_FI = of("fi-FI")

                @JvmField val FR_CA = of("fr-CA")

                @JvmField val FR_FR = of("fr-FR")

                @JvmField val GU_IN = of("gu-IN")

                @JvmField val HE_IL = of("he-IL")

                @JvmField val HI_IN = of("hi-IN")

                @JvmField val HR_HR = of("hr-HR")

                @JvmField val HU_HU = of("hu-HU")

                @JvmField val ID_ID = of("id-ID")

                @JvmField val IT_IT = of("it-IT")

                @JvmField val JA_JP = of("ja-JP")

                @JvmField val KA_GE = of("ka-GE")

                @JvmField val KN_IN = of("kn-IN")

                @JvmField val KO_KR = of("ko-KR")

                @JvmField val ML_IN = of("ml-IN")

                @JvmField val MR_IN = of("mr-IN")

                @JvmField val MS_MY = of("ms-MY")

                @JvmField val NL_BE = of("nl-BE")

                @JvmField val NL_NL = of("nl-NL")

                @JvmField val NO_NO = of("no-NO")

                @JvmField val OR_IN = of("or-IN")

                @JvmField val PA_IN = of("pa-IN")

                @JvmField val PL_PL = of("pl-PL")

                @JvmField val PT_BR = of("pt-BR")

                @JvmField val PT_PT = of("pt-PT")

                @JvmField val RO_RO = of("ro-RO")

                @JvmField val RU_RU = of("ru-RU")

                @JvmField val SK_SK = of("sk-SK")

                @JvmField val SV_SE = of("sv-SE")

                @JvmField val TA_IN = of("ta-IN")

                @JvmField val TE_IN = of("te-IN")

                @JvmField val TH_TH = of("th-TH")

                @JvmField val TL_PH = of("tl-PH")

                @JvmField val TR_TR = of("tr-TR")

                @JvmField val UK_UA = of("uk-UA")

                @JvmField val UR_IN = of("ur-IN")

                @JvmField val VI_VN = of("vi-VN")

                @JvmField val ZH_CN = of("zh-CN")

                @JvmStatic fun of(value: String) = LanguageBoost(JsonField.of(value))
            }

            /** An enum containing [LanguageBoost]'s known values. */
            enum class Known {
                AUTO,
                AFRIKAANS,
                ARABIC,
                BENGALI,
                BULGARIAN,
                CATALAN,
                CHINESE,
                CHINESE_YUE,
                CROATIAN,
                CZECH,
                DANISH,
                DUTCH,
                ENGLISH,
                FILIPINO,
                FINNISH,
                FRENCH,
                GEORGIAN,
                GERMAN,
                GREEK,
                GUJARATI,
                HEBREW,
                HINDI,
                HUNGARIAN,
                INDONESIAN,
                ITALIAN,
                JAPANESE,
                KANNADA,
                KOREAN,
                MALAY,
                MALAYALAM,
                MARATHI,
                M_ORI,
                NORWEGIAN,
                NYNORSK,
                PERSIAN,
                POLISH,
                PORTUGUESE,
                PUNJABI,
                ROMANIAN,
                RUSSIAN,
                SLOVAK,
                SLOVENIAN,
                SPANISH,
                SWEDISH,
                TAGALOG,
                TAMIL,
                TELUGU,
                THAI,
                TURKISH,
                UKRAINIAN,
                VIETNAMESE,
                BG_BG,
                BN_IN,
                CS_CZ,
                DA_DK,
                DE_DE,
                EL_GR,
                EN_AU,
                EN_CA,
                EN_GB,
                EN_IE,
                EN_IN,
                EN_NZ,
                EN_SG,
                EN_US,
                EN_ZA,
                ES_ES,
                ES_MX,
                ES_US,
                FI_FI,
                FR_CA,
                FR_FR,
                GU_IN,
                HE_IL,
                HI_IN,
                HR_HR,
                HU_HU,
                ID_ID,
                IT_IT,
                JA_JP,
                KA_GE,
                KN_IN,
                KO_KR,
                ML_IN,
                MR_IN,
                MS_MY,
                NL_BE,
                NL_NL,
                NO_NO,
                OR_IN,
                PA_IN,
                PL_PL,
                PT_BR,
                PT_PT,
                RO_RO,
                RU_RU,
                SK_SK,
                SV_SE,
                TA_IN,
                TE_IN,
                TH_TH,
                TL_PH,
                TR_TR,
                UK_UA,
                UR_IN,
                VI_VN,
                ZH_CN,
            }

            /**
             * An enum containing [LanguageBoost]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [LanguageBoost] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                AUTO,
                AFRIKAANS,
                ARABIC,
                BENGALI,
                BULGARIAN,
                CATALAN,
                CHINESE,
                CHINESE_YUE,
                CROATIAN,
                CZECH,
                DANISH,
                DUTCH,
                ENGLISH,
                FILIPINO,
                FINNISH,
                FRENCH,
                GEORGIAN,
                GERMAN,
                GREEK,
                GUJARATI,
                HEBREW,
                HINDI,
                HUNGARIAN,
                INDONESIAN,
                ITALIAN,
                JAPANESE,
                KANNADA,
                KOREAN,
                MALAY,
                MALAYALAM,
                MARATHI,
                M_ORI,
                NORWEGIAN,
                NYNORSK,
                PERSIAN,
                POLISH,
                PORTUGUESE,
                PUNJABI,
                ROMANIAN,
                RUSSIAN,
                SLOVAK,
                SLOVENIAN,
                SPANISH,
                SWEDISH,
                TAGALOG,
                TAMIL,
                TELUGU,
                THAI,
                TURKISH,
                UKRAINIAN,
                VIETNAMESE,
                BG_BG,
                BN_IN,
                CS_CZ,
                DA_DK,
                DE_DE,
                EL_GR,
                EN_AU,
                EN_CA,
                EN_GB,
                EN_IE,
                EN_IN,
                EN_NZ,
                EN_SG,
                EN_US,
                EN_ZA,
                ES_ES,
                ES_MX,
                ES_US,
                FI_FI,
                FR_CA,
                FR_FR,
                GU_IN,
                HE_IL,
                HI_IN,
                HR_HR,
                HU_HU,
                ID_ID,
                IT_IT,
                JA_JP,
                KA_GE,
                KN_IN,
                KO_KR,
                ML_IN,
                MR_IN,
                MS_MY,
                NL_BE,
                NL_NL,
                NO_NO,
                OR_IN,
                PA_IN,
                PL_PL,
                PT_BR,
                PT_PT,
                RO_RO,
                RU_RU,
                SK_SK,
                SV_SE,
                TA_IN,
                TE_IN,
                TH_TH,
                TL_PH,
                TR_TR,
                UK_UA,
                UR_IN,
                VI_VN,
                ZH_CN,
                /**
                 * An enum member indicating that [LanguageBoost] was instantiated with an unknown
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
                    AUTO -> Value.AUTO
                    AFRIKAANS -> Value.AFRIKAANS
                    ARABIC -> Value.ARABIC
                    BENGALI -> Value.BENGALI
                    BULGARIAN -> Value.BULGARIAN
                    CATALAN -> Value.CATALAN
                    CHINESE -> Value.CHINESE
                    CHINESE_YUE -> Value.CHINESE_YUE
                    CROATIAN -> Value.CROATIAN
                    CZECH -> Value.CZECH
                    DANISH -> Value.DANISH
                    DUTCH -> Value.DUTCH
                    ENGLISH -> Value.ENGLISH
                    FILIPINO -> Value.FILIPINO
                    FINNISH -> Value.FINNISH
                    FRENCH -> Value.FRENCH
                    GEORGIAN -> Value.GEORGIAN
                    GERMAN -> Value.GERMAN
                    GREEK -> Value.GREEK
                    GUJARATI -> Value.GUJARATI
                    HEBREW -> Value.HEBREW
                    HINDI -> Value.HINDI
                    HUNGARIAN -> Value.HUNGARIAN
                    INDONESIAN -> Value.INDONESIAN
                    ITALIAN -> Value.ITALIAN
                    JAPANESE -> Value.JAPANESE
                    KANNADA -> Value.KANNADA
                    KOREAN -> Value.KOREAN
                    MALAY -> Value.MALAY
                    MALAYALAM -> Value.MALAYALAM
                    MARATHI -> Value.MARATHI
                    M_ORI -> Value.M_ORI
                    NORWEGIAN -> Value.NORWEGIAN
                    NYNORSK -> Value.NYNORSK
                    PERSIAN -> Value.PERSIAN
                    POLISH -> Value.POLISH
                    PORTUGUESE -> Value.PORTUGUESE
                    PUNJABI -> Value.PUNJABI
                    ROMANIAN -> Value.ROMANIAN
                    RUSSIAN -> Value.RUSSIAN
                    SLOVAK -> Value.SLOVAK
                    SLOVENIAN -> Value.SLOVENIAN
                    SPANISH -> Value.SPANISH
                    SWEDISH -> Value.SWEDISH
                    TAGALOG -> Value.TAGALOG
                    TAMIL -> Value.TAMIL
                    TELUGU -> Value.TELUGU
                    THAI -> Value.THAI
                    TURKISH -> Value.TURKISH
                    UKRAINIAN -> Value.UKRAINIAN
                    VIETNAMESE -> Value.VIETNAMESE
                    BG_BG -> Value.BG_BG
                    BN_IN -> Value.BN_IN
                    CS_CZ -> Value.CS_CZ
                    DA_DK -> Value.DA_DK
                    DE_DE -> Value.DE_DE
                    EL_GR -> Value.EL_GR
                    EN_AU -> Value.EN_AU
                    EN_CA -> Value.EN_CA
                    EN_GB -> Value.EN_GB
                    EN_IE -> Value.EN_IE
                    EN_IN -> Value.EN_IN
                    EN_NZ -> Value.EN_NZ
                    EN_SG -> Value.EN_SG
                    EN_US -> Value.EN_US
                    EN_ZA -> Value.EN_ZA
                    ES_ES -> Value.ES_ES
                    ES_MX -> Value.ES_MX
                    ES_US -> Value.ES_US
                    FI_FI -> Value.FI_FI
                    FR_CA -> Value.FR_CA
                    FR_FR -> Value.FR_FR
                    GU_IN -> Value.GU_IN
                    HE_IL -> Value.HE_IL
                    HI_IN -> Value.HI_IN
                    HR_HR -> Value.HR_HR
                    HU_HU -> Value.HU_HU
                    ID_ID -> Value.ID_ID
                    IT_IT -> Value.IT_IT
                    JA_JP -> Value.JA_JP
                    KA_GE -> Value.KA_GE
                    KN_IN -> Value.KN_IN
                    KO_KR -> Value.KO_KR
                    ML_IN -> Value.ML_IN
                    MR_IN -> Value.MR_IN
                    MS_MY -> Value.MS_MY
                    NL_BE -> Value.NL_BE
                    NL_NL -> Value.NL_NL
                    NO_NO -> Value.NO_NO
                    OR_IN -> Value.OR_IN
                    PA_IN -> Value.PA_IN
                    PL_PL -> Value.PL_PL
                    PT_BR -> Value.PT_BR
                    PT_PT -> Value.PT_PT
                    RO_RO -> Value.RO_RO
                    RU_RU -> Value.RU_RU
                    SK_SK -> Value.SK_SK
                    SV_SE -> Value.SV_SE
                    TA_IN -> Value.TA_IN
                    TE_IN -> Value.TE_IN
                    TH_TH -> Value.TH_TH
                    TL_PH -> Value.TL_PH
                    TR_TR -> Value.TR_TR
                    UK_UA -> Value.UK_UA
                    UR_IN -> Value.UR_IN
                    VI_VN -> Value.VI_VN
                    ZH_CN -> Value.ZH_CN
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
                    AUTO -> Known.AUTO
                    AFRIKAANS -> Known.AFRIKAANS
                    ARABIC -> Known.ARABIC
                    BENGALI -> Known.BENGALI
                    BULGARIAN -> Known.BULGARIAN
                    CATALAN -> Known.CATALAN
                    CHINESE -> Known.CHINESE
                    CHINESE_YUE -> Known.CHINESE_YUE
                    CROATIAN -> Known.CROATIAN
                    CZECH -> Known.CZECH
                    DANISH -> Known.DANISH
                    DUTCH -> Known.DUTCH
                    ENGLISH -> Known.ENGLISH
                    FILIPINO -> Known.FILIPINO
                    FINNISH -> Known.FINNISH
                    FRENCH -> Known.FRENCH
                    GEORGIAN -> Known.GEORGIAN
                    GERMAN -> Known.GERMAN
                    GREEK -> Known.GREEK
                    GUJARATI -> Known.GUJARATI
                    HEBREW -> Known.HEBREW
                    HINDI -> Known.HINDI
                    HUNGARIAN -> Known.HUNGARIAN
                    INDONESIAN -> Known.INDONESIAN
                    ITALIAN -> Known.ITALIAN
                    JAPANESE -> Known.JAPANESE
                    KANNADA -> Known.KANNADA
                    KOREAN -> Known.KOREAN
                    MALAY -> Known.MALAY
                    MALAYALAM -> Known.MALAYALAM
                    MARATHI -> Known.MARATHI
                    M_ORI -> Known.M_ORI
                    NORWEGIAN -> Known.NORWEGIAN
                    NYNORSK -> Known.NYNORSK
                    PERSIAN -> Known.PERSIAN
                    POLISH -> Known.POLISH
                    PORTUGUESE -> Known.PORTUGUESE
                    PUNJABI -> Known.PUNJABI
                    ROMANIAN -> Known.ROMANIAN
                    RUSSIAN -> Known.RUSSIAN
                    SLOVAK -> Known.SLOVAK
                    SLOVENIAN -> Known.SLOVENIAN
                    SPANISH -> Known.SPANISH
                    SWEDISH -> Known.SWEDISH
                    TAGALOG -> Known.TAGALOG
                    TAMIL -> Known.TAMIL
                    TELUGU -> Known.TELUGU
                    THAI -> Known.THAI
                    TURKISH -> Known.TURKISH
                    UKRAINIAN -> Known.UKRAINIAN
                    VIETNAMESE -> Known.VIETNAMESE
                    BG_BG -> Known.BG_BG
                    BN_IN -> Known.BN_IN
                    CS_CZ -> Known.CS_CZ
                    DA_DK -> Known.DA_DK
                    DE_DE -> Known.DE_DE
                    EL_GR -> Known.EL_GR
                    EN_AU -> Known.EN_AU
                    EN_CA -> Known.EN_CA
                    EN_GB -> Known.EN_GB
                    EN_IE -> Known.EN_IE
                    EN_IN -> Known.EN_IN
                    EN_NZ -> Known.EN_NZ
                    EN_SG -> Known.EN_SG
                    EN_US -> Known.EN_US
                    EN_ZA -> Known.EN_ZA
                    ES_ES -> Known.ES_ES
                    ES_MX -> Known.ES_MX
                    ES_US -> Known.ES_US
                    FI_FI -> Known.FI_FI
                    FR_CA -> Known.FR_CA
                    FR_FR -> Known.FR_FR
                    GU_IN -> Known.GU_IN
                    HE_IL -> Known.HE_IL
                    HI_IN -> Known.HI_IN
                    HR_HR -> Known.HR_HR
                    HU_HU -> Known.HU_HU
                    ID_ID -> Known.ID_ID
                    IT_IT -> Known.IT_IT
                    JA_JP -> Known.JA_JP
                    KA_GE -> Known.KA_GE
                    KN_IN -> Known.KN_IN
                    KO_KR -> Known.KO_KR
                    ML_IN -> Known.ML_IN
                    MR_IN -> Known.MR_IN
                    MS_MY -> Known.MS_MY
                    NL_BE -> Known.NL_BE
                    NL_NL -> Known.NL_NL
                    NO_NO -> Known.NO_NO
                    OR_IN -> Known.OR_IN
                    PA_IN -> Known.PA_IN
                    PL_PL -> Known.PL_PL
                    PT_BR -> Known.PT_BR
                    PT_PT -> Known.PT_PT
                    RO_RO -> Known.RO_RO
                    RU_RU -> Known.RU_RU
                    SK_SK -> Known.SK_SK
                    SV_SE -> Known.SV_SE
                    TA_IN -> Known.TA_IN
                    TE_IN -> Known.TE_IN
                    TH_TH -> Known.TH_TH
                    TL_PH -> Known.TL_PH
                    TR_TR -> Known.TR_TR
                    UK_UA -> Known.UK_UA
                    UR_IN -> Known.UR_IN
                    VI_VN -> Known.VI_VN
                    ZH_CN -> Known.ZH_CN
                    else -> throw TelnyxInvalidDataException("Unknown LanguageBoost: $value")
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
         * ElevenLabs data residency stack that this entry's `api_key_ref` belongs to: `global` or a
         * two-letter region code (e.g. `eu`). Requires the entry's own `api_key_ref`.
         */
        class Region @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

                @JvmField val GLOBAL = of("global")

                @JvmStatic fun of(value: String) = Region(JsonField.of(value))
            }

            /** An enum containing [Region]'s known values. */
            enum class Known {
                GLOBAL
            }

            /**
             * An enum containing [Region]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [Region] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                GLOBAL,
                /**
                 * An enum member indicating that [Region] was instantiated with an unknown value.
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
                    GLOBAL -> Value.GLOBAL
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
                    GLOBAL -> Known.GLOBAL
                    else -> throw TelnyxInvalidDataException("Unknown Region: $value")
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
            fun validate(): Region = apply {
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

                return other is Region && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is LanguageVoice &&
                language == other.language &&
                voice == other.voice &&
                apiKeyRef == other.apiKeyRef &&
                expressiveMode == other.expressiveMode &&
                languageBoost == other.languageBoost &&
                region == other.region &&
                repetitionPenalty == other.repetitionPenalty &&
                similarityBoost == other.similarityBoost &&
                style == other.style &&
                temperature == other.temperature &&
                topP == other.topP &&
                useSpeakerBoost == other.useSpeakerBoost &&
                voiceSpeed == other.voiceSpeed &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                language,
                voice,
                apiKeyRef,
                expressiveMode,
                languageBoost,
                region,
                repetitionPenalty,
                similarityBoost,
                style,
                temperature,
                topP,
                useSpeakerBoost,
                voiceSpeed,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "LanguageVoice{language=$language, voice=$voice, apiKeyRef=$apiKeyRef, expressiveMode=$expressiveMode, languageBoost=$languageBoost, region=$region, repetitionPenalty=$repetitionPenalty, similarityBoost=$similarityBoost, style=$style, temperature=$temperature, topP=$topP, useSpeakerBoost=$useSpeakerBoost, voiceSpeed=$voiceSpeed, additionalProperties=$additionalProperties}"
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
        private val predefinedMedia: PredefinedMedia? = null,
        private val mediaUrl: MediaUrl? = null,
        private val _json: JsonValue? = null,
    ) {

        fun predefinedMedia(): Optional<PredefinedMedia> = Optional.ofNullable(predefinedMedia)

        fun mediaUrl(): Optional<MediaUrl> = Optional.ofNullable(mediaUrl)

        fun isPredefinedMedia(): Boolean = predefinedMedia != null

        fun isMediaUrl(): Boolean = mediaUrl != null

        fun asPredefinedMedia(): PredefinedMedia = predefinedMedia.getOrThrow("predefinedMedia")

        fun asMediaUrl(): MediaUrl = mediaUrl.getOrThrow("mediaUrl")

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
         *     public Optional<String> visitPredefinedMedia(PredefinedMedia predefinedMedia) {
         *         return Optional.of(predefinedMedia.toString());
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
                predefinedMedia != null -> visitor.visitPredefinedMedia(predefinedMedia)
                mediaUrl != null -> visitor.visitMediaUrl(mediaUrl)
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
                    override fun visitPredefinedMedia(predefinedMedia: PredefinedMedia) {
                        predefinedMedia.validate()
                    }

                    override fun visitMediaUrl(mediaUrl: MediaUrl) {
                        mediaUrl.validate()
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
                    override fun visitPredefinedMedia(predefinedMedia: PredefinedMedia) =
                        predefinedMedia.validity()

                    override fun visitMediaUrl(mediaUrl: MediaUrl) = mediaUrl.validity()

                    override fun unknown(json: JsonValue?) = 0
                }
            )

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is ToolCallAudio &&
                predefinedMedia == other.predefinedMedia &&
                mediaUrl == other.mediaUrl
        }

        override fun hashCode(): Int = Objects.hash(predefinedMedia, mediaUrl)

        override fun toString(): String =
            when {
                predefinedMedia != null -> "ToolCallAudio{predefinedMedia=$predefinedMedia}"
                mediaUrl != null -> "ToolCallAudio{mediaUrl=$mediaUrl}"
                _json != null -> "ToolCallAudio{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid ToolCallAudio")
            }

        companion object {

            @JvmStatic
            fun ofPredefinedMedia(predefinedMedia: PredefinedMedia) =
                ToolCallAudio(predefinedMedia = predefinedMedia)

            @JvmStatic fun ofMediaUrl(mediaUrl: MediaUrl) = ToolCallAudio(mediaUrl = mediaUrl)
        }

        /**
         * An interface that defines how to map each variant of [ToolCallAudio] to a value of type
         * [T].
         */
        interface Visitor<out T> {

            fun visitPredefinedMedia(predefinedMedia: PredefinedMedia): T

            fun visitMediaUrl(mediaUrl: MediaUrl): T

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
                            tryDeserialize(node, jacksonTypeRef<PredefinedMedia>())?.let {
                                ToolCallAudio(predefinedMedia = it, _json = json)
                            },
                            tryDeserialize(node, jacksonTypeRef<MediaUrl>())?.let {
                                ToolCallAudio(mediaUrl = it, _json = json)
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
                    value.predefinedMedia != null -> generator.writeObject(value.predefinedMedia)
                    value.mediaUrl != null -> generator.writeObject(value.mediaUrl)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid ToolCallAudio")
                }
            }
        }

        class PredefinedMedia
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
                 * Returns a mutable builder for constructing an instance of [PredefinedMedia].
                 *
                 * The following fields are required:
                 * ```java
                 * .type()
                 * .value()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [PredefinedMedia]. */
            class Builder internal constructor() {

                private var type: JsonField<Type>? = null
                private var value: JsonField<ToolCallPredefinedMediaValue>? = null
                private var volume: JsonField<Double> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(predefinedMedia: PredefinedMedia) = apply {
                    type = predefinedMedia.type
                    value = predefinedMedia.value
                    volume = predefinedMedia.volume
                    additionalProperties = predefinedMedia.additionalProperties.toMutableMap()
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
                 * Returns an immutable instance of [PredefinedMedia].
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
                fun build(): PredefinedMedia =
                    PredefinedMedia(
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
            fun validate(): PredefinedMedia = apply {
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

                return other is PredefinedMedia &&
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
                "PredefinedMedia{type=$type, value=$value, volume=$volume, additionalProperties=$additionalProperties}"
        }

        class MediaUrl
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
                 * Returns a mutable builder for constructing an instance of [MediaUrl].
                 *
                 * The following fields are required:
                 * ```java
                 * .type()
                 * .value()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [MediaUrl]. */
            class Builder internal constructor() {

                private var type: JsonField<Type>? = null
                private var value: JsonField<String>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(mediaUrl: MediaUrl) = apply {
                    type = mediaUrl.type
                    value = mediaUrl.value
                    additionalProperties = mediaUrl.additionalProperties.toMutableMap()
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
                 * Returns an immutable instance of [MediaUrl].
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
                fun build(): MediaUrl =
                    MediaUrl(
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
            fun validate(): MediaUrl = apply {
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

                return other is MediaUrl &&
                    type == other.type &&
                    value == other.value &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(type, value, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "MediaUrl{type=$type, value=$value, additionalProperties=$additionalProperties}"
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
            languageVoices == other.languageVoices &&
            similarityBoost == other.similarityBoost &&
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
            languageVoices,
            similarityBoost,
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
        "InferenceEmbeddingVoiceSettings{voice=$voice, apiKeyRef=$apiKeyRef, backgroundAudio=$backgroundAudio, expressiveMode=$expressiveMode, language=$language, languageBoost=$languageBoost, languageVoices=$languageVoices, similarityBoost=$similarityBoost, style=$style, temperature=$temperature, toolCallAudio=$toolCallAudio, useSpeakerBoost=$useSpeakerBoost, voiceSpeed=$voiceSpeed, additionalProperties=$additionalProperties}"
}
