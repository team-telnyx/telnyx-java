// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import com.telnyx.sdk.models.calls.actions.ConversationRelayBackgroundAudio
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class XaiVoiceSettingsTest {

    @Test
    fun create() {
        val xaiVoiceSettings =
            XaiVoiceSettings.builder()
                .type(XaiVoiceSettings.Type.XAI)
                .backgroundAudio(
                    ConversationRelayBackgroundAudio.PredefinedMedia.builder()
                        .type(
                            ConversationRelayBackgroundAudio.PredefinedMedia.Type.PREDEFINED_MEDIA
                        )
                        .value(ConversationRelayBackgroundAudio.PredefinedMedia.Value_.OFFICE)
                        .volume(ConversationRelayBackgroundAudio.PredefinedMedia.Volume._0_5)
                        .build()
                )
                .language("language")
                .build()

        assertThat(xaiVoiceSettings.type()).isEqualTo(XaiVoiceSettings.Type.XAI)
        assertThat(xaiVoiceSettings.backgroundAudio())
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
        assertThat(xaiVoiceSettings.language()).contains("language")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val xaiVoiceSettings =
            XaiVoiceSettings.builder()
                .type(XaiVoiceSettings.Type.XAI)
                .backgroundAudio(
                    ConversationRelayBackgroundAudio.PredefinedMedia.builder()
                        .type(
                            ConversationRelayBackgroundAudio.PredefinedMedia.Type.PREDEFINED_MEDIA
                        )
                        .value(ConversationRelayBackgroundAudio.PredefinedMedia.Value_.OFFICE)
                        .volume(ConversationRelayBackgroundAudio.PredefinedMedia.Volume._0_5)
                        .build()
                )
                .language("language")
                .build()

        val roundtrippedXaiVoiceSettings =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(xaiVoiceSettings),
                jacksonTypeRef<XaiVoiceSettings>(),
            )

        assertThat(roundtrippedXaiVoiceSettings).isEqualTo(xaiVoiceSettings)
    }
}
