// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.dnsservers.DnsServerCreateParams
import com.telnyx.sdk.models.dnsservers.DnsServerCreateResponse
import com.telnyx.sdk.models.dnsservers.DnsServerDeleteParams
import com.telnyx.sdk.models.dnsservers.DnsServerDeleteResponse
import com.telnyx.sdk.models.dnsservers.DnsServerListPageAsync
import com.telnyx.sdk.models.dnsservers.DnsServerListParams
import com.telnyx.sdk.models.dnsservers.DnsServerRetrieveParams
import com.telnyx.sdk.models.dnsservers.DnsServerRetrieveResponse
import com.telnyx.sdk.models.dnsservers.DnsServerUpdateParams
import com.telnyx.sdk.models.dnsservers.DnsServerUpdateResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** DNS servers resolve private names and forward queries through a Network. */
interface DnsServerServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): DnsServerServiceAsync

    /**
     * Creates a DNS server on a Network and queues deployment. Every server serves
     * `private.telnyxcompute.com` plus its additional zones. Names outside served and forwarded
     * zones go to the configured forwarders, or to public resolvers when forwarders are empty. Poll
     * the server until its status is `provisioned` before use.
     */
    fun create(params: DnsServerCreateParams): CompletableFuture<DnsServerCreateResponse> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: DnsServerCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<DnsServerCreateResponse>

    /**
     * Returns the DNS server configuration, address, and deployment status. A server outside the
     * account returns HTTP 404.
     */
    fun retrieve(id: String): CompletableFuture<DnsServerRetrieveResponse> =
        retrieve(id, DnsServerRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        id: String,
        params: DnsServerRetrieveParams = DnsServerRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<DnsServerRetrieveResponse> =
        retrieve(params.toBuilder().id(id).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        id: String,
        params: DnsServerRetrieveParams = DnsServerRetrieveParams.none(),
    ): CompletableFuture<DnsServerRetrieveResponse> = retrieve(id, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: DnsServerRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<DnsServerRetrieveResponse>

    /** @see retrieve */
    fun retrieve(params: DnsServerRetrieveParams): CompletableFuture<DnsServerRetrieveResponse> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        id: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<DnsServerRetrieveResponse> =
        retrieve(id, DnsServerRetrieveParams.none(), requestOptions)

    /**
     * Updates the name, zones, forwarders, or forward zones and queues deployment. Each supplied
     * list replaces the stored list. Send an empty object `{}` to retry a failed deployment with
     * the stored configuration. Updates require status `provisioned` or `failed`. The Network and
     * region cannot change.
     */
    fun update(id: String): CompletableFuture<DnsServerUpdateResponse> =
        update(id, DnsServerUpdateParams.none())

    /** @see update */
    fun update(
        id: String,
        params: DnsServerUpdateParams = DnsServerUpdateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<DnsServerUpdateResponse> =
        update(params.toBuilder().id(id).build(), requestOptions)

    /** @see update */
    fun update(
        id: String,
        params: DnsServerUpdateParams = DnsServerUpdateParams.none(),
    ): CompletableFuture<DnsServerUpdateResponse> = update(id, params, RequestOptions.none())

    /** @see update */
    fun update(
        params: DnsServerUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<DnsServerUpdateResponse>

    /** @see update */
    fun update(params: DnsServerUpdateParams): CompletableFuture<DnsServerUpdateResponse> =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        id: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<DnsServerUpdateResponse> =
        update(id, DnsServerUpdateParams.none(), requestOptions)

    /**
     * Returns a paginated list of DNS servers on the account. Filter by Network to find its
     * resolvers.
     */
    fun list(): CompletableFuture<DnsServerListPageAsync> = list(DnsServerListParams.none())

    /** @see list */
    fun list(
        params: DnsServerListParams = DnsServerListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<DnsServerListPageAsync>

    /** @see list */
    fun list(
        params: DnsServerListParams = DnsServerListParams.none()
    ): CompletableFuture<DnsServerListPageAsync> = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<DnsServerListPageAsync> =
        list(DnsServerListParams.none(), requestOptions)

    /**
     * Queues removal and returns the server with status `deleting`. The record disappears after
     * removal completes. Deletion returns HTTP 409 if the server address is a Tailscale router's
     * only advertised route. Add another route or delete that router first.
     */
    fun delete(id: String): CompletableFuture<DnsServerDeleteResponse> =
        delete(id, DnsServerDeleteParams.none())

    /** @see delete */
    fun delete(
        id: String,
        params: DnsServerDeleteParams = DnsServerDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<DnsServerDeleteResponse> =
        delete(params.toBuilder().id(id).build(), requestOptions)

    /** @see delete */
    fun delete(
        id: String,
        params: DnsServerDeleteParams = DnsServerDeleteParams.none(),
    ): CompletableFuture<DnsServerDeleteResponse> = delete(id, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: DnsServerDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<DnsServerDeleteResponse>

    /** @see delete */
    fun delete(params: DnsServerDeleteParams): CompletableFuture<DnsServerDeleteResponse> =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(
        id: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<DnsServerDeleteResponse> =
        delete(id, DnsServerDeleteParams.none(), requestOptions)

    /**
     * A view of [DnsServerServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): DnsServerServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /dns_servers`, but is otherwise the same as
         * [DnsServerServiceAsync.create].
         */
        fun create(
            params: DnsServerCreateParams
        ): CompletableFuture<HttpResponseFor<DnsServerCreateResponse>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: DnsServerCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<DnsServerCreateResponse>>

        /**
         * Returns a raw HTTP response for `get /dns_servers/{id}`, but is otherwise the same as
         * [DnsServerServiceAsync.retrieve].
         */
        fun retrieve(id: String): CompletableFuture<HttpResponseFor<DnsServerRetrieveResponse>> =
            retrieve(id, DnsServerRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            id: String,
            params: DnsServerRetrieveParams = DnsServerRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<DnsServerRetrieveResponse>> =
            retrieve(params.toBuilder().id(id).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            id: String,
            params: DnsServerRetrieveParams = DnsServerRetrieveParams.none(),
        ): CompletableFuture<HttpResponseFor<DnsServerRetrieveResponse>> =
            retrieve(id, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: DnsServerRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<DnsServerRetrieveResponse>>

        /** @see retrieve */
        fun retrieve(
            params: DnsServerRetrieveParams
        ): CompletableFuture<HttpResponseFor<DnsServerRetrieveResponse>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            id: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<DnsServerRetrieveResponse>> =
            retrieve(id, DnsServerRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `patch /dns_servers/{id}`, but is otherwise the same as
         * [DnsServerServiceAsync.update].
         */
        fun update(id: String): CompletableFuture<HttpResponseFor<DnsServerUpdateResponse>> =
            update(id, DnsServerUpdateParams.none())

        /** @see update */
        fun update(
            id: String,
            params: DnsServerUpdateParams = DnsServerUpdateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<DnsServerUpdateResponse>> =
            update(params.toBuilder().id(id).build(), requestOptions)

        /** @see update */
        fun update(
            id: String,
            params: DnsServerUpdateParams = DnsServerUpdateParams.none(),
        ): CompletableFuture<HttpResponseFor<DnsServerUpdateResponse>> =
            update(id, params, RequestOptions.none())

        /** @see update */
        fun update(
            params: DnsServerUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<DnsServerUpdateResponse>>

        /** @see update */
        fun update(
            params: DnsServerUpdateParams
        ): CompletableFuture<HttpResponseFor<DnsServerUpdateResponse>> =
            update(params, RequestOptions.none())

        /** @see update */
        fun update(
            id: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<DnsServerUpdateResponse>> =
            update(id, DnsServerUpdateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /dns_servers`, but is otherwise the same as
         * [DnsServerServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<DnsServerListPageAsync>> =
            list(DnsServerListParams.none())

        /** @see list */
        fun list(
            params: DnsServerListParams = DnsServerListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<DnsServerListPageAsync>>

        /** @see list */
        fun list(
            params: DnsServerListParams = DnsServerListParams.none()
        ): CompletableFuture<HttpResponseFor<DnsServerListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<DnsServerListPageAsync>> =
            list(DnsServerListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /dns_servers/{id}`, but is otherwise the same as
         * [DnsServerServiceAsync.delete].
         */
        fun delete(id: String): CompletableFuture<HttpResponseFor<DnsServerDeleteResponse>> =
            delete(id, DnsServerDeleteParams.none())

        /** @see delete */
        fun delete(
            id: String,
            params: DnsServerDeleteParams = DnsServerDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<DnsServerDeleteResponse>> =
            delete(params.toBuilder().id(id).build(), requestOptions)

        /** @see delete */
        fun delete(
            id: String,
            params: DnsServerDeleteParams = DnsServerDeleteParams.none(),
        ): CompletableFuture<HttpResponseFor<DnsServerDeleteResponse>> =
            delete(id, params, RequestOptions.none())

        /** @see delete */
        fun delete(
            params: DnsServerDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<DnsServerDeleteResponse>>

        /** @see delete */
        fun delete(
            params: DnsServerDeleteParams
        ): CompletableFuture<HttpResponseFor<DnsServerDeleteResponse>> =
            delete(params, RequestOptions.none())

        /** @see delete */
        fun delete(
            id: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<DnsServerDeleteResponse>> =
            delete(id, DnsServerDeleteParams.none(), requestOptions)
    }
}
