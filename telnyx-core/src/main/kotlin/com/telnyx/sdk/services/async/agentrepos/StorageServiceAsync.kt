// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.agentrepos

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponse
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.agentrepos.storage.StorageCreateParams
import com.telnyx.sdk.models.agentrepos.storage.StorageCreateResponse
import com.telnyx.sdk.models.agentrepos.storage.StorageDeleteAllParams
import com.telnyx.sdk.models.agentrepos.storage.StorageListParams
import com.telnyx.sdk.models.agentrepos.storage.StorageListResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** Where the organization's data lives, usage counts and maintenance. */
interface StorageServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): StorageServiceAsync

    /**
     * Names a bucket in the organization's own Telnyx Cloud Storage account to hold repository data
     * (manifests and pack files); the small records stay in the home bucket. The bucket must
     * already exist in the account's bucket list: Agent Repos never creates a named bucket, and
     * proves it again every 10 minutes. No access key is sent or stored; Agent Repos acts with the
     * identity of the request's API key. Before the bucket is accepted it is probed: it must accept
     * a write, a read, a conditional write and a list, and refuse a stale conditional write.
     * Storage may be set only while the organization has no namespace, because data is never moved
     * between buckets. A body with a region and no bucket keeps the home bucket.
     */
    fun create(params: StorageCreateParams): CompletableFuture<StorageCreateResponse> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: StorageCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<StorageCreateResponse>

    /**
     * Returns where the organization's data lives. Every record of the organization (repository
     * manifests and pack files, the catalog of namespaces and repositories, token digests, events
     * and webhook settings) is kept in a bucket in the organization's own Telnyx Cloud Storage
     * account, named `agent-repos-` followed by 20 hex characters and created on first use. When
     * the organization has named a data bucket with `PUT /agent_repos/storage`, the answer names
     * that bucket. An organization with no storage record answers its home bucket, with
     * `created_by` set to `service` and no `created_at` or `verified_at`.
     */
    fun list(): CompletableFuture<StorageListResponse> = list(StorageListParams.none())

    /** @see list */
    fun list(
        params: StorageListParams = StorageListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<StorageListResponse>

    /** @see list */
    fun list(
        params: StorageListParams = StorageListParams.none()
    ): CompletableFuture<StorageListResponse> = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<StorageListResponse> =
        list(StorageListParams.none(), requestOptions)

    /**
     * Removes the named data bucket from the organization's storage record, so repository data is
     * read from and written to the home bucket again. Nothing is moved between buckets. Allowed
     * only while the organization has no namespace. Reads no request body.
     */
    fun deleteAll(): CompletableFuture<Void?> = deleteAll(StorageDeleteAllParams.none())

    /** @see deleteAll */
    fun deleteAll(
        params: StorageDeleteAllParams = StorageDeleteAllParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<Void?>

    /** @see deleteAll */
    fun deleteAll(
        params: StorageDeleteAllParams = StorageDeleteAllParams.none()
    ): CompletableFuture<Void?> = deleteAll(params, RequestOptions.none())

    /** @see deleteAll */
    fun deleteAll(requestOptions: RequestOptions): CompletableFuture<Void?> =
        deleteAll(StorageDeleteAllParams.none(), requestOptions)

    /**
     * A view of [StorageServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): StorageServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `put /agent_repos/storage`, but is otherwise the same as
         * [StorageServiceAsync.create].
         */
        fun create(
            params: StorageCreateParams
        ): CompletableFuture<HttpResponseFor<StorageCreateResponse>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: StorageCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<StorageCreateResponse>>

        /**
         * Returns a raw HTTP response for `get /agent_repos/storage`, but is otherwise the same as
         * [StorageServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<StorageListResponse>> =
            list(StorageListParams.none())

        /** @see list */
        fun list(
            params: StorageListParams = StorageListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<StorageListResponse>>

        /** @see list */
        fun list(
            params: StorageListParams = StorageListParams.none()
        ): CompletableFuture<HttpResponseFor<StorageListResponse>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<StorageListResponse>> =
            list(StorageListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /agent_repos/storage`, but is otherwise the same
         * as [StorageServiceAsync.deleteAll].
         */
        fun deleteAll(): CompletableFuture<HttpResponse> = deleteAll(StorageDeleteAllParams.none())

        /** @see deleteAll */
        fun deleteAll(
            params: StorageDeleteAllParams = StorageDeleteAllParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse>

        /** @see deleteAll */
        fun deleteAll(
            params: StorageDeleteAllParams = StorageDeleteAllParams.none()
        ): CompletableFuture<HttpResponse> = deleteAll(params, RequestOptions.none())

        /** @see deleteAll */
        fun deleteAll(requestOptions: RequestOptions): CompletableFuture<HttpResponse> =
            deleteAll(StorageDeleteAllParams.none(), requestOptions)
    }
}
