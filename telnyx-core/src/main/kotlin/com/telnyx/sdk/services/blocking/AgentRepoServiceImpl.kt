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
import com.telnyx.sdk.core.http.parseable
import com.telnyx.sdk.core.prepare
import com.telnyx.sdk.models.agentrepos.AgentRepoRetrieveEventsParams
import com.telnyx.sdk.models.agentrepos.AgentRepoRetrieveEventsResponse
import com.telnyx.sdk.services.blocking.agentrepos.MaintenanceService
import com.telnyx.sdk.services.blocking.agentrepos.MaintenanceServiceImpl
import com.telnyx.sdk.services.blocking.agentrepos.NamespaceService
import com.telnyx.sdk.services.blocking.agentrepos.NamespaceServiceImpl
import com.telnyx.sdk.services.blocking.agentrepos.StorageService
import com.telnyx.sdk.services.blocking.agentrepos.StorageServiceImpl
import com.telnyx.sdk.services.blocking.agentrepos.UsageService
import com.telnyx.sdk.services.blocking.agentrepos.UsageServiceImpl
import com.telnyx.sdk.services.blocking.agentrepos.WebhookService
import com.telnyx.sdk.services.blocking.agentrepos.WebhookServiceImpl
import java.util.function.Consumer

/** Push and import events, and their signed webhook delivery. */
class AgentRepoServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    AgentRepoService {

    private val withRawResponse: AgentRepoService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val maintenance: MaintenanceService by lazy { MaintenanceServiceImpl(clientOptions) }

    private val namespaces: NamespaceService by lazy { NamespaceServiceImpl(clientOptions) }

    private val storage: StorageService by lazy { StorageServiceImpl(clientOptions) }

    private val usage: UsageService by lazy { UsageServiceImpl(clientOptions) }

    private val webhook: WebhookService by lazy { WebhookServiceImpl(clientOptions) }

    override fun withRawResponse(): AgentRepoService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): AgentRepoService =
        AgentRepoServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    /** Where the organization's data lives, usage counts and maintenance. */
    override fun maintenance(): MaintenanceService = maintenance

    /** Groups of repositories in an organization. */
    override fun namespaces(): NamespaceService = namespaces

    /** Where the organization's data lives, usage counts and maintenance. */
    override fun storage(): StorageService = storage

    /** Where the organization's data lives, usage counts and maintenance. */
    override fun usage(): UsageService = usage

    /** Push and import events, and their signed webhook delivery. */
    override fun webhook(): WebhookService = webhook

    override fun retrieveEvents(
        params: AgentRepoRetrieveEventsParams,
        requestOptions: RequestOptions,
    ): AgentRepoRetrieveEventsResponse =
        // get /agent_repos/events
        withRawResponse().retrieveEvents(params, requestOptions).parse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        AgentRepoService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val maintenance: MaintenanceService.WithRawResponse by lazy {
            MaintenanceServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val namespaces: NamespaceService.WithRawResponse by lazy {
            NamespaceServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val storage: StorageService.WithRawResponse by lazy {
            StorageServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val usage: UsageService.WithRawResponse by lazy {
            UsageServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val webhook: WebhookService.WithRawResponse by lazy {
            WebhookServiceImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): AgentRepoService.WithRawResponse =
            AgentRepoServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        /** Where the organization's data lives, usage counts and maintenance. */
        override fun maintenance(): MaintenanceService.WithRawResponse = maintenance

        /** Groups of repositories in an organization. */
        override fun namespaces(): NamespaceService.WithRawResponse = namespaces

        /** Where the organization's data lives, usage counts and maintenance. */
        override fun storage(): StorageService.WithRawResponse = storage

        /** Where the organization's data lives, usage counts and maintenance. */
        override fun usage(): UsageService.WithRawResponse = usage

        /** Push and import events, and their signed webhook delivery. */
        override fun webhook(): WebhookService.WithRawResponse = webhook

        private val retrieveEventsHandler: Handler<AgentRepoRetrieveEventsResponse> =
            jsonHandler<AgentRepoRetrieveEventsResponse>(clientOptions.jsonMapper)

        override fun retrieveEvents(
            params: AgentRepoRetrieveEventsParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<AgentRepoRetrieveEventsResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("agent_repos", "events")
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { retrieveEventsHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }
    }
}
