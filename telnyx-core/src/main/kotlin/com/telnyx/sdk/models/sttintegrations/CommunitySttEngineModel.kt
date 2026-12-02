// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.sttintegrations

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.telnyx.sdk.core.ExcludeMissing
import com.telnyx.sdk.core.JsonField
import com.telnyx.sdk.core.JsonMissing
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.checkKnown
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.core.toImmutable
import com.telnyx.sdk.errors.TelnyxInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** One model an engine offers, with the languages it supports. */
class CommunitySttEngineModel
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val name: JsonField<String>,
    private val supportedLanguages: JsonField<List<String>>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
        @JsonProperty("supported_languages")
        @ExcludeMissing
        supportedLanguages: JsonField<List<String>> = JsonMissing.of(),
    ) : this(name, supportedLanguages, mutableMapOf())

    /**
     * The model's name, sent by callers as `model` and to your engine as the `model` connect
     * parameter. 1-32 characters: lowercase letters, digits, hyphens, underscores and dots,
     * starting with a letter or digit.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun name(): String = name.getRequired("name")

    /**
     * The languages this model supports. Omit or leave empty for no restriction. A model's
     * languages are its own.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun supportedLanguages(): Optional<List<String>> =
        supportedLanguages.getOptional("supported_languages")

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

    /**
     * Returns the raw JSON value of [supportedLanguages].
     *
     * Unlike [supportedLanguages], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("supported_languages")
    @ExcludeMissing
    fun _supportedLanguages(): JsonField<List<String>> = supportedLanguages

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
         * Returns a mutable builder for constructing an instance of [CommunitySttEngineModel].
         *
         * The following fields are required:
         * ```java
         * .name()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [CommunitySttEngineModel]. */
    class Builder internal constructor() {

        private var name: JsonField<String>? = null
        private var supportedLanguages: JsonField<MutableList<String>>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(communitySttEngineModel: CommunitySttEngineModel) = apply {
            name = communitySttEngineModel.name
            supportedLanguages =
                communitySttEngineModel.supportedLanguages.map { it.toMutableList() }
            additionalProperties = communitySttEngineModel.additionalProperties.toMutableMap()
        }

        /**
         * The model's name, sent by callers as `model` and to your engine as the `model` connect
         * parameter. 1-32 characters: lowercase letters, digits, hyphens, underscores and dots,
         * starting with a letter or digit.
         */
        fun name(name: String) = name(JsonField.of(name))

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<String>) = apply { this.name = name }

        /**
         * The languages this model supports. Omit or leave empty for no restriction. A model's
         * languages are its own.
         */
        fun supportedLanguages(supportedLanguages: List<String>) =
            supportedLanguages(JsonField.of(supportedLanguages))

        /**
         * Sets [Builder.supportedLanguages] to an arbitrary JSON value.
         *
         * You should usually call [Builder.supportedLanguages] with a well-typed `List<String>`
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun supportedLanguages(supportedLanguages: JsonField<List<String>>) = apply {
            this.supportedLanguages = supportedLanguages.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [supportedLanguages].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addSupportedLanguage(supportedLanguage: String) = apply {
            supportedLanguages =
                (supportedLanguages ?: JsonField.of(mutableListOf())).also {
                    checkKnown("supportedLanguages", it).add(supportedLanguage)
                }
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
         * Returns an immutable instance of [CommunitySttEngineModel].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .name()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): CommunitySttEngineModel =
            CommunitySttEngineModel(
                checkRequired("name", name),
                (supportedLanguages ?: JsonMissing.of()).map { it.toImmutable() },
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
    fun validate(): CommunitySttEngineModel = apply {
        if (validated) {
            return@apply
        }

        name()
        supportedLanguages()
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
        (if (name.asKnown().isPresent) 1 else 0) +
            (supportedLanguages.asKnown().getOrNull()?.size ?: 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is CommunitySttEngineModel &&
            name == other.name &&
            supportedLanguages == other.supportedLanguages &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(name, supportedLanguages, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "CommunitySttEngineModel{name=$name, supportedLanguages=$supportedLanguages, additionalProperties=$additionalProperties}"
}
