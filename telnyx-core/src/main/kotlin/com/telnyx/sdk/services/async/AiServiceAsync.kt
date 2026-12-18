// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async

import com.telnyx.sdk.core.ClientOptions
import com.telnyx.sdk.core.RequestOptions
import com.telnyx.sdk.core.http.HttpResponseFor
import com.telnyx.sdk.models.ai.AiRetrieveConversationHistoriesPageAsync
import com.telnyx.sdk.models.ai.AiRetrieveConversationHistoriesParams
import com.telnyx.sdk.models.ai.AiRetrieveSandboxAccessParams
import com.telnyx.sdk.models.ai.AiRetrieveSandboxAccessResponse
import com.telnyx.sdk.models.ai.AiRetrieveSandboxGpuTypesParams
import com.telnyx.sdk.models.ai.AiRetrieveSandboxGpuTypesResponse
import com.telnyx.sdk.models.ai.AiSummarizeParams
import com.telnyx.sdk.models.ai.AiSummarizeResponse
import com.telnyx.sdk.services.async.ai.AnthropicServiceAsync
import com.telnyx.sdk.services.async.ai.AssistantServiceAsync
import com.telnyx.sdk.services.async.ai.AudioServiceAsync
import com.telnyx.sdk.services.async.ai.AvatarServiceAsync
import com.telnyx.sdk.services.async.ai.ChatServiceAsync
import com.telnyx.sdk.services.async.ai.ClusterServiceAsync
import com.telnyx.sdk.services.async.ai.CollectionServiceAsync
import com.telnyx.sdk.services.async.ai.ConversationServiceAsync
import com.telnyx.sdk.services.async.ai.EmbeddingServiceAsync
import com.telnyx.sdk.services.async.ai.IntegrationServiceAsync
import com.telnyx.sdk.services.async.ai.KnowledgeServiceAsync
import com.telnyx.sdk.services.async.ai.McpServerServiceAsync
import com.telnyx.sdk.services.async.ai.MemoryServiceAsync
import com.telnyx.sdk.services.async.ai.MissionServiceAsync
import com.telnyx.sdk.services.async.ai.OpenAIServiceAsync
import com.telnyx.sdk.services.async.ai.SandboxServiceAsync
import com.telnyx.sdk.services.async.ai.TestServiceAsync
import com.telnyx.sdk.services.async.ai.ToolServiceAsync
import com.telnyx.sdk.services.async.ai.TypesafeServiceAsync
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface AiServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): AiServiceAsync

    /** Configure AI assistant specifications */
    fun assistants(): AssistantServiceAsync

    fun audio(): AudioServiceAsync

    fun chat(): ChatServiceAsync

    /** Identify common themes and patterns in your embedded documents */
    fun clusters(): ClusterServiceAsync

    /**
     * Create and manage logical collections of your Telnyx data, tune retrieval settings, manage
     * sources, and run collection-scoped semantic search.
     */
    fun collections(): CollectionServiceAsync

    /** Manage historical AI assistant conversations */
    fun conversations(): ConversationServiceAsync

    /** Embed documents and perform text searches */
    fun embeddings(): EmbeddingServiceAsync

    fun integrations(): IntegrationServiceAsync

    fun mcpServers(): McpServerServiceAsync

    fun missions(): MissionServiceAsync

    fun openai(): OpenAIServiceAsync

    /** Configure AI assistant specifications */
    fun tools(): ToolServiceAsync

    fun anthropic(): AnthropicServiceAsync

    fun knowledge(): KnowledgeServiceAsync

    fun typesafe(): TypesafeServiceAsync

    fun memory(): MemoryServiceAsync

    /** Create and manage real-time AI avatars */
    fun avatars(): AvatarServiceAsync

    fun tests(): TestServiceAsync

    fun sandboxes(): SandboxServiceAsync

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
    ): CompletableFuture<AiRetrieveConversationHistoriesPageAsync> =
        retrieveConversationHistories(params, RequestOptions.none())

    /** @see retrieveConversationHistories */
    fun retrieveConversationHistories(
        params: AiRetrieveConversationHistoriesParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<AiRetrieveConversationHistoriesPageAsync>

    /**
     * Tells you whether Sandboxes is enabled for your organization. During the invite-only preview,
     * only enabled organizations can use the other Sandboxes endpoints; for any other organization
     * they answer `403 sandboxes_not_whitelisted`. This endpoint answers `200` either way.
     *
     * `whitelisted: true` doesn't override the other checks: account verification, quotas, and
     * `sandboxes_disabled` or `sandbox_creation_paused` still apply.
     */
    fun retrieveSandboxAccess(): CompletableFuture<AiRetrieveSandboxAccessResponse> =
        retrieveSandboxAccess(AiRetrieveSandboxAccessParams.none())

    /** @see retrieveSandboxAccess */
    fun retrieveSandboxAccess(
        params: AiRetrieveSandboxAccessParams = AiRetrieveSandboxAccessParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<AiRetrieveSandboxAccessResponse>

    /** @see retrieveSandboxAccess */
    fun retrieveSandboxAccess(
        params: AiRetrieveSandboxAccessParams = AiRetrieveSandboxAccessParams.none()
    ): CompletableFuture<AiRetrieveSandboxAccessResponse> =
        retrieveSandboxAccess(params, RequestOptions.none())

    /** @see retrieveSandboxAccess */
    fun retrieveSandboxAccess(
        requestOptions: RequestOptions
    ): CompletableFuture<AiRetrieveSandboxAccessResponse> =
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
    fun retrieveSandboxGpuTypes(): CompletableFuture<AiRetrieveSandboxGpuTypesResponse> =
        retrieveSandboxGpuTypes(AiRetrieveSandboxGpuTypesParams.none())

    /** @see retrieveSandboxGpuTypes */
    fun retrieveSandboxGpuTypes(
        params: AiRetrieveSandboxGpuTypesParams = AiRetrieveSandboxGpuTypesParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<AiRetrieveSandboxGpuTypesResponse>

    /** @see retrieveSandboxGpuTypes */
    fun retrieveSandboxGpuTypes(
        params: AiRetrieveSandboxGpuTypesParams = AiRetrieveSandboxGpuTypesParams.none()
    ): CompletableFuture<AiRetrieveSandboxGpuTypesResponse> =
        retrieveSandboxGpuTypes(params, RequestOptions.none())

    /** @see retrieveSandboxGpuTypes */
    fun retrieveSandboxGpuTypes(
        requestOptions: RequestOptions
    ): CompletableFuture<AiRetrieveSandboxGpuTypesResponse> =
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
    fun summarize(params: AiSummarizeParams): CompletableFuture<AiSummarizeResponse> =
        summarize(params, RequestOptions.none())

    /** @see summarize */
    fun summarize(
        params: AiSummarizeParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<AiSummarizeResponse>

    /** A view of [AiServiceAsync] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): AiServiceAsync.WithRawResponse

        /** Configure AI assistant specifications */
        fun assistants(): AssistantServiceAsync.WithRawResponse

        fun audio(): AudioServiceAsync.WithRawResponse

        fun chat(): ChatServiceAsync.WithRawResponse

        /** Identify common themes and patterns in your embedded documents */
        fun clusters(): ClusterServiceAsync.WithRawResponse

        /**
         * Create and manage logical collections of your Telnyx data, tune retrieval settings,
         * manage sources, and run collection-scoped semantic search.
         */
        fun collections(): CollectionServiceAsync.WithRawResponse

        /** Manage historical AI assistant conversations */
        fun conversations(): ConversationServiceAsync.WithRawResponse

        /** Embed documents and perform text searches */
        fun embeddings(): EmbeddingServiceAsync.WithRawResponse

        fun integrations(): IntegrationServiceAsync.WithRawResponse

        fun mcpServers(): McpServerServiceAsync.WithRawResponse

        fun missions(): MissionServiceAsync.WithRawResponse

        fun openai(): OpenAIServiceAsync.WithRawResponse

        /** Configure AI assistant specifications */
        fun tools(): ToolServiceAsync.WithRawResponse

        fun anthropic(): AnthropicServiceAsync.WithRawResponse

        fun knowledge(): KnowledgeServiceAsync.WithRawResponse

        fun typesafe(): TypesafeServiceAsync.WithRawResponse

        fun memory(): MemoryServiceAsync.WithRawResponse

        /** Create and manage real-time AI avatars */
        fun avatars(): AvatarServiceAsync.WithRawResponse

        fun tests(): TestServiceAsync.WithRawResponse

        fun sandboxes(): SandboxServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /ai/conversation_histories`, but is otherwise the
         * same as [AiServiceAsync.retrieveConversationHistories].
         */
        fun retrieveConversationHistories(
            params: AiRetrieveConversationHistoriesParams
        ): CompletableFuture<HttpResponseFor<AiRetrieveConversationHistoriesPageAsync>> =
            retrieveConversationHistories(params, RequestOptions.none())

        /** @see retrieveConversationHistories */
        fun retrieveConversationHistories(
            params: AiRetrieveConversationHistoriesParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<AiRetrieveConversationHistoriesPageAsync>>

        /**
         * Returns a raw HTTP response for `get /ai/sandbox-access`, but is otherwise the same as
         * [AiServiceAsync.retrieveSandboxAccess].
         */
        fun retrieveSandboxAccess():
            CompletableFuture<HttpResponseFor<AiRetrieveSandboxAccessResponse>> =
            retrieveSandboxAccess(AiRetrieveSandboxAccessParams.none())

        /** @see retrieveSandboxAccess */
        fun retrieveSandboxAccess(
            params: AiRetrieveSandboxAccessParams = AiRetrieveSandboxAccessParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<AiRetrieveSandboxAccessResponse>>

        /** @see retrieveSandboxAccess */
        fun retrieveSandboxAccess(
            params: AiRetrieveSandboxAccessParams = AiRetrieveSandboxAccessParams.none()
        ): CompletableFuture<HttpResponseFor<AiRetrieveSandboxAccessResponse>> =
            retrieveSandboxAccess(params, RequestOptions.none())

        /** @see retrieveSandboxAccess */
        fun retrieveSandboxAccess(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<AiRetrieveSandboxAccessResponse>> =
            retrieveSandboxAccess(AiRetrieveSandboxAccessParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /ai/sandbox-gpu-types`, but is otherwise the same as
         * [AiServiceAsync.retrieveSandboxGpuTypes].
         */
        fun retrieveSandboxGpuTypes():
            CompletableFuture<HttpResponseFor<AiRetrieveSandboxGpuTypesResponse>> =
            retrieveSandboxGpuTypes(AiRetrieveSandboxGpuTypesParams.none())

        /** @see retrieveSandboxGpuTypes */
        fun retrieveSandboxGpuTypes(
            params: AiRetrieveSandboxGpuTypesParams = AiRetrieveSandboxGpuTypesParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<AiRetrieveSandboxGpuTypesResponse>>

        /** @see retrieveSandboxGpuTypes */
        fun retrieveSandboxGpuTypes(
            params: AiRetrieveSandboxGpuTypesParams = AiRetrieveSandboxGpuTypesParams.none()
        ): CompletableFuture<HttpResponseFor<AiRetrieveSandboxGpuTypesResponse>> =
            retrieveSandboxGpuTypes(params, RequestOptions.none())

        /** @see retrieveSandboxGpuTypes */
        fun retrieveSandboxGpuTypes(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<AiRetrieveSandboxGpuTypesResponse>> =
            retrieveSandboxGpuTypes(AiRetrieveSandboxGpuTypesParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /ai/summarize`, but is otherwise the same as
         * [AiServiceAsync.summarize].
         */
        fun summarize(
            params: AiSummarizeParams
        ): CompletableFuture<HttpResponseFor<AiSummarizeResponse>> =
            summarize(params, RequestOptions.none())

        /** @see summarize */
        fun summarize(
            params: AiSummarizeParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<AiSummarizeResponse>>
    }
}
