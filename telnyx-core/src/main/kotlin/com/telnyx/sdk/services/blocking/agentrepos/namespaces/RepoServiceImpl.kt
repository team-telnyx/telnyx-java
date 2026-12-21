// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.agentrepos.namespaces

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
import com.telnyx.sdk.services.blocking.agentrepos.namespaces.repos.BranchService
import com.telnyx.sdk.services.blocking.agentrepos.namespaces.repos.BranchServiceImpl
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class RepoServiceImpl internal constructor(private val clientOptions: ClientOptions) : RepoService {

    private val withRawResponse: RepoService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val branches: BranchService by lazy { BranchServiceImpl(clientOptions) }

    override fun withRawResponse(): RepoService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): RepoService =
        RepoServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    /** Write commits and manage branches over REST. */
    override fun branches(): BranchService = branches

    override fun create(
        params: RepoCreateParams,
        requestOptions: RequestOptions,
    ): RepoCreateResponse =
        // post /agent_repos/namespaces/{namespace}/repos
        withRawResponse().create(params, requestOptions).parse()

    override fun retrieve(
        params: RepoRetrieveParams,
        requestOptions: RequestOptions,
    ): RepoRetrieveResponse =
        // get /agent_repos/namespaces/{namespace}/repos/{name}
        withRawResponse().retrieve(params, requestOptions).parse()

    override fun update(
        params: RepoUpdateParams,
        requestOptions: RequestOptions,
    ): RepoUpdateResponse =
        // patch /agent_repos/namespaces/{namespace}/repos/{name}
        withRawResponse().update(params, requestOptions).parse()

    override fun list(params: RepoListParams, requestOptions: RequestOptions): RepoListResponse =
        // get /agent_repos/namespaces/{namespace}/repos
        withRawResponse().list(params, requestOptions).parse()

    override fun delete(
        params: RepoDeleteParams,
        requestOptions: RequestOptions,
    ): RepoDeleteResponse =
        // delete /agent_repos/namespaces/{namespace}/repos/{name}
        withRawResponse().delete(params, requestOptions).parse()

    override fun commits(
        params: RepoCommitsParams,
        requestOptions: RequestOptions,
    ): RepoCommitsResponse =
        // post /agent_repos/namespaces/{namespace}/repos/{name}/commits
        withRawResponse().commits(params, requestOptions).parse()

    override fun compact(
        params: RepoCompactParams,
        requestOptions: RequestOptions,
    ): RepoCompactResponse =
        // post /agent_repos/namespaces/{namespace}/repos/{name}/compact
        withRawResponse().compact(params, requestOptions).parse()

    override fun fork(params: RepoForkParams, requestOptions: RequestOptions): RepoForkResponse =
        // post /agent_repos/namespaces/{namespace}/repos/{name}/fork
        withRawResponse().fork(params, requestOptions).parse()

    override fun import_(
        params: RepoImportParams,
        requestOptions: RequestOptions,
    ): RepoImportResponse =
        // post /agent_repos/namespaces/{namespace}/repos/{name}/import
        withRawResponse().import_(params, requestOptions).parse()

    override fun retrieveBlob(
        params: RepoRetrieveBlobParams,
        requestOptions: RequestOptions,
    ): HttpResponse =
        // get /agent_repos/namespaces/{namespace}/repos/{name}/blob/{hash}
        withRawResponse().retrieveBlob(params, requestOptions)

    override fun retrieveFile(
        params: RepoRetrieveFileParams,
        requestOptions: RequestOptions,
    ): HttpResponse =
        // get /agent_repos/namespaces/{namespace}/repos/{name}/file
        withRawResponse().retrieveFile(params, requestOptions)

    override fun retrieveGet(
        params: RepoRetrieveGetParams,
        requestOptions: RequestOptions,
    ): RepoRetrieveGetResponse =
        // get /agent_repos/namespaces/{namespace}/repos/{name}/commit/{hash}
        withRawResponse().retrieveGet(params, requestOptions).parse()

    override fun retrieveGet3(
        params: RepoRetrieveGet3Params,
        requestOptions: RequestOptions,
    ): RepoRetrieveGet3Response =
        // get /agent_repos/namespaces/{namespace}/repos/{name}/tree/{hash}
        withRawResponse().retrieveGet3(params, requestOptions).parse()

    override fun retrieveLog(
        params: RepoRetrieveLogParams,
        requestOptions: RequestOptions,
    ): RepoRetrieveLogResponse =
        // get /agent_repos/namespaces/{namespace}/repos/{name}/log
        withRawResponse().retrieveLog(params, requestOptions).parse()

    override fun retrieveRaw(
        params: RepoRetrieveRawParams,
        requestOptions: RequestOptions,
    ): HttpResponse =
        // get /agent_repos/namespaces/{namespace}/repos/{name}/raw/{ref}/{path}
        withRawResponse().retrieveRaw(params, requestOptions)

    override fun retrieveRefs(
        params: RepoRetrieveRefsParams,
        requestOptions: RequestOptions,
    ): RepoRetrieveRefsResponse =
        // get /agent_repos/namespaces/{namespace}/repos/{name}/refs
        withRawResponse().retrieveRefs(params, requestOptions).parse()

    override fun retrieveTokens(
        params: RepoRetrieveTokensParams,
        requestOptions: RequestOptions,
    ): RepoRetrieveTokensResponse =
        // get /agent_repos/namespaces/{namespace}/repos/{name}/tokens
        withRawResponse().retrieveTokens(params, requestOptions).parse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        RepoService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val branches: BranchService.WithRawResponse by lazy {
            BranchServiceImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): RepoService.WithRawResponse =
            RepoServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        /** Write commits and manage branches over REST. */
        override fun branches(): BranchService.WithRawResponse = branches

        private val createHandler: Handler<RepoCreateResponse> =
            jsonHandler<RepoCreateResponse>(clientOptions.jsonMapper)

        override fun create(
            params: RepoCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<RepoCreateResponse> {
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

        private val retrieveHandler: Handler<RepoRetrieveResponse> =
            jsonHandler<RepoRetrieveResponse>(clientOptions.jsonMapper)

        override fun retrieve(
            params: RepoRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<RepoRetrieveResponse> {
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

        private val updateHandler: Handler<RepoUpdateResponse> =
            jsonHandler<RepoUpdateResponse>(clientOptions.jsonMapper)

        override fun update(
            params: RepoUpdateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<RepoUpdateResponse> {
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

        private val listHandler: Handler<RepoListResponse> =
            jsonHandler<RepoListResponse>(clientOptions.jsonMapper)

        override fun list(
            params: RepoListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<RepoListResponse> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("namespace", params.namespace().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("agent_repos", "namespaces", params._pathParam(0), "repos")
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

        private val deleteHandler: Handler<RepoDeleteResponse> =
            jsonHandler<RepoDeleteResponse>(clientOptions.jsonMapper)

        override fun delete(
            params: RepoDeleteParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<RepoDeleteResponse> {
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

        private val commitsHandler: Handler<RepoCommitsResponse> =
            jsonHandler<RepoCommitsResponse>(clientOptions.jsonMapper)

        override fun commits(
            params: RepoCommitsParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<RepoCommitsResponse> {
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
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { commitsHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val compactHandler: Handler<RepoCompactResponse> =
            jsonHandler<RepoCompactResponse>(clientOptions.jsonMapper)

        override fun compact(
            params: RepoCompactParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<RepoCompactResponse> {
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
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { compactHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val forkHandler: Handler<RepoForkResponse> =
            jsonHandler<RepoForkResponse>(clientOptions.jsonMapper)

        override fun fork(
            params: RepoForkParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<RepoForkResponse> {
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
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { forkHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val importHandler: Handler<RepoImportResponse> =
            jsonHandler<RepoImportResponse>(clientOptions.jsonMapper)

        override fun import_(
            params: RepoImportParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<RepoImportResponse> {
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
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { importHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        override fun retrieveBlob(
            params: RepoRetrieveBlobParams,
            requestOptions: RequestOptions,
        ): HttpResponse {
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
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response)
        }

        override fun retrieveFile(
            params: RepoRetrieveFileParams,
            requestOptions: RequestOptions,
        ): HttpResponse {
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
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response)
        }

        private val retrieveGetHandler: Handler<RepoRetrieveGetResponse> =
            jsonHandler<RepoRetrieveGetResponse>(clientOptions.jsonMapper)

        override fun retrieveGet(
            params: RepoRetrieveGetParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<RepoRetrieveGetResponse> {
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
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { retrieveGetHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val retrieveGet3Handler: Handler<RepoRetrieveGet3Response> =
            jsonHandler<RepoRetrieveGet3Response>(clientOptions.jsonMapper)

        override fun retrieveGet3(
            params: RepoRetrieveGet3Params,
            requestOptions: RequestOptions,
        ): HttpResponseFor<RepoRetrieveGet3Response> {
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
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { retrieveGet3Handler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val retrieveLogHandler: Handler<RepoRetrieveLogResponse> =
            jsonHandler<RepoRetrieveLogResponse>(clientOptions.jsonMapper)

        override fun retrieveLog(
            params: RepoRetrieveLogParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<RepoRetrieveLogResponse> {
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
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { retrieveLogHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        override fun retrieveRaw(
            params: RepoRetrieveRawParams,
            requestOptions: RequestOptions,
        ): HttpResponse {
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
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response)
        }

        private val retrieveRefsHandler: Handler<RepoRetrieveRefsResponse> =
            jsonHandler<RepoRetrieveRefsResponse>(clientOptions.jsonMapper)

        override fun retrieveRefs(
            params: RepoRetrieveRefsParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<RepoRetrieveRefsResponse> {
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
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { retrieveRefsHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val retrieveTokensHandler: Handler<RepoRetrieveTokensResponse> =
            jsonHandler<RepoRetrieveTokensResponse>(clientOptions.jsonMapper)

        override fun retrieveTokens(
            params: RepoRetrieveTokensParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<RepoRetrieveTokensResponse> {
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
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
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
