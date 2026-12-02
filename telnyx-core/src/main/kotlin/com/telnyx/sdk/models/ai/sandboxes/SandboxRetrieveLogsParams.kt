// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.sandboxes

import com.telnyx.sdk.core.Params
import com.telnyx.sdk.core.http.QueryParams
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * The output (stdout and stderr) of the sandbox's main process. Exec output isn't included; read it
 * through the exec attach WebSocket.
 * - **`follow=false` (default):** one page of stored output as JSON, in order. Paging uses a
 *   cursor, not page numbers, because the log keeps growing: pass `meta.next_page_after` as
 *   `page[after]` for the next page. `meta.next_page_after` is `null` once you've reached the end
 *   of what's stored so far; keep your last position to poll a running sandbox.
 * - **`follow=true`:** a Server-Sent Events stream (`text/event-stream`): the output stored so far,
 *   then new output a few seconds after the sandbox prints it. Every `log` and `gap` event's `id`
 *   is a position: after a cut connection (e.g. the edge proxy's ~600 s connection limit),
 *   reconnect with `Last-Event-ID` (or `page[after]`) to continue without gaps or duplicates. A
 *   heartbeat comment arrives every 30 s. Once the sandbox has ended and every stored line was
 *   sent, an `end` event says how its log ended: `complete`, `incomplete` (with `reason`), or
 *   `settling` (a later read may return more); then the stream closes. A sandbox that hasn't ended,
 *   queued ones included, never gets `end`.
 *
 * Every line names its stream, and `stream=stdout|stderr` keeps only that stream's lines (and the
 * gaps that touch it), with either value of `follow`. Lines are in the order they were stored,
 * which closely follows the order the sandbox printed them (lines a few seconds apart can
 * interleave); each carries the time it was written, to the nanosecond. Lines are cut at 256 KiB,
 * and bytes that weren't valid UTF-8 appear as U+FFFD.
 *
 * Output that isn't available is shown in place as a `gap` entry, never skipped, with its reason:
 * `expired` (past its retention, or removed or changed in your bucket), `log_bucket_unavailable`
 * (your bucket couldn't be written) or `size_cap_reached`. A position that isn't one this API
 * returned is a `422`.
 *
 * The logs are stored in your own Cloud Storage bucket (the sandbox's `log_bucket`), where you can
 * also read them with any S3 tool: under `sandboxes/{sandbox_id}/`, zstd-compressed NDJSON objects,
 * one record per line, `{"ts": …, "stream": "stdout"|"stderr", "line": …}`: chunk objects
 * (`chunks/<sha256>.ndjson.zst`) while the sandbox runs, then the whole log as
 * `logs-<id>-<nnnn>.ndjson.zst`.
 */
class SandboxRetrieveLogsParams
private constructor(
    private val sandboxId: String?,
    private val follow: Boolean?,
    private val pageAfter: String?,
    private val pageSize: Long?,
    private val stream: LogStream?,
    private val lastEventId: String?,
    private val additionalHeaders: com.telnyx.sdk.core.http.Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun sandboxId(): Optional<String> = Optional.ofNullable(sandboxId)

    /**
     * `false`: one page of stored output as JSON. `true`: a Server-Sent Events stream of the stored
     * output, then new output as it's stored, until the sandbox ends.
     */
    fun follow(): Optional<Boolean> = Optional.ofNullable(follow)

    /**
     * Continue after this position (`meta.next_page_after`, or an event `id`). Omit it to start at
     * the beginning of the retained log.
     */
    fun pageAfter(): Optional<String> = Optional.ofNullable(pageAfter)

    /** Entries per page (max 100); `follow=false` only. */
    fun pageSize(): Optional<Long> = Optional.ofNullable(pageSize)

    /**
     * Only `stdout` or only `stderr` (and the gaps that touch it), with either value of `follow`.
     */
    fun stream(): Optional<LogStream> = Optional.ofNullable(stream)

    fun lastEventId(): Optional<String> = Optional.ofNullable(lastEventId)

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): com.telnyx.sdk.core.http.Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic fun none(): SandboxRetrieveLogsParams = builder().build()

        /**
         * Returns a mutable builder for constructing an instance of [SandboxRetrieveLogsParams].
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [SandboxRetrieveLogsParams]. */
    class Builder internal constructor() {

        private var sandboxId: String? = null
        private var follow: Boolean? = null
        private var pageAfter: String? = null
        private var pageSize: Long? = null
        private var stream: LogStream? = null
        private var lastEventId: String? = null
        private var additionalHeaders: com.telnyx.sdk.core.http.Headers.Builder =
            com.telnyx.sdk.core.http.Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(sandboxRetrieveLogsParams: SandboxRetrieveLogsParams) = apply {
            sandboxId = sandboxRetrieveLogsParams.sandboxId
            follow = sandboxRetrieveLogsParams.follow
            pageAfter = sandboxRetrieveLogsParams.pageAfter
            pageSize = sandboxRetrieveLogsParams.pageSize
            stream = sandboxRetrieveLogsParams.stream
            lastEventId = sandboxRetrieveLogsParams.lastEventId
            additionalHeaders = sandboxRetrieveLogsParams.additionalHeaders.toBuilder()
            additionalQueryParams = sandboxRetrieveLogsParams.additionalQueryParams.toBuilder()
        }

        fun sandboxId(sandboxId: String?) = apply { this.sandboxId = sandboxId }

        /** Alias for calling [Builder.sandboxId] with `sandboxId.orElse(null)`. */
        fun sandboxId(sandboxId: Optional<String>) = sandboxId(sandboxId.getOrNull())

        /**
         * `false`: one page of stored output as JSON. `true`: a Server-Sent Events stream of the
         * stored output, then new output as it's stored, until the sandbox ends.
         */
        fun follow(follow: Boolean?) = apply { this.follow = follow }

        /**
         * Alias for [Builder.follow].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun follow(follow: Boolean) = follow(follow as Boolean?)

        /** Alias for calling [Builder.follow] with `follow.orElse(null)`. */
        fun follow(follow: Optional<Boolean>) = follow(follow.getOrNull())

        /**
         * Continue after this position (`meta.next_page_after`, or an event `id`). Omit it to start
         * at the beginning of the retained log.
         */
        fun pageAfter(pageAfter: String?) = apply { this.pageAfter = pageAfter }

        /** Alias for calling [Builder.pageAfter] with `pageAfter.orElse(null)`. */
        fun pageAfter(pageAfter: Optional<String>) = pageAfter(pageAfter.getOrNull())

        /** Entries per page (max 100); `follow=false` only. */
        fun pageSize(pageSize: Long?) = apply { this.pageSize = pageSize }

        /**
         * Alias for [Builder.pageSize].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun pageSize(pageSize: Long) = pageSize(pageSize as Long?)

        /** Alias for calling [Builder.pageSize] with `pageSize.orElse(null)`. */
        fun pageSize(pageSize: Optional<Long>) = pageSize(pageSize.getOrNull())

        /**
         * Only `stdout` or only `stderr` (and the gaps that touch it), with either value of
         * `follow`.
         */
        fun stream(stream: LogStream?) = apply { this.stream = stream }

        /** Alias for calling [Builder.stream] with `stream.orElse(null)`. */
        fun stream(stream: Optional<LogStream>) = stream(stream.getOrNull())

        fun lastEventId(lastEventId: String?) = apply { this.lastEventId = lastEventId }

        /** Alias for calling [Builder.lastEventId] with `lastEventId.orElse(null)`. */
        fun lastEventId(lastEventId: Optional<String>) = lastEventId(lastEventId.getOrNull())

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
         * Returns an immutable instance of [SandboxRetrieveLogsParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): SandboxRetrieveLogsParams =
            SandboxRetrieveLogsParams(
                sandboxId,
                follow,
                pageAfter,
                pageSize,
                stream,
                lastEventId,
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> sandboxId ?: ""
            else -> ""
        }

    override fun _headers(): com.telnyx.sdk.core.http.Headers =
        com.telnyx.sdk.core.http.Headers.builder()
            .apply {
                lastEventId?.let { put("Last-Event-ID", it) }
                putAll(additionalHeaders)
            }
            .build()

    override fun _queryParams(): QueryParams =
        QueryParams.builder()
            .apply {
                follow?.let { put("follow", it.toString()) }
                pageAfter?.let { put("page[after]", it) }
                pageSize?.let { put("page[size]", it.toString()) }
                stream?.let { put("stream", it.toString()) }
                putAll(additionalQueryParams)
            }
            .build()

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is SandboxRetrieveLogsParams &&
            sandboxId == other.sandboxId &&
            follow == other.follow &&
            pageAfter == other.pageAfter &&
            pageSize == other.pageSize &&
            stream == other.stream &&
            lastEventId == other.lastEventId &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(
            sandboxId,
            follow,
            pageAfter,
            pageSize,
            stream,
            lastEventId,
            additionalHeaders,
            additionalQueryParams,
        )

    override fun toString() =
        "SandboxRetrieveLogsParams{sandboxId=$sandboxId, follow=$follow, pageAfter=$pageAfter, pageSize=$pageSize, stream=$stream, lastEventId=$lastEventId, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
