// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.agentgateways

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClientAsync
import com.telnyx.sdk.models.agentgateways.cacertificates.CaCertificateCreateParams
import com.telnyx.sdk.models.agentgateways.cacertificates.CaCertificateDeleteParams
import com.telnyx.sdk.models.agentgateways.cacertificates.CaCertificateRetrieveParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class CaCertificateServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val caCertificateServiceAsync = client.agentGateways().caCertificates()

        val agentGatewayCaCertificateResponseFuture =
            caCertificateServiceAsync.create(
                CaCertificateCreateParams.builder()
                    .instanceId("4c11a359-ce65-4daf-b754-af9e2f321c20")
                    .certificate(
                        "-----BEGIN CERTIFICATE-----\nMIID...\n-----END CERTIFICATE-----\n"
                    )
                    .name("corp-ca")
                    .build()
            )

        val agentGatewayCaCertificateResponse = agentGatewayCaCertificateResponseFuture.get()
        agentGatewayCaCertificateResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieve() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val caCertificateServiceAsync = client.agentGateways().caCertificates()

        val agentGatewayCaCertificateResponseFuture =
            caCertificateServiceAsync.retrieve(
                CaCertificateRetrieveParams.builder()
                    .instanceId("4c11a359-ce65-4daf-b754-af9e2f321c20")
                    .certificateId("57be77cf-dd91-4fe6-8465-7f9d92bfec59")
                    .build()
            )

        val agentGatewayCaCertificateResponse = agentGatewayCaCertificateResponseFuture.get()
        agentGatewayCaCertificateResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val caCertificateServiceAsync = client.agentGateways().caCertificates()

        val pageFuture = caCertificateServiceAsync.list("4c11a359-ce65-4daf-b754-af9e2f321c20")

        val page = pageFuture.get()
        page.response().validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val caCertificateServiceAsync = client.agentGateways().caCertificates()

        val agentGatewayCaCertificateResponseFuture =
            caCertificateServiceAsync.delete(
                CaCertificateDeleteParams.builder()
                    .instanceId("4c11a359-ce65-4daf-b754-af9e2f321c20")
                    .certificateId("57be77cf-dd91-4fe6-8465-7f9d92bfec59")
                    .build()
            )

        val agentGatewayCaCertificateResponse = agentGatewayCaCertificateResponseFuture.get()
        agentGatewayCaCertificateResponse.validate()
    }
}
