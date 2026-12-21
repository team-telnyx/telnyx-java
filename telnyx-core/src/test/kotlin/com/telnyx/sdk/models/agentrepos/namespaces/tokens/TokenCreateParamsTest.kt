// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentrepos.namespaces.tokens

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TokenCreateParamsTest {

    @Test
    fun create() {
        TokenCreateParams.builder()
            .namespace("namespace")
            .repo("run-42")
            .scope(TokenCreateParams.Scope.READ)
            .ttl(3600L)
            .build()
    }

    @Test
    fun pathParams() {
        val params = TokenCreateParams.builder().namespace("namespace").repo("run-42").build()

        assertThat(params._pathParam(0)).isEqualTo("namespace")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            TokenCreateParams.builder()
                .namespace("namespace")
                .repo("run-42")
                .scope(TokenCreateParams.Scope.READ)
                .ttl(3600L)
                .build()

        val body = params._body()

        assertThat(body.repo()).isEqualTo("run-42")
        assertThat(body.scope()).contains(TokenCreateParams.Scope.READ)
        assertThat(body.ttl()).contains(3600L)
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = TokenCreateParams.builder().namespace("namespace").repo("run-42").build()

        val body = params._body()

        assertThat(body.repo()).isEqualTo("run-42")
    }
}
