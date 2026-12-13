// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.iam.roles

import com.google.errorprone.annotations.MustBeClosed
import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.iam.roles.statements.IamRoleStatementResponse
import com.telnyx.sdk.models.iam.roles.statements.StatementCreateParams
import com.telnyx.sdk.models.iam.roles.statements.StatementDeleteParams
import com.telnyx.sdk.models.iam.roles.statements.StatementListPage
import com.telnyx.sdk.models.iam.roles.statements.StatementListParams
import com.telnyx.sdk.models.iam.roles.statements.StatementUpdateParams
import java.util.function.Consumer

/** The statements of a role, each allowing or denying a list of actions. */
interface StatementService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): StatementService

    /**
     * Adds one statement to a role. A statement has an effect, `allow` unless it says `deny`, and a
     * list of actions: exact action IDs, wildcards such as `number_order.*`, or `*`. Every entry
     * must match the catalog, and there is no upper limit on the number of entries. A role can hold
     * both an allow and a deny, such as an allow of `number.*` and a deny of `number.delete`. A
     * statement can also carry `conditions.ip`, a list of IPv4 or IPv6 addresses or CIDR ranges,
     * and then applies only to requests from those addresses. A change applies to new requests
     * within five seconds.
     *
     * Its action is `iam_roles.update`. The organization owner can always call this endpoint. Once
     * the organization has enabled IAM, so can a user whose roles allow the action. Service account
     * tokens get `403`.
     */
    fun create(roleId: String, params: StatementCreateParams): IamRoleStatementResponse =
        create(roleId, params, RequestOptions.none())

    /** @see create */
    fun create(
        roleId: String,
        params: StatementCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): IamRoleStatementResponse = create(params.toBuilder().roleId(roleId).build(), requestOptions)

    /** @see create */
    fun create(params: StatementCreateParams): IamRoleStatementResponse =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: StatementCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): IamRoleStatementResponse

    /**
     * Replaces a statement's effect, actions, and conditions. `effect` and `actions` are required,
     * and leaving out `conditions` clears them. A change applies to new requests within five
     * seconds.
     *
     * Its action is `iam_roles.update`. The organization owner can always call this endpoint. Once
     * the organization has enabled IAM, so can a user whose roles allow the action. Service account
     * tokens get `403`.
     */
    fun update(statementId: String, params: StatementUpdateParams): IamRoleStatementResponse =
        update(statementId, params, RequestOptions.none())

    /** @see update */
    fun update(
        statementId: String,
        params: StatementUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): IamRoleStatementResponse =
        update(params.toBuilder().statementId(statementId).build(), requestOptions)

    /** @see update */
    fun update(params: StatementUpdateParams): IamRoleStatementResponse =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: StatementUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): IamRoleStatementResponse

    /**
     * Lists a role's statements, oldest first.
     *
     * Its action is `iam_roles.read`. The organization owner can always call this endpoint. Once
     * the organization has enabled IAM, so can a user whose roles allow the action. Service account
     * tokens get `403`.
     */
    fun list(roleId: String): StatementListPage = list(roleId, StatementListParams.none())

    /** @see list */
    fun list(
        roleId: String,
        params: StatementListParams = StatementListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): StatementListPage = list(params.toBuilder().roleId(roleId).build(), requestOptions)

    /** @see list */
    fun list(
        roleId: String,
        params: StatementListParams = StatementListParams.none(),
    ): StatementListPage = list(roleId, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: StatementListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): StatementListPage

    /** @see list */
    fun list(params: StatementListParams): StatementListPage = list(params, RequestOptions.none())

    /** @see list */
    fun list(roleId: String, requestOptions: RequestOptions): StatementListPage =
        list(roleId, StatementListParams.none(), requestOptions)

    /**
     * Deletes one statement from a role. A role without statements allows nothing.
     *
     * Its action is `iam_roles.update`. The organization owner can always call this endpoint. Once
     * the organization has enabled IAM, so can a user whose roles allow the action. Service account
     * tokens get `403`.
     */
    fun delete(statementId: String, params: StatementDeleteParams): IamRoleStatementResponse =
        delete(statementId, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        statementId: String,
        params: StatementDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): IamRoleStatementResponse =
        delete(params.toBuilder().statementId(statementId).build(), requestOptions)

    /** @see delete */
    fun delete(params: StatementDeleteParams): IamRoleStatementResponse =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: StatementDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): IamRoleStatementResponse

    /** A view of [StatementService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): StatementService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /iam/roles/{role_id}/statements`, but is otherwise
         * the same as [StatementService.create].
         */
        @MustBeClosed
        fun create(
            roleId: String,
            params: StatementCreateParams,
        ): HttpResponseFor<IamRoleStatementResponse> = create(roleId, params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            roleId: String,
            params: StatementCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<IamRoleStatementResponse> =
            create(params.toBuilder().roleId(roleId).build(), requestOptions)

        /** @see create */
        @MustBeClosed
        fun create(params: StatementCreateParams): HttpResponseFor<IamRoleStatementResponse> =
            create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: StatementCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<IamRoleStatementResponse>

        /**
         * Returns a raw HTTP response for `put /iam/roles/{role_id}/statements/{statement_id}`, but
         * is otherwise the same as [StatementService.update].
         */
        @MustBeClosed
        fun update(
            statementId: String,
            params: StatementUpdateParams,
        ): HttpResponseFor<IamRoleStatementResponse> =
            update(statementId, params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            statementId: String,
            params: StatementUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<IamRoleStatementResponse> =
            update(params.toBuilder().statementId(statementId).build(), requestOptions)

        /** @see update */
        @MustBeClosed
        fun update(params: StatementUpdateParams): HttpResponseFor<IamRoleStatementResponse> =
            update(params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            params: StatementUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<IamRoleStatementResponse>

        /**
         * Returns a raw HTTP response for `get /iam/roles/{role_id}/statements`, but is otherwise
         * the same as [StatementService.list].
         */
        @MustBeClosed
        fun list(roleId: String): HttpResponseFor<StatementListPage> =
            list(roleId, StatementListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            roleId: String,
            params: StatementListParams = StatementListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<StatementListPage> =
            list(params.toBuilder().roleId(roleId).build(), requestOptions)

        /** @see list */
        @MustBeClosed
        fun list(
            roleId: String,
            params: StatementListParams = StatementListParams.none(),
        ): HttpResponseFor<StatementListPage> = list(roleId, params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: StatementListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<StatementListPage>

        /** @see list */
        @MustBeClosed
        fun list(params: StatementListParams): HttpResponseFor<StatementListPage> =
            list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            roleId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<StatementListPage> =
            list(roleId, StatementListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /iam/roles/{role_id}/statements/{statement_id}`,
         * but is otherwise the same as [StatementService.delete].
         */
        @MustBeClosed
        fun delete(
            statementId: String,
            params: StatementDeleteParams,
        ): HttpResponseFor<IamRoleStatementResponse> =
            delete(statementId, params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            statementId: String,
            params: StatementDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<IamRoleStatementResponse> =
            delete(params.toBuilder().statementId(statementId).build(), requestOptions)

        /** @see delete */
        @MustBeClosed
        fun delete(params: StatementDeleteParams): HttpResponseFor<IamRoleStatementResponse> =
            delete(params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            params: StatementDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<IamRoleStatementResponse>
    }
}
