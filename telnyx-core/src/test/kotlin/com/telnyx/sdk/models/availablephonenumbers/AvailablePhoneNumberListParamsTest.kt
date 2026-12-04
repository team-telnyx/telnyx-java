// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.availablephonenumbers

import com.telnyx.sdk.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AvailablePhoneNumberListParamsTest {

    @Test
    fun create() {
        AvailablePhoneNumberListParams.builder()
            .filter(
                AvailablePhoneNumberListParams.Filter.builder()
                    .administrativeArea("administrative_area")
                    .agedNumbers(true)
                    .bestEffort(true)
                    .consecutive(3L)
                    .countryCode("country_code")
                    .excludeHeldNumbers(true)
                    .excludePrevOwnedNumbers(true)
                    .addFeature(AvailablePhoneNumberListParams.Filter.Feature.SMS)
                    .internationalSmsCapable(true)
                    .limit(0L)
                    .locality("locality")
                    .addNationalDestinationCode("string")
                    .onlyReservedNumbers(true)
                    .phoneNumber(
                        AvailablePhoneNumberListParams.Filter.PhoneNumber.builder()
                            .contains("contains")
                            .endsWith("ends_with")
                            .startsWith("starts_with")
                            .build()
                    )
                    .phoneNumberType(AvailablePhoneNumberListParams.Filter.PhoneNumberType.LOCAL)
                    .quickship(true)
                    .rateCenter("rate_center")
                    .reservable(true)
                    .telnyxBundle(true)
                    .build()
            )
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            AvailablePhoneNumberListParams.builder()
                .filter(
                    AvailablePhoneNumberListParams.Filter.builder()
                        .administrativeArea("administrative_area")
                        .agedNumbers(true)
                        .bestEffort(true)
                        .consecutive(3L)
                        .countryCode("country_code")
                        .excludeHeldNumbers(true)
                        .excludePrevOwnedNumbers(true)
                        .addFeature(AvailablePhoneNumberListParams.Filter.Feature.SMS)
                        .internationalSmsCapable(true)
                        .limit(0L)
                        .locality("locality")
                        .addNationalDestinationCode("string")
                        .onlyReservedNumbers(true)
                        .phoneNumber(
                            AvailablePhoneNumberListParams.Filter.PhoneNumber.builder()
                                .contains("contains")
                                .endsWith("ends_with")
                                .startsWith("starts_with")
                                .build()
                        )
                        .phoneNumberType(
                            AvailablePhoneNumberListParams.Filter.PhoneNumberType.LOCAL
                        )
                        .quickship(true)
                        .rateCenter("rate_center")
                        .reservable(true)
                        .telnyxBundle(true)
                        .build()
                )
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("filter[administrative_area]", "administrative_area")
                    .put("filter[aged_numbers]", "true")
                    .put("filter[best_effort]", "true")
                    .put("filter[consecutive]", "3")
                    .put("filter[country_code]", "country_code")
                    .put("filter[exclude_held_numbers]", "true")
                    .put("filter[exclude_prev_owned_numbers]", "true")
                    .put("filter[features]", listOf("sms").joinToString(","))
                    .put("filter[international_sms_capable]", "true")
                    .put("filter[limit]", "0")
                    .put("filter[locality]", "locality")
                    .put("filter[national_destination_code]", listOf("string").joinToString(","))
                    .put("filter[only_reserved_numbers]", "true")
                    .put("filter[phone_number][contains]", "contains")
                    .put("filter[phone_number][ends_with]", "ends_with")
                    .put("filter[phone_number][starts_with]", "starts_with")
                    .put("filter[phone_number_type]", "local")
                    .put("filter[quickship]", "true")
                    .put("filter[rate_center]", "rate_center")
                    .put("filter[reservable]", "true")
                    .put("filter[telnyx_bundle]", "true")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = AvailablePhoneNumberListParams.builder().build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
