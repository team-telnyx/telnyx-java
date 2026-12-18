// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.meetingbotlogingroups

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClientAsync
import com.telnyx.sdk.models.meetingbotlogingroups.logins.LoginCreateParams
import com.telnyx.sdk.models.meetingbotlogingroups.logins.LoginDeleteParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class LoginServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val loginServiceAsync = client.meetingBotLoginGroups().logins()

        val loginFuture =
            loginServiceAsync.create(
                LoginCreateParams.builder()
                    .id("id")
                    .body(
                        LoginCreateParams.Body.TeamsLogin.builder()
                            .email("bot1@bots.example.com")
                            .password("example-password")
                            .build()
                    )
                    .build()
            )

        val login = loginFuture.get()
        login.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val loginServiceAsync = client.meetingBotLoginGroups().logins()

        val future =
            loginServiceAsync.delete(
                LoginDeleteParams.builder().id("id").loginId("login_id").build()
            )

        val response = future.get()
    }
}
