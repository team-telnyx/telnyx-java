// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.guardrail.statements

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class IamGuardrailStatementResponseTest {

    @Test
    fun create() {
        val iamGuardrailStatementResponse =
            IamGuardrailStatementResponse.builder()
                .data(
                    IamGuardrailStatement.builder()
                        .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .addAction("string")
                        .conditions(
                            IamGuardrailStatementConditions.builder()
                                .addAuthMethod(
                                    IamGuardrailStatementConditions.AuthMethod.V2_API_KEY
                                )
                                .build()
                        )
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .effect(IamGuardrailStatement.Effect.ALLOW)
                        .organizationId("organization_id")
                        .recordType(IamGuardrailStatement.RecordType.IAM_GUARDRAIL_STATEMENT)
                        .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .build()
                )
                .build()

        assertThat(iamGuardrailStatementResponse.data())
            .isEqualTo(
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
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val iamGuardrailStatementResponse =
            IamGuardrailStatementResponse.builder()
                .data(
                    IamGuardrailStatement.builder()
                        .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .addAction("string")
                        .conditions(
                            IamGuardrailStatementConditions.builder()
                                .addAuthMethod(
                                    IamGuardrailStatementConditions.AuthMethod.V2_API_KEY
                                )
                                .build()
                        )
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .effect(IamGuardrailStatement.Effect.ALLOW)
                        .organizationId("organization_id")
                        .recordType(IamGuardrailStatement.RecordType.IAM_GUARDRAIL_STATEMENT)
                        .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .build()
                )
                .build()

        val roundtrippedIamGuardrailStatementResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(iamGuardrailStatementResponse),
                jacksonTypeRef<IamGuardrailStatementResponse>(),
            )

        assertThat(roundtrippedIamGuardrailStatementResponse)
            .isEqualTo(iamGuardrailStatementResponse)
    }
}
