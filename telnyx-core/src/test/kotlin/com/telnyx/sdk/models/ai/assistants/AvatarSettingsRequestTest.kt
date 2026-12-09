// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.ai.assistants

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AvatarSettingsRequestTest {

    @Test
    fun create() {
        val avatarSettingsRequest =
            AvatarSettingsRequest.builder()
                .avatarId("elena")
                .model(AvatarSettingsRequest.Model.FOXTROT_1)
                .backgroundColor("#1F1F1F")
                .backgroundId(AvatarSettingsRequest.BackgroundId.OFFICE)
                .build()

        assertThat(avatarSettingsRequest.avatarId()).isEqualTo("elena")
        assertThat(avatarSettingsRequest.model()).isEqualTo(AvatarSettingsRequest.Model.FOXTROT_1)
        assertThat(avatarSettingsRequest.backgroundColor()).contains("#1F1F1F")
        assertThat(avatarSettingsRequest.backgroundId())
            .contains(AvatarSettingsRequest.BackgroundId.OFFICE)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val avatarSettingsRequest =
            AvatarSettingsRequest.builder()
                .avatarId("elena")
                .model(AvatarSettingsRequest.Model.FOXTROT_1)
                .backgroundColor("#1F1F1F")
                .backgroundId(AvatarSettingsRequest.BackgroundId.OFFICE)
                .build()

        val roundtrippedAvatarSettingsRequest =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(avatarSettingsRequest),
                jacksonTypeRef<AvatarSettingsRequest>(),
            )

        assertThat(roundtrippedAvatarSettingsRequest).isEqualTo(avatarSettingsRequest)
    }
}
