// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.sandboxes

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.jsonMapper
import java.time.OffsetDateTime
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SandboxTest {

    @Test
    fun create() {
        val sandbox =
            Sandbox.builder()
                .id("id")
                .addCidrAllowlist("string")
                .addCommand("string")
                .cpu(0.0)
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .diskGib(0L)
                .env(
                    Sandbox.Env.builder()
                        .putAdditionalProperty("foo", JsonValue.from("string"))
                        .build()
                )
                .exitCode(0L)
                .gpu(GpuSpec.builder().count(1L).type("x").build())
                .idleTimeout(0L)
                .image(ImageSpec.builder().ref("x").build())
                .logBucket("log_bucket")
                .logsIncomplete(true)
                .logsIncompleteReason(Sandbox.LogsIncompleteReason.LOG_BUCKET_UNAVAILABLE)
                .memoryMib(0L)
                .name("name")
                .networkMode(Sandbox.NetworkMode.PUBLIC)
                .queueTimeout(0L)
                .readinessProbe(
                    ReadinessProbe.TcpPortProbe.builder().tcpPort(1L).exec(null).build()
                )
                .ready(true)
                .resolved(
                    Sandbox.Resolved.builder()
                        .addCommand("string")
                        .image("image")
                        .workdir("workdir")
                        .build()
                )
                .addSecret("string")
                .startedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .state(SandboxState.QUEUED)
                .tags(
                    Sandbox.Tags.builder()
                        .putAdditionalProperty("foo", JsonValue.from("string"))
                        .build()
                )
                .terminatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .terminationMessage("termination_message")
                .terminationReason(Sandbox.TerminationReason.EXIT)
                .timeout(0L)
                .workdir("workdir")
                .build()

        assertThat(sandbox.id()).isEqualTo("id")
        assertThat(sandbox.cidrAllowlist().getOrNull()).containsExactly("string")
        assertThat(sandbox.command().getOrNull()).containsExactly("string")
        assertThat(sandbox.cpu()).isEqualTo(0.0)
        assertThat(sandbox.createdAt()).isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(sandbox.diskGib()).isEqualTo(0L)
        assertThat(sandbox.env())
            .isEqualTo(
                Sandbox.Env.builder().putAdditionalProperty("foo", JsonValue.from("string")).build()
            )
        assertThat(sandbox.exitCode()).contains(0L)
        assertThat(sandbox.gpu()).isEqualTo(GpuSpec.builder().count(1L).type("x").build())
        assertThat(sandbox.idleTimeout()).contains(0L)
        assertThat(sandbox.image()).isEqualTo(ImageSpec.builder().ref("x").build())
        assertThat(sandbox.logBucket()).contains("log_bucket")
        assertThat(sandbox.logsIncomplete()).isEqualTo(true)
        assertThat(sandbox.logsIncompleteReason())
            .contains(Sandbox.LogsIncompleteReason.LOG_BUCKET_UNAVAILABLE)
        assertThat(sandbox.memoryMib()).isEqualTo(0L)
        assertThat(sandbox.name()).contains("name")
        assertThat(sandbox.networkMode()).isEqualTo(Sandbox.NetworkMode.PUBLIC)
        assertThat(sandbox.queueTimeout()).isEqualTo(0L)
        assertThat(sandbox.readinessProbe())
            .contains(
                ReadinessProbe.ofTcpPort(
                    ReadinessProbe.TcpPortProbe.builder().tcpPort(1L).exec(null).build()
                )
            )
        assertThat(sandbox.ready()).isEqualTo(true)
        assertThat(sandbox.resolved())
            .contains(
                Sandbox.Resolved.builder()
                    .addCommand("string")
                    .image("image")
                    .workdir("workdir")
                    .build()
            )
        assertThat(sandbox.secrets()).containsExactly("string")
        assertThat(sandbox.startedAt()).contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(sandbox.state()).isEqualTo(SandboxState.QUEUED)
        assertThat(sandbox.tags())
            .isEqualTo(
                Sandbox.Tags.builder()
                    .putAdditionalProperty("foo", JsonValue.from("string"))
                    .build()
            )
        assertThat(sandbox.terminatedAt())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(sandbox.terminationMessage()).contains("termination_message")
        assertThat(sandbox.terminationReason()).contains(Sandbox.TerminationReason.EXIT)
        assertThat(sandbox.timeout()).contains(0L)
        assertThat(sandbox.workdir()).contains("workdir")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val sandbox =
            Sandbox.builder()
                .id("id")
                .addCidrAllowlist("string")
                .addCommand("string")
                .cpu(0.0)
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .diskGib(0L)
                .env(
                    Sandbox.Env.builder()
                        .putAdditionalProperty("foo", JsonValue.from("string"))
                        .build()
                )
                .exitCode(0L)
                .gpu(GpuSpec.builder().count(1L).type("x").build())
                .idleTimeout(0L)
                .image(ImageSpec.builder().ref("x").build())
                .logBucket("log_bucket")
                .logsIncomplete(true)
                .logsIncompleteReason(Sandbox.LogsIncompleteReason.LOG_BUCKET_UNAVAILABLE)
                .memoryMib(0L)
                .name("name")
                .networkMode(Sandbox.NetworkMode.PUBLIC)
                .queueTimeout(0L)
                .readinessProbe(
                    ReadinessProbe.TcpPortProbe.builder().tcpPort(1L).exec(null).build()
                )
                .ready(true)
                .resolved(
                    Sandbox.Resolved.builder()
                        .addCommand("string")
                        .image("image")
                        .workdir("workdir")
                        .build()
                )
                .addSecret("string")
                .startedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .state(SandboxState.QUEUED)
                .tags(
                    Sandbox.Tags.builder()
                        .putAdditionalProperty("foo", JsonValue.from("string"))
                        .build()
                )
                .terminatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .terminationMessage("termination_message")
                .terminationReason(Sandbox.TerminationReason.EXIT)
                .timeout(0L)
                .workdir("workdir")
                .build()

        val roundtrippedSandbox =
            jsonMapper.readValue(jsonMapper.writeValueAsString(sandbox), jacksonTypeRef<Sandbox>())

        assertThat(roundtrippedSandbox).isEqualTo(sandbox)
    }
}
