// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClientAsync
import com.telnyx.sdk.models.agentrepos.AgentRepoRetrieveEventsParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class AgentRepoServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieveEvents() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val agentRepoServiceAsync = client.agentRepos()

        val responseFuture =
            agentRepoServiceAsync.retrieveEvents(
                AgentRepoRetrieveEventsParams.builder().cursor("cursor").limit(1L).build()
            )

        val response = responseFuture.get()
        response.validate()
    }
}
