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
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class SttIntegrationRetrieveDiscoverableResponse
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val data: JsonField<List<Data>>,
    private val meta: JsonField<CommunitySttEngineListMeta>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("data") @ExcludeMissing data: JsonField<List<Data>> = JsonMissing.of(),
        @JsonProperty("meta")
        @ExcludeMissing
        meta: JsonField<CommunitySttEngineListMeta> = JsonMissing.of(),
    ) : this(data, meta, mutableMapOf())

    /**
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun data(): List<Data> = data.getRequired("data")

    /**
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun meta(): CommunitySttEngineListMeta = meta.getRequired("meta")

    /**
     * Returns the raw JSON value of [data].
     *
     * Unlike [data], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("data") @ExcludeMissing fun _data(): JsonField<List<Data>> = data

    /**
     * Returns the raw JSON value of [meta].
     *
     * Unlike [meta], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("meta") @ExcludeMissing fun _meta(): JsonField<CommunitySttEngineListMeta> = meta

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
         * [SttIntegrationRetrieveDiscoverableResponse].
         *
         * The following fields are required:
         * ```java
         * .data()
         * .meta()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [SttIntegrationRetrieveDiscoverableResponse]. */
    class Builder internal constructor() {

        private var data: JsonField<MutableList<Data>>? = null
        private var meta: JsonField<CommunitySttEngineListMeta>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            sttIntegrationRetrieveDiscoverableResponse: SttIntegrationRetrieveDiscoverableResponse
        ) = apply {
            data = sttIntegrationRetrieveDiscoverableResponse.data.map { it.toMutableList() }
            meta = sttIntegrationRetrieveDiscoverableResponse.meta
            additionalProperties =
                sttIntegrationRetrieveDiscoverableResponse.additionalProperties.toMutableMap()
        }

        fun data(data: List<Data>) = data(JsonField.of(data))

        /**
         * Sets [Builder.data] to an arbitrary JSON value.
         *
         * You should usually call [Builder.data] with a well-typed `List<Data>` value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun data(data: JsonField<List<Data>>) = apply {
            this.data = data.map { it.toMutableList() }
        }

        /**
         * Adds a single [Data] to [Builder.data].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addData(data: Data) = apply {
            this.data =
                (this.data ?: JsonField.of(mutableListOf())).also {
                    checkKnown("data", it).add(data)
                }
        }

        fun meta(meta: CommunitySttEngineListMeta) = meta(JsonField.of(meta))

        /**
         * Sets [Builder.meta] to an arbitrary JSON value.
         *
         * You should usually call [Builder.meta] with a well-typed [CommunitySttEngineListMeta]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun meta(meta: JsonField<CommunitySttEngineListMeta>) = apply { this.meta = meta }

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
         * Returns an immutable instance of [SttIntegrationRetrieveDiscoverableResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .data()
         * .meta()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): SttIntegrationRetrieveDiscoverableResponse =
            SttIntegrationRetrieveDiscoverableResponse(
                checkRequired("data", data).map { it.toImmutable() },
                checkRequired("meta", meta),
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
    fun validate(): SttIntegrationRetrieveDiscoverableResponse = apply {
        if (validated) {
            return@apply
        }

        data().forEach { it.validate() }
        meta().validate()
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
        (data.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (meta.asKnown().getOrNull()?.validity() ?: 0)

    /**
     * A redacted projection of a community STT engine, safe to show across organizations — excludes
     * owner identifiers, `contact_email`, and review-workflow fields.
     */
    class Data
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val id: JsonField<String>,
        private val defaultModel: JsonField<String>,
        private val models: JsonField<List<CommunitySttEngineModel>>,
        private val name: JsonField<String>,
        private val status: JsonField<CommunitySttEngineStatus>,
        private val visibility: JsonField<CommunitySttEngineVisibility>,
        private val websocketUrl: JsonField<String>,
        private val connectTimeoutMs: JsonField<Long>,
        private val createdAt: JsonField<OffsetDateTime>,
        private val dataRetentionPolicyUrl: JsonField<String>,
        private val documentationUrl: JsonField<String>,
        private val supportedEncodings: JsonField<List<String>>,
        private val supportedSampleRates: JsonField<List<Long>>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
            @JsonProperty("default_model")
            @ExcludeMissing
            defaultModel: JsonField<String> = JsonMissing.of(),
            @JsonProperty("models")
            @ExcludeMissing
            models: JsonField<List<CommunitySttEngineModel>> = JsonMissing.of(),
            @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
            @JsonProperty("status")
            @ExcludeMissing
            status: JsonField<CommunitySttEngineStatus> = JsonMissing.of(),
            @JsonProperty("visibility")
            @ExcludeMissing
            visibility: JsonField<CommunitySttEngineVisibility> = JsonMissing.of(),
            @JsonProperty("websocket_url")
            @ExcludeMissing
            websocketUrl: JsonField<String> = JsonMissing.of(),
            @JsonProperty("connect_timeout_ms")
            @ExcludeMissing
            connectTimeoutMs: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("created_at")
            @ExcludeMissing
            createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("data_retention_policy_url")
            @ExcludeMissing
            dataRetentionPolicyUrl: JsonField<String> = JsonMissing.of(),
            @JsonProperty("documentation_url")
            @ExcludeMissing
            documentationUrl: JsonField<String> = JsonMissing.of(),
            @JsonProperty("supported_encodings")
            @ExcludeMissing
            supportedEncodings: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("supported_sample_rates")
            @ExcludeMissing
            supportedSampleRates: JsonField<List<Long>> = JsonMissing.of(),
        ) : this(
            id,
            defaultModel,
            models,
            name,
            status,
            visibility,
            websocketUrl,
            connectTimeoutMs,
            createdAt,
            dataRetentionPolicyUrl,
            documentationUrl,
            supportedEncodings,
            supportedSampleRates,
            mutableMapOf(),
        )

        /**
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun id(): String = id.getRequired("id")

        /**
         * The model used when a call names none: the `name` of one of `models`. Always present;
         * with a single model, it is that model.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun defaultModel(): String = defaultModel.getRequired("default_model")

        /**
         * The models your engine offers, each with the languages it supports. A caller selects one
         * by sending its `name` as `model` next to the engine's name; your engine receives it as
         * the `model` connect parameter. At least one, up to 20; each `name` is 1-32 characters:
         * lowercase letters, digits, hyphens, underscores and dots, starting with a letter or
         * digit. A model's `supported_languages` is its own list: a model that lists none accepts
         * any language. Models and their languages are reviewed with the engine: changing them
         * requires re-approval. Sending `models` replaces the whole list.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun models(): List<CommunitySttEngineModel> = models.getRequired("models")

        /**
         * The engine's unique name. Send it as the engine (for example the start of `model` on an
         * assistant).
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun name(): String = name.getRequired("name")

        /**
         * Whether the engine can serve traffic right now — independent of `visibility` and
         * `review_status`. `draft`: not yet approved (new and awaiting its first review, rejected
         * and awaiting a fix, or approved earlier and awaiting re-review after a review-sensitive
         * change). `active`: serving traffic. `disabled`: owner-paused, reversible via `enable`.
         * `suspended`: Telnyx-paused (an SLA or abuse action) — the owner cannot clear this by
         * calling `enable`; Telnyx can reinstate it.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun status(): CommunitySttEngineStatus = status.getRequired("status")

        /**
         * `private`: listed only for the owning organization, and usable only by it while `status`
         * is `draft` or `active`. `public`: once `status` is `active`, listed for every
         * organization via `GET /stt_integrations/discoverable` and usable by any organization, by
         * the engine's `name`. A public engine that is not `active` (`draft`, `disabled` or
         * `suspended`) is not usable by other organizations.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun visibility(): CommunitySttEngineVisibility = visibility.getRequired("visibility")

        /**
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun websocketUrl(): String = websocketUrl.getRequired("websocket_url")

        /**
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun connectTimeoutMs(): Optional<Long> = connectTimeoutMs.getOptional("connect_timeout_ms")

        /**
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun createdAt(): Optional<OffsetDateTime> = createdAt.getOptional("created_at")

        /**
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun dataRetentionPolicyUrl(): Optional<String> =
            dataRetentionPolicyUrl.getOptional("data_retention_policy_url")

        /**
         * Where to learn how to get a key for this engine and how to use it.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun documentationUrl(): Optional<String> = documentationUrl.getOptional("documentation_url")

        /**
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun supportedEncodings(): Optional<List<String>> =
            supportedEncodings.getOptional("supported_encodings")

        /**
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun supportedSampleRates(): Optional<List<Long>> =
            supportedSampleRates.getOptional("supported_sample_rates")

        /**
         * Returns the raw JSON value of [id].
         *
         * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

        /**
         * Returns the raw JSON value of [defaultModel].
         *
         * Unlike [defaultModel], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("default_model")
        @ExcludeMissing
        fun _defaultModel(): JsonField<String> = defaultModel

        /**
         * Returns the raw JSON value of [models].
         *
         * Unlike [models], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("models")
        @ExcludeMissing
        fun _models(): JsonField<List<CommunitySttEngineModel>> = models

        /**
         * Returns the raw JSON value of [name].
         *
         * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

        /**
         * Returns the raw JSON value of [status].
         *
         * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("status")
        @ExcludeMissing
        fun _status(): JsonField<CommunitySttEngineStatus> = status

        /**
         * Returns the raw JSON value of [visibility].
         *
         * Unlike [visibility], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("visibility")
        @ExcludeMissing
        fun _visibility(): JsonField<CommunitySttEngineVisibility> = visibility

        /**
         * Returns the raw JSON value of [websocketUrl].
         *
         * Unlike [websocketUrl], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("websocket_url")
        @ExcludeMissing
        fun _websocketUrl(): JsonField<String> = websocketUrl

        /**
         * Returns the raw JSON value of [connectTimeoutMs].
         *
         * Unlike [connectTimeoutMs], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("connect_timeout_ms")
        @ExcludeMissing
        fun _connectTimeoutMs(): JsonField<Long> = connectTimeoutMs

        /**
         * Returns the raw JSON value of [createdAt].
         *
         * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("created_at")
        @ExcludeMissing
        fun _createdAt(): JsonField<OffsetDateTime> = createdAt

        /**
         * Returns the raw JSON value of [dataRetentionPolicyUrl].
         *
         * Unlike [dataRetentionPolicyUrl], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("data_retention_policy_url")
        @ExcludeMissing
        fun _dataRetentionPolicyUrl(): JsonField<String> = dataRetentionPolicyUrl

        /**
         * Returns the raw JSON value of [documentationUrl].
         *
         * Unlike [documentationUrl], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("documentation_url")
        @ExcludeMissing
        fun _documentationUrl(): JsonField<String> = documentationUrl

        /**
         * Returns the raw JSON value of [supportedEncodings].
         *
         * Unlike [supportedEncodings], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("supported_encodings")
        @ExcludeMissing
        fun _supportedEncodings(): JsonField<List<String>> = supportedEncodings

        /**
         * Returns the raw JSON value of [supportedSampleRates].
         *
         * Unlike [supportedSampleRates], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("supported_sample_rates")
        @ExcludeMissing
        fun _supportedSampleRates(): JsonField<List<Long>> = supportedSampleRates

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
             * Returns a mutable builder for constructing an instance of [Data].
             *
             * The following fields are required:
             * ```java
             * .id()
             * .defaultModel()
             * .models()
             * .name()
             * .status()
             * .visibility()
             * .websocketUrl()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Data]. */
        class Builder internal constructor() {

            private var id: JsonField<String>? = null
            private var defaultModel: JsonField<String>? = null
            private var models: JsonField<MutableList<CommunitySttEngineModel>>? = null
            private var name: JsonField<String>? = null
            private var status: JsonField<CommunitySttEngineStatus>? = null
            private var visibility: JsonField<CommunitySttEngineVisibility>? = null
            private var websocketUrl: JsonField<String>? = null
            private var connectTimeoutMs: JsonField<Long> = JsonMissing.of()
            private var createdAt: JsonField<OffsetDateTime> = JsonMissing.of()
            private var dataRetentionPolicyUrl: JsonField<String> = JsonMissing.of()
            private var documentationUrl: JsonField<String> = JsonMissing.of()
            private var supportedEncodings: JsonField<MutableList<String>>? = null
            private var supportedSampleRates: JsonField<MutableList<Long>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(data: Data) = apply {
                id = data.id
                defaultModel = data.defaultModel
                models = data.models.map { it.toMutableList() }
                name = data.name
                status = data.status
                visibility = data.visibility
                websocketUrl = data.websocketUrl
                connectTimeoutMs = data.connectTimeoutMs
                createdAt = data.createdAt
                dataRetentionPolicyUrl = data.dataRetentionPolicyUrl
                documentationUrl = data.documentationUrl
                supportedEncodings = data.supportedEncodings.map { it.toMutableList() }
                supportedSampleRates = data.supportedSampleRates.map { it.toMutableList() }
                additionalProperties = data.additionalProperties.toMutableMap()
            }

            fun id(id: String) = id(JsonField.of(id))

            /**
             * Sets [Builder.id] to an arbitrary JSON value.
             *
             * You should usually call [Builder.id] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun id(id: JsonField<String>) = apply { this.id = id }

            /**
             * The model used when a call names none: the `name` of one of `models`. Always present;
             * with a single model, it is that model.
             */
            fun defaultModel(defaultModel: String) = defaultModel(JsonField.of(defaultModel))

            /**
             * Sets [Builder.defaultModel] to an arbitrary JSON value.
             *
             * You should usually call [Builder.defaultModel] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun defaultModel(defaultModel: JsonField<String>) = apply {
                this.defaultModel = defaultModel
            }

            /**
             * The models your engine offers, each with the languages it supports. A caller selects
             * one by sending its `name` as `model` next to the engine's name; your engine receives
             * it as the `model` connect parameter. At least one, up to 20; each `name` is 1-32
             * characters: lowercase letters, digits, hyphens, underscores and dots, starting with a
             * letter or digit. A model's `supported_languages` is its own list: a model that lists
             * none accepts any language. Models and their languages are reviewed with the engine:
             * changing them requires re-approval. Sending `models` replaces the whole list.
             */
            fun models(models: List<CommunitySttEngineModel>) = models(JsonField.of(models))

            /**
             * Sets [Builder.models] to an arbitrary JSON value.
             *
             * You should usually call [Builder.models] with a well-typed
             * `List<CommunitySttEngineModel>` value instead. This method is primarily for setting
             * the field to an undocumented or not yet supported value.
             */
            fun models(models: JsonField<List<CommunitySttEngineModel>>) = apply {
                this.models = models.map { it.toMutableList() }
            }

            /**
             * Adds a single [CommunitySttEngineModel] to [models].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addModel(model: CommunitySttEngineModel) = apply {
                models =
                    (models ?: JsonField.of(mutableListOf())).also {
                        checkKnown("models", it).add(model)
                    }
            }

            /**
             * The engine's unique name. Send it as the engine (for example the start of `model` on
             * an assistant).
             */
            fun name(name: String) = name(JsonField.of(name))

            /**
             * Sets [Builder.name] to an arbitrary JSON value.
             *
             * You should usually call [Builder.name] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun name(name: JsonField<String>) = apply { this.name = name }

            /**
             * Whether the engine can serve traffic right now — independent of `visibility` and
             * `review_status`. `draft`: not yet approved (new and awaiting its first review,
             * rejected and awaiting a fix, or approved earlier and awaiting re-review after a
             * review-sensitive change). `active`: serving traffic. `disabled`: owner-paused,
             * reversible via `enable`. `suspended`: Telnyx-paused (an SLA or abuse action) — the
             * owner cannot clear this by calling `enable`; Telnyx can reinstate it.
             */
            fun status(status: CommunitySttEngineStatus) = status(JsonField.of(status))

            /**
             * Sets [Builder.status] to an arbitrary JSON value.
             *
             * You should usually call [Builder.status] with a well-typed [CommunitySttEngineStatus]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun status(status: JsonField<CommunitySttEngineStatus>) = apply { this.status = status }

            /**
             * `private`: listed only for the owning organization, and usable only by it while
             * `status` is `draft` or `active`. `public`: once `status` is `active`, listed for
             * every organization via `GET /stt_integrations/discoverable` and usable by any
             * organization, by the engine's `name`. A public engine that is not `active` (`draft`,
             * `disabled` or `suspended`) is not usable by other organizations.
             */
            fun visibility(visibility: CommunitySttEngineVisibility) =
                visibility(JsonField.of(visibility))

            /**
             * Sets [Builder.visibility] to an arbitrary JSON value.
             *
             * You should usually call [Builder.visibility] with a well-typed
             * [CommunitySttEngineVisibility] value instead. This method is primarily for setting
             * the field to an undocumented or not yet supported value.
             */
            fun visibility(visibility: JsonField<CommunitySttEngineVisibility>) = apply {
                this.visibility = visibility
            }

            fun websocketUrl(websocketUrl: String) = websocketUrl(JsonField.of(websocketUrl))

            /**
             * Sets [Builder.websocketUrl] to an arbitrary JSON value.
             *
             * You should usually call [Builder.websocketUrl] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun websocketUrl(websocketUrl: JsonField<String>) = apply {
                this.websocketUrl = websocketUrl
            }

            fun connectTimeoutMs(connectTimeoutMs: Long?) =
                connectTimeoutMs(JsonField.ofNullable(connectTimeoutMs))

            /**
             * Alias for [Builder.connectTimeoutMs].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun connectTimeoutMs(connectTimeoutMs: Long) =
                connectTimeoutMs(connectTimeoutMs as Long?)

            /**
             * Alias for calling [Builder.connectTimeoutMs] with `connectTimeoutMs.orElse(null)`.
             */
            fun connectTimeoutMs(connectTimeoutMs: Optional<Long>) =
                connectTimeoutMs(connectTimeoutMs.getOrNull())

            /**
             * Sets [Builder.connectTimeoutMs] to an arbitrary JSON value.
             *
             * You should usually call [Builder.connectTimeoutMs] with a well-typed [Long] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun connectTimeoutMs(connectTimeoutMs: JsonField<Long>) = apply {
                this.connectTimeoutMs = connectTimeoutMs
            }

            fun createdAt(createdAt: OffsetDateTime?) = createdAt(JsonField.ofNullable(createdAt))

            /** Alias for calling [Builder.createdAt] with `createdAt.orElse(null)`. */
            fun createdAt(createdAt: Optional<OffsetDateTime>) = createdAt(createdAt.getOrNull())

            /**
             * Sets [Builder.createdAt] to an arbitrary JSON value.
             *
             * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply {
                this.createdAt = createdAt
            }

            fun dataRetentionPolicyUrl(dataRetentionPolicyUrl: String?) =
                dataRetentionPolicyUrl(JsonField.ofNullable(dataRetentionPolicyUrl))

            /**
             * Alias for calling [Builder.dataRetentionPolicyUrl] with
             * `dataRetentionPolicyUrl.orElse(null)`.
             */
            fun dataRetentionPolicyUrl(dataRetentionPolicyUrl: Optional<String>) =
                dataRetentionPolicyUrl(dataRetentionPolicyUrl.getOrNull())

            /**
             * Sets [Builder.dataRetentionPolicyUrl] to an arbitrary JSON value.
             *
             * You should usually call [Builder.dataRetentionPolicyUrl] with a well-typed [String]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun dataRetentionPolicyUrl(dataRetentionPolicyUrl: JsonField<String>) = apply {
                this.dataRetentionPolicyUrl = dataRetentionPolicyUrl
            }

            /** Where to learn how to get a key for this engine and how to use it. */
            fun documentationUrl(documentationUrl: String?) =
                documentationUrl(JsonField.ofNullable(documentationUrl))

            /**
             * Alias for calling [Builder.documentationUrl] with `documentationUrl.orElse(null)`.
             */
            fun documentationUrl(documentationUrl: Optional<String>) =
                documentationUrl(documentationUrl.getOrNull())

            /**
             * Sets [Builder.documentationUrl] to an arbitrary JSON value.
             *
             * You should usually call [Builder.documentationUrl] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun documentationUrl(documentationUrl: JsonField<String>) = apply {
                this.documentationUrl = documentationUrl
            }

            fun supportedEncodings(supportedEncodings: List<String>?) =
                supportedEncodings(JsonField.ofNullable(supportedEncodings))

            /**
             * Alias for calling [Builder.supportedEncodings] with
             * `supportedEncodings.orElse(null)`.
             */
            fun supportedEncodings(supportedEncodings: Optional<List<String>>) =
                supportedEncodings(supportedEncodings.getOrNull())

            /**
             * Sets [Builder.supportedEncodings] to an arbitrary JSON value.
             *
             * You should usually call [Builder.supportedEncodings] with a well-typed `List<String>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun supportedEncodings(supportedEncodings: JsonField<List<String>>) = apply {
                this.supportedEncodings = supportedEncodings.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [supportedEncodings].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addSupportedEncoding(supportedEncoding: String) = apply {
                supportedEncodings =
                    (supportedEncodings ?: JsonField.of(mutableListOf())).also {
                        checkKnown("supportedEncodings", it).add(supportedEncoding)
                    }
            }

            fun supportedSampleRates(supportedSampleRates: List<Long>?) =
                supportedSampleRates(JsonField.ofNullable(supportedSampleRates))

            /**
             * Alias for calling [Builder.supportedSampleRates] with
             * `supportedSampleRates.orElse(null)`.
             */
            fun supportedSampleRates(supportedSampleRates: Optional<List<Long>>) =
                supportedSampleRates(supportedSampleRates.getOrNull())

            /**
             * Sets [Builder.supportedSampleRates] to an arbitrary JSON value.
             *
             * You should usually call [Builder.supportedSampleRates] with a well-typed `List<Long>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun supportedSampleRates(supportedSampleRates: JsonField<List<Long>>) = apply {
                this.supportedSampleRates = supportedSampleRates.map { it.toMutableList() }
            }

            /**
             * Adds a single [Long] to [supportedSampleRates].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addSupportedSampleRate(supportedSampleRate: Long) = apply {
                supportedSampleRates =
                    (supportedSampleRates ?: JsonField.of(mutableListOf())).also {
                        checkKnown("supportedSampleRates", it).add(supportedSampleRate)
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
             * Returns an immutable instance of [Data].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .id()
             * .defaultModel()
             * .models()
             * .name()
             * .status()
             * .visibility()
             * .websocketUrl()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Data =
                Data(
                    checkRequired("id", id),
                    checkRequired("defaultModel", defaultModel),
                    checkRequired("models", models).map { it.toImmutable() },
                    checkRequired("name", name),
                    checkRequired("status", status),
                    checkRequired("visibility", visibility),
                    checkRequired("websocketUrl", websocketUrl),
                    connectTimeoutMs,
                    createdAt,
                    dataRetentionPolicyUrl,
                    documentationUrl,
                    (supportedEncodings ?: JsonMissing.of()).map { it.toImmutable() },
                    (supportedSampleRates ?: JsonMissing.of()).map { it.toImmutable() },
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
        fun validate(): Data = apply {
            if (validated) {
                return@apply
            }

            id()
            defaultModel()
            models().forEach { it.validate() }
            name()
            status().validate()
            visibility().validate()
            websocketUrl()
            connectTimeoutMs()
            createdAt()
            dataRetentionPolicyUrl()
            documentationUrl()
            supportedEncodings()
            supportedSampleRates()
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
            (if (id.asKnown().isPresent) 1 else 0) +
                (if (defaultModel.asKnown().isPresent) 1 else 0) +
                (models.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (if (name.asKnown().isPresent) 1 else 0) +
                (status.asKnown().getOrNull()?.validity() ?: 0) +
                (visibility.asKnown().getOrNull()?.validity() ?: 0) +
                (if (websocketUrl.asKnown().isPresent) 1 else 0) +
                (if (connectTimeoutMs.asKnown().isPresent) 1 else 0) +
                (if (createdAt.asKnown().isPresent) 1 else 0) +
                (if (dataRetentionPolicyUrl.asKnown().isPresent) 1 else 0) +
                (if (documentationUrl.asKnown().isPresent) 1 else 0) +
                (supportedEncodings.asKnown().getOrNull()?.size ?: 0) +
                (supportedSampleRates.asKnown().getOrNull()?.size ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Data &&
                id == other.id &&
                defaultModel == other.defaultModel &&
                models == other.models &&
                name == other.name &&
                status == other.status &&
                visibility == other.visibility &&
                websocketUrl == other.websocketUrl &&
                connectTimeoutMs == other.connectTimeoutMs &&
                createdAt == other.createdAt &&
                dataRetentionPolicyUrl == other.dataRetentionPolicyUrl &&
                documentationUrl == other.documentationUrl &&
                supportedEncodings == other.supportedEncodings &&
                supportedSampleRates == other.supportedSampleRates &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                id,
                defaultModel,
                models,
                name,
                status,
                visibility,
                websocketUrl,
                connectTimeoutMs,
                createdAt,
                dataRetentionPolicyUrl,
                documentationUrl,
                supportedEncodings,
                supportedSampleRates,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Data{id=$id, defaultModel=$defaultModel, models=$models, name=$name, status=$status, visibility=$visibility, websocketUrl=$websocketUrl, connectTimeoutMs=$connectTimeoutMs, createdAt=$createdAt, dataRetentionPolicyUrl=$dataRetentionPolicyUrl, documentationUrl=$documentationUrl, supportedEncodings=$supportedEncodings, supportedSampleRates=$supportedSampleRates, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is SttIntegrationRetrieveDiscoverableResponse &&
            data == other.data &&
            meta == other.meta &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(data, meta, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "SttIntegrationRetrieveDiscoverableResponse{data=$data, meta=$meta, additionalProperties=$additionalProperties}"
}
