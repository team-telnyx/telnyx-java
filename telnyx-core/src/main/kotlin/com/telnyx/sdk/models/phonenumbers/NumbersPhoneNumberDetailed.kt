// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.phonenumbers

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

class NumbersPhoneNumberDetailed
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val countryIsoAlpha2: JsonField<String>,
    private val createdAt: JsonField<OffsetDateTime>,
    private val deletionLockEnabled: JsonField<Boolean>,
    private val externalPin: JsonField<String>,
    private val phoneNumber: JsonField<String>,
    private val phoneNumberType: JsonField<PhoneNumberType>,
    private val purchasedAt: JsonField<String>,
    private val recordType: JsonField<String>,
    private val status: JsonField<Status>,
    private val tags: JsonField<List<String>>,
    private val activatedAt: JsonField<OffsetDateTime>,
    private val billingGroupId: JsonField<String>,
    private val callForwardingEnabled: JsonField<Boolean>,
    private val callRecordingEnabled: JsonField<Boolean>,
    private val callerIdNameEnabled: JsonField<Boolean>,
    private val cnamListingEnabled: JsonField<Boolean>,
    private val connectionId: JsonField<String>,
    private val connectionName: JsonField<String>,
    private val customerReference: JsonField<String>,
    private val emergencyAddressId: JsonField<String>,
    private val emergencyEnabled: JsonField<Boolean>,
    private val emergencyStatus: JsonField<EmergencyStatus>,
    private val hdVoiceEnabled: JsonField<Boolean>,
    private val inboundCallScreening: JsonField<InboundCallScreening>,
    private val messagingCampaignId: JsonField<String>,
    private val messagingProfileId: JsonField<String>,
    private val messagingProfileName: JsonField<String>,
    private val pidfloMimeEnabled: JsonField<Boolean>,
    private val sourceType: JsonField<SourceType>,
    private val t38FaxGatewayEnabled: JsonField<Boolean>,
    private val updatedAt: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("country_iso_alpha2")
        @ExcludeMissing
        countryIsoAlpha2: JsonField<String> = JsonMissing.of(),
        @JsonProperty("created_at")
        @ExcludeMissing
        createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("deletion_lock_enabled")
        @ExcludeMissing
        deletionLockEnabled: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("external_pin")
        @ExcludeMissing
        externalPin: JsonField<String> = JsonMissing.of(),
        @JsonProperty("phone_number")
        @ExcludeMissing
        phoneNumber: JsonField<String> = JsonMissing.of(),
        @JsonProperty("phone_number_type")
        @ExcludeMissing
        phoneNumberType: JsonField<PhoneNumberType> = JsonMissing.of(),
        @JsonProperty("purchased_at")
        @ExcludeMissing
        purchasedAt: JsonField<String> = JsonMissing.of(),
        @JsonProperty("record_type")
        @ExcludeMissing
        recordType: JsonField<String> = JsonMissing.of(),
        @JsonProperty("status") @ExcludeMissing status: JsonField<Status> = JsonMissing.of(),
        @JsonProperty("tags") @ExcludeMissing tags: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("activated_at")
        @ExcludeMissing
        activatedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("billing_group_id")
        @ExcludeMissing
        billingGroupId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("call_forwarding_enabled")
        @ExcludeMissing
        callForwardingEnabled: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("call_recording_enabled")
        @ExcludeMissing
        callRecordingEnabled: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("caller_id_name_enabled")
        @ExcludeMissing
        callerIdNameEnabled: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("cnam_listing_enabled")
        @ExcludeMissing
        cnamListingEnabled: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("connection_id")
        @ExcludeMissing
        connectionId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("connection_name")
        @ExcludeMissing
        connectionName: JsonField<String> = JsonMissing.of(),
        @JsonProperty("customer_reference")
        @ExcludeMissing
        customerReference: JsonField<String> = JsonMissing.of(),
        @JsonProperty("emergency_address_id")
        @ExcludeMissing
        emergencyAddressId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("emergency_enabled")
        @ExcludeMissing
        emergencyEnabled: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("emergency_status")
        @ExcludeMissing
        emergencyStatus: JsonField<EmergencyStatus> = JsonMissing.of(),
        @JsonProperty("hd_voice_enabled")
        @ExcludeMissing
        hdVoiceEnabled: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("inbound_call_screening")
        @ExcludeMissing
        inboundCallScreening: JsonField<InboundCallScreening> = JsonMissing.of(),
        @JsonProperty("messaging_campaign_id")
        @ExcludeMissing
        messagingCampaignId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("messaging_profile_id")
        @ExcludeMissing
        messagingProfileId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("messaging_profile_name")
        @ExcludeMissing
        messagingProfileName: JsonField<String> = JsonMissing.of(),
        @JsonProperty("pidflo_mime_enabled")
        @ExcludeMissing
        pidfloMimeEnabled: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("source_type")
        @ExcludeMissing
        sourceType: JsonField<SourceType> = JsonMissing.of(),
        @JsonProperty("t38_fax_gateway_enabled")
        @ExcludeMissing
        t38FaxGatewayEnabled: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("updated_at") @ExcludeMissing updatedAt: JsonField<String> = JsonMissing.of(),
    ) : this(
        id,
        countryIsoAlpha2,
        createdAt,
        deletionLockEnabled,
        externalPin,
        phoneNumber,
        phoneNumberType,
        purchasedAt,
        recordType,
        status,
        tags,
        activatedAt,
        billingGroupId,
        callForwardingEnabled,
        callRecordingEnabled,
        callerIdNameEnabled,
        cnamListingEnabled,
        connectionId,
        connectionName,
        customerReference,
        emergencyAddressId,
        emergencyEnabled,
        emergencyStatus,
        hdVoiceEnabled,
        inboundCallScreening,
        messagingCampaignId,
        messagingProfileId,
        messagingProfileName,
        pidfloMimeEnabled,
        sourceType,
        t38FaxGatewayEnabled,
        updatedAt,
        mutableMapOf(),
    )

    /**
     * Identifies the resource.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun id(): String = id.getRequired("id")

    /**
     * The ISO 3166-1 alpha-2 country code of the phone number.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun countryIsoAlpha2(): String = countryIsoAlpha2.getRequired("country_iso_alpha2")

    /**
     * ISO 8601 formatted date indicating when the resource was created.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun createdAt(): OffsetDateTime = createdAt.getRequired("created_at")

    /**
     * Indicates whether deletion lock is enabled for this number. When enabled, this prevents the
     * phone number from being deleted via the API or Telnyx portal.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun deletionLockEnabled(): Boolean = deletionLockEnabled.getRequired("deletion_lock_enabled")

    /**
     * If someone attempts to port your phone number away from Telnyx and your phone number has an
     * external PIN set, Telnyx will attempt to verify that you provided the correct external PIN to
     * the winning carrier. Note that not all carriers cooperate with this security mechanism.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun externalPin(): Optional<String> = externalPin.getOptional("external_pin")

    /**
     * The +E.164-formatted phone number associated with this record.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun phoneNumber(): String = phoneNumber.getRequired("phone_number")

    /**
     * The phone number's type. Note: For numbers purchased prior to July 2023 or when fetching a
     * number's details immediately after a purchase completes, the legacy values `tollfree`,
     * `shortcode` or `longcode` may be returned instead.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun phoneNumberType(): PhoneNumberType = phoneNumberType.getRequired("phone_number_type")

    /**
     * ISO 8601 formatted date indicating when the resource was purchased.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun purchasedAt(): String = purchasedAt.getRequired("purchased_at")

    /**
     * Identifies the type of the resource.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun recordType(): String = recordType.getRequired("record_type")

    /**
     * The phone number's current status.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun status(): Status = status.getRequired("status")

    /**
     * A list of user-assigned tags to help manage the phone number.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun tags(): List<String> = tags.getRequired("tags")

    /**
     * ISO 8601 formatted date indicating when the phone number was first activated (transitioned
     * from purchase-pending or port-pending to active). Will be null for numbers that have not yet
     * been activated, or for legacy numbers activated before this field was tracked.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun activatedAt(): Optional<OffsetDateTime> = activatedAt.getOptional("activated_at")

    /**
     * Identifies the billing group associated with the phone number.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun billingGroupId(): Optional<String> = billingGroupId.getOptional("billing_group_id")

    /**
     * Indicates if call forwarding will be enabled for this number if forwards_to and
     * forwarding_type are filled in. Defaults to true for backwards compatibility with APIV1 use of
     * numbers endpoints.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun callForwardingEnabled(): Optional<Boolean> =
        callForwardingEnabled.getOptional("call_forwarding_enabled")

    /**
     * Indicates whether call recording is enabled for this number.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun callRecordingEnabled(): Optional<Boolean> =
        callRecordingEnabled.getOptional("call_recording_enabled")

    /**
     * Indicates whether caller ID is enabled for this number.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun callerIdNameEnabled(): Optional<Boolean> =
        callerIdNameEnabled.getOptional("caller_id_name_enabled")

    /**
     * Indicates whether a CNAM listing is enabled for this number.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun cnamListingEnabled(): Optional<Boolean> =
        cnamListingEnabled.getOptional("cnam_listing_enabled")

    /**
     * Identifies the connection associated with the phone number.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun connectionId(): Optional<String> = connectionId.getOptional("connection_id")

    /**
     * The user-assigned name of the connection to be associated with this phone number.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun connectionName(): Optional<String> = connectionName.getOptional("connection_name")

    /**
     * A customer reference string for customer look ups.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun customerReference(): Optional<String> = customerReference.getOptional("customer_reference")

    /**
     * Identifies the emergency address associated with the phone number.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun emergencyAddressId(): Optional<String> =
        emergencyAddressId.getOptional("emergency_address_id")

    /**
     * Indicates whether emergency services are enabled for this number.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun emergencyEnabled(): Optional<Boolean> = emergencyEnabled.getOptional("emergency_enabled")

    /**
     * Indicates the status of the provisioning of emergency services for the phone number. This
     * field contains information about activity that may be ongoing for a number where it either is
     * being provisioned or deprovisioned but is not yet enabled/disabled.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun emergencyStatus(): Optional<EmergencyStatus> =
        emergencyStatus.getOptional("emergency_status")

    /**
     * Indicates whether HD voice is enabled for this number.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun hdVoiceEnabled(): Optional<Boolean> = hdVoiceEnabled.getOptional("hd_voice_enabled")

    /**
     * The inbound_call_screening setting is a phone number configuration option variable that
     * allows users to configure their settings to block or flag fraudulent calls. It can be set to
     * disabled, reject_calls, or flag_calls. This feature has an additional per-number monthly cost
     * associated with it.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun inboundCallScreening(): Optional<InboundCallScreening> =
        inboundCallScreening.getOptional("inbound_call_screening")

    /**
     * Identifies the messaging campaign associated with the phone number's messaging profile. If
     * the messaging profile details could not be retrieved, this value is the string `UNAVAILABLE`.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun messagingCampaignId(): Optional<String> =
        messagingCampaignId.getOptional("messaging_campaign_id")

    /**
     * Identifies the messaging profile associated with the phone number. If the messaging profile
     * details could not be retrieved, this value is the string `UNAVAILABLE`.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun messagingProfileId(): Optional<String> =
        messagingProfileId.getOptional("messaging_profile_id")

    /**
     * The name of the messaging profile associated with the phone number. If the messaging profile
     * details could not be retrieved, this value is the string `UNAVAILABLE`.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun messagingProfileName(): Optional<String> =
        messagingProfileName.getOptional("messaging_profile_name")

    /**
     * Whether dynamic emergency calling with PIDF-LO MIME is enabled for this phone number. If the
     * field is omitted, the response does not report this setting.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun pidfloMimeEnabled(): Optional<Boolean> =
        pidfloMimeEnabled.getOptional("pidflo_mime_enabled")

    /**
     * Indicates if the phone number was purchased or ported in. For some numbers this information
     * may not be available.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun sourceType(): Optional<SourceType> = sourceType.getOptional("source_type")

    /**
     * Indicates whether T38 Fax Gateway for inbound calls to this number.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun t38FaxGatewayEnabled(): Optional<Boolean> =
        t38FaxGatewayEnabled.getOptional("t38_fax_gateway_enabled")

    /**
     * ISO 8601 formatted date indicating when the resource was updated.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun updatedAt(): Optional<String> = updatedAt.getOptional("updated_at")

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [countryIsoAlpha2].
     *
     * Unlike [countryIsoAlpha2], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("country_iso_alpha2")
    @ExcludeMissing
    fun _countryIsoAlpha2(): JsonField<String> = countryIsoAlpha2

    /**
     * Returns the raw JSON value of [createdAt].
     *
     * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("created_at")
    @ExcludeMissing
    fun _createdAt(): JsonField<OffsetDateTime> = createdAt

    /**
     * Returns the raw JSON value of [deletionLockEnabled].
     *
     * Unlike [deletionLockEnabled], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("deletion_lock_enabled")
    @ExcludeMissing
    fun _deletionLockEnabled(): JsonField<Boolean> = deletionLockEnabled

    /**
     * Returns the raw JSON value of [externalPin].
     *
     * Unlike [externalPin], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("external_pin")
    @ExcludeMissing
    fun _externalPin(): JsonField<String> = externalPin

    /**
     * Returns the raw JSON value of [phoneNumber].
     *
     * Unlike [phoneNumber], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("phone_number")
    @ExcludeMissing
    fun _phoneNumber(): JsonField<String> = phoneNumber

    /**
     * Returns the raw JSON value of [phoneNumberType].
     *
     * Unlike [phoneNumberType], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("phone_number_type")
    @ExcludeMissing
    fun _phoneNumberType(): JsonField<PhoneNumberType> = phoneNumberType

    /**
     * Returns the raw JSON value of [purchasedAt].
     *
     * Unlike [purchasedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("purchased_at")
    @ExcludeMissing
    fun _purchasedAt(): JsonField<String> = purchasedAt

    /**
     * Returns the raw JSON value of [recordType].
     *
     * Unlike [recordType], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("record_type") @ExcludeMissing fun _recordType(): JsonField<String> = recordType

    /**
     * Returns the raw JSON value of [status].
     *
     * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("status") @ExcludeMissing fun _status(): JsonField<Status> = status

    /**
     * Returns the raw JSON value of [tags].
     *
     * Unlike [tags], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("tags") @ExcludeMissing fun _tags(): JsonField<List<String>> = tags

    /**
     * Returns the raw JSON value of [activatedAt].
     *
     * Unlike [activatedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("activated_at")
    @ExcludeMissing
    fun _activatedAt(): JsonField<OffsetDateTime> = activatedAt

    /**
     * Returns the raw JSON value of [billingGroupId].
     *
     * Unlike [billingGroupId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("billing_group_id")
    @ExcludeMissing
    fun _billingGroupId(): JsonField<String> = billingGroupId

    /**
     * Returns the raw JSON value of [callForwardingEnabled].
     *
     * Unlike [callForwardingEnabled], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("call_forwarding_enabled")
    @ExcludeMissing
    fun _callForwardingEnabled(): JsonField<Boolean> = callForwardingEnabled

    /**
     * Returns the raw JSON value of [callRecordingEnabled].
     *
     * Unlike [callRecordingEnabled], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("call_recording_enabled")
    @ExcludeMissing
    fun _callRecordingEnabled(): JsonField<Boolean> = callRecordingEnabled

    /**
     * Returns the raw JSON value of [callerIdNameEnabled].
     *
     * Unlike [callerIdNameEnabled], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("caller_id_name_enabled")
    @ExcludeMissing
    fun _callerIdNameEnabled(): JsonField<Boolean> = callerIdNameEnabled

    /**
     * Returns the raw JSON value of [cnamListingEnabled].
     *
     * Unlike [cnamListingEnabled], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("cnam_listing_enabled")
    @ExcludeMissing
    fun _cnamListingEnabled(): JsonField<Boolean> = cnamListingEnabled

    /**
     * Returns the raw JSON value of [connectionId].
     *
     * Unlike [connectionId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("connection_id")
    @ExcludeMissing
    fun _connectionId(): JsonField<String> = connectionId

    /**
     * Returns the raw JSON value of [connectionName].
     *
     * Unlike [connectionName], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("connection_name")
    @ExcludeMissing
    fun _connectionName(): JsonField<String> = connectionName

    /**
     * Returns the raw JSON value of [customerReference].
     *
     * Unlike [customerReference], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("customer_reference")
    @ExcludeMissing
    fun _customerReference(): JsonField<String> = customerReference

    /**
     * Returns the raw JSON value of [emergencyAddressId].
     *
     * Unlike [emergencyAddressId], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("emergency_address_id")
    @ExcludeMissing
    fun _emergencyAddressId(): JsonField<String> = emergencyAddressId

    /**
     * Returns the raw JSON value of [emergencyEnabled].
     *
     * Unlike [emergencyEnabled], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("emergency_enabled")
    @ExcludeMissing
    fun _emergencyEnabled(): JsonField<Boolean> = emergencyEnabled

    /**
     * Returns the raw JSON value of [emergencyStatus].
     *
     * Unlike [emergencyStatus], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("emergency_status")
    @ExcludeMissing
    fun _emergencyStatus(): JsonField<EmergencyStatus> = emergencyStatus

    /**
     * Returns the raw JSON value of [hdVoiceEnabled].
     *
     * Unlike [hdVoiceEnabled], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("hd_voice_enabled")
    @ExcludeMissing
    fun _hdVoiceEnabled(): JsonField<Boolean> = hdVoiceEnabled

    /**
     * Returns the raw JSON value of [inboundCallScreening].
     *
     * Unlike [inboundCallScreening], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("inbound_call_screening")
    @ExcludeMissing
    fun _inboundCallScreening(): JsonField<InboundCallScreening> = inboundCallScreening

    /**
     * Returns the raw JSON value of [messagingCampaignId].
     *
     * Unlike [messagingCampaignId], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("messaging_campaign_id")
    @ExcludeMissing
    fun _messagingCampaignId(): JsonField<String> = messagingCampaignId

    /**
     * Returns the raw JSON value of [messagingProfileId].
     *
     * Unlike [messagingProfileId], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("messaging_profile_id")
    @ExcludeMissing
    fun _messagingProfileId(): JsonField<String> = messagingProfileId

    /**
     * Returns the raw JSON value of [messagingProfileName].
     *
     * Unlike [messagingProfileName], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("messaging_profile_name")
    @ExcludeMissing
    fun _messagingProfileName(): JsonField<String> = messagingProfileName

    /**
     * Returns the raw JSON value of [pidfloMimeEnabled].
     *
     * Unlike [pidfloMimeEnabled], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("pidflo_mime_enabled")
    @ExcludeMissing
    fun _pidfloMimeEnabled(): JsonField<Boolean> = pidfloMimeEnabled

    /**
     * Returns the raw JSON value of [sourceType].
     *
     * Unlike [sourceType], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("source_type")
    @ExcludeMissing
    fun _sourceType(): JsonField<SourceType> = sourceType

    /**
     * Returns the raw JSON value of [t38FaxGatewayEnabled].
     *
     * Unlike [t38FaxGatewayEnabled], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("t38_fax_gateway_enabled")
    @ExcludeMissing
    fun _t38FaxGatewayEnabled(): JsonField<Boolean> = t38FaxGatewayEnabled

    /**
     * Returns the raw JSON value of [updatedAt].
     *
     * Unlike [updatedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("updated_at") @ExcludeMissing fun _updatedAt(): JsonField<String> = updatedAt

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
         * Returns a mutable builder for constructing an instance of [NumbersPhoneNumberDetailed].
         *
         * The following fields are required:
         * ```java
         * .id()
         * .countryIsoAlpha2()
         * .createdAt()
         * .deletionLockEnabled()
         * .externalPin()
         * .phoneNumber()
         * .phoneNumberType()
         * .purchasedAt()
         * .recordType()
         * .status()
         * .tags()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [NumbersPhoneNumberDetailed]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var countryIsoAlpha2: JsonField<String>? = null
        private var createdAt: JsonField<OffsetDateTime>? = null
        private var deletionLockEnabled: JsonField<Boolean>? = null
        private var externalPin: JsonField<String>? = null
        private var phoneNumber: JsonField<String>? = null
        private var phoneNumberType: JsonField<PhoneNumberType>? = null
        private var purchasedAt: JsonField<String>? = null
        private var recordType: JsonField<String>? = null
        private var status: JsonField<Status>? = null
        private var tags: JsonField<MutableList<String>>? = null
        private var activatedAt: JsonField<OffsetDateTime> = JsonMissing.of()
        private var billingGroupId: JsonField<String> = JsonMissing.of()
        private var callForwardingEnabled: JsonField<Boolean> = JsonMissing.of()
        private var callRecordingEnabled: JsonField<Boolean> = JsonMissing.of()
        private var callerIdNameEnabled: JsonField<Boolean> = JsonMissing.of()
        private var cnamListingEnabled: JsonField<Boolean> = JsonMissing.of()
        private var connectionId: JsonField<String> = JsonMissing.of()
        private var connectionName: JsonField<String> = JsonMissing.of()
        private var customerReference: JsonField<String> = JsonMissing.of()
        private var emergencyAddressId: JsonField<String> = JsonMissing.of()
        private var emergencyEnabled: JsonField<Boolean> = JsonMissing.of()
        private var emergencyStatus: JsonField<EmergencyStatus> = JsonMissing.of()
        private var hdVoiceEnabled: JsonField<Boolean> = JsonMissing.of()
        private var inboundCallScreening: JsonField<InboundCallScreening> = JsonMissing.of()
        private var messagingCampaignId: JsonField<String> = JsonMissing.of()
        private var messagingProfileId: JsonField<String> = JsonMissing.of()
        private var messagingProfileName: JsonField<String> = JsonMissing.of()
        private var pidfloMimeEnabled: JsonField<Boolean> = JsonMissing.of()
        private var sourceType: JsonField<SourceType> = JsonMissing.of()
        private var t38FaxGatewayEnabled: JsonField<Boolean> = JsonMissing.of()
        private var updatedAt: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(numbersPhoneNumberDetailed: NumbersPhoneNumberDetailed) = apply {
            id = numbersPhoneNumberDetailed.id
            countryIsoAlpha2 = numbersPhoneNumberDetailed.countryIsoAlpha2
            createdAt = numbersPhoneNumberDetailed.createdAt
            deletionLockEnabled = numbersPhoneNumberDetailed.deletionLockEnabled
            externalPin = numbersPhoneNumberDetailed.externalPin
            phoneNumber = numbersPhoneNumberDetailed.phoneNumber
            phoneNumberType = numbersPhoneNumberDetailed.phoneNumberType
            purchasedAt = numbersPhoneNumberDetailed.purchasedAt
            recordType = numbersPhoneNumberDetailed.recordType
            status = numbersPhoneNumberDetailed.status
            tags = numbersPhoneNumberDetailed.tags.map { it.toMutableList() }
            activatedAt = numbersPhoneNumberDetailed.activatedAt
            billingGroupId = numbersPhoneNumberDetailed.billingGroupId
            callForwardingEnabled = numbersPhoneNumberDetailed.callForwardingEnabled
            callRecordingEnabled = numbersPhoneNumberDetailed.callRecordingEnabled
            callerIdNameEnabled = numbersPhoneNumberDetailed.callerIdNameEnabled
            cnamListingEnabled = numbersPhoneNumberDetailed.cnamListingEnabled
            connectionId = numbersPhoneNumberDetailed.connectionId
            connectionName = numbersPhoneNumberDetailed.connectionName
            customerReference = numbersPhoneNumberDetailed.customerReference
            emergencyAddressId = numbersPhoneNumberDetailed.emergencyAddressId
            emergencyEnabled = numbersPhoneNumberDetailed.emergencyEnabled
            emergencyStatus = numbersPhoneNumberDetailed.emergencyStatus
            hdVoiceEnabled = numbersPhoneNumberDetailed.hdVoiceEnabled
            inboundCallScreening = numbersPhoneNumberDetailed.inboundCallScreening
            messagingCampaignId = numbersPhoneNumberDetailed.messagingCampaignId
            messagingProfileId = numbersPhoneNumberDetailed.messagingProfileId
            messagingProfileName = numbersPhoneNumberDetailed.messagingProfileName
            pidfloMimeEnabled = numbersPhoneNumberDetailed.pidfloMimeEnabled
            sourceType = numbersPhoneNumberDetailed.sourceType
            t38FaxGatewayEnabled = numbersPhoneNumberDetailed.t38FaxGatewayEnabled
            updatedAt = numbersPhoneNumberDetailed.updatedAt
            additionalProperties = numbersPhoneNumberDetailed.additionalProperties.toMutableMap()
        }

        /** Identifies the resource. */
        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        /** The ISO 3166-1 alpha-2 country code of the phone number. */
        fun countryIsoAlpha2(countryIsoAlpha2: String) =
            countryIsoAlpha2(JsonField.of(countryIsoAlpha2))

        /**
         * Sets [Builder.countryIsoAlpha2] to an arbitrary JSON value.
         *
         * You should usually call [Builder.countryIsoAlpha2] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun countryIsoAlpha2(countryIsoAlpha2: JsonField<String>) = apply {
            this.countryIsoAlpha2 = countryIsoAlpha2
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
        fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply { this.createdAt = createdAt }

        /**
         * Indicates whether deletion lock is enabled for this number. When enabled, this prevents
         * the phone number from being deleted via the API or Telnyx portal.
         */
        fun deletionLockEnabled(deletionLockEnabled: Boolean) =
            deletionLockEnabled(JsonField.of(deletionLockEnabled))

        /**
         * Sets [Builder.deletionLockEnabled] to an arbitrary JSON value.
         *
         * You should usually call [Builder.deletionLockEnabled] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun deletionLockEnabled(deletionLockEnabled: JsonField<Boolean>) = apply {
            this.deletionLockEnabled = deletionLockEnabled
        }

        /**
         * If someone attempts to port your phone number away from Telnyx and your phone number has
         * an external PIN set, Telnyx will attempt to verify that you provided the correct external
         * PIN to the winning carrier. Note that not all carriers cooperate with this security
         * mechanism.
         */
        fun externalPin(externalPin: String?) = externalPin(JsonField.ofNullable(externalPin))

        /** Alias for calling [Builder.externalPin] with `externalPin.orElse(null)`. */
        fun externalPin(externalPin: Optional<String>) = externalPin(externalPin.getOrNull())

        /**
         * Sets [Builder.externalPin] to an arbitrary JSON value.
         *
         * You should usually call [Builder.externalPin] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun externalPin(externalPin: JsonField<String>) = apply { this.externalPin = externalPin }

        /** The +E.164-formatted phone number associated with this record. */
        fun phoneNumber(phoneNumber: String) = phoneNumber(JsonField.of(phoneNumber))

        /**
         * Sets [Builder.phoneNumber] to an arbitrary JSON value.
         *
         * You should usually call [Builder.phoneNumber] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun phoneNumber(phoneNumber: JsonField<String>) = apply { this.phoneNumber = phoneNumber }

        /**
         * The phone number's type. Note: For numbers purchased prior to July 2023 or when fetching
         * a number's details immediately after a purchase completes, the legacy values `tollfree`,
         * `shortcode` or `longcode` may be returned instead.
         */
        fun phoneNumberType(phoneNumberType: PhoneNumberType) =
            phoneNumberType(JsonField.of(phoneNumberType))

        /**
         * Sets [Builder.phoneNumberType] to an arbitrary JSON value.
         *
         * You should usually call [Builder.phoneNumberType] with a well-typed [PhoneNumberType]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun phoneNumberType(phoneNumberType: JsonField<PhoneNumberType>) = apply {
            this.phoneNumberType = phoneNumberType
        }

        /** ISO 8601 formatted date indicating when the resource was purchased. */
        fun purchasedAt(purchasedAt: String) = purchasedAt(JsonField.of(purchasedAt))

        /**
         * Sets [Builder.purchasedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.purchasedAt] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun purchasedAt(purchasedAt: JsonField<String>) = apply { this.purchasedAt = purchasedAt }

        /** Identifies the type of the resource. */
        fun recordType(recordType: String) = recordType(JsonField.of(recordType))

        /**
         * Sets [Builder.recordType] to an arbitrary JSON value.
         *
         * You should usually call [Builder.recordType] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun recordType(recordType: JsonField<String>) = apply { this.recordType = recordType }

        /** The phone number's current status. */
        fun status(status: Status) = status(JsonField.of(status))

        /**
         * Sets [Builder.status] to an arbitrary JSON value.
         *
         * You should usually call [Builder.status] with a well-typed [Status] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun status(status: JsonField<Status>) = apply { this.status = status }

        /** A list of user-assigned tags to help manage the phone number. */
        fun tags(tags: List<String>) = tags(JsonField.of(tags))

        /**
         * Sets [Builder.tags] to an arbitrary JSON value.
         *
         * You should usually call [Builder.tags] with a well-typed `List<String>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun tags(tags: JsonField<List<String>>) = apply {
            this.tags = tags.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [tags].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addTag(tag: String) = apply {
            tags = (tags ?: JsonField.of(mutableListOf())).also { checkKnown("tags", it).add(tag) }
        }

        /**
         * ISO 8601 formatted date indicating when the phone number was first activated
         * (transitioned from purchase-pending or port-pending to active). Will be null for numbers
         * that have not yet been activated, or for legacy numbers activated before this field was
         * tracked.
         */
        fun activatedAt(activatedAt: OffsetDateTime?) =
            activatedAt(JsonField.ofNullable(activatedAt))

        /** Alias for calling [Builder.activatedAt] with `activatedAt.orElse(null)`. */
        fun activatedAt(activatedAt: Optional<OffsetDateTime>) =
            activatedAt(activatedAt.getOrNull())

        /**
         * Sets [Builder.activatedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.activatedAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun activatedAt(activatedAt: JsonField<OffsetDateTime>) = apply {
            this.activatedAt = activatedAt
        }

        /** Identifies the billing group associated with the phone number. */
        fun billingGroupId(billingGroupId: String?) =
            billingGroupId(JsonField.ofNullable(billingGroupId))

        /** Alias for calling [Builder.billingGroupId] with `billingGroupId.orElse(null)`. */
        fun billingGroupId(billingGroupId: Optional<String>) =
            billingGroupId(billingGroupId.getOrNull())

        /**
         * Sets [Builder.billingGroupId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.billingGroupId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun billingGroupId(billingGroupId: JsonField<String>) = apply {
            this.billingGroupId = billingGroupId
        }

        /**
         * Indicates if call forwarding will be enabled for this number if forwards_to and
         * forwarding_type are filled in. Defaults to true for backwards compatibility with APIV1
         * use of numbers endpoints.
         */
        fun callForwardingEnabled(callForwardingEnabled: Boolean) =
            callForwardingEnabled(JsonField.of(callForwardingEnabled))

        /**
         * Sets [Builder.callForwardingEnabled] to an arbitrary JSON value.
         *
         * You should usually call [Builder.callForwardingEnabled] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun callForwardingEnabled(callForwardingEnabled: JsonField<Boolean>) = apply {
            this.callForwardingEnabled = callForwardingEnabled
        }

        /** Indicates whether call recording is enabled for this number. */
        fun callRecordingEnabled(callRecordingEnabled: Boolean) =
            callRecordingEnabled(JsonField.of(callRecordingEnabled))

        /**
         * Sets [Builder.callRecordingEnabled] to an arbitrary JSON value.
         *
         * You should usually call [Builder.callRecordingEnabled] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun callRecordingEnabled(callRecordingEnabled: JsonField<Boolean>) = apply {
            this.callRecordingEnabled = callRecordingEnabled
        }

        /** Indicates whether caller ID is enabled for this number. */
        fun callerIdNameEnabled(callerIdNameEnabled: Boolean) =
            callerIdNameEnabled(JsonField.of(callerIdNameEnabled))

        /**
         * Sets [Builder.callerIdNameEnabled] to an arbitrary JSON value.
         *
         * You should usually call [Builder.callerIdNameEnabled] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun callerIdNameEnabled(callerIdNameEnabled: JsonField<Boolean>) = apply {
            this.callerIdNameEnabled = callerIdNameEnabled
        }

        /** Indicates whether a CNAM listing is enabled for this number. */
        fun cnamListingEnabled(cnamListingEnabled: Boolean) =
            cnamListingEnabled(JsonField.of(cnamListingEnabled))

        /**
         * Sets [Builder.cnamListingEnabled] to an arbitrary JSON value.
         *
         * You should usually call [Builder.cnamListingEnabled] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun cnamListingEnabled(cnamListingEnabled: JsonField<Boolean>) = apply {
            this.cnamListingEnabled = cnamListingEnabled
        }

        /** Identifies the connection associated with the phone number. */
        fun connectionId(connectionId: String?) = connectionId(JsonField.ofNullable(connectionId))

        /** Alias for calling [Builder.connectionId] with `connectionId.orElse(null)`. */
        fun connectionId(connectionId: Optional<String>) = connectionId(connectionId.getOrNull())

        /**
         * Sets [Builder.connectionId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.connectionId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun connectionId(connectionId: JsonField<String>) = apply {
            this.connectionId = connectionId
        }

        /** The user-assigned name of the connection to be associated with this phone number. */
        fun connectionName(connectionName: String?) =
            connectionName(JsonField.ofNullable(connectionName))

        /** Alias for calling [Builder.connectionName] with `connectionName.orElse(null)`. */
        fun connectionName(connectionName: Optional<String>) =
            connectionName(connectionName.getOrNull())

        /**
         * Sets [Builder.connectionName] to an arbitrary JSON value.
         *
         * You should usually call [Builder.connectionName] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun connectionName(connectionName: JsonField<String>) = apply {
            this.connectionName = connectionName
        }

        /** A customer reference string for customer look ups. */
        fun customerReference(customerReference: String?) =
            customerReference(JsonField.ofNullable(customerReference))

        /** Alias for calling [Builder.customerReference] with `customerReference.orElse(null)`. */
        fun customerReference(customerReference: Optional<String>) =
            customerReference(customerReference.getOrNull())

        /**
         * Sets [Builder.customerReference] to an arbitrary JSON value.
         *
         * You should usually call [Builder.customerReference] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun customerReference(customerReference: JsonField<String>) = apply {
            this.customerReference = customerReference
        }

        /** Identifies the emergency address associated with the phone number. */
        fun emergencyAddressId(emergencyAddressId: String?) =
            emergencyAddressId(JsonField.ofNullable(emergencyAddressId))

        /**
         * Alias for calling [Builder.emergencyAddressId] with `emergencyAddressId.orElse(null)`.
         */
        fun emergencyAddressId(emergencyAddressId: Optional<String>) =
            emergencyAddressId(emergencyAddressId.getOrNull())

        /**
         * Sets [Builder.emergencyAddressId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.emergencyAddressId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun emergencyAddressId(emergencyAddressId: JsonField<String>) = apply {
            this.emergencyAddressId = emergencyAddressId
        }

        /** Indicates whether emergency services are enabled for this number. */
        fun emergencyEnabled(emergencyEnabled: Boolean) =
            emergencyEnabled(JsonField.of(emergencyEnabled))

        /**
         * Sets [Builder.emergencyEnabled] to an arbitrary JSON value.
         *
         * You should usually call [Builder.emergencyEnabled] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun emergencyEnabled(emergencyEnabled: JsonField<Boolean>) = apply {
            this.emergencyEnabled = emergencyEnabled
        }

        /**
         * Indicates the status of the provisioning of emergency services for the phone number. This
         * field contains information about activity that may be ongoing for a number where it
         * either is being provisioned or deprovisioned but is not yet enabled/disabled.
         */
        fun emergencyStatus(emergencyStatus: EmergencyStatus) =
            emergencyStatus(JsonField.of(emergencyStatus))

        /**
         * Sets [Builder.emergencyStatus] to an arbitrary JSON value.
         *
         * You should usually call [Builder.emergencyStatus] with a well-typed [EmergencyStatus]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun emergencyStatus(emergencyStatus: JsonField<EmergencyStatus>) = apply {
            this.emergencyStatus = emergencyStatus
        }

        /** Indicates whether HD voice is enabled for this number. */
        fun hdVoiceEnabled(hdVoiceEnabled: Boolean) = hdVoiceEnabled(JsonField.of(hdVoiceEnabled))

        /**
         * Sets [Builder.hdVoiceEnabled] to an arbitrary JSON value.
         *
         * You should usually call [Builder.hdVoiceEnabled] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun hdVoiceEnabled(hdVoiceEnabled: JsonField<Boolean>) = apply {
            this.hdVoiceEnabled = hdVoiceEnabled
        }

        /**
         * The inbound_call_screening setting is a phone number configuration option variable that
         * allows users to configure their settings to block or flag fraudulent calls. It can be set
         * to disabled, reject_calls, or flag_calls. This feature has an additional per-number
         * monthly cost associated with it.
         */
        fun inboundCallScreening(inboundCallScreening: InboundCallScreening) =
            inboundCallScreening(JsonField.of(inboundCallScreening))

        /**
         * Sets [Builder.inboundCallScreening] to an arbitrary JSON value.
         *
         * You should usually call [Builder.inboundCallScreening] with a well-typed
         * [InboundCallScreening] value instead. This method is primarily for setting the field to
         * an undocumented or not yet supported value.
         */
        fun inboundCallScreening(inboundCallScreening: JsonField<InboundCallScreening>) = apply {
            this.inboundCallScreening = inboundCallScreening
        }

        /**
         * Identifies the messaging campaign associated with the phone number's messaging profile.
         * If the messaging profile details could not be retrieved, this value is the string
         * `UNAVAILABLE`.
         */
        fun messagingCampaignId(messagingCampaignId: String?) =
            messagingCampaignId(JsonField.ofNullable(messagingCampaignId))

        /**
         * Alias for calling [Builder.messagingCampaignId] with `messagingCampaignId.orElse(null)`.
         */
        fun messagingCampaignId(messagingCampaignId: Optional<String>) =
            messagingCampaignId(messagingCampaignId.getOrNull())

        /**
         * Sets [Builder.messagingCampaignId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.messagingCampaignId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun messagingCampaignId(messagingCampaignId: JsonField<String>) = apply {
            this.messagingCampaignId = messagingCampaignId
        }

        /**
         * Identifies the messaging profile associated with the phone number. If the messaging
         * profile details could not be retrieved, this value is the string `UNAVAILABLE`.
         */
        fun messagingProfileId(messagingProfileId: String?) =
            messagingProfileId(JsonField.ofNullable(messagingProfileId))

        /**
         * Alias for calling [Builder.messagingProfileId] with `messagingProfileId.orElse(null)`.
         */
        fun messagingProfileId(messagingProfileId: Optional<String>) =
            messagingProfileId(messagingProfileId.getOrNull())

        /**
         * Sets [Builder.messagingProfileId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.messagingProfileId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun messagingProfileId(messagingProfileId: JsonField<String>) = apply {
            this.messagingProfileId = messagingProfileId
        }

        /**
         * The name of the messaging profile associated with the phone number. If the messaging
         * profile details could not be retrieved, this value is the string `UNAVAILABLE`.
         */
        fun messagingProfileName(messagingProfileName: String?) =
            messagingProfileName(JsonField.ofNullable(messagingProfileName))

        /**
         * Alias for calling [Builder.messagingProfileName] with
         * `messagingProfileName.orElse(null)`.
         */
        fun messagingProfileName(messagingProfileName: Optional<String>) =
            messagingProfileName(messagingProfileName.getOrNull())

        /**
         * Sets [Builder.messagingProfileName] to an arbitrary JSON value.
         *
         * You should usually call [Builder.messagingProfileName] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun messagingProfileName(messagingProfileName: JsonField<String>) = apply {
            this.messagingProfileName = messagingProfileName
        }

        /**
         * Whether dynamic emergency calling with PIDF-LO MIME is enabled for this phone number. If
         * the field is omitted, the response does not report this setting.
         */
        fun pidfloMimeEnabled(pidfloMimeEnabled: Boolean) =
            pidfloMimeEnabled(JsonField.of(pidfloMimeEnabled))

        /**
         * Sets [Builder.pidfloMimeEnabled] to an arbitrary JSON value.
         *
         * You should usually call [Builder.pidfloMimeEnabled] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun pidfloMimeEnabled(pidfloMimeEnabled: JsonField<Boolean>) = apply {
            this.pidfloMimeEnabled = pidfloMimeEnabled
        }

        /**
         * Indicates if the phone number was purchased or ported in. For some numbers this
         * information may not be available.
         */
        fun sourceType(sourceType: SourceType?) = sourceType(JsonField.ofNullable(sourceType))

        /** Alias for calling [Builder.sourceType] with `sourceType.orElse(null)`. */
        fun sourceType(sourceType: Optional<SourceType>) = sourceType(sourceType.getOrNull())

        /**
         * Sets [Builder.sourceType] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sourceType] with a well-typed [SourceType] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun sourceType(sourceType: JsonField<SourceType>) = apply { this.sourceType = sourceType }

        /** Indicates whether T38 Fax Gateway for inbound calls to this number. */
        fun t38FaxGatewayEnabled(t38FaxGatewayEnabled: Boolean) =
            t38FaxGatewayEnabled(JsonField.of(t38FaxGatewayEnabled))

        /**
         * Sets [Builder.t38FaxGatewayEnabled] to an arbitrary JSON value.
         *
         * You should usually call [Builder.t38FaxGatewayEnabled] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun t38FaxGatewayEnabled(t38FaxGatewayEnabled: JsonField<Boolean>) = apply {
            this.t38FaxGatewayEnabled = t38FaxGatewayEnabled
        }

        /** ISO 8601 formatted date indicating when the resource was updated. */
        fun updatedAt(updatedAt: String) = updatedAt(JsonField.of(updatedAt))

        /**
         * Sets [Builder.updatedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.updatedAt] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun updatedAt(updatedAt: JsonField<String>) = apply { this.updatedAt = updatedAt }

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
         * Returns an immutable instance of [NumbersPhoneNumberDetailed].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .id()
         * .countryIsoAlpha2()
         * .createdAt()
         * .deletionLockEnabled()
         * .externalPin()
         * .phoneNumber()
         * .phoneNumberType()
         * .purchasedAt()
         * .recordType()
         * .status()
         * .tags()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): NumbersPhoneNumberDetailed =
            NumbersPhoneNumberDetailed(
                checkRequired("id", id),
                checkRequired("countryIsoAlpha2", countryIsoAlpha2),
                checkRequired("createdAt", createdAt),
                checkRequired("deletionLockEnabled", deletionLockEnabled),
                checkRequired("externalPin", externalPin),
                checkRequired("phoneNumber", phoneNumber),
                checkRequired("phoneNumberType", phoneNumberType),
                checkRequired("purchasedAt", purchasedAt),
                checkRequired("recordType", recordType),
                checkRequired("status", status),
                checkRequired("tags", tags).map { it.toImmutable() },
                activatedAt,
                billingGroupId,
                callForwardingEnabled,
                callRecordingEnabled,
                callerIdNameEnabled,
                cnamListingEnabled,
                connectionId,
                connectionName,
                customerReference,
                emergencyAddressId,
                emergencyEnabled,
                emergencyStatus,
                hdVoiceEnabled,
                inboundCallScreening,
                messagingCampaignId,
                messagingProfileId,
                messagingProfileName,
                pidfloMimeEnabled,
                sourceType,
                t38FaxGatewayEnabled,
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
    fun validate(): NumbersPhoneNumberDetailed = apply {
        if (validated) {
            return@apply
        }

        id()
        countryIsoAlpha2()
        createdAt()
        deletionLockEnabled()
        externalPin()
        phoneNumber()
        phoneNumberType().validate()
        purchasedAt()
        recordType()
        status().validate()
        tags()
        activatedAt()
        billingGroupId()
        callForwardingEnabled()
        callRecordingEnabled()
        callerIdNameEnabled()
        cnamListingEnabled()
        connectionId()
        connectionName()
        customerReference()
        emergencyAddressId()
        emergencyEnabled()
        emergencyStatus().ifPresent { it.validate() }
        hdVoiceEnabled()
        inboundCallScreening().ifPresent { it.validate() }
        messagingCampaignId()
        messagingProfileId()
        messagingProfileName()
        pidfloMimeEnabled()
        sourceType().ifPresent { it.validate() }
        t38FaxGatewayEnabled()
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
            (if (countryIsoAlpha2.asKnown().isPresent) 1 else 0) +
            (if (createdAt.asKnown().isPresent) 1 else 0) +
            (if (deletionLockEnabled.asKnown().isPresent) 1 else 0) +
            (if (externalPin.asKnown().isPresent) 1 else 0) +
            (if (phoneNumber.asKnown().isPresent) 1 else 0) +
            (phoneNumberType.asKnown().getOrNull()?.validity() ?: 0) +
            (if (purchasedAt.asKnown().isPresent) 1 else 0) +
            (if (recordType.asKnown().isPresent) 1 else 0) +
            (status.asKnown().getOrNull()?.validity() ?: 0) +
            (tags.asKnown().getOrNull()?.size ?: 0) +
            (if (activatedAt.asKnown().isPresent) 1 else 0) +
            (if (billingGroupId.asKnown().isPresent) 1 else 0) +
            (if (callForwardingEnabled.asKnown().isPresent) 1 else 0) +
            (if (callRecordingEnabled.asKnown().isPresent) 1 else 0) +
            (if (callerIdNameEnabled.asKnown().isPresent) 1 else 0) +
            (if (cnamListingEnabled.asKnown().isPresent) 1 else 0) +
            (if (connectionId.asKnown().isPresent) 1 else 0) +
            (if (connectionName.asKnown().isPresent) 1 else 0) +
            (if (customerReference.asKnown().isPresent) 1 else 0) +
            (if (emergencyAddressId.asKnown().isPresent) 1 else 0) +
            (if (emergencyEnabled.asKnown().isPresent) 1 else 0) +
            (emergencyStatus.asKnown().getOrNull()?.validity() ?: 0) +
            (if (hdVoiceEnabled.asKnown().isPresent) 1 else 0) +
            (inboundCallScreening.asKnown().getOrNull()?.validity() ?: 0) +
            (if (messagingCampaignId.asKnown().isPresent) 1 else 0) +
            (if (messagingProfileId.asKnown().isPresent) 1 else 0) +
            (if (messagingProfileName.asKnown().isPresent) 1 else 0) +
            (if (pidfloMimeEnabled.asKnown().isPresent) 1 else 0) +
            (sourceType.asKnown().getOrNull()?.validity() ?: 0) +
            (if (t38FaxGatewayEnabled.asKnown().isPresent) 1 else 0) +
            (if (updatedAt.asKnown().isPresent) 1 else 0)

    /**
     * The phone number's type. Note: For numbers purchased prior to July 2023 or when fetching a
     * number's details immediately after a purchase completes, the legacy values `tollfree`,
     * `shortcode` or `longcode` may be returned instead.
     */
    class PhoneNumberType @JsonCreator private constructor(private val value: JsonField<String>) :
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

            @JvmField val LOCAL = of("local")

            @JvmField val TOLL_FREE = of("toll_free")

            @JvmField val MOBILE = of("mobile")

            @JvmField val NATIONAL = of("national")

            @JvmField val SHARED_COST = of("shared_cost")

            @JvmField val LANDLINE = of("landline")

            @JvmField val TOLLFREE = of("tollfree")

            @JvmField val SHORTCODE = of("shortcode")

            @JvmField val LONGCODE = of("longcode")

            @JvmStatic fun of(value: String) = PhoneNumberType(JsonField.of(value))
        }

        /** An enum containing [PhoneNumberType]'s known values. */
        enum class Known {
            LOCAL,
            TOLL_FREE,
            MOBILE,
            NATIONAL,
            SHARED_COST,
            LANDLINE,
            TOLLFREE,
            SHORTCODE,
            LONGCODE,
        }

        /**
         * An enum containing [PhoneNumberType]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [PhoneNumberType] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            LOCAL,
            TOLL_FREE,
            MOBILE,
            NATIONAL,
            SHARED_COST,
            LANDLINE,
            TOLLFREE,
            SHORTCODE,
            LONGCODE,
            /**
             * An enum member indicating that [PhoneNumberType] was instantiated with an unknown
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
                LOCAL -> Value.LOCAL
                TOLL_FREE -> Value.TOLL_FREE
                MOBILE -> Value.MOBILE
                NATIONAL -> Value.NATIONAL
                SHARED_COST -> Value.SHARED_COST
                LANDLINE -> Value.LANDLINE
                TOLLFREE -> Value.TOLLFREE
                SHORTCODE -> Value.SHORTCODE
                LONGCODE -> Value.LONGCODE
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
                LOCAL -> Known.LOCAL
                TOLL_FREE -> Known.TOLL_FREE
                MOBILE -> Known.MOBILE
                NATIONAL -> Known.NATIONAL
                SHARED_COST -> Known.SHARED_COST
                LANDLINE -> Known.LANDLINE
                TOLLFREE -> Known.TOLLFREE
                SHORTCODE -> Known.SHORTCODE
                LONGCODE -> Known.LONGCODE
                else -> throw TelnyxInvalidDataException("Unknown PhoneNumberType: $value")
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
        fun validate(): PhoneNumberType = apply {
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

            return other is PhoneNumberType && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /** The phone number's current status. */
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

            @JvmField val PURCHASE_PENDING = of("purchase-pending")

            @JvmField val PURCHASE_FAILED = of("purchase-failed")

            @JvmField val PORT_PENDING = of("port-pending")

            @JvmField val PORT_FAILED = of("port-failed")

            @JvmField val ACTIVE = of("active")

            @JvmField val DELETED = of("deleted")

            @JvmField val EMERGENCY_ONLY = of("emergency-only")

            @JvmField val PORTED_OUT = of("ported-out")

            @JvmField val PORT_OUT_PENDING = of("port-out-pending")

            @JvmField val REQUIREMENT_INFO_PENDING = of("requirement-info-pending")

            @JvmField val REQUIREMENT_INFO_UNDER_REVIEW = of("requirement-info-under-review")

            @JvmField val REQUIREMENT_INFO_EXCEPTION = of("requirement-info-exception")

            @JvmField val PROVISION_PENDING = of("provision-pending")

            @JvmStatic fun of(value: String) = Status(JsonField.of(value))
        }

        /** An enum containing [Status]'s known values. */
        enum class Known {
            PURCHASE_PENDING,
            PURCHASE_FAILED,
            PORT_PENDING,
            PORT_FAILED,
            ACTIVE,
            DELETED,
            EMERGENCY_ONLY,
            PORTED_OUT,
            PORT_OUT_PENDING,
            REQUIREMENT_INFO_PENDING,
            REQUIREMENT_INFO_UNDER_REVIEW,
            REQUIREMENT_INFO_EXCEPTION,
            PROVISION_PENDING,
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
            PURCHASE_PENDING,
            PURCHASE_FAILED,
            PORT_PENDING,
            PORT_FAILED,
            ACTIVE,
            DELETED,
            EMERGENCY_ONLY,
            PORTED_OUT,
            PORT_OUT_PENDING,
            REQUIREMENT_INFO_PENDING,
            REQUIREMENT_INFO_UNDER_REVIEW,
            REQUIREMENT_INFO_EXCEPTION,
            PROVISION_PENDING,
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
                PURCHASE_PENDING -> Value.PURCHASE_PENDING
                PURCHASE_FAILED -> Value.PURCHASE_FAILED
                PORT_PENDING -> Value.PORT_PENDING
                PORT_FAILED -> Value.PORT_FAILED
                ACTIVE -> Value.ACTIVE
                DELETED -> Value.DELETED
                EMERGENCY_ONLY -> Value.EMERGENCY_ONLY
                PORTED_OUT -> Value.PORTED_OUT
                PORT_OUT_PENDING -> Value.PORT_OUT_PENDING
                REQUIREMENT_INFO_PENDING -> Value.REQUIREMENT_INFO_PENDING
                REQUIREMENT_INFO_UNDER_REVIEW -> Value.REQUIREMENT_INFO_UNDER_REVIEW
                REQUIREMENT_INFO_EXCEPTION -> Value.REQUIREMENT_INFO_EXCEPTION
                PROVISION_PENDING -> Value.PROVISION_PENDING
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
                PURCHASE_PENDING -> Known.PURCHASE_PENDING
                PURCHASE_FAILED -> Known.PURCHASE_FAILED
                PORT_PENDING -> Known.PORT_PENDING
                PORT_FAILED -> Known.PORT_FAILED
                ACTIVE -> Known.ACTIVE
                DELETED -> Known.DELETED
                EMERGENCY_ONLY -> Known.EMERGENCY_ONLY
                PORTED_OUT -> Known.PORTED_OUT
                PORT_OUT_PENDING -> Known.PORT_OUT_PENDING
                REQUIREMENT_INFO_PENDING -> Known.REQUIREMENT_INFO_PENDING
                REQUIREMENT_INFO_UNDER_REVIEW -> Known.REQUIREMENT_INFO_UNDER_REVIEW
                REQUIREMENT_INFO_EXCEPTION -> Known.REQUIREMENT_INFO_EXCEPTION
                PROVISION_PENDING -> Known.PROVISION_PENDING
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

    /**
     * Indicates the status of the provisioning of emergency services for the phone number. This
     * field contains information about activity that may be ongoing for a number where it either is
     * being provisioned or deprovisioned but is not yet enabled/disabled.
     */
    class EmergencyStatus @JsonCreator private constructor(private val value: JsonField<String>) :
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

            @JvmField val ACTIVE = of("active")

            @JvmField val DEPROVISIONING = of("deprovisioning")

            @JvmField val DISABLED = of("disabled")

            @JvmField val PROVISIONING = of("provisioning")

            @JvmField val PROVISIONING_FAILED = of("provisioning-failed")

            @JvmStatic fun of(value: String) = EmergencyStatus(JsonField.of(value))
        }

        /** An enum containing [EmergencyStatus]'s known values. */
        enum class Known {
            ACTIVE,
            DEPROVISIONING,
            DISABLED,
            PROVISIONING,
            PROVISIONING_FAILED,
        }

        /**
         * An enum containing [EmergencyStatus]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [EmergencyStatus] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            ACTIVE,
            DEPROVISIONING,
            DISABLED,
            PROVISIONING,
            PROVISIONING_FAILED,
            /**
             * An enum member indicating that [EmergencyStatus] was instantiated with an unknown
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
                ACTIVE -> Value.ACTIVE
                DEPROVISIONING -> Value.DEPROVISIONING
                DISABLED -> Value.DISABLED
                PROVISIONING -> Value.PROVISIONING
                PROVISIONING_FAILED -> Value.PROVISIONING_FAILED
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
                ACTIVE -> Known.ACTIVE
                DEPROVISIONING -> Known.DEPROVISIONING
                DISABLED -> Known.DISABLED
                PROVISIONING -> Known.PROVISIONING
                PROVISIONING_FAILED -> Known.PROVISIONING_FAILED
                else -> throw TelnyxInvalidDataException("Unknown EmergencyStatus: $value")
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
        fun validate(): EmergencyStatus = apply {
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

            return other is EmergencyStatus && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /**
     * The inbound_call_screening setting is a phone number configuration option variable that
     * allows users to configure their settings to block or flag fraudulent calls. It can be set to
     * disabled, reject_calls, or flag_calls. This feature has an additional per-number monthly cost
     * associated with it.
     */
    class InboundCallScreening
    @JsonCreator
    private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val DISABLED = of("disabled")

            @JvmField val REJECT_CALLS = of("reject_calls")

            @JvmField val FLAG_CALLS = of("flag_calls")

            @JvmStatic fun of(value: String) = InboundCallScreening(JsonField.of(value))
        }

        /** An enum containing [InboundCallScreening]'s known values. */
        enum class Known {
            DISABLED,
            REJECT_CALLS,
            FLAG_CALLS,
        }

        /**
         * An enum containing [InboundCallScreening]'s known values, as well as an [_UNKNOWN]
         * member.
         *
         * An instance of [InboundCallScreening] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            DISABLED,
            REJECT_CALLS,
            FLAG_CALLS,
            /**
             * An enum member indicating that [InboundCallScreening] was instantiated with an
             * unknown value.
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
                DISABLED -> Value.DISABLED
                REJECT_CALLS -> Value.REJECT_CALLS
                FLAG_CALLS -> Value.FLAG_CALLS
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
                DISABLED -> Known.DISABLED
                REJECT_CALLS -> Known.REJECT_CALLS
                FLAG_CALLS -> Known.FLAG_CALLS
                else -> throw TelnyxInvalidDataException("Unknown InboundCallScreening: $value")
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
        fun validate(): InboundCallScreening = apply {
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

            return other is InboundCallScreening && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /**
     * Indicates if the phone number was purchased or ported in. For some numbers this information
     * may not be available.
     */
    class SourceType @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val NUMBER_ORDER = of("number_order")

            @JvmField val PORT_REQUEST = of("port_request")

            @JvmStatic fun of(value: String) = SourceType(JsonField.of(value))
        }

        /** An enum containing [SourceType]'s known values. */
        enum class Known {
            NUMBER_ORDER,
            PORT_REQUEST,
        }

        /**
         * An enum containing [SourceType]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [SourceType] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            NUMBER_ORDER,
            PORT_REQUEST,
            /**
             * An enum member indicating that [SourceType] was instantiated with an unknown value.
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
                NUMBER_ORDER -> Value.NUMBER_ORDER
                PORT_REQUEST -> Value.PORT_REQUEST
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
                NUMBER_ORDER -> Known.NUMBER_ORDER
                PORT_REQUEST -> Known.PORT_REQUEST
                else -> throw TelnyxInvalidDataException("Unknown SourceType: $value")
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
        fun validate(): SourceType = apply {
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

            return other is SourceType && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is NumbersPhoneNumberDetailed &&
            id == other.id &&
            countryIsoAlpha2 == other.countryIsoAlpha2 &&
            createdAt == other.createdAt &&
            deletionLockEnabled == other.deletionLockEnabled &&
            externalPin == other.externalPin &&
            phoneNumber == other.phoneNumber &&
            phoneNumberType == other.phoneNumberType &&
            purchasedAt == other.purchasedAt &&
            recordType == other.recordType &&
            status == other.status &&
            tags == other.tags &&
            activatedAt == other.activatedAt &&
            billingGroupId == other.billingGroupId &&
            callForwardingEnabled == other.callForwardingEnabled &&
            callRecordingEnabled == other.callRecordingEnabled &&
            callerIdNameEnabled == other.callerIdNameEnabled &&
            cnamListingEnabled == other.cnamListingEnabled &&
            connectionId == other.connectionId &&
            connectionName == other.connectionName &&
            customerReference == other.customerReference &&
            emergencyAddressId == other.emergencyAddressId &&
            emergencyEnabled == other.emergencyEnabled &&
            emergencyStatus == other.emergencyStatus &&
            hdVoiceEnabled == other.hdVoiceEnabled &&
            inboundCallScreening == other.inboundCallScreening &&
            messagingCampaignId == other.messagingCampaignId &&
            messagingProfileId == other.messagingProfileId &&
            messagingProfileName == other.messagingProfileName &&
            pidfloMimeEnabled == other.pidfloMimeEnabled &&
            sourceType == other.sourceType &&
            t38FaxGatewayEnabled == other.t38FaxGatewayEnabled &&
            updatedAt == other.updatedAt &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            countryIsoAlpha2,
            createdAt,
            deletionLockEnabled,
            externalPin,
            phoneNumber,
            phoneNumberType,
            purchasedAt,
            recordType,
            status,
            tags,
            activatedAt,
            billingGroupId,
            callForwardingEnabled,
            callRecordingEnabled,
            callerIdNameEnabled,
            cnamListingEnabled,
            connectionId,
            connectionName,
            customerReference,
            emergencyAddressId,
            emergencyEnabled,
            emergencyStatus,
            hdVoiceEnabled,
            inboundCallScreening,
            messagingCampaignId,
            messagingProfileId,
            messagingProfileName,
            pidfloMimeEnabled,
            sourceType,
            t38FaxGatewayEnabled,
            updatedAt,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "NumbersPhoneNumberDetailed{id=$id, countryIsoAlpha2=$countryIsoAlpha2, createdAt=$createdAt, deletionLockEnabled=$deletionLockEnabled, externalPin=$externalPin, phoneNumber=$phoneNumber, phoneNumberType=$phoneNumberType, purchasedAt=$purchasedAt, recordType=$recordType, status=$status, tags=$tags, activatedAt=$activatedAt, billingGroupId=$billingGroupId, callForwardingEnabled=$callForwardingEnabled, callRecordingEnabled=$callRecordingEnabled, callerIdNameEnabled=$callerIdNameEnabled, cnamListingEnabled=$cnamListingEnabled, connectionId=$connectionId, connectionName=$connectionName, customerReference=$customerReference, emergencyAddressId=$emergencyAddressId, emergencyEnabled=$emergencyEnabled, emergencyStatus=$emergencyStatus, hdVoiceEnabled=$hdVoiceEnabled, inboundCallScreening=$inboundCallScreening, messagingCampaignId=$messagingCampaignId, messagingProfileId=$messagingProfileId, messagingProfileName=$messagingProfileName, pidfloMimeEnabled=$pidfloMimeEnabled, sourceType=$sourceType, t38FaxGatewayEnabled=$t38FaxGatewayEnabled, updatedAt=$updatedAt, additionalProperties=$additionalProperties}"
}
