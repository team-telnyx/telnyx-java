// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking

import com.google.errorprone.annotations.MustBeClosed
import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.audiowatermarkdetections.AudioWatermarkDetectionCreateParams
import com.telnyx.sdk.models.audiowatermarkdetections.AudioWatermarkDetectionCreateResponse
import java.util.function.Consumer

/** Detect the Telnyx text-to-speech watermark in audio. */
interface AudioWatermarkDetectionService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): AudioWatermarkDetectionService

    /**
     * Upload an audio file and check whether it contains the watermark that Telnyx text-to-speech
     * embeds in synthesized speech. The request is synchronous: the response carries the result.
     * Every channel is read on its own, so in a call recorded with one channel per leg, the result
     * shows which leg carries Telnyx TTS audio.
     *
     * Supported formats: WAV (PCM, µ-law, A-law, float), MP3, FLAC, OGG (Vorbis or Opus) and AIFF,
     * with up to 8 channels. Audio from 8 kHz to 48 kHz is read at its own rate; other rates are
     * resampled to 24 kHz first. The file can be up to 100 MB and 60 minutes per channel. AAC/M4A
     * and video containers are not supported; convert them first.
     *
     * The audio is held in memory for the read only and is not stored. The response never contains
     * the watermark payload or the organization the audio was synthesized for.
     *
     * For audio that is still coming in, use the WebSocket endpoint
     * `wss://api.telnyx.com/v2/audio_watermark_detections/stream`.
     */
    fun create(params: AudioWatermarkDetectionCreateParams): AudioWatermarkDetectionCreateResponse =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: AudioWatermarkDetectionCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): AudioWatermarkDetectionCreateResponse

    /**
     * A view of [AudioWatermarkDetectionService] that provides access to raw HTTP responses for
     * each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): AudioWatermarkDetectionService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /audio_watermark_detections`, but is otherwise the
         * same as [AudioWatermarkDetectionService.create].
         */
        @MustBeClosed
        fun create(
            params: AudioWatermarkDetectionCreateParams
        ): HttpResponseFor<AudioWatermarkDetectionCreateResponse> =
            create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: AudioWatermarkDetectionCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<AudioWatermarkDetectionCreateResponse>
    }
}
