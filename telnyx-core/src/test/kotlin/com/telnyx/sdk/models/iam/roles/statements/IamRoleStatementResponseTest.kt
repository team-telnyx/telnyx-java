// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.roles.statements

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class IamRoleStatementResponseTest {

    @Test
    fun create() {
        val iamRoleStatementResponse =
            IamRoleStatementResponse.builder()
                .data(
                    IamRoleStatement.builder()
                        .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .addAction("string")
                        .conditions(IamRoleStatementConditions.builder().addIp("string").build())
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .effect(IamRoleStatement.Effect.ALLOW)
                        .recordType(IamRoleStatement.RecordType.IAM_ROLE_STATEMENT)
                        .roleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .build()
                )
                .build()

        assertThat(iamRoleStatementResponse.data())
            .isEqualTo(
                IamRoleStatement.builder()
                    .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .addAction("string")
                    .conditions(IamRoleStatementConditions.builder().addIp("string").build())
                    .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .effect(IamRoleStatement.Effect.ALLOW)
                    .recordType(IamRoleStatement.RecordType.IAM_ROLE_STATEMENT)
                    .roleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val iamRoleStatementResponse =
            IamRoleStatementResponse.builder()
                .data(
                    IamRoleStatement.builder()
                        .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .addAction("string")
                        .conditions(IamRoleStatementConditions.builder().addIp("string").build())
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .effect(IamRoleStatement.Effect.ALLOW)
                        .recordType(IamRoleStatement.RecordType.IAM_ROLE_STATEMENT)
                        .roleId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .build()
                )
                .build()

        val roundtrippedIamRoleStatementResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(iamRoleStatementResponse),
                jacksonTypeRef<IamRoleStatementResponse>(),
            )

        assertThat(roundtrippedIamRoleStatementResponse).isEqualTo(iamRoleStatementResponse)
    }
}
