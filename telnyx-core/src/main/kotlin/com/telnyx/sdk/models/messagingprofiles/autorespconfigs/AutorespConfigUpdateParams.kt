// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.messagingprofiles.autorespconfigs

import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.Params
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.core.http.QueryParams
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** Replaces the configuration of the specified auto-response rule. */
class AutorespConfigUpdateParams
private constructor(
    private val profileId: String,
    private val autorespCfgId: String?,
    private val messagingAutoRespConfigCreateSchema: MessagingAutoRespConfigCreateSchema,
    private val additionalHeaders: com.telnyx.sdk.core.http.Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun profileId(): String = profileId

    fun autorespCfgId(): Optional<String> = Optional.ofNullable(autorespCfgId)

    fun messagingAutoRespConfigCreateSchema(): MessagingAutoRespConfigCreateSchema =
        messagingAutoRespConfigCreateSchema

    fun _additionalBodyProperties(): Map<String, JsonValue> =
        messagingAutoRespConfigCreateSchema._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): com.telnyx.sdk.core.http.Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [AutorespConfigUpdateParams].
         *
         * The following fields are required:
         * ```java
         * .profileId()
         * .messagingAutoRespConfigCreateSchema()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [AutorespConfigUpdateParams]. */
    class Builder internal constructor() {

        private var profileId: String? = null
        private var autorespCfgId: String? = null
        private var messagingAutoRespConfigCreateSchema: MessagingAutoRespConfigCreateSchema? = null
        private var additionalHeaders: com.telnyx.sdk.core.http.Headers.Builder =
            com.telnyx.sdk.core.http.Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(autorespConfigUpdateParams: AutorespConfigUpdateParams) = apply {
            profileId = autorespConfigUpdateParams.profileId
            autorespCfgId = autorespConfigUpdateParams.autorespCfgId
            messagingAutoRespConfigCreateSchema =
                autorespConfigUpdateParams.messagingAutoRespConfigCreateSchema
            additionalHeaders = autorespConfigUpdateParams.additionalHeaders.toBuilder()
            additionalQueryParams = autorespConfigUpdateParams.additionalQueryParams.toBuilder()
        }

        fun profileId(profileId: String) = apply { this.profileId = profileId }

        fun autorespCfgId(autorespCfgId: String?) = apply { this.autorespCfgId = autorespCfgId }

        /** Alias for calling [Builder.autorespCfgId] with `autorespCfgId.orElse(null)`. */
        fun autorespCfgId(autorespCfgId: Optional<String>) =
            autorespCfgId(autorespCfgId.getOrNull())

        fun messagingAutoRespConfigCreateSchema(
            messagingAutoRespConfigCreateSchema: MessagingAutoRespConfigCreateSchema
        ) = apply { this.messagingAutoRespConfigCreateSchema = messagingAutoRespConfigCreateSchema }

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
         * Returns an immutable instance of [AutorespConfigUpdateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .profileId()
         * .messagingAutoRespConfigCreateSchema()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): AutorespConfigUpdateParams =
            AutorespConfigUpdateParams(
                checkRequired("profileId", profileId),
                autorespCfgId,
                checkRequired(
                    "messagingAutoRespConfigCreateSchema",
                    messagingAutoRespConfigCreateSchema,
                ),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): MessagingAutoRespConfigCreateSchema = messagingAutoRespConfigCreateSchema

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> profileId
            1 -> autorespCfgId ?: ""
            else -> ""
        }

    override fun _headers(): com.telnyx.sdk.core.http.Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is AutorespConfigUpdateParams &&
            profileId == other.profileId &&
            autorespCfgId == other.autorespCfgId &&
            messagingAutoRespConfigCreateSchema == other.messagingAutoRespConfigCreateSchema &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(
            profileId,
            autorespCfgId,
            messagingAutoRespConfigCreateSchema,
            additionalHeaders,
            additionalQueryParams,
        )

    override fun toString() =
        "AutorespConfigUpdateParams{profileId=$profileId, autorespCfgId=$autorespCfgId, messagingAutoRespConfigCreateSchema=$messagingAutoRespConfigCreateSchema, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
