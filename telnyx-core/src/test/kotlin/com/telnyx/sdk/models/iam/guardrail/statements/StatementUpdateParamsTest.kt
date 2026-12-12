// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.guardrail.statements

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class StatementUpdateParamsTest {

    @Test
    fun create() {
        StatementUpdateParams.builder()
            .statementId("b7e2d9f4-1a3c-4f6e-8d20-5c9a0e3f7b61")
            .addAction("number.delete")
            .effect(StatementUpdateParams.Effect.DENY)
            .conditions(
                IamGuardrailStatementConditions.builder()
                    .addAuthMethod(IamGuardrailStatementConditions.AuthMethod.V2_API_KEY)
                    .build()
            )
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            StatementUpdateParams.builder()
                .statementId("b7e2d9f4-1a3c-4f6e-8d20-5c9a0e3f7b61")
                .addAction("number.delete")
                .effect(StatementUpdateParams.Effect.DENY)
                .build()

        assertThat(params._pathParam(0)).isEqualTo("b7e2d9f4-1a3c-4f6e-8d20-5c9a0e3f7b61")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            StatementUpdateParams.builder()
                .statementId("b7e2d9f4-1a3c-4f6e-8d20-5c9a0e3f7b61")
                .addAction("number.delete")
                .effect(StatementUpdateParams.Effect.DENY)
                .conditions(
                    IamGuardrailStatementConditions.builder()
                        .addAuthMethod(IamGuardrailStatementConditions.AuthMethod.V2_API_KEY)
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body.actions()).containsExactly("number.delete")
        assertThat(body.effect()).isEqualTo(StatementUpdateParams.Effect.DENY)
        assertThat(body.conditions())
            .contains(
                IamGuardrailStatementConditions.builder()
                    .addAuthMethod(IamGuardrailStatementConditions.AuthMethod.V2_API_KEY)
                    .build()
            )
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            StatementUpdateParams.builder()
                .statementId("b7e2d9f4-1a3c-4f6e-8d20-5c9a0e3f7b61")
                .addAction("number.delete")
                .effect(StatementUpdateParams.Effect.DENY)
                .build()

        val body = params._body()

        assertThat(body.actions()).containsExactly("number.delete")
        assertThat(body.effect()).isEqualTo(StatementUpdateParams.Effect.DENY)
    }
}
