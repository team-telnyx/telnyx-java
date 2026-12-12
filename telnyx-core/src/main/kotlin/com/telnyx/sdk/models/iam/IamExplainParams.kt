// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam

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
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.core.http.QueryParams
import com.telnyx.sdk.errors.TelnyxInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Returns what IAM decides for one action and one user or service account of the organization, from
 * the principal's current grants, with the roles behind the decision. Nothing is changed.
 *
 * The action is an exact action ID, and a wildcard or an unknown action answers `422`. Explain
 * decides for the principal, not for a credential, so it does not apply an API key's scope. While
 * the organization has enabled IAM, explain applies the organization's guardrail, to the owner too.
 * For a user other than the owner and one of the seven actions a signed-in user always keeps, it
 * answers `allow` whether or not IAM is enabled. Explain does not check that the principal exists,
 * so an unknown ID is decided like a principal without grants.
 *
 * Its action is `iam.explain`. The organization owner can always call this endpoint. Once the
 * organization has enabled IAM, so can a user whose roles allow the action. Service account tokens
 * get `403`.
 */
class IamExplainParams
private constructor(
    private val body: Body,
    private val additionalHeaders: com.telnyx.sdk.core.http.Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /**
     * An exact action ID from the catalog. A wildcard is refused.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun action(): String = body.action()

    /**
     * Authentication method of the hypothetical request. Actual API-key scopes are not evaluated.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun authMethod(): AuthMethod = body.authMethod()

    /**
     * The ID of the user or service account to decide for.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun principalId(): String = body.principalId()

    /**
     * Whether the principal is a user or a service account.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun principalType(): PrincipalType = body.principalType()

    /**
     * The client IPv4 or IPv6 address to decide for, without a CIDR prefix. Without it, a matching
     * statement with an IP condition counts as a deny.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun ip(): Optional<String> = body.ip()

    /**
     * Returns the raw JSON value of [action].
     *
     * Unlike [action], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _action(): JsonField<String> = body._action()

    /**
     * Returns the raw JSON value of [authMethod].
     *
     * Unlike [authMethod], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _authMethod(): JsonField<AuthMethod> = body._authMethod()

    /**
     * Returns the raw JSON value of [principalId].
     *
     * Unlike [principalId], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _principalId(): JsonField<String> = body._principalId()

    /**
     * Returns the raw JSON value of [principalType].
     *
     * Unlike [principalType], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _principalType(): JsonField<PrincipalType> = body._principalType()

    /**
     * Returns the raw JSON value of [ip].
     *
     * Unlike [ip], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _ip(): JsonField<String> = body._ip()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): com.telnyx.sdk.core.http.Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [IamExplainParams].
         *
         * The following fields are required:
         * ```java
         * .action()
         * .authMethod()
         * .principalId()
         * .principalType()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [IamExplainParams]. */
    class Builder internal constructor() {

        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: com.telnyx.sdk.core.http.Headers.Builder =
            com.telnyx.sdk.core.http.Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(iamExplainParams: IamExplainParams) = apply {
            body = iamExplainParams.body.toBuilder()
            additionalHeaders = iamExplainParams.additionalHeaders.toBuilder()
            additionalQueryParams = iamExplainParams.additionalQueryParams.toBuilder()
        }

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [action]
         * - [authMethod]
         * - [principalId]
         * - [principalType]
         * - [ip]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /** An exact action ID from the catalog. A wildcard is refused. */
        fun action(action: String) = apply { body.action(action) }

        /**
         * Sets [Builder.action] to an arbitrary JSON value.
         *
         * You should usually call [Builder.action] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun action(action: JsonField<String>) = apply { body.action(action) }

        /**
         * Authentication method of the hypothetical request. Actual API-key scopes are not
         * evaluated.
         */
        fun authMethod(authMethod: AuthMethod) = apply { body.authMethod(authMethod) }

        /**
         * Sets [Builder.authMethod] to an arbitrary JSON value.
         *
         * You should usually call [Builder.authMethod] with a well-typed [AuthMethod] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun authMethod(authMethod: JsonField<AuthMethod>) = apply { body.authMethod(authMethod) }

        /** The ID of the user or service account to decide for. */
        fun principalId(principalId: String) = apply { body.principalId(principalId) }

        /**
         * Sets [Builder.principalId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.principalId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun principalId(principalId: JsonField<String>) = apply { body.principalId(principalId) }

        /** Whether the principal is a user or a service account. */
        fun principalType(principalType: PrincipalType) = apply {
            body.principalType(principalType)
        }

        /**
         * Sets [Builder.principalType] to an arbitrary JSON value.
         *
         * You should usually call [Builder.principalType] with a well-typed [PrincipalType] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun principalType(principalType: JsonField<PrincipalType>) = apply {
            body.principalType(principalType)
        }

        /**
         * The client IPv4 or IPv6 address to decide for, without a CIDR prefix. Without it, a
         * matching statement with an IP condition counts as a deny.
         */
        fun ip(ip: String?) = apply { body.ip(ip) }

        /** Alias for calling [Builder.ip] with `ip.orElse(null)`. */
        fun ip(ip: Optional<String>) = ip(ip.getOrNull())

        /**
         * Sets [Builder.ip] to an arbitrary JSON value.
         *
         * You should usually call [Builder.ip] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun ip(ip: JsonField<String>) = apply { body.ip(ip) }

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
         * Returns an immutable instance of [IamExplainParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .action()
         * .authMethod()
         * .principalId()
         * .principalType()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): IamExplainParams =
            IamExplainParams(body.build(), additionalHeaders.build(), additionalQueryParams.build())
    }

    fun _body(): Body = body

    override fun _headers(): com.telnyx.sdk.core.http.Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val action: JsonField<String>,
        private val authMethod: JsonField<AuthMethod>,
        private val principalId: JsonField<String>,
        private val principalType: JsonField<PrincipalType>,
        private val ip: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("action") @ExcludeMissing action: JsonField<String> = JsonMissing.of(),
            @JsonProperty("auth_method")
            @ExcludeMissing
            authMethod: JsonField<AuthMethod> = JsonMissing.of(),
            @JsonProperty("principal_id")
            @ExcludeMissing
            principalId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("principal_type")
            @ExcludeMissing
            principalType: JsonField<PrincipalType> = JsonMissing.of(),
            @JsonProperty("ip") @ExcludeMissing ip: JsonField<String> = JsonMissing.of(),
        ) : this(action, authMethod, principalId, principalType, ip, mutableMapOf())

        /**
         * An exact action ID from the catalog. A wildcard is refused.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun action(): String = action.getRequired("action")

        /**
         * Authentication method of the hypothetical request. Actual API-key scopes are not
         * evaluated.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun authMethod(): AuthMethod = authMethod.getRequired("auth_method")

        /**
         * The ID of the user or service account to decide for.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun principalId(): String = principalId.getRequired("principal_id")

        /**
         * Whether the principal is a user or a service account.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun principalType(): PrincipalType = principalType.getRequired("principal_type")

        /**
         * The client IPv4 or IPv6 address to decide for, without a CIDR prefix. Without it, a
         * matching statement with an IP condition counts as a deny.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun ip(): Optional<String> = ip.getOptional("ip")

        /**
         * Returns the raw JSON value of [action].
         *
         * Unlike [action], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("action") @ExcludeMissing fun _action(): JsonField<String> = action

        /**
         * Returns the raw JSON value of [authMethod].
         *
         * Unlike [authMethod], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("auth_method")
        @ExcludeMissing
        fun _authMethod(): JsonField<AuthMethod> = authMethod

        /**
         * Returns the raw JSON value of [principalId].
         *
         * Unlike [principalId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("principal_id")
        @ExcludeMissing
        fun _principalId(): JsonField<String> = principalId

        /**
         * Returns the raw JSON value of [principalType].
         *
         * Unlike [principalType], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("principal_type")
        @ExcludeMissing
        fun _principalType(): JsonField<PrincipalType> = principalType

        /**
         * Returns the raw JSON value of [ip].
         *
         * Unlike [ip], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("ip") @ExcludeMissing fun _ip(): JsonField<String> = ip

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
             * .action()
             * .authMethod()
             * .principalId()
             * .principalType()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var action: JsonField<String>? = null
            private var authMethod: JsonField<AuthMethod>? = null
            private var principalId: JsonField<String>? = null
            private var principalType: JsonField<PrincipalType>? = null
            private var ip: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                action = body.action
                authMethod = body.authMethod
                principalId = body.principalId
                principalType = body.principalType
                ip = body.ip
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /** An exact action ID from the catalog. A wildcard is refused. */
            fun action(action: String) = action(JsonField.of(action))

            /**
             * Sets [Builder.action] to an arbitrary JSON value.
             *
             * You should usually call [Builder.action] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun action(action: JsonField<String>) = apply { this.action = action }

            /**
             * Authentication method of the hypothetical request. Actual API-key scopes are not
             * evaluated.
             */
            fun authMethod(authMethod: AuthMethod) = authMethod(JsonField.of(authMethod))

            /**
             * Sets [Builder.authMethod] to an arbitrary JSON value.
             *
             * You should usually call [Builder.authMethod] with a well-typed [AuthMethod] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun authMethod(authMethod: JsonField<AuthMethod>) = apply {
                this.authMethod = authMethod
            }

            /** The ID of the user or service account to decide for. */
            fun principalId(principalId: String) = principalId(JsonField.of(principalId))

            /**
             * Sets [Builder.principalId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.principalId] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun principalId(principalId: JsonField<String>) = apply {
                this.principalId = principalId
            }

            /** Whether the principal is a user or a service account. */
            fun principalType(principalType: PrincipalType) =
                principalType(JsonField.of(principalType))

            /**
             * Sets [Builder.principalType] to an arbitrary JSON value.
             *
             * You should usually call [Builder.principalType] with a well-typed [PrincipalType]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun principalType(principalType: JsonField<PrincipalType>) = apply {
                this.principalType = principalType
            }

            /**
             * The client IPv4 or IPv6 address to decide for, without a CIDR prefix. Without it, a
             * matching statement with an IP condition counts as a deny.
             */
            fun ip(ip: String?) = ip(JsonField.ofNullable(ip))

            /** Alias for calling [Builder.ip] with `ip.orElse(null)`. */
            fun ip(ip: Optional<String>) = ip(ip.getOrNull())

            /**
             * Sets [Builder.ip] to an arbitrary JSON value.
             *
             * You should usually call [Builder.ip] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun ip(ip: JsonField<String>) = apply { this.ip = ip }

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
             * .action()
             * .authMethod()
             * .principalId()
             * .principalType()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Body =
                Body(
                    checkRequired("action", action),
                    checkRequired("authMethod", authMethod),
                    checkRequired("principalId", principalId),
                    checkRequired("principalType", principalType),
                    ip,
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

            action()
            authMethod().validate()
            principalId()
            principalType().validate()
            ip()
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
            (if (action.asKnown().isPresent) 1 else 0) +
                (authMethod.asKnown().getOrNull()?.validity() ?: 0) +
                (if (principalId.asKnown().isPresent) 1 else 0) +
                (principalType.asKnown().getOrNull()?.validity() ?: 0) +
                (if (ip.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                action == other.action &&
                authMethod == other.authMethod &&
                principalId == other.principalId &&
                principalType == other.principalType &&
                ip == other.ip &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(action, authMethod, principalId, principalType, ip, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{action=$action, authMethod=$authMethod, principalId=$principalId, principalType=$principalType, ip=$ip, additionalProperties=$additionalProperties}"
    }

    /**
     * Authentication method of the hypothetical request. Actual API-key scopes are not evaluated.
     */
    class AuthMethod @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val V2_API_KEY = of("v2_api_key")

            @JvmField val OAUTH2 = of("oauth2")

            @JvmField val SERVICE_ACCOUNT_TOKEN = of("service_account_token")

            @JvmField val WORKLOAD_IDENTITY_TOKEN = of("workload_identity_token")

            @JvmStatic fun of(value: String) = AuthMethod(JsonField.of(value))
        }

        /** An enum containing [AuthMethod]'s known values. */
        enum class Known {
            V2_API_KEY,
            OAUTH2,
            SERVICE_ACCOUNT_TOKEN,
            WORKLOAD_IDENTITY_TOKEN,
        }

        /**
         * An enum containing [AuthMethod]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [AuthMethod] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            V2_API_KEY,
            OAUTH2,
            SERVICE_ACCOUNT_TOKEN,
            WORKLOAD_IDENTITY_TOKEN,
            /**
             * An enum member indicating that [AuthMethod] was instantiated with an unknown value.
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
                V2_API_KEY -> Value.V2_API_KEY
                OAUTH2 -> Value.OAUTH2
                SERVICE_ACCOUNT_TOKEN -> Value.SERVICE_ACCOUNT_TOKEN
                WORKLOAD_IDENTITY_TOKEN -> Value.WORKLOAD_IDENTITY_TOKEN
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
                V2_API_KEY -> Known.V2_API_KEY
                OAUTH2 -> Known.OAUTH2
                SERVICE_ACCOUNT_TOKEN -> Known.SERVICE_ACCOUNT_TOKEN
                WORKLOAD_IDENTITY_TOKEN -> Known.WORKLOAD_IDENTITY_TOKEN
                else -> throw TelnyxInvalidDataException("Unknown AuthMethod: $value")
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
        fun validate(): AuthMethod = apply {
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

            return other is AuthMethod && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /** Whether the principal is a user or a service account. */
    class PrincipalType @JsonCreator private constructor(private val value: JsonField<String>) :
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

            @JvmField val USER = of("user")

            @JvmField val SERVICE_ACCOUNT = of("service_account")

            @JvmStatic fun of(value: String) = PrincipalType(JsonField.of(value))
        }

        /** An enum containing [PrincipalType]'s known values. */
        enum class Known {
            USER,
            SERVICE_ACCOUNT,
        }

        /**
         * An enum containing [PrincipalType]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [PrincipalType] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            USER,
            SERVICE_ACCOUNT,
            /**
             * An enum member indicating that [PrincipalType] was instantiated with an unknown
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
                USER -> Value.USER
                SERVICE_ACCOUNT -> Value.SERVICE_ACCOUNT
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
                USER -> Known.USER
                SERVICE_ACCOUNT -> Known.SERVICE_ACCOUNT
                else -> throw TelnyxInvalidDataException("Unknown PrincipalType: $value")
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
        fun validate(): PrincipalType = apply {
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

            return other is PrincipalType && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is IamExplainParams &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int = Objects.hash(body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "IamExplainParams{body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
