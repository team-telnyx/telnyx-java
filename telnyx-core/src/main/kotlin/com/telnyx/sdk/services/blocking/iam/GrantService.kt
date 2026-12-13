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
     * Grants a role to a user, a service account, or a Mission Control organization group of the
     * organization. A principal can hold at most 10 roles, and the organization owner cannot hold
     * grants. Groups and their active members sync from Mission Control every five minutes, keeping
     * their Mission Control UUIDs.
     *
     * Its action is `iam_grants.create`. The organization owner can always call this endpoint. Once
     * the organization has enabled IAM, so can a user whose roles allow the action. Service account
     * tokens get `403`.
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
     * Its action is `iam_grants.read`. The organization owner can always call this endpoint. Once
     * the organization has enabled IAM, so can a user whose roles allow the action. Service account
     * tokens get `403`.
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
     * Its action is `iam_grants.delete`. The organization owner can always call this endpoint. Once
     * the organization has enabled IAM, so can a user whose roles allow the action. Service account
     * tokens get `403`.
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
