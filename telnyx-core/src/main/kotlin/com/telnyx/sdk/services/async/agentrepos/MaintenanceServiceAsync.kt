// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.agentrepos

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.agentrepos.maintenance.MaintenanceSweepParams
import com.telnyx.sdk.models.agentrepos.maintenance.MaintenanceSweepResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** Where the organization's data lives, usage counts and maintenance. */
interface MaintenanceServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): MaintenanceServiceAsync

    /**
     * Removes pack files that no repository manifest of the organization names and that are older
     * than a 24-hour grace period. Deleted repositories leave their pack files in the
     * organization's bucket until a sweep removes them. Reads no request body.
     */
    fun sweep(): CompletableFuture<MaintenanceSweepResponse> = sweep(MaintenanceSweepParams.none())

    /** @see sweep */
    fun sweep(
        params: MaintenanceSweepParams = MaintenanceSweepParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<MaintenanceSweepResponse>

    /** @see sweep */
    fun sweep(
        params: MaintenanceSweepParams = MaintenanceSweepParams.none()
    ): CompletableFuture<MaintenanceSweepResponse> = sweep(params, RequestOptions.none())

    /** @see sweep */
    fun sweep(requestOptions: RequestOptions): CompletableFuture<MaintenanceSweepResponse> =
        sweep(MaintenanceSweepParams.none(), requestOptions)

    /**
     * A view of [MaintenanceServiceAsync] that provides access to raw HTTP responses for each
     * method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): MaintenanceServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /agent_repos/maintenance/sweep`, but is otherwise
         * the same as [MaintenanceServiceAsync.sweep].
         */
        fun sweep(): CompletableFuture<HttpResponseFor<MaintenanceSweepResponse>> =
            sweep(MaintenanceSweepParams.none())

        /** @see sweep */
        fun sweep(
            params: MaintenanceSweepParams = MaintenanceSweepParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<MaintenanceSweepResponse>>

        /** @see sweep */
        fun sweep(
            params: MaintenanceSweepParams = MaintenanceSweepParams.none()
        ): CompletableFuture<HttpResponseFor<MaintenanceSweepResponse>> =
            sweep(params, RequestOptions.none())

        /** @see sweep */
        fun sweep(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<MaintenanceSweepResponse>> =
            sweep(MaintenanceSweepParams.none(), requestOptions)
    }
}
