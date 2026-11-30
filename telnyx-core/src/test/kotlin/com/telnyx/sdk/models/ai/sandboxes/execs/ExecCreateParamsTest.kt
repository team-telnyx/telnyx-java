// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.sandboxes.execs

import com.telnyx.sdk.core.JsonValue
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ExecCreateParamsTest {

    @Test
    fun create() {
        ExecCreateParams.builder()
            .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
            .idempotencyKey("x")
            .command(listOf("python", "evaluate.py", "--split", "test"))
            .env(
                ExecCreateParams.Env.builder()
                    .putAdditionalProperty("LOG_LEVEL", JsonValue.from("info"))
                    .build()
            )
            .timeout(3600L)
            .workdir("/app")
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            ExecCreateParams.builder()
                .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
                .command(listOf("python", "evaluate.py", "--split", "test"))
                .build()

        assertThat(params._pathParam(0)).isEqualTo("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun headers() {
        val params =
            ExecCreateParams.builder()
                .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
                .idempotencyKey("x")
                .command(listOf("python", "evaluate.py", "--split", "test"))
                .env(
                    ExecCreateParams.Env.builder()
                        .putAdditionalProperty("LOG_LEVEL", JsonValue.from("info"))
                        .build()
                )
                .timeout(3600L)
                .workdir("/app")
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
            ExecCreateParams.builder()
                .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
                .command(listOf("python", "evaluate.py", "--split", "test"))
                .build()

        val headers = params._headers()

        assertThat(headers).isEqualTo(com.telnyx.sdk.core.http.Headers.builder().build())
    }

    @Test
    fun body() {
        val params =
            ExecCreateParams.builder()
                .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
                .idempotencyKey("x")
                .command(listOf("python", "evaluate.py", "--split", "test"))
                .env(
                    ExecCreateParams.Env.builder()
                        .putAdditionalProperty("LOG_LEVEL", JsonValue.from("info"))
                        .build()
                )
                .timeout(3600L)
                .workdir("/app")
                .build()

        val body = params._body()

        assertThat(body.command()).containsExactly("python", "evaluate.py", "--split", "test")
        assertThat(body.env())
            .contains(
                ExecCreateParams.Env.builder()
                    .putAdditionalProperty("LOG_LEVEL", JsonValue.from("info"))
                    .build()
            )
        assertThat(body.timeout()).contains(3600L)
        assertThat(body.workdir()).contains("/app")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            ExecCreateParams.builder()
                .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
                .command(listOf("python", "evaluate.py", "--split", "test"))
                .build()

        val body = params._body()

        assertThat(body.command()).containsExactly("python", "evaluate.py", "--split", "test")
    }
}
