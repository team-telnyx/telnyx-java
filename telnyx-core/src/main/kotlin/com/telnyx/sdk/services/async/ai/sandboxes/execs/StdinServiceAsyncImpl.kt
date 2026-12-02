// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.ai.sandboxes.execs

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
import com.telnyx.sdk.models.ai.sandboxes.execs.ExecRespData
import com.telnyx.sdk.models.ai.sandboxes.execs.stdin.StdinCloseParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

/** Run commands in a running sandbox. */
class StdinServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    StdinServiceAsync {

    private val withRawResponse: StdinServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): StdinServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): StdinServiceAsync =
        StdinServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun close(
        params: StdinCloseParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<ExecRespData> =
        // post /ai/sandboxes/{sandbox_id}/execs/{exec_id}/stdin/close
        withRawResponse().close(params, requestOptions).mapCancellable { it.parse() }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        StdinServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): StdinServiceAsync.WithRawResponse =
            StdinServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val closeHandler: Handler<ExecRespData> =
            jsonHandler<ExecRespData>(clientOptions.jsonMapper)

        override fun close(
            params: StdinCloseParams,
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
                        "stdin",
                        "close",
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
                            .use { closeHandler.handle(it) }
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
