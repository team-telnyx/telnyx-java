// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.missions

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class InferenceMissionsMetaTest {

    @Test
    fun create() {
        val inferenceMissionsMeta =
            InferenceMissionsMeta.builder()
                .pageNumber(0L)
                .pageSize(0L)
                .totalPages(0L)
                .totalResults(0L)
                .build()

        assertThat(inferenceMissionsMeta.pageNumber()).isEqualTo(0L)
        assertThat(inferenceMissionsMeta.pageSize()).isEqualTo(0L)
        assertThat(inferenceMissionsMeta.totalPages()).isEqualTo(0L)
        assertThat(inferenceMissionsMeta.totalResults()).isEqualTo(0L)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val inferenceMissionsMeta =
            InferenceMissionsMeta.builder()
                .pageNumber(0L)
                .pageSize(0L)
                .totalPages(0L)
                .totalResults(0L)
                .build()

        val roundtrippedInferenceMissionsMeta =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(inferenceMissionsMeta),
                jacksonTypeRef<InferenceMissionsMeta>(),
            )

        assertThat(roundtrippedInferenceMissionsMeta).isEqualTo(inferenceMissionsMeta)
    }
}
