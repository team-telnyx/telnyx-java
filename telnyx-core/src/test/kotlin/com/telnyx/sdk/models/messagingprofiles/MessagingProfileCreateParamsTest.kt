// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.messagingprofiles

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class MessagingProfileCreateParamsTest {

    @Test
    fun create() {
        MessagingProfileCreateParams.builder()
            .name("My name")
            .addWhitelistedDestination("US")
            .aiAssistantId("ai_assistant-a80a9d4a-728c-4593-852c-2e93ad890000")
            .alphaSender("sqF")
            .dailySpendLimit("269125115713")
            .dailySpendLimitEnabled(true)
            .enabled(true)
            .features(
                MessagingProfileFeatures.builder()
                    .aiOptOutDetectionEnabled(true)
                    .autoChunkLongMessages(true)
                    .build()
            )
            .healthWebhookUrl("health_webhook_url")
            .mm7Metadata(
                Mm7Metadata.builder()
                    .mm7FailoverWebhookUrl("https://backup.example.com/hooks")
                    .mm7WebhookUrl("https://www.example.com/hooks")
                    .build()
            )
            .mmsFallBackToSms(true)
            .mmsTranscoding(true)
            .mobileOnly(true)
            .numberPoolSettings(
                NumberPoolSettings.builder()
                    .longCodeWeight(1.0)
                    .skipUnhealthy(true)
                    .tollFreeWeight(10.0)
                    .geomatch(false)
                    .stickySender(false)
                    .build()
            )
            .redactionEnabled(true)
            .redactionLevel(0L)
            .resourceGroupId("resource_group_id")
            .smartEncoding(true)
            .urlShortenerSettings(
                UrlShortenerSettings.builder()
                    .domain("example.ex")
                    .prefix("")
                    .preventAdditionalSegments(true)
                    .replaceBlacklistOnly(true)
                    .sendWebhooks(false)
                    .build()
            )
            .webhookApiVersion(MessagingProfileCreateParams.WebhookApiVersion.V2)
            .webhookFailoverUrl("https://backup.example.com/hooks")
            .webhookUrl("https://www.example.com/hooks")
            .build()
    }

    @Test
    fun body() {
        val params =
            MessagingProfileCreateParams.builder()
                .name("My name")
                .addWhitelistedDestination("US")
                .aiAssistantId("ai_assistant-a80a9d4a-728c-4593-852c-2e93ad890000")
                .alphaSender("sqF")
                .dailySpendLimit("269125115713")
                .dailySpendLimitEnabled(true)
                .enabled(true)
                .features(
                    MessagingProfileFeatures.builder()
                        .aiOptOutDetectionEnabled(true)
                        .autoChunkLongMessages(true)
                        .build()
                )
                .healthWebhookUrl("health_webhook_url")
                .mm7Metadata(
                    Mm7Metadata.builder()
                        .mm7FailoverWebhookUrl("https://backup.example.com/hooks")
                        .mm7WebhookUrl("https://www.example.com/hooks")
                        .build()
                )
                .mmsFallBackToSms(true)
                .mmsTranscoding(true)
                .mobileOnly(true)
                .numberPoolSettings(
                    NumberPoolSettings.builder()
                        .longCodeWeight(1.0)
                        .skipUnhealthy(true)
                        .tollFreeWeight(10.0)
                        .geomatch(false)
                        .stickySender(false)
                        .build()
                )
                .redactionEnabled(true)
                .redactionLevel(0L)
                .resourceGroupId("resource_group_id")
                .smartEncoding(true)
                .urlShortenerSettings(
                    UrlShortenerSettings.builder()
                        .domain("example.ex")
                        .prefix("")
                        .preventAdditionalSegments(true)
                        .replaceBlacklistOnly(true)
                        .sendWebhooks(false)
                        .build()
                )
                .webhookApiVersion(MessagingProfileCreateParams.WebhookApiVersion.V2)
                .webhookFailoverUrl("https://backup.example.com/hooks")
                .webhookUrl("https://www.example.com/hooks")
                .build()

        val body = params._body()

        assertThat(body.name()).isEqualTo("My name")
        assertThat(body.whitelistedDestinations()).containsExactly("US")
        assertThat(body.aiAssistantId())
            .contains("ai_assistant-a80a9d4a-728c-4593-852c-2e93ad890000")
        assertThat(body.alphaSender()).contains("sqF")
        assertThat(body.dailySpendLimit()).contains("269125115713")
        assertThat(body.dailySpendLimitEnabled()).contains(true)
        assertThat(body.enabled()).contains(true)
        assertThat(body.features())
            .contains(
                MessagingProfileFeatures.builder()
                    .aiOptOutDetectionEnabled(true)
                    .autoChunkLongMessages(true)
                    .build()
            )
        assertThat(body.healthWebhookUrl()).contains("health_webhook_url")
        assertThat(body.mm7Metadata())
            .contains(
                Mm7Metadata.builder()
                    .mm7FailoverWebhookUrl("https://backup.example.com/hooks")
                    .mm7WebhookUrl("https://www.example.com/hooks")
                    .build()
            )
        assertThat(body.mmsFallBackToSms()).contains(true)
        assertThat(body.mmsTranscoding()).contains(true)
        assertThat(body.mobileOnly()).contains(true)
        assertThat(body.numberPoolSettings())
            .contains(
                NumberPoolSettings.builder()
                    .longCodeWeight(1.0)
                    .skipUnhealthy(true)
                    .tollFreeWeight(10.0)
                    .geomatch(false)
                    .stickySender(false)
                    .build()
            )
        assertThat(body.redactionEnabled()).contains(true)
        assertThat(body.redactionLevel()).contains(0L)
        assertThat(body.resourceGroupId()).contains("resource_group_id")
        assertThat(body.smartEncoding()).contains(true)
        assertThat(body.urlShortenerSettings())
            .contains(
                UrlShortenerSettings.builder()
                    .domain("example.ex")
                    .prefix("")
                    .preventAdditionalSegments(true)
                    .replaceBlacklistOnly(true)
                    .sendWebhooks(false)
                    .build()
            )
        assertThat(body.webhookApiVersion())
            .contains(MessagingProfileCreateParams.WebhookApiVersion.V2)
        assertThat(body.webhookFailoverUrl()).contains("https://backup.example.com/hooks")
        assertThat(body.webhookUrl()).contains("https://www.example.com/hooks")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            MessagingProfileCreateParams.builder()
                .name("My name")
                .addWhitelistedDestination("US")
                .build()

        val body = params._body()

        assertThat(body.name()).isEqualTo("My name")
        assertThat(body.whitelistedDestinations()).containsExactly("US")
    }
}
