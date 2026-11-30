// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.messaging10dlc.brand

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClientAsync
import com.telnyx.sdk.models.messaging10dlc.brand.externalvetting.ExternalVettingImportsParams
import com.telnyx.sdk.models.messaging10dlc.brand.externalvetting.ExternalVettingListParams
import com.telnyx.sdk.models.messaging10dlc.brand.externalvetting.ExternalVettingOrderParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class ExternalVettingServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val externalVettingServiceAsync = client.messaging10dlc().brand().externalVetting()

        val externalVettingsFuture =
            externalVettingServiceAsync.list(
                ExternalVettingListParams.builder()
                    .brandId("brandId")
                    .addVettingStatus(ExternalVettingListParams.VettingStatus.PENDING)
                    .build()
            )

        val externalVettings = externalVettingsFuture.get()
        externalVettings.forEach { it.validate() }
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun imports() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val externalVettingServiceAsync = client.messaging10dlc().brand().externalVetting()

        val externalVetting10dlcFuture =
            externalVettingServiceAsync.imports(
                ExternalVettingImportsParams.builder()
                    .brandId("brandId")
                    .evpId("Evpid")
                    .vettingId("Vettingid")
                    .vettingToken("Vettingtoken")
                    .build()
            )

        val externalVetting10dlc = externalVetting10dlcFuture.get()
        externalVetting10dlc.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun order() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val externalVettingServiceAsync = client.messaging10dlc().brand().externalVetting()

        val externalVetting10dlcFuture =
            externalVettingServiceAsync.order(
                ExternalVettingOrderParams.builder()
                    .brandId("brandId")
                    .evpId("Evpid")
                    .vettingClass("Vettingclass")
                    .build()
            )

        val externalVetting10dlc = externalVetting10dlcFuture.get()
        externalVetting10dlc.validate()
    }
}
