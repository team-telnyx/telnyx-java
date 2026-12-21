// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.services.async

import com.telnyx.sdk.client.okhttp.TelnyxOkHttpClientAsync
import com.telnyx.sdk.models.meetingbotlogingroups.MeetingBotLoginGroupCreateParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class MeetingBotLoginGroupServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val meetingBotLoginGroupServiceAsync = client.meetingBotLoginGroups()

        val meetingBotLoginGroupResponseFuture =
            meetingBotLoginGroupServiceAsync.create(
                MeetingBotLoginGroupCreateParams.builder()
                    .name("Teams bots")
                    .platform(MeetingBotLoginGroupCreateParams.Platform.TEAMS)
                    .build()
            )

        val meetingBotLoginGroupResponse = meetingBotLoginGroupResponseFuture.get()
        meetingBotLoginGroupResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieve() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val meetingBotLoginGroupServiceAsync = client.meetingBotLoginGroups()

        val meetingBotLoginGroupResponseFuture = meetingBotLoginGroupServiceAsync.retrieve("id")

        val meetingBotLoginGroupResponse = meetingBotLoginGroupResponseFuture.get()
        meetingBotLoginGroupResponse.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val meetingBotLoginGroupServiceAsync = client.meetingBotLoginGroups()

        val meetingBotLoginGroupsFuture = meetingBotLoginGroupServiceAsync.list()

        val meetingBotLoginGroups = meetingBotLoginGroupsFuture.get()
        meetingBotLoginGroups.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client = TelnyxOkHttpClientAsync.builder().apiKey("My API Key").build()
        val meetingBotLoginGroupServiceAsync = client.meetingBotLoginGroups()

        val future = meetingBotLoginGroupServiceAsync.delete("id")

        val response = future.get()
    }
}
