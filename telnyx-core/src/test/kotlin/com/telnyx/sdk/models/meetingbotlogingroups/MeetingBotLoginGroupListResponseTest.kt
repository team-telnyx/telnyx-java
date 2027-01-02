// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.meetingbotlogingroups

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import com.telnyx.sdk.models.meetingbotlogingroups.logins.MeetingBotLogin
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class MeetingBotLoginGroupListResponseTest {

    @Test
    fun create() {
        val meetingBotLoginGroupListResponse =
            MeetingBotLoginGroupListResponse.builder()
                .addData(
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
                                .lastSignInFailedAt(
                                    OffsetDateTime.parse("2019-12-27T18:11:19.117Z")
                                )
                                .lastSignInSucceededAt(
                                    OffsetDateTime.parse("2019-12-27T18:11:19.117Z")
                                )
                                .lastUsedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                                .status(MeetingBotLogin.Status.UNUSED)
                                .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                                .workspaceDomain("workspace_domain")
                                .build()
                        )
                        .name("name")
                        .platform(MeetingBotLoginGroup.Platform.GOOGLE_MEET)
                        .build()
                )
                .build()

        assertThat(meetingBotLoginGroupListResponse.data())
            .containsExactly(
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
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val meetingBotLoginGroupListResponse =
            MeetingBotLoginGroupListResponse.builder()
                .addData(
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
                                .lastSignInFailedAt(
                                    OffsetDateTime.parse("2019-12-27T18:11:19.117Z")
                                )
                                .lastSignInSucceededAt(
                                    OffsetDateTime.parse("2019-12-27T18:11:19.117Z")
                                )
                                .lastUsedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                                .status(MeetingBotLogin.Status.UNUSED)
                                .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                                .workspaceDomain("workspace_domain")
                                .build()
                        )
                        .name("name")
                        .platform(MeetingBotLoginGroup.Platform.GOOGLE_MEET)
                        .build()
                )
                .build()

        val roundtrippedMeetingBotLoginGroupListResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(meetingBotLoginGroupListResponse),
                jacksonTypeRef<MeetingBotLoginGroupListResponse>(),
            )

        assertThat(roundtrippedMeetingBotLoginGroupListResponse)
            .isEqualTo(meetingBotLoginGroupListResponse)
    }
}
