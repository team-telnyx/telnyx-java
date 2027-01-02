// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentrepos.webhook

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class WebhookCreateParamsTest {

    @Test
    fun create() {
        WebhookCreateParams.builder()
            .secret("a-random-secret-of-16-or-more-chars")
            .url("https://hooks.example.com/agent-repos")
            .enabled(true)
            .build()
    }

    @Test
    fun body() {
        val params =
            WebhookCreateParams.builder()
                .secret("a-random-secret-of-16-or-more-chars")
                .url("https://hooks.example.com/agent-repos")
                .enabled(true)
                .build()

        val body = params._body()

        assertThat(body.secret()).isEqualTo("a-random-secret-of-16-or-more-chars")
        assertThat(body.url()).isEqualTo("https://hooks.example.com/agent-repos")
        assertThat(body.enabled()).contains(true)
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            WebhookCreateParams.builder()
                .secret("a-random-secret-of-16-or-more-chars")
                .url("https://hooks.example.com/agent-repos")
                .build()

        val body = params._body()

        assertThat(body.secret()).isEqualTo("a-random-secret-of-16-or-more-chars")
        assertThat(body.url()).isEqualTo("https://hooks.example.com/agent-repos")
    }
}
