// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class IamSimulateParamsTest {

    @Test
    fun create() {
        IamSimulateParams.builder()
            .principalId("b1d7e2c4-9a3f-4e58-8c61-0f2a7d5e9b13")
            .principalType(IamSimulateParams.PrincipalType.USER)
            .addRequest(
                IamSimulateParams.Request.builder()
                    .action("number_order.create")
                    .authMethod(IamSimulateParams.Request.AuthMethod.OAUTH2)
                    .ip("ip")
                    .build()
            )
            .addRequest(
                IamSimulateParams.Request.builder()
                    .action("number.delete")
                    .authMethod(IamSimulateParams.Request.AuthMethod.OAUTH2)
                    .ip("ip")
                    .build()
            )
            .addWithRoleId("8c4a9715-0246-4c6f-9eca-390e13bd8af0")
            .build()
    }

    @Test
    fun body() {
        val params =
            IamSimulateParams.builder()
                .principalId("b1d7e2c4-9a3f-4e58-8c61-0f2a7d5e9b13")
                .principalType(IamSimulateParams.PrincipalType.USER)
                .addRequest(
                    IamSimulateParams.Request.builder()
                        .action("number_order.create")
                        .authMethod(IamSimulateParams.Request.AuthMethod.OAUTH2)
                        .ip("ip")
                        .build()
                )
                .addRequest(
                    IamSimulateParams.Request.builder()
                        .action("number.delete")
                        .authMethod(IamSimulateParams.Request.AuthMethod.OAUTH2)
                        .ip("ip")
                        .build()
                )
                .addWithRoleId("8c4a9715-0246-4c6f-9eca-390e13bd8af0")
                .build()

        val body = params._body()

        assertThat(body.principalId()).isEqualTo("b1d7e2c4-9a3f-4e58-8c61-0f2a7d5e9b13")
        assertThat(body.principalType()).isEqualTo(IamSimulateParams.PrincipalType.USER)
        assertThat(body.requests())
            .containsExactly(
                IamSimulateParams.Request.builder()
                    .action("number_order.create")
                    .authMethod(IamSimulateParams.Request.AuthMethod.OAUTH2)
                    .ip("ip")
                    .build(),
                IamSimulateParams.Request.builder()
                    .action("number.delete")
                    .authMethod(IamSimulateParams.Request.AuthMethod.OAUTH2)
                    .ip("ip")
                    .build(),
            )
        assertThat(body.withRoleIds()).containsExactly("8c4a9715-0246-4c6f-9eca-390e13bd8af0")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            IamSimulateParams.builder()
                .principalId("b1d7e2c4-9a3f-4e58-8c61-0f2a7d5e9b13")
                .principalType(IamSimulateParams.PrincipalType.USER)
                .addRequest(
                    IamSimulateParams.Request.builder()
                        .action("number_order.create")
                        .authMethod(IamSimulateParams.Request.AuthMethod.OAUTH2)
                        .build()
                )
                .addRequest(
                    IamSimulateParams.Request.builder()
                        .action("number.delete")
                        .authMethod(IamSimulateParams.Request.AuthMethod.OAUTH2)
                        .build()
                )
                .addWithRoleId("8c4a9715-0246-4c6f-9eca-390e13bd8af0")
                .build()

        val body = params._body()

        assertThat(body.principalId()).isEqualTo("b1d7e2c4-9a3f-4e58-8c61-0f2a7d5e9b13")
        assertThat(body.principalType()).isEqualTo(IamSimulateParams.PrincipalType.USER)
        assertThat(body.requests())
            .containsExactly(
                IamSimulateParams.Request.builder()
                    .action("number_order.create")
                    .authMethod(IamSimulateParams.Request.AuthMethod.OAUTH2)
                    .build(),
                IamSimulateParams.Request.builder()
                    .action("number.delete")
                    .authMethod(IamSimulateParams.Request.AuthMethod.OAUTH2)
                    .build(),
            )
        assertThat(body.withRoleIds()).containsExactly("8c4a9715-0246-4c6f-9eca-390e13bd8af0")
    }
}
