// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.agentgateways

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.agentgateways.cacertificates.AgentGatewayCaCertificateResponse
import com.telnyx.sdk.models.agentgateways.cacertificates.CaCertificateCreateParams
import com.telnyx.sdk.models.agentgateways.cacertificates.CaCertificateDeleteParams
import com.telnyx.sdk.models.agentgateways.cacertificates.CaCertificateListPageAsync
import com.telnyx.sdk.models.agentgateways.cacertificates.CaCertificateListParams
import com.telnyx.sdk.models.agentgateways.cacertificates.CaCertificateRetrieveParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** Custom CA certificates an instance trusts for outbound HTTPS calls. */
interface CaCertificateServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): CaCertificateServiceAsync

    /**
     * Adds a PEM-encoded CA certificate to the instance's trust store. One CA list applies to the
     * whole instance (up to 10 certificates) and is trusted for every outbound HTTPS call the
     * gateway makes. Adding a certificate restarts the gateway once and takes effect within about
     * two minutes. Instances on a chart before `0.3.21` need an upgrade first.
     */
    fun create(
        instanceId: String,
        params: CaCertificateCreateParams,
    ): CompletableFuture<AgentGatewayCaCertificateResponse> =
        create(instanceId, params, RequestOptions.none())

    /** @see create */
    fun create(
        instanceId: String,
        params: CaCertificateCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<AgentGatewayCaCertificateResponse> =
        create(params.toBuilder().instanceId(instanceId).build(), requestOptions)

    /** @see create */
    fun create(
        params: CaCertificateCreateParams
    ): CompletableFuture<AgentGatewayCaCertificateResponse> = create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: CaCertificateCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<AgentGatewayCaCertificateResponse>

    /** Returns one CA certificate trusted by the instance. */
    fun retrieve(
        certificateId: String,
        params: CaCertificateRetrieveParams,
    ): CompletableFuture<AgentGatewayCaCertificateResponse> =
        retrieve(certificateId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        certificateId: String,
        params: CaCertificateRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<AgentGatewayCaCertificateResponse> =
        retrieve(params.toBuilder().certificateId(certificateId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        params: CaCertificateRetrieveParams
    ): CompletableFuture<AgentGatewayCaCertificateResponse> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: CaCertificateRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<AgentGatewayCaCertificateResponse>

    /**
     * Lists the custom CA certificates the instance trusts for outbound HTTPS calls, oldest first,
     * one page at a time.
     */
    fun list(instanceId: String): CompletableFuture<CaCertificateListPageAsync> =
        list(instanceId, CaCertificateListParams.none())

    /** @see list */
    fun list(
        instanceId: String,
        params: CaCertificateListParams = CaCertificateListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CaCertificateListPageAsync> =
        list(params.toBuilder().instanceId(instanceId).build(), requestOptions)

    /** @see list */
    fun list(
        instanceId: String,
        params: CaCertificateListParams = CaCertificateListParams.none(),
    ): CompletableFuture<CaCertificateListPageAsync> =
        list(instanceId, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: CaCertificateListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CaCertificateListPageAsync>

    /** @see list */
    fun list(params: CaCertificateListParams): CompletableFuture<CaCertificateListPageAsync> =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(
        instanceId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<CaCertificateListPageAsync> =
        list(instanceId, CaCertificateListParams.none(), requestOptions)

    /**
     * Removes a CA certificate from the instance and returns it as it was. The gateway restarts
     * once and stops trusting it within about two minutes.
     */
    fun delete(
        certificateId: String,
        params: CaCertificateDeleteParams,
    ): CompletableFuture<AgentGatewayCaCertificateResponse> =
        delete(certificateId, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        certificateId: String,
        params: CaCertificateDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<AgentGatewayCaCertificateResponse> =
        delete(params.toBuilder().certificateId(certificateId).build(), requestOptions)

    /** @see delete */
    fun delete(
        params: CaCertificateDeleteParams
    ): CompletableFuture<AgentGatewayCaCertificateResponse> = delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: CaCertificateDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<AgentGatewayCaCertificateResponse>

    /**
     * A view of [CaCertificateServiceAsync] that provides access to raw HTTP responses for each
     * method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): CaCertificateServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /agent_gateways/{instance_id}/ca_certificates`, but
         * is otherwise the same as [CaCertificateServiceAsync.create].
         */
        fun create(
            instanceId: String,
            params: CaCertificateCreateParams,
        ): CompletableFuture<HttpResponseFor<AgentGatewayCaCertificateResponse>> =
            create(instanceId, params, RequestOptions.none())

        /** @see create */
        fun create(
            instanceId: String,
            params: CaCertificateCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<AgentGatewayCaCertificateResponse>> =
            create(params.toBuilder().instanceId(instanceId).build(), requestOptions)

        /** @see create */
        fun create(
            params: CaCertificateCreateParams
        ): CompletableFuture<HttpResponseFor<AgentGatewayCaCertificateResponse>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: CaCertificateCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<AgentGatewayCaCertificateResponse>>

        /**
         * Returns a raw HTTP response for `get
         * /agent_gateways/{instance_id}/ca_certificates/{certificate_id}`, but is otherwise the
         * same as [CaCertificateServiceAsync.retrieve].
         */
        fun retrieve(
            certificateId: String,
            params: CaCertificateRetrieveParams,
        ): CompletableFuture<HttpResponseFor<AgentGatewayCaCertificateResponse>> =
            retrieve(certificateId, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            certificateId: String,
            params: CaCertificateRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<AgentGatewayCaCertificateResponse>> =
            retrieve(params.toBuilder().certificateId(certificateId).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            params: CaCertificateRetrieveParams
        ): CompletableFuture<HttpResponseFor<AgentGatewayCaCertificateResponse>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: CaCertificateRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<AgentGatewayCaCertificateResponse>>

        /**
         * Returns a raw HTTP response for `get /agent_gateways/{instance_id}/ca_certificates`, but
         * is otherwise the same as [CaCertificateServiceAsync.list].
         */
        fun list(
            instanceId: String
        ): CompletableFuture<HttpResponseFor<CaCertificateListPageAsync>> =
            list(instanceId, CaCertificateListParams.none())

        /** @see list */
        fun list(
            instanceId: String,
            params: CaCertificateListParams = CaCertificateListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CaCertificateListPageAsync>> =
            list(params.toBuilder().instanceId(instanceId).build(), requestOptions)

        /** @see list */
        fun list(
            instanceId: String,
            params: CaCertificateListParams = CaCertificateListParams.none(),
        ): CompletableFuture<HttpResponseFor<CaCertificateListPageAsync>> =
            list(instanceId, params, RequestOptions.none())

        /** @see list */
        fun list(
            params: CaCertificateListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CaCertificateListPageAsync>>

        /** @see list */
        fun list(
            params: CaCertificateListParams
        ): CompletableFuture<HttpResponseFor<CaCertificateListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            instanceId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<CaCertificateListPageAsync>> =
            list(instanceId, CaCertificateListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete
         * /agent_gateways/{instance_id}/ca_certificates/{certificate_id}`, but is otherwise the
         * same as [CaCertificateServiceAsync.delete].
         */
        fun delete(
            certificateId: String,
            params: CaCertificateDeleteParams,
        ): CompletableFuture<HttpResponseFor<AgentGatewayCaCertificateResponse>> =
            delete(certificateId, params, RequestOptions.none())

        /** @see delete */
        fun delete(
            certificateId: String,
            params: CaCertificateDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<AgentGatewayCaCertificateResponse>> =
            delete(params.toBuilder().certificateId(certificateId).build(), requestOptions)

        /** @see delete */
        fun delete(
            params: CaCertificateDeleteParams
        ): CompletableFuture<HttpResponseFor<AgentGatewayCaCertificateResponse>> =
            delete(params, RequestOptions.none())

        /** @see delete */
        fun delete(
            params: CaCertificateDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<AgentGatewayCaCertificateResponse>>
    }
}
