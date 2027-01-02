// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.phonenumbers.actions

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import com.telnyx.sdk.models.phonenumbers.voice.CallForwarding
import com.telnyx.sdk.models.phonenumbers.voice.CallRecording
import com.telnyx.sdk.models.phonenumbers.voice.MediaFeatures
import com.telnyx.sdk.models.phonenumbers.voice.NumbersCnamListing
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class NumbersPhoneNumberWithVoiceSettingsTest {

    @Test
    fun create() {
        val numbersPhoneNumberWithVoiceSettings =
            NumbersPhoneNumberWithVoiceSettings.builder()
                .id("1293384261075731499")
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
                    NumbersPhoneNumberWithVoiceSettings.CallerIdNameLookupTier.ENHANCED
                )
                .cnamListing(
                    NumbersCnamListing.builder()
                        .cnamListingDetails("example")
                        .cnamListingEnabled(true)
                        .build()
                )
                .connectionId("1d0e6cb8-8668-462e-94c6-49ae0f0ed48b")
                .customerReference("customer-reference")
                .emergency(
                    NumbersPhoneNumberWithVoiceSettings.Emergency.builder()
                        .emergencyAddressId("1315261609962112019")
                        .emergencyEnabled(true)
                        .emergencyStatus(
                            NumbersPhoneNumberWithVoiceSettings.Emergency.EmergencyStatus.ACTIVE
                        )
                        .pidfloMimeEnabled(true)
                        .build()
                )
                .inboundCallScreening(
                    NumbersPhoneNumberWithVoiceSettings.InboundCallScreening.DISABLED
                )
                .mediaFeatures(
                    MediaFeatures.builder()
                        .acceptAnyRtpPacketsEnabled(true)
                        .rtpAutoAdjustEnabled(true)
                        .t38FaxGatewayEnabled(true)
                        .build()
                )
                .phoneNumber("+13035551234")
                .recordType("voice_settings")
                .techPrefixEnabled(false)
                .translatedNumber("+13035559999")
                .usagePaymentMethod(
                    NumbersPhoneNumberWithVoiceSettings.UsagePaymentMethod.PAY_PER_MINUTE
                )
                .build()

        assertThat(numbersPhoneNumberWithVoiceSettings.id()).contains("1293384261075731499")
        assertThat(numbersPhoneNumberWithVoiceSettings.callForwarding())
            .contains(
                CallForwarding.builder()
                    .callForwardingEnabled(true)
                    .forwardingType(CallForwarding.ForwardingType.ALWAYS)
                    .forwardsTo("+13035559123")
                    .build()
            )
        assertThat(numbersPhoneNumberWithVoiceSettings.callRecording())
            .contains(
                CallRecording.builder()
                    .inboundCallRecordingChannels(CallRecording.InboundCallRecordingChannels.SINGLE)
                    .inboundCallRecordingEnabled(true)
                    .inboundCallRecordingFormat(CallRecording.InboundCallRecordingFormat.WAV)
                    .build()
            )
        assertThat(numbersPhoneNumberWithVoiceSettings.callerIdNameEnabled()).contains(true)
        assertThat(numbersPhoneNumberWithVoiceSettings.callerIdNameLookupTier())
            .contains(NumbersPhoneNumberWithVoiceSettings.CallerIdNameLookupTier.ENHANCED)
        assertThat(numbersPhoneNumberWithVoiceSettings.cnamListing())
            .contains(
                NumbersCnamListing.builder()
                    .cnamListingDetails("example")
                    .cnamListingEnabled(true)
                    .build()
            )
        assertThat(numbersPhoneNumberWithVoiceSettings.connectionId())
            .contains("1d0e6cb8-8668-462e-94c6-49ae0f0ed48b")
        assertThat(numbersPhoneNumberWithVoiceSettings.customerReference())
            .contains("customer-reference")
        assertThat(numbersPhoneNumberWithVoiceSettings.emergency())
            .contains(
                NumbersPhoneNumberWithVoiceSettings.Emergency.builder()
                    .emergencyAddressId("1315261609962112019")
                    .emergencyEnabled(true)
                    .emergencyStatus(
                        NumbersPhoneNumberWithVoiceSettings.Emergency.EmergencyStatus.ACTIVE
                    )
                    .pidfloMimeEnabled(true)
                    .build()
            )
        assertThat(numbersPhoneNumberWithVoiceSettings.inboundCallScreening())
            .contains(NumbersPhoneNumberWithVoiceSettings.InboundCallScreening.DISABLED)
        assertThat(numbersPhoneNumberWithVoiceSettings.mediaFeatures())
            .contains(
                MediaFeatures.builder()
                    .acceptAnyRtpPacketsEnabled(true)
                    .rtpAutoAdjustEnabled(true)
                    .t38FaxGatewayEnabled(true)
                    .build()
            )
        assertThat(numbersPhoneNumberWithVoiceSettings.phoneNumber()).contains("+13035551234")
        assertThat(numbersPhoneNumberWithVoiceSettings.recordType()).contains("voice_settings")
        assertThat(numbersPhoneNumberWithVoiceSettings.techPrefixEnabled()).contains(false)
        assertThat(numbersPhoneNumberWithVoiceSettings.translatedNumber()).contains("+13035559999")
        assertThat(numbersPhoneNumberWithVoiceSettings.usagePaymentMethod())
            .contains(NumbersPhoneNumberWithVoiceSettings.UsagePaymentMethod.PAY_PER_MINUTE)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val numbersPhoneNumberWithVoiceSettings =
            NumbersPhoneNumberWithVoiceSettings.builder()
                .id("1293384261075731499")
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
                    NumbersPhoneNumberWithVoiceSettings.CallerIdNameLookupTier.ENHANCED
                )
                .cnamListing(
                    NumbersCnamListing.builder()
                        .cnamListingDetails("example")
                        .cnamListingEnabled(true)
                        .build()
                )
                .connectionId("1d0e6cb8-8668-462e-94c6-49ae0f0ed48b")
                .customerReference("customer-reference")
                .emergency(
                    NumbersPhoneNumberWithVoiceSettings.Emergency.builder()
                        .emergencyAddressId("1315261609962112019")
                        .emergencyEnabled(true)
                        .emergencyStatus(
                            NumbersPhoneNumberWithVoiceSettings.Emergency.EmergencyStatus.ACTIVE
                        )
                        .pidfloMimeEnabled(true)
                        .build()
                )
                .inboundCallScreening(
                    NumbersPhoneNumberWithVoiceSettings.InboundCallScreening.DISABLED
                )
                .mediaFeatures(
                    MediaFeatures.builder()
                        .acceptAnyRtpPacketsEnabled(true)
                        .rtpAutoAdjustEnabled(true)
                        .t38FaxGatewayEnabled(true)
                        .build()
                )
                .phoneNumber("+13035551234")
                .recordType("voice_settings")
                .techPrefixEnabled(false)
                .translatedNumber("+13035559999")
                .usagePaymentMethod(
                    NumbersPhoneNumberWithVoiceSettings.UsagePaymentMethod.PAY_PER_MINUTE
                )
                .build()

        val roundtrippedNumbersPhoneNumberWithVoiceSettings =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(numbersPhoneNumberWithVoiceSettings),
                jacksonTypeRef<NumbersPhoneNumberWithVoiceSettings>(),
            )

        assertThat(roundtrippedNumbersPhoneNumberWithVoiceSettings)
            .isEqualTo(numbersPhoneNumberWithVoiceSettings)
    }
}
