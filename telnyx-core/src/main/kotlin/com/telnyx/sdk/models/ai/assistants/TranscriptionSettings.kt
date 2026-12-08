// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.assistants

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
import com.telnyx.sdk.core.toImmutable
import com.telnyx.sdk.errors.TelnyxInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class TranscriptionSettings
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val apiKeyRef: JsonField<String>,
    private val challenger: JsonField<TranscriptionChallenger>,
    private val fallbackModels: JsonField<List<TranscriptionFallbackModel>>,
    private val language: JsonField<String>,
    private val model: JsonField<Model>,
    private val region: JsonField<String>,
    private val settings: JsonField<TranscriptionSettingsConfig>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("api_key_ref")
        @ExcludeMissing
        apiKeyRef: JsonField<String> = JsonMissing.of(),
        @JsonProperty("challenger")
        @ExcludeMissing
        challenger: JsonField<TranscriptionChallenger> = JsonMissing.of(),
        @JsonProperty("fallback_models")
        @ExcludeMissing
        fallbackModels: JsonField<List<TranscriptionFallbackModel>> = JsonMissing.of(),
        @JsonProperty("language") @ExcludeMissing language: JsonField<String> = JsonMissing.of(),
        @JsonProperty("model") @ExcludeMissing model: JsonField<Model> = JsonMissing.of(),
        @JsonProperty("region") @ExcludeMissing region: JsonField<String> = JsonMissing.of(),
        @JsonProperty("settings")
        @ExcludeMissing
        settings: JsonField<TranscriptionSettingsConfig> = JsonMissing.of(),
    ) : this(
        apiKeyRef,
        challenger,
        fallbackModels,
        language,
        model,
        region,
        settings,
        mutableMapOf(),
    )

    /**
     * Integration secret identifier for the key the transcription provider is called with. Required
     * with a community STT engine, whose key belongs to that engine (switching engines needs the
     * new engine's key). Also used for Azure transcription regions that require a customer-provided
     * API key.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun apiKeyRef(): Optional<String> = apiKeyRef.getOptional("api_key_ref")

    /**
     * A second speech-to-text model that transcribes alongside `transcription.model`, and the rule
     * that decides which transcript the assistant uses.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun challenger(): Optional<TranscriptionChallenger> = challenger.getOptional("challenger")

    /**
     * Up to 3 streaming models that take over transcription, in this order, when the model in use
     * fails, at the start of a call or mid-call. `model` must be a streaming model too, and must
     * support `language` alongside other models. On update, a list replaces the stored one: omit
     * the field to keep the stored list, or send `null` or `[]` to remove it. When an update
     * changes `model` or `language`, stored fallbacks that no longer fit are removed without an
     * error. Can't be combined with `challenger`, the language booster; to replace a stored
     * language booster, send `challenger: null` in the same request.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun fallbackModels(): Optional<List<TranscriptionFallbackModel>> =
        fallbackModels.getOptional("fallback_models")

    /**
     * The language of the audio to be transcribed. If not set, or if set to `auto`, supported
     * models will automatically detect the language. For `deepgram/flux`, supported values are:
     * `auto` (Telnyx language detection controls the language hint), `multi` (no language hint),
     * and language-specific hints `en`, `es`, `fr`, `de`, `hi`, `ru`, `pt`, `ja`, `it`, and `nl`.
     * For `soniox/stt-rt-v4`, `soniox/stt-rt-v5`, and `soniox/stt-rt-v6`, `auto` omits the language
     * hint and lets Soniox auto-detect; ISO 639-1 codes (e.g. `en`, `es`) bias detection toward
     * that language; `settings.language_hints` can pin multiple languages at once instead. For
     * `humain/realtime`, supported values are `ar`, `en`, `codeswitch` (Arabic/English
     * code-switching), and `auto` (resolves server-side to code-switching). Unlike other models,
     * `humain/realtime` does not fall back to `auto` when `language` is omitted — omitting it
     * applies `en` instead. For `reson8/turns`, supported values are `auto` (or unset) for
     * automatic language detection, and the language codes `nl`, `en`, `fr`, `fy`, `de`, `it`,
     * `pl`, `pt`, `es`, and `sv` to fix the transcription language. For `cohere/ar-stt`, supported
     * values are `ar` and `en`; unlike other models, this model does not auto-detect and defaults
     * to `ar` when `language` is omitted. For `speechmatics/linden-1`, there is no auto-detect; set
     * a code from Speechmatics' Realtime language list (67 language codes, including
     * `es-bilingual-en` for Spanish and English bilingual, and the spelling and script variants
     * `en-US`, `en-GB`, `en-AU`, `cmn-Hans`, and `cmn-Hant`; `en` alone uses the default spelling);
     * unset defaults to `en`, while an explicit `auto`, `auto_beta`, or `multi` is rejected with
     * a 400. For `fish/transcribe-stream-2`, supported values are `auto` (the default) and `ar`,
     * `cs`, `da`, `de`, `el`, `en`, `es`, `fa`, `fi`, `fr`, `hi`, `hu`, `id`, `it`, `ja`, `ko`,
     * `mk`, `ms`, `nl`, `pl`, `pt`, `ro`, `ru`, `sv`, `th`, `tl`, `tr`, `vi`, `zh`; Fish Audio
     * detects the language of each turn, so a code is validated but does not change recognition.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun language(): Optional<String> = language.getOptional("language")

    /**
     * The speech to text model to be used by the voice assistant. All Deepgram models are run
     * on-premise.
     * - `deepgram/flux` is optimized for turn-taking with multilingual language hints.
     * - `deepgram/nova-3` is multilingual with automatic language detection.
     * - `deepgram/nova-2` is Deepgram's previous-generation multilingual model.
     * - `speechmatics/standard` is a Speechmatics model self-hosted by Telnyx; it supports a fixed
     *   set of language packs (including bilingual packs such as `ar_en`) and defaults to `en`.
     * - `speechmatics/linden-1` (preview) is a vendor-hosted streaming model with no auto-detect;
     *   set `language` from Speechmatics' Realtime language list (defaults to `en`).
     * - `azure/fast` is a multilingual Azure transcription model.
     * - `assemblyai/stt-3-7-realtime-agent` (AssemblyAI STT-3.7 Realtime Agent) is a multilingual
     *   streaming model with configurable turn detection. The legacy aliases
     *   `assemblyai/universal-3-6-pro`, `assemblyai/universal-3-5-pro`, and
     *   `assemblyai/universal-streaming` are still accepted and run the same model.
     * - `xai/grok-stt` is a multilingual Grok STT model.
     * - `soniox/stt-rt-v4`, `soniox/stt-rt-v5`, and `soniox/stt-rt-v6` are multilingual streaming
     *   models with automatic language detection, configurable endpointing, term biasing
     *   (`context`), and `language_hints`.
     * - `nvidia/parakeet-v3` is a multilingual transcription model with automatic language
     *   detection.
     * - `omi-health/omi-med-stt-v1` is an English-only medical transcription model
     *   (Parakeet-based).
     * - `humain/realtime` is a streaming model with native Arabic and Arabic/English code-switching
     *   support.
     * - `reson8/turns` is a turn-based streaming model covering 10 European languages with
     *   automatic language detection.
     * - `fish/transcribe-stream-2` is a vendor-hosted turn-based streaming model that detects the
     *   language of each turn across 29 languages.
     * - `cohere/ar-stt` is a non-streaming Arabic and English transcription model.
     * - `telnyx/basira` is a non-streaming Arabic transcription model.
     * - Any other `model` is the name of a community STT engine published by another organization
     *   or registered by you (its default model is used), or `<engine>/<model>` for one of that
     *   engine's own models, called with your own key (`api_key_ref`, required). See
     *   [Community STT engines](/docs/voice/stt/community-engines) and the
     *   [Community STT Engines API](/api-reference/community-stt-engines/register-a-community-stt-engine).
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun model(): Optional<Model> = model.getOptional("model")

    /**
     * Region on third party cloud providers (currently Azure) if using one of their models. Some
     * regions require `api_key_ref`.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun region(): Optional<String> = region.getOptional("region")

    /**
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun settings(): Optional<TranscriptionSettingsConfig> = settings.getOptional("settings")

    /**
     * Returns the raw JSON value of [apiKeyRef].
     *
     * Unlike [apiKeyRef], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("api_key_ref") @ExcludeMissing fun _apiKeyRef(): JsonField<String> = apiKeyRef

    /**
     * Returns the raw JSON value of [challenger].
     *
     * Unlike [challenger], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("challenger")
    @ExcludeMissing
    fun _challenger(): JsonField<TranscriptionChallenger> = challenger

    /**
     * Returns the raw JSON value of [fallbackModels].
     *
     * Unlike [fallbackModels], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("fallback_models")
    @ExcludeMissing
    fun _fallbackModels(): JsonField<List<TranscriptionFallbackModel>> = fallbackModels

    /**
     * Returns the raw JSON value of [language].
     *
     * Unlike [language], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("language") @ExcludeMissing fun _language(): JsonField<String> = language

    /**
     * Returns the raw JSON value of [model].
     *
     * Unlike [model], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("model") @ExcludeMissing fun _model(): JsonField<Model> = model

    /**
     * Returns the raw JSON value of [region].
     *
     * Unlike [region], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("region") @ExcludeMissing fun _region(): JsonField<String> = region

    /**
     * Returns the raw JSON value of [settings].
     *
     * Unlike [settings], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("settings")
    @ExcludeMissing
    fun _settings(): JsonField<TranscriptionSettingsConfig> = settings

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

        /** Returns a mutable builder for constructing an instance of [TranscriptionSettings]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [TranscriptionSettings]. */
    class Builder internal constructor() {

        private var apiKeyRef: JsonField<String> = JsonMissing.of()
        private var challenger: JsonField<TranscriptionChallenger> = JsonMissing.of()
        private var fallbackModels: JsonField<MutableList<TranscriptionFallbackModel>>? = null
        private var language: JsonField<String> = JsonMissing.of()
        private var model: JsonField<Model> = JsonMissing.of()
        private var region: JsonField<String> = JsonMissing.of()
        private var settings: JsonField<TranscriptionSettingsConfig> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(transcriptionSettings: TranscriptionSettings) = apply {
            apiKeyRef = transcriptionSettings.apiKeyRef
            challenger = transcriptionSettings.challenger
            fallbackModels = transcriptionSettings.fallbackModels.map { it.toMutableList() }
            language = transcriptionSettings.language
            model = transcriptionSettings.model
            region = transcriptionSettings.region
            settings = transcriptionSettings.settings
            additionalProperties = transcriptionSettings.additionalProperties.toMutableMap()
        }

        /**
         * Integration secret identifier for the key the transcription provider is called with.
         * Required with a community STT engine, whose key belongs to that engine (switching engines
         * needs the new engine's key). Also used for Azure transcription regions that require a
         * customer-provided API key.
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
         * A second speech-to-text model that transcribes alongside `transcription.model`, and the
         * rule that decides which transcript the assistant uses.
         */
        fun challenger(challenger: TranscriptionChallenger?) =
            challenger(JsonField.ofNullable(challenger))

        /** Alias for calling [Builder.challenger] with `challenger.orElse(null)`. */
        fun challenger(challenger: Optional<TranscriptionChallenger>) =
            challenger(challenger.getOrNull())

        /**
         * Sets [Builder.challenger] to an arbitrary JSON value.
         *
         * You should usually call [Builder.challenger] with a well-typed [TranscriptionChallenger]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun challenger(challenger: JsonField<TranscriptionChallenger>) = apply {
            this.challenger = challenger
        }

        /**
         * Up to 3 streaming models that take over transcription, in this order, when the model in
         * use fails, at the start of a call or mid-call. `model` must be a streaming model too, and
         * must support `language` alongside other models. On update, a list replaces the stored
         * one: omit the field to keep the stored list, or send `null` or `[]` to remove it. When an
         * update changes `model` or `language`, stored fallbacks that no longer fit are removed
         * without an error. Can't be combined with `challenger`, the language booster; to replace a
         * stored language booster, send `challenger: null` in the same request.
         */
        fun fallbackModels(fallbackModels: List<TranscriptionFallbackModel>?) =
            fallbackModels(JsonField.ofNullable(fallbackModels))

        /** Alias for calling [Builder.fallbackModels] with `fallbackModels.orElse(null)`. */
        fun fallbackModels(fallbackModels: Optional<List<TranscriptionFallbackModel>>) =
            fallbackModels(fallbackModels.getOrNull())

        /**
         * Sets [Builder.fallbackModels] to an arbitrary JSON value.
         *
         * You should usually call [Builder.fallbackModels] with a well-typed
         * `List<TranscriptionFallbackModel>` value instead. This method is primarily for setting
         * the field to an undocumented or not yet supported value.
         */
        fun fallbackModels(fallbackModels: JsonField<List<TranscriptionFallbackModel>>) = apply {
            this.fallbackModels = fallbackModels.map { it.toMutableList() }
        }

        /**
         * Adds a single [TranscriptionFallbackModel] to [fallbackModels].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addFallbackModel(fallbackModel: TranscriptionFallbackModel) = apply {
            fallbackModels =
                (fallbackModels ?: JsonField.of(mutableListOf())).also {
                    checkKnown("fallbackModels", it).add(fallbackModel)
                }
        }

        /**
         * The language of the audio to be transcribed. If not set, or if set to `auto`, supported
         * models will automatically detect the language. For `deepgram/flux`, supported values are:
         * `auto` (Telnyx language detection controls the language hint), `multi` (no language
         * hint), and language-specific hints `en`, `es`, `fr`, `de`, `hi`, `ru`, `pt`, `ja`, `it`,
         * and `nl`. For `soniox/stt-rt-v4`, `soniox/stt-rt-v5`, and `soniox/stt-rt-v6`, `auto`
         * omits the language hint and lets Soniox auto-detect; ISO 639-1 codes (e.g. `en`, `es`)
         * bias detection toward that language; `settings.language_hints` can pin multiple languages
         * at once instead. For `humain/realtime`, supported values are `ar`, `en`, `codeswitch`
         * (Arabic/English code-switching), and `auto` (resolves server-side to code-switching).
         * Unlike other models, `humain/realtime` does not fall back to `auto` when `language` is
         * omitted — omitting it applies `en` instead. For `reson8/turns`, supported values are
         * `auto` (or unset) for automatic language detection, and the language codes `nl`, `en`,
         * `fr`, `fy`, `de`, `it`, `pl`, `pt`, `es`, and `sv` to fix the transcription language. For
         * `cohere/ar-stt`, supported values are `ar` and `en`; unlike other models, this model does
         * not auto-detect and defaults to `ar` when `language` is omitted. For
         * `speechmatics/linden-1`, there is no auto-detect; set a code from Speechmatics' Realtime
         * language list (67 language codes, including `es-bilingual-en` for Spanish and English
         * bilingual, and the spelling and script variants `en-US`, `en-GB`, `en-AU`, `cmn-Hans`,
         * and `cmn-Hant`; `en` alone uses the default spelling); unset defaults to `en`, while an
         * explicit `auto`, `auto_beta`, or `multi` is rejected with a 400. For
         * `fish/transcribe-stream-2`, supported values are `auto` (the default) and `ar`, `cs`,
         * `da`, `de`, `el`, `en`, `es`, `fa`, `fi`, `fr`, `hi`, `hu`, `id`, `it`, `ja`, `ko`, `mk`,
         * `ms`, `nl`, `pl`, `pt`, `ro`, `ru`, `sv`, `th`, `tl`, `tr`, `vi`, `zh`; Fish Audio
         * detects the language of each turn, so a code is validated but does not change
         * recognition.
         */
        fun language(language: String) = language(JsonField.of(language))

        /**
         * Sets [Builder.language] to an arbitrary JSON value.
         *
         * You should usually call [Builder.language] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun language(language: JsonField<String>) = apply { this.language = language }

        /**
         * The speech to text model to be used by the voice assistant. All Deepgram models are run
         * on-premise.
         * - `deepgram/flux` is optimized for turn-taking with multilingual language hints.
         * - `deepgram/nova-3` is multilingual with automatic language detection.
         * - `deepgram/nova-2` is Deepgram's previous-generation multilingual model.
         * - `speechmatics/standard` is a Speechmatics model self-hosted by Telnyx; it supports a
         *   fixed set of language packs (including bilingual packs such as `ar_en`) and defaults to
         *   `en`.
         * - `speechmatics/linden-1` (preview) is a vendor-hosted streaming model with no
         *   auto-detect; set `language` from Speechmatics' Realtime language list (defaults to
         *   `en`).
         * - `azure/fast` is a multilingual Azure transcription model.
         * - `assemblyai/stt-3-7-realtime-agent` (AssemblyAI STT-3.7 Realtime Agent) is a
         *   multilingual streaming model with configurable turn detection. The legacy aliases
         *   `assemblyai/universal-3-6-pro`, `assemblyai/universal-3-5-pro`, and
         *   `assemblyai/universal-streaming` are still accepted and run the same model.
         * - `xai/grok-stt` is a multilingual Grok STT model.
         * - `soniox/stt-rt-v4`, `soniox/stt-rt-v5`, and `soniox/stt-rt-v6` are multilingual
         *   streaming models with automatic language detection, configurable endpointing, term
         *   biasing (`context`), and `language_hints`.
         * - `nvidia/parakeet-v3` is a multilingual transcription model with automatic language
         *   detection.
         * - `omi-health/omi-med-stt-v1` is an English-only medical transcription model
         *   (Parakeet-based).
         * - `humain/realtime` is a streaming model with native Arabic and Arabic/English
         *   code-switching support.
         * - `reson8/turns` is a turn-based streaming model covering 10 European languages with
         *   automatic language detection.
         * - `fish/transcribe-stream-2` is a vendor-hosted turn-based streaming model that detects
         *   the language of each turn across 29 languages.
         * - `cohere/ar-stt` is a non-streaming Arabic and English transcription model.
         * - `telnyx/basira` is a non-streaming Arabic transcription model.
         * - Any other `model` is the name of a community STT engine published by another
         *   organization or registered by you (its default model is used), or `<engine>/<model>`
         *   for one of that engine's own models, called with your own key (`api_key_ref`,
         *   required). See [Community STT engines](/docs/voice/stt/community-engines) and the
         *   [Community STT Engines API](/api-reference/community-stt-engines/register-a-community-stt-engine).
         */
        fun model(model: Model) = model(JsonField.of(model))

        /**
         * Sets [Builder.model] to an arbitrary JSON value.
         *
         * You should usually call [Builder.model] with a well-typed [Model] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun model(model: JsonField<Model>) = apply { this.model = model }

        /**
         * Sets [model] to an arbitrary [String].
         *
         * You should usually call [model] with a well-typed [Model] constant instead. This method
         * is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun model(value: String) = model(Model.of(value))

        /**
         * Region on third party cloud providers (currently Azure) if using one of their models.
         * Some regions require `api_key_ref`.
         */
        fun region(region: String) = region(JsonField.of(region))

        /**
         * Sets [Builder.region] to an arbitrary JSON value.
         *
         * You should usually call [Builder.region] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun region(region: JsonField<String>) = apply { this.region = region }

        fun settings(settings: TranscriptionSettingsConfig) = settings(JsonField.of(settings))

        /**
         * Sets [Builder.settings] to an arbitrary JSON value.
         *
         * You should usually call [Builder.settings] with a well-typed
         * [TranscriptionSettingsConfig] value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
         */
        fun settings(settings: JsonField<TranscriptionSettingsConfig>) = apply {
            this.settings = settings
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
         * Returns an immutable instance of [TranscriptionSettings].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): TranscriptionSettings =
            TranscriptionSettings(
                apiKeyRef,
                challenger,
                (fallbackModels ?: JsonMissing.of()).map { it.toImmutable() },
                language,
                model,
                region,
                settings,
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
    fun validate(): TranscriptionSettings = apply {
        if (validated) {
            return@apply
        }

        apiKeyRef()
        challenger().ifPresent { it.validate() }
        fallbackModels().ifPresent { it.forEach { it.validate() } }
        language()
        model()
        region()
        settings().ifPresent { it.validate() }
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
        (if (apiKeyRef.asKnown().isPresent) 1 else 0) +
            (challenger.asKnown().getOrNull()?.validity() ?: 0) +
            (fallbackModels.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (if (language.asKnown().isPresent) 1 else 0) +
            (if (model.asKnown().isPresent) 1 else 0) +
            (if (region.asKnown().isPresent) 1 else 0) +
            (settings.asKnown().getOrNull()?.validity() ?: 0)

    /**
     * The speech to text model to be used by the voice assistant. All Deepgram models are run
     * on-premise.
     * - `deepgram/flux` is optimized for turn-taking with multilingual language hints.
     * - `deepgram/nova-3` is multilingual with automatic language detection.
     * - `deepgram/nova-2` is Deepgram's previous-generation multilingual model.
     * - `speechmatics/standard` is a Speechmatics model self-hosted by Telnyx; it supports a fixed
     *   set of language packs (including bilingual packs such as `ar_en`) and defaults to `en`.
     * - `speechmatics/linden-1` (preview) is a vendor-hosted streaming model with no auto-detect;
     *   set `language` from Speechmatics' Realtime language list (defaults to `en`).
     * - `azure/fast` is a multilingual Azure transcription model.
     * - `assemblyai/stt-3-7-realtime-agent` (AssemblyAI STT-3.7 Realtime Agent) is a multilingual
     *   streaming model with configurable turn detection. The legacy aliases
     *   `assemblyai/universal-3-6-pro`, `assemblyai/universal-3-5-pro`, and
     *   `assemblyai/universal-streaming` are still accepted and run the same model.
     * - `xai/grok-stt` is a multilingual Grok STT model.
     * - `soniox/stt-rt-v4`, `soniox/stt-rt-v5`, and `soniox/stt-rt-v6` are multilingual streaming
     *   models with automatic language detection, configurable endpointing, term biasing
     *   (`context`), and `language_hints`.
     * - `nvidia/parakeet-v3` is a multilingual transcription model with automatic language
     *   detection.
     * - `omi-health/omi-med-stt-v1` is an English-only medical transcription model
     *   (Parakeet-based).
     * - `humain/realtime` is a streaming model with native Arabic and Arabic/English code-switching
     *   support.
     * - `reson8/turns` is a turn-based streaming model covering 10 European languages with
     *   automatic language detection.
     * - `fish/transcribe-stream-2` is a vendor-hosted turn-based streaming model that detects the
     *   language of each turn across 29 languages.
     * - `cohere/ar-stt` is a non-streaming Arabic and English transcription model.
     * - `telnyx/basira` is a non-streaming Arabic transcription model.
     * - Any other `model` is the name of a community STT engine published by another organization
     *   or registered by you (its default model is used), or `<engine>/<model>` for one of that
     *   engine's own models, called with your own key (`api_key_ref`, required). See
     *   [Community STT engines](/docs/voice/stt/community-engines) and the
     *   [Community STT Engines API](/api-reference/community-stt-engines/register-a-community-stt-engine).
     */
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

            @JvmField val DEEPGRAM_FLUX = of("deepgram/flux")

            @JvmField val DEEPGRAM_NOVA_3 = of("deepgram/nova-3")

            @JvmField val DEEPGRAM_NOVA_2 = of("deepgram/nova-2")

            @JvmField val SPEECHMATICS_STANDARD = of("speechmatics/standard")

            @JvmField val SPEECHMATICS_LINDEN_1 = of("speechmatics/linden-1")

            @JvmField val AZURE_FAST = of("azure/fast")

            @JvmField
            val ASSEMBLYAI_STT_3_7_REALTIME_AGENT = of("assemblyai/stt-3-7-realtime-agent")

            @JvmField val ASSEMBLYAI_UNIVERSAL_3_6_PRO = of("assemblyai/universal-3-6-pro")

            @JvmField val ASSEMBLYAI_UNIVERSAL_3_5_PRO = of("assemblyai/universal-3-5-pro")

            @JvmField val ASSEMBLYAI_UNIVERSAL_STREAMING = of("assemblyai/universal-streaming")

            @JvmField val XAI_GROK_STT = of("xai/grok-stt")

            @JvmField val SONIOX_STT_RT_V4 = of("soniox/stt-rt-v4")

            @JvmField val SONIOX_STT_RT_V5 = of("soniox/stt-rt-v5")

            @JvmField val SONIOX_STT_RT_V6 = of("soniox/stt-rt-v6")

            @JvmField val NVIDIA_PARAKEET_V3 = of("nvidia/parakeet-v3")

            @JvmField val OMI_HEALTH_OMI_MED_STT_V1 = of("omi-health/omi-med-stt-v1")

            @JvmField val HUMAIN_REALTIME = of("humain/realtime")

            @JvmField val RESON8_TURNS = of("reson8/turns")

            @JvmField val FISH_TRANSCRIBE_STREAM_2 = of("fish/transcribe-stream-2")

            @JvmField val COHERE_AR_STT = of("cohere/ar-stt")

            @JvmField val TELNYX_BASIRA = of("telnyx/basira")

            @JvmField val DISTIL_WHISPER_DISTIL_LARGE_V2 = of("distil-whisper/distil-large-v2")

            @JvmField val OPENAI_WHISPER_LARGE_V3_TURBO = of("openai/whisper-large-v3-turbo")

            @JvmStatic fun of(value: String) = Model(JsonField.of(value))
        }

        /** An enum containing [Model]'s known values. */
        enum class Known {
            DEEPGRAM_FLUX,
            DEEPGRAM_NOVA_3,
            DEEPGRAM_NOVA_2,
            SPEECHMATICS_STANDARD,
            SPEECHMATICS_LINDEN_1,
            AZURE_FAST,
            ASSEMBLYAI_STT_3_7_REALTIME_AGENT,
            ASSEMBLYAI_UNIVERSAL_3_6_PRO,
            ASSEMBLYAI_UNIVERSAL_3_5_PRO,
            ASSEMBLYAI_UNIVERSAL_STREAMING,
            XAI_GROK_STT,
            SONIOX_STT_RT_V4,
            SONIOX_STT_RT_V5,
            SONIOX_STT_RT_V6,
            NVIDIA_PARAKEET_V3,
            OMI_HEALTH_OMI_MED_STT_V1,
            HUMAIN_REALTIME,
            RESON8_TURNS,
            FISH_TRANSCRIBE_STREAM_2,
            COHERE_AR_STT,
            TELNYX_BASIRA,
            DISTIL_WHISPER_DISTIL_LARGE_V2,
            OPENAI_WHISPER_LARGE_V3_TURBO,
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
            DEEPGRAM_FLUX,
            DEEPGRAM_NOVA_3,
            DEEPGRAM_NOVA_2,
            SPEECHMATICS_STANDARD,
            SPEECHMATICS_LINDEN_1,
            AZURE_FAST,
            ASSEMBLYAI_STT_3_7_REALTIME_AGENT,
            ASSEMBLYAI_UNIVERSAL_3_6_PRO,
            ASSEMBLYAI_UNIVERSAL_3_5_PRO,
            ASSEMBLYAI_UNIVERSAL_STREAMING,
            XAI_GROK_STT,
            SONIOX_STT_RT_V4,
            SONIOX_STT_RT_V5,
            SONIOX_STT_RT_V6,
            NVIDIA_PARAKEET_V3,
            OMI_HEALTH_OMI_MED_STT_V1,
            HUMAIN_REALTIME,
            RESON8_TURNS,
            FISH_TRANSCRIBE_STREAM_2,
            COHERE_AR_STT,
            TELNYX_BASIRA,
            DISTIL_WHISPER_DISTIL_LARGE_V2,
            OPENAI_WHISPER_LARGE_V3_TURBO,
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
                DEEPGRAM_FLUX -> Value.DEEPGRAM_FLUX
                DEEPGRAM_NOVA_3 -> Value.DEEPGRAM_NOVA_3
                DEEPGRAM_NOVA_2 -> Value.DEEPGRAM_NOVA_2
                SPEECHMATICS_STANDARD -> Value.SPEECHMATICS_STANDARD
                SPEECHMATICS_LINDEN_1 -> Value.SPEECHMATICS_LINDEN_1
                AZURE_FAST -> Value.AZURE_FAST
                ASSEMBLYAI_STT_3_7_REALTIME_AGENT -> Value.ASSEMBLYAI_STT_3_7_REALTIME_AGENT
                ASSEMBLYAI_UNIVERSAL_3_6_PRO -> Value.ASSEMBLYAI_UNIVERSAL_3_6_PRO
                ASSEMBLYAI_UNIVERSAL_3_5_PRO -> Value.ASSEMBLYAI_UNIVERSAL_3_5_PRO
                ASSEMBLYAI_UNIVERSAL_STREAMING -> Value.ASSEMBLYAI_UNIVERSAL_STREAMING
                XAI_GROK_STT -> Value.XAI_GROK_STT
                SONIOX_STT_RT_V4 -> Value.SONIOX_STT_RT_V4
                SONIOX_STT_RT_V5 -> Value.SONIOX_STT_RT_V5
                SONIOX_STT_RT_V6 -> Value.SONIOX_STT_RT_V6
                NVIDIA_PARAKEET_V3 -> Value.NVIDIA_PARAKEET_V3
                OMI_HEALTH_OMI_MED_STT_V1 -> Value.OMI_HEALTH_OMI_MED_STT_V1
                HUMAIN_REALTIME -> Value.HUMAIN_REALTIME
                RESON8_TURNS -> Value.RESON8_TURNS
                FISH_TRANSCRIBE_STREAM_2 -> Value.FISH_TRANSCRIBE_STREAM_2
                COHERE_AR_STT -> Value.COHERE_AR_STT
                TELNYX_BASIRA -> Value.TELNYX_BASIRA
                DISTIL_WHISPER_DISTIL_LARGE_V2 -> Value.DISTIL_WHISPER_DISTIL_LARGE_V2
                OPENAI_WHISPER_LARGE_V3_TURBO -> Value.OPENAI_WHISPER_LARGE_V3_TURBO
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
                DEEPGRAM_FLUX -> Known.DEEPGRAM_FLUX
                DEEPGRAM_NOVA_3 -> Known.DEEPGRAM_NOVA_3
                DEEPGRAM_NOVA_2 -> Known.DEEPGRAM_NOVA_2
                SPEECHMATICS_STANDARD -> Known.SPEECHMATICS_STANDARD
                SPEECHMATICS_LINDEN_1 -> Known.SPEECHMATICS_LINDEN_1
                AZURE_FAST -> Known.AZURE_FAST
                ASSEMBLYAI_STT_3_7_REALTIME_AGENT -> Known.ASSEMBLYAI_STT_3_7_REALTIME_AGENT
                ASSEMBLYAI_UNIVERSAL_3_6_PRO -> Known.ASSEMBLYAI_UNIVERSAL_3_6_PRO
                ASSEMBLYAI_UNIVERSAL_3_5_PRO -> Known.ASSEMBLYAI_UNIVERSAL_3_5_PRO
                ASSEMBLYAI_UNIVERSAL_STREAMING -> Known.ASSEMBLYAI_UNIVERSAL_STREAMING
                XAI_GROK_STT -> Known.XAI_GROK_STT
                SONIOX_STT_RT_V4 -> Known.SONIOX_STT_RT_V4
                SONIOX_STT_RT_V5 -> Known.SONIOX_STT_RT_V5
                SONIOX_STT_RT_V6 -> Known.SONIOX_STT_RT_V6
                NVIDIA_PARAKEET_V3 -> Known.NVIDIA_PARAKEET_V3
                OMI_HEALTH_OMI_MED_STT_V1 -> Known.OMI_HEALTH_OMI_MED_STT_V1
                HUMAIN_REALTIME -> Known.HUMAIN_REALTIME
                RESON8_TURNS -> Known.RESON8_TURNS
                FISH_TRANSCRIBE_STREAM_2 -> Known.FISH_TRANSCRIBE_STREAM_2
                COHERE_AR_STT -> Known.COHERE_AR_STT
                TELNYX_BASIRA -> Known.TELNYX_BASIRA
                DISTIL_WHISPER_DISTIL_LARGE_V2 -> Known.DISTIL_WHISPER_DISTIL_LARGE_V2
                OPENAI_WHISPER_LARGE_V3_TURBO -> Known.OPENAI_WHISPER_LARGE_V3_TURBO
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

        return other is TranscriptionSettings &&
            apiKeyRef == other.apiKeyRef &&
            challenger == other.challenger &&
            fallbackModels == other.fallbackModels &&
            language == other.language &&
            model == other.model &&
            region == other.region &&
            settings == other.settings &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            apiKeyRef,
            challenger,
            fallbackModels,
            language,
            model,
            region,
            settings,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "TranscriptionSettings{apiKeyRef=$apiKeyRef, challenger=$challenger, fallbackModels=$fallbackModels, language=$language, model=$model, region=$region, settings=$settings, additionalProperties=$additionalProperties}"
}
