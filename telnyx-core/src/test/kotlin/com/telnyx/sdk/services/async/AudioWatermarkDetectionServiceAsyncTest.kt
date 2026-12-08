// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClientAsync
import com.telnyx.sdk.models.audiowatermarkdetections.AudioWatermarkDetectionCreateParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class AudioWatermarkDetectionServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val audioWatermarkDetectionServiceAsync = client.audioWatermarkDetections()

        val audioWatermarkDetectionFuture =
            audioWatermarkDetectionServiceAsync.create(
                AudioWatermarkDetectionCreateParams.builder()
                    .file("Example data".byteInputStream())
                    .build()
            )

        val audioWatermarkDetection = audioWatermarkDetectionFuture.get()
        audioWatermarkDetection.validate()
    }
}
