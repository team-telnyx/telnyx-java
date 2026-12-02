// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.iam.apikeys

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClient
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class ActionServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun activate() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val actionService = client.iam().apiKeys().actions()

        val iamApiKeyResponse = actionService.activate("KEY019A4B1D3C6E8F0A2B4C6D8E0F1A3B5C")

        iamApiKeyResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun deactivate() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val actionService = client.iam().apiKeys().actions()

        val iamApiKeyResponse = actionService.deactivate("KEY019A6C2E5B7D4F1A8C3E9B0D2F4A6C8E")

        iamApiKeyResponse.validate()
    }
}
