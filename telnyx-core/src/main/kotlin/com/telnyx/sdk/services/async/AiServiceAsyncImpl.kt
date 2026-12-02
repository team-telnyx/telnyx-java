// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async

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
import com.telnyx.sdk.models.ai.AiRetrieveConversationHistoriesPageAsync
import com.telnyx.sdk.models.ai.AiRetrieveConversationHistoriesPageResponse
import com.telnyx.sdk.models.ai.AiRetrieveConversationHistoriesParams
import com.telnyx.sdk.models.ai.AiRetrieveSandboxAccessParams
import com.telnyx.sdk.models.ai.AiRetrieveSandboxAccessResponse
import com.telnyx.sdk.models.ai.AiRetrieveSandboxGpuTypesParams
import com.telnyx.sdk.models.ai.AiRetrieveSandboxGpuTypesResponse
import com.telnyx.sdk.models.ai.AiSummarizeParams
import com.telnyx.sdk.models.ai.AiSummarizeResponse
import com.telnyx.sdk.services.async.ai.AnthropicServiceAsync
import com.telnyx.sdk.services.async.ai.AnthropicServiceAsyncImpl
import com.telnyx.sdk.services.async.ai.AssistantServiceAsync
import com.telnyx.sdk.services.async.ai.AssistantServiceAsyncImpl
import com.telnyx.sdk.services.async.ai.AudioServiceAsync
import com.telnyx.sdk.services.async.ai.AudioServiceAsyncImpl
import com.telnyx.sdk.services.async.ai.AvatarServiceAsync
import com.telnyx.sdk.services.async.ai.AvatarServiceAsyncImpl
import com.telnyx.sdk.services.async.ai.ChatServiceAsync
import com.telnyx.sdk.services.async.ai.ChatServiceAsyncImpl
import com.telnyx.sdk.services.async.ai.ClusterServiceAsync
import com.telnyx.sdk.services.async.ai.ClusterServiceAsyncImpl
import com.telnyx.sdk.services.async.ai.CollectionServiceAsync
import com.telnyx.sdk.services.async.ai.CollectionServiceAsyncImpl
import com.telnyx.sdk.services.async.ai.ConversationServiceAsync
import com.telnyx.sdk.services.async.ai.ConversationServiceAsyncImpl
import com.telnyx.sdk.services.async.ai.EmbeddingServiceAsync
import com.telnyx.sdk.services.async.ai.EmbeddingServiceAsyncImpl
import com.telnyx.sdk.services.async.ai.IntegrationServiceAsync
import com.telnyx.sdk.services.async.ai.IntegrationServiceAsyncImpl
import com.telnyx.sdk.services.async.ai.KnowledgeServiceAsync
import com.telnyx.sdk.services.async.ai.KnowledgeServiceAsyncImpl
import com.telnyx.sdk.services.async.ai.McpServerServiceAsync
import com.telnyx.sdk.services.async.ai.McpServerServiceAsyncImpl
import com.telnyx.sdk.services.async.ai.MemoryServiceAsync
import com.telnyx.sdk.services.async.ai.MemoryServiceAsyncImpl
import com.telnyx.sdk.services.async.ai.MissionServiceAsync
import com.telnyx.sdk.services.async.ai.MissionServiceAsyncImpl
import com.telnyx.sdk.services.async.ai.OpenAIServiceAsync
import com.telnyx.sdk.services.async.ai.OpenAIServiceAsyncImpl
import com.telnyx.sdk.services.async.ai.SandboxServiceAsync
import com.telnyx.sdk.services.async.ai.SandboxServiceAsyncImpl
import com.telnyx.sdk.services.async.ai.TestServiceAsync
import com.telnyx.sdk.services.async.ai.TestServiceAsyncImpl
import com.telnyx.sdk.services.async.ai.ToolServiceAsync
import com.telnyx.sdk.services.async.ai.ToolServiceAsyncImpl
import com.telnyx.sdk.services.async.ai.TypesafeServiceAsync
import com.telnyx.sdk.services.async.ai.TypesafeServiceAsyncImpl
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

class AiServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    AiServiceAsync {

    private val withRawResponse: AiServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val assistants: AssistantServiceAsync by lazy {
        AssistantServiceAsyncImpl(clientOptions)
    }

    private val audio: AudioServiceAsync by lazy { AudioServiceAsyncImpl(clientOptions) }

    private val chat: ChatServiceAsync by lazy { ChatServiceAsyncImpl(clientOptions) }

    private val clusters: ClusterServiceAsync by lazy { ClusterServiceAsyncImpl(clientOptions) }

    private val collections: CollectionServiceAsync by lazy {
        CollectionServiceAsyncImpl(clientOptions)
    }

    private val conversations: ConversationServiceAsync by lazy {
        ConversationServiceAsyncImpl(clientOptions)
    }

    private val embeddings: EmbeddingServiceAsync by lazy {
        EmbeddingServiceAsyncImpl(clientOptions)
    }

    private val integrations: IntegrationServiceAsync by lazy {
        IntegrationServiceAsyncImpl(clientOptions)
    }

    private val mcpServers: McpServerServiceAsync by lazy {
        McpServerServiceAsyncImpl(clientOptions)
    }

    private val missions: MissionServiceAsync by lazy { MissionServiceAsyncImpl(clientOptions) }

    private val openai: OpenAIServiceAsync by lazy { OpenAIServiceAsyncImpl(clientOptions) }

    private val tools: ToolServiceAsync by lazy { ToolServiceAsyncImpl(clientOptions) }

    private val anthropic: AnthropicServiceAsync by lazy {
        AnthropicServiceAsyncImpl(clientOptions)
    }

    private val knowledge: KnowledgeServiceAsync by lazy {
        KnowledgeServiceAsyncImpl(clientOptions)
    }

    private val typesafe: TypesafeServiceAsync by lazy { TypesafeServiceAsyncImpl(clientOptions) }

    private val memory: MemoryServiceAsync by lazy { MemoryServiceAsyncImpl(clientOptions) }

    private val avatars: AvatarServiceAsync by lazy { AvatarServiceAsyncImpl(clientOptions) }

    private val tests: TestServiceAsync by lazy { TestServiceAsyncImpl(clientOptions) }

    private val sandboxes: SandboxServiceAsync by lazy { SandboxServiceAsyncImpl(clientOptions) }

    override fun withRawResponse(): AiServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): AiServiceAsync =
        AiServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    /** Configure AI assistant specifications */
    override fun assistants(): AssistantServiceAsync = assistants

    override fun audio(): AudioServiceAsync = audio

    override fun chat(): ChatServiceAsync = chat

    /** Identify common themes and patterns in your embedded documents */
    override fun clusters(): ClusterServiceAsync = clusters

    /**
     * Create and manage logical collections of your Telnyx data, tune retrieval settings, manage
     * sources, and run collection-scoped semantic search.
     */
    override fun collections(): CollectionServiceAsync = collections

    /** Manage historical AI assistant conversations */
    override fun conversations(): ConversationServiceAsync = conversations

    /** Embed documents and perform text searches */
    override fun embeddings(): EmbeddingServiceAsync = embeddings

    override fun integrations(): IntegrationServiceAsync = integrations

    override fun mcpServers(): McpServerServiceAsync = mcpServers

    override fun missions(): MissionServiceAsync = missions

    override fun openai(): OpenAIServiceAsync = openai

    /** Configure AI assistant specifications */
    override fun tools(): ToolServiceAsync = tools

    override fun anthropic(): AnthropicServiceAsync = anthropic

    override fun knowledge(): KnowledgeServiceAsync = knowledge

    override fun typesafe(): TypesafeServiceAsync = typesafe

    override fun memory(): MemoryServiceAsync = memory

    /** Create and manage real-time AI avatars */
    override fun avatars(): AvatarServiceAsync = avatars

    override fun tests(): TestServiceAsync = tests

    override fun sandboxes(): SandboxServiceAsync = sandboxes

    override fun retrieveConversationHistories(
        params: AiRetrieveConversationHistoriesParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<AiRetrieveConversationHistoriesPageAsync> =
        // get /ai/conversation_histories
        withRawResponse().retrieveConversationHistories(params, requestOptions).mapCancellable {
            it.parse()
        }

    override fun retrieveSandboxAccess(
        params: AiRetrieveSandboxAccessParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<AiRetrieveSandboxAccessResponse> =
        // get /ai/sandbox-access
        withRawResponse().retrieveSandboxAccess(params, requestOptions).mapCancellable {
            it.parse()
        }

    override fun retrieveSandboxGpuTypes(
        params: AiRetrieveSandboxGpuTypesParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<AiRetrieveSandboxGpuTypesResponse> =
        // get /ai/sandbox-gpu-types
        withRawResponse().retrieveSandboxGpuTypes(params, requestOptions).mapCancellable {
            it.parse()
        }

    override fun summarize(
        params: AiSummarizeParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<AiSummarizeResponse> =
        // post /ai/summarize
        withRawResponse().summarize(params, requestOptions).mapCancellable { it.parse() }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        AiServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val assistants: AssistantServiceAsync.WithRawResponse by lazy {
            AssistantServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val audio: AudioServiceAsync.WithRawResponse by lazy {
            AudioServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val chat: ChatServiceAsync.WithRawResponse by lazy {
            ChatServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val clusters: ClusterServiceAsync.WithRawResponse by lazy {
            ClusterServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val collections: CollectionServiceAsync.WithRawResponse by lazy {
            CollectionServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val conversations: ConversationServiceAsync.WithRawResponse by lazy {
            ConversationServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val embeddings: EmbeddingServiceAsync.WithRawResponse by lazy {
            EmbeddingServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val integrations: IntegrationServiceAsync.WithRawResponse by lazy {
            IntegrationServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val mcpServers: McpServerServiceAsync.WithRawResponse by lazy {
            McpServerServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val missions: MissionServiceAsync.WithRawResponse by lazy {
            MissionServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val openai: OpenAIServiceAsync.WithRawResponse by lazy {
            OpenAIServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val tools: ToolServiceAsync.WithRawResponse by lazy {
            ToolServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val anthropic: AnthropicServiceAsync.WithRawResponse by lazy {
            AnthropicServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val knowledge: KnowledgeServiceAsync.WithRawResponse by lazy {
            KnowledgeServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val typesafe: TypesafeServiceAsync.WithRawResponse by lazy {
            TypesafeServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val memory: MemoryServiceAsync.WithRawResponse by lazy {
            MemoryServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val avatars: AvatarServiceAsync.WithRawResponse by lazy {
            AvatarServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val tests: TestServiceAsync.WithRawResponse by lazy {
            TestServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val sandboxes: SandboxServiceAsync.WithRawResponse by lazy {
            SandboxServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): AiServiceAsync.WithRawResponse =
            AiServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        /** Configure AI assistant specifications */
        override fun assistants(): AssistantServiceAsync.WithRawResponse = assistants

        override fun audio(): AudioServiceAsync.WithRawResponse = audio

        override fun chat(): ChatServiceAsync.WithRawResponse = chat

        /** Identify common themes and patterns in your embedded documents */
        override fun clusters(): ClusterServiceAsync.WithRawResponse = clusters

        /**
         * Create and manage logical collections of your Telnyx data, tune retrieval settings,
         * manage sources, and run collection-scoped semantic search.
         */
        override fun collections(): CollectionServiceAsync.WithRawResponse = collections

        /** Manage historical AI assistant conversations */
        override fun conversations(): ConversationServiceAsync.WithRawResponse = conversations

        /** Embed documents and perform text searches */
        override fun embeddings(): EmbeddingServiceAsync.WithRawResponse = embeddings

        override fun integrations(): IntegrationServiceAsync.WithRawResponse = integrations

        override fun mcpServers(): McpServerServiceAsync.WithRawResponse = mcpServers

        override fun missions(): MissionServiceAsync.WithRawResponse = missions

        override fun openai(): OpenAIServiceAsync.WithRawResponse = openai

        /** Configure AI assistant specifications */
        override fun tools(): ToolServiceAsync.WithRawResponse = tools

        override fun anthropic(): AnthropicServiceAsync.WithRawResponse = anthropic

        override fun knowledge(): KnowledgeServiceAsync.WithRawResponse = knowledge

        override fun typesafe(): TypesafeServiceAsync.WithRawResponse = typesafe

        override fun memory(): MemoryServiceAsync.WithRawResponse = memory

        /** Create and manage real-time AI avatars */
        override fun avatars(): AvatarServiceAsync.WithRawResponse = avatars

        override fun tests(): TestServiceAsync.WithRawResponse = tests

        override fun sandboxes(): SandboxServiceAsync.WithRawResponse = sandboxes

        private val retrieveConversationHistoriesHandler:
            Handler<AiRetrieveConversationHistoriesPageResponse> =
            jsonHandler<AiRetrieveConversationHistoriesPageResponse>(clientOptions.jsonMapper)

        override fun retrieveConversationHistories(
            params: AiRetrieveConversationHistoriesParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<AiRetrieveConversationHistoriesPageAsync>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("ai", "conversation_histories")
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
                            .use { retrieveConversationHistoriesHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                            .let {
                                AiRetrieveConversationHistoriesPageAsync.builder()
                                    .service(AiServiceAsyncImpl(clientOptions))
                                    .streamHandlerExecutor(clientOptions.streamHandlerExecutor)
                                    .params(params)
                                    .response(it)
                                    .build()
                            }
                    }
                }
        }

        private val retrieveSandboxAccessHandler: Handler<AiRetrieveSandboxAccessResponse> =
            jsonHandler<AiRetrieveSandboxAccessResponse>(clientOptions.jsonMapper)

        override fun retrieveSandboxAccess(
            params: AiRetrieveSandboxAccessParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<AiRetrieveSandboxAccessResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("ai", "sandbox-access")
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
                            .use { retrieveSandboxAccessHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val retrieveSandboxGpuTypesHandler: Handler<AiRetrieveSandboxGpuTypesResponse> =
            jsonHandler<AiRetrieveSandboxGpuTypesResponse>(clientOptions.jsonMapper)

        override fun retrieveSandboxGpuTypes(
            params: AiRetrieveSandboxGpuTypesParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<AiRetrieveSandboxGpuTypesResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("ai", "sandbox-gpu-types")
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
                            .use { retrieveSandboxGpuTypesHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val summarizeHandler: Handler<AiSummarizeResponse> =
            jsonHandler<AiSummarizeResponse>(clientOptions.jsonMapper)

        override fun summarize(
            params: AiSummarizeParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<AiSummarizeResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("ai", "summarize")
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
                            .use { summarizeHandler.handle(it) }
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
