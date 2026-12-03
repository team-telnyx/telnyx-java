// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.assistants

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TelnyxAvatarSettingsTest {

    @Test
    fun create() {
        val telnyxAvatarSettings =
            TelnyxAvatarSettings.builder()
                .avatarId("elena")
                .model(TelnyxAvatarSettings.Model.FOXTROT_1)
                .backgroundColor("#1F1F1F")
                .backgroundId(TelnyxAvatarSettings.BackgroundId.OFFICE)
                .build()

        assertThat(telnyxAvatarSettings.avatarId()).isEqualTo("elena")
        assertThat(telnyxAvatarSettings.model()).isEqualTo(TelnyxAvatarSettings.Model.FOXTROT_1)
        assertThat(telnyxAvatarSettings.backgroundColor()).contains("#1F1F1F")
        assertThat(telnyxAvatarSettings.backgroundId())
            .contains(TelnyxAvatarSettings.BackgroundId.OFFICE)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val telnyxAvatarSettings =
            TelnyxAvatarSettings.builder()
                .avatarId("elena")
                .model(TelnyxAvatarSettings.Model.FOXTROT_1)
                .backgroundColor("#1F1F1F")
                .backgroundId(TelnyxAvatarSettings.BackgroundId.OFFICE)
                .build()

        val roundtrippedTelnyxAvatarSettings =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(telnyxAvatarSettings),
                jacksonTypeRef<TelnyxAvatarSettings>(),
            )

        assertThat(roundtrippedTelnyxAvatarSettings).isEqualTo(telnyxAvatarSettings)
    }
}
