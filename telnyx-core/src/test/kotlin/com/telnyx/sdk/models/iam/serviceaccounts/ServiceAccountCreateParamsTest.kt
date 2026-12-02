// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.serviceaccounts

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ServiceAccountCreateParamsTest {

    @Test
    fun create() {
        ServiceAccountCreateParams.builder()
            .name("test-number-ci")
            .description("Orders test numbers from the release pipeline")
            .build()
    }

    @Test
    fun body() {
        val params =
            ServiceAccountCreateParams.builder()
                .name("test-number-ci")
                .description("Orders test numbers from the release pipeline")
                .build()

        val body = params._body()

        assertThat(body.name()).isEqualTo("test-number-ci")
        assertThat(body.description()).contains("Orders test numbers from the release pipeline")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = ServiceAccountCreateParams.builder().name("test-number-ci").build()

        val body = params._body()

        assertThat(body.name()).isEqualTo("test-number-ci")
    }
}
