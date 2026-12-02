// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.iam.serviceaccounts

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClient
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class ActionServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun disable() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val actionService = client.iam().serviceAccounts().actions()

        val iamServiceAccountResponse =
            actionService.disable("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")

        iamServiceAccountResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun enable() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val actionService = client.iam().serviceAccounts().actions()

        val iamServiceAccountResponse = actionService.enable("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")

        iamServiceAccountResponse.validate()
    }
}
