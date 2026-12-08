// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.ai.conversations

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClient
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class QualityServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val qualityService = client.ai().conversations().quality()

        val page = qualityService.list()

        page.response().validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun get() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val qualityService = client.ai().conversations().quality()

        val quality = qualityService.get("1d3c7b9a-5e2f-4a61-8b0d-7c9e2f4a6b13")

        quality.validate()
    }
}
