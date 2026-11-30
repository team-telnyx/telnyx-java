// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.sandboxes.files

import com.telnyx.sdk.core.Params
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.core.http.QueryParams
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * **Without `list`:** downloads the file at `path` as raw bytes (`application/octet-stream`),
 * following a symlink. Its length is declared in `Content-Length` before the content: **a response
 * shorter than its `Content-Length` was cut** (the sandbox stopped answering, the file shrank while
 * it was read, or the time budget ran out); retry. A file over 64 MiB is `file_too_large`, sent
 * before any content. A directory is `path_type_mismatch` (list it with `list=true`), and so is
 * anything that's neither a file nor a directory (a device, FIFO or socket). Files of at most 1
 * MiB, pseudo-files included (`/proc`, `/sys`), are read whole inside the sandbox first, so their
 * real length is declared; reading a pseudo-file can use up to 64 MiB of the sandbox's own memory.
 *
 * **With `list=true`:** lists the directory at `path` (a symlink there is followed) as JSON, sorted
 * by name in byte order and paged with `page[number]` and `page[size]`. `.` and `..` aren't listed;
 * hidden entries are. Symlinks inside are listed as `symlink`, with their own size and time, never
 * followed; devices, FIFOs and sockets are `other`. A directory with more than 100000 entries is
 * `directory_too_large`. Each page is a fresh listing, so entries can move between pages while the
 * directory changes. Names that aren't valid UTF-8 are shown with each invalid byte replaced by
 * U+FFFD, so they can't be addressed through these endpoints (use an exec). Listing a file is
 * `path_type_mismatch`.
 *
 * `path` is absolute, at most 4096 bytes in UTF-8, and must be valid UTF-8 once percent-decoded;
 * it's taken as the sandbox's kernel resolves it (`.`, `..` and `//` included). A path holding a
 * NUL byte is `invalid_path`.
 *
 * The sandbox must be running (else `sandbox_not_running`); file calls keep working during the
 * stop's grace period, so you can fetch results from a sandbox that's ending. They run as the
 * sandbox's own user, with its permissions: what that user may not do, or a read-only file system,
 * is `permission_denied`. Another refusal by the sandbox's file system (no space, a name too long,
 * a busy file or mount point, a symlink loop, an I/O error) is `file_operation_failed`, with a
 * fixed text naming the reason. File calls don't count as activity for `idle_timeout`.
 *
 * Each call has a 64 MiB limit and a time budget of about 12 s for its whole transfer, so a
 * full-size file needs about 5.3 MiB/s between you and the API to read, and about 6.4 MiB/s to
 * write (a write's body must arrive 2 s before the budget ends). Move larger data through Cloud
 * Storage from an exec.
 */
class FileListParams
private constructor(
    private val sandboxId: String?,
    private val path: String,
    private val list: Boolean?,
    private val pageNumber: Long?,
    private val pageSize: Long?,
    private val additionalHeaders: com.telnyx.sdk.core.http.Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun sandboxId(): Optional<String> = Optional.ofNullable(sandboxId)

    /** Absolute path inside the sandbox, e.g. `/app/out.txt`, at most 4096 bytes in UTF-8. */
    fun path(): String = path

    /** List the directory at `path` instead. */
    fun list(): Optional<Boolean> = Optional.ofNullable(list)

    /** Page number (1-based). */
    fun pageNumber(): Optional<Long> = Optional.ofNullable(pageNumber)

    /** Number of items per page (max 100). */
    fun pageSize(): Optional<Long> = Optional.ofNullable(pageSize)

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): com.telnyx.sdk.core.http.Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [FileListParams].
         *
         * The following fields are required:
         * ```java
         * .path()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [FileListParams]. */
    class Builder internal constructor() {

        private var sandboxId: String? = null
        private var path: String? = null
        private var list: Boolean? = null
        private var pageNumber: Long? = null
        private var pageSize: Long? = null
        private var additionalHeaders: com.telnyx.sdk.core.http.Headers.Builder =
            com.telnyx.sdk.core.http.Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(fileListParams: FileListParams) = apply {
            sandboxId = fileListParams.sandboxId
            path = fileListParams.path
            list = fileListParams.list
            pageNumber = fileListParams.pageNumber
            pageSize = fileListParams.pageSize
            additionalHeaders = fileListParams.additionalHeaders.toBuilder()
            additionalQueryParams = fileListParams.additionalQueryParams.toBuilder()
        }

        fun sandboxId(sandboxId: String?) = apply { this.sandboxId = sandboxId }

        /** Alias for calling [Builder.sandboxId] with `sandboxId.orElse(null)`. */
        fun sandboxId(sandboxId: Optional<String>) = sandboxId(sandboxId.getOrNull())

        /** Absolute path inside the sandbox, e.g. `/app/out.txt`, at most 4096 bytes in UTF-8. */
        fun path(path: String) = apply { this.path = path }

        /** List the directory at `path` instead. */
        fun list(list: Boolean?) = apply { this.list = list }

        /**
         * Alias for [Builder.list].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun list(list: Boolean) = list(list as Boolean?)

        /** Alias for calling [Builder.list] with `list.orElse(null)`. */
        fun list(list: Optional<Boolean>) = list(list.getOrNull())

        /** Page number (1-based). */
        fun pageNumber(pageNumber: Long?) = apply { this.pageNumber = pageNumber }

        /**
         * Alias for [Builder.pageNumber].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun pageNumber(pageNumber: Long) = pageNumber(pageNumber as Long?)

        /** Alias for calling [Builder.pageNumber] with `pageNumber.orElse(null)`. */
        fun pageNumber(pageNumber: Optional<Long>) = pageNumber(pageNumber.getOrNull())

        /** Number of items per page (max 100). */
        fun pageSize(pageSize: Long?) = apply { this.pageSize = pageSize }

        /**
         * Alias for [Builder.pageSize].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun pageSize(pageSize: Long) = pageSize(pageSize as Long?)

        /** Alias for calling [Builder.pageSize] with `pageSize.orElse(null)`. */
        fun pageSize(pageSize: Optional<Long>) = pageSize(pageSize.getOrNull())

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
         * Returns an immutable instance of [FileListParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .path()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): FileListParams =
            FileListParams(
                sandboxId,
                checkRequired("path", path),
                list,
                pageNumber,
                pageSize,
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
                put("path", path)
                list?.let { put("list", it.toString()) }
                pageNumber?.let { put("page[number]", it.toString()) }
                pageSize?.let { put("page[size]", it.toString()) }
                putAll(additionalQueryParams)
            }
            .build()

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is FileListParams &&
            sandboxId == other.sandboxId &&
            path == other.path &&
            list == other.list &&
            pageNumber == other.pageNumber &&
            pageSize == other.pageSize &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(
            sandboxId,
            path,
            list,
            pageNumber,
            pageSize,
            additionalHeaders,
            additionalQueryParams,
        )

    override fun toString() =
        "FileListParams{sandboxId=$sandboxId, path=$path, list=$list, pageNumber=$pageNumber, pageSize=$pageSize, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
