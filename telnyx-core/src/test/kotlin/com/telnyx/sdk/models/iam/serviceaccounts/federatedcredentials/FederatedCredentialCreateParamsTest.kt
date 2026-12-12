// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.serviceaccounts.federatedcredentials

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class FederatedCredentialCreateParamsTest {

    @Test
    fun create() {
        FederatedCredentialCreateParams.builder()
            .id("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
            .params(
                IamServiceAccountFederatedCredentialGitHubParams.builder()
                    .owner("acme")
                    .repository("voice-ivr")
                    .ref("refs/heads/main")
                    .build()
            )
            .type(FederatedCredentialCreateParams.Type.GITHUB)
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            FederatedCredentialCreateParams.builder()
                .id("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
                .params(
                    IamServiceAccountFederatedCredentialGitHubParams.builder()
                        .owner("acme")
                        .repository("voice-ivr")
                        .build()
                )
                .type(FederatedCredentialCreateParams.Type.GITHUB)
                .build()

        assertThat(params._pathParam(0)).isEqualTo("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            FederatedCredentialCreateParams.builder()
                .id("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
                .params(
                    IamServiceAccountFederatedCredentialGitHubParams.builder()
                        .owner("acme")
                        .repository("voice-ivr")
                        .ref("refs/heads/main")
                        .build()
                )
                .type(FederatedCredentialCreateParams.Type.GITHUB)
                .build()

        val body = params._body()

        assertThat(body.params())
            .isEqualTo(
                IamServiceAccountFederatedCredentialGitHubParams.builder()
                    .owner("acme")
                    .repository("voice-ivr")
                    .ref("refs/heads/main")
                    .build()
            )
        assertThat(body.type()).isEqualTo(FederatedCredentialCreateParams.Type.GITHUB)
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            FederatedCredentialCreateParams.builder()
                .id("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
                .params(
                    IamServiceAccountFederatedCredentialGitHubParams.builder()
                        .owner("acme")
                        .repository("voice-ivr")
                        .build()
                )
                .type(FederatedCredentialCreateParams.Type.GITHUB)
                .build()

        val body = params._body()

        assertThat(body.params())
            .isEqualTo(
                IamServiceAccountFederatedCredentialGitHubParams.builder()
                    .owner("acme")
                    .repository("voice-ivr")
                    .build()
            )
        assertThat(body.type()).isEqualTo(FederatedCredentialCreateParams.Type.GITHUB)
    }
}
