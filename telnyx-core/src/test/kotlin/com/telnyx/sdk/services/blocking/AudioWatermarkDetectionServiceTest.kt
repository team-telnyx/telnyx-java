// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClient
import com.telnyx.sdk.models.audiowatermarkdetections.AudioWatermarkDetectionCreateParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class AudioWatermarkDetectionServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val audioWatermarkDetectionService = client.audioWatermarkDetections()

        val audioWatermarkDetection =
            audioWatermarkDetectionService.create(
                AudioWatermarkDetectionCreateParams.builder()
                    .file("Example data".byteInputStream())
                    .build()
            )

        audioWatermarkDetection.validate()
    }
}
