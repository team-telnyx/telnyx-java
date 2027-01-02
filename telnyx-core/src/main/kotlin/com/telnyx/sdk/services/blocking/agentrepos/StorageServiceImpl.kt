// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.agentrepos

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.handlers.emptyHandler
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
import com.telnyx.sdk.models.agentrepos.storage.StorageCreateParams
import com.telnyx.sdk.models.agentrepos.storage.StorageCreateResponse
import com.telnyx.sdk.models.agentrepos.storage.StorageDeleteAllParams
import com.telnyx.sdk.models.agentrepos.storage.StorageListParams
import com.telnyx.sdk.models.agentrepos.storage.StorageListResponse
import java.util.function.Consumer

/** Where the organization's data lives, usage counts and maintenance. */
class StorageServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    StorageService {

    private val withRawResponse: StorageService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): StorageService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): StorageService =
        StorageServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun create(
        params: StorageCreateParams,
        requestOptions: RequestOptions,
    ): StorageCreateResponse =
        // put /agent_repos/storage
        withRawResponse().create(params, requestOptions).parse()

    override fun list(
        params: StorageListParams,
        requestOptions: RequestOptions,
    ): StorageListResponse =
        // get /agent_repos/storage
        withRawResponse().list(params, requestOptions).parse()

    override fun deleteAll(params: StorageDeleteAllParams, requestOptions: RequestOptions) {
        // delete /agent_repos/storage
        withRawResponse().deleteAll(params, requestOptions)
    }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        StorageService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): StorageService.WithRawResponse =
            StorageServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val createHandler: Handler<StorageCreateResponse> =
            jsonHandler<StorageCreateResponse>(clientOptions.jsonMapper)

        override fun create(
            params: StorageCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<StorageCreateResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.PUT)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("agent_repos", "storage")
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

        private val listHandler: Handler<StorageListResponse> =
            jsonHandler<StorageListResponse>(clientOptions.jsonMapper)

        override fun list(
            params: StorageListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<StorageListResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("agent_repos", "storage")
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
            }
        }

        private val deleteAllHandler: Handler<Void?> = emptyHandler()

        override fun deleteAll(
            params: StorageDeleteAllParams,
            requestOptions: RequestOptions,
        ): HttpResponse {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("agent_repos", "storage")
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response.use { deleteAllHandler.handle(it) }
            }
        }
    }
}
