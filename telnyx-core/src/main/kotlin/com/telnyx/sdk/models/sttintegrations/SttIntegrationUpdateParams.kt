// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.sttintegrations

import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.Params
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.core.http.QueryParams
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Update one of your own community STT engines. `PATCH` behaves the same as `PUT`: only the fields
 * you send are changed. `name` cannot be changed after creation: it may be sent only if it equals
 * the engine's current name, otherwise the request is rejected with a `422`. Changing
 * `websocket_url`, any `supported_*` field, `models` (including any model's `supported_languages`),
 * `default_model`, or narrowing-to-public `visibility` invalidates an existing approval — the
 * engine returns to `review_status: null` and must be re-reviewed, since what was approved is no
 * longer what's being served.
 */
class SttIntegrationUpdateParams
private constructor(
    private val id: String?,
    private val updateCommunitySttEngineRequest: UpdateCommunitySttEngineRequest,
    private val additionalHeaders: com.telnyx.sdk.core.http.Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun id(): Optional<String> = Optional.ofNullable(id)

    /**
     * Every field is optional — only the fields present in the request are changed. `name`,
     * `websocket_url`, `models`, `default_model` and `visibility` reject an explicit `null`
     * (they're required on the underlying record); omit a field entirely to leave it unchanged.
     * Send `null` to clear `documentation_url`, `contact_email`, `data_retention_policy_url` or
     * `fallback_engine`. `name` is immutable: send it only if it equals the current name.
     */
    fun updateCommunitySttEngineRequest(): UpdateCommunitySttEngineRequest =
        updateCommunitySttEngineRequest

    fun _additionalBodyProperties(): Map<String, JsonValue> =
        updateCommunitySttEngineRequest._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): com.telnyx.sdk.core.http.Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [SttIntegrationUpdateParams].
         *
         * The following fields are required:
         * ```java
         * .updateCommunitySttEngineRequest()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [SttIntegrationUpdateParams]. */
    class Builder internal constructor() {

        private var id: String? = null
        private var updateCommunitySttEngineRequest: UpdateCommunitySttEngineRequest? = null
        private var additionalHeaders: com.telnyx.sdk.core.http.Headers.Builder =
            com.telnyx.sdk.core.http.Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(sttIntegrationUpdateParams: SttIntegrationUpdateParams) = apply {
            id = sttIntegrationUpdateParams.id
            updateCommunitySttEngineRequest =
                sttIntegrationUpdateParams.updateCommunitySttEngineRequest
            additionalHeaders = sttIntegrationUpdateParams.additionalHeaders.toBuilder()
            additionalQueryParams = sttIntegrationUpdateParams.additionalQueryParams.toBuilder()
        }

        fun id(id: String?) = apply { this.id = id }

        /** Alias for calling [Builder.id] with `id.orElse(null)`. */
        fun id(id: Optional<String>) = id(id.getOrNull())

        /**
         * Every field is optional — only the fields present in the request are changed. `name`,
         * `websocket_url`, `models`, `default_model` and `visibility` reject an explicit `null`
         * (they're required on the underlying record); omit a field entirely to leave it unchanged.
         * Send `null` to clear `documentation_url`, `contact_email`, `data_retention_policy_url` or
         * `fallback_engine`. `name` is immutable: send it only if it equals the current name.
         */
        fun updateCommunitySttEngineRequest(
            updateCommunitySttEngineRequest: UpdateCommunitySttEngineRequest
        ) = apply { this.updateCommunitySttEngineRequest = updateCommunitySttEngineRequest }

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
         * Returns an immutable instance of [SttIntegrationUpdateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .updateCommunitySttEngineRequest()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): SttIntegrationUpdateParams =
            SttIntegrationUpdateParams(
                id,
                checkRequired("updateCommunitySttEngineRequest", updateCommunitySttEngineRequest),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): UpdateCommunitySttEngineRequest = updateCommunitySttEngineRequest

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> id ?: ""
            else -> ""
        }

    override fun _headers(): com.telnyx.sdk.core.http.Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is SttIntegrationUpdateParams &&
            id == other.id &&
            updateCommunitySttEngineRequest == other.updateCommunitySttEngineRequest &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(id, updateCommunitySttEngineRequest, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "SttIntegrationUpdateParams{id=$id, updateCommunitySttEngineRequest=$updateCommunitySttEngineRequest, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
