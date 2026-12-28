// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.calls.actions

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
import com.telnyx.sdk.core.getOrThrow
import com.telnyx.sdk.errors.TelnyxInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class TranscriptionStartRequest
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val clientState: JsonField<String>,
    private val commandId: JsonField<String>,
    private val transcriptionEngine: JsonField<TranscriptionEngine>,
    private val transcriptionEngineConfig: JsonField<TranscriptionEngineConfig>,
    private val transcriptionTracks: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("client_state")
        @ExcludeMissing
        clientState: JsonField<String> = JsonMissing.of(),
        @JsonProperty("command_id") @ExcludeMissing commandId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("transcription_engine")
        @ExcludeMissing
        transcriptionEngine: JsonField<TranscriptionEngine> = JsonMissing.of(),
        @JsonProperty("transcription_engine_config")
        @ExcludeMissing
        transcriptionEngineConfig: JsonField<TranscriptionEngineConfig> = JsonMissing.of(),
        @JsonProperty("transcription_tracks")
        @ExcludeMissing
        transcriptionTracks: JsonField<String> = JsonMissing.of(),
    ) : this(
        clientState,
        commandId,
        transcriptionEngine,
        transcriptionEngineConfig,
        transcriptionTracks,
        mutableMapOf(),
    )

    /**
     * Use this field to add state to every subsequent webhook. It must be a valid Base-64 encoded
     * string.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun clientState(): Optional<String> = clientState.getOptional("client_state")

    /**
     * Use this field to avoid duplicate commands. Telnyx will ignore any command with the same
     * `command_id` for the same `call_control_id`.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun commandId(): Optional<String> = commandId.getOptional("command_id")

    /**
     * Engine to use for speech recognition. Legacy values `A` - `Google`, `B` - `Telnyx` are
     * supported for backward compatibility. Any other name is the unique name of a
     * community-registered STT engine, called with the key in
     * `transcription_engine_config.api_key_ref` — see
     * [Community STT engines](/docs/voice/stt/community-engines).
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun transcriptionEngine(): Optional<TranscriptionEngine> =
        transcriptionEngine.getOptional("transcription_engine")

    /**
     * Engine-specific settings. For a built-in engine, the object matching `transcription_engine`.
     * For a community engine, its settings: the required `api_key_ref`, and an optional
     * `transcription_model`, `language` and `interim_results`.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun transcriptionEngineConfig(): Optional<TranscriptionEngineConfig> =
        transcriptionEngineConfig.getOptional("transcription_engine_config")

    /**
     * Indicates which leg of the call will be transcribed. Use `inbound` for the leg that requested
     * the transcription, `outbound` for the other leg, and `both` for both legs of the call. Will
     * default to `inbound`.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun transcriptionTracks(): Optional<String> =
        transcriptionTracks.getOptional("transcription_tracks")

    /**
     * Returns the raw JSON value of [clientState].
     *
     * Unlike [clientState], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("client_state")
    @ExcludeMissing
    fun _clientState(): JsonField<String> = clientState

    /**
     * Returns the raw JSON value of [commandId].
     *
     * Unlike [commandId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("command_id") @ExcludeMissing fun _commandId(): JsonField<String> = commandId

    /**
     * Returns the raw JSON value of [transcriptionEngine].
     *
     * Unlike [transcriptionEngine], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("transcription_engine")
    @ExcludeMissing
    fun _transcriptionEngine(): JsonField<TranscriptionEngine> = transcriptionEngine

    /**
     * Returns the raw JSON value of [transcriptionEngineConfig].
     *
     * Unlike [transcriptionEngineConfig], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("transcription_engine_config")
    @ExcludeMissing
    fun _transcriptionEngineConfig(): JsonField<TranscriptionEngineConfig> =
        transcriptionEngineConfig

    /**
     * Returns the raw JSON value of [transcriptionTracks].
     *
     * Unlike [transcriptionTracks], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("transcription_tracks")
    @ExcludeMissing
    fun _transcriptionTracks(): JsonField<String> = transcriptionTracks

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
         * Returns a mutable builder for constructing an instance of [TranscriptionStartRequest].
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [TranscriptionStartRequest]. */
    class Builder internal constructor() {

        private var clientState: JsonField<String> = JsonMissing.of()
        private var commandId: JsonField<String> = JsonMissing.of()
        private var transcriptionEngine: JsonField<TranscriptionEngine> = JsonMissing.of()
        private var transcriptionEngineConfig: JsonField<TranscriptionEngineConfig> =
            JsonMissing.of()
        private var transcriptionTracks: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(transcriptionStartRequest: TranscriptionStartRequest) = apply {
            clientState = transcriptionStartRequest.clientState
            commandId = transcriptionStartRequest.commandId
            transcriptionEngine = transcriptionStartRequest.transcriptionEngine
            transcriptionEngineConfig = transcriptionStartRequest.transcriptionEngineConfig
            transcriptionTracks = transcriptionStartRequest.transcriptionTracks
            additionalProperties = transcriptionStartRequest.additionalProperties.toMutableMap()
        }

        /**
         * Use this field to add state to every subsequent webhook. It must be a valid Base-64
         * encoded string.
         */
        fun clientState(clientState: String) = clientState(JsonField.of(clientState))

        /**
         * Sets [Builder.clientState] to an arbitrary JSON value.
         *
         * You should usually call [Builder.clientState] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun clientState(clientState: JsonField<String>) = apply { this.clientState = clientState }

        /**
         * Use this field to avoid duplicate commands. Telnyx will ignore any command with the same
         * `command_id` for the same `call_control_id`.
         */
        fun commandId(commandId: String) = commandId(JsonField.of(commandId))

        /**
         * Sets [Builder.commandId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.commandId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun commandId(commandId: JsonField<String>) = apply { this.commandId = commandId }

        /**
         * Engine to use for speech recognition. Legacy values `A` - `Google`, `B` - `Telnyx` are
         * supported for backward compatibility. Any other name is the unique name of a
         * community-registered STT engine, called with the key in
         * `transcription_engine_config.api_key_ref` — see
         * [Community STT engines](/docs/voice/stt/community-engines).
         */
        fun transcriptionEngine(transcriptionEngine: TranscriptionEngine) =
            transcriptionEngine(JsonField.of(transcriptionEngine))

        /**
         * Sets [Builder.transcriptionEngine] to an arbitrary JSON value.
         *
         * You should usually call [Builder.transcriptionEngine] with a well-typed
         * [TranscriptionEngine] value instead. This method is primarily for setting the field to an
         * undocumented or not yet supported value.
         */
        fun transcriptionEngine(transcriptionEngine: JsonField<TranscriptionEngine>) = apply {
            this.transcriptionEngine = transcriptionEngine
        }

        /**
         * Sets [transcriptionEngine] to an arbitrary [String].
         *
         * You should usually call [transcriptionEngine] with a well-typed [TranscriptionEngine]
         * constant instead. This method is primarily for setting the field to an undocumented or
         * not yet supported value.
         */
        fun transcriptionEngine(value: String) = transcriptionEngine(TranscriptionEngine.of(value))

        /**
         * Engine-specific settings. For a built-in engine, the object matching
         * `transcription_engine`. For a community engine, its settings: the required `api_key_ref`,
         * and an optional `transcription_model`, `language` and `interim_results`.
         */
        fun transcriptionEngineConfig(transcriptionEngineConfig: TranscriptionEngineConfig) =
            transcriptionEngineConfig(JsonField.of(transcriptionEngineConfig))

        /**
         * Sets [Builder.transcriptionEngineConfig] to an arbitrary JSON value.
         *
         * You should usually call [Builder.transcriptionEngineConfig] with a well-typed
         * [TranscriptionEngineConfig] value instead. This method is primarily for setting the field
         * to an undocumented or not yet supported value.
         */
        fun transcriptionEngineConfig(
            transcriptionEngineConfig: JsonField<TranscriptionEngineConfig>
        ) = apply { this.transcriptionEngineConfig = transcriptionEngineConfig }

        /**
         * Alias for calling [transcriptionEngineConfig] with
         * `TranscriptionEngineConfig.ofGoogle(google)`.
         */
        fun transcriptionEngineConfig(google: TranscriptionEngineGoogleConfig) =
            transcriptionEngineConfig(TranscriptionEngineConfig.ofGoogle(google))

        /**
         * Alias for calling [transcriptionEngineConfig] with
         * `TranscriptionEngineConfig.ofTelnyx(telnyx)`.
         */
        fun transcriptionEngineConfig(telnyx: TranscriptionEngineTelnyxConfig) =
            transcriptionEngineConfig(TranscriptionEngineConfig.ofTelnyx(telnyx))

        /**
         * Alias for calling [transcriptionEngineConfig] with
         * `TranscriptionEngineConfig.ofDeepgramNova2(deepgramNova2)`.
         */
        fun transcriptionEngineConfig(deepgramNova2: DeepgramNova2Config) =
            transcriptionEngineConfig(TranscriptionEngineConfig.ofDeepgramNova2(deepgramNova2))

        /**
         * Alias for calling [transcriptionEngineConfig] with
         * `TranscriptionEngineConfig.ofDeepgramNova2Specialty(deepgramNova2Specialty)`.
         */
        fun transcriptionEngineConfig(deepgramNova2Specialty: DeepgramNova2SpecialtyConfig) =
            transcriptionEngineConfig(
                TranscriptionEngineConfig.ofDeepgramNova2Specialty(deepgramNova2Specialty)
            )

        /**
         * Alias for calling [transcriptionEngineConfig] with
         * `TranscriptionEngineConfig.ofDeepgramNova3(deepgramNova3)`.
         */
        fun transcriptionEngineConfig(deepgramNova3: DeepgramNova3Config) =
            transcriptionEngineConfig(TranscriptionEngineConfig.ofDeepgramNova3(deepgramNova3))

        /**
         * Alias for calling [transcriptionEngineConfig] with
         * `TranscriptionEngineConfig.ofDeepgramNova3Medical(deepgramNova3Medical)`.
         */
        fun transcriptionEngineConfig(deepgramNova3Medical: DeepgramNova3MedicalConfig) =
            transcriptionEngineConfig(
                TranscriptionEngineConfig.ofDeepgramNova3Medical(deepgramNova3Medical)
            )

        /**
         * Alias for calling [transcriptionEngineConfig] with
         * `TranscriptionEngineConfig.ofDeepgramFlux(deepgramFlux)`.
         */
        fun transcriptionEngineConfig(deepgramFlux: DeepgramFluxConfig) =
            transcriptionEngineConfig(TranscriptionEngineConfig.ofDeepgramFlux(deepgramFlux))

        /**
         * Alias for calling [transcriptionEngineConfig] with
         * `TranscriptionEngineConfig.ofDeepgramFluxMulti(deepgramFluxMulti)`.
         */
        fun transcriptionEngineConfig(deepgramFluxMulti: DeepgramFluxMultiConfig) =
            transcriptionEngineConfig(
                TranscriptionEngineConfig.ofDeepgramFluxMulti(deepgramFluxMulti)
            )

        /**
         * Alias for calling [transcriptionEngineConfig] with
         * `TranscriptionEngineConfig.ofAzure(azure)`.
         */
        fun transcriptionEngineConfig(azure: TranscriptionEngineAzureConfig) =
            transcriptionEngineConfig(TranscriptionEngineConfig.ofAzure(azure))

        /**
         * Alias for calling [transcriptionEngineConfig] with
         * `TranscriptionEngineConfig.ofXai(xai)`.
         */
        fun transcriptionEngineConfig(xai: TranscriptionEngineXaiConfig) =
            transcriptionEngineConfig(TranscriptionEngineConfig.ofXai(xai))

        /**
         * Alias for calling [transcriptionEngineConfig] with
         * `TranscriptionEngineConfig.ofAssemblyai(assemblyai)`.
         */
        fun transcriptionEngineConfig(assemblyai: TranscriptionEngineAssemblyaiConfig) =
            transcriptionEngineConfig(TranscriptionEngineConfig.ofAssemblyai(assemblyai))

        /**
         * Alias for calling [transcriptionEngineConfig] with
         * `TranscriptionEngineConfig.ofSpeechmatics(speechmatics)`.
         */
        fun transcriptionEngineConfig(speechmatics: TranscriptionEngineSpeechmaticsConfig) =
            transcriptionEngineConfig(TranscriptionEngineConfig.ofSpeechmatics(speechmatics))

        /**
         * Alias for calling [transcriptionEngineConfig] with
         * `TranscriptionEngineConfig.ofSoniox(soniox)`.
         */
        fun transcriptionEngineConfig(soniox: TranscriptionEngineSonioxConfig) =
            transcriptionEngineConfig(TranscriptionEngineConfig.ofSoniox(soniox))

        /**
         * Alias for calling [transcriptionEngineConfig] with
         * `TranscriptionEngineConfig.ofParakeet(parakeet)`.
         */
        fun transcriptionEngineConfig(parakeet: TranscriptionEngineParakeetConfig) =
            transcriptionEngineConfig(TranscriptionEngineConfig.ofParakeet(parakeet))

        /**
         * Alias for calling [transcriptionEngineConfig] with
         * `TranscriptionEngineConfig.ofHumain(humain)`.
         */
        fun transcriptionEngineConfig(
            humain: TranscriptionEngineConfig.TranscriptionEngineHumainConfig
        ) = transcriptionEngineConfig(TranscriptionEngineConfig.ofHumain(humain))

        /**
         * Alias for calling [transcriptionEngineConfig] with
         * `TranscriptionEngineConfig.ofReson8(reson8)`.
         */
        fun transcriptionEngineConfig(reson8: TranscriptionEngineReson8Config) =
            transcriptionEngineConfig(TranscriptionEngineConfig.ofReson8(reson8))

        /**
         * Alias for calling [transcriptionEngineConfig] with
         * `TranscriptionEngineConfig.ofFishAudio(fishAudio)`.
         */
        fun transcriptionEngineConfig(fishAudio: TranscriptionEngineFishAudioConfig) =
            transcriptionEngineConfig(TranscriptionEngineConfig.ofFishAudio(fishAudio))

        /**
         * Alias for calling [transcriptionEngineConfig] with
         * `TranscriptionEngineConfig.ofCohere(cohere)`.
         */
        fun transcriptionEngineConfig(cohere: TranscriptionEngineCohereConfig) =
            transcriptionEngineConfig(TranscriptionEngineConfig.ofCohere(cohere))

        /**
         * Alias for calling [transcriptionEngineConfig] with `TranscriptionEngineConfig.ofA(a)`.
         */
        fun transcriptionEngineConfig(a: TranscriptionEngineAConfig) =
            transcriptionEngineConfig(TranscriptionEngineConfig.ofA(a))

        /**
         * Alias for calling [transcriptionEngineConfig] with `TranscriptionEngineConfig.ofB(b)`.
         */
        fun transcriptionEngineConfig(b: TranscriptionEngineBConfig) =
            transcriptionEngineConfig(TranscriptionEngineConfig.ofB(b))

        /**
         * Alias for calling [transcriptionEngineConfig] with
         * `TranscriptionEngineConfig.ofCommunity(community)`.
         */
        fun transcriptionEngineConfig(community: TranscriptionEngineCommunityConfig) =
            transcriptionEngineConfig(TranscriptionEngineConfig.ofCommunity(community))

        /**
         * Indicates which leg of the call will be transcribed. Use `inbound` for the leg that
         * requested the transcription, `outbound` for the other leg, and `both` for both legs of
         * the call. Will default to `inbound`.
         */
        fun transcriptionTracks(transcriptionTracks: String) =
            transcriptionTracks(JsonField.of(transcriptionTracks))

        /**
         * Sets [Builder.transcriptionTracks] to an arbitrary JSON value.
         *
         * You should usually call [Builder.transcriptionTracks] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun transcriptionTracks(transcriptionTracks: JsonField<String>) = apply {
            this.transcriptionTracks = transcriptionTracks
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
         * Returns an immutable instance of [TranscriptionStartRequest].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): TranscriptionStartRequest =
            TranscriptionStartRequest(
                clientState,
                commandId,
                transcriptionEngine,
                transcriptionEngineConfig,
                transcriptionTracks,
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
    fun validate(): TranscriptionStartRequest = apply {
        if (validated) {
            return@apply
        }

        clientState()
        commandId()
        transcriptionEngine()
        transcriptionEngineConfig().ifPresent { it.validate() }
        transcriptionTracks()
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
        (if (clientState.asKnown().isPresent) 1 else 0) +
            (if (commandId.asKnown().isPresent) 1 else 0) +
            (if (transcriptionEngine.asKnown().isPresent) 1 else 0) +
            (transcriptionEngineConfig.asKnown().getOrNull()?.validity() ?: 0) +
            (if (transcriptionTracks.asKnown().isPresent) 1 else 0)

    /**
     * Engine to use for speech recognition. Legacy values `A` - `Google`, `B` - `Telnyx` are
     * supported for backward compatibility. Any other name is the unique name of a
     * community-registered STT engine, called with the key in
     * `transcription_engine_config.api_key_ref` — see
     * [Community STT engines](/docs/voice/stt/community-engines).
     */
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

            @JvmField val GOOGLE = of("Google")

            @JvmField val TELNYX = of("Telnyx")

            @JvmField val DEEPGRAM = of("Deepgram")

            @JvmField val AZURE = of("Azure")

            @JvmField val X_AI = of("xAI")

            @JvmField val ASSEMBLY_AI = of("AssemblyAI")

            @JvmField val SPEECHMATICS = of("Speechmatics")

            @JvmField val SONIOX = of("Soniox")

            @JvmField val PARAKEET = of("Parakeet")

            @JvmField val HUMAIN = of("Humain")

            @JvmField val RESON8 = of("Reson8")

            @JvmField val COHERE = of("Cohere")

            @JvmField val FISH_AUDIO = of("FishAudio")

            @JvmField val A = of("A")

            @JvmField val B = of("B")

            @JvmStatic fun of(value: String) = TranscriptionEngine(JsonField.of(value))
        }

        /** An enum containing [TranscriptionEngine]'s known values. */
        enum class Known {
            GOOGLE,
            TELNYX,
            DEEPGRAM,
            AZURE,
            X_AI,
            ASSEMBLY_AI,
            SPEECHMATICS,
            SONIOX,
            PARAKEET,
            HUMAIN,
            RESON8,
            COHERE,
            FISH_AUDIO,
            A,
            B,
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
            GOOGLE,
            TELNYX,
            DEEPGRAM,
            AZURE,
            X_AI,
            ASSEMBLY_AI,
            SPEECHMATICS,
            SONIOX,
            PARAKEET,
            HUMAIN,
            RESON8,
            COHERE,
            FISH_AUDIO,
            A,
            B,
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
                GOOGLE -> Value.GOOGLE
                TELNYX -> Value.TELNYX
                DEEPGRAM -> Value.DEEPGRAM
                AZURE -> Value.AZURE
                X_AI -> Value.X_AI
                ASSEMBLY_AI -> Value.ASSEMBLY_AI
                SPEECHMATICS -> Value.SPEECHMATICS
                SONIOX -> Value.SONIOX
                PARAKEET -> Value.PARAKEET
                HUMAIN -> Value.HUMAIN
                RESON8 -> Value.RESON8
                COHERE -> Value.COHERE
                FISH_AUDIO -> Value.FISH_AUDIO
                A -> Value.A
                B -> Value.B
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
                GOOGLE -> Known.GOOGLE
                TELNYX -> Known.TELNYX
                DEEPGRAM -> Known.DEEPGRAM
                AZURE -> Known.AZURE
                X_AI -> Known.X_AI
                ASSEMBLY_AI -> Known.ASSEMBLY_AI
                SPEECHMATICS -> Known.SPEECHMATICS
                SONIOX -> Known.SONIOX
                PARAKEET -> Known.PARAKEET
                HUMAIN -> Known.HUMAIN
                RESON8 -> Known.RESON8
                COHERE -> Known.COHERE
                FISH_AUDIO -> Known.FISH_AUDIO
                A -> Known.A
                B -> Known.B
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

    /**
     * Engine-specific settings. For a built-in engine, the object matching `transcription_engine`.
     * For a community engine, its settings: the required `api_key_ref`, and an optional
     * `transcription_model`, `language` and `interim_results`.
     */
    @JsonDeserialize(using = TranscriptionEngineConfig.Deserializer::class)
    @JsonSerialize(using = TranscriptionEngineConfig.Serializer::class)
    class TranscriptionEngineConfig
    private constructor(
        private val google: TranscriptionEngineGoogleConfig? = null,
        private val telnyx: TranscriptionEngineTelnyxConfig? = null,
        private val deepgramNova2: DeepgramNova2Config? = null,
        private val deepgramNova2Specialty: DeepgramNova2SpecialtyConfig? = null,
        private val deepgramNova3: DeepgramNova3Config? = null,
        private val deepgramNova3Medical: DeepgramNova3MedicalConfig? = null,
        private val deepgramFlux: DeepgramFluxConfig? = null,
        private val deepgramFluxMulti: DeepgramFluxMultiConfig? = null,
        private val azure: TranscriptionEngineAzureConfig? = null,
        private val xai: TranscriptionEngineXaiConfig? = null,
        private val assemblyai: TranscriptionEngineAssemblyaiConfig? = null,
        private val speechmatics: TranscriptionEngineSpeechmaticsConfig? = null,
        private val soniox: TranscriptionEngineSonioxConfig? = null,
        private val parakeet: TranscriptionEngineParakeetConfig? = null,
        private val humain: TranscriptionEngineHumainConfig? = null,
        private val reson8: TranscriptionEngineReson8Config? = null,
        private val fishAudio: TranscriptionEngineFishAudioConfig? = null,
        private val cohere: TranscriptionEngineCohereConfig? = null,
        private val a: TranscriptionEngineAConfig? = null,
        private val b: TranscriptionEngineBConfig? = null,
        private val community: TranscriptionEngineCommunityConfig? = null,
        private val _json: JsonValue? = null,
    ) {

        fun google(): Optional<TranscriptionEngineGoogleConfig> = Optional.ofNullable(google)

        fun telnyx(): Optional<TranscriptionEngineTelnyxConfig> = Optional.ofNullable(telnyx)

        fun deepgramNova2(): Optional<DeepgramNova2Config> = Optional.ofNullable(deepgramNova2)

        /**
         * Deepgram Nova-2 specialty models: `deepgram/nova-2-medical` (medical vocabulary) and
         * `deepgram/nova-2-phonecall` (low-bandwidth phone audio). English only.
         */
        fun deepgramNova2Specialty(): Optional<DeepgramNova2SpecialtyConfig> =
            Optional.ofNullable(deepgramNova2Specialty)

        fun deepgramNova3(): Optional<DeepgramNova3Config> = Optional.ofNullable(deepgramNova3)

        /** Deepgram Nova-3 medical model, tuned for medical vocabulary. English only. */
        fun deepgramNova3Medical(): Optional<DeepgramNova3MedicalConfig> =
            Optional.ofNullable(deepgramNova3Medical)

        /**
         * Deepgram Flux (English), a conversational speech recognition model with built-in
         * end-of-turn detection. `smart_format`, `utterance_end_ms`, `hints` and
         * `keywords_boosting` do not apply to Flux.
         */
        fun deepgramFlux(): Optional<DeepgramFluxConfig> = Optional.ofNullable(deepgramFlux)

        /**
         * Deepgram Flux multilingual, a conversational speech recognition model with built-in
         * end-of-turn detection. `smart_format`, `utterance_end_ms`, `hints` and
         * `keywords_boosting` do not apply to Flux.
         */
        fun deepgramFluxMulti(): Optional<DeepgramFluxMultiConfig> =
            Optional.ofNullable(deepgramFluxMulti)

        fun azure(): Optional<TranscriptionEngineAzureConfig> = Optional.ofNullable(azure)

        fun xai(): Optional<TranscriptionEngineXaiConfig> = Optional.ofNullable(xai)

        fun assemblyai(): Optional<TranscriptionEngineAssemblyaiConfig> =
            Optional.ofNullable(assemblyai)

        fun speechmatics(): Optional<TranscriptionEngineSpeechmaticsConfig> =
            Optional.ofNullable(speechmatics)

        fun soniox(): Optional<TranscriptionEngineSonioxConfig> = Optional.ofNullable(soniox)

        fun parakeet(): Optional<TranscriptionEngineParakeetConfig> = Optional.ofNullable(parakeet)

        fun humain(): Optional<TranscriptionEngineHumainConfig> = Optional.ofNullable(humain)

        fun reson8(): Optional<TranscriptionEngineReson8Config> = Optional.ofNullable(reson8)

        fun fishAudio(): Optional<TranscriptionEngineFishAudioConfig> =
            Optional.ofNullable(fishAudio)

        fun cohere(): Optional<TranscriptionEngineCohereConfig> = Optional.ofNullable(cohere)

        fun a(): Optional<TranscriptionEngineAConfig> = Optional.ofNullable(a)

        fun b(): Optional<TranscriptionEngineBConfig> = Optional.ofNullable(b)

        /**
         * Settings for a community STT engine, used with the engine's name in
         * `transcription_engine` (any name that is not a built-in engine). See
         * [Community STT engines](/docs/voice/stt/community-engines).
         */
        fun community(): Optional<TranscriptionEngineCommunityConfig> =
            Optional.ofNullable(community)

        fun isGoogle(): Boolean = google != null

        fun isTelnyx(): Boolean = telnyx != null

        fun isDeepgramNova2(): Boolean = deepgramNova2 != null

        fun isDeepgramNova2Specialty(): Boolean = deepgramNova2Specialty != null

        fun isDeepgramNova3(): Boolean = deepgramNova3 != null

        fun isDeepgramNova3Medical(): Boolean = deepgramNova3Medical != null

        fun isDeepgramFlux(): Boolean = deepgramFlux != null

        fun isDeepgramFluxMulti(): Boolean = deepgramFluxMulti != null

        fun isAzure(): Boolean = azure != null

        fun isXai(): Boolean = xai != null

        fun isAssemblyai(): Boolean = assemblyai != null

        fun isSpeechmatics(): Boolean = speechmatics != null

        fun isSoniox(): Boolean = soniox != null

        fun isParakeet(): Boolean = parakeet != null

        fun isHumain(): Boolean = humain != null

        fun isReson8(): Boolean = reson8 != null

        fun isFishAudio(): Boolean = fishAudio != null

        fun isCohere(): Boolean = cohere != null

        fun isA(): Boolean = a != null

        fun isB(): Boolean = b != null

        fun isCommunity(): Boolean = community != null

        fun asGoogle(): TranscriptionEngineGoogleConfig = google.getOrThrow("google")

        fun asTelnyx(): TranscriptionEngineTelnyxConfig = telnyx.getOrThrow("telnyx")

        fun asDeepgramNova2(): DeepgramNova2Config = deepgramNova2.getOrThrow("deepgramNova2")

        /**
         * Deepgram Nova-2 specialty models: `deepgram/nova-2-medical` (medical vocabulary) and
         * `deepgram/nova-2-phonecall` (low-bandwidth phone audio). English only.
         */
        fun asDeepgramNova2Specialty(): DeepgramNova2SpecialtyConfig =
            deepgramNova2Specialty.getOrThrow("deepgramNova2Specialty")

        fun asDeepgramNova3(): DeepgramNova3Config = deepgramNova3.getOrThrow("deepgramNova3")

        /** Deepgram Nova-3 medical model, tuned for medical vocabulary. English only. */
        fun asDeepgramNova3Medical(): DeepgramNova3MedicalConfig =
            deepgramNova3Medical.getOrThrow("deepgramNova3Medical")

        /**
         * Deepgram Flux (English), a conversational speech recognition model with built-in
         * end-of-turn detection. `smart_format`, `utterance_end_ms`, `hints` and
         * `keywords_boosting` do not apply to Flux.
         */
        fun asDeepgramFlux(): DeepgramFluxConfig = deepgramFlux.getOrThrow("deepgramFlux")

        /**
         * Deepgram Flux multilingual, a conversational speech recognition model with built-in
         * end-of-turn detection. `smart_format`, `utterance_end_ms`, `hints` and
         * `keywords_boosting` do not apply to Flux.
         */
        fun asDeepgramFluxMulti(): DeepgramFluxMultiConfig =
            deepgramFluxMulti.getOrThrow("deepgramFluxMulti")

        fun asAzure(): TranscriptionEngineAzureConfig = azure.getOrThrow("azure")

        fun asXai(): TranscriptionEngineXaiConfig = xai.getOrThrow("xai")

        fun asAssemblyai(): TranscriptionEngineAssemblyaiConfig =
            assemblyai.getOrThrow("assemblyai")

        fun asSpeechmatics(): TranscriptionEngineSpeechmaticsConfig =
            speechmatics.getOrThrow("speechmatics")

        fun asSoniox(): TranscriptionEngineSonioxConfig = soniox.getOrThrow("soniox")

        fun asParakeet(): TranscriptionEngineParakeetConfig = parakeet.getOrThrow("parakeet")

        fun asHumain(): TranscriptionEngineHumainConfig = humain.getOrThrow("humain")

        fun asReson8(): TranscriptionEngineReson8Config = reson8.getOrThrow("reson8")

        fun asFishAudio(): TranscriptionEngineFishAudioConfig = fishAudio.getOrThrow("fishAudio")

        fun asCohere(): TranscriptionEngineCohereConfig = cohere.getOrThrow("cohere")

        fun asA(): TranscriptionEngineAConfig = a.getOrThrow("a")

        fun asB(): TranscriptionEngineBConfig = b.getOrThrow("b")

        /**
         * Settings for a community STT engine, used with the engine's name in
         * `transcription_engine` (any name that is not a built-in engine). See
         * [Community STT engines](/docs/voice/stt/community-engines).
         */
        fun asCommunity(): TranscriptionEngineCommunityConfig = community.getOrThrow("community")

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
         * Optional<String> result = transcriptionEngineConfig.accept(new TranscriptionEngineConfig.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitGoogle(TranscriptionEngineGoogleConfig google) {
         *         return Optional.of(google.toString());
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
                google != null -> visitor.visitGoogle(google)
                telnyx != null -> visitor.visitTelnyx(telnyx)
                deepgramNova2 != null -> visitor.visitDeepgramNova2(deepgramNova2)
                deepgramNova2Specialty != null ->
                    visitor.visitDeepgramNova2Specialty(deepgramNova2Specialty)
                deepgramNova3 != null -> visitor.visitDeepgramNova3(deepgramNova3)
                deepgramNova3Medical != null ->
                    visitor.visitDeepgramNova3Medical(deepgramNova3Medical)
                deepgramFlux != null -> visitor.visitDeepgramFlux(deepgramFlux)
                deepgramFluxMulti != null -> visitor.visitDeepgramFluxMulti(deepgramFluxMulti)
                azure != null -> visitor.visitAzure(azure)
                xai != null -> visitor.visitXai(xai)
                assemblyai != null -> visitor.visitAssemblyai(assemblyai)
                speechmatics != null -> visitor.visitSpeechmatics(speechmatics)
                soniox != null -> visitor.visitSoniox(soniox)
                parakeet != null -> visitor.visitParakeet(parakeet)
                humain != null -> visitor.visitHumain(humain)
                reson8 != null -> visitor.visitReson8(reson8)
                fishAudio != null -> visitor.visitFishAudio(fishAudio)
                cohere != null -> visitor.visitCohere(cohere)
                a != null -> visitor.visitA(a)
                b != null -> visitor.visitB(b)
                community != null -> visitor.visitCommunity(community)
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
        fun validate(): TranscriptionEngineConfig = apply {
            if (validated) {
                return@apply
            }

            accept(
                object : Visitor<Unit> {
                    override fun visitGoogle(google: TranscriptionEngineGoogleConfig) {
                        google.validate()
                    }

                    override fun visitTelnyx(telnyx: TranscriptionEngineTelnyxConfig) {
                        telnyx.validate()
                    }

                    override fun visitDeepgramNova2(deepgramNova2: DeepgramNova2Config) {
                        deepgramNova2.validate()
                    }

                    override fun visitDeepgramNova2Specialty(
                        deepgramNova2Specialty: DeepgramNova2SpecialtyConfig
                    ) {
                        deepgramNova2Specialty.validate()
                    }

                    override fun visitDeepgramNova3(deepgramNova3: DeepgramNova3Config) {
                        deepgramNova3.validate()
                    }

                    override fun visitDeepgramNova3Medical(
                        deepgramNova3Medical: DeepgramNova3MedicalConfig
                    ) {
                        deepgramNova3Medical.validate()
                    }

                    override fun visitDeepgramFlux(deepgramFlux: DeepgramFluxConfig) {
                        deepgramFlux.validate()
                    }

                    override fun visitDeepgramFluxMulti(
                        deepgramFluxMulti: DeepgramFluxMultiConfig
                    ) {
                        deepgramFluxMulti.validate()
                    }

                    override fun visitAzure(azure: TranscriptionEngineAzureConfig) {
                        azure.validate()
                    }

                    override fun visitXai(xai: TranscriptionEngineXaiConfig) {
                        xai.validate()
                    }

                    override fun visitAssemblyai(assemblyai: TranscriptionEngineAssemblyaiConfig) {
                        assemblyai.validate()
                    }

                    override fun visitSpeechmatics(
                        speechmatics: TranscriptionEngineSpeechmaticsConfig
                    ) {
                        speechmatics.validate()
                    }

                    override fun visitSoniox(soniox: TranscriptionEngineSonioxConfig) {
                        soniox.validate()
                    }

                    override fun visitParakeet(parakeet: TranscriptionEngineParakeetConfig) {
                        parakeet.validate()
                    }

                    override fun visitHumain(humain: TranscriptionEngineHumainConfig) {
                        humain.validate()
                    }

                    override fun visitReson8(reson8: TranscriptionEngineReson8Config) {
                        reson8.validate()
                    }

                    override fun visitFishAudio(fishAudio: TranscriptionEngineFishAudioConfig) {
                        fishAudio.validate()
                    }

                    override fun visitCohere(cohere: TranscriptionEngineCohereConfig) {
                        cohere.validate()
                    }

                    override fun visitA(a: TranscriptionEngineAConfig) {
                        a.validate()
                    }

                    override fun visitB(b: TranscriptionEngineBConfig) {
                        b.validate()
                    }

                    override fun visitCommunity(community: TranscriptionEngineCommunityConfig) {
                        community.validate()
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
                    override fun visitGoogle(google: TranscriptionEngineGoogleConfig) =
                        google.validity()

                    override fun visitTelnyx(telnyx: TranscriptionEngineTelnyxConfig) =
                        telnyx.validity()

                    override fun visitDeepgramNova2(deepgramNova2: DeepgramNova2Config) =
                        deepgramNova2.validity()

                    override fun visitDeepgramNova2Specialty(
                        deepgramNova2Specialty: DeepgramNova2SpecialtyConfig
                    ) = deepgramNova2Specialty.validity()

                    override fun visitDeepgramNova3(deepgramNova3: DeepgramNova3Config) =
                        deepgramNova3.validity()

                    override fun visitDeepgramNova3Medical(
                        deepgramNova3Medical: DeepgramNova3MedicalConfig
                    ) = deepgramNova3Medical.validity()

                    override fun visitDeepgramFlux(deepgramFlux: DeepgramFluxConfig) =
                        deepgramFlux.validity()

                    override fun visitDeepgramFluxMulti(
                        deepgramFluxMulti: DeepgramFluxMultiConfig
                    ) = deepgramFluxMulti.validity()

                    override fun visitAzure(azure: TranscriptionEngineAzureConfig) =
                        azure.validity()

                    override fun visitXai(xai: TranscriptionEngineXaiConfig) = xai.validity()

                    override fun visitAssemblyai(assemblyai: TranscriptionEngineAssemblyaiConfig) =
                        assemblyai.validity()

                    override fun visitSpeechmatics(
                        speechmatics: TranscriptionEngineSpeechmaticsConfig
                    ) = speechmatics.validity()

                    override fun visitSoniox(soniox: TranscriptionEngineSonioxConfig) =
                        soniox.validity()

                    override fun visitParakeet(parakeet: TranscriptionEngineParakeetConfig) =
                        parakeet.validity()

                    override fun visitHumain(humain: TranscriptionEngineHumainConfig) =
                        humain.validity()

                    override fun visitReson8(reson8: TranscriptionEngineReson8Config) =
                        reson8.validity()

                    override fun visitFishAudio(fishAudio: TranscriptionEngineFishAudioConfig) =
                        fishAudio.validity()

                    override fun visitCohere(cohere: TranscriptionEngineCohereConfig) =
                        cohere.validity()

                    override fun visitA(a: TranscriptionEngineAConfig) = a.validity()

                    override fun visitB(b: TranscriptionEngineBConfig) = b.validity()

                    override fun visitCommunity(community: TranscriptionEngineCommunityConfig) =
                        community.validity()

                    override fun unknown(json: JsonValue?) = 0
                }
            )

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is TranscriptionEngineConfig &&
                google == other.google &&
                telnyx == other.telnyx &&
                deepgramNova2 == other.deepgramNova2 &&
                deepgramNova2Specialty == other.deepgramNova2Specialty &&
                deepgramNova3 == other.deepgramNova3 &&
                deepgramNova3Medical == other.deepgramNova3Medical &&
                deepgramFlux == other.deepgramFlux &&
                deepgramFluxMulti == other.deepgramFluxMulti &&
                azure == other.azure &&
                xai == other.xai &&
                assemblyai == other.assemblyai &&
                speechmatics == other.speechmatics &&
                soniox == other.soniox &&
                parakeet == other.parakeet &&
                humain == other.humain &&
                reson8 == other.reson8 &&
                fishAudio == other.fishAudio &&
                cohere == other.cohere &&
                a == other.a &&
                b == other.b &&
                community == other.community
        }

        override fun hashCode(): Int =
            Objects.hash(
                google,
                telnyx,
                deepgramNova2,
                deepgramNova2Specialty,
                deepgramNova3,
                deepgramNova3Medical,
                deepgramFlux,
                deepgramFluxMulti,
                azure,
                xai,
                assemblyai,
                speechmatics,
                soniox,
                parakeet,
                humain,
                reson8,
                fishAudio,
                cohere,
                a,
                b,
                community,
            )

        override fun toString(): String =
            when {
                google != null -> "TranscriptionEngineConfig{google=$google}"
                telnyx != null -> "TranscriptionEngineConfig{telnyx=$telnyx}"
                deepgramNova2 != null -> "TranscriptionEngineConfig{deepgramNova2=$deepgramNova2}"
                deepgramNova2Specialty != null ->
                    "TranscriptionEngineConfig{deepgramNova2Specialty=$deepgramNova2Specialty}"
                deepgramNova3 != null -> "TranscriptionEngineConfig{deepgramNova3=$deepgramNova3}"
                deepgramNova3Medical != null ->
                    "TranscriptionEngineConfig{deepgramNova3Medical=$deepgramNova3Medical}"
                deepgramFlux != null -> "TranscriptionEngineConfig{deepgramFlux=$deepgramFlux}"
                deepgramFluxMulti != null ->
                    "TranscriptionEngineConfig{deepgramFluxMulti=$deepgramFluxMulti}"
                azure != null -> "TranscriptionEngineConfig{azure=$azure}"
                xai != null -> "TranscriptionEngineConfig{xai=$xai}"
                assemblyai != null -> "TranscriptionEngineConfig{assemblyai=$assemblyai}"
                speechmatics != null -> "TranscriptionEngineConfig{speechmatics=$speechmatics}"
                soniox != null -> "TranscriptionEngineConfig{soniox=$soniox}"
                parakeet != null -> "TranscriptionEngineConfig{parakeet=$parakeet}"
                humain != null -> "TranscriptionEngineConfig{humain=$humain}"
                reson8 != null -> "TranscriptionEngineConfig{reson8=$reson8}"
                fishAudio != null -> "TranscriptionEngineConfig{fishAudio=$fishAudio}"
                cohere != null -> "TranscriptionEngineConfig{cohere=$cohere}"
                a != null -> "TranscriptionEngineConfig{a=$a}"
                b != null -> "TranscriptionEngineConfig{b=$b}"
                community != null -> "TranscriptionEngineConfig{community=$community}"
                _json != null -> "TranscriptionEngineConfig{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid TranscriptionEngineConfig")
            }

        companion object {

            @JvmStatic
            fun ofGoogle(google: TranscriptionEngineGoogleConfig) =
                TranscriptionEngineConfig(google = google)

            @JvmStatic
            fun ofTelnyx(telnyx: TranscriptionEngineTelnyxConfig) =
                TranscriptionEngineConfig(telnyx = telnyx)

            @JvmStatic
            fun ofDeepgramNova2(deepgramNova2: DeepgramNova2Config) =
                TranscriptionEngineConfig(deepgramNova2 = deepgramNova2)

            /**
             * Deepgram Nova-2 specialty models: `deepgram/nova-2-medical` (medical vocabulary) and
             * `deepgram/nova-2-phonecall` (low-bandwidth phone audio). English only.
             */
            @JvmStatic
            fun ofDeepgramNova2Specialty(deepgramNova2Specialty: DeepgramNova2SpecialtyConfig) =
                TranscriptionEngineConfig(deepgramNova2Specialty = deepgramNova2Specialty)

            @JvmStatic
            fun ofDeepgramNova3(deepgramNova3: DeepgramNova3Config) =
                TranscriptionEngineConfig(deepgramNova3 = deepgramNova3)

            /** Deepgram Nova-3 medical model, tuned for medical vocabulary. English only. */
            @JvmStatic
            fun ofDeepgramNova3Medical(deepgramNova3Medical: DeepgramNova3MedicalConfig) =
                TranscriptionEngineConfig(deepgramNova3Medical = deepgramNova3Medical)

            /**
             * Deepgram Flux (English), a conversational speech recognition model with built-in
             * end-of-turn detection. `smart_format`, `utterance_end_ms`, `hints` and
             * `keywords_boosting` do not apply to Flux.
             */
            @JvmStatic
            fun ofDeepgramFlux(deepgramFlux: DeepgramFluxConfig) =
                TranscriptionEngineConfig(deepgramFlux = deepgramFlux)

            /**
             * Deepgram Flux multilingual, a conversational speech recognition model with built-in
             * end-of-turn detection. `smart_format`, `utterance_end_ms`, `hints` and
             * `keywords_boosting` do not apply to Flux.
             */
            @JvmStatic
            fun ofDeepgramFluxMulti(deepgramFluxMulti: DeepgramFluxMultiConfig) =
                TranscriptionEngineConfig(deepgramFluxMulti = deepgramFluxMulti)

            @JvmStatic
            fun ofAzure(azure: TranscriptionEngineAzureConfig) =
                TranscriptionEngineConfig(azure = azure)

            @JvmStatic
            fun ofXai(xai: TranscriptionEngineXaiConfig) = TranscriptionEngineConfig(xai = xai)

            @JvmStatic
            fun ofAssemblyai(assemblyai: TranscriptionEngineAssemblyaiConfig) =
                TranscriptionEngineConfig(assemblyai = assemblyai)

            @JvmStatic
            fun ofSpeechmatics(speechmatics: TranscriptionEngineSpeechmaticsConfig) =
                TranscriptionEngineConfig(speechmatics = speechmatics)

            @JvmStatic
            fun ofSoniox(soniox: TranscriptionEngineSonioxConfig) =
                TranscriptionEngineConfig(soniox = soniox)

            @JvmStatic
            fun ofParakeet(parakeet: TranscriptionEngineParakeetConfig) =
                TranscriptionEngineConfig(parakeet = parakeet)

            @JvmStatic
            fun ofHumain(humain: TranscriptionEngineHumainConfig) =
                TranscriptionEngineConfig(humain = humain)

            @JvmStatic
            fun ofReson8(reson8: TranscriptionEngineReson8Config) =
                TranscriptionEngineConfig(reson8 = reson8)

            @JvmStatic
            fun ofFishAudio(fishAudio: TranscriptionEngineFishAudioConfig) =
                TranscriptionEngineConfig(fishAudio = fishAudio)

            @JvmStatic
            fun ofCohere(cohere: TranscriptionEngineCohereConfig) =
                TranscriptionEngineConfig(cohere = cohere)

            @JvmStatic fun ofA(a: TranscriptionEngineAConfig) = TranscriptionEngineConfig(a = a)

            @JvmStatic fun ofB(b: TranscriptionEngineBConfig) = TranscriptionEngineConfig(b = b)

            /**
             * Settings for a community STT engine, used with the engine's name in
             * `transcription_engine` (any name that is not a built-in engine). See
             * [Community STT engines](/docs/voice/stt/community-engines).
             */
            @JvmStatic
            fun ofCommunity(community: TranscriptionEngineCommunityConfig) =
                TranscriptionEngineConfig(community = community)
        }

        /**
         * An interface that defines how to map each variant of [TranscriptionEngineConfig] to a
         * value of type [T].
         */
        interface Visitor<out T> {

            fun visitGoogle(google: TranscriptionEngineGoogleConfig): T

            fun visitTelnyx(telnyx: TranscriptionEngineTelnyxConfig): T

            fun visitDeepgramNova2(deepgramNova2: DeepgramNova2Config): T

            /**
             * Deepgram Nova-2 specialty models: `deepgram/nova-2-medical` (medical vocabulary) and
             * `deepgram/nova-2-phonecall` (low-bandwidth phone audio). English only.
             */
            fun visitDeepgramNova2Specialty(deepgramNova2Specialty: DeepgramNova2SpecialtyConfig): T

            fun visitDeepgramNova3(deepgramNova3: DeepgramNova3Config): T

            /** Deepgram Nova-3 medical model, tuned for medical vocabulary. English only. */
            fun visitDeepgramNova3Medical(deepgramNova3Medical: DeepgramNova3MedicalConfig): T

            /**
             * Deepgram Flux (English), a conversational speech recognition model with built-in
             * end-of-turn detection. `smart_format`, `utterance_end_ms`, `hints` and
             * `keywords_boosting` do not apply to Flux.
             */
            fun visitDeepgramFlux(deepgramFlux: DeepgramFluxConfig): T

            /**
             * Deepgram Flux multilingual, a conversational speech recognition model with built-in
             * end-of-turn detection. `smart_format`, `utterance_end_ms`, `hints` and
             * `keywords_boosting` do not apply to Flux.
             */
            fun visitDeepgramFluxMulti(deepgramFluxMulti: DeepgramFluxMultiConfig): T

            fun visitAzure(azure: TranscriptionEngineAzureConfig): T

            fun visitXai(xai: TranscriptionEngineXaiConfig): T

            fun visitAssemblyai(assemblyai: TranscriptionEngineAssemblyaiConfig): T

            fun visitSpeechmatics(speechmatics: TranscriptionEngineSpeechmaticsConfig): T

            fun visitSoniox(soniox: TranscriptionEngineSonioxConfig): T

            fun visitParakeet(parakeet: TranscriptionEngineParakeetConfig): T

            fun visitHumain(humain: TranscriptionEngineHumainConfig): T

            fun visitReson8(reson8: TranscriptionEngineReson8Config): T

            fun visitFishAudio(fishAudio: TranscriptionEngineFishAudioConfig): T

            fun visitCohere(cohere: TranscriptionEngineCohereConfig): T

            fun visitA(a: TranscriptionEngineAConfig): T

            fun visitB(b: TranscriptionEngineBConfig): T

            /**
             * Settings for a community STT engine, used with the engine's name in
             * `transcription_engine` (any name that is not a built-in engine). See
             * [Community STT engines](/docs/voice/stt/community-engines).
             */
            fun visitCommunity(community: TranscriptionEngineCommunityConfig): T

            /**
             * Maps an unknown variant of [TranscriptionEngineConfig] to a value of type [T].
             *
             * An instance of [TranscriptionEngineConfig] can contain an unknown variant if it was
             * deserialized from data that doesn't match any known variant. For example, if the SDK
             * is on an older version than the API, then the API may respond with new variants that
             * the SDK is unaware of.
             *
             * @throws TelnyxInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw TelnyxInvalidDataException("Unknown TranscriptionEngineConfig: $json")
            }
        }

        internal class Deserializer :
            BaseDeserializer<TranscriptionEngineConfig>(TranscriptionEngineConfig::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): TranscriptionEngineConfig {
                val json = JsonValue.fromJsonNode(node)

                val bestMatches =
                    sequenceOf(
                            tryDeserialize(node, jacksonTypeRef<TranscriptionEngineGoogleConfig>())
                                ?.let { TranscriptionEngineConfig(google = it, _json = json) },
                            tryDeserialize(node, jacksonTypeRef<TranscriptionEngineTelnyxConfig>())
                                ?.let { TranscriptionEngineConfig(telnyx = it, _json = json) },
                            tryDeserialize(node, jacksonTypeRef<DeepgramNova2Config>())?.let {
                                TranscriptionEngineConfig(deepgramNova2 = it, _json = json)
                            },
                            tryDeserialize(node, jacksonTypeRef<DeepgramNova2SpecialtyConfig>())
                                ?.let {
                                    TranscriptionEngineConfig(
                                        deepgramNova2Specialty = it,
                                        _json = json,
                                    )
                                },
                            tryDeserialize(node, jacksonTypeRef<DeepgramNova3Config>())?.let {
                                TranscriptionEngineConfig(deepgramNova3 = it, _json = json)
                            },
                            tryDeserialize(node, jacksonTypeRef<DeepgramNova3MedicalConfig>())
                                ?.let {
                                    TranscriptionEngineConfig(
                                        deepgramNova3Medical = it,
                                        _json = json,
                                    )
                                },
                            tryDeserialize(node, jacksonTypeRef<DeepgramFluxConfig>())?.let {
                                TranscriptionEngineConfig(deepgramFlux = it, _json = json)
                            },
                            tryDeserialize(node, jacksonTypeRef<DeepgramFluxMultiConfig>())?.let {
                                TranscriptionEngineConfig(deepgramFluxMulti = it, _json = json)
                            },
                            tryDeserialize(node, jacksonTypeRef<TranscriptionEngineAzureConfig>())
                                ?.let { TranscriptionEngineConfig(azure = it, _json = json) },
                            tryDeserialize(node, jacksonTypeRef<TranscriptionEngineXaiConfig>())
                                ?.let { TranscriptionEngineConfig(xai = it, _json = json) },
                            tryDeserialize(
                                    node,
                                    jacksonTypeRef<TranscriptionEngineAssemblyaiConfig>(),
                                )
                                ?.let { TranscriptionEngineConfig(assemblyai = it, _json = json) },
                            tryDeserialize(
                                    node,
                                    jacksonTypeRef<TranscriptionEngineSpeechmaticsConfig>(),
                                )
                                ?.let {
                                    TranscriptionEngineConfig(speechmatics = it, _json = json)
                                },
                            tryDeserialize(node, jacksonTypeRef<TranscriptionEngineSonioxConfig>())
                                ?.let { TranscriptionEngineConfig(soniox = it, _json = json) },
                            tryDeserialize(
                                    node,
                                    jacksonTypeRef<TranscriptionEngineParakeetConfig>(),
                                )
                                ?.let { TranscriptionEngineConfig(parakeet = it, _json = json) },
                            tryDeserialize(node, jacksonTypeRef<TranscriptionEngineHumainConfig>())
                                ?.let { TranscriptionEngineConfig(humain = it, _json = json) },
                            tryDeserialize(node, jacksonTypeRef<TranscriptionEngineReson8Config>())
                                ?.let { TranscriptionEngineConfig(reson8 = it, _json = json) },
                            tryDeserialize(
                                    node,
                                    jacksonTypeRef<TranscriptionEngineFishAudioConfig>(),
                                )
                                ?.let { TranscriptionEngineConfig(fishAudio = it, _json = json) },
                            tryDeserialize(node, jacksonTypeRef<TranscriptionEngineCohereConfig>())
                                ?.let { TranscriptionEngineConfig(cohere = it, _json = json) },
                            tryDeserialize(node, jacksonTypeRef<TranscriptionEngineAConfig>())
                                ?.let { TranscriptionEngineConfig(a = it, _json = json) },
                            tryDeserialize(node, jacksonTypeRef<TranscriptionEngineBConfig>())
                                ?.let { TranscriptionEngineConfig(b = it, _json = json) },
                            tryDeserialize(
                                    node,
                                    jacksonTypeRef<TranscriptionEngineCommunityConfig>(),
                                )
                                ?.let { TranscriptionEngineConfig(community = it, _json = json) },
                        )
                        .filterNotNull()
                        .allMaxBy { it.validity() }
                        .toList()
                return when (bestMatches.size) {
                    // This can happen if what we're deserializing is completely incompatible with
                    // all the possible variants (e.g. deserializing from boolean).
                    0 -> TranscriptionEngineConfig(_json = json)
                    1 -> bestMatches.single()
                    // If there's more than one match with the highest validity, then use the first
                    // completely valid match, or simply the first match if none are completely
                    // valid.
                    else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                }
            }
        }

        internal class Serializer :
            BaseSerializer<TranscriptionEngineConfig>(TranscriptionEngineConfig::class) {

            override fun serialize(
                value: TranscriptionEngineConfig,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.google != null -> generator.writeObject(value.google)
                    value.telnyx != null -> generator.writeObject(value.telnyx)
                    value.deepgramNova2 != null -> generator.writeObject(value.deepgramNova2)
                    value.deepgramNova2Specialty != null ->
                        generator.writeObject(value.deepgramNova2Specialty)
                    value.deepgramNova3 != null -> generator.writeObject(value.deepgramNova3)
                    value.deepgramNova3Medical != null ->
                        generator.writeObject(value.deepgramNova3Medical)
                    value.deepgramFlux != null -> generator.writeObject(value.deepgramFlux)
                    value.deepgramFluxMulti != null ->
                        generator.writeObject(value.deepgramFluxMulti)
                    value.azure != null -> generator.writeObject(value.azure)
                    value.xai != null -> generator.writeObject(value.xai)
                    value.assemblyai != null -> generator.writeObject(value.assemblyai)
                    value.speechmatics != null -> generator.writeObject(value.speechmatics)
                    value.soniox != null -> generator.writeObject(value.soniox)
                    value.parakeet != null -> generator.writeObject(value.parakeet)
                    value.humain != null -> generator.writeObject(value.humain)
                    value.reson8 != null -> generator.writeObject(value.reson8)
                    value.fishAudio != null -> generator.writeObject(value.fishAudio)
                    value.cohere != null -> generator.writeObject(value.cohere)
                    value.a != null -> generator.writeObject(value.a)
                    value.b != null -> generator.writeObject(value.b)
                    value.community != null -> generator.writeObject(value.community)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid TranscriptionEngineConfig")
                }
            }
        }

        class TranscriptionEngineHumainConfig
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val language: JsonField<Language>,
            private val transcriptionEngine: JsonField<TranscriptionEngine>,
            private val transcriptionModel: JsonField<TranscriptionModel>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("language")
                @ExcludeMissing
                language: JsonField<Language> = JsonMissing.of(),
                @JsonProperty("transcription_engine")
                @ExcludeMissing
                transcriptionEngine: JsonField<TranscriptionEngine> = JsonMissing.of(),
                @JsonProperty("transcription_model")
                @ExcludeMissing
                transcriptionModel: JsonField<TranscriptionModel> = JsonMissing.of(),
            ) : this(language, transcriptionEngine, transcriptionModel, mutableMapOf())

            /**
             * The language of the audio to be transcribed. `codeswitch` enables Arabic/English
             * code-switching. `auto` resolves server-side to code-switching.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun language(): Optional<Language> = language.getOptional("language")

            /**
             * Engine identifier for Humain transcription service
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun transcriptionEngine(): Optional<TranscriptionEngine> =
                transcriptionEngine.getOptional("transcription_engine")

            /**
             * The model to use for transcription.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun transcriptionModel(): Optional<TranscriptionModel> =
                transcriptionModel.getOptional("transcription_model")

            /**
             * Returns the raw JSON value of [language].
             *
             * Unlike [language], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("language")
            @ExcludeMissing
            fun _language(): JsonField<Language> = language

            /**
             * Returns the raw JSON value of [transcriptionEngine].
             *
             * Unlike [transcriptionEngine], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("transcription_engine")
            @ExcludeMissing
            fun _transcriptionEngine(): JsonField<TranscriptionEngine> = transcriptionEngine

            /**
             * Returns the raw JSON value of [transcriptionModel].
             *
             * Unlike [transcriptionModel], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("transcription_model")
            @ExcludeMissing
            fun _transcriptionModel(): JsonField<TranscriptionModel> = transcriptionModel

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
                 * [TranscriptionEngineHumainConfig].
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [TranscriptionEngineHumainConfig]. */
            class Builder internal constructor() {

                private var language: JsonField<Language> = JsonMissing.of()
                private var transcriptionEngine: JsonField<TranscriptionEngine> = JsonMissing.of()
                private var transcriptionModel: JsonField<TranscriptionModel> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(
                    transcriptionEngineHumainConfig: TranscriptionEngineHumainConfig
                ) = apply {
                    language = transcriptionEngineHumainConfig.language
                    transcriptionEngine = transcriptionEngineHumainConfig.transcriptionEngine
                    transcriptionModel = transcriptionEngineHumainConfig.transcriptionModel
                    additionalProperties =
                        transcriptionEngineHumainConfig.additionalProperties.toMutableMap()
                }

                /**
                 * The language of the audio to be transcribed. `codeswitch` enables Arabic/English
                 * code-switching. `auto` resolves server-side to code-switching.
                 */
                fun language(language: Language) = language(JsonField.of(language))

                /**
                 * Sets [Builder.language] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.language] with a well-typed [Language] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun language(language: JsonField<Language>) = apply { this.language = language }

                /** Engine identifier for Humain transcription service */
                fun transcriptionEngine(transcriptionEngine: TranscriptionEngine) =
                    transcriptionEngine(JsonField.of(transcriptionEngine))

                /**
                 * Sets [Builder.transcriptionEngine] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.transcriptionEngine] with a well-typed
                 * [TranscriptionEngine] value instead. This method is primarily for setting the
                 * field to an undocumented or not yet supported value.
                 */
                fun transcriptionEngine(transcriptionEngine: JsonField<TranscriptionEngine>) =
                    apply {
                        this.transcriptionEngine = transcriptionEngine
                    }

                /** The model to use for transcription. */
                fun transcriptionModel(transcriptionModel: TranscriptionModel) =
                    transcriptionModel(JsonField.of(transcriptionModel))

                /**
                 * Sets [Builder.transcriptionModel] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.transcriptionModel] with a well-typed
                 * [TranscriptionModel] value instead. This method is primarily for setting the
                 * field to an undocumented or not yet supported value.
                 */
                fun transcriptionModel(transcriptionModel: JsonField<TranscriptionModel>) = apply {
                    this.transcriptionModel = transcriptionModel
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
                 * Returns an immutable instance of [TranscriptionEngineHumainConfig].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): TranscriptionEngineHumainConfig =
                    TranscriptionEngineHumainConfig(
                        language,
                        transcriptionEngine,
                        transcriptionModel,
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
            fun validate(): TranscriptionEngineHumainConfig = apply {
                if (validated) {
                    return@apply
                }

                language().ifPresent { it.validate() }
                transcriptionEngine().ifPresent { it.validate() }
                transcriptionModel().ifPresent { it.validate() }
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
                (language.asKnown().getOrNull()?.validity() ?: 0) +
                    (transcriptionEngine.asKnown().getOrNull()?.validity() ?: 0) +
                    (transcriptionModel.asKnown().getOrNull()?.validity() ?: 0)

            /**
             * The language of the audio to be transcribed. `codeswitch` enables Arabic/English
             * code-switching. `auto` resolves server-side to code-switching.
             */
            class Language @JsonCreator private constructor(private val value: JsonField<String>) :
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

                    @JvmField val AR = of("ar")

                    @JvmField val EN = of("en")

                    @JvmField val CODESWITCH = of("codeswitch")

                    @JvmField val AUTO = of("auto")

                    @JvmStatic fun of(value: String) = Language(JsonField.of(value))
                }

                /** An enum containing [Language]'s known values. */
                enum class Known {
                    AR,
                    EN,
                    CODESWITCH,
                    AUTO,
                }

                /**
                 * An enum containing [Language]'s known values, as well as an [_UNKNOWN] member.
                 *
                 * An instance of [Language] can contain an unknown value in a couple of cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    AR,
                    EN,
                    CODESWITCH,
                    AUTO,
                    /**
                     * An enum member indicating that [Language] was instantiated with an unknown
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
                        AR -> Value.AR
                        EN -> Value.EN
                        CODESWITCH -> Value.CODESWITCH
                        AUTO -> Value.AUTO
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
                        AR -> Known.AR
                        EN -> Known.EN
                        CODESWITCH -> Known.CODESWITCH
                        AUTO -> Known.AUTO
                        else -> throw TelnyxInvalidDataException("Unknown Language: $value")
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
                fun validate(): Language = apply {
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

                    return other is Language && value == other.value
                }

                override fun hashCode() = value.hashCode()

                override fun toString() = value.toString()
            }

            /** Engine identifier for Humain transcription service */
            class TranscriptionEngine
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

                    @JvmField val HUMAIN = of("Humain")

                    @JvmStatic fun of(value: String) = TranscriptionEngine(JsonField.of(value))
                }

                /** An enum containing [TranscriptionEngine]'s known values. */
                enum class Known {
                    HUMAIN
                }

                /**
                 * An enum containing [TranscriptionEngine]'s known values, as well as an [_UNKNOWN]
                 * member.
                 *
                 * An instance of [TranscriptionEngine] can contain an unknown value in a couple of
                 * cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    HUMAIN,
                    /**
                     * An enum member indicating that [TranscriptionEngine] was instantiated with an
                     * unknown value.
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
                        HUMAIN -> Value.HUMAIN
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
                        HUMAIN -> Known.HUMAIN
                        else ->
                            throw TelnyxInvalidDataException("Unknown TranscriptionEngine: $value")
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

            /** The model to use for transcription. */
            class TranscriptionModel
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

                    @JvmField val HUMAIN_REALTIME = of("humain/realtime")

                    @JvmStatic fun of(value: String) = TranscriptionModel(JsonField.of(value))
                }

                /** An enum containing [TranscriptionModel]'s known values. */
                enum class Known {
                    HUMAIN_REALTIME
                }

                /**
                 * An enum containing [TranscriptionModel]'s known values, as well as an [_UNKNOWN]
                 * member.
                 *
                 * An instance of [TranscriptionModel] can contain an unknown value in a couple of
                 * cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    HUMAIN_REALTIME,
                    /**
                     * An enum member indicating that [TranscriptionModel] was instantiated with an
                     * unknown value.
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
                        HUMAIN_REALTIME -> Value.HUMAIN_REALTIME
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
                        HUMAIN_REALTIME -> Known.HUMAIN_REALTIME
                        else ->
                            throw TelnyxInvalidDataException("Unknown TranscriptionModel: $value")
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
                fun validate(): TranscriptionModel = apply {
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

                    return other is TranscriptionModel && value == other.value
                }

                override fun hashCode() = value.hashCode()

                override fun toString() = value.toString()
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is TranscriptionEngineHumainConfig &&
                    language == other.language &&
                    transcriptionEngine == other.transcriptionEngine &&
                    transcriptionModel == other.transcriptionModel &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    language,
                    transcriptionEngine,
                    transcriptionModel,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "TranscriptionEngineHumainConfig{language=$language, transcriptionEngine=$transcriptionEngine, transcriptionModel=$transcriptionModel, additionalProperties=$additionalProperties}"
        }
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is TranscriptionStartRequest &&
            clientState == other.clientState &&
            commandId == other.commandId &&
            transcriptionEngine == other.transcriptionEngine &&
            transcriptionEngineConfig == other.transcriptionEngineConfig &&
            transcriptionTracks == other.transcriptionTracks &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            clientState,
            commandId,
            transcriptionEngine,
            transcriptionEngineConfig,
            transcriptionTracks,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "TranscriptionStartRequest{clientState=$clientState, commandId=$commandId, transcriptionEngine=$transcriptionEngine, transcriptionEngineConfig=$transcriptionEngineConfig, transcriptionTracks=$transcriptionTracks, additionalProperties=$additionalProperties}"
}
