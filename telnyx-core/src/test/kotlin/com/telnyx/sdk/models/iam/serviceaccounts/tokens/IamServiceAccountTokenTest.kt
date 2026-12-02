// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.serviceaccounts.tokens

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class IamServiceAccountTokenTest {

    @Test
    fun create() {
        val iamServiceAccountToken =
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

        assertThat(iamServiceAccountToken.id()).isEqualTo("id")
        assertThat(iamServiceAccountToken.createdAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(iamServiceAccountToken.expiresAt())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(iamServiceAccountToken.lastUsedAt())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(iamServiceAccountToken.name()).isEqualTo("name")
        assertThat(iamServiceAccountToken.recordType())
            .isEqualTo(IamServiceAccountToken.RecordType.SERVICE_ACCOUNT_TOKEN)
        assertThat(iamServiceAccountToken.serviceAccountId())
            .isEqualTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(iamServiceAccountToken.status()).isEqualTo(IamServiceAccountToken.Status.ACTIVE)
        assertThat(iamServiceAccountToken.tags()).containsExactly("string")
        assertThat(iamServiceAccountToken.updatedAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val iamServiceAccountToken =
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

        val roundtrippedIamServiceAccountToken =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(iamServiceAccountToken),
                jacksonTypeRef<IamServiceAccountToken>(),
            )

        assertThat(roundtrippedIamServiceAccountToken).isEqualTo(iamServiceAccountToken)
    }
}
