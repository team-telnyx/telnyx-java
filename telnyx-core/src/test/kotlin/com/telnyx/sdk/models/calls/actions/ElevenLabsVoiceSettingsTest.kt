// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.calls.actions

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ElevenLabsVoiceSettingsTest {

    @Test
    fun create() {
        val elevenLabsVoiceSettings =
            ElevenLabsVoiceSettings.builder()
                .type(ElevenLabsVoiceSettings.Type.ELEVENLABS)
                .apiKeyRef("my_elevenlabs_api_key")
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

        assertThat(elevenLabsVoiceSettings.type())
            .isEqualTo(ElevenLabsVoiceSettings.Type.ELEVENLABS)
        assertThat(elevenLabsVoiceSettings.apiKeyRef()).contains("my_elevenlabs_api_key")
        assertThat(elevenLabsVoiceSettings.backgroundAudio())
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
        val elevenLabsVoiceSettings =
            ElevenLabsVoiceSettings.builder()
                .type(ElevenLabsVoiceSettings.Type.ELEVENLABS)
                .apiKeyRef("my_elevenlabs_api_key")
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

        val roundtrippedElevenLabsVoiceSettings =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(elevenLabsVoiceSettings),
                jacksonTypeRef<ElevenLabsVoiceSettings>(),
            )

        assertThat(roundtrippedElevenLabsVoiceSettings).isEqualTo(elevenLabsVoiceSettings)
    }
}
