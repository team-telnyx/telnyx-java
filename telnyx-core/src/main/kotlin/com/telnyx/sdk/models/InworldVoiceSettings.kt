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

class InworldVoiceSettings
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val type: JsonField<Type>,
    private val backgroundAudio: JsonField<ConversationRelayBackgroundAudio>,
    private val deliveryMode: JsonField<DeliveryMode>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of(),
        @JsonProperty("background_audio")
        @ExcludeMissing
        backgroundAudio: JsonField<ConversationRelayBackgroundAudio> = JsonMissing.of(),
        @JsonProperty("delivery_mode")
        @ExcludeMissing
        deliveryMode: JsonField<DeliveryMode> = JsonMissing.of(),
    ) : this(type, backgroundAudio, deliveryMode, mutableMapOf())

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
     * Controls the expressiveness and consistency of the Inworld `TTS2` model's speech synthesis.
     * `STABLE` favors consistent, predictable output, `CREATIVE` allows more expressive variation,
     * and `BALANCED` sits in between. Optional and only supported by `TTS2`; when omitted, the
     * provider default applies.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun deliveryMode(): Optional<DeliveryMode> = deliveryMode.getOptional("delivery_mode")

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
     * Returns the raw JSON value of [deliveryMode].
     *
     * Unlike [deliveryMode], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("delivery_mode")
    @ExcludeMissing
    fun _deliveryMode(): JsonField<DeliveryMode> = deliveryMode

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
         * Returns a mutable builder for constructing an instance of [InworldVoiceSettings].
         *
         * The following fields are required:
         * ```java
         * .type()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [InworldVoiceSettings]. */
    class Builder internal constructor() {

        private var type: JsonField<Type>? = null
        private var backgroundAudio: JsonField<ConversationRelayBackgroundAudio> = JsonMissing.of()
        private var deliveryMode: JsonField<DeliveryMode> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(inworldVoiceSettings: InworldVoiceSettings) = apply {
            type = inworldVoiceSettings.type
            backgroundAudio = inworldVoiceSettings.backgroundAudio
            deliveryMode = inworldVoiceSettings.deliveryMode
            additionalProperties = inworldVoiceSettings.additionalProperties.toMutableMap()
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

        /**
         * Controls the expressiveness and consistency of the Inworld `TTS2` model's speech
         * synthesis. `STABLE` favors consistent, predictable output, `CREATIVE` allows more
         * expressive variation, and `BALANCED` sits in between. Optional and only supported by
         * `TTS2`; when omitted, the provider default applies.
         */
        fun deliveryMode(deliveryMode: DeliveryMode) = deliveryMode(JsonField.of(deliveryMode))

        /**
         * Sets [Builder.deliveryMode] to an arbitrary JSON value.
         *
         * You should usually call [Builder.deliveryMode] with a well-typed [DeliveryMode] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun deliveryMode(deliveryMode: JsonField<DeliveryMode>) = apply {
            this.deliveryMode = deliveryMode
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
         * Returns an immutable instance of [InworldVoiceSettings].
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
        fun build(): InworldVoiceSettings =
            InworldVoiceSettings(
                checkRequired("type", type),
                backgroundAudio,
                deliveryMode,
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
    fun validate(): InworldVoiceSettings = apply {
        if (validated) {
            return@apply
        }

        type().validate()
        backgroundAudio().ifPresent { it.validate() }
        deliveryMode().ifPresent { it.validate() }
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
            (deliveryMode.asKnown().getOrNull()?.validity() ?: 0)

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

            @JvmField val INWORLD = of("inworld")

            @JvmStatic fun of(value: String) = Type(JsonField.of(value))
        }

        /** An enum containing [Type]'s known values. */
        enum class Known {
            INWORLD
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
            INWORLD,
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
                INWORLD -> Value.INWORLD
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
                INWORLD -> Known.INWORLD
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

    /**
     * Controls the expressiveness and consistency of the Inworld `TTS2` model's speech synthesis.
     * `STABLE` favors consistent, predictable output, `CREATIVE` allows more expressive variation,
     * and `BALANCED` sits in between. Optional and only supported by `TTS2`; when omitted, the
     * provider default applies.
     */
    class DeliveryMode @JsonCreator private constructor(private val value: JsonField<String>) :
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

            @JvmField val STABLE = of("STABLE")

            @JvmField val BALANCED = of("BALANCED")

            @JvmField val CREATIVE = of("CREATIVE")

            @JvmStatic fun of(value: String) = DeliveryMode(JsonField.of(value))
        }

        /** An enum containing [DeliveryMode]'s known values. */
        enum class Known {
            STABLE,
            BALANCED,
            CREATIVE,
        }

        /**
         * An enum containing [DeliveryMode]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [DeliveryMode] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            STABLE,
            BALANCED,
            CREATIVE,
            /**
             * An enum member indicating that [DeliveryMode] was instantiated with an unknown value.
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
                STABLE -> Value.STABLE
                BALANCED -> Value.BALANCED
                CREATIVE -> Value.CREATIVE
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
                STABLE -> Known.STABLE
                BALANCED -> Known.BALANCED
                CREATIVE -> Known.CREATIVE
                else -> throw TelnyxInvalidDataException("Unknown DeliveryMode: $value")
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
        fun validate(): DeliveryMode = apply {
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

            return other is DeliveryMode && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is InworldVoiceSettings &&
            type == other.type &&
            backgroundAudio == other.backgroundAudio &&
            deliveryMode == other.deliveryMode &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(type, backgroundAudio, deliveryMode, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "InworldVoiceSettings{type=$type, backgroundAudio=$backgroundAudio, deliveryMode=$deliveryMode, additionalProperties=$additionalProperties}"
}
