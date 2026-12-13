// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.iam

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.iam.actions.ActionListPageAsync
import com.telnyx.sdk.models.iam.actions.ActionListParams
import com.telnyx.sdk.models.iam.actions.ActionRetrieveParams
import com.telnyx.sdk.models.iam.actions.ActionRetrieveResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** The catalog of actions that routes declare and statements allow or deny. */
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
     * Returns one action of the catalog and the operations it covers.
     *
     * Its action is `actions.read`. The organization owner can always call this endpoint. Once the
     * organization has enabled IAM, so can a user whose roles allow the action. Service account
     * tokens get `403`.
     */
    fun retrieve(id: String): CompletableFuture<ActionRetrieveResponse> =
        retrieve(id, ActionRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        id: String,
        params: ActionRetrieveParams = ActionRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ActionRetrieveResponse> =
        retrieve(params.toBuilder().id(id).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        id: String,
        params: ActionRetrieveParams = ActionRetrieveParams.none(),
    ): CompletableFuture<ActionRetrieveResponse> = retrieve(id, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: ActionRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ActionRetrieveResponse>

    /** @see retrieve */
    fun retrieve(params: ActionRetrieveParams): CompletableFuture<ActionRetrieveResponse> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        id: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<ActionRetrieveResponse> =
        retrieve(id, ActionRetrieveParams.none(), requestOptions)

    /**
     * Lists the actions that routes declare and statements allow or deny, with the operations each
     * action covers. The catalog is the same for every organization. Search it by action ID,
     * description, or path, or filter it by product or by the path of an operation.
     *
     * Its action is `actions.read`. The organization owner can always call this endpoint. Once the
     * organization has enabled IAM, so can a user whose roles allow the action. Service account
     * tokens get `403`.
     */
    fun list(): CompletableFuture<ActionListPageAsync> = list(ActionListParams.none())

    /** @see list */
    fun list(
        params: ActionListParams = ActionListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ActionListPageAsync>

    /** @see list */
    fun list(
        params: ActionListParams = ActionListParams.none()
    ): CompletableFuture<ActionListPageAsync> = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<ActionListPageAsync> =
        list(ActionListParams.none(), requestOptions)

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
         * Returns a raw HTTP response for `get /iam/actions/{id}`, but is otherwise the same as
         * [ActionServiceAsync.retrieve].
         */
        fun retrieve(id: String): CompletableFuture<HttpResponseFor<ActionRetrieveResponse>> =
            retrieve(id, ActionRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            id: String,
            params: ActionRetrieveParams = ActionRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ActionRetrieveResponse>> =
            retrieve(params.toBuilder().id(id).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            id: String,
            params: ActionRetrieveParams = ActionRetrieveParams.none(),
        ): CompletableFuture<HttpResponseFor<ActionRetrieveResponse>> =
            retrieve(id, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: ActionRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ActionRetrieveResponse>>

        /** @see retrieve */
        fun retrieve(
            params: ActionRetrieveParams
        ): CompletableFuture<HttpResponseFor<ActionRetrieveResponse>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            id: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ActionRetrieveResponse>> =
            retrieve(id, ActionRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /iam/actions`, but is otherwise the same as
         * [ActionServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<ActionListPageAsync>> =
            list(ActionListParams.none())

        /** @see list */
        fun list(
            params: ActionListParams = ActionListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ActionListPageAsync>>

        /** @see list */
        fun list(
            params: ActionListParams = ActionListParams.none()
        ): CompletableFuture<HttpResponseFor<ActionListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<ActionListPageAsync>> =
            list(ActionListParams.none(), requestOptions)
    }
}
