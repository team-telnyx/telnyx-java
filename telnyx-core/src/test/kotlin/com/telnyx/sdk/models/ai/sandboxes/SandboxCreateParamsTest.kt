// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.sandboxes

import com.telnyx.sdk.core.JsonValue
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SandboxCreateParamsTest {

    @Test
    fun create() {
        SandboxCreateParams.builder()
            .idempotencyKey("x")
            .gpu(GpuSpec.builder().count(8L).type("B300").build())
            .image(ImageSpec.builder().ref("ghcr.io/acme/trainer:1.4").build())
            .blockNetwork(true)
            .addCidrAllowlist("string")
            .addCommand("python")
            .addCommand("train.py")
            .env(
                SandboxCreateParams.Env.builder()
                    .putAdditionalProperty("EPOCHS", JsonValue.from("3"))
                    .build()
            )
            .idleTimeout(1L)
            .logBucket("36.9")
            .name("train-run-42")
            .queueTimeout(1800L)
            .readinessProbe(ReadinessProbe.TcpPortProbe.builder().tcpPort(1L).exec(null).build())
            .addSecret("_1k__0")
            .tags(
                SandboxCreateParams.Tags.builder()
                    .putAdditionalProperty("project", JsonValue.from("llm-ft"))
                    .build()
            )
            .timeout(36000L)
            .workdir("/app")
            .build()
    }

    @Test
    fun headers() {
        val params =
            SandboxCreateParams.builder()
                .idempotencyKey("x")
                .gpu(GpuSpec.builder().count(8L).type("B300").build())
                .image(ImageSpec.builder().ref("ghcr.io/acme/trainer:1.4").build())
                .blockNetwork(true)
                .addCidrAllowlist("string")
                .addCommand("python")
                .addCommand("train.py")
                .env(
                    SandboxCreateParams.Env.builder()
                        .putAdditionalProperty("EPOCHS", JsonValue.from("3"))
                        .build()
                )
                .idleTimeout(1L)
                .logBucket("36.9")
                .name("train-run-42")
                .queueTimeout(1800L)
                .readinessProbe(
                    ReadinessProbe.TcpPortProbe.builder().tcpPort(1L).exec(null).build()
                )
                .addSecret("_1k__0")
                .tags(
                    SandboxCreateParams.Tags.builder()
                        .putAdditionalProperty("project", JsonValue.from("llm-ft"))
                        .build()
                )
                .timeout(36000L)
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
            SandboxCreateParams.builder()
                .gpu(GpuSpec.builder().count(8L).type("B300").build())
                .image(ImageSpec.builder().ref("ghcr.io/acme/trainer:1.4").build())
                .build()

        val headers = params._headers()

        assertThat(headers).isEqualTo(com.telnyx.sdk.core.http.Headers.builder().build())
    }

    @Test
    fun body() {
        val params =
            SandboxCreateParams.builder()
                .idempotencyKey("x")
                .gpu(GpuSpec.builder().count(8L).type("B300").build())
                .image(ImageSpec.builder().ref("ghcr.io/acme/trainer:1.4").build())
                .blockNetwork(true)
                .addCidrAllowlist("string")
                .addCommand("python")
                .addCommand("train.py")
                .env(
                    SandboxCreateParams.Env.builder()
                        .putAdditionalProperty("EPOCHS", JsonValue.from("3"))
                        .build()
                )
                .idleTimeout(1L)
                .logBucket("36.9")
                .name("train-run-42")
                .queueTimeout(1800L)
                .readinessProbe(
                    ReadinessProbe.TcpPortProbe.builder().tcpPort(1L).exec(null).build()
                )
                .addSecret("_1k__0")
                .tags(
                    SandboxCreateParams.Tags.builder()
                        .putAdditionalProperty("project", JsonValue.from("llm-ft"))
                        .build()
                )
                .timeout(36000L)
                .workdir("/app")
                .build()

        val body = params._body()

        assertThat(body.gpu()).isEqualTo(GpuSpec.builder().count(8L).type("B300").build())
        assertThat(body.image())
            .isEqualTo(ImageSpec.builder().ref("ghcr.io/acme/trainer:1.4").build())
        assertThat(body.blockNetwork()).contains(true)
        assertThat(body.cidrAllowlist().getOrNull()).containsExactly("string")
        assertThat(body.command().getOrNull()).containsExactly("python", "train.py")
        assertThat(body.env())
            .contains(
                SandboxCreateParams.Env.builder()
                    .putAdditionalProperty("EPOCHS", JsonValue.from("3"))
                    .build()
            )
        assertThat(body.idleTimeout()).contains(1L)
        assertThat(body.logBucket()).contains("36.9")
        assertThat(body.name()).contains("train-run-42")
        assertThat(body.queueTimeout()).contains(1800L)
        assertThat(body.readinessProbe())
            .contains(
                ReadinessProbe.ofTcpPort(
                    ReadinessProbe.TcpPortProbe.builder().tcpPort(1L).exec(null).build()
                )
            )
        assertThat(body.secrets().getOrNull()).containsExactly("_1k__0")
        assertThat(body.tags())
            .contains(
                SandboxCreateParams.Tags.builder()
                    .putAdditionalProperty("project", JsonValue.from("llm-ft"))
                    .build()
            )
        assertThat(body.timeout()).contains(36000L)
        assertThat(body.workdir()).contains("/app")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            SandboxCreateParams.builder()
                .gpu(GpuSpec.builder().count(8L).type("B300").build())
                .image(ImageSpec.builder().ref("ghcr.io/acme/trainer:1.4").build())
                .build()

        val body = params._body()

        assertThat(body.gpu()).isEqualTo(GpuSpec.builder().count(8L).type("B300").build())
        assertThat(body.image())
            .isEqualTo(ImageSpec.builder().ref("ghcr.io/acme/trainer:1.4").build())
    }
}
