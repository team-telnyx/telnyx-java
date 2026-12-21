// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.agentrepos

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.core.handlers.emptyHandler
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
import com.telnyx.sdk.models.agentrepos.namespaces.NamespaceCreateParams
import com.telnyx.sdk.models.agentrepos.namespaces.NamespaceCreateResponse
import com.telnyx.sdk.models.agentrepos.namespaces.NamespaceDeleteParams
import com.telnyx.sdk.models.agentrepos.namespaces.NamespaceListParams
import com.telnyx.sdk.models.agentrepos.namespaces.NamespaceListResponse
import com.telnyx.sdk.models.agentrepos.namespaces.NamespaceRetrieveParams
import com.telnyx.sdk.models.agentrepos.namespaces.NamespaceRetrieveResponse
import com.telnyx.sdk.services.blocking.agentrepos.namespaces.RepoService
import com.telnyx.sdk.services.blocking.agentrepos.namespaces.RepoServiceImpl
import com.telnyx.sdk.services.blocking.agentrepos.namespaces.TokenService
import com.telnyx.sdk.services.blocking.agentrepos.namespaces.TokenServiceImpl
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

/** Groups of repositories in an organization. */
class NamespaceServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    NamespaceService {

    private val withRawResponse: NamespaceService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val repos: RepoService by lazy { RepoServiceImpl(clientOptions) }

    private val tokens: TokenService by lazy { TokenServiceImpl(clientOptions) }

    override fun withRawResponse(): NamespaceService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): NamespaceService =
        NamespaceServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun repos(): RepoService = repos

    /** Per-repository Git credentials. */
    override fun tokens(): TokenService = tokens

    override fun create(
        params: NamespaceCreateParams,
        requestOptions: RequestOptions,
    ): NamespaceCreateResponse =
        // post /agent_repos/namespaces
        withRawResponse().create(params, requestOptions).parse()

    override fun retrieve(
        params: NamespaceRetrieveParams,
        requestOptions: RequestOptions,
    ): NamespaceRetrieveResponse =
        // get /agent_repos/namespaces/{namespace}
        withRawResponse().retrieve(params, requestOptions).parse()

    override fun list(
        params: NamespaceListParams,
        requestOptions: RequestOptions,
    ): NamespaceListResponse =
        // get /agent_repos/namespaces
        withRawResponse().list(params, requestOptions).parse()

    override fun delete(params: NamespaceDeleteParams, requestOptions: RequestOptions) {
        // delete /agent_repos/namespaces/{namespace}
        withRawResponse().delete(params, requestOptions)
    }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        NamespaceService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val repos: RepoService.WithRawResponse by lazy {
            RepoServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val tokens: TokenService.WithRawResponse by lazy {
            TokenServiceImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): NamespaceService.WithRawResponse =
            NamespaceServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun repos(): RepoService.WithRawResponse = repos

        /** Per-repository Git credentials. */
        override fun tokens(): TokenService.WithRawResponse = tokens

        private val createHandler: Handler<NamespaceCreateResponse> =
            jsonHandler<NamespaceCreateResponse>(clientOptions.jsonMapper)

        override fun create(
            params: NamespaceCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<NamespaceCreateResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("agent_repos", "namespaces")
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

        private val retrieveHandler: Handler<NamespaceRetrieveResponse> =
            jsonHandler<NamespaceRetrieveResponse>(clientOptions.jsonMapper)

        override fun retrieve(
            params: NamespaceRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<NamespaceRetrieveResponse> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("namespace", params.namespace().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("agent_repos", "namespaces", params._pathParam(0))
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

        private val listHandler: Handler<NamespaceListResponse> =
            jsonHandler<NamespaceListResponse>(clientOptions.jsonMapper)

        override fun list(
            params: NamespaceListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<NamespaceListResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("agent_repos", "namespaces")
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
            }
        }

        private val deleteHandler: Handler<Void?> = emptyHandler()

        override fun delete(
            params: NamespaceDeleteParams,
            requestOptions: RequestOptions,
        ): HttpResponse {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("namespace", params.namespace().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("agent_repos", "namespaces", params._pathParam(0))
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response.use { deleteHandler.handle(it) }
            }
        }
    }
}
