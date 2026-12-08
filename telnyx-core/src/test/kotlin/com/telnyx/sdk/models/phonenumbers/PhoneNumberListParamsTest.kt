// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.phonenumbers

import com.telnyx.sdk.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class PhoneNumberListParamsTest {

    @Test
    fun create() {
        PhoneNumberListParams.builder()
            .filter(
                PhoneNumberListParams.Filter.builder()
                    .allNumbers(PhoneNumberListParams.Filter.AllNumbers.TRUE)
                    .billingGroupId("62e4bf2e-c278-4282-b524-488d9c9c43b2")
                    .bundleId("bundle_id")
                    .connectionId("1521916448077776306")
                    .countryIsoAlpha2("US")
                    .customerReference("customer_reference")
                    .emergencyAddressId("9102160989215728032")
                    .emergencyStatus(
                        PhoneNumberListParams.Filter.EmergencyStatus.Operators.builder()
                            .eq(PhoneNumberListParams.Filter.EmergencyStatus.Operators.Eq.ACTIVE)
                            .build()
                    )
                    .hasBundle(PhoneNumberListParams.Filter.HasBundle.TRUE)
                    .inboundCallInterceptionEnabled(
                        PhoneNumberListParams.Filter.InboundCallInterceptionEnabled.TRUE
                    )
                    .inboundInterceptionAppId("inbound.interception_app_id")
                    .inboundInterceptionAppName("inbound.interception_app_name")
                    .mobileVoiceEnabled(PhoneNumberListParams.Filter.MobileVoiceEnabled.TRUE)
                    .noConnectionOrForwardOnly(
                        PhoneNumberListParams.Filter.NoConnectionOrForwardOnly.TRUE
                    )
                    .numberType(
                        PhoneNumberListParams.Filter.NumberType.builder()
                            .eq(PhoneNumberListParams.Filter.NumberType.Eq.LOCAL)
                            .build()
                    )
                    .outboundCallInterceptionEnabled(
                        PhoneNumberListParams.Filter.OutboundCallInterceptionEnabled.TRUE
                    )
                    .outboundInterceptionAppId("outbound.interception_app_id")
                    .outboundInterceptionAppName("outbound.interception_app_name")
                    .phoneNumber("phone_number")
                    .source(PhoneNumberListParams.Filter.Source.PORTED)
                    .status(PhoneNumberListParams.Filter.Status.ACTIVE)
                    .tag("tag")
                    .tollFree(PhoneNumberListParams.Filter.TollFree.TRUE)
                    .voiceConnectionName(
                        PhoneNumberListParams.Filter.VoiceConnectionName.builder()
                            .contains("test")
                            .endsWith("test")
                            .eq("test")
                            .startsWith("test")
                            .build()
                    )
                    .voiceUsagePaymentMethod(
                        PhoneNumberListParams.Filter.VoiceUsagePaymentMethod.CHANNEL
                    )
                    .withoutTags(PhoneNumberListParams.Filter.WithoutTags.TRUE)
                    .build()
            )
            .handleMessagingProfileError(PhoneNumberListParams.HandleMessagingProfileError.FALSE)
            .pageNumber(0L)
            .pageSize(0L)
            .sort(PhoneNumberListParams.Sort.CONNECTION_NAME)
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            PhoneNumberListParams.builder()
                .filter(
                    PhoneNumberListParams.Filter.builder()
                        .allNumbers(PhoneNumberListParams.Filter.AllNumbers.TRUE)
                        .billingGroupId("62e4bf2e-c278-4282-b524-488d9c9c43b2")
                        .bundleId("bundle_id")
                        .connectionId("1521916448077776306")
                        .countryIsoAlpha2("US")
                        .customerReference("customer_reference")
                        .emergencyAddressId("9102160989215728032")
                        .emergencyStatus(
                            PhoneNumberListParams.Filter.EmergencyStatus.Operators.builder()
                                .eq(
                                    PhoneNumberListParams.Filter.EmergencyStatus.Operators.Eq.ACTIVE
                                )
                                .build()
                        )
                        .hasBundle(PhoneNumberListParams.Filter.HasBundle.TRUE)
                        .inboundCallInterceptionEnabled(
                            PhoneNumberListParams.Filter.InboundCallInterceptionEnabled.TRUE
                        )
                        .inboundInterceptionAppId("inbound.interception_app_id")
                        .inboundInterceptionAppName("inbound.interception_app_name")
                        .mobileVoiceEnabled(PhoneNumberListParams.Filter.MobileVoiceEnabled.TRUE)
                        .noConnectionOrForwardOnly(
                            PhoneNumberListParams.Filter.NoConnectionOrForwardOnly.TRUE
                        )
                        .numberType(
                            PhoneNumberListParams.Filter.NumberType.builder()
                                .eq(PhoneNumberListParams.Filter.NumberType.Eq.LOCAL)
                                .build()
                        )
                        .outboundCallInterceptionEnabled(
                            PhoneNumberListParams.Filter.OutboundCallInterceptionEnabled.TRUE
                        )
                        .outboundInterceptionAppId("outbound.interception_app_id")
                        .outboundInterceptionAppName("outbound.interception_app_name")
                        .phoneNumber("phone_number")
                        .source(PhoneNumberListParams.Filter.Source.PORTED)
                        .status(PhoneNumberListParams.Filter.Status.ACTIVE)
                        .tag("tag")
                        .tollFree(PhoneNumberListParams.Filter.TollFree.TRUE)
                        .voiceConnectionName(
                            PhoneNumberListParams.Filter.VoiceConnectionName.builder()
                                .contains("test")
                                .endsWith("test")
                                .eq("test")
                                .startsWith("test")
                                .build()
                        )
                        .voiceUsagePaymentMethod(
                            PhoneNumberListParams.Filter.VoiceUsagePaymentMethod.CHANNEL
                        )
                        .withoutTags(PhoneNumberListParams.Filter.WithoutTags.TRUE)
                        .build()
                )
                .handleMessagingProfileError(
                    PhoneNumberListParams.HandleMessagingProfileError.FALSE
                )
                .pageNumber(0L)
                .pageSize(0L)
                .sort(PhoneNumberListParams.Sort.CONNECTION_NAME)
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("filter[all_numbers]", "true")
                    .put("filter[billing_group_id]", "62e4bf2e-c278-4282-b524-488d9c9c43b2")
                    .put("filter[bundle_id]", "bundle_id")
                    .put("filter[connection_id]", "1521916448077776306")
                    .put("filter[country_iso_alpha2]", "US")
                    .put("filter[customer_reference]", "customer_reference")
                    .put("filter[emergency_address_id]", "9102160989215728032")
                    .put("filter[emergency_status][eq]", "active")
                    .put("filter[has_bundle]", "true")
                    .put("filter[inbound.call_interception_enabled]", "true")
                    .put("filter[inbound.interception_app_id]", "inbound.interception_app_id")
                    .put("filter[inbound.interception_app_name]", "inbound.interception_app_name")
                    .put("filter[mobile_voice_enabled]", "true")
                    .put("filter[no_connection_or_forward_only]", "true")
                    .put("filter[number_type][eq]", "local")
                    .put("filter[outbound.call_interception_enabled]", "true")
                    .put("filter[outbound.interception_app_id]", "outbound.interception_app_id")
                    .put("filter[outbound.interception_app_name]", "outbound.interception_app_name")
                    .put("filter[phone_number]", "phone_number")
                    .put("filter[source]", "ported")
                    .put("filter[status]", "active")
                    .put("filter[tag]", "tag")
                    .put("filter[toll_free]", "true")
                    .put("filter[voice.connection_name][contains]", "test")
                    .put("filter[voice.connection_name][ends_with]", "test")
                    .put("filter[voice.connection_name][eq]", "test")
                    .put("filter[voice.connection_name][starts_with]", "test")
                    .put("filter[voice.usage_payment_method]", "channel")
                    .put("filter[without_tags]", "true")
                    .put("handle_messaging_profile_error", "false")
                    .put("page[number]", "0")
                    .put("page[size]", "0")
                    .put("sort", "connection_name")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = PhoneNumberListParams.builder().build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
