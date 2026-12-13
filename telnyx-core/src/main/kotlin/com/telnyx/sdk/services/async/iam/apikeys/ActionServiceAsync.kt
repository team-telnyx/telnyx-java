// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.iam.apikeys

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.iam.apikeys.IamApiKeyResponse
import com.telnyx.sdk.models.iam.apikeys.actions.ActionActivateParams
import com.telnyx.sdk.models.iam.apikeys.actions.ActionDeactivateParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** The API keys of every user of the organization, the owner's included. */
interface ActionServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ActionServiceAsync

    /**
     * Sets an API key of any user of the organization to `active`, so it authenticates again. An
     * expired key cannot be activated and answers `422`.
     *
     * Its action is `organization_api_keys.activate`. The organization owner can always call this
     * endpoint. Once the organization has enabled IAM, so can a user whose roles allow the action.
     * Service account tokens get `403`.
     */
    fun activate(id: String): CompletableFuture<IamApiKeyResponse> =
        activate(id, ActionActivateParams.none())

    /** @see activate */
    fun activate(
        id: String,
        params: ActionActivateParams = ActionActivateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<IamApiKeyResponse> =
        activate(params.toBuilder().id(id).build(), requestOptions)

    /** @see activate */
    fun activate(
        id: String,
        params: ActionActivateParams = ActionActivateParams.none(),
    ): CompletableFuture<IamApiKeyResponse> = activate(id, params, RequestOptions.none())

    /** @see activate */
    fun activate(
        params: ActionActivateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<IamApiKeyResponse>

    /** @see activate */
    fun activate(params: ActionActivateParams): CompletableFuture<IamApiKeyResponse> =
        activate(params, RequestOptions.none())

    /** @see activate */
    fun activate(id: String, requestOptions: RequestOptions): CompletableFuture<IamApiKeyResponse> =
        activate(id, ActionActivateParams.none(), requestOptions)

    /**
     * Sets an API key of any user of the organization to `inactive`, so it stops authenticating
     * until it is activated again. An expired key answers `422`.
     *
     * Its action is `organization_api_keys.deactivate`. The organization owner can always call this
     * endpoint. Once the organization has enabled IAM, so can a user whose roles allow the action.
     * Service account tokens get `403`.
     */
    fun deactivate(id: String): CompletableFuture<IamApiKeyResponse> =
        deactivate(id, ActionDeactivateParams.none())

    /** @see deactivate */
    fun deactivate(
        id: String,
        params: ActionDeactivateParams = ActionDeactivateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<IamApiKeyResponse> =
        deactivate(params.toBuilder().id(id).build(), requestOptions)

    /** @see deactivate */
    fun deactivate(
        id: String,
        params: ActionDeactivateParams = ActionDeactivateParams.none(),
    ): CompletableFuture<IamApiKeyResponse> = deactivate(id, params, RequestOptions.none())

    /** @see deactivate */
    fun deactivate(
        params: ActionDeactivateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<IamApiKeyResponse>

    /** @see deactivate */
    fun deactivate(params: ActionDeactivateParams): CompletableFuture<IamApiKeyResponse> =
        deactivate(params, RequestOptions.none())

    /** @see deactivate */
    fun deactivate(
        id: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<IamApiKeyResponse> =
        deactivate(id, ActionDeactivateParams.none(), requestOptions)

    /**
     * A view of [ActionServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ActionServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /iam/api_keys/{id}/actions/activate`, but is
         * otherwise the same as [ActionServiceAsync.activate].
         */
        fun activate(id: String): CompletableFuture<HttpResponseFor<IamApiKeyResponse>> =
            activate(id, ActionActivateParams.none())

        /** @see activate */
        fun activate(
            id: String,
            params: ActionActivateParams = ActionActivateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<IamApiKeyResponse>> =
            activate(params.toBuilder().id(id).build(), requestOptions)

        /** @see activate */
        fun activate(
            id: String,
            params: ActionActivateParams = ActionActivateParams.none(),
        ): CompletableFuture<HttpResponseFor<IamApiKeyResponse>> =
            activate(id, params, RequestOptions.none())

        /** @see activate */
        fun activate(
            params: ActionActivateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<IamApiKeyResponse>>

        /** @see activate */
        fun activate(
            params: ActionActivateParams
        ): CompletableFuture<HttpResponseFor<IamApiKeyResponse>> =
            activate(params, RequestOptions.none())

        /** @see activate */
        fun activate(
            id: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<IamApiKeyResponse>> =
            activate(id, ActionActivateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /iam/api_keys/{id}/actions/deactivate`, but is
         * otherwise the same as [ActionServiceAsync.deactivate].
         */
        fun deactivate(id: String): CompletableFuture<HttpResponseFor<IamApiKeyResponse>> =
            deactivate(id, ActionDeactivateParams.none())

        /** @see deactivate */
        fun deactivate(
            id: String,
            params: ActionDeactivateParams = ActionDeactivateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<IamApiKeyResponse>> =
            deactivate(params.toBuilder().id(id).build(), requestOptions)

        /** @see deactivate */
        fun deactivate(
            id: String,
            params: ActionDeactivateParams = ActionDeactivateParams.none(),
        ): CompletableFuture<HttpResponseFor<IamApiKeyResponse>> =
            deactivate(id, params, RequestOptions.none())

        /** @see deactivate */
        fun deactivate(
            params: ActionDeactivateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<IamApiKeyResponse>>

        /** @see deactivate */
        fun deactivate(
            params: ActionDeactivateParams
        ): CompletableFuture<HttpResponseFor<IamApiKeyResponse>> =
            deactivate(params, RequestOptions.none())

        /** @see deactivate */
        fun deactivate(
            id: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<IamApiKeyResponse>> =
            deactivate(id, ActionDeactivateParams.none(), requestOptions)
    }
}
