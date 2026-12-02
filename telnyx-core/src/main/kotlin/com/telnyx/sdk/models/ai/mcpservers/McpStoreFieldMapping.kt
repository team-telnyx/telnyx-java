// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.mcpservers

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

class McpStoreFieldMapping
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val name: JsonField<String>,
    private val toolName: JsonField<String>,
    private val valuePath: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
        @JsonProperty("tool_name") @ExcludeMissing toolName: JsonField<String> = JsonMissing.of(),
        @JsonProperty("value_path") @ExcludeMissing valuePath: JsonField<String> = JsonMissing.of(),
    ) : this(name, toolName, valuePath, mutableMapOf())

    /**
     * Dynamic variable to store the value in. Letters, digits, `.`, `_` and `-` only; must not
     * start with `telnyx_`.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun name(): String = name.getRequired("name")

    /**
     * Name of the MCP tool whose result the field is read from.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun toolName(): String = toolName.getRequired("tool_name")

    /**
     * Dot-separated path into the tool's JSON result. A numeric segment indexes an array, e.g.
     * `orders.0.id`.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun valuePath(): String = valuePath.getRequired("value_path")

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

    /**
     * Returns the raw JSON value of [toolName].
     *
     * Unlike [toolName], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("tool_name") @ExcludeMissing fun _toolName(): JsonField<String> = toolName

    /**
     * Returns the raw JSON value of [valuePath].
     *
     * Unlike [valuePath], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("value_path") @ExcludeMissing fun _valuePath(): JsonField<String> = valuePath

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
         * Returns a mutable builder for constructing an instance of [McpStoreFieldMapping].
         *
         * The following fields are required:
         * ```java
         * .name()
         * .toolName()
         * .valuePath()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [McpStoreFieldMapping]. */
    class Builder internal constructor() {

        private var name: JsonField<String>? = null
        private var toolName: JsonField<String>? = null
        private var valuePath: JsonField<String>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(mcpStoreFieldMapping: McpStoreFieldMapping) = apply {
            name = mcpStoreFieldMapping.name
            toolName = mcpStoreFieldMapping.toolName
            valuePath = mcpStoreFieldMapping.valuePath
            additionalProperties = mcpStoreFieldMapping.additionalProperties.toMutableMap()
        }

        /**
         * Dynamic variable to store the value in. Letters, digits, `.`, `_` and `-` only; must not
         * start with `telnyx_`.
         */
        fun name(name: String) = name(JsonField.of(name))

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<String>) = apply { this.name = name }

        /** Name of the MCP tool whose result the field is read from. */
        fun toolName(toolName: String) = toolName(JsonField.of(toolName))

        /**
         * Sets [Builder.toolName] to an arbitrary JSON value.
         *
         * You should usually call [Builder.toolName] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun toolName(toolName: JsonField<String>) = apply { this.toolName = toolName }

        /**
         * Dot-separated path into the tool's JSON result. A numeric segment indexes an array, e.g.
         * `orders.0.id`.
         */
        fun valuePath(valuePath: String) = valuePath(JsonField.of(valuePath))

        /**
         * Sets [Builder.valuePath] to an arbitrary JSON value.
         *
         * You should usually call [Builder.valuePath] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun valuePath(valuePath: JsonField<String>) = apply { this.valuePath = valuePath }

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
         * Returns an immutable instance of [McpStoreFieldMapping].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .name()
         * .toolName()
         * .valuePath()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): McpStoreFieldMapping =
            McpStoreFieldMapping(
                checkRequired("name", name),
                checkRequired("toolName", toolName),
                checkRequired("valuePath", valuePath),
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
    fun validate(): McpStoreFieldMapping = apply {
        if (validated) {
            return@apply
        }

        name()
        toolName()
        valuePath()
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
        (if (name.asKnown().isPresent) 1 else 0) +
            (if (toolName.asKnown().isPresent) 1 else 0) +
            (if (valuePath.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is McpStoreFieldMapping &&
            name == other.name &&
            toolName == other.toolName &&
            valuePath == other.valuePath &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(name, toolName, valuePath, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "McpStoreFieldMapping{name=$name, toolName=$toolName, valuePath=$valuePath, additionalProperties=$additionalProperties}"
}
