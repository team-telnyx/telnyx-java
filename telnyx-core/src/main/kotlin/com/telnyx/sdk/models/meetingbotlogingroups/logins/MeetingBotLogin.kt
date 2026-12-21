// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.meetingbotlogingroups.logins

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
 * One bot account in a login group. Passwords, certificates, and private keys are never returned.
 */
class MeetingBotLogin
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val consecutiveSignInFailures: JsonField<Long>,
    private val createdAt: JsonField<OffsetDateTime>,
    private val email: JsonField<String>,
    private val isActive: JsonField<Boolean>,
    private val lastSignInFailedAt: JsonField<OffsetDateTime>,
    private val lastSignInSucceededAt: JsonField<OffsetDateTime>,
    private val lastUsedAt: JsonField<OffsetDateTime>,
    private val status: JsonField<Status>,
    private val updatedAt: JsonField<OffsetDateTime>,
    private val workspaceDomain: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("consecutive_sign_in_failures")
        @ExcludeMissing
        consecutiveSignInFailures: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("created_at")
        @ExcludeMissing
        createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("email") @ExcludeMissing email: JsonField<String> = JsonMissing.of(),
        @JsonProperty("is_active") @ExcludeMissing isActive: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("last_sign_in_failed_at")
        @ExcludeMissing
        lastSignInFailedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("last_sign_in_succeeded_at")
        @ExcludeMissing
        lastSignInSucceededAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("last_used_at")
        @ExcludeMissing
        lastUsedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("status") @ExcludeMissing status: JsonField<Status> = JsonMissing.of(),
        @JsonProperty("updated_at")
        @ExcludeMissing
        updatedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("workspace_domain")
        @ExcludeMissing
        workspaceDomain: JsonField<String> = JsonMissing.of(),
    ) : this(
        id,
        consecutiveSignInFailures,
        createdAt,
        email,
        isActive,
        lastSignInFailedAt,
        lastSignInSucceededAt,
        lastUsedAt,
        status,
        updatedAt,
        workspaceDomain,
        mutableMapOf(),
    )

    /**
     * Login ID.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun id(): String = id.getRequired("id")

    /**
     * Failed sign-ins since the last success or upload.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun consecutiveSignInFailures(): Long =
        consecutiveSignInFailures.getRequired("consecutive_sign_in_failures")

    /**
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun createdAt(): OffsetDateTime = createdAt.getRequired("created_at")

    /**
     * The account's address, lowercased.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun email(): String = email.getRequired("email")

    /**
     * Whether sessions can use the login.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun isActive(): Boolean = isActive.getRequired("is_active")

    /**
     * When a sign-in with the login last failed.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun lastSignInFailedAt(): Optional<OffsetDateTime> =
        lastSignInFailedAt.getOptional("last_sign_in_failed_at")

    /**
     * When a sign-in with the login last succeeded.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun lastSignInSucceededAt(): Optional<OffsetDateTime> =
        lastSignInSucceededAt.getOptional("last_sign_in_succeeded_at")

    /**
     * When a session last used the login.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun lastUsedAt(): Optional<OffsetDateTime> = lastUsedAt.getOptional("last_used_at")

    /**
     * `unused`: no sign-in attempted yet. `ready`: the last sign-in succeeded, or only one has
     * failed since. `failing`: two or more sign-ins failed in a row; fix the account and upload the
     * login again to reset it.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun status(): Status = status.getRequired("status")

    /**
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun updatedAt(): OffsetDateTime = updatedAt.getRequired("updated_at")

    /**
     * Google Meet only: the Workspace domain whose single sign-on profile trusts the uploaded
     * certificate. `null` for Teams.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun workspaceDomain(): Optional<String> = workspaceDomain.getOptional("workspace_domain")

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [consecutiveSignInFailures].
     *
     * Unlike [consecutiveSignInFailures], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("consecutive_sign_in_failures")
    @ExcludeMissing
    fun _consecutiveSignInFailures(): JsonField<Long> = consecutiveSignInFailures

    /**
     * Returns the raw JSON value of [createdAt].
     *
     * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("created_at")
    @ExcludeMissing
    fun _createdAt(): JsonField<OffsetDateTime> = createdAt

    /**
     * Returns the raw JSON value of [email].
     *
     * Unlike [email], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("email") @ExcludeMissing fun _email(): JsonField<String> = email

    /**
     * Returns the raw JSON value of [isActive].
     *
     * Unlike [isActive], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("is_active") @ExcludeMissing fun _isActive(): JsonField<Boolean> = isActive

    /**
     * Returns the raw JSON value of [lastSignInFailedAt].
     *
     * Unlike [lastSignInFailedAt], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("last_sign_in_failed_at")
    @ExcludeMissing
    fun _lastSignInFailedAt(): JsonField<OffsetDateTime> = lastSignInFailedAt

    /**
     * Returns the raw JSON value of [lastSignInSucceededAt].
     *
     * Unlike [lastSignInSucceededAt], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("last_sign_in_succeeded_at")
    @ExcludeMissing
    fun _lastSignInSucceededAt(): JsonField<OffsetDateTime> = lastSignInSucceededAt

    /**
     * Returns the raw JSON value of [lastUsedAt].
     *
     * Unlike [lastUsedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("last_used_at")
    @ExcludeMissing
    fun _lastUsedAt(): JsonField<OffsetDateTime> = lastUsedAt

    /**
     * Returns the raw JSON value of [status].
     *
     * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("status") @ExcludeMissing fun _status(): JsonField<Status> = status

    /**
     * Returns the raw JSON value of [updatedAt].
     *
     * Unlike [updatedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("updated_at")
    @ExcludeMissing
    fun _updatedAt(): JsonField<OffsetDateTime> = updatedAt

    /**
     * Returns the raw JSON value of [workspaceDomain].
     *
     * Unlike [workspaceDomain], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("workspace_domain")
    @ExcludeMissing
    fun _workspaceDomain(): JsonField<String> = workspaceDomain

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
         * Returns a mutable builder for constructing an instance of [MeetingBotLogin].
         *
         * The following fields are required:
         * ```java
         * .id()
         * .consecutiveSignInFailures()
         * .createdAt()
         * .email()
         * .isActive()
         * .lastSignInFailedAt()
         * .lastSignInSucceededAt()
         * .lastUsedAt()
         * .status()
         * .updatedAt()
         * .workspaceDomain()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [MeetingBotLogin]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var consecutiveSignInFailures: JsonField<Long>? = null
        private var createdAt: JsonField<OffsetDateTime>? = null
        private var email: JsonField<String>? = null
        private var isActive: JsonField<Boolean>? = null
        private var lastSignInFailedAt: JsonField<OffsetDateTime>? = null
        private var lastSignInSucceededAt: JsonField<OffsetDateTime>? = null
        private var lastUsedAt: JsonField<OffsetDateTime>? = null
        private var status: JsonField<Status>? = null
        private var updatedAt: JsonField<OffsetDateTime>? = null
        private var workspaceDomain: JsonField<String>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(meetingBotLogin: MeetingBotLogin) = apply {
            id = meetingBotLogin.id
            consecutiveSignInFailures = meetingBotLogin.consecutiveSignInFailures
            createdAt = meetingBotLogin.createdAt
            email = meetingBotLogin.email
            isActive = meetingBotLogin.isActive
            lastSignInFailedAt = meetingBotLogin.lastSignInFailedAt
            lastSignInSucceededAt = meetingBotLogin.lastSignInSucceededAt
            lastUsedAt = meetingBotLogin.lastUsedAt
            status = meetingBotLogin.status
            updatedAt = meetingBotLogin.updatedAt
            workspaceDomain = meetingBotLogin.workspaceDomain
            additionalProperties = meetingBotLogin.additionalProperties.toMutableMap()
        }

        /** Login ID. */
        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        /** Failed sign-ins since the last success or upload. */
        fun consecutiveSignInFailures(consecutiveSignInFailures: Long) =
            consecutiveSignInFailures(JsonField.of(consecutiveSignInFailures))

        /**
         * Sets [Builder.consecutiveSignInFailures] to an arbitrary JSON value.
         *
         * You should usually call [Builder.consecutiveSignInFailures] with a well-typed [Long]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun consecutiveSignInFailures(consecutiveSignInFailures: JsonField<Long>) = apply {
            this.consecutiveSignInFailures = consecutiveSignInFailures
        }

        fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

        /**
         * Sets [Builder.createdAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply { this.createdAt = createdAt }

        /** The account's address, lowercased. */
        fun email(email: String) = email(JsonField.of(email))

        /**
         * Sets [Builder.email] to an arbitrary JSON value.
         *
         * You should usually call [Builder.email] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun email(email: JsonField<String>) = apply { this.email = email }

        /** Whether sessions can use the login. */
        fun isActive(isActive: Boolean) = isActive(JsonField.of(isActive))

        /**
         * Sets [Builder.isActive] to an arbitrary JSON value.
         *
         * You should usually call [Builder.isActive] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun isActive(isActive: JsonField<Boolean>) = apply { this.isActive = isActive }

        /** When a sign-in with the login last failed. */
        fun lastSignInFailedAt(lastSignInFailedAt: OffsetDateTime?) =
            lastSignInFailedAt(JsonField.ofNullable(lastSignInFailedAt))

        /**
         * Alias for calling [Builder.lastSignInFailedAt] with `lastSignInFailedAt.orElse(null)`.
         */
        fun lastSignInFailedAt(lastSignInFailedAt: Optional<OffsetDateTime>) =
            lastSignInFailedAt(lastSignInFailedAt.getOrNull())

        /**
         * Sets [Builder.lastSignInFailedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.lastSignInFailedAt] with a well-typed [OffsetDateTime]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun lastSignInFailedAt(lastSignInFailedAt: JsonField<OffsetDateTime>) = apply {
            this.lastSignInFailedAt = lastSignInFailedAt
        }

        /** When a sign-in with the login last succeeded. */
        fun lastSignInSucceededAt(lastSignInSucceededAt: OffsetDateTime?) =
            lastSignInSucceededAt(JsonField.ofNullable(lastSignInSucceededAt))

        /**
         * Alias for calling [Builder.lastSignInSucceededAt] with
         * `lastSignInSucceededAt.orElse(null)`.
         */
        fun lastSignInSucceededAt(lastSignInSucceededAt: Optional<OffsetDateTime>) =
            lastSignInSucceededAt(lastSignInSucceededAt.getOrNull())

        /**
         * Sets [Builder.lastSignInSucceededAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.lastSignInSucceededAt] with a well-typed
         * [OffsetDateTime] value instead. This method is primarily for setting the field to an
         * undocumented or not yet supported value.
         */
        fun lastSignInSucceededAt(lastSignInSucceededAt: JsonField<OffsetDateTime>) = apply {
            this.lastSignInSucceededAt = lastSignInSucceededAt
        }

        /** When a session last used the login. */
        fun lastUsedAt(lastUsedAt: OffsetDateTime?) = lastUsedAt(JsonField.ofNullable(lastUsedAt))

        /** Alias for calling [Builder.lastUsedAt] with `lastUsedAt.orElse(null)`. */
        fun lastUsedAt(lastUsedAt: Optional<OffsetDateTime>) = lastUsedAt(lastUsedAt.getOrNull())

        /**
         * Sets [Builder.lastUsedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.lastUsedAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun lastUsedAt(lastUsedAt: JsonField<OffsetDateTime>) = apply {
            this.lastUsedAt = lastUsedAt
        }

        /**
         * `unused`: no sign-in attempted yet. `ready`: the last sign-in succeeded, or only one has
         * failed since. `failing`: two or more sign-ins failed in a row; fix the account and upload
         * the login again to reset it.
         */
        fun status(status: Status) = status(JsonField.of(status))

        /**
         * Sets [Builder.status] to an arbitrary JSON value.
         *
         * You should usually call [Builder.status] with a well-typed [Status] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun status(status: JsonField<Status>) = apply { this.status = status }

        fun updatedAt(updatedAt: OffsetDateTime) = updatedAt(JsonField.of(updatedAt))

        /**
         * Sets [Builder.updatedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.updatedAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun updatedAt(updatedAt: JsonField<OffsetDateTime>) = apply { this.updatedAt = updatedAt }

        /**
         * Google Meet only: the Workspace domain whose single sign-on profile trusts the uploaded
         * certificate. `null` for Teams.
         */
        fun workspaceDomain(workspaceDomain: String?) =
            workspaceDomain(JsonField.ofNullable(workspaceDomain))

        /** Alias for calling [Builder.workspaceDomain] with `workspaceDomain.orElse(null)`. */
        fun workspaceDomain(workspaceDomain: Optional<String>) =
            workspaceDomain(workspaceDomain.getOrNull())

        /**
         * Sets [Builder.workspaceDomain] to an arbitrary JSON value.
         *
         * You should usually call [Builder.workspaceDomain] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun workspaceDomain(workspaceDomain: JsonField<String>) = apply {
            this.workspaceDomain = workspaceDomain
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
         * Returns an immutable instance of [MeetingBotLogin].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .id()
         * .consecutiveSignInFailures()
         * .createdAt()
         * .email()
         * .isActive()
         * .lastSignInFailedAt()
         * .lastSignInSucceededAt()
         * .lastUsedAt()
         * .status()
         * .updatedAt()
         * .workspaceDomain()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): MeetingBotLogin =
            MeetingBotLogin(
                checkRequired("id", id),
                checkRequired("consecutiveSignInFailures", consecutiveSignInFailures),
                checkRequired("createdAt", createdAt),
                checkRequired("email", email),
                checkRequired("isActive", isActive),
                checkRequired("lastSignInFailedAt", lastSignInFailedAt),
                checkRequired("lastSignInSucceededAt", lastSignInSucceededAt),
                checkRequired("lastUsedAt", lastUsedAt),
                checkRequired("status", status),
                checkRequired("updatedAt", updatedAt),
                checkRequired("workspaceDomain", workspaceDomain),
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
    fun validate(): MeetingBotLogin = apply {
        if (validated) {
            return@apply
        }

        id()
        consecutiveSignInFailures()
        createdAt()
        email()
        isActive()
        lastSignInFailedAt()
        lastSignInSucceededAt()
        lastUsedAt()
        status().validate()
        updatedAt()
        workspaceDomain()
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
            (if (consecutiveSignInFailures.asKnown().isPresent) 1 else 0) +
            (if (createdAt.asKnown().isPresent) 1 else 0) +
            (if (email.asKnown().isPresent) 1 else 0) +
            (if (isActive.asKnown().isPresent) 1 else 0) +
            (if (lastSignInFailedAt.asKnown().isPresent) 1 else 0) +
            (if (lastSignInSucceededAt.asKnown().isPresent) 1 else 0) +
            (if (lastUsedAt.asKnown().isPresent) 1 else 0) +
            (status.asKnown().getOrNull()?.validity() ?: 0) +
            (if (updatedAt.asKnown().isPresent) 1 else 0) +
            (if (workspaceDomain.asKnown().isPresent) 1 else 0)

    /**
     * `unused`: no sign-in attempted yet. `ready`: the last sign-in succeeded, or only one has
     * failed since. `failing`: two or more sign-ins failed in a row; fix the account and upload the
     * login again to reset it.
     */
    class Status @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val UNUSED = of("unused")

            @JvmField val READY = of("ready")

            @JvmField val FAILING = of("failing")

            @JvmStatic fun of(value: String) = Status(JsonField.of(value))
        }

        /** An enum containing [Status]'s known values. */
        enum class Known {
            UNUSED,
            READY,
            FAILING,
        }

        /**
         * An enum containing [Status]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Status] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            UNUSED,
            READY,
            FAILING,
            /** An enum member indicating that [Status] was instantiated with an unknown value. */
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
                UNUSED -> Value.UNUSED
                READY -> Value.READY
                FAILING -> Value.FAILING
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
                UNUSED -> Known.UNUSED
                READY -> Known.READY
                FAILING -> Known.FAILING
                else -> throw TelnyxInvalidDataException("Unknown Status: $value")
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

        return other is MeetingBotLogin &&
            id == other.id &&
            consecutiveSignInFailures == other.consecutiveSignInFailures &&
            createdAt == other.createdAt &&
            email == other.email &&
            isActive == other.isActive &&
            lastSignInFailedAt == other.lastSignInFailedAt &&
            lastSignInSucceededAt == other.lastSignInSucceededAt &&
            lastUsedAt == other.lastUsedAt &&
            status == other.status &&
            updatedAt == other.updatedAt &&
            workspaceDomain == other.workspaceDomain &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            consecutiveSignInFailures,
            createdAt,
            email,
            isActive,
            lastSignInFailedAt,
            lastSignInSucceededAt,
            lastUsedAt,
            status,
            updatedAt,
            workspaceDomain,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "MeetingBotLogin{id=$id, consecutiveSignInFailures=$consecutiveSignInFailures, createdAt=$createdAt, email=$email, isActive=$isActive, lastSignInFailedAt=$lastSignInFailedAt, lastSignInSucceededAt=$lastSignInSucceededAt, lastUsedAt=$lastUsedAt, status=$status, updatedAt=$updatedAt, workspaceDomain=$workspaceDomain, additionalProperties=$additionalProperties}"
}
