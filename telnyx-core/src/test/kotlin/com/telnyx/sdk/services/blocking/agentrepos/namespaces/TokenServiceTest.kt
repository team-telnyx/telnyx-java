// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.agentrepos.namespaces

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClient
import com.telnyx.sdk.models.agentrepos.namespaces.tokens.TokenCreateParams
import com.telnyx.sdk.models.agentrepos.namespaces.tokens.TokenDeleteParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class TokenServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val tokenService = client.agentRepos().namespaces().tokens()

        val token =
            tokenService.create(
                TokenCreateParams.builder()
                    .namespace("namespace")
                    .repo("run-42")
                    .scope(TokenCreateParams.Scope.READ)
                    .ttl(3600L)
                    .build()
            )

        token.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val tokenService = client.agentRepos().namespaces().tokens()

        val token =
            tokenService.delete(TokenDeleteParams.builder().namespace("namespace").id("id").build())

        token.validate()
    }
}
