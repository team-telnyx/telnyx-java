// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.sandboxes

import com.telnyx.sdk.core.JsonValue
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SandboxUpdateParamsTest {

    @Test
    fun create() {
        SandboxUpdateParams.builder()
            .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
            .idempotencyKey("x")
            .tags(
                SandboxUpdateParams.Tags.builder()
                    .putAdditionalProperty("project", JsonValue.from("llm-ft"))
                    .putAdditionalProperty("stage", JsonValue.from("eval"))
                    .build()
            )
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            SandboxUpdateParams.builder()
                .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
                .tags(
                    SandboxUpdateParams.Tags.builder()
                        .putAdditionalProperty("project", JsonValue.from("llm-ft"))
                        .putAdditionalProperty("stage", JsonValue.from("eval"))
                        .build()
                )
                .build()

        assertThat(params._pathParam(0)).isEqualTo("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun headers() {
        val params =
            SandboxUpdateParams.builder()
                .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
                .idempotencyKey("x")
                .tags(
                    SandboxUpdateParams.Tags.builder()
                        .putAdditionalProperty("project", JsonValue.from("llm-ft"))
                        .putAdditionalProperty("stage", JsonValue.from("eval"))
                        .build()
                )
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
            SandboxUpdateParams.builder()
                .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
                .tags(
                    SandboxUpdateParams.Tags.builder()
                        .putAdditionalProperty("project", JsonValue.from("llm-ft"))
                        .putAdditionalProperty("stage", JsonValue.from("eval"))
                        .build()
                )
                .build()

        val headers = params._headers()

        assertThat(headers).isEqualTo(com.telnyx.sdk.core.http.Headers.builder().build())
    }

    @Test
    fun body() {
        val params =
            SandboxUpdateParams.builder()
                .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
                .idempotencyKey("x")
                .tags(
                    SandboxUpdateParams.Tags.builder()
                        .putAdditionalProperty("project", JsonValue.from("llm-ft"))
                        .putAdditionalProperty("stage", JsonValue.from("eval"))
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body.tags())
            .isEqualTo(
                SandboxUpdateParams.Tags.builder()
                    .putAdditionalProperty("project", JsonValue.from("llm-ft"))
                    .putAdditionalProperty("stage", JsonValue.from("eval"))
                    .build()
            )
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            SandboxUpdateParams.builder()
                .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
                .tags(
                    SandboxUpdateParams.Tags.builder()
                        .putAdditionalProperty("project", JsonValue.from("llm-ft"))
                        .putAdditionalProperty("stage", JsonValue.from("eval"))
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body.tags())
            .isEqualTo(
                SandboxUpdateParams.Tags.builder()
                    .putAdditionalProperty("project", JsonValue.from("llm-ft"))
                    .putAdditionalProperty("stage", JsonValue.from("eval"))
                    .build()
            )
    }
}
