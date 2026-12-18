// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.blocking

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClient
import com.telnyx.sdk.models.meetingbotlogingroups.MeetingBotLoginGroupCreateParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class MeetingBotLoginGroupServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val meetingBotLoginGroupService = client.meetingBotLoginGroups()

        val meetingBotLoginGroupResponse =
            meetingBotLoginGroupService.create(
                MeetingBotLoginGroupCreateParams.builder()
                    .name("Teams bots")
                    .platform(MeetingBotLoginGroupCreateParams.Platform.TEAMS)
                    .build()
            )

        meetingBotLoginGroupResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieve() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val meetingBotLoginGroupService = client.meetingBotLoginGroups()

        val meetingBotLoginGroupResponse = meetingBotLoginGroupService.retrieve("id")

        meetingBotLoginGroupResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val meetingBotLoginGroupService = client.meetingBotLoginGroups()

        val meetingBotLoginGroups = meetingBotLoginGroupService.list()

        meetingBotLoginGroups.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client = TelnyxOkHttpClient.builder().apiKey("My API Key").build()
        val meetingBotLoginGroupService = client.meetingBotLoginGroups()

        meetingBotLoginGroupService.delete("id")
    }
}
