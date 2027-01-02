// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.meetingbotlogingroups

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import com.telnyx.sdk.models.meetingbotlogingroups.logins.MeetingBotLogin
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class MeetingBotLoginGroupTest {

    @Test
    fun create() {
        val meetingBotLoginGroup =
            MeetingBotLoginGroup.builder()
                .id("blg_Ab12Cd34Ef56Gh78")
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .addLogin(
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
                .name("name")
                .platform(MeetingBotLoginGroup.Platform.GOOGLE_MEET)
                .build()

        assertThat(meetingBotLoginGroup.id()).isEqualTo("blg_Ab12Cd34Ef56Gh78")
        assertThat(meetingBotLoginGroup.createdAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(meetingBotLoginGroup.logins())
            .containsExactly(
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
        assertThat(meetingBotLoginGroup.name()).isEqualTo("name")
        assertThat(meetingBotLoginGroup.platform())
            .isEqualTo(MeetingBotLoginGroup.Platform.GOOGLE_MEET)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val meetingBotLoginGroup =
            MeetingBotLoginGroup.builder()
                .id("blg_Ab12Cd34Ef56Gh78")
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .addLogin(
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
                .name("name")
                .platform(MeetingBotLoginGroup.Platform.GOOGLE_MEET)
                .build()

        val roundtrippedMeetingBotLoginGroup =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(meetingBotLoginGroup),
                jacksonTypeRef<MeetingBotLoginGroup>(),
            )

        assertThat(roundtrippedMeetingBotLoginGroup).isEqualTo(meetingBotLoginGroup)
    }
}
