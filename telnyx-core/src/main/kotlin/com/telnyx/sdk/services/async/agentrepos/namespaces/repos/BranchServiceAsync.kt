// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.agentrepos.namespaces.repos

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponse
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.agentrepos.namespaces.repos.branches.BranchCreateParams
import com.telnyx.sdk.models.agentrepos.namespaces.repos.branches.BranchCreateResponse
import com.telnyx.sdk.models.agentrepos.namespaces.repos.branches.BranchDeleteParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** Write commits and manage branches over REST. */
interface BranchServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): BranchServiceAsync

    /**
     * Creates one branch, refs/heads/<name>, pointing at the commit the body's from names: a ref or
     * a 40-hex hash; empty means HEAD, the default branch.
     */
    fun create(
        pathName: String,
        params: BranchCreateParams,
    ): CompletableFuture<BranchCreateResponse> = create(pathName, params, RequestOptions.none())

    /** @see create */
    fun create(
        pathName: String,
        params: BranchCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BranchCreateResponse> =
        create(params.toBuilder().pathName(pathName).build(), requestOptions)

    /** @see create */
    fun create(params: BranchCreateParams): CompletableFuture<BranchCreateResponse> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: BranchCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BranchCreateResponse>

    /**
     * Removes refs/heads/<branch> from the repository. The default branch cannot be deleted. A
     * branch name may contain slashes.
     */
    fun delete(branch: String, params: BranchDeleteParams): CompletableFuture<Void?> =
        delete(branch, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        branch: String,
        params: BranchDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?> = delete(params.toBuilder().branch(branch).build(), requestOptions)

    /** @see delete */
    fun delete(params: BranchDeleteParams): CompletableFuture<Void?> =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: BranchDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?>

    /**
     * A view of [BranchServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): BranchServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post
         * /agent_repos/namespaces/{namespace}/repos/{name}/branches`, but is otherwise the same as
         * [BranchServiceAsync.create].
         */
        fun create(
            pathName: String,
            params: BranchCreateParams,
        ): CompletableFuture<HttpResponseFor<BranchCreateResponse>> =
            create(pathName, params, RequestOptions.none())

        /** @see create */
        fun create(
            pathName: String,
            params: BranchCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BranchCreateResponse>> =
            create(params.toBuilder().pathName(pathName).build(), requestOptions)

        /** @see create */
        fun create(
            params: BranchCreateParams
        ): CompletableFuture<HttpResponseFor<BranchCreateResponse>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: BranchCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BranchCreateResponse>>

        /**
         * Returns a raw HTTP response for `delete
         * /agent_repos/namespaces/{namespace}/repos/{name}/branches/{branch}`, but is otherwise the
         * same as [BranchServiceAsync.delete].
         */
        fun delete(branch: String, params: BranchDeleteParams): CompletableFuture<HttpResponse> =
            delete(branch, params, RequestOptions.none())

        /** @see delete */
        fun delete(
            branch: String,
            params: BranchDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse> =
            delete(params.toBuilder().branch(branch).build(), requestOptions)

        /** @see delete */
        fun delete(params: BranchDeleteParams): CompletableFuture<HttpResponse> =
            delete(params, RequestOptions.none())

        /** @see delete */
        fun delete(
            params: BranchDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse>
    }
}
