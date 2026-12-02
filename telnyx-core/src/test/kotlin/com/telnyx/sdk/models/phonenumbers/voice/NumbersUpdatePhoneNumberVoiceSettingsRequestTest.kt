// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.phonenumbers.voice

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class NumbersUpdatePhoneNumberVoiceSettingsRequestTest {

    @Test
    fun create() {
        val numbersUpdatePhoneNumberVoiceSettingsRequest =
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
                        .inboundCallRecordingFormat(CallRecording.InboundCallRecordingFormat.WAV)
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
                    NumbersUpdatePhoneNumberVoiceSettingsRequest.UsagePaymentMethod.PAY_PER_MINUTE
                )
                .build()

        assertThat(numbersUpdatePhoneNumberVoiceSettingsRequest.callForwarding())
            .contains(
                CallForwarding.builder()
                    .callForwardingEnabled(true)
                    .forwardingType(CallForwarding.ForwardingType.ALWAYS)
                    .forwardsTo("+13035559123")
                    .build()
            )
        assertThat(numbersUpdatePhoneNumberVoiceSettingsRequest.callRecording())
            .contains(
                CallRecording.builder()
                    .inboundCallRecordingChannels(CallRecording.InboundCallRecordingChannels.SINGLE)
                    .inboundCallRecordingEnabled(true)
                    .inboundCallRecordingFormat(CallRecording.InboundCallRecordingFormat.WAV)
                    .build()
            )
        assertThat(numbersUpdatePhoneNumberVoiceSettingsRequest.callerIdNameEnabled())
            .contains(true)
        assertThat(numbersUpdatePhoneNumberVoiceSettingsRequest.callerIdNameLookupTier())
            .contains(NumbersUpdatePhoneNumberVoiceSettingsRequest.CallerIdNameLookupTier.ENHANCED)
        assertThat(numbersUpdatePhoneNumberVoiceSettingsRequest.cnamListing())
            .contains(
                NumbersCnamListing.builder()
                    .cnamListingDetails("example")
                    .cnamListingEnabled(true)
                    .build()
            )
        assertThat(numbersUpdatePhoneNumberVoiceSettingsRequest.inboundCallScreening())
            .contains(NumbersUpdatePhoneNumberVoiceSettingsRequest.InboundCallScreening.DISABLED)
        assertThat(numbersUpdatePhoneNumberVoiceSettingsRequest.mediaFeatures())
            .contains(
                MediaFeatures.builder()
                    .acceptAnyRtpPacketsEnabled(true)
                    .rtpAutoAdjustEnabled(true)
                    .t38FaxGatewayEnabled(true)
                    .build()
            )
        assertThat(numbersUpdatePhoneNumberVoiceSettingsRequest.techPrefixEnabled()).contains(true)
        assertThat(numbersUpdatePhoneNumberVoiceSettingsRequest.translatedNumber())
            .contains("+13035559999")
        assertThat(numbersUpdatePhoneNumberVoiceSettingsRequest.usagePaymentMethod())
            .contains(
                NumbersUpdatePhoneNumberVoiceSettingsRequest.UsagePaymentMethod.PAY_PER_MINUTE
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val numbersUpdatePhoneNumberVoiceSettingsRequest =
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
                        .inboundCallRecordingFormat(CallRecording.InboundCallRecordingFormat.WAV)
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
                    NumbersUpdatePhoneNumberVoiceSettingsRequest.UsagePaymentMethod.PAY_PER_MINUTE
                )
                .build()

        val roundtrippedNumbersUpdatePhoneNumberVoiceSettingsRequest =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(numbersUpdatePhoneNumberVoiceSettingsRequest),
                jacksonTypeRef<NumbersUpdatePhoneNumberVoiceSettingsRequest>(),
            )

        assertThat(roundtrippedNumbersUpdatePhoneNumberVoiceSettingsRequest)
            .isEqualTo(numbersUpdatePhoneNumberVoiceSettingsRequest)
    }
}
