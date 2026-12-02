// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.iam

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClient
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class ActionServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieve() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val actionService = client.iam().actions()

        val action = actionService.retrieve("number_order.create")

        action.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val actionService = client.iam().actions()

        val page = actionService.list()

        page.response().validate()
    }
}
