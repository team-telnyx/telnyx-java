// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.portingorders

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClientAsync
import com.telnyx.sdk.models.portingorders.additionaldocuments.AdditionalDocumentCreateParams
import com.telnyx.sdk.models.portingorders.additionaldocuments.AdditionalDocumentDeleteParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class AdditionalDocumentServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val additionalDocumentServiceAsync = client.portingOrders().additionalDocuments()

        val additionalDocumentFuture =
            additionalDocumentServiceAsync.create(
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

        val additionalDocument = additionalDocumentFuture.get()
        additionalDocument.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val additionalDocumentServiceAsync = client.portingOrders().additionalDocuments()

        val pageFuture = additionalDocumentServiceAsync.list("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")

        val page = pageFuture.get()
        page.response().validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val additionalDocumentServiceAsync = client.portingOrders().additionalDocuments()

        val future =
            additionalDocumentServiceAsync.delete(
                AdditionalDocumentDeleteParams.builder()
                    .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .additionalDocumentId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .build()
            )

        val response = future.get()
    }
}
