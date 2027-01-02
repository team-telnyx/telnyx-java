// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.meetingbotlogingroups.logins

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class LoginCreateResponseTest {

    @Test
    fun create() {
        val loginCreateResponse =
            LoginCreateResponse.builder()
                .data(
                    MeetingBotLogin.builder()
                        .id("bl_2E02VLfW09v3ec1q")
                        .consecutiveSignInFailures(0L)
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .email("email")
                        .isActive(true)
                        .lastSignInFailedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .lastSignInSucceededAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .lastUsedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .status(MeetingBotLogin.Status.UNUSED)
                        .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .workspaceDomain("workspace_domain")
                        .build()
                )
                .build()

        assertThat(loginCreateResponse.data())
            .isEqualTo(
                MeetingBotLogin.builder()
                    .id("bl_2E02VLfW09v3ec1q")
                    .consecutiveSignInFailures(0L)
                    .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .email("email")
                    .isActive(true)
                    .lastSignInFailedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .lastSignInSucceededAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .lastUsedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .status(MeetingBotLogin.Status.UNUSED)
                    .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .workspaceDomain("workspace_domain")
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val loginCreateResponse =
            LoginCreateResponse.builder()
                .data(
                    MeetingBotLogin.builder()
                        .id("bl_2E02VLfW09v3ec1q")
                        .consecutiveSignInFailures(0L)
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .email("email")
                        .isActive(true)
                        .lastSignInFailedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .lastSignInSucceededAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .lastUsedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .status(MeetingBotLogin.Status.UNUSED)
                        .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .workspaceDomain("workspace_domain")
                        .build()
                )
                .build()

        val roundtrippedLoginCreateResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(loginCreateResponse),
                jacksonTypeRef<LoginCreateResponse>(),
            )

        assertThat(roundtrippedLoginCreateResponse).isEqualTo(loginCreateResponse)
    }
}
