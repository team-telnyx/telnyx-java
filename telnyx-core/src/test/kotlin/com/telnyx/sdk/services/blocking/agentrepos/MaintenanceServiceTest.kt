// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.agentrepos

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClient
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class MaintenanceServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun sweep() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val maintenanceService = client.agentRepos().maintenance()

        val response = maintenanceService.sweep()

        response.validate()
    }
}
