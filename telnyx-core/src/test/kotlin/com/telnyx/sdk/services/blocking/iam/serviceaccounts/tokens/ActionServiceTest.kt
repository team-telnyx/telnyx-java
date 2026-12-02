// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.iam.serviceaccounts.tokens

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClient
import com.telnyx.sdk.models.iam.serviceaccounts.tokens.actions.ActionActivateParams
import com.telnyx.sdk.models.iam.serviceaccounts.tokens.actions.ActionDeactivateParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class ActionServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun activate() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val actionService = client.iam().serviceAccounts().tokens().actions()

        val iamServiceAccountTokenResponse =
            actionService.activate(
                ActionActivateParams.builder()
                    .id("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
                    .tokenId("SAT01A1D0299A618C233DCFFB31B8490913")
                    .build()
            )

        iamServiceAccountTokenResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun deactivate() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val actionService = client.iam().serviceAccounts().tokens().actions()

        val iamServiceAccountTokenResponse =
            actionService.deactivate(
                ActionDeactivateParams.builder()
                    .id("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
                    .tokenId("SAT01A1D0299A618C233DCFFB31B8490913")
                    .build()
            )

        iamServiceAccountTokenResponse.validate()
    }
}
