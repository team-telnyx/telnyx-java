// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.iam.serviceaccounts.federatedcredentials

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
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** The GitHub Actions workflow runs a federated credential of type `github` names. */
class IamServiceAccountFederatedCredentialGitHubParams
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val owner: JsonField<String>,
    private val repository: JsonField<String>,
    private val ref: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("owner") @ExcludeMissing owner: JsonField<String> = JsonMissing.of(),
        @JsonProperty("repository")
        @ExcludeMissing
        repository: JsonField<String> = JsonMissing.of(),
        @JsonProperty("ref") @ExcludeMissing ref: JsonField<String> = JsonMissing.of(),
    ) : this(owner, repository, ref, mutableMapOf())

    /**
     * The name of the GitHub user or organization that owns the repository, compared without regard
     * to case.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun owner(): String = owner.getRequired("owner")

    /**
     * The repository's name, without the owner, compared without regard to case.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun repository(): String = repository.getRequired("repository")

    /**
     * The Git ref the workflow must run on, such as `refs/heads/main`. Leave it out for any ref.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun ref(): Optional<String> = ref.getOptional("ref")

    /**
     * Returns the raw JSON value of [owner].
     *
     * Unlike [owner], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("owner") @ExcludeMissing fun _owner(): JsonField<String> = owner

    /**
     * Returns the raw JSON value of [repository].
     *
     * Unlike [repository], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("repository") @ExcludeMissing fun _repository(): JsonField<String> = repository

    /**
     * Returns the raw JSON value of [ref].
     *
     * Unlike [ref], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("ref") @ExcludeMissing fun _ref(): JsonField<String> = ref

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
         * [IamServiceAccountFederatedCredentialGitHubParams].
         *
         * The following fields are required:
         * ```java
         * .owner()
         * .repository()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [IamServiceAccountFederatedCredentialGitHubParams]. */
    class Builder internal constructor() {

        private var owner: JsonField<String>? = null
        private var repository: JsonField<String>? = null
        private var ref: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            iamServiceAccountFederatedCredentialGitHubParams:
                IamServiceAccountFederatedCredentialGitHubParams
        ) = apply {
            owner = iamServiceAccountFederatedCredentialGitHubParams.owner
            repository = iamServiceAccountFederatedCredentialGitHubParams.repository
            ref = iamServiceAccountFederatedCredentialGitHubParams.ref
            additionalProperties =
                iamServiceAccountFederatedCredentialGitHubParams.additionalProperties.toMutableMap()
        }

        /**
         * The name of the GitHub user or organization that owns the repository, compared without
         * regard to case.
         */
        fun owner(owner: String) = owner(JsonField.of(owner))

        /**
         * Sets [Builder.owner] to an arbitrary JSON value.
         *
         * You should usually call [Builder.owner] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun owner(owner: JsonField<String>) = apply { this.owner = owner }

        /** The repository's name, without the owner, compared without regard to case. */
        fun repository(repository: String) = repository(JsonField.of(repository))

        /**
         * Sets [Builder.repository] to an arbitrary JSON value.
         *
         * You should usually call [Builder.repository] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun repository(repository: JsonField<String>) = apply { this.repository = repository }

        /**
         * The Git ref the workflow must run on, such as `refs/heads/main`. Leave it out for any
         * ref.
         */
        fun ref(ref: String?) = ref(JsonField.ofNullable(ref))

        /** Alias for calling [Builder.ref] with `ref.orElse(null)`. */
        fun ref(ref: Optional<String>) = ref(ref.getOrNull())

        /**
         * Sets [Builder.ref] to an arbitrary JSON value.
         *
         * You should usually call [Builder.ref] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun ref(ref: JsonField<String>) = apply { this.ref = ref }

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
         * Returns an immutable instance of [IamServiceAccountFederatedCredentialGitHubParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .owner()
         * .repository()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): IamServiceAccountFederatedCredentialGitHubParams =
            IamServiceAccountFederatedCredentialGitHubParams(
                checkRequired("owner", owner),
                checkRequired("repository", repository),
                ref,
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
    fun validate(): IamServiceAccountFederatedCredentialGitHubParams = apply {
        if (validated) {
            return@apply
        }

        owner()
        repository()
        ref()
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
        (if (owner.asKnown().isPresent) 1 else 0) +
            (if (repository.asKnown().isPresent) 1 else 0) +
            (if (ref.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is IamServiceAccountFederatedCredentialGitHubParams &&
            owner == other.owner &&
            repository == other.repository &&
            ref == other.ref &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(owner, repository, ref, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "IamServiceAccountFederatedCredentialGitHubParams{owner=$owner, repository=$repository, ref=$ref, additionalProperties=$additionalProperties}"
}
