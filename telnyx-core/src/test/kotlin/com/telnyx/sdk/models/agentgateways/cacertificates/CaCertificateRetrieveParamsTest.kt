// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentgateways.cacertificates

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CaCertificateRetrieveParamsTest {

    @Test
    fun create() {
        CaCertificateRetrieveParams.builder()
            .instanceId("4c11a359-ce65-4daf-b754-af9e2f321c20")
            .certificateId("57be77cf-dd91-4fe6-8465-7f9d92bfec59")
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            CaCertificateRetrieveParams.builder()
                .instanceId("4c11a359-ce65-4daf-b754-af9e2f321c20")
                .certificateId("57be77cf-dd91-4fe6-8465-7f9d92bfec59")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("4c11a359-ce65-4daf-b754-af9e2f321c20")
        assertThat(params._pathParam(1)).isEqualTo("57be77cf-dd91-4fe6-8465-7f9d92bfec59")
        // out-of-bound path param
        assertThat(params._pathParam(2)).isEqualTo("")
    }
}
