// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.agentrepos

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClientAsync
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class MaintenanceServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun sweep() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val maintenanceServiceAsync = client.agentRepos().maintenance()

        val responseFuture = maintenanceServiceAsync.sweep()

        val response = responseFuture.get()
        response.validate()
    }
}
