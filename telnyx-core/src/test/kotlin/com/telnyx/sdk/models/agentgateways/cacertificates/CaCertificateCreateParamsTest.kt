// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentgateways.cacertificates

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CaCertificateCreateParamsTest {

    @Test
    fun create() {
        CaCertificateCreateParams.builder()
            .instanceId("4c11a359-ce65-4daf-b754-af9e2f321c20")
            .certificate("-----BEGIN CERTIFICATE-----\nMIID...\n-----END CERTIFICATE-----\n")
            .name("corp-ca")
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            CaCertificateCreateParams.builder()
                .instanceId("4c11a359-ce65-4daf-b754-af9e2f321c20")
                .certificate("-----BEGIN CERTIFICATE-----\nMIID...\n-----END CERTIFICATE-----\n")
                .name("corp-ca")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("4c11a359-ce65-4daf-b754-af9e2f321c20")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            CaCertificateCreateParams.builder()
                .instanceId("4c11a359-ce65-4daf-b754-af9e2f321c20")
                .certificate("-----BEGIN CERTIFICATE-----\nMIID...\n-----END CERTIFICATE-----\n")
                .name("corp-ca")
                .build()

        val body = params._body()

        assertThat(body.certificate())
            .isEqualTo("-----BEGIN CERTIFICATE-----\nMIID...\n-----END CERTIFICATE-----\n")
        assertThat(body.name()).isEqualTo("corp-ca")
    }
}
