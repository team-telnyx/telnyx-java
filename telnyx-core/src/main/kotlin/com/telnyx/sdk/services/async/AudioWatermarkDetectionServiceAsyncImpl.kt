// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.composeCancellableAsync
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
import com.telnyx.sdk.core.mapCancellable
import com.telnyx.sdk.core.ownResponse
import com.telnyx.sdk.core.prepareAsync
import com.telnyx.sdk.models.audiowatermarkdetections.AudioWatermarkDetectionCreateParams
import com.telnyx.sdk.models.audiowatermarkdetections.AudioWatermarkDetectionCreateResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** Detect the Telnyx text-to-speech watermark in audio. */
class AudioWatermarkDetectionServiceAsyncImpl
internal constructor(private val clientOptions: ClientOptions) :
    AudioWatermarkDetectionServiceAsync {

    private val withRawResponse: AudioWatermarkDetectionServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): AudioWatermarkDetectionServiceAsync.WithRawResponse =
        withRawResponse

    override fun withOptions(
        modifier: Consumer<ClientOptions.Builder>
    ): AudioWatermarkDetectionServiceAsync =
        AudioWatermarkDetectionServiceAsyncImpl(
            clientOptions.toBuilder().apply(modifier::accept).build()
        )

    override fun create(
        params: AudioWatermarkDetectionCreateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<AudioWatermarkDetectionCreateResponse> =
        // post /audio_watermark_detections
        withRawResponse().create(params, requestOptions).mapCancellable { it.parse() }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        AudioWatermarkDetectionServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): AudioWatermarkDetectionServiceAsync.WithRawResponse =
            AudioWatermarkDetectionServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val createHandler: Handler<AudioWatermarkDetectionCreateResponse> =
            jsonHandler<AudioWatermarkDetectionCreateResponse>(clientOptions.jsonMapper)

        override fun create(
            params: AudioWatermarkDetectionCreateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<AudioWatermarkDetectionCreateResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("audio_watermark_detections")
                    .body(multipartFormData(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .composeCancellableAsync {
                    clientOptions.httpClient.executeAsync(it, requestOptions).ownResponse()
                }
                .mapCancellable { response ->
                    errorHandler.handle(response).parseable {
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
}
