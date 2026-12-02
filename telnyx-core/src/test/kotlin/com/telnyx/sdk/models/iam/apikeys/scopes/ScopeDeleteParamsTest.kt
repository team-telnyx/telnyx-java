// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.apikeys.scopes

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ScopeDeleteParamsTest {

    @Test
    fun create() {
        ScopeDeleteParams.builder()
            .id("KEY019A6C2E5B7D4F1A8C3E9B0D2F4A6C8E")
            .scopeId("9e4a1c7b-2d58-4f63-a0b9-3c6e8d1f5a27")
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            ScopeDeleteParams.builder()
                .id("KEY019A6C2E5B7D4F1A8C3E9B0D2F4A6C8E")
                .scopeId("9e4a1c7b-2d58-4f63-a0b9-3c6e8d1f5a27")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("KEY019A6C2E5B7D4F1A8C3E9B0D2F4A6C8E")
        assertThat(params._pathParam(1)).isEqualTo("9e4a1c7b-2d58-4f63-a0b9-3c6e8d1f5a27")
        // out-of-bound path param
        assertThat(params._pathParam(2)).isEqualTo("")
    }
}
