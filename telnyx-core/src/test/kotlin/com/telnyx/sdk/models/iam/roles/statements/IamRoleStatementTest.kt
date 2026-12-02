// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.roles.statements

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class IamRoleStatementTest {

    @Test
    fun create() {
        val iamRoleStatement =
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

        assertThat(iamRoleStatement.id()).isEqualTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(iamRoleStatement.actions()).containsExactly("string")
        assertThat(iamRoleStatement.conditions())
            .isEqualTo(IamRoleStatementConditions.builder().addIp("string").build())
        assertThat(iamRoleStatement.createdAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(iamRoleStatement.effect()).isEqualTo(IamRoleStatement.Effect.ALLOW)
        assertThat(iamRoleStatement.recordType())
            .isEqualTo(IamRoleStatement.RecordType.IAM_ROLE_STATEMENT)
        assertThat(iamRoleStatement.roleId()).isEqualTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(iamRoleStatement.updatedAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val iamRoleStatement =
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

        val roundtrippedIamRoleStatement =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(iamRoleStatement),
                jacksonTypeRef<IamRoleStatement>(),
            )

        assertThat(roundtrippedIamRoleStatement).isEqualTo(iamRoleStatement)
    }
}
