// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.serviceaccounts.tokens

import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TokenUpdateParamsTest {

    @Test
    fun create() {
        TokenUpdateParams.builder()
            .id("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
            .tokenId("SAT01A1D0299A618C233DCFFB31B8490913")
            .name("x")
            .addTag("ci")
            .addTag("numbers")
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            TokenUpdateParams.builder()
                .id("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
                .tokenId("SAT01A1D0299A618C233DCFFB31B8490913")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
        assertThat(params._pathParam(1)).isEqualTo("SAT01A1D0299A618C233DCFFB31B8490913")
        // out-of-bound path param
        assertThat(params._pathParam(2)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            TokenUpdateParams.builder()
                .id("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
                .tokenId("SAT01A1D0299A618C233DCFFB31B8490913")
                .name("x")
                .addTag("ci")
                .addTag("numbers")
                .build()

        val body = params._body()

        assertThat(body.name()).contains("x")
        assertThat(body.tags().getOrNull()).containsExactly("ci", "numbers")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            TokenUpdateParams.builder()
                .id("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
                .tokenId("SAT01A1D0299A618C233DCFFB31B8490913")
                .build()

        val body = params._body()
    }
}
