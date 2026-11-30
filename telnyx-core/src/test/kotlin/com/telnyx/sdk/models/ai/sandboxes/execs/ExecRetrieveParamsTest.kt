// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.sandboxes.execs

import com.telnyx.sdk.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ExecRetrieveParamsTest {

    @Test
    fun create() {
        ExecRetrieveParams.builder()
            .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
            .execId("exec-0192f1c9-3e2a-7b1d-8c4f-5a6b7c8d9e0f")
            .wait(0L)
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            ExecRetrieveParams.builder()
                .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
                .execId("exec-0192f1c9-3e2a-7b1d-8c4f-5a6b7c8d9e0f")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
        assertThat(params._pathParam(1)).isEqualTo("exec-0192f1c9-3e2a-7b1d-8c4f-5a6b7c8d9e0f")
        // out-of-bound path param
        assertThat(params._pathParam(2)).isEqualTo("")
    }

    @Test
    fun queryParams() {
        val params =
            ExecRetrieveParams.builder()
                .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
                .execId("exec-0192f1c9-3e2a-7b1d-8c4f-5a6b7c8d9e0f")
                .wait(0L)
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().put("wait", "0").build())
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params =
            ExecRetrieveParams.builder()
                .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
                .execId("exec-0192f1c9-3e2a-7b1d-8c4f-5a6b7c8d9e0f")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
