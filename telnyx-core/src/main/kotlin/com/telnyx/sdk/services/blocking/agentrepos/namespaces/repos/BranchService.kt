// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.agentrepos.namespaces.repos

import com.google.errorprone.annotations.MustBeClosed
import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponse
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.agentrepos.namespaces.repos.branches.BranchCreateParams
import com.telnyx.sdk.models.agentrepos.namespaces.repos.branches.BranchCreateResponse
import com.telnyx.sdk.models.agentrepos.namespaces.repos.branches.BranchDeleteParams
import java.util.function.Consumer

/** Write commits and manage branches over REST. */
interface BranchService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): BranchService

    /**
     * Creates one branch, refs/heads/<name>, pointing at the commit the body's from names: a ref or
     * a 40-hex hash; empty means HEAD, the default branch.
     */
    fun create(pathName: String, params: BranchCreateParams): BranchCreateResponse =
        create(pathName, params, RequestOptions.none())

    /** @see create */
    fun create(
        pathName: String,
        params: BranchCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BranchCreateResponse = create(params.toBuilder().pathName(pathName).build(), requestOptions)

    /** @see create */
    fun create(params: BranchCreateParams): BranchCreateResponse =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: BranchCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BranchCreateResponse

    /**
     * Removes refs/heads/<branch> from the repository. The default branch cannot be deleted. A
     * branch name may contain slashes.
     */
    fun delete(branch: String, params: BranchDeleteParams) =
        delete(branch, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        branch: String,
        params: BranchDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ) = delete(params.toBuilder().branch(branch).build(), requestOptions)

    /** @see delete */
    fun delete(params: BranchDeleteParams) = delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(params: BranchDeleteParams, requestOptions: RequestOptions = RequestOptions.none())

    /** A view of [BranchService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): BranchService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post
         * /agent_repos/namespaces/{namespace}/repos/{name}/branches`, but is otherwise the same as
         * [BranchService.create].
         */
        @MustBeClosed
        fun create(
            pathName: String,
            params: BranchCreateParams,
        ): HttpResponseFor<BranchCreateResponse> = create(pathName, params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            pathName: String,
            params: BranchCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BranchCreateResponse> =
            create(params.toBuilder().pathName(pathName).build(), requestOptions)

        /** @see create */
        @MustBeClosed
        fun create(params: BranchCreateParams): HttpResponseFor<BranchCreateResponse> =
            create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: BranchCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BranchCreateResponse>

        /**
         * Returns a raw HTTP response for `delete
         * /agent_repos/namespaces/{namespace}/repos/{name}/branches/{branch}`, but is otherwise the
         * same as [BranchService.delete].
         */
        @MustBeClosed
        fun delete(branch: String, params: BranchDeleteParams): HttpResponse =
            delete(branch, params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            branch: String,
            params: BranchDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse = delete(params.toBuilder().branch(branch).build(), requestOptions)

        /** @see delete */
        @MustBeClosed
        fun delete(params: BranchDeleteParams): HttpResponse = delete(params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            params: BranchDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse
    }
}
