// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.iam.serviceaccounts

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
import com.telnyx.sdk.models.iam.serviceaccounts.federatedcredentials.FederatedCredentialCreateParams
import com.telnyx.sdk.models.iam.serviceaccounts.federatedcredentials.FederatedCredentialDeleteParams
import com.telnyx.sdk.models.iam.serviceaccounts.federatedcredentials.FederatedCredentialListPageAsync
import com.telnyx.sdk.models.iam.serviceaccounts.federatedcredentials.FederatedCredentialListPageResponse
import com.telnyx.sdk.models.iam.serviceaccounts.federatedcredentials.FederatedCredentialListParams
import com.telnyx.sdk.models.iam.serviceaccounts.federatedcredentials.IamServiceAccountFederatedCredentialResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

/**
 * Which workloads outside Telnyx, such as a GitHub Actions workflow, act as a service account with
 * the token their own platform signs.
 */
class FederatedCredentialServiceAsyncImpl
internal constructor(private val clientOptions: ClientOptions) : FederatedCredentialServiceAsync {

    private val withRawResponse: FederatedCredentialServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): FederatedCredentialServiceAsync.WithRawResponse =
        withRawResponse

    override fun withOptions(
        modifier: Consumer<ClientOptions.Builder>
    ): FederatedCredentialServiceAsync =
        FederatedCredentialServiceAsyncImpl(
            clientOptions.toBuilder().apply(modifier::accept).build()
        )

    override fun create(
        params: FederatedCredentialCreateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<IamServiceAccountFederatedCredentialResponse> =
        // post /iam/service_accounts/{id}/federated_credentials
        withRawResponse().create(params, requestOptions).mapCancellable { it.parse() }

    override fun list(
        params: FederatedCredentialListParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<FederatedCredentialListPageAsync> =
        // get /iam/service_accounts/{id}/federated_credentials
        withRawResponse().list(params, requestOptions).mapCancellable { it.parse() }

    override fun delete(
        params: FederatedCredentialDeleteParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<IamServiceAccountFederatedCredentialResponse> =
        // delete /iam/service_accounts/{id}/federated_credentials/{credential_id}
        withRawResponse().delete(params, requestOptions).mapCancellable { it.parse() }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        FederatedCredentialServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): FederatedCredentialServiceAsync.WithRawResponse =
            FederatedCredentialServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val createHandler: Handler<IamServiceAccountFederatedCredentialResponse> =
            jsonHandler<IamServiceAccountFederatedCredentialResponse>(clientOptions.jsonMapper)

        override fun create(
            params: FederatedCredentialCreateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<IamServiceAccountFederatedCredentialResponse>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("id", params.id().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "iam",
                        "service_accounts",
                        params._pathParam(0),
                        "federated_credentials",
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
                            .use { createHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val listHandler: Handler<FederatedCredentialListPageResponse> =
            jsonHandler<FederatedCredentialListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: FederatedCredentialListParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<FederatedCredentialListPageAsync>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("id", params.id().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "iam",
                        "service_accounts",
                        params._pathParam(0),
                        "federated_credentials",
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
                            .use { listHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                            .let {
                                FederatedCredentialListPageAsync.builder()
                                    .service(FederatedCredentialServiceAsyncImpl(clientOptions))
                                    .streamHandlerExecutor(clientOptions.streamHandlerExecutor)
                                    .params(params)
                                    .response(it)
                                    .build()
                            }
                    }
                }
        }

        private val deleteHandler: Handler<IamServiceAccountFederatedCredentialResponse> =
            jsonHandler<IamServiceAccountFederatedCredentialResponse>(clientOptions.jsonMapper)

        override fun delete(
            params: FederatedCredentialDeleteParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<IamServiceAccountFederatedCredentialResponse>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("credentialId", params.credentialId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "iam",
                        "service_accounts",
                        params._pathParam(0),
                        "federated_credentials",
                        params._pathParam(1),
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
}
