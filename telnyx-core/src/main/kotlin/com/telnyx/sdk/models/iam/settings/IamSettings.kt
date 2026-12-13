// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.settings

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

class IamSettings
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val enabled: JsonField<Boolean>,
    private val organizationId: JsonField<String>,
    private val recordType: JsonField<RecordType>,
    private val serviceAccountTokenRules: JsonField<IamServiceAccountTokenRules>,
    private val updatedAt: JsonField<OffsetDateTime>,
    private val v2ApiKeyRules: JsonField<IamV2ApiKeyRules>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("enabled") @ExcludeMissing enabled: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("organization_id")
        @ExcludeMissing
        organizationId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("record_type")
        @ExcludeMissing
        recordType: JsonField<RecordType> = JsonMissing.of(),
        @JsonProperty("service_account_token_rules")
        @ExcludeMissing
        serviceAccountTokenRules: JsonField<IamServiceAccountTokenRules> = JsonMissing.of(),
        @JsonProperty("updated_at")
        @ExcludeMissing
        updatedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("v2_api_key_rules")
        @ExcludeMissing
        v2ApiKeyRules: JsonField<IamV2ApiKeyRules> = JsonMissing.of(),
    ) : this(
        enabled,
        organizationId,
        recordType,
        serviceAccountTokenRules,
        updatedAt,
        v2ApiKeyRules,
        mutableMapOf(),
    )

    /**
     * Whether IAM is enabled, so that granted roles decide what the organization's users and
     * service accounts may do.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun enabled(): Boolean = enabled.getRequired("enabled")

    /**
     * The organization the settings belong to.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun organizationId(): String = organizationId.getRequired("organization_id")

    /**
     * Identifies the type of the resource.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun recordType(): RecordType = recordType.getRequired("record_type")

    /**
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun serviceAccountTokenRules(): IamServiceAccountTokenRules =
        serviceAccountTokenRules.getRequired("service_account_token_rules")

    /**
     * When the settings were last changed. `null` until they are first changed.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun updatedAt(): Optional<OffsetDateTime> = updatedAt.getOptional("updated_at")

    /**
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun v2ApiKeyRules(): IamV2ApiKeyRules = v2ApiKeyRules.getRequired("v2_api_key_rules")

    /**
     * Returns the raw JSON value of [enabled].
     *
     * Unlike [enabled], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("enabled") @ExcludeMissing fun _enabled(): JsonField<Boolean> = enabled

    /**
     * Returns the raw JSON value of [organizationId].
     *
     * Unlike [organizationId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("organization_id")
    @ExcludeMissing
    fun _organizationId(): JsonField<String> = organizationId

    /**
     * Returns the raw JSON value of [recordType].
     *
     * Unlike [recordType], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("record_type")
    @ExcludeMissing
    fun _recordType(): JsonField<RecordType> = recordType

    /**
     * Returns the raw JSON value of [serviceAccountTokenRules].
     *
     * Unlike [serviceAccountTokenRules], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("service_account_token_rules")
    @ExcludeMissing
    fun _serviceAccountTokenRules(): JsonField<IamServiceAccountTokenRules> =
        serviceAccountTokenRules

    /**
     * Returns the raw JSON value of [updatedAt].
     *
     * Unlike [updatedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("updated_at")
    @ExcludeMissing
    fun _updatedAt(): JsonField<OffsetDateTime> = updatedAt

    /**
     * Returns the raw JSON value of [v2ApiKeyRules].
     *
     * Unlike [v2ApiKeyRules], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("v2_api_key_rules")
    @ExcludeMissing
    fun _v2ApiKeyRules(): JsonField<IamV2ApiKeyRules> = v2ApiKeyRules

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
         * Returns a mutable builder for constructing an instance of [IamSettings].
         *
         * The following fields are required:
         * ```java
         * .enabled()
         * .organizationId()
         * .recordType()
         * .serviceAccountTokenRules()
         * .updatedAt()
         * .v2ApiKeyRules()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [IamSettings]. */
    class Builder internal constructor() {

        private var enabled: JsonField<Boolean>? = null
        private var organizationId: JsonField<String>? = null
        private var recordType: JsonField<RecordType>? = null
        private var serviceAccountTokenRules: JsonField<IamServiceAccountTokenRules>? = null
        private var updatedAt: JsonField<OffsetDateTime>? = null
        private var v2ApiKeyRules: JsonField<IamV2ApiKeyRules>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(iamSettings: IamSettings) = apply {
            enabled = iamSettings.enabled
            organizationId = iamSettings.organizationId
            recordType = iamSettings.recordType
            serviceAccountTokenRules = iamSettings.serviceAccountTokenRules
            updatedAt = iamSettings.updatedAt
            v2ApiKeyRules = iamSettings.v2ApiKeyRules
            additionalProperties = iamSettings.additionalProperties.toMutableMap()
        }

        /**
         * Whether IAM is enabled, so that granted roles decide what the organization's users and
         * service accounts may do.
         */
        fun enabled(enabled: Boolean) = enabled(JsonField.of(enabled))

        /**
         * Sets [Builder.enabled] to an arbitrary JSON value.
         *
         * You should usually call [Builder.enabled] with a well-typed [Boolean] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun enabled(enabled: JsonField<Boolean>) = apply { this.enabled = enabled }

        /** The organization the settings belong to. */
        fun organizationId(organizationId: String) = organizationId(JsonField.of(organizationId))

        /**
         * Sets [Builder.organizationId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.organizationId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun organizationId(organizationId: JsonField<String>) = apply {
            this.organizationId = organizationId
        }

        /** Identifies the type of the resource. */
        fun recordType(recordType: RecordType) = recordType(JsonField.of(recordType))

        /**
         * Sets [Builder.recordType] to an arbitrary JSON value.
         *
         * You should usually call [Builder.recordType] with a well-typed [RecordType] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun recordType(recordType: JsonField<RecordType>) = apply { this.recordType = recordType }

        fun serviceAccountTokenRules(serviceAccountTokenRules: IamServiceAccountTokenRules) =
            serviceAccountTokenRules(JsonField.of(serviceAccountTokenRules))

        /**
         * Sets [Builder.serviceAccountTokenRules] to an arbitrary JSON value.
         *
         * You should usually call [Builder.serviceAccountTokenRules] with a well-typed
         * [IamServiceAccountTokenRules] value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
         */
        fun serviceAccountTokenRules(
            serviceAccountTokenRules: JsonField<IamServiceAccountTokenRules>
        ) = apply { this.serviceAccountTokenRules = serviceAccountTokenRules }

        /** When the settings were last changed. `null` until they are first changed. */
        fun updatedAt(updatedAt: OffsetDateTime?) = updatedAt(JsonField.ofNullable(updatedAt))

        /** Alias for calling [Builder.updatedAt] with `updatedAt.orElse(null)`. */
        fun updatedAt(updatedAt: Optional<OffsetDateTime>) = updatedAt(updatedAt.getOrNull())

        /**
         * Sets [Builder.updatedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.updatedAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun updatedAt(updatedAt: JsonField<OffsetDateTime>) = apply { this.updatedAt = updatedAt }

        fun v2ApiKeyRules(v2ApiKeyRules: IamV2ApiKeyRules) =
            v2ApiKeyRules(JsonField.of(v2ApiKeyRules))

        /**
         * Sets [Builder.v2ApiKeyRules] to an arbitrary JSON value.
         *
         * You should usually call [Builder.v2ApiKeyRules] with a well-typed [IamV2ApiKeyRules]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun v2ApiKeyRules(v2ApiKeyRules: JsonField<IamV2ApiKeyRules>) = apply {
            this.v2ApiKeyRules = v2ApiKeyRules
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
         * Returns an immutable instance of [IamSettings].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .enabled()
         * .organizationId()
         * .recordType()
         * .serviceAccountTokenRules()
         * .updatedAt()
         * .v2ApiKeyRules()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): IamSettings =
            IamSettings(
                checkRequired("enabled", enabled),
                checkRequired("organizationId", organizationId),
                checkRequired("recordType", recordType),
                checkRequired("serviceAccountTokenRules", serviceAccountTokenRules),
                checkRequired("updatedAt", updatedAt),
                checkRequired("v2ApiKeyRules", v2ApiKeyRules),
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
    fun validate(): IamSettings = apply {
        if (validated) {
            return@apply
        }

        enabled()
        organizationId()
        recordType().validate()
        serviceAccountTokenRules().validate()
        updatedAt()
        v2ApiKeyRules().validate()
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
        (if (enabled.asKnown().isPresent) 1 else 0) +
            (if (organizationId.asKnown().isPresent) 1 else 0) +
            (recordType.asKnown().getOrNull()?.validity() ?: 0) +
            (serviceAccountTokenRules.asKnown().getOrNull()?.validity() ?: 0) +
            (if (updatedAt.asKnown().isPresent) 1 else 0) +
            (v2ApiKeyRules.asKnown().getOrNull()?.validity() ?: 0)

    /** Identifies the type of the resource. */
    class RecordType @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val IAM_SETTINGS = of("iam_settings")

            @JvmStatic fun of(value: String) = RecordType(JsonField.of(value))
        }

        /** An enum containing [RecordType]'s known values. */
        enum class Known {
            IAM_SETTINGS
        }

        /**
         * An enum containing [RecordType]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [RecordType] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            IAM_SETTINGS,
            /**
             * An enum member indicating that [RecordType] was instantiated with an unknown value.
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
                IAM_SETTINGS -> Value.IAM_SETTINGS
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
                IAM_SETTINGS -> Known.IAM_SETTINGS
                else -> throw TelnyxInvalidDataException("Unknown RecordType: $value")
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
        fun validate(): RecordType = apply {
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

            return other is RecordType && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is IamSettings &&
            enabled == other.enabled &&
            organizationId == other.organizationId &&
            recordType == other.recordType &&
            serviceAccountTokenRules == other.serviceAccountTokenRules &&
            updatedAt == other.updatedAt &&
            v2ApiKeyRules == other.v2ApiKeyRules &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            enabled,
            organizationId,
            recordType,
            serviceAccountTokenRules,
            updatedAt,
            v2ApiKeyRules,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "IamSettings{enabled=$enabled, organizationId=$organizationId, recordType=$recordType, serviceAccountTokenRules=$serviceAccountTokenRules, updatedAt=$updatedAt, v2ApiKeyRules=$v2ApiKeyRules, additionalProperties=$additionalProperties}"
}
