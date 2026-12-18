// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.calls.actions

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.jsonMapper
import com.telnyx.sdk.errors.TelnyxInvalidDataException
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class ConversationRelayBackgroundAudioTest {

    @Test
    fun ofPredefinedMedia() {
        val predefinedMedia =
            ConversationRelayBackgroundAudio.PredefinedMedia.builder()
                .type(ConversationRelayBackgroundAudio.PredefinedMedia.Type.PREDEFINED_MEDIA)
                .value(ConversationRelayBackgroundAudio.PredefinedMedia.Value_.OFFICE)
                .volume(ConversationRelayBackgroundAudio.PredefinedMedia.Volume._0)
                .build()

        val conversationRelayBackgroundAudio =
            ConversationRelayBackgroundAudio.ofPredefinedMedia(predefinedMedia)

        assertThat(conversationRelayBackgroundAudio.predefinedMedia()).contains(predefinedMedia)
        assertThat(conversationRelayBackgroundAudio.mediaUrl()).isEmpty
        assertThat(conversationRelayBackgroundAudio.mediaName()).isEmpty
    }

    @Test
    fun ofPredefinedMediaRoundtrip() {
        val jsonMapper = jsonMapper()
        val conversationRelayBackgroundAudio =
            ConversationRelayBackgroundAudio.ofPredefinedMedia(
                ConversationRelayBackgroundAudio.PredefinedMedia.builder()
                    .type(ConversationRelayBackgroundAudio.PredefinedMedia.Type.PREDEFINED_MEDIA)
                    .value(ConversationRelayBackgroundAudio.PredefinedMedia.Value_.OFFICE)
                    .volume(ConversationRelayBackgroundAudio.PredefinedMedia.Volume._0)
                    .build()
            )

        val roundtrippedConversationRelayBackgroundAudio =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(conversationRelayBackgroundAudio),
                jacksonTypeRef<ConversationRelayBackgroundAudio>(),
            )

        assertThat(jsonMapper.writeValueAsString(roundtrippedConversationRelayBackgroundAudio))
            .isEqualTo(jsonMapper.writeValueAsString(conversationRelayBackgroundAudio))
    }

    @Test
    fun ofMediaUrl() {
        val mediaUrl =
            ConversationRelayBackgroundAudio.MediaUrl.builder()
                .type(ConversationRelayBackgroundAudio.MediaUrl.Type.MEDIA_URL)
                .value("https://example.com")
                .build()

        val conversationRelayBackgroundAudio = ConversationRelayBackgroundAudio.ofMediaUrl(mediaUrl)

        assertThat(conversationRelayBackgroundAudio.predefinedMedia()).isEmpty
        assertThat(conversationRelayBackgroundAudio.mediaUrl()).contains(mediaUrl)
        assertThat(conversationRelayBackgroundAudio.mediaName()).isEmpty
    }

    @Test
    fun ofMediaUrlRoundtrip() {
        val jsonMapper = jsonMapper()
        val conversationRelayBackgroundAudio =
            ConversationRelayBackgroundAudio.ofMediaUrl(
                ConversationRelayBackgroundAudio.MediaUrl.builder()
                    .type(ConversationRelayBackgroundAudio.MediaUrl.Type.MEDIA_URL)
                    .value("https://example.com")
                    .build()
            )

        val roundtrippedConversationRelayBackgroundAudio =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(conversationRelayBackgroundAudio),
                jacksonTypeRef<ConversationRelayBackgroundAudio>(),
            )

        assertThat(jsonMapper.writeValueAsString(roundtrippedConversationRelayBackgroundAudio))
            .isEqualTo(jsonMapper.writeValueAsString(conversationRelayBackgroundAudio))
    }

    @Test
    fun ofMediaName() {
        val mediaName =
            ConversationRelayBackgroundAudio.MediaName.builder()
                .type(ConversationRelayBackgroundAudio.MediaName.Type.MEDIA_NAME)
                .value("value")
                .build()

        val conversationRelayBackgroundAudio =
            ConversationRelayBackgroundAudio.ofMediaName(mediaName)

        assertThat(conversationRelayBackgroundAudio.predefinedMedia()).isEmpty
        assertThat(conversationRelayBackgroundAudio.mediaUrl()).isEmpty
        assertThat(conversationRelayBackgroundAudio.mediaName()).contains(mediaName)
    }

    @Test
    fun ofMediaNameRoundtrip() {
        val jsonMapper = jsonMapper()
        val conversationRelayBackgroundAudio =
            ConversationRelayBackgroundAudio.ofMediaName(
                ConversationRelayBackgroundAudio.MediaName.builder()
                    .type(ConversationRelayBackgroundAudio.MediaName.Type.MEDIA_NAME)
                    .value("value")
                    .build()
            )

        val roundtrippedConversationRelayBackgroundAudio =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(conversationRelayBackgroundAudio),
                jacksonTypeRef<ConversationRelayBackgroundAudio>(),
            )

        assertThat(jsonMapper.writeValueAsString(roundtrippedConversationRelayBackgroundAudio))
            .isEqualTo(jsonMapper.writeValueAsString(conversationRelayBackgroundAudio))
    }

    enum class IncompatibleJsonShapeTestCase(val value: JsonValue) {
        BOOLEAN(JsonValue.from(false)),
        STRING(JsonValue.from("invalid")),
        INTEGER(JsonValue.from(-1)),
        FLOAT(JsonValue.from(3.14)),
        ARRAY(JsonValue.from(listOf("invalid", "array"))),
    }

    @ParameterizedTest
    @EnumSource
    fun incompatibleJsonShapeDeserializesToUnknown(testCase: IncompatibleJsonShapeTestCase) {
        val conversationRelayBackgroundAudio =
            jsonMapper()
                .convertValue(testCase.value, jacksonTypeRef<ConversationRelayBackgroundAudio>())

        val e =
            assertThrows<TelnyxInvalidDataException> { conversationRelayBackgroundAudio.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }
}
