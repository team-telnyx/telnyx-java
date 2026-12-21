// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.meetingbotlogingroups.logins

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class MeetingBotLoginTest {

    @Test
    fun create() {
        val meetingBotLogin =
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

        assertThat(meetingBotLogin.id()).isEqualTo("bl_2E02VLfW09v3ec1q")
        assertThat(meetingBotLogin.consecutiveSignInFailures()).isEqualTo(0L)
        assertThat(meetingBotLogin.createdAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(meetingBotLogin.email()).isEqualTo("email")
        assertThat(meetingBotLogin.isActive()).isEqualTo(true)
        assertThat(meetingBotLogin.lastSignInFailedAt())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(meetingBotLogin.lastSignInSucceededAt())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(meetingBotLogin.lastUsedAt())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(meetingBotLogin.status()).isEqualTo(MeetingBotLogin.Status.UNUSED)
        assertThat(meetingBotLogin.updatedAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(meetingBotLogin.workspaceDomain()).contains("workspace_domain")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val meetingBotLogin =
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

        val roundtrippedMeetingBotLogin =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(meetingBotLogin),
                jacksonTypeRef<MeetingBotLogin>(),
            )

        assertThat(roundtrippedMeetingBotLogin).isEqualTo(meetingBotLogin)
    }
}
