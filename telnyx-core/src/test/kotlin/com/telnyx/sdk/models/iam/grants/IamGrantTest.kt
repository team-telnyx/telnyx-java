// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.grants

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class IamGrantTest {

    @Test
    fun create() {
        val iamGrant =
            IamGrant.builder()
                .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .organizationId("organization_id")
                .principalId("principal_id")
                .principalType(IamGrant.PrincipalType.USER)
                .recordType(IamGrant.RecordType.IAM_GRANT)
                .roleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        assertThat(iamGrant.id()).isEqualTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(iamGrant.createdAt()).isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(iamGrant.organizationId()).isEqualTo("organization_id")
        assertThat(iamGrant.principalId()).isEqualTo("principal_id")
        assertThat(iamGrant.principalType()).isEqualTo(IamGrant.PrincipalType.USER)
        assertThat(iamGrant.recordType()).isEqualTo(IamGrant.RecordType.IAM_GRANT)
        assertThat(iamGrant.roleId()).isEqualTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(iamGrant.updatedAt()).isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val iamGrant =
            IamGrant.builder()
                .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .organizationId("organization_id")
                .principalId("principal_id")
                .principalType(IamGrant.PrincipalType.USER)
                .recordType(IamGrant.RecordType.IAM_GRANT)
                .roleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val roundtrippedIamGrant =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(iamGrant),
                jacksonTypeRef<IamGrant>(),
            )

        assertThat(roundtrippedIamGrant).isEqualTo(iamGrant)
    }
}
