// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.conversations.quality

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class QualityGetParamsTest {

    @Test
    fun create() {
        QualityGetParams.builder().conversationId("1d3c7b9a-5e2f-4a61-8b0d-7c9e2f4a6b13").build()
    }

    @Test
    fun pathParams() {
        val params =
            QualityGetParams.builder()
                .conversationId("1d3c7b9a-5e2f-4a61-8b0d-7c9e2f4a6b13")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("1d3c7b9a-5e2f-4a61-8b0d-7c9e2f4a6b13")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }
}
