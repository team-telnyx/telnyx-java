// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.iam

import com.google.errorprone.annotations.MustBeClosed
import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.iam.grants.GrantCreateParams
import com.telnyx.sdk.models.iam.grants.GrantDeleteParams
import com.telnyx.sdk.models.iam.grants.GrantListPage
import com.telnyx.sdk.models.iam.grants.GrantListParams
import com.telnyx.sdk.models.iam.grants.IamGrantResponse
import java.util.function.Consumer

/** Which users and service accounts hold which roles. */
interface GrantService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): GrantService

    /**
     * Gives one of the organization's roles to a user or a service account of the organization. A
     * grant cannot name the organization owner, who holds no roles. A principal holds at most 10
     * grants, and a role it already holds cannot be granted again. Once the organization has
     * enabled IAM, the granted roles decide what the principal may do. A change applies to new
     * requests within five seconds.
     *
     * Only the organization owner can call this endpoint. Its action is `iam_grants.create`. Other
     * users and service account tokens get `403`.
     */
    fun create(params: GrantCreateParams): IamGrantResponse = create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: GrantCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): IamGrantResponse

    /**
     * Lists the organization's grants, newest first. Filter by role to see who holds it, or by
     * principal to see the roles a user or a service account holds.
     *
     * Only the organization owner can call this endpoint. Its action is `iam_grants.read`. Other
     * users and service account tokens get `403`.
     */
    fun list(): GrantListPage = list(GrantListParams.none())

    /** @see list */
    fun list(
        params: GrantListParams = GrantListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): GrantListPage

    /** @see list */
    fun list(params: GrantListParams = GrantListParams.none()): GrantListPage =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): GrantListPage =
        list(GrantListParams.none(), requestOptions)

    /**
     * Revokes a grant, so the principal no longer holds the role. While IAM is enabled, a user or a
     * service account left without grants is refused every action, apart from the seven actions a
     * user signed in with a session or an OAuth token always keeps: `account_levels.read`,
     * `in_app_notification.read`, `organization.read`, `self.read`, `self.update`, `whoami.read`,
     * and `workspace.read`. A change applies to new requests within five seconds.
     *
     * Only the organization owner can call this endpoint. Its action is `iam_grants.delete`. Other
     * users and service account tokens get `403`.
     */
    fun delete(id: String): IamGrantResponse = delete(id, GrantDeleteParams.none())

    /** @see delete */
    fun delete(
        id: String,
        params: GrantDeleteParams = GrantDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): IamGrantResponse = delete(params.toBuilder().id(id).build(), requestOptions)

    /** @see delete */
    fun delete(id: String, params: GrantDeleteParams = GrantDeleteParams.none()): IamGrantResponse =
        delete(id, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: GrantDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): IamGrantResponse

    /** @see delete */
    fun delete(params: GrantDeleteParams): IamGrantResponse = delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(id: String, requestOptions: RequestOptions): IamGrantResponse =
        delete(id, GrantDeleteParams.none(), requestOptions)

    /** A view of [GrantService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): GrantService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /iam/grants`, but is otherwise the same as
         * [GrantService.create].
         */
        @MustBeClosed
        fun create(params: GrantCreateParams): HttpResponseFor<IamGrantResponse> =
            create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: GrantCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<IamGrantResponse>

        /**
         * Returns a raw HTTP response for `get /iam/grants`, but is otherwise the same as
         * [GrantService.list].
         */
        @MustBeClosed fun list(): HttpResponseFor<GrantListPage> = list(GrantListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: GrantListParams = GrantListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<GrantListPage>

        /** @see list */
        @MustBeClosed
        fun list(params: GrantListParams = GrantListParams.none()): HttpResponseFor<GrantListPage> =
            list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(requestOptions: RequestOptions): HttpResponseFor<GrantListPage> =
            list(GrantListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /iam/grants/{id}`, but is otherwise the same as
         * [GrantService.delete].
         */
        @MustBeClosed
        fun delete(id: String): HttpResponseFor<IamGrantResponse> =
            delete(id, GrantDeleteParams.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            id: String,
            params: GrantDeleteParams = GrantDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<IamGrantResponse> =
            delete(params.toBuilder().id(id).build(), requestOptions)

        /** @see delete */
        @MustBeClosed
        fun delete(
            id: String,
            params: GrantDeleteParams = GrantDeleteParams.none(),
        ): HttpResponseFor<IamGrantResponse> = delete(id, params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            params: GrantDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<IamGrantResponse>

        /** @see delete */
        @MustBeClosed
        fun delete(params: GrantDeleteParams): HttpResponseFor<IamGrantResponse> =
            delete(params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(id: String, requestOptions: RequestOptions): HttpResponseFor<IamGrantResponse> =
            delete(id, GrantDeleteParams.none(), requestOptions)
    }
}
