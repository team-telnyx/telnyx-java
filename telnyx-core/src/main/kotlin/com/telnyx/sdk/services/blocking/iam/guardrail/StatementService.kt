// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.iam.guardrail

import com.google.errorprone.annotations.MustBeClosed
import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.iam.guardrail.statements.IamGuardrailStatementResponse
import com.telnyx.sdk.models.iam.guardrail.statements.StatementCreateParams
import com.telnyx.sdk.models.iam.guardrail.statements.StatementDeleteParams
import com.telnyx.sdk.models.iam.guardrail.statements.StatementListPage
import com.telnyx.sdk.models.iam.guardrail.statements.StatementListParams
import com.telnyx.sdk.models.iam.guardrail.statements.StatementUpdateParams
import java.util.function.Consumer

/**
 * Statements on the whole organization that every request must pass while IAM is enabled, the
 * owner's included.
 */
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
    fun create(params: StatementCreateParams): IamGuardrailStatementResponse =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: StatementCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): IamGuardrailStatementResponse

    /**
     * Replaces a guardrail statement's effect and actions. Both are required.
     *
     * A change that would leave the guardrail not allowing `iam_guardrail.update` answers `422`, so
     * the first statement must allow it, for example with an allow of `*`.
     *
     * Its action is `iam_guardrail.update`.
     */
    fun update(statementId: String, params: StatementUpdateParams): IamGuardrailStatementResponse =
        update(statementId, params, RequestOptions.none())

    /** @see update */
    fun update(
        statementId: String,
        params: StatementUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): IamGuardrailStatementResponse =
        update(params.toBuilder().statementId(statementId).build(), requestOptions)

    /** @see update */
    fun update(params: StatementUpdateParams): IamGuardrailStatementResponse =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: StatementUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): IamGuardrailStatementResponse

    /**
     * Lists the statements of the organization's guardrail, oldest first. An organization without
     * statements has no guardrail.
     *
     * Its action is `iam_guardrail.read`.
     */
    fun list(): StatementListPage = list(StatementListParams.none())

    /** @see list */
    fun list(
        params: StatementListParams = StatementListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): StatementListPage

    /** @see list */
    fun list(params: StatementListParams = StatementListParams.none()): StatementListPage =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): StatementListPage =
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
    fun delete(statementId: String): IamGuardrailStatementResponse =
        delete(statementId, StatementDeleteParams.none())

    /** @see delete */
    fun delete(
        statementId: String,
        params: StatementDeleteParams = StatementDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): IamGuardrailStatementResponse =
        delete(params.toBuilder().statementId(statementId).build(), requestOptions)

    /** @see delete */
    fun delete(
        statementId: String,
        params: StatementDeleteParams = StatementDeleteParams.none(),
    ): IamGuardrailStatementResponse = delete(statementId, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: StatementDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): IamGuardrailStatementResponse

    /** @see delete */
    fun delete(params: StatementDeleteParams): IamGuardrailStatementResponse =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(statementId: String, requestOptions: RequestOptions): IamGuardrailStatementResponse =
        delete(statementId, StatementDeleteParams.none(), requestOptions)

    /** A view of [StatementService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): StatementService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /iam/guardrail/statements`, but is otherwise the
         * same as [StatementService.create].
         */
        @MustBeClosed
        fun create(params: StatementCreateParams): HttpResponseFor<IamGuardrailStatementResponse> =
            create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: StatementCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<IamGuardrailStatementResponse>

        /**
         * Returns a raw HTTP response for `put /iam/guardrail/statements/{statement_id}`, but is
         * otherwise the same as [StatementService.update].
         */
        @MustBeClosed
        fun update(
            statementId: String,
            params: StatementUpdateParams,
        ): HttpResponseFor<IamGuardrailStatementResponse> =
            update(statementId, params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            statementId: String,
            params: StatementUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<IamGuardrailStatementResponse> =
            update(params.toBuilder().statementId(statementId).build(), requestOptions)

        /** @see update */
        @MustBeClosed
        fun update(params: StatementUpdateParams): HttpResponseFor<IamGuardrailStatementResponse> =
            update(params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            params: StatementUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<IamGuardrailStatementResponse>

        /**
         * Returns a raw HTTP response for `get /iam/guardrail/statements`, but is otherwise the
         * same as [StatementService.list].
         */
        @MustBeClosed
        fun list(): HttpResponseFor<StatementListPage> = list(StatementListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: StatementListParams = StatementListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<StatementListPage>

        /** @see list */
        @MustBeClosed
        fun list(
            params: StatementListParams = StatementListParams.none()
        ): HttpResponseFor<StatementListPage> = list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(requestOptions: RequestOptions): HttpResponseFor<StatementListPage> =
            list(StatementListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /iam/guardrail/statements/{statement_id}`, but is
         * otherwise the same as [StatementService.delete].
         */
        @MustBeClosed
        fun delete(statementId: String): HttpResponseFor<IamGuardrailStatementResponse> =
            delete(statementId, StatementDeleteParams.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            statementId: String,
            params: StatementDeleteParams = StatementDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<IamGuardrailStatementResponse> =
            delete(params.toBuilder().statementId(statementId).build(), requestOptions)

        /** @see delete */
        @MustBeClosed
        fun delete(
            statementId: String,
            params: StatementDeleteParams = StatementDeleteParams.none(),
        ): HttpResponseFor<IamGuardrailStatementResponse> =
            delete(statementId, params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            params: StatementDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<IamGuardrailStatementResponse>

        /** @see delete */
        @MustBeClosed
        fun delete(params: StatementDeleteParams): HttpResponseFor<IamGuardrailStatementResponse> =
            delete(params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            statementId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<IamGuardrailStatementResponse> =
            delete(statementId, StatementDeleteParams.none(), requestOptions)
    }
}
