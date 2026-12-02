// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.iam.apikeys

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClientAsync
import com.telnyx.sdk.models.iam.apikeys.scopes.ScopeCreateParams
import com.telnyx.sdk.models.iam.apikeys.scopes.ScopeDeleteParams
import com.telnyx.sdk.models.iam.apikeys.scopes.ScopeUpdateParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class ScopeServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val scopeServiceAsync = client.iam().apiKeys().scopes()

        val iamApiKeyScopeResponseFuture =
            scopeServiceAsync.create(
                ScopeCreateParams.builder()
                    .id("KEY019A6C2E5B7D4F1A8C3E9B0D2F4A6C8E")
                    .actions(listOf("phone_numbers.list", "number_order.create", "number.update"))
                    .effect(ScopeCreateParams.Effect.ALLOW)
                    .build()
            )

        val iamApiKeyScopeResponse = iamApiKeyScopeResponseFuture.get()
        iamApiKeyScopeResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun update() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val scopeServiceAsync = client.iam().apiKeys().scopes()

        val iamApiKeyScopeResponseFuture =
            scopeServiceAsync.update(
                ScopeUpdateParams.builder()
                    .id("KEY019A6C2E5B7D4F1A8C3E9B0D2F4A6C8E")
                    .scopeId("5d2e8f14-6a37-4b9c-8e01-7f3a9c2d4b66")
                    .addAction("phone_numbers.list")
                    .addAction("number_order.*")
                    .effect(ScopeUpdateParams.Effect.ALLOW)
                    .build()
            )

        val iamApiKeyScopeResponse = iamApiKeyScopeResponseFuture.get()
        iamApiKeyScopeResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val scopeServiceAsync = client.iam().apiKeys().scopes()

        val pageFuture = scopeServiceAsync.list("KEY019A6C2E5B7D4F1A8C3E9B0D2F4A6C8E")

        val page = pageFuture.get()
        page.response().validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val scopeServiceAsync = client.iam().apiKeys().scopes()

        val iamApiKeyScopeResponseFuture =
            scopeServiceAsync.delete(
                ScopeDeleteParams.builder()
                    .id("KEY019A6C2E5B7D4F1A8C3E9B0D2F4A6C8E")
                    .scopeId("9e4a1c7b-2d58-4f63-a0b9-3c6e8d1f5a27")
                    .build()
            )

        val iamApiKeyScopeResponse = iamApiKeyScopeResponseFuture.get()
        iamApiKeyScopeResponse.validate()
    }
}
