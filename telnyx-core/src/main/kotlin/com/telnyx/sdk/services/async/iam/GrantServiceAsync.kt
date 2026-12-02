// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.iam

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.iam.grants.GrantCreateParams
import com.telnyx.sdk.models.iam.grants.GrantDeleteParams
import com.telnyx.sdk.models.iam.grants.GrantListPageAsync
import com.telnyx.sdk.models.iam.grants.GrantListParams
import com.telnyx.sdk.models.iam.grants.IamGrantResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** Which users and service accounts hold which roles. */
interface GrantServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): GrantServiceAsync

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
    fun create(params: GrantCreateParams): CompletableFuture<IamGrantResponse> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: GrantCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<IamGrantResponse>

    /**
     * Lists the organization's grants, newest first. Filter by role to see who holds it, or by
     * principal to see the roles a user or a service account holds.
     *
     * Only the organization owner can call this endpoint. Its action is `iam_grants.read`. Other
     * users and service account tokens get `403`.
     */
    fun list(): CompletableFuture<GrantListPageAsync> = list(GrantListParams.none())

    /** @see list */
    fun list(
        params: GrantListParams = GrantListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<GrantListPageAsync>

    /** @see list */
    fun list(
        params: GrantListParams = GrantListParams.none()
    ): CompletableFuture<GrantListPageAsync> = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<GrantListPageAsync> =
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
    fun delete(id: String): CompletableFuture<IamGrantResponse> =
        delete(id, GrantDeleteParams.none())

    /** @see delete */
    fun delete(
        id: String,
        params: GrantDeleteParams = GrantDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<IamGrantResponse> =
        delete(params.toBuilder().id(id).build(), requestOptions)

    /** @see delete */
    fun delete(
        id: String,
        params: GrantDeleteParams = GrantDeleteParams.none(),
    ): CompletableFuture<IamGrantResponse> = delete(id, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: GrantDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<IamGrantResponse>

    /** @see delete */
    fun delete(params: GrantDeleteParams): CompletableFuture<IamGrantResponse> =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(id: String, requestOptions: RequestOptions): CompletableFuture<IamGrantResponse> =
        delete(id, GrantDeleteParams.none(), requestOptions)

    /** A view of [GrantServiceAsync] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): GrantServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /iam/grants`, but is otherwise the same as
         * [GrantServiceAsync.create].
         */
        fun create(
            params: GrantCreateParams
        ): CompletableFuture<HttpResponseFor<IamGrantResponse>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: GrantCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<IamGrantResponse>>

        /**
         * Returns a raw HTTP response for `get /iam/grants`, but is otherwise the same as
         * [GrantServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<GrantListPageAsync>> =
            list(GrantListParams.none())

        /** @see list */
        fun list(
            params: GrantListParams = GrantListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<GrantListPageAsync>>

        /** @see list */
        fun list(
            params: GrantListParams = GrantListParams.none()
        ): CompletableFuture<HttpResponseFor<GrantListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<GrantListPageAsync>> =
            list(GrantListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /iam/grants/{id}`, but is otherwise the same as
         * [GrantServiceAsync.delete].
         */
        fun delete(id: String): CompletableFuture<HttpResponseFor<IamGrantResponse>> =
            delete(id, GrantDeleteParams.none())

        /** @see delete */
        fun delete(
            id: String,
            params: GrantDeleteParams = GrantDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<IamGrantResponse>> =
            delete(params.toBuilder().id(id).build(), requestOptions)

        /** @see delete */
        fun delete(
            id: String,
            params: GrantDeleteParams = GrantDeleteParams.none(),
        ): CompletableFuture<HttpResponseFor<IamGrantResponse>> =
            delete(id, params, RequestOptions.none())

        /** @see delete */
        fun delete(
            params: GrantDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<IamGrantResponse>>

        /** @see delete */
        fun delete(
            params: GrantDeleteParams
        ): CompletableFuture<HttpResponseFor<IamGrantResponse>> =
            delete(params, RequestOptions.none())

        /** @see delete */
        fun delete(
            id: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<IamGrantResponse>> =
            delete(id, GrantDeleteParams.none(), requestOptions)
    }
}
