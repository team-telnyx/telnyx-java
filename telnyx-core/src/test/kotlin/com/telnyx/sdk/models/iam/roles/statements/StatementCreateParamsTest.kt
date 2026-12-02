// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.roles.statements

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class StatementCreateParamsTest {

    @Test
    fun create() {
        StatementCreateParams.builder()
            .roleId("8c4a9715-0246-4c6f-9eca-390e13bd8af0")
            .actions(listOf("phone_numbers.list", "number_order.create", "number.update"))
            .conditions(IamRoleStatementConditions.builder().addIp("string").build())
            .effect(StatementCreateParams.Effect.ALLOW)
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            StatementCreateParams.builder()
                .roleId("8c4a9715-0246-4c6f-9eca-390e13bd8af0")
                .actions(listOf("phone_numbers.list", "number_order.create", "number.update"))
                .build()

        assertThat(params._pathParam(0)).isEqualTo("8c4a9715-0246-4c6f-9eca-390e13bd8af0")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            StatementCreateParams.builder()
                .roleId("8c4a9715-0246-4c6f-9eca-390e13bd8af0")
                .actions(listOf("phone_numbers.list", "number_order.create", "number.update"))
                .conditions(IamRoleStatementConditions.builder().addIp("string").build())
                .effect(StatementCreateParams.Effect.ALLOW)
                .build()

        val body = params._body()

        assertThat(body.actions())
            .containsExactly("phone_numbers.list", "number_order.create", "number.update")
        assertThat(body.conditions())
            .contains(IamRoleStatementConditions.builder().addIp("string").build())
        assertThat(body.effect()).contains(StatementCreateParams.Effect.ALLOW)
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            StatementCreateParams.builder()
                .roleId("8c4a9715-0246-4c6f-9eca-390e13bd8af0")
                .actions(listOf("phone_numbers.list", "number_order.create", "number.update"))
                .build()

        val body = params._body()

        assertThat(body.actions())
            .containsExactly("phone_numbers.list", "number_order.create", "number.update")
    }
}
