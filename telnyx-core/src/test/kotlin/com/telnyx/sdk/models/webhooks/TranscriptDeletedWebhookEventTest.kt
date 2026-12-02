// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.webhooks

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TranscriptDeletedWebhookEventTest {

    @Test
    fun create() {
        val transcriptDeletedWebhookEvent =
            TranscriptDeletedWebhookEvent.builder()
                .id("whdel_9f2c...")
                .data(
                    TranscriptDeletedWebhookEvent.Data.builder()
                        .deletedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .segmentCount(0L)
                        .sessionId("session_id")
                        .build()
                )
                .event(TranscriptDeletedWebhookEvent.Event.TRANSCRIPT_DELETED)
                .occurredAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .version("1")
                .build()

        assertThat(transcriptDeletedWebhookEvent.id()).isEqualTo("whdel_9f2c...")
        assertThat(transcriptDeletedWebhookEvent.data())
            .isEqualTo(
                TranscriptDeletedWebhookEvent.Data.builder()
                    .deletedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .segmentCount(0L)
                    .sessionId("session_id")
                    .build()
            )
        assertThat(transcriptDeletedWebhookEvent.event())
            .isEqualTo(TranscriptDeletedWebhookEvent.Event.TRANSCRIPT_DELETED)
        assertThat(transcriptDeletedWebhookEvent.occurredAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(transcriptDeletedWebhookEvent.version()).isEqualTo("1")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val transcriptDeletedWebhookEvent =
            TranscriptDeletedWebhookEvent.builder()
                .id("whdel_9f2c...")
                .data(
                    TranscriptDeletedWebhookEvent.Data.builder()
                        .deletedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .segmentCount(0L)
                        .sessionId("session_id")
                        .build()
                )
                .event(TranscriptDeletedWebhookEvent.Event.TRANSCRIPT_DELETED)
                .occurredAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .version("1")
                .build()

        val roundtrippedTranscriptDeletedWebhookEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(transcriptDeletedWebhookEvent),
                jacksonTypeRef<TranscriptDeletedWebhookEvent>(),
            )

        assertThat(roundtrippedTranscriptDeletedWebhookEvent)
            .isEqualTo(transcriptDeletedWebhookEvent)
    }
}
