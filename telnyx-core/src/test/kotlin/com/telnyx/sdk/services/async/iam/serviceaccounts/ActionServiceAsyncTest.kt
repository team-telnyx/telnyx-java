// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.iam.serviceaccounts

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClientAsync
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class ActionServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun disable() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.iam().serviceAccounts().actions()

        val iamServiceAccountResponseFuture =
            actionServiceAsync.disable("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")

        val iamServiceAccountResponse = iamServiceAccountResponseFuture.get()
        iamServiceAccountResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun enable() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.iam().serviceAccounts().actions()

        val iamServiceAccountResponseFuture =
            actionServiceAsync.enable("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")

        val iamServiceAccountResponse = iamServiceAccountResponseFuture.get()
        iamServiceAccountResponse.validate()
    }
}
