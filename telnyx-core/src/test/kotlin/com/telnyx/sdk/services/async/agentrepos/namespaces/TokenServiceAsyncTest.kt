// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.agentrepos.namespaces

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClientAsync
import com.telnyx.sdk.models.agentrepos.namespaces.tokens.TokenCreateParams
import com.telnyx.sdk.models.agentrepos.namespaces.tokens.TokenDeleteParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class TokenServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val tokenServiceAsync = client.agentRepos().namespaces().tokens()

        val tokenFuture =
            tokenServiceAsync.create(
                TokenCreateParams.builder()
                    .namespace("namespace")
                    .repo("run-42")
                    .scope(TokenCreateParams.Scope.READ)
                    .ttl(3600L)
                    .build()
            )

        val token = tokenFuture.get()
        token.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val tokenServiceAsync = client.agentRepos().namespaces().tokens()

        val tokenFuture =
            tokenServiceAsync.delete(
                TokenDeleteParams.builder().namespace("namespace").id("id").build()
            )

        val token = tokenFuture.get()
        token.validate()
    }
}
