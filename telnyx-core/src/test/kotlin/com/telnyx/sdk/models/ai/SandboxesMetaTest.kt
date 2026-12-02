// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SandboxesMetaTest {

    @Test
    fun create() {
        val sandboxesMeta =
            SandboxesMeta.builder()
                .pageNumber(0L)
                .pageSize(0L)
                .totalPages(0L)
                .totalResults(0L)
                .build()

        assertThat(sandboxesMeta.pageNumber()).isEqualTo(0L)
        assertThat(sandboxesMeta.pageSize()).isEqualTo(0L)
        assertThat(sandboxesMeta.totalPages()).isEqualTo(0L)
        assertThat(sandboxesMeta.totalResults()).isEqualTo(0L)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val sandboxesMeta =
            SandboxesMeta.builder()
                .pageNumber(0L)
                .pageSize(0L)
                .totalPages(0L)
                .totalResults(0L)
                .build()

        val roundtrippedSandboxesMeta =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(sandboxesMeta),
                jacksonTypeRef<SandboxesMeta>(),
            )

        assertThat(roundtrippedSandboxesMeta).isEqualTo(sandboxesMeta)
    }
}
