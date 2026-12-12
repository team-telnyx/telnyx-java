// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.guardrail.statements

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class IamGuardrailStatementConditionsTest {

    @Test
    fun create() {
        val iamGuardrailStatementConditions =
            IamGuardrailStatementConditions.builder()
                .addAuthMethod(IamGuardrailStatementConditions.AuthMethod.V2_API_KEY)
                .build()

        assertThat(iamGuardrailStatementConditions.authMethods().getOrNull())
            .containsExactly(IamGuardrailStatementConditions.AuthMethod.V2_API_KEY)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val iamGuardrailStatementConditions =
            IamGuardrailStatementConditions.builder()
                .addAuthMethod(IamGuardrailStatementConditions.AuthMethod.V2_API_KEY)
                .build()

        val roundtrippedIamGuardrailStatementConditions =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(iamGuardrailStatementConditions),
                jacksonTypeRef<IamGuardrailStatementConditions>(),
            )

        assertThat(roundtrippedIamGuardrailStatementConditions)
            .isEqualTo(iamGuardrailStatementConditions)
    }
}
