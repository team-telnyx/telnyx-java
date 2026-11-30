// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.ai.sandboxes.execs

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClient
import com.telnyx.sdk.models.ai.sandboxes.execs.stdin.StdinCloseParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class StdinServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun close() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val stdinService = client.ai().sandboxes().execs().stdin()

        val execRespData =
            stdinService.close(
                StdinCloseParams.builder()
                    .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
                    .execId("exec-0192f1c9-3e2a-7b1d-8c4f-5a6b7c8d9e0f")
                    .idempotencyKey("x")
                    .build()
            )

        execRespData.validate()
    }
}
