// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.conversations.quality

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ConversationQualityTest {

    @Test
    fun create() {
        val conversationQuality =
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

        assertThat(conversationQuality.assistantId())
            .isEqualTo("assistant-6fa1f2b4-1b2c-4d3e-9f10-2a3b4c5d6e7f")
        assertThat(conversationQuality.assistantTurnCount()).isEqualTo(7L)
        assertThat(conversationQuality.assistantVersionId()).contains("20250812T114318034399")
        assertThat(conversationQuality.conversationId())
            .isEqualTo("1d3c7b9a-5e2f-4a61-8b0d-7c9e2f4a6b13")
        assertThat(conversationQuality.durationMs()).isEqualTo(65000L)
        assertThat(conversationQuality.endReason())
            .isEqualTo(ConversationQuality.EndReason.ASSISTANT_HANGUP)
        assertThat(conversationQuality.endedAt())
            .isEqualTo(OffsetDateTime.parse("2026-11-20T12:01:05Z"))
        assertThat(conversationQuality.errorCount()).isEqualTo(0L)
        assertThat(conversationQuality.llmFailure()).isEqualTo(false)
        assertThat(conversationQuality.loopDetected()).isEqualTo(false)
        assertThat(conversationQuality.maxRepeatedReplies()).isEqualTo(1L)
        assertThat(conversationQuality.responseLatencyP50Ms()).contains(820L)
        assertThat(conversationQuality.responseLatencyP95Ms()).contains(1900L)
        assertThat(conversationQuality.silenceTimeoutCount()).isEqualTo(1L)
        assertThat(conversationQuality.startedAt())
            .isEqualTo(OffsetDateTime.parse("2026-11-20T12:00:00Z"))
        assertThat(conversationQuality.sttFailure()).isEqualTo(false)
        assertThat(conversationQuality.taskSuccess()).contains(true)
        assertThat(conversationQuality.timeToFirstSpeechMs()).contains(1250L)
        assertThat(conversationQuality.ttsFailure()).isEqualTo(false)
        assertThat(conversationQuality.userTurnCount()).isEqualTo(6L)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val conversationQuality =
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

        val roundtrippedConversationQuality =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(conversationQuality),
                jacksonTypeRef<ConversationQuality>(),
            )

        assertThat(roundtrippedConversationQuality).isEqualTo(conversationQuality)
    }
}
