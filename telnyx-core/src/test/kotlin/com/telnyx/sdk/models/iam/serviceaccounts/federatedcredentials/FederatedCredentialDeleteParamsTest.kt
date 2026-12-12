// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.serviceaccounts.federatedcredentials

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class FederatedCredentialDeleteParamsTest {

    @Test
    fun create() {
        FederatedCredentialDeleteParams.builder()
            .id("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
            .credentialId("7c9e6679-7425-40de-944b-e07fc1f90ae7")
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            FederatedCredentialDeleteParams.builder()
                .id("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
                .credentialId("7c9e6679-7425-40de-944b-e07fc1f90ae7")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
        assertThat(params._pathParam(1)).isEqualTo("7c9e6679-7425-40de-944b-e07fc1f90ae7")
        // out-of-bound path param
        assertThat(params._pathParam(2)).isEqualTo("")
    }
}
