// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.portingorders.additionaldocuments

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import com.telnyx.sdk.models.authenticationproviders.PaginationMeta
import java.time.OffsetDateTime
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AdditionalDocumentListPageResponseTest {

    @Test
    fun create() {
        val additionalDocumentListPageResponse =
            AdditionalDocumentListPageResponse.builder()
                .addData(
                    PortingAdditionalDocument.builder()
                        .id("2acd1061-33cb-49b8-8014-beb6dc3fedbf")
                        .contentType("application/pdf")
                        .createdAt(OffsetDateTime.parse("2023-06-01T10:00:00.00000Z"))
                        .documentId("40bc547a-7f96-4cd5-926a-da4842671e88")
                        .documentType(PortingAdditionalDocument.DocumentType.INVOICE)
                        .filename("invoice_june.pdf")
                        .portingOrderId("9d7b3b8e-4e67-4837-9c44-d110cd2c82a1")
                        .recordType("porting_additional_document")
                        .rejectDetails(null)
                        .rejectReason(null)
                        .updatedAt(OffsetDateTime.parse("2023-06-01T10:05:00.00000Z"))
                        .validationStatus(PortingAdditionalDocument.ValidationStatus.VALIDATED)
                        .build()
                )
                .addData(
                    PortingAdditionalDocument.builder()
                        .id("8f3e2d1c-9a0b-4c5d-8e7f-000000000002")
                        .contentType("application/pdf")
                        .createdAt(OffsetDateTime.parse("2023-06-01T10:00:00.00000Z"))
                        .documentId("c1a2b3d4-0000-4000-8000-000000000001")
                        .documentType(PortingAdditionalDocument.DocumentType.LOA)
                        .filename("loa_signed.pdf")
                        .portingOrderId("9d7b3b8e-4e67-4837-9c44-d110cd2c82a1")
                        .recordType("porting_additional_document")
                        .rejectDetails(null)
                        .rejectReason(null)
                        .updatedAt(OffsetDateTime.parse("2023-06-01T10:00:00.00000Z"))
                        .validationStatus(PortingAdditionalDocument.ValidationStatus.PENDING)
                        .build()
                )
                .meta(
                    PaginationMeta.builder()
                        .pageNumber(1L)
                        .totalPages(1L)
                        .pageSize(25L)
                        .totalResults(2L)
                        .build()
                )
                .build()

        assertThat(additionalDocumentListPageResponse.data().getOrNull())
            .containsExactly(
                PortingAdditionalDocument.builder()
                    .id("2acd1061-33cb-49b8-8014-beb6dc3fedbf")
                    .contentType("application/pdf")
                    .createdAt(OffsetDateTime.parse("2023-06-01T10:00:00.00000Z"))
                    .documentId("40bc547a-7f96-4cd5-926a-da4842671e88")
                    .documentType(PortingAdditionalDocument.DocumentType.INVOICE)
                    .filename("invoice_june.pdf")
                    .portingOrderId("9d7b3b8e-4e67-4837-9c44-d110cd2c82a1")
                    .recordType("porting_additional_document")
                    .rejectDetails(null)
                    .rejectReason(null)
                    .updatedAt(OffsetDateTime.parse("2023-06-01T10:05:00.00000Z"))
                    .validationStatus(PortingAdditionalDocument.ValidationStatus.VALIDATED)
                    .build(),
                PortingAdditionalDocument.builder()
                    .id("8f3e2d1c-9a0b-4c5d-8e7f-000000000002")
                    .contentType("application/pdf")
                    .createdAt(OffsetDateTime.parse("2023-06-01T10:00:00.00000Z"))
                    .documentId("c1a2b3d4-0000-4000-8000-000000000001")
                    .documentType(PortingAdditionalDocument.DocumentType.LOA)
                    .filename("loa_signed.pdf")
                    .portingOrderId("9d7b3b8e-4e67-4837-9c44-d110cd2c82a1")
                    .recordType("porting_additional_document")
                    .rejectDetails(null)
                    .rejectReason(null)
                    .updatedAt(OffsetDateTime.parse("2023-06-01T10:00:00.00000Z"))
                    .validationStatus(PortingAdditionalDocument.ValidationStatus.PENDING)
                    .build(),
            )
        assertThat(additionalDocumentListPageResponse.meta())
            .contains(
                PaginationMeta.builder()
                    .pageNumber(1L)
                    .totalPages(1L)
                    .pageSize(25L)
                    .totalResults(2L)
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val additionalDocumentListPageResponse =
            AdditionalDocumentListPageResponse.builder()
                .addData(
                    PortingAdditionalDocument.builder()
                        .id("2acd1061-33cb-49b8-8014-beb6dc3fedbf")
                        .contentType("application/pdf")
                        .createdAt(OffsetDateTime.parse("2023-06-01T10:00:00.00000Z"))
                        .documentId("40bc547a-7f96-4cd5-926a-da4842671e88")
                        .documentType(PortingAdditionalDocument.DocumentType.INVOICE)
                        .filename("invoice_june.pdf")
                        .portingOrderId("9d7b3b8e-4e67-4837-9c44-d110cd2c82a1")
                        .recordType("porting_additional_document")
                        .rejectDetails(null)
                        .rejectReason(null)
                        .updatedAt(OffsetDateTime.parse("2023-06-01T10:05:00.00000Z"))
                        .validationStatus(PortingAdditionalDocument.ValidationStatus.VALIDATED)
                        .build()
                )
                .addData(
                    PortingAdditionalDocument.builder()
                        .id("8f3e2d1c-9a0b-4c5d-8e7f-000000000002")
                        .contentType("application/pdf")
                        .createdAt(OffsetDateTime.parse("2023-06-01T10:00:00.00000Z"))
                        .documentId("c1a2b3d4-0000-4000-8000-000000000001")
                        .documentType(PortingAdditionalDocument.DocumentType.LOA)
                        .filename("loa_signed.pdf")
                        .portingOrderId("9d7b3b8e-4e67-4837-9c44-d110cd2c82a1")
                        .recordType("porting_additional_document")
                        .rejectDetails(null)
                        .rejectReason(null)
                        .updatedAt(OffsetDateTime.parse("2023-06-01T10:00:00.00000Z"))
                        .validationStatus(PortingAdditionalDocument.ValidationStatus.PENDING)
                        .build()
                )
                .meta(
                    PaginationMeta.builder()
                        .pageNumber(1L)
                        .totalPages(1L)
                        .pageSize(25L)
                        .totalResults(2L)
                        .build()
                )
                .build()

        val roundtrippedAdditionalDocumentListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(additionalDocumentListPageResponse),
                jacksonTypeRef<AdditionalDocumentListPageResponse>(),
            )

        assertThat(roundtrippedAdditionalDocumentListPageResponse)
            .isEqualTo(additionalDocumentListPageResponse)
    }
}
