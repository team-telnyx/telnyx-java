// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.voicesamples

import com.telnyx.sdk.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class VoiceSampleRetrieveReferenceParamsTest {

    @Test
    fun create() {
        VoiceSampleRetrieveReferenceParams.builder()
            .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
            .language("language")
            .modelId(VoiceSampleRetrieveReferenceParams.ModelId.QWEN3_TTS)
            .provider(VoiceSampleRetrieveReferenceParams.Provider.TELNYX)
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            VoiceSampleRetrieveReferenceParams.builder()
                .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun queryParams() {
        val params =
            VoiceSampleRetrieveReferenceParams.builder()
                .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .language("language")
                .modelId(VoiceSampleRetrieveReferenceParams.ModelId.QWEN3_TTS)
                .provider(VoiceSampleRetrieveReferenceParams.Provider.TELNYX)
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("language", "language")
                    .put("model_id", "Qwen3TTS")
                    .put("provider", "telnyx")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params =
            VoiceSampleRetrieveReferenceParams.builder()
                .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
