// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.agentrepos

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClient
import com.telnyx.sdk.models.agentrepos.webhook.WebhookCreateParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class WebhookServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val webhookService = client.agentRepos().webhook()

        val webhook =
            webhookService.create(
                WebhookCreateParams.builder()
                    .secret("a-random-secret-of-16-or-more-chars")
                    .url("https://hooks.example.com/agent-repos")
                    .enabled(true)
                    .build()
            )

        webhook.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val webhookService = client.agentRepos().webhook()

        val webhooks = webhookService.list()

        webhooks.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun deleteAll() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val webhookService = client.agentRepos().webhook()

        webhookService.deleteAll()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun deliver() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val webhookService = client.agentRepos().webhook()

        val response = webhookService.deliver()

        response.validate()
    }
}
