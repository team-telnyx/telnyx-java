// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.serviceaccounts.tokens

import java.time.OffsetDateTime
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TokenCreateParamsTest {

    @Test
    fun create() {
        TokenCreateParams.builder()
            .id("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
            .name("release-pipeline")
            .expiresAt(OffsetDateTime.parse("2027-05-24T00:00:00Z"))
            .addTag("ci")
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            TokenCreateParams.builder()
                .id("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
                .name("release-pipeline")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            TokenCreateParams.builder()
                .id("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
                .name("release-pipeline")
                .expiresAt(OffsetDateTime.parse("2027-05-24T00:00:00Z"))
                .addTag("ci")
                .build()

        val body = params._body()

        assertThat(body.name()).isEqualTo("release-pipeline")
        assertThat(body.expiresAt()).contains(OffsetDateTime.parse("2027-05-24T00:00:00Z"))
        assertThat(body.tags().getOrNull()).containsExactly("ci")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            TokenCreateParams.builder()
                .id("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
                .name("release-pipeline")
                .build()

        val body = params._body()

        assertThat(body.name()).isEqualTo("release-pipeline")
    }
}
