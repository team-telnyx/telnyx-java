// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.sandboxes.files

import com.telnyx.sdk.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class FileDeleteAllParamsTest {

    @Test
    fun create() {
        FileDeleteAllParams.builder()
            .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
            .path("/")
            .recursive(true)
            .idempotencyKey("x")
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            FileDeleteAllParams.builder()
                .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
                .path("/")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun headers() {
        val params =
            FileDeleteAllParams.builder()
                .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
                .path("/")
                .recursive(true)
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
            FileDeleteAllParams.builder()
                .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
                .path("/")
                .build()

        val headers = params._headers()

        assertThat(headers).isEqualTo(com.telnyx.sdk.core.http.Headers.builder().build())
    }

    @Test
    fun queryParams() {
        val params =
            FileDeleteAllParams.builder()
                .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
                .path("/")
                .recursive(true)
                .idempotencyKey("x")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(QueryParams.builder().put("path", "/").put("recursive", "true").build())
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params =
            FileDeleteAllParams.builder()
                .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
                .path("/")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().put("path", "/").build())
    }
}
