// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.agentrepos.AgentRepoRetrieveEventsParams
import com.telnyx.sdk.models.agentrepos.AgentRepoRetrieveEventsResponse
import com.telnyx.sdk.services.async.agentrepos.MaintenanceServiceAsync
import com.telnyx.sdk.services.async.agentrepos.NamespaceServiceAsync
import com.telnyx.sdk.services.async.agentrepos.StorageServiceAsync
import com.telnyx.sdk.services.async.agentrepos.UsageServiceAsync
import com.telnyx.sdk.services.async.agentrepos.WebhookServiceAsync
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** Push and import events, and their signed webhook delivery. */
interface AgentRepoServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): AgentRepoServiceAsync

    /** Where the organization's data lives, usage counts and maintenance. */
    fun maintenance(): MaintenanceServiceAsync

    /** Groups of repositories in an organization. */
    fun namespaces(): NamespaceServiceAsync

    /** Where the organization's data lives, usage counts and maintenance. */
    fun storage(): StorageServiceAsync

    /** Where the organization's data lives, usage counts and maintenance. */
    fun usage(): UsageServiceAsync

    /** Push and import events, and their signed webhook delivery. */
    fun webhook(): WebhookServiceAsync

    /**
     * Returns the organization's events oldest first, paged with a cursor. limit is 1 to 200 and
     * defaults to 50.
     */
    fun retrieveEvents(): CompletableFuture<AgentRepoRetrieveEventsResponse> =
        retrieveEvents(AgentRepoRetrieveEventsParams.none())

    /** @see retrieveEvents */
    fun retrieveEvents(
        params: AgentRepoRetrieveEventsParams = AgentRepoRetrieveEventsParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<AgentRepoRetrieveEventsResponse>

    /** @see retrieveEvents */
    fun retrieveEvents(
        params: AgentRepoRetrieveEventsParams = AgentRepoRetrieveEventsParams.none()
    ): CompletableFuture<AgentRepoRetrieveEventsResponse> =
        retrieveEvents(params, RequestOptions.none())

    /** @see retrieveEvents */
    fun retrieveEvents(
        requestOptions: RequestOptions
    ): CompletableFuture<AgentRepoRetrieveEventsResponse> =
        retrieveEvents(AgentRepoRetrieveEventsParams.none(), requestOptions)

    /**
     * A view of [AgentRepoServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): AgentRepoServiceAsync.WithRawResponse

        /** Where the organization's data lives, usage counts and maintenance. */
        fun maintenance(): MaintenanceServiceAsync.WithRawResponse

        /** Groups of repositories in an organization. */
        fun namespaces(): NamespaceServiceAsync.WithRawResponse

        /** Where the organization's data lives, usage counts and maintenance. */
        fun storage(): StorageServiceAsync.WithRawResponse

        /** Where the organization's data lives, usage counts and maintenance. */
        fun usage(): UsageServiceAsync.WithRawResponse

        /** Push and import events, and their signed webhook delivery. */
        fun webhook(): WebhookServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /agent_repos/events`, but is otherwise the same as
         * [AgentRepoServiceAsync.retrieveEvents].
         */
        fun retrieveEvents(): CompletableFuture<HttpResponseFor<AgentRepoRetrieveEventsResponse>> =
            retrieveEvents(AgentRepoRetrieveEventsParams.none())

        /** @see retrieveEvents */
        fun retrieveEvents(
            params: AgentRepoRetrieveEventsParams = AgentRepoRetrieveEventsParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<AgentRepoRetrieveEventsResponse>>

        /** @see retrieveEvents */
        fun retrieveEvents(
            params: AgentRepoRetrieveEventsParams = AgentRepoRetrieveEventsParams.none()
        ): CompletableFuture<HttpResponseFor<AgentRepoRetrieveEventsResponse>> =
            retrieveEvents(params, RequestOptions.none())

        /** @see retrieveEvents */
        fun retrieveEvents(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<AgentRepoRetrieveEventsResponse>> =
            retrieveEvents(AgentRepoRetrieveEventsParams.none(), requestOptions)
    }
}
