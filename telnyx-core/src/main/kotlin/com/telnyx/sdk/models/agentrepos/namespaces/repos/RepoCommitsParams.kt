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
 * Writes one commit on a branch for callers that have no git client. The branch's current head is
 * the commit's parent; a branch that does not exist yet is created. Like a push, the object files
 * go first and the manifest is swapped second.
 */
class RepoCommitsParams
private constructor(
    private val namespace: String,
    private val name: String?,
    private val body: Body,
    private val additionalHeaders: com.telnyx.sdk.core.http.Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun namespace(): String = namespace

    fun name(): Optional<String> = Optional.ofNullable(name)

    /**
     * the identity the commit names as its author and committer
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun author(): Author = body.author()

    /**
     * the branch to commit on; created when it does not exist
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun branch(): String = body.branch()

    /**
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun changes(): List<Change> = body.changes()

    /**
     * the commit message; required
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun message(): String = body.message()

    /**
     * when set, the commit is written only when the branch is at this hash; a stale value is 409
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun expectedHead(): Optional<String> = body.expectedHead()

    /**
     * Returns the raw JSON value of [author].
     *
     * Unlike [author], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _author(): JsonField<Author> = body._author()

    /**
     * Returns the raw JSON value of [branch].
     *
     * Unlike [branch], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _branch(): JsonField<String> = body._branch()

    /**
     * Returns the raw JSON value of [changes].
     *
     * Unlike [changes], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _changes(): JsonField<List<Change>> = body._changes()

    /**
     * Returns the raw JSON value of [message].
     *
     * Unlike [message], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _message(): JsonField<String> = body._message()

    /**
     * Returns the raw JSON value of [expectedHead].
     *
     * Unlike [expectedHead], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _expectedHead(): JsonField<String> = body._expectedHead()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): com.telnyx.sdk.core.http.Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [RepoCommitsParams].
         *
         * The following fields are required:
         * ```java
         * .namespace()
         * .author()
         * .branch()
         * .changes()
         * .message()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [RepoCommitsParams]. */
    class Builder internal constructor() {

        private var namespace: String? = null
        private var name: String? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: com.telnyx.sdk.core.http.Headers.Builder =
            com.telnyx.sdk.core.http.Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(repoCommitsParams: RepoCommitsParams) = apply {
            namespace = repoCommitsParams.namespace
            name = repoCommitsParams.name
            body = repoCommitsParams.body.toBuilder()
            additionalHeaders = repoCommitsParams.additionalHeaders.toBuilder()
            additionalQueryParams = repoCommitsParams.additionalQueryParams.toBuilder()
        }

        fun namespace(namespace: String) = apply { this.namespace = namespace }

        fun name(name: String?) = apply { this.name = name }

        /** Alias for calling [Builder.name] with `name.orElse(null)`. */
        fun name(name: Optional<String>) = name(name.getOrNull())

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [author]
         * - [branch]
         * - [changes]
         * - [message]
         * - [expectedHead]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        /** the identity the commit names as its author and committer */
        fun author(author: Author) = apply { body.author(author) }

        /**
         * Sets [Builder.author] to an arbitrary JSON value.
         *
         * You should usually call [Builder.author] with a well-typed [Author] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun author(author: JsonField<Author>) = apply { body.author(author) }

        /** the branch to commit on; created when it does not exist */
        fun branch(branch: String) = apply { body.branch(branch) }

        /**
         * Sets [Builder.branch] to an arbitrary JSON value.
         *
         * You should usually call [Builder.branch] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun branch(branch: JsonField<String>) = apply { body.branch(branch) }

        fun changes(changes: List<Change>) = apply { body.changes(changes) }

        /**
         * Sets [Builder.changes] to an arbitrary JSON value.
         *
         * You should usually call [Builder.changes] with a well-typed `List<Change>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun changes(changes: JsonField<List<Change>>) = apply { body.changes(changes) }

        /**
         * Adds a single [Change] to [changes].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addChange(change: Change) = apply { body.addChange(change) }

        /** the commit message; required */
        fun message(message: String) = apply { body.message(message) }

        /**
         * Sets [Builder.message] to an arbitrary JSON value.
         *
         * You should usually call [Builder.message] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun message(message: JsonField<String>) = apply { body.message(message) }

        /**
         * when set, the commit is written only when the branch is at this hash; a stale value is
         * 409
         */
        fun expectedHead(expectedHead: String) = apply { body.expectedHead(expectedHead) }

        /**
         * Sets [Builder.expectedHead] to an arbitrary JSON value.
         *
         * You should usually call [Builder.expectedHead] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun expectedHead(expectedHead: JsonField<String>) = apply {
            body.expectedHead(expectedHead)
        }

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
         * Returns an immutable instance of [RepoCommitsParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .namespace()
         * .author()
         * .branch()
         * .changes()
         * .message()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): RepoCommitsParams =
            RepoCommitsParams(
                checkRequired("namespace", namespace),
                name,
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> namespace
            1 -> name ?: ""
            else -> ""
        }

    override fun _headers(): com.telnyx.sdk.core.http.Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val author: JsonField<Author>,
        private val branch: JsonField<String>,
        private val changes: JsonField<List<Change>>,
        private val message: JsonField<String>,
        private val expectedHead: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("author") @ExcludeMissing author: JsonField<Author> = JsonMissing.of(),
            @JsonProperty("branch") @ExcludeMissing branch: JsonField<String> = JsonMissing.of(),
            @JsonProperty("changes")
            @ExcludeMissing
            changes: JsonField<List<Change>> = JsonMissing.of(),
            @JsonProperty("message") @ExcludeMissing message: JsonField<String> = JsonMissing.of(),
            @JsonProperty("expected_head")
            @ExcludeMissing
            expectedHead: JsonField<String> = JsonMissing.of(),
        ) : this(author, branch, changes, message, expectedHead, mutableMapOf())

        /**
         * the identity the commit names as its author and committer
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun author(): Author = author.getRequired("author")

        /**
         * the branch to commit on; created when it does not exist
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun branch(): String = branch.getRequired("branch")

        /**
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun changes(): List<Change> = changes.getRequired("changes")

        /**
         * the commit message; required
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun message(): String = message.getRequired("message")

        /**
         * when set, the commit is written only when the branch is at this hash; a stale value is
         * 409
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun expectedHead(): Optional<String> = expectedHead.getOptional("expected_head")

        /**
         * Returns the raw JSON value of [author].
         *
         * Unlike [author], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("author") @ExcludeMissing fun _author(): JsonField<Author> = author

        /**
         * Returns the raw JSON value of [branch].
         *
         * Unlike [branch], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("branch") @ExcludeMissing fun _branch(): JsonField<String> = branch

        /**
         * Returns the raw JSON value of [changes].
         *
         * Unlike [changes], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("changes") @ExcludeMissing fun _changes(): JsonField<List<Change>> = changes

        /**
         * Returns the raw JSON value of [message].
         *
         * Unlike [message], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("message") @ExcludeMissing fun _message(): JsonField<String> = message

        /**
         * Returns the raw JSON value of [expectedHead].
         *
         * Unlike [expectedHead], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("expected_head")
        @ExcludeMissing
        fun _expectedHead(): JsonField<String> = expectedHead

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
             * .author()
             * .branch()
             * .changes()
             * .message()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var author: JsonField<Author>? = null
            private var branch: JsonField<String>? = null
            private var changes: JsonField<MutableList<Change>>? = null
            private var message: JsonField<String>? = null
            private var expectedHead: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                author = body.author
                branch = body.branch
                changes = body.changes.map { it.toMutableList() }
                message = body.message
                expectedHead = body.expectedHead
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            /** the identity the commit names as its author and committer */
            fun author(author: Author) = author(JsonField.of(author))

            /**
             * Sets [Builder.author] to an arbitrary JSON value.
             *
             * You should usually call [Builder.author] with a well-typed [Author] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun author(author: JsonField<Author>) = apply { this.author = author }

            /** the branch to commit on; created when it does not exist */
            fun branch(branch: String) = branch(JsonField.of(branch))

            /**
             * Sets [Builder.branch] to an arbitrary JSON value.
             *
             * You should usually call [Builder.branch] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun branch(branch: JsonField<String>) = apply { this.branch = branch }

            fun changes(changes: List<Change>) = changes(JsonField.of(changes))

            /**
             * Sets [Builder.changes] to an arbitrary JSON value.
             *
             * You should usually call [Builder.changes] with a well-typed `List<Change>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun changes(changes: JsonField<List<Change>>) = apply {
                this.changes = changes.map { it.toMutableList() }
            }

            /**
             * Adds a single [Change] to [changes].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addChange(change: Change) = apply {
                changes =
                    (changes ?: JsonField.of(mutableListOf())).also {
                        checkKnown("changes", it).add(change)
                    }
            }

            /** the commit message; required */
            fun message(message: String) = message(JsonField.of(message))

            /**
             * Sets [Builder.message] to an arbitrary JSON value.
             *
             * You should usually call [Builder.message] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun message(message: JsonField<String>) = apply { this.message = message }

            /**
             * when set, the commit is written only when the branch is at this hash; a stale value
             * is 409
             */
            fun expectedHead(expectedHead: String) = expectedHead(JsonField.of(expectedHead))

            /**
             * Sets [Builder.expectedHead] to an arbitrary JSON value.
             *
             * You should usually call [Builder.expectedHead] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun expectedHead(expectedHead: JsonField<String>) = apply {
                this.expectedHead = expectedHead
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
             * Returns an immutable instance of [Body].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .author()
             * .branch()
             * .changes()
             * .message()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Body =
                Body(
                    checkRequired("author", author),
                    checkRequired("branch", branch),
                    checkRequired("changes", changes).map { it.toImmutable() },
                    checkRequired("message", message),
                    expectedHead,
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

            author().validate()
            branch()
            changes().forEach { it.validate() }
            message()
            expectedHead()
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
            (author.asKnown().getOrNull()?.validity() ?: 0) +
                (if (branch.asKnown().isPresent) 1 else 0) +
                (changes.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (if (message.asKnown().isPresent) 1 else 0) +
                (if (expectedHead.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                author == other.author &&
                branch == other.branch &&
                changes == other.changes &&
                message == other.message &&
                expectedHead == other.expectedHead &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(author, branch, changes, message, expectedHead, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{author=$author, branch=$branch, changes=$changes, message=$message, expectedHead=$expectedHead, additionalProperties=$additionalProperties}"
    }

    /** the identity the commit names as its author and committer */
    class Author
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val email: JsonField<String>,
        private val name: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("email") @ExcludeMissing email: JsonField<String> = JsonMissing.of(),
            @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
        ) : this(email, name, mutableMapOf())

        /**
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun email(): String = email.getRequired("email")

        /**
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun name(): String = name.getRequired("name")

        /**
         * Returns the raw JSON value of [email].
         *
         * Unlike [email], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("email") @ExcludeMissing fun _email(): JsonField<String> = email

        /**
         * Returns the raw JSON value of [name].
         *
         * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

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
             * Returns a mutable builder for constructing an instance of [Author].
             *
             * The following fields are required:
             * ```java
             * .email()
             * .name()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Author]. */
        class Builder internal constructor() {

            private var email: JsonField<String>? = null
            private var name: JsonField<String>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(author: Author) = apply {
                email = author.email
                name = author.name
                additionalProperties = author.additionalProperties.toMutableMap()
            }

            fun email(email: String) = email(JsonField.of(email))

            /**
             * Sets [Builder.email] to an arbitrary JSON value.
             *
             * You should usually call [Builder.email] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun email(email: JsonField<String>) = apply { this.email = email }

            fun name(name: String) = name(JsonField.of(name))

            /**
             * Sets [Builder.name] to an arbitrary JSON value.
             *
             * You should usually call [Builder.name] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun name(name: JsonField<String>) = apply { this.name = name }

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
             * Returns an immutable instance of [Author].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .email()
             * .name()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Author =
                Author(
                    checkRequired("email", email),
                    checkRequired("name", name),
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
        fun validate(): Author = apply {
            if (validated) {
                return@apply
            }

            email()
            name()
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
            (if (email.asKnown().isPresent) 1 else 0) + (if (name.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Author &&
                email == other.email &&
                name == other.name &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy { Objects.hash(email, name, additionalProperties) }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Author{email=$email, name=$name, additionalProperties=$additionalProperties}"
    }

    class Change
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val path: JsonField<String>,
        private val contentBase64: JsonField<String>,
        private val delete: JsonField<Boolean>,
        private val executable: JsonField<Boolean>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("path") @ExcludeMissing path: JsonField<String> = JsonMissing.of(),
            @JsonProperty("content_base64")
            @ExcludeMissing
            contentBase64: JsonField<String> = JsonMissing.of(),
            @JsonProperty("delete") @ExcludeMissing delete: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("executable")
            @ExcludeMissing
            executable: JsonField<Boolean> = JsonMissing.of(),
        ) : this(path, contentBase64, delete, executable, mutableMapOf())

        /**
         * file path inside the repository
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun path(): String = path.getRequired("path")

        /**
         * new file content, standard base64 with padding; ignored when delete is true
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun contentBase64(): Optional<String> = contentBase64.getOptional("content_base64")

        /**
         * true to delete the file
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun delete(): Optional<Boolean> = delete.getOptional("delete")

        /**
         * true to set the executable bit on the file
         *
         * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
         *   server responded with an unexpected value).
         */
        fun executable(): Optional<Boolean> = executable.getOptional("executable")

        /**
         * Returns the raw JSON value of [path].
         *
         * Unlike [path], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("path") @ExcludeMissing fun _path(): JsonField<String> = path

        /**
         * Returns the raw JSON value of [contentBase64].
         *
         * Unlike [contentBase64], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("content_base64")
        @ExcludeMissing
        fun _contentBase64(): JsonField<String> = contentBase64

        /**
         * Returns the raw JSON value of [delete].
         *
         * Unlike [delete], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("delete") @ExcludeMissing fun _delete(): JsonField<Boolean> = delete

        /**
         * Returns the raw JSON value of [executable].
         *
         * Unlike [executable], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("executable")
        @ExcludeMissing
        fun _executable(): JsonField<Boolean> = executable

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
             * Returns a mutable builder for constructing an instance of [Change].
             *
             * The following fields are required:
             * ```java
             * .path()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Change]. */
        class Builder internal constructor() {

            private var path: JsonField<String>? = null
            private var contentBase64: JsonField<String> = JsonMissing.of()
            private var delete: JsonField<Boolean> = JsonMissing.of()
            private var executable: JsonField<Boolean> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(change: Change) = apply {
                path = change.path
                contentBase64 = change.contentBase64
                delete = change.delete
                executable = change.executable
                additionalProperties = change.additionalProperties.toMutableMap()
            }

            /** file path inside the repository */
            fun path(path: String) = path(JsonField.of(path))

            /**
             * Sets [Builder.path] to an arbitrary JSON value.
             *
             * You should usually call [Builder.path] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun path(path: JsonField<String>) = apply { this.path = path }

            /** new file content, standard base64 with padding; ignored when delete is true */
            fun contentBase64(contentBase64: String) = contentBase64(JsonField.of(contentBase64))

            /**
             * Sets [Builder.contentBase64] to an arbitrary JSON value.
             *
             * You should usually call [Builder.contentBase64] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun contentBase64(contentBase64: JsonField<String>) = apply {
                this.contentBase64 = contentBase64
            }

            /** true to delete the file */
            fun delete(delete: Boolean) = delete(JsonField.of(delete))

            /**
             * Sets [Builder.delete] to an arbitrary JSON value.
             *
             * You should usually call [Builder.delete] with a well-typed [Boolean] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun delete(delete: JsonField<Boolean>) = apply { this.delete = delete }

            /** true to set the executable bit on the file */
            fun executable(executable: Boolean) = executable(JsonField.of(executable))

            /**
             * Sets [Builder.executable] to an arbitrary JSON value.
             *
             * You should usually call [Builder.executable] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun executable(executable: JsonField<Boolean>) = apply { this.executable = executable }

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
             * Returns an immutable instance of [Change].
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
            fun build(): Change =
                Change(
                    checkRequired("path", path),
                    contentBase64,
                    delete,
                    executable,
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
        fun validate(): Change = apply {
            if (validated) {
                return@apply
            }

            path()
            contentBase64()
            delete()
            executable()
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
            (if (path.asKnown().isPresent) 1 else 0) +
                (if (contentBase64.asKnown().isPresent) 1 else 0) +
                (if (delete.asKnown().isPresent) 1 else 0) +
                (if (executable.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Change &&
                path == other.path &&
                contentBase64 == other.contentBase64 &&
                delete == other.delete &&
                executable == other.executable &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(path, contentBase64, delete, executable, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Change{path=$path, contentBase64=$contentBase64, delete=$delete, executable=$executable, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is RepoCommitsParams &&
            namespace == other.namespace &&
            name == other.name &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(namespace, name, body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "RepoCommitsParams{namespace=$namespace, name=$name, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
