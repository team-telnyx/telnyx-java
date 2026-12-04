// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClientAsync
import com.telnyx.sdk.models.availablephonenumbers.AvailablePhoneNumberListParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class AvailablePhoneNumberServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val availablePhoneNumberServiceAsync = client.availablePhoneNumbers()

        val availablePhoneNumbersFuture =
            availablePhoneNumberServiceAsync.list(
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
            )

        val availablePhoneNumbers = availablePhoneNumbersFuture.get()
        availablePhoneNumbers.validate()
    }
}
