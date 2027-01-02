// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentrepos.namespaces.repos

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class RepoRetrieveTokensResponseTest {

    @Test
    fun create() {
        val repoRetrieveTokensResponse =
            RepoRetrieveTokensResponse.builder()
                .addData(
                    RepoRetrieveTokensResponse.Data.builder()
                        .id("id")
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .scope("scope")
                        .state("state")
                        .build()
                )
                .meta(
                    RepoRetrieveTokensResponse.Meta.builder()
                        .pageNumber(0L)
                        .pageSize(0L)
                        .totalPages(0L)
                        .totalResults(0L)
                        .build()
                )
                .build()

        assertThat(repoRetrieveTokensResponse.data())
            .containsExactly(
                RepoRetrieveTokensResponse.Data.builder()
                    .id("id")
                    .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .scope("scope")
                    .state("state")
                    .build()
            )
        assertThat(repoRetrieveTokensResponse.meta())
            .isEqualTo(
                RepoRetrieveTokensResponse.Meta.builder()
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
        val repoRetrieveTokensResponse =
            RepoRetrieveTokensResponse.builder()
                .addData(
                    RepoRetrieveTokensResponse.Data.builder()
                        .id("id")
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .scope("scope")
                        .state("state")
                        .build()
                )
                .meta(
                    RepoRetrieveTokensResponse.Meta.builder()
                        .pageNumber(0L)
                        .pageSize(0L)
                        .totalPages(0L)
                        .totalResults(0L)
                        .build()
                )
                .build()

        val roundtrippedRepoRetrieveTokensResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(repoRetrieveTokensResponse),
                jacksonTypeRef<RepoRetrieveTokensResponse>(),
            )

        assertThat(roundtrippedRepoRetrieveTokensResponse).isEqualTo(repoRetrieveTokensResponse)
    }
}
