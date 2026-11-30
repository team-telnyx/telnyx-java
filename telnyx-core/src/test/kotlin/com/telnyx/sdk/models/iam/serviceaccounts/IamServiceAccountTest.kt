// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.serviceaccounts

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class IamServiceAccountTest {

    @Test
    fun create() {
        val iamServiceAccount =
            IamServiceAccount.builder()
                .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .addActionId("string")
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .description("description")
                .name("name")
                .organizationId("organization_id")
                .recordType(IamServiceAccount.RecordType.SERVICE_ACCOUNT)
                .addRoleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .status(IamServiceAccount.Status.ACTIVE)
                .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        assertThat(iamServiceAccount.id()).isEqualTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(iamServiceAccount.actionIds()).containsExactly("string")
        assertThat(iamServiceAccount.createdAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(iamServiceAccount.description()).contains("description")
        assertThat(iamServiceAccount.name()).isEqualTo("name")
        assertThat(iamServiceAccount.organizationId()).isEqualTo("organization_id")
        assertThat(iamServiceAccount.recordType())
            .isEqualTo(IamServiceAccount.RecordType.SERVICE_ACCOUNT)
        assertThat(iamServiceAccount.roleIds())
            .containsExactly("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(iamServiceAccount.status()).isEqualTo(IamServiceAccount.Status.ACTIVE)
        assertThat(iamServiceAccount.updatedAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val iamServiceAccount =
            IamServiceAccount.builder()
                .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .addActionId("string")
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .description("description")
                .name("name")
                .organizationId("organization_id")
                .recordType(IamServiceAccount.RecordType.SERVICE_ACCOUNT)
                .addRoleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .status(IamServiceAccount.Status.ACTIVE)
                .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val roundtrippedIamServiceAccount =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(iamServiceAccount),
                jacksonTypeRef<IamServiceAccount>(),
            )

        assertThat(roundtrippedIamServiceAccount).isEqualTo(iamServiceAccount)
    }
}
