// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.grants

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class GrantDeleteParamsTest {

    @Test
    fun create() {
        GrantDeleteParams.builder().id("c93f1a5e-7b24-4d86-9e0a-1f5b3c7d2e48").build()
    }

    @Test
    fun pathParams() {
        val params = GrantDeleteParams.builder().id("c93f1a5e-7b24-4d86-9e0a-1f5b3c7d2e48").build()

        assertThat(params._pathParam(0)).isEqualTo("c93f1a5e-7b24-4d86-9e0a-1f5b3c7d2e48")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }
}
