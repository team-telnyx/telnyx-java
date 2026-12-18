// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.ai

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClient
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

internal class SandboxServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val sandboxService = client.ai().sandboxes()

        val sandboxRespData =
            sandboxService.create(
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

        sandboxRespData.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieve() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val sandboxService = client.ai().sandboxes()

        val sandboxRespData = sandboxService.retrieve("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")

        sandboxRespData.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun update() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val sandboxService = client.ai().sandboxes()

        val sandboxRespData =
            sandboxService.update(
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

        sandboxRespData.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val sandboxService = client.ai().sandboxes()

        val page = sandboxService.list()

        page.response().validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieveLogs() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val sandboxService = client.ai().sandboxes()

        val response =
            sandboxService.retrieveLogs(
                SandboxRetrieveLogsParams.builder()
                    .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
                    .follow(true)
                    .pageAfter("page[after]")
                    .pageSize(1L)
                    .stream(LogStream.STDOUT)
                    .lastEventId("Last-Event-ID")
                    .build()
            )

        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieveMetrics() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val sandboxService = client.ai().sandboxes()

        val response =
            sandboxService.retrieveMetrics(
                SandboxRetrieveMetricsParams.builder()
                    .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
                    .from(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .to(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )

        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieveWait() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val sandboxService = client.ai().sandboxes()

        val sandboxRespData =
            sandboxService.retrieveWait(
                SandboxRetrieveWaitParams.builder()
                    .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
                    .timeout(0L)
                    .build()
            )

        sandboxRespData.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun terminate() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val sandboxService = client.ai().sandboxes()

        val sandboxRespData =
            sandboxService.terminate(
                SandboxTerminateParams.builder()
                    .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
                    .idempotencyKey("x")
                    .build()
            )

        sandboxRespData.validate()
    }
}
