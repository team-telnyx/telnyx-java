// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.sandboxes

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SandboxRetrieveParamsTest {

    @Test
    fun create() {
        SandboxRetrieveParams.builder().sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e").build()
    }

    @Test
    fun pathParams() {
        val params =
            SandboxRetrieveParams.builder()
                .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }
}
