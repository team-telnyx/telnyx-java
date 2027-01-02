// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.agentrepos

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.composeCancellableAsync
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
import com.telnyx.sdk.core.mapCancellable
import com.telnyx.sdk.core.ownResponse
import com.telnyx.sdk.core.prepareAsync
import com.telnyx.sdk.models.agentrepos.maintenance.MaintenanceSweepParams
import com.telnyx.sdk.models.agentrepos.maintenance.MaintenanceSweepResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** Where the organization's data lives, usage counts and maintenance. */
class MaintenanceServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    MaintenanceServiceAsync {

    private val withRawResponse: MaintenanceServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): MaintenanceServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): MaintenanceServiceAsync =
        MaintenanceServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun sweep(
        params: MaintenanceSweepParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<MaintenanceSweepResponse> =
        // post /agent_repos/maintenance/sweep
        withRawResponse().sweep(params, requestOptions).mapCancellable { it.parse() }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        MaintenanceServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): MaintenanceServiceAsync.WithRawResponse =
            MaintenanceServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val sweepHandler: Handler<MaintenanceSweepResponse> =
            jsonHandler<MaintenanceSweepResponse>(clientOptions.jsonMapper)

        override fun sweep(
            params: MaintenanceSweepParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<MaintenanceSweepResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("agent_repos", "maintenance", "sweep")
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .composeCancellableAsync {
                    clientOptions.httpClient.executeAsync(it, requestOptions).ownResponse()
                }
                .mapCancellable { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { sweepHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }
    }
}
