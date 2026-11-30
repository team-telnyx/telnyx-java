// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.sttintegrations

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import java.time.OffsetDateTime
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CommunitySttEngineTest {

    @Test
    fun create() {
        val communitySttEngine =
            CommunitySttEngine.builder()
                .id("id")
                .defaultModel("v2")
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

        assertThat(communitySttEngine.id()).isEqualTo("id")
        assertThat(communitySttEngine.defaultModel()).isEqualTo("v2")
        assertThat(communitySttEngine.models())
            .containsExactly(
                CommunitySttEngineModel.builder().name("v1").addSupportedLanguage("en").build(),
                CommunitySttEngineModel.builder()
                    .name("v2")
                    .addSupportedLanguage("en")
                    .addSupportedLanguage("es")
                    .build(),
            )
        assertThat(communitySttEngine.name()).isEqualTo("name")
        assertThat(communitySttEngine.organizationId()).isEqualTo("organization_id")
        assertThat(communitySttEngine.status()).isEqualTo(CommunitySttEngineStatus.DRAFT)
        assertThat(communitySttEngine.userId()).isEqualTo("user_id")
        assertThat(communitySttEngine.visibility()).isEqualTo(CommunitySttEngineVisibility.PRIVATE)
        assertThat(communitySttEngine.websocketUrl()).isEqualTo("websocket_url")
        assertThat(communitySttEngine.connectTimeoutMs()).contains(0L)
        assertThat(communitySttEngine.contactEmail()).contains("contact_email")
        assertThat(communitySttEngine.createdAt())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(communitySttEngine.dataRetentionPolicyUrl())
            .contains("data_retention_policy_url")
        assertThat(communitySttEngine.documentationUrl()).contains("documentation_url")
        assertThat(communitySttEngine.fallbackEngine()).contains("fallback_engine")
        assertThat(communitySttEngine.reviewNotes()).contains("review_notes")
        assertThat(communitySttEngine.reviewStatus())
            .contains(CommunitySttEngine.ReviewStatus.PENDING)
        assertThat(communitySttEngine.reviewedAt())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(communitySttEngine.supportedEncodings().getOrNull()).containsExactly("string")
        assertThat(communitySttEngine.supportedSampleRates().getOrNull()).containsExactly(0L)
        assertThat(communitySttEngine.updatedAt())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val communitySttEngine =
            CommunitySttEngine.builder()
                .id("id")
                .defaultModel("v2")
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

        val roundtrippedCommunitySttEngine =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(communitySttEngine),
                jacksonTypeRef<CommunitySttEngine>(),
            )

        assertThat(roundtrippedCommunitySttEngine).isEqualTo(communitySttEngine)
    }
}
