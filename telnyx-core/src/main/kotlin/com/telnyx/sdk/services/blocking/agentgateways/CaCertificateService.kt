// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.agentgateways

import com.google.errorprone.annotations.MustBeClosed
import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.agentgateways.cacertificates.AgentGatewayCaCertificateResponse
import com.telnyx.sdk.models.agentgateways.cacertificates.CaCertificateCreateParams
import com.telnyx.sdk.models.agentgateways.cacertificates.CaCertificateDeleteParams
import com.telnyx.sdk.models.agentgateways.cacertificates.CaCertificateListPage
import com.telnyx.sdk.models.agentgateways.cacertificates.CaCertificateListParams
import com.telnyx.sdk.models.agentgateways.cacertificates.CaCertificateRetrieveParams
import java.util.function.Consumer

/** Custom CA certificates an instance trusts for outbound HTTPS calls. */
interface CaCertificateService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): CaCertificateService

    /**
     * Adds a PEM-encoded CA certificate to the instance's trust store. One CA list applies to the
     * whole instance (up to 10 certificates) and is trusted for every outbound HTTPS call the
     * gateway makes. Adding a certificate restarts the gateway once and takes effect within about
     * two minutes. Instances on a chart before `0.3.21` need an upgrade first.
     */
    fun create(
        instanceId: String,
        params: CaCertificateCreateParams,
    ): AgentGatewayCaCertificateResponse = create(instanceId, params, RequestOptions.none())

    /** @see create */
    fun create(
        instanceId: String,
        params: CaCertificateCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): AgentGatewayCaCertificateResponse =
        create(params.toBuilder().instanceId(instanceId).build(), requestOptions)

    /** @see create */
    fun create(params: CaCertificateCreateParams): AgentGatewayCaCertificateResponse =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: CaCertificateCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): AgentGatewayCaCertificateResponse

    /** Returns one CA certificate trusted by the instance. */
    fun retrieve(
        certificateId: String,
        params: CaCertificateRetrieveParams,
    ): AgentGatewayCaCertificateResponse = retrieve(certificateId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        certificateId: String,
        params: CaCertificateRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): AgentGatewayCaCertificateResponse =
        retrieve(params.toBuilder().certificateId(certificateId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(params: CaCertificateRetrieveParams): AgentGatewayCaCertificateResponse =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: CaCertificateRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): AgentGatewayCaCertificateResponse

    /**
     * Lists the custom CA certificates the instance trusts for outbound HTTPS calls, oldest first,
     * one page at a time.
     */
    fun list(instanceId: String): CaCertificateListPage =
        list(instanceId, CaCertificateListParams.none())

    /** @see list */
    fun list(
        instanceId: String,
        params: CaCertificateListParams = CaCertificateListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CaCertificateListPage =
        list(params.toBuilder().instanceId(instanceId).build(), requestOptions)

    /** @see list */
    fun list(
        instanceId: String,
        params: CaCertificateListParams = CaCertificateListParams.none(),
    ): CaCertificateListPage = list(instanceId, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: CaCertificateListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CaCertificateListPage

    /** @see list */
    fun list(params: CaCertificateListParams): CaCertificateListPage =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(instanceId: String, requestOptions: RequestOptions): CaCertificateListPage =
        list(instanceId, CaCertificateListParams.none(), requestOptions)

    /**
     * Removes a CA certificate from the instance and returns it as it was. The gateway restarts
     * once and stops trusting it within about two minutes.
     */
    fun delete(
        certificateId: String,
        params: CaCertificateDeleteParams,
    ): AgentGatewayCaCertificateResponse = delete(certificateId, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        certificateId: String,
        params: CaCertificateDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): AgentGatewayCaCertificateResponse =
        delete(params.toBuilder().certificateId(certificateId).build(), requestOptions)

    /** @see delete */
    fun delete(params: CaCertificateDeleteParams): AgentGatewayCaCertificateResponse =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: CaCertificateDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): AgentGatewayCaCertificateResponse

    /**
     * A view of [CaCertificateService] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): CaCertificateService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /agent_gateways/{instance_id}/ca_certificates`, but
         * is otherwise the same as [CaCertificateService.create].
         */
        @MustBeClosed
        fun create(
            instanceId: String,
            params: CaCertificateCreateParams,
        ): HttpResponseFor<AgentGatewayCaCertificateResponse> =
            create(instanceId, params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            instanceId: String,
            params: CaCertificateCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<AgentGatewayCaCertificateResponse> =
            create(params.toBuilder().instanceId(instanceId).build(), requestOptions)

        /** @see create */
        @MustBeClosed
        fun create(
            params: CaCertificateCreateParams
        ): HttpResponseFor<AgentGatewayCaCertificateResponse> =
            create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: CaCertificateCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<AgentGatewayCaCertificateResponse>

        /**
         * Returns a raw HTTP response for `get
         * /agent_gateways/{instance_id}/ca_certificates/{certificate_id}`, but is otherwise the
         * same as [CaCertificateService.retrieve].
         */
        @MustBeClosed
        fun retrieve(
            certificateId: String,
            params: CaCertificateRetrieveParams,
        ): HttpResponseFor<AgentGatewayCaCertificateResponse> =
            retrieve(certificateId, params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            certificateId: String,
            params: CaCertificateRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<AgentGatewayCaCertificateResponse> =
            retrieve(params.toBuilder().certificateId(certificateId).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: CaCertificateRetrieveParams
        ): HttpResponseFor<AgentGatewayCaCertificateResponse> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: CaCertificateRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<AgentGatewayCaCertificateResponse>

        /**
         * Returns a raw HTTP response for `get /agent_gateways/{instance_id}/ca_certificates`, but
         * is otherwise the same as [CaCertificateService.list].
         */
        @MustBeClosed
        fun list(instanceId: String): HttpResponseFor<CaCertificateListPage> =
            list(instanceId, CaCertificateListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            instanceId: String,
            params: CaCertificateListParams = CaCertificateListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<CaCertificateListPage> =
            list(params.toBuilder().instanceId(instanceId).build(), requestOptions)

        /** @see list */
        @MustBeClosed
        fun list(
            instanceId: String,
            params: CaCertificateListParams = CaCertificateListParams.none(),
        ): HttpResponseFor<CaCertificateListPage> = list(instanceId, params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: CaCertificateListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<CaCertificateListPage>

        /** @see list */
        @MustBeClosed
        fun list(params: CaCertificateListParams): HttpResponseFor<CaCertificateListPage> =
            list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            instanceId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<CaCertificateListPage> =
            list(instanceId, CaCertificateListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete
         * /agent_gateways/{instance_id}/ca_certificates/{certificate_id}`, but is otherwise the
         * same as [CaCertificateService.delete].
         */
        @MustBeClosed
        fun delete(
            certificateId: String,
            params: CaCertificateDeleteParams,
        ): HttpResponseFor<AgentGatewayCaCertificateResponse> =
            delete(certificateId, params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            certificateId: String,
            params: CaCertificateDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<AgentGatewayCaCertificateResponse> =
            delete(params.toBuilder().certificateId(certificateId).build(), requestOptions)

        /** @see delete */
        @MustBeClosed
        fun delete(
            params: CaCertificateDeleteParams
        ): HttpResponseFor<AgentGatewayCaCertificateResponse> =
            delete(params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            params: CaCertificateDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<AgentGatewayCaCertificateResponse>
    }
}
