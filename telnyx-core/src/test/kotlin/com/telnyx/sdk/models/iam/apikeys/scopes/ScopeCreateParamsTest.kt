// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.apikeys.scopes

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ScopeCreateParamsTest {

    @Test
    fun create() {
        ScopeCreateParams.builder()
            .id("KEY019A6C2E5B7D4F1A8C3E9B0D2F4A6C8E")
            .actions(listOf("phone_numbers.list", "number_order.create", "number.update"))
            .effect(ScopeCreateParams.Effect.ALLOW)
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            ScopeCreateParams.builder()
                .id("KEY019A6C2E5B7D4F1A8C3E9B0D2F4A6C8E")
                .actions(listOf("phone_numbers.list", "number_order.create", "number.update"))
                .build()

        assertThat(params._pathParam(0)).isEqualTo("KEY019A6C2E5B7D4F1A8C3E9B0D2F4A6C8E")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            ScopeCreateParams.builder()
                .id("KEY019A6C2E5B7D4F1A8C3E9B0D2F4A6C8E")
                .actions(listOf("phone_numbers.list", "number_order.create", "number.update"))
                .effect(ScopeCreateParams.Effect.ALLOW)
                .build()

        val body = params._body()

        assertThat(body.actions())
            .containsExactly("phone_numbers.list", "number_order.create", "number.update")
        assertThat(body.effect()).contains(ScopeCreateParams.Effect.ALLOW)
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            ScopeCreateParams.builder()
                .id("KEY019A6C2E5B7D4F1A8C3E9B0D2F4A6C8E")
                .actions(listOf("phone_numbers.list", "number_order.create", "number.update"))
                .build()

        val body = params._body()

        assertThat(body.actions())
            .containsExactly("phone_numbers.list", "number_order.create", "number.update")
    }
}
