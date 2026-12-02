// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.iam.roles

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
import com.telnyx.sdk.models.iam.roles.statements.IamRoleStatementResponse
import com.telnyx.sdk.models.iam.roles.statements.StatementCreateParams
import com.telnyx.sdk.models.iam.roles.statements.StatementDeleteParams
import com.telnyx.sdk.models.iam.roles.statements.StatementListPageAsync
import com.telnyx.sdk.models.iam.roles.statements.StatementListPageResponse
import com.telnyx.sdk.models.iam.roles.statements.StatementListParams
import com.telnyx.sdk.models.iam.roles.statements.StatementUpdateParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

/** The statements of a role, each allowing or denying a list of actions. */
class StatementServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    StatementServiceAsync {

    private val withRawResponse: StatementServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): StatementServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): StatementServiceAsync =
        StatementServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun create(
        params: StatementCreateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<IamRoleStatementResponse> =
        // post /iam/roles/{role_id}/statements
        withRawResponse().create(params, requestOptions).mapCancellable { it.parse() }

    override fun update(
        params: StatementUpdateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<IamRoleStatementResponse> =
        // put /iam/roles/{role_id}/statements/{statement_id}
        withRawResponse().update(params, requestOptions).mapCancellable { it.parse() }

    override fun list(
        params: StatementListParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<StatementListPageAsync> =
        // get /iam/roles/{role_id}/statements
        withRawResponse().list(params, requestOptions).mapCancellable { it.parse() }

    override fun delete(
        params: StatementDeleteParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<IamRoleStatementResponse> =
        // delete /iam/roles/{role_id}/statements/{statement_id}
        withRawResponse().delete(params, requestOptions).mapCancellable { it.parse() }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        StatementServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): StatementServiceAsync.WithRawResponse =
            StatementServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val createHandler: Handler<IamRoleStatementResponse> =
            jsonHandler<IamRoleStatementResponse>(clientOptions.jsonMapper)

        override fun create(
            params: StatementCreateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<IamRoleStatementResponse>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("roleId", params.roleId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("iam", "roles", params._pathParam(0), "statements")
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

        private val updateHandler: Handler<IamRoleStatementResponse> =
            jsonHandler<IamRoleStatementResponse>(clientOptions.jsonMapper)

        override fun update(
            params: StatementUpdateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<IamRoleStatementResponse>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("statementId", params.statementId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.PUT)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "iam",
                        "roles",
                        params._pathParam(0),
                        "statements",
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

        private val listHandler: Handler<StatementListPageResponse> =
            jsonHandler<StatementListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: StatementListParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<StatementListPageAsync>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("roleId", params.roleId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("iam", "roles", params._pathParam(0), "statements")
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
                                StatementListPageAsync.builder()
                                    .service(StatementServiceAsyncImpl(clientOptions))
                                    .streamHandlerExecutor(clientOptions.streamHandlerExecutor)
                                    .params(params)
                                    .response(it)
                                    .build()
                            }
                    }
                }
        }

        private val deleteHandler: Handler<IamRoleStatementResponse> =
            jsonHandler<IamRoleStatementResponse>(clientOptions.jsonMapper)

        override fun delete(
            params: StatementDeleteParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<IamRoleStatementResponse>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("statementId", params.statementId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "iam",
                        "roles",
                        params._pathParam(0),
                        "statements",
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
