// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking

import com.google.errorprone.annotations.MustBeClosed
import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.iam.IamExplainParams
import com.telnyx.sdk.models.iam.IamExplainResponse
import com.telnyx.sdk.models.iam.IamRetrieveAccessLogsParams
import com.telnyx.sdk.models.iam.IamRetrieveAccessLogsResponse
import com.telnyx.sdk.models.iam.IamSimulateParams
import com.telnyx.sdk.models.iam.IamSimulateResponse
import com.telnyx.sdk.services.blocking.iam.ActionService
import com.telnyx.sdk.services.blocking.iam.ApiKeyService
import com.telnyx.sdk.services.blocking.iam.GrantService
import com.telnyx.sdk.services.blocking.iam.GuardrailService
import com.telnyx.sdk.services.blocking.iam.RoleService
import com.telnyx.sdk.services.blocking.iam.ServiceAccountService
import com.telnyx.sdk.services.blocking.iam.SettingService
import java.util.function.Consumer

interface IamService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): IamService

    /** The catalog of actions that routes declare and statements allow or deny. */
    fun actions(): ActionService

    /** The API keys of every user of the organization, the owner's included. */
    fun apiKeys(): ApiKeyService

    /** Which users and service accounts hold which roles. */
    fun grants(): GrantService

    /**
     * Named sets of statements that the organization gives to users and service accounts with
     * grants.
     */
    fun roles(): RoleService

    /** Principals for workloads, such as servers, pipelines, and integrations. */
    fun serviceAccounts(): ServiceAccountService

    /** Whether the organization has enabled IAM. */
    fun settings(): SettingService

    /**
     * Statements on the whole organization that every request must pass while IAM is enabled, the
     * owner's included.
     */
    fun guardrail(): GuardrailService

    /**
     * Returns what IAM decides for one action and one user or service account of the organization,
     * from the principal's current grants, with the roles behind the decision. Nothing is changed.
     *
     * The action is an exact action ID, and a wildcard or an unknown action answers `422`. Explain
     * decides for the principal, not for a credential, so it does not apply an API key's scope.
     * While the organization has enabled IAM, explain applies the organization's guardrail, to the
     * owner too. For a user other than the owner and one of the seven actions a signed-in user
     * always keeps, it answers `allow` whether or not IAM is enabled. Explain does not check that
     * the principal exists, so an unknown ID is decided like a principal without grants.
     *
     * Its action is `iam.explain`. The organization owner can always call this endpoint. Once the
     * organization has enabled IAM, so can a user whose roles allow the action. Service account
     * tokens get `403`.
     */
    fun explain(params: IamExplainParams): IamExplainResponse =
        explain(params, RequestOptions.none())

    /** @see explain */
    fun explain(
        params: IamExplainParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): IamExplainResponse

    /**
     * Lists the organization's requests that IAM allowed or denied, oldest first, with the action
     * each needed, the decision, the reason, and the roles behind it. Requests IAM does not decide
     * are not listed. The organization owner's requests appear only when IAM refuses them, and an
     * organization that has not enabled IAM has entries only for the seven actions a signed-in user
     * always keeps, apart from requests sent into it from a manager organization.
     *
     * A request sent into a managed organization with `X-Managed-Account-Id` is decided for its
     * sender but listed in the managed organization's access logs, with the managed organization's
     * ID as `user_id`. For such a request, the sender's organization lists only a refused
     * `managed_account.impersonate`.
     *
     * The time range runs from `start_time` to `end_time` and spans at most 14 days. `end_time`
     * defaults to now, and `start_time` to 14 days before `end_time`. Pages hold up to 500 entries,
     * 249 by default. Pass `metadata.cursors.after` as `page[after]` to get the next page.
     *
     * Its action is `iam_access_logs.read`. The organization owner can always call this endpoint.
     * Once the organization has enabled IAM, so can a user whose roles allow the action. Service
     * account tokens get `403`.
     */
    fun retrieveAccessLogs(): IamRetrieveAccessLogsResponse =
        retrieveAccessLogs(IamRetrieveAccessLogsParams.none())

    /** @see retrieveAccessLogs */
    fun retrieveAccessLogs(
        params: IamRetrieveAccessLogsParams = IamRetrieveAccessLogsParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): IamRetrieveAccessLogsResponse

    /** @see retrieveAccessLogs */
    fun retrieveAccessLogs(
        params: IamRetrieveAccessLogsParams = IamRetrieveAccessLogsParams.none()
    ): IamRetrieveAccessLogsResponse = retrieveAccessLogs(params, RequestOptions.none())

    /** @see retrieveAccessLogs */
    fun retrieveAccessLogs(requestOptions: RequestOptions): IamRetrieveAccessLogsResponse =
        retrieveAccessLogs(IamRetrieveAccessLogsParams.none(), requestOptions)

    /**
     * Decides a list of requests for a user or a service account as if it held exactly the given
     * roles instead of its current grants, whether or not the organization has enabled IAM. Nothing
     * is changed, so this is how a role is tested before it is granted. One decision comes back per
     * request, in the same order.
     *
     * A simulate names 1 to 10 roles of the organization and 1 to 50 requests, each an exact action
     * ID. A role of another organization, a wildcard, or an unknown action answers `422`. Simulate
     * decides from the given roles only, so it applies neither an API key's scope nor the actions a
     * signed-in user always keeps. It applies the organization's guardrail whether or not IAM is
     * enabled, to the owner too. The organization owner holds no roles, so the given roles do not
     * change the owner's decisions.
     *
     * Its action is `iam.simulate`. The organization owner can always call this endpoint. Once the
     * organization has enabled IAM, so can a user whose roles allow the action. Service account
     * tokens get `403`.
     */
    fun simulate(params: IamSimulateParams): IamSimulateResponse =
        simulate(params, RequestOptions.none())

    /** @see simulate */
    fun simulate(
        params: IamSimulateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): IamSimulateResponse

    /** A view of [IamService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): IamService.WithRawResponse

        /** The catalog of actions that routes declare and statements allow or deny. */
        fun actions(): ActionService.WithRawResponse

        /** The API keys of every user of the organization, the owner's included. */
        fun apiKeys(): ApiKeyService.WithRawResponse

        /** Which users and service accounts hold which roles. */
        fun grants(): GrantService.WithRawResponse

        /**
         * Named sets of statements that the organization gives to users and service accounts with
         * grants.
         */
        fun roles(): RoleService.WithRawResponse

        /** Principals for workloads, such as servers, pipelines, and integrations. */
        fun serviceAccounts(): ServiceAccountService.WithRawResponse

        /** Whether the organization has enabled IAM. */
        fun settings(): SettingService.WithRawResponse

        /**
         * Statements on the whole organization that every request must pass while IAM is enabled,
         * the owner's included.
         */
        fun guardrail(): GuardrailService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /iam/explain`, but is otherwise the same as
         * [IamService.explain].
         */
        @MustBeClosed
        fun explain(params: IamExplainParams): HttpResponseFor<IamExplainResponse> =
            explain(params, RequestOptions.none())

        /** @see explain */
        @MustBeClosed
        fun explain(
            params: IamExplainParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<IamExplainResponse>

        /**
         * Returns a raw HTTP response for `get /iam/access_logs`, but is otherwise the same as
         * [IamService.retrieveAccessLogs].
         */
        @MustBeClosed
        fun retrieveAccessLogs(): HttpResponseFor<IamRetrieveAccessLogsResponse> =
            retrieveAccessLogs(IamRetrieveAccessLogsParams.none())

        /** @see retrieveAccessLogs */
        @MustBeClosed
        fun retrieveAccessLogs(
            params: IamRetrieveAccessLogsParams = IamRetrieveAccessLogsParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<IamRetrieveAccessLogsResponse>

        /** @see retrieveAccessLogs */
        @MustBeClosed
        fun retrieveAccessLogs(
            params: IamRetrieveAccessLogsParams = IamRetrieveAccessLogsParams.none()
        ): HttpResponseFor<IamRetrieveAccessLogsResponse> =
            retrieveAccessLogs(params, RequestOptions.none())

        /** @see retrieveAccessLogs */
        @MustBeClosed
        fun retrieveAccessLogs(
            requestOptions: RequestOptions
        ): HttpResponseFor<IamRetrieveAccessLogsResponse> =
            retrieveAccessLogs(IamRetrieveAccessLogsParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /iam/simulate`, but is otherwise the same as
         * [IamService.simulate].
         */
        @MustBeClosed
        fun simulate(params: IamSimulateParams): HttpResponseFor<IamSimulateResponse> =
            simulate(params, RequestOptions.none())

        /** @see simulate */
        @MustBeClosed
        fun simulate(
            params: IamSimulateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<IamSimulateResponse>
    }
}
