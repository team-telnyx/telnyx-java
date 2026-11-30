// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.iam

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClientAsync
import com.telnyx.sdk.models.iam.grants.GrantCreateParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class GrantServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val grantServiceAsync = client.iam().grants()

        val iamGrantResponseFuture =
            grantServiceAsync.create(
                GrantCreateParams.builder()
                    .principalId("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
                    .principalType(GrantCreateParams.PrincipalType.SERVICE_ACCOUNT)
                    .roleId("8c4a9715-0246-4c6f-9eca-390e13bd8af0")
                    .build()
            )

        val iamGrantResponse = iamGrantResponseFuture.get()
        iamGrantResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val grantServiceAsync = client.iam().grants()

        val pageFuture = grantServiceAsync.list()

        val page = pageFuture.get()
        page.response().validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val grantServiceAsync = client.iam().grants()

        val iamGrantResponseFuture =
            grantServiceAsync.delete("c93f1a5e-7b24-4d86-9e0a-1f5b3c7d2e48")

        val iamGrantResponse = iamGrantResponseFuture.get()
        iamGrantResponse.validate()
    }
}
