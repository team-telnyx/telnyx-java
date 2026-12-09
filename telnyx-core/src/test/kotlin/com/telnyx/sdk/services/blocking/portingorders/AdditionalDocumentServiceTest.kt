// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking.portingorders

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClient
import com.telnyx.sdk.models.portingorders.additionaldocuments.AdditionalDocumentCreateParams
import com.telnyx.sdk.models.portingorders.additionaldocuments.AdditionalDocumentDeleteParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class AdditionalDocumentServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val additionalDocumentService = client.portingOrders().additionalDocuments()

        val additionalDocument =
            additionalDocumentService.create(
                AdditionalDocumentCreateParams.builder()
                    .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .addAdditionalDocument(
                        AdditionalDocumentCreateParams.AdditionalDocument.builder()
                            .documentId("40bc547a-7f96-4cd5-926a-da4842671e88")
                            .documentType(
                                AdditionalDocumentCreateParams.AdditionalDocument.DocumentType
                                    .INVOICE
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
            )

        additionalDocument.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val additionalDocumentService = client.portingOrders().additionalDocuments()

        val page = additionalDocumentService.list("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")

        page.response().validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val additionalDocumentService = client.portingOrders().additionalDocuments()

        additionalDocumentService.delete(
            AdditionalDocumentDeleteParams.builder()
                .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .additionalDocumentId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .build()
        )
    }
}
