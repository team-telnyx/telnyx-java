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
import com.telnyx.sdk.core.toImmutable
import com.telnyx.sdk.errors.TelnyxInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class TelephonySettings
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val conversationEndedFullHistory: JsonField<Boolean>,
    private val defaultTexmlAppId: JsonField<String>,
    private val disableDtmf: JsonField<Boolean>,
    private val fallbackDestination: JsonField<String>,
    private val greetingDelayMs: JsonField<Long>,
    private val noiseSuppression: JsonField<NoiseSuppression>,
    private val noiseSuppressionConfig: JsonField<NoiseSuppressionConfig>,
    private val recordingSettings: JsonField<RecordingSettings>,
    private val sendConversationMessageEvents: JsonField<Boolean>,
    private val sendMessageHistoryUpdates: JsonField<Boolean>,
    private val supportsUnauthenticatedWebCalls: JsonField<Boolean>,
    private val timeLimitSecs: JsonField<Long>,
    private val userIdleReplySecs: JsonField<Long>,
    private val userIdleTimeoutSecs: JsonField<Long>,
    private val voicemailDetection: JsonField<VoicemailDetection>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("conversation_ended_full_history")
        @ExcludeMissing
        conversationEndedFullHistory: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("default_texml_app_id")
        @ExcludeMissing
        defaultTexmlAppId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("disable_dtmf")
        @ExcludeMissing
        disableDtmf: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("fallback_destination")
        @ExcludeMissing
        fallbackDestination: JsonField<String> = JsonMissing.of(),
        @JsonProperty("greeting_delay_ms")
        @ExcludeMissing
        greetingDelayMs: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("noise_suppression")
        @ExcludeMissing
        noiseSuppression: JsonField<NoiseSuppression> = JsonMissing.of(),
        @JsonProperty("noise_suppression_config")
        @ExcludeMissing
        noiseSuppressionConfig: JsonField<NoiseSuppressionConfig> = JsonMissing.of(),
        @JsonProperty("recording_settings")
        @ExcludeMissing
        recordingSettings: JsonField<RecordingSettings> = JsonMissing.of(),
        @JsonProperty("send_conversation_message_events")
        @ExcludeMissing
        sendConversationMessageEvents: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("send_message_history_updates")
        @ExcludeMissing
        sendMessageHistoryUpdates: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("supports_unauthenticated_web_calls")
        @ExcludeMissing
        supportsUnauthenticatedWebCalls: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("time_limit_secs")
        @ExcludeMissing
        timeLimitSecs: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("user_idle_reply_secs")
        @ExcludeMissing
        userIdleReplySecs: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("user_idle_timeout_secs")
        @ExcludeMissing
        userIdleTimeoutSecs: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("voicemail_detection")
        @ExcludeMissing
        voicemailDetection: JsonField<VoicemailDetection> = JsonMissing.of(),
    ) : this(
        conversationEndedFullHistory,
        defaultTexmlAppId,
        disableDtmf,
        fallbackDestination,
        greetingDelayMs,
        noiseSuppression,
        noiseSuppressionConfig,
        recordingSettings,
        sendConversationMessageEvents,
        sendMessageHistoryUpdates,
        supportsUnauthenticatedWebCalls,
        timeLimitSecs,
        userIdleReplySecs,
        userIdleTimeoutSecs,
        voicemailDetection,
        mutableMapOf(),
    )

    /**
     * When enabled, the `messages` array of the `call.conversation.ended` webhook contains the full
     * conversation history in order: user and assistant turns, assistant tool calls (`tool_calls`),
     * tool results (`role: tool` with `tool_call_id`), and informational `system` and `developer`
     * entries. The assistant's instructions are never included. When disabled, `messages` contains
     * only user and assistant text turns.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun conversationEndedFullHistory(): Optional<Boolean> =
        conversationEndedFullHistory.getOptional("conversation_ended_full_history")

    /**
     * Default Texml App used for voice calls with your assistant. This will be created
     * automatically on assistant creation.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun defaultTexmlAppId(): Optional<String> =
        defaultTexmlAppId.getOptional("default_texml_app_id")

    /**
     * Disable inbound DTMF for the entire call. Must be set to true if a 'pay' tool is configured
     * anywhere on the assistant — on the main tool array or on any workflow node — enforced at
     * write time.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun disableDtmf(): Optional<Boolean> = disableDtmf.getOptional("disable_dtmf")

    /**
     * Destination number or SIP URI to transfer the caller to when the AI conversation ends
     * abnormally, for example because of an assistant-side error, so the caller is not left in dead
     * air. This only fires for abnormal ends: it does not fire when the conversation ends on
     * purpose (the caller hung up, the assistant completed normally, the caller hung up after a
     * relay handoff, or voicemail was detected), and it does not fire when the assistant already
     * transferred or bridged the call.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun fallbackDestination(): Optional<String> =
        fallbackDestination.getOptional("fallback_destination")

    /**
     * Milliseconds to wait after an inbound call is answered before the assistant starts and speaks
     * its greeting. Increase it if the beginning of the greeting is cut off on some connections
     * (for example, WebRTC calls). When unset (`null`), the platform default of 250 ms is used. Set
     * to `0` to start without a delay. Maximum 2000.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun greetingDelayMs(): Optional<Long> = greetingDelayMs.getOptional("greeting_delay_ms")

    /**
     * The noise suppression engine to use. 'aicoustics' is STT-optimized and recommended for AI
     * assistants (configure through noise_suppression_config). Use 'disabled' to turn off noise
     * suppression.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun noiseSuppression(): Optional<NoiseSuppression> =
        noiseSuppression.getOptional("noise_suppression")

    /**
     * Configuration for noise suppression. Applicable fields depend on the engine:
     * 'attenuation_limit' and 'mode' only when noise_suppression is 'deepfilternet'; 'family',
     * 'size' and 'enhancement_level' only when noise_suppression is 'aicoustics'.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun noiseSuppressionConfig(): Optional<NoiseSuppressionConfig> =
        noiseSuppressionConfig.getOptional("noise_suppression_config")

    /**
     * Configuration for call recording format and channel settings.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun recordingSettings(): Optional<RecordingSettings> =
        recordingSettings.getOptional("recording_settings")

    /**
     * Whether the assistant sends a
     * [`call.conversation.messages_added`](/api-reference/callbacks/call-conversation-messages-added)
     * webhook carrying only the messages added since the previous one, once per conversation turn.
     * A lighter alternative to `send_message_history_updates`, which sends the full history each
     * time. On TeXML the event is delivered as a callback with
     * `CallStatus=conversation_messages_added` to the `conversationMessagesCallback` URL of
     * `<AIAssistant>`, otherwise to the call's `StatusCallback` and every `StatusCallbacks` URL.
     * Only sent when the assistant's data retention is enabled: the messages are reported as they
     * are stored.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun sendConversationMessageEvents(): Optional<Boolean> =
        sendConversationMessageEvents.getOptional("send_conversation_message_events")

    /**
     * Whether the assistant sends a `call.ai_gather.message_history_updated` webhook with the full
     * message history every time the conversation history changes. Leave unset to inherit the
     * `send_message_history_updates` value from the `ai_assistant_start` or `gather_using_ai`
     * command that started the conversation. Setting it here is authoritative: `true` turns the
     * webhooks on even when the start command did not request them, and `false` turns them off even
     * when it did. Messages exchanged during a private warm transfer acceptance phase are never
     * included. On TeXML the update is delivered as a callback with
     * `CallStatus=message_history_updated` and the history in `MessageHistory`, to the
     * `conversationMessagesCallback` URL of `<AIAssistant>`, otherwise to the call's
     * `StatusCallback` and every `StatusCallbacks` URL.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun sendMessageHistoryUpdates(): Optional<Boolean> =
        sendMessageHistoryUpdates.getOptional("send_message_history_updates")

    /**
     * When enabled, allows users to interact with your AI assistant directly from your website
     * without requiring authentication. This is required for FE widgets that work with assistants
     * that have telephony enabled.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun supportsUnauthenticatedWebCalls(): Optional<Boolean> =
        supportsUnauthenticatedWebCalls.getOptional("supports_unauthenticated_web_calls")

    /**
     * Maximum duration in seconds for the AI assistant to participate on the call. When this limit
     * is reached the assistant will be stopped. Stopping the assistant does not itself hang up the
     * call, and what happens next depends on how the assistant is running. On Call Control
     * (ai_assistant_start) the call leg stays connected and continues to be billed until it is hung
     * up (for example with the Hangup call command) or until the call ends for another reason. On
     * TeXML, the assistant's `<Connect><AIAssistant>` instruction ends; in the default TeXML setup
     * for assistants no instructions follow it, so the call is hung up. Your application receives a
     * call.conversation.ended webhook when the assistant stops. This limit does not apply to
     * portions of a call without an active assistant (for instance, a call transferred to a human
     * representative).
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun timeLimitSecs(): Optional<Long> = timeLimitSecs.getOptional("time_limit_secs")

    /**
     * Duration in seconds of end user silence before the assistant checks in on the user. When this
     * limit is reached the assistant will prompt the user to respond. This is distinct from
     * user_idle_timeout_secs which stops the assistant entirely.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun userIdleReplySecs(): Optional<Long> = userIdleReplySecs.getOptional("user_idle_reply_secs")

    /**
     * Maximum duration in seconds of end user silence on the call. When this limit is reached the
     * assistant will be stopped. Stopping the assistant does not itself hang up the call, and what
     * happens next depends on how the assistant is running. On Call Control (ai_assistant_start)
     * the call leg stays connected and continues to be billed until it is hung up (for example with
     * the Hangup call command) or until the call ends for another reason. On TeXML, the assistant's
     * `<Connect><AIAssistant>` instruction ends; in the default TeXML setup for assistants no
     * instructions follow it, so the call is hung up. Your application receives a
     * call.conversation.ended webhook when the assistant stops. This limit does not apply to
     * portions of a call without an active assistant (for instance, a call transferred to a human
     * representative).
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun userIdleTimeoutSecs(): Optional<Long> =
        userIdleTimeoutSecs.getOptional("user_idle_timeout_secs")

    /**
     * Configuration for voicemail detection (AMD - Answering Machine Detection) on outgoing calls.
     * These settings only apply if AMD is enabled on the Dial command. See
     * [TeXML Dial documentation](https://developers.telnyx.com/api-reference/texml-rest-commands/initiate-an-outbound-call)
     * for enabling AMD. Recommended settings: MachineDetection=Enable, AsyncAmd=true,
     * DetectionMode=Premium.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun voicemailDetection(): Optional<VoicemailDetection> =
        voicemailDetection.getOptional("voicemail_detection")

    /**
     * Returns the raw JSON value of [conversationEndedFullHistory].
     *
     * Unlike [conversationEndedFullHistory], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("conversation_ended_full_history")
    @ExcludeMissing
    fun _conversationEndedFullHistory(): JsonField<Boolean> = conversationEndedFullHistory

    /**
     * Returns the raw JSON value of [defaultTexmlAppId].
     *
     * Unlike [defaultTexmlAppId], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("default_texml_app_id")
    @ExcludeMissing
    fun _defaultTexmlAppId(): JsonField<String> = defaultTexmlAppId

    /**
     * Returns the raw JSON value of [disableDtmf].
     *
     * Unlike [disableDtmf], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("disable_dtmf")
    @ExcludeMissing
    fun _disableDtmf(): JsonField<Boolean> = disableDtmf

    /**
     * Returns the raw JSON value of [fallbackDestination].
     *
     * Unlike [fallbackDestination], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("fallback_destination")
    @ExcludeMissing
    fun _fallbackDestination(): JsonField<String> = fallbackDestination

    /**
     * Returns the raw JSON value of [greetingDelayMs].
     *
     * Unlike [greetingDelayMs], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("greeting_delay_ms")
    @ExcludeMissing
    fun _greetingDelayMs(): JsonField<Long> = greetingDelayMs

    /**
     * Returns the raw JSON value of [noiseSuppression].
     *
     * Unlike [noiseSuppression], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("noise_suppression")
    @ExcludeMissing
    fun _noiseSuppression(): JsonField<NoiseSuppression> = noiseSuppression

    /**
     * Returns the raw JSON value of [noiseSuppressionConfig].
     *
     * Unlike [noiseSuppressionConfig], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("noise_suppression_config")
    @ExcludeMissing
    fun _noiseSuppressionConfig(): JsonField<NoiseSuppressionConfig> = noiseSuppressionConfig

    /**
     * Returns the raw JSON value of [recordingSettings].
     *
     * Unlike [recordingSettings], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("recording_settings")
    @ExcludeMissing
    fun _recordingSettings(): JsonField<RecordingSettings> = recordingSettings

    /**
     * Returns the raw JSON value of [sendConversationMessageEvents].
     *
     * Unlike [sendConversationMessageEvents], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("send_conversation_message_events")
    @ExcludeMissing
    fun _sendConversationMessageEvents(): JsonField<Boolean> = sendConversationMessageEvents

    /**
     * Returns the raw JSON value of [sendMessageHistoryUpdates].
     *
     * Unlike [sendMessageHistoryUpdates], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("send_message_history_updates")
    @ExcludeMissing
    fun _sendMessageHistoryUpdates(): JsonField<Boolean> = sendMessageHistoryUpdates

    /**
     * Returns the raw JSON value of [supportsUnauthenticatedWebCalls].
     *
     * Unlike [supportsUnauthenticatedWebCalls], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("supports_unauthenticated_web_calls")
    @ExcludeMissing
    fun _supportsUnauthenticatedWebCalls(): JsonField<Boolean> = supportsUnauthenticatedWebCalls

    /**
     * Returns the raw JSON value of [timeLimitSecs].
     *
     * Unlike [timeLimitSecs], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("time_limit_secs")
    @ExcludeMissing
    fun _timeLimitSecs(): JsonField<Long> = timeLimitSecs

    /**
     * Returns the raw JSON value of [userIdleReplySecs].
     *
     * Unlike [userIdleReplySecs], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("user_idle_reply_secs")
    @ExcludeMissing
    fun _userIdleReplySecs(): JsonField<Long> = userIdleReplySecs

    /**
     * Returns the raw JSON value of [userIdleTimeoutSecs].
     *
     * Unlike [userIdleTimeoutSecs], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("user_idle_timeout_secs")
    @ExcludeMissing
    fun _userIdleTimeoutSecs(): JsonField<Long> = userIdleTimeoutSecs

    /**
     * Returns the raw JSON value of [voicemailDetection].
     *
     * Unlike [voicemailDetection], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("voicemail_detection")
    @ExcludeMissing
    fun _voicemailDetection(): JsonField<VoicemailDetection> = voicemailDetection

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

        /** Returns a mutable builder for constructing an instance of [TelephonySettings]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [TelephonySettings]. */
    class Builder internal constructor() {

        private var conversationEndedFullHistory: JsonField<Boolean> = JsonMissing.of()
        private var defaultTexmlAppId: JsonField<String> = JsonMissing.of()
        private var disableDtmf: JsonField<Boolean> = JsonMissing.of()
        private var fallbackDestination: JsonField<String> = JsonMissing.of()
        private var greetingDelayMs: JsonField<Long> = JsonMissing.of()
        private var noiseSuppression: JsonField<NoiseSuppression> = JsonMissing.of()
        private var noiseSuppressionConfig: JsonField<NoiseSuppressionConfig> = JsonMissing.of()
        private var recordingSettings: JsonField<RecordingSettings> = JsonMissing.of()
        private var sendConversationMessageEvents: JsonField<Boolean> = JsonMissing.of()
        private var sendMessageHistoryUpdates: JsonField<Boolean> = JsonMissing.of()
        private var supportsUnauthenticatedWebCalls: JsonField<Boolean> = JsonMissing.of()
        private var timeLimitSecs: JsonField<Long> = JsonMissing.of()
        private var userIdleReplySecs: JsonField<Long> = JsonMissing.of()
        private var userIdleTimeoutSecs: JsonField<Long> = JsonMissing.of()
        private var voicemailDetection: JsonField<VoicemailDetection> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(telephonySettings: TelephonySettings) = apply {
            conversationEndedFullHistory = telephonySettings.conversationEndedFullHistory
            defaultTexmlAppId = telephonySettings.defaultTexmlAppId
            disableDtmf = telephonySettings.disableDtmf
            fallbackDestination = telephonySettings.fallbackDestination
            greetingDelayMs = telephonySettings.greetingDelayMs
            noiseSuppression = telephonySettings.noiseSuppression
            noiseSuppressionConfig = telephonySettings.noiseSuppressionConfig
            recordingSettings = telephonySettings.recordingSettings
            sendConversationMessageEvents = telephonySettings.sendConversationMessageEvents
            sendMessageHistoryUpdates = telephonySettings.sendMessageHistoryUpdates
            supportsUnauthenticatedWebCalls = telephonySettings.supportsUnauthenticatedWebCalls
            timeLimitSecs = telephonySettings.timeLimitSecs
            userIdleReplySecs = telephonySettings.userIdleReplySecs
            userIdleTimeoutSecs = telephonySettings.userIdleTimeoutSecs
            voicemailDetection = telephonySettings.voicemailDetection
            additionalProperties = telephonySettings.additionalProperties.toMutableMap()
        }

        /**
         * When enabled, the `messages` array of the `call.conversation.ended` webhook contains the
         * full conversation history in order: user and assistant turns, assistant tool calls
         * (`tool_calls`), tool results (`role: tool` with `tool_call_id`), and informational
         * `system` and `developer` entries. The assistant's instructions are never included. When
         * disabled, `messages` contains only user and assistant text turns.
         */
        fun conversationEndedFullHistory(conversationEndedFullHistory: Boolean) =
            conversationEndedFullHistory(JsonField.of(conversationEndedFullHistory))

        /**
         * Sets [Builder.conversationEndedFullHistory] to an arbitrary JSON value.
         *
         * You should usually call [Builder.conversationEndedFullHistory] with a well-typed
         * [Boolean] value instead. This method is primarily for setting the field to an
         * undocumented or not yet supported value.
         */
        fun conversationEndedFullHistory(conversationEndedFullHistory: JsonField<Boolean>) = apply {
            this.conversationEndedFullHistory = conversationEndedFullHistory
        }

        /**
         * Default Texml App used for voice calls with your assistant. This will be created
         * automatically on assistant creation.
         */
        fun defaultTexmlAppId(defaultTexmlAppId: String) =
            defaultTexmlAppId(JsonField.of(defaultTexmlAppId))

        /**
         * Sets [Builder.defaultTexmlAppId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.defaultTexmlAppId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun defaultTexmlAppId(defaultTexmlAppId: JsonField<String>) = apply {
            this.defaultTexmlAppId = defaultTexmlAppId
        }

        /**
         * Disable inbound DTMF for the entire call. Must be set to true if a 'pay' tool is
         * configured anywhere on the assistant — on the main tool array or on any workflow node —
         * enforced at write time.
         */
        fun disableDtmf(disableDtmf: Boolean) = disableDtmf(JsonField.of(disableDtmf))

        /**
         * Sets [Builder.disableDtmf] to an arbitrary JSON value.
         *
         * You should usually call [Builder.disableDtmf] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun disableDtmf(disableDtmf: JsonField<Boolean>) = apply { this.disableDtmf = disableDtmf }

        /**
         * Destination number or SIP URI to transfer the caller to when the AI conversation ends
         * abnormally, for example because of an assistant-side error, so the caller is not left in
         * dead air. This only fires for abnormal ends: it does not fire when the conversation ends
         * on purpose (the caller hung up, the assistant completed normally, the caller hung up
         * after a relay handoff, or voicemail was detected), and it does not fire when the
         * assistant already transferred or bridged the call.
         */
        fun fallbackDestination(fallbackDestination: String) =
            fallbackDestination(JsonField.of(fallbackDestination))

        /**
         * Sets [Builder.fallbackDestination] to an arbitrary JSON value.
         *
         * You should usually call [Builder.fallbackDestination] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun fallbackDestination(fallbackDestination: JsonField<String>) = apply {
            this.fallbackDestination = fallbackDestination
        }

        /**
         * Milliseconds to wait after an inbound call is answered before the assistant starts and
         * speaks its greeting. Increase it if the beginning of the greeting is cut off on some
         * connections (for example, WebRTC calls). When unset (`null`), the platform default of 250
         * ms is used. Set to `0` to start without a delay. Maximum 2000.
         */
        fun greetingDelayMs(greetingDelayMs: Long?) =
            greetingDelayMs(JsonField.ofNullable(greetingDelayMs))

        /**
         * Alias for [Builder.greetingDelayMs].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun greetingDelayMs(greetingDelayMs: Long) = greetingDelayMs(greetingDelayMs as Long?)

        /** Alias for calling [Builder.greetingDelayMs] with `greetingDelayMs.orElse(null)`. */
        fun greetingDelayMs(greetingDelayMs: Optional<Long>) =
            greetingDelayMs(greetingDelayMs.getOrNull())

        /**
         * Sets [Builder.greetingDelayMs] to an arbitrary JSON value.
         *
         * You should usually call [Builder.greetingDelayMs] with a well-typed [Long] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun greetingDelayMs(greetingDelayMs: JsonField<Long>) = apply {
            this.greetingDelayMs = greetingDelayMs
        }

        /**
         * The noise suppression engine to use. 'aicoustics' is STT-optimized and recommended for AI
         * assistants (configure through noise_suppression_config). Use 'disabled' to turn off noise
         * suppression.
         */
        fun noiseSuppression(noiseSuppression: NoiseSuppression) =
            noiseSuppression(JsonField.of(noiseSuppression))

        /**
         * Sets [Builder.noiseSuppression] to an arbitrary JSON value.
         *
         * You should usually call [Builder.noiseSuppression] with a well-typed [NoiseSuppression]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun noiseSuppression(noiseSuppression: JsonField<NoiseSuppression>) = apply {
            this.noiseSuppression = noiseSuppression
        }

        /**
         * Configuration for noise suppression. Applicable fields depend on the engine:
         * 'attenuation_limit' and 'mode' only when noise_suppression is 'deepfilternet'; 'family',
         * 'size' and 'enhancement_level' only when noise_suppression is 'aicoustics'.
         */
        fun noiseSuppressionConfig(noiseSuppressionConfig: NoiseSuppressionConfig) =
            noiseSuppressionConfig(JsonField.of(noiseSuppressionConfig))

        /**
         * Sets [Builder.noiseSuppressionConfig] to an arbitrary JSON value.
         *
         * You should usually call [Builder.noiseSuppressionConfig] with a well-typed
         * [NoiseSuppressionConfig] value instead. This method is primarily for setting the field to
         * an undocumented or not yet supported value.
         */
        fun noiseSuppressionConfig(noiseSuppressionConfig: JsonField<NoiseSuppressionConfig>) =
            apply {
                this.noiseSuppressionConfig = noiseSuppressionConfig
            }

        /** Configuration for call recording format and channel settings. */
        fun recordingSettings(recordingSettings: RecordingSettings) =
            recordingSettings(JsonField.of(recordingSettings))

        /**
         * Sets [Builder.recordingSettings] to an arbitrary JSON value.
         *
         * You should usually call [Builder.recordingSettings] with a well-typed [RecordingSettings]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun recordingSettings(recordingSettings: JsonField<RecordingSettings>) = apply {
            this.recordingSettings = recordingSettings
        }

        /**
         * Whether the assistant sends a
         * [`call.conversation.messages_added`](/api-reference/callbacks/call-conversation-messages-added)
         * webhook carrying only the messages added since the previous one, once per conversation
         * turn. A lighter alternative to `send_message_history_updates`, which sends the full
         * history each time. On TeXML the event is delivered as a callback with
         * `CallStatus=conversation_messages_added` to the `conversationMessagesCallback` URL of
         * `<AIAssistant>`, otherwise to the call's `StatusCallback` and every `StatusCallbacks`
         * URL. Only sent when the assistant's data retention is enabled: the messages are reported
         * as they are stored.
         */
        fun sendConversationMessageEvents(sendConversationMessageEvents: Boolean) =
            sendConversationMessageEvents(JsonField.of(sendConversationMessageEvents))

        /**
         * Sets [Builder.sendConversationMessageEvents] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sendConversationMessageEvents] with a well-typed
         * [Boolean] value instead. This method is primarily for setting the field to an
         * undocumented or not yet supported value.
         */
        fun sendConversationMessageEvents(sendConversationMessageEvents: JsonField<Boolean>) =
            apply {
                this.sendConversationMessageEvents = sendConversationMessageEvents
            }

        /**
         * Whether the assistant sends a `call.ai_gather.message_history_updated` webhook with the
         * full message history every time the conversation history changes. Leave unset to inherit
         * the `send_message_history_updates` value from the `ai_assistant_start` or
         * `gather_using_ai` command that started the conversation. Setting it here is
         * authoritative: `true` turns the webhooks on even when the start command did not request
         * them, and `false` turns them off even when it did. Messages exchanged during a private
         * warm transfer acceptance phase are never included. On TeXML the update is delivered as a
         * callback with `CallStatus=message_history_updated` and the history in `MessageHistory`,
         * to the `conversationMessagesCallback` URL of `<AIAssistant>`, otherwise to the call's
         * `StatusCallback` and every `StatusCallbacks` URL.
         */
        fun sendMessageHistoryUpdates(sendMessageHistoryUpdates: Boolean) =
            sendMessageHistoryUpdates(JsonField.of(sendMessageHistoryUpdates))

        /**
         * Sets [Builder.sendMessageHistoryUpdates] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sendMessageHistoryUpdates] with a well-typed [Boolean]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun sendMessageHistoryUpdates(sendMessageHistoryUpdates: JsonField<Boolean>) = apply {
            this.sendMessageHistoryUpdates = sendMessageHistoryUpdates
        }

        /**
         * When enabled, allows users to interact with your AI assistant directly from your website
         * without requiring authentication. This is required for FE widgets that work with
         * assistants that have telephony enabled.
         */
        fun supportsUnauthenticatedWebCalls(supportsUnauthenticatedWebCalls: Boolean) =
            supportsUnauthenticatedWebCalls(JsonField.of(supportsUnauthenticatedWebCalls))

        /**
         * Sets [Builder.supportsUnauthenticatedWebCalls] to an arbitrary JSON value.
         *
         * You should usually call [Builder.supportsUnauthenticatedWebCalls] with a well-typed
         * [Boolean] value instead. This method is primarily for setting the field to an
         * undocumented or not yet supported value.
         */
        fun supportsUnauthenticatedWebCalls(supportsUnauthenticatedWebCalls: JsonField<Boolean>) =
            apply {
                this.supportsUnauthenticatedWebCalls = supportsUnauthenticatedWebCalls
            }

        /**
         * Maximum duration in seconds for the AI assistant to participate on the call. When this
         * limit is reached the assistant will be stopped. Stopping the assistant does not itself
         * hang up the call, and what happens next depends on how the assistant is running. On Call
         * Control (ai_assistant_start) the call leg stays connected and continues to be billed
         * until it is hung up (for example with the Hangup call command) or until the call ends for
         * another reason. On TeXML, the assistant's `<Connect><AIAssistant>` instruction ends; in
         * the default TeXML setup for assistants no instructions follow it, so the call is hung up.
         * Your application receives a call.conversation.ended webhook when the assistant stops.
         * This limit does not apply to portions of a call without an active assistant (for
         * instance, a call transferred to a human representative).
         */
        fun timeLimitSecs(timeLimitSecs: Long) = timeLimitSecs(JsonField.of(timeLimitSecs))

        /**
         * Sets [Builder.timeLimitSecs] to an arbitrary JSON value.
         *
         * You should usually call [Builder.timeLimitSecs] with a well-typed [Long] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun timeLimitSecs(timeLimitSecs: JsonField<Long>) = apply {
            this.timeLimitSecs = timeLimitSecs
        }

        /**
         * Duration in seconds of end user silence before the assistant checks in on the user. When
         * this limit is reached the assistant will prompt the user to respond. This is distinct
         * from user_idle_timeout_secs which stops the assistant entirely.
         */
        fun userIdleReplySecs(userIdleReplySecs: Long) =
            userIdleReplySecs(JsonField.of(userIdleReplySecs))

        /**
         * Sets [Builder.userIdleReplySecs] to an arbitrary JSON value.
         *
         * You should usually call [Builder.userIdleReplySecs] with a well-typed [Long] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun userIdleReplySecs(userIdleReplySecs: JsonField<Long>) = apply {
            this.userIdleReplySecs = userIdleReplySecs
        }

        /**
         * Maximum duration in seconds of end user silence on the call. When this limit is reached
         * the assistant will be stopped. Stopping the assistant does not itself hang up the call,
         * and what happens next depends on how the assistant is running. On Call Control
         * (ai_assistant_start) the call leg stays connected and continues to be billed until it is
         * hung up (for example with the Hangup call command) or until the call ends for another
         * reason. On TeXML, the assistant's `<Connect><AIAssistant>` instruction ends; in the
         * default TeXML setup for assistants no instructions follow it, so the call is hung up.
         * Your application receives a call.conversation.ended webhook when the assistant stops.
         * This limit does not apply to portions of a call without an active assistant (for
         * instance, a call transferred to a human representative).
         */
        fun userIdleTimeoutSecs(userIdleTimeoutSecs: Long) =
            userIdleTimeoutSecs(JsonField.of(userIdleTimeoutSecs))

        /**
         * Sets [Builder.userIdleTimeoutSecs] to an arbitrary JSON value.
         *
         * You should usually call [Builder.userIdleTimeoutSecs] with a well-typed [Long] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun userIdleTimeoutSecs(userIdleTimeoutSecs: JsonField<Long>) = apply {
            this.userIdleTimeoutSecs = userIdleTimeoutSecs
        }

        /**
         * Configuration for voicemail detection (AMD - Answering Machine Detection) on outgoing
         * calls. These settings only apply if AMD is enabled on the Dial command. See
         * [TeXML Dial documentation](https://developers.telnyx.com/api-reference/texml-rest-commands/initiate-an-outbound-call)
         * for enabling AMD. Recommended settings: MachineDetection=Enable, AsyncAmd=true,
         * DetectionMode=Premium.
         */
        fun voicemailDetection(voicemailDetection: VoicemailDetection) =
            voicemailDetection(JsonField.of(voicemailDetection))

        /**
         * Sets [Builder.voicemailDetection] to an arbitrary JSON value.
         *
         * You should usually call [Builder.voicemailDetection] with a well-typed
         * [VoicemailDetection] value instead. This method is primarily for setting the field to an
         * undocumented or not yet supported value.
         */
        fun voicemailDetection(voicemailDetection: JsonField<VoicemailDetection>) = apply {
            this.voicemailDetection = voicemailDetection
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
         * Returns an immutable instance of [TelephonySettings].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): TelephonySettings =
            TelephonySettings(
                conversationEndedFullHistory,
                defaultTexmlAppId,
                disableDtmf,
                fallbackDestination,
                greetingDelayMs,
                noiseSuppression,
                noiseSuppressionConfig,
                recordingSettings,
                sendConversationMessageEvents,
                sendMessageHistoryUpdates,
                supportsUnauthenticatedWebCalls,
                timeLimitSecs,
                userIdleReplySecs,
                userIdleTimeoutSecs,
                voicemailDetection,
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
    fun validate(): TelephonySettings = apply {
        if (validated) {
            return@apply
        }

        conversationEndedFullHistory()
        defaultTexmlAppId()
        disableDtmf()
        fallbackDestination()
        greetingDelayMs()
        noiseSuppression().ifPresent { it.validate() }
        noiseSuppressionConfig().ifPresent { it.validate() }
        recordingSettings().ifPresent { it.validate() }
        sendConversationMessageEvents()
        sendMessageHistoryUpdates()
        supportsUnauthenticatedWebCalls()
        timeLimitSecs()
        userIdleReplySecs()
        userIdleTimeoutSecs()
        voicemailDetection().ifPresent { it.validate() }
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
        (if (conversationEndedFullHistory.asKnown().isPresent) 1 else 0) +
            (if (defaultTexmlAppId.asKnown().isPresent) 1 else 0) +
            (if (disableDtmf.asKnown().isPresent) 1 else 0) +
            (if (fallbackDestination.asKnown().isPresent) 1 else 0) +
            (if (greetingDelayMs.asKnown().isPresent) 1 else 0) +
            (noiseSuppression.asKnown().getOrNull()?.validity() ?: 0) +
            (noiseSuppressionConfig.asKnown().getOrNull()?.validity() ?: 0) +
            (recordingSettings.asKnown().getOrNull()?.validity() ?: 0) +
            (if (sendConversationMessageEvents.asKnown().isPresent) 1 else 0) +
            (if (sendMessageHistoryUpdates.asKnown().isPresent) 1 else 0) +
            (if (supportsUnauthenticatedWebCalls.asKnown().isPresent) 1 else 0) +
            (if (timeLimitSecs.asKnown().isPresent) 1 else 0) +
            (if (userIdleReplySecs.asKnown().isPresent) 1 else 0) +
            (if (userIdleTimeoutSecs.asKnown().isPresent) 1 else 0) +
            (voicemailDetection.asKnown().getOrNull()?.validity() ?: 0)

    /**
     * The noise suppression engine to use. 'aicoustics' is STT-optimized and recommended for AI
     * assistants (configure through noise_suppression_config). Use 'disabled' to turn off noise
     * suppression.
     */
    class NoiseSuppression @JsonCreator private constructor(private val value: JsonField<String>) :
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

            @JvmField val AICOUSTICS = of("aicoustics")

            @JvmField val KRISP = of("krisp")

            @JvmField val DEEPFILTERNET = of("deepfilternet")

            @JvmField val DISABLED = of("disabled")

            @JvmStatic fun of(value: String) = NoiseSuppression(JsonField.of(value))
        }

        /** An enum containing [NoiseSuppression]'s known values. */
        enum class Known {
            AICOUSTICS,
            KRISP,
            DEEPFILTERNET,
            DISABLED,
        }

        /**
         * An enum containing [NoiseSuppression]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [NoiseSuppression] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            AICOUSTICS,
            KRISP,
            DEEPFILTERNET,
            DISABLED,
            /**
             * An enum member indicating that [NoiseSuppression] was instantiated with an unknown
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
                AICOUSTICS -> Value.AICOUSTICS
                KRISP -> Value.KRISP
                DEEPFILTERNET -> Value.DEEPFILTERNET
                DISABLED -> Value.DISABLED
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
                AICOUSTICS -> Known.AICOUSTICS
                KRISP -> Known.KRISP
                DEEPFILTERNET -> Known.DEEPFILTERNET
                DISABLED -> Known.DISABLED
                else -> throw TelnyxInvalidDataException("Unknown NoiseSuppression: $value")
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
        fun validate(): NoiseSuppression = apply {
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

            return other is NoiseSuppression && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /**
     * Configuration for noise suppression. Applicable fields depend on the engine:
     * 'attenuation_limit' and 'mode' only when noise_suppression is 'deepfilternet'; 'family',
     * 'size' and 'enhancement_level' only when noise_suppression is 'aicoustics'.
     */
    class NoiseSuppressionConfig
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val attenuationLimit: JsonField<Long>,
        private val enhancementLevel: JsonField<Double>,
        private val family: JsonField<Family>,
        private val mode: JsonField<Mode>,
        private val size: JsonField<Size>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("attenuation_limit")
            @ExcludeMissing
            attenuationLimit: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("enhancement_level")
            @ExcludeMissing
            enhancementLevel: JsonField<Double> = JsonMissing.of(),
            @JsonProperty("family") @ExcludeMissing family: JsonField<Family> = JsonMissing.of(),
            @JsonProperty("mode") @ExcludeMissing mode: JsonField<Mode> = JsonMissing.of(),
            @JsonProperty("size") @ExcludeMissing size: JsonField<Size> = JsonMissing.of(),
        ) : this(attenuationLimit, enhancementLevel, family, mode, size, mutableMapOf())

        /**
         * Attenuation limit for noise suppression. Range: 0-100. Only applicable when
         * noise_suppression is 'deepfilternet'.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun attenuationLimit(): Optional<Long> = attenuationLimit.getOptional("attenuation_limit")

        /**
         * AiCoustics enhancement intensity. Range: 0-1. Only applicable when noise_suppression is
         * 'aicoustics'.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun enhancementLevel(): Optional<Double> = enhancementLevel.getOptional("enhancement_level")

        /**
         * AiCoustics model family optimized for Voice AI and STT. Only applicable when
         * noise_suppression is 'aicoustics'.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun family(): Optional<Family> = family.getOptional("family")

        /**
         * Mode for noise suppression configuration. Only applicable when noise_suppression is
         * 'deepfilternet'.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun mode(): Optional<Mode> = mode.getOptional("mode")

        /**
         * AiCoustics model size. 'vf' tracks the latest model release; 'vf_2_0_l' is pinned to
         * version 2.0 for consistent, predictable behavior. Only applicable when noise_suppression
         * is 'aicoustics'.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun size(): Optional<Size> = size.getOptional("size")

        /**
         * Returns the raw JSON value of [attenuationLimit].
         *
         * Unlike [attenuationLimit], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("attenuation_limit")
        @ExcludeMissing
        fun _attenuationLimit(): JsonField<Long> = attenuationLimit

        /**
         * Returns the raw JSON value of [enhancementLevel].
         *
         * Unlike [enhancementLevel], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("enhancement_level")
        @ExcludeMissing
        fun _enhancementLevel(): JsonField<Double> = enhancementLevel

        /**
         * Returns the raw JSON value of [family].
         *
         * Unlike [family], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("family") @ExcludeMissing fun _family(): JsonField<Family> = family

        /**
         * Returns the raw JSON value of [mode].
         *
         * Unlike [mode], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("mode") @ExcludeMissing fun _mode(): JsonField<Mode> = mode

        /**
         * Returns the raw JSON value of [size].
         *
         * Unlike [size], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("size") @ExcludeMissing fun _size(): JsonField<Size> = size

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
             * Returns a mutable builder for constructing an instance of [NoiseSuppressionConfig].
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [NoiseSuppressionConfig]. */
        class Builder internal constructor() {

            private var attenuationLimit: JsonField<Long> = JsonMissing.of()
            private var enhancementLevel: JsonField<Double> = JsonMissing.of()
            private var family: JsonField<Family> = JsonMissing.of()
            private var mode: JsonField<Mode> = JsonMissing.of()
            private var size: JsonField<Size> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(noiseSuppressionConfig: NoiseSuppressionConfig) = apply {
                attenuationLimit = noiseSuppressionConfig.attenuationLimit
                enhancementLevel = noiseSuppressionConfig.enhancementLevel
                family = noiseSuppressionConfig.family
                mode = noiseSuppressionConfig.mode
                size = noiseSuppressionConfig.size
                additionalProperties = noiseSuppressionConfig.additionalProperties.toMutableMap()
            }

            /**
             * Attenuation limit for noise suppression. Range: 0-100. Only applicable when
             * noise_suppression is 'deepfilternet'.
             */
            fun attenuationLimit(attenuationLimit: Long) =
                attenuationLimit(JsonField.of(attenuationLimit))

            /**
             * Sets [Builder.attenuationLimit] to an arbitrary JSON value.
             *
             * You should usually call [Builder.attenuationLimit] with a well-typed [Long] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun attenuationLimit(attenuationLimit: JsonField<Long>) = apply {
                this.attenuationLimit = attenuationLimit
            }

            /**
             * AiCoustics enhancement intensity. Range: 0-1. Only applicable when noise_suppression
             * is 'aicoustics'.
             */
            fun enhancementLevel(enhancementLevel: Double) =
                enhancementLevel(JsonField.of(enhancementLevel))

            /**
             * Sets [Builder.enhancementLevel] to an arbitrary JSON value.
             *
             * You should usually call [Builder.enhancementLevel] with a well-typed [Double] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun enhancementLevel(enhancementLevel: JsonField<Double>) = apply {
                this.enhancementLevel = enhancementLevel
            }

            /**
             * AiCoustics model family optimized for Voice AI and STT. Only applicable when
             * noise_suppression is 'aicoustics'.
             */
            fun family(family: Family) = family(JsonField.of(family))

            /**
             * Sets [Builder.family] to an arbitrary JSON value.
             *
             * You should usually call [Builder.family] with a well-typed [Family] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun family(family: JsonField<Family>) = apply { this.family = family }

            /**
             * Mode for noise suppression configuration. Only applicable when noise_suppression is
             * 'deepfilternet'.
             */
            fun mode(mode: Mode) = mode(JsonField.of(mode))

            /**
             * Sets [Builder.mode] to an arbitrary JSON value.
             *
             * You should usually call [Builder.mode] with a well-typed [Mode] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun mode(mode: JsonField<Mode>) = apply { this.mode = mode }

            /**
             * AiCoustics model size. 'vf' tracks the latest model release; 'vf_2_0_l' is pinned to
             * version 2.0 for consistent, predictable behavior. Only applicable when
             * noise_suppression is 'aicoustics'.
             */
            fun size(size: Size) = size(JsonField.of(size))

            /**
             * Sets [Builder.size] to an arbitrary JSON value.
             *
             * You should usually call [Builder.size] with a well-typed [Size] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun size(size: JsonField<Size>) = apply { this.size = size }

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
             * Returns an immutable instance of [NoiseSuppressionConfig].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): NoiseSuppressionConfig =
                NoiseSuppressionConfig(
                    attenuationLimit,
                    enhancementLevel,
                    family,
                    mode,
                    size,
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
        fun validate(): NoiseSuppressionConfig = apply {
            if (validated) {
                return@apply
            }

            attenuationLimit()
            enhancementLevel()
            family().ifPresent { it.validate() }
            mode().ifPresent { it.validate() }
            size().ifPresent { it.validate() }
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
            (if (attenuationLimit.asKnown().isPresent) 1 else 0) +
                (if (enhancementLevel.asKnown().isPresent) 1 else 0) +
                (family.asKnown().getOrNull()?.validity() ?: 0) +
                (mode.asKnown().getOrNull()?.validity() ?: 0) +
                (size.asKnown().getOrNull()?.validity() ?: 0)

        /**
         * AiCoustics model family optimized for Voice AI and STT. Only applicable when
         * noise_suppression is 'aicoustics'.
         */
        class Family @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val QUAIL = of("quail")

                @JvmStatic fun of(value: String) = Family(JsonField.of(value))
            }

            /** An enum containing [Family]'s known values. */
            enum class Known {
                QUAIL
            }

            /**
             * An enum containing [Family]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [Family] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                QUAIL,
                /**
                 * An enum member indicating that [Family] was instantiated with an unknown value.
                 */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    QUAIL -> Value.QUAIL
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws TelnyxInvalidDataException if this class instance's value is a not a known
             *   member.
             */
            fun known(): Known =
                when (this) {
                    QUAIL -> Known.QUAIL
                    else -> throw TelnyxInvalidDataException("Unknown Family: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws TelnyxInvalidDataException if this class instance's value does not have the
             *   expected primitive type.
             */
            fun asString(): String =
                _value().asString().orElseThrow {
                    TelnyxInvalidDataException("Value is not a String")
                }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws TelnyxInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): Family = apply {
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

                return other is Family && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        /**
         * Mode for noise suppression configuration. Only applicable when noise_suppression is
         * 'deepfilternet'.
         */
        class Mode @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val ADVANCED = of("advanced")

                @JvmStatic fun of(value: String) = Mode(JsonField.of(value))
            }

            /** An enum containing [Mode]'s known values. */
            enum class Known {
                ADVANCED
            }

            /**
             * An enum containing [Mode]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [Mode] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                ADVANCED,
                /** An enum member indicating that [Mode] was instantiated with an unknown value. */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    ADVANCED -> Value.ADVANCED
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws TelnyxInvalidDataException if this class instance's value is a not a known
             *   member.
             */
            fun known(): Known =
                when (this) {
                    ADVANCED -> Known.ADVANCED
                    else -> throw TelnyxInvalidDataException("Unknown Mode: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws TelnyxInvalidDataException if this class instance's value does not have the
             *   expected primitive type.
             */
            fun asString(): String =
                _value().asString().orElseThrow {
                    TelnyxInvalidDataException("Value is not a String")
                }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws TelnyxInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): Mode = apply {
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

                return other is Mode && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        /**
         * AiCoustics model size. 'vf' tracks the latest model release; 'vf_2_0_l' is pinned to
         * version 2.0 for consistent, predictable behavior. Only applicable when noise_suppression
         * is 'aicoustics'.
         */
        class Size @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val VF = of("vf")

                @JvmField val VF_2_0_L = of("vf_2_0_l")

                @JvmStatic fun of(value: String) = Size(JsonField.of(value))
            }

            /** An enum containing [Size]'s known values. */
            enum class Known {
                VF,
                VF_2_0_L,
            }

            /**
             * An enum containing [Size]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [Size] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                VF,
                VF_2_0_L,
                /** An enum member indicating that [Size] was instantiated with an unknown value. */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    VF -> Value.VF
                    VF_2_0_L -> Value.VF_2_0_L
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws TelnyxInvalidDataException if this class instance's value is a not a known
             *   member.
             */
            fun known(): Known =
                when (this) {
                    VF -> Known.VF
                    VF_2_0_L -> Known.VF_2_0_L
                    else -> throw TelnyxInvalidDataException("Unknown Size: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws TelnyxInvalidDataException if this class instance's value does not have the
             *   expected primitive type.
             */
            fun asString(): String =
                _value().asString().orElseThrow {
                    TelnyxInvalidDataException("Value is not a String")
                }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws TelnyxInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): Size = apply {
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

                return other is Size && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is NoiseSuppressionConfig &&
                attenuationLimit == other.attenuationLimit &&
                enhancementLevel == other.enhancementLevel &&
                family == other.family &&
                mode == other.mode &&
                size == other.size &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                attenuationLimit,
                enhancementLevel,
                family,
                mode,
                size,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "NoiseSuppressionConfig{attenuationLimit=$attenuationLimit, enhancementLevel=$enhancementLevel, family=$family, mode=$mode, size=$size, additionalProperties=$additionalProperties}"
    }

    /** Configuration for call recording format and channel settings. */
    class RecordingSettings
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val channels: JsonField<Channels>,
        private val enabled: JsonField<Boolean>,
        private val format: JsonField<Format>,
        private val redaction: JsonField<List<Redaction>>,
        private val stopOnConversationEnd: JsonField<Boolean>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("channels")
            @ExcludeMissing
            channels: JsonField<Channels> = JsonMissing.of(),
            @JsonProperty("enabled") @ExcludeMissing enabled: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("format") @ExcludeMissing format: JsonField<Format> = JsonMissing.of(),
            @JsonProperty("redaction")
            @ExcludeMissing
            redaction: JsonField<List<Redaction>> = JsonMissing.of(),
            @JsonProperty("stop_on_conversation_end")
            @ExcludeMissing
            stopOnConversationEnd: JsonField<Boolean> = JsonMissing.of(),
        ) : this(channels, enabled, format, redaction, stopOnConversationEnd, mutableMapOf())

        /**
         * The number of channels for the recording. 'single' for mono, 'dual' for stereo.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun channels(): Optional<Channels> = channels.getOptional("channels")

        /**
         * Whether call recording is enabled. When set to false, calls will not be recorded
         * regardless of other recording configuration.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun enabled(): Optional<Boolean> = enabled.getOptional("enabled")

        /**
         * The format of the recording file.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun format(): Optional<Format> = format.getOptional("format")

        /**
         * Silences spoken details of the given kinds in the call recording: `pci` (card number,
         * expiry date, security code), `pii` (personal details such as names, phone numbers,
         * addresses and other identifying numbers) and `phi` (health details such as medications,
         * doses and conditions). An empty list (the default) records without redaction. Redaction
         * works on English speech only.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun redaction(): Optional<List<Redaction>> = redaction.getOptional("redaction")

        /**
         * When enabled, the call recording will stop when the conversation ends (for example, when
         * the assistant hangs up or the call is transferred). When disabled, recording continues
         * until the call itself ends.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun stopOnConversationEnd(): Optional<Boolean> =
            stopOnConversationEnd.getOptional("stop_on_conversation_end")

        /**
         * Returns the raw JSON value of [channels].
         *
         * Unlike [channels], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("channels") @ExcludeMissing fun _channels(): JsonField<Channels> = channels

        /**
         * Returns the raw JSON value of [enabled].
         *
         * Unlike [enabled], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("enabled") @ExcludeMissing fun _enabled(): JsonField<Boolean> = enabled

        /**
         * Returns the raw JSON value of [format].
         *
         * Unlike [format], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("format") @ExcludeMissing fun _format(): JsonField<Format> = format

        /**
         * Returns the raw JSON value of [redaction].
         *
         * Unlike [redaction], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("redaction")
        @ExcludeMissing
        fun _redaction(): JsonField<List<Redaction>> = redaction

        /**
         * Returns the raw JSON value of [stopOnConversationEnd].
         *
         * Unlike [stopOnConversationEnd], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("stop_on_conversation_end")
        @ExcludeMissing
        fun _stopOnConversationEnd(): JsonField<Boolean> = stopOnConversationEnd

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

            /** Returns a mutable builder for constructing an instance of [RecordingSettings]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [RecordingSettings]. */
        class Builder internal constructor() {

            private var channels: JsonField<Channels> = JsonMissing.of()
            private var enabled: JsonField<Boolean> = JsonMissing.of()
            private var format: JsonField<Format> = JsonMissing.of()
            private var redaction: JsonField<MutableList<Redaction>>? = null
            private var stopOnConversationEnd: JsonField<Boolean> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(recordingSettings: RecordingSettings) = apply {
                channels = recordingSettings.channels
                enabled = recordingSettings.enabled
                format = recordingSettings.format
                redaction = recordingSettings.redaction.map { it.toMutableList() }
                stopOnConversationEnd = recordingSettings.stopOnConversationEnd
                additionalProperties = recordingSettings.additionalProperties.toMutableMap()
            }

            /** The number of channels for the recording. 'single' for mono, 'dual' for stereo. */
            fun channels(channels: Channels) = channels(JsonField.of(channels))

            /**
             * Sets [Builder.channels] to an arbitrary JSON value.
             *
             * You should usually call [Builder.channels] with a well-typed [Channels] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun channels(channels: JsonField<Channels>) = apply { this.channels = channels }

            /**
             * Whether call recording is enabled. When set to false, calls will not be recorded
             * regardless of other recording configuration.
             */
            fun enabled(enabled: Boolean) = enabled(JsonField.of(enabled))

            /**
             * Sets [Builder.enabled] to an arbitrary JSON value.
             *
             * You should usually call [Builder.enabled] with a well-typed [Boolean] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun enabled(enabled: JsonField<Boolean>) = apply { this.enabled = enabled }

            /** The format of the recording file. */
            fun format(format: Format) = format(JsonField.of(format))

            /**
             * Sets [Builder.format] to an arbitrary JSON value.
             *
             * You should usually call [Builder.format] with a well-typed [Format] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun format(format: JsonField<Format>) = apply { this.format = format }

            /**
             * Silences spoken details of the given kinds in the call recording: `pci` (card number,
             * expiry date, security code), `pii` (personal details such as names, phone numbers,
             * addresses and other identifying numbers) and `phi` (health details such as
             * medications, doses and conditions). An empty list (the default) records without
             * redaction. Redaction works on English speech only.
             */
            fun redaction(redaction: List<Redaction>) = redaction(JsonField.of(redaction))

            /**
             * Sets [Builder.redaction] to an arbitrary JSON value.
             *
             * You should usually call [Builder.redaction] with a well-typed `List<Redaction>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun redaction(redaction: JsonField<List<Redaction>>) = apply {
                this.redaction = redaction.map { it.toMutableList() }
            }

            /**
             * Adds a single [Redaction] to [Builder.redaction].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addRedaction(redaction: Redaction) = apply {
                this.redaction =
                    (this.redaction ?: JsonField.of(mutableListOf())).also {
                        checkKnown("redaction", it).add(redaction)
                    }
            }

            /**
             * When enabled, the call recording will stop when the conversation ends (for example,
             * when the assistant hangs up or the call is transferred). When disabled, recording
             * continues until the call itself ends.
             */
            fun stopOnConversationEnd(stopOnConversationEnd: Boolean) =
                stopOnConversationEnd(JsonField.of(stopOnConversationEnd))

            /**
             * Sets [Builder.stopOnConversationEnd] to an arbitrary JSON value.
             *
             * You should usually call [Builder.stopOnConversationEnd] with a well-typed [Boolean]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun stopOnConversationEnd(stopOnConversationEnd: JsonField<Boolean>) = apply {
                this.stopOnConversationEnd = stopOnConversationEnd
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
             * Returns an immutable instance of [RecordingSettings].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): RecordingSettings =
                RecordingSettings(
                    channels,
                    enabled,
                    format,
                    (redaction ?: JsonMissing.of()).map { it.toImmutable() },
                    stopOnConversationEnd,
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
        fun validate(): RecordingSettings = apply {
            if (validated) {
                return@apply
            }

            channels().ifPresent { it.validate() }
            enabled()
            format().ifPresent { it.validate() }
            redaction().ifPresent { it.forEach { it.validate() } }
            stopOnConversationEnd()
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
            (channels.asKnown().getOrNull()?.validity() ?: 0) +
                (if (enabled.asKnown().isPresent) 1 else 0) +
                (format.asKnown().getOrNull()?.validity() ?: 0) +
                (redaction.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (if (stopOnConversationEnd.asKnown().isPresent) 1 else 0)

        /** The number of channels for the recording. 'single' for mono, 'dual' for stereo. */
        class Channels @JsonCreator private constructor(private val value: JsonField<String>) :
            Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val SINGLE = of("single")

                @JvmField val DUAL = of("dual")

                @JvmStatic fun of(value: String) = Channels(JsonField.of(value))
            }

            /** An enum containing [Channels]'s known values. */
            enum class Known {
                SINGLE,
                DUAL,
            }

            /**
             * An enum containing [Channels]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [Channels] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                SINGLE,
                DUAL,
                /**
                 * An enum member indicating that [Channels] was instantiated with an unknown value.
                 */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    SINGLE -> Value.SINGLE
                    DUAL -> Value.DUAL
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws TelnyxInvalidDataException if this class instance's value is a not a known
             *   member.
             */
            fun known(): Known =
                when (this) {
                    SINGLE -> Known.SINGLE
                    DUAL -> Known.DUAL
                    else -> throw TelnyxInvalidDataException("Unknown Channels: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws TelnyxInvalidDataException if this class instance's value does not have the
             *   expected primitive type.
             */
            fun asString(): String =
                _value().asString().orElseThrow {
                    TelnyxInvalidDataException("Value is not a String")
                }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws TelnyxInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): Channels = apply {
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

                return other is Channels && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        /** The format of the recording file. */
        class Format @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val WAV = of("wav")

                @JvmField val MP3 = of("mp3")

                @JvmStatic fun of(value: String) = Format(JsonField.of(value))
            }

            /** An enum containing [Format]'s known values. */
            enum class Known {
                WAV,
                MP3,
            }

            /**
             * An enum containing [Format]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [Format] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                WAV,
                MP3,
                /**
                 * An enum member indicating that [Format] was instantiated with an unknown value.
                 */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    WAV -> Value.WAV
                    MP3 -> Value.MP3
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws TelnyxInvalidDataException if this class instance's value is a not a known
             *   member.
             */
            fun known(): Known =
                when (this) {
                    WAV -> Known.WAV
                    MP3 -> Known.MP3
                    else -> throw TelnyxInvalidDataException("Unknown Format: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws TelnyxInvalidDataException if this class instance's value does not have the
             *   expected primitive type.
             */
            fun asString(): String =
                _value().asString().orElseThrow {
                    TelnyxInvalidDataException("Value is not a String")
                }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws TelnyxInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): Format = apply {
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

                return other is Format && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        class Redaction @JsonCreator private constructor(private val value: JsonField<String>) :
            Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val PCI = of("pci")

                @JvmField val PII = of("pii")

                @JvmField val PHI = of("phi")

                @JvmStatic fun of(value: String) = Redaction(JsonField.of(value))
            }

            /** An enum containing [Redaction]'s known values. */
            enum class Known {
                PCI,
                PII,
                PHI,
            }

            /**
             * An enum containing [Redaction]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [Redaction] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                PCI,
                PII,
                PHI,
                /**
                 * An enum member indicating that [Redaction] was instantiated with an unknown
                 * value.
                 */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    PCI -> Value.PCI
                    PII -> Value.PII
                    PHI -> Value.PHI
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws TelnyxInvalidDataException if this class instance's value is a not a known
             *   member.
             */
            fun known(): Known =
                when (this) {
                    PCI -> Known.PCI
                    PII -> Known.PII
                    PHI -> Known.PHI
                    else -> throw TelnyxInvalidDataException("Unknown Redaction: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws TelnyxInvalidDataException if this class instance's value does not have the
             *   expected primitive type.
             */
            fun asString(): String =
                _value().asString().orElseThrow {
                    TelnyxInvalidDataException("Value is not a String")
                }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws TelnyxInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): Redaction = apply {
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

                return other is Redaction && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is RecordingSettings &&
                channels == other.channels &&
                enabled == other.enabled &&
                format == other.format &&
                redaction == other.redaction &&
                stopOnConversationEnd == other.stopOnConversationEnd &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                channels,
                enabled,
                format,
                redaction,
                stopOnConversationEnd,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "RecordingSettings{channels=$channels, enabled=$enabled, format=$format, redaction=$redaction, stopOnConversationEnd=$stopOnConversationEnd, additionalProperties=$additionalProperties}"
    }

    /**
     * Configuration for voicemail detection (AMD - Answering Machine Detection) on outgoing calls.
     * These settings only apply if AMD is enabled on the Dial command. See
     * [TeXML Dial documentation](https://developers.telnyx.com/api-reference/texml-rest-commands/initiate-an-outbound-call)
     * for enabling AMD. Recommended settings: MachineDetection=Enable, AsyncAmd=true,
     * DetectionMode=Premium.
     */
    class VoicemailDetection
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val onVoicemailDetected: JsonField<OnVoicemailDetected>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("on_voicemail_detected")
            @ExcludeMissing
            onVoicemailDetected: JsonField<OnVoicemailDetected> = JsonMissing.of()
        ) : this(onVoicemailDetected, mutableMapOf())

        /**
         * Action to take when voicemail is detected.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun onVoicemailDetected(): Optional<OnVoicemailDetected> =
            onVoicemailDetected.getOptional("on_voicemail_detected")

        /**
         * Returns the raw JSON value of [onVoicemailDetected].
         *
         * Unlike [onVoicemailDetected], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("on_voicemail_detected")
        @ExcludeMissing
        fun _onVoicemailDetected(): JsonField<OnVoicemailDetected> = onVoicemailDetected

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

            /** Returns a mutable builder for constructing an instance of [VoicemailDetection]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [VoicemailDetection]. */
        class Builder internal constructor() {

            private var onVoicemailDetected: JsonField<OnVoicemailDetected> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(voicemailDetection: VoicemailDetection) = apply {
                onVoicemailDetected = voicemailDetection.onVoicemailDetected
                additionalProperties = voicemailDetection.additionalProperties.toMutableMap()
            }

            /** Action to take when voicemail is detected. */
            fun onVoicemailDetected(onVoicemailDetected: OnVoicemailDetected) =
                onVoicemailDetected(JsonField.of(onVoicemailDetected))

            /**
             * Sets [Builder.onVoicemailDetected] to an arbitrary JSON value.
             *
             * You should usually call [Builder.onVoicemailDetected] with a well-typed
             * [OnVoicemailDetected] value instead. This method is primarily for setting the field
             * to an undocumented or not yet supported value.
             */
            fun onVoicemailDetected(onVoicemailDetected: JsonField<OnVoicemailDetected>) = apply {
                this.onVoicemailDetected = onVoicemailDetected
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
             * Returns an immutable instance of [VoicemailDetection].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): VoicemailDetection =
                VoicemailDetection(onVoicemailDetected, additionalProperties.toMutableMap())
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
        fun validate(): VoicemailDetection = apply {
            if (validated) {
                return@apply
            }

            onVoicemailDetected().ifPresent { it.validate() }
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
        internal fun validity(): Int = (onVoicemailDetected.asKnown().getOrNull()?.validity() ?: 0)

        /** Action to take when voicemail is detected. */
        class OnVoicemailDetected
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val action: JsonField<Action>,
            private val voicemailMessage: JsonField<VoicemailMessage>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("action")
                @ExcludeMissing
                action: JsonField<Action> = JsonMissing.of(),
                @JsonProperty("voicemail_message")
                @ExcludeMissing
                voicemailMessage: JsonField<VoicemailMessage> = JsonMissing.of(),
            ) : this(action, voicemailMessage, mutableMapOf())

            /**
             * The action to take when voicemail is detected.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun action(): Optional<Action> = action.getOptional("action")

            /**
             * Configuration for the voicemail message to leave. Only applicable when action is
             * 'leave_message_and_stop_assistant'.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun voicemailMessage(): Optional<VoicemailMessage> =
                voicemailMessage.getOptional("voicemail_message")

            /**
             * Returns the raw JSON value of [action].
             *
             * Unlike [action], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("action") @ExcludeMissing fun _action(): JsonField<Action> = action

            /**
             * Returns the raw JSON value of [voicemailMessage].
             *
             * Unlike [voicemailMessage], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("voicemail_message")
            @ExcludeMissing
            fun _voicemailMessage(): JsonField<VoicemailMessage> = voicemailMessage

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
                 * Returns a mutable builder for constructing an instance of [OnVoicemailDetected].
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [OnVoicemailDetected]. */
            class Builder internal constructor() {

                private var action: JsonField<Action> = JsonMissing.of()
                private var voicemailMessage: JsonField<VoicemailMessage> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(onVoicemailDetected: OnVoicemailDetected) = apply {
                    action = onVoicemailDetected.action
                    voicemailMessage = onVoicemailDetected.voicemailMessage
                    additionalProperties = onVoicemailDetected.additionalProperties.toMutableMap()
                }

                /** The action to take when voicemail is detected. */
                fun action(action: Action) = action(JsonField.of(action))

                /**
                 * Sets [Builder.action] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.action] with a well-typed [Action] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun action(action: JsonField<Action>) = apply { this.action = action }

                /**
                 * Configuration for the voicemail message to leave. Only applicable when action is
                 * 'leave_message_and_stop_assistant'.
                 */
                fun voicemailMessage(voicemailMessage: VoicemailMessage) =
                    voicemailMessage(JsonField.of(voicemailMessage))

                /**
                 * Sets [Builder.voicemailMessage] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.voicemailMessage] with a well-typed
                 * [VoicemailMessage] value instead. This method is primarily for setting the field
                 * to an undocumented or not yet supported value.
                 */
                fun voicemailMessage(voicemailMessage: JsonField<VoicemailMessage>) = apply {
                    this.voicemailMessage = voicemailMessage
                }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [OnVoicemailDetected].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): OnVoicemailDetected =
                    OnVoicemailDetected(
                        action,
                        voicemailMessage,
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws TelnyxInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): OnVoicemailDetected = apply {
                if (validated) {
                    return@apply
                }

                action().ifPresent { it.validate() }
                voicemailMessage().ifPresent { it.validate() }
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
                (action.asKnown().getOrNull()?.validity() ?: 0) +
                    (voicemailMessage.asKnown().getOrNull()?.validity() ?: 0)

            /** The action to take when voicemail is detected. */
            class Action @JsonCreator private constructor(private val value: JsonField<String>) :
                Enum {

                /**
                 * Returns this class instance's raw value.
                 *
                 * This is usually only useful if this instance was deserialized from data that
                 * doesn't match any known member, and you want to know that value. For example, if
                 * the SDK is on an older version than the API, then the API may respond with new
                 * members that the SDK is unaware of.
                 */
                @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

                companion object {

                    @JvmField val STOP_ASSISTANT = of("stop_assistant")

                    @JvmField
                    val LEAVE_MESSAGE_AND_STOP_ASSISTANT = of("leave_message_and_stop_assistant")

                    @JvmField val CONTINUE_ASSISTANT = of("continue_assistant")

                    @JvmStatic fun of(value: String) = Action(JsonField.of(value))
                }

                /** An enum containing [Action]'s known values. */
                enum class Known {
                    STOP_ASSISTANT,
                    LEAVE_MESSAGE_AND_STOP_ASSISTANT,
                    CONTINUE_ASSISTANT,
                }

                /**
                 * An enum containing [Action]'s known values, as well as an [_UNKNOWN] member.
                 *
                 * An instance of [Action] can contain an unknown value in a couple of cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    STOP_ASSISTANT,
                    LEAVE_MESSAGE_AND_STOP_ASSISTANT,
                    CONTINUE_ASSISTANT,
                    /**
                     * An enum member indicating that [Action] was instantiated with an unknown
                     * value.
                     */
                    _UNKNOWN,
                }

                /**
                 * Returns an enum member corresponding to this class instance's value, or
                 * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                 *
                 * Use the [known] method instead if you're certain the value is always known or if
                 * you want to throw for the unknown case.
                 */
                fun value(): Value =
                    when (this) {
                        STOP_ASSISTANT -> Value.STOP_ASSISTANT
                        LEAVE_MESSAGE_AND_STOP_ASSISTANT -> Value.LEAVE_MESSAGE_AND_STOP_ASSISTANT
                        CONTINUE_ASSISTANT -> Value.CONTINUE_ASSISTANT
                        else -> Value._UNKNOWN
                    }

                /**
                 * Returns an enum member corresponding to this class instance's value.
                 *
                 * Use the [value] method instead if you're uncertain the value is always known and
                 * don't want to throw for the unknown case.
                 *
                 * @throws TelnyxInvalidDataException if this class instance's value is a not a
                 *   known member.
                 */
                fun known(): Known =
                    when (this) {
                        STOP_ASSISTANT -> Known.STOP_ASSISTANT
                        LEAVE_MESSAGE_AND_STOP_ASSISTANT -> Known.LEAVE_MESSAGE_AND_STOP_ASSISTANT
                        CONTINUE_ASSISTANT -> Known.CONTINUE_ASSISTANT
                        else -> throw TelnyxInvalidDataException("Unknown Action: $value")
                    }

                /**
                 * Returns this class instance's primitive wire representation.
                 *
                 * This differs from the [toString] method because that method is primarily for
                 * debugging and generally doesn't throw.
                 *
                 * @throws TelnyxInvalidDataException if this class instance's value does not have
                 *   the expected primitive type.
                 */
                fun asString(): String =
                    _value().asString().orElseThrow {
                        TelnyxInvalidDataException("Value is not a String")
                    }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws TelnyxInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): Action = apply {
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

                    return other is Action && value == other.value
                }

                override fun hashCode() = value.hashCode()

                override fun toString() = value.toString()
            }

            /**
             * Configuration for the voicemail message to leave. Only applicable when action is
             * 'leave_message_and_stop_assistant'.
             */
            class VoicemailMessage
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val message: JsonField<String>,
                private val prompt: JsonField<String>,
                private val type: JsonField<Type>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("message")
                    @ExcludeMissing
                    message: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("prompt")
                    @ExcludeMissing
                    prompt: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of(),
                ) : this(message, prompt, type, mutableMapOf())

                /**
                 * The specific message to leave as voicemail. Only applicable when type is
                 * 'message'.
                 *
                 * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g.
                 *   if the server responded with an unexpected value).
                 */
                fun message(): Optional<String> = message.getOptional("message")

                /**
                 * The prompt to use for generating the voicemail message. Only applicable when type
                 * is 'prompt'.
                 *
                 * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g.
                 *   if the server responded with an unexpected value).
                 */
                fun prompt(): Optional<String> = prompt.getOptional("prompt")

                /**
                 * The type of voicemail message. Use 'prompt' to have the assistant generate a
                 * message based on a prompt, or 'message' to leave a specific message.
                 *
                 * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g.
                 *   if the server responded with an unexpected value).
                 */
                fun type(): Optional<Type> = type.getOptional("type")

                /**
                 * Returns the raw JSON value of [message].
                 *
                 * Unlike [message], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("message") @ExcludeMissing fun _message(): JsonField<String> = message

                /**
                 * Returns the raw JSON value of [prompt].
                 *
                 * Unlike [prompt], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("prompt") @ExcludeMissing fun _prompt(): JsonField<String> = prompt

                /**
                 * Returns the raw JSON value of [type].
                 *
                 * Unlike [type], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<Type> = type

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
                     * Returns a mutable builder for constructing an instance of [VoicemailMessage].
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [VoicemailMessage]. */
                class Builder internal constructor() {

                    private var message: JsonField<String> = JsonMissing.of()
                    private var prompt: JsonField<String> = JsonMissing.of()
                    private var type: JsonField<Type> = JsonMissing.of()
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(voicemailMessage: VoicemailMessage) = apply {
                        message = voicemailMessage.message
                        prompt = voicemailMessage.prompt
                        type = voicemailMessage.type
                        additionalProperties = voicemailMessage.additionalProperties.toMutableMap()
                    }

                    /**
                     * The specific message to leave as voicemail. Only applicable when type is
                     * 'message'.
                     */
                    fun message(message: String) = message(JsonField.of(message))

                    /**
                     * Sets [Builder.message] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.message] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun message(message: JsonField<String>) = apply { this.message = message }

                    /**
                     * The prompt to use for generating the voicemail message. Only applicable when
                     * type is 'prompt'.
                     */
                    fun prompt(prompt: String) = prompt(JsonField.of(prompt))

                    /**
                     * Sets [Builder.prompt] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.prompt] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun prompt(prompt: JsonField<String>) = apply { this.prompt = prompt }

                    /**
                     * The type of voicemail message. Use 'prompt' to have the assistant generate a
                     * message based on a prompt, or 'message' to leave a specific message.
                     */
                    fun type(type: Type) = type(JsonField.of(type))

                    /**
                     * Sets [Builder.type] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.type] with a well-typed [Type] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun type(type: JsonField<Type>) = apply { this.type = type }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [VoicemailMessage].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     */
                    fun build(): VoicemailMessage =
                        VoicemailMessage(message, prompt, type, additionalProperties.toMutableMap())
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws TelnyxInvalidDataException if any value type in this object doesn't match
                 *   its expected type.
                 */
                fun validate(): VoicemailMessage = apply {
                    if (validated) {
                        return@apply
                    }

                    message()
                    prompt()
                    type().ifPresent { it.validate() }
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
                    (if (message.asKnown().isPresent) 1 else 0) +
                        (if (prompt.asKnown().isPresent) 1 else 0) +
                        (type.asKnown().getOrNull()?.validity() ?: 0)

                /**
                 * The type of voicemail message. Use 'prompt' to have the assistant generate a
                 * message based on a prompt, or 'message' to leave a specific message.
                 */
                class Type @JsonCreator private constructor(private val value: JsonField<String>) :
                    Enum {

                    /**
                     * Returns this class instance's raw value.
                     *
                     * This is usually only useful if this instance was deserialized from data that
                     * doesn't match any known member, and you want to know that value. For example,
                     * if the SDK is on an older version than the API, then the API may respond with
                     * new members that the SDK is unaware of.
                     */
                    @com.fasterxml.jackson.annotation.JsonValue
                    fun _value(): JsonField<String> = value

                    companion object {

                        @JvmField val PROMPT = of("prompt")

                        @JvmField val MESSAGE = of("message")

                        @JvmStatic fun of(value: String) = Type(JsonField.of(value))
                    }

                    /** An enum containing [Type]'s known values. */
                    enum class Known {
                        PROMPT,
                        MESSAGE,
                    }

                    /**
                     * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
                     *
                     * An instance of [Type] can contain an unknown value in a couple of cases:
                     * - It was deserialized from data that doesn't match any known member. For
                     *   example, if the SDK is on an older version than the API, then the API may
                     *   respond with new members that the SDK is unaware of.
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        PROMPT,
                        MESSAGE,
                        /**
                         * An enum member indicating that [Type] was instantiated with an unknown
                         * value.
                         */
                        _UNKNOWN,
                    }

                    /**
                     * Returns an enum member corresponding to this class instance's value, or
                     * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                     *
                     * Use the [known] method instead if you're certain the value is always known or
                     * if you want to throw for the unknown case.
                     */
                    fun value(): Value =
                        when (this) {
                            PROMPT -> Value.PROMPT
                            MESSAGE -> Value.MESSAGE
                            else -> Value._UNKNOWN
                        }

                    /**
                     * Returns an enum member corresponding to this class instance's value.
                     *
                     * Use the [value] method instead if you're uncertain the value is always known
                     * and don't want to throw for the unknown case.
                     *
                     * @throws TelnyxInvalidDataException if this class instance's value is a not a
                     *   known member.
                     */
                    fun known(): Known =
                        when (this) {
                            PROMPT -> Known.PROMPT
                            MESSAGE -> Known.MESSAGE
                            else -> throw TelnyxInvalidDataException("Unknown Type: $value")
                        }

                    /**
                     * Returns this class instance's primitive wire representation.
                     *
                     * This differs from the [toString] method because that method is primarily for
                     * debugging and generally doesn't throw.
                     *
                     * @throws TelnyxInvalidDataException if this class instance's value does not
                     *   have the expected primitive type.
                     */
                    fun asString(): String =
                        _value().asString().orElseThrow {
                            TelnyxInvalidDataException("Value is not a String")
                        }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws TelnyxInvalidDataException if any value type in this object doesn't
                     *   match its expected type.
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
                    @JvmSynthetic
                    internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is Type && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is VoicemailMessage &&
                        message == other.message &&
                        prompt == other.prompt &&
                        type == other.type &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(message, prompt, type, additionalProperties)
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "VoicemailMessage{message=$message, prompt=$prompt, type=$type, additionalProperties=$additionalProperties}"
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is OnVoicemailDetected &&
                    action == other.action &&
                    voicemailMessage == other.voicemailMessage &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(action, voicemailMessage, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "OnVoicemailDetected{action=$action, voicemailMessage=$voicemailMessage, additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is VoicemailDetection &&
                onVoicemailDetected == other.onVoicemailDetected &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(onVoicemailDetected, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "VoicemailDetection{onVoicemailDetected=$onVoicemailDetected, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is TelephonySettings &&
            conversationEndedFullHistory == other.conversationEndedFullHistory &&
            defaultTexmlAppId == other.defaultTexmlAppId &&
            disableDtmf == other.disableDtmf &&
            fallbackDestination == other.fallbackDestination &&
            greetingDelayMs == other.greetingDelayMs &&
            noiseSuppression == other.noiseSuppression &&
            noiseSuppressionConfig == other.noiseSuppressionConfig &&
            recordingSettings == other.recordingSettings &&
            sendConversationMessageEvents == other.sendConversationMessageEvents &&
            sendMessageHistoryUpdates == other.sendMessageHistoryUpdates &&
            supportsUnauthenticatedWebCalls == other.supportsUnauthenticatedWebCalls &&
            timeLimitSecs == other.timeLimitSecs &&
            userIdleReplySecs == other.userIdleReplySecs &&
            userIdleTimeoutSecs == other.userIdleTimeoutSecs &&
            voicemailDetection == other.voicemailDetection &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            conversationEndedFullHistory,
            defaultTexmlAppId,
            disableDtmf,
            fallbackDestination,
            greetingDelayMs,
            noiseSuppression,
            noiseSuppressionConfig,
            recordingSettings,
            sendConversationMessageEvents,
            sendMessageHistoryUpdates,
            supportsUnauthenticatedWebCalls,
            timeLimitSecs,
            userIdleReplySecs,
            userIdleTimeoutSecs,
            voicemailDetection,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "TelephonySettings{conversationEndedFullHistory=$conversationEndedFullHistory, defaultTexmlAppId=$defaultTexmlAppId, disableDtmf=$disableDtmf, fallbackDestination=$fallbackDestination, greetingDelayMs=$greetingDelayMs, noiseSuppression=$noiseSuppression, noiseSuppressionConfig=$noiseSuppressionConfig, recordingSettings=$recordingSettings, sendConversationMessageEvents=$sendConversationMessageEvents, sendMessageHistoryUpdates=$sendMessageHistoryUpdates, supportsUnauthenticatedWebCalls=$supportsUnauthenticatedWebCalls, timeLimitSecs=$timeLimitSecs, userIdleReplySecs=$userIdleReplySecs, userIdleTimeoutSecs=$userIdleTimeoutSecs, voicemailDetection=$voicemailDetection, additionalProperties=$additionalProperties}"
}
