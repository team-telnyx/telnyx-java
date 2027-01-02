// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.voiceclones

import com.fasterxml.jackson.annotation.JsonCreator
import com.telnyx.sdk.core.Enum
import com.telnyx.sdk.core.JsonField
import com.telnyx.sdk.core.Params
import com.telnyx.sdk.core.http.QueryParams
import com.telnyx.sdk.errors.TelnyxInvalidDataException
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** Returns a paginated list of voice clones belonging to the authenticated account. */
class VoiceCloneListParams
private constructor(
    private val filterImportable: Boolean?,
    private val filterModelId: FilterModelId?,
    private val filterName: String?,
    private val filterProvider: FilterProvider?,
    private val filterVoiceSampleId: String?,
    private val pageNumber: Long?,
    private val pageSize: Long?,
    private val sort: Sort?,
    private val additionalHeaders: com.telnyx.sdk.core.http.Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /**
     * When `true`, only voice clones that `POST /voice_samples/from_clone` accepts: uploaded clones
     * with their own stored audio that do not back a voice sample yet.
     */
    fun filterImportable(): Optional<Boolean> = Optional.ofNullable(filterImportable)

    /** Filter by TTS model. Case-insensitive. */
    fun filterModelId(): Optional<FilterModelId> = Optional.ofNullable(filterModelId)

    /** Case-insensitive substring filter on the name field. */
    fun filterName(): Optional<String> = Optional.ofNullable(filterName)

    /** Filter by voice synthesis provider. Case-insensitive. */
    fun filterProvider(): Optional<FilterProvider> = Optional.ofNullable(filterProvider)

    /**
     * Only voice clones created from, or turned into, this voice sample. A malformed ID returns an
     * empty list.
     */
    fun filterVoiceSampleId(): Optional<String> = Optional.ofNullable(filterVoiceSampleId)

    /** Page number for pagination (1-based). */
    fun pageNumber(): Optional<Long> = Optional.ofNullable(pageNumber)

    /** Number of results per page. */
    fun pageSize(): Optional<Long> = Optional.ofNullable(pageSize)

    /** Sort order. Prefix with `-` for descending. Defaults to `-created_at`. */
    fun sort(): Optional<Sort> = Optional.ofNullable(sort)

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): com.telnyx.sdk.core.http.Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic fun none(): VoiceCloneListParams = builder().build()

        /** Returns a mutable builder for constructing an instance of [VoiceCloneListParams]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [VoiceCloneListParams]. */
    class Builder internal constructor() {

        private var filterImportable: Boolean? = null
        private var filterModelId: FilterModelId? = null
        private var filterName: String? = null
        private var filterProvider: FilterProvider? = null
        private var filterVoiceSampleId: String? = null
        private var pageNumber: Long? = null
        private var pageSize: Long? = null
        private var sort: Sort? = null
        private var additionalHeaders: com.telnyx.sdk.core.http.Headers.Builder =
            com.telnyx.sdk.core.http.Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(voiceCloneListParams: VoiceCloneListParams) = apply {
            filterImportable = voiceCloneListParams.filterImportable
            filterModelId = voiceCloneListParams.filterModelId
            filterName = voiceCloneListParams.filterName
            filterProvider = voiceCloneListParams.filterProvider
            filterVoiceSampleId = voiceCloneListParams.filterVoiceSampleId
            pageNumber = voiceCloneListParams.pageNumber
            pageSize = voiceCloneListParams.pageSize
            sort = voiceCloneListParams.sort
            additionalHeaders = voiceCloneListParams.additionalHeaders.toBuilder()
            additionalQueryParams = voiceCloneListParams.additionalQueryParams.toBuilder()
        }

        /**
         * When `true`, only voice clones that `POST /voice_samples/from_clone` accepts: uploaded
         * clones with their own stored audio that do not back a voice sample yet.
         */
        fun filterImportable(filterImportable: Boolean?) = apply {
            this.filterImportable = filterImportable
        }

        /**
         * Alias for [Builder.filterImportable].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun filterImportable(filterImportable: Boolean) =
            filterImportable(filterImportable as Boolean?)

        /** Alias for calling [Builder.filterImportable] with `filterImportable.orElse(null)`. */
        fun filterImportable(filterImportable: Optional<Boolean>) =
            filterImportable(filterImportable.getOrNull())

        /** Filter by TTS model. Case-insensitive. */
        fun filterModelId(filterModelId: FilterModelId?) = apply {
            this.filterModelId = filterModelId
        }

        /** Alias for calling [Builder.filterModelId] with `filterModelId.orElse(null)`. */
        fun filterModelId(filterModelId: Optional<FilterModelId>) =
            filterModelId(filterModelId.getOrNull())

        /** Case-insensitive substring filter on the name field. */
        fun filterName(filterName: String?) = apply { this.filterName = filterName }

        /** Alias for calling [Builder.filterName] with `filterName.orElse(null)`. */
        fun filterName(filterName: Optional<String>) = filterName(filterName.getOrNull())

        /** Filter by voice synthesis provider. Case-insensitive. */
        fun filterProvider(filterProvider: FilterProvider?) = apply {
            this.filterProvider = filterProvider
        }

        /** Alias for calling [Builder.filterProvider] with `filterProvider.orElse(null)`. */
        fun filterProvider(filterProvider: Optional<FilterProvider>) =
            filterProvider(filterProvider.getOrNull())

        /**
         * Only voice clones created from, or turned into, this voice sample. A malformed ID returns
         * an empty list.
         */
        fun filterVoiceSampleId(filterVoiceSampleId: String?) = apply {
            this.filterVoiceSampleId = filterVoiceSampleId
        }

        /**
         * Alias for calling [Builder.filterVoiceSampleId] with `filterVoiceSampleId.orElse(null)`.
         */
        fun filterVoiceSampleId(filterVoiceSampleId: Optional<String>) =
            filterVoiceSampleId(filterVoiceSampleId.getOrNull())

        /** Page number for pagination (1-based). */
        fun pageNumber(pageNumber: Long?) = apply { this.pageNumber = pageNumber }

        /**
         * Alias for [Builder.pageNumber].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun pageNumber(pageNumber: Long) = pageNumber(pageNumber as Long?)

        /** Alias for calling [Builder.pageNumber] with `pageNumber.orElse(null)`. */
        fun pageNumber(pageNumber: Optional<Long>) = pageNumber(pageNumber.getOrNull())

        /** Number of results per page. */
        fun pageSize(pageSize: Long?) = apply { this.pageSize = pageSize }

        /**
         * Alias for [Builder.pageSize].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun pageSize(pageSize: Long) = pageSize(pageSize as Long?)

        /** Alias for calling [Builder.pageSize] with `pageSize.orElse(null)`. */
        fun pageSize(pageSize: Optional<Long>) = pageSize(pageSize.getOrNull())

        /** Sort order. Prefix with `-` for descending. Defaults to `-created_at`. */
        fun sort(sort: Sort?) = apply { this.sort = sort }

        /** Alias for calling [Builder.sort] with `sort.orElse(null)`. */
        fun sort(sort: Optional<Sort>) = sort(sort.getOrNull())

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
         * Returns an immutable instance of [VoiceCloneListParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): VoiceCloneListParams =
            VoiceCloneListParams(
                filterImportable,
                filterModelId,
                filterName,
                filterProvider,
                filterVoiceSampleId,
                pageNumber,
                pageSize,
                sort,
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    override fun _headers(): com.telnyx.sdk.core.http.Headers = additionalHeaders

    override fun _queryParams(): QueryParams =
        QueryParams.builder()
            .apply {
                filterImportable?.let { put("filter[importable]", it.toString()) }
                filterModelId?.let { put("filter[model_id]", it.toString()) }
                filterName?.let { put("filter[name]", it) }
                filterProvider?.let { put("filter[provider]", it.toString()) }
                filterVoiceSampleId?.let { put("filter[voice_sample_id]", it) }
                pageNumber?.let { put("page[number]", it.toString()) }
                pageSize?.let { put("page[size]", it.toString()) }
                sort?.let { put("sort", it.toString()) }
                putAll(additionalQueryParams)
            }
            .build()

    /** Filter by TTS model. Case-insensitive. */
    class FilterModelId @JsonCreator private constructor(private val value: JsonField<String>) :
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

            @JvmField val QWEN3_TTS = of("Qwen3TTS")

            @JvmField val ULTRA = of("Ultra")

            @JvmField val BAYAN = of("Bayan")

            @JvmField val SPEECH_2_8_TURBO = of("speech-2.8-turbo")

            @JvmField val PRO = of("Pro")

            @JvmField val TURBO = of("Turbo")

            @JvmField val URDU = of("Urdu")

            @JvmStatic fun of(value: String) = FilterModelId(JsonField.of(value))
        }

        /** An enum containing [FilterModelId]'s known values. */
        enum class Known {
            QWEN3_TTS,
            ULTRA,
            BAYAN,
            SPEECH_2_8_TURBO,
            PRO,
            TURBO,
            URDU,
        }

        /**
         * An enum containing [FilterModelId]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [FilterModelId] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            QWEN3_TTS,
            ULTRA,
            BAYAN,
            SPEECH_2_8_TURBO,
            PRO,
            TURBO,
            URDU,
            /**
             * An enum member indicating that [FilterModelId] was instantiated with an unknown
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
                QWEN3_TTS -> Value.QWEN3_TTS
                ULTRA -> Value.ULTRA
                BAYAN -> Value.BAYAN
                SPEECH_2_8_TURBO -> Value.SPEECH_2_8_TURBO
                PRO -> Value.PRO
                TURBO -> Value.TURBO
                URDU -> Value.URDU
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
                QWEN3_TTS -> Known.QWEN3_TTS
                ULTRA -> Known.ULTRA
                BAYAN -> Known.BAYAN
                SPEECH_2_8_TURBO -> Known.SPEECH_2_8_TURBO
                PRO -> Known.PRO
                TURBO -> Known.TURBO
                URDU -> Known.URDU
                else -> throw TelnyxInvalidDataException("Unknown FilterModelId: $value")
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
        fun validate(): FilterModelId = apply {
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

            return other is FilterModelId && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /** Filter by voice synthesis provider. Case-insensitive. */
    class FilterProvider @JsonCreator private constructor(private val value: JsonField<String>) :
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

            @JvmField val TELNYX = of("telnyx")

            @JvmField val MINIMAX = of("minimax")

            @JvmField val RESEMBLE = of("resemble")

            @JvmStatic fun of(value: String) = FilterProvider(JsonField.of(value))
        }

        /** An enum containing [FilterProvider]'s known values. */
        enum class Known {
            TELNYX,
            MINIMAX,
            RESEMBLE,
        }

        /**
         * An enum containing [FilterProvider]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [FilterProvider] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            TELNYX,
            MINIMAX,
            RESEMBLE,
            /**
             * An enum member indicating that [FilterProvider] was instantiated with an unknown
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
                TELNYX -> Value.TELNYX
                MINIMAX -> Value.MINIMAX
                RESEMBLE -> Value.RESEMBLE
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
                TELNYX -> Known.TELNYX
                MINIMAX -> Known.MINIMAX
                RESEMBLE -> Known.RESEMBLE
                else -> throw TelnyxInvalidDataException("Unknown FilterProvider: $value")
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
        fun validate(): FilterProvider = apply {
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

            return other is FilterProvider && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /** Sort order. Prefix with `-` for descending. Defaults to `-created_at`. */
    class Sort @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val NAME = of("name")

            @JvmField val NAME_DESC = of("-name")

            @JvmField val CREATED_AT = of("created_at")

            @JvmField val CREATED_AT_DESC = of("-created_at")

            @JvmStatic fun of(value: String) = Sort(JsonField.of(value))
        }

        /** An enum containing [Sort]'s known values. */
        enum class Known {
            NAME,
            NAME_DESC,
            CREATED_AT,
            CREATED_AT_DESC,
        }

        /**
         * An enum containing [Sort]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Sort] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            NAME,
            NAME_DESC,
            CREATED_AT,
            CREATED_AT_DESC,
            /** An enum member indicating that [Sort] was instantiated with an unknown value. */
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
                NAME -> Value.NAME
                NAME_DESC -> Value.NAME_DESC
                CREATED_AT -> Value.CREATED_AT
                CREATED_AT_DESC -> Value.CREATED_AT_DESC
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
                NAME -> Known.NAME
                NAME_DESC -> Known.NAME_DESC
                CREATED_AT -> Known.CREATED_AT
                CREATED_AT_DESC -> Known.CREATED_AT_DESC
                else -> throw TelnyxInvalidDataException("Unknown Sort: $value")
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
        fun validate(): Sort = apply {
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

            return other is Sort && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is VoiceCloneListParams &&
            filterImportable == other.filterImportable &&
            filterModelId == other.filterModelId &&
            filterName == other.filterName &&
            filterProvider == other.filterProvider &&
            filterVoiceSampleId == other.filterVoiceSampleId &&
            pageNumber == other.pageNumber &&
            pageSize == other.pageSize &&
            sort == other.sort &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(
            filterImportable,
            filterModelId,
            filterName,
            filterProvider,
            filterVoiceSampleId,
            pageNumber,
            pageSize,
            sort,
            additionalHeaders,
            additionalQueryParams,
        )

    override fun toString() =
        "VoiceCloneListParams{filterImportable=$filterImportable, filterModelId=$filterModelId, filterName=$filterName, filterProvider=$filterProvider, filterVoiceSampleId=$filterVoiceSampleId, pageNumber=$pageNumber, pageSize=$pageSize, sort=$sort, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
