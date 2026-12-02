// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.ai.sandboxes

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClientAsync
import com.telnyx.sdk.models.ai.sandboxes.files.FileCreateParams
import com.telnyx.sdk.models.ai.sandboxes.files.FileDeleteAllParams
import com.telnyx.sdk.models.ai.sandboxes.files.FileListParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class FileServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val fileServiceAsync = client.ai().sandboxes().files()

        val fileFuture =
            fileServiceAsync.create(
                FileCreateParams.builder()
                    .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
                    .path("/")
                    .directory(true)
                    .idempotencyKey("x")
                    .body("Example data")
                    .build()
            )

        val file = fileFuture.get()
        file.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val fileServiceAsync = client.ai().sandboxes().files()

        val pageFuture =
            fileServiceAsync.list(
                FileListParams.builder()
                    .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
                    .path("/")
                    .build()
            )

        val page = pageFuture.get()
        page.response().validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun deleteAll() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val fileServiceAsync = client.ai().sandboxes().files()

        val future =
            fileServiceAsync.deleteAll(
                FileDeleteAllParams.builder()
                    .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
                    .path("/")
                    .recursive(true)
                    .idempotencyKey("x")
                    .build()
            )

        val response = future.get()
    }
}
