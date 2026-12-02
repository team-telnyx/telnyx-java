// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.sttintegrations

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SttIntegrationReplaceParamsTest {

    @Test
    fun create() {
        SttIntegrationReplaceParams.builder()
            .id("id")
            .updateCommunitySttEngineRequest(
                UpdateCommunitySttEngineRequest.builder()
                    .connectTimeoutMs(0L)
                    .contactEmail("stt-oncall@example.com")
                    .dataRetentionPolicyUrl("data_retention_policy_url")
                    .defaultModel("v2")
                    .documentationUrl("https://example.com")
                    .fallbackEngine("fallback_engine")
                    .addModel(
                        CommunitySttEngineModel.builder()
                            .name("v1")
                            .addSupportedLanguage("en")
                            .build()
                    )
                    .addModel(
                        CommunitySttEngineModel.builder()
                            .name("v2")
                            .addSupportedLanguage("en")
                            .addSupportedLanguage("es")
                            .build()
                    )
                    .name("name")
                    .supportedEncodings(listOf())
                    .supportedSampleRates(listOf())
                    .visibility(CommunitySttEngineVisibility.PRIVATE)
                    .websocketUrl("wss://stt.example.com/stream")
                    .build()
            )
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            SttIntegrationReplaceParams.builder()
                .id("id")
                .updateCommunitySttEngineRequest(UpdateCommunitySttEngineRequest.builder().build())
                .build()

        assertThat(params._pathParam(0)).isEqualTo("id")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            SttIntegrationReplaceParams.builder()
                .id("id")
                .updateCommunitySttEngineRequest(
                    UpdateCommunitySttEngineRequest.builder()
                        .connectTimeoutMs(0L)
                        .contactEmail("stt-oncall@example.com")
                        .dataRetentionPolicyUrl("data_retention_policy_url")
                        .defaultModel("v2")
                        .documentationUrl("https://example.com")
                        .fallbackEngine("fallback_engine")
                        .addModel(
                            CommunitySttEngineModel.builder()
                                .name("v1")
                                .addSupportedLanguage("en")
                                .build()
                        )
                        .addModel(
                            CommunitySttEngineModel.builder()
                                .name("v2")
                                .addSupportedLanguage("en")
                                .addSupportedLanguage("es")
                                .build()
                        )
                        .name("name")
                        .supportedEncodings(listOf())
                        .supportedSampleRates(listOf())
                        .visibility(CommunitySttEngineVisibility.PRIVATE)
                        .websocketUrl("wss://stt.example.com/stream")
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body)
            .isEqualTo(
                UpdateCommunitySttEngineRequest.builder()
                    .connectTimeoutMs(0L)
                    .contactEmail("stt-oncall@example.com")
                    .dataRetentionPolicyUrl("data_retention_policy_url")
                    .defaultModel("v2")
                    .documentationUrl("https://example.com")
                    .fallbackEngine("fallback_engine")
                    .addModel(
                        CommunitySttEngineModel.builder()
                            .name("v1")
                            .addSupportedLanguage("en")
                            .build()
                    )
                    .addModel(
                        CommunitySttEngineModel.builder()
                            .name("v2")
                            .addSupportedLanguage("en")
                            .addSupportedLanguage("es")
                            .build()
                    )
                    .name("name")
                    .supportedEncodings(listOf())
                    .supportedSampleRates(listOf())
                    .visibility(CommunitySttEngineVisibility.PRIVATE)
                    .websocketUrl("wss://stt.example.com/stream")
                    .build()
            )
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            SttIntegrationReplaceParams.builder()
                .id("id")
                .updateCommunitySttEngineRequest(UpdateCommunitySttEngineRequest.builder().build())
                .build()

        val body = params._body()

        assertThat(body).isEqualTo(UpdateCommunitySttEngineRequest.builder().build())
    }
}
