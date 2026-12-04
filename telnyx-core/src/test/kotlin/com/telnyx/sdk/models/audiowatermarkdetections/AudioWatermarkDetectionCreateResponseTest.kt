// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.audiowatermarkdetections

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AudioWatermarkDetectionCreateResponseTest {

    @Test
    fun create() {
        val audioWatermarkDetectionCreateResponse =
            AudioWatermarkDetectionCreateResponse.builder()
                .data(
                    AudioWatermarkDetectionCreateResponse.Data.builder()
                        .id("af6a3614-6a1c-4b0e-9d6f-3e2b7c1d5a90")
                        .audio(
                            AudioWatermarkDetectionCreateResponse.Data.Audio.builder()
                                .channels(1L)
                                .durationMillis(24060L)
                                .format("wav")
                                .sampleRate(16000L)
                                .build()
                        )
                        .addChannel(
                            AudioWatermarkDetectionCreateResponse.Data.Channel.builder()
                                .channel(1L)
                                .watermarkDetected(true)
                                .build()
                        )
                        .confidence(AudioWatermarkDetectionCreateResponse.Data.Confidence.HIGH)
                        .createdAt(OffsetDateTime.parse("2026-12-04T14:25:36.412Z"))
                        .recordType(
                            AudioWatermarkDetectionCreateResponse.Data.RecordType
                                .AUDIO_WATERMARK_DETECTION
                        )
                        .watermarkDetected(true)
                        .build()
                )
                .build()

        assertThat(audioWatermarkDetectionCreateResponse.data())
            .isEqualTo(
                AudioWatermarkDetectionCreateResponse.Data.builder()
                    .id("af6a3614-6a1c-4b0e-9d6f-3e2b7c1d5a90")
                    .audio(
                        AudioWatermarkDetectionCreateResponse.Data.Audio.builder()
                            .channels(1L)
                            .durationMillis(24060L)
                            .format("wav")
                            .sampleRate(16000L)
                            .build()
                    )
                    .addChannel(
                        AudioWatermarkDetectionCreateResponse.Data.Channel.builder()
                            .channel(1L)
                            .watermarkDetected(true)
                            .build()
                    )
                    .confidence(AudioWatermarkDetectionCreateResponse.Data.Confidence.HIGH)
                    .createdAt(OffsetDateTime.parse("2026-12-04T14:25:36.412Z"))
                    .recordType(
                        AudioWatermarkDetectionCreateResponse.Data.RecordType
                            .AUDIO_WATERMARK_DETECTION
                    )
                    .watermarkDetected(true)
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val audioWatermarkDetectionCreateResponse =
            AudioWatermarkDetectionCreateResponse.builder()
                .data(
                    AudioWatermarkDetectionCreateResponse.Data.builder()
                        .id("af6a3614-6a1c-4b0e-9d6f-3e2b7c1d5a90")
                        .audio(
                            AudioWatermarkDetectionCreateResponse.Data.Audio.builder()
                                .channels(1L)
                                .durationMillis(24060L)
                                .format("wav")
                                .sampleRate(16000L)
                                .build()
                        )
                        .addChannel(
                            AudioWatermarkDetectionCreateResponse.Data.Channel.builder()
                                .channel(1L)
                                .watermarkDetected(true)
                                .build()
                        )
                        .confidence(AudioWatermarkDetectionCreateResponse.Data.Confidence.HIGH)
                        .createdAt(OffsetDateTime.parse("2026-12-04T14:25:36.412Z"))
                        .recordType(
                            AudioWatermarkDetectionCreateResponse.Data.RecordType
                                .AUDIO_WATERMARK_DETECTION
                        )
                        .watermarkDetected(true)
                        .build()
                )
                .build()

        val roundtrippedAudioWatermarkDetectionCreateResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(audioWatermarkDetectionCreateResponse),
                jacksonTypeRef<AudioWatermarkDetectionCreateResponse>(),
            )

        assertThat(roundtrippedAudioWatermarkDetectionCreateResponse)
            .isEqualTo(audioWatermarkDetectionCreateResponse)
    }
}
