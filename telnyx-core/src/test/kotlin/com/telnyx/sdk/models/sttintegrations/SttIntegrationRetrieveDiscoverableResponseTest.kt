// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.sttintegrations

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SttIntegrationRetrieveDiscoverableResponseTest {

    @Test
    fun create() {
        val sttIntegrationRetrieveDiscoverableResponse =
            SttIntegrationRetrieveDiscoverableResponse.builder()
                .addData(
                    SttIntegrationRetrieveDiscoverableResponse.Data.builder()
                        .id("id")
                        .defaultModel("v2")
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
                        .status(CommunitySttEngineStatus.DRAFT)
                        .visibility(CommunitySttEngineVisibility.PRIVATE)
                        .websocketUrl("websocket_url")
                        .connectTimeoutMs(0L)
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .dataRetentionPolicyUrl("data_retention_policy_url")
                        .documentationUrl("documentation_url")
                        .addSupportedEncoding("string")
                        .addSupportedSampleRate(0L)
                        .build()
                )
                .meta(
                    CommunitySttEngineListMeta.builder()
                        .pageNumber(0L)
                        .pageSize(0L)
                        .totalPages(0L)
                        .totalResults(0L)
                        .build()
                )
                .build()

        assertThat(sttIntegrationRetrieveDiscoverableResponse.data())
            .containsExactly(
                SttIntegrationRetrieveDiscoverableResponse.Data.builder()
                    .id("id")
                    .defaultModel("v2")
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
                    .status(CommunitySttEngineStatus.DRAFT)
                    .visibility(CommunitySttEngineVisibility.PRIVATE)
                    .websocketUrl("websocket_url")
                    .connectTimeoutMs(0L)
                    .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .dataRetentionPolicyUrl("data_retention_policy_url")
                    .documentationUrl("documentation_url")
                    .addSupportedEncoding("string")
                    .addSupportedSampleRate(0L)
                    .build()
            )
        assertThat(sttIntegrationRetrieveDiscoverableResponse.meta())
            .isEqualTo(
                CommunitySttEngineListMeta.builder()
                    .pageNumber(0L)
                    .pageSize(0L)
                    .totalPages(0L)
                    .totalResults(0L)
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val sttIntegrationRetrieveDiscoverableResponse =
            SttIntegrationRetrieveDiscoverableResponse.builder()
                .addData(
                    SttIntegrationRetrieveDiscoverableResponse.Data.builder()
                        .id("id")
                        .defaultModel("v2")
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
                        .status(CommunitySttEngineStatus.DRAFT)
                        .visibility(CommunitySttEngineVisibility.PRIVATE)
                        .websocketUrl("websocket_url")
                        .connectTimeoutMs(0L)
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .dataRetentionPolicyUrl("data_retention_policy_url")
                        .documentationUrl("documentation_url")
                        .addSupportedEncoding("string")
                        .addSupportedSampleRate(0L)
                        .build()
                )
                .meta(
                    CommunitySttEngineListMeta.builder()
                        .pageNumber(0L)
                        .pageSize(0L)
                        .totalPages(0L)
                        .totalResults(0L)
                        .build()
                )
                .build()

        val roundtrippedSttIntegrationRetrieveDiscoverableResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(sttIntegrationRetrieveDiscoverableResponse),
                jacksonTypeRef<SttIntegrationRetrieveDiscoverableResponse>(),
            )

        assertThat(roundtrippedSttIntegrationRetrieveDiscoverableResponse)
            .isEqualTo(sttIntegrationRetrieveDiscoverableResponse)
    }
}
