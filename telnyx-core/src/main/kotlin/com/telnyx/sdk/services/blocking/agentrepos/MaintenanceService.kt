// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.agentrepos

import com.google.errorprone.annotations.MustBeClosed
import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.agentrepos.maintenance.MaintenanceSweepParams
import com.telnyx.sdk.models.agentrepos.maintenance.MaintenanceSweepResponse
import java.util.function.Consumer

/** Where the organization's data lives, usage counts and maintenance. */
interface MaintenanceService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): MaintenanceService

    /**
     * Removes pack files that no repository manifest of the organization names and that are older
     * than a 24-hour grace period. Deleted repositories leave their pack files in the
     * organization's bucket until a sweep removes them. Reads no request body.
     */
    fun sweep(): MaintenanceSweepResponse = sweep(MaintenanceSweepParams.none())

    /** @see sweep */
    fun sweep(
        params: MaintenanceSweepParams = MaintenanceSweepParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): MaintenanceSweepResponse

    /** @see sweep */
    fun sweep(
        params: MaintenanceSweepParams = MaintenanceSweepParams.none()
    ): MaintenanceSweepResponse = sweep(params, RequestOptions.none())

    /** @see sweep */
    fun sweep(requestOptions: RequestOptions): MaintenanceSweepResponse =
        sweep(MaintenanceSweepParams.none(), requestOptions)

    /**
     * A view of [MaintenanceService] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): MaintenanceService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /agent_repos/maintenance/sweep`, but is otherwise
         * the same as [MaintenanceService.sweep].
         */
        @MustBeClosed
        fun sweep(): HttpResponseFor<MaintenanceSweepResponse> =
            sweep(MaintenanceSweepParams.none())

        /** @see sweep */
        @MustBeClosed
        fun sweep(
            params: MaintenanceSweepParams = MaintenanceSweepParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<MaintenanceSweepResponse>

        /** @see sweep */
        @MustBeClosed
        fun sweep(
            params: MaintenanceSweepParams = MaintenanceSweepParams.none()
        ): HttpResponseFor<MaintenanceSweepResponse> = sweep(params, RequestOptions.none())

        /** @see sweep */
        @MustBeClosed
        fun sweep(requestOptions: RequestOptions): HttpResponseFor<MaintenanceSweepResponse> =
            sweep(MaintenanceSweepParams.none(), requestOptions)
    }
}
