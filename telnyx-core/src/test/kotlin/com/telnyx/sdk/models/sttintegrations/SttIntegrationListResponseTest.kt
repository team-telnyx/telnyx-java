// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.sttintegrations

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SttIntegrationListResponseTest {

    @Test
    fun create() {
        val sttIntegrationListResponse =
            SttIntegrationListResponse.builder()
                .addData(
                    CommunitySttEngine.builder()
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
                        .organizationId("organization_id")
                        .status(CommunitySttEngineStatus.DRAFT)
                        .userId("user_id")
                        .visibility(CommunitySttEngineVisibility.PRIVATE)
                        .websocketUrl("websocket_url")
                        .connectTimeoutMs(0L)
                        .contactEmail("contact_email")
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .dataRetentionPolicyUrl("data_retention_policy_url")
                        .documentationUrl("documentation_url")
                        .fallbackEngine("fallback_engine")
                        .reviewNotes("review_notes")
                        .reviewStatus(CommunitySttEngine.ReviewStatus.PENDING)
                        .reviewedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .addSupportedEncoding("string")
                        .addSupportedSampleRate(0L)
                        .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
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

        assertThat(sttIntegrationListResponse.data())
            .containsExactly(
                CommunitySttEngine.builder()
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
                    .organizationId("organization_id")
                    .status(CommunitySttEngineStatus.DRAFT)
                    .userId("user_id")
                    .visibility(CommunitySttEngineVisibility.PRIVATE)
                    .websocketUrl("websocket_url")
                    .connectTimeoutMs(0L)
                    .contactEmail("contact_email")
                    .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .dataRetentionPolicyUrl("data_retention_policy_url")
                    .documentationUrl("documentation_url")
                    .fallbackEngine("fallback_engine")
                    .reviewNotes("review_notes")
                    .reviewStatus(CommunitySttEngine.ReviewStatus.PENDING)
                    .reviewedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .addSupportedEncoding("string")
                    .addSupportedSampleRate(0L)
                    .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )
        assertThat(sttIntegrationListResponse.meta())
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
        val sttIntegrationListResponse =
            SttIntegrationListResponse.builder()
                .addData(
                    CommunitySttEngine.builder()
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
                        .organizationId("organization_id")
                        .status(CommunitySttEngineStatus.DRAFT)
                        .userId("user_id")
                        .visibility(CommunitySttEngineVisibility.PRIVATE)
                        .websocketUrl("websocket_url")
                        .connectTimeoutMs(0L)
                        .contactEmail("contact_email")
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .dataRetentionPolicyUrl("data_retention_policy_url")
                        .documentationUrl("documentation_url")
                        .fallbackEngine("fallback_engine")
                        .reviewNotes("review_notes")
                        .reviewStatus(CommunitySttEngine.ReviewStatus.PENDING)
                        .reviewedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .addSupportedEncoding("string")
                        .addSupportedSampleRate(0L)
                        .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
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

        val roundtrippedSttIntegrationListResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(sttIntegrationListResponse),
                jacksonTypeRef<SttIntegrationListResponse>(),
            )

        assertThat(roundtrippedSttIntegrationListResponse).isEqualTo(sttIntegrationListResponse)
    }
}
