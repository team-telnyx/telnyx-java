// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.agentrepos

import com.google.errorprone.annotations.MustBeClosed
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
import com.telnyx.sdk.services.blocking.agentrepos.namespaces.RepoService
import com.telnyx.sdk.services.blocking.agentrepos.namespaces.TokenService
import java.util.function.Consumer

/** Groups of repositories in an organization. */
interface NamespaceService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): NamespaceService

    fun repos(): RepoService

    /** Per-repository Git credentials. */
    fun tokens(): TokenService

    /**
     * Creates a namespace, a named group of repositories, in the organization. Names are 2 to 63
     * characters of letters, digits, `.`, `_` and `-`, start with a letter or digit, and are unique
     * within the organization. Creating a repository in a namespace that does not exist also
     * creates it.
     */
    fun create(params: NamespaceCreateParams): NamespaceCreateResponse =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: NamespaceCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): NamespaceCreateResponse

    /** Returns one namespace of the organization. */
    fun retrieve(namespace: String): NamespaceRetrieveResponse =
        retrieve(namespace, NamespaceRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        namespace: String,
        params: NamespaceRetrieveParams = NamespaceRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): NamespaceRetrieveResponse =
        retrieve(params.toBuilder().namespace(namespace).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        namespace: String,
        params: NamespaceRetrieveParams = NamespaceRetrieveParams.none(),
    ): NamespaceRetrieveResponse = retrieve(namespace, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: NamespaceRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): NamespaceRetrieveResponse

    /** @see retrieve */
    fun retrieve(params: NamespaceRetrieveParams): NamespaceRetrieveResponse =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(namespace: String, requestOptions: RequestOptions): NamespaceRetrieveResponse =
        retrieve(namespace, NamespaceRetrieveParams.none(), requestOptions)

    /**
     * Lists the namespaces of the organization in ascending name order, one page at a time. Pass
     * `meta.next_cursor` as `cursor` for the next page; an empty `next_cursor` marks the last page.
     */
    fun list(): NamespaceListResponse = list(NamespaceListParams.none())

    /** @see list */
    fun list(
        params: NamespaceListParams = NamespaceListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): NamespaceListResponse

    /** @see list */
    fun list(params: NamespaceListParams = NamespaceListParams.none()): NamespaceListResponse =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): NamespaceListResponse =
        list(NamespaceListParams.none(), requestOptions)

    /**
     * Deletes a namespace that holds no repositories. A namespace that still contains repositories
     * answers `409`.
     */
    fun delete(namespace: String) = delete(namespace, NamespaceDeleteParams.none())

    /** @see delete */
    fun delete(
        namespace: String,
        params: NamespaceDeleteParams = NamespaceDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ) = delete(params.toBuilder().namespace(namespace).build(), requestOptions)

    /** @see delete */
    fun delete(namespace: String, params: NamespaceDeleteParams = NamespaceDeleteParams.none()) =
        delete(namespace, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: NamespaceDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    )

    /** @see delete */
    fun delete(params: NamespaceDeleteParams) = delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(namespace: String, requestOptions: RequestOptions) =
        delete(namespace, NamespaceDeleteParams.none(), requestOptions)

    /** A view of [NamespaceService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): NamespaceService.WithRawResponse

        fun repos(): RepoService.WithRawResponse

        /** Per-repository Git credentials. */
        fun tokens(): TokenService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /agent_repos/namespaces`, but is otherwise the same
         * as [NamespaceService.create].
         */
        @MustBeClosed
        fun create(params: NamespaceCreateParams): HttpResponseFor<NamespaceCreateResponse> =
            create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: NamespaceCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<NamespaceCreateResponse>

        /**
         * Returns a raw HTTP response for `get /agent_repos/namespaces/{namespace}`, but is
         * otherwise the same as [NamespaceService.retrieve].
         */
        @MustBeClosed
        fun retrieve(namespace: String): HttpResponseFor<NamespaceRetrieveResponse> =
            retrieve(namespace, NamespaceRetrieveParams.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            namespace: String,
            params: NamespaceRetrieveParams = NamespaceRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<NamespaceRetrieveResponse> =
            retrieve(params.toBuilder().namespace(namespace).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            namespace: String,
            params: NamespaceRetrieveParams = NamespaceRetrieveParams.none(),
        ): HttpResponseFor<NamespaceRetrieveResponse> =
            retrieve(namespace, params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: NamespaceRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<NamespaceRetrieveResponse>

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(params: NamespaceRetrieveParams): HttpResponseFor<NamespaceRetrieveResponse> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            namespace: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<NamespaceRetrieveResponse> =
            retrieve(namespace, NamespaceRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /agent_repos/namespaces`, but is otherwise the same
         * as [NamespaceService.list].
         */
        @MustBeClosed
        fun list(): HttpResponseFor<NamespaceListResponse> = list(NamespaceListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: NamespaceListParams = NamespaceListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<NamespaceListResponse>

        /** @see list */
        @MustBeClosed
        fun list(
            params: NamespaceListParams = NamespaceListParams.none()
        ): HttpResponseFor<NamespaceListResponse> = list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(requestOptions: RequestOptions): HttpResponseFor<NamespaceListResponse> =
            list(NamespaceListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /agent_repos/namespaces/{namespace}`, but is
         * otherwise the same as [NamespaceService.delete].
         */
        @MustBeClosed
        fun delete(namespace: String): HttpResponse =
            delete(namespace, NamespaceDeleteParams.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            namespace: String,
            params: NamespaceDeleteParams = NamespaceDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse = delete(params.toBuilder().namespace(namespace).build(), requestOptions)

        /** @see delete */
        @MustBeClosed
        fun delete(
            namespace: String,
            params: NamespaceDeleteParams = NamespaceDeleteParams.none(),
        ): HttpResponse = delete(namespace, params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            params: NamespaceDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponse

        /** @see delete */
        @MustBeClosed
        fun delete(params: NamespaceDeleteParams): HttpResponse =
            delete(params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(namespace: String, requestOptions: RequestOptions): HttpResponse =
            delete(namespace, NamespaceDeleteParams.none(), requestOptions)
    }
}
