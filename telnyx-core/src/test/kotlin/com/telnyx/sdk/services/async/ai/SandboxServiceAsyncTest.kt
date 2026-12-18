// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.ai

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClientAsync
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.models.ai.sandboxes.GpuSpec
import com.telnyx.sdk.models.ai.sandboxes.ImageSpec
import com.telnyx.sdk.models.ai.sandboxes.LogStream
import com.telnyx.sdk.models.ai.sandboxes.ReadinessProbe
import com.telnyx.sdk.models.ai.sandboxes.SandboxCreateParams
import com.telnyx.sdk.models.ai.sandboxes.SandboxRetrieveLogsParams
import com.telnyx.sdk.models.ai.sandboxes.SandboxRetrieveMetricsParams
import com.telnyx.sdk.models.ai.sandboxes.SandboxRetrieveWaitParams
import com.telnyx.sdk.models.ai.sandboxes.SandboxTerminateParams
import com.telnyx.sdk.models.ai.sandboxes.SandboxUpdateParams
import java.time.OffsetDateTime
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class SandboxServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val sandboxServiceAsync = client.ai().sandboxes()

        val sandboxRespDataFuture =
            sandboxServiceAsync.create(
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
            )

        val sandboxRespData = sandboxRespDataFuture.get()
        sandboxRespData.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieve() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val sandboxServiceAsync = client.ai().sandboxes()

        val sandboxRespDataFuture =
            sandboxServiceAsync.retrieve("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")

        val sandboxRespData = sandboxRespDataFuture.get()
        sandboxRespData.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun update() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val sandboxServiceAsync = client.ai().sandboxes()

        val sandboxRespDataFuture =
            sandboxServiceAsync.update(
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
            )

        val sandboxRespData = sandboxRespDataFuture.get()
        sandboxRespData.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val sandboxServiceAsync = client.ai().sandboxes()

        val pageFuture = sandboxServiceAsync.list()

        val page = pageFuture.get()
        page.response().validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieveLogs() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val sandboxServiceAsync = client.ai().sandboxes()

        val responseFuture =
            sandboxServiceAsync.retrieveLogs(
                SandboxRetrieveLogsParams.builder()
                    .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
                    .follow(true)
                    .pageAfter("page[after]")
                    .pageSize(1L)
                    .stream(LogStream.STDOUT)
                    .lastEventId("Last-Event-ID")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieveMetrics() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val sandboxServiceAsync = client.ai().sandboxes()

        val responseFuture =
            sandboxServiceAsync.retrieveMetrics(
                SandboxRetrieveMetricsParams.builder()
                    .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
                    .from(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .to(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieveWait() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val sandboxServiceAsync = client.ai().sandboxes()

        val sandboxRespDataFuture =
            sandboxServiceAsync.retrieveWait(
                SandboxRetrieveWaitParams.builder()
                    .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
                    .timeout(0L)
                    .build()
            )

        val sandboxRespData = sandboxRespDataFuture.get()
        sandboxRespData.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun terminate() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val sandboxServiceAsync = client.ai().sandboxes()

        val sandboxRespDataFuture =
            sandboxServiceAsync.terminate(
                SandboxTerminateParams.builder()
                    .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
                    .idempotencyKey("x")
                    .build()
            )

        val sandboxRespData = sandboxRespDataFuture.get()
        sandboxRespData.validate()
    }
}
