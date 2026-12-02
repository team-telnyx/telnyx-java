// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.apikeys

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class IamApiKeyResponseTest {

    @Test
    fun create() {
        val iamApiKeyResponse =
            IamApiKeyResponse.builder()
                .data(
                    IamApiKey.builder()
                        .id("id")
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .lastUsedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .organizationId("organization_id")
                        .recordType(IamApiKey.RecordType.API_KEY)
                        .status(IamApiKey.Status.ACTIVE)
                        .addTag("string")
                        .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .userId("user_id")
                        .build()
                )
                .build()

        assertThat(iamApiKeyResponse.data())
            .isEqualTo(
                IamApiKey.builder()
                    .id("id")
                    .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .lastUsedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .organizationId("organization_id")
                    .recordType(IamApiKey.RecordType.API_KEY)
                    .status(IamApiKey.Status.ACTIVE)
                    .addTag("string")
                    .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .userId("user_id")
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val iamApiKeyResponse =
            IamApiKeyResponse.builder()
                .data(
                    IamApiKey.builder()
                        .id("id")
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .lastUsedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .organizationId("organization_id")
                        .recordType(IamApiKey.RecordType.API_KEY)
                        .status(IamApiKey.Status.ACTIVE)
                        .addTag("string")
                        .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .userId("user_id")
                        .build()
                )
                .build()

        val roundtrippedIamApiKeyResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(iamApiKeyResponse),
                jacksonTypeRef<IamApiKeyResponse>(),
            )

        assertThat(roundtrippedIamApiKeyResponse).isEqualTo(iamApiKeyResponse)
    }
}
