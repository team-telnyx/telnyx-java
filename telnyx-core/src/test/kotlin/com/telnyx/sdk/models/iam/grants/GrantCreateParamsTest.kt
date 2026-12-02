// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.grants

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class GrantCreateParamsTest {

    @Test
    fun create() {
        GrantCreateParams.builder()
            .principalId("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
            .principalType(GrantCreateParams.PrincipalType.SERVICE_ACCOUNT)
            .roleId("8c4a9715-0246-4c6f-9eca-390e13bd8af0")
            .build()
    }

    @Test
    fun body() {
        val params =
            GrantCreateParams.builder()
                .principalId("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
                .principalType(GrantCreateParams.PrincipalType.SERVICE_ACCOUNT)
                .roleId("8c4a9715-0246-4c6f-9eca-390e13bd8af0")
                .build()

        val body = params._body()

        assertThat(body.principalId()).isEqualTo("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
        assertThat(body.principalType()).isEqualTo(GrantCreateParams.PrincipalType.SERVICE_ACCOUNT)
        assertThat(body.roleId()).isEqualTo("8c4a9715-0246-4c6f-9eca-390e13bd8af0")
    }
}
