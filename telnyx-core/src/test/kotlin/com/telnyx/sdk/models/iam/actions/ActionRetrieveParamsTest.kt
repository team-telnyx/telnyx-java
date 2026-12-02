// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.actions

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ActionRetrieveParamsTest {

    @Test
    fun create() {
        ActionRetrieveParams.builder().id("number_order.create").build()
    }

    @Test
    fun pathParams() {
        val params = ActionRetrieveParams.builder().id("number_order.create").build()

        assertThat(params._pathParam(0)).isEqualTo("number_order.create")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }
}
