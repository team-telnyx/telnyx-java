// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.iam

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClientAsync
import com.telnyx.sdk.models.iam.serviceaccounts.ServiceAccountCreateParams
import com.telnyx.sdk.models.iam.serviceaccounts.ServiceAccountUpdateParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class ServiceAccountServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val serviceAccountServiceAsync = client.iam().serviceAccounts()

        val iamServiceAccountResponseFuture =
            serviceAccountServiceAsync.create(
                ServiceAccountCreateParams.builder()
                    .name("test-number-ci")
                    .description("Orders test numbers from the release pipeline")
                    .build()
            )

        val iamServiceAccountResponse = iamServiceAccountResponseFuture.get()
        iamServiceAccountResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieve() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val serviceAccountServiceAsync = client.iam().serviceAccounts()

        val iamServiceAccountResponseFuture =
            serviceAccountServiceAsync.retrieve("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")

        val iamServiceAccountResponse = iamServiceAccountResponseFuture.get()
        iamServiceAccountResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun update() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val serviceAccountServiceAsync = client.iam().serviceAccounts()

        val iamServiceAccountResponseFuture =
            serviceAccountServiceAsync.update(
                ServiceAccountUpdateParams.builder()
                    .id("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
                    .description("description")
                    .name("release-ci")
                    .build()
            )

        val iamServiceAccountResponse = iamServiceAccountResponseFuture.get()
        iamServiceAccountResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val serviceAccountServiceAsync = client.iam().serviceAccounts()

        val pageFuture = serviceAccountServiceAsync.list()

        val page = pageFuture.get()
        page.response().validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val serviceAccountServiceAsync = client.iam().serviceAccounts()

        val iamServiceAccountResponseFuture =
            serviceAccountServiceAsync.delete("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")

        val iamServiceAccountResponse = iamServiceAccountResponseFuture.get()
        iamServiceAccountResponse.validate()
    }
}
