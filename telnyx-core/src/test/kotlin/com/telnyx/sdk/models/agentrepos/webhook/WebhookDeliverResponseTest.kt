// File generated from our OpenAPI spec by Stainless.

package com.telnyx.sdk.models.agentrepos.webhook

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.telnyx.sdk.core.JsonValue
import com.telnyx.sdk.core.jsonMapper
import com.telnyx.sdk.models.ai.assistants.tests.testsuites.runs.Meta
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class WebhookDeliverResponseTest {

    @Test
    fun create() {
        val webhookDeliverResponse =
            WebhookDeliverResponse.builder()
                .data(JsonValue.from(mapOf("cursor" to "cursor", "delivered" to 0, "failed" to 0)))
                .meta(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
                .build()

        assertThat(webhookDeliverResponse._data())
            .isEqualTo(JsonValue.from(mapOf("cursor" to "cursor", "delivered" to 0, "failed" to 0)))
        assertThat(webhookDeliverResponse.meta())
            .contains(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val webhookDeliverResponse =
            WebhookDeliverResponse.builder()
                .data(JsonValue.from(mapOf("cursor" to "cursor", "delivered" to 0, "failed" to 0)))
                .meta(Meta.builder().nextCursor("next_cursor").pageSize(0L).build())
                .build()

        val roundtrippedWebhookDeliverResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(webhookDeliverResponse),
                jacksonTypeRef<WebhookDeliverResponse>(),
            )

        assertThat(roundtrippedWebhookDeliverResponse).isEqualTo(webhookDeliverResponse)
    }
}
