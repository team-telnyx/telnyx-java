// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking

import com.google.errorprone.annotations.MustBeClosed
import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.agentrepos.AgentRepoRetrieveEventsParams
import com.telnyx.sdk.models.agentrepos.AgentRepoRetrieveEventsResponse
import com.telnyx.sdk.services.blocking.agentrepos.MaintenanceService
import com.telnyx.sdk.services.blocking.agentrepos.NamespaceService
import com.telnyx.sdk.services.blocking.agentrepos.StorageService
import com.telnyx.sdk.services.blocking.agentrepos.UsageService
import com.telnyx.sdk.services.blocking.agentrepos.WebhookService
import java.util.function.Consumer

/** Push and import events, and their signed webhook delivery. */
interface AgentRepoService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): AgentRepoService

    /** Where the organization's data lives, usage counts and maintenance. */
    fun maintenance(): MaintenanceService

    /** Groups of repositories in an organization. */
    fun namespaces(): NamespaceService

    /** Where the organization's data lives, usage counts and maintenance. */
    fun storage(): StorageService

    /** Where the organization's data lives, usage counts and maintenance. */
    fun usage(): UsageService

    /** Push and import events, and their signed webhook delivery. */
    fun webhook(): WebhookService

    /**
     * Returns the organization's events oldest first, paged with a cursor. limit is 1 to 200 and
     * defaults to 50.
     */
    fun retrieveEvents(): AgentRepoRetrieveEventsResponse =
        retrieveEvents(AgentRepoRetrieveEventsParams.none())

    /** @see retrieveEvents */
    fun retrieveEvents(
        params: AgentRepoRetrieveEventsParams = AgentRepoRetrieveEventsParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): AgentRepoRetrieveEventsResponse

    /** @see retrieveEvents */
    fun retrieveEvents(
        params: AgentRepoRetrieveEventsParams = AgentRepoRetrieveEventsParams.none()
    ): AgentRepoRetrieveEventsResponse = retrieveEvents(params, RequestOptions.none())

    /** @see retrieveEvents */
    fun retrieveEvents(requestOptions: RequestOptions): AgentRepoRetrieveEventsResponse =
        retrieveEvents(AgentRepoRetrieveEventsParams.none(), requestOptions)

    /** A view of [AgentRepoService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): AgentRepoService.WithRawResponse

        /** Where the organization's data lives, usage counts and maintenance. */
        fun maintenance(): MaintenanceService.WithRawResponse

        /** Groups of repositories in an organization. */
        fun namespaces(): NamespaceService.WithRawResponse

        /** Where the organization's data lives, usage counts and maintenance. */
        fun storage(): StorageService.WithRawResponse

        /** Where the organization's data lives, usage counts and maintenance. */
        fun usage(): UsageService.WithRawResponse

        /** Push and import events, and their signed webhook delivery. */
        fun webhook(): WebhookService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /agent_repos/events`, but is otherwise the same as
         * [AgentRepoService.retrieveEvents].
         */
        @MustBeClosed
        fun retrieveEvents(): HttpResponseFor<AgentRepoRetrieveEventsResponse> =
            retrieveEvents(AgentRepoRetrieveEventsParams.none())

        /** @see retrieveEvents */
        @MustBeClosed
        fun retrieveEvents(
            params: AgentRepoRetrieveEventsParams = AgentRepoRetrieveEventsParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<AgentRepoRetrieveEventsResponse>

        /** @see retrieveEvents */
        @MustBeClosed
        fun retrieveEvents(
            params: AgentRepoRetrieveEventsParams = AgentRepoRetrieveEventsParams.none()
        ): HttpResponseFor<AgentRepoRetrieveEventsResponse> =
            retrieveEvents(params, RequestOptions.none())

        /** @see retrieveEvents */
        @MustBeClosed
        fun retrieveEvents(
            requestOptions: RequestOptions
        ): HttpResponseFor<AgentRepoRetrieveEventsResponse> =
            retrieveEvents(AgentRepoRetrieveEventsParams.none(), requestOptions)
    }
}
