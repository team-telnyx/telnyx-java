// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.sandboxes

import com.telnyx.sdk.core.Params
import com.telnyx.sdk.core.http.QueryParams
import java.time.OffsetDateTime
import java.time.format.DateTimeFormatter
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * The latest values plus a per-minute series for a time range: CPU, memory, disk, network, and each
 * GPU's utilization and memory. The range defaults to the last 60 minutes of the sandbox's life (up
 * to now, or to its end) and spans at most 24 h; the series has one point per 60 s, is empty where
 * nothing is stored, and is kept 30 days.
 *
 * CPU, network and disk are measured on the host, outside the sandbox; disk is the bytes used on
 * `/data`, the sandbox's disk, refreshed every one to two minutes, and doesn't include the root
 * filesystem. Memory and GPU numbers are reported from inside the sandbox. Memory, disk and GPU
 * numbers are for display only. GPU numbers are read inside the sandbox with `nvidia-smi` about
 * every 15 s, so they need an image with glibc. A sandbox's last few seconds, and a sandbox that
 * lives less than about 15 s, may not be measured.
 */
class SandboxRetrieveMetricsParams
private constructor(
    private val sandboxId: String?,
    private val from: OffsetDateTime?,
    private val to: OffsetDateTime?,
    private val additionalHeaders: com.telnyx.sdk.core.http.Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun sandboxId(): Optional<String> = Optional.ofNullable(sandboxId)

    /**
     * Start of the range (RFC 3339, with a UTC offset). Default: 60 minutes before `to`, clipped to
     * the sandbox's lifetime.
     */
    fun from(): Optional<OffsetDateTime> = Optional.ofNullable(from)

    /**
     * End of the range (RFC 3339, with a UTC offset). Default: now, or the sandbox's end if it has
     * ended.
     */
    fun to(): Optional<OffsetDateTime> = Optional.ofNullable(to)

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): com.telnyx.sdk.core.http.Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic fun none(): SandboxRetrieveMetricsParams = builder().build()

        /**
         * Returns a mutable builder for constructing an instance of [SandboxRetrieveMetricsParams].
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [SandboxRetrieveMetricsParams]. */
    class Builder internal constructor() {

        private var sandboxId: String? = null
        private var from: OffsetDateTime? = null
        private var to: OffsetDateTime? = null
        private var additionalHeaders: com.telnyx.sdk.core.http.Headers.Builder =
            com.telnyx.sdk.core.http.Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(sandboxRetrieveMetricsParams: SandboxRetrieveMetricsParams) = apply {
            sandboxId = sandboxRetrieveMetricsParams.sandboxId
            from = sandboxRetrieveMetricsParams.from
            to = sandboxRetrieveMetricsParams.to
            additionalHeaders = sandboxRetrieveMetricsParams.additionalHeaders.toBuilder()
            additionalQueryParams = sandboxRetrieveMetricsParams.additionalQueryParams.toBuilder()
        }

        fun sandboxId(sandboxId: String?) = apply { this.sandboxId = sandboxId }

        /** Alias for calling [Builder.sandboxId] with `sandboxId.orElse(null)`. */
        fun sandboxId(sandboxId: Optional<String>) = sandboxId(sandboxId.getOrNull())

        /**
         * Start of the range (RFC 3339, with a UTC offset). Default: 60 minutes before `to`,
         * clipped to the sandbox's lifetime.
         */
        fun from(from: OffsetDateTime?) = apply { this.from = from }

        /** Alias for calling [Builder.from] with `from.orElse(null)`. */
        fun from(from: Optional<OffsetDateTime>) = from(from.getOrNull())

        /**
         * End of the range (RFC 3339, with a UTC offset). Default: now, or the sandbox's end if it
         * has ended.
         */
        fun to(to: OffsetDateTime?) = apply { this.to = to }

        /** Alias for calling [Builder.to] with `to.orElse(null)`. */
        fun to(to: Optional<OffsetDateTime>) = to(to.getOrNull())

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
         * Returns an immutable instance of [SandboxRetrieveMetricsParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): SandboxRetrieveMetricsParams =
            SandboxRetrieveMetricsParams(
                sandboxId,
                from,
                to,
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> sandboxId ?: ""
            else -> ""
        }

    override fun _headers(): com.telnyx.sdk.core.http.Headers = additionalHeaders

    override fun _queryParams(): QueryParams =
        QueryParams.builder()
            .apply {
                from?.let { put("from", DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(it)) }
                to?.let { put("to", DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(it)) }
                putAll(additionalQueryParams)
            }
            .build()

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is SandboxRetrieveMetricsParams &&
            sandboxId == other.sandboxId &&
            from == other.from &&
            to == other.to &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(sandboxId, from, to, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "SandboxRetrieveMetricsParams{sandboxId=$sandboxId, from=$from, to=$to, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
