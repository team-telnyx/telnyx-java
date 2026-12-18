// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking

import com.google.errorprone.annotations.MustBeClosed
import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.ai.AiRetrieveConversationHistoriesPage
import com.telnyx.sdk.models.ai.AiRetrieveConversationHistoriesParams
import com.telnyx.sdk.models.ai.AiRetrieveSandboxAccessParams
import com.telnyx.sdk.models.ai.AiRetrieveSandboxAccessResponse
import com.telnyx.sdk.models.ai.AiRetrieveSandboxGpuTypesParams
import com.telnyx.sdk.models.ai.AiRetrieveSandboxGpuTypesResponse
import com.telnyx.sdk.models.ai.AiSummarizeParams
import com.telnyx.sdk.models.ai.AiSummarizeResponse
import com.telnyx.sdk.services.blocking.ai.AnthropicService
import com.telnyx.sdk.services.blocking.ai.AssistantService
import com.telnyx.sdk.services.blocking.ai.AudioService
import com.telnyx.sdk.services.blocking.ai.AvatarService
import com.telnyx.sdk.services.blocking.ai.ChatService
import com.telnyx.sdk.services.blocking.ai.ClusterService
import com.telnyx.sdk.services.blocking.ai.CollectionService
import com.telnyx.sdk.services.blocking.ai.ConversationService
import com.telnyx.sdk.services.blocking.ai.EmbeddingService
import com.telnyx.sdk.services.blocking.ai.IntegrationService
import com.telnyx.sdk.services.blocking.ai.KnowledgeService
import com.telnyx.sdk.services.blocking.ai.McpServerService
import com.telnyx.sdk.services.blocking.ai.MemoryService
import com.telnyx.sdk.services.blocking.ai.MissionService
import com.telnyx.sdk.services.blocking.ai.OpenAIService
import com.telnyx.sdk.services.blocking.ai.SandboxService
import com.telnyx.sdk.services.blocking.ai.TestService
import com.telnyx.sdk.services.blocking.ai.ToolService
import com.telnyx.sdk.services.blocking.ai.TypesafeService
import java.util.function.Consumer

interface AiService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): AiService

    /** Configure AI assistant specifications */
    fun assistants(): AssistantService

    fun audio(): AudioService

    fun chat(): ChatService

    /** Identify common themes and patterns in your embedded documents */
    fun clusters(): ClusterService

    /**
     * Create and manage logical collections of your Telnyx data, tune retrieval settings, manage
     * sources, and run collection-scoped semantic search.
     */
    fun collections(): CollectionService

    /** Manage historical AI assistant conversations */
    fun conversations(): ConversationService

    /** Embed documents and perform text searches */
    fun embeddings(): EmbeddingService

    fun integrations(): IntegrationService

    fun mcpServers(): McpServerService

    fun missions(): MissionService

    fun openai(): OpenAIService

    /** Configure AI assistant specifications */
    fun tools(): ToolService

    fun anthropic(): AnthropicService

    fun knowledge(): KnowledgeService

    fun typesafe(): TypesafeService

    fun memory(): MemoryService

    /** Create and manage real-time AI avatars */
    fun avatars(): AvatarService

    fun tests(): TestService

    fun sandboxes(): SandboxService

    /**
     * Performs semantic vector search across conversation history records.
     *
     * **How it works:**
     * 1. The query text is embedded into a 1024-dimensional vector using the multilingual-e5-large
     *    model.
     * 2. The vector is compared against indexed record chunks using semantic similarity search.
     * 3. When no region is specified, all regions are queried in parallel (fan-out) and results are
     *    merged by score.
     * 4. Results are ranked by similarity score (descending) and paginated via `page[number]` /
     *    `page[size]`.
     *
     * **Authentication:** Requires a Telnyx API key via `Authorization: Bearer <key>`. Results are
     * automatically scoped to the caller's organization — `organization_id` is injected from the
     * auth token and cannot be overridden.
     *
     * **Chunking:** Records are split into chunks of up to 480 tokens with 64-token overlap at
     * ingestion time. Each search result represents a single chunk, with `chunk_index` and
     * `chunk_total` indicating its position within the original record.
     *
     * **Filtering:** Use `filter[field][operator]=value` query parameters to narrow results before
     * vector search.
     *
     * Top-level filterable fields: `user_id`, `region`, `record_id`, `record_created_at`,
     * `ingested_at`, `retention`
     *
     * Note: `retention` is filter-only — it can be used to narrow results but is not returned in
     * the response body.
     *
     * Metadata fields: any field not in the list above is resolved to `data.metadata.<field>`
     * (e.g., `filter[language]=en` → `data.metadata.language`).
     *
     * Supported filter operators:
     * - `eq` — exact match (default when no operator specified)
     * - `in` — match any of comma-separated values
     * - `gte`, `gt`, `lte`, `lt` — range comparisons (useful for date filtering)
     * - `contains` — wildcard substring match
     *
     * **Examples:**
     * - `GET /v2/ai/conversation_histories?q=billing+issue&page[size]=10`
     * - `GET /v2/ai/conversation_histories?q=setup+guide&region=USA&min_score=0.5`
     * - `GET
     *   /v2/ai/conversation_histories?q=refund&filter[record_created_at][gte]=2026-01-01T00:00:00Z`
     * - `GET /v2/ai/conversation_histories?q=outage&filter[region][in]=USA,DEU`
     * - `GET /v2/ai/conversation_histories?q=hold+time&filter[language]=en`
     */
    fun retrieveConversationHistories(
        params: AiRetrieveConversationHistoriesParams
    ): AiRetrieveConversationHistoriesPage =
        retrieveConversationHistories(params, RequestOptions.none())

    /** @see retrieveConversationHistories */
    fun retrieveConversationHistories(
        params: AiRetrieveConversationHistoriesParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): AiRetrieveConversationHistoriesPage

    /**
     * Tells you whether Sandboxes is enabled for your organization. During the invite-only preview,
     * only enabled organizations can use the other Sandboxes endpoints; for any other organization
     * they answer `403 sandboxes_not_whitelisted`. This endpoint answers `200` either way.
     *
     * `whitelisted: true` doesn't override the other checks: account verification, quotas, and
     * `sandboxes_disabled` or `sandbox_creation_paused` still apply.
     */
    fun retrieveSandboxAccess(): AiRetrieveSandboxAccessResponse =
        retrieveSandboxAccess(AiRetrieveSandboxAccessParams.none())

    /** @see retrieveSandboxAccess */
    fun retrieveSandboxAccess(
        params: AiRetrieveSandboxAccessParams = AiRetrieveSandboxAccessParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): AiRetrieveSandboxAccessResponse

    /** @see retrieveSandboxAccess */
    fun retrieveSandboxAccess(
        params: AiRetrieveSandboxAccessParams = AiRetrieveSandboxAccessParams.none()
    ): AiRetrieveSandboxAccessResponse = retrieveSandboxAccess(params, RequestOptions.none())

    /** @see retrieveSandboxAccess */
    fun retrieveSandboxAccess(requestOptions: RequestOptions): AiRetrieveSandboxAccessResponse =
        retrieveSandboxAccess(AiRetrieveSandboxAccessParams.none(), requestOptions)

    /**
     * Lists the GPU types you can rent: each with the GPU counts it can be rented with, the CPU,
     * memory and disk a sandbox of that type gets per GPU, and your organization's current price
     * for it (`prices`). Types are priced per GPU per minute and billed per second while a sandbox
     * runs.
     *
     * A sandbox's `gpu.count` must be one of the type's `allowed_counts`. The largest is the number
     * of GPUs on a node of the type, so it rents the whole node; a smaller count, such as `1`,
     * rents that many of the node's GPUs. Read the count from this list rather than hard-coding it.
     * A sandbox's CPU, memory and disk are the type's per-GPU defaults × its GPU count. Requesting
     * a type or count that isn't listed fails with `resources_not_allowed`.
     */
    fun retrieveSandboxGpuTypes(): AiRetrieveSandboxGpuTypesResponse =
        retrieveSandboxGpuTypes(AiRetrieveSandboxGpuTypesParams.none())

    /** @see retrieveSandboxGpuTypes */
    fun retrieveSandboxGpuTypes(
        params: AiRetrieveSandboxGpuTypesParams = AiRetrieveSandboxGpuTypesParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): AiRetrieveSandboxGpuTypesResponse

    /** @see retrieveSandboxGpuTypes */
    fun retrieveSandboxGpuTypes(
        params: AiRetrieveSandboxGpuTypesParams = AiRetrieveSandboxGpuTypesParams.none()
    ): AiRetrieveSandboxGpuTypesResponse = retrieveSandboxGpuTypes(params, RequestOptions.none())

    /** @see retrieveSandboxGpuTypes */
    fun retrieveSandboxGpuTypes(requestOptions: RequestOptions): AiRetrieveSandboxGpuTypesResponse =
        retrieveSandboxGpuTypes(AiRetrieveSandboxGpuTypesParams.none(), requestOptions)

    /**
     * Generate a summary of a file's contents.
     *
     * Supports the following text formats:
     * - PDF, HTML, txt, json, csv
     *
     * Supports the following media formats (billed for both the transcription and summary):
     * - flac, mp3, mp4, mpeg, mpga, m4a, ogg, wav, or webm
     * - Up to 100 MB
     */
    fun summarize(params: AiSummarizeParams): AiSummarizeResponse =
        summarize(params, RequestOptions.none())

    /** @see summarize */
    fun summarize(
        params: AiSummarizeParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): AiSummarizeResponse

    /** A view of [AiService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): AiService.WithRawResponse

        /** Configure AI assistant specifications */
        fun assistants(): AssistantService.WithRawResponse

        fun audio(): AudioService.WithRawResponse

        fun chat(): ChatService.WithRawResponse

        /** Identify common themes and patterns in your embedded documents */
        fun clusters(): ClusterService.WithRawResponse

        /**
         * Create and manage logical collections of your Telnyx data, tune retrieval settings,
         * manage sources, and run collection-scoped semantic search.
         */
        fun collections(): CollectionService.WithRawResponse

        /** Manage historical AI assistant conversations */
        fun conversations(): ConversationService.WithRawResponse

        /** Embed documents and perform text searches */
        fun embeddings(): EmbeddingService.WithRawResponse

        fun integrations(): IntegrationService.WithRawResponse

        fun mcpServers(): McpServerService.WithRawResponse

        fun missions(): MissionService.WithRawResponse

        fun openai(): OpenAIService.WithRawResponse

        /** Configure AI assistant specifications */
        fun tools(): ToolService.WithRawResponse

        fun anthropic(): AnthropicService.WithRawResponse

        fun knowledge(): KnowledgeService.WithRawResponse

        fun typesafe(): TypesafeService.WithRawResponse

        fun memory(): MemoryService.WithRawResponse

        /** Create and manage real-time AI avatars */
        fun avatars(): AvatarService.WithRawResponse

        fun tests(): TestService.WithRawResponse

        fun sandboxes(): SandboxService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /ai/conversation_histories`, but is otherwise the
         * same as [AiService.retrieveConversationHistories].
         */
        @MustBeClosed
        fun retrieveConversationHistories(
            params: AiRetrieveConversationHistoriesParams
        ): HttpResponseFor<AiRetrieveConversationHistoriesPage> =
            retrieveConversationHistories(params, RequestOptions.none())

        /** @see retrieveConversationHistories */
        @MustBeClosed
        fun retrieveConversationHistories(
            params: AiRetrieveConversationHistoriesParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<AiRetrieveConversationHistoriesPage>

        /**
         * Returns a raw HTTP response for `get /ai/sandbox-access`, but is otherwise the same as
         * [AiService.retrieveSandboxAccess].
         */
        @MustBeClosed
        fun retrieveSandboxAccess(): HttpResponseFor<AiRetrieveSandboxAccessResponse> =
            retrieveSandboxAccess(AiRetrieveSandboxAccessParams.none())

        /** @see retrieveSandboxAccess */
        @MustBeClosed
        fun retrieveSandboxAccess(
            params: AiRetrieveSandboxAccessParams = AiRetrieveSandboxAccessParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<AiRetrieveSandboxAccessResponse>

        /** @see retrieveSandboxAccess */
        @MustBeClosed
        fun retrieveSandboxAccess(
            params: AiRetrieveSandboxAccessParams = AiRetrieveSandboxAccessParams.none()
        ): HttpResponseFor<AiRetrieveSandboxAccessResponse> =
            retrieveSandboxAccess(params, RequestOptions.none())

        /** @see retrieveSandboxAccess */
        @MustBeClosed
        fun retrieveSandboxAccess(
            requestOptions: RequestOptions
        ): HttpResponseFor<AiRetrieveSandboxAccessResponse> =
            retrieveSandboxAccess(AiRetrieveSandboxAccessParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /ai/sandbox-gpu-types`, but is otherwise the same as
         * [AiService.retrieveSandboxGpuTypes].
         */
        @MustBeClosed
        fun retrieveSandboxGpuTypes(): HttpResponseFor<AiRetrieveSandboxGpuTypesResponse> =
            retrieveSandboxGpuTypes(AiRetrieveSandboxGpuTypesParams.none())

        /** @see retrieveSandboxGpuTypes */
        @MustBeClosed
        fun retrieveSandboxGpuTypes(
            params: AiRetrieveSandboxGpuTypesParams = AiRetrieveSandboxGpuTypesParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<AiRetrieveSandboxGpuTypesResponse>

        /** @see retrieveSandboxGpuTypes */
        @MustBeClosed
        fun retrieveSandboxGpuTypes(
            params: AiRetrieveSandboxGpuTypesParams = AiRetrieveSandboxGpuTypesParams.none()
        ): HttpResponseFor<AiRetrieveSandboxGpuTypesResponse> =
            retrieveSandboxGpuTypes(params, RequestOptions.none())

        /** @see retrieveSandboxGpuTypes */
        @MustBeClosed
        fun retrieveSandboxGpuTypes(
            requestOptions: RequestOptions
        ): HttpResponseFor<AiRetrieveSandboxGpuTypesResponse> =
            retrieveSandboxGpuTypes(AiRetrieveSandboxGpuTypesParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /ai/summarize`, but is otherwise the same as
         * [AiService.summarize].
         */
        @MustBeClosed
        fun summarize(params: AiSummarizeParams): HttpResponseFor<AiSummarizeResponse> =
            summarize(params, RequestOptions.none())

        /** @see summarize */
        @MustBeClosed
        fun summarize(
            params: AiSummarizeParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<AiSummarizeResponse>
    }
}
