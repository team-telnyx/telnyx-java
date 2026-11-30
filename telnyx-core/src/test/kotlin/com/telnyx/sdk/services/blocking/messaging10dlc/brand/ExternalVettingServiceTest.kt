// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.messaging10dlc.brand

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClient
import com.telnyx.sdk.models.messaging10dlc.brand.externalvetting.ExternalVettingImportsParams
import com.telnyx.sdk.models.messaging10dlc.brand.externalvetting.ExternalVettingListParams
import com.telnyx.sdk.models.messaging10dlc.brand.externalvetting.ExternalVettingOrderParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class ExternalVettingServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val externalVettingService = client.messaging10dlc().brand().externalVetting()

        val externalVettings =
            externalVettingService.list(
                ExternalVettingListParams.builder()
                    .brandId("brandId")
                    .addVettingStatus(ExternalVettingListParams.VettingStatus.PENDING)
                    .build()
            )

        externalVettings.forEach { it.validate() }
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun imports() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val externalVettingService = client.messaging10dlc().brand().externalVetting()

        val externalVetting10dlc =
            externalVettingService.imports(
                ExternalVettingImportsParams.builder()
                    .brandId("brandId")
                    .evpId("Evpid")
                    .vettingId("Vettingid")
                    .vettingToken("Vettingtoken")
                    .build()
            )

        externalVetting10dlc.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun order() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val externalVettingService = client.messaging10dlc().brand().externalVetting()

        val externalVetting10dlc =
            externalVettingService.order(
                ExternalVettingOrderParams.builder()
                    .brandId("brandId")
                    .evpId("Evpid")
                    .vettingClass("Vettingclass")
                    .build()
            )

        externalVetting10dlc.validate()
    }
}
