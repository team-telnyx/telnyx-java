// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.apikeys.actions

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ActionDeactivateParamsTest {

    @Test
    fun create() {
        ActionDeactivateParams.builder().id("KEY019A6C2E5B7D4F1A8C3E9B0D2F4A6C8E").build()
    }

    @Test
    fun pathParams() {
        val params =
            ActionDeactivateParams.builder().id("KEY019A6C2E5B7D4F1A8C3E9B0D2F4A6C8E").build()

        assertThat(params._pathParam(0)).isEqualTo("KEY019A6C2E5B7D4F1A8C3E9B0D2F4A6C8E")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }
}
