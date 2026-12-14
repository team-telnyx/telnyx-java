// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.iam.serviceaccounts

import com.google.errorprone.annotations.MustBeClosed
import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.iam.serviceaccounts.IamServiceAccountResponse
import com.telnyx.sdk.models.iam.serviceaccounts.actions.ActionDisableParams
import com.telnyx.sdk.models.iam.serviceaccounts.actions.ActionEnableParams
import java.util.function.Consumer

/** Principals for workloads, such as servers, pipelines, and integrations. */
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
     * Sets a service account to `inactive` and deactivates every active token it holds, so none of
     * them authenticates until the service account is enabled and each token is activated again.
     *
     * Its action is `service_accounts.disable`. The organization owner can always call this
     * endpoint. Once the organization has enabled IAM, so can a user whose roles allow the action.
     * Service account tokens get `403`.
     */
    fun disable(id: String): IamServiceAccountResponse = disable(id, ActionDisableParams.none())

    /** @see disable */
    fun disable(
        id: String,
        params: ActionDisableParams = ActionDisableParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): IamServiceAccountResponse = disable(params.toBuilder().id(id).build(), requestOptions)

    /** @see disable */
    fun disable(
        id: String,
        params: ActionDisableParams = ActionDisableParams.none(),
    ): IamServiceAccountResponse = disable(id, params, RequestOptions.none())

    /** @see disable */
    fun disable(
        params: ActionDisableParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): IamServiceAccountResponse

    /** @see disable */
    fun disable(params: ActionDisableParams): IamServiceAccountResponse =
        disable(params, RequestOptions.none())

    /** @see disable */
    fun disable(id: String, requestOptions: RequestOptions): IamServiceAccountResponse =
        disable(id, ActionDisableParams.none(), requestOptions)

    /**
     * Sets a service account back to `active`. Its tokens keep their status, so a token that was
     * deactivated, including by `POST /v2/iam/service_accounts/{id}/actions/disable`, stays
     * `inactive` until it is activated.
     *
     * Its action is `service_accounts.enable`. The organization owner can always call this
     * endpoint. Once the organization has enabled IAM, so can a user whose roles allow the action.
     * Service account tokens get `403`.
     */
    fun enable(id: String): IamServiceAccountResponse = enable(id, ActionEnableParams.none())

    /** @see enable */
    fun enable(
        id: String,
        params: ActionEnableParams = ActionEnableParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): IamServiceAccountResponse = enable(params.toBuilder().id(id).build(), requestOptions)

    /** @see enable */
    fun enable(
        id: String,
        params: ActionEnableParams = ActionEnableParams.none(),
    ): IamServiceAccountResponse = enable(id, params, RequestOptions.none())

    /** @see enable */
    fun enable(
        params: ActionEnableParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): IamServiceAccountResponse

    /** @see enable */
    fun enable(params: ActionEnableParams): IamServiceAccountResponse =
        enable(params, RequestOptions.none())

    /** @see enable */
    fun enable(id: String, requestOptions: RequestOptions): IamServiceAccountResponse =
        enable(id, ActionEnableParams.none(), requestOptions)

    /** A view of [ActionService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): ActionService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /iam/service_accounts/{id}/actions/disable`, but is
         * otherwise the same as [ActionService.disable].
         */
        @MustBeClosed
        fun disable(id: String): HttpResponseFor<IamServiceAccountResponse> =
            disable(id, ActionDisableParams.none())

        /** @see disable */
        @MustBeClosed
        fun disable(
            id: String,
            params: ActionDisableParams = ActionDisableParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<IamServiceAccountResponse> =
            disable(params.toBuilder().id(id).build(), requestOptions)

        /** @see disable */
        @MustBeClosed
        fun disable(
            id: String,
            params: ActionDisableParams = ActionDisableParams.none(),
        ): HttpResponseFor<IamServiceAccountResponse> = disable(id, params, RequestOptions.none())

        /** @see disable */
        @MustBeClosed
        fun disable(
            params: ActionDisableParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<IamServiceAccountResponse>

        /** @see disable */
        @MustBeClosed
        fun disable(params: ActionDisableParams): HttpResponseFor<IamServiceAccountResponse> =
            disable(params, RequestOptions.none())

        /** @see disable */
        @MustBeClosed
        fun disable(
            id: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<IamServiceAccountResponse> =
            disable(id, ActionDisableParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /iam/service_accounts/{id}/actions/enable`, but is
         * otherwise the same as [ActionService.enable].
         */
        @MustBeClosed
        fun enable(id: String): HttpResponseFor<IamServiceAccountResponse> =
            enable(id, ActionEnableParams.none())

        /** @see enable */
        @MustBeClosed
        fun enable(
            id: String,
            params: ActionEnableParams = ActionEnableParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<IamServiceAccountResponse> =
            enable(params.toBuilder().id(id).build(), requestOptions)

        /** @see enable */
        @MustBeClosed
        fun enable(
            id: String,
            params: ActionEnableParams = ActionEnableParams.none(),
        ): HttpResponseFor<IamServiceAccountResponse> = enable(id, params, RequestOptions.none())

        /** @see enable */
        @MustBeClosed
        fun enable(
            params: ActionEnableParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<IamServiceAccountResponse>

        /** @see enable */
        @MustBeClosed
        fun enable(params: ActionEnableParams): HttpResponseFor<IamServiceAccountResponse> =
            enable(params, RequestOptions.none())

        /** @see enable */
        @MustBeClosed
        fun enable(
            id: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<IamServiceAccountResponse> =
            enable(id, ActionEnableParams.none(), requestOptions)
    }
}
