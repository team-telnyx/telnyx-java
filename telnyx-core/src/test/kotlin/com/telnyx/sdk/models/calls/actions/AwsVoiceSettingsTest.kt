// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.calls.actions

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AwsVoiceSettingsTest {

    @Test
    fun create() {
        val awsVoiceSettings =
            AwsVoiceSettings.builder()
                .type(AwsVoiceSettings.Type.AWS)
                .backgroundAudio(
                    ConversationRelayBackgroundAudio.PredefinedMedia.builder()
                        .type(
                            ConversationRelayBackgroundAudio.PredefinedMedia.Type.PREDEFINED_MEDIA
                        )
                        .value(ConversationRelayBackgroundAudio.PredefinedMedia.Value_.OFFICE)
                        .volume(ConversationRelayBackgroundAudio.PredefinedMedia.Volume._0_5)
                        .build()
                )
                .build()

        assertThat(awsVoiceSettings.type()).isEqualTo(AwsVoiceSettings.Type.AWS)
        assertThat(awsVoiceSettings.backgroundAudio())
            .contains(
                ConversationRelayBackgroundAudio.ofPredefinedMedia(
                    ConversationRelayBackgroundAudio.PredefinedMedia.builder()
                        .type(
                            ConversationRelayBackgroundAudio.PredefinedMedia.Type.PREDEFINED_MEDIA
                        )
                        .value(ConversationRelayBackgroundAudio.PredefinedMedia.Value_.OFFICE)
                        .volume(ConversationRelayBackgroundAudio.PredefinedMedia.Volume._0_5)
                        .build()
                )
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val awsVoiceSettings =
            AwsVoiceSettings.builder()
                .type(AwsVoiceSettings.Type.AWS)
                .backgroundAudio(
                    ConversationRelayBackgroundAudio.PredefinedMedia.builder()
                        .type(
                            ConversationRelayBackgroundAudio.PredefinedMedia.Type.PREDEFINED_MEDIA
                        )
                        .value(ConversationRelayBackgroundAudio.PredefinedMedia.Value_.OFFICE)
                        .volume(ConversationRelayBackgroundAudio.PredefinedMedia.Volume._0_5)
                        .build()
                )
                .build()

        val roundtrippedAwsVoiceSettings =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(awsVoiceSettings),
                jacksonTypeRef<AwsVoiceSettings>(),
            )

        assertThat(roundtrippedAwsVoiceSettings).isEqualTo(awsVoiceSettings)
    }
}
