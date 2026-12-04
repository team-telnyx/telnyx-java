// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.messagingprofiles

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import java.time.OffsetDateTime
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class MessagingProfileTest {

    @Test
    fun create() {
        val messagingProfile =
            MessagingProfile.builder()
                .id("3fa85f64-5717-4562-b3fc-2c963f66afa6")
                .aiAssistantId("ai_assistant-a80a9d4a-728c-4593-852c-2e93ad890000")
                .alphaSender("sqF")
                .createdAt(OffsetDateTime.parse("2019-01-23T18:10:02.574Z"))
                .dailySpendLimit("100.00")
                .dailySpendLimitEnabled(false)
                .enabled(true)
                .features(
                    MessagingProfileFeatures.builder()
                        .aiOptOutDetectionEnabled(true)
                        .autoChunkLongMessages(true)
                        .build()
                )
                .healthWebhookUrl(null)
                .mm7Metadata(
                    Mm7Metadata.builder()
                        .mm7FailoverWebhookUrl("https://backup.example.com/hooks")
                        .mm7WebhookUrl("https://www.example.com/hooks")
                        .build()
                )
                .mmsFallBackToSms(false)
                .mmsTranscoding(false)
                .mobileOnly(false)
                .name("Profile for Messages")
                .numberPoolSettings(
                    NumberPoolSettings.builder()
                        .longCodeWeight(2.0)
                        .skipUnhealthy(false)
                        .tollFreeWeight(10.0)
                        .geomatch(false)
                        .stickySender(true)
                        .build()
                )
                .organizationId("organization_id")
                .recordType(MessagingProfile.RecordType.MESSAGING_PROFILE)
                .redactionEnabled(false)
                .redactionLevel(2L)
                .resourceGroupId("resource_group_id")
                .smartEncoding(true)
                .updatedAt(OffsetDateTime.parse("2019-01-23T18:10:02.574Z"))
                .urlShortenerSettings(
                    UrlShortenerSettings.builder()
                        .domain("example.ex")
                        .prefix("cmpny")
                        .preventAdditionalSegments(true)
                        .replaceBlacklistOnly(true)
                        .sendWebhooks(false)
                        .build()
                )
                .v1Secret("rP1VamejkU2v0qIUxntqLW2c")
                .webhookApiVersion(MessagingProfile.WebhookApiVersion.V2)
                .webhookFailoverUrl("https://backup.example.com/hooks")
                .webhookUrl("https://www.example.com/hooks")
                .addWhitelistedDestination("US")
                .build()

        assertThat(messagingProfile.id()).contains("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        assertThat(messagingProfile.aiAssistantId())
            .contains("ai_assistant-a80a9d4a-728c-4593-852c-2e93ad890000")
        assertThat(messagingProfile.alphaSender()).contains("sqF")
        assertThat(messagingProfile.createdAt())
            .contains(OffsetDateTime.parse("2019-01-23T18:10:02.574Z"))
        assertThat(messagingProfile.dailySpendLimit()).contains("100.00")
        assertThat(messagingProfile.dailySpendLimitEnabled()).contains(false)
        assertThat(messagingProfile.enabled()).contains(true)
        assertThat(messagingProfile.features())
            .contains(
                MessagingProfileFeatures.builder()
                    .aiOptOutDetectionEnabled(true)
                    .autoChunkLongMessages(true)
                    .build()
            )
        assertThat(messagingProfile.healthWebhookUrl()).isEmpty
        assertThat(messagingProfile.mm7Metadata())
            .contains(
                Mm7Metadata.builder()
                    .mm7FailoverWebhookUrl("https://backup.example.com/hooks")
                    .mm7WebhookUrl("https://www.example.com/hooks")
                    .build()
            )
        assertThat(messagingProfile.mmsFallBackToSms()).contains(false)
        assertThat(messagingProfile.mmsTranscoding()).contains(false)
        assertThat(messagingProfile.mobileOnly()).contains(false)
        assertThat(messagingProfile.name()).contains("Profile for Messages")
        assertThat(messagingProfile.numberPoolSettings())
            .contains(
                NumberPoolSettings.builder()
                    .longCodeWeight(2.0)
                    .skipUnhealthy(false)
                    .tollFreeWeight(10.0)
                    .geomatch(false)
                    .stickySender(true)
                    .build()
            )
        assertThat(messagingProfile.organizationId()).contains("organization_id")
        assertThat(messagingProfile.recordType())
            .contains(MessagingProfile.RecordType.MESSAGING_PROFILE)
        assertThat(messagingProfile.redactionEnabled()).contains(false)
        assertThat(messagingProfile.redactionLevel()).contains(2L)
        assertThat(messagingProfile.resourceGroupId()).contains("resource_group_id")
        assertThat(messagingProfile.smartEncoding()).contains(true)
        assertThat(messagingProfile.updatedAt())
            .contains(OffsetDateTime.parse("2019-01-23T18:10:02.574Z"))
        assertThat(messagingProfile.urlShortenerSettings())
            .contains(
                UrlShortenerSettings.builder()
                    .domain("example.ex")
                    .prefix("cmpny")
                    .preventAdditionalSegments(true)
                    .replaceBlacklistOnly(true)
                    .sendWebhooks(false)
                    .build()
            )
        assertThat(messagingProfile.v1Secret()).contains("rP1VamejkU2v0qIUxntqLW2c")
        assertThat(messagingProfile.webhookApiVersion())
            .contains(MessagingProfile.WebhookApiVersion.V2)
        assertThat(messagingProfile.webhookFailoverUrl())
            .contains("https://backup.example.com/hooks")
        assertThat(messagingProfile.webhookUrl()).contains("https://www.example.com/hooks")
        assertThat(messagingProfile.whitelistedDestinations().getOrNull()).containsExactly("US")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val messagingProfile =
            MessagingProfile.builder()
                .id("3fa85f64-5717-4562-b3fc-2c963f66afa6")
                .aiAssistantId("ai_assistant-a80a9d4a-728c-4593-852c-2e93ad890000")
                .alphaSender("sqF")
                .createdAt(OffsetDateTime.parse("2019-01-23T18:10:02.574Z"))
                .dailySpendLimit("100.00")
                .dailySpendLimitEnabled(false)
                .enabled(true)
                .features(
                    MessagingProfileFeatures.builder()
                        .aiOptOutDetectionEnabled(true)
                        .autoChunkLongMessages(true)
                        .build()
                )
                .healthWebhookUrl(null)
                .mm7Metadata(
                    Mm7Metadata.builder()
                        .mm7FailoverWebhookUrl("https://backup.example.com/hooks")
                        .mm7WebhookUrl("https://www.example.com/hooks")
                        .build()
                )
                .mmsFallBackToSms(false)
                .mmsTranscoding(false)
                .mobileOnly(false)
                .name("Profile for Messages")
                .numberPoolSettings(
                    NumberPoolSettings.builder()
                        .longCodeWeight(2.0)
                        .skipUnhealthy(false)
                        .tollFreeWeight(10.0)
                        .geomatch(false)
                        .stickySender(true)
                        .build()
                )
                .organizationId("organization_id")
                .recordType(MessagingProfile.RecordType.MESSAGING_PROFILE)
                .redactionEnabled(false)
                .redactionLevel(2L)
                .resourceGroupId("resource_group_id")
                .smartEncoding(true)
                .updatedAt(OffsetDateTime.parse("2019-01-23T18:10:02.574Z"))
                .urlShortenerSettings(
                    UrlShortenerSettings.builder()
                        .domain("example.ex")
                        .prefix("cmpny")
                        .preventAdditionalSegments(true)
                        .replaceBlacklistOnly(true)
                        .sendWebhooks(false)
                        .build()
                )
                .v1Secret("rP1VamejkU2v0qIUxntqLW2c")
                .webhookApiVersion(MessagingProfile.WebhookApiVersion.V2)
                .webhookFailoverUrl("https://backup.example.com/hooks")
                .webhookUrl("https://www.example.com/hooks")
                .addWhitelistedDestination("US")
                .build()

        val roundtrippedMessagingProfile =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(messagingProfile),
                jacksonTypeRef<MessagingProfile>(),
            )

        assertThat(roundtrippedMessagingProfile).isEqualTo(messagingProfile)
    }
}
