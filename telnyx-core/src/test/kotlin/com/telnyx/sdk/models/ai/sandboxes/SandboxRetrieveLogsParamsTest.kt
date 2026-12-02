// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.sandboxes

import com.telnyx.sdk.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SandboxRetrieveLogsParamsTest {

    @Test
    fun create() {
        SandboxRetrieveLogsParams.builder()
            .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
            .follow(true)
            .pageAfter("page[after]")
            .pageSize(1L)
            .stream(LogStream.STDOUT)
            .lastEventId("Last-Event-ID")
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            SandboxRetrieveLogsParams.builder()
                .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun headers() {
        val params =
            SandboxRetrieveLogsParams.builder()
                .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
                .follow(true)
                .pageAfter("page[after]")
                .pageSize(1L)
                .stream(LogStream.STDOUT)
                .lastEventId("Last-Event-ID")
                .build()

        val headers = params._headers()

        assertThat(headers)
            .isEqualTo(
                com.telnyx.sdk.core.http.Headers.builder()
                    .put("Last-Event-ID", "Last-Event-ID")
                    .build()
            )
    }

    @Test
    fun headersWithoutOptionalFields() {
        val params =
            SandboxRetrieveLogsParams.builder()
                .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
                .build()

        val headers = params._headers()

        assertThat(headers).isEqualTo(com.telnyx.sdk.core.http.Headers.builder().build())
    }

    @Test
    fun queryParams() {
        val params =
            SandboxRetrieveLogsParams.builder()
                .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
                .follow(true)
                .pageAfter("page[after]")
                .pageSize(1L)
                .stream(LogStream.STDOUT)
                .lastEventId("Last-Event-ID")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("follow", "true")
                    .put("page[after]", "page[after]")
                    .put("page[size]", "1")
                    .put("stream", "stdout")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params =
            SandboxRetrieveLogsParams.builder()
                .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
