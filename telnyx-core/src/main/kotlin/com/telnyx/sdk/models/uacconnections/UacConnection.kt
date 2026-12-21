// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.uacconnections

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
import com.telnyx.sdk.models.ConnectionJitterBuffer
import com.telnyx.sdk.models.ConnectionNoiseSuppressionDetails
import com.telnyx.sdk.models.credentialconnections.AnchorsiteOverride
import com.telnyx.sdk.models.credentialconnections.ConnectionNoiseSuppression
import com.telnyx.sdk.models.credentialconnections.ConnectionRtcpSettings
import com.telnyx.sdk.models.credentialconnections.DtmfType
import com.telnyx.sdk.models.credentialconnections.EncryptedMedia
import com.telnyx.sdk.models.fqdns.Fqdn
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * A UAC (User Agent Client) Connection registers Telnyx to your PBX — the opposite of a standard
 * SIP trunk, where the PBX registers to Telnyx. Use UAC when your PBX doesn’t support outbound SIP
 * registration or you need Telnyx to maintain the registration.
 */
class UacConnection
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val active: JsonField<Boolean>,
    private val anchorsiteOverride: JsonField<AnchorsiteOverride>,
    private val androidPushCredentialId: JsonField<String>,
    private val authentication: JsonField<Authentication>,
    private val bridgeGenerateComfortNoiseOnCn: JsonField<Boolean>,
    private val callCostInWebhooks: JsonField<Boolean>,
    private val confirmBlindTransfer: JsonField<Boolean>,
    private val connectionName: JsonField<String>,
    private val createdAt: JsonField<String>,
    private val defaultOnHoldComfortNoiseEnabled: JsonField<Boolean>,
    private val dtmfType: JsonField<DtmfType>,
    private val encodeContactHeaderEnabled: JsonField<Boolean>,
    private val encryptedMedia: JsonField<EncryptedMedia>,
    private val externalUacSettings: JsonField<UacExternalSettings>,
    private val fqdn: JsonField<String>,
    private val fqdnOutboundAuthentication: JsonField<FqdnOutboundAuthentication>,
    private val fqdns: JsonField<List<Fqdn>>,
    private val inbound: JsonField<UacInbound>,
    private val internalUacSettings: JsonField<UacInternalSettings>,
    private val iosPushCredentialId: JsonField<String>,
    private val jitterBuffer: JsonField<ConnectionJitterBuffer>,
    private val noiseSuppression: JsonField<ConnectionNoiseSuppression>,
    private val noiseSuppressionDetails: JsonField<ConnectionNoiseSuppressionDetails>,
    private val onnetT38PassthroughEnabled: JsonField<Boolean>,
    private val outbound: JsonField<UacOutbound>,
    private val password: JsonField<String>,
    private val recordType: JsonField<String>,
    private val registrationStatus: JsonField<String>,
    private val registrationStatusUpdatedAt: JsonField<String>,
    private val rtcpSettings: JsonField<ConnectionRtcpSettings>,
    private val sipUriCallingPreference: JsonField<SipUriCallingPreference>,
    private val tags: JsonField<List<String>>,
    private val updatedAt: JsonField<String>,
    private val userName: JsonField<String>,
    private val webhookApiVersion: JsonField<WebhookApiVersion>,
    private val webhookEventFailoverUrl: JsonField<String>,
    private val webhookEventUrl: JsonField<String>,
    private val webhookTimeoutSecs: JsonField<Long>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("active") @ExcludeMissing active: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("anchorsite_override")
        @ExcludeMissing
        anchorsiteOverride: JsonField<AnchorsiteOverride> = JsonMissing.of(),
        @JsonProperty("android_push_credential_id")
        @ExcludeMissing
        androidPushCredentialId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("authentication")
        @ExcludeMissing
        authentication: JsonField<Authentication> = JsonMissing.of(),
        @JsonProperty("bridge_generate_comfort_noise_on_cn")
        @ExcludeMissing
        bridgeGenerateComfortNoiseOnCn: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("call_cost_in_webhooks")
        @ExcludeMissing
        callCostInWebhooks: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("confirm_blind_transfer")
        @ExcludeMissing
        confirmBlindTransfer: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("connection_name")
        @ExcludeMissing
        connectionName: JsonField<String> = JsonMissing.of(),
        @JsonProperty("created_at") @ExcludeMissing createdAt: JsonField<String> = JsonMissing.of(),
        @JsonProperty("default_on_hold_comfort_noise_enabled")
        @ExcludeMissing
        defaultOnHoldComfortNoiseEnabled: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("dtmf_type") @ExcludeMissing dtmfType: JsonField<DtmfType> = JsonMissing.of(),
        @JsonProperty("encode_contact_header_enabled")
        @ExcludeMissing
        encodeContactHeaderEnabled: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("encrypted_media")
        @ExcludeMissing
        encryptedMedia: JsonField<EncryptedMedia> = JsonMissing.of(),
        @JsonProperty("external_uac_settings")
        @ExcludeMissing
        externalUacSettings: JsonField<UacExternalSettings> = JsonMissing.of(),
        @JsonProperty("fqdn") @ExcludeMissing fqdn: JsonField<String> = JsonMissing.of(),
        @JsonProperty("fqdn_outbound_authentication")
        @ExcludeMissing
        fqdnOutboundAuthentication: JsonField<FqdnOutboundAuthentication> = JsonMissing.of(),
        @JsonProperty("fqdns") @ExcludeMissing fqdns: JsonField<List<Fqdn>> = JsonMissing.of(),
        @JsonProperty("inbound") @ExcludeMissing inbound: JsonField<UacInbound> = JsonMissing.of(),
        @JsonProperty("internal_uac_settings")
        @ExcludeMissing
        internalUacSettings: JsonField<UacInternalSettings> = JsonMissing.of(),
        @JsonProperty("ios_push_credential_id")
        @ExcludeMissing
        iosPushCredentialId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("jitter_buffer")
        @ExcludeMissing
        jitterBuffer: JsonField<ConnectionJitterBuffer> = JsonMissing.of(),
        @JsonProperty("noise_suppression")
        @ExcludeMissing
        noiseSuppression: JsonField<ConnectionNoiseSuppression> = JsonMissing.of(),
        @JsonProperty("noise_suppression_details")
        @ExcludeMissing
        noiseSuppressionDetails: JsonField<ConnectionNoiseSuppressionDetails> = JsonMissing.of(),
        @JsonProperty("onnet_t38_passthrough_enabled")
        @ExcludeMissing
        onnetT38PassthroughEnabled: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("outbound")
        @ExcludeMissing
        outbound: JsonField<UacOutbound> = JsonMissing.of(),
        @JsonProperty("password") @ExcludeMissing password: JsonField<String> = JsonMissing.of(),
        @JsonProperty("record_type")
        @ExcludeMissing
        recordType: JsonField<String> = JsonMissing.of(),
        @JsonProperty("registration_status")
        @ExcludeMissing
        registrationStatus: JsonField<String> = JsonMissing.of(),
        @JsonProperty("registration_status_updated_at")
        @ExcludeMissing
        registrationStatusUpdatedAt: JsonField<String> = JsonMissing.of(),
        @JsonProperty("rtcp_settings")
        @ExcludeMissing
        rtcpSettings: JsonField<ConnectionRtcpSettings> = JsonMissing.of(),
        @JsonProperty("sip_uri_calling_preference")
        @ExcludeMissing
        sipUriCallingPreference: JsonField<SipUriCallingPreference> = JsonMissing.of(),
        @JsonProperty("tags") @ExcludeMissing tags: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("updated_at") @ExcludeMissing updatedAt: JsonField<String> = JsonMissing.of(),
        @JsonProperty("user_name") @ExcludeMissing userName: JsonField<String> = JsonMissing.of(),
        @JsonProperty("webhook_api_version")
        @ExcludeMissing
        webhookApiVersion: JsonField<WebhookApiVersion> = JsonMissing.of(),
        @JsonProperty("webhook_event_failover_url")
        @ExcludeMissing
        webhookEventFailoverUrl: JsonField<String> = JsonMissing.of(),
        @JsonProperty("webhook_event_url")
        @ExcludeMissing
        webhookEventUrl: JsonField<String> = JsonMissing.of(),
        @JsonProperty("webhook_timeout_secs")
        @ExcludeMissing
        webhookTimeoutSecs: JsonField<Long> = JsonMissing.of(),
    ) : this(
        id,
        active,
        anchorsiteOverride,
        androidPushCredentialId,
        authentication,
        bridgeGenerateComfortNoiseOnCn,
        callCostInWebhooks,
        confirmBlindTransfer,
        connectionName,
        createdAt,
        defaultOnHoldComfortNoiseEnabled,
        dtmfType,
        encodeContactHeaderEnabled,
        encryptedMedia,
        externalUacSettings,
        fqdn,
        fqdnOutboundAuthentication,
        fqdns,
        inbound,
        internalUacSettings,
        iosPushCredentialId,
        jitterBuffer,
        noiseSuppression,
        noiseSuppressionDetails,
        onnetT38PassthroughEnabled,
        outbound,
        password,
        recordType,
        registrationStatus,
        registrationStatusUpdatedAt,
        rtcpSettings,
        sipUriCallingPreference,
        tags,
        updatedAt,
        userName,
        webhookApiVersion,
        webhookEventFailoverUrl,
        webhookEventUrl,
        webhookTimeoutSecs,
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
     * Defaults to true
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun active(): Optional<Boolean> = active.getOptional("active")

    /**
     * `Latency` directs Telnyx to route media through the site with the lowest round-trip time to
     * the user's connection. Telnyx calculates this time using ICMP ping messages. This can be
     * disabled by specifying a site to handle all media.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun anchorsiteOverride(): Optional<AnchorsiteOverride> =
        anchorsiteOverride.getOptional("anchorsite_override")

    /**
     * The uuid of the push credential for Android
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun androidPushCredentialId(): Optional<String> =
        androidPushCredentialId.getOptional("android_push_credential_id")

    /**
     * The authentication strategy used by this connection.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun authentication(): Optional<Authentication> = authentication.getOptional("authentication")

    /**
     * Stores the connection preference for generating silent RTP toward the opposite call leg when
     * comfort-noise packets (CN, payload type 13) are received during hold. Defaults to false and
     * returns the saved value. Only JSON true and false are accepted; null and non-boolean values
     * are rejected. This preference is independent of default_on_hold_comfort_noise_enabled and
     * does not modify that setting. This API provisions the preference; call-processing behavior is
     * implemented separately.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun bridgeGenerateComfortNoiseOnCn(): Optional<Boolean> =
        bridgeGenerateComfortNoiseOnCn.getOptional("bridge_generate_comfort_noise_on_cn")

    /**
     * Specifies if call cost webhooks should be sent for this connection.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun callCostInWebhooks(): Optional<Boolean> =
        callCostInWebhooks.getOptional("call_cost_in_webhooks")

    /**
     * Whether confirmed blind-transfer handling is requested for this SIP connection. Returns the
     * saved value. The preference defaults to false on creation. Call handling depends on runtime
     * support.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun confirmBlindTransfer(): Optional<Boolean> =
        confirmBlindTransfer.getOptional("confirm_blind_transfer")

    /**
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun connectionName(): Optional<String> = connectionName.getOptional("connection_name")

    /**
     * ISO-8601 formatted date indicating when the resource was created.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun createdAt(): Optional<String> = createdAt.getOptional("created_at")

    /**
     * When enabled, Telnyx will generate comfort noise when you place the call on hold. If
     * disabled, you will need to generate comfort noise or on hold music to avoid RTP timeout.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun defaultOnHoldComfortNoiseEnabled(): Optional<Boolean> =
        defaultOnHoldComfortNoiseEnabled.getOptional("default_on_hold_comfort_noise_enabled")

    /**
     * Sets the type of DTMF digits sent from Telnyx to this Connection. Note that DTMF digits sent
     * to Telnyx will be accepted in all formats.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun dtmfType(): Optional<DtmfType> = dtmfType.getOptional("dtmf_type")

    /**
     * Encode the SIP contact header sent by Telnyx to avoid issues for NAT or ALG scenarios.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun encodeContactHeaderEnabled(): Optional<Boolean> =
        encodeContactHeaderEnabled.getOptional("encode_contact_header_enabled")

    /**
     * Enable use of SRTP for encryption. Can only be set when the SIP signaling transport protocol
     * is TLS.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun encryptedMedia(): Optional<EncryptedMedia> = encryptedMedia.getOptional("encrypted_media")

    /**
     * External SIP peer settings used by Telnyx when registering to your PBX and routing outbound
     * calls.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun externalUacSettings(): Optional<UacExternalSettings> =
        externalUacSettings.getOptional("external_uac_settings")

    /**
     * The Telnyx-managed FQDN generated for the UAC connection.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun fqdn(): Optional<String> = fqdn.getOptional("fqdn")

    /**
     * The fixed outbound authentication mode used by UAC FQDN records.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun fqdnOutboundAuthentication(): Optional<FqdnOutboundAuthentication> =
        fqdnOutboundAuthentication.getOptional("fqdn_outbound_authentication")

    /**
     * FQDN records managed automatically by the UAC connection lifecycle.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun fqdns(): Optional<List<Fqdn>> = fqdns.getOptional("fqdns")

    /**
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun inbound(): Optional<UacInbound> = inbound.getOptional("inbound")

    /**
     * Internal Telnyx-side settings for a UAC connection.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun internalUacSettings(): Optional<UacInternalSettings> =
        internalUacSettings.getOptional("internal_uac_settings")

    /**
     * The uuid of the push credential for Ios
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun iosPushCredentialId(): Optional<String> =
        iosPushCredentialId.getOptional("ios_push_credential_id")

    /**
     * Configuration options for Jitter Buffer. Enables Jitter Buffer for RTP streams of SIP
     * Trunking calls. The feature is off unless enabled. You may define min and max values in msec
     * for customized buffering behaviors. Larger values add latency but tolerate more jitter, while
     * smaller values reduce latency but are more sensitive to jitter and reordering.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun jitterBuffer(): Optional<ConnectionJitterBuffer> = jitterBuffer.getOptional("jitter_buffer")

    /**
     * Controls when noise suppression is applied to calls. When set to 'inbound', noise suppression
     * is applied to incoming audio. When set to 'outbound', it's applied to outgoing audio. When
     * set to 'both', it's applied in both directions. When set to 'disabled', noise suppression is
     * turned off.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun noiseSuppression(): Optional<ConnectionNoiseSuppression> =
        noiseSuppression.getOptional("noise_suppression")

    /**
     * Configuration options for noise suppression. These settings are stored regardless of the
     * noise_suppression value, but only take effect when noise_suppression is not 'disabled'. If
     * you disable noise suppression and later re-enable it, the previously configured settings will
     * be used.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun noiseSuppressionDetails(): Optional<ConnectionNoiseSuppressionDetails> =
        noiseSuppressionDetails.getOptional("noise_suppression_details")

    /**
     * Enable on-net T38 if you prefer the sender and receiver negotiating T38 directly if both are
     * on the Telnyx network. If this is disabled, Telnyx will be able to use T38 on just one leg of
     * the call depending on each leg's settings.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun onnetT38PassthroughEnabled(): Optional<Boolean> =
        onnetT38PassthroughEnabled.getOptional("onnet_t38_passthrough_enabled")

    /**
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun outbound(): Optional<UacOutbound> = outbound.getOptional("outbound")

    /**
     * The password to be used as part of the credentials. Must be 8 to 128 characters long. For
     * primary accounts created on or after September 8, 2026, this password is returned as
     * `********`. The password is returned in full on create, and on update only when that update
     * changed the password. Accounts created before September 8, 2026 are unaffected.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun password(): Optional<String> = password.getOptional("password")

    /**
     * Identifies the type of the resource.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun recordType(): Optional<String> = recordType.getOptional("record_type")

    /**
     * The most recently known SIP registration status for this UAC connection.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun registrationStatus(): Optional<String> =
        registrationStatus.getOptional("registration_status")

    /**
     * ISO 8601 formatted date indicating when the registration status was last updated.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun registrationStatusUpdatedAt(): Optional<String> =
        registrationStatusUpdatedAt.getOptional("registration_status_updated_at")

    /**
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun rtcpSettings(): Optional<ConnectionRtcpSettings> = rtcpSettings.getOptional("rtcp_settings")

    /**
     * This feature enables inbound SIP URI calls to your Credential Auth Connection. If enabled for
     * all (unrestricted) then anyone who calls the SIP URI <your-username>@telnyx.com will be
     * connected to your Connection. You can also choose to allow only calls that are originated on
     * any Connections under your account (internal).
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun sipUriCallingPreference(): Optional<SipUriCallingPreference> =
        sipUriCallingPreference.getOptional("sip_uri_calling_preference")

    /**
     * Tags associated with the connection.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun tags(): Optional<List<String>> = tags.getOptional("tags")

    /**
     * ISO-8601 formatted date indicating when the resource was updated.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun updatedAt(): Optional<String> = updatedAt.getOptional("updated_at")

    /**
     * The user name to be used as part of the credentials. Must be 4-32 characters long and
     * alphanumeric values only (no spaces or special characters). At least one of the first 5
     * characters must be a letter.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun userName(): Optional<String> = userName.getOptional("user_name")

    /**
     * Determines which webhook format will be used, Telnyx API v1 or v2.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun webhookApiVersion(): Optional<WebhookApiVersion> =
        webhookApiVersion.getOptional("webhook_api_version")

    /**
     * The failover URL where webhooks related to this connection will be sent if sending to the
     * primary URL fails. Must include a scheme, such as 'https'.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun webhookEventFailoverUrl(): Optional<String> =
        webhookEventFailoverUrl.getOptional("webhook_event_failover_url")

    /**
     * The URL where webhooks related to this connection will be sent. Must include a scheme, such
     * as 'https'.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun webhookEventUrl(): Optional<String> = webhookEventUrl.getOptional("webhook_event_url")

    /**
     * Specifies how many seconds to wait before timing out a webhook.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun webhookTimeoutSecs(): Optional<Long> =
        webhookTimeoutSecs.getOptional("webhook_timeout_secs")

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [active].
     *
     * Unlike [active], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("active") @ExcludeMissing fun _active(): JsonField<Boolean> = active

    /**
     * Returns the raw JSON value of [anchorsiteOverride].
     *
     * Unlike [anchorsiteOverride], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("anchorsite_override")
    @ExcludeMissing
    fun _anchorsiteOverride(): JsonField<AnchorsiteOverride> = anchorsiteOverride

    /**
     * Returns the raw JSON value of [androidPushCredentialId].
     *
     * Unlike [androidPushCredentialId], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("android_push_credential_id")
    @ExcludeMissing
    fun _androidPushCredentialId(): JsonField<String> = androidPushCredentialId

    /**
     * Returns the raw JSON value of [authentication].
     *
     * Unlike [authentication], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("authentication")
    @ExcludeMissing
    fun _authentication(): JsonField<Authentication> = authentication

    /**
     * Returns the raw JSON value of [bridgeGenerateComfortNoiseOnCn].
     *
     * Unlike [bridgeGenerateComfortNoiseOnCn], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("bridge_generate_comfort_noise_on_cn")
    @ExcludeMissing
    fun _bridgeGenerateComfortNoiseOnCn(): JsonField<Boolean> = bridgeGenerateComfortNoiseOnCn

    /**
     * Returns the raw JSON value of [callCostInWebhooks].
     *
     * Unlike [callCostInWebhooks], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("call_cost_in_webhooks")
    @ExcludeMissing
    fun _callCostInWebhooks(): JsonField<Boolean> = callCostInWebhooks

    /**
     * Returns the raw JSON value of [confirmBlindTransfer].
     *
     * Unlike [confirmBlindTransfer], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("confirm_blind_transfer")
    @ExcludeMissing
    fun _confirmBlindTransfer(): JsonField<Boolean> = confirmBlindTransfer

    /**
     * Returns the raw JSON value of [connectionName].
     *
     * Unlike [connectionName], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("connection_name")
    @ExcludeMissing
    fun _connectionName(): JsonField<String> = connectionName

    /**
     * Returns the raw JSON value of [createdAt].
     *
     * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("created_at") @ExcludeMissing fun _createdAt(): JsonField<String> = createdAt

    /**
     * Returns the raw JSON value of [defaultOnHoldComfortNoiseEnabled].
     *
     * Unlike [defaultOnHoldComfortNoiseEnabled], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("default_on_hold_comfort_noise_enabled")
    @ExcludeMissing
    fun _defaultOnHoldComfortNoiseEnabled(): JsonField<Boolean> = defaultOnHoldComfortNoiseEnabled

    /**
     * Returns the raw JSON value of [dtmfType].
     *
     * Unlike [dtmfType], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("dtmf_type") @ExcludeMissing fun _dtmfType(): JsonField<DtmfType> = dtmfType

    /**
     * Returns the raw JSON value of [encodeContactHeaderEnabled].
     *
     * Unlike [encodeContactHeaderEnabled], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("encode_contact_header_enabled")
    @ExcludeMissing
    fun _encodeContactHeaderEnabled(): JsonField<Boolean> = encodeContactHeaderEnabled

    /**
     * Returns the raw JSON value of [encryptedMedia].
     *
     * Unlike [encryptedMedia], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("encrypted_media")
    @ExcludeMissing
    fun _encryptedMedia(): JsonField<EncryptedMedia> = encryptedMedia

    /**
     * Returns the raw JSON value of [externalUacSettings].
     *
     * Unlike [externalUacSettings], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("external_uac_settings")
    @ExcludeMissing
    fun _externalUacSettings(): JsonField<UacExternalSettings> = externalUacSettings

    /**
     * Returns the raw JSON value of [fqdn].
     *
     * Unlike [fqdn], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("fqdn") @ExcludeMissing fun _fqdn(): JsonField<String> = fqdn

    /**
     * Returns the raw JSON value of [fqdnOutboundAuthentication].
     *
     * Unlike [fqdnOutboundAuthentication], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("fqdn_outbound_authentication")
    @ExcludeMissing
    fun _fqdnOutboundAuthentication(): JsonField<FqdnOutboundAuthentication> =
        fqdnOutboundAuthentication

    /**
     * Returns the raw JSON value of [fqdns].
     *
     * Unlike [fqdns], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("fqdns") @ExcludeMissing fun _fqdns(): JsonField<List<Fqdn>> = fqdns

    /**
     * Returns the raw JSON value of [inbound].
     *
     * Unlike [inbound], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("inbound") @ExcludeMissing fun _inbound(): JsonField<UacInbound> = inbound

    /**
     * Returns the raw JSON value of [internalUacSettings].
     *
     * Unlike [internalUacSettings], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("internal_uac_settings")
    @ExcludeMissing
    fun _internalUacSettings(): JsonField<UacInternalSettings> = internalUacSettings

    /**
     * Returns the raw JSON value of [iosPushCredentialId].
     *
     * Unlike [iosPushCredentialId], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("ios_push_credential_id")
    @ExcludeMissing
    fun _iosPushCredentialId(): JsonField<String> = iosPushCredentialId

    /**
     * Returns the raw JSON value of [jitterBuffer].
     *
     * Unlike [jitterBuffer], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("jitter_buffer")
    @ExcludeMissing
    fun _jitterBuffer(): JsonField<ConnectionJitterBuffer> = jitterBuffer

    /**
     * Returns the raw JSON value of [noiseSuppression].
     *
     * Unlike [noiseSuppression], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("noise_suppression")
    @ExcludeMissing
    fun _noiseSuppression(): JsonField<ConnectionNoiseSuppression> = noiseSuppression

    /**
     * Returns the raw JSON value of [noiseSuppressionDetails].
     *
     * Unlike [noiseSuppressionDetails], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("noise_suppression_details")
    @ExcludeMissing
    fun _noiseSuppressionDetails(): JsonField<ConnectionNoiseSuppressionDetails> =
        noiseSuppressionDetails

    /**
     * Returns the raw JSON value of [onnetT38PassthroughEnabled].
     *
     * Unlike [onnetT38PassthroughEnabled], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("onnet_t38_passthrough_enabled")
    @ExcludeMissing
    fun _onnetT38PassthroughEnabled(): JsonField<Boolean> = onnetT38PassthroughEnabled

    /**
     * Returns the raw JSON value of [outbound].
     *
     * Unlike [outbound], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("outbound") @ExcludeMissing fun _outbound(): JsonField<UacOutbound> = outbound

    /**
     * Returns the raw JSON value of [password].
     *
     * Unlike [password], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("password") @ExcludeMissing fun _password(): JsonField<String> = password

    /**
     * Returns the raw JSON value of [recordType].
     *
     * Unlike [recordType], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("record_type") @ExcludeMissing fun _recordType(): JsonField<String> = recordType

    /**
     * Returns the raw JSON value of [registrationStatus].
     *
     * Unlike [registrationStatus], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("registration_status")
    @ExcludeMissing
    fun _registrationStatus(): JsonField<String> = registrationStatus

    /**
     * Returns the raw JSON value of [registrationStatusUpdatedAt].
     *
     * Unlike [registrationStatusUpdatedAt], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("registration_status_updated_at")
    @ExcludeMissing
    fun _registrationStatusUpdatedAt(): JsonField<String> = registrationStatusUpdatedAt

    /**
     * Returns the raw JSON value of [rtcpSettings].
     *
     * Unlike [rtcpSettings], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("rtcp_settings")
    @ExcludeMissing
    fun _rtcpSettings(): JsonField<ConnectionRtcpSettings> = rtcpSettings

    /**
     * Returns the raw JSON value of [sipUriCallingPreference].
     *
     * Unlike [sipUriCallingPreference], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("sip_uri_calling_preference")
    @ExcludeMissing
    fun _sipUriCallingPreference(): JsonField<SipUriCallingPreference> = sipUriCallingPreference

    /**
     * Returns the raw JSON value of [tags].
     *
     * Unlike [tags], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("tags") @ExcludeMissing fun _tags(): JsonField<List<String>> = tags

    /**
     * Returns the raw JSON value of [updatedAt].
     *
     * Unlike [updatedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("updated_at") @ExcludeMissing fun _updatedAt(): JsonField<String> = updatedAt

    /**
     * Returns the raw JSON value of [userName].
     *
     * Unlike [userName], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("user_name") @ExcludeMissing fun _userName(): JsonField<String> = userName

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
     * Returns the raw JSON value of [webhookEventFailoverUrl].
     *
     * Unlike [webhookEventFailoverUrl], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("webhook_event_failover_url")
    @ExcludeMissing
    fun _webhookEventFailoverUrl(): JsonField<String> = webhookEventFailoverUrl

    /**
     * Returns the raw JSON value of [webhookEventUrl].
     *
     * Unlike [webhookEventUrl], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("webhook_event_url")
    @ExcludeMissing
    fun _webhookEventUrl(): JsonField<String> = webhookEventUrl

    /**
     * Returns the raw JSON value of [webhookTimeoutSecs].
     *
     * Unlike [webhookTimeoutSecs], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("webhook_timeout_secs")
    @ExcludeMissing
    fun _webhookTimeoutSecs(): JsonField<Long> = webhookTimeoutSecs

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

        /** Returns a mutable builder for constructing an instance of [UacConnection]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [UacConnection]. */
    class Builder internal constructor() {

        private var id: JsonField<String> = JsonMissing.of()
        private var active: JsonField<Boolean> = JsonMissing.of()
        private var anchorsiteOverride: JsonField<AnchorsiteOverride> = JsonMissing.of()
        private var androidPushCredentialId: JsonField<String> = JsonMissing.of()
        private var authentication: JsonField<Authentication> = JsonMissing.of()
        private var bridgeGenerateComfortNoiseOnCn: JsonField<Boolean> = JsonMissing.of()
        private var callCostInWebhooks: JsonField<Boolean> = JsonMissing.of()
        private var confirmBlindTransfer: JsonField<Boolean> = JsonMissing.of()
        private var connectionName: JsonField<String> = JsonMissing.of()
        private var createdAt: JsonField<String> = JsonMissing.of()
        private var defaultOnHoldComfortNoiseEnabled: JsonField<Boolean> = JsonMissing.of()
        private var dtmfType: JsonField<DtmfType> = JsonMissing.of()
        private var encodeContactHeaderEnabled: JsonField<Boolean> = JsonMissing.of()
        private var encryptedMedia: JsonField<EncryptedMedia> = JsonMissing.of()
        private var externalUacSettings: JsonField<UacExternalSettings> = JsonMissing.of()
        private var fqdn: JsonField<String> = JsonMissing.of()
        private var fqdnOutboundAuthentication: JsonField<FqdnOutboundAuthentication> =
            JsonMissing.of()
        private var fqdns: JsonField<MutableList<Fqdn>>? = null
        private var inbound: JsonField<UacInbound> = JsonMissing.of()
        private var internalUacSettings: JsonField<UacInternalSettings> = JsonMissing.of()
        private var iosPushCredentialId: JsonField<String> = JsonMissing.of()
        private var jitterBuffer: JsonField<ConnectionJitterBuffer> = JsonMissing.of()
        private var noiseSuppression: JsonField<ConnectionNoiseSuppression> = JsonMissing.of()
        private var noiseSuppressionDetails: JsonField<ConnectionNoiseSuppressionDetails> =
            JsonMissing.of()
        private var onnetT38PassthroughEnabled: JsonField<Boolean> = JsonMissing.of()
        private var outbound: JsonField<UacOutbound> = JsonMissing.of()
        private var password: JsonField<String> = JsonMissing.of()
        private var recordType: JsonField<String> = JsonMissing.of()
        private var registrationStatus: JsonField<String> = JsonMissing.of()
        private var registrationStatusUpdatedAt: JsonField<String> = JsonMissing.of()
        private var rtcpSettings: JsonField<ConnectionRtcpSettings> = JsonMissing.of()
        private var sipUriCallingPreference: JsonField<SipUriCallingPreference> = JsonMissing.of()
        private var tags: JsonField<MutableList<String>>? = null
        private var updatedAt: JsonField<String> = JsonMissing.of()
        private var userName: JsonField<String> = JsonMissing.of()
        private var webhookApiVersion: JsonField<WebhookApiVersion> = JsonMissing.of()
        private var webhookEventFailoverUrl: JsonField<String> = JsonMissing.of()
        private var webhookEventUrl: JsonField<String> = JsonMissing.of()
        private var webhookTimeoutSecs: JsonField<Long> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(uacConnection: UacConnection) = apply {
            id = uacConnection.id
            active = uacConnection.active
            anchorsiteOverride = uacConnection.anchorsiteOverride
            androidPushCredentialId = uacConnection.androidPushCredentialId
            authentication = uacConnection.authentication
            bridgeGenerateComfortNoiseOnCn = uacConnection.bridgeGenerateComfortNoiseOnCn
            callCostInWebhooks = uacConnection.callCostInWebhooks
            confirmBlindTransfer = uacConnection.confirmBlindTransfer
            connectionName = uacConnection.connectionName
            createdAt = uacConnection.createdAt
            defaultOnHoldComfortNoiseEnabled = uacConnection.defaultOnHoldComfortNoiseEnabled
            dtmfType = uacConnection.dtmfType
            encodeContactHeaderEnabled = uacConnection.encodeContactHeaderEnabled
            encryptedMedia = uacConnection.encryptedMedia
            externalUacSettings = uacConnection.externalUacSettings
            fqdn = uacConnection.fqdn
            fqdnOutboundAuthentication = uacConnection.fqdnOutboundAuthentication
            fqdns = uacConnection.fqdns.map { it.toMutableList() }
            inbound = uacConnection.inbound
            internalUacSettings = uacConnection.internalUacSettings
            iosPushCredentialId = uacConnection.iosPushCredentialId
            jitterBuffer = uacConnection.jitterBuffer
            noiseSuppression = uacConnection.noiseSuppression
            noiseSuppressionDetails = uacConnection.noiseSuppressionDetails
            onnetT38PassthroughEnabled = uacConnection.onnetT38PassthroughEnabled
            outbound = uacConnection.outbound
            password = uacConnection.password
            recordType = uacConnection.recordType
            registrationStatus = uacConnection.registrationStatus
            registrationStatusUpdatedAt = uacConnection.registrationStatusUpdatedAt
            rtcpSettings = uacConnection.rtcpSettings
            sipUriCallingPreference = uacConnection.sipUriCallingPreference
            tags = uacConnection.tags.map { it.toMutableList() }
            updatedAt = uacConnection.updatedAt
            userName = uacConnection.userName
            webhookApiVersion = uacConnection.webhookApiVersion
            webhookEventFailoverUrl = uacConnection.webhookEventFailoverUrl
            webhookEventUrl = uacConnection.webhookEventUrl
            webhookTimeoutSecs = uacConnection.webhookTimeoutSecs
            additionalProperties = uacConnection.additionalProperties.toMutableMap()
        }

        /** Identifies the type of resource. */
        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        /** Defaults to true */
        fun active(active: Boolean) = active(JsonField.of(active))

        /**
         * Sets [Builder.active] to an arbitrary JSON value.
         *
         * You should usually call [Builder.active] with a well-typed [Boolean] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun active(active: JsonField<Boolean>) = apply { this.active = active }

        /**
         * `Latency` directs Telnyx to route media through the site with the lowest round-trip time
         * to the user's connection. Telnyx calculates this time using ICMP ping messages. This can
         * be disabled by specifying a site to handle all media.
         */
        fun anchorsiteOverride(anchorsiteOverride: AnchorsiteOverride) =
            anchorsiteOverride(JsonField.of(anchorsiteOverride))

        /**
         * Sets [Builder.anchorsiteOverride] to an arbitrary JSON value.
         *
         * You should usually call [Builder.anchorsiteOverride] with a well-typed
         * [AnchorsiteOverride] value instead. This method is primarily for setting the field to an
         * undocumented or not yet supported value.
         */
        fun anchorsiteOverride(anchorsiteOverride: JsonField<AnchorsiteOverride>) = apply {
            this.anchorsiteOverride = anchorsiteOverride
        }

        /** The uuid of the push credential for Android */
        fun androidPushCredentialId(androidPushCredentialId: String?) =
            androidPushCredentialId(JsonField.ofNullable(androidPushCredentialId))

        /**
         * Alias for calling [Builder.androidPushCredentialId] with
         * `androidPushCredentialId.orElse(null)`.
         */
        fun androidPushCredentialId(androidPushCredentialId: Optional<String>) =
            androidPushCredentialId(androidPushCredentialId.getOrNull())

        /**
         * Sets [Builder.androidPushCredentialId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.androidPushCredentialId] with a well-typed [String]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun androidPushCredentialId(androidPushCredentialId: JsonField<String>) = apply {
            this.androidPushCredentialId = androidPushCredentialId
        }

        /** The authentication strategy used by this connection. */
        fun authentication(authentication: Authentication) =
            authentication(JsonField.of(authentication))

        /**
         * Sets [Builder.authentication] to an arbitrary JSON value.
         *
         * You should usually call [Builder.authentication] with a well-typed [Authentication] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun authentication(authentication: JsonField<Authentication>) = apply {
            this.authentication = authentication
        }

        /**
         * Stores the connection preference for generating silent RTP toward the opposite call leg
         * when comfort-noise packets (CN, payload type 13) are received during hold. Defaults to
         * false and returns the saved value. Only JSON true and false are accepted; null and
         * non-boolean values are rejected. This preference is independent of
         * default_on_hold_comfort_noise_enabled and does not modify that setting. This API
         * provisions the preference; call-processing behavior is implemented separately.
         */
        fun bridgeGenerateComfortNoiseOnCn(bridgeGenerateComfortNoiseOnCn: Boolean) =
            bridgeGenerateComfortNoiseOnCn(JsonField.of(bridgeGenerateComfortNoiseOnCn))

        /**
         * Sets [Builder.bridgeGenerateComfortNoiseOnCn] to an arbitrary JSON value.
         *
         * You should usually call [Builder.bridgeGenerateComfortNoiseOnCn] with a well-typed
         * [Boolean] value instead. This method is primarily for setting the field to an
         * undocumented or not yet supported value.
         */
        fun bridgeGenerateComfortNoiseOnCn(bridgeGenerateComfortNoiseOnCn: JsonField<Boolean>) =
            apply {
                this.bridgeGenerateComfortNoiseOnCn = bridgeGenerateComfortNoiseOnCn
            }

        /** Specifies if call cost webhooks should be sent for this connection. */
        fun callCostInWebhooks(callCostInWebhooks: Boolean) =
            callCostInWebhooks(JsonField.of(callCostInWebhooks))

        /**
         * Sets [Builder.callCostInWebhooks] to an arbitrary JSON value.
         *
         * You should usually call [Builder.callCostInWebhooks] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun callCostInWebhooks(callCostInWebhooks: JsonField<Boolean>) = apply {
            this.callCostInWebhooks = callCostInWebhooks
        }

        /**
         * Whether confirmed blind-transfer handling is requested for this SIP connection. Returns
         * the saved value. The preference defaults to false on creation. Call handling depends on
         * runtime support.
         */
        fun confirmBlindTransfer(confirmBlindTransfer: Boolean) =
            confirmBlindTransfer(JsonField.of(confirmBlindTransfer))

        /**
         * Sets [Builder.confirmBlindTransfer] to an arbitrary JSON value.
         *
         * You should usually call [Builder.confirmBlindTransfer] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun confirmBlindTransfer(confirmBlindTransfer: JsonField<Boolean>) = apply {
            this.confirmBlindTransfer = confirmBlindTransfer
        }

        fun connectionName(connectionName: String) = connectionName(JsonField.of(connectionName))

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

        /** ISO-8601 formatted date indicating when the resource was created. */
        fun createdAt(createdAt: String) = createdAt(JsonField.of(createdAt))

        /**
         * Sets [Builder.createdAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdAt] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun createdAt(createdAt: JsonField<String>) = apply { this.createdAt = createdAt }

        /**
         * When enabled, Telnyx will generate comfort noise when you place the call on hold. If
         * disabled, you will need to generate comfort noise or on hold music to avoid RTP timeout.
         */
        fun defaultOnHoldComfortNoiseEnabled(defaultOnHoldComfortNoiseEnabled: Boolean) =
            defaultOnHoldComfortNoiseEnabled(JsonField.of(defaultOnHoldComfortNoiseEnabled))

        /**
         * Sets [Builder.defaultOnHoldComfortNoiseEnabled] to an arbitrary JSON value.
         *
         * You should usually call [Builder.defaultOnHoldComfortNoiseEnabled] with a well-typed
         * [Boolean] value instead. This method is primarily for setting the field to an
         * undocumented or not yet supported value.
         */
        fun defaultOnHoldComfortNoiseEnabled(defaultOnHoldComfortNoiseEnabled: JsonField<Boolean>) =
            apply {
                this.defaultOnHoldComfortNoiseEnabled = defaultOnHoldComfortNoiseEnabled
            }

        /**
         * Sets the type of DTMF digits sent from Telnyx to this Connection. Note that DTMF digits
         * sent to Telnyx will be accepted in all formats.
         */
        fun dtmfType(dtmfType: DtmfType) = dtmfType(JsonField.of(dtmfType))

        /**
         * Sets [Builder.dtmfType] to an arbitrary JSON value.
         *
         * You should usually call [Builder.dtmfType] with a well-typed [DtmfType] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun dtmfType(dtmfType: JsonField<DtmfType>) = apply { this.dtmfType = dtmfType }

        /**
         * Encode the SIP contact header sent by Telnyx to avoid issues for NAT or ALG scenarios.
         */
        fun encodeContactHeaderEnabled(encodeContactHeaderEnabled: Boolean) =
            encodeContactHeaderEnabled(JsonField.of(encodeContactHeaderEnabled))

        /**
         * Sets [Builder.encodeContactHeaderEnabled] to an arbitrary JSON value.
         *
         * You should usually call [Builder.encodeContactHeaderEnabled] with a well-typed [Boolean]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun encodeContactHeaderEnabled(encodeContactHeaderEnabled: JsonField<Boolean>) = apply {
            this.encodeContactHeaderEnabled = encodeContactHeaderEnabled
        }

        /**
         * Enable use of SRTP for encryption. Can only be set when the SIP signaling transport
         * protocol is TLS.
         */
        fun encryptedMedia(encryptedMedia: EncryptedMedia?) =
            encryptedMedia(JsonField.ofNullable(encryptedMedia))

        /** Alias for calling [Builder.encryptedMedia] with `encryptedMedia.orElse(null)`. */
        fun encryptedMedia(encryptedMedia: Optional<EncryptedMedia>) =
            encryptedMedia(encryptedMedia.getOrNull())

        /**
         * Sets [Builder.encryptedMedia] to an arbitrary JSON value.
         *
         * You should usually call [Builder.encryptedMedia] with a well-typed [EncryptedMedia] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun encryptedMedia(encryptedMedia: JsonField<EncryptedMedia>) = apply {
            this.encryptedMedia = encryptedMedia
        }

        /**
         * External SIP peer settings used by Telnyx when registering to your PBX and routing
         * outbound calls.
         */
        fun externalUacSettings(externalUacSettings: UacExternalSettings) =
            externalUacSettings(JsonField.of(externalUacSettings))

        /**
         * Sets [Builder.externalUacSettings] to an arbitrary JSON value.
         *
         * You should usually call [Builder.externalUacSettings] with a well-typed
         * [UacExternalSettings] value instead. This method is primarily for setting the field to an
         * undocumented or not yet supported value.
         */
        fun externalUacSettings(externalUacSettings: JsonField<UacExternalSettings>) = apply {
            this.externalUacSettings = externalUacSettings
        }

        /** The Telnyx-managed FQDN generated for the UAC connection. */
        fun fqdn(fqdn: String) = fqdn(JsonField.of(fqdn))

        /**
         * Sets [Builder.fqdn] to an arbitrary JSON value.
         *
         * You should usually call [Builder.fqdn] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun fqdn(fqdn: JsonField<String>) = apply { this.fqdn = fqdn }

        /** The fixed outbound authentication mode used by UAC FQDN records. */
        fun fqdnOutboundAuthentication(fqdnOutboundAuthentication: FqdnOutboundAuthentication) =
            fqdnOutboundAuthentication(JsonField.of(fqdnOutboundAuthentication))

        /**
         * Sets [Builder.fqdnOutboundAuthentication] to an arbitrary JSON value.
         *
         * You should usually call [Builder.fqdnOutboundAuthentication] with a well-typed
         * [FqdnOutboundAuthentication] value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
         */
        fun fqdnOutboundAuthentication(
            fqdnOutboundAuthentication: JsonField<FqdnOutboundAuthentication>
        ) = apply { this.fqdnOutboundAuthentication = fqdnOutboundAuthentication }

        /** FQDN records managed automatically by the UAC connection lifecycle. */
        fun fqdns(fqdns: List<Fqdn>) = fqdns(JsonField.of(fqdns))

        /**
         * Sets [Builder.fqdns] to an arbitrary JSON value.
         *
         * You should usually call [Builder.fqdns] with a well-typed `List<Fqdn>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun fqdns(fqdns: JsonField<List<Fqdn>>) = apply {
            this.fqdns = fqdns.map { it.toMutableList() }
        }

        /**
         * Adds a single [Fqdn] to [fqdns].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addFqdn(fqdn: Fqdn) = apply {
            fqdns =
                (fqdns ?: JsonField.of(mutableListOf())).also { checkKnown("fqdns", it).add(fqdn) }
        }

        fun inbound(inbound: UacInbound) = inbound(JsonField.of(inbound))

        /**
         * Sets [Builder.inbound] to an arbitrary JSON value.
         *
         * You should usually call [Builder.inbound] with a well-typed [UacInbound] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun inbound(inbound: JsonField<UacInbound>) = apply { this.inbound = inbound }

        /** Internal Telnyx-side settings for a UAC connection. */
        fun internalUacSettings(internalUacSettings: UacInternalSettings) =
            internalUacSettings(JsonField.of(internalUacSettings))

        /**
         * Sets [Builder.internalUacSettings] to an arbitrary JSON value.
         *
         * You should usually call [Builder.internalUacSettings] with a well-typed
         * [UacInternalSettings] value instead. This method is primarily for setting the field to an
         * undocumented or not yet supported value.
         */
        fun internalUacSettings(internalUacSettings: JsonField<UacInternalSettings>) = apply {
            this.internalUacSettings = internalUacSettings
        }

        /** The uuid of the push credential for Ios */
        fun iosPushCredentialId(iosPushCredentialId: String?) =
            iosPushCredentialId(JsonField.ofNullable(iosPushCredentialId))

        /**
         * Alias for calling [Builder.iosPushCredentialId] with `iosPushCredentialId.orElse(null)`.
         */
        fun iosPushCredentialId(iosPushCredentialId: Optional<String>) =
            iosPushCredentialId(iosPushCredentialId.getOrNull())

        /**
         * Sets [Builder.iosPushCredentialId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.iosPushCredentialId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun iosPushCredentialId(iosPushCredentialId: JsonField<String>) = apply {
            this.iosPushCredentialId = iosPushCredentialId
        }

        /**
         * Configuration options for Jitter Buffer. Enables Jitter Buffer for RTP streams of SIP
         * Trunking calls. The feature is off unless enabled. You may define min and max values in
         * msec for customized buffering behaviors. Larger values add latency but tolerate more
         * jitter, while smaller values reduce latency but are more sensitive to jitter and
         * reordering.
         */
        fun jitterBuffer(jitterBuffer: ConnectionJitterBuffer) =
            jitterBuffer(JsonField.of(jitterBuffer))

        /**
         * Sets [Builder.jitterBuffer] to an arbitrary JSON value.
         *
         * You should usually call [Builder.jitterBuffer] with a well-typed [ConnectionJitterBuffer]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun jitterBuffer(jitterBuffer: JsonField<ConnectionJitterBuffer>) = apply {
            this.jitterBuffer = jitterBuffer
        }

        /**
         * Controls when noise suppression is applied to calls. When set to 'inbound', noise
         * suppression is applied to incoming audio. When set to 'outbound', it's applied to
         * outgoing audio. When set to 'both', it's applied in both directions. When set to
         * 'disabled', noise suppression is turned off.
         */
        fun noiseSuppression(noiseSuppression: ConnectionNoiseSuppression) =
            noiseSuppression(JsonField.of(noiseSuppression))

        /**
         * Sets [Builder.noiseSuppression] to an arbitrary JSON value.
         *
         * You should usually call [Builder.noiseSuppression] with a well-typed
         * [ConnectionNoiseSuppression] value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
         */
        fun noiseSuppression(noiseSuppression: JsonField<ConnectionNoiseSuppression>) = apply {
            this.noiseSuppression = noiseSuppression
        }

        /**
         * Configuration options for noise suppression. These settings are stored regardless of the
         * noise_suppression value, but only take effect when noise_suppression is not 'disabled'.
         * If you disable noise suppression and later re-enable it, the previously configured
         * settings will be used.
         */
        fun noiseSuppressionDetails(noiseSuppressionDetails: ConnectionNoiseSuppressionDetails) =
            noiseSuppressionDetails(JsonField.of(noiseSuppressionDetails))

        /**
         * Sets [Builder.noiseSuppressionDetails] to an arbitrary JSON value.
         *
         * You should usually call [Builder.noiseSuppressionDetails] with a well-typed
         * [ConnectionNoiseSuppressionDetails] value instead. This method is primarily for setting
         * the field to an undocumented or not yet supported value.
         */
        fun noiseSuppressionDetails(
            noiseSuppressionDetails: JsonField<ConnectionNoiseSuppressionDetails>
        ) = apply { this.noiseSuppressionDetails = noiseSuppressionDetails }

        /**
         * Enable on-net T38 if you prefer the sender and receiver negotiating T38 directly if both
         * are on the Telnyx network. If this is disabled, Telnyx will be able to use T38 on just
         * one leg of the call depending on each leg's settings.
         */
        fun onnetT38PassthroughEnabled(onnetT38PassthroughEnabled: Boolean) =
            onnetT38PassthroughEnabled(JsonField.of(onnetT38PassthroughEnabled))

        /**
         * Sets [Builder.onnetT38PassthroughEnabled] to an arbitrary JSON value.
         *
         * You should usually call [Builder.onnetT38PassthroughEnabled] with a well-typed [Boolean]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun onnetT38PassthroughEnabled(onnetT38PassthroughEnabled: JsonField<Boolean>) = apply {
            this.onnetT38PassthroughEnabled = onnetT38PassthroughEnabled
        }

        fun outbound(outbound: UacOutbound) = outbound(JsonField.of(outbound))

        /**
         * Sets [Builder.outbound] to an arbitrary JSON value.
         *
         * You should usually call [Builder.outbound] with a well-typed [UacOutbound] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun outbound(outbound: JsonField<UacOutbound>) = apply { this.outbound = outbound }

        /**
         * The password to be used as part of the credentials. Must be 8 to 128 characters long. For
         * primary accounts created on or after September 8, 2026, this password is returned as
         * `********`. The password is returned in full on create, and on update only when that
         * update changed the password. Accounts created before September 8, 2026 are unaffected.
         */
        fun password(password: String) = password(JsonField.of(password))

        /**
         * Sets [Builder.password] to an arbitrary JSON value.
         *
         * You should usually call [Builder.password] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun password(password: JsonField<String>) = apply { this.password = password }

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

        /** The most recently known SIP registration status for this UAC connection. */
        fun registrationStatus(registrationStatus: String?) =
            registrationStatus(JsonField.ofNullable(registrationStatus))

        /**
         * Alias for calling [Builder.registrationStatus] with `registrationStatus.orElse(null)`.
         */
        fun registrationStatus(registrationStatus: Optional<String>) =
            registrationStatus(registrationStatus.getOrNull())

        /**
         * Sets [Builder.registrationStatus] to an arbitrary JSON value.
         *
         * You should usually call [Builder.registrationStatus] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun registrationStatus(registrationStatus: JsonField<String>) = apply {
            this.registrationStatus = registrationStatus
        }

        /** ISO 8601 formatted date indicating when the registration status was last updated. */
        fun registrationStatusUpdatedAt(registrationStatusUpdatedAt: String?) =
            registrationStatusUpdatedAt(JsonField.ofNullable(registrationStatusUpdatedAt))

        /**
         * Alias for calling [Builder.registrationStatusUpdatedAt] with
         * `registrationStatusUpdatedAt.orElse(null)`.
         */
        fun registrationStatusUpdatedAt(registrationStatusUpdatedAt: Optional<String>) =
            registrationStatusUpdatedAt(registrationStatusUpdatedAt.getOrNull())

        /**
         * Sets [Builder.registrationStatusUpdatedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.registrationStatusUpdatedAt] with a well-typed [String]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun registrationStatusUpdatedAt(registrationStatusUpdatedAt: JsonField<String>) = apply {
            this.registrationStatusUpdatedAt = registrationStatusUpdatedAt
        }

        fun rtcpSettings(rtcpSettings: ConnectionRtcpSettings) =
            rtcpSettings(JsonField.of(rtcpSettings))

        /**
         * Sets [Builder.rtcpSettings] to an arbitrary JSON value.
         *
         * You should usually call [Builder.rtcpSettings] with a well-typed [ConnectionRtcpSettings]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun rtcpSettings(rtcpSettings: JsonField<ConnectionRtcpSettings>) = apply {
            this.rtcpSettings = rtcpSettings
        }

        /**
         * This feature enables inbound SIP URI calls to your Credential Auth Connection. If enabled
         * for all (unrestricted) then anyone who calls the SIP URI <your-username>@telnyx.com will
         * be connected to your Connection. You can also choose to allow only calls that are
         * originated on any Connections under your account (internal).
         */
        fun sipUriCallingPreference(sipUriCallingPreference: SipUriCallingPreference) =
            sipUriCallingPreference(JsonField.of(sipUriCallingPreference))

        /**
         * Sets [Builder.sipUriCallingPreference] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sipUriCallingPreference] with a well-typed
         * [SipUriCallingPreference] value instead. This method is primarily for setting the field
         * to an undocumented or not yet supported value.
         */
        fun sipUriCallingPreference(sipUriCallingPreference: JsonField<SipUriCallingPreference>) =
            apply {
                this.sipUriCallingPreference = sipUriCallingPreference
            }

        /** Tags associated with the connection. */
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

        /** ISO-8601 formatted date indicating when the resource was updated. */
        fun updatedAt(updatedAt: String) = updatedAt(JsonField.of(updatedAt))

        /**
         * Sets [Builder.updatedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.updatedAt] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun updatedAt(updatedAt: JsonField<String>) = apply { this.updatedAt = updatedAt }

        /**
         * The user name to be used as part of the credentials. Must be 4-32 characters long and
         * alphanumeric values only (no spaces or special characters). At least one of the first 5
         * characters must be a letter.
         */
        fun userName(userName: String) = userName(JsonField.of(userName))

        /**
         * Sets [Builder.userName] to an arbitrary JSON value.
         *
         * You should usually call [Builder.userName] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun userName(userName: JsonField<String>) = apply { this.userName = userName }

        /** Determines which webhook format will be used, Telnyx API v1 or v2. */
        fun webhookApiVersion(webhookApiVersion: WebhookApiVersion) =
            webhookApiVersion(JsonField.of(webhookApiVersion))

        /**
         * Sets [Builder.webhookApiVersion] to an arbitrary JSON value.
         *
         * You should usually call [Builder.webhookApiVersion] with a well-typed [WebhookApiVersion]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun webhookApiVersion(webhookApiVersion: JsonField<WebhookApiVersion>) = apply {
            this.webhookApiVersion = webhookApiVersion
        }

        /**
         * The failover URL where webhooks related to this connection will be sent if sending to the
         * primary URL fails. Must include a scheme, such as 'https'.
         */
        fun webhookEventFailoverUrl(webhookEventFailoverUrl: String?) =
            webhookEventFailoverUrl(JsonField.ofNullable(webhookEventFailoverUrl))

        /**
         * Alias for calling [Builder.webhookEventFailoverUrl] with
         * `webhookEventFailoverUrl.orElse(null)`.
         */
        fun webhookEventFailoverUrl(webhookEventFailoverUrl: Optional<String>) =
            webhookEventFailoverUrl(webhookEventFailoverUrl.getOrNull())

        /**
         * Sets [Builder.webhookEventFailoverUrl] to an arbitrary JSON value.
         *
         * You should usually call [Builder.webhookEventFailoverUrl] with a well-typed [String]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun webhookEventFailoverUrl(webhookEventFailoverUrl: JsonField<String>) = apply {
            this.webhookEventFailoverUrl = webhookEventFailoverUrl
        }

        /**
         * The URL where webhooks related to this connection will be sent. Must include a scheme,
         * such as 'https'.
         */
        fun webhookEventUrl(webhookEventUrl: String) =
            webhookEventUrl(JsonField.of(webhookEventUrl))

        /**
         * Sets [Builder.webhookEventUrl] to an arbitrary JSON value.
         *
         * You should usually call [Builder.webhookEventUrl] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun webhookEventUrl(webhookEventUrl: JsonField<String>) = apply {
            this.webhookEventUrl = webhookEventUrl
        }

        /** Specifies how many seconds to wait before timing out a webhook. */
        fun webhookTimeoutSecs(webhookTimeoutSecs: Long?) =
            webhookTimeoutSecs(JsonField.ofNullable(webhookTimeoutSecs))

        /**
         * Alias for [Builder.webhookTimeoutSecs].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun webhookTimeoutSecs(webhookTimeoutSecs: Long) =
            webhookTimeoutSecs(webhookTimeoutSecs as Long?)

        /**
         * Alias for calling [Builder.webhookTimeoutSecs] with `webhookTimeoutSecs.orElse(null)`.
         */
        fun webhookTimeoutSecs(webhookTimeoutSecs: Optional<Long>) =
            webhookTimeoutSecs(webhookTimeoutSecs.getOrNull())

        /**
         * Sets [Builder.webhookTimeoutSecs] to an arbitrary JSON value.
         *
         * You should usually call [Builder.webhookTimeoutSecs] with a well-typed [Long] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun webhookTimeoutSecs(webhookTimeoutSecs: JsonField<Long>) = apply {
            this.webhookTimeoutSecs = webhookTimeoutSecs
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
         * Returns an immutable instance of [UacConnection].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): UacConnection =
            UacConnection(
                id,
                active,
                anchorsiteOverride,
                androidPushCredentialId,
                authentication,
                bridgeGenerateComfortNoiseOnCn,
                callCostInWebhooks,
                confirmBlindTransfer,
                connectionName,
                createdAt,
                defaultOnHoldComfortNoiseEnabled,
                dtmfType,
                encodeContactHeaderEnabled,
                encryptedMedia,
                externalUacSettings,
                fqdn,
                fqdnOutboundAuthentication,
                (fqdns ?: JsonMissing.of()).map { it.toImmutable() },
                inbound,
                internalUacSettings,
                iosPushCredentialId,
                jitterBuffer,
                noiseSuppression,
                noiseSuppressionDetails,
                onnetT38PassthroughEnabled,
                outbound,
                password,
                recordType,
                registrationStatus,
                registrationStatusUpdatedAt,
                rtcpSettings,
                sipUriCallingPreference,
                (tags ?: JsonMissing.of()).map { it.toImmutable() },
                updatedAt,
                userName,
                webhookApiVersion,
                webhookEventFailoverUrl,
                webhookEventUrl,
                webhookTimeoutSecs,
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
    fun validate(): UacConnection = apply {
        if (validated) {
            return@apply
        }

        id()
        active()
        anchorsiteOverride().ifPresent { it.validate() }
        androidPushCredentialId()
        authentication().ifPresent { it.validate() }
        bridgeGenerateComfortNoiseOnCn()
        callCostInWebhooks()
        confirmBlindTransfer()
        connectionName()
        createdAt()
        defaultOnHoldComfortNoiseEnabled()
        dtmfType().ifPresent { it.validate() }
        encodeContactHeaderEnabled()
        encryptedMedia().ifPresent { it.validate() }
        externalUacSettings().ifPresent { it.validate() }
        fqdn()
        fqdnOutboundAuthentication().ifPresent { it.validate() }
        fqdns().ifPresent { it.forEach { it.validate() } }
        inbound().ifPresent { it.validate() }
        internalUacSettings().ifPresent { it.validate() }
        iosPushCredentialId()
        jitterBuffer().ifPresent { it.validate() }
        noiseSuppression().ifPresent { it.validate() }
        noiseSuppressionDetails().ifPresent { it.validate() }
        onnetT38PassthroughEnabled()
        outbound().ifPresent { it.validate() }
        password()
        recordType()
        registrationStatus()
        registrationStatusUpdatedAt()
        rtcpSettings().ifPresent { it.validate() }
        sipUriCallingPreference().ifPresent { it.validate() }
        tags()
        updatedAt()
        userName()
        webhookApiVersion().ifPresent { it.validate() }
        webhookEventFailoverUrl()
        webhookEventUrl()
        webhookTimeoutSecs()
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
            (if (active.asKnown().isPresent) 1 else 0) +
            (anchorsiteOverride.asKnown().getOrNull()?.validity() ?: 0) +
            (if (androidPushCredentialId.asKnown().isPresent) 1 else 0) +
            (authentication.asKnown().getOrNull()?.validity() ?: 0) +
            (if (bridgeGenerateComfortNoiseOnCn.asKnown().isPresent) 1 else 0) +
            (if (callCostInWebhooks.asKnown().isPresent) 1 else 0) +
            (if (confirmBlindTransfer.asKnown().isPresent) 1 else 0) +
            (if (connectionName.asKnown().isPresent) 1 else 0) +
            (if (createdAt.asKnown().isPresent) 1 else 0) +
            (if (defaultOnHoldComfortNoiseEnabled.asKnown().isPresent) 1 else 0) +
            (dtmfType.asKnown().getOrNull()?.validity() ?: 0) +
            (if (encodeContactHeaderEnabled.asKnown().isPresent) 1 else 0) +
            (encryptedMedia.asKnown().getOrNull()?.validity() ?: 0) +
            (externalUacSettings.asKnown().getOrNull()?.validity() ?: 0) +
            (if (fqdn.asKnown().isPresent) 1 else 0) +
            (fqdnOutboundAuthentication.asKnown().getOrNull()?.validity() ?: 0) +
            (fqdns.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (inbound.asKnown().getOrNull()?.validity() ?: 0) +
            (internalUacSettings.asKnown().getOrNull()?.validity() ?: 0) +
            (if (iosPushCredentialId.asKnown().isPresent) 1 else 0) +
            (jitterBuffer.asKnown().getOrNull()?.validity() ?: 0) +
            (noiseSuppression.asKnown().getOrNull()?.validity() ?: 0) +
            (noiseSuppressionDetails.asKnown().getOrNull()?.validity() ?: 0) +
            (if (onnetT38PassthroughEnabled.asKnown().isPresent) 1 else 0) +
            (outbound.asKnown().getOrNull()?.validity() ?: 0) +
            (if (password.asKnown().isPresent) 1 else 0) +
            (if (recordType.asKnown().isPresent) 1 else 0) +
            (if (registrationStatus.asKnown().isPresent) 1 else 0) +
            (if (registrationStatusUpdatedAt.asKnown().isPresent) 1 else 0) +
            (rtcpSettings.asKnown().getOrNull()?.validity() ?: 0) +
            (sipUriCallingPreference.asKnown().getOrNull()?.validity() ?: 0) +
            (tags.asKnown().getOrNull()?.size ?: 0) +
            (if (updatedAt.asKnown().isPresent) 1 else 0) +
            (if (userName.asKnown().isPresent) 1 else 0) +
            (webhookApiVersion.asKnown().getOrNull()?.validity() ?: 0) +
            (if (webhookEventFailoverUrl.asKnown().isPresent) 1 else 0) +
            (if (webhookEventUrl.asKnown().isPresent) 1 else 0) +
            (if (webhookTimeoutSecs.asKnown().isPresent) 1 else 0)

    /** The authentication strategy used by this connection. */
    class Authentication @JsonCreator private constructor(private val value: JsonField<String>) :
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

            @JvmField val UAC_AUTHENTICATION = of("uac-authentication")

            @JvmStatic fun of(value: String) = Authentication(JsonField.of(value))
        }

        /** An enum containing [Authentication]'s known values. */
        enum class Known {
            UAC_AUTHENTICATION
        }

        /**
         * An enum containing [Authentication]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Authentication] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            UAC_AUTHENTICATION,
            /**
             * An enum member indicating that [Authentication] was instantiated with an unknown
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
                UAC_AUTHENTICATION -> Value.UAC_AUTHENTICATION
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
                UAC_AUTHENTICATION -> Known.UAC_AUTHENTICATION
                else -> throw TelnyxInvalidDataException("Unknown Authentication: $value")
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
        fun validate(): Authentication = apply {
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

            return other is Authentication && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /** The fixed outbound authentication mode used by UAC FQDN records. */
    class FqdnOutboundAuthentication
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

            @JvmField val CREDENTIAL_AUTHENTICATION = of("credential-authentication")

            @JvmStatic fun of(value: String) = FqdnOutboundAuthentication(JsonField.of(value))
        }

        /** An enum containing [FqdnOutboundAuthentication]'s known values. */
        enum class Known {
            CREDENTIAL_AUTHENTICATION
        }

        /**
         * An enum containing [FqdnOutboundAuthentication]'s known values, as well as an [_UNKNOWN]
         * member.
         *
         * An instance of [FqdnOutboundAuthentication] can contain an unknown value in a couple of
         * cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            CREDENTIAL_AUTHENTICATION,
            /**
             * An enum member indicating that [FqdnOutboundAuthentication] was instantiated with an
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
                CREDENTIAL_AUTHENTICATION -> Value.CREDENTIAL_AUTHENTICATION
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
                CREDENTIAL_AUTHENTICATION -> Known.CREDENTIAL_AUTHENTICATION
                else ->
                    throw TelnyxInvalidDataException("Unknown FqdnOutboundAuthentication: $value")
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
        fun validate(): FqdnOutboundAuthentication = apply {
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

            return other is FqdnOutboundAuthentication && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /**
     * This feature enables inbound SIP URI calls to your Credential Auth Connection. If enabled for
     * all (unrestricted) then anyone who calls the SIP URI <your-username>@telnyx.com will be
     * connected to your Connection. You can also choose to allow only calls that are originated on
     * any Connections under your account (internal).
     */
    class SipUriCallingPreference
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

            @JvmField val UNRESTRICTED = of("unrestricted")

            @JvmField val INTERNAL = of("internal")

            @JvmStatic fun of(value: String) = SipUriCallingPreference(JsonField.of(value))
        }

        /** An enum containing [SipUriCallingPreference]'s known values. */
        enum class Known {
            DISABLED,
            UNRESTRICTED,
            INTERNAL,
        }

        /**
         * An enum containing [SipUriCallingPreference]'s known values, as well as an [_UNKNOWN]
         * member.
         *
         * An instance of [SipUriCallingPreference] can contain an unknown value in a couple of
         * cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            DISABLED,
            UNRESTRICTED,
            INTERNAL,
            /**
             * An enum member indicating that [SipUriCallingPreference] was instantiated with an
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
                UNRESTRICTED -> Value.UNRESTRICTED
                INTERNAL -> Value.INTERNAL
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
                UNRESTRICTED -> Known.UNRESTRICTED
                INTERNAL -> Known.INTERNAL
                else -> throw TelnyxInvalidDataException("Unknown SipUriCallingPreference: $value")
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
        fun validate(): SipUriCallingPreference = apply {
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

            return other is SipUriCallingPreference && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /** Determines which webhook format will be used, Telnyx API v1 or v2. */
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

            @JvmStatic fun of(value: String) = WebhookApiVersion(JsonField.of(value))
        }

        /** An enum containing [WebhookApiVersion]'s known values. */
        enum class Known {
            V1,
            V2,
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

        return other is UacConnection &&
            id == other.id &&
            active == other.active &&
            anchorsiteOverride == other.anchorsiteOverride &&
            androidPushCredentialId == other.androidPushCredentialId &&
            authentication == other.authentication &&
            bridgeGenerateComfortNoiseOnCn == other.bridgeGenerateComfortNoiseOnCn &&
            callCostInWebhooks == other.callCostInWebhooks &&
            confirmBlindTransfer == other.confirmBlindTransfer &&
            connectionName == other.connectionName &&
            createdAt == other.createdAt &&
            defaultOnHoldComfortNoiseEnabled == other.defaultOnHoldComfortNoiseEnabled &&
            dtmfType == other.dtmfType &&
            encodeContactHeaderEnabled == other.encodeContactHeaderEnabled &&
            encryptedMedia == other.encryptedMedia &&
            externalUacSettings == other.externalUacSettings &&
            fqdn == other.fqdn &&
            fqdnOutboundAuthentication == other.fqdnOutboundAuthentication &&
            fqdns == other.fqdns &&
            inbound == other.inbound &&
            internalUacSettings == other.internalUacSettings &&
            iosPushCredentialId == other.iosPushCredentialId &&
            jitterBuffer == other.jitterBuffer &&
            noiseSuppression == other.noiseSuppression &&
            noiseSuppressionDetails == other.noiseSuppressionDetails &&
            onnetT38PassthroughEnabled == other.onnetT38PassthroughEnabled &&
            outbound == other.outbound &&
            password == other.password &&
            recordType == other.recordType &&
            registrationStatus == other.registrationStatus &&
            registrationStatusUpdatedAt == other.registrationStatusUpdatedAt &&
            rtcpSettings == other.rtcpSettings &&
            sipUriCallingPreference == other.sipUriCallingPreference &&
            tags == other.tags &&
            updatedAt == other.updatedAt &&
            userName == other.userName &&
            webhookApiVersion == other.webhookApiVersion &&
            webhookEventFailoverUrl == other.webhookEventFailoverUrl &&
            webhookEventUrl == other.webhookEventUrl &&
            webhookTimeoutSecs == other.webhookTimeoutSecs &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            active,
            anchorsiteOverride,
            androidPushCredentialId,
            authentication,
            bridgeGenerateComfortNoiseOnCn,
            callCostInWebhooks,
            confirmBlindTransfer,
            connectionName,
            createdAt,
            defaultOnHoldComfortNoiseEnabled,
            dtmfType,
            encodeContactHeaderEnabled,
            encryptedMedia,
            externalUacSettings,
            fqdn,
            fqdnOutboundAuthentication,
            fqdns,
            inbound,
            internalUacSettings,
            iosPushCredentialId,
            jitterBuffer,
            noiseSuppression,
            noiseSuppressionDetails,
            onnetT38PassthroughEnabled,
            outbound,
            password,
            recordType,
            registrationStatus,
            registrationStatusUpdatedAt,
            rtcpSettings,
            sipUriCallingPreference,
            tags,
            updatedAt,
            userName,
            webhookApiVersion,
            webhookEventFailoverUrl,
            webhookEventUrl,
            webhookTimeoutSecs,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "UacConnection{id=$id, active=$active, anchorsiteOverride=$anchorsiteOverride, androidPushCredentialId=$androidPushCredentialId, authentication=$authentication, bridgeGenerateComfortNoiseOnCn=$bridgeGenerateComfortNoiseOnCn, callCostInWebhooks=$callCostInWebhooks, confirmBlindTransfer=$confirmBlindTransfer, connectionName=$connectionName, createdAt=$createdAt, defaultOnHoldComfortNoiseEnabled=$defaultOnHoldComfortNoiseEnabled, dtmfType=$dtmfType, encodeContactHeaderEnabled=$encodeContactHeaderEnabled, encryptedMedia=$encryptedMedia, externalUacSettings=$externalUacSettings, fqdn=$fqdn, fqdnOutboundAuthentication=$fqdnOutboundAuthentication, fqdns=$fqdns, inbound=$inbound, internalUacSettings=$internalUacSettings, iosPushCredentialId=$iosPushCredentialId, jitterBuffer=$jitterBuffer, noiseSuppression=$noiseSuppression, noiseSuppressionDetails=$noiseSuppressionDetails, onnetT38PassthroughEnabled=$onnetT38PassthroughEnabled, outbound=$outbound, password=$password, recordType=$recordType, registrationStatus=$registrationStatus, registrationStatusUpdatedAt=$registrationStatusUpdatedAt, rtcpSettings=$rtcpSettings, sipUriCallingPreference=$sipUriCallingPreference, tags=$tags, updatedAt=$updatedAt, userName=$userName, webhookApiVersion=$webhookApiVersion, webhookEventFailoverUrl=$webhookEventFailoverUrl, webhookEventUrl=$webhookEventUrl, webhookTimeoutSecs=$webhookTimeoutSecs, additionalProperties=$additionalProperties}"
}
