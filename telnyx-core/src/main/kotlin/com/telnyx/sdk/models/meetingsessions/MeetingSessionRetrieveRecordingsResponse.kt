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

class MeetingSessionRetrieveRecordingsResponse
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val data: JsonField<List<Data>>,
    private val recordingExport: JsonField<MeetingSessionRecordingExport>,
    private val retention: JsonField<Retention>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("data") @ExcludeMissing data: JsonField<List<Data>> = JsonMissing.of(),
        @JsonProperty("recording_export")
        @ExcludeMissing
        recordingExport: JsonField<MeetingSessionRecordingExport> = JsonMissing.of(),
        @JsonProperty("retention")
        @ExcludeMissing
        retention: JsonField<Retention> = JsonMissing.of(),
    ) : this(data, recordingExport, retention, mutableMapOf())

    /**
     * Temporary download URLs for recordings held by the Meeting service, including Zoom and
     * existing Google Meet and Teams recordings. Empty for customer Storage exports; use
     * recording_export instead. Choose the download method from these fields rather than the
     * platform alone.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun data(): List<Data> = data.getRequired("data")

    /**
     * Customer Storage recording reference. Pending is not downloadable; exported means upload was
     * verified; failed is terminal. Download with ordinary Storage authorization. No presigned URL
     * is returned.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun recordingExport(): Optional<MeetingSessionRecordingExport> =
        recordingExport.getOptional("recording_export")

    /**
     * Automatic deletion state. Present only for sessions created with recording_retention.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun retention(): Optional<Retention> = retention.getOptional("retention")

    /**
     * Returns the raw JSON value of [data].
     *
     * Unlike [data], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("data") @ExcludeMissing fun _data(): JsonField<List<Data>> = data

    /**
     * Returns the raw JSON value of [recordingExport].
     *
     * Unlike [recordingExport], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("recording_export")
    @ExcludeMissing
    fun _recordingExport(): JsonField<MeetingSessionRecordingExport> = recordingExport

    /**
     * Returns the raw JSON value of [retention].
     *
     * Unlike [retention], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("retention") @ExcludeMissing fun _retention(): JsonField<Retention> = retention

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
         * [MeetingSessionRetrieveRecordingsResponse].
         *
         * The following fields are required:
         * ```java
         * .data()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [MeetingSessionRetrieveRecordingsResponse]. */
    class Builder internal constructor() {

        private var data: JsonField<MutableList<Data>>? = null
        private var recordingExport: JsonField<MeetingSessionRecordingExport> = JsonMissing.of()
        private var retention: JsonField<Retention> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            meetingSessionRetrieveRecordingsResponse: MeetingSessionRetrieveRecordingsResponse
        ) = apply {
            data = meetingSessionRetrieveRecordingsResponse.data.map { it.toMutableList() }
            recordingExport = meetingSessionRetrieveRecordingsResponse.recordingExport
            retention = meetingSessionRetrieveRecordingsResponse.retention
            additionalProperties =
                meetingSessionRetrieveRecordingsResponse.additionalProperties.toMutableMap()
        }

        /**
         * Temporary download URLs for recordings held by the Meeting service, including Zoom and
         * existing Google Meet and Teams recordings. Empty for customer Storage exports; use
         * recording_export instead. Choose the download method from these fields rather than the
         * platform alone.
         */
        fun data(data: List<Data>) = data(JsonField.of(data))

        /**
         * Sets [Builder.data] to an arbitrary JSON value.
         *
         * You should usually call [Builder.data] with a well-typed `List<Data>` value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun data(data: JsonField<List<Data>>) = apply {
            this.data = data.map { it.toMutableList() }
        }

        /**
         * Adds a single [Data] to [Builder.data].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addData(data: Data) = apply {
            this.data =
                (this.data ?: JsonField.of(mutableListOf())).also {
                    checkKnown("data", it).add(data)
                }
        }

        /**
         * Customer Storage recording reference. Pending is not downloadable; exported means upload
         * was verified; failed is terminal. Download with ordinary Storage authorization. No
         * presigned URL is returned.
         */
        fun recordingExport(recordingExport: MeetingSessionRecordingExport?) =
            recordingExport(JsonField.ofNullable(recordingExport))

        /** Alias for calling [Builder.recordingExport] with `recordingExport.orElse(null)`. */
        fun recordingExport(recordingExport: Optional<MeetingSessionRecordingExport>) =
            recordingExport(recordingExport.getOrNull())

        /**
         * Sets [Builder.recordingExport] to an arbitrary JSON value.
         *
         * You should usually call [Builder.recordingExport] with a well-typed
         * [MeetingSessionRecordingExport] value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
         */
        fun recordingExport(recordingExport: JsonField<MeetingSessionRecordingExport>) = apply {
            this.recordingExport = recordingExport
        }

        /** Automatic deletion state. Present only for sessions created with recording_retention. */
        fun retention(retention: Retention) = retention(JsonField.of(retention))

        /**
         * Sets [Builder.retention] to an arbitrary JSON value.
         *
         * You should usually call [Builder.retention] with a well-typed [Retention] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun retention(retention: JsonField<Retention>) = apply { this.retention = retention }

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
         * Returns an immutable instance of [MeetingSessionRetrieveRecordingsResponse].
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
        fun build(): MeetingSessionRetrieveRecordingsResponse =
            MeetingSessionRetrieveRecordingsResponse(
                checkRequired("data", data).map { it.toImmutable() },
                recordingExport,
                retention,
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
    fun validate(): MeetingSessionRetrieveRecordingsResponse = apply {
        if (validated) {
            return@apply
        }

        data().forEach { it.validate() }
        recordingExport().ifPresent { it.validate() }
        retention().ifPresent { it.validate() }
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
        (data.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (recordingExport.asKnown().getOrNull()?.validity() ?: 0) +
            (retention.asKnown().getOrNull()?.validity() ?: 0)

    class Data
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val expiresAt: JsonField<OffsetDateTime>,
        private val type: JsonField<String>,
        private val url: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("expires_at")
            @ExcludeMissing
            expiresAt: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("type") @ExcludeMissing type: JsonField<String> = JsonMissing.of(),
            @JsonProperty("url") @ExcludeMissing url: JsonField<String> = JsonMissing.of(),
        ) : this(expiresAt, type, url, mutableMapOf())

        /**
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun expiresAt(): Optional<OffsetDateTime> = expiresAt.getOptional("expires_at")

        /**
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun type(): String = type.getRequired("type")

        /**
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun url(): String = url.getRequired("url")

        /**
         * Returns the raw JSON value of [expiresAt].
         *
         * Unlike [expiresAt], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("expires_at")
        @ExcludeMissing
        fun _expiresAt(): JsonField<OffsetDateTime> = expiresAt

        /**
         * Returns the raw JSON value of [type].
         *
         * Unlike [type], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("type") @ExcludeMissing fun _type(): JsonField<String> = type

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
             * Returns a mutable builder for constructing an instance of [Data].
             *
             * The following fields are required:
             * ```java
             * .expiresAt()
             * .type()
             * .url()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Data]. */
        class Builder internal constructor() {

            private var expiresAt: JsonField<OffsetDateTime>? = null
            private var type: JsonField<String>? = null
            private var url: JsonField<String>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(data: Data) = apply {
                expiresAt = data.expiresAt
                type = data.type
                url = data.url
                additionalProperties = data.additionalProperties.toMutableMap()
            }

            fun expiresAt(expiresAt: OffsetDateTime?) = expiresAt(JsonField.ofNullable(expiresAt))

            /** Alias for calling [Builder.expiresAt] with `expiresAt.orElse(null)`. */
            fun expiresAt(expiresAt: Optional<OffsetDateTime>) = expiresAt(expiresAt.getOrNull())

            /**
             * Sets [Builder.expiresAt] to an arbitrary JSON value.
             *
             * You should usually call [Builder.expiresAt] with a well-typed [OffsetDateTime] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun expiresAt(expiresAt: JsonField<OffsetDateTime>) = apply {
                this.expiresAt = expiresAt
            }

            fun type(type: String) = type(JsonField.of(type))

            /**
             * Sets [Builder.type] to an arbitrary JSON value.
             *
             * You should usually call [Builder.type] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun type(type: JsonField<String>) = apply { this.type = type }

            fun url(url: String) = url(JsonField.of(url))

            /**
             * Sets [Builder.url] to an arbitrary JSON value.
             *
             * You should usually call [Builder.url] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun url(url: JsonField<String>) = apply { this.url = url }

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
             * .expiresAt()
             * .type()
             * .url()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Data =
                Data(
                    checkRequired("expiresAt", expiresAt),
                    checkRequired("type", type),
                    checkRequired("url", url),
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

            expiresAt()
            type()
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
            (if (expiresAt.asKnown().isPresent) 1 else 0) +
                (if (type.asKnown().isPresent) 1 else 0) +
                (if (url.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Data &&
                expiresAt == other.expiresAt &&
                type == other.type &&
                url == other.url &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(expiresAt, type, url, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Data{expiresAt=$expiresAt, type=$type, url=$url, additionalProperties=$additionalProperties}"
    }

    /** Automatic deletion state. Present only for sessions created with recording_retention. */
    class Retention
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val deleteAfter: JsonField<OffsetDateTime>,
        private val deletedAt: JsonField<OffsetDateTime>,
        private val status: JsonField<Status>,
        private val failureReason: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("delete_after")
            @ExcludeMissing
            deleteAfter: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("deleted_at")
            @ExcludeMissing
            deletedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("status") @ExcludeMissing status: JsonField<Status> = JsonMissing.of(),
            @JsonProperty("failure_reason")
            @ExcludeMissing
            failureReason: JsonField<String> = JsonMissing.of(),
        ) : this(deleteAfter, deletedAt, status, failureReason, mutableMapOf())

        /**
         * When the recording becomes due for deletion. Null for an hours policy until the session
         * has ended.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun deleteAfter(): Optional<OffsetDateTime> = deleteAfter.getOptional("delete_after")

        /**
         * When the recording was deleted, or null.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun deletedAt(): Optional<OffsetDateTime> = deletedAt.getOptional("deleted_at")

        /**
         * scheduled: deletion is pending. deleted: the recording was deleted, or was already gone.
         * skipped: the session produced no recording. failed: deletion was abandoned after retries;
         * see failure_reason.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun status(): Status = status.getRequired("status")

        /**
         * Why deletion was abandoned. Present when status is failed. Uses the same values as the
         * recording.deletion_failed event.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun failureReason(): Optional<String> = failureReason.getOptional("failure_reason")

        /**
         * Returns the raw JSON value of [deleteAfter].
         *
         * Unlike [deleteAfter], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("delete_after")
        @ExcludeMissing
        fun _deleteAfter(): JsonField<OffsetDateTime> = deleteAfter

        /**
         * Returns the raw JSON value of [deletedAt].
         *
         * Unlike [deletedAt], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("deleted_at")
        @ExcludeMissing
        fun _deletedAt(): JsonField<OffsetDateTime> = deletedAt

        /**
         * Returns the raw JSON value of [status].
         *
         * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("status") @ExcludeMissing fun _status(): JsonField<Status> = status

        /**
         * Returns the raw JSON value of [failureReason].
         *
         * Unlike [failureReason], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("failure_reason")
        @ExcludeMissing
        fun _failureReason(): JsonField<String> = failureReason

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
             * Returns a mutable builder for constructing an instance of [Retention].
             *
             * The following fields are required:
             * ```java
             * .deleteAfter()
             * .deletedAt()
             * .status()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Retention]. */
        class Builder internal constructor() {

            private var deleteAfter: JsonField<OffsetDateTime>? = null
            private var deletedAt: JsonField<OffsetDateTime>? = null
            private var status: JsonField<Status>? = null
            private var failureReason: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(retention: Retention) = apply {
                deleteAfter = retention.deleteAfter
                deletedAt = retention.deletedAt
                status = retention.status
                failureReason = retention.failureReason
                additionalProperties = retention.additionalProperties.toMutableMap()
            }

            /**
             * When the recording becomes due for deletion. Null for an hours policy until the
             * session has ended.
             */
            fun deleteAfter(deleteAfter: OffsetDateTime?) =
                deleteAfter(JsonField.ofNullable(deleteAfter))

            /** Alias for calling [Builder.deleteAfter] with `deleteAfter.orElse(null)`. */
            fun deleteAfter(deleteAfter: Optional<OffsetDateTime>) =
                deleteAfter(deleteAfter.getOrNull())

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

            /** When the recording was deleted, or null. */
            fun deletedAt(deletedAt: OffsetDateTime?) = deletedAt(JsonField.ofNullable(deletedAt))

            /** Alias for calling [Builder.deletedAt] with `deletedAt.orElse(null)`. */
            fun deletedAt(deletedAt: Optional<OffsetDateTime>) = deletedAt(deletedAt.getOrNull())

            /**
             * Sets [Builder.deletedAt] to an arbitrary JSON value.
             *
             * You should usually call [Builder.deletedAt] with a well-typed [OffsetDateTime] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun deletedAt(deletedAt: JsonField<OffsetDateTime>) = apply {
                this.deletedAt = deletedAt
            }

            /**
             * scheduled: deletion is pending. deleted: the recording was deleted, or was already
             * gone. skipped: the session produced no recording. failed: deletion was abandoned
             * after retries; see failure_reason.
             */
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
             * Why deletion was abandoned. Present when status is failed. Uses the same values as
             * the recording.deletion_failed event.
             */
            fun failureReason(failureReason: String) = failureReason(JsonField.of(failureReason))

            /**
             * Sets [Builder.failureReason] to an arbitrary JSON value.
             *
             * You should usually call [Builder.failureReason] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun failureReason(failureReason: JsonField<String>) = apply {
                this.failureReason = failureReason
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
             * Returns an immutable instance of [Retention].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .deleteAfter()
             * .deletedAt()
             * .status()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Retention =
                Retention(
                    checkRequired("deleteAfter", deleteAfter),
                    checkRequired("deletedAt", deletedAt),
                    checkRequired("status", status),
                    failureReason,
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
        fun validate(): Retention = apply {
            if (validated) {
                return@apply
            }

            deleteAfter()
            deletedAt()
            status().validate()
            failureReason()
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
                (if (deletedAt.asKnown().isPresent) 1 else 0) +
                (status.asKnown().getOrNull()?.validity() ?: 0) +
                (if (failureReason.asKnown().isPresent) 1 else 0)

        /**
         * scheduled: deletion is pending. deleted: the recording was deleted, or was already gone.
         * skipped: the session produced no recording. failed: deletion was abandoned after retries;
         * see failure_reason.
         */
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

                @JvmField val DELETED = of("deleted")

                @JvmField val SKIPPED = of("skipped")

                @JvmField val FAILED = of("failed")

                @JvmStatic fun of(value: String) = Status(JsonField.of(value))
            }

            /** An enum containing [Status]'s known values. */
            enum class Known {
                SCHEDULED,
                DELETED,
                SKIPPED,
                FAILED,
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
                DELETED,
                SKIPPED,
                FAILED,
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
                    DELETED -> Value.DELETED
                    SKIPPED -> Value.SKIPPED
                    FAILED -> Value.FAILED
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
                    DELETED -> Known.DELETED
                    SKIPPED -> Known.SKIPPED
                    FAILED -> Known.FAILED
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

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Retention &&
                deleteAfter == other.deleteAfter &&
                deletedAt == other.deletedAt &&
                status == other.status &&
                failureReason == other.failureReason &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(deleteAfter, deletedAt, status, failureReason, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Retention{deleteAfter=$deleteAfter, deletedAt=$deletedAt, status=$status, failureReason=$failureReason, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is MeetingSessionRetrieveRecordingsResponse &&
            data == other.data &&
            recordingExport == other.recordingExport &&
            retention == other.retention &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(data, recordingExport, retention, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "MeetingSessionRetrieveRecordingsResponse{data=$data, recordingExport=$recordingExport, retention=$retention, additionalProperties=$additionalProperties}"
}
