// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.iam.apikeys

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClientAsync
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class ActionServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun activate() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.iam().apiKeys().actions()

        val iamApiKeyResponseFuture =
            actionServiceAsync.activate("KEY019A4B1D3C6E8F0A2B4C6D8E0F1A3B5C")

        val iamApiKeyResponse = iamApiKeyResponseFuture.get()
        iamApiKeyResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun deactivate() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.iam().apiKeys().actions()

        val iamApiKeyResponseFuture =
            actionServiceAsync.deactivate("KEY019A6C2E5B7D4F1A8C3E9B0D2F4A6C8E")

        val iamApiKeyResponse = iamApiKeyResponseFuture.get()
        iamApiKeyResponse.validate()
    }
}
