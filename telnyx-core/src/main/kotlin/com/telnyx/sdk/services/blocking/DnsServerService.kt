// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking

import com.google.errorprone.annotations.MustBeClosed
import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.dnsservers.DnsServerCreateParams
import com.telnyx.sdk.models.dnsservers.DnsServerCreateResponse
import com.telnyx.sdk.models.dnsservers.DnsServerDeleteParams
import com.telnyx.sdk.models.dnsservers.DnsServerDeleteResponse
import com.telnyx.sdk.models.dnsservers.DnsServerListPage
import com.telnyx.sdk.models.dnsservers.DnsServerListParams
import com.telnyx.sdk.models.dnsservers.DnsServerRetrieveParams
import com.telnyx.sdk.models.dnsservers.DnsServerRetrieveResponse
import com.telnyx.sdk.models.dnsservers.DnsServerUpdateParams
import com.telnyx.sdk.models.dnsservers.DnsServerUpdateResponse
import java.util.function.Consumer

/** DNS servers resolve private names and forward queries through a Network. */
interface DnsServerService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): DnsServerService

    /**
     * Creates a DNS server on a Network and queues deployment. Every server serves
     * `private.telnyxcompute.com` plus its additional zones. Names outside served and forwarded
     * zones go to the configured forwarders, or to public resolvers when forwarders are empty. Poll
     * the server until its status is `provisioned` before use.
     */
    fun create(params: DnsServerCreateParams): DnsServerCreateResponse =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: DnsServerCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): DnsServerCreateResponse

    /**
     * Returns the DNS server configuration, address, and deployment status. A server outside the
     * account returns HTTP 404.
     */
    fun retrieve(id: String): DnsServerRetrieveResponse =
        retrieve(id, DnsServerRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        id: String,
        params: DnsServerRetrieveParams = DnsServerRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): DnsServerRetrieveResponse = retrieve(params.toBuilder().id(id).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        id: String,
        params: DnsServerRetrieveParams = DnsServerRetrieveParams.none(),
    ): DnsServerRetrieveResponse = retrieve(id, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: DnsServerRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): DnsServerRetrieveResponse

    /** @see retrieve */
    fun retrieve(params: DnsServerRetrieveParams): DnsServerRetrieveResponse =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(id: String, requestOptions: RequestOptions): DnsServerRetrieveResponse =
        retrieve(id, DnsServerRetrieveParams.none(), requestOptions)

    /**
     * Updates the name, zones, forwarders, or forward zones and queues deployment. Each supplied
     * list replaces the stored list. Send an empty object `{}` to retry a failed deployment with
     * the stored configuration. Updates require status `provisioned` or `failed`. The Network and
     * region cannot change.
     */
    fun update(id: String): DnsServerUpdateResponse = update(id, DnsServerUpdateParams.none())

    /** @see update */
    fun update(
        id: String,
        params: DnsServerUpdateParams = DnsServerUpdateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): DnsServerUpdateResponse = update(params.toBuilder().id(id).build(), requestOptions)

    /** @see update */
    fun update(
        id: String,
        params: DnsServerUpdateParams = DnsServerUpdateParams.none(),
    ): DnsServerUpdateResponse = update(id, params, RequestOptions.none())

    /** @see update */
    fun update(
        params: DnsServerUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): DnsServerUpdateResponse

    /** @see update */
    fun update(params: DnsServerUpdateParams): DnsServerUpdateResponse =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(id: String, requestOptions: RequestOptions): DnsServerUpdateResponse =
        update(id, DnsServerUpdateParams.none(), requestOptions)

    /**
     * Returns a paginated list of DNS servers on the account. Filter by Network to find its
     * resolvers.
     */
    fun list(): DnsServerListPage = list(DnsServerListParams.none())

    /** @see list */
    fun list(
        params: DnsServerListParams = DnsServerListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): DnsServerListPage

    /** @see list */
    fun list(params: DnsServerListParams = DnsServerListParams.none()): DnsServerListPage =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): DnsServerListPage =
        list(DnsServerListParams.none(), requestOptions)

    /**
     * Queues removal and returns the server with status `deleting`. The record disappears after
     * removal completes. Deletion returns HTTP 409 if the server address is a Tailscale router's
     * only advertised route. Add another route or delete that router first.
     */
    fun delete(id: String): DnsServerDeleteResponse = delete(id, DnsServerDeleteParams.none())

    /** @see delete */
    fun delete(
        id: String,
        params: DnsServerDeleteParams = DnsServerDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): DnsServerDeleteResponse = delete(params.toBuilder().id(id).build(), requestOptions)

    /** @see delete */
    fun delete(
        id: String,
        params: DnsServerDeleteParams = DnsServerDeleteParams.none(),
    ): DnsServerDeleteResponse = delete(id, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: DnsServerDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): DnsServerDeleteResponse

    /** @see delete */
    fun delete(params: DnsServerDeleteParams): DnsServerDeleteResponse =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(id: String, requestOptions: RequestOptions): DnsServerDeleteResponse =
        delete(id, DnsServerDeleteParams.none(), requestOptions)

    /** A view of [DnsServerService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): DnsServerService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /dns_servers`, but is otherwise the same as
         * [DnsServerService.create].
         */
        @MustBeClosed
        fun create(params: DnsServerCreateParams): HttpResponseFor<DnsServerCreateResponse> =
            create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: DnsServerCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<DnsServerCreateResponse>

        /**
         * Returns a raw HTTP response for `get /dns_servers/{id}`, but is otherwise the same as
         * [DnsServerService.retrieve].
         */
        @MustBeClosed
        fun retrieve(id: String): HttpResponseFor<DnsServerRetrieveResponse> =
            retrieve(id, DnsServerRetrieveParams.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            id: String,
            params: DnsServerRetrieveParams = DnsServerRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<DnsServerRetrieveResponse> =
            retrieve(params.toBuilder().id(id).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            id: String,
            params: DnsServerRetrieveParams = DnsServerRetrieveParams.none(),
        ): HttpResponseFor<DnsServerRetrieveResponse> = retrieve(id, params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: DnsServerRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<DnsServerRetrieveResponse>

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(params: DnsServerRetrieveParams): HttpResponseFor<DnsServerRetrieveResponse> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            id: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<DnsServerRetrieveResponse> =
            retrieve(id, DnsServerRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `patch /dns_servers/{id}`, but is otherwise the same as
         * [DnsServerService.update].
         */
        @MustBeClosed
        fun update(id: String): HttpResponseFor<DnsServerUpdateResponse> =
            update(id, DnsServerUpdateParams.none())

        /** @see update */
        @MustBeClosed
        fun update(
            id: String,
            params: DnsServerUpdateParams = DnsServerUpdateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<DnsServerUpdateResponse> =
            update(params.toBuilder().id(id).build(), requestOptions)

        /** @see update */
        @MustBeClosed
        fun update(
            id: String,
            params: DnsServerUpdateParams = DnsServerUpdateParams.none(),
        ): HttpResponseFor<DnsServerUpdateResponse> = update(id, params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            params: DnsServerUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<DnsServerUpdateResponse>

        /** @see update */
        @MustBeClosed
        fun update(params: DnsServerUpdateParams): HttpResponseFor<DnsServerUpdateResponse> =
            update(params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            id: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<DnsServerUpdateResponse> =
            update(id, DnsServerUpdateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /dns_servers`, but is otherwise the same as
         * [DnsServerService.list].
         */
        @MustBeClosed
        fun list(): HttpResponseFor<DnsServerListPage> = list(DnsServerListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: DnsServerListParams = DnsServerListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<DnsServerListPage>

        /** @see list */
        @MustBeClosed
        fun list(
            params: DnsServerListParams = DnsServerListParams.none()
        ): HttpResponseFor<DnsServerListPage> = list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(requestOptions: RequestOptions): HttpResponseFor<DnsServerListPage> =
            list(DnsServerListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /dns_servers/{id}`, but is otherwise the same as
         * [DnsServerService.delete].
         */
        @MustBeClosed
        fun delete(id: String): HttpResponseFor<DnsServerDeleteResponse> =
            delete(id, DnsServerDeleteParams.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            id: String,
            params: DnsServerDeleteParams = DnsServerDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<DnsServerDeleteResponse> =
            delete(params.toBuilder().id(id).build(), requestOptions)

        /** @see delete */
        @MustBeClosed
        fun delete(
            id: String,
            params: DnsServerDeleteParams = DnsServerDeleteParams.none(),
        ): HttpResponseFor<DnsServerDeleteResponse> = delete(id, params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            params: DnsServerDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<DnsServerDeleteResponse>

        /** @see delete */
        @MustBeClosed
        fun delete(params: DnsServerDeleteParams): HttpResponseFor<DnsServerDeleteResponse> =
            delete(params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            id: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<DnsServerDeleteResponse> =
            delete(id, DnsServerDeleteParams.none(), requestOptions)
    }
}
