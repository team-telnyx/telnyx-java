// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.guardrail.statements

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class StatementDeleteParamsTest {

    @Test
    fun create() {
        StatementDeleteParams.builder().statementId("b7e2d9f4-1a3c-4f6e-8d20-5c9a0e3f7b61").build()
    }

    @Test
    fun pathParams() {
        val params =
            StatementDeleteParams.builder()
                .statementId("b7e2d9f4-1a3c-4f6e-8d20-5c9a0e3f7b61")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("b7e2d9f4-1a3c-4f6e-8d20-5c9a0e3f7b61")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }
}
