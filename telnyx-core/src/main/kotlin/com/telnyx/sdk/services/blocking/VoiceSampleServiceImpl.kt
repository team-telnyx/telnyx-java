// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.core.handlers.emptyHandler
import com.telnyx.sdk.core.handlers.errorBodyHandler
import com.telnyx.sdk.core.handlers.errorHandler
import com.telnyx.sdk.core.handlers.jsonHandler
import com.telnyx.sdk.core.http.HttpMethod
import com.telnyx.sdk.core.http.HttpRequest
import com.telnyx.sdk.core.http.HttpResponse
import com.telnyx.sdk.core.http.HttpResponse.Handler
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.core.http.json
import com.telnyx.sdk.core.http.multipartFormData
import com.telnyx.sdk.core.http.parseable
import com.telnyx.sdk.core.prepare
import com.telnyx.sdk.models.voicesamples.VoiceSampleCreateParams
import com.telnyx.sdk.models.voicesamples.VoiceSampleDeleteParams
import com.telnyx.sdk.models.voicesamples.VoiceSampleFromCloneParams
import com.telnyx.sdk.models.voicesamples.VoiceSampleListPage
import com.telnyx.sdk.models.voicesamples.VoiceSampleListPageResponse
import com.telnyx.sdk.models.voicesamples.VoiceSampleListParams
import com.telnyx.sdk.models.voicesamples.VoiceSampleResponse
import com.telnyx.sdk.models.voicesamples.VoiceSampleRetrieveAudioParams
import com.telnyx.sdk.models.voicesamples.VoiceSampleRetrieveParams
import com.telnyx.sdk.models.voicesamples.VoiceSampleRetrieveReferenceParams
import com.telnyx.sdk.models.voicesamples.VoiceSampleRetrieveReferenceResponse
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

/** Store reusable reference recordings and clone them with any voice clone provider and model. */
class VoiceSampleServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    VoiceSampleService {

    private val withRawResponse: VoiceSampleService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): VoiceSampleService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): VoiceSampleService =
        VoiceSampleServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun create(
        params: VoiceSampleCreateParams,
        requestOptions: RequestOptions,
    ): VoiceSampleResponse =
        // post /voice_samples
        withRawResponse().create(params, requestOptions).parse()

    override fun retrieve(
        params: VoiceSampleRetrieveParams,
        requestOptions: RequestOptions,
    ): VoiceSampleResponse =
        // get /voice_samples/{id}
        withRawResponse().retrieve(params, requestOptions).parse()

    override fun list(
        params: VoiceSampleListParams,
        requestOptions: RequestOptions,
    ): VoiceSampleListPage =
        // get /voice_samples
        withRawResponse().list(params, requestOptions).parse()

    override fun delete(params: VoiceSampleDeleteParams, requestOptions: RequestOptions) {
        // delete /voice_samples/{id}
        withRawResponse().delete(params, requestOptions)
    }

    override fun fromClone(
        params: VoiceSampleFromCloneParams,
        requestOptions: RequestOptions,
    ): VoiceSampleResponse =
        // post /voice_samples/from_clone
        withRawResponse().fromClone(params, requestOptions).parse()

    override fun retrieveAudio(
        params: VoiceSampleRetrieveAudioParams,
        requestOptions: RequestOptions,
    ): HttpResponse =
        // get /voice_samples/{id}/audio
        withRawResponse().retrieveAudio(params, requestOptions)

    override fun retrieveReference(
        params: VoiceSampleRetrieveReferenceParams,
        requestOptions: RequestOptions,
    ): VoiceSampleRetrieveReferenceResponse =
        // get /voice_samples/{id}/reference
        withRawResponse().retrieveReference(params, requestOptions).parse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        VoiceSampleService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): VoiceSampleService.WithRawResponse =
            VoiceSampleServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val createHandler: Handler<VoiceSampleResponse> =
            jsonHandler<VoiceSampleResponse>(clientOptions.jsonMapper)

        override fun create(
            params: VoiceSampleCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<VoiceSampleResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("voice_samples")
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

        private val retrieveHandler: Handler<VoiceSampleResponse> =
            jsonHandler<VoiceSampleResponse>(clientOptions.jsonMapper)

        override fun retrieve(
            params: VoiceSampleRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<VoiceSampleResponse> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("id", params.id().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("voice_samples", params._pathParam(0))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { retrieveHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val listHandler: Handler<VoiceSampleListPageResponse> =
            jsonHandler<VoiceSampleListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: VoiceSampleListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<VoiceSampleListPage> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("voice_samples")
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { listHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
                    .let {
                        VoiceSampleListPage.builder()
                            .service(VoiceSampleServiceImpl(clientOptions))
                            .params(params)
                            .response(it)
                            .build()
                    }
            }
        }

        private val deleteHandler: Handler<Void?> = emptyHandler()

        override fun delete(
            params: VoiceSampleDeleteParams,
            requestOptions: RequestOptions,
        ): HttpResponse {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("id", params.id().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("voice_samples", params._pathParam(0))
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response.use { deleteHandler.handle(it) }
            }
        }

        private val fromCloneHandler: Handler<VoiceSampleResponse> =
            jsonHandler<VoiceSampleResponse>(clientOptions.jsonMapper)

        override fun fromClone(
            params: VoiceSampleFromCloneParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<VoiceSampleResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("voice_samples", "from_clone")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { fromCloneHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        override fun retrieveAudio(
            params: VoiceSampleRetrieveAudioParams,
            requestOptions: RequestOptions,
        ): HttpResponse {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("id", params.id().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("voice_samples", params._pathParam(0), "audio")
                    .putHeader("Accept", "audio/wav")
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response)
        }

        private val retrieveReferenceHandler: Handler<VoiceSampleRetrieveReferenceResponse> =
            jsonHandler<VoiceSampleRetrieveReferenceResponse>(clientOptions.jsonMapper)

        override fun retrieveReference(
            params: VoiceSampleRetrieveReferenceParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<VoiceSampleRetrieveReferenceResponse> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("id", params.id().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("voice_samples", params._pathParam(0), "reference")
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { retrieveReferenceHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }
    }
}
