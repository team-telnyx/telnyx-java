// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.meetingbotlogingroups.logins

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class LoginCreateParamsTest {

    @Test
    fun create() {
        LoginCreateParams.builder()
            .id("id")
            .body(
                LoginCreateParams.Body.TeamsLogin.builder()
                    .email("bot1@bots.example.com")
                    .password("example-password")
                    .build()
            )
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            LoginCreateParams.builder()
                .id("id")
                .body(
                    LoginCreateParams.Body.TeamsLogin.builder()
                        .email("bot1@bots.example.com")
                        .password("example-password")
                        .build()
                )
                .build()

        assertThat(params._pathParam(0)).isEqualTo("id")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            LoginCreateParams.builder()
                .id("id")
                .body(
                    LoginCreateParams.Body.TeamsLogin.builder()
                        .email("bot1@bots.example.com")
                        .password("example-password")
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body)
            .isEqualTo(
                LoginCreateParams.Body.ofTeamsLogin(
                    LoginCreateParams.Body.TeamsLogin.builder()
                        .email("bot1@bots.example.com")
                        .password("example-password")
                        .build()
                )
            )
    }
}
