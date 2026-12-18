// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.agentrepos.namespaces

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
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoCommitsParams
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoCommitsResponse
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoCompactParams
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoCompactResponse
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoCreateParams
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoCreateResponse
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoDeleteParams
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoDeleteResponse
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoForkParams
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoForkResponse
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoImportParams
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoImportResponse
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoListParams
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoListResponse
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoRetrieveBlobParams
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoRetrieveFileParams
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoRetrieveGet3Params
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoRetrieveGet3Response
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoRetrieveGetParams
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoRetrieveGetResponse
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoRetrieveLogParams
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoRetrieveLogResponse
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoRetrieveParams
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoRetrieveRawParams
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoRetrieveRefsParams
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoRetrieveRefsResponse
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoRetrieveResponse
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoRetrieveTokensParams
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoRetrieveTokensResponse
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoUpdateParams
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoUpdateResponse
import com.telnyx.sdk.services.async.agentrepos.namespaces.repos.BranchServiceAsync
import com.telnyx.sdk.services.async.agentrepos.namespaces.repos.BranchServiceAsyncImpl
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class RepoServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    RepoServiceAsync {

    private val withRawResponse: RepoServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val branches: BranchServiceAsync by lazy { BranchServiceAsyncImpl(clientOptions) }

    override fun withRawResponse(): RepoServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): RepoServiceAsync =
        RepoServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    /** Write commits and manage branches over REST. */
    override fun branches(): BranchServiceAsync = branches

    override fun create(
        params: RepoCreateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<RepoCreateResponse> =
        // post /agent_repos/namespaces/{namespace}/repos
        withRawResponse().create(params, requestOptions).mapCancellable { it.parse() }

    override fun retrieve(
        params: RepoRetrieveParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<RepoRetrieveResponse> =
        // get /agent_repos/namespaces/{namespace}/repos/{name}
        withRawResponse().retrieve(params, requestOptions).mapCancellable { it.parse() }

    override fun update(
        params: RepoUpdateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<RepoUpdateResponse> =
        // patch /agent_repos/namespaces/{namespace}/repos/{name}
        withRawResponse().update(params, requestOptions).mapCancellable { it.parse() }

    override fun list(
        params: RepoListParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<RepoListResponse> =
        // get /agent_repos/namespaces/{namespace}/repos
        withRawResponse().list(params, requestOptions).mapCancellable { it.parse() }

    override fun delete(
        params: RepoDeleteParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<RepoDeleteResponse> =
        // delete /agent_repos/namespaces/{namespace}/repos/{name}
        withRawResponse().delete(params, requestOptions).mapCancellable { it.parse() }

    override fun commits(
        params: RepoCommitsParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<RepoCommitsResponse> =
        // post /agent_repos/namespaces/{namespace}/repos/{name}/commits
        withRawResponse().commits(params, requestOptions).mapCancellable { it.parse() }

    override fun compact(
        params: RepoCompactParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<RepoCompactResponse> =
        // post /agent_repos/namespaces/{namespace}/repos/{name}/compact
        withRawResponse().compact(params, requestOptions).mapCancellable { it.parse() }

    override fun fork(
        params: RepoForkParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<RepoForkResponse> =
        // post /agent_repos/namespaces/{namespace}/repos/{name}/fork
        withRawResponse().fork(params, requestOptions).mapCancellable { it.parse() }

    override fun import_(
        params: RepoImportParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<RepoImportResponse> =
        // post /agent_repos/namespaces/{namespace}/repos/{name}/import
        withRawResponse().import_(params, requestOptions).mapCancellable { it.parse() }

    override fun retrieveBlob(
        params: RepoRetrieveBlobParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<HttpResponse> =
        // get /agent_repos/namespaces/{namespace}/repos/{name}/blob/{hash}
        withRawResponse().retrieveBlob(params, requestOptions)

    override fun retrieveFile(
        params: RepoRetrieveFileParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<HttpResponse> =
        // get /agent_repos/namespaces/{namespace}/repos/{name}/file
        withRawResponse().retrieveFile(params, requestOptions)

    override fun retrieveGet(
        params: RepoRetrieveGetParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<RepoRetrieveGetResponse> =
        // get /agent_repos/namespaces/{namespace}/repos/{name}/commit/{hash}
        withRawResponse().retrieveGet(params, requestOptions).mapCancellable { it.parse() }

    override fun retrieveGet3(
        params: RepoRetrieveGet3Params,
        requestOptions: RequestOptions,
    ): CompletableFuture<RepoRetrieveGet3Response> =
        // get /agent_repos/namespaces/{namespace}/repos/{name}/tree/{hash}
        withRawResponse().retrieveGet3(params, requestOptions).mapCancellable { it.parse() }

    override fun retrieveLog(
        params: RepoRetrieveLogParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<RepoRetrieveLogResponse> =
        // get /agent_repos/namespaces/{namespace}/repos/{name}/log
        withRawResponse().retrieveLog(params, requestOptions).mapCancellable { it.parse() }

    override fun retrieveRaw(
        params: RepoRetrieveRawParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<HttpResponse> =
        // get /agent_repos/namespaces/{namespace}/repos/{name}/raw/{ref}/{path}
        withRawResponse().retrieveRaw(params, requestOptions)

    override fun retrieveRefs(
        params: RepoRetrieveRefsParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<RepoRetrieveRefsResponse> =
        // get /agent_repos/namespaces/{namespace}/repos/{name}/refs
        withRawResponse().retrieveRefs(params, requestOptions).mapCancellable { it.parse() }

    override fun retrieveTokens(
        params: RepoRetrieveTokensParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<RepoRetrieveTokensResponse> =
        // get /agent_repos/namespaces/{namespace}/repos/{name}/tokens
        withRawResponse().retrieveTokens(params, requestOptions).mapCancellable { it.parse() }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        RepoServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val branches: BranchServiceAsync.WithRawResponse by lazy {
            BranchServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): RepoServiceAsync.WithRawResponse =
            RepoServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        /** Write commits and manage branches over REST. */
        override fun branches(): BranchServiceAsync.WithRawResponse = branches

        private val createHandler: Handler<RepoCreateResponse> =
            jsonHandler<RepoCreateResponse>(clientOptions.jsonMapper)

        override fun create(
            params: RepoCreateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<RepoCreateResponse>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("namespace", params.namespace().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("agent_repos", "namespaces", params._pathParam(0), "repos")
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

        private val retrieveHandler: Handler<RepoRetrieveResponse> =
            jsonHandler<RepoRetrieveResponse>(clientOptions.jsonMapper)

        override fun retrieve(
            params: RepoRetrieveParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<RepoRetrieveResponse>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("name", params.name().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "agent_repos",
                        "namespaces",
                        params._pathParam(0),
                        "repos",
                        params._pathParam(1),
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
                            .use { retrieveHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val updateHandler: Handler<RepoUpdateResponse> =
            jsonHandler<RepoUpdateResponse>(clientOptions.jsonMapper)

        override fun update(
            params: RepoUpdateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<RepoUpdateResponse>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("name", params.name().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.PATCH)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "agent_repos",
                        "namespaces",
                        params._pathParam(0),
                        "repos",
                        params._pathParam(1),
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
                            .use { updateHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val listHandler: Handler<RepoListResponse> =
            jsonHandler<RepoListResponse>(clientOptions.jsonMapper)

        override fun list(
            params: RepoListParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<RepoListResponse>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("namespace", params.namespace().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("agent_repos", "namespaces", params._pathParam(0), "repos")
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
                    }
                }
        }

        private val deleteHandler: Handler<RepoDeleteResponse> =
            jsonHandler<RepoDeleteResponse>(clientOptions.jsonMapper)

        override fun delete(
            params: RepoDeleteParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<RepoDeleteResponse>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("name", params.name().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "agent_repos",
                        "namespaces",
                        params._pathParam(0),
                        "repos",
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

        private val commitsHandler: Handler<RepoCommitsResponse> =
            jsonHandler<RepoCommitsResponse>(clientOptions.jsonMapper)

        override fun commits(
            params: RepoCommitsParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<RepoCommitsResponse>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("name", params.name().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "agent_repos",
                        "namespaces",
                        params._pathParam(0),
                        "repos",
                        params._pathParam(1),
                        "commits",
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
                            .use { commitsHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val compactHandler: Handler<RepoCompactResponse> =
            jsonHandler<RepoCompactResponse>(clientOptions.jsonMapper)

        override fun compact(
            params: RepoCompactParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<RepoCompactResponse>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("name", params.name().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "agent_repos",
                        "namespaces",
                        params._pathParam(0),
                        "repos",
                        params._pathParam(1),
                        "compact",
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
                            .use { compactHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val forkHandler: Handler<RepoForkResponse> =
            jsonHandler<RepoForkResponse>(clientOptions.jsonMapper)

        override fun fork(
            params: RepoForkParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<RepoForkResponse>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("pathName", params.pathName().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "agent_repos",
                        "namespaces",
                        params._pathParam(0),
                        "repos",
                        params._pathParam(1),
                        "fork",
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
                            .use { forkHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val importHandler: Handler<RepoImportResponse> =
            jsonHandler<RepoImportResponse>(clientOptions.jsonMapper)

        override fun import_(
            params: RepoImportParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<RepoImportResponse>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("name", params.name().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "agent_repos",
                        "namespaces",
                        params._pathParam(0),
                        "repos",
                        params._pathParam(1),
                        "import",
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
                            .use { importHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        override fun retrieveBlob(
            params: RepoRetrieveBlobParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponse> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("hash", params.hash().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "agent_repos",
                        "namespaces",
                        params._pathParam(0),
                        "repos",
                        params._pathParam(1),
                        "blob",
                        params._pathParam(2),
                    )
                    .putHeader("Accept", "application/octet-stream")
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .composeCancellableAsync {
                    clientOptions.httpClient.executeAsync(it, requestOptions).ownResponse()
                }
                .mapCancellable { response -> errorHandler.handle(response) }
        }

        override fun retrieveFile(
            params: RepoRetrieveFileParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponse> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("name", params.name().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "agent_repos",
                        "namespaces",
                        params._pathParam(0),
                        "repos",
                        params._pathParam(1),
                        "file",
                    )
                    .putHeader("Accept", "application/octet-stream")
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .composeCancellableAsync {
                    clientOptions.httpClient.executeAsync(it, requestOptions).ownResponse()
                }
                .mapCancellable { response -> errorHandler.handle(response) }
        }

        private val retrieveGetHandler: Handler<RepoRetrieveGetResponse> =
            jsonHandler<RepoRetrieveGetResponse>(clientOptions.jsonMapper)

        override fun retrieveGet(
            params: RepoRetrieveGetParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<RepoRetrieveGetResponse>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("hash", params.hash().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "agent_repos",
                        "namespaces",
                        params._pathParam(0),
                        "repos",
                        params._pathParam(1),
                        "commit",
                        params._pathParam(2),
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
                            .use { retrieveGetHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val retrieveGet3Handler: Handler<RepoRetrieveGet3Response> =
            jsonHandler<RepoRetrieveGet3Response>(clientOptions.jsonMapper)

        override fun retrieveGet3(
            params: RepoRetrieveGet3Params,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<RepoRetrieveGet3Response>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("hash", params.hash().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "agent_repos",
                        "namespaces",
                        params._pathParam(0),
                        "repos",
                        params._pathParam(1),
                        "tree",
                        params._pathParam(2),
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
                            .use { retrieveGet3Handler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val retrieveLogHandler: Handler<RepoRetrieveLogResponse> =
            jsonHandler<RepoRetrieveLogResponse>(clientOptions.jsonMapper)

        override fun retrieveLog(
            params: RepoRetrieveLogParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<RepoRetrieveLogResponse>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("name", params.name().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "agent_repos",
                        "namespaces",
                        params._pathParam(0),
                        "repos",
                        params._pathParam(1),
                        "log",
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
                            .use { retrieveLogHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        override fun retrieveRaw(
            params: RepoRetrieveRawParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponse> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("name", params.name().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "agent_repos",
                        "namespaces",
                        params._pathParam(0),
                        "repos",
                        params._pathParam(1),
                        "raw",
                        params._pathParam(2),
                        params._pathParam(3),
                    )
                    .putHeader("Accept", "*/*")
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .composeCancellableAsync {
                    clientOptions.httpClient.executeAsync(it, requestOptions).ownResponse()
                }
                .mapCancellable { response -> errorHandler.handle(response) }
        }

        private val retrieveRefsHandler: Handler<RepoRetrieveRefsResponse> =
            jsonHandler<RepoRetrieveRefsResponse>(clientOptions.jsonMapper)

        override fun retrieveRefs(
            params: RepoRetrieveRefsParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<RepoRetrieveRefsResponse>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("name", params.name().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "agent_repos",
                        "namespaces",
                        params._pathParam(0),
                        "repos",
                        params._pathParam(1),
                        "refs",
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
                            .use { retrieveRefsHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val retrieveTokensHandler: Handler<RepoRetrieveTokensResponse> =
            jsonHandler<RepoRetrieveTokensResponse>(clientOptions.jsonMapper)

        override fun retrieveTokens(
            params: RepoRetrieveTokensParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<RepoRetrieveTokensResponse>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("name", params.name().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "agent_repos",
                        "namespaces",
                        params._pathParam(0),
                        "repos",
                        params._pathParam(1),
                        "tokens",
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
                            .use { retrieveTokensHandler.handle(it) }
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
