// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class IamExplainParamsTest {

    @Test
    fun create() {
        IamExplainParams.builder()
            .action("number_order.create")
            .authMethod(IamExplainParams.AuthMethod.OAUTH2)
            .principalId("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
            .principalType(IamExplainParams.PrincipalType.SERVICE_ACCOUNT)
            .ip("ip")
            .build()
    }

    @Test
    fun body() {
        val params =
            IamExplainParams.builder()
                .action("number_order.create")
                .authMethod(IamExplainParams.AuthMethod.OAUTH2)
                .principalId("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
                .principalType(IamExplainParams.PrincipalType.SERVICE_ACCOUNT)
                .ip("ip")
                .build()

        val body = params._body()

        assertThat(body.action()).isEqualTo("number_order.create")
        assertThat(body.authMethod()).isEqualTo(IamExplainParams.AuthMethod.OAUTH2)
        assertThat(body.principalId()).isEqualTo("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
        assertThat(body.principalType()).isEqualTo(IamExplainParams.PrincipalType.SERVICE_ACCOUNT)
        assertThat(body.ip()).contains("ip")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            IamExplainParams.builder()
                .action("number_order.create")
                .authMethod(IamExplainParams.AuthMethod.OAUTH2)
                .principalId("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
                .principalType(IamExplainParams.PrincipalType.SERVICE_ACCOUNT)
                .build()

        val body = params._body()

        assertThat(body.action()).isEqualTo("number_order.create")
        assertThat(body.authMethod()).isEqualTo(IamExplainParams.AuthMethod.OAUTH2)
        assertThat(body.principalId()).isEqualTo("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
        assertThat(body.principalType()).isEqualTo(IamExplainParams.PrincipalType.SERVICE_ACCOUNT)
    }
}
