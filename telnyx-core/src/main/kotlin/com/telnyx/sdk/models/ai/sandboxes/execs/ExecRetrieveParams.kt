// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.sandboxes.execs

import com.telnyx.sdk.core.Params
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.core.http.QueryParams
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Returns the exec: `status`, `exit_code` and `reason`. With `wait`, it's a long-poll: it returns
 * as soon as the exec has ended, or after at most 10 s, always with `200`; call again until
 * `status` is `exited`, `failed` or `terminated`. If the sandbox can't answer, you get the last
 * known state.
 */
class ExecRetrieveParams
private constructor(
    private val sandboxId: String,
    private val execId: String?,
    private val wait: Long?,
    private val additionalHeaders: com.telnyx.sdk.core.http.Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun sandboxId(): String = sandboxId

    fun execId(): Optional<String> = Optional.ofNullable(execId)

    /**
     * Seconds to wait for the exec to end. `0` (default) returns at once; the server waits at most
     * 10 s and clamps larger values.
     */
    fun wait(): Optional<Long> = Optional.ofNullable(wait)

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): com.telnyx.sdk.core.http.Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [ExecRetrieveParams].
         *
         * The following fields are required:
         * ```java
         * .sandboxId()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ExecRetrieveParams]. */
    class Builder internal constructor() {

        private var sandboxId: String? = null
        private var execId: String? = null
        private var wait: Long? = null
        private var additionalHeaders: com.telnyx.sdk.core.http.Headers.Builder =
            com.telnyx.sdk.core.http.Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(execRetrieveParams: ExecRetrieveParams) = apply {
            sandboxId = execRetrieveParams.sandboxId
            execId = execRetrieveParams.execId
            wait = execRetrieveParams.wait
            additionalHeaders = execRetrieveParams.additionalHeaders.toBuilder()
            additionalQueryParams = execRetrieveParams.additionalQueryParams.toBuilder()
        }

        fun sandboxId(sandboxId: String) = apply { this.sandboxId = sandboxId }

        fun execId(execId: String?) = apply { this.execId = execId }

        /** Alias for calling [Builder.execId] with `execId.orElse(null)`. */
        fun execId(execId: Optional<String>) = execId(execId.getOrNull())

        /**
         * Seconds to wait for the exec to end. `0` (default) returns at once; the server waits at
         * most 10 s and clamps larger values.
         */
        fun wait(wait: Long?) = apply { this.wait = wait }

        /**
         * Alias for [Builder.wait].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun wait(wait: Long) = wait(wait as Long?)

        /** Alias for calling [Builder.wait] with `wait.orElse(null)`. */
        fun wait(wait: Optional<Long>) = wait(wait.getOrNull())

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
         * Returns an immutable instance of [ExecRetrieveParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .sandboxId()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): ExecRetrieveParams =
            ExecRetrieveParams(
                checkRequired("sandboxId", sandboxId),
                execId,
                wait,
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> sandboxId
            1 -> execId ?: ""
            else -> ""
        }

    override fun _headers(): com.telnyx.sdk.core.http.Headers = additionalHeaders

    override fun _queryParams(): QueryParams =
        QueryParams.builder()
            .apply {
                wait?.let { put("wait", it.toString()) }
                putAll(additionalQueryParams)
            }
            .build()

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ExecRetrieveParams &&
            sandboxId == other.sandboxId &&
            execId == other.execId &&
            wait == other.wait &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(sandboxId, execId, wait, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "ExecRetrieveParams{sandboxId=$sandboxId, execId=$execId, wait=$wait, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
