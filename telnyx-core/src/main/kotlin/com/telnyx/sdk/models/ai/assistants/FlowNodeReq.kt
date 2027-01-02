// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.assistants

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.telnyx.sdk.core.Enum
import com.telnyx.sdk.core.ExcludeMissing
import com.telnyx.sdk.core.JsonField
import com.telnyx.sdk.core.JsonMissing
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.checkKnown
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.core.toImmutable
import com.telnyx.sdk.errors.TelnyxInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * One step in a conversation flow, as supplied by API clients.
 *
 * Each node carries the prompt, tool scope, and optional overrides for model/voice/transcription.
 * Unset overrides cascade from the assistant.
 */
class FlowNodeReq
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val instructions: JsonField<String>,
    private val externalLlm: JsonField<ExternalLlmReq>,
    private val instructionsMode: JsonField<InstructionsMode>,
    private val llmApiKeyRef: JsonField<String>,
    private val model: JsonField<String>,
    private val name: JsonField<String>,
    private val position: JsonField<NodePosition>,
    private val sharedToolIds: JsonField<List<String>>,
    private val toolsMode: JsonField<ToolsMode>,
    private val transcription: JsonField<TranscriptionSettings>,
    private val type: JsonField<Type>,
    private val voiceSettings: JsonField<VoiceSettings>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("instructions")
        @ExcludeMissing
        instructions: JsonField<String> = JsonMissing.of(),
        @JsonProperty("external_llm")
        @ExcludeMissing
        externalLlm: JsonField<ExternalLlmReq> = JsonMissing.of(),
        @JsonProperty("instructions_mode")
        @ExcludeMissing
        instructionsMode: JsonField<InstructionsMode> = JsonMissing.of(),
        @JsonProperty("llm_api_key_ref")
        @ExcludeMissing
        llmApiKeyRef: JsonField<String> = JsonMissing.of(),
        @JsonProperty("model") @ExcludeMissing model: JsonField<String> = JsonMissing.of(),
        @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
        @JsonProperty("position")
        @ExcludeMissing
        position: JsonField<NodePosition> = JsonMissing.of(),
        @JsonProperty("shared_tool_ids")
        @ExcludeMissing
        sharedToolIds: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("tools_mode")
        @ExcludeMissing
        toolsMode: JsonField<ToolsMode> = JsonMissing.of(),
        @JsonProperty("transcription")
        @ExcludeMissing
        transcription: JsonField<TranscriptionSettings> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of(),
        @JsonProperty("voice_settings")
        @ExcludeMissing
        voiceSettings: JsonField<VoiceSettings> = JsonMissing.of(),
    ) : this(
        id,
        instructions,
        externalLlm,
        instructionsMode,
        llmApiKeyRef,
        model,
        name,
        position,
        sharedToolIds,
        toolsMode,
        transcription,
        type,
        voiceSettings,
        mutableMapOf(),
    )

    /**
     * Caller-supplied unique identifier for this node within the flow.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun id(): String = id.getRequired("id")

    /**
     * Prompt that drives the LLM while this node is active. Required.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun instructions(): String = instructions.getRequired("instructions")

    /**
     * Override for `Assistant.external_llm` while this node is active. Use this to route a node's
     * turns to a different external LLM (different `model`, `base_url`, credentials). Part of the
     * LLM bundle — see `model` for cascade semantics. Mutually exclusive with `model` on the node
     * (a single LLM identity per node).
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun externalLlm(): Optional<ExternalLlmReq> = externalLlm.getOptional("external_llm")

    /**
     * How `instructions` combine with the assistant-level instructions. `replace` (default): the
     * node's instructions are used alone. `append`: the node's instructions are concatenated after
     * the assistant's instructions.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun instructionsMode(): Optional<InstructionsMode> =
        instructionsMode.getOptional("instructions_mode")

    /**
     * Override for `Assistant.llm_api_key_ref` while this node is active. Part of the LLM bundle —
     * see `model` for cascade semantics.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun llmApiKeyRef(): Optional<String> = llmApiKeyRef.getOptional("llm_api_key_ref")

    /**
     * Override for `Assistant.model` while this node is active. Part of the LLM bundle (`model` +
     * `llm_api_key_ref` + `external_llm`): when any of the three is set on the node, all three are
     * taken from the node and the assistant-level LLM identity is not consulted. When none of the
     * three is set, the assistant's bundle cascades unchanged.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun model(): Optional<String> = model.getOptional("model")

    /**
     * Optional human-readable label, displayed in authoring UIs.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun name(): Optional<String> = name.getOptional("name")

    /**
     * Optional canvas coordinates used by authoring UIs to lay out the graph. Ignored by the
     * runtime; round-trips so frontends can persist graph layout across reloads.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun position(): Optional<NodePosition> = position.getOptional("position")

    /**
     * IDs of shared (org-level) tools available at this node. Knowledge bases are attached the same
     * way — via a shared retrieval tool. Tools not listed here are not callable while this node is
     * active.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun sharedToolIds(): Optional<List<String>> = sharedToolIds.getOptional("shared_tool_ids")

    /**
     * How `shared_tool_ids` combine with the assistant-level tool set. `replace` (default): only
     * the node's tools are callable. `append`: the node's tools are added to the assistant's tools.
     * Ignored when `shared_tool_ids` is null.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun toolsMode(): Optional<ToolsMode> = toolsMode.getOptional("tools_mode")

    /**
     * Per-node transcription override (model/language/region). Unset fields cascade from the
     * assistant-level transcription. A node that sets `model`, `fallback_models`, or `challenger`
     * doesn't inherit the assistant's `fallback_models` or `challenger`; it uses only the ones it
     * sets. Otherwise it inherits them, and they must fit the model and language the node runs; a
     * change they no longer fit is rejected. A node that selects a different community STT engine
     * than the assistant's needs its own `api_key_ref`: a key belongs to its engine, so another
     * engine does not inherit it. A node that keeps the assistant's engine inherits the key.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun transcription(): Optional<TranscriptionSettings> =
        transcription.getOptional("transcription")

    /**
     * Node kind discriminator. `prompt` (default) is an LLM-driven step; `tool` is a standalone
     * tool execution and `speak` a scripted message (see `ToolNodeReq` / `SpeakNodeReq`).
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun type(): Optional<Type> = type.getOptional("type")

    /**
     * Per-node voice override. Only fields set here override the assistant-level voice settings;
     * unset fields cascade. `language_voices` is not accepted here: per-language voice switching
     * applies to the whole conversation and can only be set on the assistant's `voice_settings`.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun voiceSettings(): Optional<VoiceSettings> = voiceSettings.getOptional("voice_settings")

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [instructions].
     *
     * Unlike [instructions], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("instructions")
    @ExcludeMissing
    fun _instructions(): JsonField<String> = instructions

    /**
     * Returns the raw JSON value of [externalLlm].
     *
     * Unlike [externalLlm], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("external_llm")
    @ExcludeMissing
    fun _externalLlm(): JsonField<ExternalLlmReq> = externalLlm

    /**
     * Returns the raw JSON value of [instructionsMode].
     *
     * Unlike [instructionsMode], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("instructions_mode")
    @ExcludeMissing
    fun _instructionsMode(): JsonField<InstructionsMode> = instructionsMode

    /**
     * Returns the raw JSON value of [llmApiKeyRef].
     *
     * Unlike [llmApiKeyRef], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("llm_api_key_ref")
    @ExcludeMissing
    fun _llmApiKeyRef(): JsonField<String> = llmApiKeyRef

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
     * Returns the raw JSON value of [position].
     *
     * Unlike [position], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("position") @ExcludeMissing fun _position(): JsonField<NodePosition> = position

    /**
     * Returns the raw JSON value of [sharedToolIds].
     *
     * Unlike [sharedToolIds], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("shared_tool_ids")
    @ExcludeMissing
    fun _sharedToolIds(): JsonField<List<String>> = sharedToolIds

    /**
     * Returns the raw JSON value of [toolsMode].
     *
     * Unlike [toolsMode], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("tools_mode") @ExcludeMissing fun _toolsMode(): JsonField<ToolsMode> = toolsMode

    /**
     * Returns the raw JSON value of [transcription].
     *
     * Unlike [transcription], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("transcription")
    @ExcludeMissing
    fun _transcription(): JsonField<TranscriptionSettings> = transcription

    /**
     * Returns the raw JSON value of [type].
     *
     * Unlike [type], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<Type> = type

    /**
     * Returns the raw JSON value of [voiceSettings].
     *
     * Unlike [voiceSettings], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("voice_settings")
    @ExcludeMissing
    fun _voiceSettings(): JsonField<VoiceSettings> = voiceSettings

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

        /**
         * Returns a mutable builder for constructing an instance of [FlowNodeReq].
         *
         * The following fields are required:
         * ```java
         * .id()
         * .instructions()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [FlowNodeReq]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var instructions: JsonField<String>? = null
        private var externalLlm: JsonField<ExternalLlmReq> = JsonMissing.of()
        private var instructionsMode: JsonField<InstructionsMode> = JsonMissing.of()
        private var llmApiKeyRef: JsonField<String> = JsonMissing.of()
        private var model: JsonField<String> = JsonMissing.of()
        private var name: JsonField<String> = JsonMissing.of()
        private var position: JsonField<NodePosition> = JsonMissing.of()
        private var sharedToolIds: JsonField<MutableList<String>>? = null
        private var toolsMode: JsonField<ToolsMode> = JsonMissing.of()
        private var transcription: JsonField<TranscriptionSettings> = JsonMissing.of()
        private var type: JsonField<Type> = JsonMissing.of()
        private var voiceSettings: JsonField<VoiceSettings> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(flowNodeReq: FlowNodeReq) = apply {
            id = flowNodeReq.id
            instructions = flowNodeReq.instructions
            externalLlm = flowNodeReq.externalLlm
            instructionsMode = flowNodeReq.instructionsMode
            llmApiKeyRef = flowNodeReq.llmApiKeyRef
            model = flowNodeReq.model
            name = flowNodeReq.name
            position = flowNodeReq.position
            sharedToolIds = flowNodeReq.sharedToolIds.map { it.toMutableList() }
            toolsMode = flowNodeReq.toolsMode
            transcription = flowNodeReq.transcription
            type = flowNodeReq.type
            voiceSettings = flowNodeReq.voiceSettings
            additionalProperties = flowNodeReq.additionalProperties.toMutableMap()
        }

        /** Caller-supplied unique identifier for this node within the flow. */
        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        /** Prompt that drives the LLM while this node is active. Required. */
        fun instructions(instructions: String) = instructions(JsonField.of(instructions))

        /**
         * Sets [Builder.instructions] to an arbitrary JSON value.
         *
         * You should usually call [Builder.instructions] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun instructions(instructions: JsonField<String>) = apply {
            this.instructions = instructions
        }

        /**
         * Override for `Assistant.external_llm` while this node is active. Use this to route a
         * node's turns to a different external LLM (different `model`, `base_url`, credentials).
         * Part of the LLM bundle — see `model` for cascade semantics. Mutually exclusive with
         * `model` on the node (a single LLM identity per node).
         */
        fun externalLlm(externalLlm: ExternalLlmReq) = externalLlm(JsonField.of(externalLlm))

        /**
         * Sets [Builder.externalLlm] to an arbitrary JSON value.
         *
         * You should usually call [Builder.externalLlm] with a well-typed [ExternalLlmReq] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun externalLlm(externalLlm: JsonField<ExternalLlmReq>) = apply {
            this.externalLlm = externalLlm
        }

        /**
         * How `instructions` combine with the assistant-level instructions. `replace` (default):
         * the node's instructions are used alone. `append`: the node's instructions are
         * concatenated after the assistant's instructions.
         */
        fun instructionsMode(instructionsMode: InstructionsMode) =
            instructionsMode(JsonField.of(instructionsMode))

        /**
         * Sets [Builder.instructionsMode] to an arbitrary JSON value.
         *
         * You should usually call [Builder.instructionsMode] with a well-typed [InstructionsMode]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun instructionsMode(instructionsMode: JsonField<InstructionsMode>) = apply {
            this.instructionsMode = instructionsMode
        }

        /**
         * Override for `Assistant.llm_api_key_ref` while this node is active. Part of the LLM
         * bundle — see `model` for cascade semantics.
         */
        fun llmApiKeyRef(llmApiKeyRef: String) = llmApiKeyRef(JsonField.of(llmApiKeyRef))

        /**
         * Sets [Builder.llmApiKeyRef] to an arbitrary JSON value.
         *
         * You should usually call [Builder.llmApiKeyRef] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun llmApiKeyRef(llmApiKeyRef: JsonField<String>) = apply {
            this.llmApiKeyRef = llmApiKeyRef
        }

        /**
         * Override for `Assistant.model` while this node is active. Part of the LLM bundle
         * (`model` + `llm_api_key_ref` + `external_llm`): when any of the three is set on the node,
         * all three are taken from the node and the assistant-level LLM identity is not consulted.
         * When none of the three is set, the assistant's bundle cascades unchanged.
         */
        fun model(model: String) = model(JsonField.of(model))

        /**
         * Sets [Builder.model] to an arbitrary JSON value.
         *
         * You should usually call [Builder.model] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun model(model: JsonField<String>) = apply { this.model = model }

        /** Optional human-readable label, displayed in authoring UIs. */
        fun name(name: String) = name(JsonField.of(name))

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<String>) = apply { this.name = name }

        /**
         * Optional canvas coordinates used by authoring UIs to lay out the graph. Ignored by the
         * runtime; round-trips so frontends can persist graph layout across reloads.
         */
        fun position(position: NodePosition) = position(JsonField.of(position))

        /**
         * Sets [Builder.position] to an arbitrary JSON value.
         *
         * You should usually call [Builder.position] with a well-typed [NodePosition] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun position(position: JsonField<NodePosition>) = apply { this.position = position }

        /**
         * IDs of shared (org-level) tools available at this node. Knowledge bases are attached the
         * same way — via a shared retrieval tool. Tools not listed here are not callable while this
         * node is active.
         */
        fun sharedToolIds(sharedToolIds: List<String>) = sharedToolIds(JsonField.of(sharedToolIds))

        /**
         * Sets [Builder.sharedToolIds] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sharedToolIds] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun sharedToolIds(sharedToolIds: JsonField<List<String>>) = apply {
            this.sharedToolIds = sharedToolIds.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [sharedToolIds].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addSharedToolId(sharedToolId: String) = apply {
            sharedToolIds =
                (sharedToolIds ?: JsonField.of(mutableListOf())).also {
                    checkKnown("sharedToolIds", it).add(sharedToolId)
                }
        }

        /**
         * How `shared_tool_ids` combine with the assistant-level tool set. `replace` (default):
         * only the node's tools are callable. `append`: the node's tools are added to the
         * assistant's tools. Ignored when `shared_tool_ids` is null.
         */
        fun toolsMode(toolsMode: ToolsMode) = toolsMode(JsonField.of(toolsMode))

        /**
         * Sets [Builder.toolsMode] to an arbitrary JSON value.
         *
         * You should usually call [Builder.toolsMode] with a well-typed [ToolsMode] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun toolsMode(toolsMode: JsonField<ToolsMode>) = apply { this.toolsMode = toolsMode }

        /**
         * Per-node transcription override (model/language/region). Unset fields cascade from the
         * assistant-level transcription. A node that sets `model`, `fallback_models`, or
         * `challenger` doesn't inherit the assistant's `fallback_models` or `challenger`; it uses
         * only the ones it sets. Otherwise it inherits them, and they must fit the model and
         * language the node runs; a change they no longer fit is rejected. A node that selects a
         * different community STT engine than the assistant's needs its own `api_key_ref`: a key
         * belongs to its engine, so another engine does not inherit it. A node that keeps the
         * assistant's engine inherits the key.
         */
        fun transcription(transcription: TranscriptionSettings) =
            transcription(JsonField.of(transcription))

        /**
         * Sets [Builder.transcription] to an arbitrary JSON value.
         *
         * You should usually call [Builder.transcription] with a well-typed [TranscriptionSettings]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun transcription(transcription: JsonField<TranscriptionSettings>) = apply {
            this.transcription = transcription
        }

        /**
         * Node kind discriminator. `prompt` (default) is an LLM-driven step; `tool` is a standalone
         * tool execution and `speak` a scripted message (see `ToolNodeReq` / `SpeakNodeReq`).
         */
        fun type(type: Type) = type(JsonField.of(type))

        /**
         * Sets [Builder.type] to an arbitrary JSON value.
         *
         * You should usually call [Builder.type] with a well-typed [Type] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun type(type: JsonField<Type>) = apply { this.type = type }

        /**
         * Per-node voice override. Only fields set here override the assistant-level voice
         * settings; unset fields cascade. `language_voices` is not accepted here: per-language
         * voice switching applies to the whole conversation and can only be set on the assistant's
         * `voice_settings`.
         */
        fun voiceSettings(voiceSettings: VoiceSettings) = voiceSettings(JsonField.of(voiceSettings))

        /**
         * Sets [Builder.voiceSettings] to an arbitrary JSON value.
         *
         * You should usually call [Builder.voiceSettings] with a well-typed [VoiceSettings] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun voiceSettings(voiceSettings: JsonField<VoiceSettings>) = apply {
            this.voiceSettings = voiceSettings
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
         * Returns an immutable instance of [FlowNodeReq].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .id()
         * .instructions()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): FlowNodeReq =
            FlowNodeReq(
                checkRequired("id", id),
                checkRequired("instructions", instructions),
                externalLlm,
                instructionsMode,
                llmApiKeyRef,
                model,
                name,
                position,
                (sharedToolIds ?: JsonMissing.of()).map { it.toImmutable() },
                toolsMode,
                transcription,
                type,
                voiceSettings,
                additionalProperties.toMutableMap(),
            )
    }

    private var validated: Boolean = false

    /**
     * Validates that the types of all values in this object match their expected types recursively.
     *
     * This method is _not_ forwards compatible with new types from the API for existing fields.
     *
     * @throws TelnyxInvalidDataException if any value type in this object doesn't match its
     *   expected type.
     */
    fun validate(): FlowNodeReq = apply {
        if (validated) {
            return@apply
        }

        id()
        instructions()
        externalLlm().ifPresent { it.validate() }
        instructionsMode().ifPresent { it.validate() }
        llmApiKeyRef()
        model()
        name()
        position().ifPresent { it.validate() }
        sharedToolIds()
        toolsMode().ifPresent { it.validate() }
        transcription().ifPresent { it.validate() }
        type().ifPresent { it.validate() }
        voiceSettings().ifPresent { it.validate() }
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
     * Returns a score indicating how many valid values are contained in this object recursively.
     *
     * Used for best match union deserialization.
     */
    @JvmSynthetic
    internal fun validity(): Int =
        (if (id.asKnown().isPresent) 1 else 0) +
            (if (instructions.asKnown().isPresent) 1 else 0) +
            (externalLlm.asKnown().getOrNull()?.validity() ?: 0) +
            (instructionsMode.asKnown().getOrNull()?.validity() ?: 0) +
            (if (llmApiKeyRef.asKnown().isPresent) 1 else 0) +
            (if (model.asKnown().isPresent) 1 else 0) +
            (if (name.asKnown().isPresent) 1 else 0) +
            (position.asKnown().getOrNull()?.validity() ?: 0) +
            (sharedToolIds.asKnown().getOrNull()?.size ?: 0) +
            (toolsMode.asKnown().getOrNull()?.validity() ?: 0) +
            (transcription.asKnown().getOrNull()?.validity() ?: 0) +
            (type.asKnown().getOrNull()?.validity() ?: 0) +
            (voiceSettings.asKnown().getOrNull()?.validity() ?: 0)

    /**
     * How `instructions` combine with the assistant-level instructions. `replace` (default): the
     * node's instructions are used alone. `append`: the node's instructions are concatenated after
     * the assistant's instructions.
     */
    class InstructionsMode @JsonCreator private constructor(private val value: JsonField<String>) :
        Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            @JvmField val REPLACE = of("replace")

            @JvmField val APPEND = of("append")

            @JvmStatic fun of(value: String) = InstructionsMode(JsonField.of(value))
        }

        /** An enum containing [InstructionsMode]'s known values. */
        enum class Known {
            REPLACE,
            APPEND,
        }

        /**
         * An enum containing [InstructionsMode]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [InstructionsMode] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            REPLACE,
            APPEND,
            /**
             * An enum member indicating that [InstructionsMode] was instantiated with an unknown
             * value.
             */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                REPLACE -> Value.REPLACE
                APPEND -> Value.APPEND
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws TelnyxInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                REPLACE -> Known.REPLACE
                APPEND -> Known.APPEND
                else -> throw TelnyxInvalidDataException("Unknown InstructionsMode: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws TelnyxInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asString(): String =
            _value().asString().orElseThrow { TelnyxInvalidDataException("Value is not a String") }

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
        fun validate(): InstructionsMode = apply {
            if (validated) {
                return@apply
            }

            known()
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
        @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is InstructionsMode && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /**
     * How `shared_tool_ids` combine with the assistant-level tool set. `replace` (default): only
     * the node's tools are callable. `append`: the node's tools are added to the assistant's tools.
     * Ignored when `shared_tool_ids` is null.
     */
    class ToolsMode @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            @JvmField val REPLACE = of("replace")

            @JvmField val APPEND = of("append")

            @JvmStatic fun of(value: String) = ToolsMode(JsonField.of(value))
        }

        /** An enum containing [ToolsMode]'s known values. */
        enum class Known {
            REPLACE,
            APPEND,
        }

        /**
         * An enum containing [ToolsMode]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [ToolsMode] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            REPLACE,
            APPEND,
            /**
             * An enum member indicating that [ToolsMode] was instantiated with an unknown value.
             */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                REPLACE -> Value.REPLACE
                APPEND -> Value.APPEND
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws TelnyxInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                REPLACE -> Known.REPLACE
                APPEND -> Known.APPEND
                else -> throw TelnyxInvalidDataException("Unknown ToolsMode: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws TelnyxInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asString(): String =
            _value().asString().orElseThrow { TelnyxInvalidDataException("Value is not a String") }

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
        fun validate(): ToolsMode = apply {
            if (validated) {
                return@apply
            }

            known()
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
        @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is ToolsMode && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /**
     * Node kind discriminator. `prompt` (default) is an LLM-driven step; `tool` is a standalone
     * tool execution and `speak` a scripted message (see `ToolNodeReq` / `SpeakNodeReq`).
     */
    class Type @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            @JvmField val PROMPT = of("prompt")

            @JvmStatic fun of(value: String) = Type(JsonField.of(value))
        }

        /** An enum containing [Type]'s known values. */
        enum class Known {
            PROMPT
        }

        /**
         * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Type] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            PROMPT,
            /** An enum member indicating that [Type] was instantiated with an unknown value. */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                PROMPT -> Value.PROMPT
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws TelnyxInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                PROMPT -> Known.PROMPT
                else -> throw TelnyxInvalidDataException("Unknown Type: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws TelnyxInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asString(): String =
            _value().asString().orElseThrow { TelnyxInvalidDataException("Value is not a String") }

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
        fun validate(): Type = apply {
            if (validated) {
                return@apply
            }

            known()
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
        @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Type && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /**
     * Per-node voice override. Only fields set here override the assistant-level voice settings;
     * unset fields cascade. `language_voices` is not accepted here: per-language voice switching
     * applies to the whole conversation and can only be set on the assistant's `voice_settings`.
     */
    class VoiceSettings
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val voice: JsonField<String>,
        private val apiKeyRef: JsonField<String>,
        private val backgroundAudio: JsonField<InferenceEmbeddingVoiceSettings.BackgroundAudio>,
        private val expressiveMode: JsonField<Boolean>,
        private val language: JsonField<String>,
        private val languageBoost: JsonField<InferenceEmbeddingVoiceSettings.LanguageBoost>,
        private val languageVoices: JsonField<List<InferenceEmbeddingVoiceSettings.LanguageVoice>>,
        private val similarityBoost: JsonField<Double>,
        private val style: JsonField<Double>,
        private val temperature: JsonField<Double>,
        private val toolCallAudio: JsonField<InferenceEmbeddingVoiceSettings.ToolCallAudio>,
        private val useSpeakerBoost: JsonField<Boolean>,
        private val voiceSpeed: JsonField<Double>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("voice") @ExcludeMissing voice: JsonField<String> = JsonMissing.of(),
            @JsonProperty("api_key_ref")
            @ExcludeMissing
            apiKeyRef: JsonField<String> = JsonMissing.of(),
            @JsonProperty("background_audio")
            @ExcludeMissing
            backgroundAudio: JsonField<InferenceEmbeddingVoiceSettings.BackgroundAudio> =
                JsonMissing.of(),
            @JsonProperty("expressive_mode")
            @ExcludeMissing
            expressiveMode: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("language")
            @ExcludeMissing
            language: JsonField<String> = JsonMissing.of(),
            @JsonProperty("language_boost")
            @ExcludeMissing
            languageBoost: JsonField<InferenceEmbeddingVoiceSettings.LanguageBoost> =
                JsonMissing.of(),
            @JsonProperty("language_voices")
            @ExcludeMissing
            languageVoices: JsonField<List<InferenceEmbeddingVoiceSettings.LanguageVoice>> =
                JsonMissing.of(),
            @JsonProperty("similarity_boost")
            @ExcludeMissing
            similarityBoost: JsonField<Double> = JsonMissing.of(),
            @JsonProperty("style") @ExcludeMissing style: JsonField<Double> = JsonMissing.of(),
            @JsonProperty("temperature")
            @ExcludeMissing
            temperature: JsonField<Double> = JsonMissing.of(),
            @JsonProperty("tool_call_audio")
            @ExcludeMissing
            toolCallAudio: JsonField<InferenceEmbeddingVoiceSettings.ToolCallAudio> =
                JsonMissing.of(),
            @JsonProperty("use_speaker_boost")
            @ExcludeMissing
            useSpeakerBoost: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("voice_speed")
            @ExcludeMissing
            voiceSpeed: JsonField<Double> = JsonMissing.of(),
        ) : this(
            voice,
            apiKeyRef,
            backgroundAudio,
            expressiveMode,
            language,
            languageBoost,
            languageVoices,
            similarityBoost,
            style,
            temperature,
            toolCallAudio,
            useSpeakerBoost,
            voiceSpeed,
            mutableMapOf(),
        )

        fun toInferenceEmbeddingVoiceSettings(): InferenceEmbeddingVoiceSettings =
            InferenceEmbeddingVoiceSettings.builder()
                .voice(voice)
                .apiKeyRef(apiKeyRef)
                .backgroundAudio(backgroundAudio)
                .expressiveMode(expressiveMode)
                .language(language)
                .languageBoost(languageBoost)
                .languageVoices(languageVoices)
                .similarityBoost(similarityBoost)
                .style(style)
                .temperature(temperature)
                .toolCallAudio(toolCallAudio)
                .useSpeakerBoost(useSpeakerBoost)
                .voiceSpeed(voiceSpeed)
                .build()

        /**
         * The voice to be used by the voice assistant. Check the full list of
         * [available voices](https://developers.telnyx.com/docs/voice/tts/available-voices) via our
         * voices API. To use ElevenLabs, you must reference your ElevenLabs API key as an
         * integration secret under the `api_key_ref` field. See
         * [integration secrets documentation](https://developers.telnyx.com/api-reference/integration-secrets/create-a-secret)
         * for details. For Telnyx voices, use `Telnyx.<model_id>.<voice_id>` (e.g.
         * Telnyx.KokoroTTS.af_heart). For Soniox voices, use `Soniox.tts-rt-v2.<voice_id>` (e.g.
         * Soniox.tts-rt-v2.Emma); every Soniox voice speaks all supported languages. For ElevenLabs
         * voices, use `ElevenLabs.<model_id>.<voice_id>` (e.g.
         * `ElevenLabs.eleven_flash_v2_5.cgSgspJ2msm6clMCkdW9`), with the `ElevenLabs` prefix
         * written exactly as shown. The voice must exist in the ElevenLabs account behind
         * `api_key_ref`, and `<model_id>` must be a model that voice supports: list the exact
         * identifiers with the
         * [Voices API](https://developers.telnyx.com/api-reference/text-to-speech-commands/list-available-voices)
         * by passing `provider=elevenlabs` and your ElevenLabs API key. Voices that list no models,
         * such as instant clones and designed voices, also accept `ElevenLabs.<voice_id>`, which
         * uses ElevenLabs' default model. With `eleven_v3` and `eleven_v4` models only
         * `temperature` is applied; `similarity_boost`, `style`, `use_speaker_boost` and
         * `voice_speed` have no effect. The voice portion of the identifier supports
         * [dynamic variables](https://developers.telnyx.com/docs/inference/ai-assistants/dynamic-variables)
         * using mustache syntax (e.g. `Telnyx.Ultra.{{voice_id}}`). The variable is resolved at
         * call time from your dynamic variables webhook, allowing you to select the voice
         * dynamically per call.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun voice(): String = voice.getRequired("voice")

        /**
         * The `identifier` for an integration secret
         * [/v2/integration_secrets](https://developers.telnyx.com/api-reference/integration-secrets/create-a-secret)
         * that refers to your ElevenLabs API key. Warning: Free plans are unlikely to work with
         * this integration.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun apiKeyRef(): Optional<String> = apiKeyRef.getOptional("api_key_ref")

        /**
         * Optional background audio to play on the call. Use a predefined media bed, or supply a
         * looped MP3 URL. If a media URL is chosen in the portal, customers can preview it before
         * saving.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun backgroundAudio(): Optional<InferenceEmbeddingVoiceSettings.BackgroundAudio> =
            backgroundAudio.getOptional("background_audio")

        /**
         * Enables emotionally expressive speech using SSML emotion tags. When enabled, the
         * assistant uses audio tags like angry, excited, content, and sad to add emotional nuance.
         * Only supported for Telnyx Ultra voices.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun expressiveMode(): Optional<Boolean> = expressiveMode.getOptional("expressive_mode")

        /**
         * Two-letter ISO 639-1 code of the language the voice synthesizes, for example `es`.
         * Applies to Soniox and AssemblyAI voices, which speak every language of their model
         * (AssemblyAI voices speak `en`, `es`, `de`, `fr`, `it`, `pt`). When unset, the voice
         * synthesizes English.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun language(): Optional<String> = language.getOptional("language")

        /**
         * Language hint for speech synthesis. Default is null (no hint). Set to `auto` for
         * automatic language detection. Used by Telnyx Ultra (`Telnyx.Ultra.*`), Telnyx Qwen3TTS
         * (`Telnyx.Qwen3TTS.*`) and MiniMax (`Minimax.*`) voices. The accepted values depend on the
         * voice, and a value the voice does not support is rejected with a `400`. Telnyx Ultra
         * accepts every listed value except `Afrikaans`, `Catalan`, `Chinese,Yue`, `Filipino`,
         * `Nynorsk`, `Persian` and `Slovenian`; `Georgian`, `Kannada`, `Malayalam` and `Tagalog`
         * are accepted only for Telnyx Ultra. Telnyx Qwen3TTS accepts `auto`, `Chinese`, `English`,
         * `French`, `German`, `Italian`, `Japanese`, `Korean`, `Portuguese`, `Russian` and
         * `Spanish`. MiniMax accepts the plain language names except `Bengali`, `Georgian`,
         * `Gujarati`, `Kannada`, `Malayalam`, `Marathi`, `Māori`, `Punjabi`, `Tagalog` and
         * `Telugu`. For any other voice, the API accepts every plain language name except the four
         * that are Telnyx Ultra only; whether the hint has an effect depends on the voice provider.
         * The regional locales in this list are accepted only by Telnyx Ultra voices; other voices
         * reject them with a `400`. Supports dynamic variable templates like `{{caller_language}}`,
         * resolved from the assistant's dynamic variables at fetch time.
         *
         * Only Telnyx Ultra voices additionally accept regional locales in `<base>-<REGION>` form
         * (`es-MX`, `en-GB`, `pt-BR`, …) — the regional locales Cartesia's Sonic 3 synthesis
         * supports, used to select an accent where the voice offers one. A regional value is
         * matched case-insensitively and with underscores normalized (`ES-mx` and `es_mx` both save
         * as `es-MX`); a value that is not a supported locale is rejected with a `400`. This list
         * mirrors the accepted regional locales; the plain names above stay accepted.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun languageBoost(): Optional<InferenceEmbeddingVoiceSettings.LanguageBoost> =
            languageBoost.getOptional("language_boost")

        /**
         * Per-language voice settings for AI Assistants: when the caller's language is detected,
         * the assistant switches to the matching entry for the rest of the call. Each entry is a
         * voice settings object plus the two-letter ISO 639-1 `language` it applies to; fields the
         * entry leaves unset are inherited from these voice settings, and a detected language with
         * no entry keeps these voice settings. Set `language_voices` only on the assistant's
         * `voice_settings`, not on a conversation-flow node. Voice switching runs only while the
         * transcription language is `auto`, `auto_beta`, or `multi`, and only detections at or
         * above the runtime confidence gate (default 0.7) switch the voice. Entries cannot use
         * OpenAI Live, PersonaPlex, NemotronLabs VoiceChat, or Grok voices, and the same
         * restriction applies to the assistant's own voice: setting `language_voices` is rejected
         * when the assistant's voice is one of these. An entry's `language` must be a language its
         * voice speaks, and for Soniox and AssemblyAI voices it is also the synthesis language. At
         * most 10 entries.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun languageVoices(): Optional<List<InferenceEmbeddingVoiceSettings.LanguageVoice>> =
            languageVoices.getOptional("language_voices")

        /**
         * Determines how closely the AI should adhere to the original voice when attempting to
         * replicate it. Only applicable when using ElevenLabs.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun similarityBoost(): Optional<Double> = similarityBoost.getOptional("similarity_boost")

        /**
         * Determines the style exaggeration of the voice. Amplifies speaker style but consumes
         * additional resources when set above 0. Only applicable when using ElevenLabs.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun style(): Optional<Double> = style.getOptional("style")

        /**
         * Determines how stable the voice is and the randomness between each generation. Lower
         * values create a broader emotional range; higher values produce more consistent,
         * monotonous output. Only applicable when using ElevenLabs, where it sets the voice's
         * stability. When unset, the stability saved on the voice in your ElevenLabs account
         * applies.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun temperature(): Optional<Double> = temperature.getOptional("temperature")

        /**
         * Optional sound played to the caller while the assistant runs a tool (for example a
         * webhook or MCP tool). It replaces the background audio until the tool responds, then the
         * background audio resumes. Defaults to null, which plays no sound; send `null` on update
         * to clear it. Not played in conference calls.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun toolCallAudio(): Optional<InferenceEmbeddingVoiceSettings.ToolCallAudio> =
            toolCallAudio.getOptional("tool_call_audio")

        /**
         * Amplifies similarity to the original speaker voice. Increases computational load and
         * latency slightly. Only applicable when using ElevenLabs.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun useSpeakerBoost(): Optional<Boolean> = useSpeakerBoost.getOptional("use_speaker_boost")

        /**
         * The speed of the voice in the range [0.6, 1.5]. 1.0 is the default speed. Larger numbers
         * make the voice faster, smaller numbers make it slower. Applies to Telnyx `Ultra` voices;
         * values outside this range are rejected by the synthesis engine. Soniox voices support a
         * speed range of 0.7 to 1.3. For ElevenLabs voices this sets the ElevenLabs speed, limited
         * to 0.7 to 1.2: values outside that range are clamped to the nearest bound.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun voiceSpeed(): Optional<Double> = voiceSpeed.getOptional("voice_speed")

        /**
         * Returns the raw JSON value of [voice].
         *
         * Unlike [voice], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("voice") @ExcludeMissing fun _voice(): JsonField<String> = voice

        /**
         * Returns the raw JSON value of [apiKeyRef].
         *
         * Unlike [apiKeyRef], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("api_key_ref") @ExcludeMissing fun _apiKeyRef(): JsonField<String> = apiKeyRef

        /**
         * Returns the raw JSON value of [backgroundAudio].
         *
         * Unlike [backgroundAudio], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("background_audio")
        @ExcludeMissing
        fun _backgroundAudio(): JsonField<InferenceEmbeddingVoiceSettings.BackgroundAudio> =
            backgroundAudio

        /**
         * Returns the raw JSON value of [expressiveMode].
         *
         * Unlike [expressiveMode], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("expressive_mode")
        @ExcludeMissing
        fun _expressiveMode(): JsonField<Boolean> = expressiveMode

        /**
         * Returns the raw JSON value of [language].
         *
         * Unlike [language], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("language") @ExcludeMissing fun _language(): JsonField<String> = language

        /**
         * Returns the raw JSON value of [languageBoost].
         *
         * Unlike [languageBoost], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("language_boost")
        @ExcludeMissing
        fun _languageBoost(): JsonField<InferenceEmbeddingVoiceSettings.LanguageBoost> =
            languageBoost

        /**
         * Returns the raw JSON value of [languageVoices].
         *
         * Unlike [languageVoices], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("language_voices")
        @ExcludeMissing
        fun _languageVoices(): JsonField<List<InferenceEmbeddingVoiceSettings.LanguageVoice>> =
            languageVoices

        /**
         * Returns the raw JSON value of [similarityBoost].
         *
         * Unlike [similarityBoost], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("similarity_boost")
        @ExcludeMissing
        fun _similarityBoost(): JsonField<Double> = similarityBoost

        /**
         * Returns the raw JSON value of [style].
         *
         * Unlike [style], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("style") @ExcludeMissing fun _style(): JsonField<Double> = style

        /**
         * Returns the raw JSON value of [temperature].
         *
         * Unlike [temperature], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("temperature")
        @ExcludeMissing
        fun _temperature(): JsonField<Double> = temperature

        /**
         * Returns the raw JSON value of [toolCallAudio].
         *
         * Unlike [toolCallAudio], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("tool_call_audio")
        @ExcludeMissing
        fun _toolCallAudio(): JsonField<InferenceEmbeddingVoiceSettings.ToolCallAudio> =
            toolCallAudio

        /**
         * Returns the raw JSON value of [useSpeakerBoost].
         *
         * Unlike [useSpeakerBoost], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("use_speaker_boost")
        @ExcludeMissing
        fun _useSpeakerBoost(): JsonField<Boolean> = useSpeakerBoost

        /**
         * Returns the raw JSON value of [voiceSpeed].
         *
         * Unlike [voiceSpeed], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("voice_speed")
        @ExcludeMissing
        fun _voiceSpeed(): JsonField<Double> = voiceSpeed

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

            /**
             * Returns a mutable builder for constructing an instance of [VoiceSettings].
             *
             * The following fields are required:
             * ```java
             * .voice()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [VoiceSettings]. */
        class Builder internal constructor() {

            private var voice: JsonField<String>? = null
            private var apiKeyRef: JsonField<String> = JsonMissing.of()
            private var backgroundAudio:
                JsonField<InferenceEmbeddingVoiceSettings.BackgroundAudio> =
                JsonMissing.of()
            private var expressiveMode: JsonField<Boolean> = JsonMissing.of()
            private var language: JsonField<String> = JsonMissing.of()
            private var languageBoost: JsonField<InferenceEmbeddingVoiceSettings.LanguageBoost> =
                JsonMissing.of()
            private var languageVoices:
                JsonField<MutableList<InferenceEmbeddingVoiceSettings.LanguageVoice>>? =
                null
            private var similarityBoost: JsonField<Double> = JsonMissing.of()
            private var style: JsonField<Double> = JsonMissing.of()
            private var temperature: JsonField<Double> = JsonMissing.of()
            private var toolCallAudio: JsonField<InferenceEmbeddingVoiceSettings.ToolCallAudio> =
                JsonMissing.of()
            private var useSpeakerBoost: JsonField<Boolean> = JsonMissing.of()
            private var voiceSpeed: JsonField<Double> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(voiceSettings: VoiceSettings) = apply {
                voice = voiceSettings.voice
                apiKeyRef = voiceSettings.apiKeyRef
                backgroundAudio = voiceSettings.backgroundAudio
                expressiveMode = voiceSettings.expressiveMode
                language = voiceSettings.language
                languageBoost = voiceSettings.languageBoost
                languageVoices = voiceSettings.languageVoices.map { it.toMutableList() }
                similarityBoost = voiceSettings.similarityBoost
                style = voiceSettings.style
                temperature = voiceSettings.temperature
                toolCallAudio = voiceSettings.toolCallAudio
                useSpeakerBoost = voiceSettings.useSpeakerBoost
                voiceSpeed = voiceSettings.voiceSpeed
                additionalProperties = voiceSettings.additionalProperties.toMutableMap()
            }

            /**
             * The voice to be used by the voice assistant. Check the full list of
             * [available voices](https://developers.telnyx.com/docs/voice/tts/available-voices) via
             * our voices API. To use ElevenLabs, you must reference your ElevenLabs API key as an
             * integration secret under the `api_key_ref` field. See
             * [integration secrets documentation](https://developers.telnyx.com/api-reference/integration-secrets/create-a-secret)
             * for details. For Telnyx voices, use `Telnyx.<model_id>.<voice_id>` (e.g.
             * Telnyx.KokoroTTS.af_heart). For Soniox voices, use `Soniox.tts-rt-v2.<voice_id>`
             * (e.g. Soniox.tts-rt-v2.Emma); every Soniox voice speaks all supported languages. For
             * ElevenLabs voices, use `ElevenLabs.<model_id>.<voice_id>` (e.g.
             * `ElevenLabs.eleven_flash_v2_5.cgSgspJ2msm6clMCkdW9`), with the `ElevenLabs` prefix
             * written exactly as shown. The voice must exist in the ElevenLabs account behind
             * `api_key_ref`, and `<model_id>` must be a model that voice supports: list the exact
             * identifiers with the
             * [Voices API](https://developers.telnyx.com/api-reference/text-to-speech-commands/list-available-voices)
             * by passing `provider=elevenlabs` and your ElevenLabs API key. Voices that list no
             * models, such as instant clones and designed voices, also accept
             * `ElevenLabs.<voice_id>`, which uses ElevenLabs' default model. With `eleven_v3` and
             * `eleven_v4` models only `temperature` is applied; `similarity_boost`, `style`,
             * `use_speaker_boost` and `voice_speed` have no effect. The voice portion of the
             * identifier supports
             * [dynamic variables](https://developers.telnyx.com/docs/inference/ai-assistants/dynamic-variables)
             * using mustache syntax (e.g. `Telnyx.Ultra.{{voice_id}}`). The variable is resolved at
             * call time from your dynamic variables webhook, allowing you to select the voice
             * dynamically per call.
             */
            fun voice(voice: String) = voice(JsonField.of(voice))

            /**
             * Sets [Builder.voice] to an arbitrary JSON value.
             *
             * You should usually call [Builder.voice] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun voice(voice: JsonField<String>) = apply { this.voice = voice }

            /**
             * The `identifier` for an integration secret
             * [/v2/integration_secrets](https://developers.telnyx.com/api-reference/integration-secrets/create-a-secret)
             * that refers to your ElevenLabs API key. Warning: Free plans are unlikely to work with
             * this integration.
             */
            fun apiKeyRef(apiKeyRef: String) = apiKeyRef(JsonField.of(apiKeyRef))

            /**
             * Sets [Builder.apiKeyRef] to an arbitrary JSON value.
             *
             * You should usually call [Builder.apiKeyRef] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun apiKeyRef(apiKeyRef: JsonField<String>) = apply { this.apiKeyRef = apiKeyRef }

            /**
             * Optional background audio to play on the call. Use a predefined media bed, or supply
             * a looped MP3 URL. If a media URL is chosen in the portal, customers can preview it
             * before saving.
             */
            fun backgroundAudio(backgroundAudio: InferenceEmbeddingVoiceSettings.BackgroundAudio) =
                backgroundAudio(JsonField.of(backgroundAudio))

            /**
             * Sets [Builder.backgroundAudio] to an arbitrary JSON value.
             *
             * You should usually call [Builder.backgroundAudio] with a well-typed
             * [InferenceEmbeddingVoiceSettings.BackgroundAudio] value instead. This method is
             * primarily for setting the field to an undocumented or not yet supported value.
             */
            fun backgroundAudio(
                backgroundAudio: JsonField<InferenceEmbeddingVoiceSettings.BackgroundAudio>
            ) = apply { this.backgroundAudio = backgroundAudio }

            /**
             * Alias for calling [backgroundAudio] with
             * `InferenceEmbeddingVoiceSettings.BackgroundAudio.ofPredefinedMedia(predefinedMedia)`.
             */
            fun backgroundAudio(
                predefinedMedia: InferenceEmbeddingVoiceSettings.BackgroundAudio.PredefinedMedia
            ) =
                backgroundAudio(
                    InferenceEmbeddingVoiceSettings.BackgroundAudio.ofPredefinedMedia(
                        predefinedMedia
                    )
                )

            /**
             * Alias for calling [backgroundAudio] with
             * `InferenceEmbeddingVoiceSettings.BackgroundAudio.ofMediaUrl(mediaUrl)`.
             */
            fun backgroundAudio(
                mediaUrl: InferenceEmbeddingVoiceSettings.BackgroundAudio.MediaUrl
            ) =
                backgroundAudio(
                    InferenceEmbeddingVoiceSettings.BackgroundAudio.ofMediaUrl(mediaUrl)
                )

            /**
             * Alias for calling [backgroundAudio] with
             * `InferenceEmbeddingVoiceSettings.BackgroundAudio.ofMediaName(mediaName)`.
             */
            fun backgroundAudio(
                mediaName: InferenceEmbeddingVoiceSettings.BackgroundAudio.MediaName
            ) =
                backgroundAudio(
                    InferenceEmbeddingVoiceSettings.BackgroundAudio.ofMediaName(mediaName)
                )

            /**
             * Enables emotionally expressive speech using SSML emotion tags. When enabled, the
             * assistant uses audio tags like angry, excited, content, and sad to add emotional
             * nuance. Only supported for Telnyx Ultra voices.
             */
            fun expressiveMode(expressiveMode: Boolean) =
                expressiveMode(JsonField.of(expressiveMode))

            /**
             * Sets [Builder.expressiveMode] to an arbitrary JSON value.
             *
             * You should usually call [Builder.expressiveMode] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun expressiveMode(expressiveMode: JsonField<Boolean>) = apply {
                this.expressiveMode = expressiveMode
            }

            /**
             * Two-letter ISO 639-1 code of the language the voice synthesizes, for example `es`.
             * Applies to Soniox and AssemblyAI voices, which speak every language of their model
             * (AssemblyAI voices speak `en`, `es`, `de`, `fr`, `it`, `pt`). When unset, the voice
             * synthesizes English.
             */
            fun language(language: String?) = language(JsonField.ofNullable(language))

            /** Alias for calling [Builder.language] with `language.orElse(null)`. */
            fun language(language: Optional<String>) = language(language.getOrNull())

            /**
             * Sets [Builder.language] to an arbitrary JSON value.
             *
             * You should usually call [Builder.language] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun language(language: JsonField<String>) = apply { this.language = language }

            /**
             * Language hint for speech synthesis. Default is null (no hint). Set to `auto` for
             * automatic language detection. Used by Telnyx Ultra (`Telnyx.Ultra.*`), Telnyx
             * Qwen3TTS (`Telnyx.Qwen3TTS.*`) and MiniMax (`Minimax.*`) voices. The accepted values
             * depend on the voice, and a value the voice does not support is rejected with a `400`.
             * Telnyx Ultra accepts every listed value except `Afrikaans`, `Catalan`, `Chinese,Yue`,
             * `Filipino`, `Nynorsk`, `Persian` and `Slovenian`; `Georgian`, `Kannada`, `Malayalam`
             * and `Tagalog` are accepted only for Telnyx Ultra. Telnyx Qwen3TTS accepts `auto`,
             * `Chinese`, `English`, `French`, `German`, `Italian`, `Japanese`, `Korean`,
             * `Portuguese`, `Russian` and `Spanish`. MiniMax accepts the plain language names
             * except `Bengali`, `Georgian`, `Gujarati`, `Kannada`, `Malayalam`, `Marathi`, `Māori`,
             * `Punjabi`, `Tagalog` and `Telugu`. For any other voice, the API accepts every plain
             * language name except the four that are Telnyx Ultra only; whether the hint has an
             * effect depends on the voice provider. The regional locales in this list are accepted
             * only by Telnyx Ultra voices; other voices reject them with a `400`. Supports dynamic
             * variable templates like `{{caller_language}}`, resolved from the assistant's dynamic
             * variables at fetch time.
             *
             * Only Telnyx Ultra voices additionally accept regional locales in `<base>-<REGION>`
             * form (`es-MX`, `en-GB`, `pt-BR`, …) — the regional locales Cartesia's Sonic 3
             * synthesis supports, used to select an accent where the voice offers one. A regional
             * value is matched case-insensitively and with underscores normalized (`ES-mx` and
             * `es_mx` both save as `es-MX`); a value that is not a supported locale is rejected
             * with a `400`. This list mirrors the accepted regional locales; the plain names above
             * stay accepted.
             */
            fun languageBoost(languageBoost: InferenceEmbeddingVoiceSettings.LanguageBoost) =
                languageBoost(JsonField.of(languageBoost))

            /**
             * Sets [Builder.languageBoost] to an arbitrary JSON value.
             *
             * You should usually call [Builder.languageBoost] with a well-typed
             * [InferenceEmbeddingVoiceSettings.LanguageBoost] value instead. This method is
             * primarily for setting the field to an undocumented or not yet supported value.
             */
            fun languageBoost(
                languageBoost: JsonField<InferenceEmbeddingVoiceSettings.LanguageBoost>
            ) = apply { this.languageBoost = languageBoost }

            /**
             * Sets [languageBoost] to an arbitrary [String].
             *
             * You should usually call [languageBoost] with a well-typed
             * [InferenceEmbeddingVoiceSettings.LanguageBoost] constant instead. This method is
             * primarily for setting the field to an undocumented or not yet supported value.
             */
            fun languageBoost(value: String) =
                languageBoost(InferenceEmbeddingVoiceSettings.LanguageBoost.of(value))

            /**
             * Per-language voice settings for AI Assistants: when the caller's language is
             * detected, the assistant switches to the matching entry for the rest of the call. Each
             * entry is a voice settings object plus the two-letter ISO 639-1 `language` it applies
             * to; fields the entry leaves unset are inherited from these voice settings, and a
             * detected language with no entry keeps these voice settings. Set `language_voices`
             * only on the assistant's `voice_settings`, not on a conversation-flow node. Voice
             * switching runs only while the transcription language is `auto`, `auto_beta`, or
             * `multi`, and only detections at or above the runtime confidence gate (default 0.7)
             * switch the voice. Entries cannot use OpenAI Live, PersonaPlex, NemotronLabs
             * VoiceChat, or Grok voices, and the same restriction applies to the assistant's own
             * voice: setting `language_voices` is rejected when the assistant's voice is one of
             * these. An entry's `language` must be a language its voice speaks, and for Soniox and
             * AssemblyAI voices it is also the synthesis language. At most 10 entries.
             */
            fun languageVoices(
                languageVoices: List<InferenceEmbeddingVoiceSettings.LanguageVoice>?
            ) = languageVoices(JsonField.ofNullable(languageVoices))

            /** Alias for calling [Builder.languageVoices] with `languageVoices.orElse(null)`. */
            fun languageVoices(
                languageVoices: Optional<List<InferenceEmbeddingVoiceSettings.LanguageVoice>>
            ) = languageVoices(languageVoices.getOrNull())

            /**
             * Sets [Builder.languageVoices] to an arbitrary JSON value.
             *
             * You should usually call [Builder.languageVoices] with a well-typed
             * `List<InferenceEmbeddingVoiceSettings.LanguageVoice>` value instead. This method is
             * primarily for setting the field to an undocumented or not yet supported value.
             */
            fun languageVoices(
                languageVoices: JsonField<List<InferenceEmbeddingVoiceSettings.LanguageVoice>>
            ) = apply { this.languageVoices = languageVoices.map { it.toMutableList() } }

            /**
             * Adds a single [InferenceEmbeddingVoiceSettings.LanguageVoice] to [languageVoices].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addLanguageVoice(languageVoice: InferenceEmbeddingVoiceSettings.LanguageVoice) =
                apply {
                    languageVoices =
                        (languageVoices ?: JsonField.of(mutableListOf())).also {
                            checkKnown("languageVoices", it).add(languageVoice)
                        }
                }

            /**
             * Determines how closely the AI should adhere to the original voice when attempting to
             * replicate it. Only applicable when using ElevenLabs.
             */
            fun similarityBoost(similarityBoost: Double) =
                similarityBoost(JsonField.of(similarityBoost))

            /**
             * Sets [Builder.similarityBoost] to an arbitrary JSON value.
             *
             * You should usually call [Builder.similarityBoost] with a well-typed [Double] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun similarityBoost(similarityBoost: JsonField<Double>) = apply {
                this.similarityBoost = similarityBoost
            }

            /**
             * Determines the style exaggeration of the voice. Amplifies speaker style but consumes
             * additional resources when set above 0. Only applicable when using ElevenLabs.
             */
            fun style(style: Double) = style(JsonField.of(style))

            /**
             * Sets [Builder.style] to an arbitrary JSON value.
             *
             * You should usually call [Builder.style] with a well-typed [Double] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun style(style: JsonField<Double>) = apply { this.style = style }

            /**
             * Determines how stable the voice is and the randomness between each generation. Lower
             * values create a broader emotional range; higher values produce more consistent,
             * monotonous output. Only applicable when using ElevenLabs, where it sets the voice's
             * stability. When unset, the stability saved on the voice in your ElevenLabs account
             * applies.
             */
            fun temperature(temperature: Double) = temperature(JsonField.of(temperature))

            /**
             * Sets [Builder.temperature] to an arbitrary JSON value.
             *
             * You should usually call [Builder.temperature] with a well-typed [Double] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun temperature(temperature: JsonField<Double>) = apply {
                this.temperature = temperature
            }

            /**
             * Optional sound played to the caller while the assistant runs a tool (for example a
             * webhook or MCP tool). It replaces the background audio until the tool responds, then
             * the background audio resumes. Defaults to null, which plays no sound; send `null` on
             * update to clear it. Not played in conference calls.
             */
            fun toolCallAudio(toolCallAudio: InferenceEmbeddingVoiceSettings.ToolCallAudio?) =
                toolCallAudio(JsonField.ofNullable(toolCallAudio))

            /** Alias for calling [Builder.toolCallAudio] with `toolCallAudio.orElse(null)`. */
            fun toolCallAudio(
                toolCallAudio: Optional<InferenceEmbeddingVoiceSettings.ToolCallAudio>
            ) = toolCallAudio(toolCallAudio.getOrNull())

            /**
             * Sets [Builder.toolCallAudio] to an arbitrary JSON value.
             *
             * You should usually call [Builder.toolCallAudio] with a well-typed
             * [InferenceEmbeddingVoiceSettings.ToolCallAudio] value instead. This method is
             * primarily for setting the field to an undocumented or not yet supported value.
             */
            fun toolCallAudio(
                toolCallAudio: JsonField<InferenceEmbeddingVoiceSettings.ToolCallAudio>
            ) = apply { this.toolCallAudio = toolCallAudio }

            /**
             * Alias for calling [toolCallAudio] with
             * `InferenceEmbeddingVoiceSettings.ToolCallAudio.ofPredefinedMedia(predefinedMedia)`.
             */
            fun toolCallAudio(
                predefinedMedia: InferenceEmbeddingVoiceSettings.ToolCallAudio.PredefinedMedia
            ) =
                toolCallAudio(
                    InferenceEmbeddingVoiceSettings.ToolCallAudio.ofPredefinedMedia(predefinedMedia)
                )

            /**
             * Alias for calling [toolCallAudio] with
             * `InferenceEmbeddingVoiceSettings.ToolCallAudio.ofMediaUrl(mediaUrl)`.
             */
            fun toolCallAudio(mediaUrl: InferenceEmbeddingVoiceSettings.ToolCallAudio.MediaUrl) =
                toolCallAudio(InferenceEmbeddingVoiceSettings.ToolCallAudio.ofMediaUrl(mediaUrl))

            /**
             * Amplifies similarity to the original speaker voice. Increases computational load and
             * latency slightly. Only applicable when using ElevenLabs.
             */
            fun useSpeakerBoost(useSpeakerBoost: Boolean) =
                useSpeakerBoost(JsonField.of(useSpeakerBoost))

            /**
             * Sets [Builder.useSpeakerBoost] to an arbitrary JSON value.
             *
             * You should usually call [Builder.useSpeakerBoost] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun useSpeakerBoost(useSpeakerBoost: JsonField<Boolean>) = apply {
                this.useSpeakerBoost = useSpeakerBoost
            }

            /**
             * The speed of the voice in the range [0.6, 1.5]. 1.0 is the default speed. Larger
             * numbers make the voice faster, smaller numbers make it slower. Applies to Telnyx
             * `Ultra` voices; values outside this range are rejected by the synthesis engine.
             * Soniox voices support a speed range of 0.7 to 1.3. For ElevenLabs voices this sets
             * the ElevenLabs speed, limited to 0.7 to 1.2: values outside that range are clamped to
             * the nearest bound.
             */
            fun voiceSpeed(voiceSpeed: Double) = voiceSpeed(JsonField.of(voiceSpeed))

            /**
             * Sets [Builder.voiceSpeed] to an arbitrary JSON value.
             *
             * You should usually call [Builder.voiceSpeed] with a well-typed [Double] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun voiceSpeed(voiceSpeed: JsonField<Double>) = apply { this.voiceSpeed = voiceSpeed }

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
             * Returns an immutable instance of [VoiceSettings].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .voice()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): VoiceSettings =
                VoiceSettings(
                    checkRequired("voice", voice),
                    apiKeyRef,
                    backgroundAudio,
                    expressiveMode,
                    language,
                    languageBoost,
                    (languageVoices ?: JsonMissing.of()).map { it.toImmutable() },
                    similarityBoost,
                    style,
                    temperature,
                    toolCallAudio,
                    useSpeakerBoost,
                    voiceSpeed,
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
        fun validate(): VoiceSettings = apply {
            if (validated) {
                return@apply
            }

            voice()
            apiKeyRef()
            backgroundAudio().ifPresent { it.validate() }
            expressiveMode()
            language()
            languageBoost()
            languageVoices().ifPresent { it.forEach { it.validate() } }
            similarityBoost()
            style()
            temperature()
            toolCallAudio().ifPresent { it.validate() }
            useSpeakerBoost()
            voiceSpeed()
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
            (if (voice.asKnown().isPresent) 1 else 0) +
                (if (apiKeyRef.asKnown().isPresent) 1 else 0) +
                (backgroundAudio.asKnown().getOrNull()?.validity() ?: 0) +
                (if (expressiveMode.asKnown().isPresent) 1 else 0) +
                (if (language.asKnown().isPresent) 1 else 0) +
                (if (languageBoost.asKnown().isPresent) 1 else 0) +
                (languageVoices.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (if (similarityBoost.asKnown().isPresent) 1 else 0) +
                (if (style.asKnown().isPresent) 1 else 0) +
                (if (temperature.asKnown().isPresent) 1 else 0) +
                (toolCallAudio.asKnown().getOrNull()?.validity() ?: 0) +
                (if (useSpeakerBoost.asKnown().isPresent) 1 else 0) +
                (if (voiceSpeed.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is VoiceSettings &&
                voice == other.voice &&
                apiKeyRef == other.apiKeyRef &&
                backgroundAudio == other.backgroundAudio &&
                expressiveMode == other.expressiveMode &&
                language == other.language &&
                languageBoost == other.languageBoost &&
                languageVoices == other.languageVoices &&
                similarityBoost == other.similarityBoost &&
                style == other.style &&
                temperature == other.temperature &&
                toolCallAudio == other.toolCallAudio &&
                useSpeakerBoost == other.useSpeakerBoost &&
                voiceSpeed == other.voiceSpeed &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                voice,
                apiKeyRef,
                backgroundAudio,
                expressiveMode,
                language,
                languageBoost,
                languageVoices,
                similarityBoost,
                style,
                temperature,
                toolCallAudio,
                useSpeakerBoost,
                voiceSpeed,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "VoiceSettings{voice=$voice, apiKeyRef=$apiKeyRef, backgroundAudio=$backgroundAudio, expressiveMode=$expressiveMode, language=$language, languageBoost=$languageBoost, languageVoices=$languageVoices, similarityBoost=$similarityBoost, style=$style, temperature=$temperature, toolCallAudio=$toolCallAudio, useSpeakerBoost=$useSpeakerBoost, voiceSpeed=$voiceSpeed, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is FlowNodeReq &&
            id == other.id &&
            instructions == other.instructions &&
            externalLlm == other.externalLlm &&
            instructionsMode == other.instructionsMode &&
            llmApiKeyRef == other.llmApiKeyRef &&
            model == other.model &&
            name == other.name &&
            position == other.position &&
            sharedToolIds == other.sharedToolIds &&
            toolsMode == other.toolsMode &&
            transcription == other.transcription &&
            type == other.type &&
            voiceSettings == other.voiceSettings &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            instructions,
            externalLlm,
            instructionsMode,
            llmApiKeyRef,
            model,
            name,
            position,
            sharedToolIds,
            toolsMode,
            transcription,
            type,
            voiceSettings,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "FlowNodeReq{id=$id, instructions=$instructions, externalLlm=$externalLlm, instructionsMode=$instructionsMode, llmApiKeyRef=$llmApiKeyRef, model=$model, name=$name, position=$position, sharedToolIds=$sharedToolIds, toolsMode=$toolsMode, transcription=$transcription, type=$type, voiceSettings=$voiceSettings, additionalProperties=$additionalProperties}"
}
