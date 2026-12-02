// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.sttintegrations

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CommunitySttEngineListMetaTest {

    @Test
    fun create() {
        val communitySttEngineListMeta =
            CommunitySttEngineListMeta.builder()
                .pageNumber(0L)
                .pageSize(0L)
                .totalPages(0L)
                .totalResults(0L)
                .build()

        assertThat(communitySttEngineListMeta.pageNumber()).isEqualTo(0L)
        assertThat(communitySttEngineListMeta.pageSize()).isEqualTo(0L)
        assertThat(communitySttEngineListMeta.totalPages()).isEqualTo(0L)
        assertThat(communitySttEngineListMeta.totalResults()).isEqualTo(0L)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val communitySttEngineListMeta =
            CommunitySttEngineListMeta.builder()
                .pageNumber(0L)
                .pageSize(0L)
                .totalPages(0L)
                .totalResults(0L)
                .build()

        val roundtrippedCommunitySttEngineListMeta =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(communitySttEngineListMeta),
                jacksonTypeRef<CommunitySttEngineListMeta>(),
            )

        assertThat(roundtrippedCommunitySttEngineListMeta).isEqualTo(communitySttEngineListMeta)
    }
}
