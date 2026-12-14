// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.guardrail.statements

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class StatementCreateParamsTest {

    @Test
    fun create() {
        StatementCreateParams.builder()
            .addAction("*")
            .conditions(
                IamGuardrailStatementConditions.builder()
                    .addAuthMethod(IamGuardrailStatementConditions.AuthMethod.V2_API_KEY)
                    .build()
            )
            .effect(StatementCreateParams.Effect.ALLOW)
            .build()
    }

    @Test
    fun body() {
        val params =
            StatementCreateParams.builder()
                .addAction("*")
                .conditions(
                    IamGuardrailStatementConditions.builder()
                        .addAuthMethod(IamGuardrailStatementConditions.AuthMethod.V2_API_KEY)
                        .build()
                )
                .effect(StatementCreateParams.Effect.ALLOW)
                .build()

        val body = params._body()

        assertThat(body.actions()).containsExactly("*")
        assertThat(body.conditions())
            .contains(
                IamGuardrailStatementConditions.builder()
                    .addAuthMethod(IamGuardrailStatementConditions.AuthMethod.V2_API_KEY)
                    .build()
            )
        assertThat(body.effect()).contains(StatementCreateParams.Effect.ALLOW)
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = StatementCreateParams.builder().addAction("*").build()

        val body = params._body()

        assertThat(body.actions()).containsExactly("*")
    }
}
