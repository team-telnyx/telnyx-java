// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.sttintegrations

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UpdateCommunitySttEngineRequestTest {

    @Test
    fun create() {
        val updateCommunitySttEngineRequest =
            UpdateCommunitySttEngineRequest.builder()
                .connectTimeoutMs(0L)
                .contactEmail("contact_email")
                .dataRetentionPolicyUrl("data_retention_policy_url")
                .defaultModel("v2")
                .documentationUrl("https://example.com")
                .fallbackEngine("fallback_engine")
                .addModel(
                    CommunitySttEngineModel.builder().name("v1").addSupportedLanguage("en").build()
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

        assertThat(updateCommunitySttEngineRequest.connectTimeoutMs()).contains(0L)
        assertThat(updateCommunitySttEngineRequest.contactEmail()).contains("contact_email")
        assertThat(updateCommunitySttEngineRequest.dataRetentionPolicyUrl())
            .contains("data_retention_policy_url")
        assertThat(updateCommunitySttEngineRequest.defaultModel()).contains("v2")
        assertThat(updateCommunitySttEngineRequest.documentationUrl())
            .contains("https://example.com")
        assertThat(updateCommunitySttEngineRequest.fallbackEngine()).contains("fallback_engine")
        assertThat(updateCommunitySttEngineRequest.models().getOrNull())
            .containsExactly(
                CommunitySttEngineModel.builder().name("v1").addSupportedLanguage("en").build(),
                CommunitySttEngineModel.builder()
                    .name("v2")
                    .addSupportedLanguage("en")
                    .addSupportedLanguage("es")
                    .build(),
            )
        assertThat(updateCommunitySttEngineRequest.name()).contains("name")
        assertThat(updateCommunitySttEngineRequest.supportedEncodings().getOrNull())
            .containsExactly()
        assertThat(updateCommunitySttEngineRequest.supportedSampleRates().getOrNull())
            .containsExactly()
        assertThat(updateCommunitySttEngineRequest.visibility())
            .contains(CommunitySttEngineVisibility.PRIVATE)
        assertThat(updateCommunitySttEngineRequest.websocketUrl())
            .contains("wss://stt.example.com/stream")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val updateCommunitySttEngineRequest =
            UpdateCommunitySttEngineRequest.builder()
                .connectTimeoutMs(0L)
                .contactEmail("contact_email")
                .dataRetentionPolicyUrl("data_retention_policy_url")
                .defaultModel("v2")
                .documentationUrl("https://example.com")
                .fallbackEngine("fallback_engine")
                .addModel(
                    CommunitySttEngineModel.builder().name("v1").addSupportedLanguage("en").build()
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

        val roundtrippedUpdateCommunitySttEngineRequest =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(updateCommunitySttEngineRequest),
                jacksonTypeRef<UpdateCommunitySttEngineRequest>(),
            )

        assertThat(roundtrippedUpdateCommunitySttEngineRequest)
            .isEqualTo(updateCommunitySttEngineRequest)
    }
}
