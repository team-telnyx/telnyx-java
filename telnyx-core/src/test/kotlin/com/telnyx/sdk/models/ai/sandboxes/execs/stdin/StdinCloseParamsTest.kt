// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.sandboxes.execs.stdin

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class StdinCloseParamsTest {

    @Test
    fun create() {
        StdinCloseParams.builder()
            .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
            .execId("exec-0192f1c9-3e2a-7b1d-8c4f-5a6b7c8d9e0f")
            .idempotencyKey("x")
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            StdinCloseParams.builder()
                .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
                .execId("exec-0192f1c9-3e2a-7b1d-8c4f-5a6b7c8d9e0f")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
        assertThat(params._pathParam(1)).isEqualTo("exec-0192f1c9-3e2a-7b1d-8c4f-5a6b7c8d9e0f")
        // out-of-bound path param
        assertThat(params._pathParam(2)).isEqualTo("")
    }

    @Test
    fun headers() {
        val params =
            StdinCloseParams.builder()
                .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
                .execId("exec-0192f1c9-3e2a-7b1d-8c4f-5a6b7c8d9e0f")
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
            StdinCloseParams.builder()
                .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
                .execId("exec-0192f1c9-3e2a-7b1d-8c4f-5a6b7c8d9e0f")
                .build()

        val headers = params._headers()

        assertThat(headers).isEqualTo(com.telnyx.sdk.core.http.Headers.builder().build())
    }
}
