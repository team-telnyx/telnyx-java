// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.meetingsessions

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class MeetingSessionDeleteTranscriptResponseTest {

    @Test
    fun create() {
        val meetingSessionDeleteTranscriptResponse =
            MeetingSessionDeleteTranscriptResponse.builder()
                .data(
                    MeetingSessionDeleteTranscriptResponse.Data.builder()
                        .meetingSessionId("mtgsess_a1b2c3d4-e5f6-7890-abcd-ef1234567890")
                        .segmentsDeleted(412L)
                        .transcriptDeletedAt(OffsetDateTime.parse("2026-11-18T01:02:03.000Z"))
                        .build()
                )
                .build()

        assertThat(meetingSessionDeleteTranscriptResponse.data())
            .isEqualTo(
                MeetingSessionDeleteTranscriptResponse.Data.builder()
                    .meetingSessionId("mtgsess_a1b2c3d4-e5f6-7890-abcd-ef1234567890")
                    .segmentsDeleted(412L)
                    .transcriptDeletedAt(OffsetDateTime.parse("2026-11-18T01:02:03.000Z"))
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val meetingSessionDeleteTranscriptResponse =
            MeetingSessionDeleteTranscriptResponse.builder()
                .data(
                    MeetingSessionDeleteTranscriptResponse.Data.builder()
                        .meetingSessionId("mtgsess_a1b2c3d4-e5f6-7890-abcd-ef1234567890")
                        .segmentsDeleted(412L)
                        .transcriptDeletedAt(OffsetDateTime.parse("2026-11-18T01:02:03.000Z"))
                        .build()
                )
                .build()

        val roundtrippedMeetingSessionDeleteTranscriptResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(meetingSessionDeleteTranscriptResponse),
                jacksonTypeRef<MeetingSessionDeleteTranscriptResponse>(),
            )

        assertThat(roundtrippedMeetingSessionDeleteTranscriptResponse)
            .isEqualTo(meetingSessionDeleteTranscriptResponse)
    }
}
