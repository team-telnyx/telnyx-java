// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.messagingprofiles.autorespconfigs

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
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class MessagingAutoRespConfigCreateSchema
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val countryCode: JsonField<String>,
    private val keywords: JsonField<List<String>>,
    private val op: JsonField<Op>,
    private val respText: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("country_code")
        @ExcludeMissing
        countryCode: JsonField<String> = JsonMissing.of(),
        @JsonProperty("keywords")
        @ExcludeMissing
        keywords: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("op") @ExcludeMissing op: JsonField<Op> = JsonMissing.of(),
        @JsonProperty("resp_text") @ExcludeMissing respText: JsonField<String> = JsonMissing.of(),
    ) : this(countryCode, keywords, op, respText, mutableMapOf())

    /**
     * ISO 3166-1 alpha-2 code of the sender's country the rule applies to, or `*` for every
     * country. A rule for the sender's country takes precedence over a `*` rule, keyword by
     * keyword. A `*` rule must include its `op`'s default keyword, exactly as written: `STOP` for
     * `stop`, `START` for `start`, `HELP` for `info`.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun countryCode(): String = countryCode.getRequired("country_code")

    /**
     * Keywords that trigger this rule, 1 to 20 characters each. Matching ignores case and
     * surrounding spaces, and a keyword can appear in only one rule per messaging profile and
     * `country_code`. Reserved keywords can only be used with one `op`: `STOP`, `STOPALL`, `STOP
     * ALL`, `END`, `CANCEL`, `UNSUBSCRIBE`, `QUIT`, `REVOKE`, `OPT OUT`, `OPTOUT` and `OPT-OUT`
     * with `stop`; `START` and `UNSTOP` with `start`; `HELP` with `info`. A rule created before
     * these limits may keep an existing keyword that breaks them when updated with the same `op`.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun keywords(): List<String> = keywords.getRequired("keywords")

    /**
     * What a matching inbound message does: `stop` opts the sender out (creates a block rule),
     * `start` opts them back in (removes it), and `info` only sends `resp_text`.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun op(): Op = op.getRequired("op")

    /**
     * Reply sent to the sender when the rule matches.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun respText(): Optional<String> = respText.getOptional("resp_text")

    /**
     * Returns the raw JSON value of [countryCode].
     *
     * Unlike [countryCode], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("country_code")
    @ExcludeMissing
    fun _countryCode(): JsonField<String> = countryCode

    /**
     * Returns the raw JSON value of [keywords].
     *
     * Unlike [keywords], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("keywords") @ExcludeMissing fun _keywords(): JsonField<List<String>> = keywords

    /**
     * Returns the raw JSON value of [op].
     *
     * Unlike [op], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("op") @ExcludeMissing fun _op(): JsonField<Op> = op

    /**
     * Returns the raw JSON value of [respText].
     *
     * Unlike [respText], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("resp_text") @ExcludeMissing fun _respText(): JsonField<String> = respText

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
         * [MessagingAutoRespConfigCreateSchema].
         *
         * The following fields are required:
         * ```java
         * .countryCode()
         * .keywords()
         * .op()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [MessagingAutoRespConfigCreateSchema]. */
    class Builder internal constructor() {

        private var countryCode: JsonField<String>? = null
        private var keywords: JsonField<MutableList<String>>? = null
        private var op: JsonField<Op>? = null
        private var respText: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            messagingAutoRespConfigCreateSchema: MessagingAutoRespConfigCreateSchema
        ) = apply {
            countryCode = messagingAutoRespConfigCreateSchema.countryCode
            keywords = messagingAutoRespConfigCreateSchema.keywords.map { it.toMutableList() }
            op = messagingAutoRespConfigCreateSchema.op
            respText = messagingAutoRespConfigCreateSchema.respText
            additionalProperties =
                messagingAutoRespConfigCreateSchema.additionalProperties.toMutableMap()
        }

        /**
         * ISO 3166-1 alpha-2 code of the sender's country the rule applies to, or `*` for every
         * country. A rule for the sender's country takes precedence over a `*` rule, keyword by
         * keyword. A `*` rule must include its `op`'s default keyword, exactly as written: `STOP`
         * for `stop`, `START` for `start`, `HELP` for `info`.
         */
        fun countryCode(countryCode: String) = countryCode(JsonField.of(countryCode))

        /**
         * Sets [Builder.countryCode] to an arbitrary JSON value.
         *
         * You should usually call [Builder.countryCode] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun countryCode(countryCode: JsonField<String>) = apply { this.countryCode = countryCode }

        /**
         * Keywords that trigger this rule, 1 to 20 characters each. Matching ignores case and
         * surrounding spaces, and a keyword can appear in only one rule per messaging profile and
         * `country_code`. Reserved keywords can only be used with one `op`: `STOP`, `STOPALL`,
         * `STOP ALL`, `END`, `CANCEL`, `UNSUBSCRIBE`, `QUIT`, `REVOKE`, `OPT OUT`, `OPTOUT` and
         * `OPT-OUT` with `stop`; `START` and `UNSTOP` with `start`; `HELP` with `info`. A rule
         * created before these limits may keep an existing keyword that breaks them when updated
         * with the same `op`.
         */
        fun keywords(keywords: List<String>) = keywords(JsonField.of(keywords))

        /**
         * Sets [Builder.keywords] to an arbitrary JSON value.
         *
         * You should usually call [Builder.keywords] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun keywords(keywords: JsonField<List<String>>) = apply {
            this.keywords = keywords.map { it.toMutableList() }
        }

        /**
         * Adds a single [String] to [keywords].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addKeyword(keyword: String) = apply {
            keywords =
                (keywords ?: JsonField.of(mutableListOf())).also {
                    checkKnown("keywords", it).add(keyword)
                }
        }

        /**
         * What a matching inbound message does: `stop` opts the sender out (creates a block rule),
         * `start` opts them back in (removes it), and `info` only sends `resp_text`.
         */
        fun op(op: Op) = op(JsonField.of(op))

        /**
         * Sets [Builder.op] to an arbitrary JSON value.
         *
         * You should usually call [Builder.op] with a well-typed [Op] value instead. This method is
         * primarily for setting the field to an undocumented or not yet supported value.
         */
        fun op(op: JsonField<Op>) = apply { this.op = op }

        /** Reply sent to the sender when the rule matches. */
        fun respText(respText: String) = respText(JsonField.of(respText))

        /**
         * Sets [Builder.respText] to an arbitrary JSON value.
         *
         * You should usually call [Builder.respText] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun respText(respText: JsonField<String>) = apply { this.respText = respText }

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
         * Returns an immutable instance of [MessagingAutoRespConfigCreateSchema].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .countryCode()
         * .keywords()
         * .op()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): MessagingAutoRespConfigCreateSchema =
            MessagingAutoRespConfigCreateSchema(
                checkRequired("countryCode", countryCode),
                checkRequired("keywords", keywords).map { it.toImmutable() },
                checkRequired("op", op),
                respText,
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
    fun validate(): MessagingAutoRespConfigCreateSchema = apply {
        if (validated) {
            return@apply
        }

        countryCode()
        keywords()
        op().validate()
        respText()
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
        (if (countryCode.asKnown().isPresent) 1 else 0) +
            (keywords.asKnown().getOrNull()?.size ?: 0) +
            (op.asKnown().getOrNull()?.validity() ?: 0) +
            (if (respText.asKnown().isPresent) 1 else 0)

    /**
     * What a matching inbound message does: `stop` opts the sender out (creates a block rule),
     * `start` opts them back in (removes it), and `info` only sends `resp_text`.
     */
    class Op @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val START = of("start")

            @JvmField val STOP = of("stop")

            @JvmField val INFO = of("info")

            @JvmStatic fun of(value: String) = Op(JsonField.of(value))
        }

        /** An enum containing [Op]'s known values. */
        enum class Known {
            START,
            STOP,
            INFO,
        }

        /**
         * An enum containing [Op]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Op] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            START,
            STOP,
            INFO,
            /** An enum member indicating that [Op] was instantiated with an unknown value. */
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
                START -> Value.START
                STOP -> Value.STOP
                INFO -> Value.INFO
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
                START -> Known.START
                STOP -> Known.STOP
                INFO -> Known.INFO
                else -> throw TelnyxInvalidDataException("Unknown Op: $value")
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
        fun validate(): Op = apply {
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

            return other is Op && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is MessagingAutoRespConfigCreateSchema &&
            countryCode == other.countryCode &&
            keywords == other.keywords &&
            op == other.op &&
            respText == other.respText &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(countryCode, keywords, op, respText, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "MessagingAutoRespConfigCreateSchema{countryCode=$countryCode, keywords=$keywords, op=$op, respText=$respText, additionalProperties=$additionalProperties}"
}
