// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.settings

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.telnyx.sdk.core.ExcludeMissing
import com.telnyx.sdk.core.JsonField
import com.telnyx.sdk.core.JsonMissing
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.Params
import com.telnyx.sdk.core.http.QueryParams
import com.telnyx.sdk.errors.TelnyxInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Updates IAM enablement and the organization's API-key and service account token rules.
 *
 * Once IAM is enabled, the roles granted to each user, group, and service account decide what it
 * may do, and a user or a service account without a grant is refused every action. A user signed in
 * with a session or an OAuth token always keeps seven actions that no role can remove:
 * `account_levels.read`, `in_app_notification.read`, `organization.read`, `self.read`,
 * `self.update`, `whoami.read`, and `workspace.read`. The organization owner holds no roles and is
 * never refused for a missing grant. Once IAM is on, a scope on one of the owner's own API keys
 * still narrows that key.
 *
 * While IAM is disabled, grants, API key scopes, and credential rules change nothing, and users and
 * service accounts keep their existing permissions. Roles, grants, scopes, and rules stay as they
 * are, so IAM can be enabled again without rewriting them. Omitted fields keep their current
 * values; setting a lifetime cap to `null` clears it. Existing credentials are not rewritten. A
 * change applies to new requests within five seconds.
 *
 * Its action is `iam_settings.update`. The organization owner can always call this endpoint. Once
 * the organization has enabled IAM, so can a user whose roles allow the action. Service account
 * tokens get `403`.
 */
class SettingPatchAllParams
private constructor(
    private val body: Body,
    private val additionalHeaders: com.telnyx.sdk.core.http.Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /**
     * `true` enables IAM for the organization, and `false` disables it.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun enabled(): Optional<Boolean> = body.enabled()

    /**
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun serviceAccountTokenRules(): Optional<IamServiceAccountTokenRules> =
        body.serviceAccountTokenRules()

    /**
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun v2ApiKeyRules(): Optional<IamV2ApiKeyRules> = body.v2ApiKeyRules()

    /**
     * Returns the raw JSON value of [enabled].
     *
     * Unlike [enabled], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _enabled(): JsonField<Boolean> = body._enabled()

    /**
     * Returns the raw JSON value of [serviceAccountTokenRules].
     *
     * Unlike [serviceAccountTokenRules], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    fun _serviceAccountTokenRules(): JsonField<IamServiceAccountTokenRules> =
        body._serviceAccountTokenRules()

    /**
     * Returns the raw JSON value of [v2ApiKeyRules].
     *
     * Unlike [v2ApiKeyRules], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _v2ApiKeyRules(): JsonField<IamV2ApiKeyRules> = body._v2ApiKeyRules()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): com.telnyx.sdk.core.http.Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic fun none(): SettingPatchAllParams = builder().build()

        /** Returns a mutable builder for constructing an instance of [SettingPatchAllParams]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [SettingPatchAllParams]. */
    class Builder internal constructor() {

        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: com.telnyx.sdk.core.http.Headers.Builder =
            com.telnyx.sdk.core.http.Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(settingPatchAllParams: SettingPatchAllParams) = apply {
            body = settingPatchAllParams.body.toBuilder()
            additionalHeaders = settingPatchAllParams.additionalHeaders.toBuilder()
            additionalQueryParams = settingPatchAllParams.additionalQueryParams.toBuilder()
        }

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [enabled]
         * - [serviceAccountTokenRules]
         * - [v2ApiKeyRules]
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /** `true` enables IAM for the organization, and `false` disables it. */
        fun enabled(enabled: Boolean) = apply { body.enabled(enabled) }

        /**
         * Sets [Builder.enabled] to an arbitrary JSON value.
         *
         * You should usually call [Builder.enabled] with a well-typed [Boolean] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun enabled(enabled: JsonField<Boolean>) = apply { body.enabled(enabled) }

        fun serviceAccountTokenRules(serviceAccountTokenRules: IamServiceAccountTokenRules) =
            apply {
                body.serviceAccountTokenRules(serviceAccountTokenRules)
            }

        /**
         * Sets [Builder.serviceAccountTokenRules] to an arbitrary JSON value.
         *
         * You should usually call [Builder.serviceAccountTokenRules] with a well-typed
         * [IamServiceAccountTokenRules] value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
         */
        fun serviceAccountTokenRules(
            serviceAccountTokenRules: JsonField<IamServiceAccountTokenRules>
        ) = apply { body.serviceAccountTokenRules(serviceAccountTokenRules) }

        fun v2ApiKeyRules(v2ApiKeyRules: IamV2ApiKeyRules) = apply {
            body.v2ApiKeyRules(v2ApiKeyRules)
        }

        /**
         * Sets [Builder.v2ApiKeyRules] to an arbitrary JSON value.
         *
         * You should usually call [Builder.v2ApiKeyRules] with a well-typed [IamV2ApiKeyRules]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun v2ApiKeyRules(v2ApiKeyRules: JsonField<IamV2ApiKeyRules>) = apply {
            body.v2ApiKeyRules(v2ApiKeyRules)
        }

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
         * Returns an immutable instance of [SettingPatchAllParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): SettingPatchAllParams =
            SettingPatchAllParams(
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    override fun _headers(): com.telnyx.sdk.core.http.Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val enabled: JsonField<Boolean>,
        private val serviceAccountTokenRules: JsonField<IamServiceAccountTokenRules>,
        private val v2ApiKeyRules: JsonField<IamV2ApiKeyRules>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("enabled") @ExcludeMissing enabled: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("service_account_token_rules")
            @ExcludeMissing
            serviceAccountTokenRules: JsonField<IamServiceAccountTokenRules> = JsonMissing.of(),
            @JsonProperty("v2_api_key_rules")
            @ExcludeMissing
            v2ApiKeyRules: JsonField<IamV2ApiKeyRules> = JsonMissing.of(),
        ) : this(enabled, serviceAccountTokenRules, v2ApiKeyRules, mutableMapOf())

        /**
         * `true` enables IAM for the organization, and `false` disables it.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun enabled(): Optional<Boolean> = enabled.getOptional("enabled")

        /**
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun serviceAccountTokenRules(): Optional<IamServiceAccountTokenRules> =
            serviceAccountTokenRules.getOptional("service_account_token_rules")

        /**
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun v2ApiKeyRules(): Optional<IamV2ApiKeyRules> =
            v2ApiKeyRules.getOptional("v2_api_key_rules")

        /**
         * Returns the raw JSON value of [enabled].
         *
         * Unlike [enabled], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("enabled") @ExcludeMissing fun _enabled(): JsonField<Boolean> = enabled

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
         * Returns the raw JSON value of [v2ApiKeyRules].
         *
         * Unlike [v2ApiKeyRules], this method doesn't throw if the JSON field has an unexpected
         * type.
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

            /** Returns a mutable builder for constructing an instance of [Body]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var enabled: JsonField<Boolean> = JsonMissing.of()
            private var serviceAccountTokenRules: JsonField<IamServiceAccountTokenRules> =
                JsonMissing.of()
            private var v2ApiKeyRules: JsonField<IamV2ApiKeyRules> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                enabled = body.enabled
                serviceAccountTokenRules = body.serviceAccountTokenRules
                v2ApiKeyRules = body.v2ApiKeyRules
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /** `true` enables IAM for the organization, and `false` disables it. */
            fun enabled(enabled: Boolean) = enabled(JsonField.of(enabled))

            /**
             * Sets [Builder.enabled] to an arbitrary JSON value.
             *
             * You should usually call [Builder.enabled] with a well-typed [Boolean] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun enabled(enabled: JsonField<Boolean>) = apply { this.enabled = enabled }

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

            fun v2ApiKeyRules(v2ApiKeyRules: IamV2ApiKeyRules) =
                v2ApiKeyRules(JsonField.of(v2ApiKeyRules))

            /**
             * Sets [Builder.v2ApiKeyRules] to an arbitrary JSON value.
             *
             * You should usually call [Builder.v2ApiKeyRules] with a well-typed [IamV2ApiKeyRules]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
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
             * Returns an immutable instance of [Body].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Body =
                Body(
                    enabled,
                    serviceAccountTokenRules,
                    v2ApiKeyRules,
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

            enabled()
            serviceAccountTokenRules().ifPresent { it.validate() }
            v2ApiKeyRules().ifPresent { it.validate() }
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
            (if (enabled.asKnown().isPresent) 1 else 0) +
                (serviceAccountTokenRules.asKnown().getOrNull()?.validity() ?: 0) +
                (v2ApiKeyRules.asKnown().getOrNull()?.validity() ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                enabled == other.enabled &&
                serviceAccountTokenRules == other.serviceAccountTokenRules &&
                v2ApiKeyRules == other.v2ApiKeyRules &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(enabled, serviceAccountTokenRules, v2ApiKeyRules, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{enabled=$enabled, serviceAccountTokenRules=$serviceAccountTokenRules, v2ApiKeyRules=$v2ApiKeyRules, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is SettingPatchAllParams &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int = Objects.hash(body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "SettingPatchAllParams{body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
