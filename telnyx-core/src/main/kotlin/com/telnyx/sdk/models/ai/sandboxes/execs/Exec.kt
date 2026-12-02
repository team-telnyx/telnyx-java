// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.sandboxes.execs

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
 * A process started in a sandbox. It keeps running when clients disconnect. Execs live as long as
 * their sandbox.
 */
class Exec
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val command: JsonField<List<String>>,
    private val createdAt: JsonField<OffsetDateTime>,
    private val env: JsonField<Env>,
    private val exitCode: JsonField<Long>,
    private val finishedAt: JsonField<OffsetDateTime>,
    private val reason: JsonField<Reason>,
    private val sandboxId: JsonField<String>,
    private val status: JsonField<ExecStatus>,
    private val timeout: JsonField<Long>,
    private val workdir: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("command")
        @ExcludeMissing
        command: JsonField<List<String>> = JsonMissing.of(),
        @JsonProperty("created_at")
        @ExcludeMissing
        createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("env") @ExcludeMissing env: JsonField<Env> = JsonMissing.of(),
        @JsonProperty("exit_code") @ExcludeMissing exitCode: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("finished_at")
        @ExcludeMissing
        finishedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("reason") @ExcludeMissing reason: JsonField<Reason> = JsonMissing.of(),
        @JsonProperty("sandbox_id") @ExcludeMissing sandboxId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("status") @ExcludeMissing status: JsonField<ExecStatus> = JsonMissing.of(),
        @JsonProperty("timeout") @ExcludeMissing timeout: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("workdir") @ExcludeMissing workdir: JsonField<String> = JsonMissing.of(),
    ) : this(
        id,
        command,
        createdAt,
        env,
        exitCode,
        finishedAt,
        reason,
        sandboxId,
        status,
        timeout,
        workdir,
        mutableMapOf(),
    )

    /**
     * Exec ID (`exec-…`).
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun id(): String = id.getRequired("id")

    /**
     * Argv.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun command(): List<String> = command.getRequired("command")

    /**
     * When it was started.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun createdAt(): OffsetDateTime = createdAt.getRequired("created_at")

    /**
     * The extra environment variables given.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun env(): Env = env.getRequired("env")

    /**
     * Set once `exited`. A process killed by a signal reports 128 + the signal number (e.g. 137 for
     * SIGKILL).
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun exitCode(): Optional<Long> = exitCode.getOptional("exit_code")

    /**
     * When it ended.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun finishedAt(): Optional<OffsetDateTime> = finishedAt.getOptional("finished_at")

    /**
     * Why an exec is `failed` or `terminated`:
     * - `sandbox_terminated`: the sandbox ended (or was ending) first;
     * - `timeout`: the exec's `timeout` was reached;
     * - `agent_unavailable`: the sandbox didn't confirm the start in time;
     * - `cancelled`: killed with `SIGKILL` before its start was confirmed. If the start had in fact
     *   reached the sandbox, the exec moves on to what really ran, then exits from the kill;
     * - `agent_error`: the sandbox returned an inconsistent answer.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun reason(): Optional<Reason> = reason.getOptional("reason")

    /**
     * The sandbox it runs in.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun sandboxId(): String = sandboxId.getRequired("sandbox_id")

    /**
     * `starting` → `running` → `exited`. `failed`: the process was never confirmed started (see
     * `reason`: `sandbox_terminated`, `agent_unavailable`, `cancelled` or `agent_error`). An
     * `agent_unavailable` or `cancelled` exec can still move on to `running`, `exited` or
     * `terminated` if its start did reach the sandbox. `terminated`: the process was stopped
     * because the sandbox ended or the exec's `timeout` was reached.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun status(): ExecStatus = status.getRequired("status")

    /**
     * Exec timeout in seconds, if set.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun timeout(): Optional<Long> = timeout.getOptional("timeout")

    /**
     * Working directory: the one given, else the sandbox's. `null` when neither is known: the
     * sandbox was created without `workdir` and its image's wasn't read.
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
     * Returns the raw JSON value of [command].
     *
     * Unlike [command], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("command") @ExcludeMissing fun _command(): JsonField<List<String>> = command

    /**
     * Returns the raw JSON value of [createdAt].
     *
     * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("created_at")
    @ExcludeMissing
    fun _createdAt(): JsonField<OffsetDateTime> = createdAt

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
     * Returns the raw JSON value of [finishedAt].
     *
     * Unlike [finishedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("finished_at")
    @ExcludeMissing
    fun _finishedAt(): JsonField<OffsetDateTime> = finishedAt

    /**
     * Returns the raw JSON value of [reason].
     *
     * Unlike [reason], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("reason") @ExcludeMissing fun _reason(): JsonField<Reason> = reason

    /**
     * Returns the raw JSON value of [sandboxId].
     *
     * Unlike [sandboxId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("sandbox_id") @ExcludeMissing fun _sandboxId(): JsonField<String> = sandboxId

    /**
     * Returns the raw JSON value of [status].
     *
     * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("status") @ExcludeMissing fun _status(): JsonField<ExecStatus> = status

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
         * Returns a mutable builder for constructing an instance of [Exec].
         *
         * The following fields are required:
         * ```java
         * .id()
         * .command()
         * .createdAt()
         * .env()
         * .exitCode()
         * .finishedAt()
         * .reason()
         * .sandboxId()
         * .status()
         * .timeout()
         * .workdir()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [Exec]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var command: JsonField<MutableList<String>>? = null
        private var createdAt: JsonField<OffsetDateTime>? = null
        private var env: JsonField<Env>? = null
        private var exitCode: JsonField<Long>? = null
        private var finishedAt: JsonField<OffsetDateTime>? = null
        private var reason: JsonField<Reason>? = null
        private var sandboxId: JsonField<String>? = null
        private var status: JsonField<ExecStatus>? = null
        private var timeout: JsonField<Long>? = null
        private var workdir: JsonField<String>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(exec: Exec) = apply {
            id = exec.id
            command = exec.command.map { it.toMutableList() }
            createdAt = exec.createdAt
            env = exec.env
            exitCode = exec.exitCode
            finishedAt = exec.finishedAt
            reason = exec.reason
            sandboxId = exec.sandboxId
            status = exec.status
            timeout = exec.timeout
            workdir = exec.workdir
            additionalProperties = exec.additionalProperties.toMutableMap()
        }

        /** Exec ID (`exec-…`). */
        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        /** Argv. */
        fun command(command: List<String>) = command(JsonField.of(command))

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

        /** When it was started. */
        fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

        /**
         * Sets [Builder.createdAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply { this.createdAt = createdAt }

        /** The extra environment variables given. */
        fun env(env: Env) = env(JsonField.of(env))

        /**
         * Sets [Builder.env] to an arbitrary JSON value.
         *
         * You should usually call [Builder.env] with a well-typed [Env] value instead. This method
         * is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun env(env: JsonField<Env>) = apply { this.env = env }

        /**
         * Set once `exited`. A process killed by a signal reports 128 + the signal number (e.g. 137
         * for SIGKILL).
         */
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

        /** When it ended. */
        fun finishedAt(finishedAt: OffsetDateTime?) = finishedAt(JsonField.ofNullable(finishedAt))

        /** Alias for calling [Builder.finishedAt] with `finishedAt.orElse(null)`. */
        fun finishedAt(finishedAt: Optional<OffsetDateTime>) = finishedAt(finishedAt.getOrNull())

        /**
         * Sets [Builder.finishedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.finishedAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun finishedAt(finishedAt: JsonField<OffsetDateTime>) = apply {
            this.finishedAt = finishedAt
        }

        /**
         * Why an exec is `failed` or `terminated`:
         * - `sandbox_terminated`: the sandbox ended (or was ending) first;
         * - `timeout`: the exec's `timeout` was reached;
         * - `agent_unavailable`: the sandbox didn't confirm the start in time;
         * - `cancelled`: killed with `SIGKILL` before its start was confirmed. If the start had in
         *   fact reached the sandbox, the exec moves on to what really ran, then exits from the
         *   kill;
         * - `agent_error`: the sandbox returned an inconsistent answer.
         */
        fun reason(reason: Reason?) = reason(JsonField.ofNullable(reason))

        /** Alias for calling [Builder.reason] with `reason.orElse(null)`. */
        fun reason(reason: Optional<Reason>) = reason(reason.getOrNull())

        /**
         * Sets [Builder.reason] to an arbitrary JSON value.
         *
         * You should usually call [Builder.reason] with a well-typed [Reason] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun reason(reason: JsonField<Reason>) = apply { this.reason = reason }

        /** The sandbox it runs in. */
        fun sandboxId(sandboxId: String) = sandboxId(JsonField.of(sandboxId))

        /**
         * Sets [Builder.sandboxId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sandboxId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun sandboxId(sandboxId: JsonField<String>) = apply { this.sandboxId = sandboxId }

        /**
         * `starting` → `running` → `exited`. `failed`: the process was never confirmed started (see
         * `reason`: `sandbox_terminated`, `agent_unavailable`, `cancelled` or `agent_error`). An
         * `agent_unavailable` or `cancelled` exec can still move on to `running`, `exited` or
         * `terminated` if its start did reach the sandbox. `terminated`: the process was stopped
         * because the sandbox ended or the exec's `timeout` was reached.
         */
        fun status(status: ExecStatus) = status(JsonField.of(status))

        /**
         * Sets [Builder.status] to an arbitrary JSON value.
         *
         * You should usually call [Builder.status] with a well-typed [ExecStatus] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun status(status: JsonField<ExecStatus>) = apply { this.status = status }

        /** Exec timeout in seconds, if set. */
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

        /**
         * Working directory: the one given, else the sandbox's. `null` when neither is known: the
         * sandbox was created without `workdir` and its image's wasn't read.
         */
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
         * Returns an immutable instance of [Exec].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .id()
         * .command()
         * .createdAt()
         * .env()
         * .exitCode()
         * .finishedAt()
         * .reason()
         * .sandboxId()
         * .status()
         * .timeout()
         * .workdir()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): Exec =
            Exec(
                checkRequired("id", id),
                checkRequired("command", command).map { it.toImmutable() },
                checkRequired("createdAt", createdAt),
                checkRequired("env", env),
                checkRequired("exitCode", exitCode),
                checkRequired("finishedAt", finishedAt),
                checkRequired("reason", reason),
                checkRequired("sandboxId", sandboxId),
                checkRequired("status", status),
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
    fun validate(): Exec = apply {
        if (validated) {
            return@apply
        }

        id()
        command()
        createdAt()
        env().validate()
        exitCode()
        finishedAt()
        reason().ifPresent { it.validate() }
        sandboxId()
        status().validate()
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
            (command.asKnown().getOrNull()?.size ?: 0) +
            (if (createdAt.asKnown().isPresent) 1 else 0) +
            (env.asKnown().getOrNull()?.validity() ?: 0) +
            (if (exitCode.asKnown().isPresent) 1 else 0) +
            (if (finishedAt.asKnown().isPresent) 1 else 0) +
            (reason.asKnown().getOrNull()?.validity() ?: 0) +
            (if (sandboxId.asKnown().isPresent) 1 else 0) +
            (status.asKnown().getOrNull()?.validity() ?: 0) +
            (if (timeout.asKnown().isPresent) 1 else 0) +
            (if (workdir.asKnown().isPresent) 1 else 0)

    /** The extra environment variables given. */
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
     * Why an exec is `failed` or `terminated`:
     * - `sandbox_terminated`: the sandbox ended (or was ending) first;
     * - `timeout`: the exec's `timeout` was reached;
     * - `agent_unavailable`: the sandbox didn't confirm the start in time;
     * - `cancelled`: killed with `SIGKILL` before its start was confirmed. If the start had in fact
     *   reached the sandbox, the exec moves on to what really ran, then exits from the kill;
     * - `agent_error`: the sandbox returned an inconsistent answer.
     */
    class Reason @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val SANDBOX_TERMINATED = of("sandbox_terminated")

            @JvmField val TIMEOUT = of("timeout")

            @JvmField val AGENT_UNAVAILABLE = of("agent_unavailable")

            @JvmField val CANCELLED = of("cancelled")

            @JvmField val AGENT_ERROR = of("agent_error")

            @JvmStatic fun of(value: String) = Reason(JsonField.of(value))
        }

        /** An enum containing [Reason]'s known values. */
        enum class Known {
            SANDBOX_TERMINATED,
            TIMEOUT,
            AGENT_UNAVAILABLE,
            CANCELLED,
            AGENT_ERROR,
        }

        /**
         * An enum containing [Reason]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Reason] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            SANDBOX_TERMINATED,
            TIMEOUT,
            AGENT_UNAVAILABLE,
            CANCELLED,
            AGENT_ERROR,
            /** An enum member indicating that [Reason] was instantiated with an unknown value. */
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
                SANDBOX_TERMINATED -> Value.SANDBOX_TERMINATED
                TIMEOUT -> Value.TIMEOUT
                AGENT_UNAVAILABLE -> Value.AGENT_UNAVAILABLE
                CANCELLED -> Value.CANCELLED
                AGENT_ERROR -> Value.AGENT_ERROR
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
                SANDBOX_TERMINATED -> Known.SANDBOX_TERMINATED
                TIMEOUT -> Known.TIMEOUT
                AGENT_UNAVAILABLE -> Known.AGENT_UNAVAILABLE
                CANCELLED -> Known.CANCELLED
                AGENT_ERROR -> Known.AGENT_ERROR
                else -> throw TelnyxInvalidDataException("Unknown Reason: $value")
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
        fun validate(): Reason = apply {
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

            return other is Reason && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is Exec &&
            id == other.id &&
            command == other.command &&
            createdAt == other.createdAt &&
            env == other.env &&
            exitCode == other.exitCode &&
            finishedAt == other.finishedAt &&
            reason == other.reason &&
            sandboxId == other.sandboxId &&
            status == other.status &&
            timeout == other.timeout &&
            workdir == other.workdir &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            command,
            createdAt,
            env,
            exitCode,
            finishedAt,
            reason,
            sandboxId,
            status,
            timeout,
            workdir,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "Exec{id=$id, command=$command, createdAt=$createdAt, env=$env, exitCode=$exitCode, finishedAt=$finishedAt, reason=$reason, sandboxId=$sandboxId, status=$status, timeout=$timeout, workdir=$workdir, additionalProperties=$additionalProperties}"
}
