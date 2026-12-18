// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.sandboxes

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.telnyx.sdk.core.Enum
import com.telnyx.sdk.core.ExcludeMissing
import com.telnyx.sdk.core.JsonField
import com.telnyx.sdk.core.JsonMissing
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.checkKnown
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.core.toImmutable
import com.telnyx.sdk.errors.TelnyxInvalidDataException
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * A sandbox: one container image running in its own virtual machine. Terminated sandboxes stay
 * readable for at least 30 days.
 */
class Sandbox
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val cidrAllowlist: JsonField<List<String>>,
    private val command: JsonField<List<String>>,
    private val cpu: JsonField<Double>,
    private val createdAt: JsonField<OffsetDateTime>,
    private val diskGib: JsonField<Long>,
    private val env: JsonField<Env>,
    private val exitCode: JsonField<Long>,
    private val gpu: JsonField<GpuSpec>,
    private val idleTimeout: JsonField<Long>,
    private val image: JsonField<ImageSpec>,
    private val logBucket: JsonField<String>,
    private val logsIncomplete: JsonField<Boolean>,
    private val logsIncompleteReason: JsonField<LogsIncompleteReason>,
    private val memoryMib: JsonField<Long>,
    private val name: JsonField<String>,
    private val networkMode: JsonField<NetworkMode>,
    private val queueTimeout: JsonField<Long>,
    private val readinessProbe: JsonField<ReadinessProbe>,
    private val ready: JsonField<Boolean>,
    private val resolved: JsonField<Resolved>,
    private val secrets: JsonField<List<String>>,
    private val startedAt: JsonField<OffsetDateTime>,
    private val state: JsonField<SandboxState>,
    private val tags: JsonField<Tags>,
    private val terminatedAt: JsonField<OffsetDateTime>,
    private val terminationMessage: JsonField<String>,
    private val terminationReason: JsonField<TerminationReason>,
    private val timeout: JsonField<Long>,
    private val workdir: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("cidr_allowlist")
        @ExcludeMissing
        cidrAllowlist: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("command")
        @ExcludeMissing
        command: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("cpu") @ExcludeMissing cpu: JsonField<Double> = JsonMissing.of(),
        @JsonProperty("created_at")
        @ExcludeMissing
        createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("disk_gib") @ExcludeMissing diskGib: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("env") @ExcludeMissing env: JsonField<Env> = JsonMissing.of(),
        @JsonProperty("exit_code") @ExcludeMissing exitCode: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("gpu") @ExcludeMissing gpu: JsonField<GpuSpec> = JsonMissing.of(),
        @JsonProperty("idle_timeout")
        @ExcludeMissing
        idleTimeout: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("image") @ExcludeMissing image: JsonField<ImageSpec> = JsonMissing.of(),
        @JsonProperty("log_bucket") @ExcludeMissing logBucket: JsonField<String> = JsonMissing.of(),
        @JsonProperty("logs_incomplete")
        @ExcludeMissing
        logsIncomplete: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("logs_incomplete_reason")
        @ExcludeMissing
        logsIncompleteReason: JsonField<LogsIncompleteReason> = JsonMissing.of(),
        @JsonProperty("memory_mib") @ExcludeMissing memoryMib: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
        @JsonProperty("network_mode")
        @ExcludeMissing
        networkMode: JsonField<NetworkMode> = JsonMissing.of(),
        @JsonProperty("queue_timeout")
        @ExcludeMissing
        queueTimeout: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("readiness_probe")
        @ExcludeMissing
        readinessProbe: JsonField<ReadinessProbe> = JsonMissing.of(),
        @JsonProperty("ready") @ExcludeMissing ready: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("resolved") @ExcludeMissing resolved: JsonField<Resolved> = JsonMissing.of(),
        @JsonProperty("secrets")
        @ExcludeMissing
        secrets: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("started_at")
        @ExcludeMissing
        startedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("state") @ExcludeMissing state: JsonField<SandboxState> = JsonMissing.of(),
        @JsonProperty("tags") @ExcludeMissing tags: JsonField<Tags> = JsonMissing.of(),
        @JsonProperty("terminated_at")
        @ExcludeMissing
        terminatedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("termination_message")
        @ExcludeMissing
        terminationMessage: JsonField<String> = JsonMissing.of(),
        @JsonProperty("termination_reason")
        @ExcludeMissing
        terminationReason: JsonField<TerminationReason> = JsonMissing.of(),
        @JsonProperty("timeout") @ExcludeMissing timeout: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("workdir") @ExcludeMissing workdir: JsonField<String> = JsonMissing.of(),
    ) : this(
        id,
        cidrAllowlist,
        command,
        cpu,
        createdAt,
        diskGib,
        env,
        exitCode,
        gpu,
        idleTimeout,
        image,
        logBucket,
        logsIncomplete,
        logsIncompleteReason,
        memoryMib,
        name,
        networkMode,
        queueTimeout,
        readinessProbe,
        ready,
        resolved,
        secrets,
        startedAt,
        state,
        tags,
        terminatedAt,
        terminationMessage,
        terminationReason,
        timeout,
        workdir,
        mutableMapOf(),
    )

    /**
     * Sandbox ID (`sb-…`).
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun id(): String = id.getRequired("id")

    /**
     * Allowed CIDRs, if any.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun cidrAllowlist(): Optional<List<String>> = cidrAllowlist.getOptional("cidr_allowlist")

    /**
     * As requested.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun command(): Optional<List<String>> = command.getOptional("command")

    /**
     * CPU cores: the GPU type's per-GPU default × the GPU count.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun cpu(): Double = cpu.getRequired("cpu")

    /**
     * When it was created.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun createdAt(): OffsetDateTime = createdAt.getRequired("created_at")

    /**
     * Size in GiB of `/data`, the sandbox's own disk: the GPU type's per-GPU default × the GPU
     * count. Writing past it fails with "no space left on device", and the sandbox keeps running.
     * Everything written outside `/data` counts against the root filesystem's separate limit
     * (`root_disk_gib` in the GPU types list); going past that ends the sandbox with
     * `disk_limit_exceeded`.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun diskGib(): Long = diskGib.getRequired("disk_gib")

    /**
     * As requested.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun env(): Env = env.getRequired("env")

    /**
     * The main process's exit code; set whenever it ran.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun exitCode(): Optional<Long> = exitCode.getOptional("exit_code")

    /**
     * The rented GPU type and count.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun gpu(): GpuSpec = gpu.getRequired("gpu")

    /**
     * Idle timeout in seconds, if set.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun idleTimeout(): Optional<Long> = idleTimeout.getOptional("idle_timeout")

    /**
     * The container image to run. The image must be publicly pullable and have a `linux/amd64`
     * variant.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun image(): ImageSpec = image.getRequired("image")

    /**
     * The bucket the sandbox's logs go to, the bucket created for you included; `null` until it's
     * known.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun logBucket(): Optional<String> = logBucket.getOptional("log_bucket")

    /**
     * Some output is permanently missing from the archive.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun logsIncomplete(): Boolean = logsIncomplete.getRequired("logs_incomplete")

    /**
     * Why some of the sandbox's output is permanently missing from the archive:
     * `log_bucket_unavailable` (the log bucket couldn't be written), `node_lost` (the sandbox's
     * node was lost), `logs_missing` (output was lost on its way to the archive), `logs_unverified`
     * (the sandbox's output couldn't be counted, so the archive can't be shown complete), or
     * `size_cap_reached` (the output passed the size cap).
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun logsIncompleteReason(): Optional<LogsIncompleteReason> =
        logsIncompleteReason.getOptional("logs_incomplete_reason")

    /**
     * Memory in MiB: the GPU type's per-GPU default × the GPU count.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun memoryMib(): Long = memoryMib.getRequired("memory_mib")

    /**
     * Name, if one was given.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun name(): Optional<String> = name.getOptional("name")

    /**
     * Fixed at create.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun networkMode(): NetworkMode = networkMode.getRequired("network_mode")

    /**
     * Queue timeout in seconds.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun queueTimeout(): Long = queueTimeout.getRequired("queue_timeout")

    /**
     * How to tell the sandbox is ready; drives the `ready` field. Set exactly one of `tcp_port` or
     * `exec`; the other may be omitted or `null`.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun readinessProbe(): Optional<ReadinessProbe> = readinessProbe.getOptional("readiness_probe")

    /**
     * Whether the readiness probe passes. Without a probe, `true` once `running`.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun ready(): Boolean = ready.getRequired("ready")

    /**
     * What actually runs, resolved before the sandbox is placed. Set once the image is resolved.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun resolved(): Optional<Resolved> = resolved.getOptional("resolved")

    /**
     * The identifiers of the integration secrets given to the sandbox as environment variables.
     * Values are never shown.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun secrets(): List<String> = secrets.getRequired("secrets")

    /**
     * When it entered `running`.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun startedAt(): Optional<OffsetDateTime> = startedAt.getOptional("started_at")

    /**
     * Lifecycle state: `queued` → `preparing` (GPU preparation, when needed) → `scheduled` →
     * `starting` (pulling the image) → `running` → `terminated`. Any non-terminal state can go
     * straight to `terminated`, which is final.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun state(): SandboxState = state.getRequired("state")

    /**
     * Your tags.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun tags(): Tags = tags.getRequired("tags")

    /**
     * When it entered `terminated`.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun terminatedAt(): Optional<OffsetDateTime> = terminatedAt.getOptional("terminated_at")

    /**
     * Why the sandbox ended, when there's more to say than `termination_reason`. Set in three cases
     * only. With `image_pull_failed`, before the sandbox ran: the registry's own message, or what
     * Telnyx's checks of the image found (the reference, the image's platform, ENTRYPOINT/CMD,
     * WorkingDir or User). Text from your registry is shown as received, cleaned of control
     * characters. With `internal_error`: a short reason from Telnyx, such as the sandbox's disk not
     * being ready. With `secret_not_found`: which secret couldn't be read, and why.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun terminationMessage(): Optional<String> =
        terminationMessage.getOptional("termination_message")

    /**
     * Why the sandbox ended. Always set once `state` is `terminated`.
     * - Before running: `queue_timeout`, `terminated_by_user` (cancelled while queued),
     *   `image_pull_failed` (the image can't be used; `termination_message` says why when it's
     *   known), `no_command` (the image has no ENTRYPOINT or CMD and no `command` was given),
     *   `secret_not_found` (a secret named in `secrets` couldn't be read when the sandbox started;
     *   `termination_message` says which), `account_suspended`, `killed_by_operator`,
     *   `spend_limit_reached`, `internal_error`.
     * - From running: `exit` (see `exit_code`), `timeout`, `idle_timeout`, `terminated_by_user`,
     *   `oom_killed`, `disk_limit_exceeded`, `account_suspended`, `killed_by_operator`,
     *   `spend_limit_reached`, `node_lost`, `internal_error`.
     *
     * `spend_limit_reached`: your account, or the API key that created the sandbox, reached its
     * Sandboxes spend limit. A sandbox ended this way isn't restarted when the limit is raised.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun terminationReason(): Optional<TerminationReason> =
        terminationReason.getOptional("termination_reason")

    /**
     * Maximum lifetime in seconds; `null` means no limit.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun timeout(): Optional<Long> = timeout.getOptional("timeout")

    /**
     * As requested.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun workdir(): Optional<String> = workdir.getOptional("workdir")

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [cidrAllowlist].
     *
     * Unlike [cidrAllowlist], this method doesn't throw if the JSON field has an unexpected type.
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
     * Returns the raw JSON value of [cpu].
     *
     * Unlike [cpu], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("cpu") @ExcludeMissing fun _cpu(): JsonField<Double> = cpu

    /**
     * Returns the raw JSON value of [createdAt].
     *
     * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("created_at")
    @ExcludeMissing
    fun _createdAt(): JsonField<OffsetDateTime> = createdAt

    /**
     * Returns the raw JSON value of [diskGib].
     *
     * Unlike [diskGib], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("disk_gib") @ExcludeMissing fun _diskGib(): JsonField<Long> = diskGib

    /**
     * Returns the raw JSON value of [env].
     *
     * Unlike [env], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("env") @ExcludeMissing fun _env(): JsonField<Env> = env

    /**
     * Returns the raw JSON value of [exitCode].
     *
     * Unlike [exitCode], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("exit_code") @ExcludeMissing fun _exitCode(): JsonField<Long> = exitCode

    /**
     * Returns the raw JSON value of [gpu].
     *
     * Unlike [gpu], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("gpu") @ExcludeMissing fun _gpu(): JsonField<GpuSpec> = gpu

    /**
     * Returns the raw JSON value of [idleTimeout].
     *
     * Unlike [idleTimeout], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("idle_timeout") @ExcludeMissing fun _idleTimeout(): JsonField<Long> = idleTimeout

    /**
     * Returns the raw JSON value of [image].
     *
     * Unlike [image], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("image") @ExcludeMissing fun _image(): JsonField<ImageSpec> = image

    /**
     * Returns the raw JSON value of [logBucket].
     *
     * Unlike [logBucket], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("log_bucket") @ExcludeMissing fun _logBucket(): JsonField<String> = logBucket

    /**
     * Returns the raw JSON value of [logsIncomplete].
     *
     * Unlike [logsIncomplete], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("logs_incomplete")
    @ExcludeMissing
    fun _logsIncomplete(): JsonField<Boolean> = logsIncomplete

    /**
     * Returns the raw JSON value of [logsIncompleteReason].
     *
     * Unlike [logsIncompleteReason], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("logs_incomplete_reason")
    @ExcludeMissing
    fun _logsIncompleteReason(): JsonField<LogsIncompleteReason> = logsIncompleteReason

    /**
     * Returns the raw JSON value of [memoryMib].
     *
     * Unlike [memoryMib], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("memory_mib") @ExcludeMissing fun _memoryMib(): JsonField<Long> = memoryMib

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

    /**
     * Returns the raw JSON value of [networkMode].
     *
     * Unlike [networkMode], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("network_mode")
    @ExcludeMissing
    fun _networkMode(): JsonField<NetworkMode> = networkMode

    /**
     * Returns the raw JSON value of [queueTimeout].
     *
     * Unlike [queueTimeout], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("queue_timeout")
    @ExcludeMissing
    fun _queueTimeout(): JsonField<Long> = queueTimeout

    /**
     * Returns the raw JSON value of [readinessProbe].
     *
     * Unlike [readinessProbe], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("readiness_probe")
    @ExcludeMissing
    fun _readinessProbe(): JsonField<ReadinessProbe> = readinessProbe

    /**
     * Returns the raw JSON value of [ready].
     *
     * Unlike [ready], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("ready") @ExcludeMissing fun _ready(): JsonField<Boolean> = ready

    /**
     * Returns the raw JSON value of [resolved].
     *
     * Unlike [resolved], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("resolved") @ExcludeMissing fun _resolved(): JsonField<Resolved> = resolved

    /**
     * Returns the raw JSON value of [secrets].
     *
     * Unlike [secrets], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("secrets") @ExcludeMissing fun _secrets(): JsonField<List<String>> = secrets

    /**
     * Returns the raw JSON value of [startedAt].
     *
     * Unlike [startedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("started_at")
    @ExcludeMissing
    fun _startedAt(): JsonField<OffsetDateTime> = startedAt

    /**
     * Returns the raw JSON value of [state].
     *
     * Unlike [state], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("state") @ExcludeMissing fun _state(): JsonField<SandboxState> = state

    /**
     * Returns the raw JSON value of [tags].
     *
     * Unlike [tags], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("tags") @ExcludeMissing fun _tags(): JsonField<Tags> = tags

    /**
     * Returns the raw JSON value of [terminatedAt].
     *
     * Unlike [terminatedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("terminated_at")
    @ExcludeMissing
    fun _terminatedAt(): JsonField<OffsetDateTime> = terminatedAt

    /**
     * Returns the raw JSON value of [terminationMessage].
     *
     * Unlike [terminationMessage], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("termination_message")
    @ExcludeMissing
    fun _terminationMessage(): JsonField<String> = terminationMessage

    /**
     * Returns the raw JSON value of [terminationReason].
     *
     * Unlike [terminationReason], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("termination_reason")
    @ExcludeMissing
    fun _terminationReason(): JsonField<TerminationReason> = terminationReason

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
         * Returns a mutable builder for constructing an instance of [Sandbox].
         *
         * The following fields are required:
         * ```java
         * .id()
         * .cidrAllowlist()
         * .command()
         * .cpu()
         * .createdAt()
         * .diskGib()
         * .env()
         * .exitCode()
         * .gpu()
         * .idleTimeout()
         * .image()
         * .logBucket()
         * .logsIncomplete()
         * .logsIncompleteReason()
         * .memoryMib()
         * .name()
         * .networkMode()
         * .queueTimeout()
         * .readinessProbe()
         * .ready()
         * .resolved()
         * .secrets()
         * .startedAt()
         * .state()
         * .tags()
         * .terminatedAt()
         * .terminationMessage()
         * .terminationReason()
         * .timeout()
         * .workdir()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [Sandbox]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var cidrAllowlist: JsonField<MutableList<String>>? = null
        private var command: JsonField<MutableList<String>>? = null
        private var cpu: JsonField<Double>? = null
        private var createdAt: JsonField<OffsetDateTime>? = null
        private var diskGib: JsonField<Long>? = null
        private var env: JsonField<Env>? = null
        private var exitCode: JsonField<Long>? = null
        private var gpu: JsonField<GpuSpec>? = null
        private var idleTimeout: JsonField<Long>? = null
        private var image: JsonField<ImageSpec>? = null
        private var logBucket: JsonField<String>? = null
        private var logsIncomplete: JsonField<Boolean>? = null
        private var logsIncompleteReason: JsonField<LogsIncompleteReason>? = null
        private var memoryMib: JsonField<Long>? = null
        private var name: JsonField<String>? = null
        private var networkMode: JsonField<NetworkMode>? = null
        private var queueTimeout: JsonField<Long>? = null
        private var readinessProbe: JsonField<ReadinessProbe>? = null
        private var ready: JsonField<Boolean>? = null
        private var resolved: JsonField<Resolved>? = null
        private var secrets: JsonField<MutableList<String>>? = null
        private var startedAt: JsonField<OffsetDateTime>? = null
        private var state: JsonField<SandboxState>? = null
        private var tags: JsonField<Tags>? = null
        private var terminatedAt: JsonField<OffsetDateTime>? = null
        private var terminationMessage: JsonField<String>? = null
        private var terminationReason: JsonField<TerminationReason>? = null
        private var timeout: JsonField<Long>? = null
        private var workdir: JsonField<String>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(sandbox: Sandbox) = apply {
            id = sandbox.id
            cidrAllowlist = sandbox.cidrAllowlist.map { it.toMutableList() }
            command = sandbox.command.map { it.toMutableList() }
            cpu = sandbox.cpu
            createdAt = sandbox.createdAt
            diskGib = sandbox.diskGib
            env = sandbox.env
            exitCode = sandbox.exitCode
            gpu = sandbox.gpu
            idleTimeout = sandbox.idleTimeout
            image = sandbox.image
            logBucket = sandbox.logBucket
            logsIncomplete = sandbox.logsIncomplete
            logsIncompleteReason = sandbox.logsIncompleteReason
            memoryMib = sandbox.memoryMib
            name = sandbox.name
            networkMode = sandbox.networkMode
            queueTimeout = sandbox.queueTimeout
            readinessProbe = sandbox.readinessProbe
            ready = sandbox.ready
            resolved = sandbox.resolved
            secrets = sandbox.secrets.map { it.toMutableList() }
            startedAt = sandbox.startedAt
            state = sandbox.state
            tags = sandbox.tags
            terminatedAt = sandbox.terminatedAt
            terminationMessage = sandbox.terminationMessage
            terminationReason = sandbox.terminationReason
            timeout = sandbox.timeout
            workdir = sandbox.workdir
            additionalProperties = sandbox.additionalProperties.toMutableMap()
        }

        /** Sandbox ID (`sb-…`). */
        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        /** Allowed CIDRs, if any. */
        fun cidrAllowlist(cidrAllowlist: List<String>?) =
            cidrAllowlist(JsonField.ofNullable(cidrAllowlist))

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

        /** As requested. */
        fun command(command: List<String>?) = command(JsonField.ofNullable(command))

        /** Alias for calling [Builder.command] with `command.orElse(null)`. */
        fun command(command: Optional<List<String>>) = command(command.getOrNull())

        /**
         * Sets [Builder.command] to an arbitrary JSON value.
         *
         * You should usually call [Builder.command] with a well-typed `List<String>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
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

        /** CPU cores: the GPU type's per-GPU default × the GPU count. */
        fun cpu(cpu: Double) = cpu(JsonField.of(cpu))

        /**
         * Sets [Builder.cpu] to an arbitrary JSON value.
         *
         * You should usually call [Builder.cpu] with a well-typed [Double] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun cpu(cpu: JsonField<Double>) = apply { this.cpu = cpu }

        /** When it was created. */
        fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

        /**
         * Sets [Builder.createdAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply { this.createdAt = createdAt }

        /**
         * Size in GiB of `/data`, the sandbox's own disk: the GPU type's per-GPU default × the GPU
         * count. Writing past it fails with "no space left on device", and the sandbox keeps
         * running. Everything written outside `/data` counts against the root filesystem's separate
         * limit (`root_disk_gib` in the GPU types list); going past that ends the sandbox with
         * `disk_limit_exceeded`.
         */
        fun diskGib(diskGib: Long) = diskGib(JsonField.of(diskGib))

        /**
         * Sets [Builder.diskGib] to an arbitrary JSON value.
         *
         * You should usually call [Builder.diskGib] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun diskGib(diskGib: JsonField<Long>) = apply { this.diskGib = diskGib }

        /** As requested. */
        fun env(env: Env) = env(JsonField.of(env))

        /**
         * Sets [Builder.env] to an arbitrary JSON value.
         *
         * You should usually call [Builder.env] with a well-typed [Env] value instead. This method
         * is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun env(env: JsonField<Env>) = apply { this.env = env }

        /** The main process's exit code; set whenever it ran. */
        fun exitCode(exitCode: Long?) = exitCode(JsonField.ofNullable(exitCode))

        /**
         * Alias for [Builder.exitCode].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun exitCode(exitCode: Long) = exitCode(exitCode as Long?)

        /** Alias for calling [Builder.exitCode] with `exitCode.orElse(null)`. */
        fun exitCode(exitCode: Optional<Long>) = exitCode(exitCode.getOrNull())

        /**
         * Sets [Builder.exitCode] to an arbitrary JSON value.
         *
         * You should usually call [Builder.exitCode] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun exitCode(exitCode: JsonField<Long>) = apply { this.exitCode = exitCode }

        /** The rented GPU type and count. */
        fun gpu(gpu: GpuSpec) = gpu(JsonField.of(gpu))

        /**
         * Sets [Builder.gpu] to an arbitrary JSON value.
         *
         * You should usually call [Builder.gpu] with a well-typed [GpuSpec] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun gpu(gpu: JsonField<GpuSpec>) = apply { this.gpu = gpu }

        /** Idle timeout in seconds, if set. */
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
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun idleTimeout(idleTimeout: JsonField<Long>) = apply { this.idleTimeout = idleTimeout }

        /**
         * The container image to run. The image must be publicly pullable and have a `linux/amd64`
         * variant.
         */
        fun image(image: ImageSpec) = image(JsonField.of(image))

        /**
         * Sets [Builder.image] to an arbitrary JSON value.
         *
         * You should usually call [Builder.image] with a well-typed [ImageSpec] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun image(image: JsonField<ImageSpec>) = apply { this.image = image }

        /**
         * The bucket the sandbox's logs go to, the bucket created for you included; `null` until
         * it's known.
         */
        fun logBucket(logBucket: String?) = logBucket(JsonField.ofNullable(logBucket))

        /** Alias for calling [Builder.logBucket] with `logBucket.orElse(null)`. */
        fun logBucket(logBucket: Optional<String>) = logBucket(logBucket.getOrNull())

        /**
         * Sets [Builder.logBucket] to an arbitrary JSON value.
         *
         * You should usually call [Builder.logBucket] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun logBucket(logBucket: JsonField<String>) = apply { this.logBucket = logBucket }

        /** Some output is permanently missing from the archive. */
        fun logsIncomplete(logsIncomplete: Boolean) = logsIncomplete(JsonField.of(logsIncomplete))

        /**
         * Sets [Builder.logsIncomplete] to an arbitrary JSON value.
         *
         * You should usually call [Builder.logsIncomplete] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun logsIncomplete(logsIncomplete: JsonField<Boolean>) = apply {
            this.logsIncomplete = logsIncomplete
        }

        /**
         * Why some of the sandbox's output is permanently missing from the archive:
         * `log_bucket_unavailable` (the log bucket couldn't be written), `node_lost` (the sandbox's
         * node was lost), `logs_missing` (output was lost on its way to the archive),
         * `logs_unverified` (the sandbox's output couldn't be counted, so the archive can't be
         * shown complete), or `size_cap_reached` (the output passed the size cap).
         */
        fun logsIncompleteReason(logsIncompleteReason: LogsIncompleteReason?) =
            logsIncompleteReason(JsonField.ofNullable(logsIncompleteReason))

        /**
         * Alias for calling [Builder.logsIncompleteReason] with
         * `logsIncompleteReason.orElse(null)`.
         */
        fun logsIncompleteReason(logsIncompleteReason: Optional<LogsIncompleteReason>) =
            logsIncompleteReason(logsIncompleteReason.getOrNull())

        /**
         * Sets [Builder.logsIncompleteReason] to an arbitrary JSON value.
         *
         * You should usually call [Builder.logsIncompleteReason] with a well-typed
         * [LogsIncompleteReason] value instead. This method is primarily for setting the field to
         * an undocumented or not yet supported value.
         */
        fun logsIncompleteReason(logsIncompleteReason: JsonField<LogsIncompleteReason>) = apply {
            this.logsIncompleteReason = logsIncompleteReason
        }

        /** Memory in MiB: the GPU type's per-GPU default × the GPU count. */
        fun memoryMib(memoryMib: Long) = memoryMib(JsonField.of(memoryMib))

        /**
         * Sets [Builder.memoryMib] to an arbitrary JSON value.
         *
         * You should usually call [Builder.memoryMib] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun memoryMib(memoryMib: JsonField<Long>) = apply { this.memoryMib = memoryMib }

        /** Name, if one was given. */
        fun name(name: String?) = name(JsonField.ofNullable(name))

        /** Alias for calling [Builder.name] with `name.orElse(null)`. */
        fun name(name: Optional<String>) = name(name.getOrNull())

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<String>) = apply { this.name = name }

        /** Fixed at create. */
        fun networkMode(networkMode: NetworkMode) = networkMode(JsonField.of(networkMode))

        /**
         * Sets [Builder.networkMode] to an arbitrary JSON value.
         *
         * You should usually call [Builder.networkMode] with a well-typed [NetworkMode] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun networkMode(networkMode: JsonField<NetworkMode>) = apply {
            this.networkMode = networkMode
        }

        /** Queue timeout in seconds. */
        fun queueTimeout(queueTimeout: Long) = queueTimeout(JsonField.of(queueTimeout))

        /**
         * Sets [Builder.queueTimeout] to an arbitrary JSON value.
         *
         * You should usually call [Builder.queueTimeout] with a well-typed [Long] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun queueTimeout(queueTimeout: JsonField<Long>) = apply { this.queueTimeout = queueTimeout }

        /**
         * How to tell the sandbox is ready; drives the `ready` field. Set exactly one of `tcp_port`
         * or `exec`; the other may be omitted or `null`.
         */
        fun readinessProbe(readinessProbe: ReadinessProbe?) =
            readinessProbe(JsonField.ofNullable(readinessProbe))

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
            this.readinessProbe = readinessProbe
        }

        /** Alias for calling [readinessProbe] with `ReadinessProbe.ofTcpPort(tcpPort)`. */
        fun readinessProbe(tcpPort: ReadinessProbe.TcpPortProbe) =
            readinessProbe(ReadinessProbe.ofTcpPort(tcpPort))

        /** Alias for calling [readinessProbe] with `ReadinessProbe.ofExec(exec)`. */
        fun readinessProbe(exec: ReadinessProbe.ExecProbe) =
            readinessProbe(ReadinessProbe.ofExec(exec))

        /** Whether the readiness probe passes. Without a probe, `true` once `running`. */
        fun ready(ready: Boolean) = ready(JsonField.of(ready))

        /**
         * Sets [Builder.ready] to an arbitrary JSON value.
         *
         * You should usually call [Builder.ready] with a well-typed [Boolean] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun ready(ready: JsonField<Boolean>) = apply { this.ready = ready }

        /**
         * What actually runs, resolved before the sandbox is placed. Set once the image is
         * resolved.
         */
        fun resolved(resolved: Resolved?) = resolved(JsonField.ofNullable(resolved))

        /** Alias for calling [Builder.resolved] with `resolved.orElse(null)`. */
        fun resolved(resolved: Optional<Resolved>) = resolved(resolved.getOrNull())

        /**
         * Sets [Builder.resolved] to an arbitrary JSON value.
         *
         * You should usually call [Builder.resolved] with a well-typed [Resolved] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun resolved(resolved: JsonField<Resolved>) = apply { this.resolved = resolved }

        /**
         * The identifiers of the integration secrets given to the sandbox as environment variables.
         * Values are never shown.
         */
        fun secrets(secrets: List<String>) = secrets(JsonField.of(secrets))

        /**
         * Sets [Builder.secrets] to an arbitrary JSON value.
         *
         * You should usually call [Builder.secrets] with a well-typed `List<String>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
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

        /** When it entered `running`. */
        fun startedAt(startedAt: OffsetDateTime?) = startedAt(JsonField.ofNullable(startedAt))

        /** Alias for calling [Builder.startedAt] with `startedAt.orElse(null)`. */
        fun startedAt(startedAt: Optional<OffsetDateTime>) = startedAt(startedAt.getOrNull())

        /**
         * Sets [Builder.startedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.startedAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun startedAt(startedAt: JsonField<OffsetDateTime>) = apply { this.startedAt = startedAt }

        /**
         * Lifecycle state: `queued` → `preparing` (GPU preparation, when needed) → `scheduled` →
         * `starting` (pulling the image) → `running` → `terminated`. Any non-terminal state can go
         * straight to `terminated`, which is final.
         */
        fun state(state: SandboxState) = state(JsonField.of(state))

        /**
         * Sets [Builder.state] to an arbitrary JSON value.
         *
         * You should usually call [Builder.state] with a well-typed [SandboxState] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun state(state: JsonField<SandboxState>) = apply { this.state = state }

        /** Your tags. */
        fun tags(tags: Tags) = tags(JsonField.of(tags))

        /**
         * Sets [Builder.tags] to an arbitrary JSON value.
         *
         * You should usually call [Builder.tags] with a well-typed [Tags] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun tags(tags: JsonField<Tags>) = apply { this.tags = tags }

        /** When it entered `terminated`. */
        fun terminatedAt(terminatedAt: OffsetDateTime?) =
            terminatedAt(JsonField.ofNullable(terminatedAt))

        /** Alias for calling [Builder.terminatedAt] with `terminatedAt.orElse(null)`. */
        fun terminatedAt(terminatedAt: Optional<OffsetDateTime>) =
            terminatedAt(terminatedAt.getOrNull())

        /**
         * Sets [Builder.terminatedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.terminatedAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun terminatedAt(terminatedAt: JsonField<OffsetDateTime>) = apply {
            this.terminatedAt = terminatedAt
        }

        /**
         * Why the sandbox ended, when there's more to say than `termination_reason`. Set in three
         * cases only. With `image_pull_failed`, before the sandbox ran: the registry's own message,
         * or what Telnyx's checks of the image found (the reference, the image's platform,
         * ENTRYPOINT/CMD, WorkingDir or User). Text from your registry is shown as received,
         * cleaned of control characters. With `internal_error`: a short reason from Telnyx, such as
         * the sandbox's disk not being ready. With `secret_not_found`: which secret couldn't be
         * read, and why.
         */
        fun terminationMessage(terminationMessage: String?) =
            terminationMessage(JsonField.ofNullable(terminationMessage))

        /**
         * Alias for calling [Builder.terminationMessage] with `terminationMessage.orElse(null)`.
         */
        fun terminationMessage(terminationMessage: Optional<String>) =
            terminationMessage(terminationMessage.getOrNull())

        /**
         * Sets [Builder.terminationMessage] to an arbitrary JSON value.
         *
         * You should usually call [Builder.terminationMessage] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun terminationMessage(terminationMessage: JsonField<String>) = apply {
            this.terminationMessage = terminationMessage
        }

        /**
         * Why the sandbox ended. Always set once `state` is `terminated`.
         * - Before running: `queue_timeout`, `terminated_by_user` (cancelled while queued),
         *   `image_pull_failed` (the image can't be used; `termination_message` says why when it's
         *   known), `no_command` (the image has no ENTRYPOINT or CMD and no `command` was given),
         *   `secret_not_found` (a secret named in `secrets` couldn't be read when the sandbox
         *   started; `termination_message` says which), `account_suspended`, `killed_by_operator`,
         *   `spend_limit_reached`, `internal_error`.
         * - From running: `exit` (see `exit_code`), `timeout`, `idle_timeout`,
         *   `terminated_by_user`, `oom_killed`, `disk_limit_exceeded`, `account_suspended`,
         *   `killed_by_operator`, `spend_limit_reached`, `node_lost`, `internal_error`.
         *
         * `spend_limit_reached`: your account, or the API key that created the sandbox, reached its
         * Sandboxes spend limit. A sandbox ended this way isn't restarted when the limit is raised.
         */
        fun terminationReason(terminationReason: TerminationReason?) =
            terminationReason(JsonField.ofNullable(terminationReason))

        /** Alias for calling [Builder.terminationReason] with `terminationReason.orElse(null)`. */
        fun terminationReason(terminationReason: Optional<TerminationReason>) =
            terminationReason(terminationReason.getOrNull())

        /**
         * Sets [Builder.terminationReason] to an arbitrary JSON value.
         *
         * You should usually call [Builder.terminationReason] with a well-typed [TerminationReason]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun terminationReason(terminationReason: JsonField<TerminationReason>) = apply {
            this.terminationReason = terminationReason
        }

        /** Maximum lifetime in seconds; `null` means no limit. */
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
         * You should usually call [Builder.timeout] with a well-typed [Long] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun timeout(timeout: JsonField<Long>) = apply { this.timeout = timeout }

        /** As requested. */
        fun workdir(workdir: String?) = workdir(JsonField.ofNullable(workdir))

        /** Alias for calling [Builder.workdir] with `workdir.orElse(null)`. */
        fun workdir(workdir: Optional<String>) = workdir(workdir.getOrNull())

        /**
         * Sets [Builder.workdir] to an arbitrary JSON value.
         *
         * You should usually call [Builder.workdir] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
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
         * Returns an immutable instance of [Sandbox].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .id()
         * .cidrAllowlist()
         * .command()
         * .cpu()
         * .createdAt()
         * .diskGib()
         * .env()
         * .exitCode()
         * .gpu()
         * .idleTimeout()
         * .image()
         * .logBucket()
         * .logsIncomplete()
         * .logsIncompleteReason()
         * .memoryMib()
         * .name()
         * .networkMode()
         * .queueTimeout()
         * .readinessProbe()
         * .ready()
         * .resolved()
         * .secrets()
         * .startedAt()
         * .state()
         * .tags()
         * .terminatedAt()
         * .terminationMessage()
         * .terminationReason()
         * .timeout()
         * .workdir()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): Sandbox =
            Sandbox(
                checkRequired("id", id),
                checkRequired("cidrAllowlist", cidrAllowlist).map { it.toImmutable() },
                checkRequired("command", command).map { it.toImmutable() },
                checkRequired("cpu", cpu),
                checkRequired("createdAt", createdAt),
                checkRequired("diskGib", diskGib),
                checkRequired("env", env),
                checkRequired("exitCode", exitCode),
                checkRequired("gpu", gpu),
                checkRequired("idleTimeout", idleTimeout),
                checkRequired("image", image),
                checkRequired("logBucket", logBucket),
                checkRequired("logsIncomplete", logsIncomplete),
                checkRequired("logsIncompleteReason", logsIncompleteReason),
                checkRequired("memoryMib", memoryMib),
                checkRequired("name", name),
                checkRequired("networkMode", networkMode),
                checkRequired("queueTimeout", queueTimeout),
                checkRequired("readinessProbe", readinessProbe),
                checkRequired("ready", ready),
                checkRequired("resolved", resolved),
                checkRequired("secrets", secrets).map { it.toImmutable() },
                checkRequired("startedAt", startedAt),
                checkRequired("state", state),
                checkRequired("tags", tags),
                checkRequired("terminatedAt", terminatedAt),
                checkRequired("terminationMessage", terminationMessage),
                checkRequired("terminationReason", terminationReason),
                checkRequired("timeout", timeout),
                checkRequired("workdir", workdir),
                additionalProperties.toMutableMap(),
            )
    }

    private var validated: Boolean = false

    /**
     * Validates that the types of all values in this object match their expected types recursively.
     *
     * This method is _not_ forwards compatible with new types from the API for existing fields.
     *
     * @throws TelnyxInvalidDataException if any value type in this object doesn't match its
     *   expected type.
     */
    fun validate(): Sandbox = apply {
        if (validated) {
            return@apply
        }

        id()
        cidrAllowlist()
        command()
        cpu()
        createdAt()
        diskGib()
        env().validate()
        exitCode()
        gpu().validate()
        idleTimeout()
        image().validate()
        logBucket()
        logsIncomplete()
        logsIncompleteReason().ifPresent { it.validate() }
        memoryMib()
        name()
        networkMode().validate()
        queueTimeout()
        readinessProbe().ifPresent { it.validate() }
        ready()
        resolved().ifPresent { it.validate() }
        secrets()
        startedAt()
        state().validate()
        tags().validate()
        terminatedAt()
        terminationMessage()
        terminationReason().ifPresent { it.validate() }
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
     * Returns a score indicating how many valid values are contained in this object recursively.
     *
     * Used for best match union deserialization.
     */
    @JvmSynthetic
    internal fun validity(): Int =
        (if (id.asKnown().isPresent) 1 else 0) +
            (cidrAllowlist.asKnown().getOrNull()?.size ?: 0) +
            (command.asKnown().getOrNull()?.size ?: 0) +
            (if (cpu.asKnown().isPresent) 1 else 0) +
            (if (createdAt.asKnown().isPresent) 1 else 0) +
            (if (diskGib.asKnown().isPresent) 1 else 0) +
            (env.asKnown().getOrNull()?.validity() ?: 0) +
            (if (exitCode.asKnown().isPresent) 1 else 0) +
            (gpu.asKnown().getOrNull()?.validity() ?: 0) +
            (if (idleTimeout.asKnown().isPresent) 1 else 0) +
            (image.asKnown().getOrNull()?.validity() ?: 0) +
            (if (logBucket.asKnown().isPresent) 1 else 0) +
            (if (logsIncomplete.asKnown().isPresent) 1 else 0) +
            (logsIncompleteReason.asKnown().getOrNull()?.validity() ?: 0) +
            (if (memoryMib.asKnown().isPresent) 1 else 0) +
            (if (name.asKnown().isPresent) 1 else 0) +
            (networkMode.asKnown().getOrNull()?.validity() ?: 0) +
            (if (queueTimeout.asKnown().isPresent) 1 else 0) +
            (readinessProbe.asKnown().getOrNull()?.validity() ?: 0) +
            (if (ready.asKnown().isPresent) 1 else 0) +
            (resolved.asKnown().getOrNull()?.validity() ?: 0) +
            (secrets.asKnown().getOrNull()?.size ?: 0) +
            (if (startedAt.asKnown().isPresent) 1 else 0) +
            (state.asKnown().getOrNull()?.validity() ?: 0) +
            (tags.asKnown().getOrNull()?.validity() ?: 0) +
            (if (terminatedAt.asKnown().isPresent) 1 else 0) +
            (if (terminationMessage.asKnown().isPresent) 1 else 0) +
            (terminationReason.asKnown().getOrNull()?.validity() ?: 0) +
            (if (timeout.asKnown().isPresent) 1 else 0) +
            (if (workdir.asKnown().isPresent) 1 else 0)

    /** As requested. */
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
     * Why some of the sandbox's output is permanently missing from the archive:
     * `log_bucket_unavailable` (the log bucket couldn't be written), `node_lost` (the sandbox's
     * node was lost), `logs_missing` (output was lost on its way to the archive), `logs_unverified`
     * (the sandbox's output couldn't be counted, so the archive can't be shown complete), or
     * `size_cap_reached` (the output passed the size cap).
     */
    class LogsIncompleteReason
    @JsonCreator
    private constructor(private val value: JsonField<String>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            @JvmField val LOG_BUCKET_UNAVAILABLE = of("log_bucket_unavailable")

            @JvmField val NODE_LOST = of("node_lost")

            @JvmField val LOGS_MISSING = of("logs_missing")

            @JvmField val LOGS_UNVERIFIED = of("logs_unverified")

            @JvmField val SIZE_CAP_REACHED = of("size_cap_reached")

            @JvmStatic fun of(value: String) = LogsIncompleteReason(JsonField.of(value))
        }

        /** An enum containing [LogsIncompleteReason]'s known values. */
        enum class Known {
            LOG_BUCKET_UNAVAILABLE,
            NODE_LOST,
            LOGS_MISSING,
            LOGS_UNVERIFIED,
            SIZE_CAP_REACHED,
        }

        /**
         * An enum containing [LogsIncompleteReason]'s known values, as well as an [_UNKNOWN]
         * member.
         *
         * An instance of [LogsIncompleteReason] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            LOG_BUCKET_UNAVAILABLE,
            NODE_LOST,
            LOGS_MISSING,
            LOGS_UNVERIFIED,
            SIZE_CAP_REACHED,
            /**
             * An enum member indicating that [LogsIncompleteReason] was instantiated with an
             * unknown value.
             */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                LOG_BUCKET_UNAVAILABLE -> Value.LOG_BUCKET_UNAVAILABLE
                NODE_LOST -> Value.NODE_LOST
                LOGS_MISSING -> Value.LOGS_MISSING
                LOGS_UNVERIFIED -> Value.LOGS_UNVERIFIED
                SIZE_CAP_REACHED -> Value.SIZE_CAP_REACHED
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws TelnyxInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                LOG_BUCKET_UNAVAILABLE -> Known.LOG_BUCKET_UNAVAILABLE
                NODE_LOST -> Known.NODE_LOST
                LOGS_MISSING -> Known.LOGS_MISSING
                LOGS_UNVERIFIED -> Known.LOGS_UNVERIFIED
                SIZE_CAP_REACHED -> Known.SIZE_CAP_REACHED
                else -> throw TelnyxInvalidDataException("Unknown LogsIncompleteReason: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws TelnyxInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asString(): String =
            _value().asString().orElseThrow { TelnyxInvalidDataException("Value is not a String") }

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
        fun validate(): LogsIncompleteReason = apply {
            if (validated) {
                return@apply
            }

            known()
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
        @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is LogsIncompleteReason && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /** Fixed at create. */
    class NetworkMode @JsonCreator private constructor(private val value: JsonField<String>) :
        Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            @JvmField val PUBLIC = of("public")

            @JvmField val BLOCKED = of("blocked")

            @JvmField val ALLOWLIST = of("allowlist")

            @JvmStatic fun of(value: String) = NetworkMode(JsonField.of(value))
        }

        /** An enum containing [NetworkMode]'s known values. */
        enum class Known {
            PUBLIC,
            BLOCKED,
            ALLOWLIST,
        }

        /**
         * An enum containing [NetworkMode]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [NetworkMode] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            PUBLIC,
            BLOCKED,
            ALLOWLIST,
            /**
             * An enum member indicating that [NetworkMode] was instantiated with an unknown value.
             */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                PUBLIC -> Value.PUBLIC
                BLOCKED -> Value.BLOCKED
                ALLOWLIST -> Value.ALLOWLIST
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws TelnyxInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                PUBLIC -> Known.PUBLIC
                BLOCKED -> Known.BLOCKED
                ALLOWLIST -> Known.ALLOWLIST
                else -> throw TelnyxInvalidDataException("Unknown NetworkMode: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws TelnyxInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asString(): String =
            _value().asString().orElseThrow { TelnyxInvalidDataException("Value is not a String") }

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
        fun validate(): NetworkMode = apply {
            if (validated) {
                return@apply
            }

            known()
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
        @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is NetworkMode && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /**
     * What actually runs, resolved before the sandbox is placed. Set once the image is resolved.
     */
    class Resolved
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val command: JsonField<List<String>>,
        private val image: JsonField<String>,
        private val workdir: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("command")
            @ExcludeMissing
            command: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("image") @ExcludeMissing image: JsonField<String> = JsonMissing.of(),
            @JsonProperty("workdir") @ExcludeMissing workdir: JsonField<String> = JsonMissing.of(),
        ) : this(command, image, workdir, mutableMapOf())

        /**
         * Final argv.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun command(): List<String> = command.getRequired("command")

        /**
         * Image pinned by digest: `host/repo@sha256:…`.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun image(): String = image.getRequired("image")

        /**
         * Final working directory.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun workdir(): String = workdir.getRequired("workdir")

        /**
         * Returns the raw JSON value of [command].
         *
         * Unlike [command], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("command") @ExcludeMissing fun _command(): JsonField<List<String>> = command

        /**
         * Returns the raw JSON value of [image].
         *
         * Unlike [image], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("image") @ExcludeMissing fun _image(): JsonField<String> = image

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
             * Returns a mutable builder for constructing an instance of [Resolved].
             *
             * The following fields are required:
             * ```java
             * .command()
             * .image()
             * .workdir()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Resolved]. */
        class Builder internal constructor() {

            private var command: JsonField<MutableList<String>>? = null
            private var image: JsonField<String>? = null
            private var workdir: JsonField<String>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(resolved: Resolved) = apply {
                command = resolved.command.map { it.toMutableList() }
                image = resolved.image
                workdir = resolved.workdir
                additionalProperties = resolved.additionalProperties.toMutableMap()
            }

            /** Final argv. */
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

            /** Image pinned by digest: `host/repo@sha256:…`. */
            fun image(image: String) = image(JsonField.of(image))

            /**
             * Sets [Builder.image] to an arbitrary JSON value.
             *
             * You should usually call [Builder.image] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun image(image: JsonField<String>) = apply { this.image = image }

            /** Final working directory. */
            fun workdir(workdir: String) = workdir(JsonField.of(workdir))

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
             * Returns an immutable instance of [Resolved].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .command()
             * .image()
             * .workdir()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Resolved =
                Resolved(
                    checkRequired("command", command).map { it.toImmutable() },
                    checkRequired("image", image),
                    checkRequired("workdir", workdir),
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
        fun validate(): Resolved = apply {
            if (validated) {
                return@apply
            }

            command()
            image()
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
                (if (image.asKnown().isPresent) 1 else 0) +
                (if (workdir.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Resolved &&
                command == other.command &&
                image == other.image &&
                workdir == other.workdir &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(command, image, workdir, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Resolved{command=$command, image=$image, workdir=$workdir, additionalProperties=$additionalProperties}"
    }

    /** Your tags. */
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

    /**
     * Why the sandbox ended. Always set once `state` is `terminated`.
     * - Before running: `queue_timeout`, `terminated_by_user` (cancelled while queued),
     *   `image_pull_failed` (the image can't be used; `termination_message` says why when it's
     *   known), `no_command` (the image has no ENTRYPOINT or CMD and no `command` was given),
     *   `secret_not_found` (a secret named in `secrets` couldn't be read when the sandbox started;
     *   `termination_message` says which), `account_suspended`, `killed_by_operator`,
     *   `spend_limit_reached`, `internal_error`.
     * - From running: `exit` (see `exit_code`), `timeout`, `idle_timeout`, `terminated_by_user`,
     *   `oom_killed`, `disk_limit_exceeded`, `account_suspended`, `killed_by_operator`,
     *   `spend_limit_reached`, `node_lost`, `internal_error`.
     *
     * `spend_limit_reached`: your account, or the API key that created the sandbox, reached its
     * Sandboxes spend limit. A sandbox ended this way isn't restarted when the limit is raised.
     */
    class TerminationReason @JsonCreator private constructor(private val value: JsonField<String>) :
        Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            @JvmField val EXIT = of("exit")

            @JvmField val TIMEOUT = of("timeout")

            @JvmField val IDLE_TIMEOUT = of("idle_timeout")

            @JvmField val QUEUE_TIMEOUT = of("queue_timeout")

            @JvmField val TERMINATED_BY_USER = of("terminated_by_user")

            @JvmField val IMAGE_PULL_FAILED = of("image_pull_failed")

            @JvmField val NO_COMMAND = of("no_command")

            @JvmField val SECRET_NOT_FOUND = of("secret_not_found")

            @JvmField val OOM_KILLED = of("oom_killed")

            @JvmField val DISK_LIMIT_EXCEEDED = of("disk_limit_exceeded")

            @JvmField val ACCOUNT_SUSPENDED = of("account_suspended")

            @JvmField val KILLED_BY_OPERATOR = of("killed_by_operator")

            @JvmField val SPEND_LIMIT_REACHED = of("spend_limit_reached")

            @JvmField val NODE_LOST = of("node_lost")

            @JvmField val INTERNAL_ERROR = of("internal_error")

            @JvmStatic fun of(value: String) = TerminationReason(JsonField.of(value))
        }

        /** An enum containing [TerminationReason]'s known values. */
        enum class Known {
            EXIT,
            TIMEOUT,
            IDLE_TIMEOUT,
            QUEUE_TIMEOUT,
            TERMINATED_BY_USER,
            IMAGE_PULL_FAILED,
            NO_COMMAND,
            SECRET_NOT_FOUND,
            OOM_KILLED,
            DISK_LIMIT_EXCEEDED,
            ACCOUNT_SUSPENDED,
            KILLED_BY_OPERATOR,
            SPEND_LIMIT_REACHED,
            NODE_LOST,
            INTERNAL_ERROR,
        }

        /**
         * An enum containing [TerminationReason]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [TerminationReason] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            EXIT,
            TIMEOUT,
            IDLE_TIMEOUT,
            QUEUE_TIMEOUT,
            TERMINATED_BY_USER,
            IMAGE_PULL_FAILED,
            NO_COMMAND,
            SECRET_NOT_FOUND,
            OOM_KILLED,
            DISK_LIMIT_EXCEEDED,
            ACCOUNT_SUSPENDED,
            KILLED_BY_OPERATOR,
            SPEND_LIMIT_REACHED,
            NODE_LOST,
            INTERNAL_ERROR,
            /**
             * An enum member indicating that [TerminationReason] was instantiated with an unknown
             * value.
             */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                EXIT -> Value.EXIT
                TIMEOUT -> Value.TIMEOUT
                IDLE_TIMEOUT -> Value.IDLE_TIMEOUT
                QUEUE_TIMEOUT -> Value.QUEUE_TIMEOUT
                TERMINATED_BY_USER -> Value.TERMINATED_BY_USER
                IMAGE_PULL_FAILED -> Value.IMAGE_PULL_FAILED
                NO_COMMAND -> Value.NO_COMMAND
                SECRET_NOT_FOUND -> Value.SECRET_NOT_FOUND
                OOM_KILLED -> Value.OOM_KILLED
                DISK_LIMIT_EXCEEDED -> Value.DISK_LIMIT_EXCEEDED
                ACCOUNT_SUSPENDED -> Value.ACCOUNT_SUSPENDED
                KILLED_BY_OPERATOR -> Value.KILLED_BY_OPERATOR
                SPEND_LIMIT_REACHED -> Value.SPEND_LIMIT_REACHED
                NODE_LOST -> Value.NODE_LOST
                INTERNAL_ERROR -> Value.INTERNAL_ERROR
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws TelnyxInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                EXIT -> Known.EXIT
                TIMEOUT -> Known.TIMEOUT
                IDLE_TIMEOUT -> Known.IDLE_TIMEOUT
                QUEUE_TIMEOUT -> Known.QUEUE_TIMEOUT
                TERMINATED_BY_USER -> Known.TERMINATED_BY_USER
                IMAGE_PULL_FAILED -> Known.IMAGE_PULL_FAILED
                NO_COMMAND -> Known.NO_COMMAND
                SECRET_NOT_FOUND -> Known.SECRET_NOT_FOUND
                OOM_KILLED -> Known.OOM_KILLED
                DISK_LIMIT_EXCEEDED -> Known.DISK_LIMIT_EXCEEDED
                ACCOUNT_SUSPENDED -> Known.ACCOUNT_SUSPENDED
                KILLED_BY_OPERATOR -> Known.KILLED_BY_OPERATOR
                SPEND_LIMIT_REACHED -> Known.SPEND_LIMIT_REACHED
                NODE_LOST -> Known.NODE_LOST
                INTERNAL_ERROR -> Known.INTERNAL_ERROR
                else -> throw TelnyxInvalidDataException("Unknown TerminationReason: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws TelnyxInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asString(): String =
            _value().asString().orElseThrow { TelnyxInvalidDataException("Value is not a String") }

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
        fun validate(): TerminationReason = apply {
            if (validated) {
                return@apply
            }

            known()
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
        @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is TerminationReason && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is Sandbox &&
            id == other.id &&
            cidrAllowlist == other.cidrAllowlist &&
            command == other.command &&
            cpu == other.cpu &&
            createdAt == other.createdAt &&
            diskGib == other.diskGib &&
            env == other.env &&
            exitCode == other.exitCode &&
            gpu == other.gpu &&
            idleTimeout == other.idleTimeout &&
            image == other.image &&
            logBucket == other.logBucket &&
            logsIncomplete == other.logsIncomplete &&
            logsIncompleteReason == other.logsIncompleteReason &&
            memoryMib == other.memoryMib &&
            name == other.name &&
            networkMode == other.networkMode &&
            queueTimeout == other.queueTimeout &&
            readinessProbe == other.readinessProbe &&
            ready == other.ready &&
            resolved == other.resolved &&
            secrets == other.secrets &&
            startedAt == other.startedAt &&
            state == other.state &&
            tags == other.tags &&
            terminatedAt == other.terminatedAt &&
            terminationMessage == other.terminationMessage &&
            terminationReason == other.terminationReason &&
            timeout == other.timeout &&
            workdir == other.workdir &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            cidrAllowlist,
            command,
            cpu,
            createdAt,
            diskGib,
            env,
            exitCode,
            gpu,
            idleTimeout,
            image,
            logBucket,
            logsIncomplete,
            logsIncompleteReason,
            memoryMib,
            name,
            networkMode,
            queueTimeout,
            readinessProbe,
            ready,
            resolved,
            secrets,
            startedAt,
            state,
            tags,
            terminatedAt,
            terminationMessage,
            terminationReason,
            timeout,
            workdir,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "Sandbox{id=$id, cidrAllowlist=$cidrAllowlist, command=$command, cpu=$cpu, createdAt=$createdAt, diskGib=$diskGib, env=$env, exitCode=$exitCode, gpu=$gpu, idleTimeout=$idleTimeout, image=$image, logBucket=$logBucket, logsIncomplete=$logsIncomplete, logsIncompleteReason=$logsIncompleteReason, memoryMib=$memoryMib, name=$name, networkMode=$networkMode, queueTimeout=$queueTimeout, readinessProbe=$readinessProbe, ready=$ready, resolved=$resolved, secrets=$secrets, startedAt=$startedAt, state=$state, tags=$tags, terminatedAt=$terminatedAt, terminationMessage=$terminationMessage, terminationReason=$terminationReason, timeout=$timeout, workdir=$workdir, additionalProperties=$additionalProperties}"
}
