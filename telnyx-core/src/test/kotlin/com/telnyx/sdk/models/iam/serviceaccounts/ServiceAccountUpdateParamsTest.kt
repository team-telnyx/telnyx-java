// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.serviceaccounts

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ServiceAccountUpdateParamsTest {

    @Test
    fun create() {
        ServiceAccountUpdateParams.builder()
            .id("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
            .description("description")
            .name("release-ci")
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            ServiceAccountUpdateParams.builder().id("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2").build()

        assertThat(params._pathParam(0)).isEqualTo("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            ServiceAccountUpdateParams.builder()
                .id("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
                .description("description")
                .name("release-ci")
                .build()

        val body = params._body()

        assertThat(body.description()).contains("description")
        assertThat(body.name()).contains("release-ci")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            ServiceAccountUpdateParams.builder().id("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2").build()

        val body = params._body()
    }
}
