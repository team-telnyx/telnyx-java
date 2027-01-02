// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClient
import com.telnyx.sdk.models.agentrepos.AgentRepoRetrieveEventsParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class AgentRepoServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieveEvents() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val agentRepoService = client.agentRepos()

        val response =
            agentRepoService.retrieveEvents(
                AgentRepoRetrieveEventsParams.builder().cursor("cursor").limit(1L).build()
            )

        response.validate()
    }
}
