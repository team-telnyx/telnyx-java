// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.iam

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClient
import com.telnyx.sdk.models.iam.grants.GrantCreateParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class GrantServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val grantService = client.iam().grants()

        val iamGrantResponse =
            grantService.create(
                GrantCreateParams.builder()
                    .principalId("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
                    .principalType(GrantCreateParams.PrincipalType.SERVICE_ACCOUNT)
                    .roleId("8c4a9715-0246-4c6f-9eca-390e13bd8af0")
                    .build()
            )

        iamGrantResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val grantService = client.iam().grants()

        val page = grantService.list()

        page.response().validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val grantService = client.iam().grants()

        val iamGrantResponse = grantService.delete("c93f1a5e-7b24-4d86-9e0a-1f5b3c7d2e48")

        iamGrantResponse.validate()
    }
}
