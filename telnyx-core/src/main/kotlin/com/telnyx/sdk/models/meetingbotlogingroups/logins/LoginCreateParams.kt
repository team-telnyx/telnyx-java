// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.meetingbotlogingroups.logins

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.ObjectCodec
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.SerializerProvider
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.BaseDeserializer
import com.telnyx.sdk.core.BaseSerializer
import com.telnyx.sdk.core.ExcludeMissing
import com.telnyx.sdk.core.JsonField
import com.telnyx.sdk.core.JsonMissing
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.Params
import com.telnyx.sdk.core.allMaxBy
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.core.getOrThrow
import com.telnyx.sdk.core.http.QueryParams
import com.telnyx.sdk.errors.TelnyxInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Add a bot account to a login group, or replace the secret of an address already in the group.
 * Teams logins take `email` and `password`; Google Meet logins take `email`, `certificate`, and
 * `private_key`. Secrets are stored encrypted and never returned. A group holds up to 100 logins.
 */
class LoginCreateParams
private constructor(
    private val id: String?,
    private val body: Body,
    private val additionalHeaders: com.telnyx.sdk.core.http.Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun id(): Optional<String> = Optional.ofNullable(id)

    /**
     * The body depends on the group's platform. Uploading an address that is already in the group
     * replaces its secret and resets its sign-in status.
     */
    fun body(): Body = body

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): com.telnyx.sdk.core.http.Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [LoginCreateParams].
         *
         * The following fields are required:
         * ```java
         * .body()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [LoginCreateParams]. */
    class Builder internal constructor() {

        private var id: String? = null
        private var body: Body? = null
        private var additionalHeaders: com.telnyx.sdk.core.http.Headers.Builder =
            com.telnyx.sdk.core.http.Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(loginCreateParams: LoginCreateParams) = apply {
            id = loginCreateParams.id
            body = loginCreateParams.body
            additionalHeaders = loginCreateParams.additionalHeaders.toBuilder()
            additionalQueryParams = loginCreateParams.additionalQueryParams.toBuilder()
        }

        fun id(id: String?) = apply { this.id = id }

        /** Alias for calling [Builder.id] with `id.orElse(null)`. */
        fun id(id: Optional<String>) = id(id.getOrNull())

        /**
         * The body depends on the group's platform. Uploading an address that is already in the
         * group replaces its secret and resets its sign-in status.
         */
        fun body(body: Body) = apply { this.body = body }

        /** Alias for calling [body] with `Body.ofTeamsLogin(teamsLogin)`. */
        fun body(teamsLogin: Body.TeamsLogin) = body(Body.ofTeamsLogin(teamsLogin))

        /** Alias for calling [body] with `Body.ofGoogleMeetLogin(googleMeetLogin)`. */
        fun body(googleMeetLogin: Body.GoogleMeetLogin) =
            body(Body.ofGoogleMeetLogin(googleMeetLogin))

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
         * Returns an immutable instance of [LoginCreateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .body()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): LoginCreateParams =
            LoginCreateParams(
                id,
                checkRequired("body", body),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> id ?: ""
            else -> ""
        }

    override fun _headers(): com.telnyx.sdk.core.http.Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    /**
     * The body depends on the group's platform. Uploading an address that is already in the group
     * replaces its secret and resets its sign-in status.
     */
    @JsonDeserialize(using = Body.Deserializer::class)
    @JsonSerialize(using = Body.Serializer::class)
    class Body
    private constructor(
        private val teamsLogin: TeamsLogin? = null,
        private val googleMeetLogin: GoogleMeetLogin? = null,
        private val _json: JsonValue? = null,
    ) {

        fun teamsLogin(): Optional<TeamsLogin> = Optional.ofNullable(teamsLogin)

        fun googleMeetLogin(): Optional<GoogleMeetLogin> = Optional.ofNullable(googleMeetLogin)

        fun isTeamsLogin(): Boolean = teamsLogin != null

        fun isGoogleMeetLogin(): Boolean = googleMeetLogin != null

        fun asTeamsLogin(): TeamsLogin = teamsLogin.getOrThrow("teamsLogin")

        fun asGoogleMeetLogin(): GoogleMeetLogin = googleMeetLogin.getOrThrow("googleMeetLogin")

        fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

        /**
         * Maps this instance's current variant to a value of type [T] using the given [visitor].
         *
         * Note that this method is _not_ forwards compatible with new variants from the API, unless
         * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of
         * the SDK gracefully, consider overriding [Visitor.unknown]:
         * ```java
         * import com.telnyx.sdk.core.JsonValue;
         * import java.util.Optional;
         *
         * Optional<String> result = body.accept(new Body.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitTeamsLogin(TeamsLogin teamsLogin) {
         *         return Optional.of(teamsLogin.toString());
         *     }
         *
         *     // ...
         *
         *     @Override
         *     public Optional<String> unknown(JsonValue json) {
         *         // Or inspect the `json`.
         *         return Optional.empty();
         *     }
         * });
         * ```
         *
         * @throws TelnyxInvalidDataException if [Visitor.unknown] is not overridden in [visitor]
         *   and the current variant is unknown.
         */
        fun <T> accept(visitor: Visitor<T>): T =
            when {
                teamsLogin != null -> visitor.visitTeamsLogin(teamsLogin)
                googleMeetLogin != null -> visitor.visitGoogleMeetLogin(googleMeetLogin)
                else -> visitor.unknown(_json)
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

            accept(
                object : Visitor<Unit> {
                    override fun visitTeamsLogin(teamsLogin: TeamsLogin) {
                        teamsLogin.validate()
                    }

                    override fun visitGoogleMeetLogin(googleMeetLogin: GoogleMeetLogin) {
                        googleMeetLogin.validate()
                    }
                }
            )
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
            accept(
                object : Visitor<Int> {
                    override fun visitTeamsLogin(teamsLogin: TeamsLogin) = teamsLogin.validity()

                    override fun visitGoogleMeetLogin(googleMeetLogin: GoogleMeetLogin) =
                        googleMeetLogin.validity()

                    override fun unknown(json: JsonValue?) = 0
                }
            )

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                teamsLogin == other.teamsLogin &&
                googleMeetLogin == other.googleMeetLogin
        }

        override fun hashCode(): Int = Objects.hash(teamsLogin, googleMeetLogin)

        override fun toString(): String =
            when {
                teamsLogin != null -> "Body{teamsLogin=$teamsLogin}"
                googleMeetLogin != null -> "Body{googleMeetLogin=$googleMeetLogin}"
                _json != null -> "Body{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Body")
            }

        companion object {

            @JvmStatic fun ofTeamsLogin(teamsLogin: TeamsLogin) = Body(teamsLogin = teamsLogin)

            @JvmStatic
            fun ofGoogleMeetLogin(googleMeetLogin: GoogleMeetLogin) =
                Body(googleMeetLogin = googleMeetLogin)
        }

        /** An interface that defines how to map each variant of [Body] to a value of type [T]. */
        interface Visitor<out T> {

            fun visitTeamsLogin(teamsLogin: TeamsLogin): T

            fun visitGoogleMeetLogin(googleMeetLogin: GoogleMeetLogin): T

            /**
             * Maps an unknown variant of [Body] to a value of type [T].
             *
             * An instance of [Body] can contain an unknown variant if it was deserialized from data
             * that doesn't match any known variant. For example, if the SDK is on an older version
             * than the API, then the API may respond with new variants that the SDK is unaware of.
             *
             * @throws TelnyxInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw TelnyxInvalidDataException("Unknown Body: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Body>(Body::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Body {
                val json = JsonValue.fromJsonNode(node)

                val bestMatches =
                    sequenceOf(
                            tryDeserialize(node, jacksonTypeRef<TeamsLogin>())?.let {
                                Body(teamsLogin = it, _json = json)
                            },
                            tryDeserialize(node, jacksonTypeRef<GoogleMeetLogin>())?.let {
                                Body(googleMeetLogin = it, _json = json)
                            },
                        )
                        .filterNotNull()
                        .allMaxBy { it.validity() }
                        .toList()
                return when (bestMatches.size) {
                    // This can happen if what we're deserializing is completely incompatible with
                    // all the possible variants (e.g. deserializing from boolean).
                    0 -> Body(_json = json)
                    1 -> bestMatches.single()
                    // If there's more than one match with the highest validity, then use the first
                    // completely valid match, or simply the first match if none are completely
                    // valid.
                    else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
                }
            }
        }

        internal class Serializer : BaseSerializer<Body>(Body::class) {

            override fun serialize(
                value: Body,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.teamsLogin != null -> generator.writeObject(value.teamsLogin)
                    value.googleMeetLogin != null -> generator.writeObject(value.googleMeetLogin)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid Body")
                }
            }
        }

        class TeamsLogin
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val email: JsonField<String>,
            private val password: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("email") @ExcludeMissing email: JsonField<String> = JsonMissing.of(),
                @JsonProperty("password")
                @ExcludeMissing
                password: JsonField<String> = JsonMissing.of(),
            ) : this(email, password, mutableMapOf())

            /**
             * Microsoft 365 work account address.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun email(): String = email.getRequired("email")

            /**
             * The account's password, on a single line. The account must not require multi-factor
             * authentication.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun password(): String = password.getRequired("password")

            /**
             * Returns the raw JSON value of [email].
             *
             * Unlike [email], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("email") @ExcludeMissing fun _email(): JsonField<String> = email

            /**
             * Returns the raw JSON value of [password].
             *
             * Unlike [password], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("password") @ExcludeMissing fun _password(): JsonField<String> = password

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
                 * Returns a mutable builder for constructing an instance of [TeamsLogin].
                 *
                 * The following fields are required:
                 * ```java
                 * .email()
                 * .password()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [TeamsLogin]. */
            class Builder internal constructor() {

                private var email: JsonField<String>? = null
                private var password: JsonField<String>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(teamsLogin: TeamsLogin) = apply {
                    email = teamsLogin.email
                    password = teamsLogin.password
                    additionalProperties = teamsLogin.additionalProperties.toMutableMap()
                }

                /** Microsoft 365 work account address. */
                fun email(email: String) = email(JsonField.of(email))

                /**
                 * Sets [Builder.email] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.email] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun email(email: JsonField<String>) = apply { this.email = email }

                /**
                 * The account's password, on a single line. The account must not require
                 * multi-factor authentication.
                 */
                fun password(password: String) = password(JsonField.of(password))

                /**
                 * Sets [Builder.password] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.password] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun password(password: JsonField<String>) = apply { this.password = password }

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
                 * Returns an immutable instance of [TeamsLogin].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .email()
                 * .password()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): TeamsLogin =
                    TeamsLogin(
                        checkRequired("email", email),
                        checkRequired("password", password),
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
            fun validate(): TeamsLogin = apply {
                if (validated) {
                    return@apply
                }

                email()
                password()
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
                (if (email.asKnown().isPresent) 1 else 0) +
                    (if (password.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is TeamsLogin &&
                    email == other.email &&
                    password == other.password &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(email, password, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "TeamsLogin{email=$email, password=$password, additionalProperties=$additionalProperties}"
        }

        class GoogleMeetLogin
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val certificate: JsonField<String>,
            private val email: JsonField<String>,
            private val privateKey: JsonField<String>,
            private val workspaceDomain: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("certificate")
                @ExcludeMissing
                certificate: JsonField<String> = JsonMissing.of(),
                @JsonProperty("email") @ExcludeMissing email: JsonField<String> = JsonMissing.of(),
                @JsonProperty("private_key")
                @ExcludeMissing
                privateKey: JsonField<String> = JsonMissing.of(),
                @JsonProperty("workspace_domain")
                @ExcludeMissing
                workspaceDomain: JsonField<String> = JsonMissing.of(),
            ) : this(certificate, email, privateKey, workspaceDomain, mutableMapOf())

            /**
             * PEM X.509 certificate uploaded as the verification certificate of the Workspace
             * single sign-on profile.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun certificate(): String = certificate.getRequired("certificate")

            /**
             * Google Workspace user address.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun email(): String = email.getRequired("email")

            /**
             * PEM RSA private key matching `certificate`, used to sign the SAML response for this
             * user.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun privateKey(): String = privateKey.getRequired("private_key")

            /**
             * Workspace domain used as the SAML issuer. Defaults to the domain of `email`.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun workspaceDomain(): Optional<String> =
                workspaceDomain.getOptional("workspace_domain")

            /**
             * Returns the raw JSON value of [certificate].
             *
             * Unlike [certificate], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("certificate")
            @ExcludeMissing
            fun _certificate(): JsonField<String> = certificate

            /**
             * Returns the raw JSON value of [email].
             *
             * Unlike [email], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("email") @ExcludeMissing fun _email(): JsonField<String> = email

            /**
             * Returns the raw JSON value of [privateKey].
             *
             * Unlike [privateKey], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("private_key")
            @ExcludeMissing
            fun _privateKey(): JsonField<String> = privateKey

            /**
             * Returns the raw JSON value of [workspaceDomain].
             *
             * Unlike [workspaceDomain], this method doesn't throw if the JSON field has an
             * unexpected type.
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
                 * Returns a mutable builder for constructing an instance of [GoogleMeetLogin].
                 *
                 * The following fields are required:
                 * ```java
                 * .certificate()
                 * .email()
                 * .privateKey()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [GoogleMeetLogin]. */
            class Builder internal constructor() {

                private var certificate: JsonField<String>? = null
                private var email: JsonField<String>? = null
                private var privateKey: JsonField<String>? = null
                private var workspaceDomain: JsonField<String> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(googleMeetLogin: GoogleMeetLogin) = apply {
                    certificate = googleMeetLogin.certificate
                    email = googleMeetLogin.email
                    privateKey = googleMeetLogin.privateKey
                    workspaceDomain = googleMeetLogin.workspaceDomain
                    additionalProperties = googleMeetLogin.additionalProperties.toMutableMap()
                }

                /**
                 * PEM X.509 certificate uploaded as the verification certificate of the Workspace
                 * single sign-on profile.
                 */
                fun certificate(certificate: String) = certificate(JsonField.of(certificate))

                /**
                 * Sets [Builder.certificate] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.certificate] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun certificate(certificate: JsonField<String>) = apply {
                    this.certificate = certificate
                }

                /** Google Workspace user address. */
                fun email(email: String) = email(JsonField.of(email))

                /**
                 * Sets [Builder.email] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.email] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun email(email: JsonField<String>) = apply { this.email = email }

                /**
                 * PEM RSA private key matching `certificate`, used to sign the SAML response for
                 * this user.
                 */
                fun privateKey(privateKey: String) = privateKey(JsonField.of(privateKey))

                /**
                 * Sets [Builder.privateKey] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.privateKey] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun privateKey(privateKey: JsonField<String>) = apply {
                    this.privateKey = privateKey
                }

                /** Workspace domain used as the SAML issuer. Defaults to the domain of `email`. */
                fun workspaceDomain(workspaceDomain: String) =
                    workspaceDomain(JsonField.of(workspaceDomain))

                /**
                 * Sets [Builder.workspaceDomain] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.workspaceDomain] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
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
                 * Returns an immutable instance of [GoogleMeetLogin].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .certificate()
                 * .email()
                 * .privateKey()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): GoogleMeetLogin =
                    GoogleMeetLogin(
                        checkRequired("certificate", certificate),
                        checkRequired("email", email),
                        checkRequired("privateKey", privateKey),
                        workspaceDomain,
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
            fun validate(): GoogleMeetLogin = apply {
                if (validated) {
                    return@apply
                }

                certificate()
                email()
                privateKey()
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
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            @JvmSynthetic
            internal fun validity(): Int =
                (if (certificate.asKnown().isPresent) 1 else 0) +
                    (if (email.asKnown().isPresent) 1 else 0) +
                    (if (privateKey.asKnown().isPresent) 1 else 0) +
                    (if (workspaceDomain.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is GoogleMeetLogin &&
                    certificate == other.certificate &&
                    email == other.email &&
                    privateKey == other.privateKey &&
                    workspaceDomain == other.workspaceDomain &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(certificate, email, privateKey, workspaceDomain, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "GoogleMeetLogin{certificate=$certificate, email=$email, privateKey=$privateKey, workspaceDomain=$workspaceDomain, additionalProperties=$additionalProperties}"
        }
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is LoginCreateParams &&
            id == other.id &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int = Objects.hash(id, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "LoginCreateParams{id=$id, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
