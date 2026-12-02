// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.sandboxes.files

import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.Params
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.core.http.QueryParams
import com.telnyx.sdk.core.toImmutable
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Deletes the file, symlink or empty directory at `path`, `204`. A symlink is removed itself, never
 * what it points to. A non-empty directory needs `recursive=true` (else `directory_not_empty`, and
 * nothing is removed), which deletes it with everything under it without following symlinks.
 * Trailing slashes are ignored. A missing path is `404`, a parent that's a file
 * `path_type_mismatch`, and `/`, anything under the reserved `/.telnyx` directory, or a `path`
 * ending in `.` or `..` is `invalid_path`.
 *
 * **A recursive delete that runs out of time** answers `503`, with part of the tree possibly
 * removed; it goes on in the sandbox. A retry continues it, or, if it has finished meanwhile,
 * answers `404`, even with the same `Idempotency-Key`: a `404` there means the delete is done.
 *
 * With an `Idempotency-Key`, a retry after the call completed gets the stored `204`, and nothing is
 * deleted again. A retry that overlaps the first call may answer `404` for a path the first one
 * deleted.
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
class FileDeleteAllParams
private constructor(
    private val sandboxId: String?,
    private val path: String,
    private val recursive: Boolean?,
    private val idempotencyKey: String?,
    private val additionalHeaders: com.telnyx.sdk.core.http.Headers,
    private val additionalQueryParams: QueryParams,
    private val additionalBodyProperties: Map<String, JsonValue>,
) : Params {

    fun sandboxId(): Optional<String> = Optional.ofNullable(sandboxId)

    /** Absolute path inside the sandbox, e.g. `/app/out.txt`, at most 4096 bytes in UTF-8. */
    fun path(): String = path

    /** Also delete a non-empty directory's contents. */
    fun recursive(): Optional<Boolean> = Optional.ofNullable(recursive)

    fun idempotencyKey(): Optional<String> = Optional.ofNullable(idempotencyKey)

    /** Additional body properties to send with the request. */
    fun _additionalBodyProperties(): Map<String, JsonValue> = additionalBodyProperties

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): com.telnyx.sdk.core.http.Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [FileDeleteAllParams].
         *
         * The following fields are required:
         * ```java
         * .path()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [FileDeleteAllParams]. */
    class Builder internal constructor() {

        private var sandboxId: String? = null
        private var path: String? = null
        private var recursive: Boolean? = null
        private var idempotencyKey: String? = null
        private var additionalHeaders: com.telnyx.sdk.core.http.Headers.Builder =
            com.telnyx.sdk.core.http.Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()
        private var additionalBodyProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(fileDeleteAllParams: FileDeleteAllParams) = apply {
            sandboxId = fileDeleteAllParams.sandboxId
            path = fileDeleteAllParams.path
            recursive = fileDeleteAllParams.recursive
            idempotencyKey = fileDeleteAllParams.idempotencyKey
            additionalHeaders = fileDeleteAllParams.additionalHeaders.toBuilder()
            additionalQueryParams = fileDeleteAllParams.additionalQueryParams.toBuilder()
            additionalBodyProperties = fileDeleteAllParams.additionalBodyProperties.toMutableMap()
        }

        fun sandboxId(sandboxId: String?) = apply { this.sandboxId = sandboxId }

        /** Alias for calling [Builder.sandboxId] with `sandboxId.orElse(null)`. */
        fun sandboxId(sandboxId: Optional<String>) = sandboxId(sandboxId.getOrNull())

        /** Absolute path inside the sandbox, e.g. `/app/out.txt`, at most 4096 bytes in UTF-8. */
        fun path(path: String) = apply { this.path = path }

        /** Also delete a non-empty directory's contents. */
        fun recursive(recursive: Boolean?) = apply { this.recursive = recursive }

        /**
         * Alias for [Builder.recursive].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun recursive(recursive: Boolean) = recursive(recursive as Boolean?)

        /** Alias for calling [Builder.recursive] with `recursive.orElse(null)`. */
        fun recursive(recursive: Optional<Boolean>) = recursive(recursive.getOrNull())

        fun idempotencyKey(idempotencyKey: String?) = apply { this.idempotencyKey = idempotencyKey }

        /** Alias for calling [Builder.idempotencyKey] with `idempotencyKey.orElse(null)`. */
        fun idempotencyKey(idempotencyKey: Optional<String>) =
            idempotencyKey(idempotencyKey.getOrNull())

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

        fun additionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) = apply {
            this.additionalBodyProperties.clear()
            putAllAdditionalBodyProperties(additionalBodyProperties)
        }

        fun putAdditionalBodyProperty(key: String, value: JsonValue) = apply {
            additionalBodyProperties.put(key, value)
        }

        fun putAllAdditionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) =
            apply {
                this.additionalBodyProperties.putAll(additionalBodyProperties)
            }

        fun removeAdditionalBodyProperty(key: String) = apply {
            additionalBodyProperties.remove(key)
        }

        fun removeAllAdditionalBodyProperties(keys: Set<String>) = apply {
            keys.forEach(::removeAdditionalBodyProperty)
        }

        /**
         * Returns an immutable instance of [FileDeleteAllParams].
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
        fun build(): FileDeleteAllParams =
            FileDeleteAllParams(
                sandboxId,
                checkRequired("path", path),
                recursive,
                idempotencyKey,
                additionalHeaders.build(),
                additionalQueryParams.build(),
                additionalBodyProperties.toImmutable(),
            )
    }

    fun _body(): Optional<Map<String, JsonValue>> =
        Optional.ofNullable(additionalBodyProperties.ifEmpty { null })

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
                recursive?.let { put("recursive", it.toString()) }
                putAll(additionalQueryParams)
            }
            .build()

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is FileDeleteAllParams &&
            sandboxId == other.sandboxId &&
            path == other.path &&
            recursive == other.recursive &&
            idempotencyKey == other.idempotencyKey &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams &&
            additionalBodyProperties == other.additionalBodyProperties
    }

    override fun hashCode(): Int =
        Objects.hash(
            sandboxId,
            path,
            recursive,
            idempotencyKey,
            additionalHeaders,
            additionalQueryParams,
            additionalBodyProperties,
        )

    override fun toString() =
        "FileDeleteAllParams{sandboxId=$sandboxId, path=$path, recursive=$recursive, idempotencyKey=$idempotencyKey, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams, additionalBodyProperties=$additionalBodyProperties}"
}
