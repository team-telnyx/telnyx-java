// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.webhooks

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
import kotlin.jvm.optionals.getOrNull

class RecordingDeletionFailedWebhookEvent
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val data: JsonField<Data>,
    private val event: JsonField<Event>,
    private val occurredAt: JsonField<OffsetDateTime>,
    private val version: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("data") @ExcludeMissing data: JsonField<Data> = JsonMissing.of(),
        @JsonProperty("event") @ExcludeMissing event: JsonField<Event> = JsonMissing.of(),
        @JsonProperty("occurred_at")
        @ExcludeMissing
        occurredAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("version") @ExcludeMissing version: JsonField<String> = JsonMissing.of(),
    ) : this(id, data, event, occurredAt, version, mutableMapOf())

    /**
     * Unique event id; deduplicate deliveries on it.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun id(): String = id.getRequired("id")

    /**
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun data(): Data = data.getRequired("data")

    /**
     * Event type.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun event(): Event = event.getRequired("event")

    /**
     * When the event occurred.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun occurredAt(): OffsetDateTime = occurredAt.getRequired("occurred_at")

    /**
     * Envelope version.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun version(): String = version.getRequired("version")

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [data].
     *
     * Unlike [data], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("data") @ExcludeMissing fun _data(): JsonField<Data> = data

    /**
     * Returns the raw JSON value of [event].
     *
     * Unlike [event], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("event") @ExcludeMissing fun _event(): JsonField<Event> = event

    /**
     * Returns the raw JSON value of [occurredAt].
     *
     * Unlike [occurredAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("occurred_at")
    @ExcludeMissing
    fun _occurredAt(): JsonField<OffsetDateTime> = occurredAt

    /**
     * Returns the raw JSON value of [version].
     *
     * Unlike [version], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("version") @ExcludeMissing fun _version(): JsonField<String> = version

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
         * [RecordingDeletionFailedWebhookEvent].
         *
         * The following fields are required:
         * ```java
         * .id()
         * .data()
         * .event()
         * .occurredAt()
         * .version()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [RecordingDeletionFailedWebhookEvent]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var data: JsonField<Data>? = null
        private var event: JsonField<Event>? = null
        private var occurredAt: JsonField<OffsetDateTime>? = null
        private var version: JsonField<String>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            recordingDeletionFailedWebhookEvent: RecordingDeletionFailedWebhookEvent
        ) = apply {
            id = recordingDeletionFailedWebhookEvent.id
            data = recordingDeletionFailedWebhookEvent.data
            event = recordingDeletionFailedWebhookEvent.event
            occurredAt = recordingDeletionFailedWebhookEvent.occurredAt
            version = recordingDeletionFailedWebhookEvent.version
            additionalProperties =
                recordingDeletionFailedWebhookEvent.additionalProperties.toMutableMap()
        }

        /** Unique event id; deduplicate deliveries on it. */
        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        fun data(data: Data) = data(JsonField.of(data))

        /**
         * Sets [Builder.data] to an arbitrary JSON value.
         *
         * You should usually call [Builder.data] with a well-typed [Data] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun data(data: JsonField<Data>) = apply { this.data = data }

        /** Event type. */
        fun event(event: Event) = event(JsonField.of(event))

        /**
         * Sets [Builder.event] to an arbitrary JSON value.
         *
         * You should usually call [Builder.event] with a well-typed [Event] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun event(event: JsonField<Event>) = apply { this.event = event }

        /** When the event occurred. */
        fun occurredAt(occurredAt: OffsetDateTime) = occurredAt(JsonField.of(occurredAt))

        /**
         * Sets [Builder.occurredAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.occurredAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun occurredAt(occurredAt: JsonField<OffsetDateTime>) = apply {
            this.occurredAt = occurredAt
        }

        /** Envelope version. */
        fun version(version: String) = version(JsonField.of(version))

        /**
         * Sets [Builder.version] to an arbitrary JSON value.
         *
         * You should usually call [Builder.version] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun version(version: JsonField<String>) = apply { this.version = version }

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
         * Returns an immutable instance of [RecordingDeletionFailedWebhookEvent].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .id()
         * .data()
         * .event()
         * .occurredAt()
         * .version()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): RecordingDeletionFailedWebhookEvent =
            RecordingDeletionFailedWebhookEvent(
                checkRequired("id", id),
                checkRequired("data", data),
                checkRequired("event", event),
                checkRequired("occurredAt", occurredAt),
                checkRequired("version", version),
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
    fun validate(): RecordingDeletionFailedWebhookEvent = apply {
        if (validated) {
            return@apply
        }

        id()
        data().validate()
        event().validate()
        occurredAt()
        version()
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
            (data.asKnown().getOrNull()?.validity() ?: 0) +
            (event.asKnown().getOrNull()?.validity() ?: 0) +
            (if (occurredAt.asKnown().isPresent) 1 else 0) +
            (if (version.asKnown().isPresent) 1 else 0)

    class Data
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val deleteAfter: JsonField<OffsetDateTime>,
        private val failureReason: JsonField<FailureReason>,
        private val reason: JsonValue,
        private val sessionId: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("delete_after")
            @ExcludeMissing
            deleteAfter: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("failure_reason")
            @ExcludeMissing
            failureReason: JsonField<FailureReason> = JsonMissing.of(),
            @JsonProperty("reason") @ExcludeMissing reason: JsonValue = JsonMissing.of(),
            @JsonProperty("session_id")
            @ExcludeMissing
            sessionId: JsonField<String> = JsonMissing.of(),
        ) : this(deleteAfter, failureReason, reason, sessionId, mutableMapOf())

        /**
         * When the recording became due for deletion.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun deleteAfter(): OffsetDateTime = deleteAfter.getRequired("delete_after")

        /**
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun failureReason(): FailureReason = failureReason.getRequired("failure_reason")

        /**
         * Expected to always return the following:
         * ```java
         * JsonValue.from("retention")
         * ```
         *
         * However, this method can be useful for debugging and logging (e.g. if the server
         * responded with an unexpected value).
         */
        @JsonProperty("reason") @ExcludeMissing fun _reason(): JsonValue = reason

        /**
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun sessionId(): String = sessionId.getRequired("session_id")

        /**
         * Returns the raw JSON value of [deleteAfter].
         *
         * Unlike [deleteAfter], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("delete_after")
        @ExcludeMissing
        fun _deleteAfter(): JsonField<OffsetDateTime> = deleteAfter

        /**
         * Returns the raw JSON value of [failureReason].
         *
         * Unlike [failureReason], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("failure_reason")
        @ExcludeMissing
        fun _failureReason(): JsonField<FailureReason> = failureReason

        /**
         * Returns the raw JSON value of [sessionId].
         *
         * Unlike [sessionId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("session_id") @ExcludeMissing fun _sessionId(): JsonField<String> = sessionId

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
             * .deleteAfter()
             * .failureReason()
             * .sessionId()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Data]. */
        class Builder internal constructor() {

            private var deleteAfter: JsonField<OffsetDateTime>? = null
            private var failureReason: JsonField<FailureReason>? = null
            private var reason: JsonValue = JsonValue.from("retention")
            private var sessionId: JsonField<String>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(data: Data) = apply {
                deleteAfter = data.deleteAfter
                failureReason = data.failureReason
                reason = data.reason
                sessionId = data.sessionId
                additionalProperties = data.additionalProperties.toMutableMap()
            }

            /** When the recording became due for deletion. */
            fun deleteAfter(deleteAfter: OffsetDateTime) = deleteAfter(JsonField.of(deleteAfter))

            /**
             * Sets [Builder.deleteAfter] to an arbitrary JSON value.
             *
             * You should usually call [Builder.deleteAfter] with a well-typed [OffsetDateTime]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun deleteAfter(deleteAfter: JsonField<OffsetDateTime>) = apply {
                this.deleteAfter = deleteAfter
            }

            fun failureReason(failureReason: FailureReason) =
                failureReason(JsonField.of(failureReason))

            /**
             * Sets [Builder.failureReason] to an arbitrary JSON value.
             *
             * You should usually call [Builder.failureReason] with a well-typed [FailureReason]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun failureReason(failureReason: JsonField<FailureReason>) = apply {
                this.failureReason = failureReason
            }

            /**
             * Sets the field to an arbitrary JSON value.
             *
             * It is usually unnecessary to call this method because the field defaults to the
             * following:
             * ```java
             * JsonValue.from("retention")
             * ```
             *
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun reason(reason: JsonValue) = apply { this.reason = reason }

            fun sessionId(sessionId: String) = sessionId(JsonField.of(sessionId))

            /**
             * Sets [Builder.sessionId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.sessionId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun sessionId(sessionId: JsonField<String>) = apply { this.sessionId = sessionId }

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
             * .deleteAfter()
             * .failureReason()
             * .sessionId()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Data =
                Data(
                    checkRequired("deleteAfter", deleteAfter),
                    checkRequired("failureReason", failureReason),
                    reason,
                    checkRequired("sessionId", sessionId),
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

            deleteAfter()
            failureReason().validate()
            _reason().let {
                if (it != JsonValue.from("retention")) {
                    throw TelnyxInvalidDataException("'reason' is invalid, received $it")
                }
            }
            sessionId()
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
            (if (deleteAfter.asKnown().isPresent) 1 else 0) +
                (failureReason.asKnown().getOrNull()?.validity() ?: 0) +
                reason.let { if (it == JsonValue.from("retention")) 1 else 0 } +
                (if (sessionId.asKnown().isPresent) 1 else 0)

        class FailureReason @JsonCreator private constructor(private val value: JsonField<String>) :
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

                @JvmField val PROVIDER_ERROR_4XX = of("provider_error_4xx")

                @JvmField val PROVIDER_ERROR_5XX = of("provider_error_5xx")

                @JvmField val PROVIDER_ERROR_NETWORK = of("provider_error_network")

                @JvmField val PROVIDER_DELETION_UNSUPPORTED = of("provider_deletion_unsupported")

                @JvmField val STORAGE_ACCESS_DENIED = of("storage_access_denied")

                @JvmField val STORAGE_UNAVAILABLE = of("storage_unavailable")

                @JvmField val STORAGE_NOT_CONFIGURED = of("storage_not_configured")

                @JvmField val RECORDING_LOOKUP_UNAVAILABLE = of("recording_lookup_unavailable")

                @JvmField val EXPORT_PENDING = of("export_pending")

                @JvmField val OBJECT_CHANGED = of("object_changed")

                @JvmField val UNEXPECTED_OBJECT_KEY = of("unexpected_object_key")

                @JvmField
                val SERVICE_DESTINATION_UNSUPPORTED = of("service_destination_unsupported")

                @JvmStatic fun of(value: String) = FailureReason(JsonField.of(value))
            }

            /** An enum containing [FailureReason]'s known values. */
            enum class Known {
                PROVIDER_ERROR_4XX,
                PROVIDER_ERROR_5XX,
                PROVIDER_ERROR_NETWORK,
                PROVIDER_DELETION_UNSUPPORTED,
                STORAGE_ACCESS_DENIED,
                STORAGE_UNAVAILABLE,
                STORAGE_NOT_CONFIGURED,
                RECORDING_LOOKUP_UNAVAILABLE,
                EXPORT_PENDING,
                OBJECT_CHANGED,
                UNEXPECTED_OBJECT_KEY,
                SERVICE_DESTINATION_UNSUPPORTED,
            }

            /**
             * An enum containing [FailureReason]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [FailureReason] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                PROVIDER_ERROR_4XX,
                PROVIDER_ERROR_5XX,
                PROVIDER_ERROR_NETWORK,
                PROVIDER_DELETION_UNSUPPORTED,
                STORAGE_ACCESS_DENIED,
                STORAGE_UNAVAILABLE,
                STORAGE_NOT_CONFIGURED,
                RECORDING_LOOKUP_UNAVAILABLE,
                EXPORT_PENDING,
                OBJECT_CHANGED,
                UNEXPECTED_OBJECT_KEY,
                SERVICE_DESTINATION_UNSUPPORTED,
                /**
                 * An enum member indicating that [FailureReason] was instantiated with an unknown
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
                    PROVIDER_ERROR_4XX -> Value.PROVIDER_ERROR_4XX
                    PROVIDER_ERROR_5XX -> Value.PROVIDER_ERROR_5XX
                    PROVIDER_ERROR_NETWORK -> Value.PROVIDER_ERROR_NETWORK
                    PROVIDER_DELETION_UNSUPPORTED -> Value.PROVIDER_DELETION_UNSUPPORTED
                    STORAGE_ACCESS_DENIED -> Value.STORAGE_ACCESS_DENIED
                    STORAGE_UNAVAILABLE -> Value.STORAGE_UNAVAILABLE
                    STORAGE_NOT_CONFIGURED -> Value.STORAGE_NOT_CONFIGURED
                    RECORDING_LOOKUP_UNAVAILABLE -> Value.RECORDING_LOOKUP_UNAVAILABLE
                    EXPORT_PENDING -> Value.EXPORT_PENDING
                    OBJECT_CHANGED -> Value.OBJECT_CHANGED
                    UNEXPECTED_OBJECT_KEY -> Value.UNEXPECTED_OBJECT_KEY
                    SERVICE_DESTINATION_UNSUPPORTED -> Value.SERVICE_DESTINATION_UNSUPPORTED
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
                    PROVIDER_ERROR_4XX -> Known.PROVIDER_ERROR_4XX
                    PROVIDER_ERROR_5XX -> Known.PROVIDER_ERROR_5XX
                    PROVIDER_ERROR_NETWORK -> Known.PROVIDER_ERROR_NETWORK
                    PROVIDER_DELETION_UNSUPPORTED -> Known.PROVIDER_DELETION_UNSUPPORTED
                    STORAGE_ACCESS_DENIED -> Known.STORAGE_ACCESS_DENIED
                    STORAGE_UNAVAILABLE -> Known.STORAGE_UNAVAILABLE
                    STORAGE_NOT_CONFIGURED -> Known.STORAGE_NOT_CONFIGURED
                    RECORDING_LOOKUP_UNAVAILABLE -> Known.RECORDING_LOOKUP_UNAVAILABLE
                    EXPORT_PENDING -> Known.EXPORT_PENDING
                    OBJECT_CHANGED -> Known.OBJECT_CHANGED
                    UNEXPECTED_OBJECT_KEY -> Known.UNEXPECTED_OBJECT_KEY
                    SERVICE_DESTINATION_UNSUPPORTED -> Known.SERVICE_DESTINATION_UNSUPPORTED
                    else -> throw TelnyxInvalidDataException("Unknown FailureReason: $value")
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
            fun validate(): FailureReason = apply {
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

                return other is FailureReason && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Data &&
                deleteAfter == other.deleteAfter &&
                failureReason == other.failureReason &&
                reason == other.reason &&
                sessionId == other.sessionId &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(deleteAfter, failureReason, reason, sessionId, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Data{deleteAfter=$deleteAfter, failureReason=$failureReason, reason=$reason, sessionId=$sessionId, additionalProperties=$additionalProperties}"
    }

    /** Event type. */
    class Event @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val RECORDING_DELETION_FAILED = of("recording.deletion_failed")

            @JvmStatic fun of(value: String) = Event(JsonField.of(value))
        }

        /** An enum containing [Event]'s known values. */
        enum class Known {
            RECORDING_DELETION_FAILED
        }

        /**
         * An enum containing [Event]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Event] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            RECORDING_DELETION_FAILED,
            /** An enum member indicating that [Event] was instantiated with an unknown value. */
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
                RECORDING_DELETION_FAILED -> Value.RECORDING_DELETION_FAILED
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
                RECORDING_DELETION_FAILED -> Known.RECORDING_DELETION_FAILED
                else -> throw TelnyxInvalidDataException("Unknown Event: $value")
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
        fun validate(): Event = apply {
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

            return other is Event && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is RecordingDeletionFailedWebhookEvent &&
            id == other.id &&
            data == other.data &&
            event == other.event &&
            occurredAt == other.occurredAt &&
            version == other.version &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(id, data, event, occurredAt, version, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "RecordingDeletionFailedWebhookEvent{id=$id, data=$data, event=$event, occurredAt=$occurredAt, version=$version, additionalProperties=$additionalProperties}"
}
