// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.voicesamples

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonProperty
import com.telnyx.sdk.core.ExcludeMissing
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.MultipartField
import com.telnyx.sdk.core.Params
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.core.http.QueryParams
import com.telnyx.sdk.core.toImmutable
import com.telnyx.sdk.errors.TelnyxInvalidDataException
import java.io.InputStream
import java.nio.file.Path
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.io.path.inputStream
import kotlin.io.path.name

/**
 * Stores a reference recording that can seed voice clones for any provider and model. Supported
 * formats: WAV, MP3, FLAC, OGG, M4A. Maximum file size: 20MB. The audio is converted to 24 kHz mono
 * WAV and trimmed to 60 seconds; each clone derives its own cut from it.
 */
class VoiceSampleCreateParams
private constructor(
    private val body: Body,
    private val additionalHeaders: com.telnyx.sdk.core.http.Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /**
     * Reference audio file. Supported formats: WAV, MP3, FLAC, OGG, M4A. Maximum size: 20MB.
     * Trimmed to 60 seconds.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun audioFile(): InputStream = body.audioFile()

    /**
     * ISO 639-1 language spoken in the sample (for example `en` or `ar`). Must be supported by at
     * least one voice clone model. A regional code such as `en-US` is stored as its base code
     * (`en`); each voice clone maps it to its model's form.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun language(): String = body.language()

    /**
     * Name of the voice sample. Must not be blank and must be unique per organization.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun name(): String = body.name()

    /**
     * Optional exact transcript of the uploaded audio.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun refText(): Optional<String> = body.refText()

    /**
     * Returns the raw multipart value of [audioFile].
     *
     * Unlike [audioFile], this method doesn't throw if the multipart field has an unexpected type.
     */
    fun _audioFile(): MultipartField<InputStream> = body._audioFile()

    /**
     * Returns the raw multipart value of [language].
     *
     * Unlike [language], this method doesn't throw if the multipart field has an unexpected type.
     */
    fun _language(): MultipartField<String> = body._language()

    /**
     * Returns the raw multipart value of [name].
     *
     * Unlike [name], this method doesn't throw if the multipart field has an unexpected type.
     */
    fun _name(): MultipartField<String> = body._name()

    /**
     * Returns the raw multipart value of [refText].
     *
     * Unlike [refText], this method doesn't throw if the multipart field has an unexpected type.
     */
    fun _refText(): MultipartField<String> = body._refText()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): com.telnyx.sdk.core.http.Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [VoiceSampleCreateParams].
         *
         * The following fields are required:
         * ```java
         * .audioFile()
         * .language()
         * .name()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [VoiceSampleCreateParams]. */
    class Builder internal constructor() {

        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: com.telnyx.sdk.core.http.Headers.Builder =
            com.telnyx.sdk.core.http.Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(voiceSampleCreateParams: VoiceSampleCreateParams) = apply {
            body = voiceSampleCreateParams.body.toBuilder()
            additionalHeaders = voiceSampleCreateParams.additionalHeaders.toBuilder()
            additionalQueryParams = voiceSampleCreateParams.additionalQueryParams.toBuilder()
        }

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [audioFile]
         * - [language]
         * - [name]
         * - [refText]
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /**
         * Reference audio file. Supported formats: WAV, MP3, FLAC, OGG, M4A. Maximum size: 20MB.
         * Trimmed to 60 seconds.
         */
        fun audioFile(audioFile: InputStream) = apply { body.audioFile(audioFile) }

        /**
         * Sets [Builder.audioFile] to an arbitrary multipart value.
         *
         * You should usually call [Builder.audioFile] with a well-typed [InputStream] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun audioFile(audioFile: MultipartField<InputStream>) = apply { body.audioFile(audioFile) }

        /**
         * Reference audio file. Supported formats: WAV, MP3, FLAC, OGG, M4A. Maximum size: 20MB.
         * Trimmed to 60 seconds.
         */
        fun audioFile(audioFile: ByteArray) = apply { body.audioFile(audioFile) }

        /**
         * Reference audio file. Supported formats: WAV, MP3, FLAC, OGG, M4A. Maximum size: 20MB.
         * Trimmed to 60 seconds.
         */
        fun audioFile(path: Path) = apply { body.audioFile(path) }

        /**
         * ISO 639-1 language spoken in the sample (for example `en` or `ar`). Must be supported by
         * at least one voice clone model. A regional code such as `en-US` is stored as its base
         * code (`en`); each voice clone maps it to its model's form.
         */
        fun language(language: String) = apply { body.language(language) }

        /**
         * Sets [Builder.language] to an arbitrary multipart value.
         *
         * You should usually call [Builder.language] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun language(language: MultipartField<String>) = apply { body.language(language) }

        /** Name of the voice sample. Must not be blank and must be unique per organization. */
        fun name(name: String) = apply { body.name(name) }

        /**
         * Sets [Builder.name] to an arbitrary multipart value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: MultipartField<String>) = apply { body.name(name) }

        /** Optional exact transcript of the uploaded audio. */
        fun refText(refText: String) = apply { body.refText(refText) }

        /**
         * Sets [Builder.refText] to an arbitrary multipart value.
         *
         * You should usually call [Builder.refText] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun refText(refText: MultipartField<String>) = apply { body.refText(refText) }

        fun additionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) = apply {
            body.additionalProperties(additionalBodyProperties)
        }

        fun putAdditionalBodyProperty(key: String, value: JsonValue) = apply {
            body.putAdditionalProperty(key, value)
        }

        fun putAllAdditionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) =
            apply {
                body.putAllAdditionalProperties(additionalBodyProperties)
            }

        fun removeAdditionalBodyProperty(key: String) = apply { body.removeAdditionalProperty(key) }

        fun removeAllAdditionalBodyProperties(keys: Set<String>) = apply {
            body.removeAllAdditionalProperties(keys)
        }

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
         * Returns an immutable instance of [VoiceSampleCreateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .audioFile()
         * .language()
         * .name()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): VoiceSampleCreateParams =
            VoiceSampleCreateParams(
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Map<String, MultipartField<*>> =
        (mapOf(
                "audio_file" to _audioFile(),
                "language" to _language(),
                "name" to _name(),
                "ref_text" to _refText(),
            ) + _additionalBodyProperties().mapValues { (_, value) -> MultipartField.of(value) })
            .toImmutable()

    override fun _headers(): com.telnyx.sdk.core.http.Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    /** Multipart form for uploading a reusable voice sample. */
    class Body
    private constructor(
        private val audioFile: MultipartField<InputStream>,
        private val language: MultipartField<String>,
        private val name: MultipartField<String>,
        private val refText: MultipartField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        /**
         * Reference audio file. Supported formats: WAV, MP3, FLAC, OGG, M4A. Maximum size: 20MB.
         * Trimmed to 60 seconds.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun audioFile(): InputStream = audioFile.value.getRequired("audio_file")

        /**
         * ISO 639-1 language spoken in the sample (for example `en` or `ar`). Must be supported by
         * at least one voice clone model. A regional code such as `en-US` is stored as its base
         * code (`en`); each voice clone maps it to its model's form.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun language(): String = language.value.getRequired("language")

        /**
         * Name of the voice sample. Must not be blank and must be unique per organization.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun name(): String = name.value.getRequired("name")

        /**
         * Optional exact transcript of the uploaded audio.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun refText(): Optional<String> = refText.value.getOptional("ref_text")

        /**
         * Returns the raw multipart value of [audioFile].
         *
         * Unlike [audioFile], this method doesn't throw if the multipart field has an unexpected
         * type.
         */
        @JsonProperty("audio_file")
        @ExcludeMissing
        fun _audioFile(): MultipartField<InputStream> = audioFile

        /**
         * Returns the raw multipart value of [language].
         *
         * Unlike [language], this method doesn't throw if the multipart field has an unexpected
         * type.
         */
        @JsonProperty("language") @ExcludeMissing fun _language(): MultipartField<String> = language

        /**
         * Returns the raw multipart value of [name].
         *
         * Unlike [name], this method doesn't throw if the multipart field has an unexpected type.
         */
        @JsonProperty("name") @ExcludeMissing fun _name(): MultipartField<String> = name

        /**
         * Returns the raw multipart value of [refText].
         *
         * Unlike [refText], this method doesn't throw if the multipart field has an unexpected
         * type.
         */
        @JsonProperty("ref_text") @ExcludeMissing fun _refText(): MultipartField<String> = refText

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
             * Returns a mutable builder for constructing an instance of [Body].
             *
             * The following fields are required:
             * ```java
             * .audioFile()
             * .language()
             * .name()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var audioFile: MultipartField<InputStream>? = null
            private var language: MultipartField<String>? = null
            private var name: MultipartField<String>? = null
            private var refText: MultipartField<String> = MultipartField.of(null)
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                audioFile = body.audioFile
                language = body.language
                name = body.name
                refText = body.refText
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /**
             * Reference audio file. Supported formats: WAV, MP3, FLAC, OGG, M4A. Maximum size:
             * 20MB. Trimmed to 60 seconds.
             */
            fun audioFile(audioFile: InputStream) = audioFile(MultipartField.of(audioFile))

            /**
             * Sets [Builder.audioFile] to an arbitrary multipart value.
             *
             * You should usually call [Builder.audioFile] with a well-typed [InputStream] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun audioFile(audioFile: MultipartField<InputStream>) = apply {
                this.audioFile = audioFile
            }

            /**
             * Reference audio file. Supported formats: WAV, MP3, FLAC, OGG, M4A. Maximum size:
             * 20MB. Trimmed to 60 seconds.
             */
            fun audioFile(audioFile: ByteArray) = audioFile(audioFile.inputStream())

            /**
             * Reference audio file. Supported formats: WAV, MP3, FLAC, OGG, M4A. Maximum size:
             * 20MB. Trimmed to 60 seconds.
             */
            fun audioFile(path: Path) =
                audioFile(
                    MultipartField.builder<InputStream>()
                        .value(path.inputStream())
                        .filename(path.name)
                        .build()
                )

            /**
             * ISO 639-1 language spoken in the sample (for example `en` or `ar`). Must be supported
             * by at least one voice clone model. A regional code such as `en-US` is stored as its
             * base code (`en`); each voice clone maps it to its model's form.
             */
            fun language(language: String) = language(MultipartField.of(language))

            /**
             * Sets [Builder.language] to an arbitrary multipart value.
             *
             * You should usually call [Builder.language] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun language(language: MultipartField<String>) = apply { this.language = language }

            /** Name of the voice sample. Must not be blank and must be unique per organization. */
            fun name(name: String) = name(MultipartField.of(name))

            /**
             * Sets [Builder.name] to an arbitrary multipart value.
             *
             * You should usually call [Builder.name] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun name(name: MultipartField<String>) = apply { this.name = name }

            /** Optional exact transcript of the uploaded audio. */
            fun refText(refText: String) = refText(MultipartField.of(refText))

            /**
             * Sets [Builder.refText] to an arbitrary multipart value.
             *
             * You should usually call [Builder.refText] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun refText(refText: MultipartField<String>) = apply { this.refText = refText }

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
             * Returns an immutable instance of [Body].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .audioFile()
             * .language()
             * .name()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Body =
                Body(
                    checkRequired("audioFile", audioFile),
                    checkRequired("language", language),
                    checkRequired("name", name),
                    refText,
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
        fun validate(): Body = apply {
            if (validated) {
                return@apply
            }

            audioFile()
            language()
            name()
            refText()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: TelnyxInvalidDataException) {
                false
            }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                audioFile == other.audioFile &&
                language == other.language &&
                name == other.name &&
                refText == other.refText &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(audioFile, language, name, refText, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{audioFile=$audioFile, language=$language, name=$name, refText=$refText, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is VoiceSampleCreateParams &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int = Objects.hash(body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "VoiceSampleCreateParams{body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
