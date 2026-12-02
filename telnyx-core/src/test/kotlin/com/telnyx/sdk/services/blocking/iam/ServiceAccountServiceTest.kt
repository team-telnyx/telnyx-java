// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.iam

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClient
import com.telnyx.sdk.models.iam.serviceaccounts.ServiceAccountCreateParams
import com.telnyx.sdk.models.iam.serviceaccounts.ServiceAccountUpdateParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class ServiceAccountServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val serviceAccountService = client.iam().serviceAccounts()

        val iamServiceAccountResponse =
            serviceAccountService.create(
                ServiceAccountCreateParams.builder()
                    .name("test-number-ci")
                    .description("Orders test numbers from the release pipeline")
                    .build()
            )

        iamServiceAccountResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieve() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val serviceAccountService = client.iam().serviceAccounts()

        val iamServiceAccountResponse =
            serviceAccountService.retrieve("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")

        iamServiceAccountResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun update() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val serviceAccountService = client.iam().serviceAccounts()

        val iamServiceAccountResponse =
            serviceAccountService.update(
                ServiceAccountUpdateParams.builder()
                    .id("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
                    .description("description")
                    .name("release-ci")
                    .build()
            )

        iamServiceAccountResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val serviceAccountService = client.iam().serviceAccounts()

        val page = serviceAccountService.list()

        page.response().validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val serviceAccountService = client.iam().serviceAccounts()

        val iamServiceAccountResponse =
            serviceAccountService.delete("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")

        iamServiceAccountResponse.validate()
    }
}
