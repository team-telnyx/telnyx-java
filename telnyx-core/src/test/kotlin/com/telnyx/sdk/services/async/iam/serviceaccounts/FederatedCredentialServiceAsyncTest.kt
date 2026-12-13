// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.iam.serviceaccounts

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClientAsync
import com.telnyx.sdk.models.iam.serviceaccounts.federatedcredentials.FederatedCredentialCreateParams
import com.telnyx.sdk.models.iam.serviceaccounts.federatedcredentials.FederatedCredentialDeleteParams
import com.telnyx.sdk.models.iam.serviceaccounts.federatedcredentials.IamServiceAccountFederatedCredentialGitHubParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class FederatedCredentialServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val federatedCredentialServiceAsync = client.iam().serviceAccounts().federatedCredentials()

        val iamServiceAccountFederatedCredentialResponseFuture =
            federatedCredentialServiceAsync.create(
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

        val iamServiceAccountFederatedCredentialResponse =
            iamServiceAccountFederatedCredentialResponseFuture.get()
        iamServiceAccountFederatedCredentialResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val federatedCredentialServiceAsync = client.iam().serviceAccounts().federatedCredentials()

        val pageFuture =
            federatedCredentialServiceAsync.list("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")

        val page = pageFuture.get()
        page.response().validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val federatedCredentialServiceAsync = client.iam().serviceAccounts().federatedCredentials()

        val iamServiceAccountFederatedCredentialResponseFuture =
            federatedCredentialServiceAsync.delete(
                FederatedCredentialDeleteParams.builder()
                    .id("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
                    .credentialId("7c9e6679-7425-40de-944b-e07fc1f90ae7")
                    .build()
            )

        val iamServiceAccountFederatedCredentialResponse =
            iamServiceAccountFederatedCredentialResponseFuture.get()
        iamServiceAccountFederatedCredentialResponse.validate()
    }
}
