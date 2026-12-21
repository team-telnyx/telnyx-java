// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.calls.actions

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ActionSpeakParamsTest {

    @Test
    fun create() {
        ActionSpeakParams.builder()
            .callControlId("call_control_id")
            .payload("Say this on the call")
            .voice("female")
            .clientState("aGF2ZSBhIG5pY2UgZGF5ID1d")
            .commandId("891510ac-f3e4-11e8-af5b-de00688a4901")
            .language(ActionSpeakParams.Language.ARB)
            .loop("string")
            .payloadType(ActionSpeakParams.PayloadType.TEXT)
            .serviceLevel(ActionSpeakParams.ServiceLevel.BASIC)
            .stop("current")
            .targetLegs(ActionSpeakParams.TargetLegs.BOTH)
            .voiceSettings(
                ElevenLabsVoiceSettings.builder()
                    .type(ElevenLabsVoiceSettings.Type.ELEVENLABS)
                    .apiKeyRef("my_elevenlabs_api_key")
                    .backgroundAudio(
                        ConversationRelayBackgroundAudio.PredefinedMedia.builder()
                            .type(
                                ConversationRelayBackgroundAudio.PredefinedMedia.Type
                                    .PREDEFINED_MEDIA
                            )
                            .value(ConversationRelayBackgroundAudio.PredefinedMedia.Value_.OFFICE)
                            .volume(ConversationRelayBackgroundAudio.PredefinedMedia.Volume._0_5)
                            .build()
                    )
                    .build()
            )
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            ActionSpeakParams.builder()
                .callControlId("call_control_id")
                .payload("Say this on the call")
                .voice("female")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("call_control_id")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            ActionSpeakParams.builder()
                .callControlId("call_control_id")
                .payload("Say this on the call")
                .voice("female")
                .clientState("aGF2ZSBhIG5pY2UgZGF5ID1d")
                .commandId("891510ac-f3e4-11e8-af5b-de00688a4901")
                .language(ActionSpeakParams.Language.ARB)
                .loop("string")
                .payloadType(ActionSpeakParams.PayloadType.TEXT)
                .serviceLevel(ActionSpeakParams.ServiceLevel.BASIC)
                .stop("current")
                .targetLegs(ActionSpeakParams.TargetLegs.BOTH)
                .voiceSettings(
                    ElevenLabsVoiceSettings.builder()
                        .type(ElevenLabsVoiceSettings.Type.ELEVENLABS)
                        .apiKeyRef("my_elevenlabs_api_key")
                        .backgroundAudio(
                            ConversationRelayBackgroundAudio.PredefinedMedia.builder()
                                .type(
                                    ConversationRelayBackgroundAudio.PredefinedMedia.Type
                                        .PREDEFINED_MEDIA
                                )
                                .value(
                                    ConversationRelayBackgroundAudio.PredefinedMedia.Value_.OFFICE
                                )
                                .volume(
                                    ConversationRelayBackgroundAudio.PredefinedMedia.Volume._0_5
                                )
                                .build()
                        )
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body.payload()).isEqualTo("Say this on the call")
        assertThat(body.voice()).isEqualTo("female")
        assertThat(body.clientState()).contains("aGF2ZSBhIG5pY2UgZGF5ID1d")
        assertThat(body.commandId()).contains("891510ac-f3e4-11e8-af5b-de00688a4901")
        assertThat(body.language()).contains(ActionSpeakParams.Language.ARB)
        assertThat(body.loop()).contains(Loopcount.ofString("string"))
        assertThat(body.payloadType()).contains(ActionSpeakParams.PayloadType.TEXT)
        assertThat(body.serviceLevel()).contains(ActionSpeakParams.ServiceLevel.BASIC)
        assertThat(body.stop()).contains("current")
        assertThat(body.targetLegs()).contains(ActionSpeakParams.TargetLegs.BOTH)
        assertThat(body.voiceSettings())
            .contains(
                ActionSpeakParams.VoiceSettings.ofElevenlabs(
                    ElevenLabsVoiceSettings.builder()
                        .type(ElevenLabsVoiceSettings.Type.ELEVENLABS)
                        .apiKeyRef("my_elevenlabs_api_key")
                        .backgroundAudio(
                            ConversationRelayBackgroundAudio.PredefinedMedia.builder()
                                .type(
                                    ConversationRelayBackgroundAudio.PredefinedMedia.Type
                                        .PREDEFINED_MEDIA
                                )
                                .value(
                                    ConversationRelayBackgroundAudio.PredefinedMedia.Value_.OFFICE
                                )
                                .volume(
                                    ConversationRelayBackgroundAudio.PredefinedMedia.Volume._0_5
                                )
                                .build()
                        )
                        .build()
                )
            )
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            ActionSpeakParams.builder()
                .callControlId("call_control_id")
                .payload("Say this on the call")
                .voice("female")
                .build()

        val body = params._body()

        assertThat(body.payload()).isEqualTo("Say this on the call")
        assertThat(body.voice()).isEqualTo("female")
    }
}
