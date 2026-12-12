// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.iam.roles

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.iam.roles.statements.IamRoleStatementResponse
import com.telnyx.sdk.models.iam.roles.statements.StatementCreateParams
import com.telnyx.sdk.models.iam.roles.statements.StatementDeleteParams
import com.telnyx.sdk.models.iam.roles.statements.StatementListPageAsync
import com.telnyx.sdk.models.iam.roles.statements.StatementListParams
import com.telnyx.sdk.models.iam.roles.statements.StatementUpdateParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** The statements of a role, each allowing or denying a list of actions. */
interface StatementServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): StatementServiceAsync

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
    fun create(
        roleId: String,
        params: StatementCreateParams,
    ): CompletableFuture<IamRoleStatementResponse> = create(roleId, params, RequestOptions.none())

    /** @see create */
    fun create(
        roleId: String,
        params: StatementCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<IamRoleStatementResponse> =
        create(params.toBuilder().roleId(roleId).build(), requestOptions)

    /** @see create */
    fun create(params: StatementCreateParams): CompletableFuture<IamRoleStatementResponse> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: StatementCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<IamRoleStatementResponse>

    /**
     * Replaces a statement's effect, actions, and conditions. `effect` and `actions` are required,
     * and leaving out `conditions` clears them. A change applies to new requests within five
     * seconds.
     *
     * Its action is `iam_roles.update`. The organization owner can always call this endpoint. Once
     * the organization has enabled IAM, so can a user whose roles allow the action. Service account
     * tokens get `403`.
     */
    fun update(
        statementId: String,
        params: StatementUpdateParams,
    ): CompletableFuture<IamRoleStatementResponse> =
        update(statementId, params, RequestOptions.none())

    /** @see update */
    fun update(
        statementId: String,
        params: StatementUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<IamRoleStatementResponse> =
        update(params.toBuilder().statementId(statementId).build(), requestOptions)

    /** @see update */
    fun update(params: StatementUpdateParams): CompletableFuture<IamRoleStatementResponse> =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: StatementUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<IamRoleStatementResponse>

    /**
     * Lists a role's statements, oldest first.
     *
     * Its action is `iam_roles.read`. The organization owner can always call this endpoint. Once
     * the organization has enabled IAM, so can a user whose roles allow the action. Service account
     * tokens get `403`.
     */
    fun list(roleId: String): CompletableFuture<StatementListPageAsync> =
        list(roleId, StatementListParams.none())

    /** @see list */
    fun list(
        roleId: String,
        params: StatementListParams = StatementListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<StatementListPageAsync> =
        list(params.toBuilder().roleId(roleId).build(), requestOptions)

    /** @see list */
    fun list(
        roleId: String,
        params: StatementListParams = StatementListParams.none(),
    ): CompletableFuture<StatementListPageAsync> = list(roleId, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: StatementListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<StatementListPageAsync>

    /** @see list */
    fun list(params: StatementListParams): CompletableFuture<StatementListPageAsync> =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(
        roleId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<StatementListPageAsync> =
        list(roleId, StatementListParams.none(), requestOptions)

    /**
     * Deletes one statement from a role. A role without statements allows nothing.
     *
     * Its action is `iam_roles.update`. The organization owner can always call this endpoint. Once
     * the organization has enabled IAM, so can a user whose roles allow the action. Service account
     * tokens get `403`.
     */
    fun delete(
        statementId: String,
        params: StatementDeleteParams,
    ): CompletableFuture<IamRoleStatementResponse> =
        delete(statementId, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        statementId: String,
        params: StatementDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<IamRoleStatementResponse> =
        delete(params.toBuilder().statementId(statementId).build(), requestOptions)

    /** @see delete */
    fun delete(params: StatementDeleteParams): CompletableFuture<IamRoleStatementResponse> =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: StatementDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<IamRoleStatementResponse>

    /**
     * A view of [StatementServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): StatementServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /iam/roles/{role_id}/statements`, but is otherwise
         * the same as [StatementServiceAsync.create].
         */
        fun create(
            roleId: String,
            params: StatementCreateParams,
        ): CompletableFuture<HttpResponseFor<IamRoleStatementResponse>> =
            create(roleId, params, RequestOptions.none())

        /** @see create */
        fun create(
            roleId: String,
            params: StatementCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<IamRoleStatementResponse>> =
            create(params.toBuilder().roleId(roleId).build(), requestOptions)

        /** @see create */
        fun create(
            params: StatementCreateParams
        ): CompletableFuture<HttpResponseFor<IamRoleStatementResponse>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: StatementCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<IamRoleStatementResponse>>

        /**
         * Returns a raw HTTP response for `put /iam/roles/{role_id}/statements/{statement_id}`, but
         * is otherwise the same as [StatementServiceAsync.update].
         */
        fun update(
            statementId: String,
            params: StatementUpdateParams,
        ): CompletableFuture<HttpResponseFor<IamRoleStatementResponse>> =
            update(statementId, params, RequestOptions.none())

        /** @see update */
        fun update(
            statementId: String,
            params: StatementUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<IamRoleStatementResponse>> =
            update(params.toBuilder().statementId(statementId).build(), requestOptions)

        /** @see update */
        fun update(
            params: StatementUpdateParams
        ): CompletableFuture<HttpResponseFor<IamRoleStatementResponse>> =
            update(params, RequestOptions.none())

        /** @see update */
        fun update(
            params: StatementUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<IamRoleStatementResponse>>

        /**
         * Returns a raw HTTP response for `get /iam/roles/{role_id}/statements`, but is otherwise
         * the same as [StatementServiceAsync.list].
         */
        fun list(roleId: String): CompletableFuture<HttpResponseFor<StatementListPageAsync>> =
            list(roleId, StatementListParams.none())

        /** @see list */
        fun list(
            roleId: String,
            params: StatementListParams = StatementListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<StatementListPageAsync>> =
            list(params.toBuilder().roleId(roleId).build(), requestOptions)

        /** @see list */
        fun list(
            roleId: String,
            params: StatementListParams = StatementListParams.none(),
        ): CompletableFuture<HttpResponseFor<StatementListPageAsync>> =
            list(roleId, params, RequestOptions.none())

        /** @see list */
        fun list(
            params: StatementListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<StatementListPageAsync>>

        /** @see list */
        fun list(
            params: StatementListParams
        ): CompletableFuture<HttpResponseFor<StatementListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            roleId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<StatementListPageAsync>> =
            list(roleId, StatementListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /iam/roles/{role_id}/statements/{statement_id}`,
         * but is otherwise the same as [StatementServiceAsync.delete].
         */
        fun delete(
            statementId: String,
            params: StatementDeleteParams,
        ): CompletableFuture<HttpResponseFor<IamRoleStatementResponse>> =
            delete(statementId, params, RequestOptions.none())

        /** @see delete */
        fun delete(
            statementId: String,
            params: StatementDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<IamRoleStatementResponse>> =
            delete(params.toBuilder().statementId(statementId).build(), requestOptions)

        /** @see delete */
        fun delete(
            params: StatementDeleteParams
        ): CompletableFuture<HttpResponseFor<IamRoleStatementResponse>> =
            delete(params, RequestOptions.none())

        /** @see delete */
        fun delete(
            params: StatementDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<IamRoleStatementResponse>>
    }
}
