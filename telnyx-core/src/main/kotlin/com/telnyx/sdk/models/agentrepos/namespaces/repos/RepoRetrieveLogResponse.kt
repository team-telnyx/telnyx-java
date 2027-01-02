// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentrepos.namespaces.repos

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.telnyx.sdk.core.ExcludeMissing
import com.telnyx.sdk.core.JsonField
import com.telnyx.sdk.core.JsonMissing
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.checkKnown
import com.telnyx.sdk.core.checkRequired
import com.telnyx.sdk.core.toImmutable
import com.telnyx.sdk.errors.TelnyxInvalidDataException
import com.telnyx.sdk.models.agentrepos.Envelope
import com.telnyx.sdk.models.ai.assistants.tests.testsuites.runs.Meta
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class RepoRetrieveLogResponse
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
     * MyClass myObject = repoRetrieveLogResponse.data().convert(MyClass.class);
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
         * Returns a mutable builder for constructing an instance of [RepoRetrieveLogResponse].
         *
         * The following fields are required:
         * ```java
         * .data()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [RepoRetrieveLogResponse]. */
    class Builder internal constructor() {

        private var data: JsonValue? = null
        private var meta: JsonField<Meta> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(repoRetrieveLogResponse: RepoRetrieveLogResponse) = apply {
            data = repoRetrieveLogResponse.data
            meta = repoRetrieveLogResponse.meta
            additionalProperties = repoRetrieveLogResponse.additionalProperties.toMutableMap()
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
         * Returns an immutable instance of [RepoRetrieveLogResponse].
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
        fun build(): RepoRetrieveLogResponse =
            RepoRetrieveLogResponse(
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
    fun validate(): RepoRetrieveLogResponse = apply {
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
        private val authorEmail: JsonField<String>,
        private val authorName: JsonField<String>,
        private val authoredAt: JsonField<OffsetDateTime>,
        private val committedAt: JsonField<OffsetDateTime>,
        private val committerEmail: JsonField<String>,
        private val committerName: JsonField<String>,
        private val hash: JsonField<String>,
        private val message: JsonField<String>,
        private val parents: JsonField<List<String>>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("author_email")
            @ExcludeMissing
            authorEmail: JsonField<String> = JsonMissing.of(),
            @JsonProperty("author_name")
            @ExcludeMissing
            authorName: JsonField<String> = JsonMissing.of(),
            @JsonProperty("authored_at")
            @ExcludeMissing
            authoredAt: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("committed_at")
            @ExcludeMissing
            committedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
            @JsonProperty("committer_email")
            @ExcludeMissing
            committerEmail: JsonField<String> = JsonMissing.of(),
            @JsonProperty("committer_name")
            @ExcludeMissing
            committerName: JsonField<String> = JsonMissing.of(),
            @JsonProperty("hash") @ExcludeMissing hash: JsonField<String> = JsonMissing.of(),
            @JsonProperty("message") @ExcludeMissing message: JsonField<String> = JsonMissing.of(),
            @JsonProperty("parents")
            @ExcludeMissing
            parents: JsonField<List<String>> = JsonMissing.of(),
        ) : this(
            authorEmail,
            authorName,
            authoredAt,
            committedAt,
            committerEmail,
            committerName,
            hash,
            message,
            parents,
            mutableMapOf(),
        )

        /**
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun authorEmail(): Optional<String> = authorEmail.getOptional("author_email")

        /**
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun authorName(): Optional<String> = authorName.getOptional("author_name")

        /**
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun authoredAt(): Optional<OffsetDateTime> = authoredAt.getOptional("authored_at")

        /**
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun committedAt(): Optional<OffsetDateTime> = committedAt.getOptional("committed_at")

        /**
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun committerEmail(): Optional<String> = committerEmail.getOptional("committer_email")

        /**
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun committerName(): Optional<String> = committerName.getOptional("committer_name")

        /**
         * the 40 hex hash of the commit
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun hash(): Optional<String> = hash.getOptional("hash")

        /**
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun message(): Optional<String> = message.getOptional("message")

        /**
         * the hashes of the commit's parents, first parent first
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun parents(): Optional<List<String>> = parents.getOptional("parents")

        /**
         * Returns the raw JSON value of [authorEmail].
         *
         * Unlike [authorEmail], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("author_email")
        @ExcludeMissing
        fun _authorEmail(): JsonField<String> = authorEmail

        /**
         * Returns the raw JSON value of [authorName].
         *
         * Unlike [authorName], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("author_name")
        @ExcludeMissing
        fun _authorName(): JsonField<String> = authorName

        /**
         * Returns the raw JSON value of [authoredAt].
         *
         * Unlike [authoredAt], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("authored_at")
        @ExcludeMissing
        fun _authoredAt(): JsonField<OffsetDateTime> = authoredAt

        /**
         * Returns the raw JSON value of [committedAt].
         *
         * Unlike [committedAt], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("committed_at")
        @ExcludeMissing
        fun _committedAt(): JsonField<OffsetDateTime> = committedAt

        /**
         * Returns the raw JSON value of [committerEmail].
         *
         * Unlike [committerEmail], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("committer_email")
        @ExcludeMissing
        fun _committerEmail(): JsonField<String> = committerEmail

        /**
         * Returns the raw JSON value of [committerName].
         *
         * Unlike [committerName], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("committer_name")
        @ExcludeMissing
        fun _committerName(): JsonField<String> = committerName

        /**
         * Returns the raw JSON value of [hash].
         *
         * Unlike [hash], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("hash") @ExcludeMissing fun _hash(): JsonField<String> = hash

        /**
         * Returns the raw JSON value of [message].
         *
         * Unlike [message], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("message") @ExcludeMissing fun _message(): JsonField<String> = message

        /**
         * Returns the raw JSON value of [parents].
         *
         * Unlike [parents], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("parents") @ExcludeMissing fun _parents(): JsonField<List<String>> = parents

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

            private var authorEmail: JsonField<String> = JsonMissing.of()
            private var authorName: JsonField<String> = JsonMissing.of()
            private var authoredAt: JsonField<OffsetDateTime> = JsonMissing.of()
            private var committedAt: JsonField<OffsetDateTime> = JsonMissing.of()
            private var committerEmail: JsonField<String> = JsonMissing.of()
            private var committerName: JsonField<String> = JsonMissing.of()
            private var hash: JsonField<String> = JsonMissing.of()
            private var message: JsonField<String> = JsonMissing.of()
            private var parents: JsonField<MutableList<String>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(data: Data) = apply {
                authorEmail = data.authorEmail
                authorName = data.authorName
                authoredAt = data.authoredAt
                committedAt = data.committedAt
                committerEmail = data.committerEmail
                committerName = data.committerName
                hash = data.hash
                message = data.message
                parents = data.parents.map { it.toMutableList() }
                additionalProperties = data.additionalProperties.toMutableMap()
            }

            fun authorEmail(authorEmail: String) = authorEmail(JsonField.of(authorEmail))

            /**
             * Sets [Builder.authorEmail] to an arbitrary JSON value.
             *
             * You should usually call [Builder.authorEmail] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun authorEmail(authorEmail: JsonField<String>) = apply {
                this.authorEmail = authorEmail
            }

            fun authorName(authorName: String) = authorName(JsonField.of(authorName))

            /**
             * Sets [Builder.authorName] to an arbitrary JSON value.
             *
             * You should usually call [Builder.authorName] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun authorName(authorName: JsonField<String>) = apply { this.authorName = authorName }

            fun authoredAt(authoredAt: OffsetDateTime) = authoredAt(JsonField.of(authoredAt))

            /**
             * Sets [Builder.authoredAt] to an arbitrary JSON value.
             *
             * You should usually call [Builder.authoredAt] with a well-typed [OffsetDateTime] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun authoredAt(authoredAt: JsonField<OffsetDateTime>) = apply {
                this.authoredAt = authoredAt
            }

            fun committedAt(committedAt: OffsetDateTime) = committedAt(JsonField.of(committedAt))

            /**
             * Sets [Builder.committedAt] to an arbitrary JSON value.
             *
             * You should usually call [Builder.committedAt] with a well-typed [OffsetDateTime]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun committedAt(committedAt: JsonField<OffsetDateTime>) = apply {
                this.committedAt = committedAt
            }

            fun committerEmail(committerEmail: String) =
                committerEmail(JsonField.of(committerEmail))

            /**
             * Sets [Builder.committerEmail] to an arbitrary JSON value.
             *
             * You should usually call [Builder.committerEmail] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun committerEmail(committerEmail: JsonField<String>) = apply {
                this.committerEmail = committerEmail
            }

            fun committerName(committerName: String) = committerName(JsonField.of(committerName))

            /**
             * Sets [Builder.committerName] to an arbitrary JSON value.
             *
             * You should usually call [Builder.committerName] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun committerName(committerName: JsonField<String>) = apply {
                this.committerName = committerName
            }

            /** the 40 hex hash of the commit */
            fun hash(hash: String) = hash(JsonField.of(hash))

            /**
             * Sets [Builder.hash] to an arbitrary JSON value.
             *
             * You should usually call [Builder.hash] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun hash(hash: JsonField<String>) = apply { this.hash = hash }

            fun message(message: String) = message(JsonField.of(message))

            /**
             * Sets [Builder.message] to an arbitrary JSON value.
             *
             * You should usually call [Builder.message] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun message(message: JsonField<String>) = apply { this.message = message }

            /** the hashes of the commit's parents, first parent first */
            fun parents(parents: List<String>) = parents(JsonField.of(parents))

            /**
             * Sets [Builder.parents] to an arbitrary JSON value.
             *
             * You should usually call [Builder.parents] with a well-typed `List<String>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun parents(parents: JsonField<List<String>>) = apply {
                this.parents = parents.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [parents].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addParent(parent: String) = apply {
                parents =
                    (parents ?: JsonField.of(mutableListOf())).also {
                        checkKnown("parents", it).add(parent)
                    }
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
             * Returns an immutable instance of [Data].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Data =
                Data(
                    authorEmail,
                    authorName,
                    authoredAt,
                    committedAt,
                    committerEmail,
                    committerName,
                    hash,
                    message,
                    (parents ?: JsonMissing.of()).map { it.toImmutable() },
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
        fun validate(): Data = apply {
            if (validated) {
                return@apply
            }

            authorEmail()
            authorName()
            authoredAt()
            committedAt()
            committerEmail()
            committerName()
            hash()
            message()
            parents()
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
            (if (authorEmail.asKnown().isPresent) 1 else 0) +
                (if (authorName.asKnown().isPresent) 1 else 0) +
                (if (authoredAt.asKnown().isPresent) 1 else 0) +
                (if (committedAt.asKnown().isPresent) 1 else 0) +
                (if (committerEmail.asKnown().isPresent) 1 else 0) +
                (if (committerName.asKnown().isPresent) 1 else 0) +
                (if (hash.asKnown().isPresent) 1 else 0) +
                (if (message.asKnown().isPresent) 1 else 0) +
                (parents.asKnown().getOrNull()?.size ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Data &&
                authorEmail == other.authorEmail &&
                authorName == other.authorName &&
                authoredAt == other.authoredAt &&
                committedAt == other.committedAt &&
                committerEmail == other.committerEmail &&
                committerName == other.committerName &&
                hash == other.hash &&
                message == other.message &&
                parents == other.parents &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                authorEmail,
                authorName,
                authoredAt,
                committedAt,
                committerEmail,
                committerName,
                hash,
                message,
                parents,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Data{authorEmail=$authorEmail, authorName=$authorName, authoredAt=$authoredAt, committedAt=$committedAt, committerEmail=$committerEmail, committerName=$committerName, hash=$hash, message=$message, parents=$parents, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is RepoRetrieveLogResponse &&
            data == other.data &&
            meta == other.meta &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(data, meta, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "RepoRetrieveLogResponse{data=$data, meta=$meta, additionalProperties=$additionalProperties}"
}
