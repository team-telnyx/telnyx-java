// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.fqdnconnections

import com.telnyx.sdk.models.ConnectionJitterBuffer
import com.telnyx.sdk.models.ConnectionNoiseSuppressionDetails
import com.telnyx.sdk.models.credentialconnections.AnchorsiteOverride
import com.telnyx.sdk.models.credentialconnections.ConnectionNoiseSuppression
import com.telnyx.sdk.models.credentialconnections.ConnectionRtcpSettings
import com.telnyx.sdk.models.credentialconnections.DtmfType
import com.telnyx.sdk.models.credentialconnections.EncryptedMedia
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class FqdnConnectionUpdateParamsTest {

    @Test
    fun create() {
        FqdnConnectionUpdateParams.builder()
            .id("1293384261075731499")
            .active(true)
            .anchorsiteOverride(AnchorsiteOverride.LATENCY)
            .androidPushCredentialId("06b09dfd-7154-4980-8b75-cebf7a9d4f8e")
            .bridgeGenerateComfortNoiseOnCn(false)
            .callCostInWebhooks(true)
            .confirmBlindTransfer(false)
            .connectionName("string")
            .conversationPersistence(true)
            .defaultOnHoldComfortNoiseEnabled(true)
            .dtmfType(DtmfType.RFC_2833)
            .encodeContactHeaderEnabled(true)
            .encryptedMedia(EncryptedMedia.SRTP)
            .inbound(
                InboundFqdn.builder()
                    .aniNumberFormat(InboundFqdn.AniNumberFormat.PLUS_E_164)
                    .channelLimit(10L)
                    .addCodec("G722")
                    .defaultPrimaryFqdnId("1293384261075731497")
                    .defaultRoutingMethod(InboundFqdn.DefaultRoutingMethod.SEQUENTIAL)
                    .defaultSecondaryFqdnId("1293384261075731498")
                    .defaultTertiaryFqdnId("1293384261075731499")
                    .dnisNumberFormat(InboundFqdn.DnisNumberFormat.PLUS_E164)
                    .generateRingbackTone(true)
                    .isupHeadersEnabled(true)
                    .prackEnabled(true)
                    .shakenStirEnabled(true)
                    .sipCompactHeadersEnabled(true)
                    .sipRegion(InboundFqdn.SipRegion.US)
                    .sipSubdomain("string")
                    .sipSubdomainReceiveSettings(
                        InboundFqdn.SipSubdomainReceiveSettings.ONLY_MY_CONNECTIONS
                    )
                    .timeout1xxSecs(10L)
                    .timeout2xxSecs(10L)
                    .build()
            )
            .iosPushCredentialId("ec0c8e5d-439e-4620-a0c1-9d9c8d02a836")
            .jitterBuffer(
                ConnectionJitterBuffer.builder()
                    .enableJitterBuffer(true)
                    .jitterbufferMsecMax(200L)
                    .jitterbufferMsecMin(60L)
                    .build()
            )
            .noiseSuppression(ConnectionNoiseSuppression.BOTH)
            .noiseSuppressionDetails(
                ConnectionNoiseSuppressionDetails.builder()
                    .attenuationLimit(80L)
                    .engine(ConnectionNoiseSuppressionDetails.Engine.DEEP_FILTER_NET)
                    .build()
            )
            .onnetT38PassthroughEnabled(true)
            .outbound(
                OutboundFqdn.builder()
                    .aniOverride("ani_override")
                    .aniOverrideType(OutboundFqdn.AniOverrideType.NORMAL)
                    .callParkingEnabled(true)
                    .channelLimit(0L)
                    .encryptedMedia(EncryptedMedia.SRTP)
                    .generateRingbackTone(true)
                    .instantRingbackEnabled(true)
                    .ipAuthenticationMethod(
                        OutboundFqdn.IpAuthenticationMethod.CREDENTIAL_AUTHENTICATION
                    )
                    .ipAuthenticationToken("ip_authentication_token")
                    .localization("US")
                    .outboundVoiceProfileId("1293384261075731499")
                    .t38ReinviteSource(OutboundFqdn.T38ReinviteSource.TELNYX)
                    .techPrefix("tech_prefix")
                    .timeout1xxSecs(1L)
                    .timeout2xxSecs(1L)
                    .build()
            )
            .rtcpSettings(
                ConnectionRtcpSettings.builder()
                    .captureEnabled(true)
                    .port(ConnectionRtcpSettings.Port.RTCP_MUX)
                    .reportFrequencySecs(10L)
                    .build()
            )
            .addTag("tag1")
            .addTag("tag2")
            .transferCallerId(FqdnConnectionUpdateParams.TransferCallerId.FROM_TRANSFEREE)
            .transportProtocol(TransportProtocol.TLS)
            .webhookApiVersion(WebhookApiVersion.V1)
            .webhookEventFailoverUrl("https://failover.example.com")
            .webhookEventUrl("https://example.com")
            .webhookTimeoutSecs(25L)
            .build()
    }

    @Test
    fun pathParams() {
        val params = FqdnConnectionUpdateParams.builder().id("1293384261075731499").build()

        assertThat(params._pathParam(0)).isEqualTo("1293384261075731499")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            FqdnConnectionUpdateParams.builder()
                .id("1293384261075731499")
                .active(true)
                .anchorsiteOverride(AnchorsiteOverride.LATENCY)
                .androidPushCredentialId("06b09dfd-7154-4980-8b75-cebf7a9d4f8e")
                .bridgeGenerateComfortNoiseOnCn(false)
                .callCostInWebhooks(true)
                .confirmBlindTransfer(false)
                .connectionName("string")
                .conversationPersistence(true)
                .defaultOnHoldComfortNoiseEnabled(true)
                .dtmfType(DtmfType.RFC_2833)
                .encodeContactHeaderEnabled(true)
                .encryptedMedia(EncryptedMedia.SRTP)
                .inbound(
                    InboundFqdn.builder()
                        .aniNumberFormat(InboundFqdn.AniNumberFormat.PLUS_E_164)
                        .channelLimit(10L)
                        .addCodec("G722")
                        .defaultPrimaryFqdnId("1293384261075731497")
                        .defaultRoutingMethod(InboundFqdn.DefaultRoutingMethod.SEQUENTIAL)
                        .defaultSecondaryFqdnId("1293384261075731498")
                        .defaultTertiaryFqdnId("1293384261075731499")
                        .dnisNumberFormat(InboundFqdn.DnisNumberFormat.PLUS_E164)
                        .generateRingbackTone(true)
                        .isupHeadersEnabled(true)
                        .prackEnabled(true)
                        .shakenStirEnabled(true)
                        .sipCompactHeadersEnabled(true)
                        .sipRegion(InboundFqdn.SipRegion.US)
                        .sipSubdomain("string")
                        .sipSubdomainReceiveSettings(
                            InboundFqdn.SipSubdomainReceiveSettings.ONLY_MY_CONNECTIONS
                        )
                        .timeout1xxSecs(10L)
                        .timeout2xxSecs(10L)
                        .build()
                )
                .iosPushCredentialId("ec0c8e5d-439e-4620-a0c1-9d9c8d02a836")
                .jitterBuffer(
                    ConnectionJitterBuffer.builder()
                        .enableJitterBuffer(true)
                        .jitterbufferMsecMax(200L)
                        .jitterbufferMsecMin(60L)
                        .build()
                )
                .noiseSuppression(ConnectionNoiseSuppression.BOTH)
                .noiseSuppressionDetails(
                    ConnectionNoiseSuppressionDetails.builder()
                        .attenuationLimit(80L)
                        .engine(ConnectionNoiseSuppressionDetails.Engine.DEEP_FILTER_NET)
                        .build()
                )
                .onnetT38PassthroughEnabled(true)
                .outbound(
                    OutboundFqdn.builder()
                        .aniOverride("ani_override")
                        .aniOverrideType(OutboundFqdn.AniOverrideType.NORMAL)
                        .callParkingEnabled(true)
                        .channelLimit(0L)
                        .encryptedMedia(EncryptedMedia.SRTP)
                        .generateRingbackTone(true)
                        .instantRingbackEnabled(true)
                        .ipAuthenticationMethod(
                            OutboundFqdn.IpAuthenticationMethod.CREDENTIAL_AUTHENTICATION
                        )
                        .ipAuthenticationToken("ip_authentication_token")
                        .localization("US")
                        .outboundVoiceProfileId("1293384261075731499")
                        .t38ReinviteSource(OutboundFqdn.T38ReinviteSource.TELNYX)
                        .techPrefix("tech_prefix")
                        .timeout1xxSecs(1L)
                        .timeout2xxSecs(1L)
                        .build()
                )
                .rtcpSettings(
                    ConnectionRtcpSettings.builder()
                        .captureEnabled(true)
                        .port(ConnectionRtcpSettings.Port.RTCP_MUX)
                        .reportFrequencySecs(10L)
                        .build()
                )
                .addTag("tag1")
                .addTag("tag2")
                .transferCallerId(FqdnConnectionUpdateParams.TransferCallerId.FROM_TRANSFEREE)
                .transportProtocol(TransportProtocol.TLS)
                .webhookApiVersion(WebhookApiVersion.V1)
                .webhookEventFailoverUrl("https://failover.example.com")
                .webhookEventUrl("https://example.com")
                .webhookTimeoutSecs(25L)
                .build()

        val body = params._body()

        assertThat(body.active()).contains(true)
        assertThat(body.anchorsiteOverride()).contains(AnchorsiteOverride.LATENCY)
        assertThat(body.androidPushCredentialId()).contains("06b09dfd-7154-4980-8b75-cebf7a9d4f8e")
        assertThat(body.bridgeGenerateComfortNoiseOnCn()).contains(false)
        assertThat(body.callCostInWebhooks()).contains(true)
        assertThat(body.confirmBlindTransfer()).contains(false)
        assertThat(body.connectionName()).contains("string")
        assertThat(body.conversationPersistence()).contains(true)
        assertThat(body.defaultOnHoldComfortNoiseEnabled()).contains(true)
        assertThat(body.dtmfType()).contains(DtmfType.RFC_2833)
        assertThat(body.encodeContactHeaderEnabled()).contains(true)
        assertThat(body.encryptedMedia()).contains(EncryptedMedia.SRTP)
        assertThat(body.inbound())
            .contains(
                InboundFqdn.builder()
                    .aniNumberFormat(InboundFqdn.AniNumberFormat.PLUS_E_164)
                    .channelLimit(10L)
                    .addCodec("G722")
                    .defaultPrimaryFqdnId("1293384261075731497")
                    .defaultRoutingMethod(InboundFqdn.DefaultRoutingMethod.SEQUENTIAL)
                    .defaultSecondaryFqdnId("1293384261075731498")
                    .defaultTertiaryFqdnId("1293384261075731499")
                    .dnisNumberFormat(InboundFqdn.DnisNumberFormat.PLUS_E164)
                    .generateRingbackTone(true)
                    .isupHeadersEnabled(true)
                    .prackEnabled(true)
                    .shakenStirEnabled(true)
                    .sipCompactHeadersEnabled(true)
                    .sipRegion(InboundFqdn.SipRegion.US)
                    .sipSubdomain("string")
                    .sipSubdomainReceiveSettings(
                        InboundFqdn.SipSubdomainReceiveSettings.ONLY_MY_CONNECTIONS
                    )
                    .timeout1xxSecs(10L)
                    .timeout2xxSecs(10L)
                    .build()
            )
        assertThat(body.iosPushCredentialId()).contains("ec0c8e5d-439e-4620-a0c1-9d9c8d02a836")
        assertThat(body.jitterBuffer())
            .contains(
                ConnectionJitterBuffer.builder()
                    .enableJitterBuffer(true)
                    .jitterbufferMsecMax(200L)
                    .jitterbufferMsecMin(60L)
                    .build()
            )
        assertThat(body.noiseSuppression()).contains(ConnectionNoiseSuppression.BOTH)
        assertThat(body.noiseSuppressionDetails())
            .contains(
                ConnectionNoiseSuppressionDetails.builder()
                    .attenuationLimit(80L)
                    .engine(ConnectionNoiseSuppressionDetails.Engine.DEEP_FILTER_NET)
                    .build()
            )
        assertThat(body.onnetT38PassthroughEnabled()).contains(true)
        assertThat(body.outbound())
            .contains(
                OutboundFqdn.builder()
                    .aniOverride("ani_override")
                    .aniOverrideType(OutboundFqdn.AniOverrideType.NORMAL)
                    .callParkingEnabled(true)
                    .channelLimit(0L)
                    .encryptedMedia(EncryptedMedia.SRTP)
                    .generateRingbackTone(true)
                    .instantRingbackEnabled(true)
                    .ipAuthenticationMethod(
                        OutboundFqdn.IpAuthenticationMethod.CREDENTIAL_AUTHENTICATION
                    )
                    .ipAuthenticationToken("ip_authentication_token")
                    .localization("US")
                    .outboundVoiceProfileId("1293384261075731499")
                    .t38ReinviteSource(OutboundFqdn.T38ReinviteSource.TELNYX)
                    .techPrefix("tech_prefix")
                    .timeout1xxSecs(1L)
                    .timeout2xxSecs(1L)
                    .build()
            )
        assertThat(body.rtcpSettings())
            .contains(
                ConnectionRtcpSettings.builder()
                    .captureEnabled(true)
                    .port(ConnectionRtcpSettings.Port.RTCP_MUX)
                    .reportFrequencySecs(10L)
                    .build()
            )
        assertThat(body.tags().getOrNull()).containsExactly("tag1", "tag2")
        assertThat(body.transferCallerId())
            .contains(FqdnConnectionUpdateParams.TransferCallerId.FROM_TRANSFEREE)
        assertThat(body.transportProtocol()).contains(TransportProtocol.TLS)
        assertThat(body.webhookApiVersion()).contains(WebhookApiVersion.V1)
        assertThat(body.webhookEventFailoverUrl()).contains("https://failover.example.com")
        assertThat(body.webhookEventUrl()).contains("https://example.com")
        assertThat(body.webhookTimeoutSecs()).contains(25L)
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = FqdnConnectionUpdateParams.builder().id("1293384261075731499").build()

        val body = params._body()
    }
}
