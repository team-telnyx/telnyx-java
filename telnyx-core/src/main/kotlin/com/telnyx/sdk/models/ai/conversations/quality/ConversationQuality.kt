// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.conversations.quality

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.telnyx.sdk.core.Enum
import com.telnyx.sdk.core.ExcludeMissing
import com.telnyx.sdk.core.JsonField
import com.telnyx.sdk.core.JsonMissing
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.errors.TelnyxInvalidDataException
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Per-call quality record of an AI Assistant voice call. See
 * [Call quality signals](https://developers.telnyx.com/docs/inference/ai-insights/call-quality) for
 * definitions.
 */
class ConversationQuality
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val assistantId: JsonField<String>,
    private val assistantTurnCount: JsonField<Long>,
    private val assistantVersionId: JsonField<String>,
    private val conversationId: JsonField<String>,
    private val durationMs: JsonField<Long>,
    private val endReason: JsonField<EndReason>,
    private val endedAt: JsonField<OffsetDateTime>,
    private val errorCount: JsonField<Long>,
    private val llmFailure: JsonField<Boolean>,
    private val loopDetected: JsonField<Boolean>,
    private val maxRepeatedReplies: JsonField<Long>,
    private val responseLatencyP50Ms: JsonField<Long>,
    private val responseLatencyP95Ms: JsonField<Long>,
    private val silenceTimeoutCount: JsonField<Long>,
    private val startedAt: JsonField<OffsetDateTime>,
    private val sttFailure: JsonField<Boolean>,
    private val taskSuccess: JsonField<Boolean>,
    private val timeToFirstSpeechMs: JsonField<Long>,
    private val ttsFailure: JsonField<Boolean>,
    private val userTurnCount: JsonField<Long>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("assistant_id")
        @ExcludeMissing
        assistantId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("assistant_turn_count")
        @ExcludeMissing
        assistantTurnCount: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("assistant_version_id")
        @ExcludeMissing
        assistantVersionId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("conversation_id")
        @ExcludeMissing
        conversationId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("duration_ms") @ExcludeMissing durationMs: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("end_reason")
        @ExcludeMissing
        endReason: JsonField<EndReason> = JsonMissing.of(),
        @JsonProperty("ended_at")
        @ExcludeMissing
        endedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("error_count") @ExcludeMissing errorCount: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("llm_failure")
        @ExcludeMissing
        llmFailure: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("loop_detected")
        @ExcludeMissing
        loopDetected: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("max_repeated_replies")
        @ExcludeMissing
        maxRepeatedReplies: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("response_latency_p50_ms")
        @ExcludeMissing
        responseLatencyP50Ms: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("response_latency_p95_ms")
        @ExcludeMissing
        responseLatencyP95Ms: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("silence_timeout_count")
        @ExcludeMissing
        silenceTimeoutCount: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("started_at")
        @ExcludeMissing
        startedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("stt_failure")
        @ExcludeMissing
        sttFailure: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("task_success")
        @ExcludeMissing
        taskSuccess: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("time_to_first_speech_ms")
        @ExcludeMissing
        timeToFirstSpeechMs: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("tts_failure")
        @ExcludeMissing
        ttsFailure: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("user_turn_count")
        @ExcludeMissing
        userTurnCount: JsonField<Long> = JsonMissing.of(),
    ) : this(
        assistantId,
        assistantTurnCount,
        assistantVersionId,
        conversationId,
        durationMs,
        endReason,
        endedAt,
        errorCount,
        llmFailure,
        loopDetected,
        maxRepeatedReplies,
        responseLatencyP50Ms,
        responseLatencyP95Ms,
        silenceTimeoutCount,
        startedAt,
        sttFailure,
        taskSuccess,
        timeToFirstSpeechMs,
        ttsFailure,
        userTurnCount,
        mutableMapOf(),
    )

    /**
     * ID of the assistant that handled the call.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun assistantId(): String = assistantId.getRequired("assistant_id")

    /**
     * Spoken assistant replies.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun assistantTurnCount(): Long = assistantTurnCount.getRequired("assistant_turn_count")

    /**
     * Assistant version the call ran, when known.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun assistantVersionId(): Optional<String> =
        assistantVersionId.getOptional("assistant_version_id")

    /**
     * ID of the conversation.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun conversationId(): String = conversationId.getRequired("conversation_id")

    /**
     * Call duration in milliseconds.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun durationMs(): Long = durationMs.getRequired("duration_ms")

    /**
     * Why the call ended. `timeout` covers both the user idle timeout and the maximum call
     * duration.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun endReason(): EndReason = endReason.getRequired("end_reason")

    /**
     * When the call ended.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun endedAt(): OffsetDateTime = endedAt.getRequired("ended_at")

    /**
     * Errors reported during the call, including the one that ended it.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun errorCount(): Long = errorCount.getRequired("error_count")

    /**
     * The language model failed at least once.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun llmFailure(): Boolean = llmFailure.getRequired("llm_failure")

    /**
     * The assistant gave 3 or more near-identical replies in a row.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun loopDetected(): Boolean = loopDetected.getRequired("loop_detected")

    /**
     * Longest run of consecutive near-identical assistant replies.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun maxRepeatedReplies(): Long = maxRepeatedReplies.getRequired("max_repeated_replies")

    /**
     * Median time from the end of the caller's speech to the start of the assistant's reply; null
     * without such a reply.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun responseLatencyP50Ms(): Optional<Long> =
        responseLatencyP50Ms.getOptional("response_latency_p50_ms")

    /**
     * 95th percentile (nearest rank) of the same response latency; null without such a reply.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun responseLatencyP95Ms(): Optional<Long> =
        responseLatencyP95Ms.getOptional("response_latency_p95_ms")

    /**
     * User-silence timeouts hit: idle re-prompts plus the idle hangup.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun silenceTimeoutCount(): Long = silenceTimeoutCount.getRequired("silence_timeout_count")

    /**
     * When the assistant started.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun startedAt(): OffsetDateTime = startedAt.getRequired("started_at")

    /**
     * Speech-to-text failed at least once.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun sttFailure(): Boolean = sttFailure.getRequired("stt_failure")

    /**
     * From the conversation's latest completed insight whose result has a boolean `task_success`
     * field; null until such an insight exists.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun taskSuccess(): Optional<Boolean> = taskSuccess.getOptional("task_success")

    /**
     * Time from the start request to the first assistant audio sent to the call; null when not
     * measured (the assistant never spoke, or a Realtime WebSocket session).
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun timeToFirstSpeechMs(): Optional<Long> =
        timeToFirstSpeechMs.getOptional("time_to_first_speech_ms")

    /**
     * Text-to-speech failed at least once.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun ttsFailure(): Boolean = ttsFailure.getRequired("tts_failure")

    /**
     * Caller utterances transcribed to non-empty text.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun userTurnCount(): Long = userTurnCount.getRequired("user_turn_count")

    /**
     * Returns the raw JSON value of [assistantId].
     *
     * Unlike [assistantId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("assistant_id")
    @ExcludeMissing
    fun _assistantId(): JsonField<String> = assistantId

    /**
     * Returns the raw JSON value of [assistantTurnCount].
     *
     * Unlike [assistantTurnCount], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("assistant_turn_count")
    @ExcludeMissing
    fun _assistantTurnCount(): JsonField<Long> = assistantTurnCount

    /**
     * Returns the raw JSON value of [assistantVersionId].
     *
     * Unlike [assistantVersionId], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("assistant_version_id")
    @ExcludeMissing
    fun _assistantVersionId(): JsonField<String> = assistantVersionId

    /**
     * Returns the raw JSON value of [conversationId].
     *
     * Unlike [conversationId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("conversation_id")
    @ExcludeMissing
    fun _conversationId(): JsonField<String> = conversationId

    /**
     * Returns the raw JSON value of [durationMs].
     *
     * Unlike [durationMs], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("duration_ms") @ExcludeMissing fun _durationMs(): JsonField<Long> = durationMs

    /**
     * Returns the raw JSON value of [endReason].
     *
     * Unlike [endReason], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("end_reason") @ExcludeMissing fun _endReason(): JsonField<EndReason> = endReason

    /**
     * Returns the raw JSON value of [endedAt].
     *
     * Unlike [endedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("ended_at") @ExcludeMissing fun _endedAt(): JsonField<OffsetDateTime> = endedAt

    /**
     * Returns the raw JSON value of [errorCount].
     *
     * Unlike [errorCount], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("error_count") @ExcludeMissing fun _errorCount(): JsonField<Long> = errorCount

    /**
     * Returns the raw JSON value of [llmFailure].
     *
     * Unlike [llmFailure], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("llm_failure") @ExcludeMissing fun _llmFailure(): JsonField<Boolean> = llmFailure

    /**
     * Returns the raw JSON value of [loopDetected].
     *
     * Unlike [loopDetected], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("loop_detected")
    @ExcludeMissing
    fun _loopDetected(): JsonField<Boolean> = loopDetected

    /**
     * Returns the raw JSON value of [maxRepeatedReplies].
     *
     * Unlike [maxRepeatedReplies], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("max_repeated_replies")
    @ExcludeMissing
    fun _maxRepeatedReplies(): JsonField<Long> = maxRepeatedReplies

    /**
     * Returns the raw JSON value of [responseLatencyP50Ms].
     *
     * Unlike [responseLatencyP50Ms], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("response_latency_p50_ms")
    @ExcludeMissing
    fun _responseLatencyP50Ms(): JsonField<Long> = responseLatencyP50Ms

    /**
     * Returns the raw JSON value of [responseLatencyP95Ms].
     *
     * Unlike [responseLatencyP95Ms], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("response_latency_p95_ms")
    @ExcludeMissing
    fun _responseLatencyP95Ms(): JsonField<Long> = responseLatencyP95Ms

    /**
     * Returns the raw JSON value of [silenceTimeoutCount].
     *
     * Unlike [silenceTimeoutCount], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("silence_timeout_count")
    @ExcludeMissing
    fun _silenceTimeoutCount(): JsonField<Long> = silenceTimeoutCount

    /**
     * Returns the raw JSON value of [startedAt].
     *
     * Unlike [startedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("started_at")
    @ExcludeMissing
    fun _startedAt(): JsonField<OffsetDateTime> = startedAt

    /**
     * Returns the raw JSON value of [sttFailure].
     *
     * Unlike [sttFailure], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("stt_failure") @ExcludeMissing fun _sttFailure(): JsonField<Boolean> = sttFailure

    /**
     * Returns the raw JSON value of [taskSuccess].
     *
     * Unlike [taskSuccess], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("task_success")
    @ExcludeMissing
    fun _taskSuccess(): JsonField<Boolean> = taskSuccess

    /**
     * Returns the raw JSON value of [timeToFirstSpeechMs].
     *
     * Unlike [timeToFirstSpeechMs], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("time_to_first_speech_ms")
    @ExcludeMissing
    fun _timeToFirstSpeechMs(): JsonField<Long> = timeToFirstSpeechMs

    /**
     * Returns the raw JSON value of [ttsFailure].
     *
     * Unlike [ttsFailure], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("tts_failure") @ExcludeMissing fun _ttsFailure(): JsonField<Boolean> = ttsFailure

    /**
     * Returns the raw JSON value of [userTurnCount].
     *
     * Unlike [userTurnCount], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("user_turn_count")
    @ExcludeMissing
    fun _userTurnCount(): JsonField<Long> = userTurnCount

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
         * Returns a mutable builder for constructing an instance of [ConversationQuality].
         *
         * The following fields are required:
         * ```java
         * .assistantId()
         * .assistantTurnCount()
         * .assistantVersionId()
         * .conversationId()
         * .durationMs()
         * .endReason()
         * .endedAt()
         * .errorCount()
         * .llmFailure()
         * .loopDetected()
         * .maxRepeatedReplies()
         * .responseLatencyP50Ms()
         * .responseLatencyP95Ms()
         * .silenceTimeoutCount()
         * .startedAt()
         * .sttFailure()
         * .taskSuccess()
         * .timeToFirstSpeechMs()
         * .ttsFailure()
         * .userTurnCount()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ConversationQuality]. */
    class Builder internal constructor() {

        private var assistantId: JsonField<String>? = null
        private var assistantTurnCount: JsonField<Long>? = null
        private var assistantVersionId: JsonField<String>? = null
        private var conversationId: JsonField<String>? = null
        private var durationMs: JsonField<Long>? = null
        private var endReason: JsonField<EndReason>? = null
        private var endedAt: JsonField<OffsetDateTime>? = null
        private var errorCount: JsonField<Long>? = null
        private var llmFailure: JsonField<Boolean>? = null
        private var loopDetected: JsonField<Boolean>? = null
        private var maxRepeatedReplies: JsonField<Long>? = null
        private var responseLatencyP50Ms: JsonField<Long>? = null
        private var responseLatencyP95Ms: JsonField<Long>? = null
        private var silenceTimeoutCount: JsonField<Long>? = null
        private var startedAt: JsonField<OffsetDateTime>? = null
        private var sttFailure: JsonField<Boolean>? = null
        private var taskSuccess: JsonField<Boolean>? = null
        private var timeToFirstSpeechMs: JsonField<Long>? = null
        private var ttsFailure: JsonField<Boolean>? = null
        private var userTurnCount: JsonField<Long>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(conversationQuality: ConversationQuality) = apply {
            assistantId = conversationQuality.assistantId
            assistantTurnCount = conversationQuality.assistantTurnCount
            assistantVersionId = conversationQuality.assistantVersionId
            conversationId = conversationQuality.conversationId
            durationMs = conversationQuality.durationMs
            endReason = conversationQuality.endReason
            endedAt = conversationQuality.endedAt
            errorCount = conversationQuality.errorCount
            llmFailure = conversationQuality.llmFailure
            loopDetected = conversationQuality.loopDetected
            maxRepeatedReplies = conversationQuality.maxRepeatedReplies
            responseLatencyP50Ms = conversationQuality.responseLatencyP50Ms
            responseLatencyP95Ms = conversationQuality.responseLatencyP95Ms
            silenceTimeoutCount = conversationQuality.silenceTimeoutCount
            startedAt = conversationQuality.startedAt
            sttFailure = conversationQuality.sttFailure
            taskSuccess = conversationQuality.taskSuccess
            timeToFirstSpeechMs = conversationQuality.timeToFirstSpeechMs
            ttsFailure = conversationQuality.ttsFailure
            userTurnCount = conversationQuality.userTurnCount
            additionalProperties = conversationQuality.additionalProperties.toMutableMap()
        }

        /** ID of the assistant that handled the call. */
        fun assistantId(assistantId: String) = assistantId(JsonField.of(assistantId))

        /**
         * Sets [Builder.assistantId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.assistantId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun assistantId(assistantId: JsonField<String>) = apply { this.assistantId = assistantId }

        /** Spoken assistant replies. */
        fun assistantTurnCount(assistantTurnCount: Long) =
            assistantTurnCount(JsonField.of(assistantTurnCount))

        /**
         * Sets [Builder.assistantTurnCount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.assistantTurnCount] with a well-typed [Long] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun assistantTurnCount(assistantTurnCount: JsonField<Long>) = apply {
            this.assistantTurnCount = assistantTurnCount
        }

        /** Assistant version the call ran, when known. */
        fun assistantVersionId(assistantVersionId: String?) =
            assistantVersionId(JsonField.ofNullable(assistantVersionId))

        /**
         * Alias for calling [Builder.assistantVersionId] with `assistantVersionId.orElse(null)`.
         */
        fun assistantVersionId(assistantVersionId: Optional<String>) =
            assistantVersionId(assistantVersionId.getOrNull())

        /**
         * Sets [Builder.assistantVersionId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.assistantVersionId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun assistantVersionId(assistantVersionId: JsonField<String>) = apply {
            this.assistantVersionId = assistantVersionId
        }

        /** ID of the conversation. */
        fun conversationId(conversationId: String) = conversationId(JsonField.of(conversationId))

        /**
         * Sets [Builder.conversationId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.conversationId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun conversationId(conversationId: JsonField<String>) = apply {
            this.conversationId = conversationId
        }

        /** Call duration in milliseconds. */
        fun durationMs(durationMs: Long) = durationMs(JsonField.of(durationMs))

        /**
         * Sets [Builder.durationMs] to an arbitrary JSON value.
         *
         * You should usually call [Builder.durationMs] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun durationMs(durationMs: JsonField<Long>) = apply { this.durationMs = durationMs }

        /**
         * Why the call ended. `timeout` covers both the user idle timeout and the maximum call
         * duration.
         */
        fun endReason(endReason: EndReason) = endReason(JsonField.of(endReason))

        /**
         * Sets [Builder.endReason] to an arbitrary JSON value.
         *
         * You should usually call [Builder.endReason] with a well-typed [EndReason] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun endReason(endReason: JsonField<EndReason>) = apply { this.endReason = endReason }

        /** When the call ended. */
        fun endedAt(endedAt: OffsetDateTime) = endedAt(JsonField.of(endedAt))

        /**
         * Sets [Builder.endedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.endedAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun endedAt(endedAt: JsonField<OffsetDateTime>) = apply { this.endedAt = endedAt }

        /** Errors reported during the call, including the one that ended it. */
        fun errorCount(errorCount: Long) = errorCount(JsonField.of(errorCount))

        /**
         * Sets [Builder.errorCount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.errorCount] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun errorCount(errorCount: JsonField<Long>) = apply { this.errorCount = errorCount }

        /** The language model failed at least once. */
        fun llmFailure(llmFailure: Boolean) = llmFailure(JsonField.of(llmFailure))

        /**
         * Sets [Builder.llmFailure] to an arbitrary JSON value.
         *
         * You should usually call [Builder.llmFailure] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun llmFailure(llmFailure: JsonField<Boolean>) = apply { this.llmFailure = llmFailure }

        /** The assistant gave 3 or more near-identical replies in a row. */
        fun loopDetected(loopDetected: Boolean) = loopDetected(JsonField.of(loopDetected))

        /**
         * Sets [Builder.loopDetected] to an arbitrary JSON value.
         *
         * You should usually call [Builder.loopDetected] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun loopDetected(loopDetected: JsonField<Boolean>) = apply {
            this.loopDetected = loopDetected
        }

        /** Longest run of consecutive near-identical assistant replies. */
        fun maxRepeatedReplies(maxRepeatedReplies: Long) =
            maxRepeatedReplies(JsonField.of(maxRepeatedReplies))

        /**
         * Sets [Builder.maxRepeatedReplies] to an arbitrary JSON value.
         *
         * You should usually call [Builder.maxRepeatedReplies] with a well-typed [Long] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun maxRepeatedReplies(maxRepeatedReplies: JsonField<Long>) = apply {
            this.maxRepeatedReplies = maxRepeatedReplies
        }

        /**
         * Median time from the end of the caller's speech to the start of the assistant's reply;
         * null without such a reply.
         */
        fun responseLatencyP50Ms(responseLatencyP50Ms: Long?) =
            responseLatencyP50Ms(JsonField.ofNullable(responseLatencyP50Ms))

        /**
         * Alias for [Builder.responseLatencyP50Ms].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun responseLatencyP50Ms(responseLatencyP50Ms: Long) =
            responseLatencyP50Ms(responseLatencyP50Ms as Long?)

        /**
         * Alias for calling [Builder.responseLatencyP50Ms] with
         * `responseLatencyP50Ms.orElse(null)`.
         */
        fun responseLatencyP50Ms(responseLatencyP50Ms: Optional<Long>) =
            responseLatencyP50Ms(responseLatencyP50Ms.getOrNull())

        /**
         * Sets [Builder.responseLatencyP50Ms] to an arbitrary JSON value.
         *
         * You should usually call [Builder.responseLatencyP50Ms] with a well-typed [Long] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun responseLatencyP50Ms(responseLatencyP50Ms: JsonField<Long>) = apply {
            this.responseLatencyP50Ms = responseLatencyP50Ms
        }

        /**
         * 95th percentile (nearest rank) of the same response latency; null without such a reply.
         */
        fun responseLatencyP95Ms(responseLatencyP95Ms: Long?) =
            responseLatencyP95Ms(JsonField.ofNullable(responseLatencyP95Ms))

        /**
         * Alias for [Builder.responseLatencyP95Ms].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun responseLatencyP95Ms(responseLatencyP95Ms: Long) =
            responseLatencyP95Ms(responseLatencyP95Ms as Long?)

        /**
         * Alias for calling [Builder.responseLatencyP95Ms] with
         * `responseLatencyP95Ms.orElse(null)`.
         */
        fun responseLatencyP95Ms(responseLatencyP95Ms: Optional<Long>) =
            responseLatencyP95Ms(responseLatencyP95Ms.getOrNull())

        /**
         * Sets [Builder.responseLatencyP95Ms] to an arbitrary JSON value.
         *
         * You should usually call [Builder.responseLatencyP95Ms] with a well-typed [Long] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun responseLatencyP95Ms(responseLatencyP95Ms: JsonField<Long>) = apply {
            this.responseLatencyP95Ms = responseLatencyP95Ms
        }

        /** User-silence timeouts hit: idle re-prompts plus the idle hangup. */
        fun silenceTimeoutCount(silenceTimeoutCount: Long) =
            silenceTimeoutCount(JsonField.of(silenceTimeoutCount))

        /**
         * Sets [Builder.silenceTimeoutCount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.silenceTimeoutCount] with a well-typed [Long] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun silenceTimeoutCount(silenceTimeoutCount: JsonField<Long>) = apply {
            this.silenceTimeoutCount = silenceTimeoutCount
        }

        /** When the assistant started. */
        fun startedAt(startedAt: OffsetDateTime) = startedAt(JsonField.of(startedAt))

        /**
         * Sets [Builder.startedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.startedAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun startedAt(startedAt: JsonField<OffsetDateTime>) = apply { this.startedAt = startedAt }

        /** Speech-to-text failed at least once. */
        fun sttFailure(sttFailure: Boolean) = sttFailure(JsonField.of(sttFailure))

        /**
         * Sets [Builder.sttFailure] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sttFailure] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun sttFailure(sttFailure: JsonField<Boolean>) = apply { this.sttFailure = sttFailure }

        /**
         * From the conversation's latest completed insight whose result has a boolean
         * `task_success` field; null until such an insight exists.
         */
        fun taskSuccess(taskSuccess: Boolean?) = taskSuccess(JsonField.ofNullable(taskSuccess))

        /**
         * Alias for [Builder.taskSuccess].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun taskSuccess(taskSuccess: Boolean) = taskSuccess(taskSuccess as Boolean?)

        /** Alias for calling [Builder.taskSuccess] with `taskSuccess.orElse(null)`. */
        fun taskSuccess(taskSuccess: Optional<Boolean>) = taskSuccess(taskSuccess.getOrNull())

        /**
         * Sets [Builder.taskSuccess] to an arbitrary JSON value.
         *
         * You should usually call [Builder.taskSuccess] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun taskSuccess(taskSuccess: JsonField<Boolean>) = apply { this.taskSuccess = taskSuccess }

        /**
         * Time from the start request to the first assistant audio sent to the call; null when not
         * measured (the assistant never spoke, or a Realtime WebSocket session).
         */
        fun timeToFirstSpeechMs(timeToFirstSpeechMs: Long?) =
            timeToFirstSpeechMs(JsonField.ofNullable(timeToFirstSpeechMs))

        /**
         * Alias for [Builder.timeToFirstSpeechMs].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun timeToFirstSpeechMs(timeToFirstSpeechMs: Long) =
            timeToFirstSpeechMs(timeToFirstSpeechMs as Long?)

        /**
         * Alias for calling [Builder.timeToFirstSpeechMs] with `timeToFirstSpeechMs.orElse(null)`.
         */
        fun timeToFirstSpeechMs(timeToFirstSpeechMs: Optional<Long>) =
            timeToFirstSpeechMs(timeToFirstSpeechMs.getOrNull())

        /**
         * Sets [Builder.timeToFirstSpeechMs] to an arbitrary JSON value.
         *
         * You should usually call [Builder.timeToFirstSpeechMs] with a well-typed [Long] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun timeToFirstSpeechMs(timeToFirstSpeechMs: JsonField<Long>) = apply {
            this.timeToFirstSpeechMs = timeToFirstSpeechMs
        }

        /** Text-to-speech failed at least once. */
        fun ttsFailure(ttsFailure: Boolean) = ttsFailure(JsonField.of(ttsFailure))

        /**
         * Sets [Builder.ttsFailure] to an arbitrary JSON value.
         *
         * You should usually call [Builder.ttsFailure] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun ttsFailure(ttsFailure: JsonField<Boolean>) = apply { this.ttsFailure = ttsFailure }

        /** Caller utterances transcribed to non-empty text. */
        fun userTurnCount(userTurnCount: Long) = userTurnCount(JsonField.of(userTurnCount))

        /**
         * Sets [Builder.userTurnCount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.userTurnCount] with a well-typed [Long] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun userTurnCount(userTurnCount: JsonField<Long>) = apply {
            this.userTurnCount = userTurnCount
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
         * Returns an immutable instance of [ConversationQuality].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .assistantId()
         * .assistantTurnCount()
         * .assistantVersionId()
         * .conversationId()
         * .durationMs()
         * .endReason()
         * .endedAt()
         * .errorCount()
         * .llmFailure()
         * .loopDetected()
         * .maxRepeatedReplies()
         * .responseLatencyP50Ms()
         * .responseLatencyP95Ms()
         * .silenceTimeoutCount()
         * .startedAt()
         * .sttFailure()
         * .taskSuccess()
         * .timeToFirstSpeechMs()
         * .ttsFailure()
         * .userTurnCount()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): ConversationQuality =
            ConversationQuality(
                checkRequired("assistantId", assistantId),
                checkRequired("assistantTurnCount", assistantTurnCount),
                checkRequired("assistantVersionId", assistantVersionId),
                checkRequired("conversationId", conversationId),
                checkRequired("durationMs", durationMs),
                checkRequired("endReason", endReason),
                checkRequired("endedAt", endedAt),
                checkRequired("errorCount", errorCount),
                checkRequired("llmFailure", llmFailure),
                checkRequired("loopDetected", loopDetected),
                checkRequired("maxRepeatedReplies", maxRepeatedReplies),
                checkRequired("responseLatencyP50Ms", responseLatencyP50Ms),
                checkRequired("responseLatencyP95Ms", responseLatencyP95Ms),
                checkRequired("silenceTimeoutCount", silenceTimeoutCount),
                checkRequired("startedAt", startedAt),
                checkRequired("sttFailure", sttFailure),
                checkRequired("taskSuccess", taskSuccess),
                checkRequired("timeToFirstSpeechMs", timeToFirstSpeechMs),
                checkRequired("ttsFailure", ttsFailure),
                checkRequired("userTurnCount", userTurnCount),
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
    fun validate(): ConversationQuality = apply {
        if (validated) {
            return@apply
        }

        assistantId()
        assistantTurnCount()
        assistantVersionId()
        conversationId()
        durationMs()
        endReason().validate()
        endedAt()
        errorCount()
        llmFailure()
        loopDetected()
        maxRepeatedReplies()
        responseLatencyP50Ms()
        responseLatencyP95Ms()
        silenceTimeoutCount()
        startedAt()
        sttFailure()
        taskSuccess()
        timeToFirstSpeechMs()
        ttsFailure()
        userTurnCount()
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
        (if (assistantId.asKnown().isPresent) 1 else 0) +
            (if (assistantTurnCount.asKnown().isPresent) 1 else 0) +
            (if (assistantVersionId.asKnown().isPresent) 1 else 0) +
            (if (conversationId.asKnown().isPresent) 1 else 0) +
            (if (durationMs.asKnown().isPresent) 1 else 0) +
            (endReason.asKnown().getOrNull()?.validity() ?: 0) +
            (if (endedAt.asKnown().isPresent) 1 else 0) +
            (if (errorCount.asKnown().isPresent) 1 else 0) +
            (if (llmFailure.asKnown().isPresent) 1 else 0) +
            (if (loopDetected.asKnown().isPresent) 1 else 0) +
            (if (maxRepeatedReplies.asKnown().isPresent) 1 else 0) +
            (if (responseLatencyP50Ms.asKnown().isPresent) 1 else 0) +
            (if (responseLatencyP95Ms.asKnown().isPresent) 1 else 0) +
            (if (silenceTimeoutCount.asKnown().isPresent) 1 else 0) +
            (if (startedAt.asKnown().isPresent) 1 else 0) +
            (if (sttFailure.asKnown().isPresent) 1 else 0) +
            (if (taskSuccess.asKnown().isPresent) 1 else 0) +
            (if (timeToFirstSpeechMs.asKnown().isPresent) 1 else 0) +
            (if (ttsFailure.asKnown().isPresent) 1 else 0) +
            (if (userTurnCount.asKnown().isPresent) 1 else 0)

    /**
     * Why the call ended. `timeout` covers both the user idle timeout and the maximum call
     * duration.
     */
    class EndReason @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val USER_HANGUP = of("user_hangup")

            @JvmField val ASSISTANT_HANGUP = of("assistant_hangup")

            @JvmField val TRANSFER = of("transfer")

            @JvmField val ERROR = of("error")

            @JvmField val TIMEOUT = of("timeout")

            @JvmField val OTHER = of("other")

            @JvmStatic fun of(value: String) = EndReason(JsonField.of(value))
        }

        /** An enum containing [EndReason]'s known values. */
        enum class Known {
            USER_HANGUP,
            ASSISTANT_HANGUP,
            TRANSFER,
            ERROR,
            TIMEOUT,
            OTHER,
        }

        /**
         * An enum containing [EndReason]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [EndReason] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            USER_HANGUP,
            ASSISTANT_HANGUP,
            TRANSFER,
            ERROR,
            TIMEOUT,
            OTHER,
            /**
             * An enum member indicating that [EndReason] was instantiated with an unknown value.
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
                USER_HANGUP -> Value.USER_HANGUP
                ASSISTANT_HANGUP -> Value.ASSISTANT_HANGUP
                TRANSFER -> Value.TRANSFER
                ERROR -> Value.ERROR
                TIMEOUT -> Value.TIMEOUT
                OTHER -> Value.OTHER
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
                USER_HANGUP -> Known.USER_HANGUP
                ASSISTANT_HANGUP -> Known.ASSISTANT_HANGUP
                TRANSFER -> Known.TRANSFER
                ERROR -> Known.ERROR
                TIMEOUT -> Known.TIMEOUT
                OTHER -> Known.OTHER
                else -> throw TelnyxInvalidDataException("Unknown EndReason: $value")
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
        fun validate(): EndReason = apply {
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

            return other is EndReason && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ConversationQuality &&
            assistantId == other.assistantId &&
            assistantTurnCount == other.assistantTurnCount &&
            assistantVersionId == other.assistantVersionId &&
            conversationId == other.conversationId &&
            durationMs == other.durationMs &&
            endReason == other.endReason &&
            endedAt == other.endedAt &&
            errorCount == other.errorCount &&
            llmFailure == other.llmFailure &&
            loopDetected == other.loopDetected &&
            maxRepeatedReplies == other.maxRepeatedReplies &&
            responseLatencyP50Ms == other.responseLatencyP50Ms &&
            responseLatencyP95Ms == other.responseLatencyP95Ms &&
            silenceTimeoutCount == other.silenceTimeoutCount &&
            startedAt == other.startedAt &&
            sttFailure == other.sttFailure &&
            taskSuccess == other.taskSuccess &&
            timeToFirstSpeechMs == other.timeToFirstSpeechMs &&
            ttsFailure == other.ttsFailure &&
            userTurnCount == other.userTurnCount &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            assistantId,
            assistantTurnCount,
            assistantVersionId,
            conversationId,
            durationMs,
            endReason,
            endedAt,
            errorCount,
            llmFailure,
            loopDetected,
            maxRepeatedReplies,
            responseLatencyP50Ms,
            responseLatencyP95Ms,
            silenceTimeoutCount,
            startedAt,
            sttFailure,
            taskSuccess,
            timeToFirstSpeechMs,
            ttsFailure,
            userTurnCount,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "ConversationQuality{assistantId=$assistantId, assistantTurnCount=$assistantTurnCount, assistantVersionId=$assistantVersionId, conversationId=$conversationId, durationMs=$durationMs, endReason=$endReason, endedAt=$endedAt, errorCount=$errorCount, llmFailure=$llmFailure, loopDetected=$loopDetected, maxRepeatedReplies=$maxRepeatedReplies, responseLatencyP50Ms=$responseLatencyP50Ms, responseLatencyP95Ms=$responseLatencyP95Ms, silenceTimeoutCount=$silenceTimeoutCount, startedAt=$startedAt, sttFailure=$sttFailure, taskSuccess=$taskSuccess, timeToFirstSpeechMs=$timeToFirstSpeechMs, ttsFailure=$ttsFailure, userTurnCount=$userTurnCount, additionalProperties=$additionalProperties}"
}
