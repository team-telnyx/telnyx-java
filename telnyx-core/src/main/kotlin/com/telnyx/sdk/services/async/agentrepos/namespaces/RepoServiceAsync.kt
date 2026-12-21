// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.agentrepos.namespaces

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponse
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoCommitsParams
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoCommitsResponse
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoCompactParams
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoCompactResponse
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoCreateParams
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoCreateResponse
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoDeleteParams
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoDeleteResponse
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoForkParams
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoForkResponse
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoImportParams
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoImportResponse
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoListParams
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoListResponse
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoRetrieveBlobParams
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoRetrieveFileParams
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoRetrieveGet3Params
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoRetrieveGet3Response
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoRetrieveGetParams
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoRetrieveGetResponse
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoRetrieveLogParams
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoRetrieveLogResponse
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoRetrieveParams
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoRetrieveRawParams
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoRetrieveRefsParams
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoRetrieveRefsResponse
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoRetrieveResponse
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoRetrieveTokensParams
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoRetrieveTokensResponse
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoUpdateParams
import com.telnyx.sdk.models.agentrepos.namespaces.repos.RepoUpdateResponse
import com.telnyx.sdk.services.async.agentrepos.namespaces.repos.BranchServiceAsync
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface RepoServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): RepoServiceAsync

    /** Write commits and manage branches over REST. */
    fun branches(): BranchServiceAsync

    /**
     * Creates one repository and mints its first write token. The token plaintext is shown once in
     * this answer and never stored.
     */
    fun create(namespace: String, params: RepoCreateParams): CompletableFuture<RepoCreateResponse> =
        create(namespace, params, RequestOptions.none())

    /** @see create */
    fun create(
        namespace: String,
        params: RepoCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<RepoCreateResponse> =
        create(params.toBuilder().namespace(namespace).build(), requestOptions)

    /** @see create */
    fun create(params: RepoCreateParams): CompletableFuture<RepoCreateResponse> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: RepoCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<RepoCreateResponse>

    /** One repository's view. The view carries no token. */
    fun retrieve(
        name: String,
        params: RepoRetrieveParams,
    ): CompletableFuture<RepoRetrieveResponse> = retrieve(name, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        name: String,
        params: RepoRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<RepoRetrieveResponse> =
        retrieve(params.toBuilder().name(name).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(params: RepoRetrieveParams): CompletableFuture<RepoRetrieveResponse> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: RepoRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<RepoRetrieveResponse>

    /**
     * Changes the fields the body names on a snapshot of the repository and writes the change with
     * one conditional swap of the manifest. A field the body leaves out stays as it is. A
     * repository that changed underneath the snapshot answers 409.
     */
    fun update(name: String, params: RepoUpdateParams): CompletableFuture<RepoUpdateResponse> =
        update(name, params, RequestOptions.none())

    /** @see update */
    fun update(
        name: String,
        params: RepoUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<RepoUpdateResponse> =
        update(params.toBuilder().name(name).build(), requestOptions)

    /** @see update */
    fun update(params: RepoUpdateParams): CompletableFuture<RepoUpdateResponse> =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: RepoUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<RepoUpdateResponse>

    /**
     * One page of one namespace's repositories. The order and the matching repositories come from
     * the sort, direction and search query parameters; the page continues from the cursor query
     * parameter.
     */
    fun list(namespace: String): CompletableFuture<RepoListResponse> =
        list(namespace, RepoListParams.none())

    /** @see list */
    fun list(
        namespace: String,
        params: RepoListParams = RepoListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<RepoListResponse> =
        list(params.toBuilder().namespace(namespace).build(), requestOptions)

    /** @see list */
    fun list(
        namespace: String,
        params: RepoListParams = RepoListParams.none(),
    ): CompletableFuture<RepoListResponse> = list(namespace, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: RepoListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<RepoListResponse>

    /** @see list */
    fun list(params: RepoListParams): CompletableFuture<RepoListResponse> =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(
        namespace: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<RepoListResponse> = list(namespace, RepoListParams.none(), requestOptions)

    /**
     * Deletes the repository's manifest. Object files no manifest names are removed later by the
     * sweep.
     */
    fun delete(name: String, params: RepoDeleteParams): CompletableFuture<RepoDeleteResponse> =
        delete(name, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        name: String,
        params: RepoDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<RepoDeleteResponse> =
        delete(params.toBuilder().name(name).build(), requestOptions)

    /** @see delete */
    fun delete(params: RepoDeleteParams): CompletableFuture<RepoDeleteResponse> =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: RepoDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<RepoDeleteResponse>

    /**
     * Writes one commit on a branch for callers that have no git client. The branch's current head
     * is the commit's parent; a branch that does not exist yet is created. Like a push, the object
     * files go first and the manifest is swapped second.
     */
    fun commits(name: String, params: RepoCommitsParams): CompletableFuture<RepoCommitsResponse> =
        commits(name, params, RequestOptions.none())

    /** @see commits */
    fun commits(
        name: String,
        params: RepoCommitsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<RepoCommitsResponse> =
        commits(params.toBuilder().name(name).build(), requestOptions)

    /** @see commits */
    fun commits(params: RepoCommitsParams): CompletableFuture<RepoCommitsResponse> =
        commits(params, RequestOptions.none())

    /** @see commits */
    fun commits(
        params: RepoCommitsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<RepoCommitsResponse>

    /**
     * Merges the repository's pack files into one new pack and swaps the manifest. The change is
     * one conditional write of the manifest: when the repository changed during the compaction,
     * nothing was written and the request may be repeated. A repository with zero or one pack is
     * returned unchanged. The request carries no body; any body is ignored.
     */
    fun compact(name: String, params: RepoCompactParams): CompletableFuture<RepoCompactResponse> =
        compact(name, params, RequestOptions.none())

    /** @see compact */
    fun compact(
        name: String,
        params: RepoCompactParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<RepoCompactResponse> =
        compact(params.toBuilder().name(name).build(), requestOptions)

    /** @see compact */
    fun compact(params: RepoCompactParams): CompletableFuture<RepoCompactResponse> =
        compact(params, RequestOptions.none())

    /** @see compact */
    fun compact(
        params: RepoCompactParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<RepoCompactResponse>

    /**
     * The fork's manifest names the same object files as its parent; nothing is copied in the
     * bucket. A write token for the fork is minted; the plaintext is shown once here and never
     * stored.
     */
    fun fork(pathName: String, params: RepoForkParams): CompletableFuture<RepoForkResponse> =
        fork(pathName, params, RequestOptions.none())

    /** @see fork */
    fun fork(
        pathName: String,
        params: RepoForkParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<RepoForkResponse> =
        fork(params.toBuilder().pathName(pathName).build(), requestOptions)

    /** @see fork */
    fun fork(params: RepoForkParams): CompletableFuture<RepoForkResponse> =
        fork(params, RequestOptions.none())

    /** @see fork */
    fun fork(
        params: RepoForkParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<RepoForkResponse>

    /**
     * Starts a background job that creates the repository and imports the git source the body names
     * into it, and answers at once with the repository view marked "importing" plus a fresh write
     * token. A namespace that does not exist is created. The token plaintext is shown once here and
     * never stored.
     */
    fun import_(name: String, params: RepoImportParams): CompletableFuture<RepoImportResponse> =
        import_(name, params, RequestOptions.none())

    /** @see import_ */
    fun import_(
        name: String,
        params: RepoImportParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<RepoImportResponse> =
        import_(params.toBuilder().name(name).build(), requestOptions)

    /** @see import_ */
    fun import_(params: RepoImportParams): CompletableFuture<RepoImportResponse> =
        import_(params, RequestOptions.none())

    /** @see import_ */
    fun import_(
        params: RepoImportParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<RepoImportResponse>

    /**
     * Answers the raw bytes of the blob that hash names, as application/octet-stream. A hash that
     * names a commit, tree or tag is 404.
     */
    fun retrieveBlob(
        hash: String,
        params: RepoRetrieveBlobParams,
    ): CompletableFuture<HttpResponse> = retrieveBlob(hash, params, RequestOptions.none())

    /** @see retrieveBlob */
    fun retrieveBlob(
        hash: String,
        params: RepoRetrieveBlobParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<HttpResponse> =
        retrieveBlob(params.toBuilder().hash(hash).build(), requestOptions)

    /** @see retrieveBlob */
    fun retrieveBlob(params: RepoRetrieveBlobParams): CompletableFuture<HttpResponse> =
        retrieveBlob(params, RequestOptions.none())

    /** @see retrieveBlob */
    fun retrieveBlob(
        params: RepoRetrieveBlobParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<HttpResponse>

    /**
     * Answers the bytes of the file at the path query parameter in the commit the ref resolves to,
     * as application/octet-stream.
     */
    fun retrieveFile(
        name: String,
        params: RepoRetrieveFileParams,
    ): CompletableFuture<HttpResponse> = retrieveFile(name, params, RequestOptions.none())

    /** @see retrieveFile */
    fun retrieveFile(
        name: String,
        params: RepoRetrieveFileParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<HttpResponse> =
        retrieveFile(params.toBuilder().name(name).build(), requestOptions)

    /** @see retrieveFile */
    fun retrieveFile(params: RepoRetrieveFileParams): CompletableFuture<HttpResponse> =
        retrieveFile(params, RequestOptions.none())

    /** @see retrieveFile */
    fun retrieveFile(
        params: RepoRetrieveFileParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<HttpResponse>

    /** Answers one commit in the same git-native shape as a log item, plus tree. */
    fun retrieveGet(
        hash: String,
        params: RepoRetrieveGetParams,
    ): CompletableFuture<RepoRetrieveGetResponse> = retrieveGet(hash, params, RequestOptions.none())

    /** @see retrieveGet */
    fun retrieveGet(
        hash: String,
        params: RepoRetrieveGetParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<RepoRetrieveGetResponse> =
        retrieveGet(params.toBuilder().hash(hash).build(), requestOptions)

    /** @see retrieveGet */
    fun retrieveGet(params: RepoRetrieveGetParams): CompletableFuture<RepoRetrieveGetResponse> =
        retrieveGet(params, RequestOptions.none())

    /** @see retrieveGet */
    fun retrieveGet(
        params: RepoRetrieveGetParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<RepoRetrieveGetResponse>

    /**
     * Answers the immediate entries of the tree that hash names, sorted by name; entries of
     * subtrees are not included.
     */
    fun retrieveGet3(
        hash: String,
        params: RepoRetrieveGet3Params,
    ): CompletableFuture<RepoRetrieveGet3Response> =
        retrieveGet3(hash, params, RequestOptions.none())

    /** @see retrieveGet3 */
    fun retrieveGet3(
        hash: String,
        params: RepoRetrieveGet3Params,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<RepoRetrieveGet3Response> =
        retrieveGet3(params.toBuilder().hash(hash).build(), requestOptions)

    /** @see retrieveGet3 */
    fun retrieveGet3(params: RepoRetrieveGet3Params): CompletableFuture<RepoRetrieveGet3Response> =
        retrieveGet3(params, RequestOptions.none())

    /** @see retrieveGet3 */
    fun retrieveGet3(
        params: RepoRetrieveGet3Params,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<RepoRetrieveGet3Response>

    /**
     * Walks the first-parent chain from the commit the ref resolves to. An empty ref is HEAD; a ref
     * that does not resolve yields an empty log rather than an error.
     */
    fun retrieveLog(
        name: String,
        params: RepoRetrieveLogParams,
    ): CompletableFuture<RepoRetrieveLogResponse> = retrieveLog(name, params, RequestOptions.none())

    /** @see retrieveLog */
    fun retrieveLog(
        name: String,
        params: RepoRetrieveLogParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<RepoRetrieveLogResponse> =
        retrieveLog(params.toBuilder().name(name).build(), requestOptions)

    /** @see retrieveLog */
    fun retrieveLog(params: RepoRetrieveLogParams): CompletableFuture<RepoRetrieveLogResponse> =
        retrieveLog(params, RequestOptions.none())

    /** @see retrieveLog */
    fun retrieveLog(
        params: RepoRetrieveLogParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<RepoRetrieveLogResponse>

    /**
     * Serves the bytes of the file at path in the tree of ref. The Content-Type comes from the
     * path's extension, falling back to sniffing; HTML, SVG and JavaScript are never served as such
     * but as text/plain; charset=utf-8.
     */
    fun retrieveRaw(name: String, params: RepoRetrieveRawParams): CompletableFuture<HttpResponse> =
        retrieveRaw(name, params, RequestOptions.none())

    /** @see retrieveRaw */
    fun retrieveRaw(
        name: String,
        params: RepoRetrieveRawParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<HttpResponse> =
        retrieveRaw(params.toBuilder().name(name).build(), requestOptions)

    /** @see retrieveRaw */
    fun retrieveRaw(params: RepoRetrieveRawParams): CompletableFuture<HttpResponse> =
        retrieveRaw(params, RequestOptions.none())

    /** @see retrieveRaw */
    fun retrieveRaw(
        params: RepoRetrieveRawParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<HttpResponse>

    /**
     * One item per ref of the repository, sorted by name, with a leading HEAD item describing where
     * HEAD points. HEAD itself is not among the listed refs; it appears only in the leading item.
     */
    fun retrieveRefs(
        name: String,
        params: RepoRetrieveRefsParams,
    ): CompletableFuture<RepoRetrieveRefsResponse> =
        retrieveRefs(name, params, RequestOptions.none())

    /** @see retrieveRefs */
    fun retrieveRefs(
        name: String,
        params: RepoRetrieveRefsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<RepoRetrieveRefsResponse> =
        retrieveRefs(params.toBuilder().name(name).build(), requestOptions)

    /** @see retrieveRefs */
    fun retrieveRefs(params: RepoRetrieveRefsParams): CompletableFuture<RepoRetrieveRefsResponse> =
        retrieveRefs(params, RequestOptions.none())

    /** @see retrieveRefs */
    fun retrieveRefs(
        params: RepoRetrieveRefsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<RepoRetrieveRefsResponse>

    /**
     * Lists the tokens of one repository, filtered by state. The plaintext of a token is never part
     * of any answer. The matching list is ordered by created_at, newest first, and returned as one
     * page of the page-numbered pagination.
     */
    fun retrieveTokens(
        name: String,
        params: RepoRetrieveTokensParams,
    ): CompletableFuture<RepoRetrieveTokensResponse> =
        retrieveTokens(name, params, RequestOptions.none())

    /** @see retrieveTokens */
    fun retrieveTokens(
        name: String,
        params: RepoRetrieveTokensParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<RepoRetrieveTokensResponse> =
        retrieveTokens(params.toBuilder().name(name).build(), requestOptions)

    /** @see retrieveTokens */
    fun retrieveTokens(
        params: RepoRetrieveTokensParams
    ): CompletableFuture<RepoRetrieveTokensResponse> = retrieveTokens(params, RequestOptions.none())

    /** @see retrieveTokens */
    fun retrieveTokens(
        params: RepoRetrieveTokensParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<RepoRetrieveTokensResponse>

    /** A view of [RepoServiceAsync] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): RepoServiceAsync.WithRawResponse

        /** Write commits and manage branches over REST. */
        fun branches(): BranchServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /agent_repos/namespaces/{namespace}/repos`, but is
         * otherwise the same as [RepoServiceAsync.create].
         */
        fun create(
            namespace: String,
            params: RepoCreateParams,
        ): CompletableFuture<HttpResponseFor<RepoCreateResponse>> =
            create(namespace, params, RequestOptions.none())

        /** @see create */
        fun create(
            namespace: String,
            params: RepoCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<RepoCreateResponse>> =
            create(params.toBuilder().namespace(namespace).build(), requestOptions)

        /** @see create */
        fun create(
            params: RepoCreateParams
        ): CompletableFuture<HttpResponseFor<RepoCreateResponse>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: RepoCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<RepoCreateResponse>>

        /**
         * Returns a raw HTTP response for `get /agent_repos/namespaces/{namespace}/repos/{name}`,
         * but is otherwise the same as [RepoServiceAsync.retrieve].
         */
        fun retrieve(
            name: String,
            params: RepoRetrieveParams,
        ): CompletableFuture<HttpResponseFor<RepoRetrieveResponse>> =
            retrieve(name, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            name: String,
            params: RepoRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<RepoRetrieveResponse>> =
            retrieve(params.toBuilder().name(name).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            params: RepoRetrieveParams
        ): CompletableFuture<HttpResponseFor<RepoRetrieveResponse>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: RepoRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<RepoRetrieveResponse>>

        /**
         * Returns a raw HTTP response for `patch /agent_repos/namespaces/{namespace}/repos/{name}`,
         * but is otherwise the same as [RepoServiceAsync.update].
         */
        fun update(
            name: String,
            params: RepoUpdateParams,
        ): CompletableFuture<HttpResponseFor<RepoUpdateResponse>> =
            update(name, params, RequestOptions.none())

        /** @see update */
        fun update(
            name: String,
            params: RepoUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<RepoUpdateResponse>> =
            update(params.toBuilder().name(name).build(), requestOptions)

        /** @see update */
        fun update(
            params: RepoUpdateParams
        ): CompletableFuture<HttpResponseFor<RepoUpdateResponse>> =
            update(params, RequestOptions.none())

        /** @see update */
        fun update(
            params: RepoUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<RepoUpdateResponse>>

        /**
         * Returns a raw HTTP response for `get /agent_repos/namespaces/{namespace}/repos`, but is
         * otherwise the same as [RepoServiceAsync.list].
         */
        fun list(namespace: String): CompletableFuture<HttpResponseFor<RepoListResponse>> =
            list(namespace, RepoListParams.none())

        /** @see list */
        fun list(
            namespace: String,
            params: RepoListParams = RepoListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<RepoListResponse>> =
            list(params.toBuilder().namespace(namespace).build(), requestOptions)

        /** @see list */
        fun list(
            namespace: String,
            params: RepoListParams = RepoListParams.none(),
        ): CompletableFuture<HttpResponseFor<RepoListResponse>> =
            list(namespace, params, RequestOptions.none())

        /** @see list */
        fun list(
            params: RepoListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<RepoListResponse>>

        /** @see list */
        fun list(params: RepoListParams): CompletableFuture<HttpResponseFor<RepoListResponse>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            namespace: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<RepoListResponse>> =
            list(namespace, RepoListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete
         * /agent_repos/namespaces/{namespace}/repos/{name}`, but is otherwise the same as
         * [RepoServiceAsync.delete].
         */
        fun delete(
            name: String,
            params: RepoDeleteParams,
        ): CompletableFuture<HttpResponseFor<RepoDeleteResponse>> =
            delete(name, params, RequestOptions.none())

        /** @see delete */
        fun delete(
            name: String,
            params: RepoDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<RepoDeleteResponse>> =
            delete(params.toBuilder().name(name).build(), requestOptions)

        /** @see delete */
        fun delete(
            params: RepoDeleteParams
        ): CompletableFuture<HttpResponseFor<RepoDeleteResponse>> =
            delete(params, RequestOptions.none())

        /** @see delete */
        fun delete(
            params: RepoDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<RepoDeleteResponse>>

        /**
         * Returns a raw HTTP response for `post
         * /agent_repos/namespaces/{namespace}/repos/{name}/commits`, but is otherwise the same as
         * [RepoServiceAsync.commits].
         */
        fun commits(
            name: String,
            params: RepoCommitsParams,
        ): CompletableFuture<HttpResponseFor<RepoCommitsResponse>> =
            commits(name, params, RequestOptions.none())

        /** @see commits */
        fun commits(
            name: String,
            params: RepoCommitsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<RepoCommitsResponse>> =
            commits(params.toBuilder().name(name).build(), requestOptions)

        /** @see commits */
        fun commits(
            params: RepoCommitsParams
        ): CompletableFuture<HttpResponseFor<RepoCommitsResponse>> =
            commits(params, RequestOptions.none())

        /** @see commits */
        fun commits(
            params: RepoCommitsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<RepoCommitsResponse>>

        /**
         * Returns a raw HTTP response for `post
         * /agent_repos/namespaces/{namespace}/repos/{name}/compact`, but is otherwise the same as
         * [RepoServiceAsync.compact].
         */
        fun compact(
            name: String,
            params: RepoCompactParams,
        ): CompletableFuture<HttpResponseFor<RepoCompactResponse>> =
            compact(name, params, RequestOptions.none())

        /** @see compact */
        fun compact(
            name: String,
            params: RepoCompactParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<RepoCompactResponse>> =
            compact(params.toBuilder().name(name).build(), requestOptions)

        /** @see compact */
        fun compact(
            params: RepoCompactParams
        ): CompletableFuture<HttpResponseFor<RepoCompactResponse>> =
            compact(params, RequestOptions.none())

        /** @see compact */
        fun compact(
            params: RepoCompactParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<RepoCompactResponse>>

        /**
         * Returns a raw HTTP response for `post
         * /agent_repos/namespaces/{namespace}/repos/{name}/fork`, but is otherwise the same as
         * [RepoServiceAsync.fork].
         */
        fun fork(
            pathName: String,
            params: RepoForkParams,
        ): CompletableFuture<HttpResponseFor<RepoForkResponse>> =
            fork(pathName, params, RequestOptions.none())

        /** @see fork */
        fun fork(
            pathName: String,
            params: RepoForkParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<RepoForkResponse>> =
            fork(params.toBuilder().pathName(pathName).build(), requestOptions)

        /** @see fork */
        fun fork(params: RepoForkParams): CompletableFuture<HttpResponseFor<RepoForkResponse>> =
            fork(params, RequestOptions.none())

        /** @see fork */
        fun fork(
            params: RepoForkParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<RepoForkResponse>>

        /**
         * Returns a raw HTTP response for `post
         * /agent_repos/namespaces/{namespace}/repos/{name}/import`, but is otherwise the same as
         * [RepoServiceAsync.import_].
         */
        fun import_(
            name: String,
            params: RepoImportParams,
        ): CompletableFuture<HttpResponseFor<RepoImportResponse>> =
            import_(name, params, RequestOptions.none())

        /** @see import_ */
        fun import_(
            name: String,
            params: RepoImportParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<RepoImportResponse>> =
            import_(params.toBuilder().name(name).build(), requestOptions)

        /** @see import_ */
        fun import_(
            params: RepoImportParams
        ): CompletableFuture<HttpResponseFor<RepoImportResponse>> =
            import_(params, RequestOptions.none())

        /** @see import_ */
        fun import_(
            params: RepoImportParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<RepoImportResponse>>

        /**
         * Returns a raw HTTP response for `get
         * /agent_repos/namespaces/{namespace}/repos/{name}/blob/{hash}`, but is otherwise the same
         * as [RepoServiceAsync.retrieveBlob].
         */
        fun retrieveBlob(
            hash: String,
            params: RepoRetrieveBlobParams,
        ): CompletableFuture<HttpResponse> = retrieveBlob(hash, params, RequestOptions.none())

        /** @see retrieveBlob */
        fun retrieveBlob(
            hash: String,
            params: RepoRetrieveBlobParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse> =
            retrieveBlob(params.toBuilder().hash(hash).build(), requestOptions)

        /** @see retrieveBlob */
        fun retrieveBlob(params: RepoRetrieveBlobParams): CompletableFuture<HttpResponse> =
            retrieveBlob(params, RequestOptions.none())

        /** @see retrieveBlob */
        fun retrieveBlob(
            params: RepoRetrieveBlobParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse>

        /**
         * Returns a raw HTTP response for `get
         * /agent_repos/namespaces/{namespace}/repos/{name}/file`, but is otherwise the same as
         * [RepoServiceAsync.retrieveFile].
         */
        fun retrieveFile(
            name: String,
            params: RepoRetrieveFileParams,
        ): CompletableFuture<HttpResponse> = retrieveFile(name, params, RequestOptions.none())

        /** @see retrieveFile */
        fun retrieveFile(
            name: String,
            params: RepoRetrieveFileParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse> =
            retrieveFile(params.toBuilder().name(name).build(), requestOptions)

        /** @see retrieveFile */
        fun retrieveFile(params: RepoRetrieveFileParams): CompletableFuture<HttpResponse> =
            retrieveFile(params, RequestOptions.none())

        /** @see retrieveFile */
        fun retrieveFile(
            params: RepoRetrieveFileParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse>

        /**
         * Returns a raw HTTP response for `get
         * /agent_repos/namespaces/{namespace}/repos/{name}/commit/{hash}`, but is otherwise the
         * same as [RepoServiceAsync.retrieveGet].
         */
        fun retrieveGet(
            hash: String,
            params: RepoRetrieveGetParams,
        ): CompletableFuture<HttpResponseFor<RepoRetrieveGetResponse>> =
            retrieveGet(hash, params, RequestOptions.none())

        /** @see retrieveGet */
        fun retrieveGet(
            hash: String,
            params: RepoRetrieveGetParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<RepoRetrieveGetResponse>> =
            retrieveGet(params.toBuilder().hash(hash).build(), requestOptions)

        /** @see retrieveGet */
        fun retrieveGet(
            params: RepoRetrieveGetParams
        ): CompletableFuture<HttpResponseFor<RepoRetrieveGetResponse>> =
            retrieveGet(params, RequestOptions.none())

        /** @see retrieveGet */
        fun retrieveGet(
            params: RepoRetrieveGetParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<RepoRetrieveGetResponse>>

        /**
         * Returns a raw HTTP response for `get
         * /agent_repos/namespaces/{namespace}/repos/{name}/tree/{hash}`, but is otherwise the same
         * as [RepoServiceAsync.retrieveGet3].
         */
        fun retrieveGet3(
            hash: String,
            params: RepoRetrieveGet3Params,
        ): CompletableFuture<HttpResponseFor<RepoRetrieveGet3Response>> =
            retrieveGet3(hash, params, RequestOptions.none())

        /** @see retrieveGet3 */
        fun retrieveGet3(
            hash: String,
            params: RepoRetrieveGet3Params,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<RepoRetrieveGet3Response>> =
            retrieveGet3(params.toBuilder().hash(hash).build(), requestOptions)

        /** @see retrieveGet3 */
        fun retrieveGet3(
            params: RepoRetrieveGet3Params
        ): CompletableFuture<HttpResponseFor<RepoRetrieveGet3Response>> =
            retrieveGet3(params, RequestOptions.none())

        /** @see retrieveGet3 */
        fun retrieveGet3(
            params: RepoRetrieveGet3Params,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<RepoRetrieveGet3Response>>

        /**
         * Returns a raw HTTP response for `get
         * /agent_repos/namespaces/{namespace}/repos/{name}/log`, but is otherwise the same as
         * [RepoServiceAsync.retrieveLog].
         */
        fun retrieveLog(
            name: String,
            params: RepoRetrieveLogParams,
        ): CompletableFuture<HttpResponseFor<RepoRetrieveLogResponse>> =
            retrieveLog(name, params, RequestOptions.none())

        /** @see retrieveLog */
        fun retrieveLog(
            name: String,
            params: RepoRetrieveLogParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<RepoRetrieveLogResponse>> =
            retrieveLog(params.toBuilder().name(name).build(), requestOptions)

        /** @see retrieveLog */
        fun retrieveLog(
            params: RepoRetrieveLogParams
        ): CompletableFuture<HttpResponseFor<RepoRetrieveLogResponse>> =
            retrieveLog(params, RequestOptions.none())

        /** @see retrieveLog */
        fun retrieveLog(
            params: RepoRetrieveLogParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<RepoRetrieveLogResponse>>

        /**
         * Returns a raw HTTP response for `get
         * /agent_repos/namespaces/{namespace}/repos/{name}/raw/{ref}/{path}`, but is otherwise the
         * same as [RepoServiceAsync.retrieveRaw].
         */
        fun retrieveRaw(
            name: String,
            params: RepoRetrieveRawParams,
        ): CompletableFuture<HttpResponse> = retrieveRaw(name, params, RequestOptions.none())

        /** @see retrieveRaw */
        fun retrieveRaw(
            name: String,
            params: RepoRetrieveRawParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse> =
            retrieveRaw(params.toBuilder().name(name).build(), requestOptions)

        /** @see retrieveRaw */
        fun retrieveRaw(params: RepoRetrieveRawParams): CompletableFuture<HttpResponse> =
            retrieveRaw(params, RequestOptions.none())

        /** @see retrieveRaw */
        fun retrieveRaw(
            params: RepoRetrieveRawParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse>

        /**
         * Returns a raw HTTP response for `get
         * /agent_repos/namespaces/{namespace}/repos/{name}/refs`, but is otherwise the same as
         * [RepoServiceAsync.retrieveRefs].
         */
        fun retrieveRefs(
            name: String,
            params: RepoRetrieveRefsParams,
        ): CompletableFuture<HttpResponseFor<RepoRetrieveRefsResponse>> =
            retrieveRefs(name, params, RequestOptions.none())

        /** @see retrieveRefs */
        fun retrieveRefs(
            name: String,
            params: RepoRetrieveRefsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<RepoRetrieveRefsResponse>> =
            retrieveRefs(params.toBuilder().name(name).build(), requestOptions)

        /** @see retrieveRefs */
        fun retrieveRefs(
            params: RepoRetrieveRefsParams
        ): CompletableFuture<HttpResponseFor<RepoRetrieveRefsResponse>> =
            retrieveRefs(params, RequestOptions.none())

        /** @see retrieveRefs */
        fun retrieveRefs(
            params: RepoRetrieveRefsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<RepoRetrieveRefsResponse>>

        /**
         * Returns a raw HTTP response for `get
         * /agent_repos/namespaces/{namespace}/repos/{name}/tokens`, but is otherwise the same as
         * [RepoServiceAsync.retrieveTokens].
         */
        fun retrieveTokens(
            name: String,
            params: RepoRetrieveTokensParams,
        ): CompletableFuture<HttpResponseFor<RepoRetrieveTokensResponse>> =
            retrieveTokens(name, params, RequestOptions.none())

        /** @see retrieveTokens */
        fun retrieveTokens(
            name: String,
            params: RepoRetrieveTokensParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<RepoRetrieveTokensResponse>> =
            retrieveTokens(params.toBuilder().name(name).build(), requestOptions)

        /** @see retrieveTokens */
        fun retrieveTokens(
            params: RepoRetrieveTokensParams
        ): CompletableFuture<HttpResponseFor<RepoRetrieveTokensResponse>> =
            retrieveTokens(params, RequestOptions.none())

        /** @see retrieveTokens */
        fun retrieveTokens(
            params: RepoRetrieveTokensParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<RepoRetrieveTokensResponse>>
    }
}
