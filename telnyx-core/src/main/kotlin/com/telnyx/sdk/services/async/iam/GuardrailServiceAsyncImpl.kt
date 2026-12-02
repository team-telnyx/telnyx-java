// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.iam

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.composeCancellableAsync
import com.telnyx.sdk.core.handlers.emptyHandler
import com.telnyx.sdk.core.handlers.errorBodyHandler
import com.telnyx.sdk.core.handlers.errorHandler
import com.telnyx.sdk.core.http.HttpMethod
import com.telnyx.sdk.core.http.HttpRequest
import com.telnyx.sdk.core.http.HttpResponse
import com.telnyx.sdk.core.http.HttpResponse.Handler
import com.telnyx.sdk.core.http.json
import com.telnyx.sdk.core.http.parseable
import com.telnyx.sdk.core.mapCancellable
import com.telnyx.sdk.core.ownResponse
import com.telnyx.sdk.core.prepareAsync
import com.telnyx.sdk.models.iam.guardrail.GuardrailDeleteAllParams
import com.telnyx.sdk.services.async.iam.guardrail.StatementServiceAsync
import com.telnyx.sdk.services.async.iam.guardrail.StatementServiceAsyncImpl
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/**
 * Statements on the whole organization that every request must pass while IAM is enabled, the
 * owner's included.
 */
class GuardrailServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    GuardrailServiceAsync {

    private val withRawResponse: GuardrailServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val statements: StatementServiceAsync by lazy {
        StatementServiceAsyncImpl(clientOptions)
    }

    override fun withRawResponse(): GuardrailServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): GuardrailServiceAsync =
        GuardrailServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    /**
     * Statements on the whole organization that every request must pass while IAM is enabled, the
     * owner's included.
     */
    override fun statements(): StatementServiceAsync = statements

    override fun deleteAll(
        params: GuardrailDeleteAllParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<Void?> =
        // delete /iam/guardrail
        withRawResponse().deleteAll(params, requestOptions).mapCancellable { null }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        GuardrailServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val statements: StatementServiceAsync.WithRawResponse by lazy {
            StatementServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): GuardrailServiceAsync.WithRawResponse =
            GuardrailServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        /**
         * Statements on the whole organization that every request must pass while IAM is enabled,
         * the owner's included.
         */
        override fun statements(): StatementServiceAsync.WithRawResponse = statements

        private val deleteAllHandler: Handler<Void?> = emptyHandler()

        override fun deleteAll(
            params: GuardrailDeleteAllParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("iam", "guardrail")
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
                        response.use { deleteAllHandler.handle(it) }
                    }
                }
        }
    }
}
