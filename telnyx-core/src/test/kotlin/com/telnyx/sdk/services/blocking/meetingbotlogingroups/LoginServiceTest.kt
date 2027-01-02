// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.meetingbotlogingroups

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClient
import com.telnyx.sdk.models.meetingbotlogingroups.logins.LoginCreateParams
import com.telnyx.sdk.models.meetingbotlogingroups.logins.LoginDeleteParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class LoginServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val loginService = client.meetingBotLoginGroups().logins()

        val login =
            loginService.create(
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

        login.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val loginService = client.meetingBotLoginGroups().logins()

        loginService.delete(LoginDeleteParams.builder().id("id").loginId("login_id").build())
    }
}
