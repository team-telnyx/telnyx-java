// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.guardrail.statements

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class IamGuardrailStatementTest {

    @Test
    fun create() {
        val iamGuardrailStatement =
            IamGuardrailStatement.builder()
                .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .addAction("string")
                .conditions(
                    IamGuardrailStatementConditions.builder()
                        .addAuthMethod(IamGuardrailStatementConditions.AuthMethod.V2_API_KEY)
                        .build()
                )
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .effect(IamGuardrailStatement.Effect.ALLOW)
                .organizationId("organization_id")
                .recordType(IamGuardrailStatement.RecordType.IAM_GUARDRAIL_STATEMENT)
                .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        assertThat(iamGuardrailStatement.id()).isEqualTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(iamGuardrailStatement.actions()).containsExactly("string")
        assertThat(iamGuardrailStatement.conditions())
            .isEqualTo(
                IamGuardrailStatementConditions.builder()
                    .addAuthMethod(IamGuardrailStatementConditions.AuthMethod.V2_API_KEY)
                    .build()
            )
        assertThat(iamGuardrailStatement.createdAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(iamGuardrailStatement.effect()).isEqualTo(IamGuardrailStatement.Effect.ALLOW)
        assertThat(iamGuardrailStatement.organizationId()).isEqualTo("organization_id")
        assertThat(iamGuardrailStatement.recordType())
            .isEqualTo(IamGuardrailStatement.RecordType.IAM_GUARDRAIL_STATEMENT)
        assertThat(iamGuardrailStatement.updatedAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val iamGuardrailStatement =
            IamGuardrailStatement.builder()
                .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .addAction("string")
                .conditions(
                    IamGuardrailStatementConditions.builder()
                        .addAuthMethod(IamGuardrailStatementConditions.AuthMethod.V2_API_KEY)
                        .build()
                )
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .effect(IamGuardrailStatement.Effect.ALLOW)
                .organizationId("organization_id")
                .recordType(IamGuardrailStatement.RecordType.IAM_GUARDRAIL_STATEMENT)
                .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val roundtrippedIamGuardrailStatement =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(iamGuardrailStatement),
                jacksonTypeRef<IamGuardrailStatement>(),
            )

        assertThat(roundtrippedIamGuardrailStatement).isEqualTo(iamGuardrailStatement)
    }
}
