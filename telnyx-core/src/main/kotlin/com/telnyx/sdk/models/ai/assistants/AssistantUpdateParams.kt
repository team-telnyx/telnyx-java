// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.assistants

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.telnyx.sdk.core.ExcludeMissing
import com.telnyx.sdk.core.JsonField
import com.telnyx.sdk.core.JsonMissing
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.Params
import com.telnyx.sdk.core.checkKnown
import com.telnyx.sdk.core.http.QueryParams
import com.telnyx.sdk.core.toImmutable
import com.telnyx.sdk.errors.TelnyxInvalidDataException
import com.telnyx.sdk.models.ai.assistants.versions.UpdateAssistant
import com.telnyx.sdk.models.ai.chat.BucketIds
import com.telnyx.sdk.models.ai.openai.chat.FunctionDefinition
import com.telnyx.sdk.models.ai.tools.PayToolParams
import com.telnyx.sdk.models.ai.tools.UpdateDynamicVariablesToolParams
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Updates the specified AI assistant's attributes and returns the updated assistant. The request
 * can also control how the change is promoted across assistant versions. Every update saves a new
 * version, and an assistant keeps at most 10 versions: once it has more, the oldest versions are
 * permanently deleted, except the main version and any version referenced by a traffic distribution
 * rule.
 */
class AssistantUpdateParams
private constructor(
    private val assistantId: String?,
    private val body: Body,
    private val additionalHeaders: com.telnyx.sdk.core.http.Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun assistantId(): Optional<String> = Optional.ofNullable(assistantId)

    /**
     * A2A agents this assistant can delegate to. Tools are not stored here: at the start of every
     * conversation each agent's card is fetched and one tool is derived per skill the card
     * advertises, named `a2a_<name>_<skill_id>`. The following limits are not enforced when the
     * assistant is saved, and anything past them is dropped when the conversation starts: 64 agents
     * per assistant, 64 skills per card, 128 derived tools per assistant, and a 6 second budget for
     * all card fetches combined. An agent whose card cannot be fetched costs the assistant that
     * capability for the conversation; it does not fail the call. Omit this field to leave the
     * assistant's agents unchanged; send an empty array to remove them all.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun a2aAgents(): Optional<List<AssistantA2AAgent>> = body.a2aAgents()

    /**
     * Configuration for the Telnyx open-source avatar provider. Use a stock avatar or an
     * organization-owned custom avatar returned by the Avatars API. Discover the available stock
     * catalog with GET /v2/ai/avatars and filter[avatar_type]=stock; follow meta.total_pages to
     * load every page. Set exactly one non-null background selector: `background_id` for a preset,
     * or `background_color` for a solid color. Omit the unused selector or set it to null. Both
     * set, neither set, or an invalid color returns HTTP 400. Saved configurations return only the
     * selected background field. The selected background is composited behind the avatar across the
     * full video frame before video encoding; it applies when a new avatar session starts. Updating
     * the saved configuration does not change an active session.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun avatarSettings(): Optional<AvatarSettingsRequest> = body.avatarSettings()

    /**
     * Conversation flow as supplied by API clients (create / update).
     *
     * A directed graph of `FlowNodeReq` connected by `FlowEdge`s. Validation enforces unique
     * node/edge IDs, that `start_node_id` references a real node, and that every edge's endpoints
     * reference real nodes.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun conversationFlow(): Optional<ConversationFlowReq> = body.conversationFlow()

    /**
     * Splits the conversation between a frontend model that talks to the caller and a backend model
     * that does the work. On the GPT-Live route the frontend model cannot call tools at all — when
     * it needs something done it raises a delegation and waits. On the chat completion route the
     * frontend keeps a single `delegate` tool that returns immediately, so the conversation carries
     * on while the backend works. Either way the backend's answer is spoken as commentary or kept
     * as silent context, depending on `speak_results`.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun delegationSettings(): Optional<DelegationSettings> = body.delegationSettings()

    /**
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun description(): Optional<String> = body.description()

    /**
     * Map of dynamic variables and their default values
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun dynamicVariables(): Optional<UpdateAssistant.DynamicVariables> = body.dynamicVariables()

    /**
     * Timeout in milliseconds for the dynamic variables webhook. Must be between 1 and 10000 ms. If
     * the webhook does not respond within this timeout, the call proceeds with default values. See
     * the
     * [dynamic variables guide](https://developers.telnyx.com/docs/inference/ai-assistants/dynamic-variables).
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun dynamicVariablesWebhookTimeoutMs(): Optional<Long> = body.dynamicVariablesWebhookTimeoutMs()

    /**
     * If `dynamic_variables_webhook_url` is set, Telnyx sends a POST request to this URL at the
     * start of the conversation to resolve dynamic variables. **Gotcha:** the webhook response must
     * wrap variables under a top-level `dynamic_variables` object, e.g. `{"dynamic_variables":
     * {"customer_name": "Jane"}}`. Returning a flat object will be ignored and variables will fall
     * back to their defaults. See the
     * [dynamic variables guide](https://developers.telnyx.com/docs/inference/ai-assistants/dynamic-variables)
     * for the full request/response format and timeout behavior.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun dynamicVariablesWebhookUrl(): Optional<String> = body.dynamicVariablesWebhookUrl()

    /**
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun enabledFeatures(): Optional<List<EnabledFeatures>> = body.enabledFeatures()

    /**
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun externalLlm(): Optional<ExternalLlmReq> = body.externalLlm()

    /**
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun fallbackConfig(): Optional<FallbackConfigReq> = body.fallbackConfig()

    /**
     * Text that the assistant will use to start the conversation. This may be templated with
     * [dynamic variables](https://developers.telnyx.com/docs/inference/ai-assistants/dynamic-variables).
     * Use an empty string to have the assistant wait for the user to speak first. Use the special
     * value `<assistant-speaks-first-with-model-generated-message>` to have the assistant generate
     * the greeting based on the system instructions.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun greeting(): Optional<String> = body.greeting()

    /**
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun insightSettings(): Optional<InsightSettings> = body.insightSettings()

    /**
     * System instructions for the assistant. These may be templated with
     * [dynamic variables](https://developers.telnyx.com/docs/inference/ai-assistants/dynamic-variables)
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun instructions(): Optional<String> = body.instructions()

    /**
     * Connected integrations attached to the assistant. The catalog of available integrations is at
     * `/ai/integrations`; the user's connected integrations are at `/ai/integrations/connections`.
     * Each item references a catalog integration by `integration_id`.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun integrations(): Optional<List<AssistantIntegration>> = body.integrations()

    /**
     * Settings for interruptions and how the assistant decides the user has finished speaking.
     * These timings are most relevant when using non turn-taking transcription models. For
     * turn-taking models like `deepgram/flux`, end-of-turn behavior is controlled by the
     * transcription end-of-turn settings under `transcription.settings` (`eot_threshold`,
     * `eot_timeout_ms`, `eager_eot_threshold`).
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun interruptionSettings(): Optional<InferenceEmbeddingInterruptionSettings> =
        body.interruptionSettings()

    /**
     * This is only needed when using third-party inference providers selected by `model`. The
     * `identifier` for an integration secret
     * [/v2/integration_secrets](https://developers.telnyx.com/api-reference/integration-secrets/create-a-secret)
     * that refers to your LLM provider's API key. For bring-your-own endpoint authentication, use
     * `external_llm.llm_api_key_ref` instead. Warning: Free plans are unlikely to work with this
     * integration.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun llmApiKeyRef(): Optional<String> = body.llmApiKeyRef()

    /**
     * MCP servers attached to the assistant. Create MCP servers with `/ai/mcp_servers`, then
     * reference them by `id` here.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun mcpServers(): Optional<List<AssistantMcpServer>> = body.mcpServers()

    /**
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun messagingSettings(): Optional<MessagingSettings> = body.messagingSettings()

    /**
     * ID of the model to use when `external_llm` is not set. You can use the
     * [Get models API](https://developers.telnyx.com/api-reference/openai-chat/get-available-models-openai-compatible)
     * to see available models. If `external_llm` is provided, the assistant uses `external_llm`
     * instead of this field. If neither `model` nor `external_llm` is provided, Telnyx applies the
     * default model.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun model(): Optional<String> = body.model()

    /**
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun name(): Optional<String> = body.name()

    /**
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun observabilitySettings(): Optional<ObservabilityReq> = body.observabilitySettings()

    /**
     * Configuration for post-conversation processing. When enabled, the assistant receives one
     * additional LLM turn after the conversation ends, allowing it to execute final tool calls such
     * as sending a summary or updating a record via webhook or function tools. Integration and MCP
     * server tools are not available post-conversation; call-control tools (e.g. hangup, transfer)
     * are also unavailable.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun postConversationSettings(): Optional<PostConversationSettingsReq> =
        body.postConversationSettings()

    /**
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun privacySettings(): Optional<PrivacySettings> = body.privacySettings()

    /**
     * Tags associated with the assistant. Tags can also be managed with the assistant tag
     * endpoints.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun tags(): Optional<List<String>> = body.tags()

    /**
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun telephonySettings(): Optional<TelephonySettings> = body.telephonySettings()

    /**
     * IDs of shared tools to attach to the assistant. New integrations should prefer `tool_ids`
     * over inline `tools`. On update, a sent `tool_ids` array fully replaces the assistant's
     * attached shared tools; omit the field to leave them unchanged. Single-instance tool types are
     * counted across inline `tools` and `tool_ids` combined, so attaching a shared tool of such a
     * type when an instance already exists returns HTTP 400 with error code 10015.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun toolIds(): Optional<List<String>> = body.toolIds()

    /**
     * Deprecated for new integrations. Inline tool definitions available to the assistant. Prefer
     * `tool_ids` to attach shared tools created with the AI Tools endpoints. On update, a sent
     * `tools` array fully replaces the assistant's inline tools; omit the field to leave the inline
     * tools unchanged. Each tool type except `function`, `webhook`, and `client_side_tool` allows
     * at most one instance per assistant, counted across inline `tools` and shared `tool_ids`
     * combined — sending a duplicate of such a type returns HTTP 400 with error code 10015.
     * Responses merge shared tools into `tools` with `shared: true`; when updating, omit those
     * tools from the `tools` array and manage them through `tool_ids` instead.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun tools(): Optional<List<AssistantTool>> = body.tools()

    /**
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun transcription(): Optional<TranscriptionSettings> = body.transcription()

    /**
     * Human-readable name for the assistant version.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun versionName(): Optional<String> = body.versionName()

    /**
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun voiceSettings(): Optional<InferenceEmbeddingVoiceSettings> = body.voiceSettings()

    /**
     * Streams conversation and telephony events to a WebSocket server you host, and accepts
     * messages injected back into the conversation. Telnyx opens the connection as a client, once
     * per conversation. Delivery is best effort throughout: while the connection is down events are
     * dropped rather than queued, and no socket failure is ever allowed to affect the call.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun websocketSettings(): Optional<WebsocketSettings> = body.websocketSettings()

    /**
     * Configuration settings for the assistant's web widget.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun widgetSettings(): Optional<WidgetSettings> = body.widgetSettings()

    /**
     * Indicates whether the assistant should be promoted to the main version. Defaults to true.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun promoteToMain(): Optional<Boolean> = body.promoteToMain()

    /**
     * Returns the raw JSON value of [a2aAgents].
     *
     * Unlike [a2aAgents], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _a2aAgents(): JsonField<List<AssistantA2AAgent>> = body._a2aAgents()

    /**
     * Returns the raw JSON value of [avatarSettings].
     *
     * Unlike [avatarSettings], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _avatarSettings(): JsonField<AvatarSettingsRequest> = body._avatarSettings()

    /**
     * Returns the raw JSON value of [conversationFlow].
     *
     * Unlike [conversationFlow], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _conversationFlow(): JsonField<ConversationFlowReq> = body._conversationFlow()

    /**
     * Returns the raw JSON value of [delegationSettings].
     *
     * Unlike [delegationSettings], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _delegationSettings(): JsonField<DelegationSettings> = body._delegationSettings()

    /**
     * Returns the raw JSON value of [description].
     *
     * Unlike [description], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _description(): JsonField<String> = body._description()

    /**
     * Returns the raw JSON value of [dynamicVariables].
     *
     * Unlike [dynamicVariables], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _dynamicVariables(): JsonField<UpdateAssistant.DynamicVariables> = body._dynamicVariables()

    /**
     * Returns the raw JSON value of [dynamicVariablesWebhookTimeoutMs].
     *
     * Unlike [dynamicVariablesWebhookTimeoutMs], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    fun _dynamicVariablesWebhookTimeoutMs(): JsonField<Long> =
        body._dynamicVariablesWebhookTimeoutMs()

    /**
     * Returns the raw JSON value of [dynamicVariablesWebhookUrl].
     *
     * Unlike [dynamicVariablesWebhookUrl], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    fun _dynamicVariablesWebhookUrl(): JsonField<String> = body._dynamicVariablesWebhookUrl()

    /**
     * Returns the raw JSON value of [enabledFeatures].
     *
     * Unlike [enabledFeatures], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _enabledFeatures(): JsonField<List<EnabledFeatures>> = body._enabledFeatures()

    /**
     * Returns the raw JSON value of [externalLlm].
     *
     * Unlike [externalLlm], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _externalLlm(): JsonField<ExternalLlmReq> = body._externalLlm()

    /**
     * Returns the raw JSON value of [fallbackConfig].
     *
     * Unlike [fallbackConfig], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _fallbackConfig(): JsonField<FallbackConfigReq> = body._fallbackConfig()

    /**
     * Returns the raw JSON value of [greeting].
     *
     * Unlike [greeting], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _greeting(): JsonField<String> = body._greeting()

    /**
     * Returns the raw JSON value of [insightSettings].
     *
     * Unlike [insightSettings], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _insightSettings(): JsonField<InsightSettings> = body._insightSettings()

    /**
     * Returns the raw JSON value of [instructions].
     *
     * Unlike [instructions], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _instructions(): JsonField<String> = body._instructions()

    /**
     * Returns the raw JSON value of [integrations].
     *
     * Unlike [integrations], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _integrations(): JsonField<List<AssistantIntegration>> = body._integrations()

    /**
     * Returns the raw JSON value of [interruptionSettings].
     *
     * Unlike [interruptionSettings], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _interruptionSettings(): JsonField<InferenceEmbeddingInterruptionSettings> =
        body._interruptionSettings()

    /**
     * Returns the raw JSON value of [llmApiKeyRef].
     *
     * Unlike [llmApiKeyRef], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _llmApiKeyRef(): JsonField<String> = body._llmApiKeyRef()

    /**
     * Returns the raw JSON value of [mcpServers].
     *
     * Unlike [mcpServers], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _mcpServers(): JsonField<List<AssistantMcpServer>> = body._mcpServers()

    /**
     * Returns the raw JSON value of [messagingSettings].
     *
     * Unlike [messagingSettings], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _messagingSettings(): JsonField<MessagingSettings> = body._messagingSettings()

    /**
     * Returns the raw JSON value of [model].
     *
     * Unlike [model], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _model(): JsonField<String> = body._model()

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _name(): JsonField<String> = body._name()

    /**
     * Returns the raw JSON value of [observabilitySettings].
     *
     * Unlike [observabilitySettings], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _observabilitySettings(): JsonField<ObservabilityReq> = body._observabilitySettings()

    /**
     * Returns the raw JSON value of [postConversationSettings].
     *
     * Unlike [postConversationSettings], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    fun _postConversationSettings(): JsonField<PostConversationSettingsReq> =
        body._postConversationSettings()

    /**
     * Returns the raw JSON value of [privacySettings].
     *
     * Unlike [privacySettings], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _privacySettings(): JsonField<PrivacySettings> = body._privacySettings()

    /**
     * Returns the raw JSON value of [tags].
     *
     * Unlike [tags], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _tags(): JsonField<List<String>> = body._tags()

    /**
     * Returns the raw JSON value of [telephonySettings].
     *
     * Unlike [telephonySettings], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _telephonySettings(): JsonField<TelephonySettings> = body._telephonySettings()

    /**
     * Returns the raw JSON value of [toolIds].
     *
     * Unlike [toolIds], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _toolIds(): JsonField<List<String>> = body._toolIds()

    /**
     * Returns the raw JSON value of [tools].
     *
     * Unlike [tools], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _tools(): JsonField<List<AssistantTool>> = body._tools()

    /**
     * Returns the raw JSON value of [transcription].
     *
     * Unlike [transcription], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _transcription(): JsonField<TranscriptionSettings> = body._transcription()

    /**
     * Returns the raw JSON value of [versionName].
     *
     * Unlike [versionName], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _versionName(): JsonField<String> = body._versionName()

    /**
     * Returns the raw JSON value of [voiceSettings].
     *
     * Unlike [voiceSettings], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _voiceSettings(): JsonField<InferenceEmbeddingVoiceSettings> = body._voiceSettings()

    /**
     * Returns the raw JSON value of [websocketSettings].
     *
     * Unlike [websocketSettings], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _websocketSettings(): JsonField<WebsocketSettings> = body._websocketSettings()

    /**
     * Returns the raw JSON value of [widgetSettings].
     *
     * Unlike [widgetSettings], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _widgetSettings(): JsonField<WidgetSettings> = body._widgetSettings()

    /**
     * Returns the raw JSON value of [promoteToMain].
     *
     * Unlike [promoteToMain], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _promoteToMain(): JsonField<Boolean> = body._promoteToMain()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): com.telnyx.sdk.core.http.Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic fun none(): AssistantUpdateParams = builder().build()

        /** Returns a mutable builder for constructing an instance of [AssistantUpdateParams]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [AssistantUpdateParams]. */
    class Builder internal constructor() {

        private var assistantId: String? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: com.telnyx.sdk.core.http.Headers.Builder =
            com.telnyx.sdk.core.http.Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(assistantUpdateParams: AssistantUpdateParams) = apply {
            assistantId = assistantUpdateParams.assistantId
            body = assistantUpdateParams.body.toBuilder()
            additionalHeaders = assistantUpdateParams.additionalHeaders.toBuilder()
            additionalQueryParams = assistantUpdateParams.additionalQueryParams.toBuilder()
        }

        fun assistantId(assistantId: String?) = apply { this.assistantId = assistantId }

        /** Alias for calling [Builder.assistantId] with `assistantId.orElse(null)`. */
        fun assistantId(assistantId: Optional<String>) = assistantId(assistantId.getOrNull())

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [a2aAgents]
         * - [avatarSettings]
         * - [conversationFlow]
         * - [delegationSettings]
         * - [description]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /**
         * A2A agents this assistant can delegate to. Tools are not stored here: at the start of
         * every conversation each agent's card is fetched and one tool is derived per skill the
         * card advertises, named `a2a_<name>_<skill_id>`. The following limits are not enforced
         * when the assistant is saved, and anything past them is dropped when the conversation
         * starts: 64 agents per assistant, 64 skills per card, 128 derived tools per assistant, and
         * a 6 second budget for all card fetches combined. An agent whose card cannot be fetched
         * costs the assistant that capability for the conversation; it does not fail the call. Omit
         * this field to leave the assistant's agents unchanged; send an empty array to remove them
         * all.
         */
        fun a2aAgents(a2aAgents: List<AssistantA2AAgent>) = apply { body.a2aAgents(a2aAgents) }

        /**
         * Sets [Builder.a2aAgents] to an arbitrary JSON value.
         *
         * You should usually call [Builder.a2aAgents] with a well-typed `List<AssistantA2AAgent>`
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun a2aAgents(a2aAgents: JsonField<List<AssistantA2AAgent>>) = apply {
            body.a2aAgents(a2aAgents)
        }

        /**
         * Adds a single [AssistantA2AAgent] to [a2aAgents].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addA2aAgent(a2aAgent: AssistantA2AAgent) = apply { body.addA2aAgent(a2aAgent) }

        /**
         * Configuration for the Telnyx open-source avatar provider. Use a stock avatar or an
         * organization-owned custom avatar returned by the Avatars API. Discover the available
         * stock catalog with GET /v2/ai/avatars and filter[avatar_type]=stock; follow
         * meta.total_pages to load every page. Set exactly one non-null background selector:
         * `background_id` for a preset, or `background_color` for a solid color. Omit the unused
         * selector or set it to null. Both set, neither set, or an invalid color returns HTTP 400.
         * Saved configurations return only the selected background field. The selected background
         * is composited behind the avatar across the full video frame before video encoding; it
         * applies when a new avatar session starts. Updating the saved configuration does not
         * change an active session.
         */
        fun avatarSettings(avatarSettings: AvatarSettingsRequest?) = apply {
            body.avatarSettings(avatarSettings)
        }

        /** Alias for calling [Builder.avatarSettings] with `avatarSettings.orElse(null)`. */
        fun avatarSettings(avatarSettings: Optional<AvatarSettingsRequest>) =
            avatarSettings(avatarSettings.getOrNull())

        /**
         * Sets [Builder.avatarSettings] to an arbitrary JSON value.
         *
         * You should usually call [Builder.avatarSettings] with a well-typed
         * [AvatarSettingsRequest] value instead. This method is primarily for setting the field to
         * an undocumented or not yet supported value.
         */
        fun avatarSettings(avatarSettings: JsonField<AvatarSettingsRequest>) = apply {
            body.avatarSettings(avatarSettings)
        }

        /**
         * Conversation flow as supplied by API clients (create / update).
         *
         * A directed graph of `FlowNodeReq` connected by `FlowEdge`s. Validation enforces unique
         * node/edge IDs, that `start_node_id` references a real node, and that every edge's
         * endpoints reference real nodes.
         */
        fun conversationFlow(conversationFlow: ConversationFlowReq) = apply {
            body.conversationFlow(conversationFlow)
        }

        /**
         * Sets [Builder.conversationFlow] to an arbitrary JSON value.
         *
         * You should usually call [Builder.conversationFlow] with a well-typed
         * [ConversationFlowReq] value instead. This method is primarily for setting the field to an
         * undocumented or not yet supported value.
         */
        fun conversationFlow(conversationFlow: JsonField<ConversationFlowReq>) = apply {
            body.conversationFlow(conversationFlow)
        }

        /**
         * Splits the conversation between a frontend model that talks to the caller and a backend
         * model that does the work. On the GPT-Live route the frontend model cannot call tools at
         * all — when it needs something done it raises a delegation and waits. On the chat
         * completion route the frontend keeps a single `delegate` tool that returns immediately, so
         * the conversation carries on while the backend works. Either way the backend's answer is
         * spoken as commentary or kept as silent context, depending on `speak_results`.
         */
        fun delegationSettings(delegationSettings: DelegationSettings) = apply {
            body.delegationSettings(delegationSettings)
        }

        /**
         * Sets [Builder.delegationSettings] to an arbitrary JSON value.
         *
         * You should usually call [Builder.delegationSettings] with a well-typed
         * [DelegationSettings] value instead. This method is primarily for setting the field to an
         * undocumented or not yet supported value.
         */
        fun delegationSettings(delegationSettings: JsonField<DelegationSettings>) = apply {
            body.delegationSettings(delegationSettings)
        }

        fun description(description: String) = apply { body.description(description) }

        /**
         * Sets [Builder.description] to an arbitrary JSON value.
         *
         * You should usually call [Builder.description] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun description(description: JsonField<String>) = apply { body.description(description) }

        /** Map of dynamic variables and their default values */
        fun dynamicVariables(dynamicVariables: UpdateAssistant.DynamicVariables) = apply {
            body.dynamicVariables(dynamicVariables)
        }

        /**
         * Sets [Builder.dynamicVariables] to an arbitrary JSON value.
         *
         * You should usually call [Builder.dynamicVariables] with a well-typed
         * [UpdateAssistant.DynamicVariables] value instead. This method is primarily for setting
         * the field to an undocumented or not yet supported value.
         */
        fun dynamicVariables(dynamicVariables: JsonField<UpdateAssistant.DynamicVariables>) =
            apply {
                body.dynamicVariables(dynamicVariables)
            }

        /**
         * Timeout in milliseconds for the dynamic variables webhook. Must be between 1 and 10000
         * ms. If the webhook does not respond within this timeout, the call proceeds with default
         * values. See the
         * [dynamic variables guide](https://developers.telnyx.com/docs/inference/ai-assistants/dynamic-variables).
         */
        fun dynamicVariablesWebhookTimeoutMs(dynamicVariablesWebhookTimeoutMs: Long) = apply {
            body.dynamicVariablesWebhookTimeoutMs(dynamicVariablesWebhookTimeoutMs)
        }

        /**
         * Sets [Builder.dynamicVariablesWebhookTimeoutMs] to an arbitrary JSON value.
         *
         * You should usually call [Builder.dynamicVariablesWebhookTimeoutMs] with a well-typed
         * [Long] value instead. This method is primarily for setting the field to an undocumented
         * or not yet supported value.
         */
        fun dynamicVariablesWebhookTimeoutMs(dynamicVariablesWebhookTimeoutMs: JsonField<Long>) =
            apply {
                body.dynamicVariablesWebhookTimeoutMs(dynamicVariablesWebhookTimeoutMs)
            }

        /**
         * If `dynamic_variables_webhook_url` is set, Telnyx sends a POST request to this URL at the
         * start of the conversation to resolve dynamic variables. **Gotcha:** the webhook response
         * must wrap variables under a top-level `dynamic_variables` object, e.g.
         * `{"dynamic_variables": {"customer_name": "Jane"}}`. Returning a flat object will be
         * ignored and variables will fall back to their defaults. See the
         * [dynamic variables guide](https://developers.telnyx.com/docs/inference/ai-assistants/dynamic-variables)
         * for the full request/response format and timeout behavior.
         */
        fun dynamicVariablesWebhookUrl(dynamicVariablesWebhookUrl: String) = apply {
            body.dynamicVariablesWebhookUrl(dynamicVariablesWebhookUrl)
        }

        /**
         * Sets [Builder.dynamicVariablesWebhookUrl] to an arbitrary JSON value.
         *
         * You should usually call [Builder.dynamicVariablesWebhookUrl] with a well-typed [String]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun dynamicVariablesWebhookUrl(dynamicVariablesWebhookUrl: JsonField<String>) = apply {
            body.dynamicVariablesWebhookUrl(dynamicVariablesWebhookUrl)
        }

        fun enabledFeatures(enabledFeatures: List<EnabledFeatures>) = apply {
            body.enabledFeatures(enabledFeatures)
        }

        /**
         * Sets [Builder.enabledFeatures] to an arbitrary JSON value.
         *
         * You should usually call [Builder.enabledFeatures] with a well-typed
         * `List<EnabledFeatures>` value instead. This method is primarily for setting the field to
         * an undocumented or not yet supported value.
         */
        fun enabledFeatures(enabledFeatures: JsonField<List<EnabledFeatures>>) = apply {
            body.enabledFeatures(enabledFeatures)
        }

        /**
         * Adds a single [EnabledFeatures] to [enabledFeatures].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addEnabledFeature(enabledFeature: EnabledFeatures) = apply {
            body.addEnabledFeature(enabledFeature)
        }

        fun externalLlm(externalLlm: ExternalLlmReq) = apply { body.externalLlm(externalLlm) }

        /**
         * Sets [Builder.externalLlm] to an arbitrary JSON value.
         *
         * You should usually call [Builder.externalLlm] with a well-typed [ExternalLlmReq] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun externalLlm(externalLlm: JsonField<ExternalLlmReq>) = apply {
            body.externalLlm(externalLlm)
        }

        fun fallbackConfig(fallbackConfig: FallbackConfigReq) = apply {
            body.fallbackConfig(fallbackConfig)
        }

        /**
         * Sets [Builder.fallbackConfig] to an arbitrary JSON value.
         *
         * You should usually call [Builder.fallbackConfig] with a well-typed [FallbackConfigReq]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun fallbackConfig(fallbackConfig: JsonField<FallbackConfigReq>) = apply {
            body.fallbackConfig(fallbackConfig)
        }

        /**
         * Text that the assistant will use to start the conversation. This may be templated with
         * [dynamic variables](https://developers.telnyx.com/docs/inference/ai-assistants/dynamic-variables).
         * Use an empty string to have the assistant wait for the user to speak first. Use the
         * special value `<assistant-speaks-first-with-model-generated-message>` to have the
         * assistant generate the greeting based on the system instructions.
         */
        fun greeting(greeting: String) = apply { body.greeting(greeting) }

        /**
         * Sets [Builder.greeting] to an arbitrary JSON value.
         *
         * You should usually call [Builder.greeting] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun greeting(greeting: JsonField<String>) = apply { body.greeting(greeting) }

        fun insightSettings(insightSettings: InsightSettings) = apply {
            body.insightSettings(insightSettings)
        }

        /**
         * Sets [Builder.insightSettings] to an arbitrary JSON value.
         *
         * You should usually call [Builder.insightSettings] with a well-typed [InsightSettings]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun insightSettings(insightSettings: JsonField<InsightSettings>) = apply {
            body.insightSettings(insightSettings)
        }

        /**
         * System instructions for the assistant. These may be templated with
         * [dynamic variables](https://developers.telnyx.com/docs/inference/ai-assistants/dynamic-variables)
         */
        fun instructions(instructions: String) = apply { body.instructions(instructions) }

        /**
         * Sets [Builder.instructions] to an arbitrary JSON value.
         *
         * You should usually call [Builder.instructions] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun instructions(instructions: JsonField<String>) = apply {
            body.instructions(instructions)
        }

        /**
         * Connected integrations attached to the assistant. The catalog of available integrations
         * is at `/ai/integrations`; the user's connected integrations are at
         * `/ai/integrations/connections`. Each item references a catalog integration by
         * `integration_id`.
         */
        fun integrations(integrations: List<AssistantIntegration>) = apply {
            body.integrations(integrations)
        }

        /**
         * Sets [Builder.integrations] to an arbitrary JSON value.
         *
         * You should usually call [Builder.integrations] with a well-typed
         * `List<AssistantIntegration>` value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
         */
        fun integrations(integrations: JsonField<List<AssistantIntegration>>) = apply {
            body.integrations(integrations)
        }

        /**
         * Adds a single [AssistantIntegration] to [integrations].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addIntegration(integration: AssistantIntegration) = apply {
            body.addIntegration(integration)
        }

        /**
         * Settings for interruptions and how the assistant decides the user has finished speaking.
         * These timings are most relevant when using non turn-taking transcription models. For
         * turn-taking models like `deepgram/flux`, end-of-turn behavior is controlled by the
         * transcription end-of-turn settings under `transcription.settings` (`eot_threshold`,
         * `eot_timeout_ms`, `eager_eot_threshold`).
         */
        fun interruptionSettings(interruptionSettings: InferenceEmbeddingInterruptionSettings) =
            apply {
                body.interruptionSettings(interruptionSettings)
            }

        /**
         * Sets [Builder.interruptionSettings] to an arbitrary JSON value.
         *
         * You should usually call [Builder.interruptionSettings] with a well-typed
         * [InferenceEmbeddingInterruptionSettings] value instead. This method is primarily for
         * setting the field to an undocumented or not yet supported value.
         */
        fun interruptionSettings(
            interruptionSettings: JsonField<InferenceEmbeddingInterruptionSettings>
        ) = apply { body.interruptionSettings(interruptionSettings) }

        /**
         * This is only needed when using third-party inference providers selected by `model`. The
         * `identifier` for an integration secret
         * [/v2/integration_secrets](https://developers.telnyx.com/api-reference/integration-secrets/create-a-secret)
         * that refers to your LLM provider's API key. For bring-your-own endpoint authentication,
         * use `external_llm.llm_api_key_ref` instead. Warning: Free plans are unlikely to work with
         * this integration.
         */
        fun llmApiKeyRef(llmApiKeyRef: String) = apply { body.llmApiKeyRef(llmApiKeyRef) }

        /**
         * Sets [Builder.llmApiKeyRef] to an arbitrary JSON value.
         *
         * You should usually call [Builder.llmApiKeyRef] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun llmApiKeyRef(llmApiKeyRef: JsonField<String>) = apply {
            body.llmApiKeyRef(llmApiKeyRef)
        }

        /**
         * MCP servers attached to the assistant. Create MCP servers with `/ai/mcp_servers`, then
         * reference them by `id` here.
         */
        fun mcpServers(mcpServers: List<AssistantMcpServer>) = apply { body.mcpServers(mcpServers) }

        /**
         * Sets [Builder.mcpServers] to an arbitrary JSON value.
         *
         * You should usually call [Builder.mcpServers] with a well-typed `List<AssistantMcpServer>`
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun mcpServers(mcpServers: JsonField<List<AssistantMcpServer>>) = apply {
            body.mcpServers(mcpServers)
        }

        /**
         * Adds a single [AssistantMcpServer] to [mcpServers].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addMcpServer(mcpServer: AssistantMcpServer) = apply { body.addMcpServer(mcpServer) }

        fun messagingSettings(messagingSettings: MessagingSettings) = apply {
            body.messagingSettings(messagingSettings)
        }

        /**
         * Sets [Builder.messagingSettings] to an arbitrary JSON value.
         *
         * You should usually call [Builder.messagingSettings] with a well-typed [MessagingSettings]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun messagingSettings(messagingSettings: JsonField<MessagingSettings>) = apply {
            body.messagingSettings(messagingSettings)
        }

        /**
         * ID of the model to use when `external_llm` is not set. You can use the
         * [Get models API](https://developers.telnyx.com/api-reference/openai-chat/get-available-models-openai-compatible)
         * to see available models. If `external_llm` is provided, the assistant uses `external_llm`
         * instead of this field. If neither `model` nor `external_llm` is provided, Telnyx applies
         * the default model.
         */
        fun model(model: String) = apply { body.model(model) }

        /**
         * Sets [Builder.model] to an arbitrary JSON value.
         *
         * You should usually call [Builder.model] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun model(model: JsonField<String>) = apply { body.model(model) }

        fun name(name: String) = apply { body.name(name) }

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<String>) = apply { body.name(name) }

        fun observabilitySettings(observabilitySettings: ObservabilityReq) = apply {
            body.observabilitySettings(observabilitySettings)
        }

        /**
         * Sets [Builder.observabilitySettings] to an arbitrary JSON value.
         *
         * You should usually call [Builder.observabilitySettings] with a well-typed
         * [ObservabilityReq] value instead. This method is primarily for setting the field to an
         * undocumented or not yet supported value.
         */
        fun observabilitySettings(observabilitySettings: JsonField<ObservabilityReq>) = apply {
            body.observabilitySettings(observabilitySettings)
        }

        /**
         * Configuration for post-conversation processing. When enabled, the assistant receives one
         * additional LLM turn after the conversation ends, allowing it to execute final tool calls
         * such as sending a summary or updating a record via webhook or function tools. Integration
         * and MCP server tools are not available post-conversation; call-control tools (e.g.
         * hangup, transfer) are also unavailable.
         */
        fun postConversationSettings(postConversationSettings: PostConversationSettingsReq) =
            apply {
                body.postConversationSettings(postConversationSettings)
            }

        /**
         * Sets [Builder.postConversationSettings] to an arbitrary JSON value.
         *
         * You should usually call [Builder.postConversationSettings] with a well-typed
         * [PostConversationSettingsReq] value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
         */
        fun postConversationSettings(
            postConversationSettings: JsonField<PostConversationSettingsReq>
        ) = apply { body.postConversationSettings(postConversationSettings) }

        fun privacySettings(privacySettings: PrivacySettings) = apply {
            body.privacySettings(privacySettings)
        }

        /**
         * Sets [Builder.privacySettings] to an arbitrary JSON value.
         *
         * You should usually call [Builder.privacySettings] with a well-typed [PrivacySettings]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun privacySettings(privacySettings: JsonField<PrivacySettings>) = apply {
            body.privacySettings(privacySettings)
        }

        /**
         * Tags associated with the assistant. Tags can also be managed with the assistant tag
         * endpoints.
         */
        fun tags(tags: List<String>) = apply { body.tags(tags) }

        /**
         * Sets [Builder.tags] to an arbitrary JSON value.
         *
         * You should usually call [Builder.tags] with a well-typed `List<String>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun tags(tags: JsonField<List<String>>) = apply { body.tags(tags) }

        /**
         * Adds a single [String] to [tags].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addTag(tag: String) = apply { body.addTag(tag) }

        fun telephonySettings(telephonySettings: TelephonySettings) = apply {
            body.telephonySettings(telephonySettings)
        }

        /**
         * Sets [Builder.telephonySettings] to an arbitrary JSON value.
         *
         * You should usually call [Builder.telephonySettings] with a well-typed [TelephonySettings]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun telephonySettings(telephonySettings: JsonField<TelephonySettings>) = apply {
            body.telephonySettings(telephonySettings)
        }

        /**
         * IDs of shared tools to attach to the assistant. New integrations should prefer `tool_ids`
         * over inline `tools`. On update, a sent `tool_ids` array fully replaces the assistant's
         * attached shared tools; omit the field to leave them unchanged. Single-instance tool types
         * are counted across inline `tools` and `tool_ids` combined, so attaching a shared tool of
         * such a type when an instance already exists returns HTTP 400 with error code 10015.
         */
        fun toolIds(toolIds: List<String>) = apply { body.toolIds(toolIds) }

        /**
         * Sets [Builder.toolIds] to an arbitrary JSON value.
         *
         * You should usually call [Builder.toolIds] with a well-typed `List<String>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun toolIds(toolIds: JsonField<List<String>>) = apply { body.toolIds(toolIds) }

        /**
         * Adds a single [String] to [toolIds].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addToolId(toolId: String) = apply { body.addToolId(toolId) }

        /**
         * Deprecated for new integrations. Inline tool definitions available to the assistant.
         * Prefer `tool_ids` to attach shared tools created with the AI Tools endpoints. On update,
         * a sent `tools` array fully replaces the assistant's inline tools; omit the field to leave
         * the inline tools unchanged. Each tool type except `function`, `webhook`, and
         * `client_side_tool` allows at most one instance per assistant, counted across inline
         * `tools` and shared `tool_ids` combined — sending a duplicate of such a type returns HTTP
         * 400 with error code 10015. Responses merge shared tools into `tools` with `shared: true`;
         * when updating, omit those tools from the `tools` array and manage them through `tool_ids`
         * instead.
         */
        fun tools(tools: List<AssistantTool>) = apply { body.tools(tools) }

        /**
         * Sets [Builder.tools] to an arbitrary JSON value.
         *
         * You should usually call [Builder.tools] with a well-typed `List<AssistantTool>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun tools(tools: JsonField<List<AssistantTool>>) = apply { body.tools(tools) }

        /**
         * Adds a single [AssistantTool] to [tools].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addTool(tool: AssistantTool) = apply { body.addTool(tool) }

        /** Alias for calling [addTool] with `AssistantTool.ofFunction(function)`. */
        fun addTool(function: AssistantTool.Function) = apply { body.addTool(function) }

        /**
         * Alias for calling [addTool] with the following:
         * ```java
         * AssistantTool.Function.builder()
         *     .function(function)
         *     .build()
         * ```
         */
        fun addFunctionTool(function: FunctionDefinition) = apply { body.addFunctionTool(function) }

        /** Alias for calling [addTool] with `AssistantTool.ofWebhook(webhook)`. */
        fun addTool(webhook: InferenceEmbeddingWebhookToolParams) = apply { body.addTool(webhook) }

        /**
         * Alias for calling [addTool] with the following:
         * ```java
         * InferenceEmbeddingWebhookToolParams.builder()
         *     .type(InferenceEmbeddingWebhookToolParams.Type.WEBHOOK)
         *     .webhook(webhook)
         *     .build()
         * ```
         */
        fun addWebhookTool(webhook: InferenceEmbeddingWebhookToolParams.Webhook) = apply {
            body.addWebhookTool(webhook)
        }

        /** Alias for calling [addTool] with `AssistantTool.ofClientSide(clientSide)`. */
        fun addTool(clientSide: AssistantTool.ClientSideTool) = apply { body.addTool(clientSide) }

        /**
         * Alias for calling [addTool] with the following:
         * ```java
         * AssistantTool.ClientSideTool.builder()
         *     .clientSideTool(clientSideTool)
         *     .build()
         * ```
         */
        fun addClientSideTool(clientSideTool: AssistantTool.ClientSideTool.InnerClientSideTool) =
            apply {
                body.addClientSideTool(clientSideTool)
            }

        /** Alias for calling [addTool] with `AssistantTool.ofRetrieval(retrieval)`. */
        fun addTool(retrieval: RetrievalTool) = apply { body.addTool(retrieval) }

        /**
         * Alias for calling [addTool] with the following:
         * ```java
         * RetrievalTool.builder()
         *     .type(RetrievalTool.Type.RETRIEVAL)
         *     .retrieval(retrieval)
         *     .build()
         * ```
         */
        fun addRetrievalTool(retrieval: BucketIds) = apply { body.addRetrievalTool(retrieval) }

        /** Alias for calling [addTool] with `AssistantTool.ofHandoff(handoff)`. */
        fun addTool(handoff: AssistantTool.HandoffTool) = apply { body.addTool(handoff) }

        /**
         * Alias for calling [addTool] with the following:
         * ```java
         * AssistantTool.HandoffTool.builder()
         *     .handoff(handoff)
         *     .build()
         * ```
         */
        fun addHandoffTool(handoff: AssistantTool.HandoffTool.Handoff) = apply {
            body.addHandoffTool(handoff)
        }

        /** Alias for calling [addTool] with `AssistantTool.ofHangup(hangup)`. */
        fun addTool(hangup: AssistantTool.Hangup) = apply { body.addTool(hangup) }

        /**
         * Alias for calling [addTool] with the following:
         * ```java
         * AssistantTool.Hangup.builder()
         *     .hangup(hangup)
         *     .build()
         * ```
         */
        fun addHangupTool(hangup: HangupToolParams) = apply { body.addHangupTool(hangup) }

        /** Alias for calling [addTool] with `AssistantTool.ofTransfer(transfer)`. */
        fun addTool(transfer: AssistantTool.Transfer) = apply { body.addTool(transfer) }

        /**
         * Alias for calling [addTool] with the following:
         * ```java
         * AssistantTool.Transfer.builder()
         *     .transfer(transfer)
         *     .build()
         * ```
         */
        fun addTransferTool(transfer: AssistantTool.Transfer.TransferConfig) = apply {
            body.addTransferTool(transfer)
        }

        /** Alias for calling [addTool] with `AssistantTool.ofInvite(invite)`. */
        fun addTool(invite: AssistantTool.Invite) = apply { body.addTool(invite) }

        /**
         * Alias for calling [addTool] with the following:
         * ```java
         * AssistantTool.Invite.builder()
         *     .invite(invite)
         *     .build()
         * ```
         */
        fun addInviteTool(invite: AssistantTool.Invite.InviteToolInviteConfig) = apply {
            body.addInviteTool(invite)
        }

        /** Alias for calling [addTool] with `AssistantTool.ofRefer(refer)`. */
        fun addTool(refer: AssistantTool.SipReferTool) = apply { body.addTool(refer) }

        /**
         * Alias for calling [addTool] with the following:
         * ```java
         * AssistantTool.SipReferTool.builder()
         *     .refer(refer)
         *     .build()
         * ```
         */
        fun addReferTool(refer: AssistantTool.SipReferTool.Refer) = apply {
            body.addReferTool(refer)
        }

        /** Alias for calling [addTool] with `AssistantTool.ofSendDtmf(sendDtmf)`. */
        fun addTool(sendDtmf: AssistantTool.DtmfTool) = apply { body.addTool(sendDtmf) }

        /**
         * Alias for calling [addTool] with the following:
         * ```java
         * AssistantTool.DtmfTool.builder()
         *     .sendDtmf(sendDtmf)
         *     .build()
         * ```
         */
        fun addSendDtmfTool(sendDtmf: AssistantTool.DtmfTool.SendDtmf) = apply {
            body.addSendDtmfTool(sendDtmf)
        }

        /** Alias for calling [addTool] with `AssistantTool.ofSendMessage(sendMessage)`. */
        fun addTool(sendMessage: AssistantTool.SendMessage) = apply { body.addTool(sendMessage) }

        /**
         * Alias for calling [addTool] with the following:
         * ```java
         * AssistantTool.SendMessage.builder()
         *     .sendMessage(sendMessage)
         *     .build()
         * ```
         */
        fun addSendMessageTool(sendMessage: AssistantTool.SendMessage.SendMessageConfig) = apply {
            body.addSendMessageTool(sendMessage)
        }

        /** Alias for calling [addTool] with `AssistantTool.ofSkipTurn(skipTurn)`. */
        fun addTool(skipTurn: AssistantTool.SkipTurn) = apply { body.addTool(skipTurn) }

        /**
         * Alias for calling [addTool] with the following:
         * ```java
         * AssistantTool.SkipTurn.builder()
         *     .skipTurn(skipTurn)
         *     .build()
         * ```
         */
        fun addSkipTurnTool(skipTurn: AssistantTool.SkipTurn.SkipTurnConfig) = apply {
            body.addSkipTurnTool(skipTurn)
        }

        /** Alias for calling [addTool] with `AssistantTool.ofVision(vision)`. */
        fun addTool(vision: AssistantTool.Vision) = apply { body.addTool(vision) }

        /** Alias for calling [addTool] with `AssistantTool.ofPay(pay)`. */
        fun addTool(pay: AssistantTool.Pay) = apply { body.addTool(pay) }

        /**
         * Alias for calling [addTool] with the following:
         * ```java
         * AssistantTool.Pay.builder()
         *     .pay(pay)
         *     .build()
         * ```
         */
        fun addPayTool(pay: PayToolParams) = apply { body.addPayTool(pay) }

        /**
         * Alias for calling [addTool] with
         * `AssistantTool.ofUpdateDynamicVariables(updateDynamicVariables)`.
         */
        fun addTool(updateDynamicVariables: AssistantTool.UpdateDynamicVariables) = apply {
            body.addTool(updateDynamicVariables)
        }

        /**
         * Alias for calling [addTool] with the following:
         * ```java
         * AssistantTool.UpdateDynamicVariables.builder()
         *     .updateDynamicVariables(updateDynamicVariables)
         *     .build()
         * ```
         */
        fun addUpdateDynamicVariablesTool(
            updateDynamicVariables: UpdateDynamicVariablesToolParams
        ) = apply { body.addUpdateDynamicVariablesTool(updateDynamicVariables) }

        fun transcription(transcription: TranscriptionSettings) = apply {
            body.transcription(transcription)
        }

        /**
         * Sets [Builder.transcription] to an arbitrary JSON value.
         *
         * You should usually call [Builder.transcription] with a well-typed [TranscriptionSettings]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun transcription(transcription: JsonField<TranscriptionSettings>) = apply {
            body.transcription(transcription)
        }

        /** Human-readable name for the assistant version. */
        fun versionName(versionName: String) = apply { body.versionName(versionName) }

        /**
         * Sets [Builder.versionName] to an arbitrary JSON value.
         *
         * You should usually call [Builder.versionName] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun versionName(versionName: JsonField<String>) = apply { body.versionName(versionName) }

        fun voiceSettings(voiceSettings: InferenceEmbeddingVoiceSettings) = apply {
            body.voiceSettings(voiceSettings)
        }

        /**
         * Sets [Builder.voiceSettings] to an arbitrary JSON value.
         *
         * You should usually call [Builder.voiceSettings] with a well-typed
         * [InferenceEmbeddingVoiceSettings] value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
         */
        fun voiceSettings(voiceSettings: JsonField<InferenceEmbeddingVoiceSettings>) = apply {
            body.voiceSettings(voiceSettings)
        }

        /**
         * Streams conversation and telephony events to a WebSocket server you host, and accepts
         * messages injected back into the conversation. Telnyx opens the connection as a client,
         * once per conversation. Delivery is best effort throughout: while the connection is down
         * events are dropped rather than queued, and no socket failure is ever allowed to affect
         * the call.
         */
        fun websocketSettings(websocketSettings: WebsocketSettings) = apply {
            body.websocketSettings(websocketSettings)
        }

        /**
         * Sets [Builder.websocketSettings] to an arbitrary JSON value.
         *
         * You should usually call [Builder.websocketSettings] with a well-typed [WebsocketSettings]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun websocketSettings(websocketSettings: JsonField<WebsocketSettings>) = apply {
            body.websocketSettings(websocketSettings)
        }

        /** Configuration settings for the assistant's web widget. */
        fun widgetSettings(widgetSettings: WidgetSettings) = apply {
            body.widgetSettings(widgetSettings)
        }

        /**
         * Sets [Builder.widgetSettings] to an arbitrary JSON value.
         *
         * You should usually call [Builder.widgetSettings] with a well-typed [WidgetSettings] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun widgetSettings(widgetSettings: JsonField<WidgetSettings>) = apply {
            body.widgetSettings(widgetSettings)
        }

        /**
         * Indicates whether the assistant should be promoted to the main version. Defaults to true.
         */
        fun promoteToMain(promoteToMain: Boolean) = apply { body.promoteToMain(promoteToMain) }

        /**
         * Sets [Builder.promoteToMain] to an arbitrary JSON value.
         *
         * You should usually call [Builder.promoteToMain] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun promoteToMain(promoteToMain: JsonField<Boolean>) = apply {
            body.promoteToMain(promoteToMain)
        }

        fun additionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) = apply {
            body.additionalProperties(additionalBodyProperties)
        }

        fun putAdditionalBodyProperty(key: String, value: JsonValue) = apply {
            body.putAdditionalProperty(key, value)
        }

        fun putAllAdditionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) =
            apply {
                body.putAllAdditionalProperties(additionalBodyProperties)
            }

        fun removeAdditionalBodyProperty(key: String) = apply { body.removeAdditionalProperty(key) }

        fun removeAllAdditionalBodyProperties(keys: Set<String>) = apply {
            body.removeAllAdditionalProperties(keys)
        }

        fun additionalHeaders(additionalHeaders: com.telnyx.sdk.core.http.Headers) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun additionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun putAdditionalHeader(name: String, value: String) = apply {
            additionalHeaders.put(name, value)
        }

        fun putAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.put(name, values)
        }

        fun putAllAdditionalHeaders(additionalHeaders: com.telnyx.sdk.core.http.Headers) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun replaceAdditionalHeaders(name: String, value: String) = apply {
            additionalHeaders.replace(name, value)
        }

        fun replaceAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.replace(name, values)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: com.telnyx.sdk.core.http.Headers) =
            apply {
                this.additionalHeaders.replaceAll(additionalHeaders)
            }

        fun replaceAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun removeAdditionalHeaders(name: String) = apply { additionalHeaders.remove(name) }

        fun removeAllAdditionalHeaders(names: Set<String>) = apply {
            additionalHeaders.removeAll(names)
        }

        fun additionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun additionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun putAdditionalQueryParam(key: String, value: String) = apply {
            additionalQueryParams.put(key, value)
        }

        fun putAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.put(key, values)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.putAll(additionalQueryParams)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.putAll(additionalQueryParams)
            }

        fun replaceAdditionalQueryParams(key: String, value: String) = apply {
            additionalQueryParams.replace(key, value)
        }

        fun replaceAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.replace(key, values)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.replaceAll(additionalQueryParams)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.replaceAll(additionalQueryParams)
            }

        fun removeAdditionalQueryParams(key: String) = apply { additionalQueryParams.remove(key) }

        fun removeAllAdditionalQueryParams(keys: Set<String>) = apply {
            additionalQueryParams.removeAll(keys)
        }

        /**
         * Returns an immutable instance of [AssistantUpdateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): AssistantUpdateParams =
            AssistantUpdateParams(
                assistantId,
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> assistantId ?: ""
            else -> ""
        }

    override fun _headers(): com.telnyx.sdk.core.http.Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val a2aAgents: JsonField<List<AssistantA2AAgent>>,
        private val avatarSettings: JsonField<AvatarSettingsRequest>,
        private val conversationFlow: JsonField<ConversationFlowReq>,
        private val delegationSettings: JsonField<DelegationSettings>,
        private val description: JsonField<String>,
        private val dynamicVariables: JsonField<UpdateAssistant.DynamicVariables>,
        private val dynamicVariablesWebhookTimeoutMs: JsonField<Long>,
        private val dynamicVariablesWebhookUrl: JsonField<String>,
        private val enabledFeatures: JsonField<List<EnabledFeatures>>,
        private val externalLlm: JsonField<ExternalLlmReq>,
        private val fallbackConfig: JsonField<FallbackConfigReq>,
        private val greeting: JsonField<String>,
        private val insightSettings: JsonField<InsightSettings>,
        private val instructions: JsonField<String>,
        private val integrations: JsonField<List<AssistantIntegration>>,
        private val interruptionSettings: JsonField<InferenceEmbeddingInterruptionSettings>,
        private val llmApiKeyRef: JsonField<String>,
        private val mcpServers: JsonField<List<AssistantMcpServer>>,
        private val messagingSettings: JsonField<MessagingSettings>,
        private val model: JsonField<String>,
        private val name: JsonField<String>,
        private val observabilitySettings: JsonField<ObservabilityReq>,
        private val postConversationSettings: JsonField<PostConversationSettingsReq>,
        private val privacySettings: JsonField<PrivacySettings>,
        private val tags: JsonField<List<String>>,
        private val telephonySettings: JsonField<TelephonySettings>,
        private val toolIds: JsonField<List<String>>,
        private val tools: JsonField<List<AssistantTool>>,
        private val transcription: JsonField<TranscriptionSettings>,
        private val versionName: JsonField<String>,
        private val voiceSettings: JsonField<InferenceEmbeddingVoiceSettings>,
        private val websocketSettings: JsonField<WebsocketSettings>,
        private val widgetSettings: JsonField<WidgetSettings>,
        private val promoteToMain: JsonField<Boolean>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("a2a_agents")
            @ExcludeMissing
            a2aAgents: JsonField<List<AssistantA2AAgent>> = JsonMissing.of(),
            @JsonProperty("avatar_settings")
            @ExcludeMissing
            avatarSettings: JsonField<AvatarSettingsRequest> = JsonMissing.of(),
            @JsonProperty("conversation_flow")
            @ExcludeMissing
            conversationFlow: JsonField<ConversationFlowReq> = JsonMissing.of(),
            @JsonProperty("delegation_settings")
            @ExcludeMissing
            delegationSettings: JsonField<DelegationSettings> = JsonMissing.of(),
            @JsonProperty("description")
            @ExcludeMissing
            description: JsonField<String> = JsonMissing.of(),
            @JsonProperty("dynamic_variables")
            @ExcludeMissing
            dynamicVariables: JsonField<UpdateAssistant.DynamicVariables> = JsonMissing.of(),
            @JsonProperty("dynamic_variables_webhook_timeout_ms")
            @ExcludeMissing
            dynamicVariablesWebhookTimeoutMs: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("dynamic_variables_webhook_url")
            @ExcludeMissing
            dynamicVariablesWebhookUrl: JsonField<String> = JsonMissing.of(),
            @JsonProperty("enabled_features")
            @ExcludeMissing
            enabledFeatures: JsonField<List<EnabledFeatures>> = JsonMissing.of(),
            @JsonProperty("external_llm")
            @ExcludeMissing
            externalLlm: JsonField<ExternalLlmReq> = JsonMissing.of(),
            @JsonProperty("fallback_config")
            @ExcludeMissing
            fallbackConfig: JsonField<FallbackConfigReq> = JsonMissing.of(),
            @JsonProperty("greeting")
            @ExcludeMissing
            greeting: JsonField<String> = JsonMissing.of(),
            @JsonProperty("insight_settings")
            @ExcludeMissing
            insightSettings: JsonField<InsightSettings> = JsonMissing.of(),
            @JsonProperty("instructions")
            @ExcludeMissing
            instructions: JsonField<String> = JsonMissing.of(),
            @JsonProperty("integrations")
            @ExcludeMissing
            integrations: JsonField<List<AssistantIntegration>> = JsonMissing.of(),
            @JsonProperty("interruption_settings")
            @ExcludeMissing
            interruptionSettings: JsonField<InferenceEmbeddingInterruptionSettings> =
                JsonMissing.of(),
            @JsonProperty("llm_api_key_ref")
            @ExcludeMissing
            llmApiKeyRef: JsonField<String> = JsonMissing.of(),
            @JsonProperty("mcp_servers")
            @ExcludeMissing
            mcpServers: JsonField<List<AssistantMcpServer>> = JsonMissing.of(),
            @JsonProperty("messaging_settings")
            @ExcludeMissing
            messagingSettings: JsonField<MessagingSettings> = JsonMissing.of(),
            @JsonProperty("model") @ExcludeMissing model: JsonField<String> = JsonMissing.of(),
            @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
            @JsonProperty("observability_settings")
            @ExcludeMissing
            observabilitySettings: JsonField<ObservabilityReq> = JsonMissing.of(),
            @JsonProperty("post_conversation_settings")
            @ExcludeMissing
            postConversationSettings: JsonField<PostConversationSettingsReq> = JsonMissing.of(),
            @JsonProperty("privacy_settings")
            @ExcludeMissing
            privacySettings: JsonField<PrivacySettings> = JsonMissing.of(),
            @JsonProperty("tags") @ExcludeMissing tags: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("telephony_settings")
            @ExcludeMissing
            telephonySettings: JsonField<TelephonySettings> = JsonMissing.of(),
            @JsonProperty("tool_ids")
            @ExcludeMissing
            toolIds: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("tools")
            @ExcludeMissing
            tools: JsonField<List<AssistantTool>> = JsonMissing.of(),
            @JsonProperty("transcription")
            @ExcludeMissing
            transcription: JsonField<TranscriptionSettings> = JsonMissing.of(),
            @JsonProperty("version_name")
            @ExcludeMissing
            versionName: JsonField<String> = JsonMissing.of(),
            @JsonProperty("voice_settings")
            @ExcludeMissing
            voiceSettings: JsonField<InferenceEmbeddingVoiceSettings> = JsonMissing.of(),
            @JsonProperty("websocket_settings")
            @ExcludeMissing
            websocketSettings: JsonField<WebsocketSettings> = JsonMissing.of(),
            @JsonProperty("widget_settings")
            @ExcludeMissing
            widgetSettings: JsonField<WidgetSettings> = JsonMissing.of(),
            @JsonProperty("promote_to_main")
            @ExcludeMissing
            promoteToMain: JsonField<Boolean> = JsonMissing.of(),
        ) : this(
            a2aAgents,
            avatarSettings,
            conversationFlow,
            delegationSettings,
            description,
            dynamicVariables,
            dynamicVariablesWebhookTimeoutMs,
            dynamicVariablesWebhookUrl,
            enabledFeatures,
            externalLlm,
            fallbackConfig,
            greeting,
            insightSettings,
            instructions,
            integrations,
            interruptionSettings,
            llmApiKeyRef,
            mcpServers,
            messagingSettings,
            model,
            name,
            observabilitySettings,
            postConversationSettings,
            privacySettings,
            tags,
            telephonySettings,
            toolIds,
            tools,
            transcription,
            versionName,
            voiceSettings,
            websocketSettings,
            widgetSettings,
            promoteToMain,
            mutableMapOf(),
        )

        fun toUpdateAssistant(): UpdateAssistant =
            UpdateAssistant.builder()
                .a2aAgents(a2aAgents)
                .avatarSettings(avatarSettings)
                .conversationFlow(conversationFlow)
                .delegationSettings(delegationSettings)
                .description(description)
                .dynamicVariables(dynamicVariables)
                .dynamicVariablesWebhookTimeoutMs(dynamicVariablesWebhookTimeoutMs)
                .dynamicVariablesWebhookUrl(dynamicVariablesWebhookUrl)
                .enabledFeatures(enabledFeatures)
                .externalLlm(externalLlm)
                .fallbackConfig(fallbackConfig)
                .greeting(greeting)
                .insightSettings(insightSettings)
                .instructions(instructions)
                .integrations(integrations)
                .interruptionSettings(interruptionSettings)
                .llmApiKeyRef(llmApiKeyRef)
                .mcpServers(mcpServers)
                .messagingSettings(messagingSettings)
                .model(model)
                .name(name)
                .observabilitySettings(observabilitySettings)
                .postConversationSettings(postConversationSettings)
                .privacySettings(privacySettings)
                .tags(tags)
                .telephonySettings(telephonySettings)
                .toolIds(toolIds)
                .tools(tools)
                .transcription(transcription)
                .versionName(versionName)
                .voiceSettings(voiceSettings)
                .websocketSettings(websocketSettings)
                .widgetSettings(widgetSettings)
                .build()

        /**
         * A2A agents this assistant can delegate to. Tools are not stored here: at the start of
         * every conversation each agent's card is fetched and one tool is derived per skill the
         * card advertises, named `a2a_<name>_<skill_id>`. The following limits are not enforced
         * when the assistant is saved, and anything past them is dropped when the conversation
         * starts: 64 agents per assistant, 64 skills per card, 128 derived tools per assistant, and
         * a 6 second budget for all card fetches combined. An agent whose card cannot be fetched
         * costs the assistant that capability for the conversation; it does not fail the call. Omit
         * this field to leave the assistant's agents unchanged; send an empty array to remove them
         * all.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun a2aAgents(): Optional<List<AssistantA2AAgent>> = a2aAgents.getOptional("a2a_agents")

        /**
         * Configuration for the Telnyx open-source avatar provider. Use a stock avatar or an
         * organization-owned custom avatar returned by the Avatars API. Discover the available
         * stock catalog with GET /v2/ai/avatars and filter[avatar_type]=stock; follow
         * meta.total_pages to load every page. Set exactly one non-null background selector:
         * `background_id` for a preset, or `background_color` for a solid color. Omit the unused
         * selector or set it to null. Both set, neither set, or an invalid color returns HTTP 400.
         * Saved configurations return only the selected background field. The selected background
         * is composited behind the avatar across the full video frame before video encoding; it
         * applies when a new avatar session starts. Updating the saved configuration does not
         * change an active session.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun avatarSettings(): Optional<AvatarSettingsRequest> =
            avatarSettings.getOptional("avatar_settings")

        /**
         * Conversation flow as supplied by API clients (create / update).
         *
         * A directed graph of `FlowNodeReq` connected by `FlowEdge`s. Validation enforces unique
         * node/edge IDs, that `start_node_id` references a real node, and that every edge's
         * endpoints reference real nodes.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun conversationFlow(): Optional<ConversationFlowReq> =
            conversationFlow.getOptional("conversation_flow")

        /**
         * Splits the conversation between a frontend model that talks to the caller and a backend
         * model that does the work. On the GPT-Live route the frontend model cannot call tools at
         * all — when it needs something done it raises a delegation and waits. On the chat
         * completion route the frontend keeps a single `delegate` tool that returns immediately, so
         * the conversation carries on while the backend works. Either way the backend's answer is
         * spoken as commentary or kept as silent context, depending on `speak_results`.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun delegationSettings(): Optional<DelegationSettings> =
            delegationSettings.getOptional("delegation_settings")

        /**
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun description(): Optional<String> = description.getOptional("description")

        /**
         * Map of dynamic variables and their default values
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun dynamicVariables(): Optional<UpdateAssistant.DynamicVariables> =
            dynamicVariables.getOptional("dynamic_variables")

        /**
         * Timeout in milliseconds for the dynamic variables webhook. Must be between 1 and 10000
         * ms. If the webhook does not respond within this timeout, the call proceeds with default
         * values. See the
         * [dynamic variables guide](https://developers.telnyx.com/docs/inference/ai-assistants/dynamic-variables).
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun dynamicVariablesWebhookTimeoutMs(): Optional<Long> =
            dynamicVariablesWebhookTimeoutMs.getOptional("dynamic_variables_webhook_timeout_ms")

        /**
         * If `dynamic_variables_webhook_url` is set, Telnyx sends a POST request to this URL at the
         * start of the conversation to resolve dynamic variables. **Gotcha:** the webhook response
         * must wrap variables under a top-level `dynamic_variables` object, e.g.
         * `{"dynamic_variables": {"customer_name": "Jane"}}`. Returning a flat object will be
         * ignored and variables will fall back to their defaults. See the
         * [dynamic variables guide](https://developers.telnyx.com/docs/inference/ai-assistants/dynamic-variables)
         * for the full request/response format and timeout behavior.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun dynamicVariablesWebhookUrl(): Optional<String> =
            dynamicVariablesWebhookUrl.getOptional("dynamic_variables_webhook_url")

        /**
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun enabledFeatures(): Optional<List<EnabledFeatures>> =
            enabledFeatures.getOptional("enabled_features")

        /**
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun externalLlm(): Optional<ExternalLlmReq> = externalLlm.getOptional("external_llm")

        /**
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun fallbackConfig(): Optional<FallbackConfigReq> =
            fallbackConfig.getOptional("fallback_config")

        /**
         * Text that the assistant will use to start the conversation. This may be templated with
         * [dynamic variables](https://developers.telnyx.com/docs/inference/ai-assistants/dynamic-variables).
         * Use an empty string to have the assistant wait for the user to speak first. Use the
         * special value `<assistant-speaks-first-with-model-generated-message>` to have the
         * assistant generate the greeting based on the system instructions.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun greeting(): Optional<String> = greeting.getOptional("greeting")

        /**
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun insightSettings(): Optional<InsightSettings> =
            insightSettings.getOptional("insight_settings")

        /**
         * System instructions for the assistant. These may be templated with
         * [dynamic variables](https://developers.telnyx.com/docs/inference/ai-assistants/dynamic-variables)
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun instructions(): Optional<String> = instructions.getOptional("instructions")

        /**
         * Connected integrations attached to the assistant. The catalog of available integrations
         * is at `/ai/integrations`; the user's connected integrations are at
         * `/ai/integrations/connections`. Each item references a catalog integration by
         * `integration_id`.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun integrations(): Optional<List<AssistantIntegration>> =
            integrations.getOptional("integrations")

        /**
         * Settings for interruptions and how the assistant decides the user has finished speaking.
         * These timings are most relevant when using non turn-taking transcription models. For
         * turn-taking models like `deepgram/flux`, end-of-turn behavior is controlled by the
         * transcription end-of-turn settings under `transcription.settings` (`eot_threshold`,
         * `eot_timeout_ms`, `eager_eot_threshold`).
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun interruptionSettings(): Optional<InferenceEmbeddingInterruptionSettings> =
            interruptionSettings.getOptional("interruption_settings")

        /**
         * This is only needed when using third-party inference providers selected by `model`. The
         * `identifier` for an integration secret
         * [/v2/integration_secrets](https://developers.telnyx.com/api-reference/integration-secrets/create-a-secret)
         * that refers to your LLM provider's API key. For bring-your-own endpoint authentication,
         * use `external_llm.llm_api_key_ref` instead. Warning: Free plans are unlikely to work with
         * this integration.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun llmApiKeyRef(): Optional<String> = llmApiKeyRef.getOptional("llm_api_key_ref")

        /**
         * MCP servers attached to the assistant. Create MCP servers with `/ai/mcp_servers`, then
         * reference them by `id` here.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun mcpServers(): Optional<List<AssistantMcpServer>> = mcpServers.getOptional("mcp_servers")

        /**
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun messagingSettings(): Optional<MessagingSettings> =
            messagingSettings.getOptional("messaging_settings")

        /**
         * ID of the model to use when `external_llm` is not set. You can use the
         * [Get models API](https://developers.telnyx.com/api-reference/openai-chat/get-available-models-openai-compatible)
         * to see available models. If `external_llm` is provided, the assistant uses `external_llm`
         * instead of this field. If neither `model` nor `external_llm` is provided, Telnyx applies
         * the default model.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun model(): Optional<String> = model.getOptional("model")

        /**
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun name(): Optional<String> = name.getOptional("name")

        /**
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun observabilitySettings(): Optional<ObservabilityReq> =
            observabilitySettings.getOptional("observability_settings")

        /**
         * Configuration for post-conversation processing. When enabled, the assistant receives one
         * additional LLM turn after the conversation ends, allowing it to execute final tool calls
         * such as sending a summary or updating a record via webhook or function tools. Integration
         * and MCP server tools are not available post-conversation; call-control tools (e.g.
         * hangup, transfer) are also unavailable.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun postConversationSettings(): Optional<PostConversationSettingsReq> =
            postConversationSettings.getOptional("post_conversation_settings")

        /**
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun privacySettings(): Optional<PrivacySettings> =
            privacySettings.getOptional("privacy_settings")

        /**
         * Tags associated with the assistant. Tags can also be managed with the assistant tag
         * endpoints.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun tags(): Optional<List<String>> = tags.getOptional("tags")

        /**
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun telephonySettings(): Optional<TelephonySettings> =
            telephonySettings.getOptional("telephony_settings")

        /**
         * IDs of shared tools to attach to the assistant. New integrations should prefer `tool_ids`
         * over inline `tools`. On update, a sent `tool_ids` array fully replaces the assistant's
         * attached shared tools; omit the field to leave them unchanged. Single-instance tool types
         * are counted across inline `tools` and `tool_ids` combined, so attaching a shared tool of
         * such a type when an instance already exists returns HTTP 400 with error code 10015.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun toolIds(): Optional<List<String>> = toolIds.getOptional("tool_ids")

        /**
         * Deprecated for new integrations. Inline tool definitions available to the assistant.
         * Prefer `tool_ids` to attach shared tools created with the AI Tools endpoints. On update,
         * a sent `tools` array fully replaces the assistant's inline tools; omit the field to leave
         * the inline tools unchanged. Each tool type except `function`, `webhook`, and
         * `client_side_tool` allows at most one instance per assistant, counted across inline
         * `tools` and shared `tool_ids` combined — sending a duplicate of such a type returns HTTP
         * 400 with error code 10015. Responses merge shared tools into `tools` with `shared: true`;
         * when updating, omit those tools from the `tools` array and manage them through `tool_ids`
         * instead.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun tools(): Optional<List<AssistantTool>> = tools.getOptional("tools")

        /**
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun transcription(): Optional<TranscriptionSettings> =
            transcription.getOptional("transcription")

        /**
         * Human-readable name for the assistant version.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun versionName(): Optional<String> = versionName.getOptional("version_name")

        /**
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun voiceSettings(): Optional<InferenceEmbeddingVoiceSettings> =
            voiceSettings.getOptional("voice_settings")

        /**
         * Streams conversation and telephony events to a WebSocket server you host, and accepts
         * messages injected back into the conversation. Telnyx opens the connection as a client,
         * once per conversation. Delivery is best effort throughout: while the connection is down
         * events are dropped rather than queued, and no socket failure is ever allowed to affect
         * the call.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun websocketSettings(): Optional<WebsocketSettings> =
            websocketSettings.getOptional("websocket_settings")

        /**
         * Configuration settings for the assistant's web widget.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun widgetSettings(): Optional<WidgetSettings> =
            widgetSettings.getOptional("widget_settings")

        /**
         * Indicates whether the assistant should be promoted to the main version. Defaults to true.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun promoteToMain(): Optional<Boolean> = promoteToMain.getOptional("promote_to_main")

        /**
         * Returns the raw JSON value of [a2aAgents].
         *
         * Unlike [a2aAgents], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("a2a_agents")
        @ExcludeMissing
        fun _a2aAgents(): JsonField<List<AssistantA2AAgent>> = a2aAgents

        /**
         * Returns the raw JSON value of [avatarSettings].
         *
         * Unlike [avatarSettings], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("avatar_settings")
        @ExcludeMissing
        fun _avatarSettings(): JsonField<AvatarSettingsRequest> = avatarSettings

        /**
         * Returns the raw JSON value of [conversationFlow].
         *
         * Unlike [conversationFlow], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("conversation_flow")
        @ExcludeMissing
        fun _conversationFlow(): JsonField<ConversationFlowReq> = conversationFlow

        /**
         * Returns the raw JSON value of [delegationSettings].
         *
         * Unlike [delegationSettings], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("delegation_settings")
        @ExcludeMissing
        fun _delegationSettings(): JsonField<DelegationSettings> = delegationSettings

        /**
         * Returns the raw JSON value of [description].
         *
         * Unlike [description], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("description")
        @ExcludeMissing
        fun _description(): JsonField<String> = description

        /**
         * Returns the raw JSON value of [dynamicVariables].
         *
         * Unlike [dynamicVariables], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("dynamic_variables")
        @ExcludeMissing
        fun _dynamicVariables(): JsonField<UpdateAssistant.DynamicVariables> = dynamicVariables

        /**
         * Returns the raw JSON value of [dynamicVariablesWebhookTimeoutMs].
         *
         * Unlike [dynamicVariablesWebhookTimeoutMs], this method doesn't throw if the JSON field
         * has an unexpected type.
         */
        @JsonProperty("dynamic_variables_webhook_timeout_ms")
        @ExcludeMissing
        fun _dynamicVariablesWebhookTimeoutMs(): JsonField<Long> = dynamicVariablesWebhookTimeoutMs

        /**
         * Returns the raw JSON value of [dynamicVariablesWebhookUrl].
         *
         * Unlike [dynamicVariablesWebhookUrl], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("dynamic_variables_webhook_url")
        @ExcludeMissing
        fun _dynamicVariablesWebhookUrl(): JsonField<String> = dynamicVariablesWebhookUrl

        /**
         * Returns the raw JSON value of [enabledFeatures].
         *
         * Unlike [enabledFeatures], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("enabled_features")
        @ExcludeMissing
        fun _enabledFeatures(): JsonField<List<EnabledFeatures>> = enabledFeatures

        /**
         * Returns the raw JSON value of [externalLlm].
         *
         * Unlike [externalLlm], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("external_llm")
        @ExcludeMissing
        fun _externalLlm(): JsonField<ExternalLlmReq> = externalLlm

        /**
         * Returns the raw JSON value of [fallbackConfig].
         *
         * Unlike [fallbackConfig], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("fallback_config")
        @ExcludeMissing
        fun _fallbackConfig(): JsonField<FallbackConfigReq> = fallbackConfig

        /**
         * Returns the raw JSON value of [greeting].
         *
         * Unlike [greeting], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("greeting") @ExcludeMissing fun _greeting(): JsonField<String> = greeting

        /**
         * Returns the raw JSON value of [insightSettings].
         *
         * Unlike [insightSettings], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("insight_settings")
        @ExcludeMissing
        fun _insightSettings(): JsonField<InsightSettings> = insightSettings

        /**
         * Returns the raw JSON value of [instructions].
         *
         * Unlike [instructions], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("instructions")
        @ExcludeMissing
        fun _instructions(): JsonField<String> = instructions

        /**
         * Returns the raw JSON value of [integrations].
         *
         * Unlike [integrations], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("integrations")
        @ExcludeMissing
        fun _integrations(): JsonField<List<AssistantIntegration>> = integrations

        /**
         * Returns the raw JSON value of [interruptionSettings].
         *
         * Unlike [interruptionSettings], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("interruption_settings")
        @ExcludeMissing
        fun _interruptionSettings(): JsonField<InferenceEmbeddingInterruptionSettings> =
            interruptionSettings

        /**
         * Returns the raw JSON value of [llmApiKeyRef].
         *
         * Unlike [llmApiKeyRef], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("llm_api_key_ref")
        @ExcludeMissing
        fun _llmApiKeyRef(): JsonField<String> = llmApiKeyRef

        /**
         * Returns the raw JSON value of [mcpServers].
         *
         * Unlike [mcpServers], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("mcp_servers")
        @ExcludeMissing
        fun _mcpServers(): JsonField<List<AssistantMcpServer>> = mcpServers

        /**
         * Returns the raw JSON value of [messagingSettings].
         *
         * Unlike [messagingSettings], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("messaging_settings")
        @ExcludeMissing
        fun _messagingSettings(): JsonField<MessagingSettings> = messagingSettings

        /**
         * Returns the raw JSON value of [model].
         *
         * Unlike [model], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("model") @ExcludeMissing fun _model(): JsonField<String> = model

        /**
         * Returns the raw JSON value of [name].
         *
         * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

        /**
         * Returns the raw JSON value of [observabilitySettings].
         *
         * Unlike [observabilitySettings], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("observability_settings")
        @ExcludeMissing
        fun _observabilitySettings(): JsonField<ObservabilityReq> = observabilitySettings

        /**
         * Returns the raw JSON value of [postConversationSettings].
         *
         * Unlike [postConversationSettings], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("post_conversation_settings")
        @ExcludeMissing
        fun _postConversationSettings(): JsonField<PostConversationSettingsReq> =
            postConversationSettings

        /**
         * Returns the raw JSON value of [privacySettings].
         *
         * Unlike [privacySettings], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("privacy_settings")
        @ExcludeMissing
        fun _privacySettings(): JsonField<PrivacySettings> = privacySettings

        /**
         * Returns the raw JSON value of [tags].
         *
         * Unlike [tags], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("tags") @ExcludeMissing fun _tags(): JsonField<List<String>> = tags

        /**
         * Returns the raw JSON value of [telephonySettings].
         *
         * Unlike [telephonySettings], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("telephony_settings")
        @ExcludeMissing
        fun _telephonySettings(): JsonField<TelephonySettings> = telephonySettings

        /**
         * Returns the raw JSON value of [toolIds].
         *
         * Unlike [toolIds], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("tool_ids") @ExcludeMissing fun _toolIds(): JsonField<List<String>> = toolIds

        /**
         * Returns the raw JSON value of [tools].
         *
         * Unlike [tools], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("tools") @ExcludeMissing fun _tools(): JsonField<List<AssistantTool>> = tools

        /**
         * Returns the raw JSON value of [transcription].
         *
         * Unlike [transcription], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("transcription")
        @ExcludeMissing
        fun _transcription(): JsonField<TranscriptionSettings> = transcription

        /**
         * Returns the raw JSON value of [versionName].
         *
         * Unlike [versionName], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("version_name")
        @ExcludeMissing
        fun _versionName(): JsonField<String> = versionName

        /**
         * Returns the raw JSON value of [voiceSettings].
         *
         * Unlike [voiceSettings], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("voice_settings")
        @ExcludeMissing
        fun _voiceSettings(): JsonField<InferenceEmbeddingVoiceSettings> = voiceSettings

        /**
         * Returns the raw JSON value of [websocketSettings].
         *
         * Unlike [websocketSettings], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("websocket_settings")
        @ExcludeMissing
        fun _websocketSettings(): JsonField<WebsocketSettings> = websocketSettings

        /**
         * Returns the raw JSON value of [widgetSettings].
         *
         * Unlike [widgetSettings], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("widget_settings")
        @ExcludeMissing
        fun _widgetSettings(): JsonField<WidgetSettings> = widgetSettings

        /**
         * Returns the raw JSON value of [promoteToMain].
         *
         * Unlike [promoteToMain], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("promote_to_main")
        @ExcludeMissing
        fun _promoteToMain(): JsonField<Boolean> = promoteToMain

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        fun toBuilder() = Builder().from(this)

        companion object {

            /** Returns a mutable builder for constructing an instance of [Body]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var a2aAgents: JsonField<MutableList<AssistantA2AAgent>>? = null
            private var avatarSettings: JsonField<AvatarSettingsRequest> = JsonMissing.of()
            private var conversationFlow: JsonField<ConversationFlowReq> = JsonMissing.of()
            private var delegationSettings: JsonField<DelegationSettings> = JsonMissing.of()
            private var description: JsonField<String> = JsonMissing.of()
            private var dynamicVariables: JsonField<UpdateAssistant.DynamicVariables> =
                JsonMissing.of()
            private var dynamicVariablesWebhookTimeoutMs: JsonField<Long> = JsonMissing.of()
            private var dynamicVariablesWebhookUrl: JsonField<String> = JsonMissing.of()
            private var enabledFeatures: JsonField<MutableList<EnabledFeatures>>? = null
            private var externalLlm: JsonField<ExternalLlmReq> = JsonMissing.of()
            private var fallbackConfig: JsonField<FallbackConfigReq> = JsonMissing.of()
            private var greeting: JsonField<String> = JsonMissing.of()
            private var insightSettings: JsonField<InsightSettings> = JsonMissing.of()
            private var instructions: JsonField<String> = JsonMissing.of()
            private var integrations: JsonField<MutableList<AssistantIntegration>>? = null
            private var interruptionSettings: JsonField<InferenceEmbeddingInterruptionSettings> =
                JsonMissing.of()
            private var llmApiKeyRef: JsonField<String> = JsonMissing.of()
            private var mcpServers: JsonField<MutableList<AssistantMcpServer>>? = null
            private var messagingSettings: JsonField<MessagingSettings> = JsonMissing.of()
            private var model: JsonField<String> = JsonMissing.of()
            private var name: JsonField<String> = JsonMissing.of()
            private var observabilitySettings: JsonField<ObservabilityReq> = JsonMissing.of()
            private var postConversationSettings: JsonField<PostConversationSettingsReq> =
                JsonMissing.of()
            private var privacySettings: JsonField<PrivacySettings> = JsonMissing.of()
            private var tags: JsonField<MutableList<String>>? = null
            private var telephonySettings: JsonField<TelephonySettings> = JsonMissing.of()
            private var toolIds: JsonField<MutableList<String>>? = null
            private var tools: JsonField<MutableList<AssistantTool>>? = null
            private var transcription: JsonField<TranscriptionSettings> = JsonMissing.of()
            private var versionName: JsonField<String> = JsonMissing.of()
            private var voiceSettings: JsonField<InferenceEmbeddingVoiceSettings> = JsonMissing.of()
            private var websocketSettings: JsonField<WebsocketSettings> = JsonMissing.of()
            private var widgetSettings: JsonField<WidgetSettings> = JsonMissing.of()
            private var promoteToMain: JsonField<Boolean> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                a2aAgents = body.a2aAgents.map { it.toMutableList() }
                avatarSettings = body.avatarSettings
                conversationFlow = body.conversationFlow
                delegationSettings = body.delegationSettings
                description = body.description
                dynamicVariables = body.dynamicVariables
                dynamicVariablesWebhookTimeoutMs = body.dynamicVariablesWebhookTimeoutMs
                dynamicVariablesWebhookUrl = body.dynamicVariablesWebhookUrl
                enabledFeatures = body.enabledFeatures.map { it.toMutableList() }
                externalLlm = body.externalLlm
                fallbackConfig = body.fallbackConfig
                greeting = body.greeting
                insightSettings = body.insightSettings
                instructions = body.instructions
                integrations = body.integrations.map { it.toMutableList() }
                interruptionSettings = body.interruptionSettings
                llmApiKeyRef = body.llmApiKeyRef
                mcpServers = body.mcpServers.map { it.toMutableList() }
                messagingSettings = body.messagingSettings
                model = body.model
                name = body.name
                observabilitySettings = body.observabilitySettings
                postConversationSettings = body.postConversationSettings
                privacySettings = body.privacySettings
                tags = body.tags.map { it.toMutableList() }
                telephonySettings = body.telephonySettings
                toolIds = body.toolIds.map { it.toMutableList() }
                tools = body.tools.map { it.toMutableList() }
                transcription = body.transcription
                versionName = body.versionName
                voiceSettings = body.voiceSettings
                websocketSettings = body.websocketSettings
                widgetSettings = body.widgetSettings
                promoteToMain = body.promoteToMain
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /**
             * A2A agents this assistant can delegate to. Tools are not stored here: at the start of
             * every conversation each agent's card is fetched and one tool is derived per skill the
             * card advertises, named `a2a_<name>_<skill_id>`. The following limits are not enforced
             * when the assistant is saved, and anything past them is dropped when the conversation
             * starts: 64 agents per assistant, 64 skills per card, 128 derived tools per assistant,
             * and a 6 second budget for all card fetches combined. An agent whose card cannot be
             * fetched costs the assistant that capability for the conversation; it does not fail
             * the call. Omit this field to leave the assistant's agents unchanged; send an empty
             * array to remove them all.
             */
            fun a2aAgents(a2aAgents: List<AssistantA2AAgent>) = a2aAgents(JsonField.of(a2aAgents))

            /**
             * Sets [Builder.a2aAgents] to an arbitrary JSON value.
             *
             * You should usually call [Builder.a2aAgents] with a well-typed
             * `List<AssistantA2AAgent>` value instead. This method is primarily for setting the
             * field to an undocumented or not yet supported value.
             */
            fun a2aAgents(a2aAgents: JsonField<List<AssistantA2AAgent>>) = apply {
                this.a2aAgents = a2aAgents.map { it.toMutableList() }
            }

            /**
             * Adds a single [AssistantA2AAgent] to [a2aAgents].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addA2aAgent(a2aAgent: AssistantA2AAgent) = apply {
                a2aAgents =
                    (a2aAgents ?: JsonField.of(mutableListOf())).also {
                        checkKnown("a2aAgents", it).add(a2aAgent)
                    }
            }

            /**
             * Configuration for the Telnyx open-source avatar provider. Use a stock avatar or an
             * organization-owned custom avatar returned by the Avatars API. Discover the available
             * stock catalog with GET /v2/ai/avatars and filter[avatar_type]=stock; follow
             * meta.total_pages to load every page. Set exactly one non-null background selector:
             * `background_id` for a preset, or `background_color` for a solid color. Omit the
             * unused selector or set it to null. Both set, neither set, or an invalid color returns
             * HTTP 400. Saved configurations return only the selected background field. The
             * selected background is composited behind the avatar across the full video frame
             * before video encoding; it applies when a new avatar session starts. Updating the
             * saved configuration does not change an active session.
             */
            fun avatarSettings(avatarSettings: AvatarSettingsRequest?) =
                avatarSettings(JsonField.ofNullable(avatarSettings))

            /** Alias for calling [Builder.avatarSettings] with `avatarSettings.orElse(null)`. */
            fun avatarSettings(avatarSettings: Optional<AvatarSettingsRequest>) =
                avatarSettings(avatarSettings.getOrNull())

            /**
             * Sets [Builder.avatarSettings] to an arbitrary JSON value.
             *
             * You should usually call [Builder.avatarSettings] with a well-typed
             * [AvatarSettingsRequest] value instead. This method is primarily for setting the field
             * to an undocumented or not yet supported value.
             */
            fun avatarSettings(avatarSettings: JsonField<AvatarSettingsRequest>) = apply {
                this.avatarSettings = avatarSettings
            }

            /**
             * Conversation flow as supplied by API clients (create / update).
             *
             * A directed graph of `FlowNodeReq` connected by `FlowEdge`s. Validation enforces
             * unique node/edge IDs, that `start_node_id` references a real node, and that every
             * edge's endpoints reference real nodes.
             */
            fun conversationFlow(conversationFlow: ConversationFlowReq) =
                conversationFlow(JsonField.of(conversationFlow))

            /**
             * Sets [Builder.conversationFlow] to an arbitrary JSON value.
             *
             * You should usually call [Builder.conversationFlow] with a well-typed
             * [ConversationFlowReq] value instead. This method is primarily for setting the field
             * to an undocumented or not yet supported value.
             */
            fun conversationFlow(conversationFlow: JsonField<ConversationFlowReq>) = apply {
                this.conversationFlow = conversationFlow
            }

            /**
             * Splits the conversation between a frontend model that talks to the caller and a
             * backend model that does the work. On the GPT-Live route the frontend model cannot
             * call tools at all — when it needs something done it raises a delegation and waits. On
             * the chat completion route the frontend keeps a single `delegate` tool that returns
             * immediately, so the conversation carries on while the backend works. Either way the
             * backend's answer is spoken as commentary or kept as silent context, depending on
             * `speak_results`.
             */
            fun delegationSettings(delegationSettings: DelegationSettings) =
                delegationSettings(JsonField.of(delegationSettings))

            /**
             * Sets [Builder.delegationSettings] to an arbitrary JSON value.
             *
             * You should usually call [Builder.delegationSettings] with a well-typed
             * [DelegationSettings] value instead. This method is primarily for setting the field to
             * an undocumented or not yet supported value.
             */
            fun delegationSettings(delegationSettings: JsonField<DelegationSettings>) = apply {
                this.delegationSettings = delegationSettings
            }

            fun description(description: String) = description(JsonField.of(description))

            /**
             * Sets [Builder.description] to an arbitrary JSON value.
             *
             * You should usually call [Builder.description] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun description(description: JsonField<String>) = apply {
                this.description = description
            }

            /** Map of dynamic variables and their default values */
            fun dynamicVariables(dynamicVariables: UpdateAssistant.DynamicVariables) =
                dynamicVariables(JsonField.of(dynamicVariables))

            /**
             * Sets [Builder.dynamicVariables] to an arbitrary JSON value.
             *
             * You should usually call [Builder.dynamicVariables] with a well-typed
             * [UpdateAssistant.DynamicVariables] value instead. This method is primarily for
             * setting the field to an undocumented or not yet supported value.
             */
            fun dynamicVariables(dynamicVariables: JsonField<UpdateAssistant.DynamicVariables>) =
                apply {
                    this.dynamicVariables = dynamicVariables
                }

            /**
             * Timeout in milliseconds for the dynamic variables webhook. Must be between 1 and
             * 10000 ms. If the webhook does not respond within this timeout, the call proceeds with
             * default values. See the
             * [dynamic variables guide](https://developers.telnyx.com/docs/inference/ai-assistants/dynamic-variables).
             */
            fun dynamicVariablesWebhookTimeoutMs(dynamicVariablesWebhookTimeoutMs: Long) =
                dynamicVariablesWebhookTimeoutMs(JsonField.of(dynamicVariablesWebhookTimeoutMs))

            /**
             * Sets [Builder.dynamicVariablesWebhookTimeoutMs] to an arbitrary JSON value.
             *
             * You should usually call [Builder.dynamicVariablesWebhookTimeoutMs] with a well-typed
             * [Long] value instead. This method is primarily for setting the field to an
             * undocumented or not yet supported value.
             */
            fun dynamicVariablesWebhookTimeoutMs(
                dynamicVariablesWebhookTimeoutMs: JsonField<Long>
            ) = apply { this.dynamicVariablesWebhookTimeoutMs = dynamicVariablesWebhookTimeoutMs }

            /**
             * If `dynamic_variables_webhook_url` is set, Telnyx sends a POST request to this URL at
             * the start of the conversation to resolve dynamic variables. **Gotcha:** the webhook
             * response must wrap variables under a top-level `dynamic_variables` object, e.g.
             * `{"dynamic_variables": {"customer_name": "Jane"}}`. Returning a flat object will be
             * ignored and variables will fall back to their defaults. See the
             * [dynamic variables guide](https://developers.telnyx.com/docs/inference/ai-assistants/dynamic-variables)
             * for the full request/response format and timeout behavior.
             */
            fun dynamicVariablesWebhookUrl(dynamicVariablesWebhookUrl: String) =
                dynamicVariablesWebhookUrl(JsonField.of(dynamicVariablesWebhookUrl))

            /**
             * Sets [Builder.dynamicVariablesWebhookUrl] to an arbitrary JSON value.
             *
             * You should usually call [Builder.dynamicVariablesWebhookUrl] with a well-typed
             * [String] value instead. This method is primarily for setting the field to an
             * undocumented or not yet supported value.
             */
            fun dynamicVariablesWebhookUrl(dynamicVariablesWebhookUrl: JsonField<String>) = apply {
                this.dynamicVariablesWebhookUrl = dynamicVariablesWebhookUrl
            }

            fun enabledFeatures(enabledFeatures: List<EnabledFeatures>) =
                enabledFeatures(JsonField.of(enabledFeatures))

            /**
             * Sets [Builder.enabledFeatures] to an arbitrary JSON value.
             *
             * You should usually call [Builder.enabledFeatures] with a well-typed
             * `List<EnabledFeatures>` value instead. This method is primarily for setting the field
             * to an undocumented or not yet supported value.
             */
            fun enabledFeatures(enabledFeatures: JsonField<List<EnabledFeatures>>) = apply {
                this.enabledFeatures = enabledFeatures.map { it.toMutableList() }
            }

            /**
             * Adds a single [EnabledFeatures] to [enabledFeatures].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addEnabledFeature(enabledFeature: EnabledFeatures) = apply {
                enabledFeatures =
                    (enabledFeatures ?: JsonField.of(mutableListOf())).also {
                        checkKnown("enabledFeatures", it).add(enabledFeature)
                    }
            }

            fun externalLlm(externalLlm: ExternalLlmReq) = externalLlm(JsonField.of(externalLlm))

            /**
             * Sets [Builder.externalLlm] to an arbitrary JSON value.
             *
             * You should usually call [Builder.externalLlm] with a well-typed [ExternalLlmReq]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun externalLlm(externalLlm: JsonField<ExternalLlmReq>) = apply {
                this.externalLlm = externalLlm
            }

            fun fallbackConfig(fallbackConfig: FallbackConfigReq) =
                fallbackConfig(JsonField.of(fallbackConfig))

            /**
             * Sets [Builder.fallbackConfig] to an arbitrary JSON value.
             *
             * You should usually call [Builder.fallbackConfig] with a well-typed
             * [FallbackConfigReq] value instead. This method is primarily for setting the field to
             * an undocumented or not yet supported value.
             */
            fun fallbackConfig(fallbackConfig: JsonField<FallbackConfigReq>) = apply {
                this.fallbackConfig = fallbackConfig
            }

            /**
             * Text that the assistant will use to start the conversation. This may be templated
             * with
             * [dynamic variables](https://developers.telnyx.com/docs/inference/ai-assistants/dynamic-variables).
             * Use an empty string to have the assistant wait for the user to speak first. Use the
             * special value `<assistant-speaks-first-with-model-generated-message>` to have the
             * assistant generate the greeting based on the system instructions.
             */
            fun greeting(greeting: String) = greeting(JsonField.of(greeting))

            /**
             * Sets [Builder.greeting] to an arbitrary JSON value.
             *
             * You should usually call [Builder.greeting] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun greeting(greeting: JsonField<String>) = apply { this.greeting = greeting }

            fun insightSettings(insightSettings: InsightSettings) =
                insightSettings(JsonField.of(insightSettings))

            /**
             * Sets [Builder.insightSettings] to an arbitrary JSON value.
             *
             * You should usually call [Builder.insightSettings] with a well-typed [InsightSettings]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun insightSettings(insightSettings: JsonField<InsightSettings>) = apply {
                this.insightSettings = insightSettings
            }

            /**
             * System instructions for the assistant. These may be templated with
             * [dynamic variables](https://developers.telnyx.com/docs/inference/ai-assistants/dynamic-variables)
             */
            fun instructions(instructions: String) = instructions(JsonField.of(instructions))

            /**
             * Sets [Builder.instructions] to an arbitrary JSON value.
             *
             * You should usually call [Builder.instructions] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun instructions(instructions: JsonField<String>) = apply {
                this.instructions = instructions
            }

            /**
             * Connected integrations attached to the assistant. The catalog of available
             * integrations is at `/ai/integrations`; the user's connected integrations are at
             * `/ai/integrations/connections`. Each item references a catalog integration by
             * `integration_id`.
             */
            fun integrations(integrations: List<AssistantIntegration>) =
                integrations(JsonField.of(integrations))

            /**
             * Sets [Builder.integrations] to an arbitrary JSON value.
             *
             * You should usually call [Builder.integrations] with a well-typed
             * `List<AssistantIntegration>` value instead. This method is primarily for setting the
             * field to an undocumented or not yet supported value.
             */
            fun integrations(integrations: JsonField<List<AssistantIntegration>>) = apply {
                this.integrations = integrations.map { it.toMutableList() }
            }

            /**
             * Adds a single [AssistantIntegration] to [integrations].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addIntegration(integration: AssistantIntegration) = apply {
                integrations =
                    (integrations ?: JsonField.of(mutableListOf())).also {
                        checkKnown("integrations", it).add(integration)
                    }
            }

            /**
             * Settings for interruptions and how the assistant decides the user has finished
             * speaking. These timings are most relevant when using non turn-taking transcription
             * models. For turn-taking models like `deepgram/flux`, end-of-turn behavior is
             * controlled by the transcription end-of-turn settings under `transcription.settings`
             * (`eot_threshold`, `eot_timeout_ms`, `eager_eot_threshold`).
             */
            fun interruptionSettings(interruptionSettings: InferenceEmbeddingInterruptionSettings) =
                interruptionSettings(JsonField.of(interruptionSettings))

            /**
             * Sets [Builder.interruptionSettings] to an arbitrary JSON value.
             *
             * You should usually call [Builder.interruptionSettings] with a well-typed
             * [InferenceEmbeddingInterruptionSettings] value instead. This method is primarily for
             * setting the field to an undocumented or not yet supported value.
             */
            fun interruptionSettings(
                interruptionSettings: JsonField<InferenceEmbeddingInterruptionSettings>
            ) = apply { this.interruptionSettings = interruptionSettings }

            /**
             * This is only needed when using third-party inference providers selected by `model`.
             * The `identifier` for an integration secret
             * [/v2/integration_secrets](https://developers.telnyx.com/api-reference/integration-secrets/create-a-secret)
             * that refers to your LLM provider's API key. For bring-your-own endpoint
             * authentication, use `external_llm.llm_api_key_ref` instead. Warning: Free plans are
             * unlikely to work with this integration.
             */
            fun llmApiKeyRef(llmApiKeyRef: String) = llmApiKeyRef(JsonField.of(llmApiKeyRef))

            /**
             * Sets [Builder.llmApiKeyRef] to an arbitrary JSON value.
             *
             * You should usually call [Builder.llmApiKeyRef] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun llmApiKeyRef(llmApiKeyRef: JsonField<String>) = apply {
                this.llmApiKeyRef = llmApiKeyRef
            }

            /**
             * MCP servers attached to the assistant. Create MCP servers with `/ai/mcp_servers`,
             * then reference them by `id` here.
             */
            fun mcpServers(mcpServers: List<AssistantMcpServer>) =
                mcpServers(JsonField.of(mcpServers))

            /**
             * Sets [Builder.mcpServers] to an arbitrary JSON value.
             *
             * You should usually call [Builder.mcpServers] with a well-typed
             * `List<AssistantMcpServer>` value instead. This method is primarily for setting the
             * field to an undocumented or not yet supported value.
             */
            fun mcpServers(mcpServers: JsonField<List<AssistantMcpServer>>) = apply {
                this.mcpServers = mcpServers.map { it.toMutableList() }
            }

            /**
             * Adds a single [AssistantMcpServer] to [mcpServers].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addMcpServer(mcpServer: AssistantMcpServer) = apply {
                mcpServers =
                    (mcpServers ?: JsonField.of(mutableListOf())).also {
                        checkKnown("mcpServers", it).add(mcpServer)
                    }
            }

            fun messagingSettings(messagingSettings: MessagingSettings) =
                messagingSettings(JsonField.of(messagingSettings))

            /**
             * Sets [Builder.messagingSettings] to an arbitrary JSON value.
             *
             * You should usually call [Builder.messagingSettings] with a well-typed
             * [MessagingSettings] value instead. This method is primarily for setting the field to
             * an undocumented or not yet supported value.
             */
            fun messagingSettings(messagingSettings: JsonField<MessagingSettings>) = apply {
                this.messagingSettings = messagingSettings
            }

            /**
             * ID of the model to use when `external_llm` is not set. You can use the
             * [Get models API](https://developers.telnyx.com/api-reference/openai-chat/get-available-models-openai-compatible)
             * to see available models. If `external_llm` is provided, the assistant uses
             * `external_llm` instead of this field. If neither `model` nor `external_llm` is
             * provided, Telnyx applies the default model.
             */
            fun model(model: String) = model(JsonField.of(model))

            /**
             * Sets [Builder.model] to an arbitrary JSON value.
             *
             * You should usually call [Builder.model] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun model(model: JsonField<String>) = apply { this.model = model }

            fun name(name: String) = name(JsonField.of(name))

            /**
             * Sets [Builder.name] to an arbitrary JSON value.
             *
             * You should usually call [Builder.name] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun name(name: JsonField<String>) = apply { this.name = name }

            fun observabilitySettings(observabilitySettings: ObservabilityReq) =
                observabilitySettings(JsonField.of(observabilitySettings))

            /**
             * Sets [Builder.observabilitySettings] to an arbitrary JSON value.
             *
             * You should usually call [Builder.observabilitySettings] with a well-typed
             * [ObservabilityReq] value instead. This method is primarily for setting the field to
             * an undocumented or not yet supported value.
             */
            fun observabilitySettings(observabilitySettings: JsonField<ObservabilityReq>) = apply {
                this.observabilitySettings = observabilitySettings
            }

            /**
             * Configuration for post-conversation processing. When enabled, the assistant receives
             * one additional LLM turn after the conversation ends, allowing it to execute final
             * tool calls such as sending a summary or updating a record via webhook or function
             * tools. Integration and MCP server tools are not available post-conversation;
             * call-control tools (e.g. hangup, transfer) are also unavailable.
             */
            fun postConversationSettings(postConversationSettings: PostConversationSettingsReq) =
                postConversationSettings(JsonField.of(postConversationSettings))

            /**
             * Sets [Builder.postConversationSettings] to an arbitrary JSON value.
             *
             * You should usually call [Builder.postConversationSettings] with a well-typed
             * [PostConversationSettingsReq] value instead. This method is primarily for setting the
             * field to an undocumented or not yet supported value.
             */
            fun postConversationSettings(
                postConversationSettings: JsonField<PostConversationSettingsReq>
            ) = apply { this.postConversationSettings = postConversationSettings }

            fun privacySettings(privacySettings: PrivacySettings) =
                privacySettings(JsonField.of(privacySettings))

            /**
             * Sets [Builder.privacySettings] to an arbitrary JSON value.
             *
             * You should usually call [Builder.privacySettings] with a well-typed [PrivacySettings]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun privacySettings(privacySettings: JsonField<PrivacySettings>) = apply {
                this.privacySettings = privacySettings
            }

            /**
             * Tags associated with the assistant. Tags can also be managed with the assistant tag
             * endpoints.
             */
            fun tags(tags: List<String>) = tags(JsonField.of(tags))

            /**
             * Sets [Builder.tags] to an arbitrary JSON value.
             *
             * You should usually call [Builder.tags] with a well-typed `List<String>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun tags(tags: JsonField<List<String>>) = apply {
                this.tags = tags.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [tags].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addTag(tag: String) = apply {
                tags =
                    (tags ?: JsonField.of(mutableListOf())).also { checkKnown("tags", it).add(tag) }
            }

            fun telephonySettings(telephonySettings: TelephonySettings) =
                telephonySettings(JsonField.of(telephonySettings))

            /**
             * Sets [Builder.telephonySettings] to an arbitrary JSON value.
             *
             * You should usually call [Builder.telephonySettings] with a well-typed
             * [TelephonySettings] value instead. This method is primarily for setting the field to
             * an undocumented or not yet supported value.
             */
            fun telephonySettings(telephonySettings: JsonField<TelephonySettings>) = apply {
                this.telephonySettings = telephonySettings
            }

            /**
             * IDs of shared tools to attach to the assistant. New integrations should prefer
             * `tool_ids` over inline `tools`. On update, a sent `tool_ids` array fully replaces the
             * assistant's attached shared tools; omit the field to leave them unchanged.
             * Single-instance tool types are counted across inline `tools` and `tool_ids` combined,
             * so attaching a shared tool of such a type when an instance already exists returns
             * HTTP 400 with error code 10015.
             */
            fun toolIds(toolIds: List<String>) = toolIds(JsonField.of(toolIds))

            /**
             * Sets [Builder.toolIds] to an arbitrary JSON value.
             *
             * You should usually call [Builder.toolIds] with a well-typed `List<String>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun toolIds(toolIds: JsonField<List<String>>) = apply {
                this.toolIds = toolIds.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [toolIds].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addToolId(toolId: String) = apply {
                toolIds =
                    (toolIds ?: JsonField.of(mutableListOf())).also {
                        checkKnown("toolIds", it).add(toolId)
                    }
            }

            /**
             * Deprecated for new integrations. Inline tool definitions available to the assistant.
             * Prefer `tool_ids` to attach shared tools created with the AI Tools endpoints. On
             * update, a sent `tools` array fully replaces the assistant's inline tools; omit the
             * field to leave the inline tools unchanged. Each tool type except `function`,
             * `webhook`, and `client_side_tool` allows at most one instance per assistant, counted
             * across inline `tools` and shared `tool_ids` combined — sending a duplicate of such a
             * type returns HTTP 400 with error code 10015. Responses merge shared tools into
             * `tools` with `shared: true`; when updating, omit those tools from the `tools` array
             * and manage them through `tool_ids` instead.
             */
            fun tools(tools: List<AssistantTool>) = tools(JsonField.of(tools))

            /**
             * Sets [Builder.tools] to an arbitrary JSON value.
             *
             * You should usually call [Builder.tools] with a well-typed `List<AssistantTool>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun tools(tools: JsonField<List<AssistantTool>>) = apply {
                this.tools = tools.map { it.toMutableList() }
            }

            /**
             * Adds a single [AssistantTool] to [tools].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addTool(tool: AssistantTool) = apply {
                tools =
                    (tools ?: JsonField.of(mutableListOf())).also {
                        checkKnown("tools", it).add(tool)
                    }
            }

            /** Alias for calling [addTool] with `AssistantTool.ofFunction(function)`. */
            fun addTool(function: AssistantTool.Function) =
                addTool(AssistantTool.ofFunction(function))

            /**
             * Alias for calling [addTool] with the following:
             * ```java
             * AssistantTool.Function.builder()
             *     .function(function)
             *     .build()
             * ```
             */
            fun addFunctionTool(function: FunctionDefinition) =
                addTool(AssistantTool.Function.builder().function(function).build())

            /** Alias for calling [addTool] with `AssistantTool.ofWebhook(webhook)`. */
            fun addTool(webhook: InferenceEmbeddingWebhookToolParams) =
                addTool(AssistantTool.ofWebhook(webhook))

            /**
             * Alias for calling [addTool] with the following:
             * ```java
             * InferenceEmbeddingWebhookToolParams.builder()
             *     .type(InferenceEmbeddingWebhookToolParams.Type.WEBHOOK)
             *     .webhook(webhook)
             *     .build()
             * ```
             */
            fun addWebhookTool(webhook: InferenceEmbeddingWebhookToolParams.Webhook) =
                addTool(
                    InferenceEmbeddingWebhookToolParams.builder()
                        .type(InferenceEmbeddingWebhookToolParams.Type.WEBHOOK)
                        .webhook(webhook)
                        .build()
                )

            /** Alias for calling [addTool] with `AssistantTool.ofClientSide(clientSide)`. */
            fun addTool(clientSide: AssistantTool.ClientSideTool) =
                addTool(AssistantTool.ofClientSide(clientSide))

            /**
             * Alias for calling [addTool] with the following:
             * ```java
             * AssistantTool.ClientSideTool.builder()
             *     .clientSideTool(clientSideTool)
             *     .build()
             * ```
             */
            fun addClientSideTool(
                clientSideTool: AssistantTool.ClientSideTool.InnerClientSideTool
            ) =
                addTool(
                    AssistantTool.ClientSideTool.builder().clientSideTool(clientSideTool).build()
                )

            /** Alias for calling [addTool] with `AssistantTool.ofRetrieval(retrieval)`. */
            fun addTool(retrieval: RetrievalTool) = addTool(AssistantTool.ofRetrieval(retrieval))

            /**
             * Alias for calling [addTool] with the following:
             * ```java
             * RetrievalTool.builder()
             *     .type(RetrievalTool.Type.RETRIEVAL)
             *     .retrieval(retrieval)
             *     .build()
             * ```
             */
            fun addRetrievalTool(retrieval: BucketIds) =
                addTool(
                    RetrievalTool.builder()
                        .type(RetrievalTool.Type.RETRIEVAL)
                        .retrieval(retrieval)
                        .build()
                )

            /** Alias for calling [addTool] with `AssistantTool.ofHandoff(handoff)`. */
            fun addTool(handoff: AssistantTool.HandoffTool) =
                addTool(AssistantTool.ofHandoff(handoff))

            /**
             * Alias for calling [addTool] with the following:
             * ```java
             * AssistantTool.HandoffTool.builder()
             *     .handoff(handoff)
             *     .build()
             * ```
             */
            fun addHandoffTool(handoff: AssistantTool.HandoffTool.Handoff) =
                addTool(AssistantTool.HandoffTool.builder().handoff(handoff).build())

            /** Alias for calling [addTool] with `AssistantTool.ofHangup(hangup)`. */
            fun addTool(hangup: AssistantTool.Hangup) = addTool(AssistantTool.ofHangup(hangup))

            /**
             * Alias for calling [addTool] with the following:
             * ```java
             * AssistantTool.Hangup.builder()
             *     .hangup(hangup)
             *     .build()
             * ```
             */
            fun addHangupTool(hangup: HangupToolParams) =
                addTool(AssistantTool.Hangup.builder().hangup(hangup).build())

            /** Alias for calling [addTool] with `AssistantTool.ofTransfer(transfer)`. */
            fun addTool(transfer: AssistantTool.Transfer) =
                addTool(AssistantTool.ofTransfer(transfer))

            /**
             * Alias for calling [addTool] with the following:
             * ```java
             * AssistantTool.Transfer.builder()
             *     .transfer(transfer)
             *     .build()
             * ```
             */
            fun addTransferTool(transfer: AssistantTool.Transfer.TransferConfig) =
                addTool(AssistantTool.Transfer.builder().transfer(transfer).build())

            /** Alias for calling [addTool] with `AssistantTool.ofInvite(invite)`. */
            fun addTool(invite: AssistantTool.Invite) = addTool(AssistantTool.ofInvite(invite))

            /**
             * Alias for calling [addTool] with the following:
             * ```java
             * AssistantTool.Invite.builder()
             *     .invite(invite)
             *     .build()
             * ```
             */
            fun addInviteTool(invite: AssistantTool.Invite.InviteToolInviteConfig) =
                addTool(AssistantTool.Invite.builder().invite(invite).build())

            /** Alias for calling [addTool] with `AssistantTool.ofRefer(refer)`. */
            fun addTool(refer: AssistantTool.SipReferTool) = addTool(AssistantTool.ofRefer(refer))

            /**
             * Alias for calling [addTool] with the following:
             * ```java
             * AssistantTool.SipReferTool.builder()
             *     .refer(refer)
             *     .build()
             * ```
             */
            fun addReferTool(refer: AssistantTool.SipReferTool.Refer) =
                addTool(AssistantTool.SipReferTool.builder().refer(refer).build())

            /** Alias for calling [addTool] with `AssistantTool.ofSendDtmf(sendDtmf)`. */
            fun addTool(sendDtmf: AssistantTool.DtmfTool) =
                addTool(AssistantTool.ofSendDtmf(sendDtmf))

            /**
             * Alias for calling [addTool] with the following:
             * ```java
             * AssistantTool.DtmfTool.builder()
             *     .sendDtmf(sendDtmf)
             *     .build()
             * ```
             */
            fun addSendDtmfTool(sendDtmf: AssistantTool.DtmfTool.SendDtmf) =
                addTool(AssistantTool.DtmfTool.builder().sendDtmf(sendDtmf).build())

            /** Alias for calling [addTool] with `AssistantTool.ofSendMessage(sendMessage)`. */
            fun addTool(sendMessage: AssistantTool.SendMessage) =
                addTool(AssistantTool.ofSendMessage(sendMessage))

            /**
             * Alias for calling [addTool] with the following:
             * ```java
             * AssistantTool.SendMessage.builder()
             *     .sendMessage(sendMessage)
             *     .build()
             * ```
             */
            fun addSendMessageTool(sendMessage: AssistantTool.SendMessage.SendMessageConfig) =
                addTool(AssistantTool.SendMessage.builder().sendMessage(sendMessage).build())

            /** Alias for calling [addTool] with `AssistantTool.ofSkipTurn(skipTurn)`. */
            fun addTool(skipTurn: AssistantTool.SkipTurn) =
                addTool(AssistantTool.ofSkipTurn(skipTurn))

            /**
             * Alias for calling [addTool] with the following:
             * ```java
             * AssistantTool.SkipTurn.builder()
             *     .skipTurn(skipTurn)
             *     .build()
             * ```
             */
            fun addSkipTurnTool(skipTurn: AssistantTool.SkipTurn.SkipTurnConfig) =
                addTool(AssistantTool.SkipTurn.builder().skipTurn(skipTurn).build())

            /** Alias for calling [addTool] with `AssistantTool.ofVision(vision)`. */
            fun addTool(vision: AssistantTool.Vision) = addTool(AssistantTool.ofVision(vision))

            /** Alias for calling [addTool] with `AssistantTool.ofPay(pay)`. */
            fun addTool(pay: AssistantTool.Pay) = addTool(AssistantTool.ofPay(pay))

            /**
             * Alias for calling [addTool] with the following:
             * ```java
             * AssistantTool.Pay.builder()
             *     .pay(pay)
             *     .build()
             * ```
             */
            fun addPayTool(pay: PayToolParams) =
                addTool(AssistantTool.Pay.builder().pay(pay).build())

            /**
             * Alias for calling [addTool] with
             * `AssistantTool.ofUpdateDynamicVariables(updateDynamicVariables)`.
             */
            fun addTool(updateDynamicVariables: AssistantTool.UpdateDynamicVariables) =
                addTool(AssistantTool.ofUpdateDynamicVariables(updateDynamicVariables))

            /**
             * Alias for calling [addTool] with the following:
             * ```java
             * AssistantTool.UpdateDynamicVariables.builder()
             *     .updateDynamicVariables(updateDynamicVariables)
             *     .build()
             * ```
             */
            fun addUpdateDynamicVariablesTool(
                updateDynamicVariables: UpdateDynamicVariablesToolParams
            ) =
                addTool(
                    AssistantTool.UpdateDynamicVariables.builder()
                        .updateDynamicVariables(updateDynamicVariables)
                        .build()
                )

            fun transcription(transcription: TranscriptionSettings) =
                transcription(JsonField.of(transcription))

            /**
             * Sets [Builder.transcription] to an arbitrary JSON value.
             *
             * You should usually call [Builder.transcription] with a well-typed
             * [TranscriptionSettings] value instead. This method is primarily for setting the field
             * to an undocumented or not yet supported value.
             */
            fun transcription(transcription: JsonField<TranscriptionSettings>) = apply {
                this.transcription = transcription
            }

            /** Human-readable name for the assistant version. */
            fun versionName(versionName: String) = versionName(JsonField.of(versionName))

            /**
             * Sets [Builder.versionName] to an arbitrary JSON value.
             *
             * You should usually call [Builder.versionName] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun versionName(versionName: JsonField<String>) = apply {
                this.versionName = versionName
            }

            fun voiceSettings(voiceSettings: InferenceEmbeddingVoiceSettings) =
                voiceSettings(JsonField.of(voiceSettings))

            /**
             * Sets [Builder.voiceSettings] to an arbitrary JSON value.
             *
             * You should usually call [Builder.voiceSettings] with a well-typed
             * [InferenceEmbeddingVoiceSettings] value instead. This method is primarily for setting
             * the field to an undocumented or not yet supported value.
             */
            fun voiceSettings(voiceSettings: JsonField<InferenceEmbeddingVoiceSettings>) = apply {
                this.voiceSettings = voiceSettings
            }

            /**
             * Streams conversation and telephony events to a WebSocket server you host, and accepts
             * messages injected back into the conversation. Telnyx opens the connection as a
             * client, once per conversation. Delivery is best effort throughout: while the
             * connection is down events are dropped rather than queued, and no socket failure is
             * ever allowed to affect the call.
             */
            fun websocketSettings(websocketSettings: WebsocketSettings) =
                websocketSettings(JsonField.of(websocketSettings))

            /**
             * Sets [Builder.websocketSettings] to an arbitrary JSON value.
             *
             * You should usually call [Builder.websocketSettings] with a well-typed
             * [WebsocketSettings] value instead. This method is primarily for setting the field to
             * an undocumented or not yet supported value.
             */
            fun websocketSettings(websocketSettings: JsonField<WebsocketSettings>) = apply {
                this.websocketSettings = websocketSettings
            }

            /** Configuration settings for the assistant's web widget. */
            fun widgetSettings(widgetSettings: WidgetSettings) =
                widgetSettings(JsonField.of(widgetSettings))

            /**
             * Sets [Builder.widgetSettings] to an arbitrary JSON value.
             *
             * You should usually call [Builder.widgetSettings] with a well-typed [WidgetSettings]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun widgetSettings(widgetSettings: JsonField<WidgetSettings>) = apply {
                this.widgetSettings = widgetSettings
            }

            /**
             * Indicates whether the assistant should be promoted to the main version. Defaults to
             * true.
             */
            fun promoteToMain(promoteToMain: Boolean) = promoteToMain(JsonField.of(promoteToMain))

            /**
             * Sets [Builder.promoteToMain] to an arbitrary JSON value.
             *
             * You should usually call [Builder.promoteToMain] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun promoteToMain(promoteToMain: JsonField<Boolean>) = apply {
                this.promoteToMain = promoteToMain
            }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [Body].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Body =
                Body(
                    (a2aAgents ?: JsonMissing.of()).map { it.toImmutable() },
                    avatarSettings,
                    conversationFlow,
                    delegationSettings,
                    description,
                    dynamicVariables,
                    dynamicVariablesWebhookTimeoutMs,
                    dynamicVariablesWebhookUrl,
                    (enabledFeatures ?: JsonMissing.of()).map { it.toImmutable() },
                    externalLlm,
                    fallbackConfig,
                    greeting,
                    insightSettings,
                    instructions,
                    (integrations ?: JsonMissing.of()).map { it.toImmutable() },
                    interruptionSettings,
                    llmApiKeyRef,
                    (mcpServers ?: JsonMissing.of()).map { it.toImmutable() },
                    messagingSettings,
                    model,
                    name,
                    observabilitySettings,
                    postConversationSettings,
                    privacySettings,
                    (tags ?: JsonMissing.of()).map { it.toImmutable() },
                    telephonySettings,
                    (toolIds ?: JsonMissing.of()).map { it.toImmutable() },
                    (tools ?: JsonMissing.of()).map { it.toImmutable() },
                    transcription,
                    versionName,
                    voiceSettings,
                    websocketSettings,
                    widgetSettings,
                    promoteToMain,
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws TelnyxInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): Body = apply {
            if (validated) {
                return@apply
            }

            a2aAgents().ifPresent { it.forEach { it.validate() } }
            avatarSettings().ifPresent { it.validate() }
            conversationFlow().ifPresent { it.validate() }
            delegationSettings().ifPresent { it.validate() }
            description()
            dynamicVariables().ifPresent { it.validate() }
            dynamicVariablesWebhookTimeoutMs()
            dynamicVariablesWebhookUrl()
            enabledFeatures().ifPresent { it.forEach { it.validate() } }
            externalLlm().ifPresent { it.validate() }
            fallbackConfig().ifPresent { it.validate() }
            greeting()
            insightSettings().ifPresent { it.validate() }
            instructions()
            integrations().ifPresent { it.forEach { it.validate() } }
            interruptionSettings().ifPresent { it.validate() }
            llmApiKeyRef()
            mcpServers().ifPresent { it.forEach { it.validate() } }
            messagingSettings().ifPresent { it.validate() }
            model()
            name()
            observabilitySettings().ifPresent { it.validate() }
            postConversationSettings().ifPresent { it.validate() }
            privacySettings().ifPresent { it.validate() }
            tags()
            telephonySettings().ifPresent { it.validate() }
            toolIds()
            tools().ifPresent { it.forEach { it.validate() } }
            transcription().ifPresent { it.validate() }
            versionName()
            voiceSettings().ifPresent { it.validate() }
            websocketSettings().ifPresent { it.validate() }
            widgetSettings().ifPresent { it.validate() }
            promoteToMain()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: TelnyxInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            (a2aAgents.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (avatarSettings.asKnown().getOrNull()?.validity() ?: 0) +
                (conversationFlow.asKnown().getOrNull()?.validity() ?: 0) +
                (delegationSettings.asKnown().getOrNull()?.validity() ?: 0) +
                (if (description.asKnown().isPresent) 1 else 0) +
                (dynamicVariables.asKnown().getOrNull()?.validity() ?: 0) +
                (if (dynamicVariablesWebhookTimeoutMs.asKnown().isPresent) 1 else 0) +
                (if (dynamicVariablesWebhookUrl.asKnown().isPresent) 1 else 0) +
                (enabledFeatures.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (externalLlm.asKnown().getOrNull()?.validity() ?: 0) +
                (fallbackConfig.asKnown().getOrNull()?.validity() ?: 0) +
                (if (greeting.asKnown().isPresent) 1 else 0) +
                (insightSettings.asKnown().getOrNull()?.validity() ?: 0) +
                (if (instructions.asKnown().isPresent) 1 else 0) +
                (integrations.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (interruptionSettings.asKnown().getOrNull()?.validity() ?: 0) +
                (if (llmApiKeyRef.asKnown().isPresent) 1 else 0) +
                (mcpServers.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (messagingSettings.asKnown().getOrNull()?.validity() ?: 0) +
                (if (model.asKnown().isPresent) 1 else 0) +
                (if (name.asKnown().isPresent) 1 else 0) +
                (observabilitySettings.asKnown().getOrNull()?.validity() ?: 0) +
                (postConversationSettings.asKnown().getOrNull()?.validity() ?: 0) +
                (privacySettings.asKnown().getOrNull()?.validity() ?: 0) +
                (tags.asKnown().getOrNull()?.size ?: 0) +
                (telephonySettings.asKnown().getOrNull()?.validity() ?: 0) +
                (toolIds.asKnown().getOrNull()?.size ?: 0) +
                (tools.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (transcription.asKnown().getOrNull()?.validity() ?: 0) +
                (if (versionName.asKnown().isPresent) 1 else 0) +
                (voiceSettings.asKnown().getOrNull()?.validity() ?: 0) +
                (websocketSettings.asKnown().getOrNull()?.validity() ?: 0) +
                (widgetSettings.asKnown().getOrNull()?.validity() ?: 0) +
                (if (promoteToMain.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                a2aAgents == other.a2aAgents &&
                avatarSettings == other.avatarSettings &&
                conversationFlow == other.conversationFlow &&
                delegationSettings == other.delegationSettings &&
                description == other.description &&
                dynamicVariables == other.dynamicVariables &&
                dynamicVariablesWebhookTimeoutMs == other.dynamicVariablesWebhookTimeoutMs &&
                dynamicVariablesWebhookUrl == other.dynamicVariablesWebhookUrl &&
                enabledFeatures == other.enabledFeatures &&
                externalLlm == other.externalLlm &&
                fallbackConfig == other.fallbackConfig &&
                greeting == other.greeting &&
                insightSettings == other.insightSettings &&
                instructions == other.instructions &&
                integrations == other.integrations &&
                interruptionSettings == other.interruptionSettings &&
                llmApiKeyRef == other.llmApiKeyRef &&
                mcpServers == other.mcpServers &&
                messagingSettings == other.messagingSettings &&
                model == other.model &&
                name == other.name &&
                observabilitySettings == other.observabilitySettings &&
                postConversationSettings == other.postConversationSettings &&
                privacySettings == other.privacySettings &&
                tags == other.tags &&
                telephonySettings == other.telephonySettings &&
                toolIds == other.toolIds &&
                tools == other.tools &&
                transcription == other.transcription &&
                versionName == other.versionName &&
                voiceSettings == other.voiceSettings &&
                websocketSettings == other.websocketSettings &&
                widgetSettings == other.widgetSettings &&
                promoteToMain == other.promoteToMain &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                a2aAgents,
                avatarSettings,
                conversationFlow,
                delegationSettings,
                description,
                dynamicVariables,
                dynamicVariablesWebhookTimeoutMs,
                dynamicVariablesWebhookUrl,
                enabledFeatures,
                externalLlm,
                fallbackConfig,
                greeting,
                insightSettings,
                instructions,
                integrations,
                interruptionSettings,
                llmApiKeyRef,
                mcpServers,
                messagingSettings,
                model,
                name,
                observabilitySettings,
                postConversationSettings,
                privacySettings,
                tags,
                telephonySettings,
                toolIds,
                tools,
                transcription,
                versionName,
                voiceSettings,
                websocketSettings,
                widgetSettings,
                promoteToMain,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{a2aAgents=$a2aAgents, avatarSettings=$avatarSettings, conversationFlow=$conversationFlow, delegationSettings=$delegationSettings, description=$description, dynamicVariables=$dynamicVariables, dynamicVariablesWebhookTimeoutMs=$dynamicVariablesWebhookTimeoutMs, dynamicVariablesWebhookUrl=$dynamicVariablesWebhookUrl, enabledFeatures=$enabledFeatures, externalLlm=$externalLlm, fallbackConfig=$fallbackConfig, greeting=$greeting, insightSettings=$insightSettings, instructions=$instructions, integrations=$integrations, interruptionSettings=$interruptionSettings, llmApiKeyRef=$llmApiKeyRef, mcpServers=$mcpServers, messagingSettings=$messagingSettings, model=$model, name=$name, observabilitySettings=$observabilitySettings, postConversationSettings=$postConversationSettings, privacySettings=$privacySettings, tags=$tags, telephonySettings=$telephonySettings, toolIds=$toolIds, tools=$tools, transcription=$transcription, versionName=$versionName, voiceSettings=$voiceSettings, websocketSettings=$websocketSettings, widgetSettings=$widgetSettings, promoteToMain=$promoteToMain, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is AssistantUpdateParams &&
            assistantId == other.assistantId &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(assistantId, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "AssistantUpdateParams{assistantId=$assistantId, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
