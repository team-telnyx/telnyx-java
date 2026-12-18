// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.agentrepos

import com.google.errorprone.annotations.MustBeClosed
import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.agentrepos.usage.UsageListParams
import com.telnyx.sdk.models.agentrepos.usage.UsageListResponse
import com.telnyx.sdk.models.agentrepos.usage.UsageRetrieveOperationsParams
import com.telnyx.sdk.models.agentrepos.usage.UsageRetrieveOperationsResponse
import java.util.function.Consumer

/** Where the organization's data lives, usage counts and maintenance. */
interface UsageService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): UsageService

    /**
     * Returns the stored usage of the request's organization: the number of namespaces,
     * repositories, object files and stored bytes.
     */
    fun list(): UsageListResponse = list(UsageListParams.none())

    /** @see list */
    fun list(
        params: UsageListParams = UsageListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UsageListResponse

    /** @see list */
    fun list(params: UsageListParams = UsageListParams.none()): UsageListResponse =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): UsageListResponse =
        list(UsageListParams.none(), requestOptions)

    /**
     * Returns how often each billable operation was counted for the request's organization, added
     * up over a time range. The range defaults to the current calendar month so far, from to the
     * first of the month at 00:00 UTC; to defaults to now. from and to are RFC 3339 times, a to
     * before from or a range over 92 days is refused.
     */
    fun retrieveOperations(): UsageRetrieveOperationsResponse =
        retrieveOperations(UsageRetrieveOperationsParams.none())

    /** @see retrieveOperations */
    fun retrieveOperations(
        params: UsageRetrieveOperationsParams = UsageRetrieveOperationsParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): UsageRetrieveOperationsResponse

    /** @see retrieveOperations */
    fun retrieveOperations(
        params: UsageRetrieveOperationsParams = UsageRetrieveOperationsParams.none()
    ): UsageRetrieveOperationsResponse = retrieveOperations(params, RequestOptions.none())

    /** @see retrieveOperations */
    fun retrieveOperations(requestOptions: RequestOptions): UsageRetrieveOperationsResponse =
        retrieveOperations(UsageRetrieveOperationsParams.none(), requestOptions)

    /** A view of [UsageService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): UsageService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /agent_repos/usage`, but is otherwise the same as
         * [UsageService.list].
         */
        @MustBeClosed fun list(): HttpResponseFor<UsageListResponse> = list(UsageListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: UsageListParams = UsageListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UsageListResponse>

        /** @see list */
        @MustBeClosed
        fun list(
            params: UsageListParams = UsageListParams.none()
        ): HttpResponseFor<UsageListResponse> = list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(requestOptions: RequestOptions): HttpResponseFor<UsageListResponse> =
            list(UsageListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /agent_repos/usage/operations`, but is otherwise the
         * same as [UsageService.retrieveOperations].
         */
        @MustBeClosed
        fun retrieveOperations(): HttpResponseFor<UsageRetrieveOperationsResponse> =
            retrieveOperations(UsageRetrieveOperationsParams.none())

        /** @see retrieveOperations */
        @MustBeClosed
        fun retrieveOperations(
            params: UsageRetrieveOperationsParams = UsageRetrieveOperationsParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<UsageRetrieveOperationsResponse>

        /** @see retrieveOperations */
        @MustBeClosed
        fun retrieveOperations(
            params: UsageRetrieveOperationsParams = UsageRetrieveOperationsParams.none()
        ): HttpResponseFor<UsageRetrieveOperationsResponse> =
            retrieveOperations(params, RequestOptions.none())

        /** @see retrieveOperations */
        @MustBeClosed
        fun retrieveOperations(
            requestOptions: RequestOptions
        ): HttpResponseFor<UsageRetrieveOperationsResponse> =
            retrieveOperations(UsageRetrieveOperationsParams.none(), requestOptions)
    }
}
