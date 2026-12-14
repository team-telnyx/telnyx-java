// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.iam

import com.google.errorprone.annotations.MustBeClosed
import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.iam.actions.ActionListPage
import com.telnyx.sdk.models.iam.actions.ActionListParams
import com.telnyx.sdk.models.iam.actions.ActionRetrieveParams
import com.telnyx.sdk.models.iam.actions.ActionRetrieveResponse
import java.util.function.Consumer

/** The catalog of actions that routes declare and statements allow or deny. */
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
     * Returns one action of the catalog and the operations it covers.
     *
     * Its action is `actions.read`. The organization owner can always call this endpoint. Once the
     * organization has enabled IAM, so can a user whose roles allow the action. Service account
     * tokens get `403`.
     */
    fun retrieve(id: String): ActionRetrieveResponse = retrieve(id, ActionRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        id: String,
        params: ActionRetrieveParams = ActionRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ActionRetrieveResponse = retrieve(params.toBuilder().id(id).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        id: String,
        params: ActionRetrieveParams = ActionRetrieveParams.none(),
    ): ActionRetrieveResponse = retrieve(id, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: ActionRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ActionRetrieveResponse

    /** @see retrieve */
    fun retrieve(params: ActionRetrieveParams): ActionRetrieveResponse =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(id: String, requestOptions: RequestOptions): ActionRetrieveResponse =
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
    fun list(): ActionListPage = list(ActionListParams.none())

    /** @see list */
    fun list(
        params: ActionListParams = ActionListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ActionListPage

    /** @see list */
    fun list(params: ActionListParams = ActionListParams.none()): ActionListPage =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): ActionListPage =
        list(ActionListParams.none(), requestOptions)

    /** A view of [ActionService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): ActionService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /iam/actions/{id}`, but is otherwise the same as
         * [ActionService.retrieve].
         */
        @MustBeClosed
        fun retrieve(id: String): HttpResponseFor<ActionRetrieveResponse> =
            retrieve(id, ActionRetrieveParams.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            id: String,
            params: ActionRetrieveParams = ActionRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ActionRetrieveResponse> =
            retrieve(params.toBuilder().id(id).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            id: String,
            params: ActionRetrieveParams = ActionRetrieveParams.none(),
        ): HttpResponseFor<ActionRetrieveResponse> = retrieve(id, params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: ActionRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ActionRetrieveResponse>

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(params: ActionRetrieveParams): HttpResponseFor<ActionRetrieveResponse> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            id: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ActionRetrieveResponse> =
            retrieve(id, ActionRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /iam/actions`, but is otherwise the same as
         * [ActionService.list].
         */
        @MustBeClosed fun list(): HttpResponseFor<ActionListPage> = list(ActionListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: ActionListParams = ActionListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ActionListPage>

        /** @see list */
        @MustBeClosed
        fun list(
            params: ActionListParams = ActionListParams.none()
        ): HttpResponseFor<ActionListPage> = list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(requestOptions: RequestOptions): HttpResponseFor<ActionListPage> =
            list(ActionListParams.none(), requestOptions)
    }
}
