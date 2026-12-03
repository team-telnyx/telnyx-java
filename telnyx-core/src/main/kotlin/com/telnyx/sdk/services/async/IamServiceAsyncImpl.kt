// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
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
import com.telnyx.sdk.models.iam.IamExplainParams
import com.telnyx.sdk.models.iam.IamExplainResponse
import com.telnyx.sdk.models.iam.IamRetrieveAccessLogsParams
import com.telnyx.sdk.models.iam.IamRetrieveAccessLogsResponse
import com.telnyx.sdk.models.iam.IamSimulateParams
import com.telnyx.sdk.models.iam.IamSimulateResponse
import com.telnyx.sdk.services.async.iam.ActionServiceAsync
import com.telnyx.sdk.services.async.iam.ActionServiceAsyncImpl
import com.telnyx.sdk.services.async.iam.ApiKeyServiceAsync
import com.telnyx.sdk.services.async.iam.ApiKeyServiceAsyncImpl
import com.telnyx.sdk.services.async.iam.GrantServiceAsync
import com.telnyx.sdk.services.async.iam.GrantServiceAsyncImpl
import com.telnyx.sdk.services.async.iam.GuardrailServiceAsync
import com.telnyx.sdk.services.async.iam.GuardrailServiceAsyncImpl
import com.telnyx.sdk.services.async.iam.RoleServiceAsync
import com.telnyx.sdk.services.async.iam.RoleServiceAsyncImpl
import com.telnyx.sdk.services.async.iam.ServiceAccountServiceAsync
import com.telnyx.sdk.services.async.iam.ServiceAccountServiceAsyncImpl
import com.telnyx.sdk.services.async.iam.SettingServiceAsync
import com.telnyx.sdk.services.async.iam.SettingServiceAsyncImpl
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

class IamServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    IamServiceAsync {

    private val withRawResponse: IamServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val actions: ActionServiceAsync by lazy { ActionServiceAsyncImpl(clientOptions) }

    private val apiKeys: ApiKeyServiceAsync by lazy { ApiKeyServiceAsyncImpl(clientOptions) }

    private val grants: GrantServiceAsync by lazy { GrantServiceAsyncImpl(clientOptions) }

    private val roles: RoleServiceAsync by lazy { RoleServiceAsyncImpl(clientOptions) }

    private val serviceAccounts: ServiceAccountServiceAsync by lazy {
        ServiceAccountServiceAsyncImpl(clientOptions)
    }

    private val settings: SettingServiceAsync by lazy { SettingServiceAsyncImpl(clientOptions) }

    private val guardrail: GuardrailServiceAsync by lazy {
        GuardrailServiceAsyncImpl(clientOptions)
    }

    override fun withRawResponse(): IamServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): IamServiceAsync =
        IamServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    /** The catalog of actions that routes declare and statements allow or deny. */
    override fun actions(): ActionServiceAsync = actions

    /** The API keys of every user of the organization, the owner's included. */
    override fun apiKeys(): ApiKeyServiceAsync = apiKeys

    /** Which users and service accounts hold which roles. */
    override fun grants(): GrantServiceAsync = grants

    /**
     * Named sets of statements that the organization gives to users and service accounts with
     * grants.
     */
    override fun roles(): RoleServiceAsync = roles

    /** Principals for workloads, such as servers, pipelines, and integrations. */
    override fun serviceAccounts(): ServiceAccountServiceAsync = serviceAccounts

    /** Whether the organization has enabled IAM. */
    override fun settings(): SettingServiceAsync = settings

    /**
     * Statements on the whole organization that every request must pass while IAM is enabled, the
     * owner's included.
     */
    override fun guardrail(): GuardrailServiceAsync = guardrail

    override fun explain(
        params: IamExplainParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<IamExplainResponse> =
        // post /iam/explain
        withRawResponse().explain(params, requestOptions).mapCancellable { it.parse() }

    override fun retrieveAccessLogs(
        params: IamRetrieveAccessLogsParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<IamRetrieveAccessLogsResponse> =
        // get /iam/access_logs
        withRawResponse().retrieveAccessLogs(params, requestOptions).mapCancellable { it.parse() }

    override fun simulate(
        params: IamSimulateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<IamSimulateResponse> =
        // post /iam/simulate
        withRawResponse().simulate(params, requestOptions).mapCancellable { it.parse() }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        IamServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val actions: ActionServiceAsync.WithRawResponse by lazy {
            ActionServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val apiKeys: ApiKeyServiceAsync.WithRawResponse by lazy {
            ApiKeyServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val grants: GrantServiceAsync.WithRawResponse by lazy {
            GrantServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val roles: RoleServiceAsync.WithRawResponse by lazy {
            RoleServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val serviceAccounts: ServiceAccountServiceAsync.WithRawResponse by lazy {
            ServiceAccountServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val settings: SettingServiceAsync.WithRawResponse by lazy {
            SettingServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val guardrail: GuardrailServiceAsync.WithRawResponse by lazy {
            GuardrailServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): IamServiceAsync.WithRawResponse =
            IamServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        /** The catalog of actions that routes declare and statements allow or deny. */
        override fun actions(): ActionServiceAsync.WithRawResponse = actions

        /** The API keys of every user of the organization, the owner's included. */
        override fun apiKeys(): ApiKeyServiceAsync.WithRawResponse = apiKeys

        /** Which users and service accounts hold which roles. */
        override fun grants(): GrantServiceAsync.WithRawResponse = grants

        /**
         * Named sets of statements that the organization gives to users and service accounts with
         * grants.
         */
        override fun roles(): RoleServiceAsync.WithRawResponse = roles

        /** Principals for workloads, such as servers, pipelines, and integrations. */
        override fun serviceAccounts(): ServiceAccountServiceAsync.WithRawResponse = serviceAccounts

        /** Whether the organization has enabled IAM. */
        override fun settings(): SettingServiceAsync.WithRawResponse = settings

        /**
         * Statements on the whole organization that every request must pass while IAM is enabled,
         * the owner's included.
         */
        override fun guardrail(): GuardrailServiceAsync.WithRawResponse = guardrail

        private val explainHandler: Handler<IamExplainResponse> =
            jsonHandler<IamExplainResponse>(clientOptions.jsonMapper)

        override fun explain(
            params: IamExplainParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<IamExplainResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("iam", "explain")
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
                            .use { explainHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val retrieveAccessLogsHandler: Handler<IamRetrieveAccessLogsResponse> =
            jsonHandler<IamRetrieveAccessLogsResponse>(clientOptions.jsonMapper)

        override fun retrieveAccessLogs(
            params: IamRetrieveAccessLogsParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<IamRetrieveAccessLogsResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("iam", "access_logs")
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
                            .use { retrieveAccessLogsHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val simulateHandler: Handler<IamSimulateResponse> =
            jsonHandler<IamSimulateResponse>(clientOptions.jsonMapper)

        override fun simulate(
            params: IamSimulateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<IamSimulateResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("iam", "simulate")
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
                            .use { simulateHandler.handle(it) }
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
