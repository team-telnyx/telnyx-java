// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.ai.sandboxes

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClient
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.models.ai.sandboxes.execs.ExecCreateParams
import com.telnyx.sdk.models.ai.sandboxes.execs.ExecKillParams
import com.telnyx.sdk.models.ai.sandboxes.execs.ExecRetrieveParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class ExecServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val execService = client.ai().sandboxes().execs()

        val execRespData =
            execService.create(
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
            )

        execRespData.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieve() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val execService = client.ai().sandboxes().execs()

        val execRespData =
            execService.retrieve(
                ExecRetrieveParams.builder()
                    .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
                    .execId("exec-0192f1c9-3e2a-7b1d-8c4f-5a6b7c8d9e0f")
                    .wait(0L)
                    .build()
            )

        execRespData.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val execService = client.ai().sandboxes().execs()

        val page = execService.list("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")

        page.response().validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun kill() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val execService = client.ai().sandboxes().execs()

        val execRespData =
            execService.kill(
                ExecKillParams.builder()
                    .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
                    .execId("exec-0192f1c9-3e2a-7b1d-8c4f-5a6b7c8d9e0f")
                    .idempotencyKey("x")
                    .signal(ExecKillParams.Signal.SIGTERM)
                    .build()
            )

        execRespData.validate()
    }
}
