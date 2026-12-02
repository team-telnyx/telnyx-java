// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.sandboxes.files

import com.telnyx.sdk.core.Params
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.core.http.QueryParams
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Writes the raw request body to the file at `path`, whatever its `Content-Type`: `201` with the
 * file's entry when it was created, `200` when it replaced one. **The file is replaced in one
 * step:** readers see the whole old content or the whole new content, and a write that fails or is
 * cut off (the client leaves, the body is too large, the time runs out) leaves the file exactly as
 * it was. Missing parent directories are created (`0755`) once the whole body has arrived. A new
 * file gets `0644`; a replaced one keeps its permission bits. A write through a symlink writes the
 * file it points to and keeps the link, even when that file doesn't exist yet.
 *
 * **Permissions:** a write needs permission to write both the file and its directory
 * (`permission_denied` otherwise: a file you own in a directory you can't write can still be
 * changed with an exec), and a non-root writer becomes the replaced file's owner; root keeps the
 * old owner. **Costs:** an overwrite needs room for both copies until the new one replaces the old;
 * hard links to the old file keep the old content, and processes holding it open keep reading it.
 * Files the sandbox mounts itself (`/etc/hosts`, `/etc/resolv.conf`, `/etc/hostname`) can't be
 * replaced this way (`file_operation_failed`; use an exec).
 *
 * A directory at `path`, or something that's neither a file nor a directory (a device, FIFO or
 * socket, which is kept), is `path_type_mismatch`; so is a `path` ending in `/`, or a parent that's
 * a file. A `path` ending in `.` or `..`, or under the reserved `/.telnyx` directory, is
 * `invalid_path`.
 *
 * **Size and time:** up to 64 MiB. A declared `Content-Length` over it is `file_too_large` before
 * anything is sent to the sandbox; a body without one is refused as soon as it passes it. The body
 * must be complete 2 s before the call's time budget ends: a body still arriving then is `408`
 * (code 10008), and the file is unchanged. **A `503` after the whole body was sent may have written
 * the file**; retrying writes the same content again, which is harmless.
 *
 * **With `directory=true`** and an empty body (else `400`): creates the directory at `path` with
 * any missing parents, `201`, or `200` if a directory was already there; trailing slashes are
 * ignored, and a file in the way is `path_type_mismatch`.
 *
 * Send an `Idempotency-Key`: a retry with the same key, path, flags and body gets the stored
 * answer, and nothing is written again; a different request with it is `idempotency_key_reused`.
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
class FileCreateParams
private constructor(
    private val sandboxId: String?,
    private val path: String,
    private val directory: Boolean?,
    private val idempotencyKey: String?,
    private val body: String?,
    private val additionalHeaders: com.telnyx.sdk.core.http.Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun sandboxId(): Optional<String> = Optional.ofNullable(sandboxId)

    /** Absolute path inside the sandbox, e.g. `/app/out.txt`, at most 4096 bytes in UTF-8. */
    fun path(): String = path

    /** Create a directory at `path` (send an empty body). */
    fun directory(): Optional<Boolean> = Optional.ofNullable(directory)

    fun idempotencyKey(): Optional<String> = Optional.ofNullable(idempotencyKey)

    fun body(): Optional<String> = Optional.ofNullable(body)

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): com.telnyx.sdk.core.http.Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [FileCreateParams].
         *
         * The following fields are required:
         * ```java
         * .path()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [FileCreateParams]. */
    class Builder internal constructor() {

        private var sandboxId: String? = null
        private var path: String? = null
        private var directory: Boolean? = null
        private var idempotencyKey: String? = null
        private var body: String? = null
        private var additionalHeaders: com.telnyx.sdk.core.http.Headers.Builder =
            com.telnyx.sdk.core.http.Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(fileCreateParams: FileCreateParams) = apply {
            sandboxId = fileCreateParams.sandboxId
            path = fileCreateParams.path
            directory = fileCreateParams.directory
            idempotencyKey = fileCreateParams.idempotencyKey
            body = fileCreateParams.body
            additionalHeaders = fileCreateParams.additionalHeaders.toBuilder()
            additionalQueryParams = fileCreateParams.additionalQueryParams.toBuilder()
        }

        fun sandboxId(sandboxId: String?) = apply { this.sandboxId = sandboxId }

        /** Alias for calling [Builder.sandboxId] with `sandboxId.orElse(null)`. */
        fun sandboxId(sandboxId: Optional<String>) = sandboxId(sandboxId.getOrNull())

        /** Absolute path inside the sandbox, e.g. `/app/out.txt`, at most 4096 bytes in UTF-8. */
        fun path(path: String) = apply { this.path = path }

        /** Create a directory at `path` (send an empty body). */
        fun directory(directory: Boolean?) = apply { this.directory = directory }

        /**
         * Alias for [Builder.directory].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun directory(directory: Boolean) = directory(directory as Boolean?)

        /** Alias for calling [Builder.directory] with `directory.orElse(null)`. */
        fun directory(directory: Optional<Boolean>) = directory(directory.getOrNull())

        fun idempotencyKey(idempotencyKey: String?) = apply { this.idempotencyKey = idempotencyKey }

        /** Alias for calling [Builder.idempotencyKey] with `idempotencyKey.orElse(null)`. */
        fun idempotencyKey(idempotencyKey: Optional<String>) =
            idempotencyKey(idempotencyKey.getOrNull())

        fun body(body: String?) = apply { this.body = body }

        /** Alias for calling [Builder.body] with `body.orElse(null)`. */
        fun body(body: Optional<String>) = body(body.getOrNull())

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
         * Returns an immutable instance of [FileCreateParams].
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
        fun build(): FileCreateParams =
            FileCreateParams(
                sandboxId,
                checkRequired("path", path),
                directory,
                idempotencyKey,
                body,
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Optional<String> = Optional.ofNullable(body)

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> sandboxId ?: ""
            else -> ""
        }

    override fun _headers(): com.telnyx.sdk.core.http.Headers =
        com.telnyx.sdk.core.http.Headers.builder()
            .apply {
                idempotencyKey?.let { put("Idempotency-Key", it) }
                putAll(additionalHeaders)
            }
            .build()

    override fun _queryParams(): QueryParams =
        QueryParams.builder()
            .apply {
                put("path", path)
                directory?.let { put("directory", it.toString()) }
                putAll(additionalQueryParams)
            }
            .build()

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is FileCreateParams &&
            sandboxId == other.sandboxId &&
            path == other.path &&
            directory == other.directory &&
            idempotencyKey == other.idempotencyKey &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(
            sandboxId,
            path,
            directory,
            idempotencyKey,
            body,
            additionalHeaders,
            additionalQueryParams,
        )

    override fun toString() =
        "FileCreateParams{sandboxId=$sandboxId, path=$path, directory=$directory, idempotencyKey=$idempotencyKey, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
