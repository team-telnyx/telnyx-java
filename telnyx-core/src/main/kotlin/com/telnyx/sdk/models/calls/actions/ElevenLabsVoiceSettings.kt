// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.calls.actions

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
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class ElevenLabsVoiceSettings
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val type: JsonField<Type>,
    private val apiKeyRef: JsonField<String>,
    private val backgroundAudio: JsonField<ConversationRelayBackgroundAudio>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of(),
        @JsonProperty("api_key_ref")
        @ExcludeMissing
        apiKeyRef: JsonField<String> = JsonMissing.of(),
        @JsonProperty("background_audio")
        @ExcludeMissing
        backgroundAudio: JsonField<ConversationRelayBackgroundAudio> = JsonMissing.of(),
    ) : this(type, apiKeyRef, backgroundAudio, mutableMapOf())

    /**
     * Voice settings provider type
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun type(): Type = type.getRequired("type")

    /**
     * The `identifier` for an integration secret
     * [/v2/integration_secrets](https://developers.telnyx.com/api/secrets-manager/integration-secrets/create-integration-secret)
     * that refers to your ElevenLabs API key. Warning: Free plans are unlikely to work with this
     * integration.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun apiKeyRef(): Optional<String> = apiKeyRef.getOptional("api_key_ref")

    /**
     * Only applicable to Conversation Relay.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun backgroundAudio(): Optional<ConversationRelayBackgroundAudio> =
        backgroundAudio.getOptional("background_audio")

    /**
     * Returns the raw JSON value of [type].
     *
     * Unlike [type], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<Type> = type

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
    fun _backgroundAudio(): JsonField<ConversationRelayBackgroundAudio> = backgroundAudio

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
         * Returns a mutable builder for constructing an instance of [ElevenLabsVoiceSettings].
         *
         * The following fields are required:
         * ```java
         * .type()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ElevenLabsVoiceSettings]. */
    class Builder internal constructor() {

        private var type: JsonField<Type>? = null
        private var apiKeyRef: JsonField<String> = JsonMissing.of()
        private var backgroundAudio: JsonField<ConversationRelayBackgroundAudio> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(elevenLabsVoiceSettings: ElevenLabsVoiceSettings) = apply {
            type = elevenLabsVoiceSettings.type
            apiKeyRef = elevenLabsVoiceSettings.apiKeyRef
            backgroundAudio = elevenLabsVoiceSettings.backgroundAudio
            additionalProperties = elevenLabsVoiceSettings.additionalProperties.toMutableMap()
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

        /**
         * The `identifier` for an integration secret
         * [/v2/integration_secrets](https://developers.telnyx.com/api/secrets-manager/integration-secrets/create-integration-secret)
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
         * Returns an immutable instance of [ElevenLabsVoiceSettings].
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
        fun build(): ElevenLabsVoiceSettings =
            ElevenLabsVoiceSettings(
                checkRequired("type", type),
                apiKeyRef,
                backgroundAudio,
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
    fun validate(): ElevenLabsVoiceSettings = apply {
        if (validated) {
            return@apply
        }

        type().validate()
        apiKeyRef()
        backgroundAudio().ifPresent { it.validate() }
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
            (if (apiKeyRef.asKnown().isPresent) 1 else 0) +
            (backgroundAudio.asKnown().getOrNull()?.validity() ?: 0)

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

            @JvmField val ELEVENLABS = of("elevenlabs")

            @JvmStatic fun of(value: String) = Type(JsonField.of(value))
        }

        /** An enum containing [Type]'s known values. */
        enum class Known {
            ELEVENLABS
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
            ELEVENLABS,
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
                ELEVENLABS -> Value.ELEVENLABS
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
                ELEVENLABS -> Known.ELEVENLABS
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

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ElevenLabsVoiceSettings &&
            type == other.type &&
            apiKeyRef == other.apiKeyRef &&
            backgroundAudio == other.backgroundAudio &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(type, apiKeyRef, backgroundAudio, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "ElevenLabsVoiceSettings{type=$type, apiKeyRef=$apiKeyRef, backgroundAudio=$backgroundAudio, additionalProperties=$additionalProperties}"
}
