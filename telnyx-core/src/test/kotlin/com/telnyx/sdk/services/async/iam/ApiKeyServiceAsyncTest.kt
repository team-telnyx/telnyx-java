// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.iam

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClientAsync
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class ApiKeyServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val apiKeyServiceAsync = client.iam().apiKeys()

        val pageFuture = apiKeyServiceAsync.list()

        val page = pageFuture.get()
        page.response().validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val apiKeyServiceAsync = client.iam().apiKeys()

        val iamApiKeyResponseFuture =
            apiKeyServiceAsync.delete("KEY019A6C2E5B7D4F1A8C3E9B0D2F4A6C8E")

        val iamApiKeyResponse = iamApiKeyResponseFuture.get()
        iamApiKeyResponse.validate()
    }
}
