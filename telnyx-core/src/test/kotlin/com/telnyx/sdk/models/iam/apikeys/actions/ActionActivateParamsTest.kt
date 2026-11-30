// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.apikeys.actions

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ActionActivateParamsTest {

    @Test
    fun create() {
        ActionActivateParams.builder().id("KEY019A4B1D3C6E8F0A2B4C6D8E0F1A3B5C").build()
    }

    @Test
    fun pathParams() {
        val params =
            ActionActivateParams.builder().id("KEY019A4B1D3C6E8F0A2B4C6D8E0F1A3B5C").build()

        assertThat(params._pathParam(0)).isEqualTo("KEY019A4B1D3C6E8F0A2B4C6D8E0F1A3B5C")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }
}
