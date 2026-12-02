// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.serviceaccounts.tokens

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import com.telnyx.sdk.models.iam.actions.IamPaginationMeta
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TokenListPageResponseTest {

    @Test
    fun create() {
        val tokenListPageResponse =
            TokenListPageResponse.builder()
                .addData(
                    IamServiceAccountToken.builder()
                        .id("id")
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .lastUsedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .name("name")
                        .recordType(IamServiceAccountToken.RecordType.SERVICE_ACCOUNT_TOKEN)
                        .serviceAccountId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .status(IamServiceAccountToken.Status.ACTIVE)
                        .addTag("string")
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

        assertThat(tokenListPageResponse.data())
            .containsExactly(
                IamServiceAccountToken.builder()
                    .id("id")
                    .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .lastUsedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .name("name")
                    .recordType(IamServiceAccountToken.RecordType.SERVICE_ACCOUNT_TOKEN)
                    .serviceAccountId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .status(IamServiceAccountToken.Status.ACTIVE)
                    .addTag("string")
                    .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )
        assertThat(tokenListPageResponse.meta())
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
        val tokenListPageResponse =
            TokenListPageResponse.builder()
                .addData(
                    IamServiceAccountToken.builder()
                        .id("id")
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .lastUsedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .name("name")
                        .recordType(IamServiceAccountToken.RecordType.SERVICE_ACCOUNT_TOKEN)
                        .serviceAccountId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .status(IamServiceAccountToken.Status.ACTIVE)
                        .addTag("string")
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

        val roundtrippedTokenListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(tokenListPageResponse),
                jacksonTypeRef<TokenListPageResponse>(),
            )

        assertThat(roundtrippedTokenListPageResponse).isEqualTo(tokenListPageResponse)
    }
}
