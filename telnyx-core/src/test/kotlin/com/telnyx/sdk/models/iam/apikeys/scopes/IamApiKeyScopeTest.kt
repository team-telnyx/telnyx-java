// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.apikeys.scopes

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class IamApiKeyScopeTest {

    @Test
    fun create() {
        val iamApiKeyScope =
            IamApiKeyScope.builder()
                .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .addAction("string")
                .apiKeyId("api_key_id")
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .effect(IamApiKeyScope.Effect.ALLOW)
                .recordType(IamApiKeyScope.RecordType.API_KEY_SCOPE)
                .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        assertThat(iamApiKeyScope.id()).isEqualTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(iamApiKeyScope.actions()).containsExactly("string")
        assertThat(iamApiKeyScope.apiKeyId()).isEqualTo("api_key_id")
        assertThat(iamApiKeyScope.createdAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(iamApiKeyScope.effect()).isEqualTo(IamApiKeyScope.Effect.ALLOW)
        assertThat(iamApiKeyScope.recordType()).isEqualTo(IamApiKeyScope.RecordType.API_KEY_SCOPE)
        assertThat(iamApiKeyScope.updatedAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val iamApiKeyScope =
            IamApiKeyScope.builder()
                .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .addAction("string")
                .apiKeyId("api_key_id")
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .effect(IamApiKeyScope.Effect.ALLOW)
                .recordType(IamApiKeyScope.RecordType.API_KEY_SCOPE)
                .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val roundtrippedIamApiKeyScope =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(iamApiKeyScope),
                jacksonTypeRef<IamApiKeyScope>(),
            )

        assertThat(roundtrippedIamApiKeyScope).isEqualTo(iamApiKeyScope)
    }
}
