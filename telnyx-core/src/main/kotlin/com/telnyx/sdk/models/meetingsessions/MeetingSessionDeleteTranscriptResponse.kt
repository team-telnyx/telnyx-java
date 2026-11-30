// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.meetingsessions

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.telnyx.sdk.core.ExcludeMissing
import com.telnyx.sdk.core.JsonField
import com.telnyx.sdk.core.JsonMissing
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.errors.TelnyxInvalidDataException
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import kotlin.jvm.optionals.getOrNull

class MeetingSessionDeleteTranscriptResponse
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
         * [MeetingSessionDeleteTranscriptResponse].
         *
         * The following fields are required:
         * ```java
         * .data()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [MeetingSessionDeleteTranscriptResponse]. */
    class Builder internal constructor() {

        private var data: JsonField<Data>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            meetingSessionDeleteTranscriptResponse: MeetingSessionDeleteTranscriptResponse
        ) = apply {
            data = meetingSessionDeleteTranscriptResponse.data
            additionalProperties =
                meetingSessionDeleteTranscriptResponse.additionalProperties.toMutableMap()
        }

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
         * Returns an immutable instance of [MeetingSessionDeleteTranscriptResponse].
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
        fun build(): MeetingSessionDeleteTranscriptResponse =
            MeetingSessionDeleteTranscriptResponse(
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
    fun validate(): MeetingSessionDeleteTranscriptResponse = apply {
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

    class Data
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val deleted: JsonValue,
        private val meetingSessionId: JsonField<String>,
        private val segmentsDeleted: JsonField<Long>,
        private val transcriptDeletedAt: JsonField<OffsetDateTime>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("deleted") @ExcludeMissing deleted: JsonValue = JsonMissing.of(),
            @JsonProperty("meeting_session_id")
            @ExcludeMissing
            meetingSessionId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("segments_deleted")
            @ExcludeMissing
            segmentsDeleted: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("transcript_deleted_at")
            @ExcludeMissing
            transcriptDeletedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        ) : this(deleted, meetingSessionId, segmentsDeleted, transcriptDeletedAt, mutableMapOf())

        /**
         * Always true: the session has no stored transcript after this call.
         *
         * Expected to always return the following:
         * ```java
         * JsonValue.from(true)
         * ```
         *
         * However, this method can be useful for debugging and logging (e.g. if the server
         * responded with an unexpected value).
         */
        @JsonProperty("deleted") @ExcludeMissing fun _deleted(): JsonValue = deleted

        /**
         * The account-scoped Meeting Session identifier.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun meetingSessionId(): String = meetingSessionId.getRequired("meeting_session_id")

        /**
         * Transcript segments removed by this call. 0 when the transcript was already deleted or
         * the bot never joined.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun segmentsDeleted(): Long = segmentsDeleted.getRequired("segments_deleted")

        /**
         * When the transcript was deleted. A repeated call returns the original time.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun transcriptDeletedAt(): OffsetDateTime =
            transcriptDeletedAt.getRequired("transcript_deleted_at")

        /**
         * Returns the raw JSON value of [meetingSessionId].
         *
         * Unlike [meetingSessionId], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("meeting_session_id")
        @ExcludeMissing
        fun _meetingSessionId(): JsonField<String> = meetingSessionId

        /**
         * Returns the raw JSON value of [segmentsDeleted].
         *
         * Unlike [segmentsDeleted], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("segments_deleted")
        @ExcludeMissing
        fun _segmentsDeleted(): JsonField<Long> = segmentsDeleted

        /**
         * Returns the raw JSON value of [transcriptDeletedAt].
         *
         * Unlike [transcriptDeletedAt], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("transcript_deleted_at")
        @ExcludeMissing
        fun _transcriptDeletedAt(): JsonField<OffsetDateTime> = transcriptDeletedAt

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
             * .meetingSessionId()
             * .segmentsDeleted()
             * .transcriptDeletedAt()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Data]. */
        class Builder internal constructor() {

            private var deleted: JsonValue = JsonValue.from(true)
            private var meetingSessionId: JsonField<String>? = null
            private var segmentsDeleted: JsonField<Long>? = null
            private var transcriptDeletedAt: JsonField<OffsetDateTime>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(data: Data) = apply {
                deleted = data.deleted
                meetingSessionId = data.meetingSessionId
                segmentsDeleted = data.segmentsDeleted
                transcriptDeletedAt = data.transcriptDeletedAt
                additionalProperties = data.additionalProperties.toMutableMap()
            }

            /**
             * Sets the field to an arbitrary JSON value.
             *
             * It is usually unnecessary to call this method because the field defaults to the
             * following:
             * ```java
             * JsonValue.from(true)
             * ```
             *
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun deleted(deleted: JsonValue) = apply { this.deleted = deleted }

            /** The account-scoped Meeting Session identifier. */
            fun meetingSessionId(meetingSessionId: String) =
                meetingSessionId(JsonField.of(meetingSessionId))

            /**
             * Sets [Builder.meetingSessionId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.meetingSessionId] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun meetingSessionId(meetingSessionId: JsonField<String>) = apply {
                this.meetingSessionId = meetingSessionId
            }

            /**
             * Transcript segments removed by this call. 0 when the transcript was already deleted
             * or the bot never joined.
             */
            fun segmentsDeleted(segmentsDeleted: Long) =
                segmentsDeleted(JsonField.of(segmentsDeleted))

            /**
             * Sets [Builder.segmentsDeleted] to an arbitrary JSON value.
             *
             * You should usually call [Builder.segmentsDeleted] with a well-typed [Long] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun segmentsDeleted(segmentsDeleted: JsonField<Long>) = apply {
                this.segmentsDeleted = segmentsDeleted
            }

            /** When the transcript was deleted. A repeated call returns the original time. */
            fun transcriptDeletedAt(transcriptDeletedAt: OffsetDateTime) =
                transcriptDeletedAt(JsonField.of(transcriptDeletedAt))

            /**
             * Sets [Builder.transcriptDeletedAt] to an arbitrary JSON value.
             *
             * You should usually call [Builder.transcriptDeletedAt] with a well-typed
             * [OffsetDateTime] value instead. This method is primarily for setting the field to an
             * undocumented or not yet supported value.
             */
            fun transcriptDeletedAt(transcriptDeletedAt: JsonField<OffsetDateTime>) = apply {
                this.transcriptDeletedAt = transcriptDeletedAt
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
             * .meetingSessionId()
             * .segmentsDeleted()
             * .transcriptDeletedAt()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Data =
                Data(
                    deleted,
                    checkRequired("meetingSessionId", meetingSessionId),
                    checkRequired("segmentsDeleted", segmentsDeleted),
                    checkRequired("transcriptDeletedAt", transcriptDeletedAt),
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

            _deleted().let {
                if (it != JsonValue.from(true)) {
                    throw TelnyxInvalidDataException("'deleted' is invalid, received $it")
                }
            }
            meetingSessionId()
            segmentsDeleted()
            transcriptDeletedAt()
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
            deleted.let { if (it == JsonValue.from(true)) 1 else 0 } +
                (if (meetingSessionId.asKnown().isPresent) 1 else 0) +
                (if (segmentsDeleted.asKnown().isPresent) 1 else 0) +
                (if (transcriptDeletedAt.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Data &&
                deleted == other.deleted &&
                meetingSessionId == other.meetingSessionId &&
                segmentsDeleted == other.segmentsDeleted &&
                transcriptDeletedAt == other.transcriptDeletedAt &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                deleted,
                meetingSessionId,
                segmentsDeleted,
                transcriptDeletedAt,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Data{deleted=$deleted, meetingSessionId=$meetingSessionId, segmentsDeleted=$segmentsDeleted, transcriptDeletedAt=$transcriptDeletedAt, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is MeetingSessionDeleteTranscriptResponse &&
            data == other.data &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(data, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "MeetingSessionDeleteTranscriptResponse{data=$data, additionalProperties=$additionalProperties}"
}
