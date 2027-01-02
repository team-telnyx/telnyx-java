// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.voicesamples

import com.fasterxml.jackson.annotation.JsonCreator
import com.telnyx.sdk.core.Enum
import com.telnyx.sdk.core.JsonField
import com.telnyx.sdk.core.Params
import com.telnyx.sdk.core.http.QueryParams
import com.telnyx.sdk.errors.TelnyxInvalidDataException
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Returns the cut a voice clone with this model would use (listen to it with `GET
 * /voice_samples/{id}/audio`, passing the `provider` and `model_id` returned here and the same
 * `language`; without `model_id`, `/audio` returns the full recording instead) and, for models that
 * use a transcript (Qwen3TTS, Bayan), the transcript of that cut. Listen, fix the text if needed,
 * and pass it as `ref_text` to `POST /voice_clones/from_sample`.
 */
class VoiceSampleRetrieveReferenceParams
private constructor(
    private val id: String?,
    private val language: String?,
    private val modelId: ModelId?,
    private val provider: Provider?,
    private val additionalHeaders: com.telnyx.sdk.core.http.Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun id(): Optional<String> = Optional.ofNullable(id)

    /**
     * Clone language to check against the target model, as on `POST /voice_clones/from_sample`.
     * Defaults to the voice sample's language, mapped to the model's language code. A language the
     * model doesn't support returns `422` with `source.pointer` `/language`. On `/audio`, ignored
     * without `model_id`.
     */
    fun language(): Optional<String> = Optional.ofNullable(language)

    /**
     * Target voice clone model. Must match `provider`: `telnyx` with `Qwen3TTS`, `Ultra`, or
     * `Bayan`; `minimax` with `speech-2.8-turbo`; `resemble` with `Pro`, `Turbo`, or `Urdu`. Any
     * other pair returns `422`. On `/reference`, defaults to `Qwen3TTS` for `telnyx` or
     * `speech-2.8-turbo` for `minimax`. On `/audio`, omit it to download the full stored recording.
     */
    fun modelId(): Optional<ModelId> = Optional.ofNullable(modelId)

    /** Provider of the target model. Defaults to `telnyx`. */
    fun provider(): Optional<Provider> = Optional.ofNullable(provider)

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): com.telnyx.sdk.core.http.Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic fun none(): VoiceSampleRetrieveReferenceParams = builder().build()

        /**
         * Returns a mutable builder for constructing an instance of
         * [VoiceSampleRetrieveReferenceParams].
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [VoiceSampleRetrieveReferenceParams]. */
    class Builder internal constructor() {

        private var id: String? = null
        private var language: String? = null
        private var modelId: ModelId? = null
        private var provider: Provider? = null
        private var additionalHeaders: com.telnyx.sdk.core.http.Headers.Builder =
            com.telnyx.sdk.core.http.Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(voiceSampleRetrieveReferenceParams: VoiceSampleRetrieveReferenceParams) =
            apply {
                id = voiceSampleRetrieveReferenceParams.id
                language = voiceSampleRetrieveReferenceParams.language
                modelId = voiceSampleRetrieveReferenceParams.modelId
                provider = voiceSampleRetrieveReferenceParams.provider
                additionalHeaders = voiceSampleRetrieveReferenceParams.additionalHeaders.toBuilder()
                additionalQueryParams =
                    voiceSampleRetrieveReferenceParams.additionalQueryParams.toBuilder()
            }

        fun id(id: String?) = apply { this.id = id }

        /** Alias for calling [Builder.id] with `id.orElse(null)`. */
        fun id(id: Optional<String>) = id(id.getOrNull())

        /**
         * Clone language to check against the target model, as on `POST /voice_clones/from_sample`.
         * Defaults to the voice sample's language, mapped to the model's language code. A language
         * the model doesn't support returns `422` with `source.pointer` `/language`. On `/audio`,
         * ignored without `model_id`.
         */
        fun language(language: String?) = apply { this.language = language }

        /** Alias for calling [Builder.language] with `language.orElse(null)`. */
        fun language(language: Optional<String>) = language(language.getOrNull())

        /**
         * Target voice clone model. Must match `provider`: `telnyx` with `Qwen3TTS`, `Ultra`, or
         * `Bayan`; `minimax` with `speech-2.8-turbo`; `resemble` with `Pro`, `Turbo`, or `Urdu`.
         * Any other pair returns `422`. On `/reference`, defaults to `Qwen3TTS` for `telnyx` or
         * `speech-2.8-turbo` for `minimax`. On `/audio`, omit it to download the full stored
         * recording.
         */
        fun modelId(modelId: ModelId?) = apply { this.modelId = modelId }

        /** Alias for calling [Builder.modelId] with `modelId.orElse(null)`. */
        fun modelId(modelId: Optional<ModelId>) = modelId(modelId.getOrNull())

        /** Provider of the target model. Defaults to `telnyx`. */
        fun provider(provider: Provider?) = apply { this.provider = provider }

        /** Alias for calling [Builder.provider] with `provider.orElse(null)`. */
        fun provider(provider: Optional<Provider>) = provider(provider.getOrNull())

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
         * Returns an immutable instance of [VoiceSampleRetrieveReferenceParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): VoiceSampleRetrieveReferenceParams =
            VoiceSampleRetrieveReferenceParams(
                id,
                language,
                modelId,
                provider,
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> id ?: ""
            else -> ""
        }

    override fun _headers(): com.telnyx.sdk.core.http.Headers = additionalHeaders

    override fun _queryParams(): QueryParams =
        QueryParams.builder()
            .apply {
                language?.let { put("language", it) }
                modelId?.let { put("model_id", it.toString()) }
                provider?.let { put("provider", it.toString()) }
                putAll(additionalQueryParams)
            }
            .build()

    /**
     * Target voice clone model. Must match `provider`: `telnyx` with `Qwen3TTS`, `Ultra`, or
     * `Bayan`; `minimax` with `speech-2.8-turbo`; `resemble` with `Pro`, `Turbo`, or `Urdu`. Any
     * other pair returns `422`. On `/reference`, defaults to `Qwen3TTS` for `telnyx` or
     * `speech-2.8-turbo` for `minimax`. On `/audio`, omit it to download the full stored recording.
     */
    class ModelId @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val QWEN3_TTS = of("Qwen3TTS")

            @JvmField val ULTRA = of("Ultra")

            @JvmField val BAYAN = of("Bayan")

            @JvmField val SPEECH_2_8_TURBO = of("speech-2.8-turbo")

            @JvmField val PRO = of("Pro")

            @JvmField val TURBO = of("Turbo")

            @JvmField val URDU = of("Urdu")

            @JvmStatic fun of(value: String) = ModelId(JsonField.of(value))
        }

        /** An enum containing [ModelId]'s known values. */
        enum class Known {
            QWEN3_TTS,
            ULTRA,
            BAYAN,
            SPEECH_2_8_TURBO,
            PRO,
            TURBO,
            URDU,
        }

        /**
         * An enum containing [ModelId]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [ModelId] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            QWEN3_TTS,
            ULTRA,
            BAYAN,
            SPEECH_2_8_TURBO,
            PRO,
            TURBO,
            URDU,
            /** An enum member indicating that [ModelId] was instantiated with an unknown value. */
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
                QWEN3_TTS -> Value.QWEN3_TTS
                ULTRA -> Value.ULTRA
                BAYAN -> Value.BAYAN
                SPEECH_2_8_TURBO -> Value.SPEECH_2_8_TURBO
                PRO -> Value.PRO
                TURBO -> Value.TURBO
                URDU -> Value.URDU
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
                QWEN3_TTS -> Known.QWEN3_TTS
                ULTRA -> Known.ULTRA
                BAYAN -> Known.BAYAN
                SPEECH_2_8_TURBO -> Known.SPEECH_2_8_TURBO
                PRO -> Known.PRO
                TURBO -> Known.TURBO
                URDU -> Known.URDU
                else -> throw TelnyxInvalidDataException("Unknown ModelId: $value")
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
        fun validate(): ModelId = apply {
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

            return other is ModelId && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /** Provider of the target model. Defaults to `telnyx`. */
    class Provider @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val TELNYX = of("telnyx")

            @JvmField val MINIMAX = of("minimax")

            @JvmField val RESEMBLE = of("resemble")

            @JvmStatic fun of(value: String) = Provider(JsonField.of(value))
        }

        /** An enum containing [Provider]'s known values. */
        enum class Known {
            TELNYX,
            MINIMAX,
            RESEMBLE,
        }

        /**
         * An enum containing [Provider]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Provider] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            TELNYX,
            MINIMAX,
            RESEMBLE,
            /** An enum member indicating that [Provider] was instantiated with an unknown value. */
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
                TELNYX -> Value.TELNYX
                MINIMAX -> Value.MINIMAX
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
                TELNYX -> Known.TELNYX
                MINIMAX -> Known.MINIMAX
                RESEMBLE -> Known.RESEMBLE
                else -> throw TelnyxInvalidDataException("Unknown Provider: $value")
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
        fun validate(): Provider = apply {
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

            return other is Provider && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is VoiceSampleRetrieveReferenceParams &&
            id == other.id &&
            language == other.language &&
            modelId == other.modelId &&
            provider == other.provider &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(id, language, modelId, provider, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "VoiceSampleRetrieveReferenceParams{id=$id, language=$language, modelId=$modelId, provider=$provider, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
