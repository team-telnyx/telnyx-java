// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.assistants

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TelephonySettingsTest {

    @Test
    fun create() {
        val telephonySettings =
            TelephonySettings.builder()
                .conversationEndedFullHistory(true)
                .defaultTexmlAppId("default_texml_app_id")
                .disableDtmf(true)
                .fallbackDestination("fallback_destination")
                .greetingDelayMs(0L)
                .noiseSuppression(TelephonySettings.NoiseSuppression.AICOUSTICS)
                .noiseSuppressionConfig(
                    TelephonySettings.NoiseSuppressionConfig.builder()
                        .attenuationLimit(0L)
                        .enhancementLevel(0.0)
                        .family(TelephonySettings.NoiseSuppressionConfig.Family.QUAIL)
                        .mode(TelephonySettings.NoiseSuppressionConfig.Mode.ADVANCED)
                        .size(TelephonySettings.NoiseSuppressionConfig.Size.VF)
                        .build()
                )
                .recordingSettings(
                    TelephonySettings.RecordingSettings.builder()
                        .channels(TelephonySettings.RecordingSettings.Channels.SINGLE)
                        .enabled(true)
                        .format(TelephonySettings.RecordingSettings.Format.WAV)
                        .addRedaction(TelephonySettings.RecordingSettings.Redaction.PCI)
                        .addRedaction(TelephonySettings.RecordingSettings.Redaction.PII)
                        .stopOnConversationEnd(true)
                        .build()
                )
                .sendConversationMessageEvents(true)
                .sendMessageHistoryUpdates(true)
                .supportsUnauthenticatedWebCalls(true)
                .timeLimitSecs(30L)
                .userIdleReplySecs(0L)
                .userIdleTimeoutSecs(10L)
                .voicemailDetection(
                    TelephonySettings.VoicemailDetection.builder()
                        .onVoicemailDetected(
                            TelephonySettings.VoicemailDetection.OnVoicemailDetected.builder()
                                .action(
                                    TelephonySettings.VoicemailDetection.OnVoicemailDetected.Action
                                        .STOP_ASSISTANT
                                )
                                .voicemailMessage(
                                    TelephonySettings.VoicemailDetection.OnVoicemailDetected
                                        .VoicemailMessage
                                        .builder()
                                        .message("message")
                                        .prompt("prompt")
                                        .type(
                                            TelephonySettings.VoicemailDetection.OnVoicemailDetected
                                                .VoicemailMessage
                                                .Type
                                                .PROMPT
                                        )
                                        .build()
                                )
                                .build()
                        )
                        .build()
                )
                .build()

        assertThat(telephonySettings.conversationEndedFullHistory()).contains(true)
        assertThat(telephonySettings.defaultTexmlAppId()).contains("default_texml_app_id")
        assertThat(telephonySettings.disableDtmf()).contains(true)
        assertThat(telephonySettings.fallbackDestination()).contains("fallback_destination")
        assertThat(telephonySettings.greetingDelayMs()).contains(0L)
        assertThat(telephonySettings.noiseSuppression())
            .contains(TelephonySettings.NoiseSuppression.AICOUSTICS)
        assertThat(telephonySettings.noiseSuppressionConfig())
            .contains(
                TelephonySettings.NoiseSuppressionConfig.builder()
                    .attenuationLimit(0L)
                    .enhancementLevel(0.0)
                    .family(TelephonySettings.NoiseSuppressionConfig.Family.QUAIL)
                    .mode(TelephonySettings.NoiseSuppressionConfig.Mode.ADVANCED)
                    .size(TelephonySettings.NoiseSuppressionConfig.Size.VF)
                    .build()
            )
        assertThat(telephonySettings.recordingSettings())
            .contains(
                TelephonySettings.RecordingSettings.builder()
                    .channels(TelephonySettings.RecordingSettings.Channels.SINGLE)
                    .enabled(true)
                    .format(TelephonySettings.RecordingSettings.Format.WAV)
                    .addRedaction(TelephonySettings.RecordingSettings.Redaction.PCI)
                    .addRedaction(TelephonySettings.RecordingSettings.Redaction.PII)
                    .stopOnConversationEnd(true)
                    .build()
            )
        assertThat(telephonySettings.sendConversationMessageEvents()).contains(true)
        assertThat(telephonySettings.sendMessageHistoryUpdates()).contains(true)
        assertThat(telephonySettings.supportsUnauthenticatedWebCalls()).contains(true)
        assertThat(telephonySettings.timeLimitSecs()).contains(30L)
        assertThat(telephonySettings.userIdleReplySecs()).contains(0L)
        assertThat(telephonySettings.userIdleTimeoutSecs()).contains(10L)
        assertThat(telephonySettings.voicemailDetection())
            .contains(
                TelephonySettings.VoicemailDetection.builder()
                    .onVoicemailDetected(
                        TelephonySettings.VoicemailDetection.OnVoicemailDetected.builder()
                            .action(
                                TelephonySettings.VoicemailDetection.OnVoicemailDetected.Action
                                    .STOP_ASSISTANT
                            )
                            .voicemailMessage(
                                TelephonySettings.VoicemailDetection.OnVoicemailDetected
                                    .VoicemailMessage
                                    .builder()
                                    .message("message")
                                    .prompt("prompt")
                                    .type(
                                        TelephonySettings.VoicemailDetection.OnVoicemailDetected
                                            .VoicemailMessage
                                            .Type
                                            .PROMPT
                                    )
                                    .build()
                            )
                            .build()
                    )
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val telephonySettings =
            TelephonySettings.builder()
                .conversationEndedFullHistory(true)
                .defaultTexmlAppId("default_texml_app_id")
                .disableDtmf(true)
                .fallbackDestination("fallback_destination")
                .greetingDelayMs(0L)
                .noiseSuppression(TelephonySettings.NoiseSuppression.AICOUSTICS)
                .noiseSuppressionConfig(
                    TelephonySettings.NoiseSuppressionConfig.builder()
                        .attenuationLimit(0L)
                        .enhancementLevel(0.0)
                        .family(TelephonySettings.NoiseSuppressionConfig.Family.QUAIL)
                        .mode(TelephonySettings.NoiseSuppressionConfig.Mode.ADVANCED)
                        .size(TelephonySettings.NoiseSuppressionConfig.Size.VF)
                        .build()
                )
                .recordingSettings(
                    TelephonySettings.RecordingSettings.builder()
                        .channels(TelephonySettings.RecordingSettings.Channels.SINGLE)
                        .enabled(true)
                        .format(TelephonySettings.RecordingSettings.Format.WAV)
                        .addRedaction(TelephonySettings.RecordingSettings.Redaction.PCI)
                        .addRedaction(TelephonySettings.RecordingSettings.Redaction.PII)
                        .stopOnConversationEnd(true)
                        .build()
                )
                .sendConversationMessageEvents(true)
                .sendMessageHistoryUpdates(true)
                .supportsUnauthenticatedWebCalls(true)
                .timeLimitSecs(30L)
                .userIdleReplySecs(0L)
                .userIdleTimeoutSecs(10L)
                .voicemailDetection(
                    TelephonySettings.VoicemailDetection.builder()
                        .onVoicemailDetected(
                            TelephonySettings.VoicemailDetection.OnVoicemailDetected.builder()
                                .action(
                                    TelephonySettings.VoicemailDetection.OnVoicemailDetected.Action
                                        .STOP_ASSISTANT
                                )
                                .voicemailMessage(
                                    TelephonySettings.VoicemailDetection.OnVoicemailDetected
                                        .VoicemailMessage
                                        .builder()
                                        .message("message")
                                        .prompt("prompt")
                                        .type(
                                            TelephonySettings.VoicemailDetection.OnVoicemailDetected
                                                .VoicemailMessage
                                                .Type
                                                .PROMPT
                                        )
                                        .build()
                                )
                                .build()
                        )
                        .build()
                )
                .build()

        val roundtrippedTelephonySettings =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(telephonySettings),
                jacksonTypeRef<TelephonySettings>(),
            )

        assertThat(roundtrippedTelephonySettings).isEqualTo(telephonySettings)
    }
}
