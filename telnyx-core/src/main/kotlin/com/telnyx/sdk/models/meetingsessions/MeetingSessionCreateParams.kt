// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.meetingsessions

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.ObjectCodec
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.SerializerProvider
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.BaseDeserializer
import com.telnyx.sdk.core.BaseSerializer
import com.telnyx.sdk.core.Enum
import com.telnyx.sdk.core.ExcludeMissing
import com.telnyx.sdk.core.JsonField
import com.telnyx.sdk.core.JsonMissing
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.Params
import com.telnyx.sdk.core.allMaxBy
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.core.getOrThrow
import com.telnyx.sdk.core.http.QueryParams
import com.telnyx.sdk.core.toImmutable
import com.telnyx.sdk.errors.TelnyxInvalidDataException
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Creates a meeting session and returns 201, or 200 for a replay. Use a unique `idempotency_key`
 * per intended join and reuse the same key and request on retries. Reusing a key with a different
 * join configuration or meeting URL can return 409 invalid_state. Always retry with the original
 * request. The session can pass through joining and waiting_for_admission before active. Optional
 * `camera_image` input is write-only and applies when no assistant avatar takes precedence. An
 * ignored URL is not fetched. An effective URL source is resolved before bot creation; the source
 * URL and image bytes are not returned in the session response. Treat signed URLs as credentials.
 * With `assistant.avatar: true`, the assistant is read before the bot is created: an assistant
 * without a Telnyx avatar configured is rejected with 400 `invalid_request` (message prefix
 * `assistant_avatar_not_configured:`), an unknown assistant with 400 `invalid_request` (prefix
 * `assistant_not_found:`), and a failed lookup with 503 `assistant_lookup_unavailable`; no bot is
 * created in any of these cases.
 */
class MeetingSessionCreateParams
private constructor(
    private val body: Body,
    private val additionalHeaders: com.telnyx.sdk.core.http.Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /**
     * The meeting URL the bot should join.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun meetingUrl(): String = body.meetingUrl()

    /**
     * Attach a Telnyx AI Assistant owned by the authenticated account. Supply its ID and optional
     * conversation settings. Unknown fields are rejected.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun assistant(): Optional<Assistant> = body.assistant()

    /**
     * When enabled, a human participant `speech_on` event interrupts and stops the current bot
     * audio; it does not bypass admission or initiate speech. Assistant sessions reject `barge_in:
     * true`.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun bargeIn(): Optional<Boolean> = body.bargeIn()

    /**
     * Display name for the bot in the meeting. Defaults to "Meeting Bot". Must contain at least one
     * non-whitespace character.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun botName(): Optional<String> = body.botName()

    /**
     * Not supported for Google Meet and Teams joins (422 unsupported_capability). Write-only static
     * camera-tile image for this session, not an account or participant profile photo. Supply
     * exactly one JPEG source. When effective, the image is used as the bot's static camera/video
     * output; presentation varies by meeting platform and recording configuration and is not
     * guaranteed in recordings. An attached assistant or avatar takes precedence, so this input is
     * ignored and a URL source is not fetched.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun cameraImage(): Optional<CameraImage> = body.cameraImage()

    /**
     * A message the bot posts to the meeting's chat as soon as it becomes active — typically a
     * recording disclosure. Delivered at most once. Independent of `speak_on_enter`: both may be
     * set, and the chat message posts first because it does not wait for text-to-speech or avatar
     * startup. Rejected with 422 `unsupported_capability` on platforms without meeting chat. For
     * Google Meet and Teams, text must be nonblank, at most 4096 UTF-8 bytes, with no control
     * characters except tabs and line breaks. Counts toward the 1000-chat-request session limit.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun chatOnEnter(): Optional<String> = body.chatOnEnter()

    /**
     * Use a unique key per intended join and reuse the same key and request on retries. Reusing a
     * key with a different join configuration or meeting URL can return 409 invalid_state. Always
     * retry with the original request.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun idempotencyKey(): Optional<String> = body.idempotencyKey()

    /**
     * Future ISO-8601 join timestamp including timezone. Google Meet and Teams accept dates at most
     * three years ahead. Omit for an immediate join. Assistant sessions created through this
     * endpoint must join immediately.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun joinAt(): Optional<OffsetDateTime> = body.joinAt()

    /**
     * Automatic departure settings for Google Meet and Teams. Omitted fields use the default
     * behavior. Set at creation; cannot be changed later. Zoom ignores this policy.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun leavePolicy(): Optional<MeetingSessionLeavePolicy> = body.leavePolicy()

    /**
     * Arbitrary key-value metadata attached to the session. The serialized JSON representation must
     * not exceed 16384 characters at runtime.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun metadata(): Optional<Metadata> = body.metadata()

    /**
     * Google Meet and Teams: defaults to true when recording_export is supplied and false
     * otherwise. True requires recording_export.bucket; false cannot be combined with
     * recording_export. Zoom: defaults to true, and the recording is held by the Meeting service;
     * false disables the saved recording, and recording_export is ignored. Fixed at creation, with
     * no pause/resume action.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun recording(): Optional<Boolean> = body.recording()

    /**
     * Customer-owned Telnyx Storage destination for recording exports. Uses the authenticated
     * organization and user; do not supply credentials, region, organization ID or object key.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun recordingExport(): Optional<MeetingSessionRecordingDestination> = body.recordingExport()

    /**
     * Deletes the recording automatically. Supply exactly one of hours, days, or delete_at.
     * Requires recording to be enabled: on Google Meet and Teams that means
     * recording_export.bucket, and recording: false with a retention policy is rejected with 400.
     * On Zoom the recording held by the Meeting service is deleted; that recording is removed after
     * 167 hours at the latest, so a longer policy does not keep it longer. Fixed at creation. Only
     * the recording is deleted; the session, transcript, events, and artifacts are kept. Returns
     * 503 not_configured when automatic deletion is unavailable.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun recordingRetention(): Optional<RecordingRetention> = body.recordingRetention()

    /**
     * Where participant video goes in the recording while a screen is shared, on Google Meet,
     * Teams, and Zoom. overlap (default) keeps the default layout, in which participant video can
     * cover part of the shared screen. beside places participant video in a column next to the
     * shared screen. hide records the shared screen alone. When nobody is sharing, the frame
     * follows recording_view. Accepted at creation only; does not enable recording by itself.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun recordingScreenshareParticipants(): Optional<RecordingScreenshareParticipants> =
        body.recordingScreenshareParticipants()

    /**
     * Recording layout while nobody is sharing a screen. Defaults to speaker_view. gallery_view_v2
     * is a Zoom grid that also draws a named tile for participants whose camera is off; Google Meet
     * and Teams treat it as gallery_view and return it as gallery_view. audio_only records a Zoom
     * meeting without video; Google Meet and Teams reject it with 422 unsupported_capability.
     * speaker_view_no_sidebar applies to Google Meet and Teams and is ignored for Zoom. Accepted at
     * creation only; does not enable recording by itself.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun recordingView(): Optional<RecordingView> = body.recordingView()

    /**
     * Join as one of the accounts in a login group owned by the authenticated account, instead of
     * as an anonymous guest. Google Meet and Teams only. The bot uses the account's own display
     * name and picture; `bot_name` is not shown. A signed-in bot never falls back to joining as a
     * guest: when its sign-in fails, the session fails with `failure_reason` `join_failed`. See
     * [Signed-in bots](/docs/meeting/join-meeting/signed-in-bots).
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun signIn(): Optional<SignIn> = body.signIn()

    /**
     * Text the bot speaks after joining. Available for sessions without a digital avatar. With an
     * AI Assistant, the greeting waits until the assistant is connected. Rejected with 400
     * invalid_request when assistant.avatar is true.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun speakOnEnter(): Optional<String> = body.speakOnEnter()

    /**
     * If true, generate a summary artifact when the session ends.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun summarizeOnEnd(): Optional<Boolean> = body.summarizeOnEnd()

    /**
     * Session-default voice identifier used for `speak_on_enter` and ordinary speak actions. A
     * voice supplied on an individual speak action overrides this default for that utterance. With
     * an assistant attached, its conversational voice remains configured on the assistant.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun voice(): Optional<String> = body.voice()

    /**
     * HTTPS endpoint to receive session lifecycle callbacks. Static validation requires HTTPS,
     * rejects embedded credentials and blocked hosts, and enforces egress policy. Validation makes
     * no network request to the endpoint.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun webhookUrl(): Optional<String> = body.webhookUrl()

    /**
     * Returns the raw JSON value of [meetingUrl].
     *
     * Unlike [meetingUrl], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _meetingUrl(): JsonField<String> = body._meetingUrl()

    /**
     * Returns the raw JSON value of [assistant].
     *
     * Unlike [assistant], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _assistant(): JsonField<Assistant> = body._assistant()

    /**
     * Returns the raw JSON value of [bargeIn].
     *
     * Unlike [bargeIn], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _bargeIn(): JsonField<Boolean> = body._bargeIn()

    /**
     * Returns the raw JSON value of [botName].
     *
     * Unlike [botName], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _botName(): JsonField<String> = body._botName()

    /**
     * Returns the raw JSON value of [cameraImage].
     *
     * Unlike [cameraImage], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _cameraImage(): JsonField<CameraImage> = body._cameraImage()

    /**
     * Returns the raw JSON value of [chatOnEnter].
     *
     * Unlike [chatOnEnter], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _chatOnEnter(): JsonField<String> = body._chatOnEnter()

    /**
     * Returns the raw JSON value of [idempotencyKey].
     *
     * Unlike [idempotencyKey], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _idempotencyKey(): JsonField<String> = body._idempotencyKey()

    /**
     * Returns the raw JSON value of [joinAt].
     *
     * Unlike [joinAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _joinAt(): JsonField<OffsetDateTime> = body._joinAt()

    /**
     * Returns the raw JSON value of [leavePolicy].
     *
     * Unlike [leavePolicy], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _leavePolicy(): JsonField<MeetingSessionLeavePolicy> = body._leavePolicy()

    /**
     * Returns the raw JSON value of [metadata].
     *
     * Unlike [metadata], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _metadata(): JsonField<Metadata> = body._metadata()

    /**
     * Returns the raw JSON value of [recording].
     *
     * Unlike [recording], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _recording(): JsonField<Boolean> = body._recording()

    /**
     * Returns the raw JSON value of [recordingExport].
     *
     * Unlike [recordingExport], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _recordingExport(): JsonField<MeetingSessionRecordingDestination> = body._recordingExport()

    /**
     * Returns the raw JSON value of [recordingRetention].
     *
     * Unlike [recordingRetention], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _recordingRetention(): JsonField<RecordingRetention> = body._recordingRetention()

    /**
     * Returns the raw JSON value of [recordingScreenshareParticipants].
     *
     * Unlike [recordingScreenshareParticipants], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    fun _recordingScreenshareParticipants(): JsonField<RecordingScreenshareParticipants> =
        body._recordingScreenshareParticipants()

    /**
     * Returns the raw JSON value of [recordingView].
     *
     * Unlike [recordingView], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _recordingView(): JsonField<RecordingView> = body._recordingView()

    /**
     * Returns the raw JSON value of [signIn].
     *
     * Unlike [signIn], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _signIn(): JsonField<SignIn> = body._signIn()

    /**
     * Returns the raw JSON value of [speakOnEnter].
     *
     * Unlike [speakOnEnter], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _speakOnEnter(): JsonField<String> = body._speakOnEnter()

    /**
     * Returns the raw JSON value of [summarizeOnEnd].
     *
     * Unlike [summarizeOnEnd], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _summarizeOnEnd(): JsonField<Boolean> = body._summarizeOnEnd()

    /**
     * Returns the raw JSON value of [voice].
     *
     * Unlike [voice], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _voice(): JsonField<String> = body._voice()

    /**
     * Returns the raw JSON value of [webhookUrl].
     *
     * Unlike [webhookUrl], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _webhookUrl(): JsonField<String> = body._webhookUrl()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): com.telnyx.sdk.core.http.Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [MeetingSessionCreateParams].
         *
         * The following fields are required:
         * ```java
         * .meetingUrl()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [MeetingSessionCreateParams]. */
    class Builder internal constructor() {

        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: com.telnyx.sdk.core.http.Headers.Builder =
            com.telnyx.sdk.core.http.Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(meetingSessionCreateParams: MeetingSessionCreateParams) = apply {
            body = meetingSessionCreateParams.body.toBuilder()
            additionalHeaders = meetingSessionCreateParams.additionalHeaders.toBuilder()
            additionalQueryParams = meetingSessionCreateParams.additionalQueryParams.toBuilder()
        }

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [meetingUrl]
         * - [assistant]
         * - [bargeIn]
         * - [botName]
         * - [cameraImage]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /** The meeting URL the bot should join. */
        fun meetingUrl(meetingUrl: String) = apply { body.meetingUrl(meetingUrl) }

        /**
         * Sets [Builder.meetingUrl] to an arbitrary JSON value.
         *
         * You should usually call [Builder.meetingUrl] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun meetingUrl(meetingUrl: JsonField<String>) = apply { body.meetingUrl(meetingUrl) }

        /**
         * Attach a Telnyx AI Assistant owned by the authenticated account. Supply its ID and
         * optional conversation settings. Unknown fields are rejected.
         */
        fun assistant(assistant: Assistant) = apply { body.assistant(assistant) }

        /**
         * Sets [Builder.assistant] to an arbitrary JSON value.
         *
         * You should usually call [Builder.assistant] with a well-typed [Assistant] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun assistant(assistant: JsonField<Assistant>) = apply { body.assistant(assistant) }

        /**
         * When enabled, a human participant `speech_on` event interrupts and stops the current bot
         * audio; it does not bypass admission or initiate speech. Assistant sessions reject
         * `barge_in: true`.
         */
        fun bargeIn(bargeIn: Boolean) = apply { body.bargeIn(bargeIn) }

        /**
         * Sets [Builder.bargeIn] to an arbitrary JSON value.
         *
         * You should usually call [Builder.bargeIn] with a well-typed [Boolean] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun bargeIn(bargeIn: JsonField<Boolean>) = apply { body.bargeIn(bargeIn) }

        /**
         * Display name for the bot in the meeting. Defaults to "Meeting Bot". Must contain at least
         * one non-whitespace character.
         */
        fun botName(botName: String) = apply { body.botName(botName) }

        /**
         * Sets [Builder.botName] to an arbitrary JSON value.
         *
         * You should usually call [Builder.botName] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun botName(botName: JsonField<String>) = apply { body.botName(botName) }

        /**
         * Not supported for Google Meet and Teams joins (422 unsupported_capability). Write-only
         * static camera-tile image for this session, not an account or participant profile photo.
         * Supply exactly one JPEG source. When effective, the image is used as the bot's static
         * camera/video output; presentation varies by meeting platform and recording configuration
         * and is not guaranteed in recordings. An attached assistant or avatar takes precedence, so
         * this input is ignored and a URL source is not fetched.
         */
        fun cameraImage(cameraImage: CameraImage) = apply { body.cameraImage(cameraImage) }

        /**
         * Sets [Builder.cameraImage] to an arbitrary JSON value.
         *
         * You should usually call [Builder.cameraImage] with a well-typed [CameraImage] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun cameraImage(cameraImage: JsonField<CameraImage>) = apply {
            body.cameraImage(cameraImage)
        }

        /**
         * Alias for calling [cameraImage] with
         * `CameraImage.ofMeetingSessionCameraImageBase64Source(meetingSessionCameraImageBase64Source)`.
         */
        fun cameraImage(
            meetingSessionCameraImageBase64Source: CameraImage.MeetingSessionCameraImageBase64Source
        ) = apply { body.cameraImage(meetingSessionCameraImageBase64Source) }

        /**
         * Alias for calling [cameraImage] with
         * `CameraImage.ofMeetingSessionCameraImageUrlSource(meetingSessionCameraImageUrlSource)`.
         */
        fun cameraImage(
            meetingSessionCameraImageUrlSource: CameraImage.MeetingSessionCameraImageUrlSource
        ) = apply { body.cameraImage(meetingSessionCameraImageUrlSource) }

        /**
         * A message the bot posts to the meeting's chat as soon as it becomes active — typically a
         * recording disclosure. Delivered at most once. Independent of `speak_on_enter`: both may
         * be set, and the chat message posts first because it does not wait for text-to-speech or
         * avatar startup. Rejected with 422 `unsupported_capability` on platforms without meeting
         * chat. For Google Meet and Teams, text must be nonblank, at most 4096 UTF-8 bytes, with no
         * control characters except tabs and line breaks. Counts toward the 1000-chat-request
         * session limit.
         */
        fun chatOnEnter(chatOnEnter: String) = apply { body.chatOnEnter(chatOnEnter) }

        /**
         * Sets [Builder.chatOnEnter] to an arbitrary JSON value.
         *
         * You should usually call [Builder.chatOnEnter] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun chatOnEnter(chatOnEnter: JsonField<String>) = apply { body.chatOnEnter(chatOnEnter) }

        /**
         * Use a unique key per intended join and reuse the same key and request on retries. Reusing
         * a key with a different join configuration or meeting URL can return 409 invalid_state.
         * Always retry with the original request.
         */
        fun idempotencyKey(idempotencyKey: String) = apply { body.idempotencyKey(idempotencyKey) }

        /**
         * Sets [Builder.idempotencyKey] to an arbitrary JSON value.
         *
         * You should usually call [Builder.idempotencyKey] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun idempotencyKey(idempotencyKey: JsonField<String>) = apply {
            body.idempotencyKey(idempotencyKey)
        }

        /**
         * Future ISO-8601 join timestamp including timezone. Google Meet and Teams accept dates at
         * most three years ahead. Omit for an immediate join. Assistant sessions created through
         * this endpoint must join immediately.
         */
        fun joinAt(joinAt: OffsetDateTime) = apply { body.joinAt(joinAt) }

        /**
         * Sets [Builder.joinAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.joinAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun joinAt(joinAt: JsonField<OffsetDateTime>) = apply { body.joinAt(joinAt) }

        /**
         * Automatic departure settings for Google Meet and Teams. Omitted fields use the default
         * behavior. Set at creation; cannot be changed later. Zoom ignores this policy.
         */
        fun leavePolicy(leavePolicy: MeetingSessionLeavePolicy) = apply {
            body.leavePolicy(leavePolicy)
        }

        /**
         * Sets [Builder.leavePolicy] to an arbitrary JSON value.
         *
         * You should usually call [Builder.leavePolicy] with a well-typed
         * [MeetingSessionLeavePolicy] value instead. This method is primarily for setting the field
         * to an undocumented or not yet supported value.
         */
        fun leavePolicy(leavePolicy: JsonField<MeetingSessionLeavePolicy>) = apply {
            body.leavePolicy(leavePolicy)
        }

        /**
         * Arbitrary key-value metadata attached to the session. The serialized JSON representation
         * must not exceed 16384 characters at runtime.
         */
        fun metadata(metadata: Metadata) = apply { body.metadata(metadata) }

        /**
         * Sets [Builder.metadata] to an arbitrary JSON value.
         *
         * You should usually call [Builder.metadata] with a well-typed [Metadata] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun metadata(metadata: JsonField<Metadata>) = apply { body.metadata(metadata) }

        /**
         * Google Meet and Teams: defaults to true when recording_export is supplied and false
         * otherwise. True requires recording_export.bucket; false cannot be combined with
         * recording_export. Zoom: defaults to true, and the recording is held by the Meeting
         * service; false disables the saved recording, and recording_export is ignored. Fixed at
         * creation, with no pause/resume action.
         */
        fun recording(recording: Boolean) = apply { body.recording(recording) }

        /**
         * Sets [Builder.recording] to an arbitrary JSON value.
         *
         * You should usually call [Builder.recording] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun recording(recording: JsonField<Boolean>) = apply { body.recording(recording) }

        /**
         * Customer-owned Telnyx Storage destination for recording exports. Uses the authenticated
         * organization and user; do not supply credentials, region, organization ID or object key.
         */
        fun recordingExport(recordingExport: MeetingSessionRecordingDestination) = apply {
            body.recordingExport(recordingExport)
        }

        /**
         * Sets [Builder.recordingExport] to an arbitrary JSON value.
         *
         * You should usually call [Builder.recordingExport] with a well-typed
         * [MeetingSessionRecordingDestination] value instead. This method is primarily for setting
         * the field to an undocumented or not yet supported value.
         */
        fun recordingExport(recordingExport: JsonField<MeetingSessionRecordingDestination>) =
            apply {
                body.recordingExport(recordingExport)
            }

        /**
         * Deletes the recording automatically. Supply exactly one of hours, days, or delete_at.
         * Requires recording to be enabled: on Google Meet and Teams that means
         * recording_export.bucket, and recording: false with a retention policy is rejected
         * with 400. On Zoom the recording held by the Meeting service is deleted; that recording is
         * removed after 167 hours at the latest, so a longer policy does not keep it longer. Fixed
         * at creation. Only the recording is deleted; the session, transcript, events, and
         * artifacts are kept. Returns 503 not_configured when automatic deletion is unavailable.
         */
        fun recordingRetention(recordingRetention: RecordingRetention) = apply {
            body.recordingRetention(recordingRetention)
        }

        /**
         * Sets [Builder.recordingRetention] to an arbitrary JSON value.
         *
         * You should usually call [Builder.recordingRetention] with a well-typed
         * [RecordingRetention] value instead. This method is primarily for setting the field to an
         * undocumented or not yet supported value.
         */
        fun recordingRetention(recordingRetention: JsonField<RecordingRetention>) = apply {
            body.recordingRetention(recordingRetention)
        }

        /** Alias for calling [recordingRetention] with `RecordingRetention.ofHours(hours)`. */
        fun recordingRetention(hours: RecordingRetention.Hours) = apply {
            body.recordingRetention(hours)
        }

        /** Alias for calling [recordingRetention] with `RecordingRetention.ofDays(days)`. */
        fun recordingRetention(days: RecordingRetention.Days) = apply {
            body.recordingRetention(days)
        }

        /**
         * Alias for calling [recordingRetention] with `RecordingRetention.ofDeleteAt(deleteAt)`.
         */
        fun recordingRetention(deleteAt: RecordingRetention.DeleteAt) = apply {
            body.recordingRetention(deleteAt)
        }

        /**
         * Where participant video goes in the recording while a screen is shared, on Google Meet,
         * Teams, and Zoom. overlap (default) keeps the default layout, in which participant video
         * can cover part of the shared screen. beside places participant video in a column next to
         * the shared screen. hide records the shared screen alone. When nobody is sharing, the
         * frame follows recording_view. Accepted at creation only; does not enable recording by
         * itself.
         */
        fun recordingScreenshareParticipants(
            recordingScreenshareParticipants: RecordingScreenshareParticipants
        ) = apply { body.recordingScreenshareParticipants(recordingScreenshareParticipants) }

        /**
         * Sets [Builder.recordingScreenshareParticipants] to an arbitrary JSON value.
         *
         * You should usually call [Builder.recordingScreenshareParticipants] with a well-typed
         * [RecordingScreenshareParticipants] value instead. This method is primarily for setting
         * the field to an undocumented or not yet supported value.
         */
        fun recordingScreenshareParticipants(
            recordingScreenshareParticipants: JsonField<RecordingScreenshareParticipants>
        ) = apply { body.recordingScreenshareParticipants(recordingScreenshareParticipants) }

        /**
         * Recording layout while nobody is sharing a screen. Defaults to speaker_view.
         * gallery_view_v2 is a Zoom grid that also draws a named tile for participants whose camera
         * is off; Google Meet and Teams treat it as gallery_view and return it as gallery_view.
         * audio_only records a Zoom meeting without video; Google Meet and Teams reject it with 422
         * unsupported_capability. speaker_view_no_sidebar applies to Google Meet and Teams and is
         * ignored for Zoom. Accepted at creation only; does not enable recording by itself.
         */
        fun recordingView(recordingView: RecordingView) = apply {
            body.recordingView(recordingView)
        }

        /**
         * Sets [Builder.recordingView] to an arbitrary JSON value.
         *
         * You should usually call [Builder.recordingView] with a well-typed [RecordingView] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun recordingView(recordingView: JsonField<RecordingView>) = apply {
            body.recordingView(recordingView)
        }

        /**
         * Join as one of the accounts in a login group owned by the authenticated account, instead
         * of as an anonymous guest. Google Meet and Teams only. The bot uses the account's own
         * display name and picture; `bot_name` is not shown. A signed-in bot never falls back to
         * joining as a guest: when its sign-in fails, the session fails with `failure_reason`
         * `join_failed`. See [Signed-in bots](/docs/meeting/join-meeting/signed-in-bots).
         */
        fun signIn(signIn: SignIn) = apply { body.signIn(signIn) }

        /**
         * Sets [Builder.signIn] to an arbitrary JSON value.
         *
         * You should usually call [Builder.signIn] with a well-typed [SignIn] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun signIn(signIn: JsonField<SignIn>) = apply { body.signIn(signIn) }

        /**
         * Text the bot speaks after joining. Available for sessions without a digital avatar. With
         * an AI Assistant, the greeting waits until the assistant is connected. Rejected with 400
         * invalid_request when assistant.avatar is true.
         */
        fun speakOnEnter(speakOnEnter: String) = apply { body.speakOnEnter(speakOnEnter) }

        /**
         * Sets [Builder.speakOnEnter] to an arbitrary JSON value.
         *
         * You should usually call [Builder.speakOnEnter] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun speakOnEnter(speakOnEnter: JsonField<String>) = apply {
            body.speakOnEnter(speakOnEnter)
        }

        /** If true, generate a summary artifact when the session ends. */
        fun summarizeOnEnd(summarizeOnEnd: Boolean) = apply { body.summarizeOnEnd(summarizeOnEnd) }

        /**
         * Sets [Builder.summarizeOnEnd] to an arbitrary JSON value.
         *
         * You should usually call [Builder.summarizeOnEnd] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun summarizeOnEnd(summarizeOnEnd: JsonField<Boolean>) = apply {
            body.summarizeOnEnd(summarizeOnEnd)
        }

        /**
         * Session-default voice identifier used for `speak_on_enter` and ordinary speak actions. A
         * voice supplied on an individual speak action overrides this default for that utterance.
         * With an assistant attached, its conversational voice remains configured on the assistant.
         */
        fun voice(voice: String) = apply { body.voice(voice) }

        /**
         * Sets [Builder.voice] to an arbitrary JSON value.
         *
         * You should usually call [Builder.voice] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun voice(voice: JsonField<String>) = apply { body.voice(voice) }

        /**
         * HTTPS endpoint to receive session lifecycle callbacks. Static validation requires HTTPS,
         * rejects embedded credentials and blocked hosts, and enforces egress policy. Validation
         * makes no network request to the endpoint.
         */
        fun webhookUrl(webhookUrl: String) = apply { body.webhookUrl(webhookUrl) }

        /**
         * Sets [Builder.webhookUrl] to an arbitrary JSON value.
         *
         * You should usually call [Builder.webhookUrl] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun webhookUrl(webhookUrl: JsonField<String>) = apply { body.webhookUrl(webhookUrl) }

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
         * Returns an immutable instance of [MeetingSessionCreateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .meetingUrl()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): MeetingSessionCreateParams =
            MeetingSessionCreateParams(
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    override fun _headers(): com.telnyx.sdk.core.http.Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    /**
     * Request body for creating a new meeting session.
     *
     * Cross-field rules:
     * - `assistant` cannot be combined with `join_at`; it is available only for sessions that join
     *   immediately.
     * - `assistant` cannot be combined with `barge_in: true`.
     * - `assistant.avatar: true` cannot be combined with `speak_on_enter`; the assistant greets
     *   through its avatar.
     * - The `assistant` options, including `avatar`, take effect at session creation and cannot be
     *   modified later.
     * - An avatar takes precedence over `camera_image`; ordinary assistant sessions can use a
     *   static camera image.
     *
     * Google Meet and Teams recording requires a recording_export destination. Zoom meetings are
     * recorded by default without one; the recording is held by the Meeting service and read
     * through the recordings endpoint. Use join_at to schedule a meeting, or omit it to join now.
     * Zoom ignores leave_policy. Digital avatars require avatar support.
     */
    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val meetingUrl: JsonField<String>,
        private val assistant: JsonField<Assistant>,
        private val bargeIn: JsonField<Boolean>,
        private val botName: JsonField<String>,
        private val cameraImage: JsonField<CameraImage>,
        private val chatOnEnter: JsonField<String>,
        private val idempotencyKey: JsonField<String>,
        private val joinAt: JsonField<OffsetDateTime>,
        private val leavePolicy: JsonField<MeetingSessionLeavePolicy>,
        private val metadata: JsonField<Metadata>,
        private val recording: JsonField<Boolean>,
        private val recordingExport: JsonField<MeetingSessionRecordingDestination>,
        private val recordingRetention: JsonField<RecordingRetention>,
        private val recordingScreenshareParticipants: JsonField<RecordingScreenshareParticipants>,
        private val recordingView: JsonField<RecordingView>,
        private val signIn: JsonField<SignIn>,
        private val speakOnEnter: JsonField<String>,
        private val summarizeOnEnd: JsonField<Boolean>,
        private val voice: JsonField<String>,
        private val webhookUrl: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("meeting_url")
            @ExcludeMissing
            meetingUrl: JsonField<String> = JsonMissing.of(),
            @JsonProperty("assistant")
            @ExcludeMissing
            assistant: JsonField<Assistant> = JsonMissing.of(),
            @JsonProperty("barge_in")
            @ExcludeMissing
            bargeIn: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("bot_name") @ExcludeMissing botName: JsonField<String> = JsonMissing.of(),
            @JsonProperty("camera_image")
            @ExcludeMissing
            cameraImage: JsonField<CameraImage> = JsonMissing.of(),
            @JsonProperty("chat_on_enter")
            @ExcludeMissing
            chatOnEnter: JsonField<String> = JsonMissing.of(),
            @JsonProperty("idempotency_key")
            @ExcludeMissing
            idempotencyKey: JsonField<String> = JsonMissing.of(),
            @JsonProperty("join_at")
            @ExcludeMissing
            joinAt: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("leave_policy")
            @ExcludeMissing
            leavePolicy: JsonField<MeetingSessionLeavePolicy> = JsonMissing.of(),
            @JsonProperty("metadata")
            @ExcludeMissing
            metadata: JsonField<Metadata> = JsonMissing.of(),
            @JsonProperty("recording")
            @ExcludeMissing
            recording: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("recording_export")
            @ExcludeMissing
            recordingExport: JsonField<MeetingSessionRecordingDestination> = JsonMissing.of(),
            @JsonProperty("recording_retention")
            @ExcludeMissing
            recordingRetention: JsonField<RecordingRetention> = JsonMissing.of(),
            @JsonProperty("recording_screenshare_participants")
            @ExcludeMissing
            recordingScreenshareParticipants: JsonField<RecordingScreenshareParticipants> =
                JsonMissing.of(),
            @JsonProperty("recording_view")
            @ExcludeMissing
            recordingView: JsonField<RecordingView> = JsonMissing.of(),
            @JsonProperty("sign_in") @ExcludeMissing signIn: JsonField<SignIn> = JsonMissing.of(),
            @JsonProperty("speak_on_enter")
            @ExcludeMissing
            speakOnEnter: JsonField<String> = JsonMissing.of(),
            @JsonProperty("summarize_on_end")
            @ExcludeMissing
            summarizeOnEnd: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("voice") @ExcludeMissing voice: JsonField<String> = JsonMissing.of(),
            @JsonProperty("webhook_url")
            @ExcludeMissing
            webhookUrl: JsonField<String> = JsonMissing.of(),
        ) : this(
            meetingUrl,
            assistant,
            bargeIn,
            botName,
            cameraImage,
            chatOnEnter,
            idempotencyKey,
            joinAt,
            leavePolicy,
            metadata,
            recording,
            recordingExport,
            recordingRetention,
            recordingScreenshareParticipants,
            recordingView,
            signIn,
            speakOnEnter,
            summarizeOnEnd,
            voice,
            webhookUrl,
            mutableMapOf(),
        )

        /**
         * The meeting URL the bot should join.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun meetingUrl(): String = meetingUrl.getRequired("meeting_url")

        /**
         * Attach a Telnyx AI Assistant owned by the authenticated account. Supply its ID and
         * optional conversation settings. Unknown fields are rejected.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun assistant(): Optional<Assistant> = assistant.getOptional("assistant")

        /**
         * When enabled, a human participant `speech_on` event interrupts and stops the current bot
         * audio; it does not bypass admission or initiate speech. Assistant sessions reject
         * `barge_in: true`.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun bargeIn(): Optional<Boolean> = bargeIn.getOptional("barge_in")

        /**
         * Display name for the bot in the meeting. Defaults to "Meeting Bot". Must contain at least
         * one non-whitespace character.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun botName(): Optional<String> = botName.getOptional("bot_name")

        /**
         * Not supported for Google Meet and Teams joins (422 unsupported_capability). Write-only
         * static camera-tile image for this session, not an account or participant profile photo.
         * Supply exactly one JPEG source. When effective, the image is used as the bot's static
         * camera/video output; presentation varies by meeting platform and recording configuration
         * and is not guaranteed in recordings. An attached assistant or avatar takes precedence, so
         * this input is ignored and a URL source is not fetched.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun cameraImage(): Optional<CameraImage> = cameraImage.getOptional("camera_image")

        /**
         * A message the bot posts to the meeting's chat as soon as it becomes active — typically a
         * recording disclosure. Delivered at most once. Independent of `speak_on_enter`: both may
         * be set, and the chat message posts first because it does not wait for text-to-speech or
         * avatar startup. Rejected with 422 `unsupported_capability` on platforms without meeting
         * chat. For Google Meet and Teams, text must be nonblank, at most 4096 UTF-8 bytes, with no
         * control characters except tabs and line breaks. Counts toward the 1000-chat-request
         * session limit.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun chatOnEnter(): Optional<String> = chatOnEnter.getOptional("chat_on_enter")

        /**
         * Use a unique key per intended join and reuse the same key and request on retries. Reusing
         * a key with a different join configuration or meeting URL can return 409 invalid_state.
         * Always retry with the original request.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun idempotencyKey(): Optional<String> = idempotencyKey.getOptional("idempotency_key")

        /**
         * Future ISO-8601 join timestamp including timezone. Google Meet and Teams accept dates at
         * most three years ahead. Omit for an immediate join. Assistant sessions created through
         * this endpoint must join immediately.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun joinAt(): Optional<OffsetDateTime> = joinAt.getOptional("join_at")

        /**
         * Automatic departure settings for Google Meet and Teams. Omitted fields use the default
         * behavior. Set at creation; cannot be changed later. Zoom ignores this policy.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun leavePolicy(): Optional<MeetingSessionLeavePolicy> =
            leavePolicy.getOptional("leave_policy")

        /**
         * Arbitrary key-value metadata attached to the session. The serialized JSON representation
         * must not exceed 16384 characters at runtime.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun metadata(): Optional<Metadata> = metadata.getOptional("metadata")

        /**
         * Google Meet and Teams: defaults to true when recording_export is supplied and false
         * otherwise. True requires recording_export.bucket; false cannot be combined with
         * recording_export. Zoom: defaults to true, and the recording is held by the Meeting
         * service; false disables the saved recording, and recording_export is ignored. Fixed at
         * creation, with no pause/resume action.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun recording(): Optional<Boolean> = recording.getOptional("recording")

        /**
         * Customer-owned Telnyx Storage destination for recording exports. Uses the authenticated
         * organization and user; do not supply credentials, region, organization ID or object key.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun recordingExport(): Optional<MeetingSessionRecordingDestination> =
            recordingExport.getOptional("recording_export")

        /**
         * Deletes the recording automatically. Supply exactly one of hours, days, or delete_at.
         * Requires recording to be enabled: on Google Meet and Teams that means
         * recording_export.bucket, and recording: false with a retention policy is rejected
         * with 400. On Zoom the recording held by the Meeting service is deleted; that recording is
         * removed after 167 hours at the latest, so a longer policy does not keep it longer. Fixed
         * at creation. Only the recording is deleted; the session, transcript, events, and
         * artifacts are kept. Returns 503 not_configured when automatic deletion is unavailable.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun recordingRetention(): Optional<RecordingRetention> =
            recordingRetention.getOptional("recording_retention")

        /**
         * Where participant video goes in the recording while a screen is shared, on Google Meet,
         * Teams, and Zoom. overlap (default) keeps the default layout, in which participant video
         * can cover part of the shared screen. beside places participant video in a column next to
         * the shared screen. hide records the shared screen alone. When nobody is sharing, the
         * frame follows recording_view. Accepted at creation only; does not enable recording by
         * itself.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun recordingScreenshareParticipants(): Optional<RecordingScreenshareParticipants> =
            recordingScreenshareParticipants.getOptional("recording_screenshare_participants")

        /**
         * Recording layout while nobody is sharing a screen. Defaults to speaker_view.
         * gallery_view_v2 is a Zoom grid that also draws a named tile for participants whose camera
         * is off; Google Meet and Teams treat it as gallery_view and return it as gallery_view.
         * audio_only records a Zoom meeting without video; Google Meet and Teams reject it with 422
         * unsupported_capability. speaker_view_no_sidebar applies to Google Meet and Teams and is
         * ignored for Zoom. Accepted at creation only; does not enable recording by itself.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun recordingView(): Optional<RecordingView> = recordingView.getOptional("recording_view")

        /**
         * Join as one of the accounts in a login group owned by the authenticated account, instead
         * of as an anonymous guest. Google Meet and Teams only. The bot uses the account's own
         * display name and picture; `bot_name` is not shown. A signed-in bot never falls back to
         * joining as a guest: when its sign-in fails, the session fails with `failure_reason`
         * `join_failed`. See [Signed-in bots](/docs/meeting/join-meeting/signed-in-bots).
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun signIn(): Optional<SignIn> = signIn.getOptional("sign_in")

        /**
         * Text the bot speaks after joining. Available for sessions without a digital avatar. With
         * an AI Assistant, the greeting waits until the assistant is connected. Rejected with 400
         * invalid_request when assistant.avatar is true.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun speakOnEnter(): Optional<String> = speakOnEnter.getOptional("speak_on_enter")

        /**
         * If true, generate a summary artifact when the session ends.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun summarizeOnEnd(): Optional<Boolean> = summarizeOnEnd.getOptional("summarize_on_end")

        /**
         * Session-default voice identifier used for `speak_on_enter` and ordinary speak actions. A
         * voice supplied on an individual speak action overrides this default for that utterance.
         * With an assistant attached, its conversational voice remains configured on the assistant.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun voice(): Optional<String> = voice.getOptional("voice")

        /**
         * HTTPS endpoint to receive session lifecycle callbacks. Static validation requires HTTPS,
         * rejects embedded credentials and blocked hosts, and enforces egress policy. Validation
         * makes no network request to the endpoint.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun webhookUrl(): Optional<String> = webhookUrl.getOptional("webhook_url")

        /**
         * Returns the raw JSON value of [meetingUrl].
         *
         * Unlike [meetingUrl], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("meeting_url")
        @ExcludeMissing
        fun _meetingUrl(): JsonField<String> = meetingUrl

        /**
         * Returns the raw JSON value of [assistant].
         *
         * Unlike [assistant], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("assistant")
        @ExcludeMissing
        fun _assistant(): JsonField<Assistant> = assistant

        /**
         * Returns the raw JSON value of [bargeIn].
         *
         * Unlike [bargeIn], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("barge_in") @ExcludeMissing fun _bargeIn(): JsonField<Boolean> = bargeIn

        /**
         * Returns the raw JSON value of [botName].
         *
         * Unlike [botName], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("bot_name") @ExcludeMissing fun _botName(): JsonField<String> = botName

        /**
         * Returns the raw JSON value of [cameraImage].
         *
         * Unlike [cameraImage], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("camera_image")
        @ExcludeMissing
        fun _cameraImage(): JsonField<CameraImage> = cameraImage

        /**
         * Returns the raw JSON value of [chatOnEnter].
         *
         * Unlike [chatOnEnter], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("chat_on_enter")
        @ExcludeMissing
        fun _chatOnEnter(): JsonField<String> = chatOnEnter

        /**
         * Returns the raw JSON value of [idempotencyKey].
         *
         * Unlike [idempotencyKey], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("idempotency_key")
        @ExcludeMissing
        fun _idempotencyKey(): JsonField<String> = idempotencyKey

        /**
         * Returns the raw JSON value of [joinAt].
         *
         * Unlike [joinAt], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("join_at") @ExcludeMissing fun _joinAt(): JsonField<OffsetDateTime> = joinAt

        /**
         * Returns the raw JSON value of [leavePolicy].
         *
         * Unlike [leavePolicy], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("leave_policy")
        @ExcludeMissing
        fun _leavePolicy(): JsonField<MeetingSessionLeavePolicy> = leavePolicy

        /**
         * Returns the raw JSON value of [metadata].
         *
         * Unlike [metadata], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("metadata") @ExcludeMissing fun _metadata(): JsonField<Metadata> = metadata

        /**
         * Returns the raw JSON value of [recording].
         *
         * Unlike [recording], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("recording") @ExcludeMissing fun _recording(): JsonField<Boolean> = recording

        /**
         * Returns the raw JSON value of [recordingExport].
         *
         * Unlike [recordingExport], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("recording_export")
        @ExcludeMissing
        fun _recordingExport(): JsonField<MeetingSessionRecordingDestination> = recordingExport

        /**
         * Returns the raw JSON value of [recordingRetention].
         *
         * Unlike [recordingRetention], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("recording_retention")
        @ExcludeMissing
        fun _recordingRetention(): JsonField<RecordingRetention> = recordingRetention

        /**
         * Returns the raw JSON value of [recordingScreenshareParticipants].
         *
         * Unlike [recordingScreenshareParticipants], this method doesn't throw if the JSON field
         * has an unexpected type.
         */
        @JsonProperty("recording_screenshare_participants")
        @ExcludeMissing
        fun _recordingScreenshareParticipants(): JsonField<RecordingScreenshareParticipants> =
            recordingScreenshareParticipants

        /**
         * Returns the raw JSON value of [recordingView].
         *
         * Unlike [recordingView], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("recording_view")
        @ExcludeMissing
        fun _recordingView(): JsonField<RecordingView> = recordingView

        /**
         * Returns the raw JSON value of [signIn].
         *
         * Unlike [signIn], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("sign_in") @ExcludeMissing fun _signIn(): JsonField<SignIn> = signIn

        /**
         * Returns the raw JSON value of [speakOnEnter].
         *
         * Unlike [speakOnEnter], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("speak_on_enter")
        @ExcludeMissing
        fun _speakOnEnter(): JsonField<String> = speakOnEnter

        /**
         * Returns the raw JSON value of [summarizeOnEnd].
         *
         * Unlike [summarizeOnEnd], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("summarize_on_end")
        @ExcludeMissing
        fun _summarizeOnEnd(): JsonField<Boolean> = summarizeOnEnd

        /**
         * Returns the raw JSON value of [voice].
         *
         * Unlike [voice], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("voice") @ExcludeMissing fun _voice(): JsonField<String> = voice

        /**
         * Returns the raw JSON value of [webhookUrl].
         *
         * Unlike [webhookUrl], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("webhook_url")
        @ExcludeMissing
        fun _webhookUrl(): JsonField<String> = webhookUrl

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
             * Returns a mutable builder for constructing an instance of [Body].
             *
             * The following fields are required:
             * ```java
             * .meetingUrl()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var meetingUrl: JsonField<String>? = null
            private var assistant: JsonField<Assistant> = JsonMissing.of()
            private var bargeIn: JsonField<Boolean> = JsonMissing.of()
            private var botName: JsonField<String> = JsonMissing.of()
            private var cameraImage: JsonField<CameraImage> = JsonMissing.of()
            private var chatOnEnter: JsonField<String> = JsonMissing.of()
            private var idempotencyKey: JsonField<String> = JsonMissing.of()
            private var joinAt: JsonField<OffsetDateTime> = JsonMissing.of()
            private var leavePolicy: JsonField<MeetingSessionLeavePolicy> = JsonMissing.of()
            private var metadata: JsonField<Metadata> = JsonMissing.of()
            private var recording: JsonField<Boolean> = JsonMissing.of()
            private var recordingExport: JsonField<MeetingSessionRecordingDestination> =
                JsonMissing.of()
            private var recordingRetention: JsonField<RecordingRetention> = JsonMissing.of()
            private var recordingScreenshareParticipants:
                JsonField<RecordingScreenshareParticipants> =
                JsonMissing.of()
            private var recordingView: JsonField<RecordingView> = JsonMissing.of()
            private var signIn: JsonField<SignIn> = JsonMissing.of()
            private var speakOnEnter: JsonField<String> = JsonMissing.of()
            private var summarizeOnEnd: JsonField<Boolean> = JsonMissing.of()
            private var voice: JsonField<String> = JsonMissing.of()
            private var webhookUrl: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                meetingUrl = body.meetingUrl
                assistant = body.assistant
                bargeIn = body.bargeIn
                botName = body.botName
                cameraImage = body.cameraImage
                chatOnEnter = body.chatOnEnter
                idempotencyKey = body.idempotencyKey
                joinAt = body.joinAt
                leavePolicy = body.leavePolicy
                metadata = body.metadata
                recording = body.recording
                recordingExport = body.recordingExport
                recordingRetention = body.recordingRetention
                recordingScreenshareParticipants = body.recordingScreenshareParticipants
                recordingView = body.recordingView
                signIn = body.signIn
                speakOnEnter = body.speakOnEnter
                summarizeOnEnd = body.summarizeOnEnd
                voice = body.voice
                webhookUrl = body.webhookUrl
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /** The meeting URL the bot should join. */
            fun meetingUrl(meetingUrl: String) = meetingUrl(JsonField.of(meetingUrl))

            /**
             * Sets [Builder.meetingUrl] to an arbitrary JSON value.
             *
             * You should usually call [Builder.meetingUrl] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun meetingUrl(meetingUrl: JsonField<String>) = apply { this.meetingUrl = meetingUrl }

            /**
             * Attach a Telnyx AI Assistant owned by the authenticated account. Supply its ID and
             * optional conversation settings. Unknown fields are rejected.
             */
            fun assistant(assistant: Assistant) = assistant(JsonField.of(assistant))

            /**
             * Sets [Builder.assistant] to an arbitrary JSON value.
             *
             * You should usually call [Builder.assistant] with a well-typed [Assistant] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun assistant(assistant: JsonField<Assistant>) = apply { this.assistant = assistant }

            /**
             * When enabled, a human participant `speech_on` event interrupts and stops the current
             * bot audio; it does not bypass admission or initiate speech. Assistant sessions reject
             * `barge_in: true`.
             */
            fun bargeIn(bargeIn: Boolean) = bargeIn(JsonField.of(bargeIn))

            /**
             * Sets [Builder.bargeIn] to an arbitrary JSON value.
             *
             * You should usually call [Builder.bargeIn] with a well-typed [Boolean] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun bargeIn(bargeIn: JsonField<Boolean>) = apply { this.bargeIn = bargeIn }

            /**
             * Display name for the bot in the meeting. Defaults to "Meeting Bot". Must contain at
             * least one non-whitespace character.
             */
            fun botName(botName: String) = botName(JsonField.of(botName))

            /**
             * Sets [Builder.botName] to an arbitrary JSON value.
             *
             * You should usually call [Builder.botName] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun botName(botName: JsonField<String>) = apply { this.botName = botName }

            /**
             * Not supported for Google Meet and Teams joins (422 unsupported_capability).
             * Write-only static camera-tile image for this session, not an account or participant
             * profile photo. Supply exactly one JPEG source. When effective, the image is used as
             * the bot's static camera/video output; presentation varies by meeting platform and
             * recording configuration and is not guaranteed in recordings. An attached assistant or
             * avatar takes precedence, so this input is ignored and a URL source is not fetched.
             */
            fun cameraImage(cameraImage: CameraImage) = cameraImage(JsonField.of(cameraImage))

            /**
             * Sets [Builder.cameraImage] to an arbitrary JSON value.
             *
             * You should usually call [Builder.cameraImage] with a well-typed [CameraImage] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun cameraImage(cameraImage: JsonField<CameraImage>) = apply {
                this.cameraImage = cameraImage
            }

            /**
             * Alias for calling [cameraImage] with
             * `CameraImage.ofMeetingSessionCameraImageBase64Source(meetingSessionCameraImageBase64Source)`.
             */
            fun cameraImage(
                meetingSessionCameraImageBase64Source:
                    CameraImage.MeetingSessionCameraImageBase64Source
            ) =
                cameraImage(
                    CameraImage.ofMeetingSessionCameraImageBase64Source(
                        meetingSessionCameraImageBase64Source
                    )
                )

            /**
             * Alias for calling [cameraImage] with
             * `CameraImage.ofMeetingSessionCameraImageUrlSource(meetingSessionCameraImageUrlSource)`.
             */
            fun cameraImage(
                meetingSessionCameraImageUrlSource: CameraImage.MeetingSessionCameraImageUrlSource
            ) =
                cameraImage(
                    CameraImage.ofMeetingSessionCameraImageUrlSource(
                        meetingSessionCameraImageUrlSource
                    )
                )

            /**
             * A message the bot posts to the meeting's chat as soon as it becomes active —
             * typically a recording disclosure. Delivered at most once. Independent of
             * `speak_on_enter`: both may be set, and the chat message posts first because it does
             * not wait for text-to-speech or avatar startup. Rejected with 422
             * `unsupported_capability` on platforms without meeting chat. For Google Meet and
             * Teams, text must be nonblank, at most 4096 UTF-8 bytes, with no control characters
             * except tabs and line breaks. Counts toward the 1000-chat-request session limit.
             */
            fun chatOnEnter(chatOnEnter: String) = chatOnEnter(JsonField.of(chatOnEnter))

            /**
             * Sets [Builder.chatOnEnter] to an arbitrary JSON value.
             *
             * You should usually call [Builder.chatOnEnter] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun chatOnEnter(chatOnEnter: JsonField<String>) = apply {
                this.chatOnEnter = chatOnEnter
            }

            /**
             * Use a unique key per intended join and reuse the same key and request on retries.
             * Reusing a key with a different join configuration or meeting URL can return 409
             * invalid_state. Always retry with the original request.
             */
            fun idempotencyKey(idempotencyKey: String) =
                idempotencyKey(JsonField.of(idempotencyKey))

            /**
             * Sets [Builder.idempotencyKey] to an arbitrary JSON value.
             *
             * You should usually call [Builder.idempotencyKey] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun idempotencyKey(idempotencyKey: JsonField<String>) = apply {
                this.idempotencyKey = idempotencyKey
            }

            /**
             * Future ISO-8601 join timestamp including timezone. Google Meet and Teams accept dates
             * at most three years ahead. Omit for an immediate join. Assistant sessions created
             * through this endpoint must join immediately.
             */
            fun joinAt(joinAt: OffsetDateTime) = joinAt(JsonField.of(joinAt))

            /**
             * Sets [Builder.joinAt] to an arbitrary JSON value.
             *
             * You should usually call [Builder.joinAt] with a well-typed [OffsetDateTime] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun joinAt(joinAt: JsonField<OffsetDateTime>) = apply { this.joinAt = joinAt }

            /**
             * Automatic departure settings for Google Meet and Teams. Omitted fields use the
             * default behavior. Set at creation; cannot be changed later. Zoom ignores this policy.
             */
            fun leavePolicy(leavePolicy: MeetingSessionLeavePolicy) =
                leavePolicy(JsonField.of(leavePolicy))

            /**
             * Sets [Builder.leavePolicy] to an arbitrary JSON value.
             *
             * You should usually call [Builder.leavePolicy] with a well-typed
             * [MeetingSessionLeavePolicy] value instead. This method is primarily for setting the
             * field to an undocumented or not yet supported value.
             */
            fun leavePolicy(leavePolicy: JsonField<MeetingSessionLeavePolicy>) = apply {
                this.leavePolicy = leavePolicy
            }

            /**
             * Arbitrary key-value metadata attached to the session. The serialized JSON
             * representation must not exceed 16384 characters at runtime.
             */
            fun metadata(metadata: Metadata) = metadata(JsonField.of(metadata))

            /**
             * Sets [Builder.metadata] to an arbitrary JSON value.
             *
             * You should usually call [Builder.metadata] with a well-typed [Metadata] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun metadata(metadata: JsonField<Metadata>) = apply { this.metadata = metadata }

            /**
             * Google Meet and Teams: defaults to true when recording_export is supplied and false
             * otherwise. True requires recording_export.bucket; false cannot be combined with
             * recording_export. Zoom: defaults to true, and the recording is held by the Meeting
             * service; false disables the saved recording, and recording_export is ignored. Fixed
             * at creation, with no pause/resume action.
             */
            fun recording(recording: Boolean) = recording(JsonField.of(recording))

            /**
             * Sets [Builder.recording] to an arbitrary JSON value.
             *
             * You should usually call [Builder.recording] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun recording(recording: JsonField<Boolean>) = apply { this.recording = recording }

            /**
             * Customer-owned Telnyx Storage destination for recording exports. Uses the
             * authenticated organization and user; do not supply credentials, region, organization
             * ID or object key.
             */
            fun recordingExport(recordingExport: MeetingSessionRecordingDestination) =
                recordingExport(JsonField.of(recordingExport))

            /**
             * Sets [Builder.recordingExport] to an arbitrary JSON value.
             *
             * You should usually call [Builder.recordingExport] with a well-typed
             * [MeetingSessionRecordingDestination] value instead. This method is primarily for
             * setting the field to an undocumented or not yet supported value.
             */
            fun recordingExport(recordingExport: JsonField<MeetingSessionRecordingDestination>) =
                apply {
                    this.recordingExport = recordingExport
                }

            /**
             * Deletes the recording automatically. Supply exactly one of hours, days, or delete_at.
             * Requires recording to be enabled: on Google Meet and Teams that means
             * recording_export.bucket, and recording: false with a retention policy is rejected
             * with 400. On Zoom the recording held by the Meeting service is deleted; that
             * recording is removed after 167 hours at the latest, so a longer policy does not keep
             * it longer. Fixed at creation. Only the recording is deleted; the session, transcript,
             * events, and artifacts are kept. Returns 503 not_configured when automatic deletion is
             * unavailable.
             */
            fun recordingRetention(recordingRetention: RecordingRetention) =
                recordingRetention(JsonField.of(recordingRetention))

            /**
             * Sets [Builder.recordingRetention] to an arbitrary JSON value.
             *
             * You should usually call [Builder.recordingRetention] with a well-typed
             * [RecordingRetention] value instead. This method is primarily for setting the field to
             * an undocumented or not yet supported value.
             */
            fun recordingRetention(recordingRetention: JsonField<RecordingRetention>) = apply {
                this.recordingRetention = recordingRetention
            }

            /** Alias for calling [recordingRetention] with `RecordingRetention.ofHours(hours)`. */
            fun recordingRetention(hours: RecordingRetention.Hours) =
                recordingRetention(RecordingRetention.ofHours(hours))

            /** Alias for calling [recordingRetention] with `RecordingRetention.ofDays(days)`. */
            fun recordingRetention(days: RecordingRetention.Days) =
                recordingRetention(RecordingRetention.ofDays(days))

            /**
             * Alias for calling [recordingRetention] with
             * `RecordingRetention.ofDeleteAt(deleteAt)`.
             */
            fun recordingRetention(deleteAt: RecordingRetention.DeleteAt) =
                recordingRetention(RecordingRetention.ofDeleteAt(deleteAt))

            /**
             * Where participant video goes in the recording while a screen is shared, on Google
             * Meet, Teams, and Zoom. overlap (default) keeps the default layout, in which
             * participant video can cover part of the shared screen. beside places participant
             * video in a column next to the shared screen. hide records the shared screen alone.
             * When nobody is sharing, the frame follows recording_view. Accepted at creation only;
             * does not enable recording by itself.
             */
            fun recordingScreenshareParticipants(
                recordingScreenshareParticipants: RecordingScreenshareParticipants
            ) = recordingScreenshareParticipants(JsonField.of(recordingScreenshareParticipants))

            /**
             * Sets [Builder.recordingScreenshareParticipants] to an arbitrary JSON value.
             *
             * You should usually call [Builder.recordingScreenshareParticipants] with a well-typed
             * [RecordingScreenshareParticipants] value instead. This method is primarily for
             * setting the field to an undocumented or not yet supported value.
             */
            fun recordingScreenshareParticipants(
                recordingScreenshareParticipants: JsonField<RecordingScreenshareParticipants>
            ) = apply { this.recordingScreenshareParticipants = recordingScreenshareParticipants }

            /**
             * Recording layout while nobody is sharing a screen. Defaults to speaker_view.
             * gallery_view_v2 is a Zoom grid that also draws a named tile for participants whose
             * camera is off; Google Meet and Teams treat it as gallery_view and return it as
             * gallery_view. audio_only records a Zoom meeting without video; Google Meet and Teams
             * reject it with 422 unsupported_capability. speaker_view_no_sidebar applies to Google
             * Meet and Teams and is ignored for Zoom. Accepted at creation only; does not enable
             * recording by itself.
             */
            fun recordingView(recordingView: RecordingView) =
                recordingView(JsonField.of(recordingView))

            /**
             * Sets [Builder.recordingView] to an arbitrary JSON value.
             *
             * You should usually call [Builder.recordingView] with a well-typed [RecordingView]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun recordingView(recordingView: JsonField<RecordingView>) = apply {
                this.recordingView = recordingView
            }

            /**
             * Join as one of the accounts in a login group owned by the authenticated account,
             * instead of as an anonymous guest. Google Meet and Teams only. The bot uses the
             * account's own display name and picture; `bot_name` is not shown. A signed-in bot
             * never falls back to joining as a guest: when its sign-in fails, the session fails
             * with `failure_reason` `join_failed`. See
             * [Signed-in bots](/docs/meeting/join-meeting/signed-in-bots).
             */
            fun signIn(signIn: SignIn) = signIn(JsonField.of(signIn))

            /**
             * Sets [Builder.signIn] to an arbitrary JSON value.
             *
             * You should usually call [Builder.signIn] with a well-typed [SignIn] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun signIn(signIn: JsonField<SignIn>) = apply { this.signIn = signIn }

            /**
             * Text the bot speaks after joining. Available for sessions without a digital avatar.
             * With an AI Assistant, the greeting waits until the assistant is connected. Rejected
             * with 400 invalid_request when assistant.avatar is true.
             */
            fun speakOnEnter(speakOnEnter: String) = speakOnEnter(JsonField.of(speakOnEnter))

            /**
             * Sets [Builder.speakOnEnter] to an arbitrary JSON value.
             *
             * You should usually call [Builder.speakOnEnter] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun speakOnEnter(speakOnEnter: JsonField<String>) = apply {
                this.speakOnEnter = speakOnEnter
            }

            /** If true, generate a summary artifact when the session ends. */
            fun summarizeOnEnd(summarizeOnEnd: Boolean) =
                summarizeOnEnd(JsonField.of(summarizeOnEnd))

            /**
             * Sets [Builder.summarizeOnEnd] to an arbitrary JSON value.
             *
             * You should usually call [Builder.summarizeOnEnd] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun summarizeOnEnd(summarizeOnEnd: JsonField<Boolean>) = apply {
                this.summarizeOnEnd = summarizeOnEnd
            }

            /**
             * Session-default voice identifier used for `speak_on_enter` and ordinary speak
             * actions. A voice supplied on an individual speak action overrides this default for
             * that utterance. With an assistant attached, its conversational voice remains
             * configured on the assistant.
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
             * HTTPS endpoint to receive session lifecycle callbacks. Static validation requires
             * HTTPS, rejects embedded credentials and blocked hosts, and enforces egress policy.
             * Validation makes no network request to the endpoint.
             */
            fun webhookUrl(webhookUrl: String) = webhookUrl(JsonField.of(webhookUrl))

            /**
             * Sets [Builder.webhookUrl] to an arbitrary JSON value.
             *
             * You should usually call [Builder.webhookUrl] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun webhookUrl(webhookUrl: JsonField<String>) = apply { this.webhookUrl = webhookUrl }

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
             *
             * The following fields are required:
             * ```java
             * .meetingUrl()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Body =
                Body(
                    checkRequired("meetingUrl", meetingUrl),
                    assistant,
                    bargeIn,
                    botName,
                    cameraImage,
                    chatOnEnter,
                    idempotencyKey,
                    joinAt,
                    leavePolicy,
                    metadata,
                    recording,
                    recordingExport,
                    recordingRetention,
                    recordingScreenshareParticipants,
                    recordingView,
                    signIn,
                    speakOnEnter,
                    summarizeOnEnd,
                    voice,
                    webhookUrl,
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

            meetingUrl()
            assistant().ifPresent { it.validate() }
            bargeIn()
            botName()
            cameraImage().ifPresent { it.validate() }
            chatOnEnter()
            idempotencyKey()
            joinAt()
            leavePolicy().ifPresent { it.validate() }
            metadata().ifPresent { it.validate() }
            recording()
            recordingExport().ifPresent { it.validate() }
            recordingRetention().ifPresent { it.validate() }
            recordingScreenshareParticipants().ifPresent { it.validate() }
            recordingView().ifPresent { it.validate() }
            signIn().ifPresent { it.validate() }
            speakOnEnter()
            summarizeOnEnd()
            voice()
            webhookUrl()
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
            (if (meetingUrl.asKnown().isPresent) 1 else 0) +
                (assistant.asKnown().getOrNull()?.validity() ?: 0) +
                (if (bargeIn.asKnown().isPresent) 1 else 0) +
                (if (botName.asKnown().isPresent) 1 else 0) +
                (cameraImage.asKnown().getOrNull()?.validity() ?: 0) +
                (if (chatOnEnter.asKnown().isPresent) 1 else 0) +
                (if (idempotencyKey.asKnown().isPresent) 1 else 0) +
                (if (joinAt.asKnown().isPresent) 1 else 0) +
                (leavePolicy.asKnown().getOrNull()?.validity() ?: 0) +
                (metadata.asKnown().getOrNull()?.validity() ?: 0) +
                (if (recording.asKnown().isPresent) 1 else 0) +
                (recordingExport.asKnown().getOrNull()?.validity() ?: 0) +
                (recordingRetention.asKnown().getOrNull()?.validity() ?: 0) +
                (recordingScreenshareParticipants.asKnown().getOrNull()?.validity() ?: 0) +
                (recordingView.asKnown().getOrNull()?.validity() ?: 0) +
                (signIn.asKnown().getOrNull()?.validity() ?: 0) +
                (if (speakOnEnter.asKnown().isPresent) 1 else 0) +
                (if (summarizeOnEnd.asKnown().isPresent) 1 else 0) +
                (if (voice.asKnown().isPresent) 1 else 0) +
                (if (webhookUrl.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                meetingUrl == other.meetingUrl &&
                assistant == other.assistant &&
                bargeIn == other.bargeIn &&
                botName == other.botName &&
                cameraImage == other.cameraImage &&
                chatOnEnter == other.chatOnEnter &&
                idempotencyKey == other.idempotencyKey &&
                joinAt == other.joinAt &&
                leavePolicy == other.leavePolicy &&
                metadata == other.metadata &&
                recording == other.recording &&
                recordingExport == other.recordingExport &&
                recordingRetention == other.recordingRetention &&
                recordingScreenshareParticipants == other.recordingScreenshareParticipants &&
                recordingView == other.recordingView &&
                signIn == other.signIn &&
                speakOnEnter == other.speakOnEnter &&
                summarizeOnEnd == other.summarizeOnEnd &&
                voice == other.voice &&
                webhookUrl == other.webhookUrl &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                meetingUrl,
                assistant,
                bargeIn,
                botName,
                cameraImage,
                chatOnEnter,
                idempotencyKey,
                joinAt,
                leavePolicy,
                metadata,
                recording,
                recordingExport,
                recordingRetention,
                recordingScreenshareParticipants,
                recordingView,
                signIn,
                speakOnEnter,
                summarizeOnEnd,
                voice,
                webhookUrl,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{meetingUrl=$meetingUrl, assistant=$assistant, bargeIn=$bargeIn, botName=$botName, cameraImage=$cameraImage, chatOnEnter=$chatOnEnter, idempotencyKey=$idempotencyKey, joinAt=$joinAt, leavePolicy=$leavePolicy, metadata=$metadata, recording=$recording, recordingExport=$recordingExport, recordingRetention=$recordingRetention, recordingScreenshareParticipants=$recordingScreenshareParticipants, recordingView=$recordingView, signIn=$signIn, speakOnEnter=$speakOnEnter, summarizeOnEnd=$summarizeOnEnd, voice=$voice, webhookUrl=$webhookUrl, additionalProperties=$additionalProperties}"
    }

    /**
     * Attach a Telnyx AI Assistant owned by the authenticated account. Supply its ID and optional
     * conversation settings. Unknown fields are rejected.
     */
    class Assistant
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val id: JsonField<String>,
        private val audioGate: JsonField<AudioGate>,
        private val avatar: JsonField<Boolean>,
        private val dynamicVariables: JsonField<DynamicVariables>,
        private val leaveOnEnd: JsonField<Boolean>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
            @JsonProperty("audio_gate")
            @ExcludeMissing
            audioGate: JsonField<AudioGate> = JsonMissing.of(),
            @JsonProperty("avatar") @ExcludeMissing avatar: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("dynamic_variables")
            @ExcludeMissing
            dynamicVariables: JsonField<DynamicVariables> = JsonMissing.of(),
            @JsonProperty("leave_on_end")
            @ExcludeMissing
            leaveOnEnd: JsonField<Boolean> = JsonMissing.of(),
        ) : this(id, audioGate, avatar, dynamicVariables, leaveOnEnd, mutableMapOf())

        /**
         * Identifier of the assistant to attach.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun id(): String = id.getRequired("id")

        /**
         * Use half_duplex (default) to pause listening while the assistant speaks, or full_duplex
         * to allow participants to interrupt. Full-duplex pricing depends on participant audio
         * usage; see the Meeting pricing guide.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun audioGate(): Optional<AudioGate> = audioGate.getOptional("audio_gate")

        /**
         * Show the avatar configured on the assistant (its `avatar_settings`; see
         * [AI Assistant avatars](/docs/inference/ai-assistants/avatars)) as the bot's camera,
         * lip-synced to the assistant's own speech. The request carries no avatar ID or key: the
         * assistant is read at creation and the request is rejected with 400 `invalid_request` if
         * it has no Telnyx avatar configured. Available for Google Meet, Zoom, and Teams sessions.
         * REST-only. Not echoed back on `assistant`; the session's top-level `avatar` and
         * `avatar_state` fields report it instead. If the avatar fails, the session continues
         * voice-only and `avatar_state` becomes `degraded`.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun avatar(): Optional<Boolean> = avatar.getOptional("avatar")

        /**
         * Per-conversation values for the
         * [dynamic variables](/docs/inference/ai-assistants/dynamic-variables) used in the
         * Assistant's instructions, greeting, or tools. Delivered before the Assistant's first
         * utterance, so they resolve for the opening line as well as the rest of the conversation.
         * At most 63 entries; keys 1-128 characters; values must be strings. The map is budgeted in
         * aggregate at 1,047,552 bytes (1023 KiB) rather than capped per value. `streaming_audio`,
         * `ai_assistant_streaming_audio` and `meeting_session_id` are reserved and rejected with
         * `400 invalid_request`.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun dynamicVariables(): Optional<DynamicVariables> =
            dynamicVariables.getOptional("dynamic_variables")

        /**
         * Leave when the assistant conversation ends or fails. Defaults to false. Other
         * leave-policy rules and explicit leave requests still apply.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun leaveOnEnd(): Optional<Boolean> = leaveOnEnd.getOptional("leave_on_end")

        /**
         * Returns the raw JSON value of [id].
         *
         * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

        /**
         * Returns the raw JSON value of [audioGate].
         *
         * Unlike [audioGate], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("audio_gate")
        @ExcludeMissing
        fun _audioGate(): JsonField<AudioGate> = audioGate

        /**
         * Returns the raw JSON value of [avatar].
         *
         * Unlike [avatar], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("avatar") @ExcludeMissing fun _avatar(): JsonField<Boolean> = avatar

        /**
         * Returns the raw JSON value of [dynamicVariables].
         *
         * Unlike [dynamicVariables], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("dynamic_variables")
        @ExcludeMissing
        fun _dynamicVariables(): JsonField<DynamicVariables> = dynamicVariables

        /**
         * Returns the raw JSON value of [leaveOnEnd].
         *
         * Unlike [leaveOnEnd], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("leave_on_end")
        @ExcludeMissing
        fun _leaveOnEnd(): JsonField<Boolean> = leaveOnEnd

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
             * Returns a mutable builder for constructing an instance of [Assistant].
             *
             * The following fields are required:
             * ```java
             * .id()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Assistant]. */
        class Builder internal constructor() {

            private var id: JsonField<String>? = null
            private var audioGate: JsonField<AudioGate> = JsonMissing.of()
            private var avatar: JsonField<Boolean> = JsonMissing.of()
            private var dynamicVariables: JsonField<DynamicVariables> = JsonMissing.of()
            private var leaveOnEnd: JsonField<Boolean> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(assistant: Assistant) = apply {
                id = assistant.id
                audioGate = assistant.audioGate
                avatar = assistant.avatar
                dynamicVariables = assistant.dynamicVariables
                leaveOnEnd = assistant.leaveOnEnd
                additionalProperties = assistant.additionalProperties.toMutableMap()
            }

            /** Identifier of the assistant to attach. */
            fun id(id: String) = id(JsonField.of(id))

            /**
             * Sets [Builder.id] to an arbitrary JSON value.
             *
             * You should usually call [Builder.id] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun id(id: JsonField<String>) = apply { this.id = id }

            /**
             * Use half_duplex (default) to pause listening while the assistant speaks, or
             * full_duplex to allow participants to interrupt. Full-duplex pricing depends on
             * participant audio usage; see the Meeting pricing guide.
             */
            fun audioGate(audioGate: AudioGate) = audioGate(JsonField.of(audioGate))

            /**
             * Sets [Builder.audioGate] to an arbitrary JSON value.
             *
             * You should usually call [Builder.audioGate] with a well-typed [AudioGate] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun audioGate(audioGate: JsonField<AudioGate>) = apply { this.audioGate = audioGate }

            /**
             * Show the avatar configured on the assistant (its `avatar_settings`; see
             * [AI Assistant avatars](/docs/inference/ai-assistants/avatars)) as the bot's camera,
             * lip-synced to the assistant's own speech. The request carries no avatar ID or key:
             * the assistant is read at creation and the request is rejected with 400
             * `invalid_request` if it has no Telnyx avatar configured. Available for Google Meet,
             * Zoom, and Teams sessions. REST-only. Not echoed back on `assistant`; the session's
             * top-level `avatar` and `avatar_state` fields report it instead. If the avatar fails,
             * the session continues voice-only and `avatar_state` becomes `degraded`.
             */
            fun avatar(avatar: Boolean) = avatar(JsonField.of(avatar))

            /**
             * Sets [Builder.avatar] to an arbitrary JSON value.
             *
             * You should usually call [Builder.avatar] with a well-typed [Boolean] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun avatar(avatar: JsonField<Boolean>) = apply { this.avatar = avatar }

            /**
             * Per-conversation values for the
             * [dynamic variables](/docs/inference/ai-assistants/dynamic-variables) used in the
             * Assistant's instructions, greeting, or tools. Delivered before the Assistant's first
             * utterance, so they resolve for the opening line as well as the rest of the
             * conversation. At most 63 entries; keys 1-128 characters; values must be strings. The
             * map is budgeted in aggregate at 1,047,552 bytes (1023 KiB) rather than capped per
             * value. `streaming_audio`, `ai_assistant_streaming_audio` and `meeting_session_id` are
             * reserved and rejected with `400 invalid_request`.
             */
            fun dynamicVariables(dynamicVariables: DynamicVariables) =
                dynamicVariables(JsonField.of(dynamicVariables))

            /**
             * Sets [Builder.dynamicVariables] to an arbitrary JSON value.
             *
             * You should usually call [Builder.dynamicVariables] with a well-typed
             * [DynamicVariables] value instead. This method is primarily for setting the field to
             * an undocumented or not yet supported value.
             */
            fun dynamicVariables(dynamicVariables: JsonField<DynamicVariables>) = apply {
                this.dynamicVariables = dynamicVariables
            }

            /**
             * Leave when the assistant conversation ends or fails. Defaults to false. Other
             * leave-policy rules and explicit leave requests still apply.
             */
            fun leaveOnEnd(leaveOnEnd: Boolean) = leaveOnEnd(JsonField.of(leaveOnEnd))

            /**
             * Sets [Builder.leaveOnEnd] to an arbitrary JSON value.
             *
             * You should usually call [Builder.leaveOnEnd] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun leaveOnEnd(leaveOnEnd: JsonField<Boolean>) = apply { this.leaveOnEnd = leaveOnEnd }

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
             * Returns an immutable instance of [Assistant].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .id()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Assistant =
                Assistant(
                    checkRequired("id", id),
                    audioGate,
                    avatar,
                    dynamicVariables,
                    leaveOnEnd,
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
        fun validate(): Assistant = apply {
            if (validated) {
                return@apply
            }

            id()
            audioGate().ifPresent { it.validate() }
            avatar()
            dynamicVariables().ifPresent { it.validate() }
            leaveOnEnd()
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
            (if (id.asKnown().isPresent) 1 else 0) +
                (audioGate.asKnown().getOrNull()?.validity() ?: 0) +
                (if (avatar.asKnown().isPresent) 1 else 0) +
                (dynamicVariables.asKnown().getOrNull()?.validity() ?: 0) +
                (if (leaveOnEnd.asKnown().isPresent) 1 else 0)

        /**
         * Use half_duplex (default) to pause listening while the assistant speaks, or full_duplex
         * to allow participants to interrupt. Full-duplex pricing depends on participant audio
         * usage; see the Meeting pricing guide.
         */
        class AudioGate @JsonCreator private constructor(private val value: JsonField<String>) :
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

                @JvmField val HALF_DUPLEX = of("half_duplex")

                @JvmField val FULL_DUPLEX = of("full_duplex")

                @JvmStatic fun of(value: String) = AudioGate(JsonField.of(value))
            }

            /** An enum containing [AudioGate]'s known values. */
            enum class Known {
                HALF_DUPLEX,
                FULL_DUPLEX,
            }

            /**
             * An enum containing [AudioGate]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [AudioGate] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                HALF_DUPLEX,
                FULL_DUPLEX,
                /**
                 * An enum member indicating that [AudioGate] was instantiated with an unknown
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
                    HALF_DUPLEX -> Value.HALF_DUPLEX
                    FULL_DUPLEX -> Value.FULL_DUPLEX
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
                    HALF_DUPLEX -> Known.HALF_DUPLEX
                    FULL_DUPLEX -> Known.FULL_DUPLEX
                    else -> throw TelnyxInvalidDataException("Unknown AudioGate: $value")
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
            fun validate(): AudioGate = apply {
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

                return other is AudioGate && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        /**
         * Per-conversation values for the
         * [dynamic variables](/docs/inference/ai-assistants/dynamic-variables) used in the
         * Assistant's instructions, greeting, or tools. Delivered before the Assistant's first
         * utterance, so they resolve for the opening line as well as the rest of the conversation.
         * At most 63 entries; keys 1-128 characters; values must be strings. The map is budgeted in
         * aggregate at 1,047,552 bytes (1023 KiB) rather than capped per value. `streaming_audio`,
         * `ai_assistant_streaming_audio` and `meeting_session_id` are reserved and rejected with
         * `400 invalid_request`.
         */
        class DynamicVariables
        @JsonCreator
        private constructor(
            @com.fasterxml.jackson.annotation.JsonValue
            private val additionalProperties: Map<String, JsonValue>
        ) {

            @JsonAnyGetter
            @ExcludeMissing
            fun _additionalProperties(): Map<String, JsonValue> = additionalProperties

            fun toBuilder() = Builder().from(this)

            companion object {

                /** Returns a mutable builder for constructing an instance of [DynamicVariables]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [DynamicVariables]. */
            class Builder internal constructor() {

                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(dynamicVariables: DynamicVariables) = apply {
                    additionalProperties = dynamicVariables.additionalProperties.toMutableMap()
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
                 * Returns an immutable instance of [DynamicVariables].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): DynamicVariables = DynamicVariables(additionalProperties.toImmutable())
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
            fun validate(): DynamicVariables = apply {
                if (validated) {
                    return@apply
                }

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
                additionalProperties.count { (_, value) -> !value.isNull() && !value.isMissing() }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is DynamicVariables &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() = "DynamicVariables{additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Assistant &&
                id == other.id &&
                audioGate == other.audioGate &&
                avatar == other.avatar &&
                dynamicVariables == other.dynamicVariables &&
                leaveOnEnd == other.leaveOnEnd &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(id, audioGate, avatar, dynamicVariables, leaveOnEnd, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Assistant{id=$id, audioGate=$audioGate, avatar=$avatar, dynamicVariables=$dynamicVariables, leaveOnEnd=$leaveOnEnd, additionalProperties=$additionalProperties}"
    }

    /**
     * Not supported for Google Meet and Teams joins (422 unsupported_capability). Write-only static
     * camera-tile image for this session, not an account or participant profile photo. Supply
     * exactly one JPEG source. When effective, the image is used as the bot's static camera/video
     * output; presentation varies by meeting platform and recording configuration and is not
     * guaranteed in recordings. An attached assistant or avatar takes precedence, so this input is
     * ignored and a URL source is not fetched.
     */
    @JsonDeserialize(using = CameraImage.Deserializer::class)
    @JsonSerialize(using = CameraImage.Serializer::class)
    class CameraImage
    private constructor(
        private val meetingSessionCameraImageBase64Source: MeetingSessionCameraImageBase64Source? =
            null,
        private val meetingSessionCameraImageUrlSource: MeetingSessionCameraImageUrlSource? = null,
        private val _json: JsonValue? = null,
    ) {

        fun meetingSessionCameraImageBase64Source():
            Optional<MeetingSessionCameraImageBase64Source> =
            Optional.ofNullable(meetingSessionCameraImageBase64Source)

        fun meetingSessionCameraImageUrlSource(): Optional<MeetingSessionCameraImageUrlSource> =
            Optional.ofNullable(meetingSessionCameraImageUrlSource)

        fun isMeetingSessionCameraImageBase64Source(): Boolean =
            meetingSessionCameraImageBase64Source != null

        fun isMeetingSessionCameraImageUrlSource(): Boolean =
            meetingSessionCameraImageUrlSource != null

        fun asMeetingSessionCameraImageBase64Source(): MeetingSessionCameraImageBase64Source =
            meetingSessionCameraImageBase64Source.getOrThrow(
                "meetingSessionCameraImageBase64Source"
            )

        fun asMeetingSessionCameraImageUrlSource(): MeetingSessionCameraImageUrlSource =
            meetingSessionCameraImageUrlSource.getOrThrow("meetingSessionCameraImageUrlSource")

        fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

        /**
         * Maps this instance's current variant to a value of type [T] using the given [visitor].
         *
         * Note that this method is _not_ forwards compatible with new variants from the API, unless
         * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of
         * the SDK gracefully, consider overriding [Visitor.unknown]:
         * ```java
         * import com.telnyx.sdk.core.JsonValue;
         * import java.util.Optional;
         *
         * Optional<String> result = cameraImage.accept(new CameraImage.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitMeetingSessionCameraImageBase64Source(MeetingSessionCameraImageBase64Source meetingSessionCameraImageBase64Source) {
         *         return Optional.of(meetingSessionCameraImageBase64Source.toString());
         *     }
         *
         *     // ...
         *
         *     @Override
         *     public Optional<String> unknown(JsonValue json) {
         *         // Or inspect the `json`.
         *         return Optional.empty();
         *     }
         * });
         * ```
         *
         * @throws TelnyxInvalidDataException if [Visitor.unknown] is not overridden in [visitor]
         *   and the current variant is unknown.
         */
        fun <T> accept(visitor: Visitor<T>): T =
            when {
                meetingSessionCameraImageBase64Source != null ->
                    visitor.visitMeetingSessionCameraImageBase64Source(
                        meetingSessionCameraImageBase64Source
                    )
                meetingSessionCameraImageUrlSource != null ->
                    visitor.visitMeetingSessionCameraImageUrlSource(
                        meetingSessionCameraImageUrlSource
                    )
                else -> visitor.unknown(_json)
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
        fun validate(): CameraImage = apply {
            if (validated) {
                return@apply
            }

            accept(
                object : Visitor<Unit> {
                    override fun visitMeetingSessionCameraImageBase64Source(
                        meetingSessionCameraImageBase64Source: MeetingSessionCameraImageBase64Source
                    ) {
                        meetingSessionCameraImageBase64Source.validate()
                    }

                    override fun visitMeetingSessionCameraImageUrlSource(
                        meetingSessionCameraImageUrlSource: MeetingSessionCameraImageUrlSource
                    ) {
                        meetingSessionCameraImageUrlSource.validate()
                    }
                }
            )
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
            accept(
                object : Visitor<Int> {
                    override fun visitMeetingSessionCameraImageBase64Source(
                        meetingSessionCameraImageBase64Source: MeetingSessionCameraImageBase64Source
                    ) = meetingSessionCameraImageBase64Source.validity()

                    override fun visitMeetingSessionCameraImageUrlSource(
                        meetingSessionCameraImageUrlSource: MeetingSessionCameraImageUrlSource
                    ) = meetingSessionCameraImageUrlSource.validity()

                    override fun unknown(json: JsonValue?) = 0
                }
            )

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is CameraImage &&
                meetingSessionCameraImageBase64Source ==
                    other.meetingSessionCameraImageBase64Source &&
                meetingSessionCameraImageUrlSource == other.meetingSessionCameraImageUrlSource
        }

        override fun hashCode(): Int =
            Objects.hash(meetingSessionCameraImageBase64Source, meetingSessionCameraImageUrlSource)

        override fun toString(): String =
            when {
                meetingSessionCameraImageBase64Source != null ->
                    "CameraImage{meetingSessionCameraImageBase64Source=$meetingSessionCameraImageBase64Source}"
                meetingSessionCameraImageUrlSource != null ->
                    "CameraImage{meetingSessionCameraImageUrlSource=$meetingSessionCameraImageUrlSource}"
                _json != null -> "CameraImage{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid CameraImage")
            }

        companion object {

            @JvmStatic
            fun ofMeetingSessionCameraImageBase64Source(
                meetingSessionCameraImageBase64Source: MeetingSessionCameraImageBase64Source
            ) =
                CameraImage(
                    meetingSessionCameraImageBase64Source = meetingSessionCameraImageBase64Source
                )

            @JvmStatic
            fun ofMeetingSessionCameraImageUrlSource(
                meetingSessionCameraImageUrlSource: MeetingSessionCameraImageUrlSource
            ) = CameraImage(meetingSessionCameraImageUrlSource = meetingSessionCameraImageUrlSource)
        }

        /**
         * An interface that defines how to map each variant of [CameraImage] to a value of type
         * [T].
         */
        interface Visitor<out T> {

            fun visitMeetingSessionCameraImageBase64Source(
                meetingSessionCameraImageBase64Source: MeetingSessionCameraImageBase64Source
            ): T

            fun visitMeetingSessionCameraImageUrlSource(
                meetingSessionCameraImageUrlSource: MeetingSessionCameraImageUrlSource
            ): T

            /**
             * Maps an unknown variant of [CameraImage] to a value of type [T].
             *
             * An instance of [CameraImage] can contain an unknown variant if it was deserialized
             * from data that doesn't match any known variant. For example, if the SDK is on an
             * older version than the API, then the API may respond with new variants that the SDK
             * is unaware of.
             *
             * @throws TelnyxInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw TelnyxInvalidDataException("Unknown CameraImage: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<CameraImage>(CameraImage::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): CameraImage {
                val json = JsonValue.fromJsonNode(node)

                val bestMatches =
                    sequenceOf(
                            tryDeserialize(
                                    node,
                                    jacksonTypeRef<MeetingSessionCameraImageBase64Source>(),
                                )
                                ?.let {
                                    CameraImage(
                                        meetingSessionCameraImageBase64Source = it,
                                        _json = json,
                                    )
                                },
                            tryDeserialize(
                                    node,
                                    jacksonTypeRef<MeetingSessionCameraImageUrlSource>(),
                                )
                                ?.let {
                                    CameraImage(
                                        meetingSessionCameraImageUrlSource = it,
                                        _json = json,
                                    )
                                },
                        )
                        .filterNotNull()
                        .allMaxBy { it.validity() }
                        .toList()
                return when (bestMatches.size) {
                    // This can happen if what we're deserializing is completely incompatible with
                    // all the possible variants (e.g. deserializing from boolean).
                    0 -> CameraImage(_json = json)
                    1 -> bestMatches.single()
                    // If there's more than one match with the highest validity, then use the first
                    // completely valid match, or simply the first match if none are completely
                    // valid.
                    else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                }
            }
        }

        internal class Serializer : BaseSerializer<CameraImage>(CameraImage::class) {

            override fun serialize(
                value: CameraImage,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.meetingSessionCameraImageBase64Source != null ->
                        generator.writeObject(value.meetingSessionCameraImageBase64Source)
                    value.meetingSessionCameraImageUrlSource != null ->
                        generator.writeObject(value.meetingSessionCameraImageUrlSource)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid CameraImage")
                }
            }
        }

        class MeetingSessionCameraImageBase64Source
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val base64Data: JsonField<String>,
            private val format: JsonValue,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("base64_data")
                @ExcludeMissing
                base64Data: JsonField<String> = JsonMissing.of(),
                @JsonProperty("format") @ExcludeMissing format: JsonValue = JsonMissing.of(),
            ) : this(base64Data, format, mutableMapOf())

            /**
             * Canonical plain RFC 4648 Base64 for a valid decoded JPEG. Data URIs, whitespace, and
             * the URL-safe alphabet are rejected. The encoded value is limited to 1,835,008
             * characters and the decoded JPEG to 1,363,148 bytes. The JPEG is limited to 4,096
             * pixels per dimension, 4 megapixels, and 128 MB of decoder memory. The image bytes are
             * not returned in the session response.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun base64Data(): String = base64Data.getRequired("base64_data")

            /**
             * Only JPEG images are accepted.
             *
             * Expected to always return the following:
             * ```java
             * JsonValue.from("jpeg")
             * ```
             *
             * However, this method can be useful for debugging and logging (e.g. if the server
             * responded with an unexpected value).
             */
            @JsonProperty("format") @ExcludeMissing fun _format(): JsonValue = format

            /**
             * Returns the raw JSON value of [base64Data].
             *
             * Unlike [base64Data], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("base64_data")
            @ExcludeMissing
            fun _base64Data(): JsonField<String> = base64Data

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
                 * Returns a mutable builder for constructing an instance of
                 * [MeetingSessionCameraImageBase64Source].
                 *
                 * The following fields are required:
                 * ```java
                 * .base64Data()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [MeetingSessionCameraImageBase64Source]. */
            class Builder internal constructor() {

                private var base64Data: JsonField<String>? = null
                private var format: JsonValue = JsonValue.from("jpeg")
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(
                    meetingSessionCameraImageBase64Source: MeetingSessionCameraImageBase64Source
                ) = apply {
                    base64Data = meetingSessionCameraImageBase64Source.base64Data
                    format = meetingSessionCameraImageBase64Source.format
                    additionalProperties =
                        meetingSessionCameraImageBase64Source.additionalProperties.toMutableMap()
                }

                /**
                 * Canonical plain RFC 4648 Base64 for a valid decoded JPEG. Data URIs, whitespace,
                 * and the URL-safe alphabet are rejected. The encoded value is limited to 1,835,008
                 * characters and the decoded JPEG to 1,363,148 bytes. The JPEG is limited to 4,096
                 * pixels per dimension, 4 megapixels, and 128 MB of decoder memory. The image bytes
                 * are not returned in the session response.
                 */
                fun base64Data(base64Data: String) = base64Data(JsonField.of(base64Data))

                /**
                 * Sets [Builder.base64Data] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.base64Data] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun base64Data(base64Data: JsonField<String>) = apply {
                    this.base64Data = base64Data
                }

                /**
                 * Sets the field to an arbitrary JSON value.
                 *
                 * It is usually unnecessary to call this method because the field defaults to the
                 * following:
                 * ```java
                 * JsonValue.from("jpeg")
                 * ```
                 *
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun format(format: JsonValue) = apply { this.format = format }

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
                 * Returns an immutable instance of [MeetingSessionCameraImageBase64Source].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .base64Data()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): MeetingSessionCameraImageBase64Source =
                    MeetingSessionCameraImageBase64Source(
                        checkRequired("base64Data", base64Data),
                        format,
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
            fun validate(): MeetingSessionCameraImageBase64Source = apply {
                if (validated) {
                    return@apply
                }

                base64Data()
                _format().let {
                    if (it != JsonValue.from("jpeg")) {
                        throw TelnyxInvalidDataException("'format' is invalid, received $it")
                    }
                }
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
                (if (base64Data.asKnown().isPresent) 1 else 0) +
                    format.let { if (it == JsonValue.from("jpeg")) 1 else 0 }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is MeetingSessionCameraImageBase64Source &&
                    base64Data == other.base64Data &&
                    format == other.format &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(base64Data, format, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "MeetingSessionCameraImageBase64Source{base64Data=$base64Data, format=$format, additionalProperties=$additionalProperties}"
        }

        class MeetingSessionCameraImageUrlSource
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val format: JsonValue,
            private val url: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("format") @ExcludeMissing format: JsonValue = JsonMissing.of(),
                @JsonProperty("url") @ExcludeMissing url: JsonField<String> = JsonMissing.of(),
            ) : this(format, url, mutableMapOf())

            /**
             * Only JPEG images are accepted.
             *
             * Expected to always return the following:
             * ```java
             * JsonValue.from("jpeg")
             * ```
             *
             * However, this method can be useful for debugging and logging (e.g. if the server
             * responded with an unexpected value).
             */
            @JsonProperty("format") @ExcludeMissing fun _format(): JsonValue = format

            /**
             * Public HTTPS JPEG URL with at most 2,048 characters and no credentials, fragment,
             * surrounding whitespace, raw control characters, or explicit non-default port. Signed
             * queries are allowed but must be treated as credentials. Fetching is limited to public
             * network destinations, a five-second timeout, no redirects, a 2xx image/jpeg response
             * with identity or no content encoding, and a 1,363,148-byte limit enforced against
             * both declared and streamed content. The service resolves the URL before bot creation
             * and does not return the URL or image bytes in the session response.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun url(): String = url.getRequired("url")

            /**
             * Returns the raw JSON value of [url].
             *
             * Unlike [url], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("url") @ExcludeMissing fun _url(): JsonField<String> = url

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
                 * Returns a mutable builder for constructing an instance of
                 * [MeetingSessionCameraImageUrlSource].
                 *
                 * The following fields are required:
                 * ```java
                 * .url()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [MeetingSessionCameraImageUrlSource]. */
            class Builder internal constructor() {

                private var format: JsonValue = JsonValue.from("jpeg")
                private var url: JsonField<String>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(
                    meetingSessionCameraImageUrlSource: MeetingSessionCameraImageUrlSource
                ) = apply {
                    format = meetingSessionCameraImageUrlSource.format
                    url = meetingSessionCameraImageUrlSource.url
                    additionalProperties =
                        meetingSessionCameraImageUrlSource.additionalProperties.toMutableMap()
                }

                /**
                 * Sets the field to an arbitrary JSON value.
                 *
                 * It is usually unnecessary to call this method because the field defaults to the
                 * following:
                 * ```java
                 * JsonValue.from("jpeg")
                 * ```
                 *
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun format(format: JsonValue) = apply { this.format = format }

                /**
                 * Public HTTPS JPEG URL with at most 2,048 characters and no credentials, fragment,
                 * surrounding whitespace, raw control characters, or explicit non-default port.
                 * Signed queries are allowed but must be treated as credentials. Fetching is
                 * limited to public network destinations, a five-second timeout, no redirects, a
                 * 2xx image/jpeg response with identity or no content encoding, and a
                 * 1,363,148-byte limit enforced against both declared and streamed content. The
                 * service resolves the URL before bot creation and does not return the URL or image
                 * bytes in the session response.
                 */
                fun url(url: String) = url(JsonField.of(url))

                /**
                 * Sets [Builder.url] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.url] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun url(url: JsonField<String>) = apply { this.url = url }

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
                 * Returns an immutable instance of [MeetingSessionCameraImageUrlSource].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .url()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): MeetingSessionCameraImageUrlSource =
                    MeetingSessionCameraImageUrlSource(
                        format,
                        checkRequired("url", url),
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
            fun validate(): MeetingSessionCameraImageUrlSource = apply {
                if (validated) {
                    return@apply
                }

                _format().let {
                    if (it != JsonValue.from("jpeg")) {
                        throw TelnyxInvalidDataException("'format' is invalid, received $it")
                    }
                }
                url()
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
                format.let { if (it == JsonValue.from("jpeg")) 1 else 0 } +
                    (if (url.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is MeetingSessionCameraImageUrlSource &&
                    format == other.format &&
                    url == other.url &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(format, url, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "MeetingSessionCameraImageUrlSource{format=$format, url=$url, additionalProperties=$additionalProperties}"
        }
    }

    /**
     * Arbitrary key-value metadata attached to the session. The serialized JSON representation must
     * not exceed 16384 characters at runtime.
     */
    class Metadata
    @JsonCreator
    private constructor(
        @com.fasterxml.jackson.annotation.JsonValue
        private val additionalProperties: Map<String, JsonValue>
    ) {

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /** Returns a mutable builder for constructing an instance of [Metadata]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Metadata]. */
        class Builder internal constructor() {

            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(metadata: Metadata) = apply {
                additionalProperties = metadata.additionalProperties.toMutableMap()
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
             * Returns an immutable instance of [Metadata].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Metadata = Metadata(additionalProperties.toImmutable())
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
        fun validate(): Metadata = apply {
            if (validated) {
                return@apply
            }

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
            additionalProperties.count { (_, value) -> !value.isNull() && !value.isMissing() }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Metadata && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "Metadata{additionalProperties=$additionalProperties}"
    }

    /**
     * Deletes the recording automatically. Supply exactly one of hours, days, or delete_at.
     * Requires recording to be enabled: on Google Meet and Teams that means
     * recording_export.bucket, and recording: false with a retention policy is rejected with 400.
     * On Zoom the recording held by the Meeting service is deleted; that recording is removed after
     * 167 hours at the latest, so a longer policy does not keep it longer. Fixed at creation. Only
     * the recording is deleted; the session, transcript, events, and artifacts are kept. Returns
     * 503 not_configured when automatic deletion is unavailable.
     */
    @JsonDeserialize(using = RecordingRetention.Deserializer::class)
    @JsonSerialize(using = RecordingRetention.Serializer::class)
    class RecordingRetention
    private constructor(
        private val hours: Hours? = null,
        private val days: Days? = null,
        private val deleteAt: DeleteAt? = null,
        private val _json: JsonValue? = null,
    ) {

        fun hours(): Optional<Hours> = Optional.ofNullable(hours)

        fun days(): Optional<Days> = Optional.ofNullable(days)

        fun deleteAt(): Optional<DeleteAt> = Optional.ofNullable(deleteAt)

        fun isHours(): Boolean = hours != null

        fun isDays(): Boolean = days != null

        fun isDeleteAt(): Boolean = deleteAt != null

        fun asHours(): Hours = hours.getOrThrow("hours")

        fun asDays(): Days = days.getOrThrow("days")

        fun asDeleteAt(): DeleteAt = deleteAt.getOrThrow("deleteAt")

        fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

        /**
         * Maps this instance's current variant to a value of type [T] using the given [visitor].
         *
         * Note that this method is _not_ forwards compatible with new variants from the API, unless
         * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of
         * the SDK gracefully, consider overriding [Visitor.unknown]:
         * ```java
         * import com.telnyx.sdk.core.JsonValue;
         * import java.util.Optional;
         *
         * Optional<String> result = recordingRetention.accept(new RecordingRetention.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitHours(Hours hours) {
         *         return Optional.of(hours.toString());
         *     }
         *
         *     // ...
         *
         *     @Override
         *     public Optional<String> unknown(JsonValue json) {
         *         // Or inspect the `json`.
         *         return Optional.empty();
         *     }
         * });
         * ```
         *
         * @throws TelnyxInvalidDataException if [Visitor.unknown] is not overridden in [visitor]
         *   and the current variant is unknown.
         */
        fun <T> accept(visitor: Visitor<T>): T =
            when {
                hours != null -> visitor.visitHours(hours)
                days != null -> visitor.visitDays(days)
                deleteAt != null -> visitor.visitDeleteAt(deleteAt)
                else -> visitor.unknown(_json)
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
        fun validate(): RecordingRetention = apply {
            if (validated) {
                return@apply
            }

            accept(
                object : Visitor<Unit> {
                    override fun visitHours(hours: Hours) {
                        hours.validate()
                    }

                    override fun visitDays(days: Days) {
                        days.validate()
                    }

                    override fun visitDeleteAt(deleteAt: DeleteAt) {
                        deleteAt.validate()
                    }
                }
            )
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
            accept(
                object : Visitor<Int> {
                    override fun visitHours(hours: Hours) = hours.validity()

                    override fun visitDays(days: Days) = days.validity()

                    override fun visitDeleteAt(deleteAt: DeleteAt) = deleteAt.validity()

                    override fun unknown(json: JsonValue?) = 0
                }
            )

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is RecordingRetention &&
                hours == other.hours &&
                days == other.days &&
                deleteAt == other.deleteAt
        }

        override fun hashCode(): Int = Objects.hash(hours, days, deleteAt)

        override fun toString(): String =
            when {
                hours != null -> "RecordingRetention{hours=$hours}"
                days != null -> "RecordingRetention{days=$days}"
                deleteAt != null -> "RecordingRetention{deleteAt=$deleteAt}"
                _json != null -> "RecordingRetention{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid RecordingRetention")
            }

        companion object {

            @JvmStatic fun ofHours(hours: Hours) = RecordingRetention(hours = hours)

            @JvmStatic fun ofDays(days: Days) = RecordingRetention(days = days)

            @JvmStatic fun ofDeleteAt(deleteAt: DeleteAt) = RecordingRetention(deleteAt = deleteAt)
        }

        /**
         * An interface that defines how to map each variant of [RecordingRetention] to a value of
         * type [T].
         */
        interface Visitor<out T> {

            fun visitHours(hours: Hours): T

            fun visitDays(days: Days): T

            fun visitDeleteAt(deleteAt: DeleteAt): T

            /**
             * Maps an unknown variant of [RecordingRetention] to a value of type [T].
             *
             * An instance of [RecordingRetention] can contain an unknown variant if it was
             * deserialized from data that doesn't match any known variant. For example, if the SDK
             * is on an older version than the API, then the API may respond with new variants that
             * the SDK is unaware of.
             *
             * @throws TelnyxInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw TelnyxInvalidDataException("Unknown RecordingRetention: $json")
            }
        }

        internal class Deserializer :
            BaseDeserializer<RecordingRetention>(RecordingRetention::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): RecordingRetention {
                val json = JsonValue.fromJsonNode(node)

                val bestMatches =
                    sequenceOf(
                            tryDeserialize(node, jacksonTypeRef<Hours>())?.let {
                                RecordingRetention(hours = it, _json = json)
                            },
                            tryDeserialize(node, jacksonTypeRef<Days>())?.let {
                                RecordingRetention(days = it, _json = json)
                            },
                            tryDeserialize(node, jacksonTypeRef<DeleteAt>())?.let {
                                RecordingRetention(deleteAt = it, _json = json)
                            },
                        )
                        .filterNotNull()
                        .allMaxBy { it.validity() }
                        .toList()
                return when (bestMatches.size) {
                    // This can happen if what we're deserializing is completely incompatible with
                    // all the possible variants (e.g. deserializing from boolean).
                    0 -> RecordingRetention(_json = json)
                    1 -> bestMatches.single()
                    // If there's more than one match with the highest validity, then use the first
                    // completely valid match, or simply the first match if none are completely
                    // valid.
                    else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                }
            }
        }

        internal class Serializer : BaseSerializer<RecordingRetention>(RecordingRetention::class) {

            override fun serialize(
                value: RecordingRetention,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.hours != null -> generator.writeObject(value.hours)
                    value.days != null -> generator.writeObject(value.days)
                    value.deleteAt != null -> generator.writeObject(value.deleteAt)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid RecordingRetention")
                }
            }
        }

        class Hours
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val hours: JsonField<Long>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("hours") @ExcludeMissing hours: JsonField<Long> = JsonMissing.of()
            ) : this(hours, mutableMapOf())

            /**
             * Delete the recording this many hours after the meeting session ends.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun hours(): Long = hours.getRequired("hours")

            /**
             * Returns the raw JSON value of [hours].
             *
             * Unlike [hours], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("hours") @ExcludeMissing fun _hours(): JsonField<Long> = hours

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
                 * Returns a mutable builder for constructing an instance of [Hours].
                 *
                 * The following fields are required:
                 * ```java
                 * .hours()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Hours]. */
            class Builder internal constructor() {

                private var hours: JsonField<Long>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(hours: Hours) = apply {
                    this.hours = hours.hours
                    additionalProperties = hours.additionalProperties.toMutableMap()
                }

                /** Delete the recording this many hours after the meeting session ends. */
                fun hours(hours: Long) = hours(JsonField.of(hours))

                /**
                 * Sets [Builder.hours] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.hours] with a well-typed [Long] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun hours(hours: JsonField<Long>) = apply { this.hours = hours }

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
                 * Returns an immutable instance of [Hours].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .hours()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Hours =
                    Hours(checkRequired("hours", hours), additionalProperties.toMutableMap())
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
            fun validate(): Hours = apply {
                if (validated) {
                    return@apply
                }

                hours()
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
            @JvmSynthetic internal fun validity(): Int = (if (hours.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Hours &&
                    hours == other.hours &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(hours, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Hours{hours=$hours, additionalProperties=$additionalProperties}"
        }

        class Days
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val days: JsonField<Long>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("days") @ExcludeMissing days: JsonField<Long> = JsonMissing.of()
            ) : this(days, mutableMapOf())

            /**
             * Delete the recording this many days after the meeting session ends. Stored and
             * returned as hours.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun days(): Long = days.getRequired("days")

            /**
             * Returns the raw JSON value of [days].
             *
             * Unlike [days], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("days") @ExcludeMissing fun _days(): JsonField<Long> = days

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
                 * Returns a mutable builder for constructing an instance of [Days].
                 *
                 * The following fields are required:
                 * ```java
                 * .days()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Days]. */
            class Builder internal constructor() {

                private var days: JsonField<Long>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(days: Days) = apply {
                    this.days = days.days
                    additionalProperties = days.additionalProperties.toMutableMap()
                }

                /**
                 * Delete the recording this many days after the meeting session ends. Stored and
                 * returned as hours.
                 */
                fun days(days: Long) = days(JsonField.of(days))

                /**
                 * Sets [Builder.days] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.days] with a well-typed [Long] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun days(days: JsonField<Long>) = apply { this.days = days }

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
                 * Returns an immutable instance of [Days].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .days()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Days =
                    Days(checkRequired("days", days), additionalProperties.toMutableMap())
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
            fun validate(): Days = apply {
                if (validated) {
                    return@apply
                }

                days()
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
            @JvmSynthetic internal fun validity(): Int = (if (days.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Days &&
                    days == other.days &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(days, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() = "Days{days=$days, additionalProperties=$additionalProperties}"
        }

        class DeleteAt
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val deleteAt: JsonField<OffsetDateTime>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("delete_at")
                @ExcludeMissing
                deleteAt: JsonField<OffsetDateTime> = JsonMissing.of()
            ) : this(deleteAt, mutableMapOf())

            /**
             * Delete the recording at this instant (RFC 3339 with an offset). Must be at least one
             * hour after the meeting starts (join_at, or the time of the request) and at most 365
             * days after it.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun deleteAt(): OffsetDateTime = deleteAt.getRequired("delete_at")

            /**
             * Returns the raw JSON value of [deleteAt].
             *
             * Unlike [deleteAt], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("delete_at")
            @ExcludeMissing
            fun _deleteAt(): JsonField<OffsetDateTime> = deleteAt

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
                 * Returns a mutable builder for constructing an instance of [DeleteAt].
                 *
                 * The following fields are required:
                 * ```java
                 * .deleteAt()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [DeleteAt]. */
            class Builder internal constructor() {

                private var deleteAt: JsonField<OffsetDateTime>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(deleteAt: DeleteAt) = apply {
                    this.deleteAt = deleteAt.deleteAt
                    additionalProperties = deleteAt.additionalProperties.toMutableMap()
                }

                /**
                 * Delete the recording at this instant (RFC 3339 with an offset). Must be at least
                 * one hour after the meeting starts (join_at, or the time of the request) and at
                 * most 365 days after it.
                 */
                fun deleteAt(deleteAt: OffsetDateTime) = deleteAt(JsonField.of(deleteAt))

                /**
                 * Sets [Builder.deleteAt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.deleteAt] with a well-typed [OffsetDateTime]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun deleteAt(deleteAt: JsonField<OffsetDateTime>) = apply {
                    this.deleteAt = deleteAt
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
                 * Returns an immutable instance of [DeleteAt].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .deleteAt()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): DeleteAt =
                    DeleteAt(
                        checkRequired("deleteAt", deleteAt),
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
            fun validate(): DeleteAt = apply {
                if (validated) {
                    return@apply
                }

                deleteAt()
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
            internal fun validity(): Int = (if (deleteAt.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is DeleteAt &&
                    deleteAt == other.deleteAt &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(deleteAt, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "DeleteAt{deleteAt=$deleteAt, additionalProperties=$additionalProperties}"
        }
    }

    /**
     * Where participant video goes in the recording while a screen is shared, on Google Meet,
     * Teams, and Zoom. overlap (default) keeps the default layout, in which participant video can
     * cover part of the shared screen. beside places participant video in a column next to the
     * shared screen. hide records the shared screen alone. When nobody is sharing, the frame
     * follows recording_view. Accepted at creation only; does not enable recording by itself.
     */
    class RecordingScreenshareParticipants
    @JsonCreator
    private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val OVERLAP = of("overlap")

            @JvmField val BESIDE = of("beside")

            @JvmField val HIDE = of("hide")

            @JvmStatic fun of(value: String) = RecordingScreenshareParticipants(JsonField.of(value))
        }

        /** An enum containing [RecordingScreenshareParticipants]'s known values. */
        enum class Known {
            OVERLAP,
            BESIDE,
            HIDE,
        }

        /**
         * An enum containing [RecordingScreenshareParticipants]'s known values, as well as an
         * [_UNKNOWN] member.
         *
         * An instance of [RecordingScreenshareParticipants] can contain an unknown value in a
         * couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            OVERLAP,
            BESIDE,
            HIDE,
            /**
             * An enum member indicating that [RecordingScreenshareParticipants] was instantiated
             * with an unknown value.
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
                OVERLAP -> Value.OVERLAP
                BESIDE -> Value.BESIDE
                HIDE -> Value.HIDE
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
                OVERLAP -> Known.OVERLAP
                BESIDE -> Known.BESIDE
                HIDE -> Known.HIDE
                else ->
                    throw TelnyxInvalidDataException(
                        "Unknown RecordingScreenshareParticipants: $value"
                    )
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
        fun validate(): RecordingScreenshareParticipants = apply {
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

            return other is RecordingScreenshareParticipants && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /**
     * Recording layout while nobody is sharing a screen. Defaults to speaker_view. gallery_view_v2
     * is a Zoom grid that also draws a named tile for participants whose camera is off; Google Meet
     * and Teams treat it as gallery_view and return it as gallery_view. audio_only records a Zoom
     * meeting without video; Google Meet and Teams reject it with 422 unsupported_capability.
     * speaker_view_no_sidebar applies to Google Meet and Teams and is ignored for Zoom. Accepted at
     * creation only; does not enable recording by itself.
     */
    class RecordingView @JsonCreator private constructor(private val value: JsonField<String>) :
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

            @JvmField val SPEAKER_VIEW = of("speaker_view")

            @JvmField val GALLERY_VIEW = of("gallery_view")

            @JvmField val GALLERY_VIEW_V2 = of("gallery_view_v2")

            @JvmField val AUDIO_ONLY = of("audio_only")

            @JvmField val SPEAKER_VIEW_NO_SIDEBAR = of("speaker_view_no_sidebar")

            @JvmStatic fun of(value: String) = RecordingView(JsonField.of(value))
        }

        /** An enum containing [RecordingView]'s known values. */
        enum class Known {
            SPEAKER_VIEW,
            GALLERY_VIEW,
            GALLERY_VIEW_V2,
            AUDIO_ONLY,
            SPEAKER_VIEW_NO_SIDEBAR,
        }

        /**
         * An enum containing [RecordingView]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [RecordingView] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            SPEAKER_VIEW,
            GALLERY_VIEW,
            GALLERY_VIEW_V2,
            AUDIO_ONLY,
            SPEAKER_VIEW_NO_SIDEBAR,
            /**
             * An enum member indicating that [RecordingView] was instantiated with an unknown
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
                SPEAKER_VIEW -> Value.SPEAKER_VIEW
                GALLERY_VIEW -> Value.GALLERY_VIEW
                GALLERY_VIEW_V2 -> Value.GALLERY_VIEW_V2
                AUDIO_ONLY -> Value.AUDIO_ONLY
                SPEAKER_VIEW_NO_SIDEBAR -> Value.SPEAKER_VIEW_NO_SIDEBAR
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
                SPEAKER_VIEW -> Known.SPEAKER_VIEW
                GALLERY_VIEW -> Known.GALLERY_VIEW
                GALLERY_VIEW_V2 -> Known.GALLERY_VIEW_V2
                AUDIO_ONLY -> Known.AUDIO_ONLY
                SPEAKER_VIEW_NO_SIDEBAR -> Known.SPEAKER_VIEW_NO_SIDEBAR
                else -> throw TelnyxInvalidDataException("Unknown RecordingView: $value")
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
        fun validate(): RecordingView = apply {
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

            return other is RecordingView && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /**
     * Join as one of the accounts in a login group owned by the authenticated account, instead of
     * as an anonymous guest. Google Meet and Teams only. The bot uses the account's own display
     * name and picture; `bot_name` is not shown. A signed-in bot never falls back to joining as a
     * guest: when its sign-in fails, the session fails with `failure_reason` `join_failed`. See
     * [Signed-in bots](/docs/meeting/join-meeting/signed-in-bots).
     */
    class SignIn
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val loginGroupId: JsonField<String>,
        private val mode: JsonField<Mode>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("login_group_id")
            @ExcludeMissing
            loginGroupId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("mode") @ExcludeMissing mode: JsonField<Mode> = JsonMissing.of(),
        ) : this(loginGroupId, mode, mutableMapOf())

        /**
         * Login group ID: `blg_` followed by 16 letters or digits.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun loginGroupId(): String = loginGroupId.getRequired("login_group_id")

        /**
         * `only_if_required` joins as a guest first and signs in only when the meeting requires an
         * account. `always` signs in before the first join attempt, which adds join time.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun mode(): Optional<Mode> = mode.getOptional("mode")

        /**
         * Returns the raw JSON value of [loginGroupId].
         *
         * Unlike [loginGroupId], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("login_group_id")
        @ExcludeMissing
        fun _loginGroupId(): JsonField<String> = loginGroupId

        /**
         * Returns the raw JSON value of [mode].
         *
         * Unlike [mode], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("mode") @ExcludeMissing fun _mode(): JsonField<Mode> = mode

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
             * Returns a mutable builder for constructing an instance of [SignIn].
             *
             * The following fields are required:
             * ```java
             * .loginGroupId()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [SignIn]. */
        class Builder internal constructor() {

            private var loginGroupId: JsonField<String>? = null
            private var mode: JsonField<Mode> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(signIn: SignIn) = apply {
                loginGroupId = signIn.loginGroupId
                mode = signIn.mode
                additionalProperties = signIn.additionalProperties.toMutableMap()
            }

            /** Login group ID: `blg_` followed by 16 letters or digits. */
            fun loginGroupId(loginGroupId: String) = loginGroupId(JsonField.of(loginGroupId))

            /**
             * Sets [Builder.loginGroupId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.loginGroupId] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun loginGroupId(loginGroupId: JsonField<String>) = apply {
                this.loginGroupId = loginGroupId
            }

            /**
             * `only_if_required` joins as a guest first and signs in only when the meeting requires
             * an account. `always` signs in before the first join attempt, which adds join time.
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
             * Returns an immutable instance of [SignIn].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .loginGroupId()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): SignIn =
                SignIn(
                    checkRequired("loginGroupId", loginGroupId),
                    mode,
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
        fun validate(): SignIn = apply {
            if (validated) {
                return@apply
            }

            loginGroupId()
            mode().ifPresent { it.validate() }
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
            (if (loginGroupId.asKnown().isPresent) 1 else 0) +
                (mode.asKnown().getOrNull()?.validity() ?: 0)

        /**
         * `only_if_required` joins as a guest first and signs in only when the meeting requires an
         * account. `always` signs in before the first join attempt, which adds join time.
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

                @JvmField val ONLY_IF_REQUIRED = of("only_if_required")

                @JvmField val ALWAYS = of("always")

                @JvmStatic fun of(value: String) = Mode(JsonField.of(value))
            }

            /** An enum containing [Mode]'s known values. */
            enum class Known {
                ONLY_IF_REQUIRED,
                ALWAYS,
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
                ONLY_IF_REQUIRED,
                ALWAYS,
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
                    ONLY_IF_REQUIRED -> Value.ONLY_IF_REQUIRED
                    ALWAYS -> Value.ALWAYS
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
                    ONLY_IF_REQUIRED -> Known.ONLY_IF_REQUIRED
                    ALWAYS -> Known.ALWAYS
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

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is SignIn &&
                loginGroupId == other.loginGroupId &&
                mode == other.mode &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(loginGroupId, mode, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "SignIn{loginGroupId=$loginGroupId, mode=$mode, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is MeetingSessionCreateParams &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int = Objects.hash(body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "MeetingSessionCreateParams{body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
