// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.assistants

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.telnyx.sdk.core.ExcludeMissing
import com.telnyx.sdk.core.JsonField
import com.telnyx.sdk.core.JsonMissing
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.core.toImmutable
import com.telnyx.sdk.errors.TelnyxInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class ExternalLlmReq
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val baseUrl: JsonField<String>,
    private val model: JsonField<String>,
    private val authenticationMethod: JsonField<AuthenticationMethod>,
    private val certificateRef: JsonField<String>,
    private val extraHeaders: JsonField<ExtraHeaders>,
    private val forwardMetadata: JsonField<Boolean>,
    private val llmApiKeyRef: JsonField<String>,
    private val tokenRetrievalUrl: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("base_url") @ExcludeMissing baseUrl: JsonField<String> = JsonMissing.of(),
        @JsonProperty("model") @ExcludeMissing model: JsonField<String> = JsonMissing.of(),
        @JsonProperty("authentication_method")
        @ExcludeMissing
        authenticationMethod: JsonField<AuthenticationMethod> = JsonMissing.of(),
        @JsonProperty("certificate_ref")
        @ExcludeMissing
        certificateRef: JsonField<String> = JsonMissing.of(),
        @JsonProperty("extra_headers")
        @ExcludeMissing
        extraHeaders: JsonField<ExtraHeaders> = JsonMissing.of(),
        @JsonProperty("forward_metadata")
        @ExcludeMissing
        forwardMetadata: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("llm_api_key_ref")
        @ExcludeMissing
        llmApiKeyRef: JsonField<String> = JsonMissing.of(),
        @JsonProperty("token_retrieval_url")
        @ExcludeMissing
        tokenRetrievalUrl: JsonField<String> = JsonMissing.of(),
    ) : this(
        baseUrl,
        model,
        authenticationMethod,
        certificateRef,
        extraHeaders,
        forwardMetadata,
        llmApiKeyRef,
        tokenRetrievalUrl,
        mutableMapOf(),
    )

    /**
     * Base URL for the external LLM endpoint.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun baseUrl(): String = baseUrl.getRequired("base_url")

    /**
     * Model identifier to use with the external LLM endpoint.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun model(): String = model.getRequired("model")

    /**
     * Authentication method used when connecting to the external LLM endpoint.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun authenticationMethod(): Optional<AuthenticationMethod> =
        authenticationMethod.getOptional("authentication_method")

    /**
     * Integration secret identifier for the client certificate used with certificate
     * authentication.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun certificateRef(): Optional<String> = certificateRef.getOptional("certificate_ref")

    /**
     * Custom HTTP headers Telnyx sets on every request to the external LLM endpoint, in addition to
     * the authentication header. Keys are header names. A value may contain {{dynamic_variable}}
     * placeholders and {{#integration_secret}}identifier{{/integration_secret}} sections, filled in
     * for each conversation; a header whose variables do not resolve is left out of that request,
     * and every referenced integration secret must exist when the assistant is saved. At most 32
     * headers. Reserved names are rejected: accept-encoding, authorization, connection,
     * content-encoding, content-length, content-type, cookie, expect, host, keep-alive,
     * proxy-authenticate, proxy-authorization, proxy-connection, set-cookie, te, trailer,
     * transfer-encoding, upgrade, x-host-rewrite, x-request-id, x-trace-id, and any x-telnyx-* or
     * x-stainless-* header; '_' counts as '-' when names are compared. Names must be valid HTTP
     * header names (RFC 7230 token, at most 128 characters) and must not repeat (case-insensitive).
     * Values must be printable ASCII, at most 4096 characters, with no leading or trailing
     * whitespace. Values are stored as configured, so a retrieved assistant returns the template,
     * never a resolved secret.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun extraHeaders(): Optional<ExtraHeaders> = extraHeaders.getOptional("extra_headers")

    /**
     * When `true`, Telnyx forwards the assistant's dynamic variables to the external LLM endpoint
     * as a top-level `extra_metadata` object on the chat completion request body. Defaults to
     * `false`. Example payload sent to the external endpoint: `{"extra_metadata": {"customer_name":
     * "Jane", "account_id": "acct_789", "telnyx_agent_target": "+13125550100",
     * "telnyx_end_user_target": "+13125550123"}}`. Distinct from OpenAI's native `metadata` field,
     * which has its own size and type limits.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun forwardMetadata(): Optional<Boolean> = forwardMetadata.getOptional("forward_metadata")

    /**
     * Integration secret identifier for the external LLM API key.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun llmApiKeyRef(): Optional<String> = llmApiKeyRef.getOptional("llm_api_key_ref")

    /**
     * URL used to retrieve an access token when certificate authentication is enabled.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun tokenRetrievalUrl(): Optional<String> = tokenRetrievalUrl.getOptional("token_retrieval_url")

    /**
     * Returns the raw JSON value of [baseUrl].
     *
     * Unlike [baseUrl], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("base_url") @ExcludeMissing fun _baseUrl(): JsonField<String> = baseUrl

    /**
     * Returns the raw JSON value of [model].
     *
     * Unlike [model], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("model") @ExcludeMissing fun _model(): JsonField<String> = model

    /**
     * Returns the raw JSON value of [authenticationMethod].
     *
     * Unlike [authenticationMethod], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("authentication_method")
    @ExcludeMissing
    fun _authenticationMethod(): JsonField<AuthenticationMethod> = authenticationMethod

    /**
     * Returns the raw JSON value of [certificateRef].
     *
     * Unlike [certificateRef], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("certificate_ref")
    @ExcludeMissing
    fun _certificateRef(): JsonField<String> = certificateRef

    /**
     * Returns the raw JSON value of [extraHeaders].
     *
     * Unlike [extraHeaders], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("extra_headers")
    @ExcludeMissing
    fun _extraHeaders(): JsonField<ExtraHeaders> = extraHeaders

    /**
     * Returns the raw JSON value of [forwardMetadata].
     *
     * Unlike [forwardMetadata], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("forward_metadata")
    @ExcludeMissing
    fun _forwardMetadata(): JsonField<Boolean> = forwardMetadata

    /**
     * Returns the raw JSON value of [llmApiKeyRef].
     *
     * Unlike [llmApiKeyRef], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("llm_api_key_ref")
    @ExcludeMissing
    fun _llmApiKeyRef(): JsonField<String> = llmApiKeyRef

    /**
     * Returns the raw JSON value of [tokenRetrievalUrl].
     *
     * Unlike [tokenRetrievalUrl], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("token_retrieval_url")
    @ExcludeMissing
    fun _tokenRetrievalUrl(): JsonField<String> = tokenRetrievalUrl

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
         * Returns a mutable builder for constructing an instance of [ExternalLlmReq].
         *
         * The following fields are required:
         * ```java
         * .baseUrl()
         * .model()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ExternalLlmReq]. */
    class Builder internal constructor() {

        private var baseUrl: JsonField<String>? = null
        private var model: JsonField<String>? = null
        private var authenticationMethod: JsonField<AuthenticationMethod> = JsonMissing.of()
        private var certificateRef: JsonField<String> = JsonMissing.of()
        private var extraHeaders: JsonField<ExtraHeaders> = JsonMissing.of()
        private var forwardMetadata: JsonField<Boolean> = JsonMissing.of()
        private var llmApiKeyRef: JsonField<String> = JsonMissing.of()
        private var tokenRetrievalUrl: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(externalLlmReq: ExternalLlmReq) = apply {
            baseUrl = externalLlmReq.baseUrl
            model = externalLlmReq.model
            authenticationMethod = externalLlmReq.authenticationMethod
            certificateRef = externalLlmReq.certificateRef
            extraHeaders = externalLlmReq.extraHeaders
            forwardMetadata = externalLlmReq.forwardMetadata
            llmApiKeyRef = externalLlmReq.llmApiKeyRef
            tokenRetrievalUrl = externalLlmReq.tokenRetrievalUrl
            additionalProperties = externalLlmReq.additionalProperties.toMutableMap()
        }

        /** Base URL for the external LLM endpoint. */
        fun baseUrl(baseUrl: String) = baseUrl(JsonField.of(baseUrl))

        /**
         * Sets [Builder.baseUrl] to an arbitrary JSON value.
         *
         * You should usually call [Builder.baseUrl] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun baseUrl(baseUrl: JsonField<String>) = apply { this.baseUrl = baseUrl }

        /** Model identifier to use with the external LLM endpoint. */
        fun model(model: String) = model(JsonField.of(model))

        /**
         * Sets [Builder.model] to an arbitrary JSON value.
         *
         * You should usually call [Builder.model] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun model(model: JsonField<String>) = apply { this.model = model }

        /** Authentication method used when connecting to the external LLM endpoint. */
        fun authenticationMethod(authenticationMethod: AuthenticationMethod) =
            authenticationMethod(JsonField.of(authenticationMethod))

        /**
         * Sets [Builder.authenticationMethod] to an arbitrary JSON value.
         *
         * You should usually call [Builder.authenticationMethod] with a well-typed
         * [AuthenticationMethod] value instead. This method is primarily for setting the field to
         * an undocumented or not yet supported value.
         */
        fun authenticationMethod(authenticationMethod: JsonField<AuthenticationMethod>) = apply {
            this.authenticationMethod = authenticationMethod
        }

        /**
         * Integration secret identifier for the client certificate used with certificate
         * authentication.
         */
        fun certificateRef(certificateRef: String) = certificateRef(JsonField.of(certificateRef))

        /**
         * Sets [Builder.certificateRef] to an arbitrary JSON value.
         *
         * You should usually call [Builder.certificateRef] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun certificateRef(certificateRef: JsonField<String>) = apply {
            this.certificateRef = certificateRef
        }

        /**
         * Custom HTTP headers Telnyx sets on every request to the external LLM endpoint, in
         * addition to the authentication header. Keys are header names. A value may contain
         * {{dynamic_variable}} placeholders and
         * {{#integration_secret}}identifier{{/integration_secret}} sections, filled in for each
         * conversation; a header whose variables do not resolve is left out of that request, and
         * every referenced integration secret must exist when the assistant is saved. At most 32
         * headers. Reserved names are rejected: accept-encoding, authorization, connection,
         * content-encoding, content-length, content-type, cookie, expect, host, keep-alive,
         * proxy-authenticate, proxy-authorization, proxy-connection, set-cookie, te, trailer,
         * transfer-encoding, upgrade, x-host-rewrite, x-request-id, x-trace-id, and any x-telnyx-*
         * or x-stainless-* header; '_' counts as '-' when names are compared. Names must be valid
         * HTTP header names (RFC 7230 token, at most 128 characters) and must not repeat
         * (case-insensitive). Values must be printable ASCII, at most 4096 characters, with no
         * leading or trailing whitespace. Values are stored as configured, so a retrieved assistant
         * returns the template, never a resolved secret.
         */
        fun extraHeaders(extraHeaders: ExtraHeaders?) =
            extraHeaders(JsonField.ofNullable(extraHeaders))

        /** Alias for calling [Builder.extraHeaders] with `extraHeaders.orElse(null)`. */
        fun extraHeaders(extraHeaders: Optional<ExtraHeaders>) =
            extraHeaders(extraHeaders.getOrNull())

        /**
         * Sets [Builder.extraHeaders] to an arbitrary JSON value.
         *
         * You should usually call [Builder.extraHeaders] with a well-typed [ExtraHeaders] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun extraHeaders(extraHeaders: JsonField<ExtraHeaders>) = apply {
            this.extraHeaders = extraHeaders
        }

        /**
         * When `true`, Telnyx forwards the assistant's dynamic variables to the external LLM
         * endpoint as a top-level `extra_metadata` object on the chat completion request body.
         * Defaults to `false`. Example payload sent to the external endpoint: `{"extra_metadata":
         * {"customer_name": "Jane", "account_id": "acct_789", "telnyx_agent_target":
         * "+13125550100", "telnyx_end_user_target": "+13125550123"}}`. Distinct from OpenAI's
         * native `metadata` field, which has its own size and type limits.
         */
        fun forwardMetadata(forwardMetadata: Boolean) =
            forwardMetadata(JsonField.of(forwardMetadata))

        /**
         * Sets [Builder.forwardMetadata] to an arbitrary JSON value.
         *
         * You should usually call [Builder.forwardMetadata] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun forwardMetadata(forwardMetadata: JsonField<Boolean>) = apply {
            this.forwardMetadata = forwardMetadata
        }

        /** Integration secret identifier for the external LLM API key. */
        fun llmApiKeyRef(llmApiKeyRef: String) = llmApiKeyRef(JsonField.of(llmApiKeyRef))

        /**
         * Sets [Builder.llmApiKeyRef] to an arbitrary JSON value.
         *
         * You should usually call [Builder.llmApiKeyRef] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun llmApiKeyRef(llmApiKeyRef: JsonField<String>) = apply {
            this.llmApiKeyRef = llmApiKeyRef
        }

        /** URL used to retrieve an access token when certificate authentication is enabled. */
        fun tokenRetrievalUrl(tokenRetrievalUrl: String) =
            tokenRetrievalUrl(JsonField.of(tokenRetrievalUrl))

        /**
         * Sets [Builder.tokenRetrievalUrl] to an arbitrary JSON value.
         *
         * You should usually call [Builder.tokenRetrievalUrl] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun tokenRetrievalUrl(tokenRetrievalUrl: JsonField<String>) = apply {
            this.tokenRetrievalUrl = tokenRetrievalUrl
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
         * Returns an immutable instance of [ExternalLlmReq].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .baseUrl()
         * .model()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): ExternalLlmReq =
            ExternalLlmReq(
                checkRequired("baseUrl", baseUrl),
                checkRequired("model", model),
                authenticationMethod,
                certificateRef,
                extraHeaders,
                forwardMetadata,
                llmApiKeyRef,
                tokenRetrievalUrl,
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
    fun validate(): ExternalLlmReq = apply {
        if (validated) {
            return@apply
        }

        baseUrl()
        model()
        authenticationMethod().ifPresent { it.validate() }
        certificateRef()
        extraHeaders().ifPresent { it.validate() }
        forwardMetadata()
        llmApiKeyRef()
        tokenRetrievalUrl()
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
        (if (baseUrl.asKnown().isPresent) 1 else 0) +
            (if (model.asKnown().isPresent) 1 else 0) +
            (authenticationMethod.asKnown().getOrNull()?.validity() ?: 0) +
            (if (certificateRef.asKnown().isPresent) 1 else 0) +
            (extraHeaders.asKnown().getOrNull()?.validity() ?: 0) +
            (if (forwardMetadata.asKnown().isPresent) 1 else 0) +
            (if (llmApiKeyRef.asKnown().isPresent) 1 else 0) +
            (if (tokenRetrievalUrl.asKnown().isPresent) 1 else 0)

    /**
     * Custom HTTP headers Telnyx sets on every request to the external LLM endpoint, in addition to
     * the authentication header. Keys are header names. A value may contain {{dynamic_variable}}
     * placeholders and {{#integration_secret}}identifier{{/integration_secret}} sections, filled in
     * for each conversation; a header whose variables do not resolve is left out of that request,
     * and every referenced integration secret must exist when the assistant is saved. At most 32
     * headers. Reserved names are rejected: accept-encoding, authorization, connection,
     * content-encoding, content-length, content-type, cookie, expect, host, keep-alive,
     * proxy-authenticate, proxy-authorization, proxy-connection, set-cookie, te, trailer,
     * transfer-encoding, upgrade, x-host-rewrite, x-request-id, x-trace-id, and any x-telnyx-* or
     * x-stainless-* header; '_' counts as '-' when names are compared. Names must be valid HTTP
     * header names (RFC 7230 token, at most 128 characters) and must not repeat (case-insensitive).
     * Values must be printable ASCII, at most 4096 characters, with no leading or trailing
     * whitespace. Values are stored as configured, so a retrieved assistant returns the template,
     * never a resolved secret.
     */
    class ExtraHeaders
    @JsonCreator
    private constructor(
        @com.fasterxml.jackson.annotation.JsonValue
        private val additionalProperties: Map<String, JsonValue>
    ) {

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /** Returns a mutable builder for constructing an instance of [ExtraHeaders]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [ExtraHeaders]. */
        class Builder internal constructor() {

            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(extraHeaders: ExtraHeaders) = apply {
                additionalProperties = extraHeaders.additionalProperties.toMutableMap()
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
             * Returns an immutable instance of [ExtraHeaders].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): ExtraHeaders = ExtraHeaders(additionalProperties.toImmutable())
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
        fun validate(): ExtraHeaders = apply {
            if (validated) {
                return@apply
            }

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
            additionalProperties.count { (_, value) -> !value.isNull() && !value.isMissing() }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is ExtraHeaders && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "ExtraHeaders{additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ExternalLlmReq &&
            baseUrl == other.baseUrl &&
            model == other.model &&
            authenticationMethod == other.authenticationMethod &&
            certificateRef == other.certificateRef &&
            extraHeaders == other.extraHeaders &&
            forwardMetadata == other.forwardMetadata &&
            llmApiKeyRef == other.llmApiKeyRef &&
            tokenRetrievalUrl == other.tokenRetrievalUrl &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            baseUrl,
            model,
            authenticationMethod,
            certificateRef,
            extraHeaders,
            forwardMetadata,
            llmApiKeyRef,
            tokenRetrievalUrl,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "ExternalLlmReq{baseUrl=$baseUrl, model=$model, authenticationMethod=$authenticationMethod, certificateRef=$certificateRef, extraHeaders=$extraHeaders, forwardMetadata=$forwardMetadata, llmApiKeyRef=$llmApiKeyRef, tokenRetrievalUrl=$tokenRetrievalUrl, additionalProperties=$additionalProperties}"
}
