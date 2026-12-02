// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.ai.sandboxes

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
import com.telnyx.sdk.models.ai.sandboxes.execs.ExecCreateParams
import com.telnyx.sdk.models.ai.sandboxes.execs.ExecKillParams
import com.telnyx.sdk.models.ai.sandboxes.execs.ExecListPage
import com.telnyx.sdk.models.ai.sandboxes.execs.ExecListPageResponse
import com.telnyx.sdk.models.ai.sandboxes.execs.ExecListParams
import com.telnyx.sdk.models.ai.sandboxes.execs.ExecRespData
import com.telnyx.sdk.models.ai.sandboxes.execs.ExecRetrieveParams
import com.telnyx.sdk.services.blocking.ai.sandboxes.execs.StdinService
import com.telnyx.sdk.services.blocking.ai.sandboxes.execs.StdinServiceImpl
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

/** Run commands in a running sandbox. */
class ExecServiceImpl internal constructor(private val clientOptions: ClientOptions) : ExecService {

    private val withRawResponse: ExecService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val stdin: StdinService by lazy { StdinServiceImpl(clientOptions) }

    override fun withRawResponse(): ExecService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): ExecService =
        ExecServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    /** Run commands in a running sandbox. */
    override fun stdin(): StdinService = stdin

    override fun create(params: ExecCreateParams, requestOptions: RequestOptions): ExecRespData =
        // post /ai/sandboxes/{sandbox_id}/execs
        withRawResponse().create(params, requestOptions).parse()

    override fun retrieve(
        params: ExecRetrieveParams,
        requestOptions: RequestOptions,
    ): ExecRespData =
        // get /ai/sandboxes/{sandbox_id}/execs/{exec_id}
        withRawResponse().retrieve(params, requestOptions).parse()

    override fun list(params: ExecListParams, requestOptions: RequestOptions): ExecListPage =
        // get /ai/sandboxes/{sandbox_id}/execs
        withRawResponse().list(params, requestOptions).parse()

    override fun kill(params: ExecKillParams, requestOptions: RequestOptions): ExecRespData =
        // post /ai/sandboxes/{sandbox_id}/execs/{exec_id}/kill
        withRawResponse().kill(params, requestOptions).parse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        ExecService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val stdin: StdinService.WithRawResponse by lazy {
            StdinServiceImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ExecService.WithRawResponse =
            ExecServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        /** Run commands in a running sandbox. */
        override fun stdin(): StdinService.WithRawResponse = stdin

        private val createHandler: Handler<ExecRespData> =
            jsonHandler<ExecRespData>(clientOptions.jsonMapper)

        override fun create(
            params: ExecCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ExecRespData> {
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

        private val retrieveHandler: Handler<ExecRespData> =
            jsonHandler<ExecRespData>(clientOptions.jsonMapper)

        override fun retrieve(
            params: ExecRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ExecRespData> {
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

        private val listHandler: Handler<ExecListPageResponse> =
            jsonHandler<ExecListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: ExecListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ExecListPage> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("sandboxId", params.sandboxId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("ai", "sandboxes", params._pathParam(0), "execs")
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
                        ExecListPage.builder()
                            .service(ExecServiceImpl(clientOptions))
                            .params(params)
                            .response(it)
                            .build()
                    }
            }
        }

        private val killHandler: Handler<ExecRespData> =
            jsonHandler<ExecRespData>(clientOptions.jsonMapper)

        override fun kill(
            params: ExecKillParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ExecRespData> {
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
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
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
