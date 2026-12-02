// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.ai.sandboxes

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClientAsync
import com.telnyx.sdk.models.ai.sandboxes.stdin.StdinCloseParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class StdinServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun close() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val stdinServiceAsync = client.ai().sandboxes().stdin()

        val sandboxRespDataFuture =
            stdinServiceAsync.close(
                StdinCloseParams.builder()
                    .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
                    .idempotencyKey("x")
                    .build()
            )

        val sandboxRespData = sandboxRespDataFuture.get()
        sandboxRespData.validate()
    }
}
