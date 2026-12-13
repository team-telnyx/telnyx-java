// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.iam.apikeys

import com.google.errorprone.annotations.MustBeClosed
import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.iam.apikeys.IamApiKeyResponse
import com.telnyx.sdk.models.iam.apikeys.actions.ActionActivateParams
import com.telnyx.sdk.models.iam.apikeys.actions.ActionDeactivateParams
import java.util.function.Consumer

/** The API keys of every user of the organization, the owner's included. */
interface ActionService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ActionService

    /**
     * Sets an API key of any user of the organization to `active`, so it authenticates again. An
     * expired key cannot be activated and answers `422`.
     *
     * Its action is `organization_api_keys.activate`. The organization owner can always call this
     * endpoint. Once the organization has enabled IAM, so can a user whose roles allow the action.
     * Service account tokens get `403`.
     */
    fun activate(id: String): IamApiKeyResponse = activate(id, ActionActivateParams.none())

    /** @see activate */
    fun activate(
        id: String,
        params: ActionActivateParams = ActionActivateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): IamApiKeyResponse = activate(params.toBuilder().id(id).build(), requestOptions)

    /** @see activate */
    fun activate(
        id: String,
        params: ActionActivateParams = ActionActivateParams.none(),
    ): IamApiKeyResponse = activate(id, params, RequestOptions.none())

    /** @see activate */
    fun activate(
        params: ActionActivateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): IamApiKeyResponse

    /** @see activate */
    fun activate(params: ActionActivateParams): IamApiKeyResponse =
        activate(params, RequestOptions.none())

    /** @see activate */
    fun activate(id: String, requestOptions: RequestOptions): IamApiKeyResponse =
        activate(id, ActionActivateParams.none(), requestOptions)

    /**
     * Sets an API key of any user of the organization to `inactive`, so it stops authenticating
     * until it is activated again. An expired key answers `422`.
     *
     * Its action is `organization_api_keys.deactivate`. The organization owner can always call this
     * endpoint. Once the organization has enabled IAM, so can a user whose roles allow the action.
     * Service account tokens get `403`.
     */
    fun deactivate(id: String): IamApiKeyResponse = deactivate(id, ActionDeactivateParams.none())

    /** @see deactivate */
    fun deactivate(
        id: String,
        params: ActionDeactivateParams = ActionDeactivateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): IamApiKeyResponse = deactivate(params.toBuilder().id(id).build(), requestOptions)

    /** @see deactivate */
    fun deactivate(
        id: String,
        params: ActionDeactivateParams = ActionDeactivateParams.none(),
    ): IamApiKeyResponse = deactivate(id, params, RequestOptions.none())

    /** @see deactivate */
    fun deactivate(
        params: ActionDeactivateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): IamApiKeyResponse

    /** @see deactivate */
    fun deactivate(params: ActionDeactivateParams): IamApiKeyResponse =
        deactivate(params, RequestOptions.none())

    /** @see deactivate */
    fun deactivate(id: String, requestOptions: RequestOptions): IamApiKeyResponse =
        deactivate(id, ActionDeactivateParams.none(), requestOptions)

    /** A view of [ActionService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): ActionService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /iam/api_keys/{id}/actions/activate`, but is
         * otherwise the same as [ActionService.activate].
         */
        @MustBeClosed
        fun activate(id: String): HttpResponseFor<IamApiKeyResponse> =
            activate(id, ActionActivateParams.none())

        /** @see activate */
        @MustBeClosed
        fun activate(
            id: String,
            params: ActionActivateParams = ActionActivateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<IamApiKeyResponse> =
            activate(params.toBuilder().id(id).build(), requestOptions)

        /** @see activate */
        @MustBeClosed
        fun activate(
            id: String,
            params: ActionActivateParams = ActionActivateParams.none(),
        ): HttpResponseFor<IamApiKeyResponse> = activate(id, params, RequestOptions.none())

        /** @see activate */
        @MustBeClosed
        fun activate(
            params: ActionActivateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<IamApiKeyResponse>

        /** @see activate */
        @MustBeClosed
        fun activate(params: ActionActivateParams): HttpResponseFor<IamApiKeyResponse> =
            activate(params, RequestOptions.none())

        /** @see activate */
        @MustBeClosed
        fun activate(
            id: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<IamApiKeyResponse> =
            activate(id, ActionActivateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /iam/api_keys/{id}/actions/deactivate`, but is
         * otherwise the same as [ActionService.deactivate].
         */
        @MustBeClosed
        fun deactivate(id: String): HttpResponseFor<IamApiKeyResponse> =
            deactivate(id, ActionDeactivateParams.none())

        /** @see deactivate */
        @MustBeClosed
        fun deactivate(
            id: String,
            params: ActionDeactivateParams = ActionDeactivateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<IamApiKeyResponse> =
            deactivate(params.toBuilder().id(id).build(), requestOptions)

        /** @see deactivate */
        @MustBeClosed
        fun deactivate(
            id: String,
            params: ActionDeactivateParams = ActionDeactivateParams.none(),
        ): HttpResponseFor<IamApiKeyResponse> = deactivate(id, params, RequestOptions.none())

        /** @see deactivate */
        @MustBeClosed
        fun deactivate(
            params: ActionDeactivateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<IamApiKeyResponse>

        /** @see deactivate */
        @MustBeClosed
        fun deactivate(params: ActionDeactivateParams): HttpResponseFor<IamApiKeyResponse> =
            deactivate(params, RequestOptions.none())

        /** @see deactivate */
        @MustBeClosed
        fun deactivate(
            id: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<IamApiKeyResponse> =
            deactivate(id, ActionDeactivateParams.none(), requestOptions)
    }
}
