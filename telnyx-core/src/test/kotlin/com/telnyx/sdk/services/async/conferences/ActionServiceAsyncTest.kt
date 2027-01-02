// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async.conferences

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClientAsync
import com.telnyx.sdk.models.calls.actions.ConversationRelayBackgroundAudio
import com.telnyx.sdk.models.calls.actions.ElevenLabsVoiceSettings
import com.telnyx.sdk.models.conferences.actions.ActionEndConferenceParams
import com.telnyx.sdk.models.conferences.actions.ActionGatherDtmfAudioParams
import com.telnyx.sdk.models.conferences.actions.ActionHoldParams
import com.telnyx.sdk.models.conferences.actions.ActionJoinParams
import com.telnyx.sdk.models.conferences.actions.ActionLeaveParams
import com.telnyx.sdk.models.conferences.actions.ActionMuteParams
import com.telnyx.sdk.models.conferences.actions.ActionPlayParams
import com.telnyx.sdk.models.conferences.actions.ActionRecordPauseParams
import com.telnyx.sdk.models.conferences.actions.ActionRecordResumeParams
import com.telnyx.sdk.models.conferences.actions.ActionRecordStartParams
import com.telnyx.sdk.models.conferences.actions.ActionRecordStopParams
import com.telnyx.sdk.models.conferences.actions.ActionSendDtmfParams
import com.telnyx.sdk.models.conferences.actions.ActionSpeakParams
import com.telnyx.sdk.models.conferences.actions.ActionStopParams
import com.telnyx.sdk.models.conferences.actions.ActionUnholdParams
import com.telnyx.sdk.models.conferences.actions.ActionUnmuteParams
import com.telnyx.sdk.models.conferences.actions.ActionUpdateParams
import com.telnyx.sdk.models.conferences.actions.ConferenceRegion
import com.telnyx.sdk.models.conferences.actions.UpdateConference
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class ActionServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun update() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.conferences().actions()

        val actionFuture =
            actionServiceAsync.update(
                ActionUpdateParams.builder()
                    .id("id")
                    .updateConference(
                        UpdateConference.builder()
                            .callControlId(
                                "v3:MdI91X4lWFEs7IgbBEOT9M4AigoY08M0WWZFISt1Yw2axZ_IiE4pqg"
                            )
                            .supervisorRole(UpdateConference.SupervisorRole.WHISPER)
                            .commandId("891510ac-f3e4-11e8-af5b-de00688a4901")
                            .region(ConferenceRegion.US)
                            .addWhisperCallControlId(
                                "v2:Sg1xxxQ_U3ixxxyXT_VDNI3xxxazZdg6Vxxxs4-GNYxxxVaJPOhFMRQ"
                            )
                            .addWhisperCallControlId(
                                "v2:qqpb0mmvd-ovhhBr0BUQQn0fld5jIboaaX3-De0DkqXHzbf8d75xkw"
                            )
                            .build()
                    )
                    .build()
            )

        val action = actionFuture.get()
        action.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun endConference() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.conferences().actions()

        val responseFuture =
            actionServiceAsync.endConference(
                ActionEndConferenceParams.builder()
                    .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .commandId("891510ac-f3e4-11e8-af5b-de00688a4901")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun gatherDtmfAudio() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.conferences().actions()

        val responseFuture =
            actionServiceAsync.gatherDtmfAudio(
                ActionGatherDtmfAudioParams.builder()
                    .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .callControlId("v3:MdI91X4lWFEs7IgbBEOT9M4AigoY08M0WWZFISt1Yw2axZ_IiE4pqg")
                    .audioUrl("http://example.com/gather_prompt.wav")
                    .clientState("aGF2ZSBhIG5pY2UgZGF5ID1d")
                    .gatherId("gather_id")
                    .initialTimeoutMillis(10000L)
                    .interDigitTimeoutMillis(3000L)
                    .invalidAudioUrl("invalid_audio_url")
                    .invalidMediaName("invalid_media_name")
                    .maximumDigits(4L)
                    .maximumTries(3L)
                    .mediaName("media_name")
                    .minimumDigits(1L)
                    .stopPlaybackOnDtmf(true)
                    .terminatingDigit("#")
                    .timeoutMillis(30000L)
                    .validDigits("0123456789")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun hold() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.conferences().actions()

        val responseFuture =
            actionServiceAsync.hold(
                ActionHoldParams.builder()
                    .id("id")
                    .audioUrl("http://example.com/message.wav")
                    .addCallControlId("v3:MdI91X4lWFEs7IgbBEOT9M4AigoY08M0WWZFISt1Yw2axZ_IiE4pqg")
                    .mediaName("my_media_uploaded_to_media_storage_api")
                    .region(ConferenceRegion.US)
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun join() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.conferences().actions()

        val responseFuture =
            actionServiceAsync.join(
                ActionJoinParams.builder()
                    .id("id")
                    .callControlId("v3:MdI91X4lWFEs7IgbBEOT9M4AigoY08M0WWZFISt1Yw2axZ_IiE4pqg")
                    .beepEnabled(ActionJoinParams.BeepEnabled.ALWAYS)
                    .clientState("aGF2ZSBhIG5pY2UgZGF5ID1d")
                    .commandId("891510ac-f3e4-11e8-af5b-de00688a4901")
                    .endConferenceOnExit(true)
                    .hold(true)
                    .holdAudioUrl("http://www.example.com/audio.wav")
                    .holdMediaName("my_media_uploaded_to_media_storage_api")
                    .mute(true)
                    .region(ConferenceRegion.US)
                    .softEndConferenceOnExit(true)
                    .startConferenceOnEnter(true)
                    .supervisorRole(ActionJoinParams.SupervisorRole.WHISPER)
                    .addWhisperCallControlId(
                        "v2:Sg1xxxQ_U3ixxxyXT_VDNI3xxxazZdg6Vxxxs4-GNYxxxVaJPOhFMRQ"
                    )
                    .addWhisperCallControlId(
                        "v2:qqpb0mmvd-ovhhBr0BUQQn0fld5jIboaaX3-De0DkqXHzbf8d75xkw"
                    )
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun leave() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.conferences().actions()

        val responseFuture =
            actionServiceAsync.leave(
                ActionLeaveParams.builder()
                    .id("id")
                    .callControlId("c46e06d7-b78f-4b13-96b6-c576af9640ff")
                    .beepEnabled(ActionLeaveParams.BeepEnabled.NEVER)
                    .commandId("891510ac-f3e4-11e8-af5b-de00688a4901")
                    .region(ConferenceRegion.US)
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun mute() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.conferences().actions()

        val responseFuture =
            actionServiceAsync.mute(
                ActionMuteParams.builder()
                    .id("id")
                    .addCallControlId("v3:MdI91X4lWFEs7IgbBEOT9M4AigoY08M0WWZFISt1Yw2axZ_IiE4pqg")
                    .region(ConferenceRegion.US)
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun play() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.conferences().actions()

        val responseFuture =
            actionServiceAsync.play(
                ActionPlayParams.builder()
                    .id("id")
                    .audioUrl("http://www.example.com/sounds/greeting.wav")
                    .addCallControlId("string")
                    .loop("infinity")
                    .mediaName("my_media_uploaded_to_media_storage_api")
                    .region(ConferenceRegion.US)
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun recordPause() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.conferences().actions()

        val responseFuture =
            actionServiceAsync.recordPause(
                ActionRecordPauseParams.builder()
                    .id("id")
                    .commandId("891510ac-f3e4-11e8-af5b-de00688a4901")
                    .recordingId("891510ac-f3e4-11e8-af5b-de00688a4901")
                    .region(ConferenceRegion.US)
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun recordResume() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.conferences().actions()

        val responseFuture =
            actionServiceAsync.recordResume(
                ActionRecordResumeParams.builder()
                    .id("id")
                    .commandId("891510ac-f3e4-11e8-af5b-de00688a4901")
                    .recordingId("891510ac-f3e4-11e8-af5b-de00688a4901")
                    .region(ConferenceRegion.US)
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun recordStart() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.conferences().actions()

        val responseFuture =
            actionServiceAsync.recordStart(
                ActionRecordStartParams.builder()
                    .id("id")
                    .format(ActionRecordStartParams.Format.WAV)
                    .channels(ActionRecordStartParams.Channels.DUAL)
                    .commandId("891510ac-f3e4-11e8-af5b-de00688a4901")
                    .customFileName("my_recording_file_name")
                    .playBeep(true)
                    .addRedaction(ActionRecordStartParams.Redaction.PCI)
                    .addRedaction(ActionRecordStartParams.Redaction.PII)
                    .region(ConferenceRegion.US)
                    .trim(ActionRecordStartParams.Trim.TRIM_SILENCE)
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun recordStop() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.conferences().actions()

        val responseFuture =
            actionServiceAsync.recordStop(
                ActionRecordStopParams.builder()
                    .id("id")
                    .clientState("aGF2ZSBhIG5pY2UgZGF5ID1d")
                    .commandId("891510ac-f3e4-11e8-af5b-de00688a4901")
                    .recordingId("6e00ab49-9487-4364-8ad6-23965965afb2")
                    .region(ConferenceRegion.US)
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun sendDtmf() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.conferences().actions()

        val responseFuture =
            actionServiceAsync.sendDtmf(
                ActionSendDtmfParams.builder()
                    .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .digits("1234#")
                    .addCallControlId("v3:MdI91X4lWFEs7IgbBEOT9M4AigoY08M0WWZFISt1Yw2axZ_IiE4pqg")
                    .clientState("aGF2ZSBhIG5pY2UgZGF5ID1d")
                    .durationMillis(250L)
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun speak() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.conferences().actions()

        val responseFuture =
            actionServiceAsync.speak(
                ActionSpeakParams.builder()
                    .id("id")
                    .payload("Say this to participants")
                    .voice("female")
                    .addCallControlId("v3:MdI91X4lWFEs7IgbBEOT9M4AigoY08M0WWZFISt1Yw2axZ_IiE4pqg")
                    .commandId("891510ac-f3e4-11e8-af5b-de00688a4901")
                    .language(ActionSpeakParams.Language.EN_US)
                    .payloadType(ActionSpeakParams.PayloadType.TEXT)
                    .region(ConferenceRegion.US)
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
                                        ConversationRelayBackgroundAudio.PredefinedMedia.Value_
                                            .OFFICE
                                    )
                                    .volume(
                                        ConversationRelayBackgroundAudio.PredefinedMedia.Volume._0_5
                                    )
                                    .build()
                            )
                            .build()
                    )
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun stop() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.conferences().actions()

        val responseFuture =
            actionServiceAsync.stop(
                ActionStopParams.builder()
                    .id("id")
                    .addCallControlId("string")
                    .region(ConferenceRegion.US)
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun unhold() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.conferences().actions()

        val responseFuture =
            actionServiceAsync.unhold(
                ActionUnholdParams.builder()
                    .id("id")
                    .addCallControlId("v3:MdI91X4lWFEs7IgbBEOT9M4AigoY08M0WWZFISt1Yw2axZ_IiE4pqg")
                    .region(ConferenceRegion.US)
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun unmute() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val actionServiceAsync = client.conferences().actions()

        val responseFuture =
            actionServiceAsync.unmute(
                ActionUnmuteParams.builder()
                    .id("id")
                    .addCallControlId("v3:MdI91X4lWFEs7IgbBEOT9M4AigoY08M0WWZFISt1Yw2axZ_IiE4pqg")
                    .region(ConferenceRegion.US)
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }
}
