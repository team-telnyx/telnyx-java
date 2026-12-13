// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.iam.serviceaccounts

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClient
import com.telnyx.sdk.models.iam.serviceaccounts.federatedcredentials.FederatedCredentialCreateParams
import com.telnyx.sdk.models.iam.serviceaccounts.federatedcredentials.FederatedCredentialDeleteParams
import com.telnyx.sdk.models.iam.serviceaccounts.federatedcredentials.IamServiceAccountFederatedCredentialGitHubParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class FederatedCredentialServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val federatedCredentialService = client.iam().serviceAccounts().federatedCredentials()

        val iamServiceAccountFederatedCredentialResponse =
            federatedCredentialService.create(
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
            )

        iamServiceAccountFederatedCredentialResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val federatedCredentialService = client.iam().serviceAccounts().federatedCredentials()

        val page = federatedCredentialService.list("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")

        page.response().validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val federatedCredentialService = client.iam().serviceAccounts().federatedCredentials()

        val iamServiceAccountFederatedCredentialResponse =
            federatedCredentialService.delete(
                FederatedCredentialDeleteParams.builder()
                    .id("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
                    .credentialId("7c9e6679-7425-40de-944b-e07fc1f90ae7")
                    .build()
            )

        iamServiceAccountFederatedCredentialResponse.validate()
    }
}
