// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.agentgateways

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.core.handlers.errorBodyHandler
import com.telnyx.sdk.core.handlers.errorHandler
import com.telnyx.sdk.core.handlers.jsonHandler
import com.telnyx.sdk.core.http.HttpMethod
import com.telnyx.sdk.core.http.HttpRequest
import com.telnyx.sdk.core.http.HttpResponse
import com.telnyx.sdk.core.http.HttpResponse.Handler
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.core.http.json
import com.telnyx.sdk.core.http.parseable
import com.telnyx.sdk.core.prepare
import com.telnyx.sdk.models.agentgateways.cacertificates.AgentGatewayCaCertificateResponse
import com.telnyx.sdk.models.agentgateways.cacertificates.CaCertificateCreateParams
import com.telnyx.sdk.models.agentgateways.cacertificates.CaCertificateDeleteParams
import com.telnyx.sdk.models.agentgateways.cacertificates.CaCertificateListPage
import com.telnyx.sdk.models.agentgateways.cacertificates.CaCertificateListPageResponse
import com.telnyx.sdk.models.agentgateways.cacertificates.CaCertificateListParams
import com.telnyx.sdk.models.agentgateways.cacertificates.CaCertificateRetrieveParams
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

/** Custom CA certificates an instance trusts for outbound HTTPS calls. */
class CaCertificateServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    CaCertificateService {

    private val withRawResponse: CaCertificateService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): CaCertificateService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): CaCertificateService =
        CaCertificateServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun create(
        params: CaCertificateCreateParams,
        requestOptions: RequestOptions,
    ): AgentGatewayCaCertificateResponse =
        // post /agent_gateways/{instance_id}/ca_certificates
        withRawResponse().create(params, requestOptions).parse()

    override fun retrieve(
        params: CaCertificateRetrieveParams,
        requestOptions: RequestOptions,
    ): AgentGatewayCaCertificateResponse =
        // get /agent_gateways/{instance_id}/ca_certificates/{certificate_id}
        withRawResponse().retrieve(params, requestOptions).parse()

    override fun list(
        params: CaCertificateListParams,
        requestOptions: RequestOptions,
    ): CaCertificateListPage =
        // get /agent_gateways/{instance_id}/ca_certificates
        withRawResponse().list(params, requestOptions).parse()

    override fun delete(
        params: CaCertificateDeleteParams,
        requestOptions: RequestOptions,
    ): AgentGatewayCaCertificateResponse =
        // delete /agent_gateways/{instance_id}/ca_certificates/{certificate_id}
        withRawResponse().delete(params, requestOptions).parse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        CaCertificateService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): CaCertificateService.WithRawResponse =
            CaCertificateServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val createHandler: Handler<AgentGatewayCaCertificateResponse> =
            jsonHandler<AgentGatewayCaCertificateResponse>(clientOptions.jsonMapper)

        override fun create(
            params: CaCertificateCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<AgentGatewayCaCertificateResponse> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("instanceId", params.instanceId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("agent_gateways", params._pathParam(0), "ca_certificates")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { createHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val retrieveHandler: Handler<AgentGatewayCaCertificateResponse> =
            jsonHandler<AgentGatewayCaCertificateResponse>(clientOptions.jsonMapper)

        override fun retrieve(
            params: CaCertificateRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<AgentGatewayCaCertificateResponse> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("certificateId", params.certificateId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "agent_gateways",
                        params._pathParam(0),
                        "ca_certificates",
                        params._pathParam(1),
                    )
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { retrieveHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val listHandler: Handler<CaCertificateListPageResponse> =
            jsonHandler<CaCertificateListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: CaCertificateListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<CaCertificateListPage> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("instanceId", params.instanceId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("agent_gateways", params._pathParam(0), "ca_certificates")
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { listHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
                    .let {
                        CaCertificateListPage.builder()
                            .service(CaCertificateServiceImpl(clientOptions))
                            .params(params)
                            .response(it)
                            .build()
                    }
            }
        }

        private val deleteHandler: Handler<AgentGatewayCaCertificateResponse> =
            jsonHandler<AgentGatewayCaCertificateResponse>(clientOptions.jsonMapper)

        override fun delete(
            params: CaCertificateDeleteParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<AgentGatewayCaCertificateResponse> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("certificateId", params.certificateId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "agent_gateways",
                        params._pathParam(0),
                        "ca_certificates",
                        params._pathParam(1),
                    )
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { deleteHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }
    }
}
