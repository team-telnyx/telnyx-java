// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.ai.sandboxes.execs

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
import com.telnyx.sdk.models.ai.sandboxes.execs.ExecRespData
import com.telnyx.sdk.models.ai.sandboxes.execs.stdin.StdinCloseParams
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

/** Run commands in a running sandbox. */
class StdinServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    StdinService {

    private val withRawResponse: StdinService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): StdinService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): StdinService =
        StdinServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun close(params: StdinCloseParams, requestOptions: RequestOptions): ExecRespData =
        // post /ai/sandboxes/{sandbox_id}/execs/{exec_id}/stdin/close
        withRawResponse().close(params, requestOptions).parse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        StdinService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): StdinService.WithRawResponse =
            StdinServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val closeHandler: Handler<ExecRespData> =
            jsonHandler<ExecRespData>(clientOptions.jsonMapper)

        override fun close(
            params: StdinCloseParams,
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
                        "stdin",
                        "close",
                    )
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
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
