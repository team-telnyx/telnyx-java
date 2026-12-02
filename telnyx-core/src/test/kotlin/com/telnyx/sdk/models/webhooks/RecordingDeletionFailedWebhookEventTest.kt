// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.webhooks

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class RecordingDeletionFailedWebhookEventTest {

    @Test
    fun create() {
        val recordingDeletionFailedWebhookEvent =
            RecordingDeletionFailedWebhookEvent.builder()
                .id("whdel_9f2c...")
                .data(
                    RecordingDeletionFailedWebhookEvent.Data.builder()
                        .deleteAfter(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .failureReason(
                            RecordingDeletionFailedWebhookEvent.Data.FailureReason
                                .PROVIDER_ERROR_4XX
                        )
                        .sessionId("session_id")
                        .build()
                )
                .event(RecordingDeletionFailedWebhookEvent.Event.RECORDING_DELETION_FAILED)
                .occurredAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .version("1")
                .build()

        assertThat(recordingDeletionFailedWebhookEvent.id()).isEqualTo("whdel_9f2c...")
        assertThat(recordingDeletionFailedWebhookEvent.data())
            .isEqualTo(
                RecordingDeletionFailedWebhookEvent.Data.builder()
                    .deleteAfter(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .failureReason(
                        RecordingDeletionFailedWebhookEvent.Data.FailureReason.PROVIDER_ERROR_4XX
                    )
                    .sessionId("session_id")
                    .build()
            )
        assertThat(recordingDeletionFailedWebhookEvent.event())
            .isEqualTo(RecordingDeletionFailedWebhookEvent.Event.RECORDING_DELETION_FAILED)
        assertThat(recordingDeletionFailedWebhookEvent.occurredAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(recordingDeletionFailedWebhookEvent.version()).isEqualTo("1")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val recordingDeletionFailedWebhookEvent =
            RecordingDeletionFailedWebhookEvent.builder()
                .id("whdel_9f2c...")
                .data(
                    RecordingDeletionFailedWebhookEvent.Data.builder()
                        .deleteAfter(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .failureReason(
                            RecordingDeletionFailedWebhookEvent.Data.FailureReason
                                .PROVIDER_ERROR_4XX
                        )
                        .sessionId("session_id")
                        .build()
                )
                .event(RecordingDeletionFailedWebhookEvent.Event.RECORDING_DELETION_FAILED)
                .occurredAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .version("1")
                .build()

        val roundtrippedRecordingDeletionFailedWebhookEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(recordingDeletionFailedWebhookEvent),
                jacksonTypeRef<RecordingDeletionFailedWebhookEvent>(),
            )

        assertThat(roundtrippedRecordingDeletionFailedWebhookEvent)
            .isEqualTo(recordingDeletionFailedWebhookEvent)
    }
}
