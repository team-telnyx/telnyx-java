// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.portingorders.additionaldocuments

import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AdditionalDocumentCreateParamsTest {

    @Test
    fun create() {
        AdditionalDocumentCreateParams.builder()
            .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
            .addAdditionalDocument(
                AdditionalDocumentCreateParams.AdditionalDocument.builder()
                    .documentId("40bc547a-7f96-4cd5-926a-da4842671e88")
                    .documentType(
                        AdditionalDocumentCreateParams.AdditionalDocument.DocumentType.INVOICE
                    )
                    .build()
            )
            .addAdditionalDocument(
                AdditionalDocumentCreateParams.AdditionalDocument.builder()
                    .documentId("c1a2b3d4-0000-4000-8000-000000000001")
                    .documentType(
                        AdditionalDocumentCreateParams.AdditionalDocument.DocumentType.LOA
                    )
                    .build()
            )
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            AdditionalDocumentCreateParams.builder()
                .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            AdditionalDocumentCreateParams.builder()
                .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .addAdditionalDocument(
                    AdditionalDocumentCreateParams.AdditionalDocument.builder()
                        .documentId("40bc547a-7f96-4cd5-926a-da4842671e88")
                        .documentType(
                            AdditionalDocumentCreateParams.AdditionalDocument.DocumentType.INVOICE
                        )
                        .build()
                )
                .addAdditionalDocument(
                    AdditionalDocumentCreateParams.AdditionalDocument.builder()
                        .documentId("c1a2b3d4-0000-4000-8000-000000000001")
                        .documentType(
                            AdditionalDocumentCreateParams.AdditionalDocument.DocumentType.LOA
                        )
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body.additionalDocuments().getOrNull())
            .containsExactly(
                AdditionalDocumentCreateParams.AdditionalDocument.builder()
                    .documentId("40bc547a-7f96-4cd5-926a-da4842671e88")
                    .documentType(
                        AdditionalDocumentCreateParams.AdditionalDocument.DocumentType.INVOICE
                    )
                    .build(),
                AdditionalDocumentCreateParams.AdditionalDocument.builder()
                    .documentId("c1a2b3d4-0000-4000-8000-000000000001")
                    .documentType(
                        AdditionalDocumentCreateParams.AdditionalDocument.DocumentType.LOA
                    )
                    .build(),
            )
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            AdditionalDocumentCreateParams.builder()
                .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .build()

        val body = params._body()
    }
}
