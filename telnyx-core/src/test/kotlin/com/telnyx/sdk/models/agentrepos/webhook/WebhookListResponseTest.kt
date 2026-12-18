// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentrepos.webhook

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.jsonMapper
import com.telnyx.sdk.models.ai.assistants.tests.testsuites.runs.Meta
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class WebhookListResponseTest {

    @Test
    fun create() {
        val webhookListResponse =
            WebhookListResponse.builder()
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

        assertThat(webhookListResponse._data())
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
        assertThat(webhookListResponse.meta())
            .contains(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val webhookListResponse =
            WebhookListResponse.builder()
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

        val roundtrippedWebhookListResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(webhookListResponse),
                jacksonTypeRef<WebhookListResponse>(),
            )

        assertThat(roundtrippedWebhookListResponse).isEqualTo(webhookListResponse)
    }
}
