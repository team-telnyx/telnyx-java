// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.ai.sandboxes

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
import com.telnyx.sdk.models.ai.sandboxes.execs.ExecCreateParams
import com.telnyx.sdk.models.ai.sandboxes.execs.ExecKillParams
import com.telnyx.sdk.models.ai.sandboxes.execs.ExecListPageAsync
import com.telnyx.sdk.models.ai.sandboxes.execs.ExecListPageResponse
import com.telnyx.sdk.models.ai.sandboxes.execs.ExecListParams
import com.telnyx.sdk.models.ai.sandboxes.execs.ExecRespData
import com.telnyx.sdk.models.ai.sandboxes.execs.ExecRetrieveParams
import com.telnyx.sdk.services.async.ai.sandboxes.execs.StdinServiceAsync
import com.telnyx.sdk.services.async.ai.sandboxes.execs.StdinServiceAsyncImpl
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

/** Run commands in a running sandbox. */
class ExecServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    ExecServiceAsync {

    private val withRawResponse: ExecServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val stdin: StdinServiceAsync by lazy { StdinServiceAsyncImpl(clientOptions) }

    override fun withRawResponse(): ExecServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): ExecServiceAsync =
        ExecServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    /** Run commands in a running sandbox. */
    override fun stdin(): StdinServiceAsync = stdin

    override fun create(
        params: ExecCreateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<ExecRespData> =
        // post /ai/sandboxes/{sandbox_id}/execs
        withRawResponse().create(params, requestOptions).mapCancellable { it.parse() }

    override fun retrieve(
        params: ExecRetrieveParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<ExecRespData> =
        // get /ai/sandboxes/{sandbox_id}/execs/{exec_id}
        withRawResponse().retrieve(params, requestOptions).mapCancellable { it.parse() }

    override fun list(
        params: ExecListParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<ExecListPageAsync> =
        // get /ai/sandboxes/{sandbox_id}/execs
        withRawResponse().list(params, requestOptions).mapCancellable { it.parse() }

    override fun kill(
        params: ExecKillParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<ExecRespData> =
        // post /ai/sandboxes/{sandbox_id}/execs/{exec_id}/kill
        withRawResponse().kill(params, requestOptions).mapCancellable { it.parse() }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        ExecServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val stdin: StdinServiceAsync.WithRawResponse by lazy {
            StdinServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ExecServiceAsync.WithRawResponse =
            ExecServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        /** Run commands in a running sandbox. */
        override fun stdin(): StdinServiceAsync.WithRawResponse = stdin

        private val createHandler: Handler<ExecRespData> =
            jsonHandler<ExecRespData>(clientOptions.jsonMapper)

        override fun create(
            params: ExecCreateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ExecRespData>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("sandboxId", params.sandboxId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("ai", "sandboxes", params._pathParam(0), "execs")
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

        private val retrieveHandler: Handler<ExecRespData> =
            jsonHandler<ExecRespData>(clientOptions.jsonMapper)

        override fun retrieve(
            params: ExecRetrieveParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ExecRespData>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("execId", params.execId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "ai",
                        "sandboxes",
                        params._pathParam(0),
                        "execs",
                        params._pathParam(1),
                    )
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

        private val listHandler: Handler<ExecListPageResponse> =
            jsonHandler<ExecListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: ExecListParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ExecListPageAsync>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("sandboxId", params.sandboxId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("ai", "sandboxes", params._pathParam(0), "execs")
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
                                ExecListPageAsync.builder()
                                    .service(ExecServiceAsyncImpl(clientOptions))
                                    .streamHandlerExecutor(clientOptions.streamHandlerExecutor)
                                    .params(params)
                                    .response(it)
                                    .build()
                            }
                    }
                }
        }

        private val killHandler: Handler<ExecRespData> =
            jsonHandler<ExecRespData>(clientOptions.jsonMapper)

        override fun kill(
            params: ExecKillParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ExecRespData>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("execId", params.execId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "ai",
                        "sandboxes",
                        params._pathParam(0),
                        "execs",
                        params._pathParam(1),
                        "kill",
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
                            .use { killHandler.handle(it) }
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
