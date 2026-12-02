// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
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
import com.telnyx.sdk.models.ai.AiRetrieveConversationHistoriesPage
import com.telnyx.sdk.models.ai.AiRetrieveConversationHistoriesPageResponse
import com.telnyx.sdk.models.ai.AiRetrieveConversationHistoriesParams
import com.telnyx.sdk.models.ai.AiRetrieveSandboxAccessParams
import com.telnyx.sdk.models.ai.AiRetrieveSandboxAccessResponse
import com.telnyx.sdk.models.ai.AiRetrieveSandboxGpuTypesParams
import com.telnyx.sdk.models.ai.AiRetrieveSandboxGpuTypesResponse
import com.telnyx.sdk.models.ai.AiSummarizeParams
import com.telnyx.sdk.models.ai.AiSummarizeResponse
import com.telnyx.sdk.services.blocking.ai.AnthropicService
import com.telnyx.sdk.services.blocking.ai.AnthropicServiceImpl
import com.telnyx.sdk.services.blocking.ai.AssistantService
import com.telnyx.sdk.services.blocking.ai.AssistantServiceImpl
import com.telnyx.sdk.services.blocking.ai.AudioService
import com.telnyx.sdk.services.blocking.ai.AudioServiceImpl
import com.telnyx.sdk.services.blocking.ai.AvatarService
import com.telnyx.sdk.services.blocking.ai.AvatarServiceImpl
import com.telnyx.sdk.services.blocking.ai.ChatService
import com.telnyx.sdk.services.blocking.ai.ChatServiceImpl
import com.telnyx.sdk.services.blocking.ai.ClusterService
import com.telnyx.sdk.services.blocking.ai.ClusterServiceImpl
import com.telnyx.sdk.services.blocking.ai.CollectionService
import com.telnyx.sdk.services.blocking.ai.CollectionServiceImpl
import com.telnyx.sdk.services.blocking.ai.ConversationService
import com.telnyx.sdk.services.blocking.ai.ConversationServiceImpl
import com.telnyx.sdk.services.blocking.ai.EmbeddingService
import com.telnyx.sdk.services.blocking.ai.EmbeddingServiceImpl
import com.telnyx.sdk.services.blocking.ai.IntegrationService
import com.telnyx.sdk.services.blocking.ai.IntegrationServiceImpl
import com.telnyx.sdk.services.blocking.ai.KnowledgeService
import com.telnyx.sdk.services.blocking.ai.KnowledgeServiceImpl
import com.telnyx.sdk.services.blocking.ai.McpServerService
import com.telnyx.sdk.services.blocking.ai.McpServerServiceImpl
import com.telnyx.sdk.services.blocking.ai.MemoryService
import com.telnyx.sdk.services.blocking.ai.MemoryServiceImpl
import com.telnyx.sdk.services.blocking.ai.MissionService
import com.telnyx.sdk.services.blocking.ai.MissionServiceImpl
import com.telnyx.sdk.services.blocking.ai.OpenAIService
import com.telnyx.sdk.services.blocking.ai.OpenAIServiceImpl
import com.telnyx.sdk.services.blocking.ai.SandboxService
import com.telnyx.sdk.services.blocking.ai.SandboxServiceImpl
import com.telnyx.sdk.services.blocking.ai.TestService
import com.telnyx.sdk.services.blocking.ai.TestServiceImpl
import com.telnyx.sdk.services.blocking.ai.ToolService
import com.telnyx.sdk.services.blocking.ai.ToolServiceImpl
import com.telnyx.sdk.services.blocking.ai.TypesafeService
import com.telnyx.sdk.services.blocking.ai.TypesafeServiceImpl
import java.util.function.Consumer

class AiServiceImpl internal constructor(private val clientOptions: ClientOptions) : AiService {

    private val withRawResponse: AiService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val assistants: AssistantService by lazy { AssistantServiceImpl(clientOptions) }

    private val audio: AudioService by lazy { AudioServiceImpl(clientOptions) }

    private val chat: ChatService by lazy { ChatServiceImpl(clientOptions) }

    private val clusters: ClusterService by lazy { ClusterServiceImpl(clientOptions) }

    private val collections: CollectionService by lazy { CollectionServiceImpl(clientOptions) }

    private val conversations: ConversationService by lazy {
        ConversationServiceImpl(clientOptions)
    }

    private val embeddings: EmbeddingService by lazy { EmbeddingServiceImpl(clientOptions) }

    private val integrations: IntegrationService by lazy { IntegrationServiceImpl(clientOptions) }

    private val mcpServers: McpServerService by lazy { McpServerServiceImpl(clientOptions) }

    private val missions: MissionService by lazy { MissionServiceImpl(clientOptions) }

    private val openai: OpenAIService by lazy { OpenAIServiceImpl(clientOptions) }

    private val tools: ToolService by lazy { ToolServiceImpl(clientOptions) }

    private val anthropic: AnthropicService by lazy { AnthropicServiceImpl(clientOptions) }

    private val knowledge: KnowledgeService by lazy { KnowledgeServiceImpl(clientOptions) }

    private val typesafe: TypesafeService by lazy { TypesafeServiceImpl(clientOptions) }

    private val memory: MemoryService by lazy { MemoryServiceImpl(clientOptions) }

    private val avatars: AvatarService by lazy { AvatarServiceImpl(clientOptions) }

    private val tests: TestService by lazy { TestServiceImpl(clientOptions) }

    private val sandboxes: SandboxService by lazy { SandboxServiceImpl(clientOptions) }

    override fun withRawResponse(): AiService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): AiService =
        AiServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    /** Configure AI assistant specifications */
    override fun assistants(): AssistantService = assistants

    override fun audio(): AudioService = audio

    override fun chat(): ChatService = chat

    /** Identify common themes and patterns in your embedded documents */
    override fun clusters(): ClusterService = clusters

    /**
     * Create and manage logical collections of your Telnyx data, tune retrieval settings, manage
     * sources, and run collection-scoped semantic search.
     */
    override fun collections(): CollectionService = collections

    /** Manage historical AI assistant conversations */
    override fun conversations(): ConversationService = conversations

    /** Embed documents and perform text searches */
    override fun embeddings(): EmbeddingService = embeddings

    override fun integrations(): IntegrationService = integrations

    override fun mcpServers(): McpServerService = mcpServers

    override fun missions(): MissionService = missions

    override fun openai(): OpenAIService = openai

    /** Configure AI assistant specifications */
    override fun tools(): ToolService = tools

    override fun anthropic(): AnthropicService = anthropic

    override fun knowledge(): KnowledgeService = knowledge

    override fun typesafe(): TypesafeService = typesafe

    override fun memory(): MemoryService = memory

    /** Create and manage real-time AI avatars */
    override fun avatars(): AvatarService = avatars

    override fun tests(): TestService = tests

    override fun sandboxes(): SandboxService = sandboxes

    override fun retrieveConversationHistories(
        params: AiRetrieveConversationHistoriesParams,
        requestOptions: RequestOptions,
    ): AiRetrieveConversationHistoriesPage =
        // get /ai/conversation_histories
        withRawResponse().retrieveConversationHistories(params, requestOptions).parse()

    override fun retrieveSandboxAccess(
        params: AiRetrieveSandboxAccessParams,
        requestOptions: RequestOptions,
    ): AiRetrieveSandboxAccessResponse =
        // get /ai/sandbox-access
        withRawResponse().retrieveSandboxAccess(params, requestOptions).parse()

    override fun retrieveSandboxGpuTypes(
        params: AiRetrieveSandboxGpuTypesParams,
        requestOptions: RequestOptions,
    ): AiRetrieveSandboxGpuTypesResponse =
        // get /ai/sandbox-gpu-types
        withRawResponse().retrieveSandboxGpuTypes(params, requestOptions).parse()

    override fun summarize(
        params: AiSummarizeParams,
        requestOptions: RequestOptions,
    ): AiSummarizeResponse =
        // post /ai/summarize
        withRawResponse().summarize(params, requestOptions).parse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        AiService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val assistants: AssistantService.WithRawResponse by lazy {
            AssistantServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val audio: AudioService.WithRawResponse by lazy {
            AudioServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val chat: ChatService.WithRawResponse by lazy {
            ChatServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val clusters: ClusterService.WithRawResponse by lazy {
            ClusterServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val collections: CollectionService.WithRawResponse by lazy {
            CollectionServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val conversations: ConversationService.WithRawResponse by lazy {
            ConversationServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val embeddings: EmbeddingService.WithRawResponse by lazy {
            EmbeddingServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val integrations: IntegrationService.WithRawResponse by lazy {
            IntegrationServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val mcpServers: McpServerService.WithRawResponse by lazy {
            McpServerServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val missions: MissionService.WithRawResponse by lazy {
            MissionServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val openai: OpenAIService.WithRawResponse by lazy {
            OpenAIServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val tools: ToolService.WithRawResponse by lazy {
            ToolServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val anthropic: AnthropicService.WithRawResponse by lazy {
            AnthropicServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val knowledge: KnowledgeService.WithRawResponse by lazy {
            KnowledgeServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val typesafe: TypesafeService.WithRawResponse by lazy {
            TypesafeServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val memory: MemoryService.WithRawResponse by lazy {
            MemoryServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val avatars: AvatarService.WithRawResponse by lazy {
            AvatarServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val tests: TestService.WithRawResponse by lazy {
            TestServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val sandboxes: SandboxService.WithRawResponse by lazy {
            SandboxServiceImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): AiService.WithRawResponse =
            AiServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        /** Configure AI assistant specifications */
        override fun assistants(): AssistantService.WithRawResponse = assistants

        override fun audio(): AudioService.WithRawResponse = audio

        override fun chat(): ChatService.WithRawResponse = chat

        /** Identify common themes and patterns in your embedded documents */
        override fun clusters(): ClusterService.WithRawResponse = clusters

        /**
         * Create and manage logical collections of your Telnyx data, tune retrieval settings,
         * manage sources, and run collection-scoped semantic search.
         */
        override fun collections(): CollectionService.WithRawResponse = collections

        /** Manage historical AI assistant conversations */
        override fun conversations(): ConversationService.WithRawResponse = conversations

        /** Embed documents and perform text searches */
        override fun embeddings(): EmbeddingService.WithRawResponse = embeddings

        override fun integrations(): IntegrationService.WithRawResponse = integrations

        override fun mcpServers(): McpServerService.WithRawResponse = mcpServers

        override fun missions(): MissionService.WithRawResponse = missions

        override fun openai(): OpenAIService.WithRawResponse = openai

        /** Configure AI assistant specifications */
        override fun tools(): ToolService.WithRawResponse = tools

        override fun anthropic(): AnthropicService.WithRawResponse = anthropic

        override fun knowledge(): KnowledgeService.WithRawResponse = knowledge

        override fun typesafe(): TypesafeService.WithRawResponse = typesafe

        override fun memory(): MemoryService.WithRawResponse = memory

        /** Create and manage real-time AI avatars */
        override fun avatars(): AvatarService.WithRawResponse = avatars

        override fun tests(): TestService.WithRawResponse = tests

        override fun sandboxes(): SandboxService.WithRawResponse = sandboxes

        private val retrieveConversationHistoriesHandler:
            Handler<AiRetrieveConversationHistoriesPageResponse> =
            jsonHandler<AiRetrieveConversationHistoriesPageResponse>(clientOptions.jsonMapper)

        override fun retrieveConversationHistories(
            params: AiRetrieveConversationHistoriesParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<AiRetrieveConversationHistoriesPage> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("ai", "conversation_histories")
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { retrieveConversationHistoriesHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
                    .let {
                        AiRetrieveConversationHistoriesPage.builder()
                            .service(AiServiceImpl(clientOptions))
                            .params(params)
                            .response(it)
                            .build()
                    }
            }
        }

        private val retrieveSandboxAccessHandler: Handler<AiRetrieveSandboxAccessResponse> =
            jsonHandler<AiRetrieveSandboxAccessResponse>(clientOptions.jsonMapper)

        override fun retrieveSandboxAccess(
            params: AiRetrieveSandboxAccessParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<AiRetrieveSandboxAccessResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("ai", "sandbox-access")
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { retrieveSandboxAccessHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val retrieveSandboxGpuTypesHandler: Handler<AiRetrieveSandboxGpuTypesResponse> =
            jsonHandler<AiRetrieveSandboxGpuTypesResponse>(clientOptions.jsonMapper)

        override fun retrieveSandboxGpuTypes(
            params: AiRetrieveSandboxGpuTypesParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<AiRetrieveSandboxGpuTypesResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("ai", "sandbox-gpu-types")
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { retrieveSandboxGpuTypesHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val summarizeHandler: Handler<AiSummarizeResponse> =
            jsonHandler<AiSummarizeResponse>(clientOptions.jsonMapper)

        override fun summarize(
            params: AiSummarizeParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<AiSummarizeResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("ai", "summarize")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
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
