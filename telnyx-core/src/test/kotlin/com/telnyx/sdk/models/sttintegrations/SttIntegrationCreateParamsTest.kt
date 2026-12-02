// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.sttintegrations

import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SttIntegrationCreateParamsTest {

    @Test
    fun create() {
        SttIntegrationCreateParams.builder()
            .addModel(
                CommunitySttEngineModel.builder().name("v1").addSupportedLanguage("en").build()
            )
            .name("my-transcription-engine")
            .websocketUrl("wss://stt.example.com/stream")
            .connectTimeoutMs(0L)
            .contactEmail("contact_email")
            .dataRetentionPolicyUrl("data_retention_policy_url")
            .defaultModel("v2")
            .documentationUrl("https://stt.example.com/docs")
            .fallbackEngine("fallback_engine")
            .addSupportedEncoding(SttIntegrationCreateParams.SupportedEncoding.LINEAR16)
            .addSupportedEncoding(SttIntegrationCreateParams.SupportedEncoding.LINEAR32)
            .addSupportedSampleRate(8000L)
            .addSupportedSampleRate(16000L)
            .visibility(CommunitySttEngineVisibility.PRIVATE)
            .build()
    }

    @Test
    fun body() {
        val params =
            SttIntegrationCreateParams.builder()
                .addModel(
                    CommunitySttEngineModel.builder().name("v1").addSupportedLanguage("en").build()
                )
                .name("my-transcription-engine")
                .websocketUrl("wss://stt.example.com/stream")
                .connectTimeoutMs(0L)
                .contactEmail("contact_email")
                .dataRetentionPolicyUrl("data_retention_policy_url")
                .defaultModel("v2")
                .documentationUrl("https://stt.example.com/docs")
                .fallbackEngine("fallback_engine")
                .addSupportedEncoding(SttIntegrationCreateParams.SupportedEncoding.LINEAR16)
                .addSupportedEncoding(SttIntegrationCreateParams.SupportedEncoding.LINEAR32)
                .addSupportedSampleRate(8000L)
                .addSupportedSampleRate(16000L)
                .visibility(CommunitySttEngineVisibility.PRIVATE)
                .build()

        val body = params._body()

        assertThat(body.models())
            .containsExactly(
                CommunitySttEngineModel.builder().name("v1").addSupportedLanguage("en").build()
            )
        assertThat(body.name()).isEqualTo("my-transcription-engine")
        assertThat(body.websocketUrl()).isEqualTo("wss://stt.example.com/stream")
        assertThat(body.connectTimeoutMs()).contains(0L)
        assertThat(body.contactEmail()).contains("contact_email")
        assertThat(body.dataRetentionPolicyUrl()).contains("data_retention_policy_url")
        assertThat(body.defaultModel()).contains("v2")
        assertThat(body.documentationUrl()).contains("https://stt.example.com/docs")
        assertThat(body.fallbackEngine()).contains("fallback_engine")
        assertThat(body.supportedEncodings().getOrNull())
            .containsExactly(
                SttIntegrationCreateParams.SupportedEncoding.LINEAR16,
                SttIntegrationCreateParams.SupportedEncoding.LINEAR32,
            )
        assertThat(body.supportedSampleRates().getOrNull()).containsExactly(8000L, 16000L)
        assertThat(body.visibility()).contains(CommunitySttEngineVisibility.PRIVATE)
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            SttIntegrationCreateParams.builder()
                .addModel(CommunitySttEngineModel.builder().name("v1").build())
                .name("my-transcription-engine")
                .websocketUrl("wss://stt.example.com/stream")
                .build()

        val body = params._body()

        assertThat(body.models())
            .containsExactly(CommunitySttEngineModel.builder().name("v1").build())
        assertThat(body.name()).isEqualTo("my-transcription-engine")
        assertThat(body.websocketUrl()).isEqualTo("wss://stt.example.com/stream")
    }
}
