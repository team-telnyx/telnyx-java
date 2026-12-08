// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.ai.conversations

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
import com.telnyx.sdk.core.http.parseable
import com.telnyx.sdk.core.prepare
import com.telnyx.sdk.models.ai.conversations.quality.QualityGetParams
import com.telnyx.sdk.models.ai.conversations.quality.QualityGetResponse
import com.telnyx.sdk.models.ai.conversations.quality.QualityListPage
import com.telnyx.sdk.models.ai.conversations.quality.QualityListPageResponse
import com.telnyx.sdk.models.ai.conversations.quality.QualityListParams
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

/** Manage historical AI assistant conversations */
class QualityServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    QualityService {

    private val withRawResponse: QualityService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): QualityService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): QualityService =
        QualityServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun list(params: QualityListParams, requestOptions: RequestOptions): QualityListPage =
        // get /ai/conversations/quality
        withRawResponse().list(params, requestOptions).parse()

    override fun get(params: QualityGetParams, requestOptions: RequestOptions): QualityGetResponse =
        // get /ai/conversations/{conversation_id}/quality
        withRawResponse().get(params, requestOptions).parse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        QualityService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): QualityService.WithRawResponse =
            QualityServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val listHandler: Handler<QualityListPageResponse> =
            jsonHandler<QualityListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: QualityListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<QualityListPage> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("ai", "conversations", "quality")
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
                        QualityListPage.builder()
                            .service(QualityServiceImpl(clientOptions))
                            .params(params)
                            .response(it)
                            .build()
                    }
            }
        }

        private val getHandler: Handler<QualityGetResponse> =
            jsonHandler<QualityGetResponse>(clientOptions.jsonMapper)

        override fun get(
            params: QualityGetParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<QualityGetResponse> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("conversationId", params.conversationId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("ai", "conversations", params._pathParam(0), "quality")
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { getHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }
    }
}
