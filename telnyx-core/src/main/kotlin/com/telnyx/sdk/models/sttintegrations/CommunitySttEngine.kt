// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.sttintegrations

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
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.core.toImmutable
import com.telnyx.sdk.errors.TelnyxInvalidDataException
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * The full record of a community STT engine you own. Select it by the engine's `name` (not its
 * `id`), with your own key for it (`api_key_ref`): on an assistant, `model` is the name, or
 * `<name>/<model>` for one of its `models`; on Call Control, WebSocket streaming and TeXML, the
 * name goes in the engine field and the model in a separate field.
 */
class CommunitySttEngine
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val defaultModel: JsonField<String>,
    private val models: JsonField<List<CommunitySttEngineModel>>,
    private val name: JsonField<String>,
    private val organizationId: JsonField<String>,
    private val status: JsonField<CommunitySttEngineStatus>,
    private val userId: JsonField<String>,
    private val visibility: JsonField<CommunitySttEngineVisibility>,
    private val websocketUrl: JsonField<String>,
    private val connectTimeoutMs: JsonField<Long>,
    private val contactEmail: JsonField<String>,
    private val createdAt: JsonField<OffsetDateTime>,
    private val dataRetentionPolicyUrl: JsonField<String>,
    private val documentationUrl: JsonField<String>,
    private val fallbackEngine: JsonField<String>,
    private val reviewNotes: JsonField<String>,
    private val reviewStatus: JsonField<ReviewStatus>,
    private val reviewedAt: JsonField<OffsetDateTime>,
    private val supportedEncodings: JsonField<List<String>>,
    private val supportedSampleRates: JsonField<List<Long>>,
    private val updatedAt: JsonField<OffsetDateTime>,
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
        @JsonProperty("organization_id")
        @ExcludeMissing
        organizationId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("status")
        @ExcludeMissing
        status: JsonField<CommunitySttEngineStatus> = JsonMissing.of(),
        @JsonProperty("user_id") @ExcludeMissing userId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("visibility")
        @ExcludeMissing
        visibility: JsonField<CommunitySttEngineVisibility> = JsonMissing.of(),
        @JsonProperty("websocket_url")
        @ExcludeMissing
        websocketUrl: JsonField<String> = JsonMissing.of(),
        @JsonProperty("connect_timeout_ms")
        @ExcludeMissing
        connectTimeoutMs: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("contact_email")
        @ExcludeMissing
        contactEmail: JsonField<String> = JsonMissing.of(),
        @JsonProperty("created_at")
        @ExcludeMissing
        createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("data_retention_policy_url")
        @ExcludeMissing
        dataRetentionPolicyUrl: JsonField<String> = JsonMissing.of(),
        @JsonProperty("documentation_url")
        @ExcludeMissing
        documentationUrl: JsonField<String> = JsonMissing.of(),
        @JsonProperty("fallback_engine")
        @ExcludeMissing
        fallbackEngine: JsonField<String> = JsonMissing.of(),
        @JsonProperty("review_notes")
        @ExcludeMissing
        reviewNotes: JsonField<String> = JsonMissing.of(),
        @JsonProperty("review_status")
        @ExcludeMissing
        reviewStatus: JsonField<ReviewStatus> = JsonMissing.of(),
        @JsonProperty("reviewed_at")
        @ExcludeMissing
        reviewedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("supported_encodings")
        @ExcludeMissing
        supportedEncodings: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("supported_sample_rates")
        @ExcludeMissing
        supportedSampleRates: JsonField<List<Long>> = JsonMissing.of(),
        @JsonProperty("updated_at")
        @ExcludeMissing
        updatedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
    ) : this(
        id,
        defaultModel,
        models,
        name,
        organizationId,
        status,
        userId,
        visibility,
        websocketUrl,
        connectTimeoutMs,
        contactEmail,
        createdAt,
        dataRetentionPolicyUrl,
        documentationUrl,
        fallbackEngine,
        reviewNotes,
        reviewStatus,
        reviewedAt,
        supportedEncodings,
        supportedSampleRates,
        updatedAt,
        mutableMapOf(),
    )

    /**
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun id(): String = id.getRequired("id")

    /**
     * The model used when a call names none: the `name` of one of `models`. Always present; with a
     * single model, it is that model.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun defaultModel(): String = defaultModel.getRequired("default_model")

    /**
     * The models your engine offers, each with the languages it supports. A caller selects one by
     * sending its `name` as `model` next to the engine's name; your engine receives it as the
     * `model` connect parameter. At least one, up to 20; each `name` is 1-32 characters: lowercase
     * letters, digits, hyphens, underscores and dots, starting with a letter or digit. A model's
     * `supported_languages` is its own list: a model that lists none accepts any language. Models
     * and their languages are reviewed with the engine: changing them requires re-approval. Sending
     * `models` replaces the whole list.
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
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun organizationId(): String = organizationId.getRequired("organization_id")

    /**
     * Whether the engine can serve traffic right now — independent of `visibility` and
     * `review_status`. `draft`: not yet approved (new and awaiting its first review, rejected and
     * awaiting a fix, or approved earlier and awaiting re-review after a review-sensitive change).
     * `active`: serving traffic. `disabled`: owner-paused, reversible via `enable`. `suspended`:
     * Telnyx-paused (an SLA or abuse action) — the owner cannot clear this by calling `enable`;
     * Telnyx can reinstate it.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun status(): CommunitySttEngineStatus = status.getRequired("status")

    /**
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun userId(): String = userId.getRequired("user_id")

    /**
     * `private`: listed only for the owning organization, and usable only by it while `status` is
     * `draft` or `active`. `public`: once `status` is `active`, listed for every organization via
     * `GET /stt_integrations/discoverable` and usable by any organization, by the engine's `name`.
     * A public engine that is not `active` (`draft`, `disabled` or `suspended`) is not usable by
     * other organizations.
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
    fun contactEmail(): Optional<String> = contactEmail.getOptional("contact_email")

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
     * An `https://` page where callers learn how to get a key for your engine and how to use it.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun documentationUrl(): Optional<String> = documentationUrl.getOptional("documentation_url")

    /**
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun fallbackEngine(): Optional<String> = fallbackEngine.getOptional("fallback_engine")

    /**
     * An admin's note, set only alongside a `rejected` review decision.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun reviewNotes(): Optional<String> = reviewNotes.getOptional("review_notes")

    /**
     * `pending`: submitted, awaiting an admin decision. `approved`: currently approved for its
     * last-submitted configuration. `rejected`: the last submission was declined; see
     * `review_notes`. `null`: never submitted, or a since-approved engine had a review-sensitive
     * field change and needs re-approval.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun reviewStatus(): Optional<ReviewStatus> = reviewStatus.getOptional("review_status")

    /**
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun reviewedAt(): Optional<OffsetDateTime> = reviewedAt.getOptional("reviewed_at")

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
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun updatedAt(): Optional<OffsetDateTime> = updatedAt.getOptional("updated_at")

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [defaultModel].
     *
     * Unlike [defaultModel], this method doesn't throw if the JSON field has an unexpected type.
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
     * Returns the raw JSON value of [organizationId].
     *
     * Unlike [organizationId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("organization_id")
    @ExcludeMissing
    fun _organizationId(): JsonField<String> = organizationId

    /**
     * Returns the raw JSON value of [status].
     *
     * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("status")
    @ExcludeMissing
    fun _status(): JsonField<CommunitySttEngineStatus> = status

    /**
     * Returns the raw JSON value of [userId].
     *
     * Unlike [userId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("user_id") @ExcludeMissing fun _userId(): JsonField<String> = userId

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
     * Unlike [websocketUrl], this method doesn't throw if the JSON field has an unexpected type.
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
     * Returns the raw JSON value of [contactEmail].
     *
     * Unlike [contactEmail], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("contact_email")
    @ExcludeMissing
    fun _contactEmail(): JsonField<String> = contactEmail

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
     * Returns the raw JSON value of [fallbackEngine].
     *
     * Unlike [fallbackEngine], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("fallback_engine")
    @ExcludeMissing
    fun _fallbackEngine(): JsonField<String> = fallbackEngine

    /**
     * Returns the raw JSON value of [reviewNotes].
     *
     * Unlike [reviewNotes], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("review_notes")
    @ExcludeMissing
    fun _reviewNotes(): JsonField<String> = reviewNotes

    /**
     * Returns the raw JSON value of [reviewStatus].
     *
     * Unlike [reviewStatus], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("review_status")
    @ExcludeMissing
    fun _reviewStatus(): JsonField<ReviewStatus> = reviewStatus

    /**
     * Returns the raw JSON value of [reviewedAt].
     *
     * Unlike [reviewedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("reviewed_at")
    @ExcludeMissing
    fun _reviewedAt(): JsonField<OffsetDateTime> = reviewedAt

    /**
     * Returns the raw JSON value of [supportedEncodings].
     *
     * Unlike [supportedEncodings], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("supported_encodings")
    @ExcludeMissing
    fun _supportedEncodings(): JsonField<List<String>> = supportedEncodings

    /**
     * Returns the raw JSON value of [supportedSampleRates].
     *
     * Unlike [supportedSampleRates], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("supported_sample_rates")
    @ExcludeMissing
    fun _supportedSampleRates(): JsonField<List<Long>> = supportedSampleRates

    /**
     * Returns the raw JSON value of [updatedAt].
     *
     * Unlike [updatedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("updated_at")
    @ExcludeMissing
    fun _updatedAt(): JsonField<OffsetDateTime> = updatedAt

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
         * Returns a mutable builder for constructing an instance of [CommunitySttEngine].
         *
         * The following fields are required:
         * ```java
         * .id()
         * .defaultModel()
         * .models()
         * .name()
         * .organizationId()
         * .status()
         * .userId()
         * .visibility()
         * .websocketUrl()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [CommunitySttEngine]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var defaultModel: JsonField<String>? = null
        private var models: JsonField<MutableList<CommunitySttEngineModel>>? = null
        private var name: JsonField<String>? = null
        private var organizationId: JsonField<String>? = null
        private var status: JsonField<CommunitySttEngineStatus>? = null
        private var userId: JsonField<String>? = null
        private var visibility: JsonField<CommunitySttEngineVisibility>? = null
        private var websocketUrl: JsonField<String>? = null
        private var connectTimeoutMs: JsonField<Long> = JsonMissing.of()
        private var contactEmail: JsonField<String> = JsonMissing.of()
        private var createdAt: JsonField<OffsetDateTime> = JsonMissing.of()
        private var dataRetentionPolicyUrl: JsonField<String> = JsonMissing.of()
        private var documentationUrl: JsonField<String> = JsonMissing.of()
        private var fallbackEngine: JsonField<String> = JsonMissing.of()
        private var reviewNotes: JsonField<String> = JsonMissing.of()
        private var reviewStatus: JsonField<ReviewStatus> = JsonMissing.of()
        private var reviewedAt: JsonField<OffsetDateTime> = JsonMissing.of()
        private var supportedEncodings: JsonField<MutableList<String>>? = null
        private var supportedSampleRates: JsonField<MutableList<Long>>? = null
        private var updatedAt: JsonField<OffsetDateTime> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(communitySttEngine: CommunitySttEngine) = apply {
            id = communitySttEngine.id
            defaultModel = communitySttEngine.defaultModel
            models = communitySttEngine.models.map { it.toMutableList() }
            name = communitySttEngine.name
            organizationId = communitySttEngine.organizationId
            status = communitySttEngine.status
            userId = communitySttEngine.userId
            visibility = communitySttEngine.visibility
            websocketUrl = communitySttEngine.websocketUrl
            connectTimeoutMs = communitySttEngine.connectTimeoutMs
            contactEmail = communitySttEngine.contactEmail
            createdAt = communitySttEngine.createdAt
            dataRetentionPolicyUrl = communitySttEngine.dataRetentionPolicyUrl
            documentationUrl = communitySttEngine.documentationUrl
            fallbackEngine = communitySttEngine.fallbackEngine
            reviewNotes = communitySttEngine.reviewNotes
            reviewStatus = communitySttEngine.reviewStatus
            reviewedAt = communitySttEngine.reviewedAt
            supportedEncodings = communitySttEngine.supportedEncodings.map { it.toMutableList() }
            supportedSampleRates =
                communitySttEngine.supportedSampleRates.map { it.toMutableList() }
            updatedAt = communitySttEngine.updatedAt
            additionalProperties = communitySttEngine.additionalProperties.toMutableMap()
        }

        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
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
         * You should usually call [Builder.defaultModel] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun defaultModel(defaultModel: JsonField<String>) = apply {
            this.defaultModel = defaultModel
        }

        /**
         * The models your engine offers, each with the languages it supports. A caller selects one
         * by sending its `name` as `model` next to the engine's name; your engine receives it as
         * the `model` connect parameter. At least one, up to 20; each `name` is 1-32 characters:
         * lowercase letters, digits, hyphens, underscores and dots, starting with a letter or
         * digit. A model's `supported_languages` is its own list: a model that lists none accepts
         * any language. Models and their languages are reviewed with the engine: changing them
         * requires re-approval. Sending `models` replaces the whole list.
         */
        fun models(models: List<CommunitySttEngineModel>) = models(JsonField.of(models))

        /**
         * Sets [Builder.models] to an arbitrary JSON value.
         *
         * You should usually call [Builder.models] with a well-typed
         * `List<CommunitySttEngineModel>` value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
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
         * The engine's unique name. Send it as the engine (for example the start of `model` on an
         * assistant).
         */
        fun name(name: String) = name(JsonField.of(name))

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<String>) = apply { this.name = name }

        fun organizationId(organizationId: String) = organizationId(JsonField.of(organizationId))

        /**
         * Sets [Builder.organizationId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.organizationId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun organizationId(organizationId: JsonField<String>) = apply {
            this.organizationId = organizationId
        }

        /**
         * Whether the engine can serve traffic right now — independent of `visibility` and
         * `review_status`. `draft`: not yet approved (new and awaiting its first review, rejected
         * and awaiting a fix, or approved earlier and awaiting re-review after a review-sensitive
         * change). `active`: serving traffic. `disabled`: owner-paused, reversible via `enable`.
         * `suspended`: Telnyx-paused (an SLA or abuse action) — the owner cannot clear this by
         * calling `enable`; Telnyx can reinstate it.
         */
        fun status(status: CommunitySttEngineStatus) = status(JsonField.of(status))

        /**
         * Sets [Builder.status] to an arbitrary JSON value.
         *
         * You should usually call [Builder.status] with a well-typed [CommunitySttEngineStatus]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun status(status: JsonField<CommunitySttEngineStatus>) = apply { this.status = status }

        fun userId(userId: String) = userId(JsonField.of(userId))

        /**
         * Sets [Builder.userId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.userId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun userId(userId: JsonField<String>) = apply { this.userId = userId }

        /**
         * `private`: listed only for the owning organization, and usable only by it while `status`
         * is `draft` or `active`. `public`: once `status` is `active`, listed for every
         * organization via `GET /stt_integrations/discoverable` and usable by any organization, by
         * the engine's `name`. A public engine that is not `active` (`draft`, `disabled` or
         * `suspended`) is not usable by other organizations.
         */
        fun visibility(visibility: CommunitySttEngineVisibility) =
            visibility(JsonField.of(visibility))

        /**
         * Sets [Builder.visibility] to an arbitrary JSON value.
         *
         * You should usually call [Builder.visibility] with a well-typed
         * [CommunitySttEngineVisibility] value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
         */
        fun visibility(visibility: JsonField<CommunitySttEngineVisibility>) = apply {
            this.visibility = visibility
        }

        fun websocketUrl(websocketUrl: String) = websocketUrl(JsonField.of(websocketUrl))

        /**
         * Sets [Builder.websocketUrl] to an arbitrary JSON value.
         *
         * You should usually call [Builder.websocketUrl] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun websocketUrl(websocketUrl: JsonField<String>) = apply {
            this.websocketUrl = websocketUrl
        }

        fun connectTimeoutMs(connectTimeoutMs: Long) =
            connectTimeoutMs(JsonField.of(connectTimeoutMs))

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

        fun contactEmail(contactEmail: String?) = contactEmail(JsonField.ofNullable(contactEmail))

        /** Alias for calling [Builder.contactEmail] with `contactEmail.orElse(null)`. */
        fun contactEmail(contactEmail: Optional<String>) = contactEmail(contactEmail.getOrNull())

        /**
         * Sets [Builder.contactEmail] to an arbitrary JSON value.
         *
         * You should usually call [Builder.contactEmail] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun contactEmail(contactEmail: JsonField<String>) = apply {
            this.contactEmail = contactEmail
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
        fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply { this.createdAt = createdAt }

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
         * You should usually call [Builder.dataRetentionPolicyUrl] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun dataRetentionPolicyUrl(dataRetentionPolicyUrl: JsonField<String>) = apply {
            this.dataRetentionPolicyUrl = dataRetentionPolicyUrl
        }

        /**
         * An `https://` page where callers learn how to get a key for your engine and how to use
         * it.
         */
        fun documentationUrl(documentationUrl: String?) =
            documentationUrl(JsonField.ofNullable(documentationUrl))

        /** Alias for calling [Builder.documentationUrl] with `documentationUrl.orElse(null)`. */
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

        fun fallbackEngine(fallbackEngine: String?) =
            fallbackEngine(JsonField.ofNullable(fallbackEngine))

        /** Alias for calling [Builder.fallbackEngine] with `fallbackEngine.orElse(null)`. */
        fun fallbackEngine(fallbackEngine: Optional<String>) =
            fallbackEngine(fallbackEngine.getOrNull())

        /**
         * Sets [Builder.fallbackEngine] to an arbitrary JSON value.
         *
         * You should usually call [Builder.fallbackEngine] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun fallbackEngine(fallbackEngine: JsonField<String>) = apply {
            this.fallbackEngine = fallbackEngine
        }

        /** An admin's note, set only alongside a `rejected` review decision. */
        fun reviewNotes(reviewNotes: String?) = reviewNotes(JsonField.ofNullable(reviewNotes))

        /** Alias for calling [Builder.reviewNotes] with `reviewNotes.orElse(null)`. */
        fun reviewNotes(reviewNotes: Optional<String>) = reviewNotes(reviewNotes.getOrNull())

        /**
         * Sets [Builder.reviewNotes] to an arbitrary JSON value.
         *
         * You should usually call [Builder.reviewNotes] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun reviewNotes(reviewNotes: JsonField<String>) = apply { this.reviewNotes = reviewNotes }

        /**
         * `pending`: submitted, awaiting an admin decision. `approved`: currently approved for its
         * last-submitted configuration. `rejected`: the last submission was declined; see
         * `review_notes`. `null`: never submitted, or a since-approved engine had a
         * review-sensitive field change and needs re-approval.
         */
        fun reviewStatus(reviewStatus: ReviewStatus?) =
            reviewStatus(JsonField.ofNullable(reviewStatus))

        /** Alias for calling [Builder.reviewStatus] with `reviewStatus.orElse(null)`. */
        fun reviewStatus(reviewStatus: Optional<ReviewStatus>) =
            reviewStatus(reviewStatus.getOrNull())

        /**
         * Sets [Builder.reviewStatus] to an arbitrary JSON value.
         *
         * You should usually call [Builder.reviewStatus] with a well-typed [ReviewStatus] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun reviewStatus(reviewStatus: JsonField<ReviewStatus>) = apply {
            this.reviewStatus = reviewStatus
        }

        fun reviewedAt(reviewedAt: OffsetDateTime?) = reviewedAt(JsonField.ofNullable(reviewedAt))

        /** Alias for calling [Builder.reviewedAt] with `reviewedAt.orElse(null)`. */
        fun reviewedAt(reviewedAt: Optional<OffsetDateTime>) = reviewedAt(reviewedAt.getOrNull())

        /**
         * Sets [Builder.reviewedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.reviewedAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun reviewedAt(reviewedAt: JsonField<OffsetDateTime>) = apply {
            this.reviewedAt = reviewedAt
        }

        fun supportedEncodings(supportedEncodings: List<String>?) =
            supportedEncodings(JsonField.ofNullable(supportedEncodings))

        /**
         * Alias for calling [Builder.supportedEncodings] with `supportedEncodings.orElse(null)`.
         */
        fun supportedEncodings(supportedEncodings: Optional<List<String>>) =
            supportedEncodings(supportedEncodings.getOrNull())

        /**
         * Sets [Builder.supportedEncodings] to an arbitrary JSON value.
         *
         * You should usually call [Builder.supportedEncodings] with a well-typed `List<String>`
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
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
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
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

        fun updatedAt(updatedAt: OffsetDateTime?) = updatedAt(JsonField.ofNullable(updatedAt))

        /** Alias for calling [Builder.updatedAt] with `updatedAt.orElse(null)`. */
        fun updatedAt(updatedAt: Optional<OffsetDateTime>) = updatedAt(updatedAt.getOrNull())

        /**
         * Sets [Builder.updatedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.updatedAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun updatedAt(updatedAt: JsonField<OffsetDateTime>) = apply { this.updatedAt = updatedAt }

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
         * Returns an immutable instance of [CommunitySttEngine].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .id()
         * .defaultModel()
         * .models()
         * .name()
         * .organizationId()
         * .status()
         * .userId()
         * .visibility()
         * .websocketUrl()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): CommunitySttEngine =
            CommunitySttEngine(
                checkRequired("id", id),
                checkRequired("defaultModel", defaultModel),
                checkRequired("models", models).map { it.toImmutable() },
                checkRequired("name", name),
                checkRequired("organizationId", organizationId),
                checkRequired("status", status),
                checkRequired("userId", userId),
                checkRequired("visibility", visibility),
                checkRequired("websocketUrl", websocketUrl),
                connectTimeoutMs,
                contactEmail,
                createdAt,
                dataRetentionPolicyUrl,
                documentationUrl,
                fallbackEngine,
                reviewNotes,
                reviewStatus,
                reviewedAt,
                (supportedEncodings ?: JsonMissing.of()).map { it.toImmutable() },
                (supportedSampleRates ?: JsonMissing.of()).map { it.toImmutable() },
                updatedAt,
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
    fun validate(): CommunitySttEngine = apply {
        if (validated) {
            return@apply
        }

        id()
        defaultModel()
        models().forEach { it.validate() }
        name()
        organizationId()
        status().validate()
        userId()
        visibility().validate()
        websocketUrl()
        connectTimeoutMs()
        contactEmail()
        createdAt()
        dataRetentionPolicyUrl()
        documentationUrl()
        fallbackEngine()
        reviewNotes()
        reviewStatus().ifPresent { it.validate() }
        reviewedAt()
        supportedEncodings()
        supportedSampleRates()
        updatedAt()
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
        (if (id.asKnown().isPresent) 1 else 0) +
            (if (defaultModel.asKnown().isPresent) 1 else 0) +
            (models.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (if (name.asKnown().isPresent) 1 else 0) +
            (if (organizationId.asKnown().isPresent) 1 else 0) +
            (status.asKnown().getOrNull()?.validity() ?: 0) +
            (if (userId.asKnown().isPresent) 1 else 0) +
            (visibility.asKnown().getOrNull()?.validity() ?: 0) +
            (if (websocketUrl.asKnown().isPresent) 1 else 0) +
            (if (connectTimeoutMs.asKnown().isPresent) 1 else 0) +
            (if (contactEmail.asKnown().isPresent) 1 else 0) +
            (if (createdAt.asKnown().isPresent) 1 else 0) +
            (if (dataRetentionPolicyUrl.asKnown().isPresent) 1 else 0) +
            (if (documentationUrl.asKnown().isPresent) 1 else 0) +
            (if (fallbackEngine.asKnown().isPresent) 1 else 0) +
            (if (reviewNotes.asKnown().isPresent) 1 else 0) +
            (reviewStatus.asKnown().getOrNull()?.validity() ?: 0) +
            (if (reviewedAt.asKnown().isPresent) 1 else 0) +
            (supportedEncodings.asKnown().getOrNull()?.size ?: 0) +
            (supportedSampleRates.asKnown().getOrNull()?.size ?: 0) +
            (if (updatedAt.asKnown().isPresent) 1 else 0)

    /**
     * `pending`: submitted, awaiting an admin decision. `approved`: currently approved for its
     * last-submitted configuration. `rejected`: the last submission was declined; see
     * `review_notes`. `null`: never submitted, or a since-approved engine had a review-sensitive
     * field change and needs re-approval.
     */
    class ReviewStatus @JsonCreator private constructor(private val value: JsonField<String>) :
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

            @JvmField val PENDING = of("pending")

            @JvmField val APPROVED = of("approved")

            @JvmField val REJECTED = of("rejected")

            @JvmStatic fun of(value: String) = ReviewStatus(JsonField.of(value))
        }

        /** An enum containing [ReviewStatus]'s known values. */
        enum class Known {
            PENDING,
            APPROVED,
            REJECTED,
        }

        /**
         * An enum containing [ReviewStatus]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [ReviewStatus] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            PENDING,
            APPROVED,
            REJECTED,
            /**
             * An enum member indicating that [ReviewStatus] was instantiated with an unknown value.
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
                PENDING -> Value.PENDING
                APPROVED -> Value.APPROVED
                REJECTED -> Value.REJECTED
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
                PENDING -> Known.PENDING
                APPROVED -> Known.APPROVED
                REJECTED -> Known.REJECTED
                else -> throw TelnyxInvalidDataException("Unknown ReviewStatus: $value")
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
        fun validate(): ReviewStatus = apply {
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

            return other is ReviewStatus && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is CommunitySttEngine &&
            id == other.id &&
            defaultModel == other.defaultModel &&
            models == other.models &&
            name == other.name &&
            organizationId == other.organizationId &&
            status == other.status &&
            userId == other.userId &&
            visibility == other.visibility &&
            websocketUrl == other.websocketUrl &&
            connectTimeoutMs == other.connectTimeoutMs &&
            contactEmail == other.contactEmail &&
            createdAt == other.createdAt &&
            dataRetentionPolicyUrl == other.dataRetentionPolicyUrl &&
            documentationUrl == other.documentationUrl &&
            fallbackEngine == other.fallbackEngine &&
            reviewNotes == other.reviewNotes &&
            reviewStatus == other.reviewStatus &&
            reviewedAt == other.reviewedAt &&
            supportedEncodings == other.supportedEncodings &&
            supportedSampleRates == other.supportedSampleRates &&
            updatedAt == other.updatedAt &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            defaultModel,
            models,
            name,
            organizationId,
            status,
            userId,
            visibility,
            websocketUrl,
            connectTimeoutMs,
            contactEmail,
            createdAt,
            dataRetentionPolicyUrl,
            documentationUrl,
            fallbackEngine,
            reviewNotes,
            reviewStatus,
            reviewedAt,
            supportedEncodings,
            supportedSampleRates,
            updatedAt,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "CommunitySttEngine{id=$id, defaultModel=$defaultModel, models=$models, name=$name, organizationId=$organizationId, status=$status, userId=$userId, visibility=$visibility, websocketUrl=$websocketUrl, connectTimeoutMs=$connectTimeoutMs, contactEmail=$contactEmail, createdAt=$createdAt, dataRetentionPolicyUrl=$dataRetentionPolicyUrl, documentationUrl=$documentationUrl, fallbackEngine=$fallbackEngine, reviewNotes=$reviewNotes, reviewStatus=$reviewStatus, reviewedAt=$reviewedAt, supportedEncodings=$supportedEncodings, supportedSampleRates=$supportedSampleRates, updatedAt=$updatedAt, additionalProperties=$additionalProperties}"
}
