// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.ai.conversations

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClientAsync
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class QualityServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val qualityServiceAsync = client.ai().conversations().quality()

        val pageFuture = qualityServiceAsync.list()

        val page = pageFuture.get()
        page.response().validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun get() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val qualityServiceAsync = client.ai().conversations().quality()

        val qualityFuture = qualityServiceAsync.get("1d3c7b9a-5e2f-4a61-8b0d-7c9e2f4a6b13")

        val quality = qualityFuture.get()
        quality.validate()
    }
}
