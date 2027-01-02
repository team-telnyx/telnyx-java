// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.assistants.deleted

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class InferenceEmbeddingMetaTest {

    @Test
    fun create() {
        val inferenceEmbeddingMeta =
            InferenceEmbeddingMeta.builder()
                .pageNumber(0L)
                .pageSize(0L)
                .totalPages(0L)
                .totalResults(0L)
                .build()

        assertThat(inferenceEmbeddingMeta.pageNumber()).isEqualTo(0L)
        assertThat(inferenceEmbeddingMeta.pageSize()).isEqualTo(0L)
        assertThat(inferenceEmbeddingMeta.totalPages()).isEqualTo(0L)
        assertThat(inferenceEmbeddingMeta.totalResults()).isEqualTo(0L)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val inferenceEmbeddingMeta =
            InferenceEmbeddingMeta.builder()
                .pageNumber(0L)
                .pageSize(0L)
                .totalPages(0L)
                .totalResults(0L)
                .build()

        val roundtrippedInferenceEmbeddingMeta =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(inferenceEmbeddingMeta),
                jacksonTypeRef<InferenceEmbeddingMeta>(),
            )

        assertThat(roundtrippedInferenceEmbeddingMeta).isEqualTo(inferenceEmbeddingMeta)
    }
}
