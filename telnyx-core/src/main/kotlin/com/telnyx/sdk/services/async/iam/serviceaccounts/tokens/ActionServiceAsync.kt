// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.iam.serviceaccounts.tokens

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.iam.serviceaccounts.tokens.IamServiceAccountTokenResponse
import com.telnyx.sdk.models.iam.serviceaccounts.tokens.actions.ActionActivateParams
import com.telnyx.sdk.models.iam.serviceaccounts.tokens.actions.ActionDeactivateParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** The credentials a service account authenticates with. */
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
     * Sets a token to `active`. The service account must be active. A token authenticates while it
     * is `active`, its service account is `active`, and it has not expired.
     *
     * Its action is `service_account_tokens.activate`. The organization owner can always call this
     * endpoint. Once the organization has enabled IAM, so can a user whose roles allow the action.
     * Service account tokens get `403`.
     */
    fun activate(
        tokenId: String,
        params: ActionActivateParams,
    ): CompletableFuture<IamServiceAccountTokenResponse> =
        activate(tokenId, params, RequestOptions.none())

    /** @see activate */
    fun activate(
        tokenId: String,
        params: ActionActivateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<IamServiceAccountTokenResponse> =
        activate(params.toBuilder().tokenId(tokenId).build(), requestOptions)

    /** @see activate */
    fun activate(params: ActionActivateParams): CompletableFuture<IamServiceAccountTokenResponse> =
        activate(params, RequestOptions.none())

    /** @see activate */
    fun activate(
        params: ActionActivateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<IamServiceAccountTokenResponse>

    /**
     * Sets a token to `inactive`, so it stops authenticating until it is activated again. The
     * service account must be active. To stop every token of a service account at once, disable the
     * service account.
     *
     * Its action is `service_account_tokens.deactivate`. The organization owner can always call
     * this endpoint. Once the organization has enabled IAM, so can a user whose roles allow the
     * action. Service account tokens get `403`.
     */
    fun deactivate(
        tokenId: String,
        params: ActionDeactivateParams,
    ): CompletableFuture<IamServiceAccountTokenResponse> =
        deactivate(tokenId, params, RequestOptions.none())

    /** @see deactivate */
    fun deactivate(
        tokenId: String,
        params: ActionDeactivateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<IamServiceAccountTokenResponse> =
        deactivate(params.toBuilder().tokenId(tokenId).build(), requestOptions)

    /** @see deactivate */
    fun deactivate(
        params: ActionDeactivateParams
    ): CompletableFuture<IamServiceAccountTokenResponse> = deactivate(params, RequestOptions.none())

    /** @see deactivate */
    fun deactivate(
        params: ActionDeactivateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<IamServiceAccountTokenResponse>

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
         * Returns a raw HTTP response for `post
         * /iam/service_accounts/{id}/tokens/{token_id}/actions/activate`, but is otherwise the same
         * as [ActionServiceAsync.activate].
         */
        fun activate(
            tokenId: String,
            params: ActionActivateParams,
        ): CompletableFuture<HttpResponseFor<IamServiceAccountTokenResponse>> =
            activate(tokenId, params, RequestOptions.none())

        /** @see activate */
        fun activate(
            tokenId: String,
            params: ActionActivateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<IamServiceAccountTokenResponse>> =
            activate(params.toBuilder().tokenId(tokenId).build(), requestOptions)

        /** @see activate */
        fun activate(
            params: ActionActivateParams
        ): CompletableFuture<HttpResponseFor<IamServiceAccountTokenResponse>> =
            activate(params, RequestOptions.none())

        /** @see activate */
        fun activate(
            params: ActionActivateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<IamServiceAccountTokenResponse>>

        /**
         * Returns a raw HTTP response for `post
         * /iam/service_accounts/{id}/tokens/{token_id}/actions/deactivate`, but is otherwise the
         * same as [ActionServiceAsync.deactivate].
         */
        fun deactivate(
            tokenId: String,
            params: ActionDeactivateParams,
        ): CompletableFuture<HttpResponseFor<IamServiceAccountTokenResponse>> =
            deactivate(tokenId, params, RequestOptions.none())

        /** @see deactivate */
        fun deactivate(
            tokenId: String,
            params: ActionDeactivateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<IamServiceAccountTokenResponse>> =
            deactivate(params.toBuilder().tokenId(tokenId).build(), requestOptions)

        /** @see deactivate */
        fun deactivate(
            params: ActionDeactivateParams
        ): CompletableFuture<HttpResponseFor<IamServiceAccountTokenResponse>> =
            deactivate(params, RequestOptions.none())

        /** @see deactivate */
        fun deactivate(
            params: ActionDeactivateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<IamServiceAccountTokenResponse>>
    }
}
