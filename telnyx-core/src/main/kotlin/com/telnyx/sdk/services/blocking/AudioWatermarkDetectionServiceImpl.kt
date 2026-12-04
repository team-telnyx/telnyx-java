// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.handlers.errorBodyHandler
import com.telnyx.sdk.core.handlers.errorHandler
import com.telnyx.sdk.core.handlers.jsonHandler
import com.telnyx.sdk.core.http.HttpMethod
import com.telnyx.sdk.core.http.HttpRequest
import com.telnyx.sdk.core.http.HttpResponse
import com.telnyx.sdk.core.http.HttpResponse.Handler
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.core.http.multipartFormData
import com.telnyx.sdk.core.http.parseable
import com.telnyx.sdk.core.prepare
import com.telnyx.sdk.models.audiowatermarkdetections.AudioWatermarkDetectionCreateParams
import com.telnyx.sdk.models.audiowatermarkdetections.AudioWatermarkDetectionCreateResponse
import java.util.function.Consumer

/** Detect the Telnyx text-to-speech watermark in audio. */
class AudioWatermarkDetectionServiceImpl
internal constructor(private val clientOptions: ClientOptions) : AudioWatermarkDetectionService {

    private val withRawResponse: AudioWatermarkDetectionService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): AudioWatermarkDetectionService.WithRawResponse = withRawResponse

    override fun withOptions(
        modifier: Consumer<ClientOptions.Builder>
    ): AudioWatermarkDetectionService =
        AudioWatermarkDetectionServiceImpl(
            clientOptions.toBuilder().apply(modifier::accept).build()
        )

    override fun create(
        params: AudioWatermarkDetectionCreateParams,
        requestOptions: RequestOptions,
    ): AudioWatermarkDetectionCreateResponse =
        // post /audio_watermark_detections
        withRawResponse().create(params, requestOptions).parse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        AudioWatermarkDetectionService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): AudioWatermarkDetectionService.WithRawResponse =
            AudioWatermarkDetectionServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val createHandler: Handler<AudioWatermarkDetectionCreateResponse> =
            jsonHandler<AudioWatermarkDetectionCreateResponse>(clientOptions.jsonMapper)

        override fun create(
            params: AudioWatermarkDetectionCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<AudioWatermarkDetectionCreateResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("audio_watermark_detections")
                    .body(multipartFormData(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { createHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }
    }
}
