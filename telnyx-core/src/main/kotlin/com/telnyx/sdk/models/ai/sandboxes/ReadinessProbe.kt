// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.sandboxes

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.ObjectCodec
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.SerializerProvider
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.BaseDeserializer
import com.telnyx.sdk.core.BaseSerializer
import com.telnyx.sdk.core.ExcludeMissing
import com.telnyx.sdk.core.JsonField
import com.telnyx.sdk.core.JsonMissing
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.allMaxBy
import com.telnyx.sdk.core.checkKnown
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.core.getOrThrow
import com.telnyx.sdk.core.toImmutable
import com.telnyx.sdk.errors.TelnyxInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * How to tell the sandbox is ready; drives the `ready` field. Set exactly one of `tcp_port` or
 * `exec`; the other may be omitted or `null`.
 */
@JsonDeserialize(using = ReadinessProbe.Deserializer::class)
@JsonSerialize(using = ReadinessProbe.Serializer::class)
class ReadinessProbe
private constructor(
    private val tcpPort: TcpPortProbe? = null,
    private val exec: ExecProbe? = null,
    private val _json: JsonValue? = null,
) {

    fun tcpPort(): Optional<TcpPortProbe> = Optional.ofNullable(tcpPort)

    fun exec(): Optional<ExecProbe> = Optional.ofNullable(exec)

    fun isTcpPort(): Boolean = tcpPort != null

    fun isExec(): Boolean = exec != null

    fun asTcpPort(): TcpPortProbe = tcpPort.getOrThrow("tcpPort")

    fun asExec(): ExecProbe = exec.getOrThrow("exec")

    fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

    /**
     * Maps this instance's current variant to a value of type [T] using the given [visitor].
     *
     * Note that this method is _not_ forwards compatible with new variants from the API, unless
     * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of the
     * SDK gracefully, consider overriding [Visitor.unknown]:
     * ```java
     * import com.telnyx.sdk.core.JsonValue;
     * import java.util.Optional;
     *
     * Optional<String> result = readinessProbe.accept(new ReadinessProbe.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitTcpPort(TcpPortProbe tcpPort) {
     *         return Optional.of(tcpPort.toString());
     *     }
     *
     *     // ...
     *
     *     @Override
     *     public Optional<String> unknown(JsonValue json) {
     *         // Or inspect the `json`.
     *         return Optional.empty();
     *     }
     * });
     * ```
     *
     * @throws TelnyxInvalidDataException if [Visitor.unknown] is not overridden in [visitor] and
     *   the current variant is unknown.
     */
    fun <T> accept(visitor: Visitor<T>): T =
        when {
            tcpPort != null -> visitor.visitTcpPort(tcpPort)
            exec != null -> visitor.visitExec(exec)
            else -> visitor.unknown(_json)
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
    fun validate(): ReadinessProbe = apply {
        if (validated) {
            return@apply
        }

        accept(
            object : Visitor<Unit> {
                override fun visitTcpPort(tcpPort: TcpPortProbe) {
                    tcpPort.validate()
                }

                override fun visitExec(exec: ExecProbe) {
                    exec.validate()
                }
            }
        )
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
        accept(
            object : Visitor<Int> {
                override fun visitTcpPort(tcpPort: TcpPortProbe) = tcpPort.validity()

                override fun visitExec(exec: ExecProbe) = exec.validity()

                override fun unknown(json: JsonValue?) = 0
            }
        )

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ReadinessProbe && tcpPort == other.tcpPort && exec == other.exec
    }

    override fun hashCode(): Int = Objects.hash(tcpPort, exec)

    override fun toString(): String =
        when {
            tcpPort != null -> "ReadinessProbe{tcpPort=$tcpPort}"
            exec != null -> "ReadinessProbe{exec=$exec}"
            _json != null -> "ReadinessProbe{_unknown=$_json}"
            else -> throw IllegalStateException("Invalid ReadinessProbe")
        }

    companion object {

        @JvmStatic fun ofTcpPort(tcpPort: TcpPortProbe) = ReadinessProbe(tcpPort = tcpPort)

        @JvmStatic fun ofExec(exec: ExecProbe) = ReadinessProbe(exec = exec)
    }

    /**
     * An interface that defines how to map each variant of [ReadinessProbe] to a value of type [T].
     */
    interface Visitor<out T> {

        fun visitTcpPort(tcpPort: TcpPortProbe): T

        fun visitExec(exec: ExecProbe): T

        /**
         * Maps an unknown variant of [ReadinessProbe] to a value of type [T].
         *
         * An instance of [ReadinessProbe] can contain an unknown variant if it was deserialized
         * from data that doesn't match any known variant. For example, if the SDK is on an older
         * version than the API, then the API may respond with new variants that the SDK is unaware
         * of.
         *
         * @throws TelnyxInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw TelnyxInvalidDataException("Unknown ReadinessProbe: $json")
        }
    }

    internal class Deserializer : BaseDeserializer<ReadinessProbe>(ReadinessProbe::class) {

        override fun ObjectCodec.deserialize(node: JsonNode): ReadinessProbe {
            val json = JsonValue.fromJsonNode(node)

            val bestMatches =
                sequenceOf(
                        tryDeserialize(node, jacksonTypeRef<TcpPortProbe>())?.let {
                            ReadinessProbe(tcpPort = it, _json = json)
                        },
                        tryDeserialize(node, jacksonTypeRef<ExecProbe>())?.let {
                            ReadinessProbe(exec = it, _json = json)
                        },
                    )
                    .filterNotNull()
                    .allMaxBy { it.validity() }
                    .toList()
            return when (bestMatches.size) {
                // This can happen if what we're deserializing is completely incompatible with all
                // the possible variants (e.g. deserializing from boolean).
                0 -> ReadinessProbe(_json = json)
                1 -> bestMatches.single()
                // If there's more than one match with the highest validity, then use the first
                // completely valid match, or simply the first match if none are completely valid.
                else -> bestMatches.firstOrNull { it.isValid() } ?: bestMatches.first()
            }
        }
    }

    internal class Serializer : BaseSerializer<ReadinessProbe>(ReadinessProbe::class) {

        override fun serialize(
            value: ReadinessProbe,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.tcpPort != null -> generator.writeObject(value.tcpPort)
                value.exec != null -> generator.writeObject(value.exec)
                value._json != null -> generator.writeObject(value._json)
                else -> throw IllegalStateException("Invalid ReadinessProbe")
            }
        }
    }

    class TcpPortProbe
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val tcpPort: JsonField<Long>,
        private val exec: JsonField<Void>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("tcp_port") @ExcludeMissing tcpPort: JsonField<Long> = JsonMissing.of(),
            @JsonProperty("exec") @ExcludeMissing exec: JsonField<Void> = JsonMissing.of(),
        ) : this(tcpPort, exec, mutableMapOf())

        /**
         * Ready once this port accepts connections inside the sandbox.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun tcpPort(): Long = tcpPort.getRequired("tcp_port")

        /**
         * Not set for a TCP port probe.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun exec(): Optional<Void> = exec.getOptional("exec")

        /**
         * Returns the raw JSON value of [tcpPort].
         *
         * Unlike [tcpPort], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("tcp_port") @ExcludeMissing fun _tcpPort(): JsonField<Long> = tcpPort

        /**
         * Returns the raw JSON value of [exec].
         *
         * Unlike [exec], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("exec") @ExcludeMissing fun _exec(): JsonField<Void> = exec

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
             * Returns a mutable builder for constructing an instance of [TcpPortProbe].
             *
             * The following fields are required:
             * ```java
             * .tcpPort()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [TcpPortProbe]. */
        class Builder internal constructor() {

            private var tcpPort: JsonField<Long>? = null
            private var exec: JsonField<Void> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(tcpPortProbe: TcpPortProbe) = apply {
                tcpPort = tcpPortProbe.tcpPort
                exec = tcpPortProbe.exec
                additionalProperties = tcpPortProbe.additionalProperties.toMutableMap()
            }

            /** Ready once this port accepts connections inside the sandbox. */
            fun tcpPort(tcpPort: Long) = tcpPort(JsonField.of(tcpPort))

            /**
             * Sets [Builder.tcpPort] to an arbitrary JSON value.
             *
             * You should usually call [Builder.tcpPort] with a well-typed [Long] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun tcpPort(tcpPort: JsonField<Long>) = apply { this.tcpPort = tcpPort }

            /** Not set for a TCP port probe. */
            fun exec(exec: Void?) = exec(JsonField.ofNullable(exec))

            /** Alias for calling [Builder.exec] with `exec.orElse(null)`. */
            fun exec(exec: Optional<Void>) = exec(exec.getOrNull())

            /**
             * Sets [Builder.exec] to an arbitrary JSON value.
             *
             * You should usually call [Builder.exec] with a well-typed [Void] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun exec(exec: JsonField<Void>) = apply { this.exec = exec }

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
             * Returns an immutable instance of [TcpPortProbe].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .tcpPort()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): TcpPortProbe =
                TcpPortProbe(
                    checkRequired("tcpPort", tcpPort),
                    exec,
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
        fun validate(): TcpPortProbe = apply {
            if (validated) {
                return@apply
            }

            tcpPort()
            exec()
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
            (if (tcpPort.asKnown().isPresent) 1 else 0) + (if (exec.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is TcpPortProbe &&
                tcpPort == other.tcpPort &&
                exec == other.exec &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(tcpPort, exec, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "TcpPortProbe{tcpPort=$tcpPort, exec=$exec, additionalProperties=$additionalProperties}"
    }

    class ExecProbe
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val exec: JsonField<List<String>>,
        private val tcpPort: JsonField<Void>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("exec") @ExcludeMissing exec: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("tcp_port") @ExcludeMissing tcpPort: JsonField<Void> = JsonMissing.of(),
        ) : this(exec, tcpPort, mutableMapOf())

        /**
         * Ready once this command (argv) exits with 0.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun exec(): List<String> = exec.getRequired("exec")

        /**
         * Not set for an exec probe.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun tcpPort(): Optional<Void> = tcpPort.getOptional("tcp_port")

        /**
         * Returns the raw JSON value of [exec].
         *
         * Unlike [exec], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("exec") @ExcludeMissing fun _exec(): JsonField<List<String>> = exec

        /**
         * Returns the raw JSON value of [tcpPort].
         *
         * Unlike [tcpPort], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("tcp_port") @ExcludeMissing fun _tcpPort(): JsonField<Void> = tcpPort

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
             * Returns a mutable builder for constructing an instance of [ExecProbe].
             *
             * The following fields are required:
             * ```java
             * .exec()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [ExecProbe]. */
        class Builder internal constructor() {

            private var exec: JsonField<MutableList<String>>? = null
            private var tcpPort: JsonField<Void> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(execProbe: ExecProbe) = apply {
                exec = execProbe.exec.map { it.toMutableList() }
                tcpPort = execProbe.tcpPort
                additionalProperties = execProbe.additionalProperties.toMutableMap()
            }

            /** Ready once this command (argv) exits with 0. */
            fun exec(exec: List<String>) = exec(JsonField.of(exec))

            /**
             * Sets [Builder.exec] to an arbitrary JSON value.
             *
             * You should usually call [Builder.exec] with a well-typed `List<String>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun exec(exec: JsonField<List<String>>) = apply {
                this.exec = exec.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [Builder.exec].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addExec(exec: String) = apply {
                this.exec =
                    (this.exec ?: JsonField.of(mutableListOf())).also {
                        checkKnown("exec", it).add(exec)
                    }
            }

            /** Not set for an exec probe. */
            fun tcpPort(tcpPort: Void?) = tcpPort(JsonField.ofNullable(tcpPort))

            /** Alias for calling [Builder.tcpPort] with `tcpPort.orElse(null)`. */
            fun tcpPort(tcpPort: Optional<Void>) = tcpPort(tcpPort.getOrNull())

            /**
             * Sets [Builder.tcpPort] to an arbitrary JSON value.
             *
             * You should usually call [Builder.tcpPort] with a well-typed [Void] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun tcpPort(tcpPort: JsonField<Void>) = apply { this.tcpPort = tcpPort }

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
             * Returns an immutable instance of [ExecProbe].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .exec()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): ExecProbe =
                ExecProbe(
                    checkRequired("exec", exec).map { it.toImmutable() },
                    tcpPort,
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
        fun validate(): ExecProbe = apply {
            if (validated) {
                return@apply
            }

            exec()
            tcpPort()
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
            (exec.asKnown().getOrNull()?.size ?: 0) + (if (tcpPort.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is ExecProbe &&
                exec == other.exec &&
                tcpPort == other.tcpPort &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(exec, tcpPort, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "ExecProbe{exec=$exec, tcpPort=$tcpPort, additionalProperties=$additionalProperties}"
    }
}
