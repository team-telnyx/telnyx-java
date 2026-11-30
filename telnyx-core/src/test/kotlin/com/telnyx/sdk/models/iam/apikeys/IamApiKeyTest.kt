// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.apikeys

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class IamApiKeyTest {

    @Test
    fun create() {
        val iamApiKey =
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

        assertThat(iamApiKey.id()).isEqualTo("id")
        assertThat(iamApiKey.createdAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(iamApiKey.expiresAt()).contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(iamApiKey.lastUsedAt())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(iamApiKey.organizationId()).isEqualTo("organization_id")
        assertThat(iamApiKey.recordType()).isEqualTo(IamApiKey.RecordType.API_KEY)
        assertThat(iamApiKey.status()).isEqualTo(IamApiKey.Status.ACTIVE)
        assertThat(iamApiKey.tags()).containsExactly("string")
        assertThat(iamApiKey.updatedAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(iamApiKey.userId()).isEqualTo("user_id")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val iamApiKey =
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

        val roundtrippedIamApiKey =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(iamApiKey),
                jacksonTypeRef<IamApiKey>(),
            )

        assertThat(roundtrippedIamApiKey).isEqualTo(iamApiKey)
    }
}
