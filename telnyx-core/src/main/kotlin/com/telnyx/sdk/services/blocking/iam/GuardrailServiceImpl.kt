// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.iam

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.handlers.emptyHandler
import com.telnyx.sdk.core.handlers.errorBodyHandler
import com.telnyx.sdk.core.handlers.errorHandler
import com.telnyx.sdk.core.http.HttpMethod
import com.telnyx.sdk.core.http.HttpRequest
import com.telnyx.sdk.core.http.HttpResponse
import com.telnyx.sdk.core.http.HttpResponse.Handler
import com.telnyx.sdk.core.http.json
import com.telnyx.sdk.core.http.parseable
import com.telnyx.sdk.core.prepare
import com.telnyx.sdk.models.iam.guardrail.GuardrailDeleteAllParams
import com.telnyx.sdk.services.blocking.iam.guardrail.StatementService
import com.telnyx.sdk.services.blocking.iam.guardrail.StatementServiceImpl
import java.util.function.Consumer

/**
 * Statements on the whole organization that every request must pass while IAM is enabled, the
 * owner's included.
 */
class GuardrailServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    GuardrailService {

    private val withRawResponse: GuardrailService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val statements: StatementService by lazy { StatementServiceImpl(clientOptions) }

    override fun withRawResponse(): GuardrailService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): GuardrailService =
        GuardrailServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    /**
     * Statements on the whole organization that every request must pass while IAM is enabled, the
     * owner's included.
     */
    override fun statements(): StatementService = statements

    override fun deleteAll(params: GuardrailDeleteAllParams, requestOptions: RequestOptions) {
        // delete /iam/guardrail
        withRawResponse().deleteAll(params, requestOptions)
    }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        GuardrailService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val statements: StatementService.WithRawResponse by lazy {
            StatementServiceImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): GuardrailService.WithRawResponse =
            GuardrailServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        /**
         * Statements on the whole organization that every request must pass while IAM is enabled,
         * the owner's included.
         */
        override fun statements(): StatementService.WithRawResponse = statements

        private val deleteAllHandler: Handler<Void?> = emptyHandler()

        override fun deleteAll(
            params: GuardrailDeleteAllParams,
            requestOptions: RequestOptions,
        ): HttpResponse {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("iam", "guardrail")
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response.use { deleteAllHandler.handle(it) }
            }
        }
    }
}
