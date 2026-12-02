// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.actions

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class IamPaginationMetaTest {

    @Test
    fun create() {
        val iamPaginationMeta =
            IamPaginationMeta.builder()
                .pageNumber(0L)
                .pageSize(0L)
                .totalPages(0L)
                .totalResults(0L)
                .build()

        assertThat(iamPaginationMeta.pageNumber()).isEqualTo(0L)
        assertThat(iamPaginationMeta.pageSize()).isEqualTo(0L)
        assertThat(iamPaginationMeta.totalPages()).isEqualTo(0L)
        assertThat(iamPaginationMeta.totalResults()).isEqualTo(0L)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val iamPaginationMeta =
            IamPaginationMeta.builder()
                .pageNumber(0L)
                .pageSize(0L)
                .totalPages(0L)
                .totalResults(0L)
                .build()

        val roundtrippedIamPaginationMeta =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(iamPaginationMeta),
                jacksonTypeRef<IamPaginationMeta>(),
            )

        assertThat(roundtrippedIamPaginationMeta).isEqualTo(iamPaginationMeta)
    }
}
