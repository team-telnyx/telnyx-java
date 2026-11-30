// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.sandboxes

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SandboxTerminateParamsTest {

    @Test
    fun create() {
        SandboxTerminateParams.builder()
            .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
            .idempotencyKey("x")
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            SandboxTerminateParams.builder()
                .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun headers() {
        val params =
            SandboxTerminateParams.builder()
                .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
                .idempotencyKey("x")
                .build()

        val headers = params._headers()

        assertThat(headers)
            .isEqualTo(
                com.telnyx.sdk.core.http.Headers.builder().put("Idempotency-Key", "x").build()
            )
    }

    @Test
    fun headersWithoutOptionalFields() {
        val params =
            SandboxTerminateParams.builder()
                .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
                .build()

        val headers = params._headers()

        assertThat(headers).isEqualTo(com.telnyx.sdk.core.http.Headers.builder().build())
    }
}
