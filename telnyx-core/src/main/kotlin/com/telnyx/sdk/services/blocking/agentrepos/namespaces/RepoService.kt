// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.agentrepos.namespaces

import com.google.errorprone.annotations.MustBeClosed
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
import com.telnyx.sdk.services.blocking.agentrepos.namespaces.repos.BranchService
import java.util.function.Consumer

interface RepoService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): RepoService

    /** Write commits and manage branches over REST. */
    fun branches(): BranchService

    /**
     * Creates one repository and mints its first write token. The token plaintext is shown once in
     * this answer and never stored.
     */
    fun create(namespace: String, params: RepoCreateParams): RepoCreateResponse =
        create(namespace, params, RequestOptions.none())

    /** @see create */
    fun create(
        namespace: String,
        params: RepoCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): RepoCreateResponse = create(params.toBuilder().namespace(namespace).build(), requestOptions)

    /** @see create */
    fun create(params: RepoCreateParams): RepoCreateResponse = create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: RepoCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): RepoCreateResponse

    /** One repository's view. The view carries no token. */
    fun retrieve(name: String, params: RepoRetrieveParams): RepoRetrieveResponse =
        retrieve(name, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        name: String,
        params: RepoRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): RepoRetrieveResponse = retrieve(params.toBuilder().name(name).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(params: RepoRetrieveParams): RepoRetrieveResponse =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: RepoRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): RepoRetrieveResponse

    /**
     * Changes the fields the body names on a snapshot of the repository and writes the change with
     * one conditional swap of the manifest. A field the body leaves out stays as it is. A
     * repository that changed underneath the snapshot answers 409.
     */
    fun update(name: String, params: RepoUpdateParams): RepoUpdateResponse =
        update(name, params, RequestOptions.none())

    /** @see update */
    fun update(
        name: String,
        params: RepoUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): RepoUpdateResponse = update(params.toBuilder().name(name).build(), requestOptions)

    /** @see update */
    fun update(params: RepoUpdateParams): RepoUpdateResponse = update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: RepoUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): RepoUpdateResponse

    /**
     * One page of one namespace's repositories. The order and the matching repositories come from
     * the sort, direction and search query parameters; the page continues from the cursor query
     * parameter.
     */
    fun list(namespace: String): RepoListResponse = list(namespace, RepoListParams.none())

    /** @see list */
    fun list(
        namespace: String,
        params: RepoListParams = RepoListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): RepoListResponse = list(params.toBuilder().namespace(namespace).build(), requestOptions)

    /** @see list */
    fun list(namespace: String, params: RepoListParams = RepoListParams.none()): RepoListResponse =
        list(namespace, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: RepoListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): RepoListResponse

    /** @see list */
    fun list(params: RepoListParams): RepoListResponse = list(params, RequestOptions.none())

    /** @see list */
    fun list(namespace: String, requestOptions: RequestOptions): RepoListResponse =
        list(namespace, RepoListParams.none(), requestOptions)

    /**
     * Deletes the repository's manifest. Object files no manifest names are removed later by the
     * sweep.
     */
    fun delete(name: String, params: RepoDeleteParams): RepoDeleteResponse =
        delete(name, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        name: String,
        params: RepoDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): RepoDeleteResponse = delete(params.toBuilder().name(name).build(), requestOptions)

    /** @see delete */
    fun delete(params: RepoDeleteParams): RepoDeleteResponse = delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: RepoDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): RepoDeleteResponse

    /**
     * Writes one commit on a branch for callers that have no git client. The branch's current head
     * is the commit's parent; a branch that does not exist yet is created. Like a push, the object
     * files go first and the manifest is swapped second.
     */
    fun commits(name: String, params: RepoCommitsParams): RepoCommitsResponse =
        commits(name, params, RequestOptions.none())

    /** @see commits */
    fun commits(
        name: String,
        params: RepoCommitsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): RepoCommitsResponse = commits(params.toBuilder().name(name).build(), requestOptions)

    /** @see commits */
    fun commits(params: RepoCommitsParams): RepoCommitsResponse =
        commits(params, RequestOptions.none())

    /** @see commits */
    fun commits(
        params: RepoCommitsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): RepoCommitsResponse

    /**
     * Merges the repository's pack files into one new pack and swaps the manifest. The change is
     * one conditional write of the manifest: when the repository changed during the compaction,
     * nothing was written and the request may be repeated. A repository with zero or one pack is
     * returned unchanged. The request carries no body; any body is ignored.
     */
    fun compact(name: String, params: RepoCompactParams): RepoCompactResponse =
        compact(name, params, RequestOptions.none())

    /** @see compact */
    fun compact(
        name: String,
        params: RepoCompactParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): RepoCompactResponse = compact(params.toBuilder().name(name).build(), requestOptions)

    /** @see compact */
    fun compact(params: RepoCompactParams): RepoCompactResponse =
        compact(params, RequestOptions.none())

    /** @see compact */
    fun compact(
        params: RepoCompactParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): RepoCompactResponse

    /**
     * The fork's manifest names the same object files as its parent; nothing is copied in the
     * bucket. A write token for the fork is minted; the plaintext is shown once here and never
     * stored.
     */
    fun fork(pathName: String, params: RepoForkParams): RepoForkResponse =
        fork(pathName, params, RequestOptions.none())

    /** @see fork */
    fun fork(
        pathName: String,
        params: RepoForkParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): RepoForkResponse = fork(params.toBuilder().pathName(pathName).build(), requestOptions)

    /** @see fork */
    fun fork(params: RepoForkParams): RepoForkResponse = fork(params, RequestOptions.none())

    /** @see fork */
    fun fork(
        params: RepoForkParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): RepoForkResponse

    /**
     * Starts a background job that creates the repository and imports the git source the body names
     * into it, and answers at once with the repository view marked "importing" plus a fresh write
     * token. A namespace that does not exist is created. The token plaintext is shown once here and
     * never stored.
     */
    fun import_(name: String, params: RepoImportParams): RepoImportResponse =
        import_(name, params, RequestOptions.none())

    /** @see import_ */
    fun import_(
        name: String,
        params: RepoImportParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): RepoImportResponse = import_(params.toBuilder().name(name).build(), requestOptions)

    /** @see import_ */
    fun import_(params: RepoImportParams): RepoImportResponse =
        import_(params, RequestOptions.none())

    /** @see import_ */
    fun import_(
        params: RepoImportParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): RepoImportResponse

    /**
     * Answers the raw bytes of the blob that hash names, as application/octet-stream. A hash that
     * names a commit, tree or tag is 404.
     */
    @MustBeClosed
    fun retrieveBlob(hash: String, params: RepoRetrieveBlobParams): HttpResponse =
        retrieveBlob(hash, params, RequestOptions.none())

    /** @see retrieveBlob */
    @MustBeClosed
    fun retrieveBlob(
        hash: String,
        params: RepoRetrieveBlobParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): HttpResponse = retrieveBlob(params.toBuilder().hash(hash).build(), requestOptions)

    /** @see retrieveBlob */
    @MustBeClosed
    fun retrieveBlob(params: RepoRetrieveBlobParams): HttpResponse =
        retrieveBlob(params, RequestOptions.none())

    /** @see retrieveBlob */
    @MustBeClosed
    fun retrieveBlob(
        params: RepoRetrieveBlobParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): HttpResponse

    /**
     * Answers the bytes of the file at the path query parameter in the commit the ref resolves to,
     * as application/octet-stream.
     */
    @MustBeClosed
    fun retrieveFile(name: String, params: RepoRetrieveFileParams): HttpResponse =
        retrieveFile(name, params, RequestOptions.none())

    /** @see retrieveFile */
    @MustBeClosed
    fun retrieveFile(
        name: String,
        params: RepoRetrieveFileParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): HttpResponse = retrieveFile(params.toBuilder().name(name).build(), requestOptions)

    /** @see retrieveFile */
    @MustBeClosed
    fun retrieveFile(params: RepoRetrieveFileParams): HttpResponse =
        retrieveFile(params, RequestOptions.none())

    /** @see retrieveFile */
    @MustBeClosed
    fun retrieveFile(
        params: RepoRetrieveFileParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): HttpResponse

    /** Answers one commit in the same git-native shape as a log item, plus tree. */
    fun retrieveGet(hash: String, params: RepoRetrieveGetParams): RepoRetrieveGetResponse =
        retrieveGet(hash, params, RequestOptions.none())

    /** @see retrieveGet */
    fun retrieveGet(
        hash: String,
        params: RepoRetrieveGetParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): RepoRetrieveGetResponse = retrieveGet(params.toBuilder().hash(hash).build(), requestOptions)

    /** @see retrieveGet */
    fun retrieveGet(params: RepoRetrieveGetParams): RepoRetrieveGetResponse =
        retrieveGet(params, RequestOptions.none())

    /** @see retrieveGet */
    fun retrieveGet(
        params: RepoRetrieveGetParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): RepoRetrieveGetResponse

    /**
     * Answers the immediate entries of the tree that hash names, sorted by name; entries of
     * subtrees are not included.
     */
    fun retrieveGet3(hash: String, params: RepoRetrieveGet3Params): RepoRetrieveGet3Response =
        retrieveGet3(hash, params, RequestOptions.none())

    /** @see retrieveGet3 */
    fun retrieveGet3(
        hash: String,
        params: RepoRetrieveGet3Params,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): RepoRetrieveGet3Response =
        retrieveGet3(params.toBuilder().hash(hash).build(), requestOptions)

    /** @see retrieveGet3 */
    fun retrieveGet3(params: RepoRetrieveGet3Params): RepoRetrieveGet3Response =
        retrieveGet3(params, RequestOptions.none())

    /** @see retrieveGet3 */
    fun retrieveGet3(
        params: RepoRetrieveGet3Params,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): RepoRetrieveGet3Response

    /**
     * Walks the first-parent chain from the commit the ref resolves to. An empty ref is HEAD; a ref
     * that does not resolve yields an empty log rather than an error.
     */
    fun retrieveLog(name: String, params: RepoRetrieveLogParams): RepoRetrieveLogResponse =
        retrieveLog(name, params, RequestOptions.none())

    /** @see retrieveLog */
    fun retrieveLog(
        name: String,
        params: RepoRetrieveLogParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): RepoRetrieveLogResponse = retrieveLog(params.toBuilder().name(name).build(), requestOptions)

    /** @see retrieveLog */
    fun retrieveLog(params: RepoRetrieveLogParams): RepoRetrieveLogResponse =
        retrieveLog(params, RequestOptions.none())

    /** @see retrieveLog */
    fun retrieveLog(
        params: RepoRetrieveLogParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): RepoRetrieveLogResponse

    /**
     * Serves the bytes of the file at path in the tree of ref. The Content-Type comes from the
     * path's extension, falling back to sniffing; HTML, SVG and JavaScript are never served as such
     * but as text/plain; charset=utf-8.
     */
    @MustBeClosed
    fun retrieveRaw(name: String, params: RepoRetrieveRawParams): HttpResponse =
        retrieveRaw(name, params, RequestOptions.none())

    /** @see retrieveRaw */
    @MustBeClosed
    fun retrieveRaw(
        name: String,
        params: RepoRetrieveRawParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): HttpResponse = retrieveRaw(params.toBuilder().name(name).build(), requestOptions)

    /** @see retrieveRaw */
    @MustBeClosed
    fun retrieveRaw(params: RepoRetrieveRawParams): HttpResponse =
        retrieveRaw(params, RequestOptions.none())

    /** @see retrieveRaw */
    @MustBeClosed
    fun retrieveRaw(
        params: RepoRetrieveRawParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): HttpResponse

    /**
     * One item per ref of the repository, sorted by name, with a leading HEAD item describing where
     * HEAD points. HEAD itself is not among the listed refs; it appears only in the leading item.
     */
    fun retrieveRefs(name: String, params: RepoRetrieveRefsParams): RepoRetrieveRefsResponse =
        retrieveRefs(name, params, RequestOptions.none())

    /** @see retrieveRefs */
    fun retrieveRefs(
        name: String,
        params: RepoRetrieveRefsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): RepoRetrieveRefsResponse =
        retrieveRefs(params.toBuilder().name(name).build(), requestOptions)

    /** @see retrieveRefs */
    fun retrieveRefs(params: RepoRetrieveRefsParams): RepoRetrieveRefsResponse =
        retrieveRefs(params, RequestOptions.none())

    /** @see retrieveRefs */
    fun retrieveRefs(
        params: RepoRetrieveRefsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): RepoRetrieveRefsResponse

    /**
     * Lists the tokens of one repository, filtered by state. The plaintext of a token is never part
     * of any answer. The matching list is ordered by created_at, newest first, and returned as one
     * page of the page-numbered pagination.
     */
    fun retrieveTokens(name: String, params: RepoRetrieveTokensParams): RepoRetrieveTokensResponse =
        retrieveTokens(name, params, RequestOptions.none())

    /** @see retrieveTokens */
    fun retrieveTokens(
        name: String,
        params: RepoRetrieveTokensParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): RepoRetrieveTokensResponse =
        retrieveTokens(params.toBuilder().name(name).build(), requestOptions)

    /** @see retrieveTokens */
    fun retrieveTokens(params: RepoRetrieveTokensParams): RepoRetrieveTokensResponse =
        retrieveTokens(params, RequestOptions.none())

    /** @see retrieveTokens */
    fun retrieveTokens(
        params: RepoRetrieveTokensParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): RepoRetrieveTokensResponse

    /** A view of [RepoService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): RepoService.WithRawResponse

        /** Write commits and manage branches over REST. */
        fun branches(): BranchService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /agent_repos/namespaces/{namespace}/repos`, but is
         * otherwise the same as [RepoService.create].
         */
        @MustBeClosed
        fun create(
            namespace: String,
            params: RepoCreateParams,
        ): HttpResponseFor<RepoCreateResponse> = create(namespace, params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            namespace: String,
            params: RepoCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<RepoCreateResponse> =
            create(params.toBuilder().namespace(namespace).build(), requestOptions)

        /** @see create */
        @MustBeClosed
        fun create(params: RepoCreateParams): HttpResponseFor<RepoCreateResponse> =
            create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: RepoCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<RepoCreateResponse>

        /**
         * Returns a raw HTTP response for `get /agent_repos/namespaces/{namespace}/repos/{name}`,
         * but is otherwise the same as [RepoService.retrieve].
         */
        @MustBeClosed
        fun retrieve(
            name: String,
            params: RepoRetrieveParams,
        ): HttpResponseFor<RepoRetrieveResponse> = retrieve(name, params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            name: String,
            params: RepoRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<RepoRetrieveResponse> =
            retrieve(params.toBuilder().name(name).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(params: RepoRetrieveParams): HttpResponseFor<RepoRetrieveResponse> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: RepoRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<RepoRetrieveResponse>

        /**
         * Returns a raw HTTP response for `patch /agent_repos/namespaces/{namespace}/repos/{name}`,
         * but is otherwise the same as [RepoService.update].
         */
        @MustBeClosed
        fun update(name: String, params: RepoUpdateParams): HttpResponseFor<RepoUpdateResponse> =
            update(name, params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            name: String,
            params: RepoUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<RepoUpdateResponse> =
            update(params.toBuilder().name(name).build(), requestOptions)

        /** @see update */
        @MustBeClosed
        fun update(params: RepoUpdateParams): HttpResponseFor<RepoUpdateResponse> =
            update(params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            params: RepoUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<RepoUpdateResponse>

        /**
         * Returns a raw HTTP response for `get /agent_repos/namespaces/{namespace}/repos`, but is
         * otherwise the same as [RepoService.list].
         */
        @MustBeClosed
        fun list(namespace: String): HttpResponseFor<RepoListResponse> =
            list(namespace, RepoListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            namespace: String,
            params: RepoListParams = RepoListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<RepoListResponse> =
            list(params.toBuilder().namespace(namespace).build(), requestOptions)

        /** @see list */
        @MustBeClosed
        fun list(
            namespace: String,
            params: RepoListParams = RepoListParams.none(),
        ): HttpResponseFor<RepoListResponse> = list(namespace, params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: RepoListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<RepoListResponse>

        /** @see list */
        @MustBeClosed
        fun list(params: RepoListParams): HttpResponseFor<RepoListResponse> =
            list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            namespace: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<RepoListResponse> =
            list(namespace, RepoListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete
         * /agent_repos/namespaces/{namespace}/repos/{name}`, but is otherwise the same as
         * [RepoService.delete].
         */
        @MustBeClosed
        fun delete(name: String, params: RepoDeleteParams): HttpResponseFor<RepoDeleteResponse> =
            delete(name, params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            name: String,
            params: RepoDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<RepoDeleteResponse> =
            delete(params.toBuilder().name(name).build(), requestOptions)

        /** @see delete */
        @MustBeClosed
        fun delete(params: RepoDeleteParams): HttpResponseFor<RepoDeleteResponse> =
            delete(params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            params: RepoDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<RepoDeleteResponse>

        /**
         * Returns a raw HTTP response for `post
         * /agent_repos/namespaces/{namespace}/repos/{name}/commits`, but is otherwise the same as
         * [RepoService.commits].
         */
        @MustBeClosed
        fun commits(name: String, params: RepoCommitsParams): HttpResponseFor<RepoCommitsResponse> =
            commits(name, params, RequestOptions.none())

        /** @see commits */
        @MustBeClosed
        fun commits(
            name: String,
            params: RepoCommitsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<RepoCommitsResponse> =
            commits(params.toBuilder().name(name).build(), requestOptions)

        /** @see commits */
        @MustBeClosed
        fun commits(params: RepoCommitsParams): HttpResponseFor<RepoCommitsResponse> =
            commits(params, RequestOptions.none())

        /** @see commits */
        @MustBeClosed
        fun commits(
            params: RepoCommitsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<RepoCommitsResponse>

        /**
         * Returns a raw HTTP response for `post
         * /agent_repos/namespaces/{namespace}/repos/{name}/compact`, but is otherwise the same as
         * [RepoService.compact].
         */
        @MustBeClosed
        fun compact(name: String, params: RepoCompactParams): HttpResponseFor<RepoCompactResponse> =
            compact(name, params, RequestOptions.none())

        /** @see compact */
        @MustBeClosed
        fun compact(
            name: String,
            params: RepoCompactParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<RepoCompactResponse> =
            compact(params.toBuilder().name(name).build(), requestOptions)

        /** @see compact */
        @MustBeClosed
        fun compact(params: RepoCompactParams): HttpResponseFor<RepoCompactResponse> =
            compact(params, RequestOptions.none())

        /** @see compact */
        @MustBeClosed
        fun compact(
            params: RepoCompactParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<RepoCompactResponse>

        /**
         * Returns a raw HTTP response for `post
         * /agent_repos/namespaces/{namespace}/repos/{name}/fork`, but is otherwise the same as
         * [RepoService.fork].
         */
        @MustBeClosed
        fun fork(pathName: String, params: RepoForkParams): HttpResponseFor<RepoForkResponse> =
            fork(pathName, params, RequestOptions.none())

        /** @see fork */
        @MustBeClosed
        fun fork(
            pathName: String,
            params: RepoForkParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<RepoForkResponse> =
            fork(params.toBuilder().pathName(pathName).build(), requestOptions)

        /** @see fork */
        @MustBeClosed
        fun fork(params: RepoForkParams): HttpResponseFor<RepoForkResponse> =
            fork(params, RequestOptions.none())

        /** @see fork */
        @MustBeClosed
        fun fork(
            params: RepoForkParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<RepoForkResponse>

        /**
         * Returns a raw HTTP response for `post
         * /agent_repos/namespaces/{namespace}/repos/{name}/import`, but is otherwise the same as
         * [RepoService.import_].
         */
        @MustBeClosed
        fun import_(name: String, params: RepoImportParams): HttpResponseFor<RepoImportResponse> =
            import_(name, params, RequestOptions.none())

        /** @see import_ */
        @MustBeClosed
        fun import_(
            name: String,
            params: RepoImportParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<RepoImportResponse> =
            import_(params.toBuilder().name(name).build(), requestOptions)

        /** @see import_ */
        @MustBeClosed
        fun import_(params: RepoImportParams): HttpResponseFor<RepoImportResponse> =
            import_(params, RequestOptions.none())

        /** @see import_ */
        @MustBeClosed
        fun import_(
            params: RepoImportParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<RepoImportResponse>

        /**
         * Returns a raw HTTP response for `get
         * /agent_repos/namespaces/{namespace}/repos/{name}/blob/{hash}`, but is otherwise the same
         * as [RepoService.retrieveBlob].
         */
        @MustBeClosed
        fun retrieveBlob(hash: String, params: RepoRetrieveBlobParams): HttpResponse =
            retrieveBlob(hash, params, RequestOptions.none())

        /** @see retrieveBlob */
        @MustBeClosed
        fun retrieveBlob(
            hash: String,
            params: RepoRetrieveBlobParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse = retrieveBlob(params.toBuilder().hash(hash).build(), requestOptions)

        /** @see retrieveBlob */
        @MustBeClosed
        fun retrieveBlob(params: RepoRetrieveBlobParams): HttpResponse =
            retrieveBlob(params, RequestOptions.none())

        /** @see retrieveBlob */
        @MustBeClosed
        fun retrieveBlob(
            params: RepoRetrieveBlobParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse

        /**
         * Returns a raw HTTP response for `get
         * /agent_repos/namespaces/{namespace}/repos/{name}/file`, but is otherwise the same as
         * [RepoService.retrieveFile].
         */
        @MustBeClosed
        fun retrieveFile(name: String, params: RepoRetrieveFileParams): HttpResponse =
            retrieveFile(name, params, RequestOptions.none())

        /** @see retrieveFile */
        @MustBeClosed
        fun retrieveFile(
            name: String,
            params: RepoRetrieveFileParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse = retrieveFile(params.toBuilder().name(name).build(), requestOptions)

        /** @see retrieveFile */
        @MustBeClosed
        fun retrieveFile(params: RepoRetrieveFileParams): HttpResponse =
            retrieveFile(params, RequestOptions.none())

        /** @see retrieveFile */
        @MustBeClosed
        fun retrieveFile(
            params: RepoRetrieveFileParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse

        /**
         * Returns a raw HTTP response for `get
         * /agent_repos/namespaces/{namespace}/repos/{name}/commit/{hash}`, but is otherwise the
         * same as [RepoService.retrieveGet].
         */
        @MustBeClosed
        fun retrieveGet(
            hash: String,
            params: RepoRetrieveGetParams,
        ): HttpResponseFor<RepoRetrieveGetResponse> =
            retrieveGet(hash, params, RequestOptions.none())

        /** @see retrieveGet */
        @MustBeClosed
        fun retrieveGet(
            hash: String,
            params: RepoRetrieveGetParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<RepoRetrieveGetResponse> =
            retrieveGet(params.toBuilder().hash(hash).build(), requestOptions)

        /** @see retrieveGet */
        @MustBeClosed
        fun retrieveGet(params: RepoRetrieveGetParams): HttpResponseFor<RepoRetrieveGetResponse> =
            retrieveGet(params, RequestOptions.none())

        /** @see retrieveGet */
        @MustBeClosed
        fun retrieveGet(
            params: RepoRetrieveGetParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<RepoRetrieveGetResponse>

        /**
         * Returns a raw HTTP response for `get
         * /agent_repos/namespaces/{namespace}/repos/{name}/tree/{hash}`, but is otherwise the same
         * as [RepoService.retrieveGet3].
         */
        @MustBeClosed
        fun retrieveGet3(
            hash: String,
            params: RepoRetrieveGet3Params,
        ): HttpResponseFor<RepoRetrieveGet3Response> =
            retrieveGet3(hash, params, RequestOptions.none())

        /** @see retrieveGet3 */
        @MustBeClosed
        fun retrieveGet3(
            hash: String,
            params: RepoRetrieveGet3Params,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<RepoRetrieveGet3Response> =
            retrieveGet3(params.toBuilder().hash(hash).build(), requestOptions)

        /** @see retrieveGet3 */
        @MustBeClosed
        fun retrieveGet3(
            params: RepoRetrieveGet3Params
        ): HttpResponseFor<RepoRetrieveGet3Response> = retrieveGet3(params, RequestOptions.none())

        /** @see retrieveGet3 */
        @MustBeClosed
        fun retrieveGet3(
            params: RepoRetrieveGet3Params,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<RepoRetrieveGet3Response>

        /**
         * Returns a raw HTTP response for `get
         * /agent_repos/namespaces/{namespace}/repos/{name}/log`, but is otherwise the same as
         * [RepoService.retrieveLog].
         */
        @MustBeClosed
        fun retrieveLog(
            name: String,
            params: RepoRetrieveLogParams,
        ): HttpResponseFor<RepoRetrieveLogResponse> =
            retrieveLog(name, params, RequestOptions.none())

        /** @see retrieveLog */
        @MustBeClosed
        fun retrieveLog(
            name: String,
            params: RepoRetrieveLogParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<RepoRetrieveLogResponse> =
            retrieveLog(params.toBuilder().name(name).build(), requestOptions)

        /** @see retrieveLog */
        @MustBeClosed
        fun retrieveLog(params: RepoRetrieveLogParams): HttpResponseFor<RepoRetrieveLogResponse> =
            retrieveLog(params, RequestOptions.none())

        /** @see retrieveLog */
        @MustBeClosed
        fun retrieveLog(
            params: RepoRetrieveLogParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<RepoRetrieveLogResponse>

        /**
         * Returns a raw HTTP response for `get
         * /agent_repos/namespaces/{namespace}/repos/{name}/raw/{ref}/{path}`, but is otherwise the
         * same as [RepoService.retrieveRaw].
         */
        @MustBeClosed
        fun retrieveRaw(name: String, params: RepoRetrieveRawParams): HttpResponse =
            retrieveRaw(name, params, RequestOptions.none())

        /** @see retrieveRaw */
        @MustBeClosed
        fun retrieveRaw(
            name: String,
            params: RepoRetrieveRawParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse = retrieveRaw(params.toBuilder().name(name).build(), requestOptions)

        /** @see retrieveRaw */
        @MustBeClosed
        fun retrieveRaw(params: RepoRetrieveRawParams): HttpResponse =
            retrieveRaw(params, RequestOptions.none())

        /** @see retrieveRaw */
        @MustBeClosed
        fun retrieveRaw(
            params: RepoRetrieveRawParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse

        /**
         * Returns a raw HTTP response for `get
         * /agent_repos/namespaces/{namespace}/repos/{name}/refs`, but is otherwise the same as
         * [RepoService.retrieveRefs].
         */
        @MustBeClosed
        fun retrieveRefs(
            name: String,
            params: RepoRetrieveRefsParams,
        ): HttpResponseFor<RepoRetrieveRefsResponse> =
            retrieveRefs(name, params, RequestOptions.none())

        /** @see retrieveRefs */
        @MustBeClosed
        fun retrieveRefs(
            name: String,
            params: RepoRetrieveRefsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<RepoRetrieveRefsResponse> =
            retrieveRefs(params.toBuilder().name(name).build(), requestOptions)

        /** @see retrieveRefs */
        @MustBeClosed
        fun retrieveRefs(
            params: RepoRetrieveRefsParams
        ): HttpResponseFor<RepoRetrieveRefsResponse> = retrieveRefs(params, RequestOptions.none())

        /** @see retrieveRefs */
        @MustBeClosed
        fun retrieveRefs(
            params: RepoRetrieveRefsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<RepoRetrieveRefsResponse>

        /**
         * Returns a raw HTTP response for `get
         * /agent_repos/namespaces/{namespace}/repos/{name}/tokens`, but is otherwise the same as
         * [RepoService.retrieveTokens].
         */
        @MustBeClosed
        fun retrieveTokens(
            name: String,
            params: RepoRetrieveTokensParams,
        ): HttpResponseFor<RepoRetrieveTokensResponse> =
            retrieveTokens(name, params, RequestOptions.none())

        /** @see retrieveTokens */
        @MustBeClosed
        fun retrieveTokens(
            name: String,
            params: RepoRetrieveTokensParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<RepoRetrieveTokensResponse> =
            retrieveTokens(params.toBuilder().name(name).build(), requestOptions)

        /** @see retrieveTokens */
        @MustBeClosed
        fun retrieveTokens(
            params: RepoRetrieveTokensParams
        ): HttpResponseFor<RepoRetrieveTokensResponse> =
            retrieveTokens(params, RequestOptions.none())

        /** @see retrieveTokens */
        @MustBeClosed
        fun retrieveTokens(
            params: RepoRetrieveTokensParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<RepoRetrieveTokensResponse>
    }
}
