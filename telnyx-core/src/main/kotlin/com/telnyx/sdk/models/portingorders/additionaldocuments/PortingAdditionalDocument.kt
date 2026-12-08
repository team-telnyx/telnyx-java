// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.portingorders.additionaldocuments

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.telnyx.sdk.core.Enum
import com.telnyx.sdk.core.ExcludeMissing
import com.telnyx.sdk.core.JsonField
import com.telnyx.sdk.core.JsonMissing
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.errors.TelnyxInvalidDataException
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class PortingAdditionalDocument
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val contentType: JsonField<String>,
    private val createdAt: JsonField<OffsetDateTime>,
    private val documentId: JsonField<String>,
    private val documentType: JsonField<DocumentType>,
    private val filename: JsonField<String>,
    private val portingOrderId: JsonField<String>,
    private val recordType: JsonField<String>,
    private val rejectDetails: JsonField<String>,
    private val rejectReason: JsonField<RejectReason>,
    private val updatedAt: JsonField<OffsetDateTime>,
    private val validationStatus: JsonField<ValidationStatus>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("content_type")
        @ExcludeMissing
        contentType: JsonField<String> = JsonMissing.of(),
        @JsonProperty("created_at")
        @ExcludeMissing
        createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("document_id")
        @ExcludeMissing
        documentId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("document_type")
        @ExcludeMissing
        documentType: JsonField<DocumentType> = JsonMissing.of(),
        @JsonProperty("filename") @ExcludeMissing filename: JsonField<String> = JsonMissing.of(),
        @JsonProperty("porting_order_id")
        @ExcludeMissing
        portingOrderId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("record_type")
        @ExcludeMissing
        recordType: JsonField<String> = JsonMissing.of(),
        @JsonProperty("reject_details")
        @ExcludeMissing
        rejectDetails: JsonField<String> = JsonMissing.of(),
        @JsonProperty("reject_reason")
        @ExcludeMissing
        rejectReason: JsonField<RejectReason> = JsonMissing.of(),
        @JsonProperty("updated_at")
        @ExcludeMissing
        updatedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("validation_status")
        @ExcludeMissing
        validationStatus: JsonField<ValidationStatus> = JsonMissing.of(),
    ) : this(
        id,
        contentType,
        createdAt,
        documentId,
        documentType,
        filename,
        portingOrderId,
        recordType,
        rejectDetails,
        rejectReason,
        updatedAt,
        validationStatus,
        mutableMapOf(),
    )

    /**
     * Uniquely identifies this additional document
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun id(): Optional<String> = id.getOptional("id")

    /**
     * The content type of the related document.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun contentType(): Optional<String> = contentType.getOptional("content_type")

    /**
     * ISO 8601 formatted date indicating when the resource was created.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun createdAt(): Optional<OffsetDateTime> = createdAt.getOptional("created_at")

    /**
     * Identifies the associated document
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun documentId(): Optional<String> = documentId.getOptional("document_id")

    /**
     * Identifies the type of additional document
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun documentType(): Optional<DocumentType> = documentType.getOptional("document_type")

    /**
     * The filename of the related document.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun filename(): Optional<String> = filename.getOptional("filename")

    /**
     * Identifies the associated porting order
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun portingOrderId(): Optional<String> = portingOrderId.getOptional("porting_order_id")

    /**
     * Identifies the type of the resource.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun recordType(): Optional<String> = recordType.getOptional("record_type")

    /**
     * Human-readable detail matching reject_reason; null unless validation_status is rejected.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun rejectDetails(): Optional<String> = rejectDetails.getOptional("reject_details")

    /**
     * Structured reason the document was rejected; null unless validation_status is rejected. other
     * is used only for documents too large for automated processing (upload a smaller file or
     * contact support).
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun rejectReason(): Optional<RejectReason> = rejectReason.getOptional("reject_reason")

    /**
     * ISO 8601 formatted date indicating when the resource was updated.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun updatedAt(): Optional<OffsetDateTime> = updatedAt.getOptional("updated_at")

    /**
     * Document validation outcome. pending: the document passed sync checks and awaits a possible
     * async AI verdict, or sync validation failed open on a newly inserted row (transient download
     * error or unexpected exception — sync checks not known to have passed). An async verdict is
     * possible only when the porting order is not in draft status, the document_validation_worker
     * feature flag is enabled, the document type is invoice or csr, the row is not a re-upload
     * conflict, and enqueue succeeded — otherwise the row keeps its sync verdict (pending stays
     * pending; rejected stays rejected). Sync validation produces only pending or rejected;
     * validated and validated_with_warnings are produced exclusively by the async validator.
     * rejected is the document's most recent validation outcome — fix per reject_details and
     * re-upload under a NEW document_id (re-posting the same porting_order_id + document_id +
     * document_type is a conflict: the stored verdict is preserved and no new validation is
     * enqueued) — and is not guaranteed permanent: a later successful async pass can overwrite it.
     * Transient async download failures preserve the stored verdict.
     *
     * @throws TelnyxInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun validationStatus(): Optional<ValidationStatus> =
        validationStatus.getOptional("validation_status")

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [contentType].
     *
     * Unlike [contentType], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("content_type")
    @ExcludeMissing
    fun _contentType(): JsonField<String> = contentType

    /**
     * Returns the raw JSON value of [createdAt].
     *
     * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("created_at")
    @ExcludeMissing
    fun _createdAt(): JsonField<OffsetDateTime> = createdAt

    /**
     * Returns the raw JSON value of [documentId].
     *
     * Unlike [documentId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("document_id") @ExcludeMissing fun _documentId(): JsonField<String> = documentId

    /**
     * Returns the raw JSON value of [documentType].
     *
     * Unlike [documentType], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("document_type")
    @ExcludeMissing
    fun _documentType(): JsonField<DocumentType> = documentType

    /**
     * Returns the raw JSON value of [filename].
     *
     * Unlike [filename], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("filename") @ExcludeMissing fun _filename(): JsonField<String> = filename

    /**
     * Returns the raw JSON value of [portingOrderId].
     *
     * Unlike [portingOrderId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("porting_order_id")
    @ExcludeMissing
    fun _portingOrderId(): JsonField<String> = portingOrderId

    /**
     * Returns the raw JSON value of [recordType].
     *
     * Unlike [recordType], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("record_type") @ExcludeMissing fun _recordType(): JsonField<String> = recordType

    /**
     * Returns the raw JSON value of [rejectDetails].
     *
     * Unlike [rejectDetails], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("reject_details")
    @ExcludeMissing
    fun _rejectDetails(): JsonField<String> = rejectDetails

    /**
     * Returns the raw JSON value of [rejectReason].
     *
     * Unlike [rejectReason], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("reject_reason")
    @ExcludeMissing
    fun _rejectReason(): JsonField<RejectReason> = rejectReason

    /**
     * Returns the raw JSON value of [updatedAt].
     *
     * Unlike [updatedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("updated_at")
    @ExcludeMissing
    fun _updatedAt(): JsonField<OffsetDateTime> = updatedAt

    /**
     * Returns the raw JSON value of [validationStatus].
     *
     * Unlike [validationStatus], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("validation_status")
    @ExcludeMissing
    fun _validationStatus(): JsonField<ValidationStatus> = validationStatus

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
         * Returns a mutable builder for constructing an instance of [PortingAdditionalDocument].
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [PortingAdditionalDocument]. */
    class Builder internal constructor() {

        private var id: JsonField<String> = JsonMissing.of()
        private var contentType: JsonField<String> = JsonMissing.of()
        private var createdAt: JsonField<OffsetDateTime> = JsonMissing.of()
        private var documentId: JsonField<String> = JsonMissing.of()
        private var documentType: JsonField<DocumentType> = JsonMissing.of()
        private var filename: JsonField<String> = JsonMissing.of()
        private var portingOrderId: JsonField<String> = JsonMissing.of()
        private var recordType: JsonField<String> = JsonMissing.of()
        private var rejectDetails: JsonField<String> = JsonMissing.of()
        private var rejectReason: JsonField<RejectReason> = JsonMissing.of()
        private var updatedAt: JsonField<OffsetDateTime> = JsonMissing.of()
        private var validationStatus: JsonField<ValidationStatus> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(portingAdditionalDocument: PortingAdditionalDocument) = apply {
            id = portingAdditionalDocument.id
            contentType = portingAdditionalDocument.contentType
            createdAt = portingAdditionalDocument.createdAt
            documentId = portingAdditionalDocument.documentId
            documentType = portingAdditionalDocument.documentType
            filename = portingAdditionalDocument.filename
            portingOrderId = portingAdditionalDocument.portingOrderId
            recordType = portingAdditionalDocument.recordType
            rejectDetails = portingAdditionalDocument.rejectDetails
            rejectReason = portingAdditionalDocument.rejectReason
            updatedAt = portingAdditionalDocument.updatedAt
            validationStatus = portingAdditionalDocument.validationStatus
            additionalProperties = portingAdditionalDocument.additionalProperties.toMutableMap()
        }

        /** Uniquely identifies this additional document */
        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        /** The content type of the related document. */
        fun contentType(contentType: String) = contentType(JsonField.of(contentType))

        /**
         * Sets [Builder.contentType] to an arbitrary JSON value.
         *
         * You should usually call [Builder.contentType] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun contentType(contentType: JsonField<String>) = apply { this.contentType = contentType }

        /** ISO 8601 formatted date indicating when the resource was created. */
        fun createdAt(createdAt: OffsetDateTime) = createdAt(JsonField.of(createdAt))

        /**
         * Sets [Builder.createdAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply { this.createdAt = createdAt }

        /** Identifies the associated document */
        fun documentId(documentId: String) = documentId(JsonField.of(documentId))

        /**
         * Sets [Builder.documentId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.documentId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun documentId(documentId: JsonField<String>) = apply { this.documentId = documentId }

        /** Identifies the type of additional document */
        fun documentType(documentType: DocumentType) = documentType(JsonField.of(documentType))

        /**
         * Sets [Builder.documentType] to an arbitrary JSON value.
         *
         * You should usually call [Builder.documentType] with a well-typed [DocumentType] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun documentType(documentType: JsonField<DocumentType>) = apply {
            this.documentType = documentType
        }

        /** The filename of the related document. */
        fun filename(filename: String) = filename(JsonField.of(filename))

        /**
         * Sets [Builder.filename] to an arbitrary JSON value.
         *
         * You should usually call [Builder.filename] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun filename(filename: JsonField<String>) = apply { this.filename = filename }

        /** Identifies the associated porting order */
        fun portingOrderId(portingOrderId: String) = portingOrderId(JsonField.of(portingOrderId))

        /**
         * Sets [Builder.portingOrderId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.portingOrderId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun portingOrderId(portingOrderId: JsonField<String>) = apply {
            this.portingOrderId = portingOrderId
        }

        /** Identifies the type of the resource. */
        fun recordType(recordType: String) = recordType(JsonField.of(recordType))

        /**
         * Sets [Builder.recordType] to an arbitrary JSON value.
         *
         * You should usually call [Builder.recordType] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun recordType(recordType: JsonField<String>) = apply { this.recordType = recordType }

        /**
         * Human-readable detail matching reject_reason; null unless validation_status is rejected.
         */
        fun rejectDetails(rejectDetails: String?) =
            rejectDetails(JsonField.ofNullable(rejectDetails))

        /** Alias for calling [Builder.rejectDetails] with `rejectDetails.orElse(null)`. */
        fun rejectDetails(rejectDetails: Optional<String>) =
            rejectDetails(rejectDetails.getOrNull())

        /**
         * Sets [Builder.rejectDetails] to an arbitrary JSON value.
         *
         * You should usually call [Builder.rejectDetails] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun rejectDetails(rejectDetails: JsonField<String>) = apply {
            this.rejectDetails = rejectDetails
        }

        /**
         * Structured reason the document was rejected; null unless validation_status is rejected.
         * other is used only for documents too large for automated processing (upload a smaller
         * file or contact support).
         */
        fun rejectReason(rejectReason: RejectReason?) =
            rejectReason(JsonField.ofNullable(rejectReason))

        /** Alias for calling [Builder.rejectReason] with `rejectReason.orElse(null)`. */
        fun rejectReason(rejectReason: Optional<RejectReason>) =
            rejectReason(rejectReason.getOrNull())

        /**
         * Sets [Builder.rejectReason] to an arbitrary JSON value.
         *
         * You should usually call [Builder.rejectReason] with a well-typed [RejectReason] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun rejectReason(rejectReason: JsonField<RejectReason>) = apply {
            this.rejectReason = rejectReason
        }

        /** ISO 8601 formatted date indicating when the resource was updated. */
        fun updatedAt(updatedAt: OffsetDateTime) = updatedAt(JsonField.of(updatedAt))

        /**
         * Sets [Builder.updatedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.updatedAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun updatedAt(updatedAt: JsonField<OffsetDateTime>) = apply { this.updatedAt = updatedAt }

        /**
         * Document validation outcome. pending: the document passed sync checks and awaits a
         * possible async AI verdict, or sync validation failed open on a newly inserted row
         * (transient download error or unexpected exception — sync checks not known to have
         * passed). An async verdict is possible only when the porting order is not in draft status,
         * the document_validation_worker feature flag is enabled, the document type is invoice or
         * csr, the row is not a re-upload conflict, and enqueue succeeded — otherwise the row keeps
         * its sync verdict (pending stays pending; rejected stays rejected). Sync validation
         * produces only pending or rejected; validated and validated_with_warnings are produced
         * exclusively by the async validator. rejected is the document's most recent validation
         * outcome — fix per reject_details and re-upload under a NEW document_id (re-posting the
         * same porting_order_id + document_id + document_type is a conflict: the stored verdict is
         * preserved and no new validation is enqueued) — and is not guaranteed permanent: a later
         * successful async pass can overwrite it. Transient async download failures preserve the
         * stored verdict.
         */
        fun validationStatus(validationStatus: ValidationStatus?) =
            validationStatus(JsonField.ofNullable(validationStatus))

        /** Alias for calling [Builder.validationStatus] with `validationStatus.orElse(null)`. */
        fun validationStatus(validationStatus: Optional<ValidationStatus>) =
            validationStatus(validationStatus.getOrNull())

        /**
         * Sets [Builder.validationStatus] to an arbitrary JSON value.
         *
         * You should usually call [Builder.validationStatus] with a well-typed [ValidationStatus]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun validationStatus(validationStatus: JsonField<ValidationStatus>) = apply {
            this.validationStatus = validationStatus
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
         * Returns an immutable instance of [PortingAdditionalDocument].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): PortingAdditionalDocument =
            PortingAdditionalDocument(
                id,
                contentType,
                createdAt,
                documentId,
                documentType,
                filename,
                portingOrderId,
                recordType,
                rejectDetails,
                rejectReason,
                updatedAt,
                validationStatus,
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
    fun validate(): PortingAdditionalDocument = apply {
        if (validated) {
            return@apply
        }

        id()
        contentType()
        createdAt()
        documentId()
        documentType().ifPresent { it.validate() }
        filename()
        portingOrderId()
        recordType()
        rejectDetails()
        rejectReason().ifPresent { it.validate() }
        updatedAt()
        validationStatus().ifPresent { it.validate() }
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
            (if (contentType.asKnown().isPresent) 1 else 0) +
            (if (createdAt.asKnown().isPresent) 1 else 0) +
            (if (documentId.asKnown().isPresent) 1 else 0) +
            (documentType.asKnown().getOrNull()?.validity() ?: 0) +
            (if (filename.asKnown().isPresent) 1 else 0) +
            (if (portingOrderId.asKnown().isPresent) 1 else 0) +
            (if (recordType.asKnown().isPresent) 1 else 0) +
            (if (rejectDetails.asKnown().isPresent) 1 else 0) +
            (rejectReason.asKnown().getOrNull()?.validity() ?: 0) +
            (if (updatedAt.asKnown().isPresent) 1 else 0) +
            (validationStatus.asKnown().getOrNull()?.validity() ?: 0)

    /** Identifies the type of additional document */
    class DocumentType @JsonCreator private constructor(private val value: JsonField<String>) :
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

            @JvmField val LOA = of("loa")

            @JvmField val INVOICE = of("invoice")

            @JvmField val CSR = of("csr")

            @JvmField val OTHER = of("other")

            @JvmStatic fun of(value: String) = DocumentType(JsonField.of(value))
        }

        /** An enum containing [DocumentType]'s known values. */
        enum class Known {
            LOA,
            INVOICE,
            CSR,
            OTHER,
        }

        /**
         * An enum containing [DocumentType]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [DocumentType] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            LOA,
            INVOICE,
            CSR,
            OTHER,
            /**
             * An enum member indicating that [DocumentType] was instantiated with an unknown value.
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
                LOA -> Value.LOA
                INVOICE -> Value.INVOICE
                CSR -> Value.CSR
                OTHER -> Value.OTHER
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
                LOA -> Known.LOA
                INVOICE -> Known.INVOICE
                CSR -> Known.CSR
                OTHER -> Known.OTHER
                else -> throw TelnyxInvalidDataException("Unknown DocumentType: $value")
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
        fun validate(): DocumentType = apply {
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

            return other is DocumentType && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /**
     * Structured reason the document was rejected; null unless validation_status is rejected. other
     * is used only for documents too large for automated processing (upload a smaller file or
     * contact support).
     */
    class RejectReason @JsonCreator private constructor(private val value: JsonField<String>) :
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

            @JvmField val BLANK_OR_UNREADABLE = of("blank_or_unreadable")

            @JvmField val UNSUPPORTED_FORMAT = of("unsupported_format")

            @JvmField val CORRUPTED_FILE = of("corrupted_file")

            @JvmField val DATA_MISMATCH = of("data_mismatch")

            @JvmField val DOWNLOAD_FAILED = of("download_failed")

            @JvmField val OTHER = of("other")

            @JvmStatic fun of(value: String) = RejectReason(JsonField.of(value))
        }

        /** An enum containing [RejectReason]'s known values. */
        enum class Known {
            BLANK_OR_UNREADABLE,
            UNSUPPORTED_FORMAT,
            CORRUPTED_FILE,
            DATA_MISMATCH,
            DOWNLOAD_FAILED,
            OTHER,
        }

        /**
         * An enum containing [RejectReason]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [RejectReason] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            BLANK_OR_UNREADABLE,
            UNSUPPORTED_FORMAT,
            CORRUPTED_FILE,
            DATA_MISMATCH,
            DOWNLOAD_FAILED,
            OTHER,
            /**
             * An enum member indicating that [RejectReason] was instantiated with an unknown value.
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
                BLANK_OR_UNREADABLE -> Value.BLANK_OR_UNREADABLE
                UNSUPPORTED_FORMAT -> Value.UNSUPPORTED_FORMAT
                CORRUPTED_FILE -> Value.CORRUPTED_FILE
                DATA_MISMATCH -> Value.DATA_MISMATCH
                DOWNLOAD_FAILED -> Value.DOWNLOAD_FAILED
                OTHER -> Value.OTHER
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
                BLANK_OR_UNREADABLE -> Known.BLANK_OR_UNREADABLE
                UNSUPPORTED_FORMAT -> Known.UNSUPPORTED_FORMAT
                CORRUPTED_FILE -> Known.CORRUPTED_FILE
                DATA_MISMATCH -> Known.DATA_MISMATCH
                DOWNLOAD_FAILED -> Known.DOWNLOAD_FAILED
                OTHER -> Known.OTHER
                else -> throw TelnyxInvalidDataException("Unknown RejectReason: $value")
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
        fun validate(): RejectReason = apply {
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

            return other is RejectReason && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /**
     * Document validation outcome. pending: the document passed sync checks and awaits a possible
     * async AI verdict, or sync validation failed open on a newly inserted row (transient download
     * error or unexpected exception — sync checks not known to have passed). An async verdict is
     * possible only when the porting order is not in draft status, the document_validation_worker
     * feature flag is enabled, the document type is invoice or csr, the row is not a re-upload
     * conflict, and enqueue succeeded — otherwise the row keeps its sync verdict (pending stays
     * pending; rejected stays rejected). Sync validation produces only pending or rejected;
     * validated and validated_with_warnings are produced exclusively by the async validator.
     * rejected is the document's most recent validation outcome — fix per reject_details and
     * re-upload under a NEW document_id (re-posting the same porting_order_id + document_id +
     * document_type is a conflict: the stored verdict is preserved and no new validation is
     * enqueued) — and is not guaranteed permanent: a later successful async pass can overwrite it.
     * Transient async download failures preserve the stored verdict.
     */
    class ValidationStatus @JsonCreator private constructor(private val value: JsonField<String>) :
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

            @JvmField val PENDING = of("pending")

            @JvmField val VALIDATED = of("validated")

            @JvmField val VALIDATED_WITH_WARNINGS = of("validated_with_warnings")

            @JvmField val REJECTED = of("rejected")

            @JvmStatic fun of(value: String) = ValidationStatus(JsonField.of(value))
        }

        /** An enum containing [ValidationStatus]'s known values. */
        enum class Known {
            PENDING,
            VALIDATED,
            VALIDATED_WITH_WARNINGS,
            REJECTED,
        }

        /**
         * An enum containing [ValidationStatus]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [ValidationStatus] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            PENDING,
            VALIDATED,
            VALIDATED_WITH_WARNINGS,
            REJECTED,
            /**
             * An enum member indicating that [ValidationStatus] was instantiated with an unknown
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
                PENDING -> Value.PENDING
                VALIDATED -> Value.VALIDATED
                VALIDATED_WITH_WARNINGS -> Value.VALIDATED_WITH_WARNINGS
                REJECTED -> Value.REJECTED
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
                PENDING -> Known.PENDING
                VALIDATED -> Known.VALIDATED
                VALIDATED_WITH_WARNINGS -> Known.VALIDATED_WITH_WARNINGS
                REJECTED -> Known.REJECTED
                else -> throw TelnyxInvalidDataException("Unknown ValidationStatus: $value")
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
        fun validate(): ValidationStatus = apply {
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

            return other is ValidationStatus && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is PortingAdditionalDocument &&
            id == other.id &&
            contentType == other.contentType &&
            createdAt == other.createdAt &&
            documentId == other.documentId &&
            documentType == other.documentType &&
            filename == other.filename &&
            portingOrderId == other.portingOrderId &&
            recordType == other.recordType &&
            rejectDetails == other.rejectDetails &&
            rejectReason == other.rejectReason &&
            updatedAt == other.updatedAt &&
            validationStatus == other.validationStatus &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            contentType,
            createdAt,
            documentId,
            documentType,
            filename,
            portingOrderId,
            recordType,
            rejectDetails,
            rejectReason,
            updatedAt,
            validationStatus,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "PortingAdditionalDocument{id=$id, contentType=$contentType, createdAt=$createdAt, documentId=$documentId, documentType=$documentType, filename=$filename, portingOrderId=$portingOrderId, recordType=$recordType, rejectDetails=$rejectDetails, rejectReason=$rejectReason, updatedAt=$updatedAt, validationStatus=$validationStatus, additionalProperties=$additionalProperties}"
}
