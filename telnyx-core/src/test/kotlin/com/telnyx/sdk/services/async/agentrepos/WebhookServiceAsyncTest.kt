// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.agentrepos

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClientAsync
import com.telnyx.sdk.models.agentrepos.webhook.WebhookCreateParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class WebhookServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val webhookServiceAsync = client.agentRepos().webhook()

        val webhookFuture =
            webhookServiceAsync.create(
                WebhookCreateParams.builder()
                    .secret("a-random-secret-of-16-or-more-chars")
                    .url("https://hooks.example.com/agent-repos")
                    .enabled(true)
                    .build()
            )

        val webhook = webhookFuture.get()
        webhook.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val webhookServiceAsync = client.agentRepos().webhook()

        val webhooksFuture = webhookServiceAsync.list()

        val webhooks = webhooksFuture.get()
        webhooks.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun deleteAll() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val webhookServiceAsync = client.agentRepos().webhook()

        val future = webhookServiceAsync.deleteAll()

        val response = future.get()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun deliver() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val webhookServiceAsync = client.agentRepos().webhook()

        val responseFuture = webhookServiceAsync.deliver()

        val response = responseFuture.get()
        response.validate()
    }
}
