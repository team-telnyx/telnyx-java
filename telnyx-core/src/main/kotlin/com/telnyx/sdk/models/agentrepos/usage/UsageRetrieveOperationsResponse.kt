// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentrepos.usage

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.telnyx.sdk.core.ExcludeMissing
import com.telnyx.sdk.core.JsonField
import com.telnyx.sdk.core.JsonMissing
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.errors.TelnyxInvalidDataException
import com.telnyx.sdk.models.agentrepos.Envelope
import com.telnyx.sdk.models.ai.assistants.tests.testsuites.runs.Meta
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class UsageRetrieveOperationsResponse
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val data: JsonValue,
    private val meta: JsonField<Meta>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("data") @ExcludeMissing data: JsonValue = JsonMissing.of(),
        @JsonProperty("meta") @ExcludeMissing meta: JsonField<Meta> = JsonMissing.of(),
    ) : this(data, meta, mutableMapOf())

    fun toEnvelope(): Envelope = Envelope.builder().data(data).meta(meta).build()

    /**
     * This arbitrary value can be deserialized into a custom type using the `convert` method:
     * ```java
     * MyClass myObject = usageRetrieveOperationsResponse.data().convert(MyClass.class);
     * ```
     */
    @JsonProperty("data") @ExcludeMissing fun _data(): JsonValue = data

    /**
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun meta(): Optional<Meta> = meta.getOptional("meta")

    /**
     * Returns the raw JSON value of [meta].
     *
     * Unlike [meta], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("meta") @ExcludeMissing fun _meta(): JsonField<Meta> = meta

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
         * Returns a mutable builder for constructing an instance of
         * [UsageRetrieveOperationsResponse].
         *
         * The following fields are required:
         * ```java
         * .data()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [UsageRetrieveOperationsResponse]. */
    class Builder internal constructor() {

        private var data: JsonValue? = null
        private var meta: JsonField<Meta> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(usageRetrieveOperationsResponse: UsageRetrieveOperationsResponse) =
            apply {
                data = usageRetrieveOperationsResponse.data
                meta = usageRetrieveOperationsResponse.meta
                additionalProperties =
                    usageRetrieveOperationsResponse.additionalProperties.toMutableMap()
            }

        fun data(data: JsonValue) = apply { this.data = data }

        fun meta(meta: Meta) = meta(JsonField.of(meta))

        /**
         * Sets [Builder.meta] to an arbitrary JSON value.
         *
         * You should usually call [Builder.meta] with a well-typed [Meta] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun meta(meta: JsonField<Meta>) = apply { this.meta = meta }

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
         * Returns an immutable instance of [UsageRetrieveOperationsResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .data()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): UsageRetrieveOperationsResponse =
            UsageRetrieveOperationsResponse(
                checkRequired("data", data),
                meta,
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
    fun validate(): UsageRetrieveOperationsResponse = apply {
        if (validated) {
            return@apply
        }

        meta().ifPresent { it.validate() }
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
    @JvmSynthetic internal fun validity(): Int = (meta.asKnown().getOrNull()?.validity() ?: 0)

    class Data
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val from: JsonField<OffsetDateTime>,
        private val operations: JsonField<Operations>,
        private val to: JsonField<OffsetDateTime>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("from")
            @ExcludeMissing
            from: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("operations")
            @ExcludeMissing
            operations: JsonField<Operations> = JsonMissing.of(),
            @JsonProperty("to") @ExcludeMissing to: JsonField<OffsetDateTime> = JsonMissing.of(),
        ) : this(from, operations, to, mutableMapOf())

        /**
         * The start of the range that was answered, as the query asked or as the default filled it
         * in.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun from(): Optional<OffsetDateTime> = from.getOptional("from")

        /**
         * One count per billable operation kind.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun operations(): Optional<Operations> = operations.getOptional("operations")

        /**
         * The end of the range that was answered.
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun to(): Optional<OffsetDateTime> = to.getOptional("to")

        /**
         * Returns the raw JSON value of [from].
         *
         * Unlike [from], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("from") @ExcludeMissing fun _from(): JsonField<OffsetDateTime> = from

        /**
         * Returns the raw JSON value of [operations].
         *
         * Unlike [operations], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("operations")
        @ExcludeMissing
        fun _operations(): JsonField<Operations> = operations

        /**
         * Returns the raw JSON value of [to].
         *
         * Unlike [to], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("to") @ExcludeMissing fun _to(): JsonField<OffsetDateTime> = to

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

            /** Returns a mutable builder for constructing an instance of [Data]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Data]. */
        class Builder internal constructor() {

            private var from: JsonField<OffsetDateTime> = JsonMissing.of()
            private var operations: JsonField<Operations> = JsonMissing.of()
            private var to: JsonField<OffsetDateTime> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(data: Data) = apply {
                from = data.from
                operations = data.operations
                to = data.to
                additionalProperties = data.additionalProperties.toMutableMap()
            }

            /**
             * The start of the range that was answered, as the query asked or as the default filled
             * it in.
             */
            fun from(from: OffsetDateTime) = from(JsonField.of(from))

            /**
             * Sets [Builder.from] to an arbitrary JSON value.
             *
             * You should usually call [Builder.from] with a well-typed [OffsetDateTime] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun from(from: JsonField<OffsetDateTime>) = apply { this.from = from }

            /** One count per billable operation kind. */
            fun operations(operations: Operations) = operations(JsonField.of(operations))

            /**
             * Sets [Builder.operations] to an arbitrary JSON value.
             *
             * You should usually call [Builder.operations] with a well-typed [Operations] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun operations(operations: JsonField<Operations>) = apply {
                this.operations = operations
            }

            /** The end of the range that was answered. */
            fun to(to: OffsetDateTime) = to(JsonField.of(to))

            /**
             * Sets [Builder.to] to an arbitrary JSON value.
             *
             * You should usually call [Builder.to] with a well-typed [OffsetDateTime] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun to(to: JsonField<OffsetDateTime>) = apply { this.to = to }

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
             * Returns an immutable instance of [Data].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Data = Data(from, operations, to, additionalProperties.toMutableMap())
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
        fun validate(): Data = apply {
            if (validated) {
                return@apply
            }

            from()
            operations().ifPresent { it.validate() }
            to()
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
            (if (from.asKnown().isPresent) 1 else 0) +
                (operations.asKnown().getOrNull()?.validity() ?: 0) +
                (if (to.asKnown().isPresent) 1 else 0)

        /** One count per billable operation kind. */
        class Operations
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val token: JsonField<Long>,
            private val clone: JsonField<Long>,
            private val create: JsonField<Long>,
            private val delete: JsonField<Long>,
            private val fetch: JsonField<Long>,
            private val fork: JsonField<Long>,
            private val import_: JsonField<Long>,
            private val push: JsonField<Long>,
            private val read: JsonField<Long>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("token") @ExcludeMissing token: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("clone") @ExcludeMissing clone: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("create") @ExcludeMissing create: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("delete") @ExcludeMissing delete: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("fetch") @ExcludeMissing fetch: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("fork") @ExcludeMissing fork: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("import") @ExcludeMissing import_: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("push") @ExcludeMissing push: JsonField<Long> = JsonMissing.of(),
                @JsonProperty("read") @ExcludeMissing read: JsonField<Long> = JsonMissing.of(),
            ) : this(token, clone, create, delete, fetch, fork, import_, push, read, mutableMapOf())

            /**
             * How often a token operation was counted in the range.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun token(): Optional<Long> = token.getOptional("token")

            /**
             * How often a repository was cloned in the range.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun clone(): Optional<Long> = clone.getOptional("clone")

            /**
             * How often a repository was created in the range.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun create(): Optional<Long> = create.getOptional("create")

            /**
             * How often a repository was deleted in the range.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun delete(): Optional<Long> = delete.getOptional("delete")

            /**
             * How often objects were fetched in the range.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun fetch(): Optional<Long> = fetch.getOptional("fetch")

            /**
             * How often a repository was forked in the range.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun fork(): Optional<Long> = fork.getOptional("fork")

            /**
             * How often an import ran in the range.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun import_(): Optional<Long> = import_.getOptional("import")

            /**
             * How often a pack was pushed in the range.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun push(): Optional<Long> = push.getOptional("push")

            /**
             * How often an object was read in the range.
             *
             * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if
             *   the server responded with an unexpected value).
             */
            fun read(): Optional<Long> = read.getOptional("read")

            /**
             * Returns the raw JSON value of [token].
             *
             * Unlike [token], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("token") @ExcludeMissing fun _token(): JsonField<Long> = token

            /**
             * Returns the raw JSON value of [clone].
             *
             * Unlike [clone], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("clone") @ExcludeMissing fun _clone(): JsonField<Long> = clone

            /**
             * Returns the raw JSON value of [create].
             *
             * Unlike [create], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("create") @ExcludeMissing fun _create(): JsonField<Long> = create

            /**
             * Returns the raw JSON value of [delete].
             *
             * Unlike [delete], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("delete") @ExcludeMissing fun _delete(): JsonField<Long> = delete

            /**
             * Returns the raw JSON value of [fetch].
             *
             * Unlike [fetch], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("fetch") @ExcludeMissing fun _fetch(): JsonField<Long> = fetch

            /**
             * Returns the raw JSON value of [fork].
             *
             * Unlike [fork], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("fork") @ExcludeMissing fun _fork(): JsonField<Long> = fork

            /**
             * Returns the raw JSON value of [import_].
             *
             * Unlike [import_], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("import") @ExcludeMissing fun _import_(): JsonField<Long> = import_

            /**
             * Returns the raw JSON value of [push].
             *
             * Unlike [push], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("push") @ExcludeMissing fun _push(): JsonField<Long> = push

            /**
             * Returns the raw JSON value of [read].
             *
             * Unlike [read], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("read") @ExcludeMissing fun _read(): JsonField<Long> = read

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

                /** Returns a mutable builder for constructing an instance of [Operations]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Operations]. */
            class Builder internal constructor() {

                private var token: JsonField<Long> = JsonMissing.of()
                private var clone: JsonField<Long> = JsonMissing.of()
                private var create: JsonField<Long> = JsonMissing.of()
                private var delete: JsonField<Long> = JsonMissing.of()
                private var fetch: JsonField<Long> = JsonMissing.of()
                private var fork: JsonField<Long> = JsonMissing.of()
                private var import_: JsonField<Long> = JsonMissing.of()
                private var push: JsonField<Long> = JsonMissing.of()
                private var read: JsonField<Long> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(operations: Operations) = apply {
                    token = operations.token
                    clone = operations.clone
                    create = operations.create
                    delete = operations.delete
                    fetch = operations.fetch
                    fork = operations.fork
                    import_ = operations.import_
                    push = operations.push
                    read = operations.read
                    additionalProperties = operations.additionalProperties.toMutableMap()
                }

                /** How often a token operation was counted in the range. */
                fun token(token: Long) = token(JsonField.of(token))

                /**
                 * Sets [Builder.token] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.token] with a well-typed [Long] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun token(token: JsonField<Long>) = apply { this.token = token }

                /** How often a repository was cloned in the range. */
                fun clone(clone: Long) = clone(JsonField.of(clone))

                /**
                 * Sets [Builder.clone] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.clone] with a well-typed [Long] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun clone(clone: JsonField<Long>) = apply { this.clone = clone }

                /** How often a repository was created in the range. */
                fun create(create: Long) = create(JsonField.of(create))

                /**
                 * Sets [Builder.create] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.create] with a well-typed [Long] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun create(create: JsonField<Long>) = apply { this.create = create }

                /** How often a repository was deleted in the range. */
                fun delete(delete: Long) = delete(JsonField.of(delete))

                /**
                 * Sets [Builder.delete] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.delete] with a well-typed [Long] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun delete(delete: JsonField<Long>) = apply { this.delete = delete }

                /** How often objects were fetched in the range. */
                fun fetch(fetch: Long) = fetch(JsonField.of(fetch))

                /**
                 * Sets [Builder.fetch] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.fetch] with a well-typed [Long] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun fetch(fetch: JsonField<Long>) = apply { this.fetch = fetch }

                /** How often a repository was forked in the range. */
                fun fork(fork: Long) = fork(JsonField.of(fork))

                /**
                 * Sets [Builder.fork] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.fork] with a well-typed [Long] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun fork(fork: JsonField<Long>) = apply { this.fork = fork }

                /** How often an import ran in the range. */
                fun import_(import_: Long) = import_(JsonField.of(import_))

                /**
                 * Sets [Builder.import_] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.import_] with a well-typed [Long] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun import_(import_: JsonField<Long>) = apply { this.import_ = import_ }

                /** How often a pack was pushed in the range. */
                fun push(push: Long) = push(JsonField.of(push))

                /**
                 * Sets [Builder.push] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.push] with a well-typed [Long] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun push(push: JsonField<Long>) = apply { this.push = push }

                /** How often an object was read in the range. */
                fun read(read: Long) = read(JsonField.of(read))

                /**
                 * Sets [Builder.read] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.read] with a well-typed [Long] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun read(read: JsonField<Long>) = apply { this.read = read }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [Operations].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): Operations =
                    Operations(
                        token,
                        clone,
                        create,
                        delete,
                        fetch,
                        fork,
                        import_,
                        push,
                        read,
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws TelnyxInvalidDataException if any value type in this object doesn't match its
             *   expected type.
             */
            fun validate(): Operations = apply {
                if (validated) {
                    return@apply
                }

                token()
                clone()
                create()
                delete()
                fetch()
                fork()
                import_()
                push()
                read()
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
                (if (token.asKnown().isPresent) 1 else 0) +
                    (if (clone.asKnown().isPresent) 1 else 0) +
                    (if (create.asKnown().isPresent) 1 else 0) +
                    (if (delete.asKnown().isPresent) 1 else 0) +
                    (if (fetch.asKnown().isPresent) 1 else 0) +
                    (if (fork.asKnown().isPresent) 1 else 0) +
                    (if (import_.asKnown().isPresent) 1 else 0) +
                    (if (push.asKnown().isPresent) 1 else 0) +
                    (if (read.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Operations &&
                    token == other.token &&
                    clone == other.clone &&
                    create == other.create &&
                    delete == other.delete &&
                    fetch == other.fetch &&
                    fork == other.fork &&
                    import_ == other.import_ &&
                    push == other.push &&
                    read == other.read &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    token,
                    clone,
                    create,
                    delete,
                    fetch,
                    fork,
                    import_,
                    push,
                    read,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Operations{token=$token, clone=$clone, create=$create, delete=$delete, fetch=$fetch, fork=$fork, import_=$import_, push=$push, read=$read, additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Data &&
                from == other.from &&
                operations == other.operations &&
                to == other.to &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(from, operations, to, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Data{from=$from, operations=$operations, to=$to, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is UsageRetrieveOperationsResponse &&
            data == other.data &&
            meta == other.meta &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(data, meta, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "UsageRetrieveOperationsResponse{data=$data, meta=$meta, additionalProperties=$additionalProperties}"
}
