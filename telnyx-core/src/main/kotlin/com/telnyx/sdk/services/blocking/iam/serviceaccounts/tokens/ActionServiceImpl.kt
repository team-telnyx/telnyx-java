// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.iam.serviceaccounts.tokens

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
import com.telnyx.sdk.models.iam.serviceaccounts.tokens.IamServiceAccountTokenResponse
import com.telnyx.sdk.models.iam.serviceaccounts.tokens.actions.ActionActivateParams
import com.telnyx.sdk.models.iam.serviceaccounts.tokens.actions.ActionDeactivateParams
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

/** The credentials a service account authenticates with. */
class ActionServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    ActionService {

    private val withRawResponse: ActionService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): ActionService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): ActionService =
        ActionServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun activate(
        params: ActionActivateParams,
        requestOptions: RequestOptions,
    ): IamServiceAccountTokenResponse =
        // post /iam/service_accounts/{id}/tokens/{token_id}/actions/activate
        withRawResponse().activate(params, requestOptions).parse()

    override fun deactivate(
        params: ActionDeactivateParams,
        requestOptions: RequestOptions,
    ): IamServiceAccountTokenResponse =
        // post /iam/service_accounts/{id}/tokens/{token_id}/actions/deactivate
        withRawResponse().deactivate(params, requestOptions).parse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        ActionService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ActionService.WithRawResponse =
            ActionServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val activateHandler: Handler<IamServiceAccountTokenResponse> =
            jsonHandler<IamServiceAccountTokenResponse>(clientOptions.jsonMapper)

        override fun activate(
            params: ActionActivateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<IamServiceAccountTokenResponse> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("tokenId", params.tokenId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "iam",
                        "service_accounts",
                        params._pathParam(0),
                        "tokens",
                        params._pathParam(1),
                        "actions",
                        "activate",
                    )
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { activateHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val deactivateHandler: Handler<IamServiceAccountTokenResponse> =
            jsonHandler<IamServiceAccountTokenResponse>(clientOptions.jsonMapper)

        override fun deactivate(
            params: ActionDeactivateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<IamServiceAccountTokenResponse> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("tokenId", params.tokenId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "iam",
                        "service_accounts",
                        params._pathParam(0),
                        "tokens",
                        params._pathParam(1),
                        "actions",
                        "deactivate",
                    )
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { deactivateHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }
    }
}
