// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.messagingprofiles

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.telnyx.sdk.core.Enum
import com.telnyx.sdk.core.ExcludeMissing
import com.telnyx.sdk.core.JsonField
import com.telnyx.sdk.core.JsonMissing
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.Params
import com.telnyx.sdk.core.checkKnown
import com.telnyx.sdk.core.http.QueryParams
import com.telnyx.sdk.core.toImmutable
import com.telnyx.sdk.errors.TelnyxInvalidDataException
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Updates the supplied settings on the specified messaging profile. Settings omitted from the
 * request remain unchanged.
 */
class MessagingProfileUpdateParams
private constructor(
    private val messagingProfileId: String?,
    private val body: Body,
    private val additionalHeaders: com.telnyx.sdk.core.http.Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun messagingProfileId(): Optional<String> = Optional.ofNullable(messagingProfileId)

    /**
     * Identifies the type of resource.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun id(): Optional<String> = body.id()

    /**
     * The ID of the AI assistant associated with this messaging profile.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun aiAssistantId(): Optional<String> = body.aiAssistantId()

    /**
     * The alphanumeric sender ID to use when sending to destinations that require an alphanumeric
     * sender ID.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun alphaSender(): Optional<String> = body.alphaSender()

    /**
     * ISO 8601 formatted date indicating when the resource was created.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun createdAt(): Optional<OffsetDateTime> = body.createdAt()

    /**
     * The maximum amount of money (in USD) that can be spent by this profile before midnight UTC.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun dailySpendLimit(): Optional<String> = body.dailySpendLimit()

    /**
     * Whether to enforce the value configured by `daily_spend_limit`.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun dailySpendLimitEnabled(): Optional<Boolean> = body.dailySpendLimitEnabled()

    /**
     * Specifies whether the messaging profile is enabled or not.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun enabled(): Optional<Boolean> = body.enabled()

    /**
     * Telnyx product features the messaging customer can enable on the messaging profile. Keys map
     * to individual feature flags; unknown keys are accepted and preserved for forward
     * compatibility with rolling deployments.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun features(): Optional<MessagingProfileFeatures> = body.features()

    /**
     * MM7 settings for inbound messages
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun mm7Metadata(): Optional<Mm7Metadata> = body.mm7Metadata()

    /**
     * enables SMS fallback for MMS messages.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun mmsFallBackToSms(): Optional<Boolean> = body.mmsFallBackToSms()

    /**
     * enables automated resizing of MMS media.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun mmsTranscoding(): Optional<Boolean> = body.mmsTranscoding()

    /**
     * Send messages only to mobile phone numbers.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun mobileOnly(): Optional<Boolean> = body.mobileOnly()

    /**
     * A user friendly name for the messaging profile.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun name(): Optional<String> = body.name()

    /**
     * Number Pool allows you to send messages from a pool of numbers of different types, assigning
     * weights to each type. The pool consists of all the long code and toll free numbers assigned
     * to the messaging profile.
     *
     * To disable this feature, set the object field to `null`.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun numberPoolSettings(): Optional<NumberPoolSettings> = body.numberPoolSettings()

    /**
     * Identifies the type of the resource.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun recordType(): Optional<RecordType> = body.recordType()

    /**
     * Enables message content redaction for allowlisted organizations. Contact support to enable
     * access. Updates to these fields are ignored for organizations not on the allowlist.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun redactionEnabled(): Optional<Boolean> = body.redactionEnabled()

    /**
     * Applies when redaction_enabled is true. Level 1 redacts message records and reporting, but
     * not inbound webhook payloads. Level 2 (default) also redacts message body, media, and source
     * phone number in inbound webhook payloads. Available only to allowlisted organizations.
     * Updates to these fields are ignored for organizations not on the allowlist.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun redactionLevel(): Optional<Long> = body.redactionLevel()

    /**
     * Enables automatic character encoding optimization for SMS messages. When enabled, the system
     * automatically selects the most efficient encoding (GSM-7 or UCS-2) based on message content
     * to maximize character limits and minimize costs.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun smartEncoding(): Optional<Boolean> = body.smartEncoding()

    /**
     * ISO 8601 formatted date indicating when the resource was updated.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun updatedAt(): Optional<OffsetDateTime> = body.updatedAt()

    /**
     * The URL shortener feature allows automatic replacement of URLs that were generated using a
     * public URL shortener service. Some examples include bit.do, bit.ly, goo.gl, ht.ly, is.gd,
     * ow.ly, rebrand.ly, t.co, tiny.cc, and tinyurl.com. Such URLs are replaced with with links
     * generated by Telnyx. The use of custom links can improve branding and message deliverability.
     *
     * To disable this feature, set the object field to `null`.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun urlShortenerSettings(): Optional<UrlShortenerSettings> = body.urlShortenerSettings()

    /**
     * Secret used to authenticate with v1 endpoints.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun v1Secret(): Optional<String> = body.v1Secret()

    /**
     * Determines which webhook format will be used, Telnyx API v1, v2, or a legacy 2010-04-01
     * format.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun webhookApiVersion(): Optional<WebhookApiVersion> = body.webhookApiVersion()

    /**
     * The failover URL where webhooks related to this messaging profile will be sent if sending to
     * the primary URL fails.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun webhookFailoverUrl(): Optional<String> = body.webhookFailoverUrl()

    /**
     * The URL where webhooks related to this messaging profile will be sent.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun webhookUrl(): Optional<String> = body.webhookUrl()

    /**
     * Destinations to which the messaging profile is allowed to send. The elements in the list must
     * be valid ISO 3166-1 alpha-2 country codes. If set to `["*"]`, all destinations will be
     * allowed.
     *
     * This field is required if the messaging profile doesn't have it defined yet.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun whitelistedDestinations(): Optional<List<String>> = body.whitelistedDestinations()

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _id(): JsonField<String> = body._id()

    /**
     * Returns the raw JSON value of [aiAssistantId].
     *
     * Unlike [aiAssistantId], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _aiAssistantId(): JsonField<String> = body._aiAssistantId()

    /**
     * Returns the raw JSON value of [alphaSender].
     *
     * Unlike [alphaSender], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _alphaSender(): JsonField<String> = body._alphaSender()

    /**
     * Returns the raw JSON value of [createdAt].
     *
     * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _createdAt(): JsonField<OffsetDateTime> = body._createdAt()

    /**
     * Returns the raw JSON value of [dailySpendLimit].
     *
     * Unlike [dailySpendLimit], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _dailySpendLimit(): JsonField<String> = body._dailySpendLimit()

    /**
     * Returns the raw JSON value of [dailySpendLimitEnabled].
     *
     * Unlike [dailySpendLimitEnabled], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    fun _dailySpendLimitEnabled(): JsonField<Boolean> = body._dailySpendLimitEnabled()

    /**
     * Returns the raw JSON value of [enabled].
     *
     * Unlike [enabled], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _enabled(): JsonField<Boolean> = body._enabled()

    /**
     * Returns the raw JSON value of [features].
     *
     * Unlike [features], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _features(): JsonField<MessagingProfileFeatures> = body._features()

    /**
     * Returns the raw JSON value of [mm7Metadata].
     *
     * Unlike [mm7Metadata], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _mm7Metadata(): JsonField<Mm7Metadata> = body._mm7Metadata()

    /**
     * Returns the raw JSON value of [mmsFallBackToSms].
     *
     * Unlike [mmsFallBackToSms], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _mmsFallBackToSms(): JsonField<Boolean> = body._mmsFallBackToSms()

    /**
     * Returns the raw JSON value of [mmsTranscoding].
     *
     * Unlike [mmsTranscoding], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _mmsTranscoding(): JsonField<Boolean> = body._mmsTranscoding()

    /**
     * Returns the raw JSON value of [mobileOnly].
     *
     * Unlike [mobileOnly], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _mobileOnly(): JsonField<Boolean> = body._mobileOnly()

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _name(): JsonField<String> = body._name()

    /**
     * Returns the raw JSON value of [numberPoolSettings].
     *
     * Unlike [numberPoolSettings], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _numberPoolSettings(): JsonField<NumberPoolSettings> = body._numberPoolSettings()

    /**
     * Returns the raw JSON value of [recordType].
     *
     * Unlike [recordType], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _recordType(): JsonField<RecordType> = body._recordType()

    /**
     * Returns the raw JSON value of [redactionEnabled].
     *
     * Unlike [redactionEnabled], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _redactionEnabled(): JsonField<Boolean> = body._redactionEnabled()

    /**
     * Returns the raw JSON value of [redactionLevel].
     *
     * Unlike [redactionLevel], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _redactionLevel(): JsonField<Long> = body._redactionLevel()

    /**
     * Returns the raw JSON value of [smartEncoding].
     *
     * Unlike [smartEncoding], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _smartEncoding(): JsonField<Boolean> = body._smartEncoding()

    /**
     * Returns the raw JSON value of [updatedAt].
     *
     * Unlike [updatedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _updatedAt(): JsonField<OffsetDateTime> = body._updatedAt()

    /**
     * Returns the raw JSON value of [urlShortenerSettings].
     *
     * Unlike [urlShortenerSettings], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _urlShortenerSettings(): JsonField<UrlShortenerSettings> = body._urlShortenerSettings()

    /**
     * Returns the raw JSON value of [v1Secret].
     *
     * Unlike [v1Secret], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _v1Secret(): JsonField<String> = body._v1Secret()

    /**
     * Returns the raw JSON value of [webhookApiVersion].
     *
     * Unlike [webhookApiVersion], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _webhookApiVersion(): JsonField<WebhookApiVersion> = body._webhookApiVersion()

    /**
     * Returns the raw JSON value of [webhookFailoverUrl].
     *
     * Unlike [webhookFailoverUrl], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _webhookFailoverUrl(): JsonField<String> = body._webhookFailoverUrl()

    /**
     * Returns the raw JSON value of [webhookUrl].
     *
     * Unlike [webhookUrl], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _webhookUrl(): JsonField<String> = body._webhookUrl()

    /**
     * Returns the raw JSON value of [whitelistedDestinations].
     *
     * Unlike [whitelistedDestinations], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    fun _whitelistedDestinations(): JsonField<List<String>> = body._whitelistedDestinations()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): com.telnyx.sdk.core.http.Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic fun none(): MessagingProfileUpdateParams = builder().build()

        /**
         * Returns a mutable builder for constructing an instance of [MessagingProfileUpdateParams].
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [MessagingProfileUpdateParams]. */
    class Builder internal constructor() {

        private var messagingProfileId: String? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: com.telnyx.sdk.core.http.Headers.Builder =
            com.telnyx.sdk.core.http.Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(messagingProfileUpdateParams: MessagingProfileUpdateParams) = apply {
            messagingProfileId = messagingProfileUpdateParams.messagingProfileId
            body = messagingProfileUpdateParams.body.toBuilder()
            additionalHeaders = messagingProfileUpdateParams.additionalHeaders.toBuilder()
            additionalQueryParams = messagingProfileUpdateParams.additionalQueryParams.toBuilder()
        }

        fun messagingProfileId(messagingProfileId: String?) = apply {
            this.messagingProfileId = messagingProfileId
        }

        /**
         * Alias for calling [Builder.messagingProfileId] with `messagingProfileId.orElse(null)`.
         */
        fun messagingProfileId(messagingProfileId: Optional<String>) =
            messagingProfileId(messagingProfileId.getOrNull())

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [id]
         * - [aiAssistantId]
         * - [alphaSender]
         * - [createdAt]
         * - [dailySpendLimit]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /** Identifies the type of resource. */
        fun id(id: String) = apply { body.id(id) }

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { body.id(id) }

        /** The ID of the AI assistant associated with this messaging profile. */
        fun aiAssistantId(aiAssistantId: String?) = apply { body.aiAssistantId(aiAssistantId) }

        /** Alias for calling [Builder.aiAssistantId] with `aiAssistantId.orElse(null)`. */
        fun aiAssistantId(aiAssistantId: Optional<String>) =
            aiAssistantId(aiAssistantId.getOrNull())

        /**
         * Sets [Builder.aiAssistantId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.aiAssistantId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun aiAssistantId(aiAssistantId: JsonField<String>) = apply {
            body.aiAssistantId(aiAssistantId)
        }

        /**
         * The alphanumeric sender ID to use when sending to destinations that require an
         * alphanumeric sender ID.
         */
        fun alphaSender(alphaSender: String?) = apply { body.alphaSender(alphaSender) }

        /** Alias for calling [Builder.alphaSender] with `alphaSender.orElse(null)`. */
        fun alphaSender(alphaSender: Optional<String>) = alphaSender(alphaSender.getOrNull())

        /**
         * Sets [Builder.alphaSender] to an arbitrary JSON value.
         *
         * You should usually call [Builder.alphaSender] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun alphaSender(alphaSender: JsonField<String>) = apply { body.alphaSender(alphaSender) }

        /** ISO 8601 formatted date indicating when the resource was created. */
        fun createdAt(createdAt: OffsetDateTime) = apply { body.createdAt(createdAt) }

        /**
         * Sets [Builder.createdAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply { body.createdAt(createdAt) }

        /**
         * The maximum amount of money (in USD) that can be spent by this profile before midnight
         * UTC.
         */
        fun dailySpendLimit(dailySpendLimit: String) = apply {
            body.dailySpendLimit(dailySpendLimit)
        }

        /**
         * Sets [Builder.dailySpendLimit] to an arbitrary JSON value.
         *
         * You should usually call [Builder.dailySpendLimit] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun dailySpendLimit(dailySpendLimit: JsonField<String>) = apply {
            body.dailySpendLimit(dailySpendLimit)
        }

        /** Whether to enforce the value configured by `daily_spend_limit`. */
        fun dailySpendLimitEnabled(dailySpendLimitEnabled: Boolean) = apply {
            body.dailySpendLimitEnabled(dailySpendLimitEnabled)
        }

        /**
         * Sets [Builder.dailySpendLimitEnabled] to an arbitrary JSON value.
         *
         * You should usually call [Builder.dailySpendLimitEnabled] with a well-typed [Boolean]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun dailySpendLimitEnabled(dailySpendLimitEnabled: JsonField<Boolean>) = apply {
            body.dailySpendLimitEnabled(dailySpendLimitEnabled)
        }

        /** Specifies whether the messaging profile is enabled or not. */
        fun enabled(enabled: Boolean) = apply { body.enabled(enabled) }

        /**
         * Sets [Builder.enabled] to an arbitrary JSON value.
         *
         * You should usually call [Builder.enabled] with a well-typed [Boolean] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun enabled(enabled: JsonField<Boolean>) = apply { body.enabled(enabled) }

        /**
         * Telnyx product features the messaging customer can enable on the messaging profile. Keys
         * map to individual feature flags; unknown keys are accepted and preserved for forward
         * compatibility with rolling deployments.
         */
        fun features(features: MessagingProfileFeatures?) = apply { body.features(features) }

        /** Alias for calling [Builder.features] with `features.orElse(null)`. */
        fun features(features: Optional<MessagingProfileFeatures>) = features(features.getOrNull())

        /**
         * Sets [Builder.features] to an arbitrary JSON value.
         *
         * You should usually call [Builder.features] with a well-typed [MessagingProfileFeatures]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun features(features: JsonField<MessagingProfileFeatures>) = apply {
            body.features(features)
        }

        /** MM7 settings for inbound messages */
        fun mm7Metadata(mm7Metadata: Mm7Metadata?) = apply { body.mm7Metadata(mm7Metadata) }

        /** Alias for calling [Builder.mm7Metadata] with `mm7Metadata.orElse(null)`. */
        fun mm7Metadata(mm7Metadata: Optional<Mm7Metadata>) = mm7Metadata(mm7Metadata.getOrNull())

        /**
         * Sets [Builder.mm7Metadata] to an arbitrary JSON value.
         *
         * You should usually call [Builder.mm7Metadata] with a well-typed [Mm7Metadata] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun mm7Metadata(mm7Metadata: JsonField<Mm7Metadata>) = apply {
            body.mm7Metadata(mm7Metadata)
        }

        /** enables SMS fallback for MMS messages. */
        fun mmsFallBackToSms(mmsFallBackToSms: Boolean) = apply {
            body.mmsFallBackToSms(mmsFallBackToSms)
        }

        /**
         * Sets [Builder.mmsFallBackToSms] to an arbitrary JSON value.
         *
         * You should usually call [Builder.mmsFallBackToSms] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun mmsFallBackToSms(mmsFallBackToSms: JsonField<Boolean>) = apply {
            body.mmsFallBackToSms(mmsFallBackToSms)
        }

        /** enables automated resizing of MMS media. */
        fun mmsTranscoding(mmsTranscoding: Boolean) = apply { body.mmsTranscoding(mmsTranscoding) }

        /**
         * Sets [Builder.mmsTranscoding] to an arbitrary JSON value.
         *
         * You should usually call [Builder.mmsTranscoding] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun mmsTranscoding(mmsTranscoding: JsonField<Boolean>) = apply {
            body.mmsTranscoding(mmsTranscoding)
        }

        /** Send messages only to mobile phone numbers. */
        fun mobileOnly(mobileOnly: Boolean) = apply { body.mobileOnly(mobileOnly) }

        /**
         * Sets [Builder.mobileOnly] to an arbitrary JSON value.
         *
         * You should usually call [Builder.mobileOnly] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun mobileOnly(mobileOnly: JsonField<Boolean>) = apply { body.mobileOnly(mobileOnly) }

        /** A user friendly name for the messaging profile. */
        fun name(name: String) = apply { body.name(name) }

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<String>) = apply { body.name(name) }

        /**
         * Number Pool allows you to send messages from a pool of numbers of different types,
         * assigning weights to each type. The pool consists of all the long code and toll free
         * numbers assigned to the messaging profile.
         *
         * To disable this feature, set the object field to `null`.
         */
        fun numberPoolSettings(numberPoolSettings: NumberPoolSettings?) = apply {
            body.numberPoolSettings(numberPoolSettings)
        }

        /**
         * Alias for calling [Builder.numberPoolSettings] with `numberPoolSettings.orElse(null)`.
         */
        fun numberPoolSettings(numberPoolSettings: Optional<NumberPoolSettings>) =
            numberPoolSettings(numberPoolSettings.getOrNull())

        /**
         * Sets [Builder.numberPoolSettings] to an arbitrary JSON value.
         *
         * You should usually call [Builder.numberPoolSettings] with a well-typed
         * [NumberPoolSettings] value instead. This method is primarily for setting the field to an
         * undocumented or not yet supported value.
         */
        fun numberPoolSettings(numberPoolSettings: JsonField<NumberPoolSettings>) = apply {
            body.numberPoolSettings(numberPoolSettings)
        }

        /** Identifies the type of the resource. */
        fun recordType(recordType: RecordType) = apply { body.recordType(recordType) }

        /**
         * Sets [Builder.recordType] to an arbitrary JSON value.
         *
         * You should usually call [Builder.recordType] with a well-typed [RecordType] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun recordType(recordType: JsonField<RecordType>) = apply { body.recordType(recordType) }

        /**
         * Enables message content redaction for allowlisted organizations. Contact support to
         * enable access. Updates to these fields are ignored for organizations not on the
         * allowlist.
         */
        fun redactionEnabled(redactionEnabled: Boolean) = apply {
            body.redactionEnabled(redactionEnabled)
        }

        /**
         * Sets [Builder.redactionEnabled] to an arbitrary JSON value.
         *
         * You should usually call [Builder.redactionEnabled] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun redactionEnabled(redactionEnabled: JsonField<Boolean>) = apply {
            body.redactionEnabled(redactionEnabled)
        }

        /**
         * Applies when redaction_enabled is true. Level 1 redacts message records and reporting,
         * but not inbound webhook payloads. Level 2 (default) also redacts message body, media, and
         * source phone number in inbound webhook payloads. Available only to allowlisted
         * organizations. Updates to these fields are ignored for organizations not on the
         * allowlist.
         */
        fun redactionLevel(redactionLevel: Long) = apply { body.redactionLevel(redactionLevel) }

        /**
         * Sets [Builder.redactionLevel] to an arbitrary JSON value.
         *
         * You should usually call [Builder.redactionLevel] with a well-typed [Long] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun redactionLevel(redactionLevel: JsonField<Long>) = apply {
            body.redactionLevel(redactionLevel)
        }

        /**
         * Enables automatic character encoding optimization for SMS messages. When enabled, the
         * system automatically selects the most efficient encoding (GSM-7 or UCS-2) based on
         * message content to maximize character limits and minimize costs.
         */
        fun smartEncoding(smartEncoding: Boolean) = apply { body.smartEncoding(smartEncoding) }

        /**
         * Sets [Builder.smartEncoding] to an arbitrary JSON value.
         *
         * You should usually call [Builder.smartEncoding] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun smartEncoding(smartEncoding: JsonField<Boolean>) = apply {
            body.smartEncoding(smartEncoding)
        }

        /** ISO 8601 formatted date indicating when the resource was updated. */
        fun updatedAt(updatedAt: OffsetDateTime) = apply { body.updatedAt(updatedAt) }

        /**
         * Sets [Builder.updatedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.updatedAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun updatedAt(updatedAt: JsonField<OffsetDateTime>) = apply { body.updatedAt(updatedAt) }

        /**
         * The URL shortener feature allows automatic replacement of URLs that were generated using
         * a public URL shortener service. Some examples include bit.do, bit.ly, goo.gl, ht.ly,
         * is.gd, ow.ly, rebrand.ly, t.co, tiny.cc, and tinyurl.com. Such URLs are replaced with
         * with links generated by Telnyx. The use of custom links can improve branding and message
         * deliverability.
         *
         * To disable this feature, set the object field to `null`.
         */
        fun urlShortenerSettings(urlShortenerSettings: UrlShortenerSettings?) = apply {
            body.urlShortenerSettings(urlShortenerSettings)
        }

        /**
         * Alias for calling [Builder.urlShortenerSettings] with
         * `urlShortenerSettings.orElse(null)`.
         */
        fun urlShortenerSettings(urlShortenerSettings: Optional<UrlShortenerSettings>) =
            urlShortenerSettings(urlShortenerSettings.getOrNull())

        /**
         * Sets [Builder.urlShortenerSettings] to an arbitrary JSON value.
         *
         * You should usually call [Builder.urlShortenerSettings] with a well-typed
         * [UrlShortenerSettings] value instead. This method is primarily for setting the field to
         * an undocumented or not yet supported value.
         */
        fun urlShortenerSettings(urlShortenerSettings: JsonField<UrlShortenerSettings>) = apply {
            body.urlShortenerSettings(urlShortenerSettings)
        }

        /** Secret used to authenticate with v1 endpoints. */
        fun v1Secret(v1Secret: String) = apply { body.v1Secret(v1Secret) }

        /**
         * Sets [Builder.v1Secret] to an arbitrary JSON value.
         *
         * You should usually call [Builder.v1Secret] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun v1Secret(v1Secret: JsonField<String>) = apply { body.v1Secret(v1Secret) }

        /**
         * Determines which webhook format will be used, Telnyx API v1, v2, or a legacy 2010-04-01
         * format.
         */
        fun webhookApiVersion(webhookApiVersion: WebhookApiVersion) = apply {
            body.webhookApiVersion(webhookApiVersion)
        }

        /**
         * Sets [Builder.webhookApiVersion] to an arbitrary JSON value.
         *
         * You should usually call [Builder.webhookApiVersion] with a well-typed [WebhookApiVersion]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun webhookApiVersion(webhookApiVersion: JsonField<WebhookApiVersion>) = apply {
            body.webhookApiVersion(webhookApiVersion)
        }

        /**
         * The failover URL where webhooks related to this messaging profile will be sent if sending
         * to the primary URL fails.
         */
        fun webhookFailoverUrl(webhookFailoverUrl: String?) = apply {
            body.webhookFailoverUrl(webhookFailoverUrl)
        }

        /**
         * Alias for calling [Builder.webhookFailoverUrl] with `webhookFailoverUrl.orElse(null)`.
         */
        fun webhookFailoverUrl(webhookFailoverUrl: Optional<String>) =
            webhookFailoverUrl(webhookFailoverUrl.getOrNull())

        /**
         * Sets [Builder.webhookFailoverUrl] to an arbitrary JSON value.
         *
         * You should usually call [Builder.webhookFailoverUrl] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun webhookFailoverUrl(webhookFailoverUrl: JsonField<String>) = apply {
            body.webhookFailoverUrl(webhookFailoverUrl)
        }

        /** The URL where webhooks related to this messaging profile will be sent. */
        fun webhookUrl(webhookUrl: String?) = apply { body.webhookUrl(webhookUrl) }

        /** Alias for calling [Builder.webhookUrl] with `webhookUrl.orElse(null)`. */
        fun webhookUrl(webhookUrl: Optional<String>) = webhookUrl(webhookUrl.getOrNull())

        /**
         * Sets [Builder.webhookUrl] to an arbitrary JSON value.
         *
         * You should usually call [Builder.webhookUrl] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun webhookUrl(webhookUrl: JsonField<String>) = apply { body.webhookUrl(webhookUrl) }

        /**
         * Destinations to which the messaging profile is allowed to send. The elements in the list
         * must be valid ISO 3166-1 alpha-2 country codes. If set to `["*"]`, all destinations will
         * be allowed.
         *
         * This field is required if the messaging profile doesn't have it defined yet.
         */
        fun whitelistedDestinations(whitelistedDestinations: List<String>) = apply {
            body.whitelistedDestinations(whitelistedDestinations)
        }

        /**
         * Sets [Builder.whitelistedDestinations] to an arbitrary JSON value.
         *
         * You should usually call [Builder.whitelistedDestinations] with a well-typed
         * `List<String>` value instead. This method is primarily for setting the field to an
         * undocumented or not yet supported value.
         */
        fun whitelistedDestinations(whitelistedDestinations: JsonField<List<String>>) = apply {
            body.whitelistedDestinations(whitelistedDestinations)
        }

        /**
         * Adds a single [String] to [whitelistedDestinations].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addWhitelistedDestination(whitelistedDestination: String) = apply {
            body.addWhitelistedDestination(whitelistedDestination)
        }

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
         * Returns an immutable instance of [MessagingProfileUpdateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): MessagingProfileUpdateParams =
            MessagingProfileUpdateParams(
                messagingProfileId,
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> messagingProfileId ?: ""
            else -> ""
        }

    override fun _headers(): com.telnyx.sdk.core.http.Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val id: JsonField<String>,
        private val aiAssistantId: JsonField<String>,
        private val alphaSender: JsonField<String>,
        private val createdAt: JsonField<OffsetDateTime>,
        private val dailySpendLimit: JsonField<String>,
        private val dailySpendLimitEnabled: JsonField<Boolean>,
        private val enabled: JsonField<Boolean>,
        private val features: JsonField<MessagingProfileFeatures>,
        private val mm7Metadata: JsonField<Mm7Metadata>,
        private val mmsFallBackToSms: JsonField<Boolean>,
        private val mmsTranscoding: JsonField<Boolean>,
        private val mobileOnly: JsonField<Boolean>,
        private val name: JsonField<String>,
        private val numberPoolSettings: JsonField<NumberPoolSettings>,
        private val recordType: JsonField<RecordType>,
        private val redactionEnabled: JsonField<Boolean>,
        private val redactionLevel: JsonField<Long>,
        private val smartEncoding: JsonField<Boolean>,
        private val updatedAt: JsonField<OffsetDateTime>,
        private val urlShortenerSettings: JsonField<UrlShortenerSettings>,
        private val v1Secret: JsonField<String>,
        private val webhookApiVersion: JsonField<WebhookApiVersion>,
        private val webhookFailoverUrl: JsonField<String>,
        private val webhookUrl: JsonField<String>,
        private val whitelistedDestinations: JsonField<List<String>>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
            @JsonProperty("ai_assistant_id")
            @ExcludeMissing
            aiAssistantId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("alpha_sender")
            @ExcludeMissing
            alphaSender: JsonField<String> = JsonMissing.of(),
            @JsonProperty("created_at")
            @ExcludeMissing
            createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("daily_spend_limit")
            @ExcludeMissing
            dailySpendLimit: JsonField<String> = JsonMissing.of(),
            @JsonProperty("daily_spend_limit_enabled")
            @ExcludeMissing
            dailySpendLimitEnabled: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("enabled") @ExcludeMissing enabled: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("features")
            @ExcludeMissing
            features: JsonField<MessagingProfileFeatures> = JsonMissing.of(),
            @JsonProperty("mm7_metadata")
            @ExcludeMissing
            mm7Metadata: JsonField<Mm7Metadata> = JsonMissing.of(),
            @JsonProperty("mms_fall_back_to_sms")
            @ExcludeMissing
            mmsFallBackToSms: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("mms_transcoding")
            @ExcludeMissing
            mmsTranscoding: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("mobile_only")
            @ExcludeMissing
            mobileOnly: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
            @JsonProperty("number_pool_settings")
            @ExcludeMissing
            numberPoolSettings: JsonField<NumberPoolSettings> = JsonMissing.of(),
            @JsonProperty("record_type")
            @ExcludeMissing
            recordType: JsonField<RecordType> = JsonMissing.of(),
            @JsonProperty("redaction_enabled")
            @ExcludeMissing
            redactionEnabled: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("redaction_level")
            @ExcludeMissing
            redactionLevel: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("smart_encoding")
            @ExcludeMissing
            smartEncoding: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("updated_at")
            @ExcludeMissing
            updatedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("url_shortener_settings")
            @ExcludeMissing
            urlShortenerSettings: JsonField<UrlShortenerSettings> = JsonMissing.of(),
            @JsonProperty("v1_secret")
            @ExcludeMissing
            v1Secret: JsonField<String> = JsonMissing.of(),
            @JsonProperty("webhook_api_version")
            @ExcludeMissing
            webhookApiVersion: JsonField<WebhookApiVersion> = JsonMissing.of(),
            @JsonProperty("webhook_failover_url")
            @ExcludeMissing
            webhookFailoverUrl: JsonField<String> = JsonMissing.of(),
            @JsonProperty("webhook_url")
            @ExcludeMissing
            webhookUrl: JsonField<String> = JsonMissing.of(),
            @JsonProperty("whitelisted_destinations")
            @ExcludeMissing
            whitelistedDestinations: JsonField<List<String>> = JsonMissing.of(),
        ) : this(
            id,
            aiAssistantId,
            alphaSender,
            createdAt,
            dailySpendLimit,
            dailySpendLimitEnabled,
            enabled,
            features,
            mm7Metadata,
            mmsFallBackToSms,
            mmsTranscoding,
            mobileOnly,
            name,
            numberPoolSettings,
            recordType,
            redactionEnabled,
            redactionLevel,
            smartEncoding,
            updatedAt,
            urlShortenerSettings,
            v1Secret,
            webhookApiVersion,
            webhookFailoverUrl,
            webhookUrl,
            whitelistedDestinations,
            mutableMapOf(),
        )

        /**
         * Identifies the type of resource.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun id(): Optional<String> = id.getOptional("id")

        /**
         * The ID of the AI assistant associated with this messaging profile.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun aiAssistantId(): Optional<String> = aiAssistantId.getOptional("ai_assistant_id")

        /**
         * The alphanumeric sender ID to use when sending to destinations that require an
         * alphanumeric sender ID.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun alphaSender(): Optional<String> = alphaSender.getOptional("alpha_sender")

        /**
         * ISO 8601 formatted date indicating when the resource was created.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun createdAt(): Optional<OffsetDateTime> = createdAt.getOptional("created_at")

        /**
         * The maximum amount of money (in USD) that can be spent by this profile before midnight
         * UTC.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun dailySpendLimit(): Optional<String> = dailySpendLimit.getOptional("daily_spend_limit")

        /**
         * Whether to enforce the value configured by `daily_spend_limit`.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun dailySpendLimitEnabled(): Optional<Boolean> =
            dailySpendLimitEnabled.getOptional("daily_spend_limit_enabled")

        /**
         * Specifies whether the messaging profile is enabled or not.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun enabled(): Optional<Boolean> = enabled.getOptional("enabled")

        /**
         * Telnyx product features the messaging customer can enable on the messaging profile. Keys
         * map to individual feature flags; unknown keys are accepted and preserved for forward
         * compatibility with rolling deployments.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun features(): Optional<MessagingProfileFeatures> = features.getOptional("features")

        /**
         * MM7 settings for inbound messages
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun mm7Metadata(): Optional<Mm7Metadata> = mm7Metadata.getOptional("mm7_metadata")

        /**
         * enables SMS fallback for MMS messages.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun mmsFallBackToSms(): Optional<Boolean> =
            mmsFallBackToSms.getOptional("mms_fall_back_to_sms")

        /**
         * enables automated resizing of MMS media.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun mmsTranscoding(): Optional<Boolean> = mmsTranscoding.getOptional("mms_transcoding")

        /**
         * Send messages only to mobile phone numbers.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun mobileOnly(): Optional<Boolean> = mobileOnly.getOptional("mobile_only")

        /**
         * A user friendly name for the messaging profile.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun name(): Optional<String> = name.getOptional("name")

        /**
         * Number Pool allows you to send messages from a pool of numbers of different types,
         * assigning weights to each type. The pool consists of all the long code and toll free
         * numbers assigned to the messaging profile.
         *
         * To disable this feature, set the object field to `null`.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun numberPoolSettings(): Optional<NumberPoolSettings> =
            numberPoolSettings.getOptional("number_pool_settings")

        /**
         * Identifies the type of the resource.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun recordType(): Optional<RecordType> = recordType.getOptional("record_type")

        /**
         * Enables message content redaction for allowlisted organizations. Contact support to
         * enable access. Updates to these fields are ignored for organizations not on the
         * allowlist.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun redactionEnabled(): Optional<Boolean> =
            redactionEnabled.getOptional("redaction_enabled")

        /**
         * Applies when redaction_enabled is true. Level 1 redacts message records and reporting,
         * but not inbound webhook payloads. Level 2 (default) also redacts message body, media, and
         * source phone number in inbound webhook payloads. Available only to allowlisted
         * organizations. Updates to these fields are ignored for organizations not on the
         * allowlist.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun redactionLevel(): Optional<Long> = redactionLevel.getOptional("redaction_level")

        /**
         * Enables automatic character encoding optimization for SMS messages. When enabled, the
         * system automatically selects the most efficient encoding (GSM-7 or UCS-2) based on
         * message content to maximize character limits and minimize costs.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun smartEncoding(): Optional<Boolean> = smartEncoding.getOptional("smart_encoding")

        /**
         * ISO 8601 formatted date indicating when the resource was updated.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun updatedAt(): Optional<OffsetDateTime> = updatedAt.getOptional("updated_at")

        /**
         * The URL shortener feature allows automatic replacement of URLs that were generated using
         * a public URL shortener service. Some examples include bit.do, bit.ly, goo.gl, ht.ly,
         * is.gd, ow.ly, rebrand.ly, t.co, tiny.cc, and tinyurl.com. Such URLs are replaced with
         * with links generated by Telnyx. The use of custom links can improve branding and message
         * deliverability.
         *
         * To disable this feature, set the object field to `null`.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun urlShortenerSettings(): Optional<UrlShortenerSettings> =
            urlShortenerSettings.getOptional("url_shortener_settings")

        /**
         * Secret used to authenticate with v1 endpoints.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun v1Secret(): Optional<String> = v1Secret.getOptional("v1_secret")

        /**
         * Determines which webhook format will be used, Telnyx API v1, v2, or a legacy 2010-04-01
         * format.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun webhookApiVersion(): Optional<WebhookApiVersion> =
            webhookApiVersion.getOptional("webhook_api_version")

        /**
         * The failover URL where webhooks related to this messaging profile will be sent if sending
         * to the primary URL fails.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun webhookFailoverUrl(): Optional<String> =
            webhookFailoverUrl.getOptional("webhook_failover_url")

        /**
         * The URL where webhooks related to this messaging profile will be sent.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun webhookUrl(): Optional<String> = webhookUrl.getOptional("webhook_url")

        /**
         * Destinations to which the messaging profile is allowed to send. The elements in the list
         * must be valid ISO 3166-1 alpha-2 country codes. If set to `["*"]`, all destinations will
         * be allowed.
         *
         * This field is required if the messaging profile doesn't have it defined yet.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun whitelistedDestinations(): Optional<List<String>> =
            whitelistedDestinations.getOptional("whitelisted_destinations")

        /**
         * Returns the raw JSON value of [id].
         *
         * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

        /**
         * Returns the raw JSON value of [aiAssistantId].
         *
         * Unlike [aiAssistantId], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("ai_assistant_id")
        @ExcludeMissing
        fun _aiAssistantId(): JsonField<String> = aiAssistantId

        /**
         * Returns the raw JSON value of [alphaSender].
         *
         * Unlike [alphaSender], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("alpha_sender")
        @ExcludeMissing
        fun _alphaSender(): JsonField<String> = alphaSender

        /**
         * Returns the raw JSON value of [createdAt].
         *
         * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("created_at")
        @ExcludeMissing
        fun _createdAt(): JsonField<OffsetDateTime> = createdAt

        /**
         * Returns the raw JSON value of [dailySpendLimit].
         *
         * Unlike [dailySpendLimit], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("daily_spend_limit")
        @ExcludeMissing
        fun _dailySpendLimit(): JsonField<String> = dailySpendLimit

        /**
         * Returns the raw JSON value of [dailySpendLimitEnabled].
         *
         * Unlike [dailySpendLimitEnabled], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("daily_spend_limit_enabled")
        @ExcludeMissing
        fun _dailySpendLimitEnabled(): JsonField<Boolean> = dailySpendLimitEnabled

        /**
         * Returns the raw JSON value of [enabled].
         *
         * Unlike [enabled], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("enabled") @ExcludeMissing fun _enabled(): JsonField<Boolean> = enabled

        /**
         * Returns the raw JSON value of [features].
         *
         * Unlike [features], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("features")
        @ExcludeMissing
        fun _features(): JsonField<MessagingProfileFeatures> = features

        /**
         * Returns the raw JSON value of [mm7Metadata].
         *
         * Unlike [mm7Metadata], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("mm7_metadata")
        @ExcludeMissing
        fun _mm7Metadata(): JsonField<Mm7Metadata> = mm7Metadata

        /**
         * Returns the raw JSON value of [mmsFallBackToSms].
         *
         * Unlike [mmsFallBackToSms], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("mms_fall_back_to_sms")
        @ExcludeMissing
        fun _mmsFallBackToSms(): JsonField<Boolean> = mmsFallBackToSms

        /**
         * Returns the raw JSON value of [mmsTranscoding].
         *
         * Unlike [mmsTranscoding], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("mms_transcoding")
        @ExcludeMissing
        fun _mmsTranscoding(): JsonField<Boolean> = mmsTranscoding

        /**
         * Returns the raw JSON value of [mobileOnly].
         *
         * Unlike [mobileOnly], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("mobile_only")
        @ExcludeMissing
        fun _mobileOnly(): JsonField<Boolean> = mobileOnly

        /**
         * Returns the raw JSON value of [name].
         *
         * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

        /**
         * Returns the raw JSON value of [numberPoolSettings].
         *
         * Unlike [numberPoolSettings], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("number_pool_settings")
        @ExcludeMissing
        fun _numberPoolSettings(): JsonField<NumberPoolSettings> = numberPoolSettings

        /**
         * Returns the raw JSON value of [recordType].
         *
         * Unlike [recordType], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("record_type")
        @ExcludeMissing
        fun _recordType(): JsonField<RecordType> = recordType

        /**
         * Returns the raw JSON value of [redactionEnabled].
         *
         * Unlike [redactionEnabled], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("redaction_enabled")
        @ExcludeMissing
        fun _redactionEnabled(): JsonField<Boolean> = redactionEnabled

        /**
         * Returns the raw JSON value of [redactionLevel].
         *
         * Unlike [redactionLevel], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("redaction_level")
        @ExcludeMissing
        fun _redactionLevel(): JsonField<Long> = redactionLevel

        /**
         * Returns the raw JSON value of [smartEncoding].
         *
         * Unlike [smartEncoding], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("smart_encoding")
        @ExcludeMissing
        fun _smartEncoding(): JsonField<Boolean> = smartEncoding

        /**
         * Returns the raw JSON value of [updatedAt].
         *
         * Unlike [updatedAt], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("updated_at")
        @ExcludeMissing
        fun _updatedAt(): JsonField<OffsetDateTime> = updatedAt

        /**
         * Returns the raw JSON value of [urlShortenerSettings].
         *
         * Unlike [urlShortenerSettings], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("url_shortener_settings")
        @ExcludeMissing
        fun _urlShortenerSettings(): JsonField<UrlShortenerSettings> = urlShortenerSettings

        /**
         * Returns the raw JSON value of [v1Secret].
         *
         * Unlike [v1Secret], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("v1_secret") @ExcludeMissing fun _v1Secret(): JsonField<String> = v1Secret

        /**
         * Returns the raw JSON value of [webhookApiVersion].
         *
         * Unlike [webhookApiVersion], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("webhook_api_version")
        @ExcludeMissing
        fun _webhookApiVersion(): JsonField<WebhookApiVersion> = webhookApiVersion

        /**
         * Returns the raw JSON value of [webhookFailoverUrl].
         *
         * Unlike [webhookFailoverUrl], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("webhook_failover_url")
        @ExcludeMissing
        fun _webhookFailoverUrl(): JsonField<String> = webhookFailoverUrl

        /**
         * Returns the raw JSON value of [webhookUrl].
         *
         * Unlike [webhookUrl], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("webhook_url")
        @ExcludeMissing
        fun _webhookUrl(): JsonField<String> = webhookUrl

        /**
         * Returns the raw JSON value of [whitelistedDestinations].
         *
         * Unlike [whitelistedDestinations], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("whitelisted_destinations")
        @ExcludeMissing
        fun _whitelistedDestinations(): JsonField<List<String>> = whitelistedDestinations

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

            /** Returns a mutable builder for constructing an instance of [Body]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var id: JsonField<String> = JsonMissing.of()
            private var aiAssistantId: JsonField<String> = JsonMissing.of()
            private var alphaSender: JsonField<String> = JsonMissing.of()
            private var createdAt: JsonField<OffsetDateTime> = JsonMissing.of()
            private var dailySpendLimit: JsonField<String> = JsonMissing.of()
            private var dailySpendLimitEnabled: JsonField<Boolean> = JsonMissing.of()
            private var enabled: JsonField<Boolean> = JsonMissing.of()
            private var features: JsonField<MessagingProfileFeatures> = JsonMissing.of()
            private var mm7Metadata: JsonField<Mm7Metadata> = JsonMissing.of()
            private var mmsFallBackToSms: JsonField<Boolean> = JsonMissing.of()
            private var mmsTranscoding: JsonField<Boolean> = JsonMissing.of()
            private var mobileOnly: JsonField<Boolean> = JsonMissing.of()
            private var name: JsonField<String> = JsonMissing.of()
            private var numberPoolSettings: JsonField<NumberPoolSettings> = JsonMissing.of()
            private var recordType: JsonField<RecordType> = JsonMissing.of()
            private var redactionEnabled: JsonField<Boolean> = JsonMissing.of()
            private var redactionLevel: JsonField<Long> = JsonMissing.of()
            private var smartEncoding: JsonField<Boolean> = JsonMissing.of()
            private var updatedAt: JsonField<OffsetDateTime> = JsonMissing.of()
            private var urlShortenerSettings: JsonField<UrlShortenerSettings> = JsonMissing.of()
            private var v1Secret: JsonField<String> = JsonMissing.of()
            private var webhookApiVersion: JsonField<WebhookApiVersion> = JsonMissing.of()
            private var webhookFailoverUrl: JsonField<String> = JsonMissing.of()
            private var webhookUrl: JsonField<String> = JsonMissing.of()
            private var whitelistedDestinations: JsonField<MutableList<String>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                id = body.id
                aiAssistantId = body.aiAssistantId
                alphaSender = body.alphaSender
                createdAt = body.createdAt
                dailySpendLimit = body.dailySpendLimit
                dailySpendLimitEnabled = body.dailySpendLimitEnabled
                enabled = body.enabled
                features = body.features
                mm7Metadata = body.mm7Metadata
                mmsFallBackToSms = body.mmsFallBackToSms
                mmsTranscoding = body.mmsTranscoding
                mobileOnly = body.mobileOnly
                name = body.name
                numberPoolSettings = body.numberPoolSettings
                recordType = body.recordType
                redactionEnabled = body.redactionEnabled
                redactionLevel = body.redactionLevel
                smartEncoding = body.smartEncoding
                updatedAt = body.updatedAt
                urlShortenerSettings = body.urlShortenerSettings
                v1Secret = body.v1Secret
                webhookApiVersion = body.webhookApiVersion
                webhookFailoverUrl = body.webhookFailoverUrl
                webhookUrl = body.webhookUrl
                whitelistedDestinations = body.whitelistedDestinations.map { it.toMutableList() }
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /** Identifies the type of resource. */
            fun id(id: String) = id(JsonField.of(id))

            /**
             * Sets [Builder.id] to an arbitrary JSON value.
             *
             * You should usually call [Builder.id] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun id(id: JsonField<String>) = apply { this.id = id }

            /** The ID of the AI assistant associated with this messaging profile. */
            fun aiAssistantId(aiAssistantId: String?) =
                aiAssistantId(JsonField.ofNullable(aiAssistantId))

            /** Alias for calling [Builder.aiAssistantId] with `aiAssistantId.orElse(null)`. */
            fun aiAssistantId(aiAssistantId: Optional<String>) =
                aiAssistantId(aiAssistantId.getOrNull())

            /**
             * Sets [Builder.aiAssistantId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.aiAssistantId] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun aiAssistantId(aiAssistantId: JsonField<String>) = apply {
                this.aiAssistantId = aiAssistantId
            }

            /**
             * The alphanumeric sender ID to use when sending to destinations that require an
             * alphanumeric sender ID.
             */
            fun alphaSender(alphaSender: String?) = alphaSender(JsonField.ofNullable(alphaSender))

            /** Alias for calling [Builder.alphaSender] with `alphaSender.orElse(null)`. */
            fun alphaSender(alphaSender: Optional<String>) = alphaSender(alphaSender.getOrNull())

            /**
             * Sets [Builder.alphaSender] to an arbitrary JSON value.
             *
             * You should usually call [Builder.alphaSender] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun alphaSender(alphaSender: JsonField<String>) = apply {
                this.alphaSender = alphaSender
            }

            /** ISO 8601 formatted date indicating when the resource was created. */
            fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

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

            /**
             * The maximum amount of money (in USD) that can be spent by this profile before
             * midnight UTC.
             */
            fun dailySpendLimit(dailySpendLimit: String) =
                dailySpendLimit(JsonField.of(dailySpendLimit))

            /**
             * Sets [Builder.dailySpendLimit] to an arbitrary JSON value.
             *
             * You should usually call [Builder.dailySpendLimit] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun dailySpendLimit(dailySpendLimit: JsonField<String>) = apply {
                this.dailySpendLimit = dailySpendLimit
            }

            /** Whether to enforce the value configured by `daily_spend_limit`. */
            fun dailySpendLimitEnabled(dailySpendLimitEnabled: Boolean) =
                dailySpendLimitEnabled(JsonField.of(dailySpendLimitEnabled))

            /**
             * Sets [Builder.dailySpendLimitEnabled] to an arbitrary JSON value.
             *
             * You should usually call [Builder.dailySpendLimitEnabled] with a well-typed [Boolean]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun dailySpendLimitEnabled(dailySpendLimitEnabled: JsonField<Boolean>) = apply {
                this.dailySpendLimitEnabled = dailySpendLimitEnabled
            }

            /** Specifies whether the messaging profile is enabled or not. */
            fun enabled(enabled: Boolean) = enabled(JsonField.of(enabled))

            /**
             * Sets [Builder.enabled] to an arbitrary JSON value.
             *
             * You should usually call [Builder.enabled] with a well-typed [Boolean] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun enabled(enabled: JsonField<Boolean>) = apply { this.enabled = enabled }

            /**
             * Telnyx product features the messaging customer can enable on the messaging profile.
             * Keys map to individual feature flags; unknown keys are accepted and preserved for
             * forward compatibility with rolling deployments.
             */
            fun features(features: MessagingProfileFeatures?) =
                features(JsonField.ofNullable(features))

            /** Alias for calling [Builder.features] with `features.orElse(null)`. */
            fun features(features: Optional<MessagingProfileFeatures>) =
                features(features.getOrNull())

            /**
             * Sets [Builder.features] to an arbitrary JSON value.
             *
             * You should usually call [Builder.features] with a well-typed
             * [MessagingProfileFeatures] value instead. This method is primarily for setting the
             * field to an undocumented or not yet supported value.
             */
            fun features(features: JsonField<MessagingProfileFeatures>) = apply {
                this.features = features
            }

            /** MM7 settings for inbound messages */
            fun mm7Metadata(mm7Metadata: Mm7Metadata?) =
                mm7Metadata(JsonField.ofNullable(mm7Metadata))

            /** Alias for calling [Builder.mm7Metadata] with `mm7Metadata.orElse(null)`. */
            fun mm7Metadata(mm7Metadata: Optional<Mm7Metadata>) =
                mm7Metadata(mm7Metadata.getOrNull())

            /**
             * Sets [Builder.mm7Metadata] to an arbitrary JSON value.
             *
             * You should usually call [Builder.mm7Metadata] with a well-typed [Mm7Metadata] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun mm7Metadata(mm7Metadata: JsonField<Mm7Metadata>) = apply {
                this.mm7Metadata = mm7Metadata
            }

            /** enables SMS fallback for MMS messages. */
            fun mmsFallBackToSms(mmsFallBackToSms: Boolean) =
                mmsFallBackToSms(JsonField.of(mmsFallBackToSms))

            /**
             * Sets [Builder.mmsFallBackToSms] to an arbitrary JSON value.
             *
             * You should usually call [Builder.mmsFallBackToSms] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun mmsFallBackToSms(mmsFallBackToSms: JsonField<Boolean>) = apply {
                this.mmsFallBackToSms = mmsFallBackToSms
            }

            /** enables automated resizing of MMS media. */
            fun mmsTranscoding(mmsTranscoding: Boolean) =
                mmsTranscoding(JsonField.of(mmsTranscoding))

            /**
             * Sets [Builder.mmsTranscoding] to an arbitrary JSON value.
             *
             * You should usually call [Builder.mmsTranscoding] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun mmsTranscoding(mmsTranscoding: JsonField<Boolean>) = apply {
                this.mmsTranscoding = mmsTranscoding
            }

            /** Send messages only to mobile phone numbers. */
            fun mobileOnly(mobileOnly: Boolean) = mobileOnly(JsonField.of(mobileOnly))

            /**
             * Sets [Builder.mobileOnly] to an arbitrary JSON value.
             *
             * You should usually call [Builder.mobileOnly] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun mobileOnly(mobileOnly: JsonField<Boolean>) = apply { this.mobileOnly = mobileOnly }

            /** A user friendly name for the messaging profile. */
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
             * Number Pool allows you to send messages from a pool of numbers of different types,
             * assigning weights to each type. The pool consists of all the long code and toll free
             * numbers assigned to the messaging profile.
             *
             * To disable this feature, set the object field to `null`.
             */
            fun numberPoolSettings(numberPoolSettings: NumberPoolSettings?) =
                numberPoolSettings(JsonField.ofNullable(numberPoolSettings))

            /**
             * Alias for calling [Builder.numberPoolSettings] with
             * `numberPoolSettings.orElse(null)`.
             */
            fun numberPoolSettings(numberPoolSettings: Optional<NumberPoolSettings>) =
                numberPoolSettings(numberPoolSettings.getOrNull())

            /**
             * Sets [Builder.numberPoolSettings] to an arbitrary JSON value.
             *
             * You should usually call [Builder.numberPoolSettings] with a well-typed
             * [NumberPoolSettings] value instead. This method is primarily for setting the field to
             * an undocumented or not yet supported value.
             */
            fun numberPoolSettings(numberPoolSettings: JsonField<NumberPoolSettings>) = apply {
                this.numberPoolSettings = numberPoolSettings
            }

            /** Identifies the type of the resource. */
            fun recordType(recordType: RecordType) = recordType(JsonField.of(recordType))

            /**
             * Sets [Builder.recordType] to an arbitrary JSON value.
             *
             * You should usually call [Builder.recordType] with a well-typed [RecordType] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun recordType(recordType: JsonField<RecordType>) = apply {
                this.recordType = recordType
            }

            /**
             * Enables message content redaction for allowlisted organizations. Contact support to
             * enable access. Updates to these fields are ignored for organizations not on the
             * allowlist.
             */
            fun redactionEnabled(redactionEnabled: Boolean) =
                redactionEnabled(JsonField.of(redactionEnabled))

            /**
             * Sets [Builder.redactionEnabled] to an arbitrary JSON value.
             *
             * You should usually call [Builder.redactionEnabled] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun redactionEnabled(redactionEnabled: JsonField<Boolean>) = apply {
                this.redactionEnabled = redactionEnabled
            }

            /**
             * Applies when redaction_enabled is true. Level 1 redacts message records and
             * reporting, but not inbound webhook payloads. Level 2 (default) also redacts message
             * body, media, and source phone number in inbound webhook payloads. Available only to
             * allowlisted organizations. Updates to these fields are ignored for organizations not
             * on the allowlist.
             */
            fun redactionLevel(redactionLevel: Long) = redactionLevel(JsonField.of(redactionLevel))

            /**
             * Sets [Builder.redactionLevel] to an arbitrary JSON value.
             *
             * You should usually call [Builder.redactionLevel] with a well-typed [Long] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun redactionLevel(redactionLevel: JsonField<Long>) = apply {
                this.redactionLevel = redactionLevel
            }

            /**
             * Enables automatic character encoding optimization for SMS messages. When enabled, the
             * system automatically selects the most efficient encoding (GSM-7 or UCS-2) based on
             * message content to maximize character limits and minimize costs.
             */
            fun smartEncoding(smartEncoding: Boolean) = smartEncoding(JsonField.of(smartEncoding))

            /**
             * Sets [Builder.smartEncoding] to an arbitrary JSON value.
             *
             * You should usually call [Builder.smartEncoding] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun smartEncoding(smartEncoding: JsonField<Boolean>) = apply {
                this.smartEncoding = smartEncoding
            }

            /** ISO 8601 formatted date indicating when the resource was updated. */
            fun updatedAt(updatedAt: OffsetDateTime) = updatedAt(JsonField.of(updatedAt))

            /**
             * Sets [Builder.updatedAt] to an arbitrary JSON value.
             *
             * You should usually call [Builder.updatedAt] with a well-typed [OffsetDateTime] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun updatedAt(updatedAt: JsonField<OffsetDateTime>) = apply {
                this.updatedAt = updatedAt
            }

            /**
             * The URL shortener feature allows automatic replacement of URLs that were generated
             * using a public URL shortener service. Some examples include bit.do, bit.ly, goo.gl,
             * ht.ly, is.gd, ow.ly, rebrand.ly, t.co, tiny.cc, and tinyurl.com. Such URLs are
             * replaced with with links generated by Telnyx. The use of custom links can improve
             * branding and message deliverability.
             *
             * To disable this feature, set the object field to `null`.
             */
            fun urlShortenerSettings(urlShortenerSettings: UrlShortenerSettings?) =
                urlShortenerSettings(JsonField.ofNullable(urlShortenerSettings))

            /**
             * Alias for calling [Builder.urlShortenerSettings] with
             * `urlShortenerSettings.orElse(null)`.
             */
            fun urlShortenerSettings(urlShortenerSettings: Optional<UrlShortenerSettings>) =
                urlShortenerSettings(urlShortenerSettings.getOrNull())

            /**
             * Sets [Builder.urlShortenerSettings] to an arbitrary JSON value.
             *
             * You should usually call [Builder.urlShortenerSettings] with a well-typed
             * [UrlShortenerSettings] value instead. This method is primarily for setting the field
             * to an undocumented or not yet supported value.
             */
            fun urlShortenerSettings(urlShortenerSettings: JsonField<UrlShortenerSettings>) =
                apply {
                    this.urlShortenerSettings = urlShortenerSettings
                }

            /** Secret used to authenticate with v1 endpoints. */
            fun v1Secret(v1Secret: String) = v1Secret(JsonField.of(v1Secret))

            /**
             * Sets [Builder.v1Secret] to an arbitrary JSON value.
             *
             * You should usually call [Builder.v1Secret] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun v1Secret(v1Secret: JsonField<String>) = apply { this.v1Secret = v1Secret }

            /**
             * Determines which webhook format will be used, Telnyx API v1, v2, or a legacy
             * 2010-04-01 format.
             */
            fun webhookApiVersion(webhookApiVersion: WebhookApiVersion) =
                webhookApiVersion(JsonField.of(webhookApiVersion))

            /**
             * Sets [Builder.webhookApiVersion] to an arbitrary JSON value.
             *
             * You should usually call [Builder.webhookApiVersion] with a well-typed
             * [WebhookApiVersion] value instead. This method is primarily for setting the field to
             * an undocumented or not yet supported value.
             */
            fun webhookApiVersion(webhookApiVersion: JsonField<WebhookApiVersion>) = apply {
                this.webhookApiVersion = webhookApiVersion
            }

            /**
             * The failover URL where webhooks related to this messaging profile will be sent if
             * sending to the primary URL fails.
             */
            fun webhookFailoverUrl(webhookFailoverUrl: String?) =
                webhookFailoverUrl(JsonField.ofNullable(webhookFailoverUrl))

            /**
             * Alias for calling [Builder.webhookFailoverUrl] with
             * `webhookFailoverUrl.orElse(null)`.
             */
            fun webhookFailoverUrl(webhookFailoverUrl: Optional<String>) =
                webhookFailoverUrl(webhookFailoverUrl.getOrNull())

            /**
             * Sets [Builder.webhookFailoverUrl] to an arbitrary JSON value.
             *
             * You should usually call [Builder.webhookFailoverUrl] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun webhookFailoverUrl(webhookFailoverUrl: JsonField<String>) = apply {
                this.webhookFailoverUrl = webhookFailoverUrl
            }

            /** The URL where webhooks related to this messaging profile will be sent. */
            fun webhookUrl(webhookUrl: String?) = webhookUrl(JsonField.ofNullable(webhookUrl))

            /** Alias for calling [Builder.webhookUrl] with `webhookUrl.orElse(null)`. */
            fun webhookUrl(webhookUrl: Optional<String>) = webhookUrl(webhookUrl.getOrNull())

            /**
             * Sets [Builder.webhookUrl] to an arbitrary JSON value.
             *
             * You should usually call [Builder.webhookUrl] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun webhookUrl(webhookUrl: JsonField<String>) = apply { this.webhookUrl = webhookUrl }

            /**
             * Destinations to which the messaging profile is allowed to send. The elements in the
             * list must be valid ISO 3166-1 alpha-2 country codes. If set to `["*"]`, all
             * destinations will be allowed.
             *
             * This field is required if the messaging profile doesn't have it defined yet.
             */
            fun whitelistedDestinations(whitelistedDestinations: List<String>) =
                whitelistedDestinations(JsonField.of(whitelistedDestinations))

            /**
             * Sets [Builder.whitelistedDestinations] to an arbitrary JSON value.
             *
             * You should usually call [Builder.whitelistedDestinations] with a well-typed
             * `List<String>` value instead. This method is primarily for setting the field to an
             * undocumented or not yet supported value.
             */
            fun whitelistedDestinations(whitelistedDestinations: JsonField<List<String>>) = apply {
                this.whitelistedDestinations = whitelistedDestinations.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [whitelistedDestinations].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addWhitelistedDestination(whitelistedDestination: String) = apply {
                whitelistedDestinations =
                    (whitelistedDestinations ?: JsonField.of(mutableListOf())).also {
                        checkKnown("whitelistedDestinations", it).add(whitelistedDestination)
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
             * Returns an immutable instance of [Body].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Body =
                Body(
                    id,
                    aiAssistantId,
                    alphaSender,
                    createdAt,
                    dailySpendLimit,
                    dailySpendLimitEnabled,
                    enabled,
                    features,
                    mm7Metadata,
                    mmsFallBackToSms,
                    mmsTranscoding,
                    mobileOnly,
                    name,
                    numberPoolSettings,
                    recordType,
                    redactionEnabled,
                    redactionLevel,
                    smartEncoding,
                    updatedAt,
                    urlShortenerSettings,
                    v1Secret,
                    webhookApiVersion,
                    webhookFailoverUrl,
                    webhookUrl,
                    (whitelistedDestinations ?: JsonMissing.of()).map { it.toImmutable() },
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

            id()
            aiAssistantId()
            alphaSender()
            createdAt()
            dailySpendLimit()
            dailySpendLimitEnabled()
            enabled()
            features().ifPresent { it.validate() }
            mm7Metadata().ifPresent { it.validate() }
            mmsFallBackToSms()
            mmsTranscoding()
            mobileOnly()
            name()
            numberPoolSettings().ifPresent { it.validate() }
            recordType().ifPresent { it.validate() }
            redactionEnabled()
            redactionLevel()
            smartEncoding()
            updatedAt()
            urlShortenerSettings().ifPresent { it.validate() }
            v1Secret()
            webhookApiVersion().ifPresent { it.validate() }
            webhookFailoverUrl()
            webhookUrl()
            whitelistedDestinations()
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
                (if (aiAssistantId.asKnown().isPresent) 1 else 0) +
                (if (alphaSender.asKnown().isPresent) 1 else 0) +
                (if (createdAt.asKnown().isPresent) 1 else 0) +
                (if (dailySpendLimit.asKnown().isPresent) 1 else 0) +
                (if (dailySpendLimitEnabled.asKnown().isPresent) 1 else 0) +
                (if (enabled.asKnown().isPresent) 1 else 0) +
                (features.asKnown().getOrNull()?.validity() ?: 0) +
                (mm7Metadata.asKnown().getOrNull()?.validity() ?: 0) +
                (if (mmsFallBackToSms.asKnown().isPresent) 1 else 0) +
                (if (mmsTranscoding.asKnown().isPresent) 1 else 0) +
                (if (mobileOnly.asKnown().isPresent) 1 else 0) +
                (if (name.asKnown().isPresent) 1 else 0) +
                (numberPoolSettings.asKnown().getOrNull()?.validity() ?: 0) +
                (recordType.asKnown().getOrNull()?.validity() ?: 0) +
                (if (redactionEnabled.asKnown().isPresent) 1 else 0) +
                (if (redactionLevel.asKnown().isPresent) 1 else 0) +
                (if (smartEncoding.asKnown().isPresent) 1 else 0) +
                (if (updatedAt.asKnown().isPresent) 1 else 0) +
                (urlShortenerSettings.asKnown().getOrNull()?.validity() ?: 0) +
                (if (v1Secret.asKnown().isPresent) 1 else 0) +
                (webhookApiVersion.asKnown().getOrNull()?.validity() ?: 0) +
                (if (webhookFailoverUrl.asKnown().isPresent) 1 else 0) +
                (if (webhookUrl.asKnown().isPresent) 1 else 0) +
                (whitelistedDestinations.asKnown().getOrNull()?.size ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                id == other.id &&
                aiAssistantId == other.aiAssistantId &&
                alphaSender == other.alphaSender &&
                createdAt == other.createdAt &&
                dailySpendLimit == other.dailySpendLimit &&
                dailySpendLimitEnabled == other.dailySpendLimitEnabled &&
                enabled == other.enabled &&
                features == other.features &&
                mm7Metadata == other.mm7Metadata &&
                mmsFallBackToSms == other.mmsFallBackToSms &&
                mmsTranscoding == other.mmsTranscoding &&
                mobileOnly == other.mobileOnly &&
                name == other.name &&
                numberPoolSettings == other.numberPoolSettings &&
                recordType == other.recordType &&
                redactionEnabled == other.redactionEnabled &&
                redactionLevel == other.redactionLevel &&
                smartEncoding == other.smartEncoding &&
                updatedAt == other.updatedAt &&
                urlShortenerSettings == other.urlShortenerSettings &&
                v1Secret == other.v1Secret &&
                webhookApiVersion == other.webhookApiVersion &&
                webhookFailoverUrl == other.webhookFailoverUrl &&
                webhookUrl == other.webhookUrl &&
                whitelistedDestinations == other.whitelistedDestinations &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                id,
                aiAssistantId,
                alphaSender,
                createdAt,
                dailySpendLimit,
                dailySpendLimitEnabled,
                enabled,
                features,
                mm7Metadata,
                mmsFallBackToSms,
                mmsTranscoding,
                mobileOnly,
                name,
                numberPoolSettings,
                recordType,
                redactionEnabled,
                redactionLevel,
                smartEncoding,
                updatedAt,
                urlShortenerSettings,
                v1Secret,
                webhookApiVersion,
                webhookFailoverUrl,
                webhookUrl,
                whitelistedDestinations,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{id=$id, aiAssistantId=$aiAssistantId, alphaSender=$alphaSender, createdAt=$createdAt, dailySpendLimit=$dailySpendLimit, dailySpendLimitEnabled=$dailySpendLimitEnabled, enabled=$enabled, features=$features, mm7Metadata=$mm7Metadata, mmsFallBackToSms=$mmsFallBackToSms, mmsTranscoding=$mmsTranscoding, mobileOnly=$mobileOnly, name=$name, numberPoolSettings=$numberPoolSettings, recordType=$recordType, redactionEnabled=$redactionEnabled, redactionLevel=$redactionLevel, smartEncoding=$smartEncoding, updatedAt=$updatedAt, urlShortenerSettings=$urlShortenerSettings, v1Secret=$v1Secret, webhookApiVersion=$webhookApiVersion, webhookFailoverUrl=$webhookFailoverUrl, webhookUrl=$webhookUrl, whitelistedDestinations=$whitelistedDestinations, additionalProperties=$additionalProperties}"
    }

    /** Identifies the type of the resource. */
    class RecordType @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val MESSAGING_PROFILE = of("messaging_profile")

            @JvmStatic fun of(value: String) = RecordType(JsonField.of(value))
        }

        /** An enum containing [RecordType]'s known values. */
        enum class Known {
            MESSAGING_PROFILE
        }

        /**
         * An enum containing [RecordType]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [RecordType] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            MESSAGING_PROFILE,
            /**
             * An enum member indicating that [RecordType] was instantiated with an unknown value.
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
                MESSAGING_PROFILE -> Value.MESSAGING_PROFILE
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
                MESSAGING_PROFILE -> Known.MESSAGING_PROFILE
                else -> throw TelnyxInvalidDataException("Unknown RecordType: $value")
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
        fun validate(): RecordType = apply {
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

            return other is RecordType && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /**
     * Determines which webhook format will be used, Telnyx API v1, v2, or a legacy 2010-04-01
     * format.
     */
    class WebhookApiVersion @JsonCreator private constructor(private val value: JsonField<String>) :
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

            @JvmField val V1 = of("1")

            @JvmField val V2 = of("2")

            @JvmField val V2010_04_01 = of("2010-04-01")

            @JvmStatic fun of(value: String) = WebhookApiVersion(JsonField.of(value))
        }

        /** An enum containing [WebhookApiVersion]'s known values. */
        enum class Known {
            V1,
            V2,
            V2010_04_01,
        }

        /**
         * An enum containing [WebhookApiVersion]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [WebhookApiVersion] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            V1,
            V2,
            V2010_04_01,
            /**
             * An enum member indicating that [WebhookApiVersion] was instantiated with an unknown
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
                V1 -> Value.V1
                V2 -> Value.V2
                V2010_04_01 -> Value.V2010_04_01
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
                V1 -> Known.V1
                V2 -> Known.V2
                V2010_04_01 -> Known.V2010_04_01
                else -> throw TelnyxInvalidDataException("Unknown WebhookApiVersion: $value")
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
        fun validate(): WebhookApiVersion = apply {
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

            return other is WebhookApiVersion && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is MessagingProfileUpdateParams &&
            messagingProfileId == other.messagingProfileId &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(messagingProfileId, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "MessagingProfileUpdateParams{messagingProfileId=$messagingProfileId, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
