// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.iam.serviceaccounts

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClientAsync
import com.telnyx.sdk.models.iam.serviceaccounts.tokens.TokenCreateParams
import com.telnyx.sdk.models.iam.serviceaccounts.tokens.TokenDeleteParams
import com.telnyx.sdk.models.iam.serviceaccounts.tokens.TokenRetrieveParams
import com.telnyx.sdk.models.iam.serviceaccounts.tokens.TokenUpdateParams
import java.time.OffsetDateTime
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class TokenServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val tokenServiceAsync = client.iam().serviceAccounts().tokens()

        val tokenFuture =
            tokenServiceAsync.create(
                TokenCreateParams.builder()
                    .id("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
                    .name("release-pipeline")
                    .expiresAt(OffsetDateTime.parse("2027-05-24T00:00:00Z"))
                    .addTag("ci")
                    .build()
            )

        val token = tokenFuture.get()
        token.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieve() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val tokenServiceAsync = client.iam().serviceAccounts().tokens()

        val iamServiceAccountTokenResponseFuture =
            tokenServiceAsync.retrieve(
                TokenRetrieveParams.builder()
                    .id("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
                    .tokenId("SAT01A1D0299A618C233DCFFB31B8490913")
                    .build()
            )

        val iamServiceAccountTokenResponse = iamServiceAccountTokenResponseFuture.get()
        iamServiceAccountTokenResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun update() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val tokenServiceAsync = client.iam().serviceAccounts().tokens()

        val iamServiceAccountTokenResponseFuture =
            tokenServiceAsync.update(
                TokenUpdateParams.builder()
                    .id("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
                    .tokenId("SAT01A1D0299A618C233DCFFB31B8490913")
                    .name("x")
                    .addTag("ci")
                    .addTag("numbers")
                    .build()
            )

        val iamServiceAccountTokenResponse = iamServiceAccountTokenResponseFuture.get()
        iamServiceAccountTokenResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val tokenServiceAsync = client.iam().serviceAccounts().tokens()

        val pageFuture = tokenServiceAsync.list("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")

        val page = pageFuture.get()
        page.response().validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val tokenServiceAsync = client.iam().serviceAccounts().tokens()

        val iamServiceAccountTokenResponseFuture =
            tokenServiceAsync.delete(
                TokenDeleteParams.builder()
                    .id("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
                    .tokenId("SAT01A1D0299A618C233DCFFB31B8490913")
                    .build()
            )

        val iamServiceAccountTokenResponse = iamServiceAccountTokenResponseFuture.get()
        iamServiceAccountTokenResponse.validate()
    }
}
