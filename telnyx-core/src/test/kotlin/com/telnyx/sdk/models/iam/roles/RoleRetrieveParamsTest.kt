// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.roles

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class RoleRetrieveParamsTest {

    @Test
    fun create() {
        RoleRetrieveParams.builder().id("8c4a9715-0246-4c6f-9eca-390e13bd8af0").build()
    }

    @Test
    fun pathParams() {
        val params = RoleRetrieveParams.builder().id("8c4a9715-0246-4c6f-9eca-390e13bd8af0").build()

        assertThat(params._pathParam(0)).isEqualTo("8c4a9715-0246-4c6f-9eca-390e13bd8af0")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }
}
