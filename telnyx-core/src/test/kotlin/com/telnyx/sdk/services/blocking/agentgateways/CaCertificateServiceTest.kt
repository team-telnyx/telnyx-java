// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.agentgateways

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClient
import com.telnyx.sdk.models.agentgateways.cacertificates.CaCertificateCreateParams
import com.telnyx.sdk.models.agentgateways.cacertificates.CaCertificateDeleteParams
import com.telnyx.sdk.models.agentgateways.cacertificates.CaCertificateRetrieveParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class CaCertificateServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val caCertificateService = client.agentGateways().caCertificates()

        val agentGatewayCaCertificateResponse =
            caCertificateService.create(
                CaCertificateCreateParams.builder()
                    .instanceId("4c11a359-ce65-4daf-b754-af9e2f321c20")
                    .certificate(
                        "-----BEGIN CERTIFICATE-----\nMIID...\n-----END CERTIFICATE-----\n"
                    )
                    .name("corp-ca")
                    .build()
            )

        agentGatewayCaCertificateResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieve() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val caCertificateService = client.agentGateways().caCertificates()

        val agentGatewayCaCertificateResponse =
            caCertificateService.retrieve(
                CaCertificateRetrieveParams.builder()
                    .instanceId("4c11a359-ce65-4daf-b754-af9e2f321c20")
                    .certificateId("57be77cf-dd91-4fe6-8465-7f9d92bfec59")
                    .build()
            )

        agentGatewayCaCertificateResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val caCertificateService = client.agentGateways().caCertificates()

        val page = caCertificateService.list("4c11a359-ce65-4daf-b754-af9e2f321c20")

        page.response().validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val caCertificateService = client.agentGateways().caCertificates()

        val agentGatewayCaCertificateResponse =
            caCertificateService.delete(
                CaCertificateDeleteParams.builder()
                    .instanceId("4c11a359-ce65-4daf-b754-af9e2f321c20")
                    .certificateId("57be77cf-dd91-4fe6-8465-7f9d92bfec59")
                    .build()
            )

        agentGatewayCaCertificateResponse.validate()
    }
}
