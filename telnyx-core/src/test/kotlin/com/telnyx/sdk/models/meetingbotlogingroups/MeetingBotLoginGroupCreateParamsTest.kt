// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.meetingbotlogingroups

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class MeetingBotLoginGroupCreateParamsTest {

    @Test
    fun create() {
        MeetingBotLoginGroupCreateParams.builder()
            .name("Teams bots")
            .platform(MeetingBotLoginGroupCreateParams.Platform.TEAMS)
            .build()
    }

    @Test
    fun body() {
        val params =
            MeetingBotLoginGroupCreateParams.builder()
                .name("Teams bots")
                .platform(MeetingBotLoginGroupCreateParams.Platform.TEAMS)
                .build()

        val body = params._body()

        assertThat(body.name()).isEqualTo("Teams bots")
        assertThat(body.platform()).isEqualTo(MeetingBotLoginGroupCreateParams.Platform.TEAMS)
    }
}
