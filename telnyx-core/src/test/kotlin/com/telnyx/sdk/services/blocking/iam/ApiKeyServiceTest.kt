// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.iam

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClient
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class ApiKeyServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val apiKeyService = client.iam().apiKeys()

        val page = apiKeyService.list()

        page.response().validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val apiKeyService = client.iam().apiKeys()

        val iamApiKeyResponse = apiKeyService.delete("KEY019A6C2E5B7D4F1A8C3E9B0D2F4A6C8E")

        iamApiKeyResponse.validate()
    }
}
