// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.agentrepos

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponse
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.agentrepos.namespaces.NamespaceCreateParams
import com.telnyx.sdk.models.agentrepos.namespaces.NamespaceCreateResponse
import com.telnyx.sdk.models.agentrepos.namespaces.NamespaceDeleteParams
import com.telnyx.sdk.models.agentrepos.namespaces.NamespaceListParams
import com.telnyx.sdk.models.agentrepos.namespaces.NamespaceListResponse
import com.telnyx.sdk.models.agentrepos.namespaces.NamespaceRetrieveParams
import com.telnyx.sdk.models.agentrepos.namespaces.NamespaceRetrieveResponse
import com.telnyx.sdk.services.async.agentrepos.namespaces.RepoServiceAsync
import com.telnyx.sdk.services.async.agentrepos.namespaces.TokenServiceAsync
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** Groups of repositories in an organization. */
interface NamespaceServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): NamespaceServiceAsync

    fun repos(): RepoServiceAsync

    /** Per-repository Git credentials. */
    fun tokens(): TokenServiceAsync

    /**
     * Creates a namespace, a named group of repositories, in the organization. Names are 2 to 63
     * characters of letters, digits, `.`, `_` and `-`, start with a letter or digit, and are unique
     * within the organization. Creating a repository in a namespace that does not exist also
     * creates it.
     */
    fun create(params: NamespaceCreateParams): CompletableFuture<NamespaceCreateResponse> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: NamespaceCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<NamespaceCreateResponse>

    /** Returns one namespace of the organization. */
    fun retrieve(namespace: String): CompletableFuture<NamespaceRetrieveResponse> =
        retrieve(namespace, NamespaceRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        namespace: String,
        params: NamespaceRetrieveParams = NamespaceRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<NamespaceRetrieveResponse> =
        retrieve(params.toBuilder().namespace(namespace).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        namespace: String,
        params: NamespaceRetrieveParams = NamespaceRetrieveParams.none(),
    ): CompletableFuture<NamespaceRetrieveResponse> =
        retrieve(namespace, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: NamespaceRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<NamespaceRetrieveResponse>

    /** @see retrieve */
    fun retrieve(params: NamespaceRetrieveParams): CompletableFuture<NamespaceRetrieveResponse> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        namespace: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<NamespaceRetrieveResponse> =
        retrieve(namespace, NamespaceRetrieveParams.none(), requestOptions)

    /**
     * Lists the namespaces of the organization in ascending name order, one page at a time. Pass
     * `meta.next_cursor` as `cursor` for the next page; an empty `next_cursor` marks the last page.
     */
    fun list(): CompletableFuture<NamespaceListResponse> = list(NamespaceListParams.none())

    /** @see list */
    fun list(
        params: NamespaceListParams = NamespaceListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<NamespaceListResponse>

    /** @see list */
    fun list(
        params: NamespaceListParams = NamespaceListParams.none()
    ): CompletableFuture<NamespaceListResponse> = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<NamespaceListResponse> =
        list(NamespaceListParams.none(), requestOptions)

    /**
     * Deletes a namespace that holds no repositories. A namespace that still contains repositories
     * answers `409`.
     */
    fun delete(namespace: String): CompletableFuture<Void?> =
        delete(namespace, NamespaceDeleteParams.none())

    /** @see delete */
    fun delete(
        namespace: String,
        params: NamespaceDeleteParams = NamespaceDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?> =
        delete(params.toBuilder().namespace(namespace).build(), requestOptions)

    /** @see delete */
    fun delete(
        namespace: String,
        params: NamespaceDeleteParams = NamespaceDeleteParams.none(),
    ): CompletableFuture<Void?> = delete(namespace, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: NamespaceDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?>

    /** @see delete */
    fun delete(params: NamespaceDeleteParams): CompletableFuture<Void?> =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(namespace: String, requestOptions: RequestOptions): CompletableFuture<Void?> =
        delete(namespace, NamespaceDeleteParams.none(), requestOptions)

    /**
     * A view of [NamespaceServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): NamespaceServiceAsync.WithRawResponse

        fun repos(): RepoServiceAsync.WithRawResponse

        /** Per-repository Git credentials. */
        fun tokens(): TokenServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /agent_repos/namespaces`, but is otherwise the same
         * as [NamespaceServiceAsync.create].
         */
        fun create(
            params: NamespaceCreateParams
        ): CompletableFuture<HttpResponseFor<NamespaceCreateResponse>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: NamespaceCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<NamespaceCreateResponse>>

        /**
         * Returns a raw HTTP response for `get /agent_repos/namespaces/{namespace}`, but is
         * otherwise the same as [NamespaceServiceAsync.retrieve].
         */
        fun retrieve(
            namespace: String
        ): CompletableFuture<HttpResponseFor<NamespaceRetrieveResponse>> =
            retrieve(namespace, NamespaceRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            namespace: String,
            params: NamespaceRetrieveParams = NamespaceRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<NamespaceRetrieveResponse>> =
            retrieve(params.toBuilder().namespace(namespace).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            namespace: String,
            params: NamespaceRetrieveParams = NamespaceRetrieveParams.none(),
        ): CompletableFuture<HttpResponseFor<NamespaceRetrieveResponse>> =
            retrieve(namespace, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: NamespaceRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<NamespaceRetrieveResponse>>

        /** @see retrieve */
        fun retrieve(
            params: NamespaceRetrieveParams
        ): CompletableFuture<HttpResponseFor<NamespaceRetrieveResponse>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            namespace: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<NamespaceRetrieveResponse>> =
            retrieve(namespace, NamespaceRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /agent_repos/namespaces`, but is otherwise the same
         * as [NamespaceServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<NamespaceListResponse>> =
            list(NamespaceListParams.none())

        /** @see list */
        fun list(
            params: NamespaceListParams = NamespaceListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<NamespaceListResponse>>

        /** @see list */
        fun list(
            params: NamespaceListParams = NamespaceListParams.none()
        ): CompletableFuture<HttpResponseFor<NamespaceListResponse>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<NamespaceListResponse>> =
            list(NamespaceListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /agent_repos/namespaces/{namespace}`, but is
         * otherwise the same as [NamespaceServiceAsync.delete].
         */
        fun delete(namespace: String): CompletableFuture<HttpResponse> =
            delete(namespace, NamespaceDeleteParams.none())

        /** @see delete */
        fun delete(
            namespace: String,
            params: NamespaceDeleteParams = NamespaceDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse> =
            delete(params.toBuilder().namespace(namespace).build(), requestOptions)

        /** @see delete */
        fun delete(
            namespace: String,
            params: NamespaceDeleteParams = NamespaceDeleteParams.none(),
        ): CompletableFuture<HttpResponse> = delete(namespace, params, RequestOptions.none())

        /** @see delete */
        fun delete(
            params: NamespaceDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse>

        /** @see delete */
        fun delete(params: NamespaceDeleteParams): CompletableFuture<HttpResponse> =
            delete(params, RequestOptions.none())

        /** @see delete */
        fun delete(
            namespace: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponse> =
            delete(namespace, NamespaceDeleteParams.none(), requestOptions)
    }
}
