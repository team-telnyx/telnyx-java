// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentrepos.namespaces.tokens

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TokenDeleteParamsTest {

    @Test
    fun create() {
        TokenDeleteParams.builder().namespace("namespace").id("id").build()
    }

    @Test
    fun pathParams() {
        val params = TokenDeleteParams.builder().namespace("namespace").id("id").build()

        assertThat(params._pathParam(0)).isEqualTo("namespace")
        assertThat(params._pathParam(1)).isEqualTo("id")
        // out-of-bound path param
        assertThat(params._pathParam(2)).isEqualTo("")
    }
}
