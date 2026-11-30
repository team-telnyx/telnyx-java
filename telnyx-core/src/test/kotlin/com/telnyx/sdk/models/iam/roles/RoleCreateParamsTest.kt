// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.roles

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class RoleCreateParamsTest {

    @Test
    fun create() {
        RoleCreateParams.builder()
            .name("test-number-provisioner")
            .description("Searches, orders and assigns test numbers")
            .build()
    }

    @Test
    fun body() {
        val params =
            RoleCreateParams.builder()
                .name("test-number-provisioner")
                .description("Searches, orders and assigns test numbers")
                .build()

        val body = params._body()

        assertThat(body.name()).isEqualTo("test-number-provisioner")
        assertThat(body.description()).contains("Searches, orders and assigns test numbers")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = RoleCreateParams.builder().name("test-number-provisioner").build()

        val body = params._body()

        assertThat(body.name()).isEqualTo("test-number-provisioner")
    }
}
