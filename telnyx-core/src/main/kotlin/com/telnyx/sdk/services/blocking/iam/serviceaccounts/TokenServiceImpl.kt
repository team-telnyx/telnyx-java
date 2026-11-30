// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.iam.serviceaccounts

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
import com.telnyx.sdk.models.iam.serviceaccounts.tokens.TokenCreateParams
import com.telnyx.sdk.models.iam.serviceaccounts.tokens.TokenCreateResponse
import com.telnyx.sdk.models.iam.serviceaccounts.tokens.TokenDeleteParams
import com.telnyx.sdk.models.iam.serviceaccounts.tokens.TokenListPage
import com.telnyx.sdk.models.iam.serviceaccounts.tokens.TokenListPageResponse
import com.telnyx.sdk.models.iam.serviceaccounts.tokens.TokenListParams
import com.telnyx.sdk.models.iam.serviceaccounts.tokens.TokenRetrieveParams
import com.telnyx.sdk.models.iam.serviceaccounts.tokens.TokenUpdateParams
import com.telnyx.sdk.services.blocking.iam.serviceaccounts.tokens.ActionService
import com.telnyx.sdk.services.blocking.iam.serviceaccounts.tokens.ActionServiceImpl
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

/** The credentials a service account authenticates with. */
class TokenServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    TokenService {

    private val withRawResponse: TokenService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val actions: ActionService by lazy { ActionServiceImpl(clientOptions) }

    override fun withRawResponse(): TokenService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): TokenService =
        TokenServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    /** The credentials a service account authenticates with. */
    override fun actions(): ActionService = actions

    override fun create(
        params: TokenCreateParams,
        requestOptions: RequestOptions,
    ): TokenCreateResponse =
        // post /iam/service_accounts/{id}/tokens
        withRawResponse().create(params, requestOptions).parse()

    override fun retrieve(
        params: TokenRetrieveParams,
        requestOptions: RequestOptions,
    ): IamServiceAccountTokenResponse =
        // get /iam/service_accounts/{id}/tokens/{token_id}
        withRawResponse().retrieve(params, requestOptions).parse()

    override fun update(
        params: TokenUpdateParams,
        requestOptions: RequestOptions,
    ): IamServiceAccountTokenResponse =
        // patch /iam/service_accounts/{id}/tokens/{token_id}
        withRawResponse().update(params, requestOptions).parse()

    override fun list(params: TokenListParams, requestOptions: RequestOptions): TokenListPage =
        // get /iam/service_accounts/{id}/tokens
        withRawResponse().list(params, requestOptions).parse()

    override fun delete(
        params: TokenDeleteParams,
        requestOptions: RequestOptions,
    ): IamServiceAccountTokenResponse =
        // delete /iam/service_accounts/{id}/tokens/{token_id}
        withRawResponse().delete(params, requestOptions).parse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        TokenService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val actions: ActionService.WithRawResponse by lazy {
            ActionServiceImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): TokenService.WithRawResponse =
            TokenServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        /** The credentials a service account authenticates with. */
        override fun actions(): ActionService.WithRawResponse = actions

        private val createHandler: Handler<TokenCreateResponse> =
            jsonHandler<TokenCreateResponse>(clientOptions.jsonMapper)

        override fun create(
            params: TokenCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<TokenCreateResponse> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("id", params.id().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("iam", "service_accounts", params._pathParam(0), "tokens")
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

        private val retrieveHandler: Handler<IamServiceAccountTokenResponse> =
            jsonHandler<IamServiceAccountTokenResponse>(clientOptions.jsonMapper)

        override fun retrieve(
            params: TokenRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<IamServiceAccountTokenResponse> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("tokenId", params.tokenId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "iam",
                        "service_accounts",
                        params._pathParam(0),
                        "tokens",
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

        private val updateHandler: Handler<IamServiceAccountTokenResponse> =
            jsonHandler<IamServiceAccountTokenResponse>(clientOptions.jsonMapper)

        override fun update(
            params: TokenUpdateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<IamServiceAccountTokenResponse> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("tokenId", params.tokenId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.PATCH)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "iam",
                        "service_accounts",
                        params._pathParam(0),
                        "tokens",
                        params._pathParam(1),
                    )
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

        private val listHandler: Handler<TokenListPageResponse> =
            jsonHandler<TokenListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: TokenListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<TokenListPage> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("id", params.id().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("iam", "service_accounts", params._pathParam(0), "tokens")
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
                        TokenListPage.builder()
                            .service(TokenServiceImpl(clientOptions))
                            .params(params)
                            .response(it)
                            .build()
                    }
            }
        }

        private val deleteHandler: Handler<IamServiceAccountTokenResponse> =
            jsonHandler<IamServiceAccountTokenResponse>(clientOptions.jsonMapper)

        override fun delete(
            params: TokenDeleteParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<IamServiceAccountTokenResponse> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("tokenId", params.tokenId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "iam",
                        "service_accounts",
                        params._pathParam(0),
                        "tokens",
                        params._pathParam(1),
                    )
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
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
