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
import com.telnyx.sdk.core.http.parseable
import com.telnyx.sdk.core.prepare
import com.telnyx.sdk.models.sttintegrations.CommunitySttEngine
import com.telnyx.sdk.models.sttintegrations.SttIntegrationCreateParams
import com.telnyx.sdk.models.sttintegrations.SttIntegrationDeleteParams
import com.telnyx.sdk.models.sttintegrations.SttIntegrationDisableParams
import com.telnyx.sdk.models.sttintegrations.SttIntegrationEnableParams
import com.telnyx.sdk.models.sttintegrations.SttIntegrationListParams
import com.telnyx.sdk.models.sttintegrations.SttIntegrationListResponse
import com.telnyx.sdk.models.sttintegrations.SttIntegrationReplaceParams
import com.telnyx.sdk.models.sttintegrations.SttIntegrationRetrieveDiscoverableParams
import com.telnyx.sdk.models.sttintegrations.SttIntegrationRetrieveDiscoverableResponse
import com.telnyx.sdk.models.sttintegrations.SttIntegrationRetrieveParams
import com.telnyx.sdk.models.sttintegrations.SttIntegrationUpdateParams
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

/**
 * Register and manage speech-to-text (STT) engines you publish, and find the public engines other
 * organizations published, so an AI Assistant, TeXML, Call Control or a WebSocket session can
 * transcribe with one, using your own key for it, instead of a Telnyx-integrated vendor.
 */
class SttIntegrationServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    SttIntegrationService {

    private val withRawResponse: SttIntegrationService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): SttIntegrationService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): SttIntegrationService =
        SttIntegrationServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun create(
        params: SttIntegrationCreateParams,
        requestOptions: RequestOptions,
    ): CommunitySttEngine =
        // post /stt_integrations
        withRawResponse().create(params, requestOptions).parse()

    override fun retrieve(
        params: SttIntegrationRetrieveParams,
        requestOptions: RequestOptions,
    ): CommunitySttEngine =
        // get /stt_integrations/{id}
        withRawResponse().retrieve(params, requestOptions).parse()

    override fun update(
        params: SttIntegrationUpdateParams,
        requestOptions: RequestOptions,
    ): CommunitySttEngine =
        // patch /stt_integrations/{id}
        withRawResponse().update(params, requestOptions).parse()

    override fun list(
        params: SttIntegrationListParams,
        requestOptions: RequestOptions,
    ): SttIntegrationListResponse =
        // get /stt_integrations
        withRawResponse().list(params, requestOptions).parse()

    override fun delete(params: SttIntegrationDeleteParams, requestOptions: RequestOptions) {
        // delete /stt_integrations/{id}
        withRawResponse().delete(params, requestOptions)
    }

    override fun disable(
        params: SttIntegrationDisableParams,
        requestOptions: RequestOptions,
    ): CommunitySttEngine =
        // post /stt_integrations/{id}/disable
        withRawResponse().disable(params, requestOptions).parse()

    override fun enable(
        params: SttIntegrationEnableParams,
        requestOptions: RequestOptions,
    ): CommunitySttEngine =
        // post /stt_integrations/{id}/enable
        withRawResponse().enable(params, requestOptions).parse()

    override fun replace(
        params: SttIntegrationReplaceParams,
        requestOptions: RequestOptions,
    ): CommunitySttEngine =
        // put /stt_integrations/{id}
        withRawResponse().replace(params, requestOptions).parse()

    override fun retrieveDiscoverable(
        params: SttIntegrationRetrieveDiscoverableParams,
        requestOptions: RequestOptions,
    ): SttIntegrationRetrieveDiscoverableResponse =
        // get /stt_integrations/discoverable
        withRawResponse().retrieveDiscoverable(params, requestOptions).parse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        SttIntegrationService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): SttIntegrationService.WithRawResponse =
            SttIntegrationServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val createHandler: Handler<CommunitySttEngine> =
            jsonHandler<CommunitySttEngine>(clientOptions.jsonMapper)

        override fun create(
            params: SttIntegrationCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<CommunitySttEngine> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("stt_integrations")
                    .body(json(clientOptions.jsonMapper, params._body()))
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

        private val retrieveHandler: Handler<CommunitySttEngine> =
            jsonHandler<CommunitySttEngine>(clientOptions.jsonMapper)

        override fun retrieve(
            params: SttIntegrationRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<CommunitySttEngine> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("id", params.id().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("stt_integrations", params._pathParam(0))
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

        private val updateHandler: Handler<CommunitySttEngine> =
            jsonHandler<CommunitySttEngine>(clientOptions.jsonMapper)

        override fun update(
            params: SttIntegrationUpdateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<CommunitySttEngine> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("id", params.id().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.PATCH)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("stt_integrations", params._pathParam(0))
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { updateHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val listHandler: Handler<SttIntegrationListResponse> =
            jsonHandler<SttIntegrationListResponse>(clientOptions.jsonMapper)

        override fun list(
            params: SttIntegrationListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<SttIntegrationListResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("stt_integrations")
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
            }
        }

        private val deleteHandler: Handler<Void?> = emptyHandler()

        override fun delete(
            params: SttIntegrationDeleteParams,
            requestOptions: RequestOptions,
        ): HttpResponse {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("id", params.id().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("stt_integrations", params._pathParam(0))
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response.use { deleteHandler.handle(it) }
            }
        }

        private val disableHandler: Handler<CommunitySttEngine> =
            jsonHandler<CommunitySttEngine>(clientOptions.jsonMapper)

        override fun disable(
            params: SttIntegrationDisableParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<CommunitySttEngine> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("id", params.id().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("stt_integrations", params._pathParam(0), "disable")
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { disableHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val enableHandler: Handler<CommunitySttEngine> =
            jsonHandler<CommunitySttEngine>(clientOptions.jsonMapper)

        override fun enable(
            params: SttIntegrationEnableParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<CommunitySttEngine> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("id", params.id().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("stt_integrations", params._pathParam(0), "enable")
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { enableHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val replaceHandler: Handler<CommunitySttEngine> =
            jsonHandler<CommunitySttEngine>(clientOptions.jsonMapper)

        override fun replace(
            params: SttIntegrationReplaceParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<CommunitySttEngine> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("id", params.id().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.PUT)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("stt_integrations", params._pathParam(0))
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { replaceHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val retrieveDiscoverableHandler:
            Handler<SttIntegrationRetrieveDiscoverableResponse> =
            jsonHandler<SttIntegrationRetrieveDiscoverableResponse>(clientOptions.jsonMapper)

        override fun retrieveDiscoverable(
            params: SttIntegrationRetrieveDiscoverableParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<SttIntegrationRetrieveDiscoverableResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("stt_integrations", "discoverable")
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { retrieveDiscoverableHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }
    }
}
