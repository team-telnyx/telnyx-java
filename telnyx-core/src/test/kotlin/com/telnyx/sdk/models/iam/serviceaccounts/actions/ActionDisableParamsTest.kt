// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.serviceaccounts.actions

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ActionDisableParamsTest {

    @Test
    fun create() {
        ActionDisableParams.builder().id("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2").build()
    }

    @Test
    fun pathParams() {
        val params =
            ActionDisableParams.builder().id("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2").build()

        assertThat(params._pathParam(0)).isEqualTo("e6cd1ff6-6e3a-4ff3-88d5-2234142c1df2")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }
}
