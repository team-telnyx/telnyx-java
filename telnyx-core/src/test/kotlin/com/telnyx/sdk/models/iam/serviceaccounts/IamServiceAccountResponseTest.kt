// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.serviceaccounts

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class IamServiceAccountResponseTest {

    @Test
    fun create() {
        val iamServiceAccountResponse =
            IamServiceAccountResponse.builder()
                .data(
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
                )
                .build()

        assertThat(iamServiceAccountResponse.data())
            .isEqualTo(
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
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val iamServiceAccountResponse =
            IamServiceAccountResponse.builder()
                .data(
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
                )
                .build()

        val roundtrippedIamServiceAccountResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(iamServiceAccountResponse),
                jacksonTypeRef<IamServiceAccountResponse>(),
            )

        assertThat(roundtrippedIamServiceAccountResponse).isEqualTo(iamServiceAccountResponse)
    }
}
