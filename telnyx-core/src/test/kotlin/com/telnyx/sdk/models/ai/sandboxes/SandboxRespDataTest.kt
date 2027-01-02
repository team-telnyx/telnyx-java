// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.sandboxes

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SandboxRespDataTest {

    @Test
    fun create() {
        val sandboxRespData =
            SandboxRespData.builder()
                .data(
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
                )
                .build()

        assertThat(sandboxRespData.data())
            .isEqualTo(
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
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val sandboxRespData =
            SandboxRespData.builder()
                .data(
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
                )
                .build()

        val roundtrippedSandboxRespData =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(sandboxRespData),
                jacksonTypeRef<SandboxRespData>(),
            )

        assertThat(roundtrippedSandboxRespData).isEqualTo(sandboxRespData)
    }
}
