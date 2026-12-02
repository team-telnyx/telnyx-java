// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.ai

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
import com.telnyx.sdk.models.ai.sandboxes.SandboxCreateParams
import com.telnyx.sdk.models.ai.sandboxes.SandboxListPageAsync
import com.telnyx.sdk.models.ai.sandboxes.SandboxListPageResponse
import com.telnyx.sdk.models.ai.sandboxes.SandboxListParams
import com.telnyx.sdk.models.ai.sandboxes.SandboxRespData
import com.telnyx.sdk.models.ai.sandboxes.SandboxRetrieveLogsParams
import com.telnyx.sdk.models.ai.sandboxes.SandboxRetrieveLogsResponse
import com.telnyx.sdk.models.ai.sandboxes.SandboxRetrieveMetricsParams
import com.telnyx.sdk.models.ai.sandboxes.SandboxRetrieveMetricsResponse
import com.telnyx.sdk.models.ai.sandboxes.SandboxRetrieveParams
import com.telnyx.sdk.models.ai.sandboxes.SandboxRetrieveWaitParams
import com.telnyx.sdk.models.ai.sandboxes.SandboxTerminateParams
import com.telnyx.sdk.models.ai.sandboxes.SandboxUpdateParams
import com.telnyx.sdk.services.async.ai.sandboxes.ExecServiceAsync
import com.telnyx.sdk.services.async.ai.sandboxes.ExecServiceAsyncImpl
import com.telnyx.sdk.services.async.ai.sandboxes.FileServiceAsync
import com.telnyx.sdk.services.async.ai.sandboxes.FileServiceAsyncImpl
import com.telnyx.sdk.services.async.ai.sandboxes.StdinServiceAsync
import com.telnyx.sdk.services.async.ai.sandboxes.StdinServiceAsyncImpl
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class SandboxServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    SandboxServiceAsync {

    private val withRawResponse: SandboxServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val execs: ExecServiceAsync by lazy { ExecServiceAsyncImpl(clientOptions) }

    private val files: FileServiceAsync by lazy { FileServiceAsyncImpl(clientOptions) }

    private val stdin: StdinServiceAsync by lazy { StdinServiceAsyncImpl(clientOptions) }

    override fun withRawResponse(): SandboxServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): SandboxServiceAsync =
        SandboxServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    /** Run commands in a running sandbox. */
    override fun execs(): ExecServiceAsync = execs

    /** Read, write, list and delete files inside a running sandbox. */
    override fun files(): FileServiceAsync = files

    /** Create, find, wait for, tag and terminate sandboxes, and close the main process's stdin. */
    override fun stdin(): StdinServiceAsync = stdin

    override fun create(
        params: SandboxCreateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<SandboxRespData> =
        // post /ai/sandboxes
        withRawResponse().create(params, requestOptions).mapCancellable { it.parse() }

    override fun retrieve(
        params: SandboxRetrieveParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<SandboxRespData> =
        // get /ai/sandboxes/{sandbox_id}
        withRawResponse().retrieve(params, requestOptions).mapCancellable { it.parse() }

    override fun update(
        params: SandboxUpdateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<SandboxRespData> =
        // patch /ai/sandboxes/{sandbox_id}
        withRawResponse().update(params, requestOptions).mapCancellable { it.parse() }

    override fun list(
        params: SandboxListParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<SandboxListPageAsync> =
        // get /ai/sandboxes
        withRawResponse().list(params, requestOptions).mapCancellable { it.parse() }

    override fun retrieveLogs(
        params: SandboxRetrieveLogsParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<SandboxRetrieveLogsResponse> =
        // get /ai/sandboxes/{sandbox_id}/logs
        withRawResponse().retrieveLogs(params, requestOptions).mapCancellable { it.parse() }

    override fun retrieveMetrics(
        params: SandboxRetrieveMetricsParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<SandboxRetrieveMetricsResponse> =
        // get /ai/sandboxes/{sandbox_id}/metrics
        withRawResponse().retrieveMetrics(params, requestOptions).mapCancellable { it.parse() }

    override fun retrieveWait(
        params: SandboxRetrieveWaitParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<SandboxRespData> =
        // get /ai/sandboxes/{sandbox_id}/wait
        withRawResponse().retrieveWait(params, requestOptions).mapCancellable { it.parse() }

    override fun terminate(
        params: SandboxTerminateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<SandboxRespData> =
        // post /ai/sandboxes/{sandbox_id}/terminate
        withRawResponse().terminate(params, requestOptions).mapCancellable { it.parse() }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        SandboxServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val execs: ExecServiceAsync.WithRawResponse by lazy {
            ExecServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val files: FileServiceAsync.WithRawResponse by lazy {
            FileServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val stdin: StdinServiceAsync.WithRawResponse by lazy {
            StdinServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): SandboxServiceAsync.WithRawResponse =
            SandboxServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        /** Run commands in a running sandbox. */
        override fun execs(): ExecServiceAsync.WithRawResponse = execs

        /** Read, write, list and delete files inside a running sandbox. */
        override fun files(): FileServiceAsync.WithRawResponse = files

        /**
         * Create, find, wait for, tag and terminate sandboxes, and close the main process's stdin.
         */
        override fun stdin(): StdinServiceAsync.WithRawResponse = stdin

        private val createHandler: Handler<SandboxRespData> =
            jsonHandler<SandboxRespData>(clientOptions.jsonMapper)

        override fun create(
            params: SandboxCreateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<SandboxRespData>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("ai", "sandboxes")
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

        private val retrieveHandler: Handler<SandboxRespData> =
            jsonHandler<SandboxRespData>(clientOptions.jsonMapper)

        override fun retrieve(
            params: SandboxRetrieveParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<SandboxRespData>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("sandboxId", params.sandboxId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("ai", "sandboxes", params._pathParam(0))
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

        private val updateHandler: Handler<SandboxRespData> =
            jsonHandler<SandboxRespData>(clientOptions.jsonMapper)

        override fun update(
            params: SandboxUpdateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<SandboxRespData>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("sandboxId", params.sandboxId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.PATCH)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("ai", "sandboxes", params._pathParam(0))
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

        private val listHandler: Handler<SandboxListPageResponse> =
            jsonHandler<SandboxListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: SandboxListParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<SandboxListPageAsync>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("ai", "sandboxes")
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
                                SandboxListPageAsync.builder()
                                    .service(SandboxServiceAsyncImpl(clientOptions))
                                    .streamHandlerExecutor(clientOptions.streamHandlerExecutor)
                                    .params(params)
                                    .response(it)
                                    .build()
                            }
                    }
                }
        }

        private val retrieveLogsHandler: Handler<SandboxRetrieveLogsResponse> =
            jsonHandler<SandboxRetrieveLogsResponse>(clientOptions.jsonMapper)

        override fun retrieveLogs(
            params: SandboxRetrieveLogsParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<SandboxRetrieveLogsResponse>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("sandboxId", params.sandboxId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("ai", "sandboxes", params._pathParam(0), "logs")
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
                            .use { retrieveLogsHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val retrieveMetricsHandler: Handler<SandboxRetrieveMetricsResponse> =
            jsonHandler<SandboxRetrieveMetricsResponse>(clientOptions.jsonMapper)

        override fun retrieveMetrics(
            params: SandboxRetrieveMetricsParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<SandboxRetrieveMetricsResponse>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("sandboxId", params.sandboxId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("ai", "sandboxes", params._pathParam(0), "metrics")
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
                            .use { retrieveMetricsHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val retrieveWaitHandler: Handler<SandboxRespData> =
            jsonHandler<SandboxRespData>(clientOptions.jsonMapper)

        override fun retrieveWait(
            params: SandboxRetrieveWaitParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<SandboxRespData>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("sandboxId", params.sandboxId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("ai", "sandboxes", params._pathParam(0), "wait")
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
                            .use { retrieveWaitHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val terminateHandler: Handler<SandboxRespData> =
            jsonHandler<SandboxRespData>(clientOptions.jsonMapper)

        override fun terminate(
            params: SandboxTerminateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<SandboxRespData>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("sandboxId", params.sandboxId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("ai", "sandboxes", params._pathParam(0), "terminate")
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
                            .use { terminateHandler.handle(it) }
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
