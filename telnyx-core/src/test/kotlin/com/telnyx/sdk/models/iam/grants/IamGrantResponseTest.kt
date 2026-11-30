// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.grants

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class IamGrantResponseTest {

    @Test
    fun create() {
        val iamGrantResponse =
            IamGrantResponse.builder()
                .data(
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
                )
                .build()

        assertThat(iamGrantResponse.data())
            .isEqualTo(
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
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val iamGrantResponse =
            IamGrantResponse.builder()
                .data(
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
                )
                .build()

        val roundtrippedIamGrantResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(iamGrantResponse),
                jacksonTypeRef<IamGrantResponse>(),
            )

        assertThat(roundtrippedIamGrantResponse).isEqualTo(iamGrantResponse)
    }
}
