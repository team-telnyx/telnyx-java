// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.iam.serviceaccounts.tokens

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClientAsync
import com.telnyx.sdk.models.iam.serviceaccounts.tokens.actions.ActionActivateParams
import com.telnyx.sdk.models.iam.serviceaccounts.tokens.actions.ActionDeactivateParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class ActionServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun activate() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.iam().serviceAccounts().tokens().actions()

        val iamServiceAccountTokenResponseFuture =
            actionServiceAsync.activate(
                ActionActivateParams.builder()
                    .id("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
                    .tokenId("SAT01A1D0299A618C233DCFFB31B8490913")
                    .build()
            )

        val iamServiceAccountTokenResponse = iamServiceAccountTokenResponseFuture.get()
        iamServiceAccountTokenResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun deactivate() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.iam().serviceAccounts().tokens().actions()

        val iamServiceAccountTokenResponseFuture =
            actionServiceAsync.deactivate(
                ActionDeactivateParams.builder()
                    .id("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
                    .tokenId("SAT01A1D0299A618C233DCFFB31B8490913")
                    .build()
            )

        val iamServiceAccountTokenResponse = iamServiceAccountTokenResponseFuture.get()
        iamServiceAccountTokenResponse.validate()
    }
}
