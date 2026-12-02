// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.iam.serviceaccounts

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClient
import com.telnyx.sdk.models.iam.serviceaccounts.tokens.TokenCreateParams
import com.telnyx.sdk.models.iam.serviceaccounts.tokens.TokenDeleteParams
import com.telnyx.sdk.models.iam.serviceaccounts.tokens.TokenRetrieveParams
import com.telnyx.sdk.models.iam.serviceaccounts.tokens.TokenUpdateParams
import java.time.OffsetDateTime
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class TokenServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val tokenService = client.iam().serviceAccounts().tokens()

        val token =
            tokenService.create(
                TokenCreateParams.builder()
                    .id("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
                    .name("release-pipeline")
                    .expiresAt(OffsetDateTime.parse("2027-05-24T00:00:00Z"))
                    .addTag("ci")
                    .build()
            )

        token.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieve() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val tokenService = client.iam().serviceAccounts().tokens()

        val iamServiceAccountTokenResponse =
            tokenService.retrieve(
                TokenRetrieveParams.builder()
                    .id("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
                    .tokenId("SAT01A1D0299A618C233DCFFB31B8490913")
                    .build()
            )

        iamServiceAccountTokenResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun update() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val tokenService = client.iam().serviceAccounts().tokens()

        val iamServiceAccountTokenResponse =
            tokenService.update(
                TokenUpdateParams.builder()
                    .id("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
                    .tokenId("SAT01A1D0299A618C233DCFFB31B8490913")
                    .name("x")
                    .addTag("ci")
                    .addTag("numbers")
                    .build()
            )

        iamServiceAccountTokenResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val tokenService = client.iam().serviceAccounts().tokens()

        val page = tokenService.list("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")

        page.response().validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val tokenService = client.iam().serviceAccounts().tokens()

        val iamServiceAccountTokenResponse =
            tokenService.delete(
                TokenDeleteParams.builder()
                    .id("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
                    .tokenId("SAT01A1D0299A618C233DCFFB31B8490913")
                    .build()
            )

        iamServiceAccountTokenResponse.validate()
    }
}
