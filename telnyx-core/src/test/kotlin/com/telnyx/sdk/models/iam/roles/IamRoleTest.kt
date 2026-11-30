// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.roles

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class IamRoleTest {

    @Test
    fun create() {
        val iamRole =
            IamRole.builder()
                .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .description("description")
                .name("name")
                .organizationId("organization_id")
                .recordType(IamRole.RecordType.IAM_ROLE)
                .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        assertThat(iamRole.id()).isEqualTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(iamRole.createdAt()).isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(iamRole.description()).contains("description")
        assertThat(iamRole.name()).isEqualTo("name")
        assertThat(iamRole.organizationId()).isEqualTo("organization_id")
        assertThat(iamRole.recordType()).isEqualTo(IamRole.RecordType.IAM_ROLE)
        assertThat(iamRole.updatedAt()).isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val iamRole =
            IamRole.builder()
                .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .description("description")
                .name("name")
                .organizationId("organization_id")
                .recordType(IamRole.RecordType.IAM_ROLE)
                .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val roundtrippedIamRole =
            jsonMapper.readValue(jsonMapper.writeValueAsString(iamRole), jacksonTypeRef<IamRole>())

        assertThat(roundtrippedIamRole).isEqualTo(iamRole)
    }
}
