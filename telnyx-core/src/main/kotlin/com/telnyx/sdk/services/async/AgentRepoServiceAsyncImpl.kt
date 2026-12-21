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
import com.telnyx.sdk.core.http.parseable
import com.telnyx.sdk.core.mapCancellable
import com.telnyx.sdk.core.ownResponse
import com.telnyx.sdk.core.prepareAsync
import com.telnyx.sdk.models.agentrepos.AgentRepoRetrieveEventsParams
import com.telnyx.sdk.models.agentrepos.AgentRepoRetrieveEventsResponse
import com.telnyx.sdk.services.async.agentrepos.MaintenanceServiceAsync
import com.telnyx.sdk.services.async.agentrepos.MaintenanceServiceAsyncImpl
import com.telnyx.sdk.services.async.agentrepos.NamespaceServiceAsync
import com.telnyx.sdk.services.async.agentrepos.NamespaceServiceAsyncImpl
import com.telnyx.sdk.services.async.agentrepos.StorageServiceAsync
import com.telnyx.sdk.services.async.agentrepos.StorageServiceAsyncImpl
import com.telnyx.sdk.services.async.agentrepos.UsageServiceAsync
import com.telnyx.sdk.services.async.agentrepos.UsageServiceAsyncImpl
import com.telnyx.sdk.services.async.agentrepos.WebhookServiceAsync
import com.telnyx.sdk.services.async.agentrepos.WebhookServiceAsyncImpl
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** Push and import events, and their signed webhook delivery. */
class AgentRepoServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    AgentRepoServiceAsync {

    private val withRawResponse: AgentRepoServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val maintenance: MaintenanceServiceAsync by lazy {
        MaintenanceServiceAsyncImpl(clientOptions)
    }

    private val namespaces: NamespaceServiceAsync by lazy {
        NamespaceServiceAsyncImpl(clientOptions)
    }

    private val storage: StorageServiceAsync by lazy { StorageServiceAsyncImpl(clientOptions) }

    private val usage: UsageServiceAsync by lazy { UsageServiceAsyncImpl(clientOptions) }

    private val webhook: WebhookServiceAsync by lazy { WebhookServiceAsyncImpl(clientOptions) }

    override fun withRawResponse(): AgentRepoServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): AgentRepoServiceAsync =
        AgentRepoServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    /** Where the organization's data lives, usage counts and maintenance. */
    override fun maintenance(): MaintenanceServiceAsync = maintenance

    /** Groups of repositories in an organization. */
    override fun namespaces(): NamespaceServiceAsync = namespaces

    /** Where the organization's data lives, usage counts and maintenance. */
    override fun storage(): StorageServiceAsync = storage

    /** Where the organization's data lives, usage counts and maintenance. */
    override fun usage(): UsageServiceAsync = usage

    /** Push and import events, and their signed webhook delivery. */
    override fun webhook(): WebhookServiceAsync = webhook

    override fun retrieveEvents(
        params: AgentRepoRetrieveEventsParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<AgentRepoRetrieveEventsResponse> =
        // get /agent_repos/events
        withRawResponse().retrieveEvents(params, requestOptions).mapCancellable { it.parse() }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        AgentRepoServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val maintenance: MaintenanceServiceAsync.WithRawResponse by lazy {
            MaintenanceServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val namespaces: NamespaceServiceAsync.WithRawResponse by lazy {
            NamespaceServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val storage: StorageServiceAsync.WithRawResponse by lazy {
            StorageServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val usage: UsageServiceAsync.WithRawResponse by lazy {
            UsageServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val webhook: WebhookServiceAsync.WithRawResponse by lazy {
            WebhookServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): AgentRepoServiceAsync.WithRawResponse =
            AgentRepoServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        /** Where the organization's data lives, usage counts and maintenance. */
        override fun maintenance(): MaintenanceServiceAsync.WithRawResponse = maintenance

        /** Groups of repositories in an organization. */
        override fun namespaces(): NamespaceServiceAsync.WithRawResponse = namespaces

        /** Where the organization's data lives, usage counts and maintenance. */
        override fun storage(): StorageServiceAsync.WithRawResponse = storage

        /** Where the organization's data lives, usage counts and maintenance. */
        override fun usage(): UsageServiceAsync.WithRawResponse = usage

        /** Push and import events, and their signed webhook delivery. */
        override fun webhook(): WebhookServiceAsync.WithRawResponse = webhook

        private val retrieveEventsHandler: Handler<AgentRepoRetrieveEventsResponse> =
            jsonHandler<AgentRepoRetrieveEventsResponse>(clientOptions.jsonMapper)

        override fun retrieveEvents(
            params: AgentRepoRetrieveEventsParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<AgentRepoRetrieveEventsResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("agent_repos", "events")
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
}
