// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.ai.sandboxes

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClient
import com.telnyx.sdk.models.ai.sandboxes.files.FileCreateParams
import com.telnyx.sdk.models.ai.sandboxes.files.FileDeleteAllParams
import com.telnyx.sdk.models.ai.sandboxes.files.FileListParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class FileServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val fileService = client.ai().sandboxes().files()

        val file =
            fileService.create(
                FileCreateParams.builder()
                    .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
                    .path("/")
                    .directory(true)
                    .idempotencyKey("x")
                    .body("Example data")
                    .build()
            )

        file.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val fileService = client.ai().sandboxes().files()

        val page =
            fileService.list(
                FileListParams.builder()
                    .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
                    .path("/")
                    .build()
            )

        page.response().validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun deleteAll() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val fileService = client.ai().sandboxes().files()

        fileService.deleteAll(
            FileDeleteAllParams.builder()
                .sandboxId("sb-0192f1c2-7a4b-7c3e-9d1e-2f3a4b5c6d7e")
                .path("/")
                .recursive(true)
                .idempotencyKey("x")
                .build()
        )
    }
}
