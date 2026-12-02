// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.meetingsessions

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class MeetingSessionRetrieveMeetingResponseTest {

    @Test
    fun create() {
        val meetingSessionRetrieveMeetingResponse =
            MeetingSessionRetrieveMeetingResponse.builder()
                .data(
                    MeetingSessionRetrieveMeetingResponse.Data.builder()
                        .counts(
                            MeetingSessionRetrieveMeetingResponse.Data.Counts.builder()
                                .chatMessages(0L)
                                .participants(1L)
                                .peak(1L)
                                .present(0L)
                                .truncated(false)
                                .build()
                        )
                        .endedAt(OffsetDateTime.parse("2026-11-24T10:31:12.000Z"))
                        .joinedAt(OffsetDateTime.parse("2026-11-24T10:00:00.000Z"))
                        .meetingUrl("https://meet.google.com/abc-defg-hij")
                        .addParticipantEvent(
                            MeetingSessionRetrieveMeetingResponse.Data.ParticipantEvent.builder()
                                .isHost(true)
                                .name("Ada L.")
                                .occurredAt(OffsetDateTime.parse("2026-11-24T10:00:01.000Z"))
                                .participantId("spaces/x/devices/12")
                                .relativeTs(1.0)
                                .type(
                                    MeetingSessionRetrieveMeetingResponse.Data.ParticipantEvent.Type
                                        .JOIN
                                )
                                .build()
                        )
                        .addParticipantEvent(
                            MeetingSessionRetrieveMeetingResponse.Data.ParticipantEvent.builder()
                                .isHost(true)
                                .name("Ada L.")
                                .occurredAt(OffsetDateTime.parse("2026-11-24T10:31:05.000Z"))
                                .participantId("spaces/x/devices/12")
                                .relativeTs(1865.0)
                                .type(
                                    MeetingSessionRetrieveMeetingResponse.Data.ParticipantEvent.Type
                                        .LEAVE
                                )
                                .build()
                        )
                        .addParticipant(
                            MeetingSessionRetrieveMeetingResponse.Data.Participant.builder()
                                .id("spaces/x/devices/12")
                                .email("ada@example.com")
                                .firstJoinedAt(OffsetDateTime.parse("2026-11-24T10:00:01.000Z"))
                                .isHost(true)
                                .lastLeftAt(OffsetDateTime.parse("2026-11-24T10:31:05.000Z"))
                                .name("Ada L.")
                                .status(
                                    MeetingSessionRetrieveMeetingResponse.Data.Participant.Status
                                        .LEFT
                                )
                                .talkTimeSeconds(312L)
                                .build()
                        )
                        .platform(MeetingSessionRetrieveMeetingResponse.Data.Platform.GOOGLE_MEET)
                        .sessionId("mtgsess_a1b2c3d4-e5f6-7890-abcd-ef1234567890")
                        .status(MeetingSessionRetrieveMeetingResponse.Data.Status.ENDED)
                        .title("Weekly pipeline review")
                        .titleSource(
                            MeetingSessionRetrieveMeetingResponse.Data.TitleSource.CALENDAR
                        )
                        .build()
                )
                .build()

        assertThat(meetingSessionRetrieveMeetingResponse.data())
            .isEqualTo(
                MeetingSessionRetrieveMeetingResponse.Data.builder()
                    .counts(
                        MeetingSessionRetrieveMeetingResponse.Data.Counts.builder()
                            .chatMessages(0L)
                            .participants(1L)
                            .peak(1L)
                            .present(0L)
                            .truncated(false)
                            .build()
                    )
                    .endedAt(OffsetDateTime.parse("2026-11-24T10:31:12.000Z"))
                    .joinedAt(OffsetDateTime.parse("2026-11-24T10:00:00.000Z"))
                    .meetingUrl("https://meet.google.com/abc-defg-hij")
                    .addParticipantEvent(
                        MeetingSessionRetrieveMeetingResponse.Data.ParticipantEvent.builder()
                            .isHost(true)
                            .name("Ada L.")
                            .occurredAt(OffsetDateTime.parse("2026-11-24T10:00:01.000Z"))
                            .participantId("spaces/x/devices/12")
                            .relativeTs(1.0)
                            .type(
                                MeetingSessionRetrieveMeetingResponse.Data.ParticipantEvent.Type
                                    .JOIN
                            )
                            .build()
                    )
                    .addParticipantEvent(
                        MeetingSessionRetrieveMeetingResponse.Data.ParticipantEvent.builder()
                            .isHost(true)
                            .name("Ada L.")
                            .occurredAt(OffsetDateTime.parse("2026-11-24T10:31:05.000Z"))
                            .participantId("spaces/x/devices/12")
                            .relativeTs(1865.0)
                            .type(
                                MeetingSessionRetrieveMeetingResponse.Data.ParticipantEvent.Type
                                    .LEAVE
                            )
                            .build()
                    )
                    .addParticipant(
                        MeetingSessionRetrieveMeetingResponse.Data.Participant.builder()
                            .id("spaces/x/devices/12")
                            .email("ada@example.com")
                            .firstJoinedAt(OffsetDateTime.parse("2026-11-24T10:00:01.000Z"))
                            .isHost(true)
                            .lastLeftAt(OffsetDateTime.parse("2026-11-24T10:31:05.000Z"))
                            .name("Ada L.")
                            .status(
                                MeetingSessionRetrieveMeetingResponse.Data.Participant.Status.LEFT
                            )
                            .talkTimeSeconds(312L)
                            .build()
                    )
                    .platform(MeetingSessionRetrieveMeetingResponse.Data.Platform.GOOGLE_MEET)
                    .sessionId("mtgsess_a1b2c3d4-e5f6-7890-abcd-ef1234567890")
                    .status(MeetingSessionRetrieveMeetingResponse.Data.Status.ENDED)
                    .title("Weekly pipeline review")
                    .titleSource(MeetingSessionRetrieveMeetingResponse.Data.TitleSource.CALENDAR)
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val meetingSessionRetrieveMeetingResponse =
            MeetingSessionRetrieveMeetingResponse.builder()
                .data(
                    MeetingSessionRetrieveMeetingResponse.Data.builder()
                        .counts(
                            MeetingSessionRetrieveMeetingResponse.Data.Counts.builder()
                                .chatMessages(0L)
                                .participants(1L)
                                .peak(1L)
                                .present(0L)
                                .truncated(false)
                                .build()
                        )
                        .endedAt(OffsetDateTime.parse("2026-11-24T10:31:12.000Z"))
                        .joinedAt(OffsetDateTime.parse("2026-11-24T10:00:00.000Z"))
                        .meetingUrl("https://meet.google.com/abc-defg-hij")
                        .addParticipantEvent(
                            MeetingSessionRetrieveMeetingResponse.Data.ParticipantEvent.builder()
                                .isHost(true)
                                .name("Ada L.")
                                .occurredAt(OffsetDateTime.parse("2026-11-24T10:00:01.000Z"))
                                .participantId("spaces/x/devices/12")
                                .relativeTs(1.0)
                                .type(
                                    MeetingSessionRetrieveMeetingResponse.Data.ParticipantEvent.Type
                                        .JOIN
                                )
                                .build()
                        )
                        .addParticipantEvent(
                            MeetingSessionRetrieveMeetingResponse.Data.ParticipantEvent.builder()
                                .isHost(true)
                                .name("Ada L.")
                                .occurredAt(OffsetDateTime.parse("2026-11-24T10:31:05.000Z"))
                                .participantId("spaces/x/devices/12")
                                .relativeTs(1865.0)
                                .type(
                                    MeetingSessionRetrieveMeetingResponse.Data.ParticipantEvent.Type
                                        .LEAVE
                                )
                                .build()
                        )
                        .addParticipant(
                            MeetingSessionRetrieveMeetingResponse.Data.Participant.builder()
                                .id("spaces/x/devices/12")
                                .email("ada@example.com")
                                .firstJoinedAt(OffsetDateTime.parse("2026-11-24T10:00:01.000Z"))
                                .isHost(true)
                                .lastLeftAt(OffsetDateTime.parse("2026-11-24T10:31:05.000Z"))
                                .name("Ada L.")
                                .status(
                                    MeetingSessionRetrieveMeetingResponse.Data.Participant.Status
                                        .LEFT
                                )
                                .talkTimeSeconds(312L)
                                .build()
                        )
                        .platform(MeetingSessionRetrieveMeetingResponse.Data.Platform.GOOGLE_MEET)
                        .sessionId("mtgsess_a1b2c3d4-e5f6-7890-abcd-ef1234567890")
                        .status(MeetingSessionRetrieveMeetingResponse.Data.Status.ENDED)
                        .title("Weekly pipeline review")
                        .titleSource(
                            MeetingSessionRetrieveMeetingResponse.Data.TitleSource.CALENDAR
                        )
                        .build()
                )
                .build()

        val roundtrippedMeetingSessionRetrieveMeetingResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(meetingSessionRetrieveMeetingResponse),
                jacksonTypeRef<MeetingSessionRetrieveMeetingResponse>(),
            )

        assertThat(roundtrippedMeetingSessionRetrieveMeetingResponse)
            .isEqualTo(meetingSessionRetrieveMeetingResponse)
    }
}
