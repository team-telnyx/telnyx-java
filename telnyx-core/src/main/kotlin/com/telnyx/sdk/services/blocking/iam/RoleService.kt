// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.iam

import com.google.errorprone.annotations.MustBeClosed
import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.iam.roles.IamRoleResponse
import com.telnyx.sdk.models.iam.roles.RoleCreateParams
import com.telnyx.sdk.models.iam.roles.RoleDeleteParams
import com.telnyx.sdk.models.iam.roles.RoleListPage
import com.telnyx.sdk.models.iam.roles.RoleListParams
import com.telnyx.sdk.models.iam.roles.RoleRetrieveParams
import com.telnyx.sdk.models.iam.roles.RoleUpdateParams
import com.telnyx.sdk.services.blocking.iam.roles.StatementService
import java.util.function.Consumer

/**
 * Named sets of statements that the organization gives to users and service accounts with grants.
 */
interface RoleService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): RoleService

    /** The statements of a role, each allowing or denying a list of actions. */
    fun statements(): StatementService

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
    fun create(params: RoleCreateParams): IamRoleResponse = create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: RoleCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): IamRoleResponse

    /**
     * Returns one of the organization's roles. A role of another organization answers `404`.
     *
     * Its action is `iam_roles.read`. The organization owner can always call this endpoint. Once
     * the organization has enabled IAM, so can a user whose roles allow the action. Service account
     * tokens get `403`.
     */
    fun retrieve(id: String): IamRoleResponse = retrieve(id, RoleRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        id: String,
        params: RoleRetrieveParams = RoleRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): IamRoleResponse = retrieve(params.toBuilder().id(id).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        id: String,
        params: RoleRetrieveParams = RoleRetrieveParams.none(),
    ): IamRoleResponse = retrieve(id, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: RoleRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): IamRoleResponse

    /** @see retrieve */
    fun retrieve(params: RoleRetrieveParams): IamRoleResponse =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(id: String, requestOptions: RequestOptions): IamRoleResponse =
        retrieve(id, RoleRetrieveParams.none(), requestOptions)

    /**
     * Changes a role's name, its description, or both. A field left out keeps its value. What a
     * role allows is changed through its statements.
     *
     * Its action is `iam_roles.update`. The organization owner can always call this endpoint. Once
     * the organization has enabled IAM, so can a user whose roles allow the action. Service account
     * tokens get `403`.
     */
    fun update(id: String): IamRoleResponse = update(id, RoleUpdateParams.none())

    /** @see update */
    fun update(
        id: String,
        params: RoleUpdateParams = RoleUpdateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): IamRoleResponse = update(params.toBuilder().id(id).build(), requestOptions)

    /** @see update */
    fun update(id: String, params: RoleUpdateParams = RoleUpdateParams.none()): IamRoleResponse =
        update(id, params, RequestOptions.none())

    /** @see update */
    fun update(
        params: RoleUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): IamRoleResponse

    /** @see update */
    fun update(params: RoleUpdateParams): IamRoleResponse = update(params, RequestOptions.none())

    /** @see update */
    fun update(id: String, requestOptions: RequestOptions): IamRoleResponse =
        update(id, RoleUpdateParams.none(), requestOptions)

    /**
     * Lists the organization's roles, newest first.
     *
     * Its action is `iam_roles.read`. The organization owner can always call this endpoint. Once
     * the organization has enabled IAM, so can a user whose roles allow the action. Service account
     * tokens get `403`.
     */
    fun list(): RoleListPage = list(RoleListParams.none())

    /** @see list */
    fun list(
        params: RoleListParams = RoleListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): RoleListPage

    /** @see list */
    fun list(params: RoleListParams = RoleListParams.none()): RoleListPage =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): RoleListPage =
        list(RoleListParams.none(), requestOptions)

    /**
     * Deletes a role and its statements. A role that is still granted to a user or a service
     * account cannot be deleted and answers `409`, so revoke its grants first.
     *
     * Its action is `iam_roles.delete`. The organization owner can always call this endpoint. Once
     * the organization has enabled IAM, so can a user whose roles allow the action. Service account
     * tokens get `403`.
     */
    fun delete(id: String): IamRoleResponse = delete(id, RoleDeleteParams.none())

    /** @see delete */
    fun delete(
        id: String,
        params: RoleDeleteParams = RoleDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): IamRoleResponse = delete(params.toBuilder().id(id).build(), requestOptions)

    /** @see delete */
    fun delete(id: String, params: RoleDeleteParams = RoleDeleteParams.none()): IamRoleResponse =
        delete(id, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: RoleDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): IamRoleResponse

    /** @see delete */
    fun delete(params: RoleDeleteParams): IamRoleResponse = delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(id: String, requestOptions: RequestOptions): IamRoleResponse =
        delete(id, RoleDeleteParams.none(), requestOptions)

    /** A view of [RoleService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): RoleService.WithRawResponse

        /** The statements of a role, each allowing or denying a list of actions. */
        fun statements(): StatementService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /iam/roles`, but is otherwise the same as
         * [RoleService.create].
         */
        @MustBeClosed
        fun create(params: RoleCreateParams): HttpResponseFor<IamRoleResponse> =
            create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: RoleCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<IamRoleResponse>

        /**
         * Returns a raw HTTP response for `get /iam/roles/{id}`, but is otherwise the same as
         * [RoleService.retrieve].
         */
        @MustBeClosed
        fun retrieve(id: String): HttpResponseFor<IamRoleResponse> =
            retrieve(id, RoleRetrieveParams.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            id: String,
            params: RoleRetrieveParams = RoleRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<IamRoleResponse> =
            retrieve(params.toBuilder().id(id).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            id: String,
            params: RoleRetrieveParams = RoleRetrieveParams.none(),
        ): HttpResponseFor<IamRoleResponse> = retrieve(id, params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: RoleRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<IamRoleResponse>

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(params: RoleRetrieveParams): HttpResponseFor<IamRoleResponse> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(id: String, requestOptions: RequestOptions): HttpResponseFor<IamRoleResponse> =
            retrieve(id, RoleRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `patch /iam/roles/{id}`, but is otherwise the same as
         * [RoleService.update].
         */
        @MustBeClosed
        fun update(id: String): HttpResponseFor<IamRoleResponse> =
            update(id, RoleUpdateParams.none())

        /** @see update */
        @MustBeClosed
        fun update(
            id: String,
            params: RoleUpdateParams = RoleUpdateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<IamRoleResponse> =
            update(params.toBuilder().id(id).build(), requestOptions)

        /** @see update */
        @MustBeClosed
        fun update(
            id: String,
            params: RoleUpdateParams = RoleUpdateParams.none(),
        ): HttpResponseFor<IamRoleResponse> = update(id, params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            params: RoleUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<IamRoleResponse>

        /** @see update */
        @MustBeClosed
        fun update(params: RoleUpdateParams): HttpResponseFor<IamRoleResponse> =
            update(params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(id: String, requestOptions: RequestOptions): HttpResponseFor<IamRoleResponse> =
            update(id, RoleUpdateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /iam/roles`, but is otherwise the same as
         * [RoleService.list].
         */
        @MustBeClosed fun list(): HttpResponseFor<RoleListPage> = list(RoleListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: RoleListParams = RoleListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<RoleListPage>

        /** @see list */
        @MustBeClosed
        fun list(params: RoleListParams = RoleListParams.none()): HttpResponseFor<RoleListPage> =
            list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(requestOptions: RequestOptions): HttpResponseFor<RoleListPage> =
            list(RoleListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /iam/roles/{id}`, but is otherwise the same as
         * [RoleService.delete].
         */
        @MustBeClosed
        fun delete(id: String): HttpResponseFor<IamRoleResponse> =
            delete(id, RoleDeleteParams.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            id: String,
            params: RoleDeleteParams = RoleDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<IamRoleResponse> =
            delete(params.toBuilder().id(id).build(), requestOptions)

        /** @see delete */
        @MustBeClosed
        fun delete(
            id: String,
            params: RoleDeleteParams = RoleDeleteParams.none(),
        ): HttpResponseFor<IamRoleResponse> = delete(id, params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            params: RoleDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<IamRoleResponse>

        /** @see delete */
        @MustBeClosed
        fun delete(params: RoleDeleteParams): HttpResponseFor<IamRoleResponse> =
            delete(params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(id: String, requestOptions: RequestOptions): HttpResponseFor<IamRoleResponse> =
            delete(id, RoleDeleteParams.none(), requestOptions)
    }
}
