// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.calls.actions

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.telnyx.sdk.core.ExcludeMissing
import com.telnyx.sdk.core.JsonField
import com.telnyx.sdk.core.JsonMissing
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.errors.TelnyxInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional

/**
 * Settings for a community STT engine, used with the engine's name in `transcription_engine` (any
 * name that is not a built-in engine). See
 * [Community STT engines](/docs/voice/stt/community-engines).
 */
class TranscriptionEngineCommunityConfig
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val apiKeyRef: JsonField<String>,
    private val interimResults: JsonField<Boolean>,
    private val language: JsonField<String>,
    private val transcriptionModel: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("api_key_ref")
        @ExcludeMissing
        apiKeyRef: JsonField<String> = JsonMissing.of(),
        @JsonProperty("interim_results")
        @ExcludeMissing
        interimResults: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("language") @ExcludeMissing language: JsonField<String> = JsonMissing.of(),
        @JsonProperty("transcription_model")
        @ExcludeMissing
        transcriptionModel: JsonField<String> = JsonMissing.of(),
    ) : this(apiKeyRef, interimResults, language, transcriptionModel, mutableMapOf())

    /**
     * The identifier of the
     * [integration secret](/api-reference/integration-secrets/create-a-secret) in your organization
     * that holds the key the engine expects. The engine is called with your own key: Telnyx holds
     * none for it.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun apiKeyRef(): String = apiKeyRef.getRequired("api_key_ref")

    /**
     * Whether to send interim (non-final) transcription results in addition to final ones.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun interimResults(): Optional<Boolean> = interimResults.getOptional("interim_results")

    /**
     * The language of the audio to be transcribed. Unlike the built-in engines, this isn't checked
     * against a fixed list: it is passed through to the registered engine, which accepts the
     * languages its selected model lists. `auto` resolves to that model's language when it lists
     * only one.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun language(): Optional<String> = language.getOptional("language")

    /**
     * One of the community engine's own models, as listed in its `models`. Without it, the engine's
     * default model is used.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun transcriptionModel(): Optional<String> =
        transcriptionModel.getOptional("transcription_model")

    /**
     * Returns the raw JSON value of [apiKeyRef].
     *
     * Unlike [apiKeyRef], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("api_key_ref") @ExcludeMissing fun _apiKeyRef(): JsonField<String> = apiKeyRef

    /**
     * Returns the raw JSON value of [interimResults].
     *
     * Unlike [interimResults], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("interim_results")
    @ExcludeMissing
    fun _interimResults(): JsonField<Boolean> = interimResults

    /**
     * Returns the raw JSON value of [language].
     *
     * Unlike [language], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("language") @ExcludeMissing fun _language(): JsonField<String> = language

    /**
     * Returns the raw JSON value of [transcriptionModel].
     *
     * Unlike [transcriptionModel], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("transcription_model")
    @ExcludeMissing
    fun _transcriptionModel(): JsonField<String> = transcriptionModel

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
         * [TranscriptionEngineCommunityConfig].
         *
         * The following fields are required:
         * ```java
         * .apiKeyRef()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [TranscriptionEngineCommunityConfig]. */
    class Builder internal constructor() {

        private var apiKeyRef: JsonField<String>? = null
        private var interimResults: JsonField<Boolean> = JsonMissing.of()
        private var language: JsonField<String> = JsonMissing.of()
        private var transcriptionModel: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(transcriptionEngineCommunityConfig: TranscriptionEngineCommunityConfig) =
            apply {
                apiKeyRef = transcriptionEngineCommunityConfig.apiKeyRef
                interimResults = transcriptionEngineCommunityConfig.interimResults
                language = transcriptionEngineCommunityConfig.language
                transcriptionModel = transcriptionEngineCommunityConfig.transcriptionModel
                additionalProperties =
                    transcriptionEngineCommunityConfig.additionalProperties.toMutableMap()
            }

        /**
         * The identifier of the
         * [integration secret](/api-reference/integration-secrets/create-a-secret) in your
         * organization that holds the key the engine expects. The engine is called with your own
         * key: Telnyx holds none for it.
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

        /** Whether to send interim (non-final) transcription results in addition to final ones. */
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
         * The language of the audio to be transcribed. Unlike the built-in engines, this isn't
         * checked against a fixed list: it is passed through to the registered engine, which
         * accepts the languages its selected model lists. `auto` resolves to that model's language
         * when it lists only one.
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
         * One of the community engine's own models, as listed in its `models`. Without it, the
         * engine's default model is used.
         */
        fun transcriptionModel(transcriptionModel: String) =
            transcriptionModel(JsonField.of(transcriptionModel))

        /**
         * Sets [Builder.transcriptionModel] to an arbitrary JSON value.
         *
         * You should usually call [Builder.transcriptionModel] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun transcriptionModel(transcriptionModel: JsonField<String>) = apply {
            this.transcriptionModel = transcriptionModel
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
         * Returns an immutable instance of [TranscriptionEngineCommunityConfig].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .apiKeyRef()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): TranscriptionEngineCommunityConfig =
            TranscriptionEngineCommunityConfig(
                checkRequired("apiKeyRef", apiKeyRef),
                interimResults,
                language,
                transcriptionModel,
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
    fun validate(): TranscriptionEngineCommunityConfig = apply {
        if (validated) {
            return@apply
        }

        apiKeyRef()
        interimResults()
        language()
        transcriptionModel()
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
            (if (interimResults.asKnown().isPresent) 1 else 0) +
            (if (language.asKnown().isPresent) 1 else 0) +
            (if (transcriptionModel.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is TranscriptionEngineCommunityConfig &&
            apiKeyRef == other.apiKeyRef &&
            interimResults == other.interimResults &&
            language == other.language &&
            transcriptionModel == other.transcriptionModel &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(apiKeyRef, interimResults, language, transcriptionModel, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "TranscriptionEngineCommunityConfig{apiKeyRef=$apiKeyRef, interimResults=$interimResults, language=$language, transcriptionModel=$transcriptionModel, additionalProperties=$additionalProperties}"
}
