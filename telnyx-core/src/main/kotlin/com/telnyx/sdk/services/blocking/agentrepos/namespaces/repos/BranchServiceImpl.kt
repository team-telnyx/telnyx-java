// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.agentrepos.namespaces.repos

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
import com.telnyx.sdk.models.agentrepos.namespaces.repos.branches.BranchCreateParams
import com.telnyx.sdk.models.agentrepos.namespaces.repos.branches.BranchCreateResponse
import com.telnyx.sdk.models.agentrepos.namespaces.repos.branches.BranchDeleteParams
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

/** Write commits and manage branches over REST. */
class BranchServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    BranchService {

    private val withRawResponse: BranchService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): BranchService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): BranchService =
        BranchServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun create(
        params: BranchCreateParams,
        requestOptions: RequestOptions,
    ): BranchCreateResponse =
        // post /agent_repos/namespaces/{namespace}/repos/{name}/branches
        withRawResponse().create(params, requestOptions).parse()

    override fun delete(params: BranchDeleteParams, requestOptions: RequestOptions) {
        // delete /agent_repos/namespaces/{namespace}/repos/{name}/branches/{branch}
        withRawResponse().delete(params, requestOptions)
    }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        BranchService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): BranchService.WithRawResponse =
            BranchServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val createHandler: Handler<BranchCreateResponse> =
            jsonHandler<BranchCreateResponse>(clientOptions.jsonMapper)

        override fun create(
            params: BranchCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BranchCreateResponse> {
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
                        "branches",
                    )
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

        private val deleteHandler: Handler<Void?> = emptyHandler()

        override fun delete(
            params: BranchDeleteParams,
            requestOptions: RequestOptions,
        ): HttpResponse {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("branch", params.branch().getOrNull())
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
                        "branches",
                        params._pathParam(2),
                    )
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
