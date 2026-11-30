// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.iam.apikeys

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
import com.telnyx.sdk.models.iam.apikeys.scopes.IamApiKeyScopeResponse
import com.telnyx.sdk.models.iam.apikeys.scopes.ScopeCreateParams
import com.telnyx.sdk.models.iam.apikeys.scopes.ScopeDeleteParams
import com.telnyx.sdk.models.iam.apikeys.scopes.ScopeListPageAsync
import com.telnyx.sdk.models.iam.apikeys.scopes.ScopeListPageResponse
import com.telnyx.sdk.models.iam.apikeys.scopes.ScopeListParams
import com.telnyx.sdk.models.iam.apikeys.scopes.ScopeUpdateParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

/** Statements on one API key that narrow what it may do. */
class ScopeServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    ScopeServiceAsync {

    private val withRawResponse: ScopeServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): ScopeServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): ScopeServiceAsync =
        ScopeServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun create(
        params: ScopeCreateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<IamApiKeyScopeResponse> =
        // post /iam/api_keys/{id}/scopes
        withRawResponse().create(params, requestOptions).mapCancellable { it.parse() }

    override fun update(
        params: ScopeUpdateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<IamApiKeyScopeResponse> =
        // put /iam/api_keys/{id}/scopes/{scope_id}
        withRawResponse().update(params, requestOptions).mapCancellable { it.parse() }

    override fun list(
        params: ScopeListParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<ScopeListPageAsync> =
        // get /iam/api_keys/{id}/scopes
        withRawResponse().list(params, requestOptions).mapCancellable { it.parse() }

    override fun delete(
        params: ScopeDeleteParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<IamApiKeyScopeResponse> =
        // delete /iam/api_keys/{id}/scopes/{scope_id}
        withRawResponse().delete(params, requestOptions).mapCancellable { it.parse() }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        ScopeServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ScopeServiceAsync.WithRawResponse =
            ScopeServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val createHandler: Handler<IamApiKeyScopeResponse> =
            jsonHandler<IamApiKeyScopeResponse>(clientOptions.jsonMapper)

        override fun create(
            params: ScopeCreateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<IamApiKeyScopeResponse>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("id", params.id().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("iam", "api_keys", params._pathParam(0), "scopes")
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

        private val updateHandler: Handler<IamApiKeyScopeResponse> =
            jsonHandler<IamApiKeyScopeResponse>(clientOptions.jsonMapper)

        override fun update(
            params: ScopeUpdateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<IamApiKeyScopeResponse>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("scopeId", params.scopeId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.PUT)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "iam",
                        "api_keys",
                        params._pathParam(0),
                        "scopes",
                        params._pathParam(1),
                    )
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

        private val listHandler: Handler<ScopeListPageResponse> =
            jsonHandler<ScopeListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: ScopeListParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ScopeListPageAsync>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("id", params.id().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("iam", "api_keys", params._pathParam(0), "scopes")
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
                                ScopeListPageAsync.builder()
                                    .service(ScopeServiceAsyncImpl(clientOptions))
                                    .streamHandlerExecutor(clientOptions.streamHandlerExecutor)
                                    .params(params)
                                    .response(it)
                                    .build()
                            }
                    }
                }
        }

        private val deleteHandler: Handler<IamApiKeyScopeResponse> =
            jsonHandler<IamApiKeyScopeResponse>(clientOptions.jsonMapper)

        override fun delete(
            params: ScopeDeleteParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<IamApiKeyScopeResponse>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("scopeId", params.scopeId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "iam",
                        "api_keys",
                        params._pathParam(0),
                        "scopes",
                        params._pathParam(1),
                    )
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
