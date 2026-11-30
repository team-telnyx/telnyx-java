// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.sandboxes.execs

import com.telnyx.sdk.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ExecListParamsTest {

    @Test
    fun create() {
        ExecListParams.builder()
            .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
            .pageNumber(1L)
            .pageSize(1L)
            .addStatus(ExecStatus.STARTING)
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            ExecListParams.builder().sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e").build()

        assertThat(params._pathParam(0)).isEqualTo("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun queryParams() {
        val params =
            ExecListParams.builder()
                .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
                .pageNumber(1L)
                .pageSize(1L)
                .addStatus(ExecStatus.STARTING)
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("page[number]", "1")
                    .put("page[size]", "1")
                    .put("status", listOf("starting").joinToString(","))
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params =
            ExecListParams.builder().sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e").build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
