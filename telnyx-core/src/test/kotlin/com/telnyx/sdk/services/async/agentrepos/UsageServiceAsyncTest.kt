// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.agentrepos

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClientAsync
import com.telnyx.sdk.models.agentrepos.usage.UsageRetrieveOperationsParams
import java.time.OffsetDateTime
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class UsageServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val usageServiceAsync = client.agentRepos().usage()

        val usagesFuture = usageServiceAsync.list()

        val usages = usagesFuture.get()
        usages.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieveOperations() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val usageServiceAsync = client.agentRepos().usage()

        val responseFuture =
            usageServiceAsync.retrieveOperations(
                UsageRetrieveOperationsParams.builder()
                    .from(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .to(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }
}
