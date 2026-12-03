// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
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
import com.telnyx.sdk.models.iam.IamExplainParams
import com.telnyx.sdk.models.iam.IamExplainResponse
import com.telnyx.sdk.models.iam.IamRetrieveAccessLogsParams
import com.telnyx.sdk.models.iam.IamRetrieveAccessLogsResponse
import com.telnyx.sdk.models.iam.IamSimulateParams
import com.telnyx.sdk.models.iam.IamSimulateResponse
import com.telnyx.sdk.services.blocking.iam.ActionService
import com.telnyx.sdk.services.blocking.iam.ActionServiceImpl
import com.telnyx.sdk.services.blocking.iam.ApiKeyService
import com.telnyx.sdk.services.blocking.iam.ApiKeyServiceImpl
import com.telnyx.sdk.services.blocking.iam.GrantService
import com.telnyx.sdk.services.blocking.iam.GrantServiceImpl
import com.telnyx.sdk.services.blocking.iam.GuardrailService
import com.telnyx.sdk.services.blocking.iam.GuardrailServiceImpl
import com.telnyx.sdk.services.blocking.iam.RoleService
import com.telnyx.sdk.services.blocking.iam.RoleServiceImpl
import com.telnyx.sdk.services.blocking.iam.ServiceAccountService
import com.telnyx.sdk.services.blocking.iam.ServiceAccountServiceImpl
import com.telnyx.sdk.services.blocking.iam.SettingService
import com.telnyx.sdk.services.blocking.iam.SettingServiceImpl
import java.util.function.Consumer

class IamServiceImpl internal constructor(private val clientOptions: ClientOptions) : IamService {

    private val withRawResponse: IamService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val actions: ActionService by lazy { ActionServiceImpl(clientOptions) }

    private val apiKeys: ApiKeyService by lazy { ApiKeyServiceImpl(clientOptions) }

    private val grants: GrantService by lazy { GrantServiceImpl(clientOptions) }

    private val roles: RoleService by lazy { RoleServiceImpl(clientOptions) }

    private val serviceAccounts: ServiceAccountService by lazy {
        ServiceAccountServiceImpl(clientOptions)
    }

    private val settings: SettingService by lazy { SettingServiceImpl(clientOptions) }

    private val guardrail: GuardrailService by lazy { GuardrailServiceImpl(clientOptions) }

    override fun withRawResponse(): IamService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): IamService =
        IamServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    /** The catalog of actions that routes declare and statements allow or deny. */
    override fun actions(): ActionService = actions

    /** The API keys of every user of the organization, the owner's included. */
    override fun apiKeys(): ApiKeyService = apiKeys

    /** Which users and service accounts hold which roles. */
    override fun grants(): GrantService = grants

    /**
     * Named sets of statements that the organization gives to users and service accounts with
     * grants.
     */
    override fun roles(): RoleService = roles

    /** Principals for workloads, such as servers, pipelines, and integrations. */
    override fun serviceAccounts(): ServiceAccountService = serviceAccounts

    /** Whether the organization has enabled IAM. */
    override fun settings(): SettingService = settings

    /**
     * Statements on the whole organization that every request must pass while IAM is enabled, the
     * owner's included.
     */
    override fun guardrail(): GuardrailService = guardrail

    override fun explain(
        params: IamExplainParams,
        requestOptions: RequestOptions,
    ): IamExplainResponse =
        // post /iam/explain
        withRawResponse().explain(params, requestOptions).parse()

    override fun retrieveAccessLogs(
        params: IamRetrieveAccessLogsParams,
        requestOptions: RequestOptions,
    ): IamRetrieveAccessLogsResponse =
        // get /iam/access_logs
        withRawResponse().retrieveAccessLogs(params, requestOptions).parse()

    override fun simulate(
        params: IamSimulateParams,
        requestOptions: RequestOptions,
    ): IamSimulateResponse =
        // post /iam/simulate
        withRawResponse().simulate(params, requestOptions).parse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        IamService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val actions: ActionService.WithRawResponse by lazy {
            ActionServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val apiKeys: ApiKeyService.WithRawResponse by lazy {
            ApiKeyServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val grants: GrantService.WithRawResponse by lazy {
            GrantServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val roles: RoleService.WithRawResponse by lazy {
            RoleServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val serviceAccounts: ServiceAccountService.WithRawResponse by lazy {
            ServiceAccountServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val settings: SettingService.WithRawResponse by lazy {
            SettingServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val guardrail: GuardrailService.WithRawResponse by lazy {
            GuardrailServiceImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): IamService.WithRawResponse =
            IamServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        /** The catalog of actions that routes declare and statements allow or deny. */
        override fun actions(): ActionService.WithRawResponse = actions

        /** The API keys of every user of the organization, the owner's included. */
        override fun apiKeys(): ApiKeyService.WithRawResponse = apiKeys

        /** Which users and service accounts hold which roles. */
        override fun grants(): GrantService.WithRawResponse = grants

        /**
         * Named sets of statements that the organization gives to users and service accounts with
         * grants.
         */
        override fun roles(): RoleService.WithRawResponse = roles

        /** Principals for workloads, such as servers, pipelines, and integrations. */
        override fun serviceAccounts(): ServiceAccountService.WithRawResponse = serviceAccounts

        /** Whether the organization has enabled IAM. */
        override fun settings(): SettingService.WithRawResponse = settings

        /**
         * Statements on the whole organization that every request must pass while IAM is enabled,
         * the owner's included.
         */
        override fun guardrail(): GuardrailService.WithRawResponse = guardrail

        private val explainHandler: Handler<IamExplainResponse> =
            jsonHandler<IamExplainResponse>(clientOptions.jsonMapper)

        override fun explain(
            params: IamExplainParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<IamExplainResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("iam", "explain")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { explainHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val retrieveAccessLogsHandler: Handler<IamRetrieveAccessLogsResponse> =
            jsonHandler<IamRetrieveAccessLogsResponse>(clientOptions.jsonMapper)

        override fun retrieveAccessLogs(
            params: IamRetrieveAccessLogsParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<IamRetrieveAccessLogsResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("iam", "access_logs")
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { retrieveAccessLogsHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val simulateHandler: Handler<IamSimulateResponse> =
            jsonHandler<IamSimulateResponse>(clientOptions.jsonMapper)

        override fun simulate(
            params: IamSimulateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<IamSimulateResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("iam", "simulate")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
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
