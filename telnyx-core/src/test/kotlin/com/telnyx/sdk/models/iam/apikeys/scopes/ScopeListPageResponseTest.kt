// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.apikeys.scopes

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import com.telnyx.sdk.models.iam.actions.IamPaginationMeta
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ScopeListPageResponseTest {

    @Test
    fun create() {
        val scopeListPageResponse =
            ScopeListPageResponse.builder()
                .addData(
                    IamApiKeyScope.builder()
                        .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .addAction("string")
                        .apiKeyId("api_key_id")
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .effect(IamApiKeyScope.Effect.ALLOW)
                        .recordType(IamApiKeyScope.RecordType.API_KEY_SCOPE)
                        .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .build()
                )
                .meta(
                    IamPaginationMeta.builder()
                        .pageNumber(0L)
                        .pageSize(0L)
                        .totalPages(0L)
                        .totalResults(0L)
                        .build()
                )
                .build()

        assertThat(scopeListPageResponse.data())
            .containsExactly(
                IamApiKeyScope.builder()
                    .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .addAction("string")
                    .apiKeyId("api_key_id")
                    .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .effect(IamApiKeyScope.Effect.ALLOW)
                    .recordType(IamApiKeyScope.RecordType.API_KEY_SCOPE)
                    .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )
        assertThat(scopeListPageResponse.meta())
            .isEqualTo(
                IamPaginationMeta.builder()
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
        val scopeListPageResponse =
            ScopeListPageResponse.builder()
                .addData(
                    IamApiKeyScope.builder()
                        .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .addAction("string")
                        .apiKeyId("api_key_id")
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .effect(IamApiKeyScope.Effect.ALLOW)
                        .recordType(IamApiKeyScope.RecordType.API_KEY_SCOPE)
                        .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .build()
                )
                .meta(
                    IamPaginationMeta.builder()
                        .pageNumber(0L)
                        .pageSize(0L)
                        .totalPages(0L)
                        .totalResults(0L)
                        .build()
                )
                .build()

        val roundtrippedScopeListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(scopeListPageResponse),
                jacksonTypeRef<ScopeListPageResponse>(),
            )

        assertThat(roundtrippedScopeListPageResponse).isEqualTo(scopeListPageResponse)
    }
}
