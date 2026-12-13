// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.roles.statements

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.telnyx.sdk.core.Enum
import com.telnyx.sdk.core.ExcludeMissing
import com.telnyx.sdk.core.JsonField
import com.telnyx.sdk.core.JsonMissing
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.Params
import com.telnyx.sdk.core.checkKnown
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.core.http.QueryParams
import com.telnyx.sdk.core.toImmutable
import com.telnyx.sdk.errors.TelnyxInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Adds one statement to a role. A statement has an effect, `allow` unless it says `deny`, and a
 * list of actions: exact action IDs, wildcards such as `number_order.*`, or `*`. Every entry must
 * match the catalog, and there is no upper limit on the number of entries. A role can hold both an
 * allow and a deny, such as an allow of `number.*` and a deny of `number.delete`. A statement can
 * also carry `conditions.ip`, a list of IPv4 or IPv6 addresses or CIDR ranges, and then applies
 * only to requests from those addresses. A change applies to new requests within five seconds.
 *
 * Its action is `iam_roles.update`. The organization owner can always call this endpoint. Once the
 * organization has enabled IAM, so can a user whose roles allow the action. Service account tokens
 * get `403`.
 */
class StatementCreateParams
private constructor(
    private val roleId: String?,
    private val body: Body,
    private val additionalHeaders: com.telnyx.sdk.core.http.Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun roleId(): Optional<String> = Optional.ofNullable(roleId)

    /**
     * Exact action IDs from `GET /v2/iam/actions`, wildcards such as `number_order.*`, which covers
     * every action ID that starts with `number_order.`, or `*`, which covers every action. Every
     * entry must match the catalog. Duplicates are removed.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun actions(): List<String> = body.actions()

    /**
     * Optional conditions. Without them, the statement applies to every request.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun conditions(): Optional<IamRoleStatementConditions> = body.conditions()

    /**
     * Whether the statement allows or denies its actions.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun effect(): Optional<Effect> = body.effect()

    /**
     * Returns the raw JSON value of [actions].
     *
     * Unlike [actions], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _actions(): JsonField<List<String>> = body._actions()

    /**
     * Returns the raw JSON value of [conditions].
     *
     * Unlike [conditions], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _conditions(): JsonField<IamRoleStatementConditions> = body._conditions()

    /**
     * Returns the raw JSON value of [effect].
     *
     * Unlike [effect], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _effect(): JsonField<Effect> = body._effect()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): com.telnyx.sdk.core.http.Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [StatementCreateParams].
         *
         * The following fields are required:
         * ```java
         * .actions()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [StatementCreateParams]. */
    class Builder internal constructor() {

        private var roleId: String? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: com.telnyx.sdk.core.http.Headers.Builder =
            com.telnyx.sdk.core.http.Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(statementCreateParams: StatementCreateParams) = apply {
            roleId = statementCreateParams.roleId
            body = statementCreateParams.body.toBuilder()
            additionalHeaders = statementCreateParams.additionalHeaders.toBuilder()
            additionalQueryParams = statementCreateParams.additionalQueryParams.toBuilder()
        }

        fun roleId(roleId: String?) = apply { this.roleId = roleId }

        /** Alias for calling [Builder.roleId] with `roleId.orElse(null)`. */
        fun roleId(roleId: Optional<String>) = roleId(roleId.getOrNull())

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [actions]
         * - [conditions]
         * - [effect]
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /**
         * Exact action IDs from `GET /v2/iam/actions`, wildcards such as `number_order.*`, which
         * covers every action ID that starts with `number_order.`, or `*`, which covers every
         * action. Every entry must match the catalog. Duplicates are removed.
         */
        fun actions(actions: List<String>) = apply { body.actions(actions) }

        /**
         * Sets [Builder.actions] to an arbitrary JSON value.
         *
         * You should usually call [Builder.actions] with a well-typed `List<String>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun actions(actions: JsonField<List<String>>) = apply { body.actions(actions) }

        /**
         * Adds a single [String] to [actions].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addAction(action: String) = apply { body.addAction(action) }

        /** Optional conditions. Without them, the statement applies to every request. */
        fun conditions(conditions: IamRoleStatementConditions) = apply {
            body.conditions(conditions)
        }

        /**
         * Sets [Builder.conditions] to an arbitrary JSON value.
         *
         * You should usually call [Builder.conditions] with a well-typed
         * [IamRoleStatementConditions] value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
         */
        fun conditions(conditions: JsonField<IamRoleStatementConditions>) = apply {
            body.conditions(conditions)
        }

        /** Whether the statement allows or denies its actions. */
        fun effect(effect: Effect) = apply { body.effect(effect) }

        /**
         * Sets [Builder.effect] to an arbitrary JSON value.
         *
         * You should usually call [Builder.effect] with a well-typed [Effect] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun effect(effect: JsonField<Effect>) = apply { body.effect(effect) }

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
         * Returns an immutable instance of [StatementCreateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .actions()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): StatementCreateParams =
            StatementCreateParams(
                roleId,
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> roleId ?: ""
            else -> ""
        }

    override fun _headers(): com.telnyx.sdk.core.http.Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val actions: JsonField<List<String>>,
        private val conditions: JsonField<IamRoleStatementConditions>,
        private val effect: JsonField<Effect>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("actions")
            @ExcludeMissing
            actions: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("conditions")
            @ExcludeMissing
            conditions: JsonField<IamRoleStatementConditions> = JsonMissing.of(),
            @JsonProperty("effect") @ExcludeMissing effect: JsonField<Effect> = JsonMissing.of(),
        ) : this(actions, conditions, effect, mutableMapOf())

        /**
         * Exact action IDs from `GET /v2/iam/actions`, wildcards such as `number_order.*`, which
         * covers every action ID that starts with `number_order.`, or `*`, which covers every
         * action. Every entry must match the catalog. Duplicates are removed.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun actions(): List<String> = actions.getRequired("actions")

        /**
         * Optional conditions. Without them, the statement applies to every request.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun conditions(): Optional<IamRoleStatementConditions> =
            conditions.getOptional("conditions")

        /**
         * Whether the statement allows or denies its actions.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun effect(): Optional<Effect> = effect.getOptional("effect")

        /**
         * Returns the raw JSON value of [actions].
         *
         * Unlike [actions], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("actions") @ExcludeMissing fun _actions(): JsonField<List<String>> = actions

        /**
         * Returns the raw JSON value of [conditions].
         *
         * Unlike [conditions], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("conditions")
        @ExcludeMissing
        fun _conditions(): JsonField<IamRoleStatementConditions> = conditions

        /**
         * Returns the raw JSON value of [effect].
         *
         * Unlike [effect], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("effect") @ExcludeMissing fun _effect(): JsonField<Effect> = effect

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
             * .actions()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var actions: JsonField<MutableList<String>>? = null
            private var conditions: JsonField<IamRoleStatementConditions> = JsonMissing.of()
            private var effect: JsonField<Effect> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                actions = body.actions.map { it.toMutableList() }
                conditions = body.conditions
                effect = body.effect
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /**
             * Exact action IDs from `GET /v2/iam/actions`, wildcards such as `number_order.*`,
             * which covers every action ID that starts with `number_order.`, or `*`, which covers
             * every action. Every entry must match the catalog. Duplicates are removed.
             */
            fun actions(actions: List<String>) = actions(JsonField.of(actions))

            /**
             * Sets [Builder.actions] to an arbitrary JSON value.
             *
             * You should usually call [Builder.actions] with a well-typed `List<String>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun actions(actions: JsonField<List<String>>) = apply {
                this.actions = actions.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [actions].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addAction(action: String) = apply {
                actions =
                    (actions ?: JsonField.of(mutableListOf())).also {
                        checkKnown("actions", it).add(action)
                    }
            }

            /** Optional conditions. Without them, the statement applies to every request. */
            fun conditions(conditions: IamRoleStatementConditions) =
                conditions(JsonField.of(conditions))

            /**
             * Sets [Builder.conditions] to an arbitrary JSON value.
             *
             * You should usually call [Builder.conditions] with a well-typed
             * [IamRoleStatementConditions] value instead. This method is primarily for setting the
             * field to an undocumented or not yet supported value.
             */
            fun conditions(conditions: JsonField<IamRoleStatementConditions>) = apply {
                this.conditions = conditions
            }

            /** Whether the statement allows or denies its actions. */
            fun effect(effect: Effect) = effect(JsonField.of(effect))

            /**
             * Sets [Builder.effect] to an arbitrary JSON value.
             *
             * You should usually call [Builder.effect] with a well-typed [Effect] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun effect(effect: JsonField<Effect>) = apply { this.effect = effect }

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
             * .actions()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Body =
                Body(
                    checkRequired("actions", actions).map { it.toImmutable() },
                    conditions,
                    effect,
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

            actions()
            conditions().ifPresent { it.validate() }
            effect().ifPresent { it.validate() }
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
            (actions.asKnown().getOrNull()?.size ?: 0) +
                (conditions.asKnown().getOrNull()?.validity() ?: 0) +
                (effect.asKnown().getOrNull()?.validity() ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                actions == other.actions &&
                conditions == other.conditions &&
                effect == other.effect &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(actions, conditions, effect, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{actions=$actions, conditions=$conditions, effect=$effect, additionalProperties=$additionalProperties}"
    }

    /** Whether the statement allows or denies its actions. */
    class Effect @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val ALLOW = of("allow")

            @JvmField val DENY = of("deny")

            @JvmStatic fun of(value: String) = Effect(JsonField.of(value))
        }

        /** An enum containing [Effect]'s known values. */
        enum class Known {
            ALLOW,
            DENY,
        }

        /**
         * An enum containing [Effect]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Effect] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            ALLOW,
            DENY,
            /** An enum member indicating that [Effect] was instantiated with an unknown value. */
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
                ALLOW -> Value.ALLOW
                DENY -> Value.DENY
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
                ALLOW -> Known.ALLOW
                DENY -> Known.DENY
                else -> throw TelnyxInvalidDataException("Unknown Effect: $value")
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
        fun validate(): Effect = apply {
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

            return other is Effect && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is StatementCreateParams &&
            roleId == other.roleId &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(roleId, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "StatementCreateParams{roleId=$roleId, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
