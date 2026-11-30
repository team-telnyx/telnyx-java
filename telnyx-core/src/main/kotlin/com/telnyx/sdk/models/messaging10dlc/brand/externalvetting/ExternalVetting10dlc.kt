// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.messaging10dlc.brand.externalvetting

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.telnyx.sdk.core.Enum
import com.telnyx.sdk.core.ExcludeMissing
import com.telnyx.sdk.core.JsonField
import com.telnyx.sdk.core.JsonMissing
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.errors.TelnyxInvalidDataException
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class ExternalVetting10dlc
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val createDate: JsonField<String>,
    private val evpId: JsonField<String>,
    private val expirationDate: JsonField<OffsetDateTime>,
    private val validUntil: JsonField<OffsetDateTime>,
    private val vettedDate: JsonField<String>,
    private val vettingClass: JsonField<String>,
    private val vettingId: JsonField<String>,
    private val vettingScore: JsonField<Long>,
    private val vettingStatus: JsonField<VettingStatus>,
    private val vettingToken: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("createDate")
        @ExcludeMissing
        createDate: JsonField<String> = JsonMissing.of(),
        @JsonProperty("evpId") @ExcludeMissing evpId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("expirationDate")
        @ExcludeMissing
        expirationDate: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("validUntil")
        @ExcludeMissing
        validUntil: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("vettedDate")
        @ExcludeMissing
        vettedDate: JsonField<String> = JsonMissing.of(),
        @JsonProperty("vettingClass")
        @ExcludeMissing
        vettingClass: JsonField<String> = JsonMissing.of(),
        @JsonProperty("vettingId") @ExcludeMissing vettingId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("vettingScore")
        @ExcludeMissing
        vettingScore: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("vettingStatus")
        @ExcludeMissing
        vettingStatus: JsonField<VettingStatus> = JsonMissing.of(),
        @JsonProperty("vettingToken")
        @ExcludeMissing
        vettingToken: JsonField<String> = JsonMissing.of(),
    ) : this(
        createDate,
        evpId,
        expirationDate,
        validUntil,
        vettedDate,
        vettingClass,
        vettingId,
        vettingScore,
        vettingStatus,
        vettingToken,
        mutableMapOf(),
    )

    /**
     * Vetting submission date. This is the date when the vetting request is generated in ISO 8601
     * format.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun createDate(): Optional<String> = createDate.getOptional("createDate")

    /**
     * External vetting provider ID for the brand.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun evpId(): Optional<String> = evpId.getOptional("evpId")

    /**
     * Date the vet actually expired, in ISO 8601 format. Null while the record is active, and can
     * also be null on some expired records.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun expirationDate(): Optional<OffsetDateTime> = expirationDate.getOptional("expirationDate")

    /**
     * Expiry date assigned to the vet by the vetting provider, in ISO 8601 format. This may differ
     * from the date the vet actually expired (see expirationDate).
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun validUntil(): Optional<OffsetDateTime> = validUntil.getOptional("validUntil")

    /**
     * Vetting effective date. This is the date when vetting was completed, or the starting
     * effective date in ISO 8601 format. If this date is missing, then the vetting was not complete
     * or not valid.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun vettedDate(): Optional<String> = vettedDate.getOptional("vettedDate")

    /**
     * Identifies the vetting classification.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun vettingClass(): Optional<String> = vettingClass.getOptional("vettingClass")

    /**
     * Unique ID that identifies a vetting transaction performed by a vetting provider. This ID is
     * provided by the vetting provider at time of vetting.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun vettingId(): Optional<String> = vettingId.getOptional("vettingId")

    /**
     * Vetting score ranging from 0-100.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun vettingScore(): Optional<Long> = vettingScore.getOptional("vettingScore")

    /**
     * Status of the vetting record.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun vettingStatus(): Optional<VettingStatus> = vettingStatus.getOptional("vettingStatus")

    /**
     * Required by some providers for vetting record confirmation.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun vettingToken(): Optional<String> = vettingToken.getOptional("vettingToken")

    /**
     * Returns the raw JSON value of [createDate].
     *
     * Unlike [createDate], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("createDate") @ExcludeMissing fun _createDate(): JsonField<String> = createDate

    /**
     * Returns the raw JSON value of [evpId].
     *
     * Unlike [evpId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("evpId") @ExcludeMissing fun _evpId(): JsonField<String> = evpId

    /**
     * Returns the raw JSON value of [expirationDate].
     *
     * Unlike [expirationDate], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("expirationDate")
    @ExcludeMissing
    fun _expirationDate(): JsonField<OffsetDateTime> = expirationDate

    /**
     * Returns the raw JSON value of [validUntil].
     *
     * Unlike [validUntil], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("validUntil")
    @ExcludeMissing
    fun _validUntil(): JsonField<OffsetDateTime> = validUntil

    /**
     * Returns the raw JSON value of [vettedDate].
     *
     * Unlike [vettedDate], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("vettedDate") @ExcludeMissing fun _vettedDate(): JsonField<String> = vettedDate

    /**
     * Returns the raw JSON value of [vettingClass].
     *
     * Unlike [vettingClass], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("vettingClass")
    @ExcludeMissing
    fun _vettingClass(): JsonField<String> = vettingClass

    /**
     * Returns the raw JSON value of [vettingId].
     *
     * Unlike [vettingId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("vettingId") @ExcludeMissing fun _vettingId(): JsonField<String> = vettingId

    /**
     * Returns the raw JSON value of [vettingScore].
     *
     * Unlike [vettingScore], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("vettingScore")
    @ExcludeMissing
    fun _vettingScore(): JsonField<Long> = vettingScore

    /**
     * Returns the raw JSON value of [vettingStatus].
     *
     * Unlike [vettingStatus], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("vettingStatus")
    @ExcludeMissing
    fun _vettingStatus(): JsonField<VettingStatus> = vettingStatus

    /**
     * Returns the raw JSON value of [vettingToken].
     *
     * Unlike [vettingToken], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("vettingToken")
    @ExcludeMissing
    fun _vettingToken(): JsonField<String> = vettingToken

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

        /** Returns a mutable builder for constructing an instance of [ExternalVetting10dlc]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ExternalVetting10dlc]. */
    class Builder internal constructor() {

        private var createDate: JsonField<String> = JsonMissing.of()
        private var evpId: JsonField<String> = JsonMissing.of()
        private var expirationDate: JsonField<OffsetDateTime> = JsonMissing.of()
        private var validUntil: JsonField<OffsetDateTime> = JsonMissing.of()
        private var vettedDate: JsonField<String> = JsonMissing.of()
        private var vettingClass: JsonField<String> = JsonMissing.of()
        private var vettingId: JsonField<String> = JsonMissing.of()
        private var vettingScore: JsonField<Long> = JsonMissing.of()
        private var vettingStatus: JsonField<VettingStatus> = JsonMissing.of()
        private var vettingToken: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(externalVetting10dlc: ExternalVetting10dlc) = apply {
            createDate = externalVetting10dlc.createDate
            evpId = externalVetting10dlc.evpId
            expirationDate = externalVetting10dlc.expirationDate
            validUntil = externalVetting10dlc.validUntil
            vettedDate = externalVetting10dlc.vettedDate
            vettingClass = externalVetting10dlc.vettingClass
            vettingId = externalVetting10dlc.vettingId
            vettingScore = externalVetting10dlc.vettingScore
            vettingStatus = externalVetting10dlc.vettingStatus
            vettingToken = externalVetting10dlc.vettingToken
            additionalProperties = externalVetting10dlc.additionalProperties.toMutableMap()
        }

        /**
         * Vetting submission date. This is the date when the vetting request is generated in ISO
         * 8601 format.
         */
        fun createDate(createDate: String) = createDate(JsonField.of(createDate))

        /**
         * Sets [Builder.createDate] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createDate] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun createDate(createDate: JsonField<String>) = apply { this.createDate = createDate }

        /** External vetting provider ID for the brand. */
        fun evpId(evpId: String) = evpId(JsonField.of(evpId))

        /**
         * Sets [Builder.evpId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.evpId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun evpId(evpId: JsonField<String>) = apply { this.evpId = evpId }

        /**
         * Date the vet actually expired, in ISO 8601 format. Null while the record is active, and
         * can also be null on some expired records.
         */
        fun expirationDate(expirationDate: OffsetDateTime?) =
            expirationDate(JsonField.ofNullable(expirationDate))

        /** Alias for calling [Builder.expirationDate] with `expirationDate.orElse(null)`. */
        fun expirationDate(expirationDate: Optional<OffsetDateTime>) =
            expirationDate(expirationDate.getOrNull())

        /**
         * Sets [Builder.expirationDate] to an arbitrary JSON value.
         *
         * You should usually call [Builder.expirationDate] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun expirationDate(expirationDate: JsonField<OffsetDateTime>) = apply {
            this.expirationDate = expirationDate
        }

        /**
         * Expiry date assigned to the vet by the vetting provider, in ISO 8601 format. This may
         * differ from the date the vet actually expired (see expirationDate).
         */
        fun validUntil(validUntil: OffsetDateTime?) = validUntil(JsonField.ofNullable(validUntil))

        /** Alias for calling [Builder.validUntil] with `validUntil.orElse(null)`. */
        fun validUntil(validUntil: Optional<OffsetDateTime>) = validUntil(validUntil.getOrNull())

        /**
         * Sets [Builder.validUntil] to an arbitrary JSON value.
         *
         * You should usually call [Builder.validUntil] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun validUntil(validUntil: JsonField<OffsetDateTime>) = apply {
            this.validUntil = validUntil
        }

        /**
         * Vetting effective date. This is the date when vetting was completed, or the starting
         * effective date in ISO 8601 format. If this date is missing, then the vetting was not
         * complete or not valid.
         */
        fun vettedDate(vettedDate: String) = vettedDate(JsonField.of(vettedDate))

        /**
         * Sets [Builder.vettedDate] to an arbitrary JSON value.
         *
         * You should usually call [Builder.vettedDate] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun vettedDate(vettedDate: JsonField<String>) = apply { this.vettedDate = vettedDate }

        /** Identifies the vetting classification. */
        fun vettingClass(vettingClass: String) = vettingClass(JsonField.of(vettingClass))

        /**
         * Sets [Builder.vettingClass] to an arbitrary JSON value.
         *
         * You should usually call [Builder.vettingClass] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun vettingClass(vettingClass: JsonField<String>) = apply {
            this.vettingClass = vettingClass
        }

        /**
         * Unique ID that identifies a vetting transaction performed by a vetting provider. This ID
         * is provided by the vetting provider at time of vetting.
         */
        fun vettingId(vettingId: String) = vettingId(JsonField.of(vettingId))

        /**
         * Sets [Builder.vettingId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.vettingId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun vettingId(vettingId: JsonField<String>) = apply { this.vettingId = vettingId }

        /** Vetting score ranging from 0-100. */
        fun vettingScore(vettingScore: Long) = vettingScore(JsonField.of(vettingScore))

        /**
         * Sets [Builder.vettingScore] to an arbitrary JSON value.
         *
         * You should usually call [Builder.vettingScore] with a well-typed [Long] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun vettingScore(vettingScore: JsonField<Long>) = apply { this.vettingScore = vettingScore }

        /** Status of the vetting record. */
        fun vettingStatus(vettingStatus: VettingStatus) = vettingStatus(JsonField.of(vettingStatus))

        /**
         * Sets [Builder.vettingStatus] to an arbitrary JSON value.
         *
         * You should usually call [Builder.vettingStatus] with a well-typed [VettingStatus] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun vettingStatus(vettingStatus: JsonField<VettingStatus>) = apply {
            this.vettingStatus = vettingStatus
        }

        /** Required by some providers for vetting record confirmation. */
        fun vettingToken(vettingToken: String) = vettingToken(JsonField.of(vettingToken))

        /**
         * Sets [Builder.vettingToken] to an arbitrary JSON value.
         *
         * You should usually call [Builder.vettingToken] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun vettingToken(vettingToken: JsonField<String>) = apply {
            this.vettingToken = vettingToken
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
         * Returns an immutable instance of [ExternalVetting10dlc].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): ExternalVetting10dlc =
            ExternalVetting10dlc(
                createDate,
                evpId,
                expirationDate,
                validUntil,
                vettedDate,
                vettingClass,
                vettingId,
                vettingScore,
                vettingStatus,
                vettingToken,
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
    fun validate(): ExternalVetting10dlc = apply {
        if (validated) {
            return@apply
        }

        createDate()
        evpId()
        expirationDate()
        validUntil()
        vettedDate()
        vettingClass()
        vettingId()
        vettingScore()
        vettingStatus().ifPresent { it.validate() }
        vettingToken()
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
        (if (createDate.asKnown().isPresent) 1 else 0) +
            (if (evpId.asKnown().isPresent) 1 else 0) +
            (if (expirationDate.asKnown().isPresent) 1 else 0) +
            (if (validUntil.asKnown().isPresent) 1 else 0) +
            (if (vettedDate.asKnown().isPresent) 1 else 0) +
            (if (vettingClass.asKnown().isPresent) 1 else 0) +
            (if (vettingId.asKnown().isPresent) 1 else 0) +
            (if (vettingScore.asKnown().isPresent) 1 else 0) +
            (vettingStatus.asKnown().getOrNull()?.validity() ?: 0) +
            (if (vettingToken.asKnown().isPresent) 1 else 0)

    /** Status of the vetting record. */
    class VettingStatus @JsonCreator private constructor(private val value: JsonField<String>) :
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

            @JvmField val PENDING = of("PENDING")

            @JvmField val UNSCORE = of("UNSCORE")

            @JvmField val ACTIVE = of("ACTIVE")

            @JvmField val FAILED = of("FAILED")

            @JvmField val EXPIRED = of("EXPIRED")

            @JvmStatic fun of(value: String) = VettingStatus(JsonField.of(value))
        }

        /** An enum containing [VettingStatus]'s known values. */
        enum class Known {
            PENDING,
            UNSCORE,
            ACTIVE,
            FAILED,
            EXPIRED,
        }

        /**
         * An enum containing [VettingStatus]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [VettingStatus] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            PENDING,
            UNSCORE,
            ACTIVE,
            FAILED,
            EXPIRED,
            /**
             * An enum member indicating that [VettingStatus] was instantiated with an unknown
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
                PENDING -> Value.PENDING
                UNSCORE -> Value.UNSCORE
                ACTIVE -> Value.ACTIVE
                FAILED -> Value.FAILED
                EXPIRED -> Value.EXPIRED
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
                PENDING -> Known.PENDING
                UNSCORE -> Known.UNSCORE
                ACTIVE -> Known.ACTIVE
                FAILED -> Known.FAILED
                EXPIRED -> Known.EXPIRED
                else -> throw TelnyxInvalidDataException("Unknown VettingStatus: $value")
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
        fun validate(): VettingStatus = apply {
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

            return other is VettingStatus && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ExternalVetting10dlc &&
            createDate == other.createDate &&
            evpId == other.evpId &&
            expirationDate == other.expirationDate &&
            validUntil == other.validUntil &&
            vettedDate == other.vettedDate &&
            vettingClass == other.vettingClass &&
            vettingId == other.vettingId &&
            vettingScore == other.vettingScore &&
            vettingStatus == other.vettingStatus &&
            vettingToken == other.vettingToken &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            createDate,
            evpId,
            expirationDate,
            validUntil,
            vettedDate,
            vettingClass,
            vettingId,
            vettingScore,
            vettingStatus,
            vettingToken,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "ExternalVetting10dlc{createDate=$createDate, evpId=$evpId, expirationDate=$expirationDate, validUntil=$validUntil, vettedDate=$vettedDate, vettingClass=$vettingClass, vettingId=$vettingId, vettingScore=$vettingScore, vettingStatus=$vettingStatus, vettingToken=$vettingToken, additionalProperties=$additionalProperties}"
}
