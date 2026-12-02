// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.roles

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class IamRoleResponseTest {

    @Test
    fun create() {
        val iamRoleResponse =
            IamRoleResponse.builder()
                .data(
                    IamRole.builder()
                        .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .description("description")
                        .name("name")
                        .organizationId("organization_id")
                        .recordType(IamRole.RecordType.IAM_ROLE)
                        .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .build()
                )
                .build()

        assertThat(iamRoleResponse.data())
            .isEqualTo(
                IamRole.builder()
                    .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .description("description")
                    .name("name")
                    .organizationId("organization_id")
                    .recordType(IamRole.RecordType.IAM_ROLE)
                    .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val iamRoleResponse =
            IamRoleResponse.builder()
                .data(
                    IamRole.builder()
                        .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .description("description")
                        .name("name")
                        .organizationId("organization_id")
                        .recordType(IamRole.RecordType.IAM_ROLE)
                        .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .build()
                )
                .build()

        val roundtrippedIamRoleResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(iamRoleResponse),
                jacksonTypeRef<IamRoleResponse>(),
            )

        assertThat(roundtrippedIamRoleResponse).isEqualTo(iamRoleResponse)
    }
}
