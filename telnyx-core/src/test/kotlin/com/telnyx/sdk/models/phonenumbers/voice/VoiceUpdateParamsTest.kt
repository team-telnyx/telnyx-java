// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.phonenumbers.voice

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class VoiceUpdateParamsTest {

    @Test
    fun create() {
        VoiceUpdateParams.builder()
            .id("1293384261075731499")
            .numbersUpdatePhoneNumberVoiceSettingsRequest(
                NumbersUpdatePhoneNumberVoiceSettingsRequest.builder()
                    .callForwarding(
                        CallForwarding.builder()
                            .callForwardingEnabled(true)
                            .forwardingType(CallForwarding.ForwardingType.ALWAYS)
                            .forwardsTo("+13035559123")
                            .build()
                    )
                    .callRecording(
                        CallRecording.builder()
                            .inboundCallRecordingChannels(
                                CallRecording.InboundCallRecordingChannels.SINGLE
                            )
                            .inboundCallRecordingEnabled(true)
                            .inboundCallRecordingFormat(
                                CallRecording.InboundCallRecordingFormat.WAV
                            )
                            .build()
                    )
                    .callerIdNameEnabled(true)
                    .callerIdNameLookupTier(
                        NumbersUpdatePhoneNumberVoiceSettingsRequest.CallerIdNameLookupTier.ENHANCED
                    )
                    .cnamListing(
                        NumbersCnamListing.builder()
                            .cnamListingDetails("example")
                            .cnamListingEnabled(true)
                            .build()
                    )
                    .inboundCallScreening(
                        NumbersUpdatePhoneNumberVoiceSettingsRequest.InboundCallScreening.DISABLED
                    )
                    .mediaFeatures(
                        MediaFeatures.builder()
                            .acceptAnyRtpPacketsEnabled(true)
                            .rtpAutoAdjustEnabled(true)
                            .t38FaxGatewayEnabled(true)
                            .build()
                    )
                    .techPrefixEnabled(true)
                    .translatedNumber("+13035559999")
                    .usagePaymentMethod(
                        NumbersUpdatePhoneNumberVoiceSettingsRequest.UsagePaymentMethod
                            .PAY_PER_MINUTE
                    )
                    .build()
            )
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            VoiceUpdateParams.builder()
                .id("1293384261075731499")
                .numbersUpdatePhoneNumberVoiceSettingsRequest(
                    NumbersUpdatePhoneNumberVoiceSettingsRequest.builder().build()
                )
                .build()

        assertThat(params._pathParam(0)).isEqualTo("1293384261075731499")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            VoiceUpdateParams.builder()
                .id("1293384261075731499")
                .numbersUpdatePhoneNumberVoiceSettingsRequest(
                    NumbersUpdatePhoneNumberVoiceSettingsRequest.builder()
                        .callForwarding(
                            CallForwarding.builder()
                                .callForwardingEnabled(true)
                                .forwardingType(CallForwarding.ForwardingType.ALWAYS)
                                .forwardsTo("+13035559123")
                                .build()
                        )
                        .callRecording(
                            CallRecording.builder()
                                .inboundCallRecordingChannels(
                                    CallRecording.InboundCallRecordingChannels.SINGLE
                                )
                                .inboundCallRecordingEnabled(true)
                                .inboundCallRecordingFormat(
                                    CallRecording.InboundCallRecordingFormat.WAV
                                )
                                .build()
                        )
                        .callerIdNameEnabled(true)
                        .callerIdNameLookupTier(
                            NumbersUpdatePhoneNumberVoiceSettingsRequest.CallerIdNameLookupTier
                                .ENHANCED
                        )
                        .cnamListing(
                            NumbersCnamListing.builder()
                                .cnamListingDetails("example")
                                .cnamListingEnabled(true)
                                .build()
                        )
                        .inboundCallScreening(
                            NumbersUpdatePhoneNumberVoiceSettingsRequest.InboundCallScreening
                                .DISABLED
                        )
                        .mediaFeatures(
                            MediaFeatures.builder()
                                .acceptAnyRtpPacketsEnabled(true)
                                .rtpAutoAdjustEnabled(true)
                                .t38FaxGatewayEnabled(true)
                                .build()
                        )
                        .techPrefixEnabled(true)
                        .translatedNumber("+13035559999")
                        .usagePaymentMethod(
                            NumbersUpdatePhoneNumberVoiceSettingsRequest.UsagePaymentMethod
                                .PAY_PER_MINUTE
                        )
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body)
            .isEqualTo(
                NumbersUpdatePhoneNumberVoiceSettingsRequest.builder()
                    .callForwarding(
                        CallForwarding.builder()
                            .callForwardingEnabled(true)
                            .forwardingType(CallForwarding.ForwardingType.ALWAYS)
                            .forwardsTo("+13035559123")
                            .build()
                    )
                    .callRecording(
                        CallRecording.builder()
                            .inboundCallRecordingChannels(
                                CallRecording.InboundCallRecordingChannels.SINGLE
                            )
                            .inboundCallRecordingEnabled(true)
                            .inboundCallRecordingFormat(
                                CallRecording.InboundCallRecordingFormat.WAV
                            )
                            .build()
                    )
                    .callerIdNameEnabled(true)
                    .callerIdNameLookupTier(
                        NumbersUpdatePhoneNumberVoiceSettingsRequest.CallerIdNameLookupTier.ENHANCED
                    )
                    .cnamListing(
                        NumbersCnamListing.builder()
                            .cnamListingDetails("example")
                            .cnamListingEnabled(true)
                            .build()
                    )
                    .inboundCallScreening(
                        NumbersUpdatePhoneNumberVoiceSettingsRequest.InboundCallScreening.DISABLED
                    )
                    .mediaFeatures(
                        MediaFeatures.builder()
                            .acceptAnyRtpPacketsEnabled(true)
                            .rtpAutoAdjustEnabled(true)
                            .t38FaxGatewayEnabled(true)
                            .build()
                    )
                    .techPrefixEnabled(true)
                    .translatedNumber("+13035559999")
                    .usagePaymentMethod(
                        NumbersUpdatePhoneNumberVoiceSettingsRequest.UsagePaymentMethod
                            .PAY_PER_MINUTE
                    )
                    .build()
            )
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            VoiceUpdateParams.builder()
                .id("1293384261075731499")
                .numbersUpdatePhoneNumberVoiceSettingsRequest(
                    NumbersUpdatePhoneNumberVoiceSettingsRequest.builder().build()
                )
                .build()

        val body = params._body()

        assertThat(body).isEqualTo(NumbersUpdatePhoneNumberVoiceSettingsRequest.builder().build())
    }
}
