// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.ai

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.core.composeCancellableAsync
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
import com.telnyx.sdk.core.mapCancellable
import com.telnyx.sdk.core.ownResponse
import com.telnyx.sdk.core.prepareAsync
import com.telnyx.sdk.models.ai.conversations.Conversation
import com.telnyx.sdk.models.ai.conversations.ConversationAddMessageParams
import com.telnyx.sdk.models.ai.conversations.ConversationCreateParams
import com.telnyx.sdk.models.ai.conversations.ConversationDeleteDeleteParams
import com.telnyx.sdk.models.ai.conversations.ConversationDeleteParams
import com.telnyx.sdk.models.ai.conversations.ConversationListParams
import com.telnyx.sdk.models.ai.conversations.ConversationListResponse
import com.telnyx.sdk.models.ai.conversations.ConversationRetrieveConversationsInsightsParams
import com.telnyx.sdk.models.ai.conversations.ConversationRetrieveConversationsInsightsResponse
import com.telnyx.sdk.models.ai.conversations.ConversationRetrieveParams
import com.telnyx.sdk.models.ai.conversations.ConversationRetrieveResponse
import com.telnyx.sdk.models.ai.conversations.ConversationUpdateParams
import com.telnyx.sdk.models.ai.conversations.ConversationUpdateResponse
import com.telnyx.sdk.services.async.ai.conversations.ConversationInsightServiceAsync
import com.telnyx.sdk.services.async.ai.conversations.ConversationInsightServiceAsyncImpl
import com.telnyx.sdk.services.async.ai.conversations.InsightGroupServiceAsync
import com.telnyx.sdk.services.async.ai.conversations.InsightGroupServiceAsyncImpl
import com.telnyx.sdk.services.async.ai.conversations.InsightServiceAsync
import com.telnyx.sdk.services.async.ai.conversations.InsightServiceAsyncImpl
import com.telnyx.sdk.services.async.ai.conversations.MessageServiceAsync
import com.telnyx.sdk.services.async.ai.conversations.MessageServiceAsyncImpl
import com.telnyx.sdk.services.async.ai.conversations.QualityServiceAsync
import com.telnyx.sdk.services.async.ai.conversations.QualityServiceAsyncImpl
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

/** Manage historical AI assistant conversations */
class ConversationServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    ConversationServiceAsync {

    private val withRawResponse: ConversationServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val insightGroups: InsightGroupServiceAsync by lazy {
        InsightGroupServiceAsyncImpl(clientOptions)
    }

    private val insights: InsightServiceAsync by lazy { InsightServiceAsyncImpl(clientOptions) }

    private val messages: MessageServiceAsync by lazy { MessageServiceAsyncImpl(clientOptions) }

    private val conversationInsights: ConversationInsightServiceAsync by lazy {
        ConversationInsightServiceAsyncImpl(clientOptions)
    }

    private val quality: QualityServiceAsync by lazy { QualityServiceAsyncImpl(clientOptions) }

    override fun withRawResponse(): ConversationServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): ConversationServiceAsync =
        ConversationServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    /** Manage historical AI assistant conversations */
    override fun insightGroups(): InsightGroupServiceAsync = insightGroups

    /** Manage historical AI assistant conversations */
    override fun insights(): InsightServiceAsync = insights

    /** Manage historical AI assistant conversations */
    override fun messages(): MessageServiceAsync = messages

    /** Manage historical AI assistant conversations */
    override fun conversationInsights(): ConversationInsightServiceAsync = conversationInsights

    /** Manage historical AI assistant conversations */
    override fun quality(): QualityServiceAsync = quality

    override fun create(
        params: ConversationCreateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<Conversation> =
        // post /ai/conversations
        withRawResponse().create(params, requestOptions).mapCancellable { it.parse() }

    override fun retrieve(
        params: ConversationRetrieveParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<ConversationRetrieveResponse> =
        // get /ai/conversations/{conversation_id}
        withRawResponse().retrieve(params, requestOptions).mapCancellable { it.parse() }

    override fun update(
        params: ConversationUpdateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<ConversationUpdateResponse> =
        // put /ai/conversations/{conversation_id}
        withRawResponse().update(params, requestOptions).mapCancellable { it.parse() }

    override fun list(
        params: ConversationListParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<ConversationListResponse> =
        // get /ai/conversations
        withRawResponse().list(params, requestOptions).mapCancellable { it.parse() }

    override fun delete(
        params: ConversationDeleteParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<Void?> =
        // delete /ai/conversations/{conversation_id}
        withRawResponse().delete(params, requestOptions).mapCancellable { null }

    override fun addMessage(
        params: ConversationAddMessageParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<Void?> =
        // post /ai/conversations/{conversation_id}/message
        withRawResponse().addMessage(params, requestOptions).mapCancellable { null }

    override fun deleteDelete(
        params: ConversationDeleteDeleteParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<Void?> =
        // delete /ai/conversations/{conversation_id}/conversations-insights/{insight_id}
        withRawResponse().deleteDelete(params, requestOptions).mapCancellable { null }

    override fun retrieveConversationsInsights(
        params: ConversationRetrieveConversationsInsightsParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<ConversationRetrieveConversationsInsightsResponse> =
        // get /ai/conversations/{conversation_id}/conversations-insights
        withRawResponse().retrieveConversationsInsights(params, requestOptions).mapCancellable {
            it.parse()
        }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        ConversationServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val insightGroups: InsightGroupServiceAsync.WithRawResponse by lazy {
            InsightGroupServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val insights: InsightServiceAsync.WithRawResponse by lazy {
            InsightServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val messages: MessageServiceAsync.WithRawResponse by lazy {
            MessageServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val conversationInsights: ConversationInsightServiceAsync.WithRawResponse by lazy {
            ConversationInsightServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val quality: QualityServiceAsync.WithRawResponse by lazy {
            QualityServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ConversationServiceAsync.WithRawResponse =
            ConversationServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        /** Manage historical AI assistant conversations */
        override fun insightGroups(): InsightGroupServiceAsync.WithRawResponse = insightGroups

        /** Manage historical AI assistant conversations */
        override fun insights(): InsightServiceAsync.WithRawResponse = insights

        /** Manage historical AI assistant conversations */
        override fun messages(): MessageServiceAsync.WithRawResponse = messages

        /** Manage historical AI assistant conversations */
        override fun conversationInsights(): ConversationInsightServiceAsync.WithRawResponse =
            conversationInsights

        /** Manage historical AI assistant conversations */
        override fun quality(): QualityServiceAsync.WithRawResponse = quality

        private val createHandler: Handler<Conversation> =
            jsonHandler<Conversation>(clientOptions.jsonMapper)

        override fun create(
            params: ConversationCreateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<Conversation>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("ai", "conversations")
                    .body(json(clientOptions.jsonMapper, params._body()))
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
                            .use { createHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val retrieveHandler: Handler<ConversationRetrieveResponse> =
            jsonHandler<ConversationRetrieveResponse>(clientOptions.jsonMapper)

        override fun retrieve(
            params: ConversationRetrieveParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ConversationRetrieveResponse>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("conversationId", params.conversationId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("ai", "conversations", params._pathParam(0))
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
                            .use { retrieveHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val updateHandler: Handler<ConversationUpdateResponse> =
            jsonHandler<ConversationUpdateResponse>(clientOptions.jsonMapper)

        override fun update(
            params: ConversationUpdateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ConversationUpdateResponse>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("conversationId", params.conversationId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.PUT)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("ai", "conversations", params._pathParam(0))
                    .body(json(clientOptions.jsonMapper, params._body()))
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
                            .use { updateHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val listHandler: Handler<ConversationListResponse> =
            jsonHandler<ConversationListResponse>(clientOptions.jsonMapper)

        override fun list(
            params: ConversationListParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ConversationListResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("ai", "conversations")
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
                            .use { listHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val deleteHandler: Handler<Void?> = emptyHandler()

        override fun delete(
            params: ConversationDeleteParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponse> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("conversationId", params.conversationId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("ai", "conversations", params._pathParam(0))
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
                        response.use { deleteHandler.handle(it) }
                    }
                }
        }

        private val addMessageHandler: Handler<Void?> = emptyHandler()

        override fun addMessage(
            params: ConversationAddMessageParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponse> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("conversationId", params.conversationId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("ai", "conversations", params._pathParam(0), "message")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .composeCancellableAsync {
                    clientOptions.httpClient.executeAsync(it, requestOptions).ownResponse()
                }
                .mapCancellable { response ->
                    errorHandler.handle(response).parseable {
                        response.use { addMessageHandler.handle(it) }
                    }
                }
        }

        private val deleteDeleteHandler: Handler<Void?> = emptyHandler()

        override fun deleteDelete(
            params: ConversationDeleteDeleteParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponse> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("insightId", params.insightId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "ai",
                        "conversations",
                        params._pathParam(0),
                        "conversations-insights",
                        params._pathParam(1),
                    )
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
                        response.use { deleteDeleteHandler.handle(it) }
                    }
                }
        }

        private val retrieveConversationsInsightsHandler:
            Handler<ConversationRetrieveConversationsInsightsResponse> =
            jsonHandler<ConversationRetrieveConversationsInsightsResponse>(clientOptions.jsonMapper)

        override fun retrieveConversationsInsights(
            params: ConversationRetrieveConversationsInsightsParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ConversationRetrieveConversationsInsightsResponse>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("conversationId", params.conversationId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "ai",
                        "conversations",
                        params._pathParam(0),
                        "conversations-insights",
                    )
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
                            .use { retrieveConversationsInsightsHandler.handle(it) }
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
