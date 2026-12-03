// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.roles.statements

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class StatementUpdateParamsTest {

    @Test
    fun create() {
        StatementUpdateParams.builder()
            .roleId("8c4a9715-0246-4c6f-9eca-390e13bd8af0")
            .statementId("f319340f-b0f0-4c3e-a0e5-d5f65bc1bc4a")
            .actions(listOf("number.*", "number_order.*", "phone_numbers.list"))
            .effect(StatementUpdateParams.Effect.ALLOW)
            .conditions(IamRoleStatementConditions.builder().addIp("string").build())
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            StatementUpdateParams.builder()
                .roleId("8c4a9715-0246-4c6f-9eca-390e13bd8af0")
                .statementId("f319340f-b0f0-4c3e-a0e5-d5f65bc1bc4a")
                .actions(listOf("number.*", "number_order.*", "phone_numbers.list"))
                .effect(StatementUpdateParams.Effect.ALLOW)
                .build()

        assertThat(params._pathParam(0)).isEqualTo("8c4a9715-0246-4c6f-9eca-390e13bd8af0")
        assertThat(params._pathParam(1)).isEqualTo("f319340f-b0f0-4c3e-a0e5-d5f65bc1bc4a")
        // out-of-bound path param
        assertThat(params._pathParam(2)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            StatementUpdateParams.builder()
                .roleId("8c4a9715-0246-4c6f-9eca-390e13bd8af0")
                .statementId("f319340f-b0f0-4c3e-a0e5-d5f65bc1bc4a")
                .actions(listOf("number.*", "number_order.*", "phone_numbers.list"))
                .effect(StatementUpdateParams.Effect.ALLOW)
                .conditions(IamRoleStatementConditions.builder().addIp("string").build())
                .build()

        val body = params._body()

        assertThat(body.actions())
            .containsExactly("number.*", "number_order.*", "phone_numbers.list")
        assertThat(body.effect()).isEqualTo(StatementUpdateParams.Effect.ALLOW)
        assertThat(body.conditions())
            .contains(IamRoleStatementConditions.builder().addIp("string").build())
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            StatementUpdateParams.builder()
                .roleId("8c4a9715-0246-4c6f-9eca-390e13bd8af0")
                .statementId("f319340f-b0f0-4c3e-a0e5-d5f65bc1bc4a")
                .actions(listOf("number.*", "number_order.*", "phone_numbers.list"))
                .effect(StatementUpdateParams.Effect.ALLOW)
                .build()

        val body = params._body()

        assertThat(body.actions())
            .containsExactly("number.*", "number_order.*", "phone_numbers.list")
        assertThat(body.effect()).isEqualTo(StatementUpdateParams.Effect.ALLOW)
    }
}
