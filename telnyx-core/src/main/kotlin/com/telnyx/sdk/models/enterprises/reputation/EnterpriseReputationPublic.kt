// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.enterprises.reputation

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
import com.telnyx.sdk.core.toImmutable
import com.telnyx.sdk.errors.TelnyxInvalidDataException
import com.telnyx.sdk.models.enterprises.reputation.externalverification.ExternalVerificationStatus
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class EnterpriseReputationPublic
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val checkFrequency: JsonField<ReputationCheckFrequency>,
    private val createdAt: JsonField<OffsetDateTime>,
    private val enterpriseId: JsonField<String>,
    private val externalVerificationStatus: JsonField<ExternalVerificationStatus>,
    private val loaDocumentId: JsonField<String>,
    private val loaResignRequired: JsonField<Boolean>,
    private val loaStatus: JsonField<LoaStatus>,
    private val loaTemplateVersion: JsonField<String>,
    private val rejectionReasons: JsonField<List<String>>,
    private val status: JsonField<Status>,
    private val updatedAt: JsonField<OffsetDateTime>,
    private val webhookUrl: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("check_frequency")
        @ExcludeMissing
        checkFrequency: JsonField<ReputationCheckFrequency> = JsonMissing.of(),
        @JsonProperty("created_at")
        @ExcludeMissing
        createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("enterprise_id")
        @ExcludeMissing
        enterpriseId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("external_verification_status")
        @ExcludeMissing
        externalVerificationStatus: JsonField<ExternalVerificationStatus> = JsonMissing.of(),
        @JsonProperty("loa_document_id")
        @ExcludeMissing
        loaDocumentId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("loa_resign_required")
        @ExcludeMissing
        loaResignRequired: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("loa_status")
        @ExcludeMissing
        loaStatus: JsonField<LoaStatus> = JsonMissing.of(),
        @JsonProperty("loa_template_version")
        @ExcludeMissing
        loaTemplateVersion: JsonField<String> = JsonMissing.of(),
        @JsonProperty("rejection_reasons")
        @ExcludeMissing
        rejectionReasons: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("status") @ExcludeMissing status: JsonField<Status> = JsonMissing.of(),
        @JsonProperty("updated_at")
        @ExcludeMissing
        updatedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("webhook_url")
        @ExcludeMissing
        webhookUrl: JsonField<String> = JsonMissing.of(),
    ) : this(
        checkFrequency,
        createdAt,
        enterpriseId,
        externalVerificationStatus,
        loaDocumentId,
        loaResignRequired,
        loaStatus,
        loaTemplateVersion,
        rejectionReasons,
        status,
        updatedAt,
        webhookUrl,
        mutableMapOf(),
    )

    /**
     * How often Telnyx refreshes the stored reputation data for this enterprise's registered
     * numbers.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun checkFrequency(): Optional<ReputationCheckFrequency> =
        checkFrequency.getOptional("check_frequency")

    /**
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun createdAt(): Optional<OffsetDateTime> = createdAt.getOptional("created_at")

    /**
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun enterpriseId(): Optional<String> = enterpriseId.getOptional("enterprise_id")

    /**
     * Review state of the ownership proof that allows adding phone numbers hosted with another
     * provider.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun externalVerificationStatus(): Optional<ExternalVerificationStatus> =
        externalVerificationStatus.getOptional("external_verification_status")

    /**
     * Id of the signed LOA document.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun loaDocumentId(): Optional<String> = loaDocumentId.getOptional("loa_document_id")

    /**
     * `true` when the enterprise must sign the current LOA form before its phone numbers hosted
     * with another provider can be verified: the LOA on file predates the appointment of Telnyx as
     * RND Caller Agent. Get the current form with `GET .../reputation/loa`, then replace the LOA
     * with `PATCH .../reputation/loa`, which is allowed in this case even after approval. Returns
     * to `false` as soon as the new document is recorded. `false` otherwise.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun loaResignRequired(): Optional<Boolean> =
        loaResignRequired.getOptional("loa_resign_required")

    /**
     * Customer-facing Letter-of-Authorization verification state. `approved` is required (alongside
     * reputation status) before phone numbers can be added.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun loaStatus(): Optional<LoaStatus> = loaStatus.getOptional("loa_status")

    /**
     * Name of the Telnyx LOA form the LOA on file was generated from. `null` when unknown, for
     * example a letter that was not generated by Telnyx.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun loaTemplateVersion(): Optional<String> =
        loaTemplateVersion.getOptional("loa_template_version")

    /**
     * Populated when `status` is `rejected`.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun rejectionReasons(): Optional<List<String>> =
        rejectionReasons.getOptional("rejection_reasons")

    /**
     * Lifecycle status of the enterprise's Phone Number Reputation activation.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun status(): Optional<Status> = status.getOptional("status")

    /**
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun updatedAt(): Optional<OffsetDateTime> = updatedAt.getOptional("updated_at")

    /**
     * HTTPS URL that receives number-ownership webhook events for this enterprise.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun webhookUrl(): Optional<String> = webhookUrl.getOptional("webhook_url")

    /**
     * Returns the raw JSON value of [checkFrequency].
     *
     * Unlike [checkFrequency], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("check_frequency")
    @ExcludeMissing
    fun _checkFrequency(): JsonField<ReputationCheckFrequency> = checkFrequency

    /**
     * Returns the raw JSON value of [createdAt].
     *
     * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("created_at")
    @ExcludeMissing
    fun _createdAt(): JsonField<OffsetDateTime> = createdAt

    /**
     * Returns the raw JSON value of [enterpriseId].
     *
     * Unlike [enterpriseId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("enterprise_id")
    @ExcludeMissing
    fun _enterpriseId(): JsonField<String> = enterpriseId

    /**
     * Returns the raw JSON value of [externalVerificationStatus].
     *
     * Unlike [externalVerificationStatus], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("external_verification_status")
    @ExcludeMissing
    fun _externalVerificationStatus(): JsonField<ExternalVerificationStatus> =
        externalVerificationStatus

    /**
     * Returns the raw JSON value of [loaDocumentId].
     *
     * Unlike [loaDocumentId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("loa_document_id")
    @ExcludeMissing
    fun _loaDocumentId(): JsonField<String> = loaDocumentId

    /**
     * Returns the raw JSON value of [loaResignRequired].
     *
     * Unlike [loaResignRequired], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("loa_resign_required")
    @ExcludeMissing
    fun _loaResignRequired(): JsonField<Boolean> = loaResignRequired

    /**
     * Returns the raw JSON value of [loaStatus].
     *
     * Unlike [loaStatus], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("loa_status") @ExcludeMissing fun _loaStatus(): JsonField<LoaStatus> = loaStatus

    /**
     * Returns the raw JSON value of [loaTemplateVersion].
     *
     * Unlike [loaTemplateVersion], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("loa_template_version")
    @ExcludeMissing
    fun _loaTemplateVersion(): JsonField<String> = loaTemplateVersion

    /**
     * Returns the raw JSON value of [rejectionReasons].
     *
     * Unlike [rejectionReasons], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("rejection_reasons")
    @ExcludeMissing
    fun _rejectionReasons(): JsonField<List<String>> = rejectionReasons

    /**
     * Returns the raw JSON value of [status].
     *
     * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("status") @ExcludeMissing fun _status(): JsonField<Status> = status

    /**
     * Returns the raw JSON value of [updatedAt].
     *
     * Unlike [updatedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("updated_at")
    @ExcludeMissing
    fun _updatedAt(): JsonField<OffsetDateTime> = updatedAt

    /**
     * Returns the raw JSON value of [webhookUrl].
     *
     * Unlike [webhookUrl], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("webhook_url") @ExcludeMissing fun _webhookUrl(): JsonField<String> = webhookUrl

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
         * Returns a mutable builder for constructing an instance of [EnterpriseReputationPublic].
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [EnterpriseReputationPublic]. */
    class Builder internal constructor() {

        private var checkFrequency: JsonField<ReputationCheckFrequency> = JsonMissing.of()
        private var createdAt: JsonField<OffsetDateTime> = JsonMissing.of()
        private var enterpriseId: JsonField<String> = JsonMissing.of()
        private var externalVerificationStatus: JsonField<ExternalVerificationStatus> =
            JsonMissing.of()
        private var loaDocumentId: JsonField<String> = JsonMissing.of()
        private var loaResignRequired: JsonField<Boolean> = JsonMissing.of()
        private var loaStatus: JsonField<LoaStatus> = JsonMissing.of()
        private var loaTemplateVersion: JsonField<String> = JsonMissing.of()
        private var rejectionReasons: JsonField<MutableList<String>>? = null
        private var status: JsonField<Status> = JsonMissing.of()
        private var updatedAt: JsonField<OffsetDateTime> = JsonMissing.of()
        private var webhookUrl: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(enterpriseReputationPublic: EnterpriseReputationPublic) = apply {
            checkFrequency = enterpriseReputationPublic.checkFrequency
            createdAt = enterpriseReputationPublic.createdAt
            enterpriseId = enterpriseReputationPublic.enterpriseId
            externalVerificationStatus = enterpriseReputationPublic.externalVerificationStatus
            loaDocumentId = enterpriseReputationPublic.loaDocumentId
            loaResignRequired = enterpriseReputationPublic.loaResignRequired
            loaStatus = enterpriseReputationPublic.loaStatus
            loaTemplateVersion = enterpriseReputationPublic.loaTemplateVersion
            rejectionReasons =
                enterpriseReputationPublic.rejectionReasons.map { it.toMutableList() }
            status = enterpriseReputationPublic.status
            updatedAt = enterpriseReputationPublic.updatedAt
            webhookUrl = enterpriseReputationPublic.webhookUrl
            additionalProperties = enterpriseReputationPublic.additionalProperties.toMutableMap()
        }

        /**
         * How often Telnyx refreshes the stored reputation data for this enterprise's registered
         * numbers.
         */
        fun checkFrequency(checkFrequency: ReputationCheckFrequency) =
            checkFrequency(JsonField.of(checkFrequency))

        /**
         * Sets [Builder.checkFrequency] to an arbitrary JSON value.
         *
         * You should usually call [Builder.checkFrequency] with a well-typed
         * [ReputationCheckFrequency] value instead. This method is primarily for setting the field
         * to an undocumented or not yet supported value.
         */
        fun checkFrequency(checkFrequency: JsonField<ReputationCheckFrequency>) = apply {
            this.checkFrequency = checkFrequency
        }

        fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

        /**
         * Sets [Builder.createdAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply { this.createdAt = createdAt }

        fun enterpriseId(enterpriseId: String) = enterpriseId(JsonField.of(enterpriseId))

        /**
         * Sets [Builder.enterpriseId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.enterpriseId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun enterpriseId(enterpriseId: JsonField<String>) = apply {
            this.enterpriseId = enterpriseId
        }

        /**
         * Review state of the ownership proof that allows adding phone numbers hosted with another
         * provider.
         */
        fun externalVerificationStatus(externalVerificationStatus: ExternalVerificationStatus?) =
            externalVerificationStatus(JsonField.ofNullable(externalVerificationStatus))

        /**
         * Alias for calling [Builder.externalVerificationStatus] with
         * `externalVerificationStatus.orElse(null)`.
         */
        fun externalVerificationStatus(
            externalVerificationStatus: Optional<ExternalVerificationStatus>
        ) = externalVerificationStatus(externalVerificationStatus.getOrNull())

        /**
         * Sets [Builder.externalVerificationStatus] to an arbitrary JSON value.
         *
         * You should usually call [Builder.externalVerificationStatus] with a well-typed
         * [ExternalVerificationStatus] value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
         */
        fun externalVerificationStatus(
            externalVerificationStatus: JsonField<ExternalVerificationStatus>
        ) = apply { this.externalVerificationStatus = externalVerificationStatus }

        /** Id of the signed LOA document. */
        fun loaDocumentId(loaDocumentId: String?) =
            loaDocumentId(JsonField.ofNullable(loaDocumentId))

        /** Alias for calling [Builder.loaDocumentId] with `loaDocumentId.orElse(null)`. */
        fun loaDocumentId(loaDocumentId: Optional<String>) =
            loaDocumentId(loaDocumentId.getOrNull())

        /**
         * Sets [Builder.loaDocumentId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.loaDocumentId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun loaDocumentId(loaDocumentId: JsonField<String>) = apply {
            this.loaDocumentId = loaDocumentId
        }

        /**
         * `true` when the enterprise must sign the current LOA form before its phone numbers hosted
         * with another provider can be verified: the LOA on file predates the appointment of Telnyx
         * as RND Caller Agent. Get the current form with `GET .../reputation/loa`, then replace the
         * LOA with `PATCH .../reputation/loa`, which is allowed in this case even after approval.
         * Returns to `false` as soon as the new document is recorded. `false` otherwise.
         */
        fun loaResignRequired(loaResignRequired: Boolean) =
            loaResignRequired(JsonField.of(loaResignRequired))

        /**
         * Sets [Builder.loaResignRequired] to an arbitrary JSON value.
         *
         * You should usually call [Builder.loaResignRequired] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun loaResignRequired(loaResignRequired: JsonField<Boolean>) = apply {
            this.loaResignRequired = loaResignRequired
        }

        /**
         * Customer-facing Letter-of-Authorization verification state. `approved` is required
         * (alongside reputation status) before phone numbers can be added.
         */
        fun loaStatus(loaStatus: LoaStatus) = loaStatus(JsonField.of(loaStatus))

        /**
         * Sets [Builder.loaStatus] to an arbitrary JSON value.
         *
         * You should usually call [Builder.loaStatus] with a well-typed [LoaStatus] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun loaStatus(loaStatus: JsonField<LoaStatus>) = apply { this.loaStatus = loaStatus }

        /**
         * Name of the Telnyx LOA form the LOA on file was generated from. `null` when unknown, for
         * example a letter that was not generated by Telnyx.
         */
        fun loaTemplateVersion(loaTemplateVersion: String?) =
            loaTemplateVersion(JsonField.ofNullable(loaTemplateVersion))

        /**
         * Alias for calling [Builder.loaTemplateVersion] with `loaTemplateVersion.orElse(null)`.
         */
        fun loaTemplateVersion(loaTemplateVersion: Optional<String>) =
            loaTemplateVersion(loaTemplateVersion.getOrNull())

        /**
         * Sets [Builder.loaTemplateVersion] to an arbitrary JSON value.
         *
         * You should usually call [Builder.loaTemplateVersion] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun loaTemplateVersion(loaTemplateVersion: JsonField<String>) = apply {
            this.loaTemplateVersion = loaTemplateVersion
        }

        /** Populated when `status` is `rejected`. */
        fun rejectionReasons(rejectionReasons: List<String>?) =
            rejectionReasons(JsonField.ofNullable(rejectionReasons))

        /** Alias for calling [Builder.rejectionReasons] with `rejectionReasons.orElse(null)`. */
        fun rejectionReasons(rejectionReasons: Optional<List<String>>) =
            rejectionReasons(rejectionReasons.getOrNull())

        /**
         * Sets [Builder.rejectionReasons] to an arbitrary JSON value.
         *
         * You should usually call [Builder.rejectionReasons] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun rejectionReasons(rejectionReasons: JsonField<List<String>>) = apply {
            this.rejectionReasons = rejectionReasons.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [rejectionReasons].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addRejectionReason(rejectionReason: String) = apply {
            rejectionReasons =
                (rejectionReasons ?: JsonField.of(mutableListOf())).also {
                    checkKnown("rejectionReasons", it).add(rejectionReason)
                }
        }

        /** Lifecycle status of the enterprise's Phone Number Reputation activation. */
        fun status(status: Status) = status(JsonField.of(status))

        /**
         * Sets [Builder.status] to an arbitrary JSON value.
         *
         * You should usually call [Builder.status] with a well-typed [Status] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun status(status: JsonField<Status>) = apply { this.status = status }

        fun updatedAt(updatedAt: OffsetDateTime) = updatedAt(JsonField.of(updatedAt))

        /**
         * Sets [Builder.updatedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.updatedAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun updatedAt(updatedAt: JsonField<OffsetDateTime>) = apply { this.updatedAt = updatedAt }

        /** HTTPS URL that receives number-ownership webhook events for this enterprise. */
        fun webhookUrl(webhookUrl: String?) = webhookUrl(JsonField.ofNullable(webhookUrl))

        /** Alias for calling [Builder.webhookUrl] with `webhookUrl.orElse(null)`. */
        fun webhookUrl(webhookUrl: Optional<String>) = webhookUrl(webhookUrl.getOrNull())

        /**
         * Sets [Builder.webhookUrl] to an arbitrary JSON value.
         *
         * You should usually call [Builder.webhookUrl] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun webhookUrl(webhookUrl: JsonField<String>) = apply { this.webhookUrl = webhookUrl }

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
         * Returns an immutable instance of [EnterpriseReputationPublic].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): EnterpriseReputationPublic =
            EnterpriseReputationPublic(
                checkFrequency,
                createdAt,
                enterpriseId,
                externalVerificationStatus,
                loaDocumentId,
                loaResignRequired,
                loaStatus,
                loaTemplateVersion,
                (rejectionReasons ?: JsonMissing.of()).map { it.toImmutable() },
                status,
                updatedAt,
                webhookUrl,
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
    fun validate(): EnterpriseReputationPublic = apply {
        if (validated) {
            return@apply
        }

        checkFrequency().ifPresent { it.validate() }
        createdAt()
        enterpriseId()
        externalVerificationStatus().ifPresent { it.validate() }
        loaDocumentId()
        loaResignRequired()
        loaStatus().ifPresent { it.validate() }
        loaTemplateVersion()
        rejectionReasons()
        status().ifPresent { it.validate() }
        updatedAt()
        webhookUrl()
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
        (checkFrequency.asKnown().getOrNull()?.validity() ?: 0) +
            (if (createdAt.asKnown().isPresent) 1 else 0) +
            (if (enterpriseId.asKnown().isPresent) 1 else 0) +
            (externalVerificationStatus.asKnown().getOrNull()?.validity() ?: 0) +
            (if (loaDocumentId.asKnown().isPresent) 1 else 0) +
            (if (loaResignRequired.asKnown().isPresent) 1 else 0) +
            (loaStatus.asKnown().getOrNull()?.validity() ?: 0) +
            (if (loaTemplateVersion.asKnown().isPresent) 1 else 0) +
            (rejectionReasons.asKnown().getOrNull()?.size ?: 0) +
            (status.asKnown().getOrNull()?.validity() ?: 0) +
            (if (updatedAt.asKnown().isPresent) 1 else 0) +
            (if (webhookUrl.asKnown().isPresent) 1 else 0)

    /**
     * Customer-facing Letter-of-Authorization verification state. `approved` is required (alongside
     * reputation status) before phone numbers can be added.
     */
    class LoaStatus @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmStatic fun of(value: String) = LoaStatus(JsonField.of(value))
        }

        /** An enum containing [LoaStatus]'s known values. */
        enum class Known {
            PENDING,
            APPROVED,
            REJECTED,
        }

        /**
         * An enum containing [LoaStatus]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [LoaStatus] can contain an unknown value in a couple of cases:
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
             * An enum member indicating that [LoaStatus] was instantiated with an unknown value.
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
                else -> throw TelnyxInvalidDataException("Unknown LoaStatus: $value")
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
        fun validate(): LoaStatus = apply {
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

            return other is LoaStatus && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /** Lifecycle status of the enterprise's Phone Number Reputation activation. */
    class Status @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val DELETED = of("deleted")

            @JvmField val REJECTED = of("rejected")

            @JvmStatic fun of(value: String) = Status(JsonField.of(value))
        }

        /** An enum containing [Status]'s known values. */
        enum class Known {
            PENDING,
            APPROVED,
            DELETED,
            REJECTED,
        }

        /**
         * An enum containing [Status]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Status] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            PENDING,
            APPROVED,
            DELETED,
            REJECTED,
            /** An enum member indicating that [Status] was instantiated with an unknown value. */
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
                DELETED -> Value.DELETED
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
                DELETED -> Known.DELETED
                REJECTED -> Known.REJECTED
                else -> throw TelnyxInvalidDataException("Unknown Status: $value")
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
        fun validate(): Status = apply {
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

            return other is Status && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is EnterpriseReputationPublic &&
            checkFrequency == other.checkFrequency &&
            createdAt == other.createdAt &&
            enterpriseId == other.enterpriseId &&
            externalVerificationStatus == other.externalVerificationStatus &&
            loaDocumentId == other.loaDocumentId &&
            loaResignRequired == other.loaResignRequired &&
            loaStatus == other.loaStatus &&
            loaTemplateVersion == other.loaTemplateVersion &&
            rejectionReasons == other.rejectionReasons &&
            status == other.status &&
            updatedAt == other.updatedAt &&
            webhookUrl == other.webhookUrl &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            checkFrequency,
            createdAt,
            enterpriseId,
            externalVerificationStatus,
            loaDocumentId,
            loaResignRequired,
            loaStatus,
            loaTemplateVersion,
            rejectionReasons,
            status,
            updatedAt,
            webhookUrl,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "EnterpriseReputationPublic{checkFrequency=$checkFrequency, createdAt=$createdAt, enterpriseId=$enterpriseId, externalVerificationStatus=$externalVerificationStatus, loaDocumentId=$loaDocumentId, loaResignRequired=$loaResignRequired, loaStatus=$loaStatus, loaTemplateVersion=$loaTemplateVersion, rejectionReasons=$rejectionReasons, status=$status, updatedAt=$updatedAt, webhookUrl=$webhookUrl, additionalProperties=$additionalProperties}"
}
