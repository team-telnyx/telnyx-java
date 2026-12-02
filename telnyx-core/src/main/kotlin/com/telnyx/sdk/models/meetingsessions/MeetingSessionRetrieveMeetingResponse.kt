// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.meetingsessions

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
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class MeetingSessionRetrieveMeetingResponse
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val data: JsonField<Data>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("data") @ExcludeMissing data: JsonField<Data> = JsonMissing.of()
    ) : this(data, mutableMapOf())

    /**
     * Meeting title and timing for a session, with the participants seen in the meeting and their
     * join and leave events. The transcript is not included.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun data(): Data = data.getRequired("data")

    /**
     * Returns the raw JSON value of [data].
     *
     * Unlike [data], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("data") @ExcludeMissing fun _data(): JsonField<Data> = data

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
         * [MeetingSessionRetrieveMeetingResponse].
         *
         * The following fields are required:
         * ```java
         * .data()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [MeetingSessionRetrieveMeetingResponse]. */
    class Builder internal constructor() {

        private var data: JsonField<Data>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            meetingSessionRetrieveMeetingResponse: MeetingSessionRetrieveMeetingResponse
        ) = apply {
            data = meetingSessionRetrieveMeetingResponse.data
            additionalProperties =
                meetingSessionRetrieveMeetingResponse.additionalProperties.toMutableMap()
        }

        /**
         * Meeting title and timing for a session, with the participants seen in the meeting and
         * their join and leave events. The transcript is not included.
         */
        fun data(data: Data) = data(JsonField.of(data))

        /**
         * Sets [Builder.data] to an arbitrary JSON value.
         *
         * You should usually call [Builder.data] with a well-typed [Data] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun data(data: JsonField<Data>) = apply { this.data = data }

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
         * Returns an immutable instance of [MeetingSessionRetrieveMeetingResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .data()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): MeetingSessionRetrieveMeetingResponse =
            MeetingSessionRetrieveMeetingResponse(
                checkRequired("data", data),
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
    fun validate(): MeetingSessionRetrieveMeetingResponse = apply {
        if (validated) {
            return@apply
        }

        data().validate()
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
    @JvmSynthetic internal fun validity(): Int = (data.asKnown().getOrNull()?.validity() ?: 0)

    /**
     * Meeting title and timing for a session, with the participants seen in the meeting and their
     * join and leave events. The transcript is not included.
     */
    class Data
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val counts: JsonField<Counts>,
        private val endedAt: JsonField<OffsetDateTime>,
        private val joinedAt: JsonField<OffsetDateTime>,
        private val meetingUrl: JsonField<String>,
        private val participantEvents: JsonField<List<ParticipantEvent>>,
        private val participants: JsonField<List<Participant>>,
        private val platform: JsonField<Platform>,
        private val sessionId: JsonField<String>,
        private val status: JsonField<Status>,
        private val title: JsonField<String>,
        private val titleSource: JsonField<TitleSource>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("counts") @ExcludeMissing counts: JsonField<Counts> = JsonMissing.of(),
            @JsonProperty("ended_at")
            @ExcludeMissing
            endedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("joined_at")
            @ExcludeMissing
            joinedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("meeting_url")
            @ExcludeMissing
            meetingUrl: JsonField<String> = JsonMissing.of(),
            @JsonProperty("participant_events")
            @ExcludeMissing
            participantEvents: JsonField<List<ParticipantEvent>> = JsonMissing.of(),
            @JsonProperty("participants")
            @ExcludeMissing
            participants: JsonField<List<Participant>> = JsonMissing.of(),
            @JsonProperty("platform")
            @ExcludeMissing
            platform: JsonField<Platform> = JsonMissing.of(),
            @JsonProperty("session_id")
            @ExcludeMissing
            sessionId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("status") @ExcludeMissing status: JsonField<Status> = JsonMissing.of(),
            @JsonProperty("title") @ExcludeMissing title: JsonField<String> = JsonMissing.of(),
            @JsonProperty("title_source")
            @ExcludeMissing
            titleSource: JsonField<TitleSource> = JsonMissing.of(),
        ) : this(
            counts,
            endedAt,
            joinedAt,
            meetingUrl,
            participantEvents,
            participants,
            platform,
            sessionId,
            status,
            title,
            titleSource,
            mutableMapOf(),
        )

        /**
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun counts(): Counts = counts.getRequired("counts")

        /**
         * Timestamp when the session ended, or null if ongoing.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun endedAt(): Optional<OffsetDateTime> = endedAt.getOptional("ended_at")

        /**
         * Timestamp when the session first became `active`, or null if it never became active. This
         * remains positive admission evidence after terminal transitions.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun joinedAt(): Optional<OffsetDateTime> = joinedAt.getOptional("joined_at")

        /**
         * The meeting URL the bot joins.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun meetingUrl(): String = meetingUrl.getRequired("meeting_url")

        /**
         * Join and leave events in the order they happened. Speech and chat events are not
         * included; read them from the events operation.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun participantEvents(): List<ParticipantEvent> =
            participantEvents.getRequired("participant_events")

        /**
         * One entry per participant ID.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun participants(): List<Participant> = participants.getRequired("participants")

        /**
         * Detected meeting platform.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun platform(): Platform = platform.getRequired("platform")

        /**
         * The meeting session this data belongs to.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun sessionId(): String = sessionId.getRequired("session_id")

        /**
         * Session lifecycle status, as on the retrieve operation.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun status(): Status = status.getRequired("status")

        /**
         * Meeting title, or null when none is known. A title read from the meeting is stored
         * shortly after the bot joins, so it can be null on earlier reads.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun title(): Optional<String> = title.getOptional("title")

        /**
         * Where `title` came from. `calendar` is the title of the calendar event the session was
         * scheduled from. `meeting` is the title the meeting showed the bot after it joined, which
         * can be a generic platform title. Null when `title` is null.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun titleSource(): Optional<TitleSource> = titleSource.getOptional("title_source")

        /**
         * Returns the raw JSON value of [counts].
         *
         * Unlike [counts], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("counts") @ExcludeMissing fun _counts(): JsonField<Counts> = counts

        /**
         * Returns the raw JSON value of [endedAt].
         *
         * Unlike [endedAt], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("ended_at")
        @ExcludeMissing
        fun _endedAt(): JsonField<OffsetDateTime> = endedAt

        /**
         * Returns the raw JSON value of [joinedAt].
         *
         * Unlike [joinedAt], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("joined_at")
        @ExcludeMissing
        fun _joinedAt(): JsonField<OffsetDateTime> = joinedAt

        /**
         * Returns the raw JSON value of [meetingUrl].
         *
         * Unlike [meetingUrl], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("meeting_url")
        @ExcludeMissing
        fun _meetingUrl(): JsonField<String> = meetingUrl

        /**
         * Returns the raw JSON value of [participantEvents].
         *
         * Unlike [participantEvents], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("participant_events")
        @ExcludeMissing
        fun _participantEvents(): JsonField<List<ParticipantEvent>> = participantEvents

        /**
         * Returns the raw JSON value of [participants].
         *
         * Unlike [participants], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("participants")
        @ExcludeMissing
        fun _participants(): JsonField<List<Participant>> = participants

        /**
         * Returns the raw JSON value of [platform].
         *
         * Unlike [platform], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("platform") @ExcludeMissing fun _platform(): JsonField<Platform> = platform

        /**
         * Returns the raw JSON value of [sessionId].
         *
         * Unlike [sessionId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("session_id") @ExcludeMissing fun _sessionId(): JsonField<String> = sessionId

        /**
         * Returns the raw JSON value of [status].
         *
         * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("status") @ExcludeMissing fun _status(): JsonField<Status> = status

        /**
         * Returns the raw JSON value of [title].
         *
         * Unlike [title], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("title") @ExcludeMissing fun _title(): JsonField<String> = title

        /**
         * Returns the raw JSON value of [titleSource].
         *
         * Unlike [titleSource], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("title_source")
        @ExcludeMissing
        fun _titleSource(): JsonField<TitleSource> = titleSource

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
             * Returns a mutable builder for constructing an instance of [Data].
             *
             * The following fields are required:
             * ```java
             * .counts()
             * .endedAt()
             * .joinedAt()
             * .meetingUrl()
             * .participantEvents()
             * .participants()
             * .platform()
             * .sessionId()
             * .status()
             * .title()
             * .titleSource()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Data]. */
        class Builder internal constructor() {

            private var counts: JsonField<Counts>? = null
            private var endedAt: JsonField<OffsetDateTime>? = null
            private var joinedAt: JsonField<OffsetDateTime>? = null
            private var meetingUrl: JsonField<String>? = null
            private var participantEvents: JsonField<MutableList<ParticipantEvent>>? = null
            private var participants: JsonField<MutableList<Participant>>? = null
            private var platform: JsonField<Platform>? = null
            private var sessionId: JsonField<String>? = null
            private var status: JsonField<Status>? = null
            private var title: JsonField<String>? = null
            private var titleSource: JsonField<TitleSource>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(data: Data) = apply {
                counts = data.counts
                endedAt = data.endedAt
                joinedAt = data.joinedAt
                meetingUrl = data.meetingUrl
                participantEvents = data.participantEvents.map { it.toMutableList() }
                participants = data.participants.map { it.toMutableList() }
                platform = data.platform
                sessionId = data.sessionId
                status = data.status
                title = data.title
                titleSource = data.titleSource
                additionalProperties = data.additionalProperties.toMutableMap()
            }

            fun counts(counts: Counts) = counts(JsonField.of(counts))

            /**
             * Sets [Builder.counts] to an arbitrary JSON value.
             *
             * You should usually call [Builder.counts] with a well-typed [Counts] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun counts(counts: JsonField<Counts>) = apply { this.counts = counts }

            /** Timestamp when the session ended, or null if ongoing. */
            fun endedAt(endedAt: OffsetDateTime?) = endedAt(JsonField.ofNullable(endedAt))

            /** Alias for calling [Builder.endedAt] with `endedAt.orElse(null)`. */
            fun endedAt(endedAt: Optional<OffsetDateTime>) = endedAt(endedAt.getOrNull())

            /**
             * Sets [Builder.endedAt] to an arbitrary JSON value.
             *
             * You should usually call [Builder.endedAt] with a well-typed [OffsetDateTime] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun endedAt(endedAt: JsonField<OffsetDateTime>) = apply { this.endedAt = endedAt }

            /**
             * Timestamp when the session first became `active`, or null if it never became active.
             * This remains positive admission evidence after terminal transitions.
             */
            fun joinedAt(joinedAt: OffsetDateTime?) = joinedAt(JsonField.ofNullable(joinedAt))

            /** Alias for calling [Builder.joinedAt] with `joinedAt.orElse(null)`. */
            fun joinedAt(joinedAt: Optional<OffsetDateTime>) = joinedAt(joinedAt.getOrNull())

            /**
             * Sets [Builder.joinedAt] to an arbitrary JSON value.
             *
             * You should usually call [Builder.joinedAt] with a well-typed [OffsetDateTime] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun joinedAt(joinedAt: JsonField<OffsetDateTime>) = apply { this.joinedAt = joinedAt }

            /** The meeting URL the bot joins. */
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
             * Join and leave events in the order they happened. Speech and chat events are not
             * included; read them from the events operation.
             */
            fun participantEvents(participantEvents: List<ParticipantEvent>) =
                participantEvents(JsonField.of(participantEvents))

            /**
             * Sets [Builder.participantEvents] to an arbitrary JSON value.
             *
             * You should usually call [Builder.participantEvents] with a well-typed
             * `List<ParticipantEvent>` value instead. This method is primarily for setting the
             * field to an undocumented or not yet supported value.
             */
            fun participantEvents(participantEvents: JsonField<List<ParticipantEvent>>) = apply {
                this.participantEvents = participantEvents.map { it.toMutableList() }
            }

            /**
             * Adds a single [ParticipantEvent] to [participantEvents].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addParticipantEvent(participantEvent: ParticipantEvent) = apply {
                participantEvents =
                    (participantEvents ?: JsonField.of(mutableListOf())).also {
                        checkKnown("participantEvents", it).add(participantEvent)
                    }
            }

            /** One entry per participant ID. */
            fun participants(participants: List<Participant>) =
                participants(JsonField.of(participants))

            /**
             * Sets [Builder.participants] to an arbitrary JSON value.
             *
             * You should usually call [Builder.participants] with a well-typed `List<Participant>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun participants(participants: JsonField<List<Participant>>) = apply {
                this.participants = participants.map { it.toMutableList() }
            }

            /**
             * Adds a single [Participant] to [participants].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addParticipant(participant: Participant) = apply {
                participants =
                    (participants ?: JsonField.of(mutableListOf())).also {
                        checkKnown("participants", it).add(participant)
                    }
            }

            /** Detected meeting platform. */
            fun platform(platform: Platform) = platform(JsonField.of(platform))

            /**
             * Sets [Builder.platform] to an arbitrary JSON value.
             *
             * You should usually call [Builder.platform] with a well-typed [Platform] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun platform(platform: JsonField<Platform>) = apply { this.platform = platform }

            /** The meeting session this data belongs to. */
            fun sessionId(sessionId: String) = sessionId(JsonField.of(sessionId))

            /**
             * Sets [Builder.sessionId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.sessionId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun sessionId(sessionId: JsonField<String>) = apply { this.sessionId = sessionId }

            /** Session lifecycle status, as on the retrieve operation. */
            fun status(status: Status) = status(JsonField.of(status))

            /**
             * Sets [Builder.status] to an arbitrary JSON value.
             *
             * You should usually call [Builder.status] with a well-typed [Status] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun status(status: JsonField<Status>) = apply { this.status = status }

            /**
             * Meeting title, or null when none is known. A title read from the meeting is stored
             * shortly after the bot joins, so it can be null on earlier reads.
             */
            fun title(title: String?) = title(JsonField.ofNullable(title))

            /** Alias for calling [Builder.title] with `title.orElse(null)`. */
            fun title(title: Optional<String>) = title(title.getOrNull())

            /**
             * Sets [Builder.title] to an arbitrary JSON value.
             *
             * You should usually call [Builder.title] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun title(title: JsonField<String>) = apply { this.title = title }

            /**
             * Where `title` came from. `calendar` is the title of the calendar event the session
             * was scheduled from. `meeting` is the title the meeting showed the bot after it
             * joined, which can be a generic platform title. Null when `title` is null.
             */
            fun titleSource(titleSource: TitleSource?) =
                titleSource(JsonField.ofNullable(titleSource))

            /** Alias for calling [Builder.titleSource] with `titleSource.orElse(null)`. */
            fun titleSource(titleSource: Optional<TitleSource>) =
                titleSource(titleSource.getOrNull())

            /**
             * Sets [Builder.titleSource] to an arbitrary JSON value.
             *
             * You should usually call [Builder.titleSource] with a well-typed [TitleSource] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun titleSource(titleSource: JsonField<TitleSource>) = apply {
                this.titleSource = titleSource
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
             * Returns an immutable instance of [Data].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .counts()
             * .endedAt()
             * .joinedAt()
             * .meetingUrl()
             * .participantEvents()
             * .participants()
             * .platform()
             * .sessionId()
             * .status()
             * .title()
             * .titleSource()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Data =
                Data(
                    checkRequired("counts", counts),
                    checkRequired("endedAt", endedAt),
                    checkRequired("joinedAt", joinedAt),
                    checkRequired("meetingUrl", meetingUrl),
                    checkRequired("participantEvents", participantEvents).map { it.toImmutable() },
                    checkRequired("participants", participants).map { it.toImmutable() },
                    checkRequired("platform", platform),
                    checkRequired("sessionId", sessionId),
                    checkRequired("status", status),
                    checkRequired("title", title),
                    checkRequired("titleSource", titleSource),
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
        fun validate(): Data = apply {
            if (validated) {
                return@apply
            }

            counts().validate()
            endedAt()
            joinedAt()
            meetingUrl()
            participantEvents().forEach { it.validate() }
            participants().forEach { it.validate() }
            platform().validate()
            sessionId()
            status().validate()
            title()
            titleSource().ifPresent { it.validate() }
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
            (counts.asKnown().getOrNull()?.validity() ?: 0) +
                (if (endedAt.asKnown().isPresent) 1 else 0) +
                (if (joinedAt.asKnown().isPresent) 1 else 0) +
                (if (meetingUrl.asKnown().isPresent) 1 else 0) +
                (participantEvents.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (participants.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (platform.asKnown().getOrNull()?.validity() ?: 0) +
                (if (sessionId.asKnown().isPresent) 1 else 0) +
                (status.asKnown().getOrNull()?.validity() ?: 0) +
                (if (title.asKnown().isPresent) 1 else 0) +
                (titleSource.asKnown().getOrNull()?.validity() ?: 0)

        class Counts
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val chatMessages: JsonField<Long>,
            private val participants: JsonField<Long>,
            private val peak: JsonField<Long>,
            private val present: JsonField<Long>,
            private val truncated: JsonField<Boolean>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("chat_messages")
                @ExcludeMissing
                chatMessages: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("participants")
                @ExcludeMissing
                participants: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("peak") @ExcludeMissing peak: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("present")
                @ExcludeMissing
                present: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("truncated")
                @ExcludeMissing
                truncated: JsonField<Boolean> = JsonMissing.of(),
            ) : this(chatMessages, participants, peak, present, truncated, mutableMapOf())

            /**
             * Chat messages posted by participants.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun chatMessages(): Long = chatMessages.getRequired("chat_messages")

            /**
             * Number of entries in `participants`.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun participants(): Long = participants.getRequired("participants")

            /**
             * Highest number of participants present at the same time.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun peak(): Long = peak.getRequired("peak")

            /**
             * Participants currently in the meeting. 0 once the session has ended.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun present(): Long = present.getRequired("present")

            /**
             * True when the session has more than 50,000 participant and chat events and the
             * response is built from the first 50,000.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun truncated(): Boolean = truncated.getRequired("truncated")

            /**
             * Returns the raw JSON value of [chatMessages].
             *
             * Unlike [chatMessages], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("chat_messages")
            @ExcludeMissing
            fun _chatMessages(): JsonField<Long> = chatMessages

            /**
             * Returns the raw JSON value of [participants].
             *
             * Unlike [participants], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("participants")
            @ExcludeMissing
            fun _participants(): JsonField<Long> = participants

            /**
             * Returns the raw JSON value of [peak].
             *
             * Unlike [peak], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("peak") @ExcludeMissing fun _peak(): JsonField<Long> = peak

            /**
             * Returns the raw JSON value of [present].
             *
             * Unlike [present], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("present") @ExcludeMissing fun _present(): JsonField<Long> = present

            /**
             * Returns the raw JSON value of [truncated].
             *
             * Unlike [truncated], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("truncated")
            @ExcludeMissing
            fun _truncated(): JsonField<Boolean> = truncated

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
                 * Returns a mutable builder for constructing an instance of [Counts].
                 *
                 * The following fields are required:
                 * ```java
                 * .chatMessages()
                 * .participants()
                 * .peak()
                 * .present()
                 * .truncated()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Counts]. */
            class Builder internal constructor() {

                private var chatMessages: JsonField<Long>? = null
                private var participants: JsonField<Long>? = null
                private var peak: JsonField<Long>? = null
                private var present: JsonField<Long>? = null
                private var truncated: JsonField<Boolean>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(counts: Counts) = apply {
                    chatMessages = counts.chatMessages
                    participants = counts.participants
                    peak = counts.peak
                    present = counts.present
                    truncated = counts.truncated
                    additionalProperties = counts.additionalProperties.toMutableMap()
                }

                /** Chat messages posted by participants. */
                fun chatMessages(chatMessages: Long) = chatMessages(JsonField.of(chatMessages))

                /**
                 * Sets [Builder.chatMessages] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.chatMessages] with a well-typed [Long] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun chatMessages(chatMessages: JsonField<Long>) = apply {
                    this.chatMessages = chatMessages
                }

                /** Number of entries in `participants`. */
                fun participants(participants: Long) = participants(JsonField.of(participants))

                /**
                 * Sets [Builder.participants] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.participants] with a well-typed [Long] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun participants(participants: JsonField<Long>) = apply {
                    this.participants = participants
                }

                /** Highest number of participants present at the same time. */
                fun peak(peak: Long) = peak(JsonField.of(peak))

                /**
                 * Sets [Builder.peak] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.peak] with a well-typed [Long] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun peak(peak: JsonField<Long>) = apply { this.peak = peak }

                /** Participants currently in the meeting. 0 once the session has ended. */
                fun present(present: Long) = present(JsonField.of(present))

                /**
                 * Sets [Builder.present] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.present] with a well-typed [Long] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun present(present: JsonField<Long>) = apply { this.present = present }

                /**
                 * True when the session has more than 50,000 participant and chat events and the
                 * response is built from the first 50,000.
                 */
                fun truncated(truncated: Boolean) = truncated(JsonField.of(truncated))

                /**
                 * Sets [Builder.truncated] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.truncated] with a well-typed [Boolean] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun truncated(truncated: JsonField<Boolean>) = apply { this.truncated = truncated }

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
                 * Returns an immutable instance of [Counts].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .chatMessages()
                 * .participants()
                 * .peak()
                 * .present()
                 * .truncated()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Counts =
                    Counts(
                        checkRequired("chatMessages", chatMessages),
                        checkRequired("participants", participants),
                        checkRequired("peak", peak),
                        checkRequired("present", present),
                        checkRequired("truncated", truncated),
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
            fun validate(): Counts = apply {
                if (validated) {
                    return@apply
                }

                chatMessages()
                participants()
                peak()
                present()
                truncated()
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
                (if (chatMessages.asKnown().isPresent) 1 else 0) +
                    (if (participants.asKnown().isPresent) 1 else 0) +
                    (if (peak.asKnown().isPresent) 1 else 0) +
                    (if (present.asKnown().isPresent) 1 else 0) +
                    (if (truncated.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Counts &&
                    chatMessages == other.chatMessages &&
                    participants == other.participants &&
                    peak == other.peak &&
                    present == other.present &&
                    truncated == other.truncated &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    chatMessages,
                    participants,
                    peak,
                    present,
                    truncated,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Counts{chatMessages=$chatMessages, participants=$participants, peak=$peak, present=$present, truncated=$truncated, additionalProperties=$additionalProperties}"
        }

        /** A participant joining or leaving the meeting. */
        class ParticipantEvent
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val isHost: JsonField<Boolean>,
            private val name: JsonField<String>,
            private val occurredAt: JsonField<OffsetDateTime>,
            private val participantId: JsonField<String>,
            private val relativeTs: JsonField<Double>,
            private val type: JsonField<Type>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("is_host")
                @ExcludeMissing
                isHost: JsonField<Boolean> = JsonMissing.of(),
                @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
                @JsonProperty("occurred_at")
                @ExcludeMissing
                occurredAt: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("participant_id")
                @ExcludeMissing
                participantId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("relative_ts")
                @ExcludeMissing
                relativeTs: JsonField<Double> = JsonMissing.of(),
                @JsonProperty("type") @ExcludeMissing type: JsonField<Type> = JsonMissing.of(),
            ) : this(isHost, name, occurredAt, participantId, relativeTs, type, mutableMapOf())

            /**
             * Host status at the time of the event.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun isHost(): Boolean = isHost.getRequired("is_host")

            /**
             * Display name at the time of the event.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun name(): Optional<String> = name.getOptional("name")

            /**
             * When the event happened.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun occurredAt(): OffsetDateTime = occurredAt.getRequired("occurred_at")

            /**
             * Matches `participants[].id`.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun participantId(): String = participantId.getRequired("participant_id")

            /**
             * Seconds from meeting start, or null when unavailable.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun relativeTs(): Optional<Double> = relativeTs.getOptional("relative_ts")

            /**
             * Whether the participant joined or left.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun type(): Type = type.getRequired("type")

            /**
             * Returns the raw JSON value of [isHost].
             *
             * Unlike [isHost], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("is_host") @ExcludeMissing fun _isHost(): JsonField<Boolean> = isHost

            /**
             * Returns the raw JSON value of [name].
             *
             * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

            /**
             * Returns the raw JSON value of [occurredAt].
             *
             * Unlike [occurredAt], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("occurred_at")
            @ExcludeMissing
            fun _occurredAt(): JsonField<OffsetDateTime> = occurredAt

            /**
             * Returns the raw JSON value of [participantId].
             *
             * Unlike [participantId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("participant_id")
            @ExcludeMissing
            fun _participantId(): JsonField<String> = participantId

            /**
             * Returns the raw JSON value of [relativeTs].
             *
             * Unlike [relativeTs], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("relative_ts")
            @ExcludeMissing
            fun _relativeTs(): JsonField<Double> = relativeTs

            /**
             * Returns the raw JSON value of [type].
             *
             * Unlike [type], this method doesn't throw if the JSON field has an unexpected type.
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
                 * Returns a mutable builder for constructing an instance of [ParticipantEvent].
                 *
                 * The following fields are required:
                 * ```java
                 * .isHost()
                 * .name()
                 * .occurredAt()
                 * .participantId()
                 * .relativeTs()
                 * .type()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [ParticipantEvent]. */
            class Builder internal constructor() {

                private var isHost: JsonField<Boolean>? = null
                private var name: JsonField<String>? = null
                private var occurredAt: JsonField<OffsetDateTime>? = null
                private var participantId: JsonField<String>? = null
                private var relativeTs: JsonField<Double>? = null
                private var type: JsonField<Type>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(participantEvent: ParticipantEvent) = apply {
                    isHost = participantEvent.isHost
                    name = participantEvent.name
                    occurredAt = participantEvent.occurredAt
                    participantId = participantEvent.participantId
                    relativeTs = participantEvent.relativeTs
                    type = participantEvent.type
                    additionalProperties = participantEvent.additionalProperties.toMutableMap()
                }

                /** Host status at the time of the event. */
                fun isHost(isHost: Boolean) = isHost(JsonField.of(isHost))

                /**
                 * Sets [Builder.isHost] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.isHost] with a well-typed [Boolean] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun isHost(isHost: JsonField<Boolean>) = apply { this.isHost = isHost }

                /** Display name at the time of the event. */
                fun name(name: String?) = name(JsonField.ofNullable(name))

                /** Alias for calling [Builder.name] with `name.orElse(null)`. */
                fun name(name: Optional<String>) = name(name.getOrNull())

                /**
                 * Sets [Builder.name] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.name] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun name(name: JsonField<String>) = apply { this.name = name }

                /** When the event happened. */
                fun occurredAt(occurredAt: OffsetDateTime) = occurredAt(JsonField.of(occurredAt))

                /**
                 * Sets [Builder.occurredAt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.occurredAt] with a well-typed [OffsetDateTime]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun occurredAt(occurredAt: JsonField<OffsetDateTime>) = apply {
                    this.occurredAt = occurredAt
                }

                /** Matches `participants[].id`. */
                fun participantId(participantId: String) =
                    participantId(JsonField.of(participantId))

                /**
                 * Sets [Builder.participantId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.participantId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun participantId(participantId: JsonField<String>) = apply {
                    this.participantId = participantId
                }

                /** Seconds from meeting start, or null when unavailable. */
                fun relativeTs(relativeTs: Double?) = relativeTs(JsonField.ofNullable(relativeTs))

                /**
                 * Alias for [Builder.relativeTs].
                 *
                 * This unboxed primitive overload exists for backwards compatibility.
                 */
                fun relativeTs(relativeTs: Double) = relativeTs(relativeTs as Double?)

                /** Alias for calling [Builder.relativeTs] with `relativeTs.orElse(null)`. */
                fun relativeTs(relativeTs: Optional<Double>) = relativeTs(relativeTs.getOrNull())

                /**
                 * Sets [Builder.relativeTs] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.relativeTs] with a well-typed [Double] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun relativeTs(relativeTs: JsonField<Double>) = apply {
                    this.relativeTs = relativeTs
                }

                /** Whether the participant joined or left. */
                fun type(type: Type) = type(JsonField.of(type))

                /**
                 * Sets [Builder.type] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.type] with a well-typed [Type] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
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
                 * Returns an immutable instance of [ParticipantEvent].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .isHost()
                 * .name()
                 * .occurredAt()
                 * .participantId()
                 * .relativeTs()
                 * .type()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): ParticipantEvent =
                    ParticipantEvent(
                        checkRequired("isHost", isHost),
                        checkRequired("name", name),
                        checkRequired("occurredAt", occurredAt),
                        checkRequired("participantId", participantId),
                        checkRequired("relativeTs", relativeTs),
                        checkRequired("type", type),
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
            fun validate(): ParticipantEvent = apply {
                if (validated) {
                    return@apply
                }

                isHost()
                name()
                occurredAt()
                participantId()
                relativeTs()
                type().validate()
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
                (if (isHost.asKnown().isPresent) 1 else 0) +
                    (if (name.asKnown().isPresent) 1 else 0) +
                    (if (occurredAt.asKnown().isPresent) 1 else 0) +
                    (if (participantId.asKnown().isPresent) 1 else 0) +
                    (if (relativeTs.asKnown().isPresent) 1 else 0) +
                    (type.asKnown().getOrNull()?.validity() ?: 0)

            /** Whether the participant joined or left. */
            class Type @JsonCreator private constructor(private val value: JsonField<String>) :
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

                    @JvmField val JOIN = of("join")

                    @JvmField val LEAVE = of("leave")

                    @JvmStatic fun of(value: String) = Type(JsonField.of(value))
                }

                /** An enum containing [Type]'s known values. */
                enum class Known {
                    JOIN,
                    LEAVE,
                }

                /**
                 * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
                 *
                 * An instance of [Type] can contain an unknown value in a couple of cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    JOIN,
                    LEAVE,
                    /**
                     * An enum member indicating that [Type] was instantiated with an unknown value.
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
                        JOIN -> Value.JOIN
                        LEAVE -> Value.LEAVE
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
                        JOIN -> Known.JOIN
                        LEAVE -> Known.LEAVE
                        else -> throw TelnyxInvalidDataException("Unknown Type: $value")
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

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is ParticipantEvent &&
                    isHost == other.isHost &&
                    name == other.name &&
                    occurredAt == other.occurredAt &&
                    participantId == other.participantId &&
                    relativeTs == other.relativeTs &&
                    type == other.type &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    isHost,
                    name,
                    occurredAt,
                    participantId,
                    relativeTs,
                    type,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "ParticipantEvent{isHost=$isHost, name=$name, occurredAt=$occurredAt, participantId=$participantId, relativeTs=$relativeTs, type=$type, additionalProperties=$additionalProperties}"
        }

        /** One participant connection seen in the meeting. The bot itself is not listed. */
        class Participant
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val id: JsonField<String>,
            private val email: JsonField<String>,
            private val firstJoinedAt: JsonField<OffsetDateTime>,
            private val isHost: JsonField<Boolean>,
            private val lastLeftAt: JsonField<OffsetDateTime>,
            private val name: JsonField<String>,
            private val status: JsonField<Status>,
            private val talkTimeSeconds: JsonField<Long>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
                @JsonProperty("email") @ExcludeMissing email: JsonField<String> = JsonMissing.of(),
                @JsonProperty("first_joined_at")
                @ExcludeMissing
                firstJoinedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("is_host")
                @ExcludeMissing
                isHost: JsonField<Boolean> = JsonMissing.of(),
                @JsonProperty("last_left_at")
                @ExcludeMissing
                lastLeftAt: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
                @JsonProperty("status")
                @ExcludeMissing
                status: JsonField<Status> = JsonMissing.of(),
                @JsonProperty("talk_time_seconds")
                @ExcludeMissing
                talkTimeSeconds: JsonField<Long> = JsonMissing.of(),
            ) : this(
                id,
                email,
                firstJoinedAt,
                isHost,
                lastLeftAt,
                name,
                status,
                talkTimeSeconds,
                mutableMapOf(),
            )

            /**
             * The meeting platform's ID for this participant connection. Stable while the
             * participant stays connected; a participant who leaves and rejoins can receive a new
             * ID and then appears as a second entry. The same value is used as `participant_id` on
             * participant events and transcript segments.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun id(): String = id.getRequired("id")

            /**
             * Email of the calendar invitee whose display name matches this participant. Filled
             * only for a session scheduled from a connected calendar, when the name matches exactly
             * one invitee or the organizer, and only for the user who owns that calendar
             * connection. Otherwise null. The match is by display name and is not verified by the
             * meeting platform.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun email(): Optional<String> = email.getOptional("email")

            /**
             * When the participant was first seen joining. Null when the join was not observed and
             * the participant was only seen speaking or chatting.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun firstJoinedAt(): Optional<OffsetDateTime> =
                firstJoinedAt.getOptional("first_joined_at")

            /**
             * Whether the participant was a host, using the most recent value seen.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun isHost(): Boolean = isHost.getRequired("is_host")

            /**
             * When the participant was last seen leaving. Null when no leave was observed, which is
             * always the case for `present_at_end`.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun lastLeftAt(): Optional<OffsetDateTime> = lastLeftAt.getOptional("last_left_at")

            /**
             * Display name shown in the meeting, using the most recent value seen. Not a verified
             * identity.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun name(): Optional<String> = name.getOptional("name")

            /**
             * `present`: the session is live and the participant is in the meeting. `left`: a leave
             * was observed. `present_at_end`: the session ended while the participant was still in
             * the meeting, so no leave was observed.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun status(): Status = status.getRequired("status")

            /**
             * Approximate total speaking time, from speech start and stop detection.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun talkTimeSeconds(): Long = talkTimeSeconds.getRequired("talk_time_seconds")

            /**
             * Returns the raw JSON value of [id].
             *
             * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

            /**
             * Returns the raw JSON value of [email].
             *
             * Unlike [email], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("email") @ExcludeMissing fun _email(): JsonField<String> = email

            /**
             * Returns the raw JSON value of [firstJoinedAt].
             *
             * Unlike [firstJoinedAt], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("first_joined_at")
            @ExcludeMissing
            fun _firstJoinedAt(): JsonField<OffsetDateTime> = firstJoinedAt

            /**
             * Returns the raw JSON value of [isHost].
             *
             * Unlike [isHost], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("is_host") @ExcludeMissing fun _isHost(): JsonField<Boolean> = isHost

            /**
             * Returns the raw JSON value of [lastLeftAt].
             *
             * Unlike [lastLeftAt], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("last_left_at")
            @ExcludeMissing
            fun _lastLeftAt(): JsonField<OffsetDateTime> = lastLeftAt

            /**
             * Returns the raw JSON value of [name].
             *
             * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

            /**
             * Returns the raw JSON value of [status].
             *
             * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("status") @ExcludeMissing fun _status(): JsonField<Status> = status

            /**
             * Returns the raw JSON value of [talkTimeSeconds].
             *
             * Unlike [talkTimeSeconds], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("talk_time_seconds")
            @ExcludeMissing
            fun _talkTimeSeconds(): JsonField<Long> = talkTimeSeconds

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
                 * Returns a mutable builder for constructing an instance of [Participant].
                 *
                 * The following fields are required:
                 * ```java
                 * .id()
                 * .email()
                 * .firstJoinedAt()
                 * .isHost()
                 * .lastLeftAt()
                 * .name()
                 * .status()
                 * .talkTimeSeconds()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Participant]. */
            class Builder internal constructor() {

                private var id: JsonField<String>? = null
                private var email: JsonField<String>? = null
                private var firstJoinedAt: JsonField<OffsetDateTime>? = null
                private var isHost: JsonField<Boolean>? = null
                private var lastLeftAt: JsonField<OffsetDateTime>? = null
                private var name: JsonField<String>? = null
                private var status: JsonField<Status>? = null
                private var talkTimeSeconds: JsonField<Long>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(participant: Participant) = apply {
                    id = participant.id
                    email = participant.email
                    firstJoinedAt = participant.firstJoinedAt
                    isHost = participant.isHost
                    lastLeftAt = participant.lastLeftAt
                    name = participant.name
                    status = participant.status
                    talkTimeSeconds = participant.talkTimeSeconds
                    additionalProperties = participant.additionalProperties.toMutableMap()
                }

                /**
                 * The meeting platform's ID for this participant connection. Stable while the
                 * participant stays connected; a participant who leaves and rejoins can receive a
                 * new ID and then appears as a second entry. The same value is used as
                 * `participant_id` on participant events and transcript segments.
                 */
                fun id(id: String) = id(JsonField.of(id))

                /**
                 * Sets [Builder.id] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.id] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun id(id: JsonField<String>) = apply { this.id = id }

                /**
                 * Email of the calendar invitee whose display name matches this participant. Filled
                 * only for a session scheduled from a connected calendar, when the name matches
                 * exactly one invitee or the organizer, and only for the user who owns that
                 * calendar connection. Otherwise null. The match is by display name and is not
                 * verified by the meeting platform.
                 */
                fun email(email: String?) = email(JsonField.ofNullable(email))

                /** Alias for calling [Builder.email] with `email.orElse(null)`. */
                fun email(email: Optional<String>) = email(email.getOrNull())

                /**
                 * Sets [Builder.email] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.email] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun email(email: JsonField<String>) = apply { this.email = email }

                /**
                 * When the participant was first seen joining. Null when the join was not observed
                 * and the participant was only seen speaking or chatting.
                 */
                fun firstJoinedAt(firstJoinedAt: OffsetDateTime?) =
                    firstJoinedAt(JsonField.ofNullable(firstJoinedAt))

                /** Alias for calling [Builder.firstJoinedAt] with `firstJoinedAt.orElse(null)`. */
                fun firstJoinedAt(firstJoinedAt: Optional<OffsetDateTime>) =
                    firstJoinedAt(firstJoinedAt.getOrNull())

                /**
                 * Sets [Builder.firstJoinedAt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.firstJoinedAt] with a well-typed
                 * [OffsetDateTime] value instead. This method is primarily for setting the field to
                 * an undocumented or not yet supported value.
                 */
                fun firstJoinedAt(firstJoinedAt: JsonField<OffsetDateTime>) = apply {
                    this.firstJoinedAt = firstJoinedAt
                }

                /** Whether the participant was a host, using the most recent value seen. */
                fun isHost(isHost: Boolean) = isHost(JsonField.of(isHost))

                /**
                 * Sets [Builder.isHost] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.isHost] with a well-typed [Boolean] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun isHost(isHost: JsonField<Boolean>) = apply { this.isHost = isHost }

                /**
                 * When the participant was last seen leaving. Null when no leave was observed,
                 * which is always the case for `present_at_end`.
                 */
                fun lastLeftAt(lastLeftAt: OffsetDateTime?) =
                    lastLeftAt(JsonField.ofNullable(lastLeftAt))

                /** Alias for calling [Builder.lastLeftAt] with `lastLeftAt.orElse(null)`. */
                fun lastLeftAt(lastLeftAt: Optional<OffsetDateTime>) =
                    lastLeftAt(lastLeftAt.getOrNull())

                /**
                 * Sets [Builder.lastLeftAt] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.lastLeftAt] with a well-typed [OffsetDateTime]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun lastLeftAt(lastLeftAt: JsonField<OffsetDateTime>) = apply {
                    this.lastLeftAt = lastLeftAt
                }

                /**
                 * Display name shown in the meeting, using the most recent value seen. Not a
                 * verified identity.
                 */
                fun name(name: String?) = name(JsonField.ofNullable(name))

                /** Alias for calling [Builder.name] with `name.orElse(null)`. */
                fun name(name: Optional<String>) = name(name.getOrNull())

                /**
                 * Sets [Builder.name] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.name] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun name(name: JsonField<String>) = apply { this.name = name }

                /**
                 * `present`: the session is live and the participant is in the meeting. `left`: a
                 * leave was observed. `present_at_end`: the session ended while the participant was
                 * still in the meeting, so no leave was observed.
                 */
                fun status(status: Status) = status(JsonField.of(status))

                /**
                 * Sets [Builder.status] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.status] with a well-typed [Status] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun status(status: JsonField<Status>) = apply { this.status = status }

                /** Approximate total speaking time, from speech start and stop detection. */
                fun talkTimeSeconds(talkTimeSeconds: Long) =
                    talkTimeSeconds(JsonField.of(talkTimeSeconds))

                /**
                 * Sets [Builder.talkTimeSeconds] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.talkTimeSeconds] with a well-typed [Long] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun talkTimeSeconds(talkTimeSeconds: JsonField<Long>) = apply {
                    this.talkTimeSeconds = talkTimeSeconds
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
                 * Returns an immutable instance of [Participant].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .id()
                 * .email()
                 * .firstJoinedAt()
                 * .isHost()
                 * .lastLeftAt()
                 * .name()
                 * .status()
                 * .talkTimeSeconds()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Participant =
                    Participant(
                        checkRequired("id", id),
                        checkRequired("email", email),
                        checkRequired("firstJoinedAt", firstJoinedAt),
                        checkRequired("isHost", isHost),
                        checkRequired("lastLeftAt", lastLeftAt),
                        checkRequired("name", name),
                        checkRequired("status", status),
                        checkRequired("talkTimeSeconds", talkTimeSeconds),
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
            fun validate(): Participant = apply {
                if (validated) {
                    return@apply
                }

                id()
                email()
                firstJoinedAt()
                isHost()
                lastLeftAt()
                name()
                status().validate()
                talkTimeSeconds()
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
                    (if (email.asKnown().isPresent) 1 else 0) +
                    (if (firstJoinedAt.asKnown().isPresent) 1 else 0) +
                    (if (isHost.asKnown().isPresent) 1 else 0) +
                    (if (lastLeftAt.asKnown().isPresent) 1 else 0) +
                    (if (name.asKnown().isPresent) 1 else 0) +
                    (status.asKnown().getOrNull()?.validity() ?: 0) +
                    (if (talkTimeSeconds.asKnown().isPresent) 1 else 0)

            /**
             * `present`: the session is live and the participant is in the meeting. `left`: a leave
             * was observed. `present_at_end`: the session ended while the participant was still in
             * the meeting, so no leave was observed.
             */
            class Status @JsonCreator private constructor(private val value: JsonField<String>) :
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

                    @JvmField val PRESENT = of("present")

                    @JvmField val LEFT = of("left")

                    @JvmField val PRESENT_AT_END = of("present_at_end")

                    @JvmStatic fun of(value: String) = Status(JsonField.of(value))
                }

                /** An enum containing [Status]'s known values. */
                enum class Known {
                    PRESENT,
                    LEFT,
                    PRESENT_AT_END,
                }

                /**
                 * An enum containing [Status]'s known values, as well as an [_UNKNOWN] member.
                 *
                 * An instance of [Status] can contain an unknown value in a couple of cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    PRESENT,
                    LEFT,
                    PRESENT_AT_END,
                    /**
                     * An enum member indicating that [Status] was instantiated with an unknown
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
                        PRESENT -> Value.PRESENT
                        LEFT -> Value.LEFT
                        PRESENT_AT_END -> Value.PRESENT_AT_END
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
                        PRESENT -> Known.PRESENT
                        LEFT -> Known.LEFT
                        PRESENT_AT_END -> Known.PRESENT_AT_END
                        else -> throw TelnyxInvalidDataException("Unknown Status: $value")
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
                fun validate(): Status = apply {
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

                    return other is Status && value == other.value
                }

                override fun hashCode() = value.hashCode()

                override fun toString() = value.toString()
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Participant &&
                    id == other.id &&
                    email == other.email &&
                    firstJoinedAt == other.firstJoinedAt &&
                    isHost == other.isHost &&
                    lastLeftAt == other.lastLeftAt &&
                    name == other.name &&
                    status == other.status &&
                    talkTimeSeconds == other.talkTimeSeconds &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    id,
                    email,
                    firstJoinedAt,
                    isHost,
                    lastLeftAt,
                    name,
                    status,
                    talkTimeSeconds,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Participant{id=$id, email=$email, firstJoinedAt=$firstJoinedAt, isHost=$isHost, lastLeftAt=$lastLeftAt, name=$name, status=$status, talkTimeSeconds=$talkTimeSeconds, additionalProperties=$additionalProperties}"
        }

        /** Detected meeting platform. */
        class Platform @JsonCreator private constructor(private val value: JsonField<String>) :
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

                @JvmField val ZOOM = of("zoom")

                @JvmField val GOOGLE_MEET = of("google_meet")

                @JvmField val TEAMS = of("teams")

                @JvmField val WEBEX = of("webex")

                @JvmField val UNKNOWN = of("unknown")

                @JvmStatic fun of(value: String) = Platform(JsonField.of(value))
            }

            /** An enum containing [Platform]'s known values. */
            enum class Known {
                ZOOM,
                GOOGLE_MEET,
                TEAMS,
                WEBEX,
                UNKNOWN,
            }

            /**
             * An enum containing [Platform]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [Platform] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                ZOOM,
                GOOGLE_MEET,
                TEAMS,
                WEBEX,
                UNKNOWN,
                /**
                 * An enum member indicating that [Platform] was instantiated with an unknown value.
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
                    ZOOM -> Value.ZOOM
                    GOOGLE_MEET -> Value.GOOGLE_MEET
                    TEAMS -> Value.TEAMS
                    WEBEX -> Value.WEBEX
                    UNKNOWN -> Value.UNKNOWN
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
                    ZOOM -> Known.ZOOM
                    GOOGLE_MEET -> Known.GOOGLE_MEET
                    TEAMS -> Known.TEAMS
                    WEBEX -> Known.WEBEX
                    UNKNOWN -> Known.UNKNOWN
                    else -> throw TelnyxInvalidDataException("Unknown Platform: $value")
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
            fun validate(): Platform = apply {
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

                return other is Platform && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        /** Session lifecycle status, as on the retrieve operation. */
        class Status @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

                @JvmField val SCHEDULED = of("scheduled")

                @JvmField val JOINING = of("joining")

                @JvmField val WAITING_FOR_ADMISSION = of("waiting_for_admission")

                @JvmField val ACTIVE = of("active")

                @JvmField val LEAVING = of("leaving")

                @JvmField val ENDED = of("ended")

                @JvmField val FAILED = of("failed")

                @JvmField val ADMISSION_DENIED = of("admission_denied")

                @JvmStatic fun of(value: String) = Status(JsonField.of(value))
            }

            /** An enum containing [Status]'s known values. */
            enum class Known {
                SCHEDULED,
                JOINING,
                WAITING_FOR_ADMISSION,
                ACTIVE,
                LEAVING,
                ENDED,
                FAILED,
                ADMISSION_DENIED,
            }

            /**
             * An enum containing [Status]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [Status] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                SCHEDULED,
                JOINING,
                WAITING_FOR_ADMISSION,
                ACTIVE,
                LEAVING,
                ENDED,
                FAILED,
                ADMISSION_DENIED,
                /**
                 * An enum member indicating that [Status] was instantiated with an unknown value.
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
                    SCHEDULED -> Value.SCHEDULED
                    JOINING -> Value.JOINING
                    WAITING_FOR_ADMISSION -> Value.WAITING_FOR_ADMISSION
                    ACTIVE -> Value.ACTIVE
                    LEAVING -> Value.LEAVING
                    ENDED -> Value.ENDED
                    FAILED -> Value.FAILED
                    ADMISSION_DENIED -> Value.ADMISSION_DENIED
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
                    SCHEDULED -> Known.SCHEDULED
                    JOINING -> Known.JOINING
                    WAITING_FOR_ADMISSION -> Known.WAITING_FOR_ADMISSION
                    ACTIVE -> Known.ACTIVE
                    LEAVING -> Known.LEAVING
                    ENDED -> Known.ENDED
                    FAILED -> Known.FAILED
                    ADMISSION_DENIED -> Known.ADMISSION_DENIED
                    else -> throw TelnyxInvalidDataException("Unknown Status: $value")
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
            fun validate(): Status = apply {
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

                return other is Status && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        /**
         * Where `title` came from. `calendar` is the title of the calendar event the session was
         * scheduled from. `meeting` is the title the meeting showed the bot after it joined, which
         * can be a generic platform title. Null when `title` is null.
         */
        class TitleSource @JsonCreator private constructor(private val value: JsonField<String>) :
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

                @JvmField val CALENDAR = of("calendar")

                @JvmField val MEETING = of("meeting")

                @JvmStatic fun of(value: String) = TitleSource(JsonField.of(value))
            }

            /** An enum containing [TitleSource]'s known values. */
            enum class Known {
                CALENDAR,
                MEETING,
            }

            /**
             * An enum containing [TitleSource]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [TitleSource] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                CALENDAR,
                MEETING,
                /**
                 * An enum member indicating that [TitleSource] was instantiated with an unknown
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
                    CALENDAR -> Value.CALENDAR
                    MEETING -> Value.MEETING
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
                    CALENDAR -> Known.CALENDAR
                    MEETING -> Known.MEETING
                    else -> throw TelnyxInvalidDataException("Unknown TitleSource: $value")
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
            fun validate(): TitleSource = apply {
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

                return other is TitleSource && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Data &&
                counts == other.counts &&
                endedAt == other.endedAt &&
                joinedAt == other.joinedAt &&
                meetingUrl == other.meetingUrl &&
                participantEvents == other.participantEvents &&
                participants == other.participants &&
                platform == other.platform &&
                sessionId == other.sessionId &&
                status == other.status &&
                title == other.title &&
                titleSource == other.titleSource &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                counts,
                endedAt,
                joinedAt,
                meetingUrl,
                participantEvents,
                participants,
                platform,
                sessionId,
                status,
                title,
                titleSource,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Data{counts=$counts, endedAt=$endedAt, joinedAt=$joinedAt, meetingUrl=$meetingUrl, participantEvents=$participantEvents, participants=$participants, platform=$platform, sessionId=$sessionId, status=$status, title=$title, titleSource=$titleSource, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is MeetingSessionRetrieveMeetingResponse &&
            data == other.data &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(data, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "MeetingSessionRetrieveMeetingResponse{data=$data, additionalProperties=$additionalProperties}"
}
