// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.webhooks

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class RecordingDeletedWebhookEventTest {

    @Test
    fun create() {
        val recordingDeletedWebhookEvent =
            RecordingDeletedWebhookEvent.builder()
                .id("whdel_9f2c...")
                .data(
                    RecordingDeletedWebhookEvent.Data.builder()
                        .deleteAfter(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .deletedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .sessionId("session_id")
                        .build()
                )
                .event(RecordingDeletedWebhookEvent.Event.RECORDING_DELETED)
                .occurredAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .version("1")
                .build()

        assertThat(recordingDeletedWebhookEvent.id()).isEqualTo("whdel_9f2c...")
        assertThat(recordingDeletedWebhookEvent.data())
            .isEqualTo(
                RecordingDeletedWebhookEvent.Data.builder()
                    .deleteAfter(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .deletedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .sessionId("session_id")
                    .build()
            )
        assertThat(recordingDeletedWebhookEvent.event())
            .isEqualTo(RecordingDeletedWebhookEvent.Event.RECORDING_DELETED)
        assertThat(recordingDeletedWebhookEvent.occurredAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(recordingDeletedWebhookEvent.version()).isEqualTo("1")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val recordingDeletedWebhookEvent =
            RecordingDeletedWebhookEvent.builder()
                .id("whdel_9f2c...")
                .data(
                    RecordingDeletedWebhookEvent.Data.builder()
                        .deleteAfter(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .deletedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .sessionId("session_id")
                        .build()
                )
                .event(RecordingDeletedWebhookEvent.Event.RECORDING_DELETED)
                .occurredAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .version("1")
                .build()

        val roundtrippedRecordingDeletedWebhookEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(recordingDeletedWebhookEvent),
                jacksonTypeRef<RecordingDeletedWebhookEvent>(),
            )

        assertThat(roundtrippedRecordingDeletedWebhookEvent).isEqualTo(recordingDeletedWebhookEvent)
    }
}
