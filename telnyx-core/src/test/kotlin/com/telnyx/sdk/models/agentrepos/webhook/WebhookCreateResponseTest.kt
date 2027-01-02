// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentrepos.webhook

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.jsonMapper
import com.telnyx.sdk.models.ai.assistants.tests.testsuites.runs.Meta
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class WebhookCreateResponseTest {

    @Test
    fun create() {
        val webhookCreateResponse =
            WebhookCreateResponse.builder()
                .data(
                    JsonValue.from(
                        mapOf(
                            "enabled" to true,
                            "secret_set" to true,
                            "updated_at" to "2019-12-27T18:11:19.117Z",
                            "url" to "url",
                        )
                    )
                )
                .meta(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
                .build()

        assertThat(webhookCreateResponse._data())
            .isEqualTo(
                JsonValue.from(
                    mapOf(
                        "enabled" to true,
                        "secret_set" to true,
                        "updated_at" to "2019-12-27T18:11:19.117Z",
                        "url" to "url",
                    )
                )
            )
        assertThat(webhookCreateResponse.meta())
            .contains(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val webhookCreateResponse =
            WebhookCreateResponse.builder()
                .data(
                    JsonValue.from(
                        mapOf(
                            "enabled" to true,
                            "secret_set" to true,
                            "updated_at" to "2019-12-27T18:11:19.117Z",
                            "url" to "url",
                        )
                    )
                )
                .meta(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
                .build()

        val roundtrippedWebhookCreateResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(webhookCreateResponse),
                jacksonTypeRef<WebhookCreateResponse>(),
            )

        assertThat(roundtrippedWebhookCreateResponse).isEqualTo(webhookCreateResponse)
    }
}
