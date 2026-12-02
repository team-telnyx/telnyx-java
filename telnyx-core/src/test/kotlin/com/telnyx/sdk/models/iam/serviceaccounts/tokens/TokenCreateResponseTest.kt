// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.serviceaccounts.tokens

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TokenCreateResponseTest {

    @Test
    fun create() {
        val tokenCreateResponse =
            TokenCreateResponse.builder()
                .data(
                    TokenCreateResponse.Data.builder()
                        .id("id")
                        .token("token")
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .lastUsedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .name("name")
                        .recordType(TokenCreateResponse.Data.RecordType.SERVICE_ACCOUNT_TOKEN)
                        .serviceAccountId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .status(TokenCreateResponse.Data.Status.ACTIVE)
                        .addTag("string")
                        .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .build()
                )
                .build()

        assertThat(tokenCreateResponse.data())
            .isEqualTo(
                TokenCreateResponse.Data.builder()
                    .id("id")
                    .token("token")
                    .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .lastUsedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .name("name")
                    .recordType(TokenCreateResponse.Data.RecordType.SERVICE_ACCOUNT_TOKEN)
                    .serviceAccountId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .status(TokenCreateResponse.Data.Status.ACTIVE)
                    .addTag("string")
                    .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val tokenCreateResponse =
            TokenCreateResponse.builder()
                .data(
                    TokenCreateResponse.Data.builder()
                        .id("id")
                        .token("token")
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .lastUsedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .name("name")
                        .recordType(TokenCreateResponse.Data.RecordType.SERVICE_ACCOUNT_TOKEN)
                        .serviceAccountId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .status(TokenCreateResponse.Data.Status.ACTIVE)
                        .addTag("string")
                        .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .build()
                )
                .build()

        val roundtrippedTokenCreateResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(tokenCreateResponse),
                jacksonTypeRef<TokenCreateResponse>(),
            )

        assertThat(roundtrippedTokenCreateResponse).isEqualTo(tokenCreateResponse)
    }
}
