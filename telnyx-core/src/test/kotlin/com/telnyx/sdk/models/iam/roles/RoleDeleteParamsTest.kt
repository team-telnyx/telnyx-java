// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.roles

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class RoleDeleteParamsTest {

    @Test
    fun create() {
        RoleDeleteParams.builder().id("2f9c4e71-6a05-4d38-9b1e-c4a7f2d8e530").build()
    }

    @Test
    fun pathParams() {
        val params = RoleDeleteParams.builder().id("2f9c4e71-6a05-4d38-9b1e-c4a7f2d8e530").build()

        assertThat(params._pathParam(0)).isEqualTo("2f9c4e71-6a05-4d38-9b1e-c4a7f2d8e530")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }
}
