// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.ai

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.checkRequired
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
import com.telnyx.sdk.models.ai.sandboxes.SandboxCreateParams
import com.telnyx.sdk.models.ai.sandboxes.SandboxListPage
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
import com.telnyx.sdk.services.blocking.ai.sandboxes.ExecService
import com.telnyx.sdk.services.blocking.ai.sandboxes.ExecServiceImpl
import com.telnyx.sdk.services.blocking.ai.sandboxes.FileService
import com.telnyx.sdk.services.blocking.ai.sandboxes.FileServiceImpl
import com.telnyx.sdk.services.blocking.ai.sandboxes.StdinService
import com.telnyx.sdk.services.blocking.ai.sandboxes.StdinServiceImpl
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class SandboxServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    SandboxService {

    private val withRawResponse: SandboxService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val execs: ExecService by lazy { ExecServiceImpl(clientOptions) }

    private val files: FileService by lazy { FileServiceImpl(clientOptions) }

    private val stdin: StdinService by lazy { StdinServiceImpl(clientOptions) }

    override fun withRawResponse(): SandboxService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): SandboxService =
        SandboxServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    /** Run commands in a running sandbox. */
    override fun execs(): ExecService = execs

    /** Read, write, list and delete files inside a running sandbox. */
    override fun files(): FileService = files

    /** Create, find, wait for, tag and terminate sandboxes, and close the main process's stdin. */
    override fun stdin(): StdinService = stdin

    override fun create(
        params: SandboxCreateParams,
        requestOptions: RequestOptions,
    ): SandboxRespData =
        // post /ai/sandboxes
        withRawResponse().create(params, requestOptions).parse()

    override fun retrieve(
        params: SandboxRetrieveParams,
        requestOptions: RequestOptions,
    ): SandboxRespData =
        // get /ai/sandboxes/{sandbox_id}
        withRawResponse().retrieve(params, requestOptions).parse()

    override fun update(
        params: SandboxUpdateParams,
        requestOptions: RequestOptions,
    ): SandboxRespData =
        // patch /ai/sandboxes/{sandbox_id}
        withRawResponse().update(params, requestOptions).parse()

    override fun list(params: SandboxListParams, requestOptions: RequestOptions): SandboxListPage =
        // get /ai/sandboxes
        withRawResponse().list(params, requestOptions).parse()

    override fun retrieveLogs(
        params: SandboxRetrieveLogsParams,
        requestOptions: RequestOptions,
    ): SandboxRetrieveLogsResponse =
        // get /ai/sandboxes/{sandbox_id}/logs
        withRawResponse().retrieveLogs(params, requestOptions).parse()

    override fun retrieveMetrics(
        params: SandboxRetrieveMetricsParams,
        requestOptions: RequestOptions,
    ): SandboxRetrieveMetricsResponse =
        // get /ai/sandboxes/{sandbox_id}/metrics
        withRawResponse().retrieveMetrics(params, requestOptions).parse()

    override fun retrieveWait(
        params: SandboxRetrieveWaitParams,
        requestOptions: RequestOptions,
    ): SandboxRespData =
        // get /ai/sandboxes/{sandbox_id}/wait
        withRawResponse().retrieveWait(params, requestOptions).parse()

    override fun terminate(
        params: SandboxTerminateParams,
        requestOptions: RequestOptions,
    ): SandboxRespData =
        // post /ai/sandboxes/{sandbox_id}/terminate
        withRawResponse().terminate(params, requestOptions).parse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        SandboxService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val execs: ExecService.WithRawResponse by lazy {
            ExecServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val files: FileService.WithRawResponse by lazy {
            FileServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val stdin: StdinService.WithRawResponse by lazy {
            StdinServiceImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): SandboxService.WithRawResponse =
            SandboxServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        /** Run commands in a running sandbox. */
        override fun execs(): ExecService.WithRawResponse = execs

        /** Read, write, list and delete files inside a running sandbox. */
        override fun files(): FileService.WithRawResponse = files

        /**
         * Create, find, wait for, tag and terminate sandboxes, and close the main process's stdin.
         */
        override fun stdin(): StdinService.WithRawResponse = stdin

        private val createHandler: Handler<SandboxRespData> =
            jsonHandler<SandboxRespData>(clientOptions.jsonMapper)

        override fun create(
            params: SandboxCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<SandboxRespData> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("ai", "sandboxes")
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

        private val retrieveHandler: Handler<SandboxRespData> =
            jsonHandler<SandboxRespData>(clientOptions.jsonMapper)

        override fun retrieve(
            params: SandboxRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<SandboxRespData> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("sandboxId", params.sandboxId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("ai", "sandboxes", params._pathParam(0))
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

        private val updateHandler: Handler<SandboxRespData> =
            jsonHandler<SandboxRespData>(clientOptions.jsonMapper)

        override fun update(
            params: SandboxUpdateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<SandboxRespData> {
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

        private val listHandler: Handler<SandboxListPageResponse> =
            jsonHandler<SandboxListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: SandboxListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<SandboxListPage> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("ai", "sandboxes")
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
                        SandboxListPage.builder()
                            .service(SandboxServiceImpl(clientOptions))
                            .params(params)
                            .response(it)
                            .build()
                    }
            }
        }

        private val retrieveLogsHandler: Handler<SandboxRetrieveLogsResponse> =
            jsonHandler<SandboxRetrieveLogsResponse>(clientOptions.jsonMapper)

        override fun retrieveLogs(
            params: SandboxRetrieveLogsParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<SandboxRetrieveLogsResponse> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("sandboxId", params.sandboxId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("ai", "sandboxes", params._pathParam(0), "logs")
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { retrieveLogsHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val retrieveMetricsHandler: Handler<SandboxRetrieveMetricsResponse> =
            jsonHandler<SandboxRetrieveMetricsResponse>(clientOptions.jsonMapper)

        override fun retrieveMetrics(
            params: SandboxRetrieveMetricsParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<SandboxRetrieveMetricsResponse> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("sandboxId", params.sandboxId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("ai", "sandboxes", params._pathParam(0), "metrics")
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { retrieveMetricsHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val retrieveWaitHandler: Handler<SandboxRespData> =
            jsonHandler<SandboxRespData>(clientOptions.jsonMapper)

        override fun retrieveWait(
            params: SandboxRetrieveWaitParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<SandboxRespData> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("sandboxId", params.sandboxId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("ai", "sandboxes", params._pathParam(0), "wait")
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { retrieveWaitHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val terminateHandler: Handler<SandboxRespData> =
            jsonHandler<SandboxRespData>(clientOptions.jsonMapper)

        override fun terminate(
            params: SandboxTerminateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<SandboxRespData> {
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
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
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
