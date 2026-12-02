// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.iam.guardrail

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.iam.guardrail.statements.IamGuardrailStatementResponse
import com.telnyx.sdk.models.iam.guardrail.statements.StatementCreateParams
import com.telnyx.sdk.models.iam.guardrail.statements.StatementDeleteParams
import com.telnyx.sdk.models.iam.guardrail.statements.StatementListPageAsync
import com.telnyx.sdk.models.iam.guardrail.statements.StatementListParams
import com.telnyx.sdk.models.iam.guardrail.statements.StatementUpdateParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/**
 * Statements on the whole organization that every request must pass while IAM is enabled, the
 * owner's included.
 */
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
     * Adds one statement to the organization's guardrail. A statement has an effect, `allow` unless
     * it says `deny`, and a list of actions: exact action IDs, wildcards such as `number.*`, or
     * `*`. Every entry must match the catalog. Start with an allow of `*` and add denies.
     *
     * While the organization has enabled IAM, every request in it must pass the guardrail, the
     * organization owner's included: a guardrail statement must allow the request's action, and
     * none may deny it. The seven actions a signed-in user always keeps are exempt, except for the
     * owner. An organization without statements has no guardrail. The guardrail only takes away: it
     * never allows more than roles and API key scopes allow. A request sent into a managed
     * organization with `X-Managed-Account-Id` must pass the managed organization's guardrail
     * instead of the sender's own, when the managed organization has enabled IAM, whether or not
     * the sender's organization has. The sender's own guardrail still decides
     * `managed_account.impersonate`.
     *
     * A change that would leave the guardrail not allowing `iam_guardrail.update` answers `422`, so
     * the first statement must allow it, for example with an allow of `*`.
     *
     * Its action is `iam_guardrail.update`.
     */
    fun create(params: StatementCreateParams): CompletableFuture<IamGuardrailStatementResponse> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: StatementCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<IamGuardrailStatementResponse>

    /**
     * Replaces a guardrail statement's effect and actions. Both are required.
     *
     * A change that would leave the guardrail not allowing `iam_guardrail.update` answers `422`, so
     * the first statement must allow it, for example with an allow of `*`.
     *
     * Its action is `iam_guardrail.update`.
     */
    fun update(
        statementId: String,
        params: StatementUpdateParams,
    ): CompletableFuture<IamGuardrailStatementResponse> =
        update(statementId, params, RequestOptions.none())

    /** @see update */
    fun update(
        statementId: String,
        params: StatementUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<IamGuardrailStatementResponse> =
        update(params.toBuilder().statementId(statementId).build(), requestOptions)

    /** @see update */
    fun update(params: StatementUpdateParams): CompletableFuture<IamGuardrailStatementResponse> =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: StatementUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<IamGuardrailStatementResponse>

    /**
     * Lists the statements of the organization's guardrail, oldest first. An organization without
     * statements has no guardrail.
     *
     * Its action is `iam_guardrail.read`.
     */
    fun list(): CompletableFuture<StatementListPageAsync> = list(StatementListParams.none())

    /** @see list */
    fun list(
        params: StatementListParams = StatementListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<StatementListPageAsync>

    /** @see list */
    fun list(
        params: StatementListParams = StatementListParams.none()
    ): CompletableFuture<StatementListPageAsync> = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<StatementListPageAsync> =
        list(StatementListParams.none(), requestOptions)

    /**
     * Deletes one statement from the organization's guardrail. A guardrail left without statements
     * has no effect.
     *
     * A change that would leave the guardrail not allowing `iam_guardrail.update` answers `422`, so
     * the first statement must allow it, for example with an allow of `*`.
     *
     * Its action is `iam_guardrail.update`.
     */
    fun delete(statementId: String): CompletableFuture<IamGuardrailStatementResponse> =
        delete(statementId, StatementDeleteParams.none())

    /** @see delete */
    fun delete(
        statementId: String,
        params: StatementDeleteParams = StatementDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<IamGuardrailStatementResponse> =
        delete(params.toBuilder().statementId(statementId).build(), requestOptions)

    /** @see delete */
    fun delete(
        statementId: String,
        params: StatementDeleteParams = StatementDeleteParams.none(),
    ): CompletableFuture<IamGuardrailStatementResponse> =
        delete(statementId, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: StatementDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<IamGuardrailStatementResponse>

    /** @see delete */
    fun delete(params: StatementDeleteParams): CompletableFuture<IamGuardrailStatementResponse> =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(
        statementId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<IamGuardrailStatementResponse> =
        delete(statementId, StatementDeleteParams.none(), requestOptions)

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
         * Returns a raw HTTP response for `post /iam/guardrail/statements`, but is otherwise the
         * same as [StatementServiceAsync.create].
         */
        fun create(
            params: StatementCreateParams
        ): CompletableFuture<HttpResponseFor<IamGuardrailStatementResponse>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: StatementCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<IamGuardrailStatementResponse>>

        /**
         * Returns a raw HTTP response for `put /iam/guardrail/statements/{statement_id}`, but is
         * otherwise the same as [StatementServiceAsync.update].
         */
        fun update(
            statementId: String,
            params: StatementUpdateParams,
        ): CompletableFuture<HttpResponseFor<IamGuardrailStatementResponse>> =
            update(statementId, params, RequestOptions.none())

        /** @see update */
        fun update(
            statementId: String,
            params: StatementUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<IamGuardrailStatementResponse>> =
            update(params.toBuilder().statementId(statementId).build(), requestOptions)

        /** @see update */
        fun update(
            params: StatementUpdateParams
        ): CompletableFuture<HttpResponseFor<IamGuardrailStatementResponse>> =
            update(params, RequestOptions.none())

        /** @see update */
        fun update(
            params: StatementUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<IamGuardrailStatementResponse>>

        /**
         * Returns a raw HTTP response for `get /iam/guardrail/statements`, but is otherwise the
         * same as [StatementServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<StatementListPageAsync>> =
            list(StatementListParams.none())

        /** @see list */
        fun list(
            params: StatementListParams = StatementListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<StatementListPageAsync>>

        /** @see list */
        fun list(
            params: StatementListParams = StatementListParams.none()
        ): CompletableFuture<HttpResponseFor<StatementListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<StatementListPageAsync>> =
            list(StatementListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /iam/guardrail/statements/{statement_id}`, but is
         * otherwise the same as [StatementServiceAsync.delete].
         */
        fun delete(
            statementId: String
        ): CompletableFuture<HttpResponseFor<IamGuardrailStatementResponse>> =
            delete(statementId, StatementDeleteParams.none())

        /** @see delete */
        fun delete(
            statementId: String,
            params: StatementDeleteParams = StatementDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<IamGuardrailStatementResponse>> =
            delete(params.toBuilder().statementId(statementId).build(), requestOptions)

        /** @see delete */
        fun delete(
            statementId: String,
            params: StatementDeleteParams = StatementDeleteParams.none(),
        ): CompletableFuture<HttpResponseFor<IamGuardrailStatementResponse>> =
            delete(statementId, params, RequestOptions.none())

        /** @see delete */
        fun delete(
            params: StatementDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<IamGuardrailStatementResponse>>

        /** @see delete */
        fun delete(
            params: StatementDeleteParams
        ): CompletableFuture<HttpResponseFor<IamGuardrailStatementResponse>> =
            delete(params, RequestOptions.none())

        /** @see delete */
        fun delete(
            statementId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<IamGuardrailStatementResponse>> =
            delete(statementId, StatementDeleteParams.none(), requestOptions)
    }
}
