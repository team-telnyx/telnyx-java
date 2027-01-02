// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.agentrepos

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClient
import com.telnyx.sdk.models.agentrepos.usage.UsageRetrieveOperationsParams
import java.time.OffsetDateTime
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class UsageServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val usageService = client.agentRepos().usage()

        val usages = usageService.list()

        usages.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieveOperations() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val usageService = client.agentRepos().usage()

        val response =
            usageService.retrieveOperations(
                UsageRetrieveOperationsParams.builder()
                    .from(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .to(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )

        response.validate()
    }
}
