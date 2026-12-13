// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.iam

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.iam.roles.IamRoleResponse
import com.telnyx.sdk.models.iam.roles.RoleCreateParams
import com.telnyx.sdk.models.iam.roles.RoleDeleteParams
import com.telnyx.sdk.models.iam.roles.RoleListPageAsync
import com.telnyx.sdk.models.iam.roles.RoleListParams
import com.telnyx.sdk.models.iam.roles.RoleRetrieveParams
import com.telnyx.sdk.models.iam.roles.RoleUpdateParams
import com.telnyx.sdk.services.async.iam.roles.StatementServiceAsync
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/**
 * Named sets of statements that the organization gives to users and service accounts with grants.
 */
interface RoleServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): RoleServiceAsync

    /** The statements of a role, each allowing or denying a list of actions. */
    fun statements(): StatementServiceAsync

    /**
     * Creates a role with a name and an optional description. The name must be unique in the
     * organization, without regard to case. A new role allows nothing until it has a statement. Add
     * statements with `POST /v2/iam/roles/{role_id}/statements`, and give the role to users and
     * service accounts with `POST /v2/iam/grants`.
     *
     * Its action is `iam_roles.create`. The organization owner can always call this endpoint. Once
     * the organization has enabled IAM, so can a user whose roles allow the action. Service account
     * tokens get `403`.
     */
    fun create(params: RoleCreateParams): CompletableFuture<IamRoleResponse> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: RoleCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<IamRoleResponse>

    /**
     * Returns one of the organization's roles. A role of another organization answers `404`.
     *
     * Its action is `iam_roles.read`. The organization owner can always call this endpoint. Once
     * the organization has enabled IAM, so can a user whose roles allow the action. Service account
     * tokens get `403`.
     */
    fun retrieve(id: String): CompletableFuture<IamRoleResponse> =
        retrieve(id, RoleRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        id: String,
        params: RoleRetrieveParams = RoleRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<IamRoleResponse> =
        retrieve(params.toBuilder().id(id).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        id: String,
        params: RoleRetrieveParams = RoleRetrieveParams.none(),
    ): CompletableFuture<IamRoleResponse> = retrieve(id, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: RoleRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<IamRoleResponse>

    /** @see retrieve */
    fun retrieve(params: RoleRetrieveParams): CompletableFuture<IamRoleResponse> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(id: String, requestOptions: RequestOptions): CompletableFuture<IamRoleResponse> =
        retrieve(id, RoleRetrieveParams.none(), requestOptions)

    /**
     * Changes a role's name, its description, or both. A field left out keeps its value. What a
     * role allows is changed through its statements.
     *
     * Its action is `iam_roles.update`. The organization owner can always call this endpoint. Once
     * the organization has enabled IAM, so can a user whose roles allow the action. Service account
     * tokens get `403`.
     */
    fun update(id: String): CompletableFuture<IamRoleResponse> = update(id, RoleUpdateParams.none())

    /** @see update */
    fun update(
        id: String,
        params: RoleUpdateParams = RoleUpdateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<IamRoleResponse> =
        update(params.toBuilder().id(id).build(), requestOptions)

    /** @see update */
    fun update(
        id: String,
        params: RoleUpdateParams = RoleUpdateParams.none(),
    ): CompletableFuture<IamRoleResponse> = update(id, params, RequestOptions.none())

    /** @see update */
    fun update(
        params: RoleUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<IamRoleResponse>

    /** @see update */
    fun update(params: RoleUpdateParams): CompletableFuture<IamRoleResponse> =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(id: String, requestOptions: RequestOptions): CompletableFuture<IamRoleResponse> =
        update(id, RoleUpdateParams.none(), requestOptions)

    /**
     * Lists the organization's roles, newest first.
     *
     * Its action is `iam_roles.read`. The organization owner can always call this endpoint. Once
     * the organization has enabled IAM, so can a user whose roles allow the action. Service account
     * tokens get `403`.
     */
    fun list(): CompletableFuture<RoleListPageAsync> = list(RoleListParams.none())

    /** @see list */
    fun list(
        params: RoleListParams = RoleListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<RoleListPageAsync>

    /** @see list */
    fun list(params: RoleListParams = RoleListParams.none()): CompletableFuture<RoleListPageAsync> =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<RoleListPageAsync> =
        list(RoleListParams.none(), requestOptions)

    /**
     * Deletes a role and its statements. A role that is still granted to a user or a service
     * account cannot be deleted and answers `409`, so revoke its grants first.
     *
     * Its action is `iam_roles.delete`. The organization owner can always call this endpoint. Once
     * the organization has enabled IAM, so can a user whose roles allow the action. Service account
     * tokens get `403`.
     */
    fun delete(id: String): CompletableFuture<IamRoleResponse> = delete(id, RoleDeleteParams.none())

    /** @see delete */
    fun delete(
        id: String,
        params: RoleDeleteParams = RoleDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<IamRoleResponse> =
        delete(params.toBuilder().id(id).build(), requestOptions)

    /** @see delete */
    fun delete(
        id: String,
        params: RoleDeleteParams = RoleDeleteParams.none(),
    ): CompletableFuture<IamRoleResponse> = delete(id, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: RoleDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<IamRoleResponse>

    /** @see delete */
    fun delete(params: RoleDeleteParams): CompletableFuture<IamRoleResponse> =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(id: String, requestOptions: RequestOptions): CompletableFuture<IamRoleResponse> =
        delete(id, RoleDeleteParams.none(), requestOptions)

    /** A view of [RoleServiceAsync] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): RoleServiceAsync.WithRawResponse

        /** The statements of a role, each allowing or denying a list of actions. */
        fun statements(): StatementServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /iam/roles`, but is otherwise the same as
         * [RoleServiceAsync.create].
         */
        fun create(params: RoleCreateParams): CompletableFuture<HttpResponseFor<IamRoleResponse>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: RoleCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<IamRoleResponse>>

        /**
         * Returns a raw HTTP response for `get /iam/roles/{id}`, but is otherwise the same as
         * [RoleServiceAsync.retrieve].
         */
        fun retrieve(id: String): CompletableFuture<HttpResponseFor<IamRoleResponse>> =
            retrieve(id, RoleRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            id: String,
            params: RoleRetrieveParams = RoleRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<IamRoleResponse>> =
            retrieve(params.toBuilder().id(id).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            id: String,
            params: RoleRetrieveParams = RoleRetrieveParams.none(),
        ): CompletableFuture<HttpResponseFor<IamRoleResponse>> =
            retrieve(id, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: RoleRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<IamRoleResponse>>

        /** @see retrieve */
        fun retrieve(
            params: RoleRetrieveParams
        ): CompletableFuture<HttpResponseFor<IamRoleResponse>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            id: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<IamRoleResponse>> =
            retrieve(id, RoleRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `patch /iam/roles/{id}`, but is otherwise the same as
         * [RoleServiceAsync.update].
         */
        fun update(id: String): CompletableFuture<HttpResponseFor<IamRoleResponse>> =
            update(id, RoleUpdateParams.none())

        /** @see update */
        fun update(
            id: String,
            params: RoleUpdateParams = RoleUpdateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<IamRoleResponse>> =
            update(params.toBuilder().id(id).build(), requestOptions)

        /** @see update */
        fun update(
            id: String,
            params: RoleUpdateParams = RoleUpdateParams.none(),
        ): CompletableFuture<HttpResponseFor<IamRoleResponse>> =
            update(id, params, RequestOptions.none())

        /** @see update */
        fun update(
            params: RoleUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<IamRoleResponse>>

        /** @see update */
        fun update(params: RoleUpdateParams): CompletableFuture<HttpResponseFor<IamRoleResponse>> =
            update(params, RequestOptions.none())

        /** @see update */
        fun update(
            id: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<IamRoleResponse>> =
            update(id, RoleUpdateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /iam/roles`, but is otherwise the same as
         * [RoleServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<RoleListPageAsync>> =
            list(RoleListParams.none())

        /** @see list */
        fun list(
            params: RoleListParams = RoleListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<RoleListPageAsync>>

        /** @see list */
        fun list(
            params: RoleListParams = RoleListParams.none()
        ): CompletableFuture<HttpResponseFor<RoleListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<RoleListPageAsync>> =
            list(RoleListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /iam/roles/{id}`, but is otherwise the same as
         * [RoleServiceAsync.delete].
         */
        fun delete(id: String): CompletableFuture<HttpResponseFor<IamRoleResponse>> =
            delete(id, RoleDeleteParams.none())

        /** @see delete */
        fun delete(
            id: String,
            params: RoleDeleteParams = RoleDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<IamRoleResponse>> =
            delete(params.toBuilder().id(id).build(), requestOptions)

        /** @see delete */
        fun delete(
            id: String,
            params: RoleDeleteParams = RoleDeleteParams.none(),
        ): CompletableFuture<HttpResponseFor<IamRoleResponse>> =
            delete(id, params, RequestOptions.none())

        /** @see delete */
        fun delete(
            params: RoleDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<IamRoleResponse>>

        /** @see delete */
        fun delete(params: RoleDeleteParams): CompletableFuture<HttpResponseFor<IamRoleResponse>> =
            delete(params, RequestOptions.none())

        /** @see delete */
        fun delete(
            id: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<IamRoleResponse>> =
            delete(id, RoleDeleteParams.none(), requestOptions)
    }
}
