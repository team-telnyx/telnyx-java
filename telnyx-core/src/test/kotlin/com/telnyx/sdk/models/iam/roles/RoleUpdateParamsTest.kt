// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.roles

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class RoleUpdateParamsTest {

    @Test
    fun create() {
        RoleUpdateParams.builder()
            .id("8c4a9715-0246-4c6f-9eca-390e13bd8af0")
            .description("Searches, orders, updates and assigns test numbers")
            .name("x")
            .build()
    }

    @Test
    fun pathParams() {
        val params = RoleUpdateParams.builder().id("8c4a9715-0246-4c6f-9eca-390e13bd8af0").build()

        assertThat(params._pathParam(0)).isEqualTo("8c4a9715-0246-4c6f-9eca-390e13bd8af0")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            RoleUpdateParams.builder()
                .id("8c4a9715-0246-4c6f-9eca-390e13bd8af0")
                .description("Searches, orders, updates and assigns test numbers")
                .name("x")
                .build()

        val body = params._body()

        assertThat(body.description())
            .contains("Searches, orders, updates and assigns test numbers")
        assertThat(body.name()).contains("x")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = RoleUpdateParams.builder().id("8c4a9715-0246-4c6f-9eca-390e13bd8af0").build()

        val body = params._body()
    }
}
