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
import com.telnyx.sdk.core.checkKnown
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.core.toImmutable
import com.telnyx.sdk.errors.TelnyxInvalidDataException
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class IamRetrieveAccessLogsResponse
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val data: JsonField<List<Data>>,
    private val metadata: JsonField<Metadata>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("data") @ExcludeMissing data: JsonField<List<Data>> = JsonMissing.of(),
        @JsonProperty("metadata") @ExcludeMissing metadata: JsonField<Metadata> = JsonMissing.of(),
    ) : this(data, metadata, mutableMapOf())

    /**
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun data(): List<Data> = data.getRequired("data")

    /**
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun metadata(): Metadata = metadata.getRequired("metadata")

    /**
     * Returns the raw JSON value of [data].
     *
     * Unlike [data], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("data") @ExcludeMissing fun _data(): JsonField<List<Data>> = data

    /**
     * Returns the raw JSON value of [metadata].
     *
     * Unlike [metadata], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("metadata") @ExcludeMissing fun _metadata(): JsonField<Metadata> = metadata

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
         * [IamRetrieveAccessLogsResponse].
         *
         * The following fields are required:
         * ```java
         * .data()
         * .metadata()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [IamRetrieveAccessLogsResponse]. */
    class Builder internal constructor() {

        private var data: JsonField<MutableList<Data>>? = null
        private var metadata: JsonField<Metadata>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(iamRetrieveAccessLogsResponse: IamRetrieveAccessLogsResponse) = apply {
            data = iamRetrieveAccessLogsResponse.data.map { it.toMutableList() }
            metadata = iamRetrieveAccessLogsResponse.metadata
            additionalProperties = iamRetrieveAccessLogsResponse.additionalProperties.toMutableMap()
        }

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

        fun metadata(metadata: Metadata) = metadata(JsonField.of(metadata))

        /**
         * Sets [Builder.metadata] to an arbitrary JSON value.
         *
         * You should usually call [Builder.metadata] with a well-typed [Metadata] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun metadata(metadata: JsonField<Metadata>) = apply { this.metadata = metadata }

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
         * Returns an immutable instance of [IamRetrieveAccessLogsResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .data()
         * .metadata()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): IamRetrieveAccessLogsResponse =
            IamRetrieveAccessLogsResponse(
                checkRequired("data", data).map { it.toImmutable() },
                checkRequired("metadata", metadata),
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
    fun validate(): IamRetrieveAccessLogsResponse = apply {
        if (validated) {
            return@apply
        }

        data().forEach { it.validate() }
        metadata().validate()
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
            (metadata.asKnown().getOrNull()?.validity() ?: 0)

    class Data
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val id: JsonField<String>,
        private val action: JsonField<String>,
        private val allowedRoleIds: JsonField<List<String>>,
        private val credId: JsonField<String>,
        private val credType: JsonField<String>,
        private val decision: JsonField<Decision>,
        private val decisionReason: JsonField<String>,
        private val deniedRoleIds: JsonField<List<String>>,
        private val ipIngress: JsonField<String>,
        private val method: JsonField<String>,
        private val path: JsonField<String>,
        private val recordType: JsonField<RecordType>,
        private val requestId: JsonField<String>,
        private val serviceAccountId: JsonField<String>,
        private val timestamp: JsonField<OffsetDateTime>,
        private val userId: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
            @JsonProperty("action") @ExcludeMissing action: JsonField<String> = JsonMissing.of(),
            @JsonProperty("allowed_role_ids")
            @ExcludeMissing
            allowedRoleIds: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("cred_id") @ExcludeMissing credId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("cred_type")
            @ExcludeMissing
            credType: JsonField<String> = JsonMissing.of(),
            @JsonProperty("decision")
            @ExcludeMissing
            decision: JsonField<Decision> = JsonMissing.of(),
            @JsonProperty("decision_reason")
            @ExcludeMissing
            decisionReason: JsonField<String> = JsonMissing.of(),
            @JsonProperty("denied_role_ids")
            @ExcludeMissing
            deniedRoleIds: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("ip_ingress")
            @ExcludeMissing
            ipIngress: JsonField<String> = JsonMissing.of(),
            @JsonProperty("method") @ExcludeMissing method: JsonField<String> = JsonMissing.of(),
            @JsonProperty("path") @ExcludeMissing path: JsonField<String> = JsonMissing.of(),
            @JsonProperty("record_type")
            @ExcludeMissing
            recordType: JsonField<RecordType> = JsonMissing.of(),
            @JsonProperty("request_id")
            @ExcludeMissing
            requestId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("service_account_id")
            @ExcludeMissing
            serviceAccountId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("timestamp")
            @ExcludeMissing
            timestamp: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("user_id") @ExcludeMissing userId: JsonField<String> = JsonMissing.of(),
        ) : this(
            id,
            action,
            allowedRoleIds,
            credId,
            credType,
            decision,
            decisionReason,
            deniedRoleIds,
            ipIngress,
            method,
            path,
            recordType,
            requestId,
            serviceAccountId,
            timestamp,
            userId,
            mutableMapOf(),
        )

        /**
         * The entry's ID.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun id(): String = id.getRequired("id")

        /**
         * The action the request's route declares.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun action(): Optional<String> = action.getOptional("action")

        /**
         * The granted roles with an allow statement for the action.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun allowedRoleIds(): List<String> = allowedRoleIds.getRequired("allowed_role_ids")

        /**
         * The ID of the credential the request used.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun credId(): String = credId.getRequired("cred_id")

        /**
         * The kind of credential the request used: `apikey`, `tmptok` for a Mission Control Portal
         * session, `oauth2`, `sat` for a service account token, or `wit` for the token of a
         * workload a service account trusts.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun credType(): String = credType.getRequired("cred_type")

        /**
         * Whether the request was allowed or refused.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun decision(): Decision = decision.getRequired("decision")

        /**
         * Why, as a code, such as `action_allowed`, `action_denied`, `action_not_granted`,
         * `credential_scope_required`, `credential_scope_denied`, `credential_scope_not_allowed`,
         * `guardrail_denied`, or `guardrail_not_allowed`.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun decisionReason(): String = decisionReason.getRequired("decision_reason")

        /**
         * The granted roles with a deny statement for the action.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun deniedRoleIds(): List<String> = deniedRoleIds.getRequired("denied_role_ids")

        /**
         * The client address Telnyx saw.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun ipIngress(): Optional<String> = ipIngress.getOptional("ip_ingress")

        /**
         * The HTTP method of the request.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun method(): String = method.getRequired("method")

        /**
         * The path of the request.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun path(): String = path.getRequired("path")

        /**
         * Identifies the type of the resource.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun recordType(): RecordType = recordType.getRequired("record_type")

        /**
         * The request's `x-request-id`.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun requestId(): Optional<String> = requestId.getOptional("request_id")

        /**
         * The service account that sent the request, if any.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun serviceAccountId(): Optional<String> =
            serviceAccountId.getOptional("service_account_id")

        /**
         * When the request was decided.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun timestamp(): OffsetDateTime = timestamp.getRequired("timestamp")

        /**
         * The user who sent the request. For a request with a service account token, or one sent
         * into a managed organization, this is an organization's ID.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun userId(): String = userId.getRequired("user_id")

        /**
         * Returns the raw JSON value of [id].
         *
         * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

        /**
         * Returns the raw JSON value of [action].
         *
         * Unlike [action], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("action") @ExcludeMissing fun _action(): JsonField<String> = action

        /**
         * Returns the raw JSON value of [allowedRoleIds].
         *
         * Unlike [allowedRoleIds], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("allowed_role_ids")
        @ExcludeMissing
        fun _allowedRoleIds(): JsonField<List<String>> = allowedRoleIds

        /**
         * Returns the raw JSON value of [credId].
         *
         * Unlike [credId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("cred_id") @ExcludeMissing fun _credId(): JsonField<String> = credId

        /**
         * Returns the raw JSON value of [credType].
         *
         * Unlike [credType], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("cred_type") @ExcludeMissing fun _credType(): JsonField<String> = credType

        /**
         * Returns the raw JSON value of [decision].
         *
         * Unlike [decision], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("decision") @ExcludeMissing fun _decision(): JsonField<Decision> = decision

        /**
         * Returns the raw JSON value of [decisionReason].
         *
         * Unlike [decisionReason], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("decision_reason")
        @ExcludeMissing
        fun _decisionReason(): JsonField<String> = decisionReason

        /**
         * Returns the raw JSON value of [deniedRoleIds].
         *
         * Unlike [deniedRoleIds], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("denied_role_ids")
        @ExcludeMissing
        fun _deniedRoleIds(): JsonField<List<String>> = deniedRoleIds

        /**
         * Returns the raw JSON value of [ipIngress].
         *
         * Unlike [ipIngress], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("ip_ingress") @ExcludeMissing fun _ipIngress(): JsonField<String> = ipIngress

        /**
         * Returns the raw JSON value of [method].
         *
         * Unlike [method], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("method") @ExcludeMissing fun _method(): JsonField<String> = method

        /**
         * Returns the raw JSON value of [path].
         *
         * Unlike [path], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("path") @ExcludeMissing fun _path(): JsonField<String> = path

        /**
         * Returns the raw JSON value of [recordType].
         *
         * Unlike [recordType], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("record_type")
        @ExcludeMissing
        fun _recordType(): JsonField<RecordType> = recordType

        /**
         * Returns the raw JSON value of [requestId].
         *
         * Unlike [requestId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("request_id") @ExcludeMissing fun _requestId(): JsonField<String> = requestId

        /**
         * Returns the raw JSON value of [serviceAccountId].
         *
         * Unlike [serviceAccountId], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("service_account_id")
        @ExcludeMissing
        fun _serviceAccountId(): JsonField<String> = serviceAccountId

        /**
         * Returns the raw JSON value of [timestamp].
         *
         * Unlike [timestamp], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("timestamp")
        @ExcludeMissing
        fun _timestamp(): JsonField<OffsetDateTime> = timestamp

        /**
         * Returns the raw JSON value of [userId].
         *
         * Unlike [userId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("user_id") @ExcludeMissing fun _userId(): JsonField<String> = userId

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
             * .id()
             * .action()
             * .allowedRoleIds()
             * .credId()
             * .credType()
             * .decision()
             * .decisionReason()
             * .deniedRoleIds()
             * .ipIngress()
             * .method()
             * .path()
             * .recordType()
             * .requestId()
             * .serviceAccountId()
             * .timestamp()
             * .userId()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Data]. */
        class Builder internal constructor() {

            private var id: JsonField<String>? = null
            private var action: JsonField<String>? = null
            private var allowedRoleIds: JsonField<MutableList<String>>? = null
            private var credId: JsonField<String>? = null
            private var credType: JsonField<String>? = null
            private var decision: JsonField<Decision>? = null
            private var decisionReason: JsonField<String>? = null
            private var deniedRoleIds: JsonField<MutableList<String>>? = null
            private var ipIngress: JsonField<String>? = null
            private var method: JsonField<String>? = null
            private var path: JsonField<String>? = null
            private var recordType: JsonField<RecordType>? = null
            private var requestId: JsonField<String>? = null
            private var serviceAccountId: JsonField<String>? = null
            private var timestamp: JsonField<OffsetDateTime>? = null
            private var userId: JsonField<String>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(data: Data) = apply {
                id = data.id
                action = data.action
                allowedRoleIds = data.allowedRoleIds.map { it.toMutableList() }
                credId = data.credId
                credType = data.credType
                decision = data.decision
                decisionReason = data.decisionReason
                deniedRoleIds = data.deniedRoleIds.map { it.toMutableList() }
                ipIngress = data.ipIngress
                method = data.method
                path = data.path
                recordType = data.recordType
                requestId = data.requestId
                serviceAccountId = data.serviceAccountId
                timestamp = data.timestamp
                userId = data.userId
                additionalProperties = data.additionalProperties.toMutableMap()
            }

            /** The entry's ID. */
            fun id(id: String) = id(JsonField.of(id))

            /**
             * Sets [Builder.id] to an arbitrary JSON value.
             *
             * You should usually call [Builder.id] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun id(id: JsonField<String>) = apply { this.id = id }

            /** The action the request's route declares. */
            fun action(action: String?) = action(JsonField.ofNullable(action))

            /** Alias for calling [Builder.action] with `action.orElse(null)`. */
            fun action(action: Optional<String>) = action(action.getOrNull())

            /**
             * Sets [Builder.action] to an arbitrary JSON value.
             *
             * You should usually call [Builder.action] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun action(action: JsonField<String>) = apply { this.action = action }

            /** The granted roles with an allow statement for the action. */
            fun allowedRoleIds(allowedRoleIds: List<String>) =
                allowedRoleIds(JsonField.of(allowedRoleIds))

            /**
             * Sets [Builder.allowedRoleIds] to an arbitrary JSON value.
             *
             * You should usually call [Builder.allowedRoleIds] with a well-typed `List<String>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun allowedRoleIds(allowedRoleIds: JsonField<List<String>>) = apply {
                this.allowedRoleIds = allowedRoleIds.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [allowedRoleIds].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addAllowedRoleId(allowedRoleId: String) = apply {
                allowedRoleIds =
                    (allowedRoleIds ?: JsonField.of(mutableListOf())).also {
                        checkKnown("allowedRoleIds", it).add(allowedRoleId)
                    }
            }

            /** The ID of the credential the request used. */
            fun credId(credId: String) = credId(JsonField.of(credId))

            /**
             * Sets [Builder.credId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.credId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun credId(credId: JsonField<String>) = apply { this.credId = credId }

            /**
             * The kind of credential the request used: `apikey`, `tmptok` for a Mission Control
             * Portal session, `oauth2`, `sat` for a service account token, or `wit` for the token
             * of a workload a service account trusts.
             */
            fun credType(credType: String) = credType(JsonField.of(credType))

            /**
             * Sets [Builder.credType] to an arbitrary JSON value.
             *
             * You should usually call [Builder.credType] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun credType(credType: JsonField<String>) = apply { this.credType = credType }

            /** Whether the request was allowed or refused. */
            fun decision(decision: Decision) = decision(JsonField.of(decision))

            /**
             * Sets [Builder.decision] to an arbitrary JSON value.
             *
             * You should usually call [Builder.decision] with a well-typed [Decision] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun decision(decision: JsonField<Decision>) = apply { this.decision = decision }

            /**
             * Why, as a code, such as `action_allowed`, `action_denied`, `action_not_granted`,
             * `credential_scope_required`, `credential_scope_denied`,
             * `credential_scope_not_allowed`, `guardrail_denied`, or `guardrail_not_allowed`.
             */
            fun decisionReason(decisionReason: String) =
                decisionReason(JsonField.of(decisionReason))

            /**
             * Sets [Builder.decisionReason] to an arbitrary JSON value.
             *
             * You should usually call [Builder.decisionReason] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun decisionReason(decisionReason: JsonField<String>) = apply {
                this.decisionReason = decisionReason
            }

            /** The granted roles with a deny statement for the action. */
            fun deniedRoleIds(deniedRoleIds: List<String>) =
                deniedRoleIds(JsonField.of(deniedRoleIds))

            /**
             * Sets [Builder.deniedRoleIds] to an arbitrary JSON value.
             *
             * You should usually call [Builder.deniedRoleIds] with a well-typed `List<String>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun deniedRoleIds(deniedRoleIds: JsonField<List<String>>) = apply {
                this.deniedRoleIds = deniedRoleIds.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [deniedRoleIds].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addDeniedRoleId(deniedRoleId: String) = apply {
                deniedRoleIds =
                    (deniedRoleIds ?: JsonField.of(mutableListOf())).also {
                        checkKnown("deniedRoleIds", it).add(deniedRoleId)
                    }
            }

            /** The client address Telnyx saw. */
            fun ipIngress(ipIngress: String?) = ipIngress(JsonField.ofNullable(ipIngress))

            /** Alias for calling [Builder.ipIngress] with `ipIngress.orElse(null)`. */
            fun ipIngress(ipIngress: Optional<String>) = ipIngress(ipIngress.getOrNull())

            /**
             * Sets [Builder.ipIngress] to an arbitrary JSON value.
             *
             * You should usually call [Builder.ipIngress] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun ipIngress(ipIngress: JsonField<String>) = apply { this.ipIngress = ipIngress }

            /** The HTTP method of the request. */
            fun method(method: String) = method(JsonField.of(method))

            /**
             * Sets [Builder.method] to an arbitrary JSON value.
             *
             * You should usually call [Builder.method] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun method(method: JsonField<String>) = apply { this.method = method }

            /** The path of the request. */
            fun path(path: String) = path(JsonField.of(path))

            /**
             * Sets [Builder.path] to an arbitrary JSON value.
             *
             * You should usually call [Builder.path] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun path(path: JsonField<String>) = apply { this.path = path }

            /** Identifies the type of the resource. */
            fun recordType(recordType: RecordType) = recordType(JsonField.of(recordType))

            /**
             * Sets [Builder.recordType] to an arbitrary JSON value.
             *
             * You should usually call [Builder.recordType] with a well-typed [RecordType] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun recordType(recordType: JsonField<RecordType>) = apply {
                this.recordType = recordType
            }

            /** The request's `x-request-id`. */
            fun requestId(requestId: String?) = requestId(JsonField.ofNullable(requestId))

            /** Alias for calling [Builder.requestId] with `requestId.orElse(null)`. */
            fun requestId(requestId: Optional<String>) = requestId(requestId.getOrNull())

            /**
             * Sets [Builder.requestId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.requestId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun requestId(requestId: JsonField<String>) = apply { this.requestId = requestId }

            /** The service account that sent the request, if any. */
            fun serviceAccountId(serviceAccountId: String?) =
                serviceAccountId(JsonField.ofNullable(serviceAccountId))

            /**
             * Alias for calling [Builder.serviceAccountId] with `serviceAccountId.orElse(null)`.
             */
            fun serviceAccountId(serviceAccountId: Optional<String>) =
                serviceAccountId(serviceAccountId.getOrNull())

            /**
             * Sets [Builder.serviceAccountId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.serviceAccountId] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun serviceAccountId(serviceAccountId: JsonField<String>) = apply {
                this.serviceAccountId = serviceAccountId
            }

            /** When the request was decided. */
            fun timestamp(timestamp: OffsetDateTime) = timestamp(JsonField.of(timestamp))

            /**
             * Sets [Builder.timestamp] to an arbitrary JSON value.
             *
             * You should usually call [Builder.timestamp] with a well-typed [OffsetDateTime] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun timestamp(timestamp: JsonField<OffsetDateTime>) = apply {
                this.timestamp = timestamp
            }

            /**
             * The user who sent the request. For a request with a service account token, or one
             * sent into a managed organization, this is an organization's ID.
             */
            fun userId(userId: String) = userId(JsonField.of(userId))

            /**
             * Sets [Builder.userId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.userId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun userId(userId: JsonField<String>) = apply { this.userId = userId }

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
             * .id()
             * .action()
             * .allowedRoleIds()
             * .credId()
             * .credType()
             * .decision()
             * .decisionReason()
             * .deniedRoleIds()
             * .ipIngress()
             * .method()
             * .path()
             * .recordType()
             * .requestId()
             * .serviceAccountId()
             * .timestamp()
             * .userId()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Data =
                Data(
                    checkRequired("id", id),
                    checkRequired("action", action),
                    checkRequired("allowedRoleIds", allowedRoleIds).map { it.toImmutable() },
                    checkRequired("credId", credId),
                    checkRequired("credType", credType),
                    checkRequired("decision", decision),
                    checkRequired("decisionReason", decisionReason),
                    checkRequired("deniedRoleIds", deniedRoleIds).map { it.toImmutable() },
                    checkRequired("ipIngress", ipIngress),
                    checkRequired("method", method),
                    checkRequired("path", path),
                    checkRequired("recordType", recordType),
                    checkRequired("requestId", requestId),
                    checkRequired("serviceAccountId", serviceAccountId),
                    checkRequired("timestamp", timestamp),
                    checkRequired("userId", userId),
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

            id()
            action()
            allowedRoleIds()
            credId()
            credType()
            decision().validate()
            decisionReason()
            deniedRoleIds()
            ipIngress()
            method()
            path()
            recordType().validate()
            requestId()
            serviceAccountId()
            timestamp()
            userId()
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
            (if (id.asKnown().isPresent) 1 else 0) +
                (if (action.asKnown().isPresent) 1 else 0) +
                (allowedRoleIds.asKnown().getOrNull()?.size ?: 0) +
                (if (credId.asKnown().isPresent) 1 else 0) +
                (if (credType.asKnown().isPresent) 1 else 0) +
                (decision.asKnown().getOrNull()?.validity() ?: 0) +
                (if (decisionReason.asKnown().isPresent) 1 else 0) +
                (deniedRoleIds.asKnown().getOrNull()?.size ?: 0) +
                (if (ipIngress.asKnown().isPresent) 1 else 0) +
                (if (method.asKnown().isPresent) 1 else 0) +
                (if (path.asKnown().isPresent) 1 else 0) +
                (recordType.asKnown().getOrNull()?.validity() ?: 0) +
                (if (requestId.asKnown().isPresent) 1 else 0) +
                (if (serviceAccountId.asKnown().isPresent) 1 else 0) +
                (if (timestamp.asKnown().isPresent) 1 else 0) +
                (if (userId.asKnown().isPresent) 1 else 0)

        /** Whether the request was allowed or refused. */
        class Decision @JsonCreator private constructor(private val value: JsonField<String>) :
            Enum {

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

                @JvmField val ALLOW = of("allow")

                @JvmField val DENY = of("deny")

                @JvmStatic fun of(value: String) = Decision(JsonField.of(value))
            }

            /** An enum containing [Decision]'s known values. */
            enum class Known {
                ALLOW,
                DENY,
            }

            /**
             * An enum containing [Decision]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [Decision] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                ALLOW,
                DENY,
                /**
                 * An enum member indicating that [Decision] was instantiated with an unknown value.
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
                    ALLOW -> Value.ALLOW
                    DENY -> Value.DENY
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
                    ALLOW -> Known.ALLOW
                    DENY -> Known.DENY
                    else -> throw TelnyxInvalidDataException("Unknown Decision: $value")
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
            fun validate(): Decision = apply {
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

                return other is Decision && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        /** Identifies the type of the resource. */
        class RecordType @JsonCreator private constructor(private val value: JsonField<String>) :
            Enum {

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

                @JvmField val IAM_ACCESS_LOG = of("iam_access_log")

                @JvmStatic fun of(value: String) = RecordType(JsonField.of(value))
            }

            /** An enum containing [RecordType]'s known values. */
            enum class Known {
                IAM_ACCESS_LOG
            }

            /**
             * An enum containing [RecordType]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [RecordType] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                IAM_ACCESS_LOG,
                /**
                 * An enum member indicating that [RecordType] was instantiated with an unknown
                 * value.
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
                    IAM_ACCESS_LOG -> Value.IAM_ACCESS_LOG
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
                    IAM_ACCESS_LOG -> Known.IAM_ACCESS_LOG
                    else -> throw TelnyxInvalidDataException("Unknown RecordType: $value")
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

            return other is Data &&
                id == other.id &&
                action == other.action &&
                allowedRoleIds == other.allowedRoleIds &&
                credId == other.credId &&
                credType == other.credType &&
                decision == other.decision &&
                decisionReason == other.decisionReason &&
                deniedRoleIds == other.deniedRoleIds &&
                ipIngress == other.ipIngress &&
                method == other.method &&
                path == other.path &&
                recordType == other.recordType &&
                requestId == other.requestId &&
                serviceAccountId == other.serviceAccountId &&
                timestamp == other.timestamp &&
                userId == other.userId &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                id,
                action,
                allowedRoleIds,
                credId,
                credType,
                decision,
                decisionReason,
                deniedRoleIds,
                ipIngress,
                method,
                path,
                recordType,
                requestId,
                serviceAccountId,
                timestamp,
                userId,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Data{id=$id, action=$action, allowedRoleIds=$allowedRoleIds, credId=$credId, credType=$credType, decision=$decision, decisionReason=$decisionReason, deniedRoleIds=$deniedRoleIds, ipIngress=$ipIngress, method=$method, path=$path, recordType=$recordType, requestId=$requestId, serviceAccountId=$serviceAccountId, timestamp=$timestamp, userId=$userId, additionalProperties=$additionalProperties}"
    }

    class Metadata
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val cursors: JsonField<Cursors>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("cursors") @ExcludeMissing cursors: JsonField<Cursors> = JsonMissing.of()
        ) : this(cursors, mutableMapOf())

        /**
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun cursors(): Cursors = cursors.getRequired("cursors")

        /**
         * Returns the raw JSON value of [cursors].
         *
         * Unlike [cursors], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("cursors") @ExcludeMissing fun _cursors(): JsonField<Cursors> = cursors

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
             * Returns a mutable builder for constructing an instance of [Metadata].
             *
             * The following fields are required:
             * ```java
             * .cursors()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Metadata]. */
        class Builder internal constructor() {

            private var cursors: JsonField<Cursors>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(metadata: Metadata) = apply {
                cursors = metadata.cursors
                additionalProperties = metadata.additionalProperties.toMutableMap()
            }

            fun cursors(cursors: Cursors) = cursors(JsonField.of(cursors))

            /**
             * Sets [Builder.cursors] to an arbitrary JSON value.
             *
             * You should usually call [Builder.cursors] with a well-typed [Cursors] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun cursors(cursors: JsonField<Cursors>) = apply { this.cursors = cursors }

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
             * Returns an immutable instance of [Metadata].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .cursors()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Metadata =
                Metadata(checkRequired("cursors", cursors), additionalProperties.toMutableMap())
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
        fun validate(): Metadata = apply {
            if (validated) {
                return@apply
            }

            cursors().validate()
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
        internal fun validity(): Int = (cursors.asKnown().getOrNull()?.validity() ?: 0)

        class Cursors
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val after: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("after") @ExcludeMissing after: JsonField<String> = JsonMissing.of()
            ) : this(after, mutableMapOf())

            /**
             * Pass it as `page[after]` to get the next page. `null` when the page holds fewer
             * entries than `page[size]`.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun after(): Optional<String> = after.getOptional("after")

            /**
             * Returns the raw JSON value of [after].
             *
             * Unlike [after], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("after") @ExcludeMissing fun _after(): JsonField<String> = after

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
                 * Returns a mutable builder for constructing an instance of [Cursors].
                 *
                 * The following fields are required:
                 * ```java
                 * .after()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Cursors]. */
            class Builder internal constructor() {

                private var after: JsonField<String>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(cursors: Cursors) = apply {
                    after = cursors.after
                    additionalProperties = cursors.additionalProperties.toMutableMap()
                }

                /**
                 * Pass it as `page[after]` to get the next page. `null` when the page holds fewer
                 * entries than `page[size]`.
                 */
                fun after(after: String?) = after(JsonField.ofNullable(after))

                /** Alias for calling [Builder.after] with `after.orElse(null)`. */
                fun after(after: Optional<String>) = after(after.getOrNull())

                /**
                 * Sets [Builder.after] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.after] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun after(after: JsonField<String>) = apply { this.after = after }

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
                 * Returns an immutable instance of [Cursors].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .after()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): Cursors =
                    Cursors(checkRequired("after", after), additionalProperties.toMutableMap())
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
            fun validate(): Cursors = apply {
                if (validated) {
                    return@apply
                }

                after()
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
            @JvmSynthetic internal fun validity(): Int = (if (after.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Cursors &&
                    after == other.after &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(after, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Cursors{after=$after, additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Metadata &&
                cursors == other.cursors &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(cursors, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Metadata{cursors=$cursors, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is IamRetrieveAccessLogsResponse &&
            data == other.data &&
            metadata == other.metadata &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(data, metadata, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "IamRetrieveAccessLogsResponse{data=$data, metadata=$metadata, additionalProperties=$additionalProperties}"
}
