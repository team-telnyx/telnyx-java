// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.core.composeCancellableAsync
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
import com.telnyx.sdk.core.mapCancellable
import com.telnyx.sdk.core.ownResponse
import com.telnyx.sdk.core.prepareAsync
import com.telnyx.sdk.models.dnsservers.DnsServerCreateParams
import com.telnyx.sdk.models.dnsservers.DnsServerCreateResponse
import com.telnyx.sdk.models.dnsservers.DnsServerDeleteParams
import com.telnyx.sdk.models.dnsservers.DnsServerDeleteResponse
import com.telnyx.sdk.models.dnsservers.DnsServerListPageAsync
import com.telnyx.sdk.models.dnsservers.DnsServerListPageResponse
import com.telnyx.sdk.models.dnsservers.DnsServerListParams
import com.telnyx.sdk.models.dnsservers.DnsServerRetrieveParams
import com.telnyx.sdk.models.dnsservers.DnsServerRetrieveResponse
import com.telnyx.sdk.models.dnsservers.DnsServerUpdateParams
import com.telnyx.sdk.models.dnsservers.DnsServerUpdateResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

/** DNS servers resolve private names and forward queries through a Network. */
class DnsServerServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    DnsServerServiceAsync {

    private val withRawResponse: DnsServerServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): DnsServerServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): DnsServerServiceAsync =
        DnsServerServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun create(
        params: DnsServerCreateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<DnsServerCreateResponse> =
        // post /dns_servers
        withRawResponse().create(params, requestOptions).mapCancellable { it.parse() }

    override fun retrieve(
        params: DnsServerRetrieveParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<DnsServerRetrieveResponse> =
        // get /dns_servers/{id}
        withRawResponse().retrieve(params, requestOptions).mapCancellable { it.parse() }

    override fun update(
        params: DnsServerUpdateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<DnsServerUpdateResponse> =
        // patch /dns_servers/{id}
        withRawResponse().update(params, requestOptions).mapCancellable { it.parse() }

    override fun list(
        params: DnsServerListParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<DnsServerListPageAsync> =
        // get /dns_servers
        withRawResponse().list(params, requestOptions).mapCancellable { it.parse() }

    override fun delete(
        params: DnsServerDeleteParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<DnsServerDeleteResponse> =
        // delete /dns_servers/{id}
        withRawResponse().delete(params, requestOptions).mapCancellable { it.parse() }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        DnsServerServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): DnsServerServiceAsync.WithRawResponse =
            DnsServerServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val createHandler: Handler<DnsServerCreateResponse> =
            jsonHandler<DnsServerCreateResponse>(clientOptions.jsonMapper)

        override fun create(
            params: DnsServerCreateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<DnsServerCreateResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("dns_servers")
                    .body(json(clientOptions.jsonMapper, params._body()))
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

        private val retrieveHandler: Handler<DnsServerRetrieveResponse> =
            jsonHandler<DnsServerRetrieveResponse>(clientOptions.jsonMapper)

        override fun retrieve(
            params: DnsServerRetrieveParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<DnsServerRetrieveResponse>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("id", params.id().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("dns_servers", params._pathParam(0))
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
                            .use { retrieveHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val updateHandler: Handler<DnsServerUpdateResponse> =
            jsonHandler<DnsServerUpdateResponse>(clientOptions.jsonMapper)

        override fun update(
            params: DnsServerUpdateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<DnsServerUpdateResponse>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("id", params.id().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.PATCH)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("dns_servers", params._pathParam(0))
                    .body(json(clientOptions.jsonMapper, params._body()))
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
                            .use { updateHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val listHandler: Handler<DnsServerListPageResponse> =
            jsonHandler<DnsServerListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: DnsServerListParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<DnsServerListPageAsync>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("dns_servers")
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
                            .use { listHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                            .let {
                                DnsServerListPageAsync.builder()
                                    .service(DnsServerServiceAsyncImpl(clientOptions))
                                    .streamHandlerExecutor(clientOptions.streamHandlerExecutor)
                                    .params(params)
                                    .response(it)
                                    .build()
                            }
                    }
                }
        }

        private val deleteHandler: Handler<DnsServerDeleteResponse> =
            jsonHandler<DnsServerDeleteResponse>(clientOptions.jsonMapper)

        override fun delete(
            params: DnsServerDeleteParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<DnsServerDeleteResponse>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("id", params.id().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("dns_servers", params._pathParam(0))
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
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
                            .use { deleteHandler.handle(it) }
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
