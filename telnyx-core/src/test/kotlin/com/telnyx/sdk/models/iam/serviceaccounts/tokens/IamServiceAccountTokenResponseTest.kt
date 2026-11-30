// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.serviceaccounts.tokens

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class IamServiceAccountTokenResponseTest {

    @Test
    fun create() {
        val iamServiceAccountTokenResponse =
            IamServiceAccountTokenResponse.builder()
                .data(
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
                .build()

        assertThat(iamServiceAccountTokenResponse.data())
            .isEqualTo(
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
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val iamServiceAccountTokenResponse =
            IamServiceAccountTokenResponse.builder()
                .data(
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
                .build()

        val roundtrippedIamServiceAccountTokenResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(iamServiceAccountTokenResponse),
                jacksonTypeRef<IamServiceAccountTokenResponse>(),
            )

        assertThat(roundtrippedIamServiceAccountTokenResponse)
            .isEqualTo(iamServiceAccountTokenResponse)
    }
}
