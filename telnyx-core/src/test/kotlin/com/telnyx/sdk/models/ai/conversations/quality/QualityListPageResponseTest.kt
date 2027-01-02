// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.conversations.quality

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import com.telnyx.sdk.models.ai.assistants.deleted.InferenceEmbeddingMeta
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class QualityListPageResponseTest {

    @Test
    fun create() {
        val qualityListPageResponse =
            QualityListPageResponse.builder()
                .addData(
                    ConversationQuality.builder()
                        .assistantId("assistant-6fa1f2b4-1b2c-4d3e-9f10-2a3b4c5d6e7f")
                        .assistantTurnCount(7L)
                        .assistantVersionId("20250812T114318034399")
                        .conversationId("1d3c7b9a-5e2f-4a61-8b0d-7c9e2f4a6b13")
                        .durationMs(65000L)
                        .endReason(ConversationQuality.EndReason.ASSISTANT_HANGUP)
                        .endedAt(OffsetDateTime.parse("2026-11-20T12:01:05Z"))
                        .errorCount(0L)
                        .llmFailure(false)
                        .loopDetected(false)
                        .maxRepeatedReplies(1L)
                        .responseLatencyP50Ms(820L)
                        .responseLatencyP95Ms(1900L)
                        .silenceTimeoutCount(1L)
                        .startedAt(OffsetDateTime.parse("2026-11-20T12:00:00Z"))
                        .sttFailure(false)
                        .taskSuccess(true)
                        .timeToFirstSpeechMs(1250L)
                        .ttsFailure(false)
                        .userTurnCount(6L)
                        .build()
                )
                .meta(
                    InferenceEmbeddingMeta.builder()
                        .pageNumber(0L)
                        .pageSize(0L)
                        .totalPages(0L)
                        .totalResults(0L)
                        .build()
                )
                .build()

        assertThat(qualityListPageResponse.data())
            .containsExactly(
                ConversationQuality.builder()
                    .assistantId("assistant-6fa1f2b4-1b2c-4d3e-9f10-2a3b4c5d6e7f")
                    .assistantTurnCount(7L)
                    .assistantVersionId("20250812T114318034399")
                    .conversationId("1d3c7b9a-5e2f-4a61-8b0d-7c9e2f4a6b13")
                    .durationMs(65000L)
                    .endReason(ConversationQuality.EndReason.ASSISTANT_HANGUP)
                    .endedAt(OffsetDateTime.parse("2026-11-20T12:01:05Z"))
                    .errorCount(0L)
                    .llmFailure(false)
                    .loopDetected(false)
                    .maxRepeatedReplies(1L)
                    .responseLatencyP50Ms(820L)
                    .responseLatencyP95Ms(1900L)
                    .silenceTimeoutCount(1L)
                    .startedAt(OffsetDateTime.parse("2026-11-20T12:00:00Z"))
                    .sttFailure(false)
                    .taskSuccess(true)
                    .timeToFirstSpeechMs(1250L)
                    .ttsFailure(false)
                    .userTurnCount(6L)
                    .build()
            )
        assertThat(qualityListPageResponse.meta())
            .isEqualTo(
                InferenceEmbeddingMeta.builder()
                    .pageNumber(0L)
                    .pageSize(0L)
                    .totalPages(0L)
                    .totalResults(0L)
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val qualityListPageResponse =
            QualityListPageResponse.builder()
                .addData(
                    ConversationQuality.builder()
                        .assistantId("assistant-6fa1f2b4-1b2c-4d3e-9f10-2a3b4c5d6e7f")
                        .assistantTurnCount(7L)
                        .assistantVersionId("20250812T114318034399")
                        .conversationId("1d3c7b9a-5e2f-4a61-8b0d-7c9e2f4a6b13")
                        .durationMs(65000L)
                        .endReason(ConversationQuality.EndReason.ASSISTANT_HANGUP)
                        .endedAt(OffsetDateTime.parse("2026-11-20T12:01:05Z"))
                        .errorCount(0L)
                        .llmFailure(false)
                        .loopDetected(false)
                        .maxRepeatedReplies(1L)
                        .responseLatencyP50Ms(820L)
                        .responseLatencyP95Ms(1900L)
                        .silenceTimeoutCount(1L)
                        .startedAt(OffsetDateTime.parse("2026-11-20T12:00:00Z"))
                        .sttFailure(false)
                        .taskSuccess(true)
                        .timeToFirstSpeechMs(1250L)
                        .ttsFailure(false)
                        .userTurnCount(6L)
                        .build()
                )
                .meta(
                    InferenceEmbeddingMeta.builder()
                        .pageNumber(0L)
                        .pageSize(0L)
                        .totalPages(0L)
                        .totalResults(0L)
                        .build()
                )
                .build()

        val roundtrippedQualityListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(qualityListPageResponse),
                jacksonTypeRef<QualityListPageResponse>(),
            )

        assertThat(roundtrippedQualityListPageResponse).isEqualTo(qualityListPageResponse)
    }
}
