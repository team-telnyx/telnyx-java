// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.sandboxes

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
 * Creates a sandbox and returns it at once in state `queued`. It then starts in the background
 * (`queued` → `preparing`, when its GPUs need preparing → `scheduled` → `starting` → `running`);
 * follow it with `GET /ai/sandboxes/{sandbox_id}`, or wait for it to end with `GET
 * /ai/sandboxes/{sandbox_id}/wait`.
 *
 * Set `gpu` to a type and a count from its `allowed_counts`, as listed by `GET
 * /ai/sandbox-gpu-types`: from one GPU up to the type's largest count, which is a whole GPU node.
 * The sandbox's CPU, memory and disk are the type's per-GPU sizes × the count.
 *
 * Defaults: `timeout` 300 s (send `null` for no limit), `queue_timeout` 600 s, network mode
 * `public`.
 *
 * When there's no capacity, the sandbox waits in the queue for up to `queue_timeout`; queued and
 * preparing time isn't billed. A create that would take your organization over its GPU limit for
 * the type fails at once with `quota_exceeded`; contact support to raise the limit.
 *
 * Each identifier in `secrets` names one of your organization's integration secrets and becomes an
 * environment variable named by the identifier in upper case (`hf_token` → `HF_TOKEN`), holding the
 * secret's value when the sandbox starts. Only `bearer` secrets whose identifiers are lowercase
 * letters, digits and `_` (not starting with a digit) can be named; anything else fails at once
 * with `invalid_env` or `unknown_secret`. A secret deleted before the sandbox starts ends it with
 * `secret_not_found`.
 *
 * Send an `Idempotency-Key`: if the response is lost, a retry with the same key returns the same
 * sandbox instead of starting (and billing) a second one.
 */
class SandboxCreateParams
private constructor(
    private val idempotencyKey: String?,
    private val body: Body,
    private val additionalHeaders: com.telnyx.sdk.core.http.Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun idempotencyKey(): Optional<String> = Optional.ofNullable(idempotencyKey)

    /**
     * The GPU type and a count from its `allowed_counts`, as listed by `GET /ai/sandbox-gpu-types`.
     * The sandbox gets that many GPUs of the type, with the type's per-GPU CPU, memory and disk ×
     * the count.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun gpu(): GpuSpec = body.gpu()

    /**
     * The container image to run. The image must be publicly pullable and have a `linux/amd64`
     * variant.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun image(): ImageSpec = body.image()

    /**
     * No network at all, not even DNS (network mode `blocked`). Can't be combined with
     * `cidr_allowlist`.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun blockNetwork(): Optional<Boolean> = body.blockNetwork()

    /**
     * Allow outbound traffic only to these CIDRs (network mode `allowlist`). Internal address
     * ranges are always excluded; a CIDR entirely inside them fails with `cidr_not_allowed`. DNS
     * isn't included: allow your resolver's addresses, or connect by IP. Can't be combined with
     * `block_network`.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun cidrAllowlist(): Optional<List<String>> = body.cidrAllowlist()

    /**
     * Full argv to run, replacing the image's ENTRYPOINT and CMD. Omit it to run the image's own
     * ENTRYPOINT + CMD; if the image has neither, the sandbox ends with `termination_reason:
     * no_command`.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun command(): Optional<List<String>> = body.command()

    /**
     * Environment variables, on top of the image's. Names must be POSIX names and can't start with
     * `TELNYX_SANDBOX_`; at most 256 variables, 32 KiB each and 256 KiB in total (else
     * `invalid_env`). A secret wins over a plain variable of the same name.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun env(): Optional<Env> = body.env()

    /**
     * End the sandbox (reason `idle_timeout`) after this many seconds of no activity. Activity is
     * an exec running, starting or finishing, and stdin written to an exec or to the main process.
     * Reading output doesn't count, nor do file calls (reading, writing, listing or deleting
     * files), nor does the main process's own work: a sandbox whose main process is a server, with
     * nothing else going on, ends after `idle_timeout`. Must not exceed `timeout` when that is a
     * number. Default: none.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun idleTimeout(): Optional<Long> = body.idleTimeout()

    /**
     * Your own Cloud Storage bucket for this sandbox's logs. It must exist, belong to your
     * organization, be in the Cloud Storage region this service keeps sandbox logs in, and be
     * writable; otherwise the create fails with `log_bucket_not_allowed`. Omit it to use a bucket
     * created for you in your account, with a 30-day lifecycle rule; the sandbox waits for that
     * bucket before it waits for capacity.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun logBucket(): Optional<String> = body.logBucket()

    /**
     * Optional name, unique among your non-terminated sandboxes (else `name_conflict`); reusable
     * once the sandbox holding it is terminated. Look it up with `GET /ai/sandboxes?name=…`.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun name(): Optional<String> = body.name()

    /**
     * How long to wait before placement, in seconds: resolving the image, waiting for capacity and
     * preparing GPUs all count. Then the sandbox ends with `queue_timeout`, so with `0` it always
     * does. Queued and preparing time isn't billed.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun queueTimeout(): Optional<Long> = body.queueTimeout()

    /**
     * How to tell the sandbox is ready; drives the `ready` field. Set exactly one of `tcp_port` or
     * `exec`; the other may be omitted or `null`.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun readinessProbe(): Optional<ReadinessProbe> = body.readinessProbe()

    /**
     * Identifiers of integration secrets, each given to the sandbox as an environment variable
     * named by the identifier in upper case (`hf_token` → `HF_TOKEN`), holding the secret's value
     * when the sandbox starts. Identifiers must be lowercase letters, digits and `_`, not starting
     * with a digit, at most 253 characters; at most 32 secrets, none twice (else `invalid_env`).
     * Only `bearer` secrets of your organization can be named (else `unknown_secret`). A secret
     * wins over an `env` variable of the same name. Values are never stored or returned. If a
     * secret is deleted before the sandbox starts, the sandbox ends with `secret_not_found`.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun secrets(): Optional<List<String>> = body.secrets()

    /**
     * Your own key/value labels, e.g. `{"project": "llm-ft"}`. At most 20 tags; keys 1–63
     * characters, values up to 255. Filter on them with `GET /ai/sandboxes?tag[<key>]=<value>`.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun tags(): Optional<Tags> = body.tags()

    /**
     * Maximum lifetime in seconds. Omitted: 300 s. `null`: no limit; the sandbox runs until it's
     * terminated. There's no maximum. Send an explicit `null` for no limit: a client that drops
     * null fields gets the 300 s default.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun timeout(): Optional<Long> = body.timeout()

    /**
     * Absolute working directory (else `invalid_workdir`). Defaults to the image's WorkingDir, then
     * `/`. Execs default to it too.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun workdir(): Optional<String> = body.workdir()

    /**
     * Returns the raw JSON value of [gpu].
     *
     * Unlike [gpu], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _gpu(): JsonField<GpuSpec> = body._gpu()

    /**
     * Returns the raw JSON value of [image].
     *
     * Unlike [image], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _image(): JsonField<ImageSpec> = body._image()

    /**
     * Returns the raw JSON value of [blockNetwork].
     *
     * Unlike [blockNetwork], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _blockNetwork(): JsonField<Boolean> = body._blockNetwork()

    /**
     * Returns the raw JSON value of [cidrAllowlist].
     *
     * Unlike [cidrAllowlist], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _cidrAllowlist(): JsonField<List<String>> = body._cidrAllowlist()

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
     * Returns the raw JSON value of [idleTimeout].
     *
     * Unlike [idleTimeout], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _idleTimeout(): JsonField<Long> = body._idleTimeout()

    /**
     * Returns the raw JSON value of [logBucket].
     *
     * Unlike [logBucket], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _logBucket(): JsonField<String> = body._logBucket()

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _name(): JsonField<String> = body._name()

    /**
     * Returns the raw JSON value of [queueTimeout].
     *
     * Unlike [queueTimeout], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _queueTimeout(): JsonField<Long> = body._queueTimeout()

    /**
     * Returns the raw JSON value of [readinessProbe].
     *
     * Unlike [readinessProbe], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _readinessProbe(): JsonField<ReadinessProbe> = body._readinessProbe()

    /**
     * Returns the raw JSON value of [secrets].
     *
     * Unlike [secrets], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _secrets(): JsonField<List<String>> = body._secrets()

    /**
     * Returns the raw JSON value of [tags].
     *
     * Unlike [tags], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _tags(): JsonField<Tags> = body._tags()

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
         * Returns a mutable builder for constructing an instance of [SandboxCreateParams].
         *
         * The following fields are required:
         * ```java
         * .gpu()
         * .image()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [SandboxCreateParams]. */
    class Builder internal constructor() {

        private var idempotencyKey: String? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: com.telnyx.sdk.core.http.Headers.Builder =
            com.telnyx.sdk.core.http.Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(sandboxCreateParams: SandboxCreateParams) = apply {
            idempotencyKey = sandboxCreateParams.idempotencyKey
            body = sandboxCreateParams.body.toBuilder()
            additionalHeaders = sandboxCreateParams.additionalHeaders.toBuilder()
            additionalQueryParams = sandboxCreateParams.additionalQueryParams.toBuilder()
        }

        fun idempotencyKey(idempotencyKey: String?) = apply { this.idempotencyKey = idempotencyKey }

        /** Alias for calling [Builder.idempotencyKey] with `idempotencyKey.orElse(null)`. */
        fun idempotencyKey(idempotencyKey: Optional<String>) =
            idempotencyKey(idempotencyKey.getOrNull())

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [gpu]
         * - [image]
         * - [blockNetwork]
         * - [cidrAllowlist]
         * - [command]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /**
         * The GPU type and a count from its `allowed_counts`, as listed by `GET
         * /ai/sandbox-gpu-types`. The sandbox gets that many GPUs of the type, with the type's
         * per-GPU CPU, memory and disk × the count.
         */
        fun gpu(gpu: GpuSpec) = apply { body.gpu(gpu) }

        /**
         * Sets [Builder.gpu] to an arbitrary JSON value.
         *
         * You should usually call [Builder.gpu] with a well-typed [GpuSpec] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun gpu(gpu: JsonField<GpuSpec>) = apply { body.gpu(gpu) }

        /**
         * The container image to run. The image must be publicly pullable and have a `linux/amd64`
         * variant.
         */
        fun image(image: ImageSpec) = apply { body.image(image) }

        /**
         * Sets [Builder.image] to an arbitrary JSON value.
         *
         * You should usually call [Builder.image] with a well-typed [ImageSpec] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun image(image: JsonField<ImageSpec>) = apply { body.image(image) }

        /**
         * No network at all, not even DNS (network mode `blocked`). Can't be combined with
         * `cidr_allowlist`.
         */
        fun blockNetwork(blockNetwork: Boolean) = apply { body.blockNetwork(blockNetwork) }

        /**
         * Sets [Builder.blockNetwork] to an arbitrary JSON value.
         *
         * You should usually call [Builder.blockNetwork] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun blockNetwork(blockNetwork: JsonField<Boolean>) = apply {
            body.blockNetwork(blockNetwork)
        }

        /**
         * Allow outbound traffic only to these CIDRs (network mode `allowlist`). Internal address
         * ranges are always excluded; a CIDR entirely inside them fails with `cidr_not_allowed`.
         * DNS isn't included: allow your resolver's addresses, or connect by IP. Can't be combined
         * with `block_network`.
         */
        fun cidrAllowlist(cidrAllowlist: List<String>?) = apply {
            body.cidrAllowlist(cidrAllowlist)
        }

        /** Alias for calling [Builder.cidrAllowlist] with `cidrAllowlist.orElse(null)`. */
        fun cidrAllowlist(cidrAllowlist: Optional<List<String>>) =
            cidrAllowlist(cidrAllowlist.getOrNull())

        /**
         * Sets [Builder.cidrAllowlist] to an arbitrary JSON value.
         *
         * You should usually call [Builder.cidrAllowlist] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun cidrAllowlist(cidrAllowlist: JsonField<List<String>>) = apply {
            body.cidrAllowlist(cidrAllowlist)
        }

        /**
         * Adds a single [String] to [Builder.cidrAllowlist].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addCidrAllowlist(cidrAllowlist: String) = apply { body.addCidrAllowlist(cidrAllowlist) }

        /**
         * Full argv to run, replacing the image's ENTRYPOINT and CMD. Omit it to run the image's
         * own ENTRYPOINT + CMD; if the image has neither, the sandbox ends with
         * `termination_reason: no_command`.
         */
        fun command(command: List<String>?) = apply { body.command(command) }

        /** Alias for calling [Builder.command] with `command.orElse(null)`. */
        fun command(command: Optional<List<String>>) = command(command.getOrNull())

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
         * Environment variables, on top of the image's. Names must be POSIX names and can't start
         * with `TELNYX_SANDBOX_`; at most 256 variables, 32 KiB each and 256 KiB in total (else
         * `invalid_env`). A secret wins over a plain variable of the same name.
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
         * End the sandbox (reason `idle_timeout`) after this many seconds of no activity. Activity
         * is an exec running, starting or finishing, and stdin written to an exec or to the main
         * process. Reading output doesn't count, nor do file calls (reading, writing, listing or
         * deleting files), nor does the main process's own work: a sandbox whose main process is a
         * server, with nothing else going on, ends after `idle_timeout`. Must not exceed `timeout`
         * when that is a number. Default: none.
         */
        fun idleTimeout(idleTimeout: Long?) = apply { body.idleTimeout(idleTimeout) }

        /**
         * Alias for [Builder.idleTimeout].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun idleTimeout(idleTimeout: Long) = idleTimeout(idleTimeout as Long?)

        /** Alias for calling [Builder.idleTimeout] with `idleTimeout.orElse(null)`. */
        fun idleTimeout(idleTimeout: Optional<Long>) = idleTimeout(idleTimeout.getOrNull())

        /**
         * Sets [Builder.idleTimeout] to an arbitrary JSON value.
         *
         * You should usually call [Builder.idleTimeout] with a well-typed [Long] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun idleTimeout(idleTimeout: JsonField<Long>) = apply { body.idleTimeout(idleTimeout) }

        /**
         * Your own Cloud Storage bucket for this sandbox's logs. It must exist, belong to your
         * organization, be in the Cloud Storage region this service keeps sandbox logs in, and be
         * writable; otherwise the create fails with `log_bucket_not_allowed`. Omit it to use a
         * bucket created for you in your account, with a 30-day lifecycle rule; the sandbox waits
         * for that bucket before it waits for capacity.
         */
        fun logBucket(logBucket: String?) = apply { body.logBucket(logBucket) }

        /** Alias for calling [Builder.logBucket] with `logBucket.orElse(null)`. */
        fun logBucket(logBucket: Optional<String>) = logBucket(logBucket.getOrNull())

        /**
         * Sets [Builder.logBucket] to an arbitrary JSON value.
         *
         * You should usually call [Builder.logBucket] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun logBucket(logBucket: JsonField<String>) = apply { body.logBucket(logBucket) }

        /**
         * Optional name, unique among your non-terminated sandboxes (else `name_conflict`);
         * reusable once the sandbox holding it is terminated. Look it up with `GET
         * /ai/sandboxes?name=…`.
         */
        fun name(name: String?) = apply { body.name(name) }

        /** Alias for calling [Builder.name] with `name.orElse(null)`. */
        fun name(name: Optional<String>) = name(name.getOrNull())

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<String>) = apply { body.name(name) }

        /**
         * How long to wait before placement, in seconds: resolving the image, waiting for capacity
         * and preparing GPUs all count. Then the sandbox ends with `queue_timeout`, so with `0` it
         * always does. Queued and preparing time isn't billed.
         */
        fun queueTimeout(queueTimeout: Long) = apply { body.queueTimeout(queueTimeout) }

        /**
         * Sets [Builder.queueTimeout] to an arbitrary JSON value.
         *
         * You should usually call [Builder.queueTimeout] with a well-typed [Long] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun queueTimeout(queueTimeout: JsonField<Long>) = apply { body.queueTimeout(queueTimeout) }

        /**
         * How to tell the sandbox is ready; drives the `ready` field. Set exactly one of `tcp_port`
         * or `exec`; the other may be omitted or `null`.
         */
        fun readinessProbe(readinessProbe: ReadinessProbe?) = apply {
            body.readinessProbe(readinessProbe)
        }

        /** Alias for calling [Builder.readinessProbe] with `readinessProbe.orElse(null)`. */
        fun readinessProbe(readinessProbe: Optional<ReadinessProbe>) =
            readinessProbe(readinessProbe.getOrNull())

        /**
         * Sets [Builder.readinessProbe] to an arbitrary JSON value.
         *
         * You should usually call [Builder.readinessProbe] with a well-typed [ReadinessProbe] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun readinessProbe(readinessProbe: JsonField<ReadinessProbe>) = apply {
            body.readinessProbe(readinessProbe)
        }

        /** Alias for calling [readinessProbe] with `ReadinessProbe.ofTcpPort(tcpPort)`. */
        fun readinessProbe(tcpPort: ReadinessProbe.TcpPortProbe) = apply {
            body.readinessProbe(tcpPort)
        }

        /** Alias for calling [readinessProbe] with `ReadinessProbe.ofExec(exec)`. */
        fun readinessProbe(exec: ReadinessProbe.ExecProbe) = apply { body.readinessProbe(exec) }

        /**
         * Identifiers of integration secrets, each given to the sandbox as an environment variable
         * named by the identifier in upper case (`hf_token` → `HF_TOKEN`), holding the secret's
         * value when the sandbox starts. Identifiers must be lowercase letters, digits and `_`, not
         * starting with a digit, at most 253 characters; at most 32 secrets, none twice (else
         * `invalid_env`). Only `bearer` secrets of your organization can be named (else
         * `unknown_secret`). A secret wins over an `env` variable of the same name. Values are
         * never stored or returned. If a secret is deleted before the sandbox starts, the sandbox
         * ends with `secret_not_found`.
         */
        fun secrets(secrets: List<String>) = apply { body.secrets(secrets) }

        /**
         * Sets [Builder.secrets] to an arbitrary JSON value.
         *
         * You should usually call [Builder.secrets] with a well-typed `List<String>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun secrets(secrets: JsonField<List<String>>) = apply { body.secrets(secrets) }

        /**
         * Adds a single [String] to [secrets].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addSecret(secret: String) = apply { body.addSecret(secret) }

        /**
         * Your own key/value labels, e.g. `{"project": "llm-ft"}`. At most 20 tags; keys 1–63
         * characters, values up to 255. Filter on them with `GET /ai/sandboxes?tag[<key>]=<value>`.
         */
        fun tags(tags: Tags) = apply { body.tags(tags) }

        /**
         * Sets [Builder.tags] to an arbitrary JSON value.
         *
         * You should usually call [Builder.tags] with a well-typed [Tags] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun tags(tags: JsonField<Tags>) = apply { body.tags(tags) }

        /**
         * Maximum lifetime in seconds. Omitted: 300 s. `null`: no limit; the sandbox runs until
         * it's terminated. There's no maximum. Send an explicit `null` for no limit: a client that
         * drops null fields gets the 300 s default.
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
         * Absolute working directory (else `invalid_workdir`). Defaults to the image's WorkingDir,
         * then `/`. Execs default to it too.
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
         * Returns an immutable instance of [SandboxCreateParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .gpu()
         * .image()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): SandboxCreateParams =
            SandboxCreateParams(
                idempotencyKey,
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    override fun _headers(): com.telnyx.sdk.core.http.Headers =
        com.telnyx.sdk.core.http.Headers.builder()
            .apply {
                idempotencyKey?.let { put("Idempotency-Key", it) }
                putAll(additionalHeaders)
            }
            .build()

    override fun _queryParams(): QueryParams = additionalQueryParams

    /** A new sandbox. `image` and `gpu` are required. */
    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val gpu: JsonField<GpuSpec>,
        private val image: JsonField<ImageSpec>,
        private val blockNetwork: JsonField<Boolean>,
        private val cidrAllowlist: JsonField<List<String>>,
        private val command: JsonField<List<String>>,
        private val env: JsonField<Env>,
        private val idleTimeout: JsonField<Long>,
        private val logBucket: JsonField<String>,
        private val name: JsonField<String>,
        private val queueTimeout: JsonField<Long>,
        private val readinessProbe: JsonField<ReadinessProbe>,
        private val secrets: JsonField<List<String>>,
        private val tags: JsonField<Tags>,
        private val timeout: JsonField<Long>,
        private val workdir: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("gpu") @ExcludeMissing gpu: JsonField<GpuSpec> = JsonMissing.of(),
            @JsonProperty("image") @ExcludeMissing image: JsonField<ImageSpec> = JsonMissing.of(),
            @JsonProperty("block_network")
            @ExcludeMissing
            blockNetwork: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("cidr_allowlist")
            @ExcludeMissing
            cidrAllowlist: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("command")
            @ExcludeMissing
            command: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("env") @ExcludeMissing env: JsonField<Env> = JsonMissing.of(),
            @JsonProperty("idle_timeout")
            @ExcludeMissing
            idleTimeout: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("log_bucket")
            @ExcludeMissing
            logBucket: JsonField<String> = JsonMissing.of(),
            @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
            @JsonProperty("queue_timeout")
            @ExcludeMissing
            queueTimeout: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("readiness_probe")
            @ExcludeMissing
            readinessProbe: JsonField<ReadinessProbe> = JsonMissing.of(),
            @JsonProperty("secrets")
            @ExcludeMissing
            secrets: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("tags") @ExcludeMissing tags: JsonField<Tags> = JsonMissing.of(),
            @JsonProperty("timeout") @ExcludeMissing timeout: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("workdir") @ExcludeMissing workdir: JsonField<String> = JsonMissing.of(),
        ) : this(
            gpu,
            image,
            blockNetwork,
            cidrAllowlist,
            command,
            env,
            idleTimeout,
            logBucket,
            name,
            queueTimeout,
            readinessProbe,
            secrets,
            tags,
            timeout,
            workdir,
            mutableMapOf(),
        )

        /**
         * The GPU type and a count from its `allowed_counts`, as listed by `GET
         * /ai/sandbox-gpu-types`. The sandbox gets that many GPUs of the type, with the type's
         * per-GPU CPU, memory and disk × the count.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun gpu(): GpuSpec = gpu.getRequired("gpu")

        /**
         * The container image to run. The image must be publicly pullable and have a `linux/amd64`
         * variant.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun image(): ImageSpec = image.getRequired("image")

        /**
         * No network at all, not even DNS (network mode `blocked`). Can't be combined with
         * `cidr_allowlist`.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun blockNetwork(): Optional<Boolean> = blockNetwork.getOptional("block_network")

        /**
         * Allow outbound traffic only to these CIDRs (network mode `allowlist`). Internal address
         * ranges are always excluded; a CIDR entirely inside them fails with `cidr_not_allowed`.
         * DNS isn't included: allow your resolver's addresses, or connect by IP. Can't be combined
         * with `block_network`.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun cidrAllowlist(): Optional<List<String>> = cidrAllowlist.getOptional("cidr_allowlist")

        /**
         * Full argv to run, replacing the image's ENTRYPOINT and CMD. Omit it to run the image's
         * own ENTRYPOINT + CMD; if the image has neither, the sandbox ends with
         * `termination_reason: no_command`.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun command(): Optional<List<String>> = command.getOptional("command")

        /**
         * Environment variables, on top of the image's. Names must be POSIX names and can't start
         * with `TELNYX_SANDBOX_`; at most 256 variables, 32 KiB each and 256 KiB in total (else
         * `invalid_env`). A secret wins over a plain variable of the same name.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun env(): Optional<Env> = env.getOptional("env")

        /**
         * End the sandbox (reason `idle_timeout`) after this many seconds of no activity. Activity
         * is an exec running, starting or finishing, and stdin written to an exec or to the main
         * process. Reading output doesn't count, nor do file calls (reading, writing, listing or
         * deleting files), nor does the main process's own work: a sandbox whose main process is a
         * server, with nothing else going on, ends after `idle_timeout`. Must not exceed `timeout`
         * when that is a number. Default: none.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun idleTimeout(): Optional<Long> = idleTimeout.getOptional("idle_timeout")

        /**
         * Your own Cloud Storage bucket for this sandbox's logs. It must exist, belong to your
         * organization, be in the Cloud Storage region this service keeps sandbox logs in, and be
         * writable; otherwise the create fails with `log_bucket_not_allowed`. Omit it to use a
         * bucket created for you in your account, with a 30-day lifecycle rule; the sandbox waits
         * for that bucket before it waits for capacity.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun logBucket(): Optional<String> = logBucket.getOptional("log_bucket")

        /**
         * Optional name, unique among your non-terminated sandboxes (else `name_conflict`);
         * reusable once the sandbox holding it is terminated. Look it up with `GET
         * /ai/sandboxes?name=…`.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun name(): Optional<String> = name.getOptional("name")

        /**
         * How long to wait before placement, in seconds: resolving the image, waiting for capacity
         * and preparing GPUs all count. Then the sandbox ends with `queue_timeout`, so with `0` it
         * always does. Queued and preparing time isn't billed.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun queueTimeout(): Optional<Long> = queueTimeout.getOptional("queue_timeout")

        /**
         * How to tell the sandbox is ready; drives the `ready` field. Set exactly one of `tcp_port`
         * or `exec`; the other may be omitted or `null`.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun readinessProbe(): Optional<ReadinessProbe> =
            readinessProbe.getOptional("readiness_probe")

        /**
         * Identifiers of integration secrets, each given to the sandbox as an environment variable
         * named by the identifier in upper case (`hf_token` → `HF_TOKEN`), holding the secret's
         * value when the sandbox starts. Identifiers must be lowercase letters, digits and `_`, not
         * starting with a digit, at most 253 characters; at most 32 secrets, none twice (else
         * `invalid_env`). Only `bearer` secrets of your organization can be named (else
         * `unknown_secret`). A secret wins over an `env` variable of the same name. Values are
         * never stored or returned. If a secret is deleted before the sandbox starts, the sandbox
         * ends with `secret_not_found`.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun secrets(): Optional<List<String>> = secrets.getOptional("secrets")

        /**
         * Your own key/value labels, e.g. `{"project": "llm-ft"}`. At most 20 tags; keys 1–63
         * characters, values up to 255. Filter on them with `GET /ai/sandboxes?tag[<key>]=<value>`.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun tags(): Optional<Tags> = tags.getOptional("tags")

        /**
         * Maximum lifetime in seconds. Omitted: 300 s. `null`: no limit; the sandbox runs until
         * it's terminated. There's no maximum. Send an explicit `null` for no limit: a client that
         * drops null fields gets the 300 s default.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun timeout(): Optional<Long> = timeout.getOptional("timeout")

        /**
         * Absolute working directory (else `invalid_workdir`). Defaults to the image's WorkingDir,
         * then `/`. Execs default to it too.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun workdir(): Optional<String> = workdir.getOptional("workdir")

        /**
         * Returns the raw JSON value of [gpu].
         *
         * Unlike [gpu], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("gpu") @ExcludeMissing fun _gpu(): JsonField<GpuSpec> = gpu

        /**
         * Returns the raw JSON value of [image].
         *
         * Unlike [image], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("image") @ExcludeMissing fun _image(): JsonField<ImageSpec> = image

        /**
         * Returns the raw JSON value of [blockNetwork].
         *
         * Unlike [blockNetwork], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("block_network")
        @ExcludeMissing
        fun _blockNetwork(): JsonField<Boolean> = blockNetwork

        /**
         * Returns the raw JSON value of [cidrAllowlist].
         *
         * Unlike [cidrAllowlist], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("cidr_allowlist")
        @ExcludeMissing
        fun _cidrAllowlist(): JsonField<List<String>> = cidrAllowlist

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
         * Returns the raw JSON value of [idleTimeout].
         *
         * Unlike [idleTimeout], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("idle_timeout")
        @ExcludeMissing
        fun _idleTimeout(): JsonField<Long> = idleTimeout

        /**
         * Returns the raw JSON value of [logBucket].
         *
         * Unlike [logBucket], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("log_bucket") @ExcludeMissing fun _logBucket(): JsonField<String> = logBucket

        /**
         * Returns the raw JSON value of [name].
         *
         * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

        /**
         * Returns the raw JSON value of [queueTimeout].
         *
         * Unlike [queueTimeout], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("queue_timeout")
        @ExcludeMissing
        fun _queueTimeout(): JsonField<Long> = queueTimeout

        /**
         * Returns the raw JSON value of [readinessProbe].
         *
         * Unlike [readinessProbe], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("readiness_probe")
        @ExcludeMissing
        fun _readinessProbe(): JsonField<ReadinessProbe> = readinessProbe

        /**
         * Returns the raw JSON value of [secrets].
         *
         * Unlike [secrets], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("secrets") @ExcludeMissing fun _secrets(): JsonField<List<String>> = secrets

        /**
         * Returns the raw JSON value of [tags].
         *
         * Unlike [tags], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("tags") @ExcludeMissing fun _tags(): JsonField<Tags> = tags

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
             * .gpu()
             * .image()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var gpu: JsonField<GpuSpec>? = null
            private var image: JsonField<ImageSpec>? = null
            private var blockNetwork: JsonField<Boolean> = JsonMissing.of()
            private var cidrAllowlist: JsonField<MutableList<String>>? = null
            private var command: JsonField<MutableList<String>>? = null
            private var env: JsonField<Env> = JsonMissing.of()
            private var idleTimeout: JsonField<Long> = JsonMissing.of()
            private var logBucket: JsonField<String> = JsonMissing.of()
            private var name: JsonField<String> = JsonMissing.of()
            private var queueTimeout: JsonField<Long> = JsonMissing.of()
            private var readinessProbe: JsonField<ReadinessProbe> = JsonMissing.of()
            private var secrets: JsonField<MutableList<String>>? = null
            private var tags: JsonField<Tags> = JsonMissing.of()
            private var timeout: JsonField<Long> = JsonMissing.of()
            private var workdir: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                gpu = body.gpu
                image = body.image
                blockNetwork = body.blockNetwork
                cidrAllowlist = body.cidrAllowlist.map { it.toMutableList() }
                command = body.command.map { it.toMutableList() }
                env = body.env
                idleTimeout = body.idleTimeout
                logBucket = body.logBucket
                name = body.name
                queueTimeout = body.queueTimeout
                readinessProbe = body.readinessProbe
                secrets = body.secrets.map { it.toMutableList() }
                tags = body.tags
                timeout = body.timeout
                workdir = body.workdir
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /**
             * The GPU type and a count from its `allowed_counts`, as listed by `GET
             * /ai/sandbox-gpu-types`. The sandbox gets that many GPUs of the type, with the type's
             * per-GPU CPU, memory and disk × the count.
             */
            fun gpu(gpu: GpuSpec) = gpu(JsonField.of(gpu))

            /**
             * Sets [Builder.gpu] to an arbitrary JSON value.
             *
             * You should usually call [Builder.gpu] with a well-typed [GpuSpec] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun gpu(gpu: JsonField<GpuSpec>) = apply { this.gpu = gpu }

            /**
             * The container image to run. The image must be publicly pullable and have a
             * `linux/amd64` variant.
             */
            fun image(image: ImageSpec) = image(JsonField.of(image))

            /**
             * Sets [Builder.image] to an arbitrary JSON value.
             *
             * You should usually call [Builder.image] with a well-typed [ImageSpec] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun image(image: JsonField<ImageSpec>) = apply { this.image = image }

            /**
             * No network at all, not even DNS (network mode `blocked`). Can't be combined with
             * `cidr_allowlist`.
             */
            fun blockNetwork(blockNetwork: Boolean) = blockNetwork(JsonField.of(blockNetwork))

            /**
             * Sets [Builder.blockNetwork] to an arbitrary JSON value.
             *
             * You should usually call [Builder.blockNetwork] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun blockNetwork(blockNetwork: JsonField<Boolean>) = apply {
                this.blockNetwork = blockNetwork
            }

            /**
             * Allow outbound traffic only to these CIDRs (network mode `allowlist`). Internal
             * address ranges are always excluded; a CIDR entirely inside them fails with
             * `cidr_not_allowed`. DNS isn't included: allow your resolver's addresses, or connect
             * by IP. Can't be combined with `block_network`.
             */
            fun cidrAllowlist(cidrAllowlist: List<String>?) =
                cidrAllowlist(JsonField.ofNullable(cidrAllowlist))

            /** Alias for calling [Builder.cidrAllowlist] with `cidrAllowlist.orElse(null)`. */
            fun cidrAllowlist(cidrAllowlist: Optional<List<String>>) =
                cidrAllowlist(cidrAllowlist.getOrNull())

            /**
             * Sets [Builder.cidrAllowlist] to an arbitrary JSON value.
             *
             * You should usually call [Builder.cidrAllowlist] with a well-typed `List<String>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun cidrAllowlist(cidrAllowlist: JsonField<List<String>>) = apply {
                this.cidrAllowlist = cidrAllowlist.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [Builder.cidrAllowlist].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addCidrAllowlist(cidrAllowlist: String) = apply {
                this.cidrAllowlist =
                    (this.cidrAllowlist ?: JsonField.of(mutableListOf())).also {
                        checkKnown("cidrAllowlist", it).add(cidrAllowlist)
                    }
            }

            /**
             * Full argv to run, replacing the image's ENTRYPOINT and CMD. Omit it to run the
             * image's own ENTRYPOINT + CMD; if the image has neither, the sandbox ends with
             * `termination_reason: no_command`.
             */
            fun command(command: List<String>?) = command(JsonField.ofNullable(command))

            /** Alias for calling [Builder.command] with `command.orElse(null)`. */
            fun command(command: Optional<List<String>>) = command(command.getOrNull())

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
             * Environment variables, on top of the image's. Names must be POSIX names and can't
             * start with `TELNYX_SANDBOX_`; at most 256 variables, 32 KiB each and 256 KiB in total
             * (else `invalid_env`). A secret wins over a plain variable of the same name.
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
             * End the sandbox (reason `idle_timeout`) after this many seconds of no activity.
             * Activity is an exec running, starting or finishing, and stdin written to an exec or
             * to the main process. Reading output doesn't count, nor do file calls (reading,
             * writing, listing or deleting files), nor does the main process's own work: a sandbox
             * whose main process is a server, with nothing else going on, ends after
             * `idle_timeout`. Must not exceed `timeout` when that is a number. Default: none.
             */
            fun idleTimeout(idleTimeout: Long?) = idleTimeout(JsonField.ofNullable(idleTimeout))

            /**
             * Alias for [Builder.idleTimeout].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun idleTimeout(idleTimeout: Long) = idleTimeout(idleTimeout as Long?)

            /** Alias for calling [Builder.idleTimeout] with `idleTimeout.orElse(null)`. */
            fun idleTimeout(idleTimeout: Optional<Long>) = idleTimeout(idleTimeout.getOrNull())

            /**
             * Sets [Builder.idleTimeout] to an arbitrary JSON value.
             *
             * You should usually call [Builder.idleTimeout] with a well-typed [Long] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun idleTimeout(idleTimeout: JsonField<Long>) = apply { this.idleTimeout = idleTimeout }

            /**
             * Your own Cloud Storage bucket for this sandbox's logs. It must exist, belong to your
             * organization, be in the Cloud Storage region this service keeps sandbox logs in, and
             * be writable; otherwise the create fails with `log_bucket_not_allowed`. Omit it to use
             * a bucket created for you in your account, with a 30-day lifecycle rule; the sandbox
             * waits for that bucket before it waits for capacity.
             */
            fun logBucket(logBucket: String?) = logBucket(JsonField.ofNullable(logBucket))

            /** Alias for calling [Builder.logBucket] with `logBucket.orElse(null)`. */
            fun logBucket(logBucket: Optional<String>) = logBucket(logBucket.getOrNull())

            /**
             * Sets [Builder.logBucket] to an arbitrary JSON value.
             *
             * You should usually call [Builder.logBucket] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun logBucket(logBucket: JsonField<String>) = apply { this.logBucket = logBucket }

            /**
             * Optional name, unique among your non-terminated sandboxes (else `name_conflict`);
             * reusable once the sandbox holding it is terminated. Look it up with `GET
             * /ai/sandboxes?name=…`.
             */
            fun name(name: String?) = name(JsonField.ofNullable(name))

            /** Alias for calling [Builder.name] with `name.orElse(null)`. */
            fun name(name: Optional<String>) = name(name.getOrNull())

            /**
             * Sets [Builder.name] to an arbitrary JSON value.
             *
             * You should usually call [Builder.name] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun name(name: JsonField<String>) = apply { this.name = name }

            /**
             * How long to wait before placement, in seconds: resolving the image, waiting for
             * capacity and preparing GPUs all count. Then the sandbox ends with `queue_timeout`, so
             * with `0` it always does. Queued and preparing time isn't billed.
             */
            fun queueTimeout(queueTimeout: Long) = queueTimeout(JsonField.of(queueTimeout))

            /**
             * Sets [Builder.queueTimeout] to an arbitrary JSON value.
             *
             * You should usually call [Builder.queueTimeout] with a well-typed [Long] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun queueTimeout(queueTimeout: JsonField<Long>) = apply {
                this.queueTimeout = queueTimeout
            }

            /**
             * How to tell the sandbox is ready; drives the `ready` field. Set exactly one of
             * `tcp_port` or `exec`; the other may be omitted or `null`.
             */
            fun readinessProbe(readinessProbe: ReadinessProbe?) =
                readinessProbe(JsonField.ofNullable(readinessProbe))

            /** Alias for calling [Builder.readinessProbe] with `readinessProbe.orElse(null)`. */
            fun readinessProbe(readinessProbe: Optional<ReadinessProbe>) =
                readinessProbe(readinessProbe.getOrNull())

            /**
             * Sets [Builder.readinessProbe] to an arbitrary JSON value.
             *
             * You should usually call [Builder.readinessProbe] with a well-typed [ReadinessProbe]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun readinessProbe(readinessProbe: JsonField<ReadinessProbe>) = apply {
                this.readinessProbe = readinessProbe
            }

            /** Alias for calling [readinessProbe] with `ReadinessProbe.ofTcpPort(tcpPort)`. */
            fun readinessProbe(tcpPort: ReadinessProbe.TcpPortProbe) =
                readinessProbe(ReadinessProbe.ofTcpPort(tcpPort))

            /** Alias for calling [readinessProbe] with `ReadinessProbe.ofExec(exec)`. */
            fun readinessProbe(exec: ReadinessProbe.ExecProbe) =
                readinessProbe(ReadinessProbe.ofExec(exec))

            /**
             * Identifiers of integration secrets, each given to the sandbox as an environment
             * variable named by the identifier in upper case (`hf_token` → `HF_TOKEN`), holding the
             * secret's value when the sandbox starts. Identifiers must be lowercase letters, digits
             * and `_`, not starting with a digit, at most 253 characters; at most 32 secrets, none
             * twice (else `invalid_env`). Only `bearer` secrets of your organization can be named
             * (else `unknown_secret`). A secret wins over an `env` variable of the same name.
             * Values are never stored or returned. If a secret is deleted before the sandbox
             * starts, the sandbox ends with `secret_not_found`.
             */
            fun secrets(secrets: List<String>) = secrets(JsonField.of(secrets))

            /**
             * Sets [Builder.secrets] to an arbitrary JSON value.
             *
             * You should usually call [Builder.secrets] with a well-typed `List<String>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun secrets(secrets: JsonField<List<String>>) = apply {
                this.secrets = secrets.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [secrets].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addSecret(secret: String) = apply {
                secrets =
                    (secrets ?: JsonField.of(mutableListOf())).also {
                        checkKnown("secrets", it).add(secret)
                    }
            }

            /**
             * Your own key/value labels, e.g. `{"project": "llm-ft"}`. At most 20 tags; keys 1–63
             * characters, values up to 255. Filter on them with `GET
             * /ai/sandboxes?tag[<key>]=<value>`.
             */
            fun tags(tags: Tags) = tags(JsonField.of(tags))

            /**
             * Sets [Builder.tags] to an arbitrary JSON value.
             *
             * You should usually call [Builder.tags] with a well-typed [Tags] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun tags(tags: JsonField<Tags>) = apply { this.tags = tags }

            /**
             * Maximum lifetime in seconds. Omitted: 300 s. `null`: no limit; the sandbox runs until
             * it's terminated. There's no maximum. Send an explicit `null` for no limit: a client
             * that drops null fields gets the 300 s default.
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
             * Absolute working directory (else `invalid_workdir`). Defaults to the image's
             * WorkingDir, then `/`. Execs default to it too.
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
             * .gpu()
             * .image()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Body =
                Body(
                    checkRequired("gpu", gpu),
                    checkRequired("image", image),
                    blockNetwork,
                    (cidrAllowlist ?: JsonMissing.of()).map { it.toImmutable() },
                    (command ?: JsonMissing.of()).map { it.toImmutable() },
                    env,
                    idleTimeout,
                    logBucket,
                    name,
                    queueTimeout,
                    readinessProbe,
                    (secrets ?: JsonMissing.of()).map { it.toImmutable() },
                    tags,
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

            gpu().validate()
            image().validate()
            blockNetwork()
            cidrAllowlist()
            command()
            env().ifPresent { it.validate() }
            idleTimeout()
            logBucket()
            name()
            queueTimeout()
            readinessProbe().ifPresent { it.validate() }
            secrets()
            tags().ifPresent { it.validate() }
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
            (gpu.asKnown().getOrNull()?.validity() ?: 0) +
                (image.asKnown().getOrNull()?.validity() ?: 0) +
                (if (blockNetwork.asKnown().isPresent) 1 else 0) +
                (cidrAllowlist.asKnown().getOrNull()?.size ?: 0) +
                (command.asKnown().getOrNull()?.size ?: 0) +
                (env.asKnown().getOrNull()?.validity() ?: 0) +
                (if (idleTimeout.asKnown().isPresent) 1 else 0) +
                (if (logBucket.asKnown().isPresent) 1 else 0) +
                (if (name.asKnown().isPresent) 1 else 0) +
                (if (queueTimeout.asKnown().isPresent) 1 else 0) +
                (readinessProbe.asKnown().getOrNull()?.validity() ?: 0) +
                (secrets.asKnown().getOrNull()?.size ?: 0) +
                (tags.asKnown().getOrNull()?.validity() ?: 0) +
                (if (timeout.asKnown().isPresent) 1 else 0) +
                (if (workdir.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                gpu == other.gpu &&
                image == other.image &&
                blockNetwork == other.blockNetwork &&
                cidrAllowlist == other.cidrAllowlist &&
                command == other.command &&
                env == other.env &&
                idleTimeout == other.idleTimeout &&
                logBucket == other.logBucket &&
                name == other.name &&
                queueTimeout == other.queueTimeout &&
                readinessProbe == other.readinessProbe &&
                secrets == other.secrets &&
                tags == other.tags &&
                timeout == other.timeout &&
                workdir == other.workdir &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                gpu,
                image,
                blockNetwork,
                cidrAllowlist,
                command,
                env,
                idleTimeout,
                logBucket,
                name,
                queueTimeout,
                readinessProbe,
                secrets,
                tags,
                timeout,
                workdir,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{gpu=$gpu, image=$image, blockNetwork=$blockNetwork, cidrAllowlist=$cidrAllowlist, command=$command, env=$env, idleTimeout=$idleTimeout, logBucket=$logBucket, name=$name, queueTimeout=$queueTimeout, readinessProbe=$readinessProbe, secrets=$secrets, tags=$tags, timeout=$timeout, workdir=$workdir, additionalProperties=$additionalProperties}"
    }

    /**
     * Environment variables, on top of the image's. Names must be POSIX names and can't start with
     * `TELNYX_SANDBOX_`; at most 256 variables, 32 KiB each and 256 KiB in total (else
     * `invalid_env`). A secret wins over a plain variable of the same name.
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

    /**
     * Your own key/value labels, e.g. `{"project": "llm-ft"}`. At most 20 tags; keys 1–63
     * characters, values up to 255. Filter on them with `GET /ai/sandboxes?tag[<key>]=<value>`.
     */
    class Tags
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

            /** Returns a mutable builder for constructing an instance of [Tags]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Tags]. */
        class Builder internal constructor() {

            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(tags: Tags) = apply {
                additionalProperties = tags.additionalProperties.toMutableMap()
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
             * Returns an immutable instance of [Tags].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Tags = Tags(additionalProperties.toImmutable())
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
        fun validate(): Tags = apply {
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

            return other is Tags && additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() = "Tags{additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is SandboxCreateParams &&
            idempotencyKey == other.idempotencyKey &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(idempotencyKey, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "SandboxCreateParams{idempotencyKey=$idempotencyKey, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
