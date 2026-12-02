// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.calls.actions

import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.ObjectCodec
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.SerializerProvider
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.BaseDeserializer
import com.telnyx.sdk.core.BaseSerializer
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.getOrThrow
import com.telnyx.sdk.errors.TelnyxInvalidDataException
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Deepgram Nova-2 specialty models: `deepgram/nova-2-medical` (medical vocabulary) and
 * `deepgram/nova-2-phonecall` (low-bandwidth phone audio). English only.
 */
@JsonDeserialize(using = TranscriptionEngineDeepgramConfig.Deserializer::class)
@JsonSerialize(using = TranscriptionEngineDeepgramConfig.Serializer::class)
class TranscriptionEngineDeepgramConfig
private constructor(
    private val deepgramNova2: DeepgramNova2Config? = null,
    private val deepgramNova2Specialty: DeepgramNova2SpecialtyConfig? = null,
    private val deepgramNova3: DeepgramNova3Config? = null,
    private val deepgramNova3Medical: DeepgramNova3MedicalConfig? = null,
    private val deepgramFlux: DeepgramFluxConfig? = null,
    private val deepgramFluxMulti: DeepgramFluxMultiConfig? = null,
    private val _json: JsonValue? = null,
) {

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
     * Deepgram Flux (English), a conversational speech recognition model with built-in end-of-turn
     * detection. `smart_format`, `utterance_end_ms`, `hints` and `keywords_boosting` do not apply
     * to Flux.
     */
    fun deepgramFlux(): Optional<DeepgramFluxConfig> = Optional.ofNullable(deepgramFlux)

    /**
     * Deepgram Flux multilingual, a conversational speech recognition model with built-in
     * end-of-turn detection. `smart_format`, `utterance_end_ms`, `hints` and `keywords_boosting` do
     * not apply to Flux.
     */
    fun deepgramFluxMulti(): Optional<DeepgramFluxMultiConfig> =
        Optional.ofNullable(deepgramFluxMulti)

    fun isDeepgramNova2(): Boolean = deepgramNova2 != null

    fun isDeepgramNova2Specialty(): Boolean = deepgramNova2Specialty != null

    fun isDeepgramNova3(): Boolean = deepgramNova3 != null

    fun isDeepgramNova3Medical(): Boolean = deepgramNova3Medical != null

    fun isDeepgramFlux(): Boolean = deepgramFlux != null

    fun isDeepgramFluxMulti(): Boolean = deepgramFluxMulti != null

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
     * Deepgram Flux (English), a conversational speech recognition model with built-in end-of-turn
     * detection. `smart_format`, `utterance_end_ms`, `hints` and `keywords_boosting` do not apply
     * to Flux.
     */
    fun asDeepgramFlux(): DeepgramFluxConfig = deepgramFlux.getOrThrow("deepgramFlux")

    /**
     * Deepgram Flux multilingual, a conversational speech recognition model with built-in
     * end-of-turn detection. `smart_format`, `utterance_end_ms`, `hints` and `keywords_boosting` do
     * not apply to Flux.
     */
    fun asDeepgramFluxMulti(): DeepgramFluxMultiConfig =
        deepgramFluxMulti.getOrThrow("deepgramFluxMulti")

    fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

    /**
     * Maps this instance's current variant to a value of type [T] using the given [visitor].
     *
     * Note that this method is _not_ forwards compatible with new variants from the API, unless
     * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of the
     * SDK gracefully, consider overriding [Visitor.unknown]:
     * ```java
     * import com.telnyx.sdk.core.JsonValue;
     * import java.util.Optional;
     *
     * Optional<String> result = transcriptionEngineDeepgramConfig.accept(new TranscriptionEngineDeepgramConfig.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitDeepgramNova2(DeepgramNova2Config deepgramNova2) {
     *         return Optional.of(deepgramNova2.toString());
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
     * @throws TelnyxInvalidDataException if [Visitor.unknown] is not overridden in [visitor] and
     *   the current variant is unknown.
     */
    fun <T> accept(visitor: Visitor<T>): T =
        when {
            deepgramNova2 != null -> visitor.visitDeepgramNova2(deepgramNova2)
            deepgramNova2Specialty != null ->
                visitor.visitDeepgramNova2Specialty(deepgramNova2Specialty)
            deepgramNova3 != null -> visitor.visitDeepgramNova3(deepgramNova3)
            deepgramNova3Medical != null -> visitor.visitDeepgramNova3Medical(deepgramNova3Medical)
            deepgramFlux != null -> visitor.visitDeepgramFlux(deepgramFlux)
            deepgramFluxMulti != null -> visitor.visitDeepgramFluxMulti(deepgramFluxMulti)
            else -> visitor.unknown(_json)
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
    fun validate(): TranscriptionEngineDeepgramConfig = apply {
        if (validated) {
            return@apply
        }

        accept(
            object : Visitor<Unit> {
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

                override fun visitDeepgramFluxMulti(deepgramFluxMulti: DeepgramFluxMultiConfig) {
                    deepgramFluxMulti.validate()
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
     * Returns a score indicating how many valid values are contained in this object recursively.
     *
     * Used for best match union deserialization.
     */
    @JvmSynthetic
    internal fun validity(): Int =
        accept(
            object : Visitor<Int> {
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

                override fun visitDeepgramFluxMulti(deepgramFluxMulti: DeepgramFluxMultiConfig) =
                    deepgramFluxMulti.validity()

                override fun unknown(json: JsonValue?) = 0
            }
        )

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is TranscriptionEngineDeepgramConfig &&
            deepgramNova2 == other.deepgramNova2 &&
            deepgramNova2Specialty == other.deepgramNova2Specialty &&
            deepgramNova3 == other.deepgramNova3 &&
            deepgramNova3Medical == other.deepgramNova3Medical &&
            deepgramFlux == other.deepgramFlux &&
            deepgramFluxMulti == other.deepgramFluxMulti
    }

    override fun hashCode(): Int =
        Objects.hash(
            deepgramNova2,
            deepgramNova2Specialty,
            deepgramNova3,
            deepgramNova3Medical,
            deepgramFlux,
            deepgramFluxMulti,
        )

    override fun toString(): String =
        when {
            deepgramNova2 != null ->
                "TranscriptionEngineDeepgramConfig{deepgramNova2=$deepgramNova2}"
            deepgramNova2Specialty != null ->
                "TranscriptionEngineDeepgramConfig{deepgramNova2Specialty=$deepgramNova2Specialty}"
            deepgramNova3 != null ->
                "TranscriptionEngineDeepgramConfig{deepgramNova3=$deepgramNova3}"
            deepgramNova3Medical != null ->
                "TranscriptionEngineDeepgramConfig{deepgramNova3Medical=$deepgramNova3Medical}"
            deepgramFlux != null -> "TranscriptionEngineDeepgramConfig{deepgramFlux=$deepgramFlux}"
            deepgramFluxMulti != null ->
                "TranscriptionEngineDeepgramConfig{deepgramFluxMulti=$deepgramFluxMulti}"
            _json != null -> "TranscriptionEngineDeepgramConfig{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid TranscriptionEngineDeepgramConfig")
        }

    companion object {

        @JvmStatic
        fun ofDeepgramNova2(deepgramNova2: DeepgramNova2Config) =
            TranscriptionEngineDeepgramConfig(deepgramNova2 = deepgramNova2)

        /**
         * Deepgram Nova-2 specialty models: `deepgram/nova-2-medical` (medical vocabulary) and
         * `deepgram/nova-2-phonecall` (low-bandwidth phone audio). English only.
         */
        @JvmStatic
        fun ofDeepgramNova2Specialty(deepgramNova2Specialty: DeepgramNova2SpecialtyConfig) =
            TranscriptionEngineDeepgramConfig(deepgramNova2Specialty = deepgramNova2Specialty)

        @JvmStatic
        fun ofDeepgramNova3(deepgramNova3: DeepgramNova3Config) =
            TranscriptionEngineDeepgramConfig(deepgramNova3 = deepgramNova3)

        /** Deepgram Nova-3 medical model, tuned for medical vocabulary. English only. */
        @JvmStatic
        fun ofDeepgramNova3Medical(deepgramNova3Medical: DeepgramNova3MedicalConfig) =
            TranscriptionEngineDeepgramConfig(deepgramNova3Medical = deepgramNova3Medical)

        /**
         * Deepgram Flux (English), a conversational speech recognition model with built-in
         * end-of-turn detection. `smart_format`, `utterance_end_ms`, `hints` and
         * `keywords_boosting` do not apply to Flux.
         */
        @JvmStatic
        fun ofDeepgramFlux(deepgramFlux: DeepgramFluxConfig) =
            TranscriptionEngineDeepgramConfig(deepgramFlux = deepgramFlux)

        /**
         * Deepgram Flux multilingual, a conversational speech recognition model with built-in
         * end-of-turn detection. `smart_format`, `utterance_end_ms`, `hints` and
         * `keywords_boosting` do not apply to Flux.
         */
        @JvmStatic
        fun ofDeepgramFluxMulti(deepgramFluxMulti: DeepgramFluxMultiConfig) =
            TranscriptionEngineDeepgramConfig(deepgramFluxMulti = deepgramFluxMulti)
    }

    /**
     * An interface that defines how to map each variant of [TranscriptionEngineDeepgramConfig] to a
     * value of type [T].
     */
    interface Visitor<out T> {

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

        /**
         * Maps an unknown variant of [TranscriptionEngineDeepgramConfig] to a value of type [T].
         *
         * An instance of [TranscriptionEngineDeepgramConfig] can contain an unknown variant if it
         * was deserialized from data that doesn't match any known variant. For example, if the SDK
         * is on an older version than the API, then the API may respond with new variants that the
         * SDK is unaware of.
         *
         * @throws TelnyxInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw TelnyxInvalidDataException("Unknown TranscriptionEngineDeepgramConfig: $json")
        }
    }

    internal class Deserializer :
        BaseDeserializer<TranscriptionEngineDeepgramConfig>(
            TranscriptionEngineDeepgramConfig::class
        ) {

        override fun ObjectCodec.deserialize(node: JsonNode): TranscriptionEngineDeepgramConfig {
            val json = JsonValue.fromJsonNode(node)
            val transcriptionModel =
                json.asObject().getOrNull()?.get("transcription_model")?.asString()?.getOrNull()

            when (transcriptionModel) {
                "deepgram/nova-2" -> {
                    return tryDeserialize(node, jacksonTypeRef<DeepgramNova2Config>())?.let {
                        TranscriptionEngineDeepgramConfig(deepgramNova2 = it, _json = json)
                    } ?: TranscriptionEngineDeepgramConfig(_json = json)
                }
                "deepgram/nova-3" -> {
                    return tryDeserialize(node, jacksonTypeRef<DeepgramNova3Config>())?.let {
                        TranscriptionEngineDeepgramConfig(deepgramNova3 = it, _json = json)
                    } ?: TranscriptionEngineDeepgramConfig(_json = json)
                }
                "deepgram/nova-3-medical" -> {
                    return tryDeserialize(node, jacksonTypeRef<DeepgramNova3MedicalConfig>())?.let {
                        TranscriptionEngineDeepgramConfig(deepgramNova3Medical = it, _json = json)
                    } ?: TranscriptionEngineDeepgramConfig(_json = json)
                }
                "deepgram/flux" -> {
                    return tryDeserialize(node, jacksonTypeRef<DeepgramFluxConfig>())?.let {
                        TranscriptionEngineDeepgramConfig(deepgramFlux = it, _json = json)
                    } ?: TranscriptionEngineDeepgramConfig(_json = json)
                }
                "deepgram/flux-multi" -> {
                    return tryDeserialize(node, jacksonTypeRef<DeepgramFluxMultiConfig>())?.let {
                        TranscriptionEngineDeepgramConfig(deepgramFluxMulti = it, _json = json)
                    } ?: TranscriptionEngineDeepgramConfig(_json = json)
                }
            }

            return tryDeserialize(node, jacksonTypeRef<DeepgramNova2SpecialtyConfig>())?.let {
                TranscriptionEngineDeepgramConfig(deepgramNova2Specialty = it, _json = json)
            } ?: TranscriptionEngineDeepgramConfig(_json = json)
        }
    }

    internal class Serializer :
        BaseSerializer<TranscriptionEngineDeepgramConfig>(
            TranscriptionEngineDeepgramConfig::class
        ) {

        override fun serialize(
            value: TranscriptionEngineDeepgramConfig,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.deepgramNova2 != null -> generator.writeObject(value.deepgramNova2)
                value.deepgramNova2Specialty != null ->
                    generator.writeObject(value.deepgramNova2Specialty)
                value.deepgramNova3 != null -> generator.writeObject(value.deepgramNova3)
                value.deepgramNova3Medical != null ->
                    generator.writeObject(value.deepgramNova3Medical)
                value.deepgramFlux != null -> generator.writeObject(value.deepgramFlux)
                value.deepgramFluxMulti != null -> generator.writeObject(value.deepgramFluxMulti)
                value._json != null -> generator.writeObject(value._json)
                else -> throw IllegalStateException("Invalid TranscriptionEngineDeepgramConfig")
            }
        }
    }
}
