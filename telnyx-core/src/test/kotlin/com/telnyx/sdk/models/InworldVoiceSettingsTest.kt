// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import com.telnyx.sdk.models.calls.actions.ConversationRelayBackgroundAudio
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class InworldVoiceSettingsTest {

    @Test
    fun create() {
        val inworldVoiceSettings =
            InworldVoiceSettings.builder()
                .type(InworldVoiceSettings.Type.INWORLD)
                .backgroundAudio(
                    ConversationRelayBackgroundAudio.PredefinedMedia.builder()
                        .type(
                            ConversationRelayBackgroundAudio.PredefinedMedia.Type.PREDEFINED_MEDIA
                        )
                        .value(ConversationRelayBackgroundAudio.PredefinedMedia.Value_.OFFICE)
                        .volume(ConversationRelayBackgroundAudio.PredefinedMedia.Volume._0_5)
                        .build()
                )
                .deliveryMode(InworldVoiceSettings.DeliveryMode.STABLE)
                .build()

        assertThat(inworldVoiceSettings.type()).isEqualTo(InworldVoiceSettings.Type.INWORLD)
        assertThat(inworldVoiceSettings.backgroundAudio())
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
        assertThat(inworldVoiceSettings.deliveryMode())
            .contains(InworldVoiceSettings.DeliveryMode.STABLE)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val inworldVoiceSettings =
            InworldVoiceSettings.builder()
                .type(InworldVoiceSettings.Type.INWORLD)
                .backgroundAudio(
                    ConversationRelayBackgroundAudio.PredefinedMedia.builder()
                        .type(
                            ConversationRelayBackgroundAudio.PredefinedMedia.Type.PREDEFINED_MEDIA
                        )
                        .value(ConversationRelayBackgroundAudio.PredefinedMedia.Value_.OFFICE)
                        .volume(ConversationRelayBackgroundAudio.PredefinedMedia.Volume._0_5)
                        .build()
                )
                .deliveryMode(InworldVoiceSettings.DeliveryMode.STABLE)
                .build()

        val roundtrippedInworldVoiceSettings =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(inworldVoiceSettings),
                jacksonTypeRef<InworldVoiceSettings>(),
            )

        assertThat(roundtrippedInworldVoiceSettings).isEqualTo(inworldVoiceSettings)
    }
}
