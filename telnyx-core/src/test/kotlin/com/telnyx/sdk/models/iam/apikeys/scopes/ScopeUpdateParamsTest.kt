// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.apikeys.scopes

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ScopeUpdateParamsTest {

    @Test
    fun create() {
        ScopeUpdateParams.builder()
            .id("KEY019A6C2E5B7D4F1A8C3E9B0D2F4A6C8E")
            .scopeId("5d2e8f14-6a37-4b9c-8e01-7f3a9c2d4b66")
            .addAction("phone_numbers.list")
            .addAction("number_order.*")
            .effect(ScopeUpdateParams.Effect.ALLOW)
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            ScopeUpdateParams.builder()
                .id("KEY019A6C2E5B7D4F1A8C3E9B0D2F4A6C8E")
                .scopeId("5d2e8f14-6a37-4b9c-8e01-7f3a9c2d4b66")
                .addAction("phone_numbers.list")
                .addAction("number_order.*")
                .effect(ScopeUpdateParams.Effect.ALLOW)
                .build()

        assertThat(params._pathParam(0)).isEqualTo("KEY019A6C2E5B7D4F1A8C3E9B0D2F4A6C8E")
        assertThat(params._pathParam(1)).isEqualTo("5d2e8f14-6a37-4b9c-8e01-7f3a9c2d4b66")
        // out-of-bound path param
        assertThat(params._pathParam(2)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            ScopeUpdateParams.builder()
                .id("KEY019A6C2E5B7D4F1A8C3E9B0D2F4A6C8E")
                .scopeId("5d2e8f14-6a37-4b9c-8e01-7f3a9c2d4b66")
                .addAction("phone_numbers.list")
                .addAction("number_order.*")
                .effect(ScopeUpdateParams.Effect.ALLOW)
                .build()

        val body = params._body()

        assertThat(body.actions()).containsExactly("phone_numbers.list", "number_order.*")
        assertThat(body.effect()).isEqualTo(ScopeUpdateParams.Effect.ALLOW)
    }
}
