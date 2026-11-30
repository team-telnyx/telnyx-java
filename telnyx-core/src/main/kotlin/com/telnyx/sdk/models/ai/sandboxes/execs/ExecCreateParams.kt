// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.sandboxes.execs

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.telnyx.sdk.core.ExcludeMissing
import com.telnyx.sdk.core.JsonField
import com.telnyx.sdk.core.JsonMissing
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.Params
import com.telnyx.sdk.core.checkKnown
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.core.http.QueryParams
import com.telnyx.sdk.core.toImmutable
import com.telnyx.sdk.errors.TelnyxInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Starts a command inside a running sandbox and returns the exec at once: `running`, or `exited`
 * with its `exit_code` if it already finished. It doesn't wait for the command or stream its
 * output: attach to the exec's WebSocket for its output and stdin, or wait for the exit code with
 * `GET /ai/sandboxes/{sandbox_id}/execs/{exec_id}?wait=…`.
 *
 * If the sandbox can't confirm the start within a few seconds (it may still be starting up), the
 * exec comes back `starting`, and the start completes in the background: follow it with `GET
 * /ai/sandboxes/{sandbox_id}/execs/{exec_id}`. A start that can't be confirmed within 5 minutes
 * ends `failed` with reason `agent_unavailable`.
 *
 * The process keeps running when you disconnect. It uses the sandbox's working directory and
 * environment unless you override them.
 *
 * Send an `Idempotency-Key`: a retry with the same key returns the same exec instead of starting
 * the command twice, and completes a start that was still `starting`.
 */
class ExecCreateParams
private constructor(
    private val sandboxId: String?,
    private val idempotencyKey: String?,
    private val body: Body,
    private val additionalHeaders: com.telnyx.sdk.core.http.Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun sandboxId(): Optional<String> = Optional.ofNullable(sandboxId)

    fun idempotencyKey(): Optional<String> = Optional.ofNullable(idempotencyKey)

    /**
     * Argv to run, e.g. `["python", "train.py"]`: at most 4096 arguments, each at most 131071 bytes
     * in UTF-8, at most 1 MiB in total, with no NUL byte (else `invalid_command`).
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun command(): List<String> = body.command()

    /**
     * Extra environment variables on top of the sandbox's environment. Same rules as on create:
     * POSIX names, no `TELNYX_SANDBOX_` prefix, size limits (else `invalid_env`).
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun env(): Optional<Env> = body.env()

    /**
     * Stop the process after this many seconds (status `terminated`, reason `timeout`). Default: no
     * limit. At most 2147483647 (about 68 years); it never outlives the sandbox.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun timeout(): Optional<Long> = body.timeout()

    /**
     * Absolute working directory (else `invalid_workdir`). Defaults to the sandbox's working
     * directory.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun workdir(): Optional<String> = body.workdir()

    /**
     * Returns the raw JSON value of [command].
     *
     * Unlike [command], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _command(): JsonField<List<String>> = body._command()

    /**
     * Returns the raw JSON value of [env].
     *
     * Unlike [env], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _env(): JsonField<Env> = body._env()

    /**
     * Returns the raw JSON value of [timeout].
     *
     * Unlike [timeout], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _timeout(): JsonField<Long> = body._timeout()

    /**
     * Returns the raw JSON value of [workdir].
     *
     * Unlike [workdir], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _workdir(): JsonField<String> = body._workdir()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): com.telnyx.sdk.core.http.Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [ExecCreateParams].
         *
         * The following fields are required:
         * ```java
         * .command()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ExecCreateParams]. */
    class Builder internal constructor() {

        private var sandboxId: String? = null
        private var idempotencyKey: String? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: com.telnyx.sdk.core.http.Headers.Builder =
            com.telnyx.sdk.core.http.Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(execCreateParams: ExecCreateParams) = apply {
            sandboxId = execCreateParams.sandboxId
            idempotencyKey = execCreateParams.idempotencyKey
            body = execCreateParams.body.toBuilder()
            additionalHeaders = execCreateParams.additionalHeaders.toBuilder()
            additionalQueryParams = execCreateParams.additionalQueryParams.toBuilder()
        }

        fun sandboxId(sandboxId: String?) = apply { this.sandboxId = sandboxId }

        /** Alias for calling [Builder.sandboxId] with `sandboxId.orElse(null)`. */
        fun sandboxId(sandboxId: Optional<String>) = sandboxId(sandboxId.getOrNull())

        fun idempotencyKey(idempotencyKey: String?) = apply { this.idempotencyKey = idempotencyKey }

        /** Alias for calling [Builder.idempotencyKey] with `idempotencyKey.orElse(null)`. */
        fun idempotencyKey(idempotencyKey: Optional<String>) =
            idempotencyKey(idempotencyKey.getOrNull())

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [command]
         * - [env]
         * - [timeout]
         * - [workdir]
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /**
         * Argv to run, e.g. `["python", "train.py"]`: at most 4096 arguments, each at most 131071
         * bytes in UTF-8, at most 1 MiB in total, with no NUL byte (else `invalid_command`).
         */
        fun command(command: List<String>) = apply { body.command(command) }

        /**
         * Sets [Builder.command] to an arbitrary JSON value.
         *
         * You should usually call [Builder.command] with a well-typed `List<String>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun command(command: JsonField<List<String>>) = apply { body.command(command) }

        /**
         * Adds a single [String] to [Builder.command].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addCommand(command: String) = apply { body.addCommand(command) }

        /**
         * Extra environment variables on top of the sandbox's environment. Same rules as on create:
         * POSIX names, no `TELNYX_SANDBOX_` prefix, size limits (else `invalid_env`).
         */
        fun env(env: Env) = apply { body.env(env) }

        /**
         * Sets [Builder.env] to an arbitrary JSON value.
         *
         * You should usually call [Builder.env] with a well-typed [Env] value instead. This method
         * is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun env(env: JsonField<Env>) = apply { body.env(env) }

        /**
         * Stop the process after this many seconds (status `terminated`, reason `timeout`).
         * Default: no limit. At most 2147483647 (about 68 years); it never outlives the sandbox.
         */
        fun timeout(timeout: Long?) = apply { body.timeout(timeout) }

        /**
         * Alias for [Builder.timeout].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun timeout(timeout: Long) = timeout(timeout as Long?)

        /** Alias for calling [Builder.timeout] with `timeout.orElse(null)`. */
        fun timeout(timeout: Optional<Long>) = timeout(timeout.getOrNull())

        /**
         * Sets [Builder.timeout] to an arbitrary JSON value.
         *
         * You should usually call [Builder.timeout] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun timeout(timeout: JsonField<Long>) = apply { body.timeout(timeout) }

        /**
         * Absolute working directory (else `invalid_workdir`). Defaults to the sandbox's working
         * directory.
         */
        fun workdir(workdir: String?) = apply { body.workdir(workdir) }

        /** Alias for calling [Builder.workdir] with `workdir.orElse(null)`. */
        fun workdir(workdir: Optional<String>) = workdir(workdir.getOrNull())

        /**
         * Sets [Builder.workdir] to an arbitrary JSON value.
         *
         * You should usually call [Builder.workdir] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun workdir(workdir: JsonField<String>) = apply { body.workdir(workdir) }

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
         * Returns an immutable instance of [ExecCreateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .command()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): ExecCreateParams =
            ExecCreateParams(
                sandboxId,
                idempotencyKey,
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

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

    override fun _queryParams(): QueryParams = additionalQueryParams

    /** A command to run in a running sandbox. */
    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val command: JsonField<List<String>>,
        private val env: JsonField<Env>,
        private val timeout: JsonField<Long>,
        private val workdir: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("command")
            @ExcludeMissing
            command: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("env") @ExcludeMissing env: JsonField<Env> = JsonMissing.of(),
            @JsonProperty("timeout") @ExcludeMissing timeout: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("workdir") @ExcludeMissing workdir: JsonField<String> = JsonMissing.of(),
        ) : this(command, env, timeout, workdir, mutableMapOf())

        /**
         * Argv to run, e.g. `["python", "train.py"]`: at most 4096 arguments, each at most 131071
         * bytes in UTF-8, at most 1 MiB in total, with no NUL byte (else `invalid_command`).
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun command(): List<String> = command.getRequired("command")

        /**
         * Extra environment variables on top of the sandbox's environment. Same rules as on create:
         * POSIX names, no `TELNYX_SANDBOX_` prefix, size limits (else `invalid_env`).
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun env(): Optional<Env> = env.getOptional("env")

        /**
         * Stop the process after this many seconds (status `terminated`, reason `timeout`).
         * Default: no limit. At most 2147483647 (about 68 years); it never outlives the sandbox.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun timeout(): Optional<Long> = timeout.getOptional("timeout")

        /**
         * Absolute working directory (else `invalid_workdir`). Defaults to the sandbox's working
         * directory.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun workdir(): Optional<String> = workdir.getOptional("workdir")

        /**
         * Returns the raw JSON value of [command].
         *
         * Unlike [command], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("command") @ExcludeMissing fun _command(): JsonField<List<String>> = command

        /**
         * Returns the raw JSON value of [env].
         *
         * Unlike [env], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("env") @ExcludeMissing fun _env(): JsonField<Env> = env

        /**
         * Returns the raw JSON value of [timeout].
         *
         * Unlike [timeout], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("timeout") @ExcludeMissing fun _timeout(): JsonField<Long> = timeout

        /**
         * Returns the raw JSON value of [workdir].
         *
         * Unlike [workdir], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("workdir") @ExcludeMissing fun _workdir(): JsonField<String> = workdir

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
             * Returns a mutable builder for constructing an instance of [Body].
             *
             * The following fields are required:
             * ```java
             * .command()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var command: JsonField<MutableList<String>>? = null
            private var env: JsonField<Env> = JsonMissing.of()
            private var timeout: JsonField<Long> = JsonMissing.of()
            private var workdir: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                command = body.command.map { it.toMutableList() }
                env = body.env
                timeout = body.timeout
                workdir = body.workdir
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /**
             * Argv to run, e.g. `["python", "train.py"]`: at most 4096 arguments, each at most
             * 131071 bytes in UTF-8, at most 1 MiB in total, with no NUL byte (else
             * `invalid_command`).
             */
            fun command(command: List<String>) = command(JsonField.of(command))

            /**
             * Sets [Builder.command] to an arbitrary JSON value.
             *
             * You should usually call [Builder.command] with a well-typed `List<String>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun command(command: JsonField<List<String>>) = apply {
                this.command = command.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [Builder.command].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addCommand(command: String) = apply {
                this.command =
                    (this.command ?: JsonField.of(mutableListOf())).also {
                        checkKnown("command", it).add(command)
                    }
            }

            /**
             * Extra environment variables on top of the sandbox's environment. Same rules as on
             * create: POSIX names, no `TELNYX_SANDBOX_` prefix, size limits (else `invalid_env`).
             */
            fun env(env: Env) = env(JsonField.of(env))

            /**
             * Sets [Builder.env] to an arbitrary JSON value.
             *
             * You should usually call [Builder.env] with a well-typed [Env] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun env(env: JsonField<Env>) = apply { this.env = env }

            /**
             * Stop the process after this many seconds (status `terminated`, reason `timeout`).
             * Default: no limit. At most 2147483647 (about 68 years); it never outlives the
             * sandbox.
             */
            fun timeout(timeout: Long?) = timeout(JsonField.ofNullable(timeout))

            /**
             * Alias for [Builder.timeout].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun timeout(timeout: Long) = timeout(timeout as Long?)

            /** Alias for calling [Builder.timeout] with `timeout.orElse(null)`. */
            fun timeout(timeout: Optional<Long>) = timeout(timeout.getOrNull())

            /**
             * Sets [Builder.timeout] to an arbitrary JSON value.
             *
             * You should usually call [Builder.timeout] with a well-typed [Long] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun timeout(timeout: JsonField<Long>) = apply { this.timeout = timeout }

            /**
             * Absolute working directory (else `invalid_workdir`). Defaults to the sandbox's
             * working directory.
             */
            fun workdir(workdir: String?) = workdir(JsonField.ofNullable(workdir))

            /** Alias for calling [Builder.workdir] with `workdir.orElse(null)`. */
            fun workdir(workdir: Optional<String>) = workdir(workdir.getOrNull())

            /**
             * Sets [Builder.workdir] to an arbitrary JSON value.
             *
             * You should usually call [Builder.workdir] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun workdir(workdir: JsonField<String>) = apply { this.workdir = workdir }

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
             *
             * The following fields are required:
             * ```java
             * .command()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Body =
                Body(
                    checkRequired("command", command).map { it.toImmutable() },
                    env,
                    timeout,
                    workdir,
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

            command()
            env().ifPresent { it.validate() }
            timeout()
            workdir()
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
            (command.asKnown().getOrNull()?.size ?: 0) +
                (env.asKnown().getOrNull()?.validity() ?: 0) +
                (if (timeout.asKnown().isPresent) 1 else 0) +
                (if (workdir.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                command == other.command &&
                env == other.env &&
                timeout == other.timeout &&
                workdir == other.workdir &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(command, env, timeout, workdir, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{command=$command, env=$env, timeout=$timeout, workdir=$workdir, additionalProperties=$additionalProperties}"
    }

    /**
     * Extra environment variables on top of the sandbox's environment. Same rules as on create:
     * POSIX names, no `TELNYX_SANDBOX_` prefix, size limits (else `invalid_env`).
     */
    class Env
    @JsonCreator
    private constructor(
        @com.fasterxml.jackson.annotation.JsonValue
        private val additionalProperties: Map<String, JsonValue>
    ) {

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /** Returns a mutable builder for constructing an instance of [Env]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Env]. */
        class Builder internal constructor() {

            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(env: Env) = apply {
                additionalProperties = env.additionalProperties.toMutableMap()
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
             * Returns an immutable instance of [Env].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Env = Env(additionalProperties.toImmutable())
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
        fun validate(): Env = apply {
            if (validated) {
                return@apply
            }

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
            additionalProperties.count { (_, value) -> !value.isNull() && !value.isMissing() }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Env && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "Env{additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ExecCreateParams &&
            sandboxId == other.sandboxId &&
            idempotencyKey == other.idempotencyKey &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(sandboxId, idempotencyKey, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "ExecCreateParams{sandboxId=$sandboxId, idempotencyKey=$idempotencyKey, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
